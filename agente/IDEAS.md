# Pendientes del clon (de más a menos prioridad)

Marca con [x] lo hecho y anota la fecha. Puedes añadir ideas al final.

## Calidad (se puede implementar)
- [ ] Prueba automática mínima: cargar la copia simulada y recorrer Inicio, una cuenta, fases y Metas.
- [x] Inicio sin errores ni huecos con datos vacíos (probado 2026-12-13 en 1400 y 390 px: sin errores ni desbordes).
- [ ] Inicio y barra lateral en pantalla angosta (columna única, sin desbordes).
- [ ] Revisar nombres largos en Inicio y Cuentas: que bajen de línea, nunca «…».
- [ ] Colores fijos que no siguen el tema `cronos`.
- [ ] Accesibilidad: etiquetas `aria`, tamaños táctiles. (Foco visible dorado con teclado: hecho 2026-12-13.)
- [ ] Cálculos repetidos en Inicio y `JuegoView` con muchas cuentas.

## Propuestas (solo describir o maquetar, no implementar)
- [ ] Cómo llegar a Metas ahora que no está en la barra lateral.
- [ ] Qué hacer con el código sin acceso (`HomeDayLine`, `HomeMetas`, pantallas de Juego).
- [ ] Mostrar el ritmo de cada métrica anual sin añadir ruido.
- [ ] Etiqueta de meta en cada prioridad.

## Dirección permanente (pedida por el dueño)
- Experiencia cada vez más inmersiva y creativa, tipo videojuego: ver mejor los intangibles completados (progreso, niveles, habilidades, hitos), sensación de fluidez, poder y crecimiento, y feedback inmediato al completar tareas y proyectos. Gamificación de la vida como base, siempre apuntando a crecer.
- Cada corrida nocturna propone o implementa al menos una mejora en esta dirección, respetando: recompensas celebratorias (nunca castigo), grafito con acento dorado, sin ruido visual, cambios grandes solo como maqueta.
- [x] (dirección permanente) Destello y «¡Nivel N!» al subir de nivel una habilidad (hecho 2026-12-15).
- [x] (dirección permanente) Recuento de hitos del día (misiones y foco) al cerrar el día, con números que ruedan (hecho 2026-12-17). Siguiente: sumar XP ganada hoy y el hito más grande del día.
- [x] (dirección permanente) Cartel «¡Día completo!» al cerrar todas las misiones (hecho 2026-12-16).

## Caza de bugs (tarea permanente de cada corrida nocturna)
- Cada noche, antes de las mejoras: buscar y reparar bugs en los flujos más usados (Inicio, cronómetro, calendario, cuentas, proyectos, hábitos, horario), en escritorio y móvil, con pruebas sobre datos inventados.
- [ ] Cronómetro de arriba a la izquierda: al terminar el foco (25 min) y pasar al descanso (5 min), el play del descanso o el reinicio del siguiente ciclo no responde. Reproducir y arreglar (foco → descanso → foco, pausar/reanudar, saltar).
