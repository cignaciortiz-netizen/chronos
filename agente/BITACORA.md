# Bitácora del clon

Una entrada por jornada (la más nueva arriba): fecha · rama/PR · qué se hizo · qué se probó · qué no se pudo probar.

## 2026-12-06 · rama claude/clon-2026-12-06 · prueba de humo
- Añadido `agente/prueba_humo.js` (Playwright, datos inventados, React por npm porque el CDN está bloqueado).
- Probado: build limpio (index.html idéntico); Inicio con datos vacíos y con 9 cuentas/14 proyectos con nombres largos, a 1280 y 390 px: sin errores de la app, sin desborde horizontal, nombres largos bajan de línea.
- Observado, sin tocar: en 390 px «0 de 14» de Cumplidas hoy baja a dos líneas; Metas vacías dejan mucho hueco.
- No probado: cuenta individual, vista de fases, Metas con datos.

## 2026-12-06 · conocimiento actualizado (por Programador Cronos local)
- Reescritos `LEEME.md` e `IDEAS.md` al estado actual: Inicio por áreas, Cuentas en la barra lateral, métricas anuales.
- Cambio de nombre de ramas: `claude/clon-AAAA-MM-DD`.

## 2026-12-04 · puesta en marcha
- Primera versión de las instrucciones del clon.
