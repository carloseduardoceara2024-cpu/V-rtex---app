package com.activitywatcher

import android.Manifest
import android.accessibilityservice.AccessibilityService
import android.app.*
import android.app.Activity
import android.app.Notification
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.content.pm.PackageManager
import android.database.ContentObserver
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.provider.CallLog
import android.provider.ContactsContract
import android.provider.Settings
import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification
import android.speech.tts.TextToSpeech
import android.telephony.TelephonyManager
import android.util.Log
import android.view.accessibility.AccessibilityEvent
import android.view.accessibility.AccessibilityNodeInfo
import android.webkit.JavascriptInterface
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.*
import java.text.SimpleDateFormat
import java.util.*
import java.util.Locale

object Prefs {
    private fun sp(ctx: Context) = ctx.getSharedPreferences("vortex", Context.MODE_PRIVATE)
    fun get(ctx: Context, key: String): Boolean = sp(ctx).getBoolean(key, true)
    fun set(ctx: Context, key: String, v: Boolean) { sp(ctx).edit().putBoolean(key, v).apply() }
}

object Speaker {
    private var tts: TextToSpeech? = null
    private var ready = false
    private var appCtx: Context? = null

    fun init(ctx: Context) {
        appCtx = ctx.applicationContext
        if (tts != null) return
        tts = TextToSpeech(ctx.applicationContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                tts?.language = Locale("pt", "BR")
                ready = true
            }
        }
    }

    fun say(text: String) = say2("", text)

    /** key = canal (ligacoes, sms, whatsapp); vazio = sempre permitido. */
    fun say2(key: String, text: String) {
        val c = appCtx
        if (c != null && key.isNotEmpty() && !Prefs.get(c, key)) return
        EventLog.add(text)
        if (c != null && !Prefs.get(c, "voz")) return
        if (ready) tts?.speak(text, TextToSpeech.QUEUE_ADD, null, System.nanoTime().toString())
    }
}

object EventLog {
    val items = ArrayDeque<String>()
    var onChange: (() -> Unit)? = null
    private val fmt = SimpleDateFormat("HH:mm:ss", Locale.getDefault())

    fun add(msg: String) {
        Log.d("ActivityWatcher", msg)
        items.addFirst("${fmt.format(Date())}  $msg")
        while (items.size > 50) items.removeLast()
        onChange?.invoke()
    }
}

object Contacts {
    fun nameFor(ctx: Context, number: String?): String {
        if (number.isNullOrBlank()) return "número desconhecido"
        return try {
            val uri = Uri.withAppendedPath(
                ContactsContract.PhoneLookup.CONTENT_FILTER_URI, Uri.encode(number))
            ctx.contentResolver.query(
                uri, arrayOf(ContactsContract.PhoneLookup.DISPLAY_NAME), null, null, null
            )?.use { if (it.moveToFirst()) return it.getString(0) }
            number
        } catch (e: Exception) { number }
    }
}

class NotifListener : NotificationListenerService() {
    override fun onCreate() { super.onCreate(); Speaker.init(this) }

    override fun onNotificationPosted(sbn: StatusBarNotification) {
        if (sbn.packageName == packageName) return
        val n = sbn.notification
        if (n.flags and Notification.FLAG_GROUP_SUMMARY != 0) return
        if (n.flags and Notification.FLAG_ONGOING_EVENT != 0) return
        val e = n.extras
        val title = e.getCharSequence(Notification.EXTRA_TITLE)?.toString() ?: return
        val text = e.getCharSequence(Notification.EXTRA_TEXT)?.toString() ?: ""
        val app = try {
            packageManager.getApplicationLabel(
                packageManager.getApplicationInfo(sbn.packageName, 0)).toString()
        } catch (ex: Exception) { sbn.packageName }
        Speaker.say2(if (sbn.packageName.startsWith("com.whatsapp")) "whatsapp" else "", "Você recebeu uma notificação do $app, de $title. $text")
    }
}

/** Avisa na hora: ligação chegando, ligação atendida e ligação sendo feita. */
class CallReceiver : BroadcastReceiver() {
    companion object {
        private var wasRinging = false
        private var announcedIncoming = false
        private var announcedOutgoing = false
    }

    override fun onReceive(ctx: Context, intent: Intent) {
        Speaker.init(ctx)

        if (intent.action == Intent.ACTION_NEW_OUTGOING_CALL) {
            val num = intent.getStringExtra(Intent.EXTRA_PHONE_NUMBER)
            announcedOutgoing = true
            Speaker.say2("ligacoes", "Você está ligando para ${Contacts.nameFor(ctx, num)}")
            return
        }

        val state = intent.getStringExtra(TelephonyManager.EXTRA_STATE) ?: return
        val num = intent.getStringExtra(TelephonyManager.EXTRA_INCOMING_NUMBER)

        when (state) {
            TelephonyManager.EXTRA_STATE_RINGING -> {
                if (!wasRinging) {
                    wasRinging = true
                    announcedIncoming = false
                    // Se o número não chegar em 2s, avisa como número oculto
                    Handler(Looper.getMainLooper()).postDelayed({
                        if (wasRinging && !announcedIncoming) {
                            announcedIncoming = true
                            Speaker.say2("ligacoes", "Ligação chegando de número oculto")
                        }
                    }, 2000)
                }
                if (!num.isNullOrBlank() && !announcedIncoming) {
                    announcedIncoming = true
                    Speaker.say2("ligacoes", "Ligação chegando de ${Contacts.nameFor(ctx, num)}")
                }
            }
            TelephonyManager.EXTRA_STATE_OFFHOOK -> {
                if (wasRinging) Speaker.say2("ligacoes", "Você atendeu a ligação")
                else if (!announcedOutgoing) Speaker.say2("ligacoes", "Você está fazendo uma ligação")
                wasRinging = false
            }
            TelephonyManager.EXTRA_STATE_IDLE -> {
                wasRinging = false; announcedIncoming = false; announcedOutgoing = false
            }
        }
    }
}

class WatcherService : Service() {
    private val smsUri = Uri.parse("content://sms")
    private var lastSmsId = 0L
    private var lastCallId = 0L
    private val callReceiver = CallReceiver()

    private val smsObs = object : ContentObserver(Handler(Looper.getMainLooper())) {
        override fun onChange(selfChange: Boolean) { checkSms() }
    }
    private val callObs = object : ContentObserver(Handler(Looper.getMainLooper())) {
        override fun onChange(selfChange: Boolean) { checkCalls() }
    }

    override fun onCreate() {
        super.onCreate()
        Speaker.init(this)
        startForeground(1, buildNotification())
        lastSmsId = maxId(smsUri, "_id")
        lastCallId = maxId(CallLog.Calls.CONTENT_URI, CallLog.Calls._ID)
        contentResolver.registerContentObserver(smsUri, true, smsObs)
        contentResolver.registerContentObserver(CallLog.Calls.CONTENT_URI, true, callObs)
        val f = IntentFilter().apply {
            addAction(TelephonyManager.ACTION_PHONE_STATE_CHANGED)
            addAction(Intent.ACTION_NEW_OUTGOING_CALL)
        }
        if (Build.VERSION.SDK_INT >= 33) registerReceiver(callReceiver, f, Context.RECEIVER_EXPORTED)
        else registerReceiver(callReceiver, f)
    }

    override fun onStartCommand(i: Intent?, f: Int, s: Int) = START_STICKY
    override fun onBind(i: Intent?): IBinder? = null

    override fun onDestroy() {
        contentResolver.unregisterContentObserver(smsObs)
        contentResolver.unregisterContentObserver(callObs)
        try { unregisterReceiver(callReceiver) } catch (e: Exception) {}
        super.onDestroy()
    }

    private fun maxId(uri: Uri, col: String): Long = try {
        contentResolver.query(uri, arrayOf(col), null, null, "$col DESC LIMIT 1")
            ?.use { if (it.moveToFirst()) it.getLong(0) else 0L } ?: 0L
    } catch (e: Exception) { 0L }

    private fun checkSms() = try {
        contentResolver.query(smsUri, arrayOf("_id", "address", "type"),
            "_id > ?", arrayOf(lastSmsId.toString()), "_id ASC")?.use { c ->
            while (c.moveToNext()) {
                lastSmsId = c.getLong(0)
                val who = Contacts.nameFor(this, c.getString(1))
                when (c.getInt(2)) {
                    2 -> Speaker.say2("sms", "Você mandou um SMS para $who")
                    1 -> Speaker.say2("sms", "Você recebeu um SMS de $who")
                }
            }
        }
    } catch (e: Exception) { EventLog.add("Erro SMS: ${e.message}") }

    private fun checkCalls() = try {
        contentResolver.query(CallLog.Calls.CONTENT_URI,
            arrayOf(CallLog.Calls._ID, CallLog.Calls.NUMBER, CallLog.Calls.TYPE),
            "${CallLog.Calls._ID} > ?", arrayOf(lastCallId.toString()),
            "${CallLog.Calls._ID} ASC")?.use { c ->
            while (c.moveToNext()) {
                lastCallId = c.getLong(0)
                val who = Contacts.nameFor(this, c.getString(1))
                when (c.getInt(2)) {
                    CallLog.Calls.OUTGOING_TYPE -> Speaker.say2("ligacoes", "Ligação para $who encerrada")
                    CallLog.Calls.MISSED_TYPE -> Speaker.say2("ligacoes", "Ligação perdida de $who")
                }
            }
        }
    } catch (e: Exception) { EventLog.add("Erro ligações: ${e.message}") }

    private fun buildNotification(): Notification {
        val ch = "watcher"
        (getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager)
            .createNotificationChannel(
                NotificationChannel(ch, "Monitoramento", NotificationManager.IMPORTANCE_LOW))
        return Notification.Builder(this, ch)
            .setContentTitle("Activity Watcher ativo")
            .setContentText("Monitorando notificações, SMS e ligações")
            .setSmallIcon(android.R.drawable.ic_lock_idle_alarm)
            .build()
    }
}

/**
 * Detecta o envio de mensagem no WhatsApp/Telegram pelo clique no botão "enviar".
 * Os IDs de view mudam entre versões do app: se parar de funcionar, ajuste abaixo.
 */
class SendDetector : AccessibilityService() {
    private var lastSpoken = 0L

    override fun onServiceConnected() { super.onServiceConnected(); Speaker.init(this) }

    override fun onAccessibilityEvent(e: AccessibilityEvent) {
        if (e.eventType != AccessibilityEvent.TYPE_VIEW_CLICKED) return
        val id = e.source?.viewIdResourceName ?: return
        val isSend = id.endsWith(":id/send") || id.endsWith(":id/send_button")
        if (!isSend) return
        if (System.currentTimeMillis() - lastSpoken < 1500) return
        lastSpoken = System.currentTimeMillis()

        val app = if (e.packageName?.startsWith("org.telegram") == true) "Telegram" else "WhatsApp"
        val name = findChatName(rootInActiveWindow, e.packageName.toString())
        Speaker.say2("whatsapp", "Você mandou mensagem no $app para ${name ?: "um contato"}")
    }

    private fun findChatName(root: AccessibilityNodeInfo?, pkg: String): String? {
        root ?: return null
        val ids = listOf("$pkg:id/conversation_contact_name", "$pkg:id/name")
        for (i in ids) {
            root.findAccessibilityNodeInfosByViewId(i)
                .firstOrNull()?.text?.toString()?.let { return it }
        }
        return null
    }

    override fun onInterrupt() {}
}

class MainActivity : Activity() {
    private lateinit var log: TextView

    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        Speaker.init(this)
        val root = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(32, 48, 32, 32) }
        fun btn(t: String, a: () -> Unit) = Button(this).apply { text = t; setOnClickListener { a() }; root.addView(this) }

        btn("1. Permitir SMS, ligações e contatos") { askPermissions() }
        btn("2. Ativar acesso a notificações") {
            startActivity(Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS")) }
        btn("3. Ativar acessibilidade (detectar envio)") {
            startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)) }
        btn("4. Iniciar monitoramento") {
            startForegroundService(Intent(this, WatcherService::class.java))
            Speaker.say("Monitoramento iniciado") }
        btn("5. Abrir configurações (design VORTEX)") {
            startActivity(Intent(this, SettingsActivity::class.java)) }

        log = TextView(this).apply { textSize = 14f }
        root.addView(ScrollView(this).apply { addView(log) })
        setContentView(root)
        EventLog.onChange = { runOnUiThread { log.text = EventLog.items.joinToString("\n") } }
    }

    private fun askPermissions() {
        val p = mutableListOf(Manifest.permission.READ_SMS, Manifest.permission.RECEIVE_SMS,
            Manifest.permission.READ_CALL_LOG, Manifest.permission.READ_CONTACTS,
            Manifest.permission.READ_PHONE_STATE,
            Manifest.permission.PROCESS_OUTGOING_CALLS)
        if (Build.VERSION.SDK_INT >= 33) p.add(Manifest.permission.POST_NOTIFICATIONS)
        requestPermissions(p.filter { checkSelfPermission(it) != PackageManager.PERMISSION_GRANTED }
            .toTypedArray(), 1)
    }
}


/** Tela de configurações: abre o design do Stitch e liga cada chave às funções do app. */
class SettingsActivity : Activity() {
    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        Speaker.init(this)
        val wv = WebView(this)
        wv.setBackgroundColor(0xFF0B0E14.toInt())
        wv.settings.javaScriptEnabled = true
        wv.settings.domStorageEnabled = true
        wv.addJavascriptInterface(Bridge(this), "Android")
        wv.webViewClient = object : WebViewClient() {
            override fun onPageFinished(view: WebView?, url: String?) {
                view?.evaluateJavascript(WIRE_JS, null)
            }
        }
        wv.loadDataWithBaseURL("https://vortex.app/", VortexHtml.CONFIG, "text/html", "utf-8", null)
        setContentView(wv)
    }
}

class Bridge(private val ctx: Context) {
    @JavascriptInterface fun getPref(key: String): Boolean = Prefs.get(ctx, key)
    @JavascriptInterface fun setPref(key: String, v: Boolean) {
        Prefs.set(ctx, key, v)
        EventLog.add("Configuração " + key + ": " + (if (v) "ligada" else "desligada"))
    }
}

// Ordem das chaves no design: voz, som, vibração, notificação visual, ligações, SMS, WhatsApp
const val WIRE_JS = """
(function(){
  if(window.__vortexWired) return; window.__vortexWired = true;
  var keys=['voz','som','vibracao','visual','ligacoes','sms','whatsapp'];
  var btns=document.querySelectorAll('button[role=switch]');
  btns.forEach(function(b,i){
    var k=keys[i]; if(!k) return;
    var want=Android.getPref(k);
    var cur=b.getAttribute('aria-checked')==='true';
    if(want!==cur){ toggleSwitch(b); }
    b.addEventListener('click',function(){ Android.setPref(k, b.getAttribute('aria-checked')==='true'); });
  });
})();
"""

object VortexHtml {
    const val CONFIG = """<!DOCTYPE html><html lang="pt-BR"><head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Configurações — VORTEX IA</title>
  <script src="https://cdn.tailwindcss.com?plugins=forms,container-queries"></script>
  <script id="tailwind-config">
globalThis.tailwind = globalThis.tailwind || {};
globalThis.tailwind.config = {
  darkMode: 'class',
  theme: {
    extend: {
      colors: {
        'neon-blue': '#00B4FF',
        'silver': '#BDC7D6',
        'primary': '#89CEFF',
        'on-primary': '#00344D',
        'primary-container': '#00B4FF',
        'on-primary-container': '#001E2F',
        'secondary': '#BDC7D6',
        'on-secondary': '#28313C',
        'secondary-container': '#28313C',
        'on-secondary-container': '#D9E3F2',
        'tertiary': '#FFB86A',
        'error': '#FFB3B6',
        'error-container': '#920028',
        'safe': '#28E289',
        'on-safe': '#00391D',
        'safe-container': '#00522D',
        'on-safe-container': '#59FFA4',
        'warning': '#FFBA4B',
        'background': '#0B0E14',
        'on-background': '#E1E2EB',
        'surface': '#10131A',
        'surface-bright': '#363940',
        'surface-container-lowest': '#07090D',
        'surface-container-low': '#151921',
        'surface-container': '#1D2026',
        'surface-container-high': '#272A31',
        'surface-container-highest': '#32353C',
        'on-surface': '#E1E2EB',
        'surface-variant': '#3E4851',
        'on-surface-variant': '#BDC8D2',
        'outline': '#87929C',
        'outline-variant': '#2E363E',
      },
      borderRadius: {
        'sm': '6px',
        'DEFAULT': '12px',
        'md': '16px',
        'lg': '20px',
        'xl': '24px',
        'full': '9999px',
      },
      spacing: {
        'gutter-xs': '4px',
        'gutter-sm': '8px',
        'gutter-md': '12px',
        'gutter-lg': '16px',
        'gutter-xl': '24px',
        'section': '32px',
        'page-margin': '20px',
      },
      fontFamily: {
        'display': ['"Albert Sans"', 'sans-serif'],
        'headline': ['"Albert Sans"', 'sans-serif'],
        'title': ['"Albert Sans"', 'sans-serif'],
        'body': ['"Commissioner"', 'sans-serif'],
        'label': ['"Albert Sans"', 'sans-serif'],
        'mono': ['"Spline Sans Mono"', 'monospace'],
      },
      fontSize: {
        'headline-lg': ['28px', { lineHeight: '34px', letterSpacing: '-0.25px', fontWeight: '700' }],
        'title-lg': ['18px', { lineHeight: '24px', letterSpacing: '0px', fontWeight: '600' }],
        'title-md': ['16px', { lineHeight: '22px', letterSpacing: '0.1px', fontWeight: '600' }],
        'body-md': ['14px', { lineHeight: '20px', letterSpacing: '0.1px', fontWeight: '400' }],
        'body-sm': ['12px', { lineHeight: '16px', letterSpacing: '0.2px', fontWeight: '400' }],
        'label-md': ['12px', { lineHeight: '16px', letterSpacing: '0.4px', fontWeight: '600' }],
      },
      transitionDuration: { 'state-change': '100ms' },
    },
  },
};
</script>
  <link href="https://fonts.googleapis.com/css2?family=Albert+Sans:wght@500;600;700&amp;family=Commissioner:wght@400;500;600&amp;family=Spline+Sans+Mono:wght@500;600&amp;display=swap" rel="stylesheet">
  <link href="https://fonts.googleapis.com/css2?family=Material+Symbols+Outlined:wght,FILL@100..700,0..1&amp;display=block" rel="stylesheet">
  <style>
    .material-symbols-outlined { display: inline-block; width: 1em; height: 1em; line-height: 1 !important; box-sizing: content-box; overflow: hidden; white-space: nowrap; direction: ltr; vertical-align: middle; }
    [hidden] { display: none !important; }
  </style>
</head>
<body class="bg-background text-on-background font-body antialiased">
  <div class="min-h-[884px] max-w-md mx-auto bg-background flex flex-col justify-between">

    <header class="sticky top-0 z-20 bg-surface-container-lowest border-b border-outline-variant px-page-margin py-gutter-lg flex items-center justify-between">
      <div class="flex items-center gap-gutter-sm">
        <svg width="32" height="32" viewBox="0 0 64 64" fill="none" aria-hidden="true">
          <path d="M32 6C46.36 6 58 17.64 58 32C58 46.36 46.36 58 32 58C17.64 58 6 46.36 6 32C6 21.8 11.88 12.97 20.43 8.72" stroke="#00B4FF" stroke-width="2.5" stroke-linecap="round"></path>
          <path d="M32 13C42.49 13 51 21.51 51 32C51 42.49 42.49 51 32 51C23.5 51 16.3 45.41 13.88 37.7" stroke="#89CEFF" stroke-width="1.8" stroke-linecap="round" stroke-dasharray="4 3"></path>
          <path d="M21 20L32 45L43 20H36.5L32 31.5L27.5 20H21Z" fill="#07090D" stroke="#00B4FF" stroke-width="2.2" stroke-linejoin="round"></path>
        </svg>
        <span class="font-headline text-title-lg text-on-surface">VORTEX IA</span>
      </div>
      <span class="inline-flex items-center gap-gutter-xs px-gutter-md py-gutter-xs rounded-full bg-safe-container text-on-safe-container" role="status">
        <span class="w-2 h-2 rounded-full bg-safe"></span>
        <span class="font-label text-label-md">Monitorando</span>
      </span>
    </header>

    <main class="flex-1 px-page-margin py-gutter-xl flex flex-col gap-gutter-xl pb-24">

      <div class="flex flex-col gap-gutter-xs">
        <h1 class="font-headline text-headline-lg text-on-surface">Configurações de aviso</h1>
        <p class="font-body text-body-md text-on-surface-variant">Personalize como o VORTEX IA avisa sobre riscos em ligações, SMS e WhatsApp.</p>
      </div>

      <section class="flex flex-col gap-gutter-md">
        <h2 class="font-label text-label-md text-secondary uppercase tracking-wider">Formatos de alerta</h2>
        <div class="rounded-lg bg-surface-container border border-outline-variant divide-y divide-outline-variant">

          <label class="p-gutter-lg flex items-center justify-between gap-gutter-md cursor-pointer">
            <div class="flex items-center gap-gutter-md">
              <span class="material-symbols-outlined text-neon-blue text-title-lg" aria-hidden="true">record_voice_over</span>
              <div class="flex flex-col gap-gutter-xs">
                <span class="font-headline text-title-md text-on-surface">Aviso por voz</span>
                <span class="font-body text-body-sm text-on-surface-variant">Fala o risco da chamada antes de você atender.</span>
              </div>
            </div>
            <button type="button" role="switch" aria-checked="true" onclick="toggleSwitch(this)" class="relative inline-flex h-7 w-12 shrink-0 items-center rounded-full bg-primary-container p-1 transition-colors duration-state-change">
              <span class="inline-block h-5 w-5 translate-x-5 rounded-full bg-on-primary-container transition-transform duration-state-change"></span>
            </button>
          </label>

          <label class="p-gutter-lg flex items-center justify-between gap-gutter-md cursor-pointer">
            <div class="flex items-center gap-gutter-md">
              <span class="material-symbols-outlined text-neon-blue text-title-lg" aria-hidden="true">volume_up</span>
              <div class="flex flex-col gap-gutter-xs">
                <span class="font-headline text-title-md text-on-surface">Som de alerta</span>
                <span class="font-body text-body-sm text-on-surface-variant">Toque sonoro distinto para ameaças detectadas.</span>
              </div>
            </div>
            <button type="button" role="switch" aria-checked="true" onclick="toggleSwitch(this)" class="relative inline-flex h-7 w-12 shrink-0 items-center rounded-full bg-primary-container p-1 transition-colors duration-state-change">
              <span class="inline-block h-5 w-5 translate-x-5 rounded-full bg-on-primary-container transition-transform duration-state-change"></span>
            </button>
          </label>

          <label class="p-gutter-lg flex items-center justify-between gap-gutter-md cursor-pointer">
            <div class="flex items-center gap-gutter-md">
              <span class="material-symbols-outlined text-neon-blue text-title-lg" aria-hidden="true">vibration</span>
              <div class="flex flex-col gap-gutter-xs">
                <span class="font-headline text-title-md text-on-surface">Vibração</span>
                <span class="font-body text-body-sm text-on-surface-variant">Pulso duplo imediato em números suspeitos.</span>
              </div>
            </div>
            <button type="button" role="switch" aria-checked="true" onclick="toggleSwitch(this)" class="relative inline-flex h-7 w-12 shrink-0 items-center rounded-full bg-primary-container p-1 transition-colors duration-state-change">
              <span class="inline-block h-5 w-5 translate-x-5 rounded-full bg-on-primary-container transition-transform duration-state-change"></span>
            </button>
          </label>

          <label class="p-gutter-lg flex items-center justify-between gap-gutter-md cursor-pointer">
            <div class="flex items-center gap-gutter-md">
              <span class="material-symbols-outlined text-neon-blue text-title-lg" aria-hidden="true">notifications_active</span>
              <div class="flex flex-col gap-gutter-xs">
                <span class="font-headline text-title-md text-on-surface">Notificação visual</span>
                <span class="font-body text-body-sm text-on-surface-variant">Card flutuante no topo da tela com nível de risco.</span>
              </div>
            </div>
            <button type="button" role="switch" aria-checked="true" onclick="toggleSwitch(this)" class="relative inline-flex h-7 w-12 shrink-0 items-center rounded-full bg-primary-container p-1 transition-colors duration-state-change">
              <span class="inline-block h-5 w-5 translate-x-5 rounded-full bg-on-primary-container transition-transform duration-state-change"></span>
            </button>
          </label>

        </div>
      </section>

      <section class="flex flex-col gap-gutter-md">
        <h2 class="font-label text-label-md text-secondary uppercase tracking-wider">Canais protegidos</h2>
        <div class="rounded-lg bg-surface-container border border-outline-variant divide-y divide-outline-variant">

          <label class="p-gutter-lg flex items-center justify-between gap-gutter-md cursor-pointer">
            <div class="flex items-center gap-gutter-md">
              <span class="material-symbols-outlined text-neon-blue text-title-lg" aria-hidden="true">call</span>
              <div class="flex flex-col gap-gutter-xs">
                <span class="font-headline text-title-md text-on-surface">Ligações</span>
                <span class="font-body text-body-sm text-on-surface-variant">Chamadas recebidas e realizadas em tempo real.</span>
              </div>
            </div>
            <button type="button" role="switch" aria-checked="true" onclick="toggleSwitch(this)" class="relative inline-flex h-7 w-12 shrink-0 items-center rounded-full bg-primary-container p-1 transition-colors duration-state-change">
              <span class="inline-block h-5 w-5 translate-x-5 rounded-full bg-on-primary-container transition-transform duration-state-change"></span>
            </button>
          </label>

          <label class="p-gutter-lg flex items-center justify-between gap-gutter-md cursor-pointer">
            <div class="flex items-center gap-gutter-md">
              <span class="material-symbols-outlined text-neon-blue text-title-lg" aria-hidden="true">sms</span>
              <div class="flex flex-col gap-gutter-xs">
                <span class="font-headline text-title-md text-on-surface">SMS</span>
                <span class="font-body text-body-sm text-on-surface-variant">Detecção de links falsos e cobranças indevidas.</span>
              </div>
            </div>
            <button type="button" role="switch" aria-checked="true" onclick="toggleSwitch(this)" class="relative inline-flex h-7 w-12 shrink-0 items-center rounded-full bg-primary-container p-1 transition-colors duration-state-change">
              <span class="inline-block h-5 w-5 translate-x-5 rounded-full bg-on-primary-container transition-transform duration-state-change"></span>
            </button>
          </label>

          <label class="p-gutter-lg flex items-center justify-between gap-gutter-md cursor-pointer">
            <div class="flex items-center gap-gutter-md">
              <span class="material-symbols-outlined text-neon-blue text-title-lg" aria-hidden="true">chat</span>
              <div class="flex flex-col gap-gutter-xs">
                <span class="font-headline text-title-md text-on-surface">WhatsApp</span>
                <span class="font-body text-body-sm text-on-surface-variant">Análise de mensagens e golpes de novo número.</span>
              </div>
            </div>
            <button type="button" role="switch" aria-checked="true" onclick="toggleSwitch(this)" class="relative inline-flex h-7 w-12 shrink-0 items-center rounded-full bg-primary-container p-1 transition-colors duration-state-change">
              <span class="inline-block h-5 w-5 translate-x-5 rounded-full bg-on-primary-container transition-transform duration-state-change"></span>
            </button>
          </label>

        </div>
      </section>

    </main>

    <nav aria-label="Navegação principal" class="fixed bottom-0 left-0 right-0 max-w-md mx-auto z-20 bg-surface-container-lowest border-t border-outline-variant px-gutter-lg py-gutter-sm grid grid-cols-3">
      <a href="#painel" class="flex flex-col items-center justify-center gap-gutter-xs py-gutter-xs text-on-surface-variant">
        <span class="material-symbols-outlined text-title-lg" aria-hidden="true">shield</span>
        <span class="font-label text-label-md">Painel</span>
      </a>
      <a href="#historico" class="flex flex-col items-center justify-center gap-gutter-xs py-gutter-xs text-on-surface-variant">
        <span class="material-symbols-outlined text-title-lg" aria-hidden="true">history</span>
        <span class="font-label text-label-md">Histórico</span>
      </a>
      <a href="#ajustes" aria-current="page" class="flex flex-col items-center justify-center gap-gutter-xs py-gutter-xs text-neon-blue">
        <span class="material-symbols-outlined text-title-lg" style="font-variation-settings: 'FILL' 1;" aria-hidden="true">tune</span>
        <span class="font-label text-label-md">Ajustes</span>
      </a>
    </nav>

  </div>

  <script>
    function toggleSwitch(btn) {
      const checked = btn.getAttribute('aria-checked') === 'true';
      btn.setAttribute('aria-checked', String(!checked));
      const thumb = btn.querySelector('span');
      if (!checked) {
        btn.classList.remove('bg-surface-container-highest', 'border', 'border-outline-variant');
        btn.classList.add('bg-primary-container');
        thumb.classList.remove('translate-x-0', 'bg-secondary');
        thumb.classList.add('translate-x-5', 'bg-on-primary-container');
      } else {
        btn.classList.remove('bg-primary-container');
        btn.classList.add('bg-surface-container-highest', 'border', 'border-outline-variant');
        thumb.classList.remove('translate-x-5', 'bg-on-primary-container');
        thumb.classList.add('translate-x-0', 'bg-secondary');
      }
    }
  </script>
</body></html>
"""
}
