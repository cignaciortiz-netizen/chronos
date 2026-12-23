# Cron OS · escritorio (Windows)

App de Windows que carga la plataforma publicada (misma cuenta y datos que el celular) y añade:
cronómetro flotante, ícono en la bandeja, botón pausar/reanudar y barra de progreso en la barra de tareas,
inicio con Windows y actualización automática.

- Instalador: lo construye GitHub Actions (`.github/workflows/escritorio.yml`) y lo publica en *Releases* (`Cron-OS-Setup-<versión>.exe`).
- Para sacar una versión nueva de la app de escritorio: subir `version` en `package.json` y hacer push a `main`.
- Los cambios de la plataforma (app.html) llegan solos, sin reinstalar: la app siempre carga la versión publicada.
- Probar local: `npm install && CRONOS_URL=... npm start`.
