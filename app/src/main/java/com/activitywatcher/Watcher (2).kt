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
import org.json.JSONArray
import org.json.JSONObject
import java.util.*
import java.util.Locale

object Prefs {
    private fun sp(ctx: Context) = ctx.getSharedPreferences("vortex", Context.MODE_PRIVATE)
    fun get(ctx: Context, key: String, def: Boolean = true): Boolean = sp(ctx).getBoolean(key, def)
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
    fun find(ctx: Context, number: String?): String? {
        if (number.isNullOrBlank()) return null
        return try {
            val uri = Uri.withAppendedPath(
                ContactsContract.PhoneLookup.CONTENT_FILTER_URI, Uri.encode(number))
            ctx.contentResolver.query(
                uri, arrayOf(ContactsContract.PhoneLookup.DISPLAY_NAME), null, null, null
            )?.use { if (it.moveToFirst()) it.getString(0) else null }
        } catch (e: Exception) { null }
    }

    fun nameFor(ctx: Context, number: String?): String {
        if (number.isNullOrBlank()) return "número desconhecido"
        return find(ctx, number) ?: number
    }

    fun nameExists(ctx: Context, name: String): Boolean = try {
        ctx.contentResolver.query(
            ContactsContract.Contacts.CONTENT_URI, arrayOf(ContactsContract.Contacts._ID),
            ContactsContract.Contacts.DISPLAY_NAME + " = ?", arrayOf(name), null
        )?.use { it.moveToFirst() } ?: false
    } catch (e: Exception) { false }

    /** seguro = está nos contatos; suspeito = está na lista de teste; desconhecido = o resto. */
    fun risk(ctx: Context, number: String?): String {
        if (number.isNullOrBlank()) return "desconhecido"
        if (SuspectList.contains(number)) return "suspeito"
        return if (find(ctx, number) != null) "seguro" else "desconhecido"
    }
}

object SuspectList {
    // Números de teste para a demonstração. Edite esta lista para simular golpistas.
    private val numbers = listOf("40028922")
    fun contains(n: String): Boolean {
        val d = n.filter { it.isDigit() }
        return d.isNotEmpty() && numbers.any { d.endsWith(it) }
    }
}

/** Registro local de eventos (ligações, SMS, WhatsApp) que alimenta as telas do design. */
object EventStore {
    private const val KEY = "events"
    private fun sp(ctx: Context) = ctx.getSharedPreferences("vortex_events", Context.MODE_PRIVATE)

    @Synchronized
    fun add(ctx: Context, type: String, channel: String, name: String, number: String, risk: String, extra: String = "") {
        try {
            val old = try { JSONArray(sp(ctx).getString(KEY, "[]")) } catch (e: Exception) { JSONArray() }
            val o = JSONObject()
            o.put("t", System.currentTimeMillis())
            o.put("type", type)
            o.put("channel", channel)
            o.put("name", name)
            o.put("number", number)
            o.put("risk", risk)
            o.put("extra", extra)
            val out = JSONArray()
            out.put(o)
            val n = if (old.length() < 199) old.length() else 199
            for (i in 0 until n) out.put(old.get(i))
            sp(ctx).edit().putString(KEY, out.toString()).apply()
        } catch (e: Exception) { }
    }

    fun json(ctx: Context): String = sp(ctx).getString(KEY, "[]") ?: "[]"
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
        if (sbn.packageName.startsWith("com.whatsapp") && Prefs.get(this, "whatsapp")) {
            val r = if (Contacts.nameExists(this, title)) "seguro" else "desconhecido"
            EventStore.add(this, "whatsapp", "whatsapp", title, "", r, text.take(400))
        }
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
        contentResolver.query(smsUri, arrayOf("_id", "address", "type", "body"),
            "_id > ?", arrayOf(lastSmsId.toString()), "_id ASC")?.use { c ->
            while (c.moveToNext()) {
                lastSmsId = c.getLong(0)
                val addr = c.getString(1)
                val who = Contacts.nameFor(this, addr)
                val body = (c.getString(3) ?: "").take(400)
                val risk = Contacts.risk(this, addr)
                val on = Prefs.get(this, "sms")
                when (c.getInt(2)) {
                    2 -> {
                        Speaker.say2("sms", "Você mandou um SMS para $who")
                        if (on) EventStore.add(this, "sms_enviado", "sms", who, addr ?: "", risk, body)
                    }
                    1 -> {
                        Speaker.say2("sms", "Você recebeu um SMS de $who")
                        if (on) EventStore.add(this, "sms_recebido", "sms", who, addr ?: "", risk, body)
                    }
                }
            }
        }
    } catch (e: Exception) { EventLog.add("Erro SMS: ${e.message}") }

    private fun checkCalls() = try {
        contentResolver.query(CallLog.Calls.CONTENT_URI,
            arrayOf(CallLog.Calls._ID, CallLog.Calls.NUMBER, CallLog.Calls.TYPE, CallLog.Calls.DURATION),
            "${CallLog.Calls._ID} > ?", arrayOf(lastCallId.toString()),
            "${CallLog.Calls._ID} ASC")?.use { c ->
            while (c.moveToNext()) {
                lastCallId = c.getLong(0)
                val num = c.getString(1)
                val who = Contacts.nameFor(this, num)
                val risk = Contacts.risk(this, num)
                val dur = c.getLong(3).toString()
                val on = Prefs.get(this, "ligacoes")
                when (c.getInt(2)) {
                    CallLog.Calls.OUTGOING_TYPE -> {
                        Speaker.say2("ligacoes", "Ligação para $who encerrada")
                        if (on) EventStore.add(this, "feita", "ligacao", who, num ?: "", risk, dur)
                    }
                    CallLog.Calls.INCOMING_TYPE -> {
                        if (on) EventStore.add(this, "recebida", "ligacao", who, num ?: "", risk, dur)
                    }
                    CallLog.Calls.MISSED_TYPE -> {
                        Speaker.say2("ligacoes", "Ligação perdida de $who")
                        if (on) EventStore.add(this, "perdida", "ligacao", who, num ?: "", risk, dur)
                    }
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
        btn("5. Abrir app VORTEX (design)") {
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


object Selected { @Volatile var json: String = "{}" }

/** App VORTEX: hospeda as telas do design (Stitch) ligadas aos dados reais. */
class SettingsActivity : Activity() {
    private lateinit var wv: WebView
    private var current = "painel"
    private var firstResume = true

    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        Speaker.init(this)
        wv = WebView(this)
        wv.setBackgroundColor(0xFF0B0E14.toInt())
        wv.settings.javaScriptEnabled = true
        wv.settings.domStorageEnabled = true
        wv.addJavascriptInterface(Bridge(this), "Android")
        setContentView(wv)
        current = if (Prefs.get(this, "onboarded", false)) "painel" else "onboarding"
        show(current)
    }

    override fun onResume() {
        super.onResume()
        if (firstResume) { firstResume = false; return }
        if (current == "painel" || current == "historico" || current == "resumo") show(current)
    }

    fun show(screen: String) {
        current = screen
        wv.loadDataWithBaseURL("https://vortex.app/", Screens.get(screen), "text/html", "utf-8", null)
    }

    override fun onBackPressed() {
        if (current != "painel" && current != "onboarding") show("painel") else super.onBackPressed()
    }
}

class Bridge(private val act: SettingsActivity) {
    @JavascriptInterface fun getPref(key: String): Boolean = Prefs.get(act, key)
    @JavascriptInterface fun setPref(key: String, v: Boolean) {
        Prefs.set(act, key, v)
        EventLog.add("Configuração " + key + ": " + (if (v) "ligada" else "desligada"))
    }
    @JavascriptInterface fun events(): String = EventStore.json(act)
    @JavascriptInterface fun select(json: String) { Selected.json = json }
    @JavascriptInterface fun selected(): String = Selected.json
    @JavascriptInterface fun nav(screen: String) { act.runOnUiThread { act.show(screen) } }
    @JavascriptInterface fun callBack(number: String) {
        act.runOnUiThread {
            try { act.startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + number))) } catch (e: Exception) { }
        }
    }
    @JavascriptInterface fun sms(number: String) {
        act.runOnUiThread {
            try { act.startActivity(Intent(Intent.ACTION_SENDTO, Uri.parse("smsto:" + number))) } catch (e: Exception) { }
        }
    }
    @JavascriptInterface fun permissoes() {
        act.runOnUiThread {
            val p = mutableListOf(Manifest.permission.READ_SMS, Manifest.permission.RECEIVE_SMS,
                Manifest.permission.READ_CALL_LOG, Manifest.permission.READ_CONTACTS,
                Manifest.permission.READ_PHONE_STATE, Manifest.permission.PROCESS_OUTGOING_CALLS)
            if (Build.VERSION.SDK_INT >= 33) p.add(Manifest.permission.POST_NOTIFICATIONS)
            val need = p.filter { act.checkSelfPermission(it) != PackageManager.PERMISSION_GRANTED }.toTypedArray()
            if (need.isNotEmpty()) act.requestPermissions(need, 1)
        }
    }
    @JavascriptInterface fun acessoNotificacoes() {
        act.runOnUiThread {
            try { act.startActivity(Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS")) } catch (e: Exception) { }
        }
    }
    @JavascriptInterface fun iniciar() {
        act.runOnUiThread {
            try { act.startForegroundService(Intent(act, WatcherService::class.java)) } catch (e: Exception) { }
        }
    }
    @JavascriptInterface fun concluir() {
        Prefs.set(act, "onboarded", true)
        act.runOnUiThread { act.show("painel") }
    }
}
