// Cron OS · escritorio (Windows). Carga la plataforma publicada (así se sincroniza con el celular
// igual que la web) y añade: cronómetro flotante, bandeja del sistema, botones en la barra de tareas
// y actualización automática de la aplicación.
const { app, BrowserWindow, Tray, Menu, ipcMain, nativeImage, shell, screen, Notification } = require('electron');
const path = require('path');
const fs = require('fs');

const URL = process.env.CRONOS_URL || 'https://cignaciortiz-netizen.github.io/chronos/';
let win = null, widget = null, tray = null, salir = false, ultimo = null, ultimoTxt = '';
const cfgFile = () => path.join(app.getPath('userData'), 'escritorio.json');
let cfg = { flotante: 'auto', bounds: null, widget: null, iniciar: false };
try { cfg = { ...cfg, ...JSON.parse(fs.readFileSync(cfgFile(), 'utf8')) }; } catch (_) {}
const guardar = () => { try { fs.writeFileSync(cfgFile(), JSON.stringify(cfg)); } catch (_) {} };
const img = n => nativeImage.createFromPath(path.join(__dirname, n));

if (!app.requestSingleInstanceLock()) { app.quit(); }
app.on('second-instance', () => mostrar());
app.setAppUserModelId('app.cronos.escritorio');

function mostrar() {
  if (!win) return crearVentana();
  if (win.isMinimized()) win.restore();
  win.show(); win.focus();
}

function crearVentana() {
  const b = cfg.bounds || { width: 1360, height: 860 };
  win = new BrowserWindow({
    ...b, minWidth: 420, minHeight: 600, backgroundColor: '#0c0a09', title: 'Cron OS', icon: img('build/icon.png'),
    autoHideMenuBar: true,
    webPreferences: { preload: path.join(__dirname, 'preload.js'), contextIsolation: true, nodeIntegration: false, backgroundThrottling: false }
  });
  win.setMenuBarVisibility(false);
  win.loadURL(URL);
  win.webContents.on('did-fail-load', (_e, code, _d, _u, main) => {
    if (main && code !== -3) win.loadFile(path.join(__dirname, 'offline.html'));
  });
  // enlaces externos al navegador del sistema
  win.webContents.setWindowOpenHandler(({ url }) => { if (!url.startsWith(URL)) { shell.openExternal(url); return { action: 'deny' }; } return { action: 'allow' }; });
  win.on('close', ev => { cfg.bounds = win.getBounds(); guardar(); if (!salir) { ev.preventDefault(); win.hide(); avisoBandeja(); } });
  win.on('closed', () => { win = null; });
  win.on('focus', actualizarWidget);
  win.on('hide', actualizarWidget);
  win.on('minimize', actualizarWidget);
  win.on('restore', actualizarWidget);
}

let avisado = false;
function avisoBandeja() {
  if (avisado) return; avisado = true;
  try { new Notification({ title: 'Cron OS sigue activo', body: 'Quedó en la bandeja para que tus cronómetros y avisos sigan funcionando. Para cerrarlo del todo: clic derecho en el ícono → Salir.' }).show(); } catch (_) {}
}

// ── cronómetro flotante ──
function crearWidget() {
  if (widget) return;
  const wa = screen.getPrimaryDisplay().workArea;
  const p = cfg.widget || { x: wa.x + wa.width - 270, y: wa.y + wa.height - 110 };
  widget = new BrowserWindow({
    width: 250, height: 74, x: p.x, y: p.y, frame: false, transparent: true, resizable: false, maximizable: false, minimizable: false,
    skipTaskbar: true, alwaysOnTop: true, focusable: true, hasShadow: false, show: false, title: 'Cron OS · cronómetro',
    webPreferences: { preload: path.join(__dirname, 'preload.js'), contextIsolation: true, nodeIntegration: false, backgroundThrottling: false }
  });
  widget.setAlwaysOnTop(true, 'screen-saver');
  widget.loadFile(path.join(__dirname, 'widget.html'));
  widget.on('moved', () => { const [x, y] = widget.getPosition(); cfg.widget = { x, y }; guardar(); });
  widget.on('closed', () => { widget = null; });
  widget.once('ready-to-show', actualizarWidget);
}

function corriendo() { return ultimo && ultimo.s && ultimo.s !== 'idle'; }
function actualizarWidget() {
  const m = cfg.flotante;
  const visibleApp = win && win.isVisible() && !win.isMinimized() && win.isFocused();
  const quiere = m === 'siempre' || (m === 'auto' && corriendo() && !visibleApp);
  if (quiere) { crearWidget(); if (widget && !widget.isVisible()) widget.showInactive(); }
  else if (widget && widget.isVisible()) widget.hide();
  if (widget && widget.isVisible()) widget.webContents.send('estado', ultimo);
}

// ── lectura del estado del cronómetro de la plataforma ──
const fmt = s => { s = Math.max(0, Math.floor(s)); const h = Math.floor(s / 3600), m = Math.floor(s % 3600 / 60), x = s % 60; const p = n => String(n).padStart(2, '0'); return (h ? h + ':' : '') + p(m) + ':' + p(x); };
let thumbEstado = '';
function leer() {
  if (!win || win.isDestroyed() || win.webContents.isLoading()) return;
  win.webContents.executeJavaScript('(function(){try{return window.__cronosDesk?window.__cronosDesk.snap():null}catch(e){return null}})()', true).then(sn => {
    ultimo = sn;
    const run = sn && sn.s && sn.s !== 'idle';
    let txt = 'Cron OS';
    if (run) {
      const fase = sn.pomo ? (sn.phase === 'break' ? 'Descanso' : 'Foco') : 'Sesión';
      txt = (sn.s === 'paused' ? '⏸ ' : '⏱ ') + fmt(sn.sec) + ' · ' + fase + (sn.label && sn.label !== 'Sesión libre' ? ' · ' + sn.label : '');
      try { win.setProgressBar(sn.pomo && sn.tot ? Math.min(1, sn.el / sn.tot) : (sn.s === 'paused' ? 2 : -1), { mode: sn.s === 'paused' ? 'paused' : (sn.pomo ? 'normal' : 'indeterminate') }); } catch (_) {}
    } else { try { win.setProgressBar(-1); } catch (_) {} }
    if (txt !== ultimoTxt) { ultimoTxt = txt; if (tray) tray.setToolTip(txt); try { win.setTitle(txt); } catch (_) {} }
    const te = run ? sn.s : 'idle';
    if (te !== thumbEstado) { thumbEstado = te; botonesBarra(run, sn && sn.s === 'paused'); }
    actualizarWidget();
  }).catch(() => {});
}
function botonesBarra(run, pausado) {
  try {
    if (!win || process.platform !== 'win32') return;
    win.setThumbarButtons(run ? [{ tooltip: pausado ? 'Reanudar' : 'Pausar', icon: img(pausado ? 'play.png' : 'pausa.png'), click: () => alternar() }] : []);
  } catch (_) {}
}
function alternar() {
  if (win && !win.isDestroyed()) win.webContents.executeJavaScript('window.__cronosDesk&&window.__cronosDesk.toggle()', true).then(() => setTimeout(leer, 150)).catch(() => {});
}

ipcMain.on('alternar', alternar);
ipcMain.on('abrir', mostrar);
ipcMain.on('ocultar-widget', () => { if (widget) widget.hide(); });

// ── bandeja ──
function menuBandeja() {
  const op = (id, etiqueta) => ({ label: etiqueta, type: 'radio', checked: cfg.flotante === id, click: () => { cfg.flotante = id; guardar(); actualizarWidget(); } });
  return Menu.buildFromTemplate([
    { label: 'Abrir Cron OS', click: mostrar },
    { label: 'Pausar / reanudar cronómetro', click: alternar },
    { type: 'separator' },
    { label: 'Cronómetro flotante', submenu: [op('auto', 'Solo cuando corre y la app no está a la vista'), op('siempre', 'Siempre visible'), op('nunca', 'Nunca')] },
    { label: 'Iniciar con Windows', type: 'checkbox', checked: !!cfg.iniciar, click: i => { cfg.iniciar = i.checked; guardar(); app.setLoginItemSettings({ openAtLogin: i.checked, args: ['--oculto'] }); } },
    { label: 'Buscar actualizaciones', click: () => buscarActualizacion(true) },
    { type: 'separator' },
    { label: 'Versión ' + app.getVersion(), enabled: false },
    { label: 'Salir', click: () => { salir = true; app.quit(); } }
  ]);
}
function crearBandeja() {
  tray = new Tray(img('tray.png'));
  tray.setToolTip('Cron OS');
  tray.setContextMenu(menuBandeja());
  tray.on('click', mostrar);
  tray.on('right-click', () => tray.setContextMenu(menuBandeja()));
}

// ── actualización automática ──
let upd = null;
function buscarActualizacion(manual) {
  if (!app.isPackaged) { if (manual) new Notification({ title: 'Cron OS', body: 'Las actualizaciones solo funcionan en la versión instalada.' }).show(); return; }
  try {
    if (!upd) {
      upd = require('electron-updater').autoUpdater;
      upd.autoDownload = true; upd.autoInstallOnAppQuit = true;
      upd.on('update-downloaded', info => {
        const n = new Notification({ title: 'Cron OS se actualizó a ' + info.version, body: 'Se instalará al cerrar la app. Toca aquí para reiniciar ahora.' });
        n.on('click', () => { salir = true; upd.quitAndInstall(); }); n.show();
      });
      upd.on('error', () => {});
      upd.on('update-not-available', () => { if (manual) new Notification({ title: 'Cron OS', body: 'Ya tienes la última versión (' + app.getVersion() + ').' }).show(); });
    }
    upd.checkForUpdates().catch(() => {});
  } catch (_) {}
}

app.whenReady().then(() => {
  crearBandeja();
  if (!process.argv.includes('--oculto')) crearVentana(); else crearVentana(), win.once('ready-to-show', () => win.hide());
  setInterval(leer, 700);
  setTimeout(() => buscarActualizacion(false), 8000);
  setInterval(() => buscarActualizacion(false), 4 * 3600 * 1000);
});
app.on('before-quit', () => { salir = true; });
app.on('window-all-closed', () => {});
