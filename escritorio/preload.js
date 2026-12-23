const { contextBridge, ipcRenderer } = require('electron');
contextBridge.exposeInMainWorld('cronosEscritorio', {
  alternar: () => ipcRenderer.send('alternar'),
  abrir: () => ipcRenderer.send('abrir'),
  ocultar: () => ipcRenderer.send('ocultar-widget'),
  alEstado: f => ipcRenderer.on('estado', (_e, s) => f(s))
});
