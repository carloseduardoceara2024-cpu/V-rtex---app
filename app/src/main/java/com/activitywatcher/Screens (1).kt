package com.activitywatcher

/** Telas do design (Stitch) com o script que liga cada uma aos dados reais do app. */
object Screens {
    fun get(name: String): String = when (name) {
        "onboarding" -> ONBOARDING
        "painel" -> PAINEL
        "chegando" -> CHEGANDO
        "realizada" -> REALIZADA
        "resumo" -> RESUMO
        "mensagem" -> MENSAGEM
        "historico" -> HISTORICO
        "ajustes" -> AJUSTES
        else -> PAINEL
    }

    const val ONBOARDING = """<!DOCTYPE html><html lang="pt-BR"><head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Onboarding — VORTEX IA</title>
  <script src="https://cdn.tailwindcss.com?plugins=forms,container-queries"></script>
  <script id="tailwind-config">/** @type {import('tailwindcss').Config} */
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
        'on-tertiary': '#492900',
        'tertiary-container': '#683D00',
        'on-tertiary-container': '#FFDCBC',
        'error': '#FFB3B6',
        'on-error': '#68001A',
        'error-container': '#920028',
        'on-error-container': '#FFDADA',
        'safe': '#28E289',
        'on-safe': '#00391D',
        'safe-container': '#00522D',
        'on-safe-container': '#59FFA4',
        'warning': '#FFBA4B',
        'on-warning': '#442B00',
        'warning-container': '#624000',
        'on-warning-container': '#FFDDB1',
        'background': '#0B0E14',
        'on-background': '#E1E2EB',
        'surface': '#10131A',
        'surface-dim': '#0B0E14',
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
        'inverse-surface': '#E1E2EB',
        'inverse-on-surface': '#191C22',
        'inverse-primary': '#006591',
        'shadow': '#000000',
        'scrim': '#000000',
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
        'display-lg': ['40px', { lineHeight: '46px', letterSpacing: '-0.5px', fontWeight: '700' }],
        'display-lg-mobile': ['32px', { lineHeight: '38px', letterSpacing: '-0.25px', fontWeight: '700' }],
        'headline-lg': ['28px', { lineHeight: '34px', letterSpacing: '-0.25px', fontWeight: '700' }],
        'headline-md': ['22px', { lineHeight: '28px', letterSpacing: '0px', fontWeight: '600' }],
        'title-lg': ['18px', { lineHeight: '24px', letterSpacing: '0px', fontWeight: '600' }],
        'title-md': ['16px', { lineHeight: '22px', letterSpacing: '0.1px', fontWeight: '600' }],
        'body-lg': ['16px', { lineHeight: '24px', letterSpacing: '0px', fontWeight: '400' }],
        'body-md': ['14px', { lineHeight: '20px', letterSpacing: '0.1px', fontWeight: '400' }],
        'body-sm': ['12px', { lineHeight: '16px', letterSpacing: '0.2px', fontWeight: '400' }],
        'label-lg': ['14px', { lineHeight: '20px', letterSpacing: '0.2px', fontWeight: '600' }],
        'label-md': ['12px', { lineHeight: '16px', letterSpacing: '0.4px', fontWeight: '600' }],
        'label-sm': ['11px', { lineHeight: '14px', letterSpacing: '0.5px', fontWeight: '600' }],
        'mono-lg': ['24px', { lineHeight: '30px', letterSpacing: '-0.2px', fontWeight: '600' }],
        'mono-md': ['14px', { lineHeight: '20px', letterSpacing: '0px', fontWeight: '500' }],
        'mono-sm': ['12px', { lineHeight: '16px', letterSpacing: '0.2px', fontWeight: '500' }],
      },
      transitionDuration: {
        'state-change': '100ms',
        'alert-enter': '220ms',
        'alert-exit': '150ms',
      },
      transitionDelay: {
        'state-change': '0ms',
        'alert-enter': '0ms',
        'alert-exit': '0ms',
      },
      transitionTimingFunction: {
        'state-change': 'ease-out',
        'alert-enter': 'cubic-bezier(0.2, 0, 0, 1)',
        'alert-exit': 'cubic-bezier(0.3, 0, 1, 1)',
      },
    },
  },
};
if (typeof module !== 'undefined') module.exports = globalThis.tailwind.config;
</script>
  <link href="https://fonts.googleapis.com/css2?family=Albert+Sans:wght@500;600;700&amp;family=Commissioner:wght@400;500;600&amp;family=Spline+Sans+Mono:wght@500;600&amp;display=swap" rel="stylesheet">
  <link href="https://fonts.googleapis.com/css2?family=Material+Symbols+Outlined:wght,FILL@100..700,0..1&amp;display=block" rel="stylesheet">
  <style>
    .material-symbols-outlined, .material-symbols-rounded, .material-symbols-sharp, .material-icons {
      display: inline-block; width: 1em; height: 1em; line-height: 1 !important;
      box-sizing: content-box; overflow: hidden; white-space: nowrap; direction: ltr; vertical-align: middle;
    }
    [hidden] { display: none !important; }
  </style>
</head>
<body class="bg-background text-on-background font-body antialiased">
  <div class="min-h-[884px] max-w-md mx-auto bg-background flex flex-col justify-between px-page-margin py-gutter-xl gap-gutter-xl" data-stitch-vh="min-h-[884px]===min-h-screen">

    <!-- Top Brand & Stepper -->
    <header class="flex flex-col gap-gutter-lg">
      <div class="flex items-center justify-between">
        <div class="flex items-center gap-gutter-sm">
          <svg width="36" height="36" viewBox="0 0 64 64" fill="none" aria-hidden="true">
            <path d="M32 6C46.36 6 58 17.64 58 32C58 46.36 46.36 58 32 58C17.64 58 6 46.36 6 32C6 21.8 11.88 12.97 20.43 8.72" stroke="#00B4FF" stroke-width="2.5" stroke-linecap="round"></path>
            <path d="M32 13C42.49 13 51 21.51 51 32C51 42.49 42.49 51 32 51C23.5 51 16.3 45.41 13.88 37.7" stroke="#89CEFF" stroke-width="1.8" stroke-linecap="round" stroke-dasharray="4 3"></path>
            <path d="M21 20L32 45L43 20H36.5L32 31.5L27.5 20H21Z" fill="#07090D" stroke="#00B4FF" stroke-width="2.2" stroke-linejoin="round"></path>
          </svg>
          <span class="font-headline text-title-lg text-on-surface tracking-tight" data-design-text-token="title-lg">VORTEX IA</span>
        </div>
        <span id="step-counter" class="font-mono text-mono-sm text-primary tabular-nums" data-design-text-token="mono-sm">Passo 1 de 3</span>
      </div>

      <!-- 3-Step Progress Bar -->
      <div class="grid grid-cols-3 gap-gutter-sm" role="progressbar" aria-valuenow="1" aria-valuemin="1" aria-valuemax="3">
        <div id="bar-1" class="h-1.5 rounded-full bg-primary-container"></div>
        <div id="bar-2" class="h-1.5 rounded-full bg-surface-container-highest"></div>
        <div id="bar-3" class="h-1.5 rounded-full bg-surface-container-highest"></div>
      </div>
    </header>

    <!-- Main Step Panels -->
    <main class="flex-1 flex flex-col justify-center gap-gutter-xl">

      <!-- STEP 1: Proteção em tempo real -->
      <section id="step-1" class="flex flex-col gap-gutter-xl">
        <div class="flex flex-col items-center text-center gap-gutter-lg">
          <div class="w-28 h-28 rounded-full bg-surface-container-low border border-neon-blue flex items-center justify-center">
            <svg width="72" height="72" viewBox="0 0 64 64" fill="none" aria-hidden="true">
              <path d="M32 4C47.46 4 60 16.54 60 32C60 47.46 47.46 60 32 60C16.54 60 4 47.46 4 32C4 20.5 10.94 10.62 20.86 6.32" stroke="#00B4FF" stroke-width="2.5" stroke-linecap="round"></path>
              <path d="M32 11C43.6 11 53 20.4 53 32C53 43.6 43.6 53 32 53C22.4 53 14.3 46.55 11.79 37.75" stroke="#BDC7D6" stroke-width="1.75" stroke-linecap="round" stroke-dasharray="5 3"></path>
              <path d="M19 19L32 47L45 19H37.8L32 32.5L26.2 19H19Z" fill="#07090D" stroke="#00B4FF" stroke-width="2.5" stroke-linejoin="round"></path>
            </svg>
          </div>
          <div class="flex flex-col gap-gutter-sm">
            <h1 class="font-headline text-display-lg-mobile text-on-surface text-balance" data-design-text-token="display-lg-mobile">Escudo ativo contra golpes</h1>
            <p class="font-body text-body-lg text-on-surface-variant text-pretty" data-design-text-token="body-lg">
              O VORTEX IA analisa ligações recebidas, chamadas realizadas, SMS e mensagens do WhatsApp antes que você caia em armadilhas.
            </p>
          </div>
        </div>

        <ul class="rounded-lg bg-surface-container border border-outline-variant divide-y divide-outline-variant">
          <li class="p-gutter-lg flex items-center gap-gutter-md">
            <span class="material-symbols-outlined text-neon-blue text-title-lg" aria-hidden="true">call</span>
            <div class="flex flex-col gap-gutter-xs">
              <span class="font-headline text-title-md text-on-surface" data-design-text-token="title-md">Radar de ligações</span>
              <span class="font-body text-body-sm text-on-surface-variant" data-design-text-token="body-sm">Identifica risco Seguro, Desconhecido ou Suspeito na hora.</span>
            </div>
          </li>
          <li class="p-gutter-lg flex items-center gap-gutter-md">
            <span class="material-symbols-outlined text-neon-blue text-title-lg" aria-hidden="true">sms</span>
            <div class="flex flex-col gap-gutter-xs">
              <span class="font-headline text-title-md text-on-surface" data-design-text-token="title-md">Filtro de SMS e WhatsApp</span>
              <span class="font-body text-body-sm text-on-surface-variant" data-design-text-token="body-sm">Detecta links falsos, boletos adulterados e pedidos urgentes.</span>
            </div>
          </li>
        </ul>
      </section>

      <!-- STEP 2: Pedido de permissões -->
      <section id="step-2" class="flex flex-col gap-gutter-lg" hidden>
        <div class="flex flex-col gap-gutter-xs">
          <h1 class="font-headline text-headline-lg text-on-surface text-balance" data-design-text-token="headline-lg">Permissões necessárias</h1>
          <p class="font-body text-body-md text-on-surface-variant text-pretty" data-design-text-token="body-md">
            Ative os acessos abaixo para que a IA exiba alertas no topo da tela e bloqueie golpistas automaticamente.
          </p>
        </div>

        <div class="flex flex-col gap-gutter-md">
          <label class="flex items-center justify-between gap-gutter-md rounded-lg bg-surface-container border border-outline-variant p-gutter-lg cursor-pointer">
            <div class="flex items-center gap-gutter-md">
              <span class="material-symbols-outlined text-neon-blue text-title-lg" aria-hidden="true">phone_in_talk</span>
              <div class="flex flex-col gap-gutter-xs">
                <span class="font-headline text-title-md text-on-surface" data-design-text-token="title-md">Telefone e registro de chamadas</span>
                <span class="font-body text-body-sm text-on-surface-variant" data-design-text-token="body-sm">Avisa quando você liga ou recebe uma ligação.</span>
              </div>
            </div>
            <button type="button" role="switch" aria-checked="true" onclick="toggleSwitch(this)" class="relative inline-flex h-7 w-12 shrink-0 items-center rounded-full bg-primary-container p-1 transition-colors duration-state-change">
              <span class="inline-block h-5 w-5 translate-x-5 rounded-full bg-on-primary-container transition-transform duration-state-change"></span>
            </button>
          </label>

          <label class="flex items-center justify-between gap-gutter-md rounded-lg bg-surface-container border border-outline-variant p-gutter-lg cursor-pointer">
            <div class="flex items-center gap-gutter-md">
              <span class="material-symbols-outlined text-neon-blue text-title-lg" aria-hidden="true">chat</span>
              <div class="flex flex-col gap-gutter-xs">
                <span class="font-headline text-title-md text-on-surface" data-design-text-token="title-md">Leitura de alertas SMS e WhatsApp</span>
                <span class="font-body text-body-sm text-on-surface-variant" data-design-text-token="body-sm">Analisa notificações em busca de links e fraudes.</span>
              </div>
            </div>
            <button type="button" role="switch" aria-checked="true" onclick="toggleSwitch(this)" class="relative inline-flex h-7 w-12 shrink-0 items-center rounded-full bg-primary-container p-1 transition-colors duration-state-change">
              <span class="inline-block h-5 w-5 translate-x-5 rounded-full bg-on-primary-container transition-transform duration-state-change"></span>
            </button>
          </label>

          <label class="flex items-center justify-between gap-gutter-md rounded-lg bg-surface-container border border-outline-variant p-gutter-lg cursor-pointer">
            <div class="flex items-center gap-gutter-md">
              <span class="material-symbols-outlined text-neon-blue text-title-lg" aria-hidden="true">layers</span>
              <div class="flex flex-col gap-gutter-xs">
                <span class="font-headline text-title-md text-on-surface" data-design-text-token="title-md">Exibir sobre outros apps</span>
                <span class="font-body text-body-sm text-on-surface-variant" data-design-text-token="body-sm">Mostra o card de risco acima da tela de chamada.</span>
              </div>
            </div>
            <button type="button" role="switch" aria-checked="true" onclick="toggleSwitch(this)" class="relative inline-flex h-7 w-12 shrink-0 items-center rounded-full bg-primary-container p-1 transition-colors duration-state-change">
              <span class="inline-block h-5 w-5 translate-x-5 rounded-full bg-on-primary-container transition-transform duration-state-change"></span>
            </button>
          </label>
        </div>
      </section>

      <!-- STEP 3: Texto de consentimento -->
      <section id="step-3" class="flex flex-col gap-gutter-lg" hidden>
        <div class="flex flex-col gap-gutter-xs">
          <h1 class="font-headline text-headline-lg text-on-surface text-balance" data-design-text-token="headline-lg">Privacidade e consentimento</h1>
          <p class="font-body text-body-md text-on-surface-variant text-pretty" data-design-text-token="body-md">
            Leia como o VORTEX IA protege seus dados antes de ativar a verificação automática.
          </p>
        </div>

        <article class="rounded-lg bg-surface-container border border-outline-variant p-gutter-lg flex flex-col gap-gutter-md">
          <div class="flex items-center gap-gutter-sm">
            <span class="material-symbols-outlined text-neon-blue text-title-lg" aria-hidden="true">verified_user</span>
            <h2 class="font-headline text-title-md text-on-surface" data-design-text-token="title-md">Termo de Consentimento LGPD</h2>
          </div>
          <p class="font-body text-body-md text-on-surface-variant text-pretty" data-design-text-token="body-md">
            Ao ativar o VORTEX IA, você autoriza o processamento local e criptografado de metadados de chamadas, notificações de SMS e mensagens do WhatsApp exclusivamente para identificar padrões de fraude.
          </p>
          <p class="font-body text-body-sm text-on-surface-variant text-pretty" data-design-text-token="body-sm">
            Suas conversas pessoais não são armazenadas nem compartilhadas com terceiros. Você pode revogar qualquer permissão a qualquer momento nas configurações do Android.
          </p>
        </article>

        <label class="flex items-start gap-gutter-md rounded-lg bg-surface-container-low border border-outline-variant p-gutter-lg cursor-pointer">
          <input id="consent-check" type="checkbox" checked class="mt-0.5 h-5 w-5 rounded-sm border-outline bg-surface-container-highest text-neon-blue focus:ring-primary">
          <span class="font-body text-body-md text-on-surface" data-design-text-token="body-md">
            Li e concordo com a Política de Privacidade e autorizo a análise em tempo real contra golpes.
          </span>
        </label>
      </section>

    </main>

    <!-- Footer Actions -->
    <footer class="flex flex-col gap-gutter-sm">
      <div class="flex items-center gap-gutter-md">
        <button id="btn-back" type="button" onclick="prevStep()" hidden class="px-gutter-xl py-gutter-md rounded-full bg-surface-container-high text-secondary border border-outline-variant font-label text-label-lg">
          <span data-design-text-token="label-lg">Voltar</span>
        </button>
        <button id="btn-next" type="button" onclick="nextStep()" class="flex-1 inline-flex items-center justify-center gap-gutter-sm px-gutter-xl py-gutter-md rounded-full bg-primary-container text-on-primary-container font-label text-label-lg transition-transform duration-state-change active:scale-95">
          <span id="btn-next-label" data-design-text-token="label-lg">Continuar</span>
          <span class="material-symbols-outlined text-title-md" aria-hidden="true">arrow_forward</span>
        </button>
      </div>
      <div class="flex items-center justify-center gap-gutter-sm pt-gutter-xs">
        <button type="button" onclick="goToStep(1)" class="font-label text-label-md text-outline hover:text-on-surface px-gutter-sm py-gutter-xs" data-design-text-token="label-md">1</button>
        <button type="button" onclick="goToStep(2)" class="font-label text-label-md text-outline hover:text-on-surface px-gutter-sm py-gutter-xs" data-design-text-token="label-md">2</button>
        <button type="button" onclick="goToStep(3)" class="font-label text-label-md text-outline hover:text-on-surface px-gutter-sm py-gutter-xs" data-design-text-token="label-md">3</button>
      </div>
    </footer>

  </div>

  <script>
    let currentStep = 1;
    function goToStep(step) {
      currentStep = step;
      [1, 2, 3].forEach(i => {
        document.getElementById('step-' + i).hidden = (i !== step);
        const bar = document.getElementById('bar-' + i);
        bar.className = i <= step
          ? 'h-1.5 rounded-full bg-primary-container'
          : 'h-1.5 rounded-full bg-surface-container-highest';
      });
      document.getElementById('step-counter').textContent = 'Passo ' + step + ' de 3';
      document.getElementById('btn-back').hidden = (step === 1);
      document.getElementById('btn-next-label').textContent = step === 3 ? 'Permitir e ativar escudo' : 'Continuar';
    }
    function nextStep() {
      if (currentStep < 3) goToStep(currentStep + 1);
    }
    function prevStep() {
      if (currentStep > 1) goToStep(currentStep - 1);
    }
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


<script>window.__screen="onboarding";</script>
<script>
(function(){
var A=window.Android;if(!A)return;
var S=window.__screen;
function esc(s){return String(s==null?'':s).replace(/[&<>"]/g,function(c){return {'&':'&amp;','<':'&lt;','>':'&gt;','"':'&quot;'}[c];});}
function two(n){return (n<10?'0':'')+n;}
function hhmm(t){var d=new Date(t);return two(d.getHours())+':'+two(d.getMinutes());}
function dayKey(t){var d=new Date(t);return d.getFullYear()+'-'+d.getMonth()+'-'+d.getDate();}
function dayLabel(t){var n=Date.now();if(dayKey(t)===dayKey(n))return 'Hoje';if(dayKey(t)===dayKey(n-86400000))return 'Ontem';var d=new Date(t);return two(d.getDate())+'/'+two(d.getMonth()+1);}
function dur(s){s=parseInt(s,10)||0;return two(Math.floor(s/60))+':'+two(s%60);}
var EV=[];try{EV=JSON.parse(A.events());}catch(e){}
var SEL={};try{SEL=JSON.parse(A.selected());}catch(e){}
var R={seguro:{k:'safe',label:'Seguro'},desconhecido:{k:'warning',label:'Desconhecido'},suspeito:{k:'error',label:'Suspeito'}};
function rk(e){return R[e&&e.risk]||R.desconhecido;}
var ICON={recebida:'call_received',feita:'call_made',perdida:'call_missed',sms_recebido:'sms',sms_enviado:'sms',whatsapp:'chat'};
function nm(e){return e.name||e.number||'Número oculto';}
function ttl(e){
 if(e.type==='perdida')return 'Perdida: '+nm(e);
 if(e.type==='feita')return 'Para '+nm(e);
 if(e.type==='recebida')return 'De '+nm(e);
 if(e.type==='sms_enviado')return 'SMS para '+nm(e);
 if(e.type==='sms_recebido')return 'SMS de '+nm(e);
 return 'WhatsApp: '+nm(e);
}
function sub(e){var n=(e.number&&e.number!==e.name)?e.number+' • ':'';return n+hhmm(e.t);}
function recolor(el,k){el.className=el.className.replace(/bg-(safe|warning|error)-container/g,'bg-'+k+'-container').replace(/text-on-(safe|warning|error)-container/g,'text-on-'+k+'-container');}
function hide(el){if(el)el.style.display='none';}
function setText(root,test,val){var els=root.querySelectorAll('span,h2,p');for(var i=0;i<els.length;i++){if(els[i].children.length===0&&test(els[i].textContent.trim())){els[i].textContent=val;return els[i];}}return null;}
function eq(s){return function(t){return t===s;};}
function starts(s){return function(t){return t.indexOf(s)===0;};}
var EMPTY='<li class="p-gutter-lg font-body text-body-md text-on-surface-variant">Nenhum evento registrado ainda. Faça ou receba uma ligação, ou receba um SMS, para aparecer aqui.</li>';
function item(e,i){
 var r=rk(e);var box='bg-'+r.k+'-container text-on-'+r.k+'-container';
 return '<li data-i="'+i+'" data-channel="'+esc(e.channel)+'" class="history-item p-gutter-lg flex items-center justify-between gap-gutter-md cursor-pointer">'+
 '<div class="flex items-center gap-gutter-md min-w-0"><div class="w-10 h-10 rounded-full '+box+' flex items-center justify-center shrink-0"><span class="material-symbols-outlined text-title-md">'+(ICON[e.type]||'chat')+'</span></div>'+
 '<div class="flex flex-col gap-gutter-xs min-w-0"><span class="font-headline text-title-md text-on-surface">'+esc(ttl(e))+'</span><span class="font-mono text-mono-sm text-on-surface-variant tabular-nums">'+esc(sub(e))+'</span></div></div>'+
 '<span class="px-gutter-sm py-gutter-xs rounded-full '+box+' font-label text-label-md shrink-0">'+r.label+'</span></li>';
}
function go(e){
 A.select(JSON.stringify(e));
 if(e.type==='recebida')A.nav('chegando');
 else if(e.type==='feita')A.nav('realizada');
 else if(e.type==='perdida')A.nav('resumo');
 else A.nav('mensagem');
}
function bindItems(root){
 var lis=root.querySelectorAll('li[data-i]');
 for(var i=0;i<lis.length;i++){(function(li){li.addEventListener('click',function(){go(EV[parseInt(li.getAttribute('data-i'),10)]);});})(lis[i]);}
}
function addBack(footer){
 if(!footer)return;
 footer.innerHTML='<button type="button" class="w-full py-gutter-lg rounded-full bg-primary-container text-on-primary-container font-label text-label-md">Voltar ao histórico</button>';
 footer.querySelector('button').addEventListener('click',function(){A.nav('historico');});
}
function callReason(e){
 if(e.risk==='seguro')return 'Contato salvo na sua agenda.';
 if(e.risk==='suspeito')return 'Número está na sua lista de números suspeitos.';
 return 'Número fora da sua lista de contatos.';
}
function msgReason(e){
 if(e.risk==='seguro')return 'Remetente salvo na sua agenda.';
 if(e.risk==='suspeito')return 'Remetente está na sua lista de números suspeitos.';
 return 'Remetente fora da sua lista de contatos. Confira antes de responder ou enviar dinheiro.';
}

/* Navegação comum */
var navs=document.querySelectorAll('nav a');
for(var n=0;n<navs.length;n++){(function(a){a.addEventListener('click',function(ev){ev.preventDefault();A.nav((a.getAttribute('href')||'').replace('#',''));});})(navs[n]);}
var backs=document.querySelectorAll('button[aria-label="Voltar"]');
for(var b=0;b<backs.length;b++){backs[b].addEventListener('click',function(){A.nav('historico');});}

if(S==='painel'){
 var now=Date.now(),d30=now-30*86400000;
 var susp=EV.filter(function(e){return e.risk==='suspeito'&&e.t>d30;}).length;
 var calls=EV.filter(function(e){return e.channel==='ligacao';});
 var hoje=dayKey(now);
 var fora=calls.filter(function(e){return dayKey(e.t)===hoje&&e.risk!=='seguro';}).length;
 var arts=document.querySelectorAll('main article');
 if(arts.length>=2){
  var a0=arts[0].children,a1=arts[1].children;
  a0[0].textContent='Alertas suspeitos';a0[1].textContent=susp;a0[2].textContent='Últimos 30 dias';
  a1[0].textContent='Ligações registradas';a1[1].textContent=calls.length;a1[2].textContent=fora+' fora da agenda hoje';
 }
 var ul=document.querySelector('main ul');
 if(ul){ul.innerHTML=EV.length?EV.slice(0,5).map(function(e,i){return item(e,i);}).join(''):EMPTY;bindItems(ul);}
 var sp=document.querySelectorAll('main span');
 for(var s1=0;s1<sp.length;s1++){if(sp[s1].textContent.trim()==='Ver todos'){sp[s1].style.cursor='pointer';sp[s1].addEventListener('click',function(){A.nav('historico');});}}
}

if(S==='historico'){
 var mainH=document.querySelector('main');
 var secs=mainH.querySelectorAll('section');for(var q=0;q<secs.length;q++){secs[q].remove();}
 var box=document.createElement('div');box.className='flex flex-col gap-gutter-xl';mainH.appendChild(box);
 if(!EV.length){box.innerHTML='<p class="font-body text-body-md text-on-surface-variant">Nenhum evento registrado ainda. Faça ou receba uma ligação, ou receba um SMS, para aparecer aqui.</p>';}
 else{
  var groups=[],map={};
  EV.forEach(function(e,i){var k=dayKey(e.t);if(!map[k]){map[k]={label:dayLabel(e.t),items:[]};groups.push(map[k]);}map[k].items.push(item(e,i));});
  box.innerHTML=groups.map(function(g){return '<section class="flex flex-col gap-gutter-md"><h2 class="font-label text-label-md text-secondary uppercase tracking-wider">'+g.label+'</h2><ul class="rounded-lg bg-surface-container border border-outline-variant divide-y divide-outline-variant">'+g.items.join('')+'</ul></section>';}).join('');
  bindItems(box);
 }
}

if(S==='resumo'){
 var mainR=document.querySelector('main');
 var arR=mainR.querySelectorAll('article');
 var tM=arR[0].cloneNode(true),tF=arR[1].cloneNode(true);
 mainR.innerHTML='';
 var callsR=EV.filter(function(e){return e.channel==='ligacao';});
 if(!callsR.length){mainR.innerHTML='<p class="font-body text-body-md text-on-surface-variant">Nenhuma ligação registrada ainda.</p>';}
 callsR.slice(0,30).forEach(function(e){
  var a=(e.type==='perdida'?tM:tF).cloneNode(true);
  var r=rk(e);
  var h=a.querySelector('h2');if(h)h.textContent=nm(e);
  setText(a,starts('+55'),e.number||'Número oculto');
  var bd=setText(a,function(t){return t==='Seguro'||t==='Desconhecido'||t==='Suspeito';},r.label);if(bd)recolor(bd,r.k);
  if(e.type==='perdida'){setText(a,eq('14:18'),hhmm(e.t));}
  else{
   setText(a,eq('Ligação encerrada'),e.type==='feita'?'Ligação feita':'Ligação recebida');
   setText(a,eq('13:45'),hhmm(e.t));
   setText(a,eq('02:18'),dur(e.extra));
  }
  var bt=a.querySelectorAll('button');
  for(var z=0;z<bt.length;z++){(function(btn){
   var t=btn.textContent;
   if(t.indexOf('Ligar de volta')>=0)btn.addEventListener('click',function(){A.callBack(e.number||'');});
   if(t.indexOf('Enviar SMS')>=0)btn.addEventListener('click',function(){A.sms(e.number||'');});
  })(bt[z]);}
  mainR.appendChild(a);
 });
}

if(S==='mensagem'){
 var m=SEL,rm=rk(m);
 var hdr=document.querySelector('header');
 setText(hdr,starts('WhatsApp'),(m.channel==='sms'?'SMS':'WhatsApp')+' • '+(m.number||nm(m)));
 var st=hdr.querySelector('[role=status]');
 if(st){recolor(st,rm.k);var ls=st.querySelectorAll('span');ls[ls.length-1].textContent='Risco '+rm.label;}
 var mainM=document.querySelector('main');var sc=mainM.querySelectorAll('section');
 setText(sc[0],eq('Texto da mensagem interceptada'),'Mensagem analisada');
 setText(sc[0],eq('13:15'),hhmm(m.t));
 var pm=sc[0].querySelector('article p');if(pm)pm.textContent=m.extra||'(texto não disponível)';
 var tg=sc[0].querySelector('article > div');hide(tg);
 var c=sc[1].children;c[0].lastElementChild.textContent=rm.label;hide(c[1]);c[2].textContent=msgReason(m);
 var fb=document.querySelectorAll('footer button');
 for(var f=0;f<fb.length;f++){(function(btn){var t=btn.textContent;if(t.indexOf('Ignorar')>=0)btn.addEventListener('click',function(){A.nav('historico');});if(t.indexOf('Bloquear')>=0)hide(btn);})(fb[f]);}
}

if(S==='chegando'){
 var ce=SEL,key=ce.risk||'desconhecido';
 var cls={seguro:['bg-safe-container text-on-safe-container','verified_user'],desconhecido:['bg-warning-container text-on-warning-container','help'],suspeito:['bg-error-container text-on-error-container','gpp_maybe']}[key]||['bg-warning-container text-on-warning-container','help'];
 document.getElementById('risk-badge').className='inline-flex items-center gap-gutter-xs px-gutter-md py-gutter-xs rounded-full '+cls[0];
 document.getElementById('risk-icon').textContent=cls[1];
 document.getElementById('risk-label').textContent=rk(ce).label;
 document.getElementById('caller-title').textContent='Ligação recebida de '+nm(ce);
 document.getElementById('caller-number').textContent=ce.number||'Número oculto';
 document.getElementById('caller-reason').textContent=callReason(ce);
 hide(document.querySelector('[role=group]'));
 setText(document,eq('Aviso por voz e vibração ativos'),'Atendida às '+hhmm(ce.t)+' • duração '+dur(ce.extra));
 hide(setText(document,starts('São Paulo'),''));
 addBack(document.querySelector('footer'));
}

if(S==='realizada'){
 var re=SEL,rr=rk(re);
 var h1=document.querySelector('main h1');if(h1)h1.textContent='Você ligou para '+nm(re);
 setText(document,starts('+55'),re.number||'Número oculto');
 var tm=document.getElementById('call-timer');if(tm){tm.id='dur';tm.textContent=dur(re.extra);}
 setText(document,eq('Duração em tempo real'),'Duração da ligação');
 var bs=document.querySelector('header [role=status]');
 if(bs){recolor(bs,rr.k);var ss=bs.querySelectorAll('span');ss[ss.length-1].textContent=rr.label;}
 setText(document,eq('Chamada monitorada'),'Ligação feita');
 setText(document,starts('Proteção ativa'),'Hoje às '+hhmm(re.t));
 var mb=document.querySelectorAll('main button');for(var x=0;x<mb.length;x++){hide(mb[x].parentElement);}
 addBack(document.querySelector('footer'));
}

if(S==='ajustes'){
 var keys=['voz','som','vibracao','visual','ligacoes','sms','whatsapp'];
 var sw=document.querySelectorAll('button[role=switch]');
 for(var w=0;w<sw.length;w++){(function(btn,k){
  if(!k)return;
  var want=A.getPref(k);var cur=btn.getAttribute('aria-checked')==='true';
  if(want!==cur){toggleSwitch(btn);}
  btn.addEventListener('click',function(){A.setPref(k,btn.getAttribute('aria-checked')==='true');});
 })(sw[w],keys[w]);}
}

if(S==='onboarding'){
 var s2=document.querySelectorAll('#step-2 button[role=switch]');
 if(s2[0])s2[0].addEventListener('click',function(){A.permissoes();});
 if(s2[1])s2[1].addEventListener('click',function(){A.acessoNotificacoes();});
 window.nextStep=function(){
  if(currentStep<3){goToStep(currentStep+1);return;}
  var ck=document.getElementById('consent-check');if(ck&&!ck.checked)return;
  A.permissoes();A.iniciar();A.concluir();
 };
}
})();

</script>
</body></html>"""

    const val PAINEL = """<!DOCTYPE html><html lang="pt-BR"><head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Painel Principal — VORTEX IA</title>
  <script src="https://cdn.tailwindcss.com?plugins=forms,container-queries"></script>
  <script id="tailwind-config">/** @type {import('tailwindcss').Config} */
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
        'on-tertiary': '#492900',
        'tertiary-container': '#683D00',
        'on-tertiary-container': '#FFDCBC',
        'error': '#FFB3B6',
        'on-error': '#68001A',
        'error-container': '#920028',
        'on-error-container': '#FFDADA',
        'safe': '#28E289',
        'on-safe': '#00391D',
        'safe-container': '#00522D',
        'on-safe-container': '#59FFA4',
        'warning': '#FFBA4B',
        'on-warning': '#442B00',
        'warning-container': '#624000',
        'on-warning-container': '#FFDDB1',
        'background': '#0B0E14',
        'on-background': '#E1E2EB',
        'surface': '#10131A',
        'surface-dim': '#0B0E14',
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
        'inverse-surface': '#E1E2EB',
        'inverse-on-surface': '#191C22',
        'inverse-primary': '#006591',
        'shadow': '#000000',
        'scrim': '#000000',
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
        'display-lg': ['40px', { lineHeight: '46px', letterSpacing: '-0.5px', fontWeight: '700' }],
        'display-lg-mobile': ['32px', { lineHeight: '38px', letterSpacing: '-0.25px', fontWeight: '700' }],
        'headline-lg': ['28px', { lineHeight: '34px', letterSpacing: '-0.25px', fontWeight: '700' }],
        'headline-md': ['22px', { lineHeight: '28px', letterSpacing: '0px', fontWeight: '600' }],
        'title-lg': ['18px', { lineHeight: '24px', letterSpacing: '0px', fontWeight: '600' }],
        'title-md': ['16px', { lineHeight: '22px', letterSpacing: '0.1px', fontWeight: '600' }],
        'body-lg': ['16px', { lineHeight: '24px', letterSpacing: '0px', fontWeight: '400' }],
        'body-md': ['14px', { lineHeight: '20px', letterSpacing: '0.1px', fontWeight: '400' }],
        'body-sm': ['12px', { lineHeight: '16px', letterSpacing: '0.2px', fontWeight: '400' }],
        'label-lg': ['14px', { lineHeight: '20px', letterSpacing: '0.2px', fontWeight: '600' }],
        'label-md': ['12px', { lineHeight: '16px', letterSpacing: '0.4px', fontWeight: '600' }],
        'label-sm': ['11px', { lineHeight: '14px', letterSpacing: '0.5px', fontWeight: '600' }],
        'mono-lg': ['24px', { lineHeight: '30px', letterSpacing: '-0.2px', fontWeight: '600' }],
        'mono-md': ['14px', { lineHeight: '20px', letterSpacing: '0px', fontWeight: '500' }],
        'mono-sm': ['12px', { lineHeight: '16px', letterSpacing: '0.2px', fontWeight: '500' }],
      },
      transitionDuration: {
        'state-change': '100ms',
        'alert-enter': '220ms',
        'alert-exit': '150ms',
      },
      transitionDelay: {
        'state-change': '0ms',
        'alert-enter': '0ms',
        'alert-exit': '0ms',
      },
      transitionTimingFunction: {
        'state-change': 'ease-out',
        'alert-enter': 'cubic-bezier(0.2, 0, 0, 1)',
        'alert-exit': 'cubic-bezier(0.3, 0, 1, 1)',
      },
    },
  },
};
if (typeof module !== 'undefined') module.exports = globalThis.tailwind.config;
</script>
  <link href="https://fonts.googleapis.com/css2?family=Albert+Sans:wght@500;600;700&amp;family=Commissioner:wght@400;500;600&amp;family=Spline+Sans+Mono:wght@500;600&amp;display=swap" rel="stylesheet">
  <link href="https://fonts.googleapis.com/css2?family=Material+Symbols+Outlined:wght,FILL@100..700,0..1&amp;display=block" rel="stylesheet">
  <style>
    .material-symbols-outlined, .material-symbols-rounded, .material-symbols-sharp, .material-icons {
      display: inline-block; width: 1em; height: 1em; line-height: 1 !important;
      box-sizing: content-box; overflow: hidden; white-space: nowrap; direction: ltr; vertical-align: middle;
    }
    [hidden] { display: none !important; }
  </style>
</head>
<body class="bg-background text-on-background font-body antialiased">
  <div class="min-h-[884px] max-w-md mx-auto bg-background flex flex-col justify-between" data-stitch-vh="min-h-[884px]===min-h-screen">

    <!-- Shared App Header -->
    <header class="sticky top-0 z-20 bg-surface-container-lowest border-b border-outline-variant px-page-margin py-gutter-lg flex items-center justify-between">
      <div class="flex items-center gap-gutter-sm">
        <svg width="32" height="32" viewBox="0 0 64 64" fill="none" aria-hidden="true">
          <path d="M32 6C46.36 6 58 17.64 58 32C58 46.36 46.36 58 32 58C17.64 58 6 46.36 6 32C6 21.8 11.88 12.97 20.43 8.72" stroke="#00B4FF" stroke-width="2.5" stroke-linecap="round"></path>
          <path d="M32 13C42.49 13 51 21.51 51 32C51 42.49 42.49 51 32 51C23.5 51 16.3 45.41 13.88 37.7" stroke="#89CEFF" stroke-width="1.8" stroke-linecap="round" stroke-dasharray="4 3"></path>
          <path d="M21 20L32 45L43 20H36.5L32 31.5L27.5 20H21Z" fill="#07090D" stroke="#00B4FF" stroke-width="2.2" stroke-linejoin="round"></path>
        </svg>
        <span class="font-headline text-title-lg text-on-surface" data-design-text-token="title-lg">VORTEX IA</span>
      </div>
      <span class="inline-flex items-center gap-gutter-xs px-gutter-md py-gutter-xs rounded-full bg-safe-container text-on-safe-container" role="status">
        <span class="w-2 h-2 rounded-full bg-safe"></span>
        <span class="font-label text-label-md" data-design-text-token="label-md">Monitorando</span>
      </span>
    </header>

    <!-- Main Dashboard Content -->
    <main class="flex-1 px-page-margin py-gutter-xl flex flex-col gap-gutter-xl pb-24">

      <!-- Big Shield Hero -->
      <section class="rounded-xl bg-surface-container-low border border-outline-variant p-gutter-xl flex flex-col items-center text-center gap-gutter-lg">
        <div class="relative w-36 h-36 rounded-full bg-surface-container-lowest border-2 border-neon-blue flex items-center justify-center">
          <svg width="96" height="96" viewBox="0 0 80 80" fill="none" aria-hidden="true">
            <path d="M40 6L68 18V38C68 55.6 56.1 70.9 40 75C23.9 70.9 12 55.6 12 38V18L40 6Z" fill="#07090D" stroke="#00B4FF" stroke-width="2.5" stroke-linejoin="round"></path>
            <path d="M40 16C51.6 16 61 25.4 61 37C61 48.6 51.6 58 40 58C29.8 58 21.3 50.7 19.4 41" stroke="#BDC7D6" stroke-width="1.6" stroke-linecap="round" stroke-dasharray="4 3"></path>
            <path d="M29 28L40 53L51 28H45L40 39.5L35 28H29Z" fill="#07090D" stroke="#00B4FF" stroke-width="2.2" stroke-linejoin="round"></path>
          </svg>
        </div>

        <div class="flex flex-col gap-gutter-xs">
          <h1 class="font-headline text-display-lg-mobile text-on-surface" data-design-text-token="display-lg-mobile">Protegido</h1>
          <p class="font-body text-body-md text-on-surface-variant" data-design-text-token="body-md">
            Ligações, SMS e WhatsApp protegidos em tempo real
          </p>
        </div>

        <div class="w-full grid grid-cols-3 gap-gutter-sm pt-gutter-xs">
          <div class="rounded-DEFAULT bg-surface-container p-gutter-md border border-outline-variant flex flex-col items-center gap-gutter-xs">
            <span class="material-symbols-outlined text-neon-blue text-title-lg" aria-hidden="true">call</span>
            <span class="font-label text-label-md text-on-surface" data-design-text-token="label-md">Ligações</span>
          </div>
          <div class="rounded-DEFAULT bg-surface-container p-gutter-md border border-outline-variant flex flex-col items-center gap-gutter-xs">
            <span class="material-symbols-outlined text-neon-blue text-title-lg" aria-hidden="true">sms</span>
            <span class="font-label text-label-md text-on-surface" data-design-text-token="label-md">SMS</span>
          </div>
          <div class="rounded-DEFAULT bg-surface-container p-gutter-md border border-outline-variant flex flex-col items-center gap-gutter-xs">
            <span class="material-symbols-outlined text-neon-blue text-title-lg" aria-hidden="true">chat</span>
            <span class="font-label text-label-md text-on-surface" data-design-text-token="label-md">WhatsApp</span>
          </div>
        </div>
      </section>

      <!-- Blocked Scams Counter -->
      <section class="grid grid-cols-2 gap-gutter-md">
        <article data-component-id="card-elevated" data-component-type="card" data-component-variant="elevated" class="rounded-lg bg-surface-container border border-outline-variant p-gutter-lg flex flex-col gap-gutter-xs">
          <span class="font-label text-label-md text-secondary" data-design-text-token="label-md">Golpes bloqueados</span>
          <span class="font-mono text-mono-lg text-neon-blue tabular-nums" data-design-text-token="mono-lg">47</span>
          <span class="font-body text-body-sm text-on-surface-variant" data-design-text-token="body-sm">Últimos 30 dias</span>
        </article>

        <article data-component-id="card-elevated" data-component-type="card" data-component-variant="elevated" class="rounded-lg bg-surface-container border border-outline-variant p-gutter-lg flex flex-col gap-gutter-xs">
          <span class="font-label text-label-md text-secondary" data-design-text-token="label-md">Ligações analisadas</span>
          <span class="font-mono text-mono-lg text-on-surface tabular-nums" data-design-text-token="mono-lg">312</span>
          <span class="font-body text-body-sm text-on-surface-variant" data-design-text-token="body-sm">18 suspeitas hoje</span>
        </article>
      </section>

      <!-- Latest Alerts -->
      <section class="flex flex-col gap-gutter-md">
        <div class="flex items-center justify-between">
          <h2 class="font-headline text-title-lg text-on-surface" data-design-text-token="title-lg">Últimos alertas</h2>
          <span class="font-label text-label-md text-primary" data-design-text-token="label-md">Ver todos</span>
        </div>

        <ul data-component-id="list-two-line" data-component-type="list" data-component-variant="two-line" class="rounded-lg bg-surface-container border border-outline-variant divide-y divide-outline-variant">
          <li class="p-gutter-lg flex items-center justify-between gap-gutter-md">
            <div class="flex items-center gap-gutter-md min-w-0">
              <div class="w-10 h-10 rounded-full bg-error-container text-on-error-container flex items-center justify-center shrink-0">
                <span class="material-symbols-outlined text-title-md" aria-hidden="true">call</span>
              </div>
              <div class="flex flex-col gap-gutter-xs min-w-0">
                <span class="font-headline text-title-md text-on-surface" data-design-text-token="title-md">Central Falsa — Banco</span>
                <span class="font-mono text-mono-sm text-on-surface-variant tabular-nums" data-design-text-token="mono-sm">+55 (11) 4002-8922 • 14:32</span>
              </div>
            </div>
            <span class="px-gutter-sm py-gutter-xs rounded-full bg-error-container text-on-error-container font-label text-label-md shrink-0" data-design-text-token="label-md">Suspeito</span>
          </li>

          <li class="p-gutter-lg flex items-center justify-between gap-gutter-md">
            <div class="flex items-center gap-gutter-md min-w-0">
              <div class="w-10 h-10 rounded-full bg-error-container text-on-error-container flex items-center justify-center shrink-0">
                <span class="material-symbols-outlined text-title-md" aria-hidden="true">chat</span>
              </div>
              <div class="flex flex-col gap-gutter-xs min-w-0">
                <span class="font-headline text-title-md text-on-surface" data-design-text-token="title-md">WhatsApp: Novo número</span>
                <span class="font-mono text-mono-sm text-on-surface-variant tabular-nums" data-design-text-token="mono-sm">+55 (21) 99412-0811 • 13:15</span>
              </div>
            </div>
            <span class="px-gutter-sm py-gutter-xs rounded-full bg-error-container text-on-error-container font-label text-label-md shrink-0" data-design-text-token="label-md">Suspeito</span>
          </li>

          <li class="p-gutter-lg flex items-center justify-between gap-gutter-md">
            <div class="flex items-center gap-gutter-md min-w-0">
              <div class="w-10 h-10 rounded-full bg-warning-container text-on-warning-container flex items-center justify-center shrink-0">
                <span class="material-symbols-outlined text-title-md" aria-hidden="true">sms</span>
              </div>
              <div class="flex flex-col gap-gutter-xs min-w-0">
                <span class="font-headline text-title-md text-on-surface" data-design-text-token="title-md">SMS: Entrega pendente</span>
                <span class="font-mono text-mono-sm text-on-surface-variant tabular-nums" data-design-text-token="mono-sm">28490 • 11:08</span>
              </div>
            </div>
            <span class="px-gutter-sm py-gutter-xs rounded-full bg-warning-container text-on-warning-container font-label text-label-md shrink-0" data-design-text-token="label-md">Desconhecido</span>
          </li>
        </ul>
      </section>

    </main>

    <!-- Shared Bottom Navigation -->
    <nav aria-label="Navegação principal" class="fixed bottom-0 left-0 right-0 max-w-md mx-auto z-20 bg-surface-container-lowest border-t border-outline-variant px-gutter-lg py-gutter-sm grid grid-cols-3">
      <a href="#painel" aria-current="page" class="flex flex-col items-center justify-center gap-gutter-xs py-gutter-xs text-neon-blue">
        <span class="material-symbols-outlined text-title-lg" style="font-variation-settings: &#39;FILL&#39; 1;" aria-hidden="true">shield</span>
        <span class="font-label text-label-md" data-design-text-token="label-md">Painel</span>
      </a>
      <a href="#historico" class="flex flex-col items-center justify-center gap-gutter-xs py-gutter-xs text-on-surface-variant hover:text-on-surface">
        <span class="material-symbols-outlined text-title-lg" aria-hidden="true">history</span>
        <span class="font-label text-label-md" data-design-text-token="label-md">Histórico</span>
      </a>
      <a href="#ajustes" class="flex flex-col items-center justify-center gap-gutter-xs py-gutter-xs text-on-surface-variant hover:text-on-surface">
        <span class="material-symbols-outlined text-title-lg" aria-hidden="true">tune</span>
        <span class="font-label text-label-md" data-design-text-token="label-md">Ajustes</span>
      </a>
    </nav>

  </div>


<script>window.__screen="painel";</script>
<script>
(function(){
var A=window.Android;if(!A)return;
var S=window.__screen;
function esc(s){return String(s==null?'':s).replace(/[&<>"]/g,function(c){return {'&':'&amp;','<':'&lt;','>':'&gt;','"':'&quot;'}[c];});}
function two(n){return (n<10?'0':'')+n;}
function hhmm(t){var d=new Date(t);return two(d.getHours())+':'+two(d.getMinutes());}
function dayKey(t){var d=new Date(t);return d.getFullYear()+'-'+d.getMonth()+'-'+d.getDate();}
function dayLabel(t){var n=Date.now();if(dayKey(t)===dayKey(n))return 'Hoje';if(dayKey(t)===dayKey(n-86400000))return 'Ontem';var d=new Date(t);return two(d.getDate())+'/'+two(d.getMonth()+1);}
function dur(s){s=parseInt(s,10)||0;return two(Math.floor(s/60))+':'+two(s%60);}
var EV=[];try{EV=JSON.parse(A.events());}catch(e){}
var SEL={};try{SEL=JSON.parse(A.selected());}catch(e){}
var R={seguro:{k:'safe',label:'Seguro'},desconhecido:{k:'warning',label:'Desconhecido'},suspeito:{k:'error',label:'Suspeito'}};
function rk(e){return R[e&&e.risk]||R.desconhecido;}
var ICON={recebida:'call_received',feita:'call_made',perdida:'call_missed',sms_recebido:'sms',sms_enviado:'sms',whatsapp:'chat'};
function nm(e){return e.name||e.number||'Número oculto';}
function ttl(e){
 if(e.type==='perdida')return 'Perdida: '+nm(e);
 if(e.type==='feita')return 'Para '+nm(e);
 if(e.type==='recebida')return 'De '+nm(e);
 if(e.type==='sms_enviado')return 'SMS para '+nm(e);
 if(e.type==='sms_recebido')return 'SMS de '+nm(e);
 return 'WhatsApp: '+nm(e);
}
function sub(e){var n=(e.number&&e.number!==e.name)?e.number+' • ':'';return n+hhmm(e.t);}
function recolor(el,k){el.className=el.className.replace(/bg-(safe|warning|error)-container/g,'bg-'+k+'-container').replace(/text-on-(safe|warning|error)-container/g,'text-on-'+k+'-container');}
function hide(el){if(el)el.style.display='none';}
function setText(root,test,val){var els=root.querySelectorAll('span,h2,p');for(var i=0;i<els.length;i++){if(els[i].children.length===0&&test(els[i].textContent.trim())){els[i].textContent=val;return els[i];}}return null;}
function eq(s){return function(t){return t===s;};}
function starts(s){return function(t){return t.indexOf(s)===0;};}
var EMPTY='<li class="p-gutter-lg font-body text-body-md text-on-surface-variant">Nenhum evento registrado ainda. Faça ou receba uma ligação, ou receba um SMS, para aparecer aqui.</li>';
function item(e,i){
 var r=rk(e);var box='bg-'+r.k+'-container text-on-'+r.k+'-container';
 return '<li data-i="'+i+'" data-channel="'+esc(e.channel)+'" class="history-item p-gutter-lg flex items-center justify-between gap-gutter-md cursor-pointer">'+
 '<div class="flex items-center gap-gutter-md min-w-0"><div class="w-10 h-10 rounded-full '+box+' flex items-center justify-center shrink-0"><span class="material-symbols-outlined text-title-md">'+(ICON[e.type]||'chat')+'</span></div>'+
 '<div class="flex flex-col gap-gutter-xs min-w-0"><span class="font-headline text-title-md text-on-surface">'+esc(ttl(e))+'</span><span class="font-mono text-mono-sm text-on-surface-variant tabular-nums">'+esc(sub(e))+'</span></div></div>'+
 '<span class="px-gutter-sm py-gutter-xs rounded-full '+box+' font-label text-label-md shrink-0">'+r.label+'</span></li>';
}
function go(e){
 A.select(JSON.stringify(e));
 if(e.type==='recebida')A.nav('chegando');
 else if(e.type==='feita')A.nav('realizada');
 else if(e.type==='perdida')A.nav('resumo');
 else A.nav('mensagem');
}
function bindItems(root){
 var lis=root.querySelectorAll('li[data-i]');
 for(var i=0;i<lis.length;i++){(function(li){li.addEventListener('click',function(){go(EV[parseInt(li.getAttribute('data-i'),10)]);});})(lis[i]);}
}
function addBack(footer){
 if(!footer)return;
 footer.innerHTML='<button type="button" class="w-full py-gutter-lg rounded-full bg-primary-container text-on-primary-container font-label text-label-md">Voltar ao histórico</button>';
 footer.querySelector('button').addEventListener('click',function(){A.nav('historico');});
}
function callReason(e){
 if(e.risk==='seguro')return 'Contato salvo na sua agenda.';
 if(e.risk==='suspeito')return 'Número está na sua lista de números suspeitos.';
 return 'Número fora da sua lista de contatos.';
}
function msgReason(e){
 if(e.risk==='seguro')return 'Remetente salvo na sua agenda.';
 if(e.risk==='suspeito')return 'Remetente está na sua lista de números suspeitos.';
 return 'Remetente fora da sua lista de contatos. Confira antes de responder ou enviar dinheiro.';
}

/* Navegação comum */
var navs=document.querySelectorAll('nav a');
for(var n=0;n<navs.length;n++){(function(a){a.addEventListener('click',function(ev){ev.preventDefault();A.nav((a.getAttribute('href')||'').replace('#',''));});})(navs[n]);}
var backs=document.querySelectorAll('button[aria-label="Voltar"]');
for(var b=0;b<backs.length;b++){backs[b].addEventListener('click',function(){A.nav('historico');});}

if(S==='painel'){
 var now=Date.now(),d30=now-30*86400000;
 var susp=EV.filter(function(e){return e.risk==='suspeito'&&e.t>d30;}).length;
 var calls=EV.filter(function(e){return e.channel==='ligacao';});
 var hoje=dayKey(now);
 var fora=calls.filter(function(e){return dayKey(e.t)===hoje&&e.risk!=='seguro';}).length;
 var arts=document.querySelectorAll('main article');
 if(arts.length>=2){
  var a0=arts[0].children,a1=arts[1].children;
  a0[0].textContent='Alertas suspeitos';a0[1].textContent=susp;a0[2].textContent='Últimos 30 dias';
  a1[0].textContent='Ligações registradas';a1[1].textContent=calls.length;a1[2].textContent=fora+' fora da agenda hoje';
 }
 var ul=document.querySelector('main ul');
 if(ul){ul.innerHTML=EV.length?EV.slice(0,5).map(function(e,i){return item(e,i);}).join(''):EMPTY;bindItems(ul);}
 var sp=document.querySelectorAll('main span');
 for(var s1=0;s1<sp.length;s1++){if(sp[s1].textContent.trim()==='Ver todos'){sp[s1].style.cursor='pointer';sp[s1].addEventListener('click',function(){A.nav('historico');});}}
}

if(S==='historico'){
 var mainH=document.querySelector('main');
 var secs=mainH.querySelectorAll('section');for(var q=0;q<secs.length;q++){secs[q].remove();}
 var box=document.createElement('div');box.className='flex flex-col gap-gutter-xl';mainH.appendChild(box);
 if(!EV.length){box.innerHTML='<p class="font-body text-body-md text-on-surface-variant">Nenhum evento registrado ainda. Faça ou receba uma ligação, ou receba um SMS, para aparecer aqui.</p>';}
 else{
  var groups=[],map={};
  EV.forEach(function(e,i){var k=dayKey(e.t);if(!map[k]){map[k]={label:dayLabel(e.t),items:[]};groups.push(map[k]);}map[k].items.push(item(e,i));});
  box.innerHTML=groups.map(function(g){return '<section class="flex flex-col gap-gutter-md"><h2 class="font-label text-label-md text-secondary uppercase tracking-wider">'+g.label+'</h2><ul class="rounded-lg bg-surface-container border border-outline-variant divide-y divide-outline-variant">'+g.items.join('')+'</ul></section>';}).join('');
  bindItems(box);
 }
}

if(S==='resumo'){
 var mainR=document.querySelector('main');
 var arR=mainR.querySelectorAll('article');
 var tM=arR[0].cloneNode(true),tF=arR[1].cloneNode(true);
 mainR.innerHTML='';
 var callsR=EV.filter(function(e){return e.channel==='ligacao';});
 if(!callsR.length){mainR.innerHTML='<p class="font-body text-body-md text-on-surface-variant">Nenhuma ligação registrada ainda.</p>';}
 callsR.slice(0,30).forEach(function(e){
  var a=(e.type==='perdida'?tM:tF).cloneNode(true);
  var r=rk(e);
  var h=a.querySelector('h2');if(h)h.textContent=nm(e);
  setText(a,starts('+55'),e.number||'Número oculto');
  var bd=setText(a,function(t){return t==='Seguro'||t==='Desconhecido'||t==='Suspeito';},r.label);if(bd)recolor(bd,r.k);
  if(e.type==='perdida'){setText(a,eq('14:18'),hhmm(e.t));}
  else{
   setText(a,eq('Ligação encerrada'),e.type==='feita'?'Ligação feita':'Ligação recebida');
   setText(a,eq('13:45'),hhmm(e.t));
   setText(a,eq('02:18'),dur(e.extra));
  }
  var bt=a.querySelectorAll('button');
  for(var z=0;z<bt.length;z++){(function(btn){
   var t=btn.textContent;
   if(t.indexOf('Ligar de volta')>=0)btn.addEventListener('click',function(){A.callBack(e.number||'');});
   if(t.indexOf('Enviar SMS')>=0)btn.addEventListener('click',function(){A.sms(e.number||'');});
  })(bt[z]);}
  mainR.appendChild(a);
 });
}

if(S==='mensagem'){
 var m=SEL,rm=rk(m);
 var hdr=document.querySelector('header');
 setText(hdr,starts('WhatsApp'),(m.channel==='sms'?'SMS':'WhatsApp')+' • '+(m.number||nm(m)));
 var st=hdr.querySelector('[role=status]');
 if(st){recolor(st,rm.k);var ls=st.querySelectorAll('span');ls[ls.length-1].textContent='Risco '+rm.label;}
 var mainM=document.querySelector('main');var sc=mainM.querySelectorAll('section');
 setText(sc[0],eq('Texto da mensagem interceptada'),'Mensagem analisada');
 setText(sc[0],eq('13:15'),hhmm(m.t));
 var pm=sc[0].querySelector('article p');if(pm)pm.textContent=m.extra||'(texto não disponível)';
 var tg=sc[0].querySelector('article > div');hide(tg);
 var c=sc[1].children;c[0].lastElementChild.textContent=rm.label;hide(c[1]);c[2].textContent=msgReason(m);
 var fb=document.querySelectorAll('footer button');
 for(var f=0;f<fb.length;f++){(function(btn){var t=btn.textContent;if(t.indexOf('Ignorar')>=0)btn.addEventListener('click',function(){A.nav('historico');});if(t.indexOf('Bloquear')>=0)hide(btn);})(fb[f]);}
}

if(S==='chegando'){
 var ce=SEL,key=ce.risk||'desconhecido';
 var cls={seguro:['bg-safe-container text-on-safe-container','verified_user'],desconhecido:['bg-warning-container text-on-warning-container','help'],suspeito:['bg-error-container text-on-error-container','gpp_maybe']}[key]||['bg-warning-container text-on-warning-container','help'];
 document.getElementById('risk-badge').className='inline-flex items-center gap-gutter-xs px-gutter-md py-gutter-xs rounded-full '+cls[0];
 document.getElementById('risk-icon').textContent=cls[1];
 document.getElementById('risk-label').textContent=rk(ce).label;
 document.getElementById('caller-title').textContent='Ligação recebida de '+nm(ce);
 document.getElementById('caller-number').textContent=ce.number||'Número oculto';
 document.getElementById('caller-reason').textContent=callReason(ce);
 hide(document.querySelector('[role=group]'));
 setText(document,eq('Aviso por voz e vibração ativos'),'Atendida às '+hhmm(ce.t)+' • duração '+dur(ce.extra));
 hide(setText(document,starts('São Paulo'),''));
 addBack(document.querySelector('footer'));
}

if(S==='realizada'){
 var re=SEL,rr=rk(re);
 var h1=document.querySelector('main h1');if(h1)h1.textContent='Você ligou para '+nm(re);
 setText(document,starts('+55'),re.number||'Número oculto');
 var tm=document.getElementById('call-timer');if(tm){tm.id='dur';tm.textContent=dur(re.extra);}
 setText(document,eq('Duração em tempo real'),'Duração da ligação');
 var bs=document.querySelector('header [role=status]');
 if(bs){recolor(bs,rr.k);var ss=bs.querySelectorAll('span');ss[ss.length-1].textContent=rr.label;}
 setText(document,eq('Chamada monitorada'),'Ligação feita');
 setText(document,starts('Proteção ativa'),'Hoje às '+hhmm(re.t));
 var mb=document.querySelectorAll('main button');for(var x=0;x<mb.length;x++){hide(mb[x].parentElement);}
 addBack(document.querySelector('footer'));
}

if(S==='ajustes'){
 var keys=['voz','som','vibracao','visual','ligacoes','sms','whatsapp'];
 var sw=document.querySelectorAll('button[role=switch]');
 for(var w=0;w<sw.length;w++){(function(btn,k){
  if(!k)return;
  var want=A.getPref(k);var cur=btn.getAttribute('aria-checked')==='true';
  if(want!==cur){toggleSwitch(btn);}
  btn.addEventListener('click',function(){A.setPref(k,btn.getAttribute('aria-checked')==='true');});
 })(sw[w],keys[w]);}
}

if(S==='onboarding'){
 var s2=document.querySelectorAll('#step-2 button[role=switch]');
 if(s2[0])s2[0].addEventListener('click',function(){A.permissoes();});
 if(s2[1])s2[1].addEventListener('click',function(){A.acessoNotificacoes();});
 window.nextStep=function(){
  if(currentStep<3){goToStep(currentStep+1);return;}
  var ck=document.getElementById('consent-check');if(ck&&!ck.checked)return;
  A.permissoes();A.iniciar();A.concluir();
 };
}
})();

</script>
</body></html>"""

    const val CHEGANDO = """<!DOCTYPE html><html lang="pt-BR"><head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Ligação Chegando — VORTEX IA</title>
  <script src="https://cdn.tailwindcss.com?plugins=forms,container-queries"></script>
  <script id="tailwind-config">/** @type {import('tailwindcss').Config} */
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
        'on-tertiary': '#492900',
        'tertiary-container': '#683D00',
        'on-tertiary-container': '#FFDCBC',
        'error': '#FFB3B6',
        'on-error': '#68001A',
        'error-container': '#920028',
        'on-error-container': '#FFDADA',
        'safe': '#28E289',
        'on-safe': '#00391D',
        'safe-container': '#00522D',
        'on-safe-container': '#59FFA4',
        'warning': '#FFBA4B',
        'on-warning': '#442B00',
        'warning-container': '#624000',
        'on-warning-container': '#FFDDB1',
        'background': '#0B0E14',
        'on-background': '#E1E2EB',
        'surface': '#10131A',
        'surface-dim': '#0B0E14',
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
        'inverse-surface': '#E1E2EB',
        'inverse-on-surface': '#191C22',
        'inverse-primary': '#006591',
        'shadow': '#000000',
        'scrim': '#000000',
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
        'display-lg': ['40px', { lineHeight: '46px', letterSpacing: '-0.5px', fontWeight: '700' }],
        'display-lg-mobile': ['32px', { lineHeight: '38px', letterSpacing: '-0.25px', fontWeight: '700' }],
        'headline-lg': ['28px', { lineHeight: '34px', letterSpacing: '-0.25px', fontWeight: '700' }],
        'headline-md': ['22px', { lineHeight: '28px', letterSpacing: '0px', fontWeight: '600' }],
        'title-lg': ['18px', { lineHeight: '24px', letterSpacing: '0px', fontWeight: '600' }],
        'title-md': ['16px', { lineHeight: '22px', letterSpacing: '0.1px', fontWeight: '600' }],
        'body-lg': ['16px', { lineHeight: '24px', letterSpacing: '0px', fontWeight: '400' }],
        'body-md': ['14px', { lineHeight: '20px', letterSpacing: '0.1px', fontWeight: '400' }],
        'body-sm': ['12px', { lineHeight: '16px', letterSpacing: '0.2px', fontWeight: '400' }],
        'label-lg': ['14px', { lineHeight: '20px', letterSpacing: '0.2px', fontWeight: '600' }],
        'label-md': ['12px', { lineHeight: '16px', letterSpacing: '0.4px', fontWeight: '600' }],
        'label-sm': ['11px', { lineHeight: '14px', letterSpacing: '0.5px', fontWeight: '600' }],
        'mono-lg': ['24px', { lineHeight: '30px', letterSpacing: '-0.2px', fontWeight: '600' }],
        'mono-md': ['14px', { lineHeight: '20px', letterSpacing: '0px', fontWeight: '500' }],
        'mono-sm': ['12px', { lineHeight: '16px', letterSpacing: '0.2px', fontWeight: '500' }],
      },
      transitionDuration: {
        'state-change': '100ms',
        'alert-enter': '220ms',
        'alert-exit': '150ms',
      },
      transitionDelay: {
        'state-change': '0ms',
        'alert-enter': '0ms',
        'alert-exit': '0ms',
      },
      transitionTimingFunction: {
        'state-change': 'ease-out',
        'alert-enter': 'cubic-bezier(0.2, 0, 0, 1)',
        'alert-exit': 'cubic-bezier(0.3, 0, 1, 1)',
      },
    },
  },
};
if (typeof module !== 'undefined') module.exports = globalThis.tailwind.config;
</script>
  <link href="https://fonts.googleapis.com/css2?family=Albert+Sans:wght@500;600;700&amp;family=Commissioner:wght@400;500;600&amp;family=Spline+Sans+Mono:wght@500;600&amp;display=swap" rel="stylesheet">
  <link href="https://fonts.googleapis.com/css2?family=Material+Symbols+Outlined:wght,FILL@100..700,0..1&amp;display=block" rel="stylesheet">
  <style>
    .material-symbols-outlined, .material-symbols-rounded, .material-symbols-sharp, .material-icons {
      display: inline-block; width: 1em; height: 1em; line-height: 1 !important;
      box-sizing: content-box; overflow: hidden; white-space: nowrap; direction: ltr; vertical-align: middle;
    }
    [hidden] { display: none !important; }
  </style>
</head>
<body class="bg-background text-on-background font-body antialiased">
  <div class="min-h-[884px] max-w-md mx-auto bg-background flex flex-col justify-between px-page-margin py-gutter-xl gap-gutter-xl" data-stitch-vh="min-h-[884px]===min-h-screen">

    <!-- Top Floating Alert Card (VORTEX IA Overlay) -->
    <header class="flex flex-col gap-gutter-md">
      <article data-component-id="card-action" data-component-type="card" data-component-variant="action" class="rounded-xl bg-surface-container-high border border-neon-blue p-gutter-lg flex flex-col gap-gutter-lg">
        <div class="flex items-center justify-between gap-gutter-sm">
          <div class="flex items-center gap-gutter-sm">
            <div class="w-10 h-10 rounded-full bg-surface-container-lowest border border-neon-blue flex items-center justify-center text-neon-blue shrink-0">
              <span class="material-symbols-outlined text-title-lg" style="font-variation-settings: &#39;FILL&#39; 1;" aria-hidden="true">call</span>
            </div>
            <div class="flex flex-col">
              <span class="font-label text-label-md text-primary" data-design-text-token="label-md">VORTEX IA • Alerta ao vivo</span>
              <span class="font-body text-body-sm text-on-surface-variant" data-design-text-token="body-sm">Verificação instantânea</span>
            </div>
          </div>

          <!-- Risk Badge -->
          <span id="risk-badge" class="inline-flex items-center gap-gutter-xs px-gutter-md py-gutter-xs rounded-full bg-error-container text-on-error-container" role="status">
            <span id="risk-icon" class="material-symbols-outlined text-body-md" aria-hidden="true">gpp_maybe</span>
            <span id="risk-label" class="font-label text-label-md" data-design-text-token="label-md">Suspeito</span>
          </span>
        </div>

        <div class="flex flex-col gap-gutter-xs">
          <h1 id="caller-title" class="font-headline text-headline-md text-on-surface text-balance" data-design-text-token="headline-md">
            Ligação chegando de Central Falsa — Banco
          </h1>
          <p id="caller-number" class="font-mono text-mono-md text-secondary tabular-nums" data-design-text-token="mono-md">
            +55 (11) 4002-8922
          </p>
          <p id="caller-reason" class="font-body text-body-md text-on-surface-variant pt-gutter-xs text-pretty" data-design-text-token="body-md">
            Este número recebeu 142 denúncias de golpe de falsa central bancária nas últimas 24h.
          </p>
        </div>

        <!-- Risk State Preview Pills (Seguro / Desconhecido / Suspeito) -->
        <div class="flex flex-wrap items-center gap-gutter-xs pt-gutter-xs" role="group" aria-label="Simular nível de risco">
          <button type="button" onclick="setRisk(&#39;seguro&#39;)" class="py-gutter-xs px-gutter-md rounded-full bg-safe-container text-on-safe-container font-label text-label-md">
            <span data-design-text-token="label-md">Seguro</span>
          </button>
          <button type="button" onclick="setRisk(&#39;desconhecido&#39;)" class="py-gutter-xs px-gutter-md rounded-full bg-warning-container text-on-warning-container font-label text-label-md">
            <span data-design-text-token="label-md">Desconhecido</span>
          </button>
          <button type="button" onclick="setRisk(&#39;suspeito&#39;)" class="py-gutter-xs px-gutter-md rounded-full bg-error-container text-on-error-container font-label text-label-md">
            <span data-design-text-token="label-md">Suspeito</span>
          </button>
        </div>
      </article>
    </header>

    <!-- Center Caller Visual -->
    <main class="flex-1 flex flex-col items-center justify-center text-center gap-gutter-lg">
      <div class="w-28 h-28 rounded-full bg-surface-container border border-outline-variant flex items-center justify-center">
        <svg width="64" height="64" viewBox="0 0 64 64" fill="none" aria-hidden="true">
          <path d="M32 6C46.36 6 58 17.64 58 32C58 46.36 46.36 58 32 58C17.64 58 6 46.36 6 32C6 21.8 11.88 12.97 20.43 8.72" stroke="#00B4FF" stroke-width="2.5" stroke-linecap="round"></path>
          <path d="M21 20L32 45L43 20H36.5L32 31.5L27.5 20H21Z" fill="#07090D" stroke="#00B4FF" stroke-width="2.2" stroke-linejoin="round"></path>
        </svg>
      </div>
      <div class="flex flex-col gap-gutter-xs">
        <span class="font-label text-label-md text-on-surface-variant" data-design-text-token="label-md">Aviso por voz e vibração ativos</span>
        <span class="font-mono text-mono-sm text-outline tabular-nums" data-design-text-token="mono-sm">São Paulo, SP • Operadora não verificada</span>
      </div>
    </main>

    <!-- Bottom Call Action Buttons: Atender, Recusar, Bloquear -->
    <footer class="grid grid-cols-3 gap-gutter-md pb-gutter-md">
      <button type="button" class="flex flex-col items-center justify-center gap-gutter-sm py-gutter-lg px-gutter-sm rounded-xl bg-safe-container text-on-safe-container transition-transform duration-state-change active:scale-95">
        <span class="material-symbols-outlined text-headline-md" style="font-variation-settings: &#39;FILL&#39; 1;" aria-hidden="true">call</span>
        <span class="font-label text-label-lg" data-design-text-token="label-lg">Atender</span>
      </button>

      <button type="button" class="flex flex-col items-center justify-center gap-gutter-sm py-gutter-lg px-gutter-sm rounded-xl bg-surface-container-high text-secondary border border-outline-variant transition-transform duration-state-change active:scale-95">
        <span class="material-symbols-outlined text-headline-md" style="font-variation-settings: &#39;FILL&#39; 1;" aria-hidden="true">call_end</span>
        <span class="font-label text-label-lg" data-design-text-token="label-lg">Recusar</span>
      </button>

      <button type="button" class="flex flex-col items-center justify-center gap-gutter-sm py-gutter-lg px-gutter-sm rounded-xl bg-error-container text-on-error-container transition-transform duration-state-change active:scale-95">
        <span class="material-symbols-outlined text-headline-md" style="font-variation-settings: &#39;FILL&#39; 1;" aria-hidden="true">block</span>
        <span class="font-label text-label-lg" data-design-text-token="label-lg">Bloquear</span>
      </button>
    </footer>

  </div>

  <script>
    const states = {
      seguro: {
        badgeClass: 'inline-flex items-center gap-gutter-xs px-gutter-md py-gutter-xs rounded-full bg-safe-container text-on-safe-container',
        icon: 'verified_user',
        label: 'Seguro',
        title: 'Ligação chegando de Dra. Camila Mendes',
        number: '+55 (11) 98765-4321',
        reason: 'Contato salvo na sua agenda e autenticado pela operadora.'
      },
      desconhecido: {
        badgeClass: 'inline-flex items-center gap-gutter-xs px-gutter-md py-gutter-xs rounded-full bg-warning-container text-on-warning-container',
        icon: 'help',
        label: 'Desconhecido',
        title: 'Ligação chegando de Número não salvo',
        number: '+55 (11) 93410-7780',
        reason: 'Número sem histórico de golpes, mas fora da sua lista de contatos.'
      },
      suspeito: {
        badgeClass: 'inline-flex items-center gap-gutter-xs px-gutter-md py-gutter-xs rounded-full bg-error-container text-on-error-container',
        icon: 'gpp_maybe',
        label: 'Suspeito',
        title: 'Ligação chegando de Central Falsa — Banco',
        number: '+55 (11) 4002-8922',
        reason: 'Este número recebeu 142 denúncias de golpe de falsa central bancária nas últimas 24h.'
      }
    };
    function setRisk(key) {
      const s = states[key];
      document.getElementById('risk-badge').className = s.badgeClass;
      document.getElementById('risk-icon').textContent = s.icon;
      document.getElementById('risk-label').textContent = s.label;
      document.getElementById('caller-title').textContent = s.title;
      document.getElementById('caller-number').textContent = s.number;
      document.getElementById('caller-reason').textContent = s.reason;
    }
  </script>


<script>window.__screen="chegando";</script>
<script>
(function(){
var A=window.Android;if(!A)return;
var S=window.__screen;
function esc(s){return String(s==null?'':s).replace(/[&<>"]/g,function(c){return {'&':'&amp;','<':'&lt;','>':'&gt;','"':'&quot;'}[c];});}
function two(n){return (n<10?'0':'')+n;}
function hhmm(t){var d=new Date(t);return two(d.getHours())+':'+two(d.getMinutes());}
function dayKey(t){var d=new Date(t);return d.getFullYear()+'-'+d.getMonth()+'-'+d.getDate();}
function dayLabel(t){var n=Date.now();if(dayKey(t)===dayKey(n))return 'Hoje';if(dayKey(t)===dayKey(n-86400000))return 'Ontem';var d=new Date(t);return two(d.getDate())+'/'+two(d.getMonth()+1);}
function dur(s){s=parseInt(s,10)||0;return two(Math.floor(s/60))+':'+two(s%60);}
var EV=[];try{EV=JSON.parse(A.events());}catch(e){}
var SEL={};try{SEL=JSON.parse(A.selected());}catch(e){}
var R={seguro:{k:'safe',label:'Seguro'},desconhecido:{k:'warning',label:'Desconhecido'},suspeito:{k:'error',label:'Suspeito'}};
function rk(e){return R[e&&e.risk]||R.desconhecido;}
var ICON={recebida:'call_received',feita:'call_made',perdida:'call_missed',sms_recebido:'sms',sms_enviado:'sms',whatsapp:'chat'};
function nm(e){return e.name||e.number||'Número oculto';}
function ttl(e){
 if(e.type==='perdida')return 'Perdida: '+nm(e);
 if(e.type==='feita')return 'Para '+nm(e);
 if(e.type==='recebida')return 'De '+nm(e);
 if(e.type==='sms_enviado')return 'SMS para '+nm(e);
 if(e.type==='sms_recebido')return 'SMS de '+nm(e);
 return 'WhatsApp: '+nm(e);
}
function sub(e){var n=(e.number&&e.number!==e.name)?e.number+' • ':'';return n+hhmm(e.t);}
function recolor(el,k){el.className=el.className.replace(/bg-(safe|warning|error)-container/g,'bg-'+k+'-container').replace(/text-on-(safe|warning|error)-container/g,'text-on-'+k+'-container');}
function hide(el){if(el)el.style.display='none';}
function setText(root,test,val){var els=root.querySelectorAll('span,h2,p');for(var i=0;i<els.length;i++){if(els[i].children.length===0&&test(els[i].textContent.trim())){els[i].textContent=val;return els[i];}}return null;}
function eq(s){return function(t){return t===s;};}
function starts(s){return function(t){return t.indexOf(s)===0;};}
var EMPTY='<li class="p-gutter-lg font-body text-body-md text-on-surface-variant">Nenhum evento registrado ainda. Faça ou receba uma ligação, ou receba um SMS, para aparecer aqui.</li>';
function item(e,i){
 var r=rk(e);var box='bg-'+r.k+'-container text-on-'+r.k+'-container';
 return '<li data-i="'+i+'" data-channel="'+esc(e.channel)+'" class="history-item p-gutter-lg flex items-center justify-between gap-gutter-md cursor-pointer">'+
 '<div class="flex items-center gap-gutter-md min-w-0"><div class="w-10 h-10 rounded-full '+box+' flex items-center justify-center shrink-0"><span class="material-symbols-outlined text-title-md">'+(ICON[e.type]||'chat')+'</span></div>'+
 '<div class="flex flex-col gap-gutter-xs min-w-0"><span class="font-headline text-title-md text-on-surface">'+esc(ttl(e))+'</span><span class="font-mono text-mono-sm text-on-surface-variant tabular-nums">'+esc(sub(e))+'</span></div></div>'+
 '<span class="px-gutter-sm py-gutter-xs rounded-full '+box+' font-label text-label-md shrink-0">'+r.label+'</span></li>';
}
function go(e){
 A.select(JSON.stringify(e));
 if(e.type==='recebida')A.nav('chegando');
 else if(e.type==='feita')A.nav('realizada');
 else if(e.type==='perdida')A.nav('resumo');
 else A.nav('mensagem');
}
function bindItems(root){
 var lis=root.querySelectorAll('li[data-i]');
 for(var i=0;i<lis.length;i++){(function(li){li.addEventListener('click',function(){go(EV[parseInt(li.getAttribute('data-i'),10)]);});})(lis[i]);}
}
function addBack(footer){
 if(!footer)return;
 footer.innerHTML='<button type="button" class="w-full py-gutter-lg rounded-full bg-primary-container text-on-primary-container font-label text-label-md">Voltar ao histórico</button>';
 footer.querySelector('button').addEventListener('click',function(){A.nav('historico');});
}
function callReason(e){
 if(e.risk==='seguro')return 'Contato salvo na sua agenda.';
 if(e.risk==='suspeito')return 'Número está na sua lista de números suspeitos.';
 return 'Número fora da sua lista de contatos.';
}
function msgReason(e){
 if(e.risk==='seguro')return 'Remetente salvo na sua agenda.';
 if(e.risk==='suspeito')return 'Remetente está na sua lista de números suspeitos.';
 return 'Remetente fora da sua lista de contatos. Confira antes de responder ou enviar dinheiro.';
}

/* Navegação comum */
var navs=document.querySelectorAll('nav a');
for(var n=0;n<navs.length;n++){(function(a){a.addEventListener('click',function(ev){ev.preventDefault();A.nav((a.getAttribute('href')||'').replace('#',''));});})(navs[n]);}
var backs=document.querySelectorAll('button[aria-label="Voltar"]');
for(var b=0;b<backs.length;b++){backs[b].addEventListener('click',function(){A.nav('historico');});}

if(S==='painel'){
 var now=Date.now(),d30=now-30*86400000;
 var susp=EV.filter(function(e){return e.risk==='suspeito'&&e.t>d30;}).length;
 var calls=EV.filter(function(e){return e.channel==='ligacao';});
 var hoje=dayKey(now);
 var fora=calls.filter(function(e){return dayKey(e.t)===hoje&&e.risk!=='seguro';}).length;
 var arts=document.querySelectorAll('main article');
 if(arts.length>=2){
  var a0=arts[0].children,a1=arts[1].children;
  a0[0].textContent='Alertas suspeitos';a0[1].textContent=susp;a0[2].textContent='Últimos 30 dias';
  a1[0].textContent='Ligações registradas';a1[1].textContent=calls.length;a1[2].textContent=fora+' fora da agenda hoje';
 }
 var ul=document.querySelector('main ul');
 if(ul){ul.innerHTML=EV.length?EV.slice(0,5).map(function(e,i){return item(e,i);}).join(''):EMPTY;bindItems(ul);}
 var sp=document.querySelectorAll('main span');
 for(var s1=0;s1<sp.length;s1++){if(sp[s1].textContent.trim()==='Ver todos'){sp[s1].style.cursor='pointer';sp[s1].addEventListener('click',function(){A.nav('historico');});}}
}

if(S==='historico'){
 var mainH=document.querySelector('main');
 var secs=mainH.querySelectorAll('section');for(var q=0;q<secs.length;q++){secs[q].remove();}
 var box=document.createElement('div');box.className='flex flex-col gap-gutter-xl';mainH.appendChild(box);
 if(!EV.length){box.innerHTML='<p class="font-body text-body-md text-on-surface-variant">Nenhum evento registrado ainda. Faça ou receba uma ligação, ou receba um SMS, para aparecer aqui.</p>';}
 else{
  var groups=[],map={};
  EV.forEach(function(e,i){var k=dayKey(e.t);if(!map[k]){map[k]={label:dayLabel(e.t),items:[]};groups.push(map[k]);}map[k].items.push(item(e,i));});
  box.innerHTML=groups.map(function(g){return '<section class="flex flex-col gap-gutter-md"><h2 class="font-label text-label-md text-secondary uppercase tracking-wider">'+g.label+'</h2><ul class="rounded-lg bg-surface-container border border-outline-variant divide-y divide-outline-variant">'+g.items.join('')+'</ul></section>';}).join('');
  bindItems(box);
 }
}

if(S==='resumo'){
 var mainR=document.querySelector('main');
 var arR=mainR.querySelectorAll('article');
 var tM=arR[0].cloneNode(true),tF=arR[1].cloneNode(true);
 mainR.innerHTML='';
 var callsR=EV.filter(function(e){return e.channel==='ligacao';});
 if(!callsR.length){mainR.innerHTML='<p class="font-body text-body-md text-on-surface-variant">Nenhuma ligação registrada ainda.</p>';}
 callsR.slice(0,30).forEach(function(e){
  var a=(e.type==='perdida'?tM:tF).cloneNode(true);
  var r=rk(e);
  var h=a.querySelector('h2');if(h)h.textContent=nm(e);
  setText(a,starts('+55'),e.number||'Número oculto');
  var bd=setText(a,function(t){return t==='Seguro'||t==='Desconhecido'||t==='Suspeito';},r.label);if(bd)recolor(bd,r.k);
  if(e.type==='perdida'){setText(a,eq('14:18'),hhmm(e.t));}
  else{
   setText(a,eq('Ligação encerrada'),e.type==='feita'?'Ligação feita':'Ligação recebida');
   setText(a,eq('13:45'),hhmm(e.t));
   setText(a,eq('02:18'),dur(e.extra));
  }
  var bt=a.querySelectorAll('button');
  for(var z=0;z<bt.length;z++){(function(btn){
   var t=btn.textContent;
   if(t.indexOf('Ligar de volta')>=0)btn.addEventListener('click',function(){A.callBack(e.number||'');});
   if(t.indexOf('Enviar SMS')>=0)btn.addEventListener('click',function(){A.sms(e.number||'');});
  })(bt[z]);}
  mainR.appendChild(a);
 });
}

if(S==='mensagem'){
 var m=SEL,rm=rk(m);
 var hdr=document.querySelector('header');
 setText(hdr,starts('WhatsApp'),(m.channel==='sms'?'SMS':'WhatsApp')+' • '+(m.number||nm(m)));
 var st=hdr.querySelector('[role=status]');
 if(st){recolor(st,rm.k);var ls=st.querySelectorAll('span');ls[ls.length-1].textContent='Risco '+rm.label;}
 var mainM=document.querySelector('main');var sc=mainM.querySelectorAll('section');
 setText(sc[0],eq('Texto da mensagem interceptada'),'Mensagem analisada');
 setText(sc[0],eq('13:15'),hhmm(m.t));
 var pm=sc[0].querySelector('article p');if(pm)pm.textContent=m.extra||'(texto não disponível)';
 var tg=sc[0].querySelector('article > div');hide(tg);
 var c=sc[1].children;c[0].lastElementChild.textContent=rm.label;hide(c[1]);c[2].textContent=msgReason(m);
 var fb=document.querySelectorAll('footer button');
 for(var f=0;f<fb.length;f++){(function(btn){var t=btn.textContent;if(t.indexOf('Ignorar')>=0)btn.addEventListener('click',function(){A.nav('historico');});if(t.indexOf('Bloquear')>=0)hide(btn);})(fb[f]);}
}

if(S==='chegando'){
 var ce=SEL,key=ce.risk||'desconhecido';
 var cls={seguro:['bg-safe-container text-on-safe-container','verified_user'],desconhecido:['bg-warning-container text-on-warning-container','help'],suspeito:['bg-error-container text-on-error-container','gpp_maybe']}[key]||['bg-warning-container text-on-warning-container','help'];
 document.getElementById('risk-badge').className='inline-flex items-center gap-gutter-xs px-gutter-md py-gutter-xs rounded-full '+cls[0];
 document.getElementById('risk-icon').textContent=cls[1];
 document.getElementById('risk-label').textContent=rk(ce).label;
 document.getElementById('caller-title').textContent='Ligação recebida de '+nm(ce);
 document.getElementById('caller-number').textContent=ce.number||'Número oculto';
 document.getElementById('caller-reason').textContent=callReason(ce);
 hide(document.querySelector('[role=group]'));
 setText(document,eq('Aviso por voz e vibração ativos'),'Atendida às '+hhmm(ce.t)+' • duração '+dur(ce.extra));
 hide(setText(document,starts('São Paulo'),''));
 addBack(document.querySelector('footer'));
}

if(S==='realizada'){
 var re=SEL,rr=rk(re);
 var h1=document.querySelector('main h1');if(h1)h1.textContent='Você ligou para '+nm(re);
 setText(document,starts('+55'),re.number||'Número oculto');
 var tm=document.getElementById('call-timer');if(tm){tm.id='dur';tm.textContent=dur(re.extra);}
 setText(document,eq('Duração em tempo real'),'Duração da ligação');
 var bs=document.querySelector('header [role=status]');
 if(bs){recolor(bs,rr.k);var ss=bs.querySelectorAll('span');ss[ss.length-1].textContent=rr.label;}
 setText(document,eq('Chamada monitorada'),'Ligação feita');
 setText(document,starts('Proteção ativa'),'Hoje às '+hhmm(re.t));
 var mb=document.querySelectorAll('main button');for(var x=0;x<mb.length;x++){hide(mb[x].parentElement);}
 addBack(document.querySelector('footer'));
}

if(S==='ajustes'){
 var keys=['voz','som','vibracao','visual','ligacoes','sms','whatsapp'];
 var sw=document.querySelectorAll('button[role=switch]');
 for(var w=0;w<sw.length;w++){(function(btn,k){
  if(!k)return;
  var want=A.getPref(k);var cur=btn.getAttribute('aria-checked')==='true';
  if(want!==cur){toggleSwitch(btn);}
  btn.addEventListener('click',function(){A.setPref(k,btn.getAttribute('aria-checked')==='true');});
 })(sw[w],keys[w]);}
}

if(S==='onboarding'){
 var s2=document.querySelectorAll('#step-2 button[role=switch]');
 if(s2[0])s2[0].addEventListener('click',function(){A.permissoes();});
 if(s2[1])s2[1].addEventListener('click',function(){A.acessoNotificacoes();});
 window.nextStep=function(){
  if(currentStep<3){goToStep(currentStep+1);return;}
  var ck=document.getElementById('consent-check');if(ck&&!ck.checked)return;
  A.permissoes();A.iniciar();A.concluir();
 };
}
})();

</script>
</body></html>"""

    const val REALIZADA = """<!DOCTYPE html><html lang="pt-BR"><head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Ligação Realizada — VORTEX IA</title>
  <script src="https://cdn.tailwindcss.com?plugins=forms,container-queries"></script>
  <script id="tailwind-config">/** @type {import('tailwindcss').Config} */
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
        'on-tertiary': '#492900',
        'tertiary-container': '#683D00',
        'on-tertiary-container': '#FFDCBC',
        'error': '#FFB3B6',
        'on-error': '#68001A',
        'error-container': '#920028',
        'on-error-container': '#FFDADA',
        'safe': '#28E289',
        'on-safe': '#00391D',
        'safe-container': '#00522D',
        'on-safe-container': '#59FFA4',
        'warning': '#FFBA4B',
        'on-warning': '#442B00',
        'warning-container': '#624000',
        'on-warning-container': '#FFDDB1',
        'background': '#0B0E14',
        'on-background': '#E1E2EB',
        'surface': '#10131A',
        'surface-dim': '#0B0E14',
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
        'inverse-surface': '#E1E2EB',
        'inverse-on-surface': '#191C22',
        'inverse-primary': '#006591',
        'shadow': '#000000',
        'scrim': '#000000',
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
        'display-lg': ['40px', { lineHeight: '46px', letterSpacing: '-0.5px', fontWeight: '700' }],
        'display-lg-mobile': ['32px', { lineHeight: '38px', letterSpacing: '-0.25px', fontWeight: '700' }],
        'headline-lg': ['28px', { lineHeight: '34px', letterSpacing: '-0.25px', fontWeight: '700' }],
        'headline-md': ['22px', { lineHeight: '28px', letterSpacing: '0px', fontWeight: '600' }],
        'title-lg': ['18px', { lineHeight: '24px', letterSpacing: '0px', fontWeight: '600' }],
        'title-md': ['16px', { lineHeight: '22px', letterSpacing: '0.1px', fontWeight: '600' }],
        'body-lg': ['16px', { lineHeight: '24px', letterSpacing: '0px', fontWeight: '400' }],
        'body-md': ['14px', { lineHeight: '20px', letterSpacing: '0.1px', fontWeight: '400' }],
        'body-sm': ['12px', { lineHeight: '16px', letterSpacing: '0.2px', fontWeight: '400' }],
        'label-lg': ['14px', { lineHeight: '20px', letterSpacing: '0.2px', fontWeight: '600' }],
        'label-md': ['12px', { lineHeight: '16px', letterSpacing: '0.4px', fontWeight: '600' }],
        'label-sm': ['11px', { lineHeight: '14px', letterSpacing: '0.5px', fontWeight: '600' }],
        'mono-lg': ['24px', { lineHeight: '30px', letterSpacing: '-0.2px', fontWeight: '600' }],
        'mono-md': ['14px', { lineHeight: '20px', letterSpacing: '0px', fontWeight: '500' }],
        'mono-sm': ['12px', { lineHeight: '16px', letterSpacing: '0.2px', fontWeight: '500' }],
      },
      transitionDuration: {
        'state-change': '100ms',
        'alert-enter': '220ms',
        'alert-exit': '150ms',
      },
      transitionDelay: {
        'state-change': '0ms',
        'alert-enter': '0ms',
        'alert-exit': '0ms',
      },
      transitionTimingFunction: {
        'state-change': 'ease-out',
        'alert-enter': 'cubic-bezier(0.2, 0, 0, 1)',
        'alert-exit': 'cubic-bezier(0.3, 0, 1, 1)',
      },
    },
  },
};
if (typeof module !== 'undefined') module.exports = globalThis.tailwind.config;
</script>
  <link href="https://fonts.googleapis.com/css2?family=Albert+Sans:wght@500;600;700&amp;family=Commissioner:wght@400;500;600&amp;family=Spline+Sans+Mono:wght@500;600&amp;display=swap" rel="stylesheet">
  <link href="https://fonts.googleapis.com/css2?family=Material+Symbols+Outlined:wght,FILL@100..700,0..1&amp;display=block" rel="stylesheet">
  <style>
    .material-symbols-outlined, .material-symbols-rounded, .material-symbols-sharp, .material-icons {
      display: inline-block; width: 1em; height: 1em; line-height: 1 !important;
      box-sizing: content-box; overflow: hidden; white-space: nowrap; direction: ltr; vertical-align: middle;
    }
    [hidden] { display: none !important; }
  </style>
</head>
<body class="bg-background text-on-background font-body antialiased">
  <div class="min-h-[884px] max-w-md mx-auto bg-background flex flex-col justify-between px-page-margin py-gutter-xl gap-gutter-xl" data-stitch-vh="min-h-[884px]===min-h-screen">

    <!-- Top Outgoing Call Alert Card -->
    <header class="flex flex-col gap-gutter-md">
      <article class="rounded-xl bg-surface-container-high border border-neon-blue p-gutter-lg flex items-center justify-between gap-gutter-md">
        <div class="flex items-center gap-gutter-md">
          <div class="w-10 h-10 rounded-full bg-surface-container-lowest border border-neon-blue flex items-center justify-center text-neon-blue shrink-0">
            <span class="material-symbols-outlined text-title-lg" aria-hidden="true">call_made</span>
          </div>
          <div class="flex flex-col">
            <span class="font-label text-label-md text-primary" data-design-text-token="label-md">Chamada monitorada</span>
            <span class="font-body text-body-sm text-on-surface-variant" data-design-text-token="body-sm">Proteção ativa contra engenharia social</span>
          </div>
        </div>
        <span class="inline-flex items-center gap-gutter-xs px-gutter-md py-gutter-xs rounded-full bg-safe-container text-on-safe-container" role="status">
          <span class="font-label text-label-md" data-design-text-token="label-md">Seguro</span>
        </span>
      </article>
    </header>

    <!-- Main Active Outgoing Call Display -->
    <main class="flex-1 flex flex-col items-center justify-center text-center gap-gutter-xl">
      <div class="w-32 h-32 rounded-full bg-surface-container-low border-2 border-neon-blue flex items-center justify-center">
        <svg width="72" height="72" viewBox="0 0 64 64" fill="none" aria-hidden="true">
          <path d="M32 6C46.36 6 58 17.64 58 32C58 46.36 46.36 58 32 58C17.64 58 6 46.36 6 32C6 21.8 11.88 12.97 20.43 8.72" stroke="#00B4FF" stroke-width="2.5" stroke-linecap="round"></path>
          <path d="M32 13C42.49 13 51 21.51 51 32C51 42.49 42.49 51 32 51C23.5 51 16.3 45.41 13.88 37.7" stroke="#BDC7D6" stroke-width="1.6" stroke-linecap="round" stroke-dasharray="4 3"></path>
          <path d="M21 20L32 45L43 20H36.5L32 31.5L27.5 20H21Z" fill="#07090D" stroke="#00B4FF" stroke-width="2.2" stroke-linejoin="round"></path>
        </svg>
      </div>

      <div class="flex flex-col gap-gutter-sm">
        <h1 class="font-headline text-headline-lg text-on-surface text-balance" data-design-text-token="headline-lg">
          Você está ligando para João Silva
        </h1>
        <p class="font-mono text-mono-md text-secondary tabular-nums" data-design-text-token="mono-md">
          +55 (11) 98210-4409
        </p>
      </div>

      <!-- Real-time Call Duration -->
      <div class="rounded-xl bg-surface-container border border-outline-variant px-gutter-xl py-gutter-lg flex flex-col items-center gap-gutter-xs">
        <span class="font-label text-label-md text-on-surface-variant" data-design-text-token="label-md">Duração em tempo real</span>
        <span id="call-timer" class="font-mono text-mono-lg text-neon-blue tabular-nums" data-design-text-token="mono-lg">01:24</span>
      </div>

      <!-- Quick In-Call Controls -->
      <div class="grid grid-cols-3 gap-gutter-md w-full max-w-xs">
        <button type="button" class="rounded-lg bg-surface-container border border-outline-variant p-gutter-md flex flex-col items-center gap-gutter-xs text-on-surface-variant hover:text-on-surface">
          <span class="material-symbols-outlined text-title-lg" aria-hidden="true">mic_off</span>
          <span class="font-label text-label-md" data-design-text-token="label-md">Silenciar</span>
        </button>
        <button type="button" class="rounded-lg bg-surface-container border border-outline-variant p-gutter-md flex flex-col items-center gap-gutter-xs text-on-surface-variant hover:text-on-surface">
          <span class="material-symbols-outlined text-title-lg" aria-hidden="true">dialpad</span>
          <span class="font-label text-label-md" data-design-text-token="label-md">Teclado</span>
        </button>
        <button type="button" class="rounded-lg bg-surface-container border border-outline-variant p-gutter-md flex flex-col items-center gap-gutter-xs text-on-surface-variant hover:text-on-surface">
          <span class="material-symbols-outlined text-title-lg" aria-hidden="true">volume_up</span>
          <span class="font-label text-label-md" data-design-text-token="label-md">Viva-voz</span>
        </button>
      </div>
    </main>

    <!-- Bottom End Call Button -->
    <footer class="pb-gutter-md">
      <button type="button" class="w-full inline-flex items-center justify-center gap-gutter-sm py-gutter-lg px-gutter-xl rounded-full bg-error-container text-on-error-container font-label text-label-lg transition-transform duration-state-change active:scale-95">
        <span class="material-symbols-outlined text-title-lg" style="font-variation-settings: &#39;FILL&#39; 1;" aria-hidden="true">call_end</span>
        <span data-design-text-token="label-lg">Encerrar</span>
      </button>
    </footer>

  </div>

  <script>
    let seconds = 84;
    setInterval(() => {
      seconds += 1;
      const mins = String(Math.floor(seconds / 60)).padStart(2, '0');
      const secs = String(seconds % 60).padStart(2, '0');
      document.getElementById('call-timer').textContent = mins + ':' + secs;
    }, 1000);
  </script>


<script>window.__screen="realizada";</script>
<script>
(function(){
var A=window.Android;if(!A)return;
var S=window.__screen;
function esc(s){return String(s==null?'':s).replace(/[&<>"]/g,function(c){return {'&':'&amp;','<':'&lt;','>':'&gt;','"':'&quot;'}[c];});}
function two(n){return (n<10?'0':'')+n;}
function hhmm(t){var d=new Date(t);return two(d.getHours())+':'+two(d.getMinutes());}
function dayKey(t){var d=new Date(t);return d.getFullYear()+'-'+d.getMonth()+'-'+d.getDate();}
function dayLabel(t){var n=Date.now();if(dayKey(t)===dayKey(n))return 'Hoje';if(dayKey(t)===dayKey(n-86400000))return 'Ontem';var d=new Date(t);return two(d.getDate())+'/'+two(d.getMonth()+1);}
function dur(s){s=parseInt(s,10)||0;return two(Math.floor(s/60))+':'+two(s%60);}
var EV=[];try{EV=JSON.parse(A.events());}catch(e){}
var SEL={};try{SEL=JSON.parse(A.selected());}catch(e){}
var R={seguro:{k:'safe',label:'Seguro'},desconhecido:{k:'warning',label:'Desconhecido'},suspeito:{k:'error',label:'Suspeito'}};
function rk(e){return R[e&&e.risk]||R.desconhecido;}
var ICON={recebida:'call_received',feita:'call_made',perdida:'call_missed',sms_recebido:'sms',sms_enviado:'sms',whatsapp:'chat'};
function nm(e){return e.name||e.number||'Número oculto';}
function ttl(e){
 if(e.type==='perdida')return 'Perdida: '+nm(e);
 if(e.type==='feita')return 'Para '+nm(e);
 if(e.type==='recebida')return 'De '+nm(e);
 if(e.type==='sms_enviado')return 'SMS para '+nm(e);
 if(e.type==='sms_recebido')return 'SMS de '+nm(e);
 return 'WhatsApp: '+nm(e);
}
function sub(e){var n=(e.number&&e.number!==e.name)?e.number+' • ':'';return n+hhmm(e.t);}
function recolor(el,k){el.className=el.className.replace(/bg-(safe|warning|error)-container/g,'bg-'+k+'-container').replace(/text-on-(safe|warning|error)-container/g,'text-on-'+k+'-container');}
function hide(el){if(el)el.style.display='none';}
function setText(root,test,val){var els=root.querySelectorAll('span,h2,p');for(var i=0;i<els.length;i++){if(els[i].children.length===0&&test(els[i].textContent.trim())){els[i].textContent=val;return els[i];}}return null;}
function eq(s){return function(t){return t===s;};}
function starts(s){return function(t){return t.indexOf(s)===0;};}
var EMPTY='<li class="p-gutter-lg font-body text-body-md text-on-surface-variant">Nenhum evento registrado ainda. Faça ou receba uma ligação, ou receba um SMS, para aparecer aqui.</li>';
function item(e,i){
 var r=rk(e);var box='bg-'+r.k+'-container text-on-'+r.k+'-container';
 return '<li data-i="'+i+'" data-channel="'+esc(e.channel)+'" class="history-item p-gutter-lg flex items-center justify-between gap-gutter-md cursor-pointer">'+
 '<div class="flex items-center gap-gutter-md min-w-0"><div class="w-10 h-10 rounded-full '+box+' flex items-center justify-center shrink-0"><span class="material-symbols-outlined text-title-md">'+(ICON[e.type]||'chat')+'</span></div>'+
 '<div class="flex flex-col gap-gutter-xs min-w-0"><span class="font-headline text-title-md text-on-surface">'+esc(ttl(e))+'</span><span class="font-mono text-mono-sm text-on-surface-variant tabular-nums">'+esc(sub(e))+'</span></div></div>'+
 '<span class="px-gutter-sm py-gutter-xs rounded-full '+box+' font-label text-label-md shrink-0">'+r.label+'</span></li>';
}
function go(e){
 A.select(JSON.stringify(e));
 if(e.type==='recebida')A.nav('chegando');
 else if(e.type==='feita')A.nav('realizada');
 else if(e.type==='perdida')A.nav('resumo');
 else A.nav('mensagem');
}
function bindItems(root){
 var lis=root.querySelectorAll('li[data-i]');
 for(var i=0;i<lis.length;i++){(function(li){li.addEventListener('click',function(){go(EV[parseInt(li.getAttribute('data-i'),10)]);});})(lis[i]);}
}
function addBack(footer){
 if(!footer)return;
 footer.innerHTML='<button type="button" class="w-full py-gutter-lg rounded-full bg-primary-container text-on-primary-container font-label text-label-md">Voltar ao histórico</button>';
 footer.querySelector('button').addEventListener('click',function(){A.nav('historico');});
}
function callReason(e){
 if(e.risk==='seguro')return 'Contato salvo na sua agenda.';
 if(e.risk==='suspeito')return 'Número está na sua lista de números suspeitos.';
 return 'Número fora da sua lista de contatos.';
}
function msgReason(e){
 if(e.risk==='seguro')return 'Remetente salvo na sua agenda.';
 if(e.risk==='suspeito')return 'Remetente está na sua lista de números suspeitos.';
 return 'Remetente fora da sua lista de contatos. Confira antes de responder ou enviar dinheiro.';
}

/* Navegação comum */
var navs=document.querySelectorAll('nav a');
for(var n=0;n<navs.length;n++){(function(a){a.addEventListener('click',function(ev){ev.preventDefault();A.nav((a.getAttribute('href')||'').replace('#',''));});})(navs[n]);}
var backs=document.querySelectorAll('button[aria-label="Voltar"]');
for(var b=0;b<backs.length;b++){backs[b].addEventListener('click',function(){A.nav('historico');});}

if(S==='painel'){
 var now=Date.now(),d30=now-30*86400000;
 var susp=EV.filter(function(e){return e.risk==='suspeito'&&e.t>d30;}).length;
 var calls=EV.filter(function(e){return e.channel==='ligacao';});
 var hoje=dayKey(now);
 var fora=calls.filter(function(e){return dayKey(e.t)===hoje&&e.risk!=='seguro';}).length;
 var arts=document.querySelectorAll('main article');
 if(arts.length>=2){
  var a0=arts[0].children,a1=arts[1].children;
  a0[0].textContent='Alertas suspeitos';a0[1].textContent=susp;a0[2].textContent='Últimos 30 dias';
  a1[0].textContent='Ligações registradas';a1[1].textContent=calls.length;a1[2].textContent=fora+' fora da agenda hoje';
 }
 var ul=document.querySelector('main ul');
 if(ul){ul.innerHTML=EV.length?EV.slice(0,5).map(function(e,i){return item(e,i);}).join(''):EMPTY;bindItems(ul);}
 var sp=document.querySelectorAll('main span');
 for(var s1=0;s1<sp.length;s1++){if(sp[s1].textContent.trim()==='Ver todos'){sp[s1].style.cursor='pointer';sp[s1].addEventListener('click',function(){A.nav('historico');});}}
}

if(S==='historico'){
 var mainH=document.querySelector('main');
 var secs=mainH.querySelectorAll('section');for(var q=0;q<secs.length;q++){secs[q].remove();}
 var box=document.createElement('div');box.className='flex flex-col gap-gutter-xl';mainH.appendChild(box);
 if(!EV.length){box.innerHTML='<p class="font-body text-body-md text-on-surface-variant">Nenhum evento registrado ainda. Faça ou receba uma ligação, ou receba um SMS, para aparecer aqui.</p>';}
 else{
  var groups=[],map={};
  EV.forEach(function(e,i){var k=dayKey(e.t);if(!map[k]){map[k]={label:dayLabel(e.t),items:[]};groups.push(map[k]);}map[k].items.push(item(e,i));});
  box.innerHTML=groups.map(function(g){return '<section class="flex flex-col gap-gutter-md"><h2 class="font-label text-label-md text-secondary uppercase tracking-wider">'+g.label+'</h2><ul class="rounded-lg bg-surface-container border border-outline-variant divide-y divide-outline-variant">'+g.items.join('')+'</ul></section>';}).join('');
  bindItems(box);
 }
}

if(S==='resumo'){
 var mainR=document.querySelector('main');
 var arR=mainR.querySelectorAll('article');
 var tM=arR[0].cloneNode(true),tF=arR[1].cloneNode(true);
 mainR.innerHTML='';
 var callsR=EV.filter(function(e){return e.channel==='ligacao';});
 if(!callsR.length){mainR.innerHTML='<p class="font-body text-body-md text-on-surface-variant">Nenhuma ligação registrada ainda.</p>';}
 callsR.slice(0,30).forEach(function(e){
  var a=(e.type==='perdida'?tM:tF).cloneNode(true);
  var r=rk(e);
  var h=a.querySelector('h2');if(h)h.textContent=nm(e);
  setText(a,starts('+55'),e.number||'Número oculto');
  var bd=setText(a,function(t){return t==='Seguro'||t==='Desconhecido'||t==='Suspeito';},r.label);if(bd)recolor(bd,r.k);
  if(e.type==='perdida'){setText(a,eq('14:18'),hhmm(e.t));}
  else{
   setText(a,eq('Ligação encerrada'),e.type==='feita'?'Ligação feita':'Ligação recebida');
   setText(a,eq('13:45'),hhmm(e.t));
   setText(a,eq('02:18'),dur(e.extra));
  }
  var bt=a.querySelectorAll('button');
  for(var z=0;z<bt.length;z++){(function(btn){
   var t=btn.textContent;
   if(t.indexOf('Ligar de volta')>=0)btn.addEventListener('click',function(){A.callBack(e.number||'');});
   if(t.indexOf('Enviar SMS')>=0)btn.addEventListener('click',function(){A.sms(e.number||'');});
  })(bt[z]);}
  mainR.appendChild(a);
 });
}

if(S==='mensagem'){
 var m=SEL,rm=rk(m);
 var hdr=document.querySelector('header');
 setText(hdr,starts('WhatsApp'),(m.channel==='sms'?'SMS':'WhatsApp')+' • '+(m.number||nm(m)));
 var st=hdr.querySelector('[role=status]');
 if(st){recolor(st,rm.k);var ls=st.querySelectorAll('span');ls[ls.length-1].textContent='Risco '+rm.label;}
 var mainM=document.querySelector('main');var sc=mainM.querySelectorAll('section');
 setText(sc[0],eq('Texto da mensagem interceptada'),'Mensagem analisada');
 setText(sc[0],eq('13:15'),hhmm(m.t));
 var pm=sc[0].querySelector('article p');if(pm)pm.textContent=m.extra||'(texto não disponível)';
 var tg=sc[0].querySelector('article > div');hide(tg);
 var c=sc[1].children;c[0].lastElementChild.textContent=rm.label;hide(c[1]);c[2].textContent=msgReason(m);
 var fb=document.querySelectorAll('footer button');
 for(var f=0;f<fb.length;f++){(function(btn){var t=btn.textContent;if(t.indexOf('Ignorar')>=0)btn.addEventListener('click',function(){A.nav('historico');});if(t.indexOf('Bloquear')>=0)hide(btn);})(fb[f]);}
}

if(S==='chegando'){
 var ce=SEL,key=ce.risk||'desconhecido';
 var cls={seguro:['bg-safe-container text-on-safe-container','verified_user'],desconhecido:['bg-warning-container text-on-warning-container','help'],suspeito:['bg-error-container text-on-error-container','gpp_maybe']}[key]||['bg-warning-container text-on-warning-container','help'];
 document.getElementById('risk-badge').className='inline-flex items-center gap-gutter-xs px-gutter-md py-gutter-xs rounded-full '+cls[0];
 document.getElementById('risk-icon').textContent=cls[1];
 document.getElementById('risk-label').textContent=rk(ce).label;
 document.getElementById('caller-title').textContent='Ligação recebida de '+nm(ce);
 document.getElementById('caller-number').textContent=ce.number||'Número oculto';
 document.getElementById('caller-reason').textContent=callReason(ce);
 hide(document.querySelector('[role=group]'));
 setText(document,eq('Aviso por voz e vibração ativos'),'Atendida às '+hhmm(ce.t)+' • duração '+dur(ce.extra));
 hide(setText(document,starts('São Paulo'),''));
 addBack(document.querySelector('footer'));
}

if(S==='realizada'){
 var re=SEL,rr=rk(re);
 var h1=document.querySelector('main h1');if(h1)h1.textContent='Você ligou para '+nm(re);
 setText(document,starts('+55'),re.number||'Número oculto');
 var tm=document.getElementById('call-timer');if(tm){tm.id='dur';tm.textContent=dur(re.extra);}
 setText(document,eq('Duração em tempo real'),'Duração da ligação');
 var bs=document.querySelector('header [role=status]');
 if(bs){recolor(bs,rr.k);var ss=bs.querySelectorAll('span');ss[ss.length-1].textContent=rr.label;}
 setText(document,eq('Chamada monitorada'),'Ligação feita');
 setText(document,starts('Proteção ativa'),'Hoje às '+hhmm(re.t));
 var mb=document.querySelectorAll('main button');for(var x=0;x<mb.length;x++){hide(mb[x].parentElement);}
 addBack(document.querySelector('footer'));
}

if(S==='ajustes'){
 var keys=['voz','som','vibracao','visual','ligacoes','sms','whatsapp'];
 var sw=document.querySelectorAll('button[role=switch]');
 for(var w=0;w<sw.length;w++){(function(btn,k){
  if(!k)return;
  var want=A.getPref(k);var cur=btn.getAttribute('aria-checked')==='true';
  if(want!==cur){toggleSwitch(btn);}
  btn.addEventListener('click',function(){A.setPref(k,btn.getAttribute('aria-checked')==='true');});
 })(sw[w],keys[w]);}
}

if(S==='onboarding'){
 var s2=document.querySelectorAll('#step-2 button[role=switch]');
 if(s2[0])s2[0].addEventListener('click',function(){A.permissoes();});
 if(s2[1])s2[1].addEventListener('click',function(){A.acessoNotificacoes();});
 window.nextStep=function(){
  if(currentStep<3){goToStep(currentStep+1);return;}
  var ck=document.getElementById('consent-check');if(ck&&!ck.checked)return;
  A.permissoes();A.iniciar();A.concluir();
 };
}
})();

</script>
</body></html>"""

    const val RESUMO = """<!DOCTYPE html><html lang="pt-BR"><head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Ligação Perdida e Encerrada — VORTEX IA</title>
  <script src="https://cdn.tailwindcss.com?plugins=forms,container-queries"></script>
  <script id="tailwind-config">/** @type {import('tailwindcss').Config} */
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
        'on-tertiary': '#492900',
        'tertiary-container': '#683D00',
        'on-tertiary-container': '#FFDCBC',
        'error': '#FFB3B6',
        'on-error': '#68001A',
        'error-container': '#920028',
        'on-error-container': '#FFDADA',
        'safe': '#28E289',
        'on-safe': '#00391D',
        'safe-container': '#00522D',
        'on-safe-container': '#59FFA4',
        'warning': '#FFBA4B',
        'on-warning': '#442B00',
        'warning-container': '#624000',
        'on-warning-container': '#FFDDB1',
        'background': '#0B0E14',
        'on-background': '#E1E2EB',
        'surface': '#10131A',
        'surface-dim': '#0B0E14',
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
        'inverse-surface': '#E1E2EB',
        'inverse-on-surface': '#191C22',
        'inverse-primary': '#006591',
        'shadow': '#000000',
        'scrim': '#000000',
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
        'display-lg': ['40px', { lineHeight: '46px', letterSpacing: '-0.5px', fontWeight: '700' }],
        'display-lg-mobile': ['32px', { lineHeight: '38px', letterSpacing: '-0.25px', fontWeight: '700' }],
        'headline-lg': ['28px', { lineHeight: '34px', letterSpacing: '-0.25px', fontWeight: '700' }],
        'headline-md': ['22px', { lineHeight: '28px', letterSpacing: '0px', fontWeight: '600' }],
        'title-lg': ['18px', { lineHeight: '24px', letterSpacing: '0px', fontWeight: '600' }],
        'title-md': ['16px', { lineHeight: '22px', letterSpacing: '0.1px', fontWeight: '600' }],
        'body-lg': ['16px', { lineHeight: '24px', letterSpacing: '0px', fontWeight: '400' }],
        'body-md': ['14px', { lineHeight: '20px', letterSpacing: '0.1px', fontWeight: '400' }],
        'body-sm': ['12px', { lineHeight: '16px', letterSpacing: '0.2px', fontWeight: '400' }],
        'label-lg': ['14px', { lineHeight: '20px', letterSpacing: '0.2px', fontWeight: '600' }],
        'label-md': ['12px', { lineHeight: '16px', letterSpacing: '0.4px', fontWeight: '600' }],
        'label-sm': ['11px', { lineHeight: '14px', letterSpacing: '0.5px', fontWeight: '600' }],
        'mono-lg': ['24px', { lineHeight: '30px', letterSpacing: '-0.2px', fontWeight: '600' }],
        'mono-md': ['14px', { lineHeight: '20px', letterSpacing: '0px', fontWeight: '500' }],
        'mono-sm': ['12px', { lineHeight: '16px', letterSpacing: '0.2px', fontWeight: '500' }],
      },
      transitionDuration: {
        'state-change': '100ms',
        'alert-enter': '220ms',
        'alert-exit': '150ms',
      },
      transitionDelay: {
        'state-change': '0ms',
        'alert-enter': '0ms',
        'alert-exit': '0ms',
      },
      transitionTimingFunction: {
        'state-change': 'ease-out',
        'alert-enter': 'cubic-bezier(0.2, 0, 0, 1)',
        'alert-exit': 'cubic-bezier(0.3, 0, 1, 1)',
      },
    },
  },
};
if (typeof module !== 'undefined') module.exports = globalThis.tailwind.config;
</script>
  <link href="https://fonts.googleapis.com/css2?family=Albert+Sans:wght@500;600;700&amp;family=Commissioner:wght@400;500;600&amp;family=Spline+Sans+Mono:wght@500;600&amp;display=swap" rel="stylesheet">
  <link href="https://fonts.googleapis.com/css2?family=Material+Symbols+Outlined:wght,FILL@100..700,0..1&amp;display=block" rel="stylesheet">
  <style>
    .material-symbols-outlined, .material-symbols-rounded, .material-symbols-sharp, .material-icons {
      display: inline-block; width: 1em; height: 1em; line-height: 1 !important;
      box-sizing: content-box; overflow: hidden; white-space: nowrap; direction: ltr; vertical-align: middle;
    }
    [hidden] { display: none !important; }
  </style>
</head>
<body class="bg-background text-on-background font-body antialiased">
  <div class="min-h-[884px] max-w-md mx-auto bg-background flex flex-col justify-between" data-stitch-vh="min-h-[884px]===min-h-screen">

    <!-- Contextual Header -->
    <header class="sticky top-0 z-20 bg-surface-container-lowest border-b border-outline-variant px-page-margin py-gutter-lg flex items-center justify-between gap-gutter-md">
      <div class="flex items-center gap-gutter-md">
        <button type="button" aria-label="Voltar" class="w-10 h-10 rounded-full bg-surface-container border border-outline-variant flex items-center justify-center text-on-surface">
          <span class="material-symbols-outlined text-title-lg" aria-hidden="true">arrow_back</span>
        </button>
        <h1 class="font-headline text-title-lg text-on-surface" data-design-text-token="title-lg">Resumo de chamadas</h1>
      </div>
      <span class="font-mono text-mono-sm text-primary tabular-nums" data-design-text-token="mono-sm">Hoje</span>
    </header>

    <!-- Main Content: Missed & Ended Calls -->
    <main class="flex-1 px-page-margin py-gutter-xl flex flex-col gap-gutter-xl">

      <!-- Card 1: Ligação perdida -->
      <article data-component-id="card-action" data-component-type="card" data-component-variant="action" class="rounded-xl bg-surface-container-high border border-outline-variant p-gutter-xl flex flex-col gap-gutter-lg">
        <div class="flex items-start justify-between gap-gutter-md">
          <div class="flex items-center gap-gutter-md">
            <div class="w-12 h-12 rounded-full bg-warning-container text-on-warning-container flex items-center justify-center shrink-0">
              <span class="material-symbols-outlined text-headline-md" aria-hidden="true">call_missed</span>
            </div>
            <div class="flex flex-col gap-gutter-xs">
              <span class="font-label text-label-md text-warning" data-design-text-token="label-md">Ligação perdida</span>
              <h2 class="font-headline text-title-lg text-on-surface" data-design-text-token="title-lg">Dra. Camila Mendes</h2>
              <span class="font-mono text-mono-sm text-on-surface-variant tabular-nums" data-design-text-token="mono-sm">+55 (11) 98765-4321</span>
            </div>
          </div>
          <span class="px-gutter-sm py-gutter-xs rounded-full bg-safe-container text-on-safe-container font-label text-label-md shrink-0" data-design-text-token="label-md">Seguro</span>
        </div>

        <div class="rounded-DEFAULT bg-surface-container-low border border-outline-variant px-gutter-lg py-gutter-md flex items-center justify-between">
          <span class="font-body text-body-sm text-on-surface-variant" data-design-text-token="body-sm">Horário da tentativa</span>
          <span class="font-mono text-mono-md text-on-surface tabular-nums" data-design-text-token="mono-md">14:18</span>
        </div>

        <footer class="grid grid-cols-2 gap-gutter-md">
          <button type="button" class="inline-flex items-center justify-center gap-gutter-sm py-gutter-md px-gutter-lg rounded-full bg-primary-container text-on-primary-container font-label text-label-lg transition-transform duration-state-change active:scale-95">
            <span class="material-symbols-outlined text-title-md" style="font-variation-settings: &#39;FILL&#39; 1;" aria-hidden="true">call</span>
            <span data-design-text-token="label-lg">Ligar de volta</span>
          </button>
          <button type="button" class="inline-flex items-center justify-center gap-gutter-sm py-gutter-md px-gutter-lg rounded-full bg-surface-container-high text-secondary border border-outline-variant font-label text-label-lg">
            <span class="material-symbols-outlined text-title-md" aria-hidden="true">chat</span>
            <span data-design-text-token="label-lg">Enviar SMS</span>
          </button>
        </footer>
      </article>

      <!-- Card 2: Ligação encerrada -->
      <article data-component-id="card-action" data-component-type="card" data-component-variant="action" class="rounded-xl bg-surface-container-high border border-outline-variant p-gutter-xl flex flex-col gap-gutter-lg">
        <div class="flex items-start justify-between gap-gutter-md">
          <div class="flex items-center gap-gutter-md">
            <div class="w-12 h-12 rounded-full bg-surface-container-high text-neon-blue border border-outline-variant flex items-center justify-center shrink-0">
              <span class="material-symbols-outlined text-headline-md" aria-hidden="true">call_end</span>
            </div>
            <div class="flex flex-col gap-gutter-xs">
              <span class="font-label text-label-md text-primary" data-design-text-token="label-md">Ligação encerrada</span>
              <h2 class="font-headline text-title-lg text-on-surface" data-design-text-token="title-lg">João Silva</h2>
              <span class="font-mono text-mono-sm text-on-surface-variant tabular-nums" data-design-text-token="mono-sm">+55 (11) 98210-4409</span>
            </div>
          </div>
          <span class="px-gutter-sm py-gutter-xs rounded-full bg-safe-container text-on-safe-container font-label text-label-md shrink-0" data-design-text-token="label-md">Seguro</span>
        </div>

        <div class="grid grid-cols-2 gap-gutter-sm">
          <div class="rounded-DEFAULT bg-surface-container-low border border-outline-variant px-gutter-lg py-gutter-md flex flex-col gap-gutter-xs">
            <span class="font-body text-body-sm text-on-surface-variant" data-design-text-token="body-sm">Encerrada às</span>
            <span class="font-mono text-mono-md text-on-surface tabular-nums" data-design-text-token="mono-md">13:45</span>
          </div>
          <div class="rounded-DEFAULT bg-surface-container-low border border-outline-variant px-gutter-lg py-gutter-md flex flex-col gap-gutter-xs">
            <span class="font-body text-body-sm text-on-surface-variant" data-design-text-token="body-sm">Duração total</span>
            <span class="font-mono text-mono-md text-on-surface tabular-nums" data-design-text-token="mono-md">02:18</span>
          </div>
        </div>

        <footer>
          <button type="button" class="w-full inline-flex items-center justify-center gap-gutter-sm py-gutter-md px-gutter-xl rounded-full bg-surface-container-high text-on-surface border border-neon-blue font-label text-label-lg transition-transform duration-state-change active:scale-95">
            <span class="material-symbols-outlined text-title-md text-neon-blue" style="font-variation-settings: &#39;FILL&#39; 1;" aria-hidden="true">call</span>
            <span data-design-text-token="label-lg">Ligar de volta</span>
          </button>
        </footer>
      </article>

    </main>

  </div>


<script>window.__screen="resumo";</script>
<script>
(function(){
var A=window.Android;if(!A)return;
var S=window.__screen;
function esc(s){return String(s==null?'':s).replace(/[&<>"]/g,function(c){return {'&':'&amp;','<':'&lt;','>':'&gt;','"':'&quot;'}[c];});}
function two(n){return (n<10?'0':'')+n;}
function hhmm(t){var d=new Date(t);return two(d.getHours())+':'+two(d.getMinutes());}
function dayKey(t){var d=new Date(t);return d.getFullYear()+'-'+d.getMonth()+'-'+d.getDate();}
function dayLabel(t){var n=Date.now();if(dayKey(t)===dayKey(n))return 'Hoje';if(dayKey(t)===dayKey(n-86400000))return 'Ontem';var d=new Date(t);return two(d.getDate())+'/'+two(d.getMonth()+1);}
function dur(s){s=parseInt(s,10)||0;return two(Math.floor(s/60))+':'+two(s%60);}
var EV=[];try{EV=JSON.parse(A.events());}catch(e){}
var SEL={};try{SEL=JSON.parse(A.selected());}catch(e){}
var R={seguro:{k:'safe',label:'Seguro'},desconhecido:{k:'warning',label:'Desconhecido'},suspeito:{k:'error',label:'Suspeito'}};
function rk(e){return R[e&&e.risk]||R.desconhecido;}
var ICON={recebida:'call_received',feita:'call_made',perdida:'call_missed',sms_recebido:'sms',sms_enviado:'sms',whatsapp:'chat'};
function nm(e){return e.name||e.number||'Número oculto';}
function ttl(e){
 if(e.type==='perdida')return 'Perdida: '+nm(e);
 if(e.type==='feita')return 'Para '+nm(e);
 if(e.type==='recebida')return 'De '+nm(e);
 if(e.type==='sms_enviado')return 'SMS para '+nm(e);
 if(e.type==='sms_recebido')return 'SMS de '+nm(e);
 return 'WhatsApp: '+nm(e);
}
function sub(e){var n=(e.number&&e.number!==e.name)?e.number+' • ':'';return n+hhmm(e.t);}
function recolor(el,k){el.className=el.className.replace(/bg-(safe|warning|error)-container/g,'bg-'+k+'-container').replace(/text-on-(safe|warning|error)-container/g,'text-on-'+k+'-container');}
function hide(el){if(el)el.style.display='none';}
function setText(root,test,val){var els=root.querySelectorAll('span,h2,p');for(var i=0;i<els.length;i++){if(els[i].children.length===0&&test(els[i].textContent.trim())){els[i].textContent=val;return els[i];}}return null;}
function eq(s){return function(t){return t===s;};}
function starts(s){return function(t){return t.indexOf(s)===0;};}
var EMPTY='<li class="p-gutter-lg font-body text-body-md text-on-surface-variant">Nenhum evento registrado ainda. Faça ou receba uma ligação, ou receba um SMS, para aparecer aqui.</li>';
function item(e,i){
 var r=rk(e);var box='bg-'+r.k+'-container text-on-'+r.k+'-container';
 return '<li data-i="'+i+'" data-channel="'+esc(e.channel)+'" class="history-item p-gutter-lg flex items-center justify-between gap-gutter-md cursor-pointer">'+
 '<div class="flex items-center gap-gutter-md min-w-0"><div class="w-10 h-10 rounded-full '+box+' flex items-center justify-center shrink-0"><span class="material-symbols-outlined text-title-md">'+(ICON[e.type]||'chat')+'</span></div>'+
 '<div class="flex flex-col gap-gutter-xs min-w-0"><span class="font-headline text-title-md text-on-surface">'+esc(ttl(e))+'</span><span class="font-mono text-mono-sm text-on-surface-variant tabular-nums">'+esc(sub(e))+'</span></div></div>'+
 '<span class="px-gutter-sm py-gutter-xs rounded-full '+box+' font-label text-label-md shrink-0">'+r.label+'</span></li>';
}
function go(e){
 A.select(JSON.stringify(e));
 if(e.type==='recebida')A.nav('chegando');
 else if(e.type==='feita')A.nav('realizada');
 else if(e.type==='perdida')A.nav('resumo');
 else A.nav('mensagem');
}
function bindItems(root){
 var lis=root.querySelectorAll('li[data-i]');
 for(var i=0;i<lis.length;i++){(function(li){li.addEventListener('click',function(){go(EV[parseInt(li.getAttribute('data-i'),10)]);});})(lis[i]);}
}
function addBack(footer){
 if(!footer)return;
 footer.innerHTML='<button type="button" class="w-full py-gutter-lg rounded-full bg-primary-container text-on-primary-container font-label text-label-md">Voltar ao histórico</button>';
 footer.querySelector('button').addEventListener('click',function(){A.nav('historico');});
}
function callReason(e){
 if(e.risk==='seguro')return 'Contato salvo na sua agenda.';
 if(e.risk==='suspeito')return 'Número está na sua lista de números suspeitos.';
 return 'Número fora da sua lista de contatos.';
}
function msgReason(e){
 if(e.risk==='seguro')return 'Remetente salvo na sua agenda.';
 if(e.risk==='suspeito')return 'Remetente está na sua lista de números suspeitos.';
 return 'Remetente fora da sua lista de contatos. Confira antes de responder ou enviar dinheiro.';
}

/* Navegação comum */
var navs=document.querySelectorAll('nav a');
for(var n=0;n<navs.length;n++){(function(a){a.addEventListener('click',function(ev){ev.preventDefault();A.nav((a.getAttribute('href')||'').replace('#',''));});})(navs[n]);}
var backs=document.querySelectorAll('button[aria-label="Voltar"]');
for(var b=0;b<backs.length;b++){backs[b].addEventListener('click',function(){A.nav('historico');});}

if(S==='painel'){
 var now=Date.now(),d30=now-30*86400000;
 var susp=EV.filter(function(e){return e.risk==='suspeito'&&e.t>d30;}).length;
 var calls=EV.filter(function(e){return e.channel==='ligacao';});
 var hoje=dayKey(now);
 var fora=calls.filter(function(e){return dayKey(e.t)===hoje&&e.risk!=='seguro';}).length;
 var arts=document.querySelectorAll('main article');
 if(arts.length>=2){
  var a0=arts[0].children,a1=arts[1].children;
  a0[0].textContent='Alertas suspeitos';a0[1].textContent=susp;a0[2].textContent='Últimos 30 dias';
  a1[0].textContent='Ligações registradas';a1[1].textContent=calls.length;a1[2].textContent=fora+' fora da agenda hoje';
 }
 var ul=document.querySelector('main ul');
 if(ul){ul.innerHTML=EV.length?EV.slice(0,5).map(function(e,i){return item(e,i);}).join(''):EMPTY;bindItems(ul);}
 var sp=document.querySelectorAll('main span');
 for(var s1=0;s1<sp.length;s1++){if(sp[s1].textContent.trim()==='Ver todos'){sp[s1].style.cursor='pointer';sp[s1].addEventListener('click',function(){A.nav('historico');});}}
}

if(S==='historico'){
 var mainH=document.querySelector('main');
 var secs=mainH.querySelectorAll('section');for(var q=0;q<secs.length;q++){secs[q].remove();}
 var box=document.createElement('div');box.className='flex flex-col gap-gutter-xl';mainH.appendChild(box);
 if(!EV.length){box.innerHTML='<p class="font-body text-body-md text-on-surface-variant">Nenhum evento registrado ainda. Faça ou receba uma ligação, ou receba um SMS, para aparecer aqui.</p>';}
 else{
  var groups=[],map={};
  EV.forEach(function(e,i){var k=dayKey(e.t);if(!map[k]){map[k]={label:dayLabel(e.t),items:[]};groups.push(map[k]);}map[k].items.push(item(e,i));});
  box.innerHTML=groups.map(function(g){return '<section class="flex flex-col gap-gutter-md"><h2 class="font-label text-label-md text-secondary uppercase tracking-wider">'+g.label+'</h2><ul class="rounded-lg bg-surface-container border border-outline-variant divide-y divide-outline-variant">'+g.items.join('')+'</ul></section>';}).join('');
  bindItems(box);
 }
}

if(S==='resumo'){
 var mainR=document.querySelector('main');
 var arR=mainR.querySelectorAll('article');
 var tM=arR[0].cloneNode(true),tF=arR[1].cloneNode(true);
 mainR.innerHTML='';
 var callsR=EV.filter(function(e){return e.channel==='ligacao';});
 if(!callsR.length){mainR.innerHTML='<p class="font-body text-body-md text-on-surface-variant">Nenhuma ligação registrada ainda.</p>';}
 callsR.slice(0,30).forEach(function(e){
  var a=(e.type==='perdida'?tM:tF).cloneNode(true);
  var r=rk(e);
  var h=a.querySelector('h2');if(h)h.textContent=nm(e);
  setText(a,starts('+55'),e.number||'Número oculto');
  var bd=setText(a,function(t){return t==='Seguro'||t==='Desconhecido'||t==='Suspeito';},r.label);if(bd)recolor(bd,r.k);
  if(e.type==='perdida'){setText(a,eq('14:18'),hhmm(e.t));}
  else{
   setText(a,eq('Ligação encerrada'),e.type==='feita'?'Ligação feita':'Ligação recebida');
   setText(a,eq('13:45'),hhmm(e.t));
   setText(a,eq('02:18'),dur(e.extra));
  }
  var bt=a.querySelectorAll('button');
  for(var z=0;z<bt.length;z++){(function(btn){
   var t=btn.textContent;
   if(t.indexOf('Ligar de volta')>=0)btn.addEventListener('click',function(){A.callBack(e.number||'');});
   if(t.indexOf('Enviar SMS')>=0)btn.addEventListener('click',function(){A.sms(e.number||'');});
  })(bt[z]);}
  mainR.appendChild(a);
 });
}

if(S==='mensagem'){
 var m=SEL,rm=rk(m);
 var hdr=document.querySelector('header');
 setText(hdr,starts('WhatsApp'),(m.channel==='sms'?'SMS':'WhatsApp')+' • '+(m.number||nm(m)));
 var st=hdr.querySelector('[role=status]');
 if(st){recolor(st,rm.k);var ls=st.querySelectorAll('span');ls[ls.length-1].textContent='Risco '+rm.label;}
 var mainM=document.querySelector('main');var sc=mainM.querySelectorAll('section');
 setText(sc[0],eq('Texto da mensagem interceptada'),'Mensagem analisada');
 setText(sc[0],eq('13:15'),hhmm(m.t));
 var pm=sc[0].querySelector('article p');if(pm)pm.textContent=m.extra||'(texto não disponível)';
 var tg=sc[0].querySelector('article > div');hide(tg);
 var c=sc[1].children;c[0].lastElementChild.textContent=rm.label;hide(c[1]);c[2].textContent=msgReason(m);
 var fb=document.querySelectorAll('footer button');
 for(var f=0;f<fb.length;f++){(function(btn){var t=btn.textContent;if(t.indexOf('Ignorar')>=0)btn.addEventListener('click',function(){A.nav('historico');});if(t.indexOf('Bloquear')>=0)hide(btn);})(fb[f]);}
}

if(S==='chegando'){
 var ce=SEL,key=ce.risk||'desconhecido';
 var cls={seguro:['bg-safe-container text-on-safe-container','verified_user'],desconhecido:['bg-warning-container text-on-warning-container','help'],suspeito:['bg-error-container text-on-error-container','gpp_maybe']}[key]||['bg-warning-container text-on-warning-container','help'];
 document.getElementById('risk-badge').className='inline-flex items-center gap-gutter-xs px-gutter-md py-gutter-xs rounded-full '+cls[0];
 document.getElementById('risk-icon').textContent=cls[1];
 document.getElementById('risk-label').textContent=rk(ce).label;
 document.getElementById('caller-title').textContent='Ligação recebida de '+nm(ce);
 document.getElementById('caller-number').textContent=ce.number||'Número oculto';
 document.getElementById('caller-reason').textContent=callReason(ce);
 hide(document.querySelector('[role=group]'));
 setText(document,eq('Aviso por voz e vibração ativos'),'Atendida às '+hhmm(ce.t)+' • duração '+dur(ce.extra));
 hide(setText(document,starts('São Paulo'),''));
 addBack(document.querySelector('footer'));
}

if(S==='realizada'){
 var re=SEL,rr=rk(re);
 var h1=document.querySelector('main h1');if(h1)h1.textContent='Você ligou para '+nm(re);
 setText(document,starts('+55'),re.number||'Número oculto');
 var tm=document.getElementById('call-timer');if(tm){tm.id='dur';tm.textContent=dur(re.extra);}
 setText(document,eq('Duração em tempo real'),'Duração da ligação');
 var bs=document.querySelector('header [role=status]');
 if(bs){recolor(bs,rr.k);var ss=bs.querySelectorAll('span');ss[ss.length-1].textContent=rr.label;}
 setText(document,eq('Chamada monitorada'),'Ligação feita');
 setText(document,starts('Proteção ativa'),'Hoje às '+hhmm(re.t));
 var mb=document.querySelectorAll('main button');for(var x=0;x<mb.length;x++){hide(mb[x].parentElement);}
 addBack(document.querySelector('footer'));
}

if(S==='ajustes'){
 var keys=['voz','som','vibracao','visual','ligacoes','sms','whatsapp'];
 var sw=document.querySelectorAll('button[role=switch]');
 for(var w=0;w<sw.length;w++){(function(btn,k){
  if(!k)return;
  var want=A.getPref(k);var cur=btn.getAttribute('aria-checked')==='true';
  if(want!==cur){toggleSwitch(btn);}
  btn.addEventListener('click',function(){A.setPref(k,btn.getAttribute('aria-checked')==='true');});
 })(sw[w],keys[w]);}
}

if(S==='onboarding'){
 var s2=document.querySelectorAll('#step-2 button[role=switch]');
 if(s2[0])s2[0].addEventListener('click',function(){A.permissoes();});
 if(s2[1])s2[1].addEventListener('click',function(){A.acessoNotificacoes();});
 window.nextStep=function(){
  if(currentStep<3){goToStep(currentStep+1);return;}
  var ck=document.getElementById('consent-check');if(ck&&!ck.checked)return;
  A.permissoes();A.iniciar();A.concluir();
 };
}
})();

</script>
</body></html>"""

    const val MENSAGEM = """<!DOCTYPE html><html lang="pt-BR"><head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Alerta de Mensagem Golpista — VORTEX IA</title>
  <script src="https://cdn.tailwindcss.com?plugins=forms,container-queries"></script>
  <script id="tailwind-config">/** @type {import('tailwindcss').Config} */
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
        'on-tertiary': '#492900',
        'tertiary-container': '#683D00',
        'on-tertiary-container': '#FFDCBC',
        'error': '#FFB3B6',
        'on-error': '#68001A',
        'error-container': '#920028',
        'on-error-container': '#FFDADA',
        'safe': '#28E289',
        'on-safe': '#00391D',
        'safe-container': '#00522D',
        'on-safe-container': '#59FFA4',
        'warning': '#FFBA4B',
        'on-warning': '#442B00',
        'warning-container': '#624000',
        'on-warning-container': '#FFDDB1',
        'background': '#0B0E14',
        'on-background': '#E1E2EB',
        'surface': '#10131A',
        'surface-dim': '#0B0E14',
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
        'inverse-surface': '#E1E2EB',
        'inverse-on-surface': '#191C22',
        'inverse-primary': '#006591',
        'shadow': '#000000',
        'scrim': '#000000',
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
        'display-lg': ['40px', { lineHeight: '46px', letterSpacing: '-0.5px', fontWeight: '700' }],
        'display-lg-mobile': ['32px', { lineHeight: '38px', letterSpacing: '-0.25px', fontWeight: '700' }],
        'headline-lg': ['28px', { lineHeight: '34px', letterSpacing: '-0.25px', fontWeight: '700' }],
        'headline-md': ['22px', { lineHeight: '28px', letterSpacing: '0px', fontWeight: '600' }],
        'title-lg': ['18px', { lineHeight: '24px', letterSpacing: '0px', fontWeight: '600' }],
        'title-md': ['16px', { lineHeight: '22px', letterSpacing: '0.1px', fontWeight: '600' }],
        'body-lg': ['16px', { lineHeight: '24px', letterSpacing: '0px', fontWeight: '400' }],
        'body-md': ['14px', { lineHeight: '20px', letterSpacing: '0.1px', fontWeight: '400' }],
        'body-sm': ['12px', { lineHeight: '16px', letterSpacing: '0.2px', fontWeight: '400' }],
        'label-lg': ['14px', { lineHeight: '20px', letterSpacing: '0.2px', fontWeight: '600' }],
        'label-md': ['12px', { lineHeight: '16px', letterSpacing: '0.4px', fontWeight: '600' }],
        'label-sm': ['11px', { lineHeight: '14px', letterSpacing: '0.5px', fontWeight: '600' }],
        'mono-lg': ['24px', { lineHeight: '30px', letterSpacing: '-0.2px', fontWeight: '600' }],
        'mono-md': ['14px', { lineHeight: '20px', letterSpacing: '0px', fontWeight: '500' }],
        'mono-sm': ['12px', { lineHeight: '16px', letterSpacing: '0.2px', fontWeight: '500' }],
      },
      transitionDuration: {
        'state-change': '100ms',
        'alert-enter': '220ms',
        'alert-exit': '150ms',
      },
      transitionDelay: {
        'state-change': '0ms',
        'alert-enter': '0ms',
        'alert-exit': '0ms',
      },
      transitionTimingFunction: {
        'state-change': 'ease-out',
        'alert-enter': 'cubic-bezier(0.2, 0, 0, 1)',
        'alert-exit': 'cubic-bezier(0.3, 0, 1, 1)',
      },
    },
  },
};
if (typeof module !== 'undefined') module.exports = globalThis.tailwind.config;
</script>
  <link href="https://fonts.googleapis.com/css2?family=Albert+Sans:wght@500;600;700&amp;family=Commissioner:wght@400;500;600&amp;family=Spline+Sans+Mono:wght@500;600&amp;display=swap" rel="stylesheet">
  <link href="https://fonts.googleapis.com/css2?family=Material+Symbols+Outlined:wght,FILL@100..700,0..1&amp;display=block" rel="stylesheet">
  <style>
    .material-symbols-outlined, .material-symbols-rounded, .material-symbols-sharp, .material-icons {
      display: inline-block; width: 1em; height: 1em; line-height: 1 !important;
      box-sizing: content-box; overflow: hidden; white-space: nowrap; direction: ltr; vertical-align: middle;
    }
    [hidden] { display: none !important; }
  </style>
</head>
<body class="bg-background text-on-background font-body antialiased">
  <div class="min-h-[884px] max-w-md mx-auto bg-background flex flex-col justify-between" data-stitch-vh="min-h-[884px]===min-h-screen">

    <!-- Contextual Header -->
    <header class="sticky top-0 z-20 bg-surface-container-lowest border-b border-outline-variant px-page-margin py-gutter-lg flex items-center justify-between gap-gutter-md">
      <div class="flex items-center gap-gutter-md">
        <button type="button" aria-label="Voltar" class="w-10 h-10 rounded-full bg-surface-container border border-outline-variant flex items-center justify-center text-on-surface">
          <span class="material-symbols-outlined text-title-lg" aria-hidden="true">arrow_back</span>
        </button>
        <div class="flex flex-col">
          <h1 class="font-headline text-title-lg text-on-surface" data-design-text-token="title-lg">Alerta de mensagem</h1>
          <span class="font-body text-body-sm text-on-surface-variant" data-design-text-token="body-sm">WhatsApp • +55 (21) 99412-0811</span>
        </div>
      </div>
      <span class="inline-flex items-center gap-gutter-xs px-gutter-md py-gutter-xs rounded-full bg-error-container text-on-error-container" role="status">
        <span class="material-symbols-outlined text-body-md" aria-hidden="true">gpp_maybe</span>
        <span class="font-label text-label-md" data-design-text-token="label-md">Risco Alto</span>
      </span>
    </header>

    <!-- Main Scam Message Inspection -->
    <main class="flex-1 px-page-margin py-gutter-xl flex flex-col gap-gutter-xl">

      <!-- Message Text Box -->
      <section class="flex flex-col gap-gutter-sm">
        <div class="flex items-center justify-between">
          <span class="font-label text-label-md text-secondary" data-design-text-token="label-md">Texto da mensagem interceptada</span>
          <span class="font-mono text-mono-sm text-outline tabular-nums" data-design-text-token="mono-sm">13:15</span>
        </div>

        <article class="rounded-xl bg-surface-container-high border border-error p-gutter-lg flex flex-col gap-gutter-md">
          <p class="font-body text-body-lg text-on-surface text-pretty" data-design-text-token="body-lg">
            &#34;Oi mãe, troquei de número agora. Meu celular antigo estragou e preciso pagar um boleto urgente hoje antes das 14h. Pode fazer um Pix de R&#36; 1.850 para essa chave?&#34;
          </p>
          <div class="flex flex-wrap items-center gap-gutter-sm pt-gutter-xs">
            <span class="px-gutter-sm py-gutter-xs rounded-full bg-error-container text-on-error-container font-label text-label-md" data-design-text-token="label-md">Golpe do novo número</span>
            <span class="px-gutter-sm py-gutter-xs rounded-full bg-surface-container text-secondary border border-outline-variant font-label text-label-md" data-design-text-token="label-md">Pedido de Pix urgente</span>
          </div>
        </article>
      </section>

      <!-- Risk Level Meter -->
      <section class="rounded-lg bg-surface-container border border-outline-variant p-gutter-lg flex flex-col gap-gutter-md">
        <div class="flex items-center justify-between">
          <span class="font-headline text-title-md text-on-surface" data-design-text-token="title-md">Nível de risco</span>
          <span class="font-mono text-mono-md text-error tabular-nums" data-design-text-token="mono-md">96% Suspeito</span>
        </div>
        <div class="w-full h-2.5 rounded-full bg-surface-container-highest overflow-hidden">
          <div class="h-full w-11/12 rounded-full bg-error"></div>
        </div>
        <p class="font-body text-body-sm text-on-surface-variant text-pretty" data-design-text-token="body-sm">
          Número recém-criado sem vínculo com sua agenda e texto compatível com engenharia social financeira.
        </p>
      </section>

      <!-- Security Guidance -->
      <section class="rounded-lg bg-surface-container-low border border-neon-blue p-gutter-lg flex flex-col gap-gutter-md">
        <div class="flex items-center gap-gutter-sm">
          <span class="material-symbols-outlined text-neon-blue text-title-lg" aria-hidden="true">shield</span>
          <h2 class="font-headline text-title-md text-on-surface" data-design-text-token="title-md">Orientação de segurança</h2>
        </div>
        <ul class="flex flex-col gap-gutter-sm">
          <li class="flex items-start gap-gutter-sm">
            <span class="material-symbols-outlined text-neon-blue text-body-lg shrink-0" aria-hidden="true">check_circle</span>
            <span class="font-body text-body-md text-on-surface-variant" data-design-text-token="body-md">Não faça transferências nem clique em links enviados por este número.</span>
          </li>
          <li class="flex items-start gap-gutter-sm">
            <span class="material-symbols-outlined text-neon-blue text-body-lg shrink-0" aria-hidden="true">check_circle</span>
            <span class="font-body text-body-md text-on-surface-variant" data-design-text-token="body-md">Ligue diretamente para o contato antigo salvo na sua agenda para confirmar.</span>
          </li>
          <li class="flex items-start gap-gutter-sm">
            <span class="material-symbols-outlined text-neon-blue text-body-lg shrink-0" aria-hidden="true">check_circle</span>
            <span class="font-body text-body-md text-on-surface-variant" data-design-text-token="body-md">Bloqueie e denuncie o remetente para proteger outros usuários.</span>
          </li>
        </ul>
      </section>

    </main>

    <!-- Bottom Actions -->
    <footer class="px-page-margin py-gutter-lg border-t border-outline-variant bg-surface-container-lowest grid grid-cols-2 gap-gutter-md">
      <button type="button" class="py-gutter-md px-gutter-lg rounded-full bg-surface-container-high text-secondary border border-outline-variant font-label text-label-lg">
        <span data-design-text-token="label-lg">Ignorar aviso</span>
      </button>
      <button type="button" class="inline-flex items-center justify-center gap-gutter-sm py-gutter-md px-gutter-lg rounded-full bg-error-container text-on-error-container font-label text-label-lg transition-transform duration-state-change active:scale-95">
        <span class="material-symbols-outlined text-title-md" aria-hidden="true">block</span>
        <span data-design-text-token="label-lg">Bloquear</span>
      </button>
    </footer>

  </div>


<script>window.__screen="mensagem";</script>
<script>
(function(){
var A=window.Android;if(!A)return;
var S=window.__screen;
function esc(s){return String(s==null?'':s).replace(/[&<>"]/g,function(c){return {'&':'&amp;','<':'&lt;','>':'&gt;','"':'&quot;'}[c];});}
function two(n){return (n<10?'0':'')+n;}
function hhmm(t){var d=new Date(t);return two(d.getHours())+':'+two(d.getMinutes());}
function dayKey(t){var d=new Date(t);return d.getFullYear()+'-'+d.getMonth()+'-'+d.getDate();}
function dayLabel(t){var n=Date.now();if(dayKey(t)===dayKey(n))return 'Hoje';if(dayKey(t)===dayKey(n-86400000))return 'Ontem';var d=new Date(t);return two(d.getDate())+'/'+two(d.getMonth()+1);}
function dur(s){s=parseInt(s,10)||0;return two(Math.floor(s/60))+':'+two(s%60);}
var EV=[];try{EV=JSON.parse(A.events());}catch(e){}
var SEL={};try{SEL=JSON.parse(A.selected());}catch(e){}
var R={seguro:{k:'safe',label:'Seguro'},desconhecido:{k:'warning',label:'Desconhecido'},suspeito:{k:'error',label:'Suspeito'}};
function rk(e){return R[e&&e.risk]||R.desconhecido;}
var ICON={recebida:'call_received',feita:'call_made',perdida:'call_missed',sms_recebido:'sms',sms_enviado:'sms',whatsapp:'chat'};
function nm(e){return e.name||e.number||'Número oculto';}
function ttl(e){
 if(e.type==='perdida')return 'Perdida: '+nm(e);
 if(e.type==='feita')return 'Para '+nm(e);
 if(e.type==='recebida')return 'De '+nm(e);
 if(e.type==='sms_enviado')return 'SMS para '+nm(e);
 if(e.type==='sms_recebido')return 'SMS de '+nm(e);
 return 'WhatsApp: '+nm(e);
}
function sub(e){var n=(e.number&&e.number!==e.name)?e.number+' • ':'';return n+hhmm(e.t);}
function recolor(el,k){el.className=el.className.replace(/bg-(safe|warning|error)-container/g,'bg-'+k+'-container').replace(/text-on-(safe|warning|error)-container/g,'text-on-'+k+'-container');}
function hide(el){if(el)el.style.display='none';}
function setText(root,test,val){var els=root.querySelectorAll('span,h2,p');for(var i=0;i<els.length;i++){if(els[i].children.length===0&&test(els[i].textContent.trim())){els[i].textContent=val;return els[i];}}return null;}
function eq(s){return function(t){return t===s;};}
function starts(s){return function(t){return t.indexOf(s)===0;};}
var EMPTY='<li class="p-gutter-lg font-body text-body-md text-on-surface-variant">Nenhum evento registrado ainda. Faça ou receba uma ligação, ou receba um SMS, para aparecer aqui.</li>';
function item(e,i){
 var r=rk(e);var box='bg-'+r.k+'-container text-on-'+r.k+'-container';
 return '<li data-i="'+i+'" data-channel="'+esc(e.channel)+'" class="history-item p-gutter-lg flex items-center justify-between gap-gutter-md cursor-pointer">'+
 '<div class="flex items-center gap-gutter-md min-w-0"><div class="w-10 h-10 rounded-full '+box+' flex items-center justify-center shrink-0"><span class="material-symbols-outlined text-title-md">'+(ICON[e.type]||'chat')+'</span></div>'+
 '<div class="flex flex-col gap-gutter-xs min-w-0"><span class="font-headline text-title-md text-on-surface">'+esc(ttl(e))+'</span><span class="font-mono text-mono-sm text-on-surface-variant tabular-nums">'+esc(sub(e))+'</span></div></div>'+
 '<span class="px-gutter-sm py-gutter-xs rounded-full '+box+' font-label text-label-md shrink-0">'+r.label+'</span></li>';
}
function go(e){
 A.select(JSON.stringify(e));
 if(e.type==='recebida')A.nav('chegando');
 else if(e.type==='feita')A.nav('realizada');
 else if(e.type==='perdida')A.nav('resumo');
 else A.nav('mensagem');
}
function bindItems(root){
 var lis=root.querySelectorAll('li[data-i]');
 for(var i=0;i<lis.length;i++){(function(li){li.addEventListener('click',function(){go(EV[parseInt(li.getAttribute('data-i'),10)]);});})(lis[i]);}
}
function addBack(footer){
 if(!footer)return;
 footer.innerHTML='<button type="button" class="w-full py-gutter-lg rounded-full bg-primary-container text-on-primary-container font-label text-label-md">Voltar ao histórico</button>';
 footer.querySelector('button').addEventListener('click',function(){A.nav('historico');});
}
function callReason(e){
 if(e.risk==='seguro')return 'Contato salvo na sua agenda.';
 if(e.risk==='suspeito')return 'Número está na sua lista de números suspeitos.';
 return 'Número fora da sua lista de contatos.';
}
function msgReason(e){
 if(e.risk==='seguro')return 'Remetente salvo na sua agenda.';
 if(e.risk==='suspeito')return 'Remetente está na sua lista de números suspeitos.';
 return 'Remetente fora da sua lista de contatos. Confira antes de responder ou enviar dinheiro.';
}

/* Navegação comum */
var navs=document.querySelectorAll('nav a');
for(var n=0;n<navs.length;n++){(function(a){a.addEventListener('click',function(ev){ev.preventDefault();A.nav((a.getAttribute('href')||'').replace('#',''));});})(navs[n]);}
var backs=document.querySelectorAll('button[aria-label="Voltar"]');
for(var b=0;b<backs.length;b++){backs[b].addEventListener('click',function(){A.nav('historico');});}

if(S==='painel'){
 var now=Date.now(),d30=now-30*86400000;
 var susp=EV.filter(function(e){return e.risk==='suspeito'&&e.t>d30;}).length;
 var calls=EV.filter(function(e){return e.channel==='ligacao';});
 var hoje=dayKey(now);
 var fora=calls.filter(function(e){return dayKey(e.t)===hoje&&e.risk!=='seguro';}).length;
 var arts=document.querySelectorAll('main article');
 if(arts.length>=2){
  var a0=arts[0].children,a1=arts[1].children;
  a0[0].textContent='Alertas suspeitos';a0[1].textContent=susp;a0[2].textContent='Últimos 30 dias';
  a1[0].textContent='Ligações registradas';a1[1].textContent=calls.length;a1[2].textContent=fora+' fora da agenda hoje';
 }
 var ul=document.querySelector('main ul');
 if(ul){ul.innerHTML=EV.length?EV.slice(0,5).map(function(e,i){return item(e,i);}).join(''):EMPTY;bindItems(ul);}
 var sp=document.querySelectorAll('main span');
 for(var s1=0;s1<sp.length;s1++){if(sp[s1].textContent.trim()==='Ver todos'){sp[s1].style.cursor='pointer';sp[s1].addEventListener('click',function(){A.nav('historico');});}}
}

if(S==='historico'){
 var mainH=document.querySelector('main');
 var secs=mainH.querySelectorAll('section');for(var q=0;q<secs.length;q++){secs[q].remove();}
 var box=document.createElement('div');box.className='flex flex-col gap-gutter-xl';mainH.appendChild(box);
 if(!EV.length){box.innerHTML='<p class="font-body text-body-md text-on-surface-variant">Nenhum evento registrado ainda. Faça ou receba uma ligação, ou receba um SMS, para aparecer aqui.</p>';}
 else{
  var groups=[],map={};
  EV.forEach(function(e,i){var k=dayKey(e.t);if(!map[k]){map[k]={label:dayLabel(e.t),items:[]};groups.push(map[k]);}map[k].items.push(item(e,i));});
  box.innerHTML=groups.map(function(g){return '<section class="flex flex-col gap-gutter-md"><h2 class="font-label text-label-md text-secondary uppercase tracking-wider">'+g.label+'</h2><ul class="rounded-lg bg-surface-container border border-outline-variant divide-y divide-outline-variant">'+g.items.join('')+'</ul></section>';}).join('');
  bindItems(box);
 }
}

if(S==='resumo'){
 var mainR=document.querySelector('main');
 var arR=mainR.querySelectorAll('article');
 var tM=arR[0].cloneNode(true),tF=arR[1].cloneNode(true);
 mainR.innerHTML='';
 var callsR=EV.filter(function(e){return e.channel==='ligacao';});
 if(!callsR.length){mainR.innerHTML='<p class="font-body text-body-md text-on-surface-variant">Nenhuma ligação registrada ainda.</p>';}
 callsR.slice(0,30).forEach(function(e){
  var a=(e.type==='perdida'?tM:tF).cloneNode(true);
  var r=rk(e);
  var h=a.querySelector('h2');if(h)h.textContent=nm(e);
  setText(a,starts('+55'),e.number||'Número oculto');
  var bd=setText(a,function(t){return t==='Seguro'||t==='Desconhecido'||t==='Suspeito';},r.label);if(bd)recolor(bd,r.k);
  if(e.type==='perdida'){setText(a,eq('14:18'),hhmm(e.t));}
  else{
   setText(a,eq('Ligação encerrada'),e.type==='feita'?'Ligação feita':'Ligação recebida');
   setText(a,eq('13:45'),hhmm(e.t));
   setText(a,eq('02:18'),dur(e.extra));
  }
  var bt=a.querySelectorAll('button');
  for(var z=0;z<bt.length;z++){(function(btn){
   var t=btn.textContent;
   if(t.indexOf('Ligar de volta')>=0)btn.addEventListener('click',function(){A.callBack(e.number||'');});
   if(t.indexOf('Enviar SMS')>=0)btn.addEventListener('click',function(){A.sms(e.number||'');});
  })(bt[z]);}
  mainR.appendChild(a);
 });
}

if(S==='mensagem'){
 var m=SEL,rm=rk(m);
 var hdr=document.querySelector('header');
 setText(hdr,starts('WhatsApp'),(m.channel==='sms'?'SMS':'WhatsApp')+' • '+(m.number||nm(m)));
 var st=hdr.querySelector('[role=status]');
 if(st){recolor(st,rm.k);var ls=st.querySelectorAll('span');ls[ls.length-1].textContent='Risco '+rm.label;}
 var mainM=document.querySelector('main');var sc=mainM.querySelectorAll('section');
 setText(sc[0],eq('Texto da mensagem interceptada'),'Mensagem analisada');
 setText(sc[0],eq('13:15'),hhmm(m.t));
 var pm=sc[0].querySelector('article p');if(pm)pm.textContent=m.extra||'(texto não disponível)';
 var tg=sc[0].querySelector('article > div');hide(tg);
 var c=sc[1].children;c[0].lastElementChild.textContent=rm.label;hide(c[1]);c[2].textContent=msgReason(m);
 var fb=document.querySelectorAll('footer button');
 for(var f=0;f<fb.length;f++){(function(btn){var t=btn.textContent;if(t.indexOf('Ignorar')>=0)btn.addEventListener('click',function(){A.nav('historico');});if(t.indexOf('Bloquear')>=0)hide(btn);})(fb[f]);}
}

if(S==='chegando'){
 var ce=SEL,key=ce.risk||'desconhecido';
 var cls={seguro:['bg-safe-container text-on-safe-container','verified_user'],desconhecido:['bg-warning-container text-on-warning-container','help'],suspeito:['bg-error-container text-on-error-container','gpp_maybe']}[key]||['bg-warning-container text-on-warning-container','help'];
 document.getElementById('risk-badge').className='inline-flex items-center gap-gutter-xs px-gutter-md py-gutter-xs rounded-full '+cls[0];
 document.getElementById('risk-icon').textContent=cls[1];
 document.getElementById('risk-label').textContent=rk(ce).label;
 document.getElementById('caller-title').textContent='Ligação recebida de '+nm(ce);
 document.getElementById('caller-number').textContent=ce.number||'Número oculto';
 document.getElementById('caller-reason').textContent=callReason(ce);
 hide(document.querySelector('[role=group]'));
 setText(document,eq('Aviso por voz e vibração ativos'),'Atendida às '+hhmm(ce.t)+' • duração '+dur(ce.extra));
 hide(setText(document,starts('São Paulo'),''));
 addBack(document.querySelector('footer'));
}

if(S==='realizada'){
 var re=SEL,rr=rk(re);
 var h1=document.querySelector('main h1');if(h1)h1.textContent='Você ligou para '+nm(re);
 setText(document,starts('+55'),re.number||'Número oculto');
 var tm=document.getElementById('call-timer');if(tm){tm.id='dur';tm.textContent=dur(re.extra);}
 setText(document,eq('Duração em tempo real'),'Duração da ligação');
 var bs=document.querySelector('header [role=status]');
 if(bs){recolor(bs,rr.k);var ss=bs.querySelectorAll('span');ss[ss.length-1].textContent=rr.label;}
 setText(document,eq('Chamada monitorada'),'Ligação feita');
 setText(document,starts('Proteção ativa'),'Hoje às '+hhmm(re.t));
 var mb=document.querySelectorAll('main button');for(var x=0;x<mb.length;x++){hide(mb[x].parentElement);}
 addBack(document.querySelector('footer'));
}

if(S==='ajustes'){
 var keys=['voz','som','vibracao','visual','ligacoes','sms','whatsapp'];
 var sw=document.querySelectorAll('button[role=switch]');
 for(var w=0;w<sw.length;w++){(function(btn,k){
  if(!k)return;
  var want=A.getPref(k);var cur=btn.getAttribute('aria-checked')==='true';
  if(want!==cur){toggleSwitch(btn);}
  btn.addEventListener('click',function(){A.setPref(k,btn.getAttribute('aria-checked')==='true');});
 })(sw[w],keys[w]);}
}

if(S==='onboarding'){
 var s2=document.querySelectorAll('#step-2 button[role=switch]');
 if(s2[0])s2[0].addEventListener('click',function(){A.permissoes();});
 if(s2[1])s2[1].addEventListener('click',function(){A.acessoNotificacoes();});
 window.nextStep=function(){
  if(currentStep<3){goToStep(currentStep+1);return;}
  var ck=document.getElementById('consent-check');if(ck&&!ck.checked)return;
  A.permissoes();A.iniciar();A.concluir();
 };
}
})();

</script>
</body></html>"""

    const val HISTORICO = """<!DOCTYPE html><html lang="pt-BR"><head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Histórico de Ameaças e Ligações — VORTEX IA</title>
  <script src="https://cdn.tailwindcss.com?plugins=forms,container-queries"></script>
  <script id="tailwind-config">/** @type {import('tailwindcss').Config} */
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
        'on-tertiary': '#492900',
        'tertiary-container': '#683D00',
        'on-tertiary-container': '#FFDCBC',
        'error': '#FFB3B6',
        'on-error': '#68001A',
        'error-container': '#920028',
        'on-error-container': '#FFDADA',
        'safe': '#28E289',
        'on-safe': '#00391D',
        'safe-container': '#00522D',
        'on-safe-container': '#59FFA4',
        'warning': '#FFBA4B',
        'on-warning': '#442B00',
        'warning-container': '#624000',
        'on-warning-container': '#FFDDB1',
        'background': '#0B0E14',
        'on-background': '#E1E2EB',
        'surface': '#10131A',
        'surface-dim': '#0B0E14',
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
        'inverse-surface': '#E1E2EB',
        'inverse-on-surface': '#191C22',
        'inverse-primary': '#006591',
        'shadow': '#000000',
        'scrim': '#000000',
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
        'display-lg': ['40px', { lineHeight: '46px', letterSpacing: '-0.5px', fontWeight: '700' }],
        'display-lg-mobile': ['32px', { lineHeight: '38px', letterSpacing: '-0.25px', fontWeight: '700' }],
        'headline-lg': ['28px', { lineHeight: '34px', letterSpacing: '-0.25px', fontWeight: '700' }],
        'headline-md': ['22px', { lineHeight: '28px', letterSpacing: '0px', fontWeight: '600' }],
        'title-lg': ['18px', { lineHeight: '24px', letterSpacing: '0px', fontWeight: '600' }],
        'title-md': ['16px', { lineHeight: '22px', letterSpacing: '0.1px', fontWeight: '600' }],
        'body-lg': ['16px', { lineHeight: '24px', letterSpacing: '0px', fontWeight: '400' }],
        'body-md': ['14px', { lineHeight: '20px', letterSpacing: '0.1px', fontWeight: '400' }],
        'body-sm': ['12px', { lineHeight: '16px', letterSpacing: '0.2px', fontWeight: '400' }],
        'label-lg': ['14px', { lineHeight: '20px', letterSpacing: '0.2px', fontWeight: '600' }],
        'label-md': ['12px', { lineHeight: '16px', letterSpacing: '0.4px', fontWeight: '600' }],
        'label-sm': ['11px', { lineHeight: '14px', letterSpacing: '0.5px', fontWeight: '600' }],
        'mono-lg': ['24px', { lineHeight: '30px', letterSpacing: '-0.2px', fontWeight: '600' }],
        'mono-md': ['14px', { lineHeight: '20px', letterSpacing: '0px', fontWeight: '500' }],
        'mono-sm': ['12px', { lineHeight: '16px', letterSpacing: '0.2px', fontWeight: '500' }],
      },
      transitionDuration: {
        'state-change': '100ms',
        'alert-enter': '220ms',
        'alert-exit': '150ms',
      },
      transitionDelay: {
        'state-change': '0ms',
        'alert-enter': '0ms',
        'alert-exit': '0ms',
      },
      transitionTimingFunction: {
        'state-change': 'ease-out',
        'alert-enter': 'cubic-bezier(0.2, 0, 0, 1)',
        'alert-exit': 'cubic-bezier(0.3, 0, 1, 1)',
      },
    },
  },
};
if (typeof module !== 'undefined') module.exports = globalThis.tailwind.config;
</script>
  <link href="https://fonts.googleapis.com/css2?family=Albert+Sans:wght@500;600;700&amp;family=Commissioner:wght@400;500;600&amp;family=Spline+Sans+Mono:wght@500;600&amp;display=swap" rel="stylesheet">
  <link href="https://fonts.googleapis.com/css2?family=Material+Symbols+Outlined:wght,FILL@100..700,0..1&amp;display=block" rel="stylesheet">
  <style>
    .material-symbols-outlined, .material-symbols-rounded, .material-symbols-sharp, .material-icons {
      display: inline-block; width: 1em; height: 1em; line-height: 1 !important;
      box-sizing: content-box; overflow: hidden; white-space: nowrap; direction: ltr; vertical-align: middle;
    }
    [hidden] { display: none !important; }
  </style>
</head>
<body class="bg-background text-on-background font-body antialiased">
  <div class="min-h-[884px] max-w-md mx-auto bg-background flex flex-col justify-between" data-stitch-vh="min-h-[884px]===min-h-screen">

    <!-- Shared App Header -->
    <header class="sticky top-0 z-20 bg-surface-container-lowest border-b border-outline-variant px-page-margin py-gutter-lg flex items-center justify-between">
      <div class="flex items-center gap-gutter-sm">
        <svg width="32" height="32" viewBox="0 0 64 64" fill="none" aria-hidden="true">
          <path d="M32 6C46.36 6 58 17.64 58 32C58 46.36 46.36 58 32 58C17.64 58 6 46.36 6 32C6 21.8 11.88 12.97 20.43 8.72" stroke="#00B4FF" stroke-width="2.5" stroke-linecap="round"></path>
          <path d="M32 13C42.49 13 51 21.51 51 32C51 42.49 42.49 51 32 51C23.5 51 16.3 45.41 13.88 37.7" stroke="#89CEFF" stroke-width="1.8" stroke-linecap="round" stroke-dasharray="4 3"></path>
          <path d="M21 20L32 45L43 20H36.5L32 31.5L27.5 20H21Z" fill="#07090D" stroke="#00B4FF" stroke-width="2.2" stroke-linejoin="round"></path>
        </svg>
        <span class="font-headline text-title-lg text-on-surface" data-design-text-token="title-lg">VORTEX IA</span>
      </div>
      <span class="inline-flex items-center gap-gutter-xs px-gutter-md py-gutter-xs rounded-full bg-safe-container text-on-safe-container" role="status">
        <span class="w-2 h-2 rounded-full bg-safe"></span>
        <span class="font-label text-label-md" data-design-text-token="label-md">Monitorando</span>
      </span>
    </header>

    <!-- Main History Content -->
    <main class="flex-1 px-page-margin py-gutter-xl flex flex-col gap-gutter-xl pb-24">

      <div class="flex flex-col gap-gutter-xs">
        <h1 class="font-headline text-headline-lg text-on-surface" data-design-text-token="headline-lg">Histórico de ameaças e ligações</h1>
        <p class="font-body text-body-md text-on-surface-variant" data-design-text-token="body-md">Registro completo das análises feitas pela VORTEX IA.</p>
      </div>

      <!-- Channel Filter Chips -->
      <div class="flex items-center gap-gutter-sm overflow-x-auto" role="tablist" aria-label="Filtrar por canal">
        <button type="button" onclick="filterHistory(&#39;todos&#39;, this)" class="filter-tab px-gutter-lg py-gutter-sm rounded-full bg-primary-container text-on-primary-container font-label text-label-md shrink-0">
          <span data-design-text-token="label-md">Todos</span>
        </button>
        <button type="button" onclick="filterHistory(&#39;ligacao&#39;, this)" class="filter-tab px-gutter-lg py-gutter-sm rounded-full bg-surface-container text-on-surface-variant border border-outline-variant font-label text-label-md shrink-0">
          <span data-design-text-token="label-md">Ligações</span>
        </button>
        <button type="button" onclick="filterHistory(&#39;sms&#39;, this)" class="filter-tab px-gutter-lg py-gutter-sm rounded-full bg-surface-container text-on-surface-variant border border-outline-variant font-label text-label-md shrink-0">
          <span data-design-text-token="label-md">SMS</span>
        </button>
        <button type="button" onclick="filterHistory(&#39;whatsapp&#39;, this)" class="filter-tab px-gutter-lg py-gutter-sm rounded-full bg-surface-container text-on-surface-variant border border-outline-variant font-label text-label-md shrink-0">
          <span data-design-text-token="label-md">WhatsApp</span>
        </button>
      </div>

      <!-- Today Group -->
      <section class="flex flex-col gap-gutter-md">
        <h2 class="font-label text-label-md text-secondary uppercase tracking-wider" data-design-text-token="label-md">Hoje</h2>
        <ul class="rounded-lg bg-surface-container border border-outline-variant divide-y divide-outline-variant">
          <li data-channel="ligacao" class="history-item p-gutter-lg flex items-center justify-between gap-gutter-md">
            <div class="flex items-center gap-gutter-md min-w-0">
              <div class="w-10 h-10 rounded-full bg-error-container text-on-error-container flex items-center justify-center shrink-0">
                <span class="material-symbols-outlined text-title-md" aria-hidden="true">call</span>
              </div>
              <div class="flex flex-col gap-gutter-xs min-w-0">
                <span class="font-headline text-title-md text-on-surface" data-design-text-token="title-md">Central Falsa — Banco</span>
                <span class="font-mono text-mono-sm text-on-surface-variant tabular-nums" data-design-text-token="mono-sm">+55 (11) 4002-8922 • 14:32</span>
              </div>
            </div>
            <span class="px-gutter-sm py-gutter-xs rounded-full bg-error-container text-on-error-container font-label text-label-md shrink-0" data-design-text-token="label-md">Suspeito</span>
          </li>

          <li data-channel="ligacao" class="history-item p-gutter-lg flex items-center justify-between gap-gutter-md">
            <div class="flex items-center gap-gutter-md min-w-0">
              <div class="w-10 h-10 rounded-full bg-safe-container text-on-safe-container flex items-center justify-center shrink-0">
                <span class="material-symbols-outlined text-title-md" aria-hidden="true">call_missed</span>
              </div>
              <div class="flex flex-col gap-gutter-xs min-w-0">
                <span class="font-headline text-title-md text-on-surface" data-design-text-token="title-md">Dra. Camila Mendes</span>
                <span class="font-mono text-mono-sm text-on-surface-variant tabular-nums" data-design-text-token="mono-sm">+55 (11) 98765-4321 • 14:18</span>
              </div>
            </div>
            <span class="px-gutter-sm py-gutter-xs rounded-full bg-safe-container text-on-safe-container font-label text-label-md shrink-0" data-design-text-token="label-md">Seguro</span>
          </li>

          <li data-channel="whatsapp" class="history-item p-gutter-lg flex items-center justify-between gap-gutter-md">
            <div class="flex items-center gap-gutter-md min-w-0">
              <div class="w-10 h-10 rounded-full bg-error-container text-on-error-container flex items-center justify-center shrink-0">
                <span class="material-symbols-outlined text-title-md" aria-hidden="true">chat</span>
              </div>
              <div class="flex flex-col gap-gutter-xs min-w-0">
                <span class="font-headline text-title-md text-on-surface" data-design-text-token="title-md">Golpe do novo número</span>
                <span class="font-mono text-mono-sm text-on-surface-variant tabular-nums" data-design-text-token="mono-sm">+55 (21) 99412-0811 • 13:15</span>
              </div>
            </div>
            <span class="px-gutter-sm py-gutter-xs rounded-full bg-error-container text-on-error-container font-label text-label-md shrink-0" data-design-text-token="label-md">Suspeito</span>
          </li>

          <li data-channel="sms" class="history-item p-gutter-lg flex items-center justify-between gap-gutter-md">
            <div class="flex items-center gap-gutter-md min-w-0">
              <div class="w-10 h-10 rounded-full bg-warning-container text-on-warning-container flex items-center justify-center shrink-0">
                <span class="material-symbols-outlined text-title-md" aria-hidden="true">sms</span>
              </div>
              <div class="flex flex-col gap-gutter-xs min-w-0">
                <span class="font-headline text-title-md text-on-surface" data-design-text-token="title-md">SMS: Entrega pendente</span>
                <span class="font-mono text-mono-sm text-on-surface-variant tabular-nums" data-design-text-token="mono-sm">28490 • 11:08</span>
              </div>
            </div>
            <span class="px-gutter-sm py-gutter-xs rounded-full bg-warning-container text-on-warning-container font-label text-label-md shrink-0" data-design-text-token="label-md">Desconhecido</span>
          </li>
        </ul>
      </section>

      <!-- Yesterday Group -->
      <section class="flex flex-col gap-gutter-md">
        <h2 class="font-label text-label-md text-secondary uppercase tracking-wider" data-design-text-token="label-md">Ontem</h2>
        <ul class="rounded-lg bg-surface-container border border-outline-variant divide-y divide-outline-variant">
          <li data-channel="ligacao" class="history-item p-gutter-lg flex items-center justify-between gap-gutter-md">
            <div class="flex items-center gap-gutter-md min-w-0">
              <div class="w-10 h-10 rounded-full bg-safe-container text-on-safe-container flex items-center justify-center shrink-0">
                <span class="material-symbols-outlined text-title-md" aria-hidden="true">call_made</span>
              </div>
              <div class="flex flex-col gap-gutter-xs min-w-0">
                <span class="font-headline text-title-md text-on-surface" data-design-text-token="title-md">João Silva</span>
                <span class="font-mono text-mono-sm text-on-surface-variant tabular-nums" data-design-text-token="mono-sm">+55 (11) 98210-4409 • 19:04</span>
              </div>
            </div>
            <span class="px-gutter-sm py-gutter-xs rounded-full bg-safe-container text-on-safe-container font-label text-label-md shrink-0" data-design-text-token="label-md">Seguro</span>
          </li>

          <li data-channel="sms" class="history-item p-gutter-lg flex items-center justify-between gap-gutter-md">
            <div class="flex items-center gap-gutter-md min-w-0">
              <div class="w-10 h-10 rounded-full bg-error-container text-on-error-container flex items-center justify-center shrink-0">
                <span class="material-symbols-outlined text-title-md" aria-hidden="true">sms</span>
              </div>
              <div class="flex flex-col gap-gutter-xs min-w-0">
                <span class="font-headline text-title-md text-on-surface" data-design-text-token="title-md">Link falso de pontos</span>
                <span class="font-mono text-mono-sm text-on-surface-variant tabular-nums" data-design-text-token="mono-sm">29114 • 16:40</span>
              </div>
            </div>
            <span class="px-gutter-sm py-gutter-xs rounded-full bg-error-container text-on-error-container font-label text-label-md shrink-0" data-design-text-token="label-md">Suspeito</span>
          </li>
        </ul>
      </section>

    </main>

    <!-- Shared Bottom Navigation -->
    <nav aria-label="Navegação principal" class="fixed bottom-0 left-0 right-0 max-w-md mx-auto z-20 bg-surface-container-lowest border-t border-outline-variant px-gutter-lg py-gutter-sm grid grid-cols-3">
      <a href="#painel" class="flex flex-col items-center justify-center gap-gutter-xs py-gutter-xs text-on-surface-variant hover:text-on-surface">
        <span class="material-symbols-outlined text-title-lg" aria-hidden="true">shield</span>
        <span class="font-label text-label-md" data-design-text-token="label-md">Painel</span>
      </a>
      <a href="#historico" aria-current="page" class="flex flex-col items-center justify-center gap-gutter-xs py-gutter-xs text-neon-blue">
        <span class="material-symbols-outlined text-title-lg" style="font-variation-settings: &#39;FILL&#39; 1;" aria-hidden="true">history</span>
        <span class="font-label text-label-md" data-design-text-token="label-md">Histórico</span>
      </a>
      <a href="#ajustes" class="flex flex-col items-center justify-center gap-gutter-xs py-gutter-xs text-on-surface-variant hover:text-on-surface">
        <span class="material-symbols-outlined text-title-lg" aria-hidden="true">tune</span>
        <span class="font-label text-label-md" data-design-text-token="label-md">Ajustes</span>
      </a>
    </nav>

  </div>

  <script>
    function filterHistory(channel, btn) {
      document.querySelectorAll('.filter-tab').forEach(tab => {
        tab.className = 'filter-tab px-gutter-lg py-gutter-sm rounded-full bg-surface-container text-on-surface-variant border border-outline-variant font-label text-label-md shrink-0';
      });
      btn.className = 'filter-tab px-gutter-lg py-gutter-sm rounded-full bg-primary-container text-on-primary-container font-label text-label-md shrink-0';

      document.querySelectorAll('.history-item').forEach(item => {
        item.hidden = !(channel === 'todos' || item.dataset.channel === channel);
      });
    }
  </script>


<script>window.__screen="historico";</script>
<script>
(function(){
var A=window.Android;if(!A)return;
var S=window.__screen;
function esc(s){return String(s==null?'':s).replace(/[&<>"]/g,function(c){return {'&':'&amp;','<':'&lt;','>':'&gt;','"':'&quot;'}[c];});}
function two(n){return (n<10?'0':'')+n;}
function hhmm(t){var d=new Date(t);return two(d.getHours())+':'+two(d.getMinutes());}
function dayKey(t){var d=new Date(t);return d.getFullYear()+'-'+d.getMonth()+'-'+d.getDate();}
function dayLabel(t){var n=Date.now();if(dayKey(t)===dayKey(n))return 'Hoje';if(dayKey(t)===dayKey(n-86400000))return 'Ontem';var d=new Date(t);return two(d.getDate())+'/'+two(d.getMonth()+1);}
function dur(s){s=parseInt(s,10)||0;return two(Math.floor(s/60))+':'+two(s%60);}
var EV=[];try{EV=JSON.parse(A.events());}catch(e){}
var SEL={};try{SEL=JSON.parse(A.selected());}catch(e){}
var R={seguro:{k:'safe',label:'Seguro'},desconhecido:{k:'warning',label:'Desconhecido'},suspeito:{k:'error',label:'Suspeito'}};
function rk(e){return R[e&&e.risk]||R.desconhecido;}
var ICON={recebida:'call_received',feita:'call_made',perdida:'call_missed',sms_recebido:'sms',sms_enviado:'sms',whatsapp:'chat'};
function nm(e){return e.name||e.number||'Número oculto';}
function ttl(e){
 if(e.type==='perdida')return 'Perdida: '+nm(e);
 if(e.type==='feita')return 'Para '+nm(e);
 if(e.type==='recebida')return 'De '+nm(e);
 if(e.type==='sms_enviado')return 'SMS para '+nm(e);
 if(e.type==='sms_recebido')return 'SMS de '+nm(e);
 return 'WhatsApp: '+nm(e);
}
function sub(e){var n=(e.number&&e.number!==e.name)?e.number+' • ':'';return n+hhmm(e.t);}
function recolor(el,k){el.className=el.className.replace(/bg-(safe|warning|error)-container/g,'bg-'+k+'-container').replace(/text-on-(safe|warning|error)-container/g,'text-on-'+k+'-container');}
function hide(el){if(el)el.style.display='none';}
function setText(root,test,val){var els=root.querySelectorAll('span,h2,p');for(var i=0;i<els.length;i++){if(els[i].children.length===0&&test(els[i].textContent.trim())){els[i].textContent=val;return els[i];}}return null;}
function eq(s){return function(t){return t===s;};}
function starts(s){return function(t){return t.indexOf(s)===0;};}
var EMPTY='<li class="p-gutter-lg font-body text-body-md text-on-surface-variant">Nenhum evento registrado ainda. Faça ou receba uma ligação, ou receba um SMS, para aparecer aqui.</li>';
function item(e,i){
 var r=rk(e);var box='bg-'+r.k+'-container text-on-'+r.k+'-container';
 return '<li data-i="'+i+'" data-channel="'+esc(e.channel)+'" class="history-item p-gutter-lg flex items-center justify-between gap-gutter-md cursor-pointer">'+
 '<div class="flex items-center gap-gutter-md min-w-0"><div class="w-10 h-10 rounded-full '+box+' flex items-center justify-center shrink-0"><span class="material-symbols-outlined text-title-md">'+(ICON[e.type]||'chat')+'</span></div>'+
 '<div class="flex flex-col gap-gutter-xs min-w-0"><span class="font-headline text-title-md text-on-surface">'+esc(ttl(e))+'</span><span class="font-mono text-mono-sm text-on-surface-variant tabular-nums">'+esc(sub(e))+'</span></div></div>'+
 '<span class="px-gutter-sm py-gutter-xs rounded-full '+box+' font-label text-label-md shrink-0">'+r.label+'</span></li>';
}
function go(e){
 A.select(JSON.stringify(e));
 if(e.type==='recebida')A.nav('chegando');
 else if(e.type==='feita')A.nav('realizada');
 else if(e.type==='perdida')A.nav('resumo');
 else A.nav('mensagem');
}
function bindItems(root){
 var lis=root.querySelectorAll('li[data-i]');
 for(var i=0;i<lis.length;i++){(function(li){li.addEventListener('click',function(){go(EV[parseInt(li.getAttribute('data-i'),10)]);});})(lis[i]);}
}
function addBack(footer){
 if(!footer)return;
 footer.innerHTML='<button type="button" class="w-full py-gutter-lg rounded-full bg-primary-container text-on-primary-container font-label text-label-md">Voltar ao histórico</button>';
 footer.querySelector('button').addEventListener('click',function(){A.nav('historico');});
}
function callReason(e){
 if(e.risk==='seguro')return 'Contato salvo na sua agenda.';
 if(e.risk==='suspeito')return 'Número está na sua lista de números suspeitos.';
 return 'Número fora da sua lista de contatos.';
}
function msgReason(e){
 if(e.risk==='seguro')return 'Remetente salvo na sua agenda.';
 if(e.risk==='suspeito')return 'Remetente está na sua lista de números suspeitos.';
 return 'Remetente fora da sua lista de contatos. Confira antes de responder ou enviar dinheiro.';
}

/* Navegação comum */
var navs=document.querySelectorAll('nav a');
for(var n=0;n<navs.length;n++){(function(a){a.addEventListener('click',function(ev){ev.preventDefault();A.nav((a.getAttribute('href')||'').replace('#',''));});})(navs[n]);}
var backs=document.querySelectorAll('button[aria-label="Voltar"]');
for(var b=0;b<backs.length;b++){backs[b].addEventListener('click',function(){A.nav('historico');});}

if(S==='painel'){
 var now=Date.now(),d30=now-30*86400000;
 var susp=EV.filter(function(e){return e.risk==='suspeito'&&e.t>d30;}).length;
 var calls=EV.filter(function(e){return e.channel==='ligacao';});
 var hoje=dayKey(now);
 var fora=calls.filter(function(e){return dayKey(e.t)===hoje&&e.risk!=='seguro';}).length;
 var arts=document.querySelectorAll('main article');
 if(arts.length>=2){
  var a0=arts[0].children,a1=arts[1].children;
  a0[0].textContent='Alertas suspeitos';a0[1].textContent=susp;a0[2].textContent='Últimos 30 dias';
  a1[0].textContent='Ligações registradas';a1[1].textContent=calls.length;a1[2].textContent=fora+' fora da agenda hoje';
 }
 var ul=document.querySelector('main ul');
 if(ul){ul.innerHTML=EV.length?EV.slice(0,5).map(function(e,i){return item(e,i);}).join(''):EMPTY;bindItems(ul);}
 var sp=document.querySelectorAll('main span');
 for(var s1=0;s1<sp.length;s1++){if(sp[s1].textContent.trim()==='Ver todos'){sp[s1].style.cursor='pointer';sp[s1].addEventListener('click',function(){A.nav('historico');});}}
}

if(S==='historico'){
 var mainH=document.querySelector('main');
 var secs=mainH.querySelectorAll('section');for(var q=0;q<secs.length;q++){secs[q].remove();}
 var box=document.createElement('div');box.className='flex flex-col gap-gutter-xl';mainH.appendChild(box);
 if(!EV.length){box.innerHTML='<p class="font-body text-body-md text-on-surface-variant">Nenhum evento registrado ainda. Faça ou receba uma ligação, ou receba um SMS, para aparecer aqui.</p>';}
 else{
  var groups=[],map={};
  EV.forEach(function(e,i){var k=dayKey(e.t);if(!map[k]){map[k]={label:dayLabel(e.t),items:[]};groups.push(map[k]);}map[k].items.push(item(e,i));});
  box.innerHTML=groups.map(function(g){return '<section class="flex flex-col gap-gutter-md"><h2 class="font-label text-label-md text-secondary uppercase tracking-wider">'+g.label+'</h2><ul class="rounded-lg bg-surface-container border border-outline-variant divide-y divide-outline-variant">'+g.items.join('')+'</ul></section>';}).join('');
  bindItems(box);
 }
}

if(S==='resumo'){
 var mainR=document.querySelector('main');
 var arR=mainR.querySelectorAll('article');
 var tM=arR[0].cloneNode(true),tF=arR[1].cloneNode(true);
 mainR.innerHTML='';
 var callsR=EV.filter(function(e){return e.channel==='ligacao';});
 if(!callsR.length){mainR.innerHTML='<p class="font-body text-body-md text-on-surface-variant">Nenhuma ligação registrada ainda.</p>';}
 callsR.slice(0,30).forEach(function(e){
  var a=(e.type==='perdida'?tM:tF).cloneNode(true);
  var r=rk(e);
  var h=a.querySelector('h2');if(h)h.textContent=nm(e);
  setText(a,starts('+55'),e.number||'Número oculto');
  var bd=setText(a,function(t){return t==='Seguro'||t==='Desconhecido'||t==='Suspeito';},r.label);if(bd)recolor(bd,r.k);
  if(e.type==='perdida'){setText(a,eq('14:18'),hhmm(e.t));}
  else{
   setText(a,eq('Ligação encerrada'),e.type==='feita'?'Ligação feita':'Ligação recebida');
   setText(a,eq('13:45'),hhmm(e.t));
   setText(a,eq('02:18'),dur(e.extra));
  }
  var bt=a.querySelectorAll('button');
  for(var z=0;z<bt.length;z++){(function(btn){
   var t=btn.textContent;
   if(t.indexOf('Ligar de volta')>=0)btn.addEventListener('click',function(){A.callBack(e.number||'');});
   if(t.indexOf('Enviar SMS')>=0)btn.addEventListener('click',function(){A.sms(e.number||'');});
  })(bt[z]);}
  mainR.appendChild(a);
 });
}

if(S==='mensagem'){
 var m=SEL,rm=rk(m);
 var hdr=document.querySelector('header');
 setText(hdr,starts('WhatsApp'),(m.channel==='sms'?'SMS':'WhatsApp')+' • '+(m.number||nm(m)));
 var st=hdr.querySelector('[role=status]');
 if(st){recolor(st,rm.k);var ls=st.querySelectorAll('span');ls[ls.length-1].textContent='Risco '+rm.label;}
 var mainM=document.querySelector('main');var sc=mainM.querySelectorAll('section');
 setText(sc[0],eq('Texto da mensagem interceptada'),'Mensagem analisada');
 setText(sc[0],eq('13:15'),hhmm(m.t));
 var pm=sc[0].querySelector('article p');if(pm)pm.textContent=m.extra||'(texto não disponível)';
 var tg=sc[0].querySelector('article > div');hide(tg);
 var c=sc[1].children;c[0].lastElementChild.textContent=rm.label;hide(c[1]);c[2].textContent=msgReason(m);
 var fb=document.querySelectorAll('footer button');
 for(var f=0;f<fb.length;f++){(function(btn){var t=btn.textContent;if(t.indexOf('Ignorar')>=0)btn.addEventListener('click',function(){A.nav('historico');});if(t.indexOf('Bloquear')>=0)hide(btn);})(fb[f]);}
}

if(S==='chegando'){
 var ce=SEL,key=ce.risk||'desconhecido';
 var cls={seguro:['bg-safe-container text-on-safe-container','verified_user'],desconhecido:['bg-warning-container text-on-warning-container','help'],suspeito:['bg-error-container text-on-error-container','gpp_maybe']}[key]||['bg-warning-container text-on-warning-container','help'];
 document.getElementById('risk-badge').className='inline-flex items-center gap-gutter-xs px-gutter-md py-gutter-xs rounded-full '+cls[0];
 document.getElementById('risk-icon').textContent=cls[1];
 document.getElementById('risk-label').textContent=rk(ce).label;
 document.getElementById('caller-title').textContent='Ligação recebida de '+nm(ce);
 document.getElementById('caller-number').textContent=ce.number||'Número oculto';
 document.getElementById('caller-reason').textContent=callReason(ce);
 hide(document.querySelector('[role=group]'));
 setText(document,eq('Aviso por voz e vibração ativos'),'Atendida às '+hhmm(ce.t)+' • duração '+dur(ce.extra));
 hide(setText(document,starts('São Paulo'),''));
 addBack(document.querySelector('footer'));
}

if(S==='realizada'){
 var re=SEL,rr=rk(re);
 var h1=document.querySelector('main h1');if(h1)h1.textContent='Você ligou para '+nm(re);
 setText(document,starts('+55'),re.number||'Número oculto');
 var tm=document.getElementById('call-timer');if(tm){tm.id='dur';tm.textContent=dur(re.extra);}
 setText(document,eq('Duração em tempo real'),'Duração da ligação');
 var bs=document.querySelector('header [role=status]');
 if(bs){recolor(bs,rr.k);var ss=bs.querySelectorAll('span');ss[ss.length-1].textContent=rr.label;}
 setText(document,eq('Chamada monitorada'),'Ligação feita');
 setText(document,starts('Proteção ativa'),'Hoje às '+hhmm(re.t));
 var mb=document.querySelectorAll('main button');for(var x=0;x<mb.length;x++){hide(mb[x].parentElement);}
 addBack(document.querySelector('footer'));
}

if(S==='ajustes'){
 var keys=['voz','som','vibracao','visual','ligacoes','sms','whatsapp'];
 var sw=document.querySelectorAll('button[role=switch]');
 for(var w=0;w<sw.length;w++){(function(btn,k){
  if(!k)return;
  var want=A.getPref(k);var cur=btn.getAttribute('aria-checked')==='true';
  if(want!==cur){toggleSwitch(btn);}
  btn.addEventListener('click',function(){A.setPref(k,btn.getAttribute('aria-checked')==='true');});
 })(sw[w],keys[w]);}
}

if(S==='onboarding'){
 var s2=document.querySelectorAll('#step-2 button[role=switch]');
 if(s2[0])s2[0].addEventListener('click',function(){A.permissoes();});
 if(s2[1])s2[1].addEventListener('click',function(){A.acessoNotificacoes();});
 window.nextStep=function(){
  if(currentStep<3){goToStep(currentStep+1);return;}
  var ck=document.getElementById('consent-check');if(ck&&!ck.checked)return;
  A.permissoes();A.iniciar();A.concluir();
 };
}
})();

</script>
</body></html>"""

    const val AJUSTES = """<!DOCTYPE html><html lang="pt-BR"><head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Configurações — VORTEX IA</title>
  <script src="https://cdn.tailwindcss.com?plugins=forms,container-queries"></script>
  <script id="tailwind-config">/** @type {import('tailwindcss').Config} */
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
        'on-tertiary': '#492900',
        'tertiary-container': '#683D00',
        'on-tertiary-container': '#FFDCBC',
        'error': '#FFB3B6',
        'on-error': '#68001A',
        'error-container': '#920028',
        'on-error-container': '#FFDADA',
        'safe': '#28E289',
        'on-safe': '#00391D',
        'safe-container': '#00522D',
        'on-safe-container': '#59FFA4',
        'warning': '#FFBA4B',
        'on-warning': '#442B00',
        'warning-container': '#624000',
        'on-warning-container': '#FFDDB1',
        'background': '#0B0E14',
        'on-background': '#E1E2EB',
        'surface': '#10131A',
        'surface-dim': '#0B0E14',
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
        'inverse-surface': '#E1E2EB',
        'inverse-on-surface': '#191C22',
        'inverse-primary': '#006591',
        'shadow': '#000000',
        'scrim': '#000000',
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
        'display-lg': ['40px', { lineHeight: '46px', letterSpacing: '-0.5px', fontWeight: '700' }],
        'display-lg-mobile': ['32px', { lineHeight: '38px', letterSpacing: '-0.25px', fontWeight: '700' }],
        'headline-lg': ['28px', { lineHeight: '34px', letterSpacing: '-0.25px', fontWeight: '700' }],
        'headline-md': ['22px', { lineHeight: '28px', letterSpacing: '0px', fontWeight: '600' }],
        'title-lg': ['18px', { lineHeight: '24px', letterSpacing: '0px', fontWeight: '600' }],
        'title-md': ['16px', { lineHeight: '22px', letterSpacing: '0.1px', fontWeight: '600' }],
        'body-lg': ['16px', { lineHeight: '24px', letterSpacing: '0px', fontWeight: '400' }],
        'body-md': ['14px', { lineHeight: '20px', letterSpacing: '0.1px', fontWeight: '400' }],
        'body-sm': ['12px', { lineHeight: '16px', letterSpacing: '0.2px', fontWeight: '400' }],
        'label-lg': ['14px', { lineHeight: '20px', letterSpacing: '0.2px', fontWeight: '600' }],
        'label-md': ['12px', { lineHeight: '16px', letterSpacing: '0.4px', fontWeight: '600' }],
        'label-sm': ['11px', { lineHeight: '14px', letterSpacing: '0.5px', fontWeight: '600' }],
        'mono-lg': ['24px', { lineHeight: '30px', letterSpacing: '-0.2px', fontWeight: '600' }],
        'mono-md': ['14px', { lineHeight: '20px', letterSpacing: '0px', fontWeight: '500' }],
        'mono-sm': ['12px', { lineHeight: '16px', letterSpacing: '0.2px', fontWeight: '500' }],
      },
      transitionDuration: {
        'state-change': '100ms',
        'alert-enter': '220ms',
        'alert-exit': '150ms',
      },
      transitionDelay: {
        'state-change': '0ms',
        'alert-enter': '0ms',
        'alert-exit': '0ms',
      },
      transitionTimingFunction: {
        'state-change': 'ease-out',
        'alert-enter': 'cubic-bezier(0.2, 0, 0, 1)',
        'alert-exit': 'cubic-bezier(0.3, 0, 1, 1)',
      },
    },
  },
};
if (typeof module !== 'undefined') module.exports = globalThis.tailwind.config;
</script>
  <link href="https://fonts.googleapis.com/css2?family=Albert+Sans:wght@500;600;700&amp;family=Commissioner:wght@400;500;600&amp;family=Spline+Sans+Mono:wght@500;600&amp;display=swap" rel="stylesheet">
  <link href="https://fonts.googleapis.com/css2?family=Material+Symbols+Outlined:wght,FILL@100..700,0..1&amp;display=block" rel="stylesheet">
  <style>
    .material-symbols-outlined, .material-symbols-rounded, .material-symbols-sharp, .material-icons {
      display: inline-block; width: 1em; height: 1em; line-height: 1 !important;
      box-sizing: content-box; overflow: hidden; white-space: nowrap; direction: ltr; vertical-align: middle;
    }
    [hidden] { display: none !important; }
  </style>
</head>
<body class="bg-background text-on-background font-body antialiased">
  <div class="min-h-[884px] max-w-md mx-auto bg-background flex flex-col justify-between" data-stitch-vh="min-h-[884px]===min-h-screen">

    <!-- Shared App Header -->
    <header class="sticky top-0 z-20 bg-surface-container-lowest border-b border-outline-variant px-page-margin py-gutter-lg flex items-center justify-between">
      <div class="flex items-center gap-gutter-sm">
        <svg width="32" height="32" viewBox="0 0 64 64" fill="none" aria-hidden="true">
          <path d="M32 6C46.36 6 58 17.64 58 32C58 46.36 46.36 58 32 58C17.64 58 6 46.36 6 32C6 21.8 11.88 12.97 20.43 8.72" stroke="#00B4FF" stroke-width="2.5" stroke-linecap="round"></path>
          <path d="M32 13C42.49 13 51 21.51 51 32C51 42.49 42.49 51 32 51C23.5 51 16.3 45.41 13.88 37.7" stroke="#89CEFF" stroke-width="1.8" stroke-linecap="round" stroke-dasharray="4 3"></path>
          <path d="M21 20L32 45L43 20H36.5L32 31.5L27.5 20H21Z" fill="#07090D" stroke="#00B4FF" stroke-width="2.2" stroke-linejoin="round"></path>
        </svg>
        <span class="font-headline text-title-lg text-on-surface" data-design-text-token="title-lg">VORTEX IA</span>
      </div>
      <span class="inline-flex items-center gap-gutter-xs px-gutter-md py-gutter-xs rounded-full bg-safe-container text-on-safe-container" role="status">
        <span class="w-2 h-2 rounded-full bg-safe"></span>
        <span class="font-label text-label-md" data-design-text-token="label-md">Monitorando</span>
      </span>
    </header>

    <!-- Main Settings Content -->
    <main class="flex-1 px-page-margin py-gutter-xl flex flex-col gap-gutter-xl pb-24">

      <div class="flex flex-col gap-gutter-xs">
        <h1 class="font-headline text-headline-lg text-on-surface" data-design-text-token="headline-lg">Configurações de aviso</h1>
        <p class="font-body text-body-md text-on-surface-variant" data-design-text-token="body-md">Personalize como o VORTEX IA avisa sobre riscos em ligações, SMS e WhatsApp.</p>
      </div>

      <!-- Alert Modalities -->
      <section class="flex flex-col gap-gutter-md">
        <h2 class="font-label text-label-md text-secondary uppercase tracking-wider" data-design-text-token="label-md">Formatos de alerta</h2>
        <div class="rounded-lg bg-surface-container border border-outline-variant divide-y divide-outline-variant">

          <label class="p-gutter-lg flex items-center justify-between gap-gutter-md cursor-pointer">
            <div class="flex items-center gap-gutter-md">
              <span class="material-symbols-outlined text-neon-blue text-title-lg" aria-hidden="true">record_voice_over</span>
              <div class="flex flex-col gap-gutter-xs">
                <span class="font-headline text-title-md text-on-surface" data-design-text-token="title-md">Aviso por voz</span>
                <span class="font-body text-body-sm text-on-surface-variant" data-design-text-token="body-sm">Fala o risco da chamada antes de você atender.</span>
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
                <span class="font-headline text-title-md text-on-surface" data-design-text-token="title-md">Som de alerta</span>
                <span class="font-body text-body-sm text-on-surface-variant" data-design-text-token="body-sm">Toque sonoro distinto para ameaças detectadas.</span>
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
                <span class="font-headline text-title-md text-on-surface" data-design-text-token="title-md">Vibração</span>
                <span class="font-body text-body-sm text-on-surface-variant" data-design-text-token="body-sm">Pulso duplo imediato em números suspeitos.</span>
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
                <span class="font-headline text-title-md text-on-surface" data-design-text-token="title-md">Notificação visual</span>
                <span class="font-body text-body-sm text-on-surface-variant" data-design-text-token="body-sm">Card flutuante no topo da tela com nível de risco.</span>
              </div>
            </div>
            <button type="button" role="switch" aria-checked="true" onclick="toggleSwitch(this)" class="relative inline-flex h-7 w-12 shrink-0 items-center rounded-full bg-primary-container p-1 transition-colors duration-state-change">
              <span class="inline-block h-5 w-5 translate-x-5 rounded-full bg-on-primary-container transition-transform duration-state-change"></span>
            </button>
          </label>

        </div>
      </section>

      <!-- Monitored Channels -->
      <section class="flex flex-col gap-gutter-md">
        <h2 class="font-label text-label-md text-secondary uppercase tracking-wider" data-design-text-token="label-md">Canais protegidos</h2>
        <div class="rounded-lg bg-surface-container border border-outline-variant divide-y divide-outline-variant">

          <label class="p-gutter-lg flex items-center justify-between gap-gutter-md cursor-pointer">
            <div class="flex items-center gap-gutter-md">
              <span class="material-symbols-outlined text-neon-blue text-title-lg" aria-hidden="true">call</span>
              <div class="flex flex-col gap-gutter-xs">
                <span class="font-headline text-title-md text-on-surface" data-design-text-token="title-md">Ligações</span>
                <span class="font-body text-body-sm text-on-surface-variant" data-design-text-token="body-sm">Chamadas recebidas e realizadas em tempo real.</span>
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
                <span class="font-headline text-title-md text-on-surface" data-design-text-token="title-md">SMS</span>
                <span class="font-body text-body-sm text-on-surface-variant" data-design-text-token="body-sm">Detecção de links falsos e cobranças indevidas.</span>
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
                <span class="font-headline text-title-md text-on-surface" data-design-text-token="title-md">WhatsApp</span>
                <span class="font-body text-body-sm text-on-surface-variant" data-design-text-token="body-sm">Análise de mensagens e golpes de novo número.</span>
              </div>
            </div>
            <button type="button" role="switch" aria-checked="true" onclick="toggleSwitch(this)" class="relative inline-flex h-7 w-12 shrink-0 items-center rounded-full bg-primary-container p-1 transition-colors duration-state-change">
              <span class="inline-block h-5 w-5 translate-x-5 rounded-full bg-on-primary-container transition-transform duration-state-change"></span>
            </button>
          </label>

        </div>
      </section>

    </main>

    <!-- Shared Bottom Navigation -->
    <nav aria-label="Navegação principal" class="fixed bottom-0 left-0 right-0 max-w-md mx-auto z-20 bg-surface-container-lowest border-t border-outline-variant px-gutter-lg py-gutter-sm grid grid-cols-3">
      <a href="#painel" class="flex flex-col items-center justify-center gap-gutter-xs py-gutter-xs text-on-surface-variant hover:text-on-surface">
        <span class="material-symbols-outlined text-title-lg" aria-hidden="true">shield</span>
        <span class="font-label text-label-md" data-design-text-token="label-md">Painel</span>
      </a>
      <a href="#historico" class="flex flex-col items-center justify-center gap-gutter-xs py-gutter-xs text-on-surface-variant hover:text-on-surface">
        <span class="material-symbols-outlined text-title-lg" aria-hidden="true">history</span>
        <span class="font-label text-label-md" data-design-text-token="label-md">Histórico</span>
      </a>
      <a href="#ajustes" aria-current="page" class="flex flex-col items-center justify-center gap-gutter-xs py-gutter-xs text-neon-blue">
        <span class="material-symbols-outlined text-title-lg" style="font-variation-settings: &#39;FILL&#39; 1;" aria-hidden="true">tune</span>
        <span class="font-label text-label-md" data-design-text-token="label-md">Ajustes</span>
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


<script>window.__screen="ajustes";</script>
<script>
(function(){
var A=window.Android;if(!A)return;
var S=window.__screen;
function esc(s){return String(s==null?'':s).replace(/[&<>"]/g,function(c){return {'&':'&amp;','<':'&lt;','>':'&gt;','"':'&quot;'}[c];});}
function two(n){return (n<10?'0':'')+n;}
function hhmm(t){var d=new Date(t);return two(d.getHours())+':'+two(d.getMinutes());}
function dayKey(t){var d=new Date(t);return d.getFullYear()+'-'+d.getMonth()+'-'+d.getDate();}
function dayLabel(t){var n=Date.now();if(dayKey(t)===dayKey(n))return 'Hoje';if(dayKey(t)===dayKey(n-86400000))return 'Ontem';var d=new Date(t);return two(d.getDate())+'/'+two(d.getMonth()+1);}
function dur(s){s=parseInt(s,10)||0;return two(Math.floor(s/60))+':'+two(s%60);}
var EV=[];try{EV=JSON.parse(A.events());}catch(e){}
var SEL={};try{SEL=JSON.parse(A.selected());}catch(e){}
var R={seguro:{k:'safe',label:'Seguro'},desconhecido:{k:'warning',label:'Desconhecido'},suspeito:{k:'error',label:'Suspeito'}};
function rk(e){return R[e&&e.risk]||R.desconhecido;}
var ICON={recebida:'call_received',feita:'call_made',perdida:'call_missed',sms_recebido:'sms',sms_enviado:'sms',whatsapp:'chat'};
function nm(e){return e.name||e.number||'Número oculto';}
function ttl(e){
 if(e.type==='perdida')return 'Perdida: '+nm(e);
 if(e.type==='feita')return 'Para '+nm(e);
 if(e.type==='recebida')return 'De '+nm(e);
 if(e.type==='sms_enviado')return 'SMS para '+nm(e);
 if(e.type==='sms_recebido')return 'SMS de '+nm(e);
 return 'WhatsApp: '+nm(e);
}
function sub(e){var n=(e.number&&e.number!==e.name)?e.number+' • ':'';return n+hhmm(e.t);}
function recolor(el,k){el.className=el.className.replace(/bg-(safe|warning|error)-container/g,'bg-'+k+'-container').replace(/text-on-(safe|warning|error)-container/g,'text-on-'+k+'-container');}
function hide(el){if(el)el.style.display='none';}
function setText(root,test,val){var els=root.querySelectorAll('span,h2,p');for(var i=0;i<els.length;i++){if(els[i].children.length===0&&test(els[i].textContent.trim())){els[i].textContent=val;return els[i];}}return null;}
function eq(s){return function(t){return t===s;};}
function starts(s){return function(t){return t.indexOf(s)===0;};}
var EMPTY='<li class="p-gutter-lg font-body text-body-md text-on-surface-variant">Nenhum evento registrado ainda. Faça ou receba uma ligação, ou receba um SMS, para aparecer aqui.</li>';
function item(e,i){
 var r=rk(e);var box='bg-'+r.k+'-container text-on-'+r.k+'-container';
 return '<li data-i="'+i+'" data-channel="'+esc(e.channel)+'" class="history-item p-gutter-lg flex items-center justify-between gap-gutter-md cursor-pointer">'+
 '<div class="flex items-center gap-gutter-md min-w-0"><div class="w-10 h-10 rounded-full '+box+' flex items-center justify-center shrink-0"><span class="material-symbols-outlined text-title-md">'+(ICON[e.type]||'chat')+'</span></div>'+
 '<div class="flex flex-col gap-gutter-xs min-w-0"><span class="font-headline text-title-md text-on-surface">'+esc(ttl(e))+'</span><span class="font-mono text-mono-sm text-on-surface-variant tabular-nums">'+esc(sub(e))+'</span></div></div>'+
 '<span class="px-gutter-sm py-gutter-xs rounded-full '+box+' font-label text-label-md shrink-0">'+r.label+'</span></li>';
}
function go(e){
 A.select(JSON.stringify(e));
 if(e.type==='recebida')A.nav('chegando');
 else if(e.type==='feita')A.nav('realizada');
 else if(e.type==='perdida')A.nav('resumo');
 else A.nav('mensagem');
}
function bindItems(root){
 var lis=root.querySelectorAll('li[data-i]');
 for(var i=0;i<lis.length;i++){(function(li){li.addEventListener('click',function(){go(EV[parseInt(li.getAttribute('data-i'),10)]);});})(lis[i]);}
}
function addBack(footer){
 if(!footer)return;
 footer.innerHTML='<button type="button" class="w-full py-gutter-lg rounded-full bg-primary-container text-on-primary-container font-label text-label-md">Voltar ao histórico</button>';
 footer.querySelector('button').addEventListener('click',function(){A.nav('historico');});
}
function callReason(e){
 if(e.risk==='seguro')return 'Contato salvo na sua agenda.';
 if(e.risk==='suspeito')return 'Número está na sua lista de números suspeitos.';
 return 'Número fora da sua lista de contatos.';
}
function msgReason(e){
 if(e.risk==='seguro')return 'Remetente salvo na sua agenda.';
 if(e.risk==='suspeito')return 'Remetente está na sua lista de números suspeitos.';
 return 'Remetente fora da sua lista de contatos. Confira antes de responder ou enviar dinheiro.';
}

/* Navegação comum */
var navs=document.querySelectorAll('nav a');
for(var n=0;n<navs.length;n++){(function(a){a.addEventListener('click',function(ev){ev.preventDefault();A.nav((a.getAttribute('href')||'').replace('#',''));});})(navs[n]);}
var backs=document.querySelectorAll('button[aria-label="Voltar"]');
for(var b=0;b<backs.length;b++){backs[b].addEventListener('click',function(){A.nav('historico');});}

if(S==='painel'){
 var now=Date.now(),d30=now-30*86400000;
 var susp=EV.filter(function(e){return e.risk==='suspeito'&&e.t>d30;}).length;
 var calls=EV.filter(function(e){return e.channel==='ligacao';});
 var hoje=dayKey(now);
 var fora=calls.filter(function(e){return dayKey(e.t)===hoje&&e.risk!=='seguro';}).length;
 var arts=document.querySelectorAll('main article');
 if(arts.length>=2){
  var a0=arts[0].children,a1=arts[1].children;
  a0[0].textContent='Alertas suspeitos';a0[1].textContent=susp;a0[2].textContent='Últimos 30 dias';
  a1[0].textContent='Ligações registradas';a1[1].textContent=calls.length;a1[2].textContent=fora+' fora da agenda hoje';
 }
 var ul=document.querySelector('main ul');
 if(ul){ul.innerHTML=EV.length?EV.slice(0,5).map(function(e,i){return item(e,i);}).join(''):EMPTY;bindItems(ul);}
 var sp=document.querySelectorAll('main span');
 for(var s1=0;s1<sp.length;s1++){if(sp[s1].textContent.trim()==='Ver todos'){sp[s1].style.cursor='pointer';sp[s1].addEventListener('click',function(){A.nav('historico');});}}
}

if(S==='historico'){
 var mainH=document.querySelector('main');
 var secs=mainH.querySelectorAll('section');for(var q=0;q<secs.length;q++){secs[q].remove();}
 var box=document.createElement('div');box.className='flex flex-col gap-gutter-xl';mainH.appendChild(box);
 if(!EV.length){box.innerHTML='<p class="font-body text-body-md text-on-surface-variant">Nenhum evento registrado ainda. Faça ou receba uma ligação, ou receba um SMS, para aparecer aqui.</p>';}
 else{
  var groups=[],map={};
  EV.forEach(function(e,i){var k=dayKey(e.t);if(!map[k]){map[k]={label:dayLabel(e.t),items:[]};groups.push(map[k]);}map[k].items.push(item(e,i));});
  box.innerHTML=groups.map(function(g){return '<section class="flex flex-col gap-gutter-md"><h2 class="font-label text-label-md text-secondary uppercase tracking-wider">'+g.label+'</h2><ul class="rounded-lg bg-surface-container border border-outline-variant divide-y divide-outline-variant">'+g.items.join('')+'</ul></section>';}).join('');
  bindItems(box);
 }
}

if(S==='resumo'){
 var mainR=document.querySelector('main');
 var arR=mainR.querySelectorAll('article');
 var tM=arR[0].cloneNode(true),tF=arR[1].cloneNode(true);
 mainR.innerHTML='';
 var callsR=EV.filter(function(e){return e.channel==='ligacao';});
 if(!callsR.length){mainR.innerHTML='<p class="font-body text-body-md text-on-surface-variant">Nenhuma ligação registrada ainda.</p>';}
 callsR.slice(0,30).forEach(function(e){
  var a=(e.type==='perdida'?tM:tF).cloneNode(true);
  var r=rk(e);
  var h=a.querySelector('h2');if(h)h.textContent=nm(e);
  setText(a,starts('+55'),e.number||'Número oculto');
  var bd=setText(a,function(t){return t==='Seguro'||t==='Desconhecido'||t==='Suspeito';},r.label);if(bd)recolor(bd,r.k);
  if(e.type==='perdida'){setText(a,eq('14:18'),hhmm(e.t));}
  else{
   setText(a,eq('Ligação encerrada'),e.type==='feita'?'Ligação feita':'Ligação recebida');
   setText(a,eq('13:45'),hhmm(e.t));
   setText(a,eq('02:18'),dur(e.extra));
  }
  var bt=a.querySelectorAll('button');
  for(var z=0;z<bt.length;z++){(function(btn){
   var t=btn.textContent;
   if(t.indexOf('Ligar de volta')>=0)btn.addEventListener('click',function(){A.callBack(e.number||'');});
   if(t.indexOf('Enviar SMS')>=0)btn.addEventListener('click',function(){A.sms(e.number||'');});
  })(bt[z]);}
  mainR.appendChild(a);
 });
}

if(S==='mensagem'){
 var m=SEL,rm=rk(m);
 var hdr=document.querySelector('header');
 setText(hdr,starts('WhatsApp'),(m.channel==='sms'?'SMS':'WhatsApp')+' • '+(m.number||nm(m)));
 var st=hdr.querySelector('[role=status]');
 if(st){recolor(st,rm.k);var ls=st.querySelectorAll('span');ls[ls.length-1].textContent='Risco '+rm.label;}
 var mainM=document.querySelector('main');var sc=mainM.querySelectorAll('section');
 setText(sc[0],eq('Texto da mensagem interceptada'),'Mensagem analisada');
 setText(sc[0],eq('13:15'),hhmm(m.t));
 var pm=sc[0].querySelector('article p');if(pm)pm.textContent=m.extra||'(texto não disponível)';
 var tg=sc[0].querySelector('article > div');hide(tg);
 var c=sc[1].children;c[0].lastElementChild.textContent=rm.label;hide(c[1]);c[2].textContent=msgReason(m);
 var fb=document.querySelectorAll('footer button');
 for(var f=0;f<fb.length;f++){(function(btn){var t=btn.textContent;if(t.indexOf('Ignorar')>=0)btn.addEventListener('click',function(){A.nav('historico');});if(t.indexOf('Bloquear')>=0)hide(btn);})(fb[f]);}
}

if(S==='chegando'){
 var ce=SEL,key=ce.risk||'desconhecido';
 var cls={seguro:['bg-safe-container text-on-safe-container','verified_user'],desconhecido:['bg-warning-container text-on-warning-container','help'],suspeito:['bg-error-container text-on-error-container','gpp_maybe']}[key]||['bg-warning-container text-on-warning-container','help'];
 document.getElementById('risk-badge').className='inline-flex items-center gap-gutter-xs px-gutter-md py-gutter-xs rounded-full '+cls[0];
 document.getElementById('risk-icon').textContent=cls[1];
 document.getElementById('risk-label').textContent=rk(ce).label;
 document.getElementById('caller-title').textContent='Ligação recebida de '+nm(ce);
 document.getElementById('caller-number').textContent=ce.number||'Número oculto';
 document.getElementById('caller-reason').textContent=callReason(ce);
 hide(document.querySelector('[role=group]'));
 setText(document,eq('Aviso por voz e vibração ativos'),'Atendida às '+hhmm(ce.t)+' • duração '+dur(ce.extra));
 hide(setText(document,starts('São Paulo'),''));
 addBack(document.querySelector('footer'));
}

if(S==='realizada'){
 var re=SEL,rr=rk(re);
 var h1=document.querySelector('main h1');if(h1)h1.textContent='Você ligou para '+nm(re);
 setText(document,starts('+55'),re.number||'Número oculto');
 var tm=document.getElementById('call-timer');if(tm){tm.id='dur';tm.textContent=dur(re.extra);}
 setText(document,eq('Duração em tempo real'),'Duração da ligação');
 var bs=document.querySelector('header [role=status]');
 if(bs){recolor(bs,rr.k);var ss=bs.querySelectorAll('span');ss[ss.length-1].textContent=rr.label;}
 setText(document,eq('Chamada monitorada'),'Ligação feita');
 setText(document,starts('Proteção ativa'),'Hoje às '+hhmm(re.t));
 var mb=document.querySelectorAll('main button');for(var x=0;x<mb.length;x++){hide(mb[x].parentElement);}
 addBack(document.querySelector('footer'));
}

if(S==='ajustes'){
 var keys=['voz','som','vibracao','visual','ligacoes','sms','whatsapp'];
 var sw=document.querySelectorAll('button[role=switch]');
 for(var w=0;w<sw.length;w++){(function(btn,k){
  if(!k)return;
  var want=A.getPref(k);var cur=btn.getAttribute('aria-checked')==='true';
  if(want!==cur){toggleSwitch(btn);}
  btn.addEventListener('click',function(){A.setPref(k,btn.getAttribute('aria-checked')==='true');});
 })(sw[w],keys[w]);}
}

if(S==='onboarding'){
 var s2=document.querySelectorAll('#step-2 button[role=switch]');
 if(s2[0])s2[0].addEventListener('click',function(){A.permissoes();});
 if(s2[1])s2[1].addEventListener('click',function(){A.acessoNotificacoes();});
 window.nextStep=function(){
  if(currentStep<3){goToStep(currentStep+1);return;}
  var ck=document.getElementById('consent-check');if(ck&&!ck.checked)return;
  A.permissoes();A.iniciar();A.concluir();
 };
}
})();

</script>
</body></html>"""

}
