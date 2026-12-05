# Ideas pendientes del clon (de más a menos prioridad)

Marca con [x] lo hecho y anota la fecha. Puedes añadir ideas nuevas al final.

## Sistema de recompensa
- [ ] **Logros** (insignias discretas): «Primera semana completa», «5 días seguidos con avance», «Meta lograda», «Habilidad nivel 5». Pantalla de logros dentro de Juego, sin castigo si no se consiguen.
- [ ] **Misión semanal**: una meta suave elegida por el sistema («Esta semana: 3 pomodoros en Música») con barra de avance; cumplirla da XP extra a la habilidad.
- [ ] **Resumen de la semana** (domingo): XP por área, mejor día, habilidad que más subió, una frase de felicitación; aparece como tarjeta en Historial.
- [ ] **Anticipación mejor**: en cada tarea mostrar cuánto falta para subir la habilidad y para subir de nivel.
- [ ] **XP de calidad**: bonus por terminar una fase completa (+30) y por terminar a tiempo una tarea atrasada.
- [ ] **Títulos de nivel** del personaje (nombres sobrios por rango) y por habilidad.
- [ ] **Sonidos más cuidados** (envolventes cortas, volumen configurable, silenciar) y animación breve de la barra de XP al ganar.
- [ ] **Nivel y XP visibles en la barra lateral** (mini barra siempre presente).

## Interfaz (calidad profesional)
- [ ] Pulir tipografía, espaciados y jerarquía de Juego (revisión pantalla por pantalla).
- [ ] Estados vacíos cuidados (sin tareas hoy, sin metas, sin historial).
- [ ] Transiciones suaves al marcar una tarea (sin saltos de layout).
- [ ] Revisar contraste y colores fijos que aún no siguen el tema Cron OS (por ejemplo ámbar de «Sin sesión activa»).
- [ ] Atajos de teclado en Juego (marcar «Siguiente», cambiar pestaña).
- [ ] Versión móvil de Juego (columna única, panel lateral debajo).
- [ ] Accesibilidad: foco visible, etiquetas `aria`, tamaños táctiles.

## Calidad técnica
- [ ] Prueba automática mínima (script con Playwright que cargue la copia simulada y recorra Juego).
- [ ] Reducir trabajo repetido en `JuegoView` (memorizar cálculos pesados con 20+ cuentas).
