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
- [x] (dirección permanente) Recuento de hitos del día (misiones y foco) al cerrar el día, con números que ruedan (hecho 2026-12-17). XP ganada hoy sumada (2026-12-19). Siguiente: el hito más grande del día.
- [x] (dirección permanente) Cartel «¡Día completo!» al cerrar todas las misiones (hecho 2026-12-16).

## Caza de bugs (tarea permanente de cada corrida nocturna)
- [x] (2027-01-02) Sesión recuperada borrada por la nube y nota de la Caja perdida al cerrar.
- Cada noche, antes de las mejoras: buscar y reparar bugs en los flujos más usados (Inicio, cronómetro, calendario, cuentas, proyectos, hábitos, horario), en escritorio y móvil, con pruebas sobre datos inventados.
- [x] Cronómetro: reparadas las pausas dentro de foco/descanso (2026-12-18). El caso «play del descanso/siguiente ciclo no responde» no se reprodujo sin pausas; vigilar y pedir pasos exactos si reaparece.

- [ ] Cerrar el día: «Hoy lograste…» + «Mañana, elige hasta 3» (sugeridas desde fechas; elegir con un toque). Propuesto 2026-12-20; esperando visto bueno de Tristán. Principio: minimalista, sin saturar.
- [ ] Reanudar el cronómetro tras recargar la página (hoy solo se guarda el tiempo como sesión).
- [x] (2026-12-21) Foco completo: brillo dorado + texto celebratorio en el cronómetro lateral.
- [x] (2026-12-22) «¡Lote completo!» al terminar una acción en todas las campañas (Por lote). Siguiente idea: cola de trabajo «hoy y próximos días» (necesita maqueta).

## ⭐ PRIORIDAD PARA LA CORRIDA DE LAS 3 AM (pedido de Tristán, 2026-12-22)
- [x] (versión mínima hecha 2026-12-23; faltan plantillas de organigrama, auto-ordenar, exportar imagen, copiar/pegar entre cuentas) **Pizarra libre de mapas mentales / organigrama por cuenta.** Un panel tipo pizarra infinita donde pueda armar el organigrama de su negocio y sus sistemas, y documentar sus agentes de Claude en cada cuenta.
  - Dónde: una pestaña nueva «Pizarra» dentro de cada cuenta (no tocar la pestaña «Mapa mental» de los proyectos; es otra cosa). Aditivo: no cambia vistas existentes.
  - Lienzo: arrastrar para desplazar, rueda/pellizco para zoom, tarjetas (nodos) arrastrables, conectores entre nodos (flecha, borrar con clic derecho), doble clic en el vacío crea un nodo, copiar/pegar/duplicar, deshacer.
  - Nodo «Agente»: nombre, función (texto largo), tareas recurrentes (lista con frecuencia: diaria/semanal/mensual y texto), herramientas/conectores, a quién reporta, notas, estado (activo/pausa). También nodos genéricos (Persona, Sistema, Proceso, Nota) y grupos/zonas con título.
  - Vista rápida: al tocar un nodo, ficha lateral con todos sus campos editables; una lista/tabla alterna («Ver como lista») de todos los agentes de la cuenta con su función y tareas recurrentes.
  - Estilo: paleta del tema activo (sin colores fuera de la paleta), íconos finos neutros, nodos de cristal oscuro; funciona igual en teléfono (arrastre con un dedo, zoom con pellizco) y escritorio.
  - Datos: guardar dentro de la cuenta (p. ej. `project.pizarra = {nodes,edges,view}`) y sincronizar como el resto; sin migraciones en la base real y sin tocar el esquema de `contenido_editorial`. Datos de prueba inventados; no copiar nombres ni datos reales de Tristán al repo (repo público).
  - Hacer primero la versión mínima usable (nodos + conectores + ficha del agente + lista), probarla con Playwright en escritorio y móvil, publicar; las mejoras (plantillas de organigrama, auto-ordenar, exportar imagen) quedan para después.
- [x] (2026-12-25) «¡Fase completa!» en la vista Fases al marcar la última tarea.
- [x] (dirección permanente) Meta: pop del %, banderines que ondean y aviso «¡Banderín N alcanzado!» (2026-12-24). Siguiente: mini versión de la gráfica en el Inicio (reemplazaría el doble anillo; esperando visto bueno de Tristán).

- [ ] Metas por sesiones con tramos y medición (maqueta `sesiones-y-medicion.html`, 2026-12-29). Esperando visto bueno.
- [ ] Revisión semanal de metas: qué acciones moviste y qué cambió en cada meta (propuesta, falta maqueta).
- [ ] Inicio de sesión para la sincronización.
- [ ] Nota flotante: poder elegir desde ella otra nota reciente o crear una rápida.
- [ ] Barra de notas en teléfono: agrupar los formatos poco usados tras un botón «más».
