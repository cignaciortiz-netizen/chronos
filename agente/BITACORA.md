# Bitácora del clon

Una entrada por jornada (la más nueva arriba): fecha · rama/PR · qué se hizo · qué se probó · qué no se pudo probar.

## 2027-01-02 · Corrida nocturna
- Bug (reproducido): al cerrar la app con el cronómetro corriendo, la sesión se recuperaba al abrir y la bajada de la nube la reemplazaba. Ahora `applyRemote` conserva y sube las recuperadas (`recSesRef`).
- Bug (reproducido): lo escrito en una nota de la Caja se perdía si la app se cerraba u ocultaba antes de la pausa de guardado (`TwTexto._cj`).
- Celular: el nombre de la cuenta ya no queda bajo la fecha; Fases: meses sin encimarse; «Nuevo sistema» en una línea.
- Menos texto en Hábitos, Sistemas, Calendario y Fases; «Elegir metas» sin doble recuadro. Brillos de barras 3 veces y no sin fin; botones con respuesta al presionar.
- Probado con datos inventados: t100, t103, t105, t108, t113, t121, t125 y 440 clics sin errores. No probado: nube real ni teléfono real.

## 2027-01-01 · El nombre de la meta se edita en su ficha
- Título editable arriba de la ficha. «Editar meta» abre la pestaña Ajustes de la misma ficha; se quitó el salto al panel de Metas (ahí el nombre quedaba aplastado).
- Las metas en pausa se reactivan desde «Enfoque». Los datos no cambian.

## 2027-01-01 · Inicio solo muestra metas con periodo
- Una meta sin periodo asignado (o de otro periodo) no aparece en Inicio. Si no hay ninguna, queda el botón «Elegir metas para…». Las creadas con «+» entran al periodo actual.

## 2027-01-01 · Enfoque: qué metas tocan en cada periodo
- `EnfoquePanel`: cada meta es una fila y cada periodo (mes, trimestre, cuatrimestre o semestre) una casilla. Inicio muestra solo las metas del periodo actual; sin nada elegido, muestra todas.
- Se guarda por mes en `juego.enf.m[meta]['AAAA-MM']`: cambiar la duración no pierde la selección. No modifica las metas ni sus fechas `from`/`to`.
- Una meta creada desde Inicio entra sola al periodo actual si ya hay un enfoque.

## 2027-01-01 · Metas alineadas por área
- Con 10 metas la tira se desordenaba. Ahora son 3 columnas por área (como «Proyectos activos»), metas de a dos, % dentro del anillo y «+» por área. Probar siempre con 10 metas o más.
- «Mi día»: los bloques mostraban el icono diminuto por un `align-content` heredado de `.jg-bk`; además el icono por defecto era un punto y ahora es un maletín.

## 2027-01-01 · Inicio: metas como tira de anillos entre «Mi día» y Misiones
- `HomeAnillos`: anillo con % por meta (numéricas y por hitos), clic abre la meta, «+» elige área. La tarjeta de abajo quedó solo con «Proyectos activos» (sin pestañas).

## 2027-01-01 · La Caja: las notas se leen completas
- La tarjeta de nota de libreta cortaba a 420 caracteres / 117 px. Ahora muestra todo, con párrafos y viñetas (`cjEntero`); la altura se ajusta sola y el ancho se cambia con la esquina.

## 2027-01-01 · Arrastrar desde Misiones a «Mi día»
- En la línea: pasos de 15 min (mínimo 15), la hora y duración se ven mientras arrastras y al soltar se abre un panel con 15 min a 2 h. Zona de soltado más ajustada (36 px).

## 2027-01-01 · «Mi día»: que pase la hora no es cumplir
- El usuario vio todo en ámbar sin haber trabajado. Ahora ámbar + ✓ = cumplido (marcado como hecho; omitido no cuenta); hora pasada sin cumplir = gris punteado; la línea de avance es gris.

## 2027-01-01 · Inicio: «Mi día» como iconos conectados
- El usuario eligió esta de 3 maquetas. Un círculo por actividad, repartidos parejo; lo pasado en ámbar, lo actual resaltado, y a la derecha su nombre. No se tocó «Misiones de hoy».
- Icono según el nombre (`jgIcono` / `JG_IC`). La posición ya no es proporcional al tiempo: `x2t`/`t2x` convierten por tramos entre iconos (arrastrar, crear, soltar misiones).
- La duración ya no se estira arrastrando: clic en el icono y se cambia en el panel flotante.

## 2027-01-01 · Inicio: «Mi día» es una sola línea sobre Misiones
- El usuario no quería la versión horizontal alta: pide un apoyo pequeño, sin ruido y sin expandirse. Reemplaza a la entrada de abajo.
- `JgHorario` con `mini`: línea de 40 px con un tramo por actividad, marca de «ahora», lo que sigue a la derecha y un «+» para planificar. Nombre y horas al pasar el mouse.
- Se puede arrastrar, estirar (bloques de 30 min o más), crear arrastrando en vacío y soltar misiones cerca de la línea. Los formularios flotan (`.jg-pop`) sin mover la página.
- La lista con todos los nombres ya no está en Inicio (sigue en la vista de juego).
- Probado con datos inventados a 1440 y 375 px, temas Brasa y Cristal. No probado: dedo en teléfono real.

## 2027-01-01 · Inicio: «Mi día» en horizontal
- En computador, «Mi día» va a todo el ancho bajo el nivel y el foco. Lista: línea de tiempo de izquierda a derecha (se reparte en filas). Horas: calendario horizontal con desplazamiento, parte cerca de «ahora».
- Los ajustes siguen igual, en sentido horizontal: arrastrar la hora o la duración, mover y estirar bloques, crear arrastrando en vacío y soltar misiones.
- Es `JgHorario` con `wide` (clases `.jg-h`). En celular (≤700 px) y en la vista de juego sigue vertical.
- Probado con datos inventados a 1440, 900 y 375 px. No probado: arrastre con el dedo en tablet.

## 2027-01-01 · La Caja: pizarra creativa por proyecto, y fuera cuatro paneles
- Pestaña «Caja» en cada proyecto (`CajaView`, clases `.tw-`): notas, fotos, videos, audios, PDF/archivos, enlaces con portada y reproductor, notas de la libreta y zonas, todo asociable con líneas (con nombre opcional). Reemplaza a `TaskBoardPanel`.
- Datos: `task.caja={items,links,m}` (liviano, se sincroniza y se fusiona). Los archivos van como Blob a IndexedDB `cronos_caja`, **por equipo**; en otro equipo se ve una miniatura borrosa y «Está en otro equipo».
- La pizarra anterior se copia sola la primera vez (`a.migra`); `task.board` y `task.boardNotes` quedan intactos.
- Fluidez: mover, acercar y arrastrar escriben directo en el DOM; el estado se guarda al soltar. Con 300 elementos, ~3 ms de trabajo por movimiento.
- Título y portada se piden al propio sitio (YouTube, Vimeo, Spotify, SoundCloud, TikTok). Para otras páginas hay un botón que consulta microlink.io, solo al pedirlo.
- Quitadas las pestañas Línea de tiempo, Por lote, Vista detallada y Mapa mental con su código (`PlanView`, `CampaignView`, `ComboView`, `GanttView`) y CSS. Quedan Fases, Caja y Libreta.
- Probado con datos inventados en computador y celular simulado. No probado: teléfono real, cuadros por segundo reales. La app de Android (APK) aún no abre el selector de archivos.

## 2027-01-01 · Fluidez de Cristal y fuera el aviso «Te falta…»
- El desenfoque y los filtros de refracción por tarjeta eran el freno. Se quitaron: las tarjetas y el menú lateral quedan con brillo y borde de vidrio; solo la cápsula del menú dobla la luz. Animaciones más cortas y sin bucles (brillos de las barras).
- Medido sin tarjeta gráfica (1600×900): desplazamiento 125 → 40 ms por cuadro (igual que Brasa), menú 113 → 17 ms. No medido en el equipo del usuario.
- Quitado el aviso de paquetes atrasados (`PackRescue`) en todos los temas, a pedido del usuario. La guía de paquetes (`PackGuide`) sigue.

## 2027-01-01 · Fondos del tema Cristal
- El fondo anterior (imagen WebP) se veía pixelado al estirarse en pantallas densas. Ahora son 6 fondos dibujados por el navegador (`FONDOS`: Grafito por defecto, Negro puro, Ámbar, Medianoche, Trazos, Retícula), elegibles en Apariencia con vista previa; se guarda en `chr4_theme.fondo`.
- Refracción más suave (escala 44) y mapas de lente a mayor resolución: las líneas finas formaban ondas en los bordes.
- Probado con datos inventados a 1x y 2x: guardar, cancelar y recargar; 440 clics y pruebas t100, t103, t105, t108, t113, t121, t125 sin errores. No probado en el equipo del usuario.

## 2027-01-01 · Tema «Cristal» y Analíticas nueva
- La maqueta «cristal y cima» se descartó (solo gustó el vidrio). En su lugar: tema opcional «Cristal» en Ajustes → Apariencia, con las pantallas de siempre. No se activa solo.
- Vidrio que dobla el fondo en los bordes (`CRISTAL`, filtro SVG por tarjeta; Chrome/Edge). En celular solo la barra inferior; en equipos lentos y otros navegadores queda esmerilado. Cápsula del menú que sigue al ratón (`CapsulaMenu`).
- Jerarquía (solo Cristal): títulos sin mayúsculas, rótulos discretos, más aire, Misiones y Mi día antes de los números. Las barras crecen y los números corren.
- Analíticas (todos los temas): semana/mes/año con comparación, gráfico de barras, reparto por cuenta y por área, constancia de 16 semanas.
- Arreglado: al probar temas en Apariencia quedaban restos del anterior (`ponTema`).
- Ojo: `backdrop-filter` en un contenedor atrapa sus ventanas `position:fixed`; por eso el vidrio de `.gsb` va en `::before`.
- Probado con datos inventados: 440 clics (computador y celular) sin errores ni ventanas atrapadas, pruebas de notas/sincronización/hábitos, versión minificada. No probado: teléfono real ni fluidez en el equipo del usuario.

## 2027-01-01 · Maqueta «cristal y cima» (la app no cambia)
- `agente/maquetas/cristal-y-cima.html`: paisaje de montaña propio con 3 luces, tarjetas de vidrio que refractan el fondo, menú con cápsula que sigue al ratón, gráficos que crecen y «La cima» con sendero por meta. Datos inventados. Vistas: Hoy, La cima, Progreso.
- Probado en Chromium de 390 a 1700 px: marcar misiones y acciones, cambiar de meta y periodo, foco, toque en el menú; sin errores ni desborde.
- No probado: Safari/Firefox (ahí el vidrio solo desenfoca, no dobla la luz), teléfono real ni fluidez en equipos lentos.

## 2026-12-06 · Tablas editables en el panel de meta (como Notion)
- Proyectos y Hábitos se crean con una fila editable dentro de la tabla («Nuevo» o «+ Nuevo …» al pie): escribes el nombre, eliges entrega/estado/cuenta (proyecto) o repetición/cuenta (hábito); Enter o salir de la fila crea, Esc cancela sin cerrar el panel.
- Filas existentes editables en su sitio: entrega (fecha), estado (Pendiente/En curso/Hecho) y cuenta. Nuevos props: `onPatchTask`, `onCreateTask(…,status)`. El formulario completo de hábito sigue en el menú ▾ de Hábitos.
- Probado con datos inventados: crear proyecto con Enter, cambiar estado y fecha, crear hábito al salir de la fila, Esc; sin errores. No probado: cambiar la cuenta de un proyecto desde la tabla.

## 2026-12-06 · Menú del panel de meta estilo Notion
- Barra superior: «»» cerrar, «⤢» abrir en Metas, «···» (Editar meta, Proyecto nuevo, Hábito nuevo, Cerrar). Cada sección (Proyectos, Hábitos) tiene botón «Nuevo ▾»; la flecha lista lo existente para vincular.
- Arreglado: el panel podía desbordar a la derecha (inputs de la tabla sin `min-width:0`); ahora `overflow-x:hidden` y celdas con `min-width:0`.
- Probado con datos inventados a 1400 y 700 px: menús, vincular desde la flecha, sin desborde ni errores.

## 2026-12-06 · Crear desde el panel de la meta y desde la cuenta
- Panel de meta: «+ Nuevo proyecto» (nombre, cuenta, fecha de entrega; «Crear» o «Crear y abrir la cuenta») y «+ Nuevo hábito» (elige cuenta y abre `HabitFormModal` con la meta preseleccionada, prop `defaultMetaId`). Los hábitos del panel se pueden marcar cualquier día.
- `NewTaskModal` (añadir proyecto dentro de una cuenta) tiene selector «Meta a la que responde»; `onAddTask` recibe `metaId` como 6.º parámetro. Ojo: ahora también se le pasa `bizOnly` (antes se perdía).
- Probado con datos inventados: crear proyecto y hábito desde el panel, marcar el hábito (+XP), sin errores. No probado: selector de meta en el modal de la cuenta.

## 2026-12-06 · Meta como panel lateral (estilo Notion)
- `HomeMetaView` ahora es un panel que se abre a la derecha encima de Inicio (Esc o clic fuera cierran): propiedades (fecha límite, trimestre, faltan, estado, avance), Resultado clave (Inicio/Hoy/Meta/Avance; «Hoy» editable si la meta avanza a mano), tabla de Proyectos con «+ Vincular», tabla de Tareas pendientes de esos proyectos (marcables) y Hábitos.
- Probado con datos inventados: abrir, vincular, editar «Hoy», Esc, vista de 420 px; sin errores. No probado: vincular hábito.

## 2026-12-06 · Página de cada meta en Inicio (HomeMetaView)
- Tocar una meta anual en Inicio abre su página (reemplaza las tarjetas Metas y Proyectos activos): cifra y barra, proyectos ligados con sus próximas tareas marcables, hábitos ligados con check del día, y selectores «+ Vincular proyecto/hábito» (escriben `metaId`). «‹ Metas» vuelve.
- Probado con datos inventados: abrir, vincular (3 proyectos), volver; sin errores. No probado: vincular hábito, pantalla angosta.

## 2026-12-06 · Metas ligadas a proyectos y hábitos
- Cada proyecto (`tasks[].metaId`) y hábito (`habits[].metaId`) puede responder a UNA meta anual (ref `Área:id`). Selector en la barra de fechas del proyecto y en el formulario del hábito.
- Cada meta anual tiene `kind`: `med` (a mano), `proy` (cuenta proyectos terminados ligados) o `hab` (cuenta registros de hábitos ligados entre `from` y `to`). Valor efectivo con `metEffCur`; lista de opciones global `META_OPTS` (se actualiza en App).
- Inicio: metas usan el valor efectivo; los proyectos ligados llevan un punto; la etiqueta de Prioridades muestra la meta. Metas: selector de tipo, valor automático, lista de lo ligado y línea «Sin meta».
- Probado con datos inventados: selector guarda `metaId`, auto-conteo (1/3 proyectos, 3/100 hábitos), vistas Inicio y Metas, sin errores. No probado: selector de hábito en el formulario, pantalla angosta.

## 2026-12-06 · Vuelta al Inicio anterior
- Se probaron dos diseños (metas y proyectos unidos; metas como tarjetas clicables con vista interna) y se descartaron. `app.html`/`index.html` volvieron al estado de `ddc1ef2`: metas anuales en 3 cuadrantes por área y proyectos activos debajo.

## 2026-12-06 · Metas como tarjetas clicables (HomeGoals)
- Inicio muestra cada meta como tarjeta; al tocarla se abre su vista interna: meta arriba, debajo proyectos (con sus próximas tareas marcables) y hábitos. Tarjeta «Sin meta» agrupa proyectos sin ligar.
- Vínculos guardados en `links:{p:[idProyecto],h:[idHábito]}` dentro de cada meta de `juego` (metr o metas); sincroniza con `juego`, sin clave nueva. Etiqueta de meta en Prioridades también usa estos vínculos.
- Probado en la copia simulada con datos inventados (tarjetas, abrir, ligar proyecto y hábito): sin errores. No probado: pantalla angosta ni datos vacíos tras este cambio.

## 2026-12-06 · Inicio con hilo meta → proyecto → tarea (rama claude/festive-ritchie-1oxf5s)
- Metas y Proyectos activos se unen en una tarjeta («Metas y proyectos»): cada meta lleva debajo sus proyectos; los sueltos quedan en «Sin meta» (solo si el área tiene metas ligadas).
- Foco y Cumplidas pasan a una franja de una línea. Cada prioridad muestra la meta a la que aporta (si no tiene, el proyecto).
- Probado con datos inventados (Chromium, copia simulada): con datos, sin datos y en 420 px, sin errores de consola. No probado: cuentas con muchas metas.

## 2026-12-06 · conocimiento actualizado (por Programador Cronos local)
- Reescritos `LEEME.md` e `IDEAS.md` al estado actual: Inicio por áreas, Cuentas en la barra lateral, métricas anuales.
- Cambio de nombre de ramas: `claude/clon-AAAA-MM-DD`.

## 2026-12-04 · puesta en marcha
- Primera versión de las instrucciones del clon.

## Panel de meta: proyectos con línea de tiempo y hábitos simples
- Los proyectos vinculados se ven con la misma línea de tiempo que "Proyectos" de la cuenta (nombre completo, check para ciclar estado, × para quitar de la meta).
- Los hábitos vinculados se ven como la tarjeta de Hábitos de la cuenta: nombre, puntos de los últimos 5 días, play (Pomodoro) y check. Sin encabezados de tabla. "＋" crea un hábito en una línea; el ícono de la derecha vincula uno existente o abre el formulario completo.

## Panel de meta: al tocar un proyecto abre ese proyecto
- Antes llevaba a la lista de proyectos de la cuenta; ahora abre directo la ventana de fases/tareas del proyecto tocado (`window.__openTask` → `ProjectDashboard` abre `TaskStepsModal`).

## Panel de meta en celular
- En pantallas ≤640px: tablas sin encabezados, cada proyecto en 2 líneas (nombre y × arriba; fecha, estado y cuenta abajo), resultado clave en bloque compacto, línea de tiempo con scroll horizontal, y espacio extra al final para que el timer flotante no tape contenido.

## Prioridades de hoy en celular
- En ≤640px la tarea ya no se aplasta letra por letra: nombre arriba, puntos de días y nombre del proyecto en las líneas de abajo (también en las listas del horario).

## Panel de meta: fluidez estilo Notion
- No tengo acceso al código de Notion (es privado); se replicaron sus comportamientos visibles.
- Crear varios seguidos: Enter en la fila nueva guarda y deja otra fila lista (Esc termina).
- Panel entra deslizando (respeta "reducir movimiento"), la pantalla de atrás no se mueve mientras está abierto.
- Estados con color (pendiente gris, en curso azul, hecho verde); filas resaltan al pasar el cursor.
- Celular: botones más grandes y campos a 16px para que el teléfono no haga zoom al escribir.

## Panel de meta como espejo de la cuenta
- Proyectos del panel = la misma línea de tiempo de la cuenta, con play, check, prioridad y apertura del proyecto (fases/tareas) sin salir del panel. Se quitó la tabla propia. Hábitos = misma fila que la tarjeta de la cuenta. Todo edita los mismos datos, así que cambiar en un lado se ve en el otro.
- Play cierra el panel para que el selector de Pomodoro quede a la vista. Esc cierra solo la ventana de arriba.

## Una cuenta completa responde a una meta
- Caso de Tristan: varios clientes (cuentas) con muchos proyectos, todos para una misma meta (ej. sueldo de 2 millones). Ahora en el panel de la meta hay "Cuentas": con "＋ Cuenta completa" todos los proyectos de esa cuenta (también los futuros) cuentan para la meta sin vincularlos uno a uno.
- Dato: `projects[].metaId`. Un proyecto sin vínculo propio hereda el de su cuenta (derivado en App: `tasksM`). Un proyecto vinculado a otra meta manda sobre la cuenta. "Quitar" en un proyecto guarda `metaId:''` (excluido a propósito).

## Panel de meta en celular: tarjetas de proyecto
- En ≤640px la línea de tiempo (que se cortaba) se reemplaza por tarjetas: check, nombre completo, cuenta, fases hechas, fecha y play. Tocar la tarjeta abre el proyecto. Se ocultan Trimestre y Estado para aligerar. En escritorio sigue la línea de tiempo de la cuenta.

## Recompensas: «Tu progreso», reino, áreas de vida y cierre del día
- Nueva tarjeta bajo el horario (en celular, al final de Inicio): nivel y XP, frase del día (30 frases, cambia cada día), «Tu reino» (una construcción nueva por nivel: campamento, cabaña, casa… imperio; las futuras se ven apagadas y se anima la nueva), «Áreas de tu vida» (habilidades con más XP y su nivel) y gráfico de 7 días.
- «Cerrar el día»: resumen con XP ganados, lo logrado hoy, dónde creció, la semana y una frase. Se destaca pasadas las 20:00.
- Áreas asignadas por lo que escribes: nuevas Voz (música) y Entrenamiento y Conocimiento (personal), además de las existentes. Usa el mismo libro de XP de siempre (no cambia datos).

## Ventana de proyecto en celular
- La ventana de fases/tareas (Intensivo Videos, etc.) ahora ocupa toda la pantalla del celular (alto real, sin quedar bajo la barra del navegador), esconde la guía de atajos de teclado y reduce la columna de nombres de la línea de tiempo.

## Timer en la barra de arriba (adiós al flotante)
- El timer flotante abajo a la derecha se eliminó (se superponía a los botones en celular). Ahora hay un botón compacto con el tiempo en la barra superior; al tocarlo se abre una tarjeta con tiempo grande, cuenta/proyecto, pomodoros y Iniciar/Pausar/Terminar. Se cierra tocando fuera o con Esc. En celular la tarjeta ocupa el ancho de la pantalla bajo la barra, y se oculta el aviso «Sin sesión activa» (el punto ámbar del botón lo reemplaza).

## Versión visible y auto-actualización
- Cada build lleva un sello de versión (hora de Chile) en `<meta name="cron-build">`; se ve abajo en la barra lateral («versión MM-DD HH:MM»). La app compara con la publicada al abrir y al volver a ella; si hay una más nueva, se recarga sola (máx. 1 vez/min). Evita que el celular se quede con una versión vieja guardada.

## Ventana de proyecto sobre todo lo demás
- La ventana de fases/tareas ahora se dibuja directamente en el `body` (portal) con capa 450, para que ningún botón de la barra superior ni otro elemento quede por encima en el celular.

## Prioridades de hoy: cuentas cerradas por defecto
- Cada cuenta aparece cerrada (nombre, hora y «N pendientes»); se abre al tocarla y se vuelve a cerrar al tocarla otra vez. La hora del bloque pasó de pastilla con borde a texto simple.
- Se quitó también la hora del bloque en la fila de cada cuenta de «Prioridades de hoy» (menos información).

## Prioridades de hoy: hábitos con hora fija o de lote ahora cuentan como pendientes
- Un hábito con hora fija (ej. gimnasio a las 18:00) o dentro de un lote solo salía como bloque en el horario, no en la lista de pendientes. Ahora también aparece bajo su cuenta y se puede marcar. Además se quitó el límite de 8 filas: antes los hábitos (al final de la lista) podían quedar fuera.

## Horario desplegable y pestañas Metas / Proyectos activos
- En Inicio, al tocar un bloque del horario se despliega la lista de sus tareas (marcables); la barra del bloque se llena según el avance y muestra «hechas/total».
- «Metas» y «Proyectos activos» ahora son dos pestañas de una misma tarjeta.
- Lo ya cumplido se apaga: bloques del horario al 100% y grupos «al día» quedan atenuados (se reavivan al pasar el mouse o abrirlos).
- Los hábitos marcados como «bloque fijo» vuelven al horario de Inicio: franja punteada con candado, a su hora, sin arrastrar; se atenúan al cumplirlos.
- Inicio: «Tu progreso» arriba del horario; el horario es más alto (48 px por hora) para que los bloques no se mezclen.
- Inicio: «Tu progreso» pasa a versión mínima (nivel, XP y Cerrar el día) bajo Foco/Cumplidas; el horario ocupa toda la columna derecha.
- Si cambias la fecha límite de una tarea o recordatorio, ya no queda pegado en el día antiguo por haberlo puesto en un bloque del horario: la fecha manda.
- Inicio: bajo la barra de progreso, fila de hábitos de hoy: ícono pequeño con su color y un cuadradito debajo para marcarlo.
- Horario: un bloque sin tareas ya no se muestra; clic derecho sobre un bloque abre «Editar bloque» / «Quitar bloque de tiempo».
- Inicio: se quitó la fila de hábitos bajo la barra de progreso.
- Prioridades de hoy: dentro de cada cuenta, los proyectos van cerrados (con cuántas faltan) y se abren al tocarlos; dentro, las tareas agrupadas por fase; filas más compactas.
- Prioridades de hoy: botón ▶ en cada cuenta para iniciar el Pomodoro/tiempo de esa cuenta (se vuelve ■ mientras corre).
- Fases y tareas (vista de calendario): clic derecho → «Quitar fecha»; arrastra sobre varios nombres de tareas (o Ctrl/Shift + clic) para seleccionarlas y quitarles la fecha de una vez (barra superior).
- Inicio: se quita la franja «Tu progreso»; bajo el horario va «Tus estadísticas» con un hexágono de habilidades que crece (más fuerte, próximo nivel, mensaje). XP: nueva animación (rebote, destellos, +N XP flotante, aro) y sonidos nuevos más musicales (normal, grande, habilidad, nivel).
- Inicio: se quita la franja «Tu progreso»; bajo el horario va «Tus estadísticas» con un hexágono de habilidades que crece (más fuerte, próximo nivel, mensaje). XP: nueva animación (rebote, destellos, +N XP flotante, aro) y sonidos nuevos más musicales (normal, grande, habilidad, nivel).
- Los recordatorios cumplidos también suman XP (+4; los hábitos ya sumaban +8). Al ganar XP, una orbe de luz viaja desde el check donde hiciste clic hasta la barra de XP de la izquierda, que brilla al recibirla, con un tintineo por cada orbe.
- XP según el tiempo: las sesiones con cronómetro dan 1 XP cada 6 min (tope 40; un pomodoro vale mínimo 5) y un bloque del horario reparte entre sus tareas 1 XP cada 5 min (tope 40) a medida que las cumples.
- Completar un proyecto (marcar su check) ahora da experiencia: 25 base + 4 por fase + 1 por tarea (tope 150), con aviso especial «Proyecto completado».
- Libreta de cuenta: la lista de notas queda minimalista (solo el título); la fecha y la etiqueta (cuenta o proyecto) se ven dentro de la nota, bajo el título.
- Sincronización celular/computador: la app ya no se queda con la copia vieja si el celular marcó «cambios pendientes» sin tenerlos (las sesiones dejaban esa marca puesta); además revisa cada 45 s si el otro dispositivo guardó algo, y al abrir no sube la copia vieja si el otro dispositivo guardó después.
- Sincronización: ahora los cambios de dos dispositivos se FUSIONAN (tarea por tarea, hábito por hábito, bloque por bloque) en vez de que uno pise al otro; la app guarda la última versión compartida como punto de partida (chr4_sync_base). Antes, si el celular y el computador cambiaban algo a la vez, el que subía primero ganaba y se perdían marcas y horarios del otro.

## Panel de meta simplificado y editable
- Proyectos ahora son una tabla simple: Proyecto · Cuenta · Deadline (editable en la misma fila, × quita de la meta, clic abre las fases). Se sacó la línea de tiempo, las tarjetas móviles y la sección «Tareas».
- «Resultados clave» editable y liviano: nombre, inicio, hoy y meta se editan en la celda (sin bordes hasta enfocar); se pueden añadir (`m.krs`) y quitar resultados extra. Título de la meta y fecha límite también se editan ahí.
- Avance de la meta = promedio de la fila principal y los resultados extra (`metPct`), usado en Inicio, panel y editor de Metas.
- `onSetCur(area,id,valor)` ahora también acepta un objeto con cambios (patch).

## Metas como tarjetas con «+» y proyectos sin completados
- Panel de meta: la tabla de proyectos oculta los completados (queda una nota «N completados ocultos»); no afecta el avance de la meta.
- Tarjetas de Metas en Inicio: botón «+» en cada área crea una meta en blanco y abre su panel para llenarla. Las metas sin nombre/meta ya no se esconden (aparecen como «Meta sin nombre»).
- `onSetCur(area,null,{id,...})` crea una meta nueva.

## Panel de meta absorbe el editor de Metas
- Panel de meta ahora incluye: «Avanza» (lo anoto yo / al terminar proyectos / al cumplir hábito), «Hitos por trimestre» T1–T4 calculados desde inicio→meta (resalta el trimestre actual, ✓ los alcanzados) y la nota «Al día / Por debajo del ritmo · hoy deberías ir en X · +Y por mes».
- Eliminar meta: desde «···» y un botón discreto al final del panel (con confirmación; no borra proyectos ni hábitos). `onSetCur(area,id,{__del:true})`.
- La página «Metas» antigua se deja por ahora (sigue accesible con ⤢ / «Ver todas»).

## Capa RPG (primer paso)
- Rangos por nivel (`jgRank`): Novato, Aprendiz (1), Explorador (3), Aventurero (5), Veterano (8), Maestro (12), Campeón (17), Leyenda (25).
- Tarjeta de personaje en la barra lateral: rango en dorado, insignia de nivel dorada, barra de XP con degradado y brillo suave.
- Inicio: saludo con rango, nivel y XP de hoy / faltantes para subir; «Prioridades de hoy» pasa a «Misiones de hoy».

## Inicio rediseñado estilo RPG + «no cumplida» con clic derecho
- Nuevo HUD de personaje (`HomeHud`): insignia hexagonal dorada con nivel, nombre y rango, barra de XP con brillo y niveles por área (Música / Profesional / Personal). Las bolitas de XP vuelan a esta barra.
- Tres fichas simétricas bajo el HUD: Foco de hoy · Cumplidas · XP de hoy (con racha de días, `jgStreak`). Si hay un Pomodoro en marcha, la ficha de foco ocupa toda la fila.
- Estilo común: títulos en versalitas con rombo dorado, filete dorado en el borde superior de las tarjetas. Saludo simple con frase del día.
- «Misiones de hoy» simplificado: una fila por cuenta (icono, nombre, nº de pendientes, ▶ Pomodoro); al abrir, lista plana de lo pendiente con el proyecto en pequeño. Las hechas se esconden tras «Ver hechas (n)». Se arrastra la fila al horario como antes.
- «No cumplida»: clic derecho (o botón ⋯ en táctil) sobre una misión → Marcar cumplida / Marcar como no cumplida. Hábitos usan `skipLog` (ya existía, ahora también en Inicio y en el horario); subtareas usan `actLog[día]='no'`. No suman XP, salen de pendientes y del total de «Cumplidas», y se pueden revertir. `onToggleHabitSkip` ahora está en `dayActions`.
- Meta nueva que se cierra sin datos se borra sola (evita tarjetas «Meta sin nombre»).

## Estadísticas encajadas + Metas más visuales
- Las estadísticas salen de la columna del horario y pasan a una banda inferior de ancho completo (`HomeStats`): hexágono de habilidades + una sola frase que cambia según tu estado (racha, XP de hoy) + 3 cifras reales «últimos 7 días vs. los 7 anteriores» (XP, logros, foco) con ▲/▼. Se sacó lo redundante (nivel, reino, barras por área, últimos 7 días en barritas). «Cerrar el día» se mantiene. `StatHex` tiene modo `lean`.
- Columnas de Inicio alineadas: la tarjeta «Misiones de hoy» se estira (`.hp-mis`) para igualar la altura del horario.
- Metas en Inicio rediseñadas como fichas: anillo de avance con %, números clave grandes y compactos (85 / 200, 2 M…), flecha ▲/▼ de ritmo contra el año, 4 barritas de hitos trimestrales; encabezado de área con icono en cuadro de color y avance promedio. Texto pequeño y con ajuste responsivo.

## Fichas de metas sin porcentajes
- Anillo con degradado y un icono central según el tipo de meta (círculo-objetivo / carpeta para proyectos / flechas para hábitos; ✓ dorado al completarse), con una marca que indica dónde deberías ir hoy en el año.
- Números clave: actual grande, «/ meta» pequeño y chip ▲/▼ con la diferencia contra el ritmo (solo cuando el año ya empezó).
- Barra de ruta con divisiones por trimestre, relleno de avance y marcador de hoy. Se eliminaron todos los porcentajes de la tarjeta (incluido el promedio del área).

## Metas: solo lo esencial
- Ficha de meta = nombre pequeño + número actual / meta + una barra (con divisiones trimestrales y marcador de hoy cuando el año ya empezó). Se quitó el anillo con icono, el rombo del título y «Ver todas ›»; tocar el fondo de la tarjeta ya no abre la página antigua de Metas.

## Miniaturas de progreso (reemplazan al hexágono)
- Se eliminó la banda del hexágono. La frase motivadora y «Cerrar el día» pasan al HUD de Tristán.
- Las tres fichas bajo el HUD (Foco · Cumplidas · XP de hoy) ahora llevan una miniatura de 14 días (`Spark`) y la variación contra la semana anterior.
- Nueva fila de 6 mini-habilidades (`HomeMinis`): nivel, barra al siguiente nivel y +XP si crecieron hoy.

## Barras de metas: aviso cuando falta «Hoy»
- Causa probable de barras vacías: el número estaba en «Inicio» y «Hoy» en blanco (la barra mide de Inicio a Hoy). Ahora la ficha muestra «—» cuando falta «Hoy», el panel avisa «Falta “Hoy”…» y el campo muestra el texto «Hoy».

## Anotar «Hoy» directo en la ficha de meta
- El número grande de cada ficha manual es editable (toca, escribe, Enter): actualiza «Hoy» sin abrir el panel y la barra avanza al instante. Si el avance es mayor que 0 la barra muestra al menos una pizca (mín. 4%).

## Avance de metas = lo que llevas (desde 0)
- En metas que suben (meta > inicio), el avance es «Hoy» / «Meta» medido desde 0, sin importar «Inicio». «Inicio» solo cuenta en metas que bajan (peso). Si «Hoy» está en blanco y hay un «Inicio», se toma ese número como lo que llevas. Helper `metS`; `metEffCur` cubre el caso en blanco.

## Panel de meta estilo juego
- Cabecera tipo «misión»: icono de área, título editable, número grande de lo que llevas (editable) y meta con bandera.
- Camino de hitos: barra con relleno degradado, 4 nodos T1–T4 con su valor (dorado con ✓ al alcanzarlos, anillo pulsante el siguiente, trofeo en T4) y marcador de dónde deberías ir hoy.
- Fichas con icono en vez de texto: días que faltan, ritmo ▲/▼, fecha límite, cómo avanza (Manual/Proyectos/Hábitos), «Inicio» (solo metas manuales), cuentas vinculadas.
- Resultados clave extra como filas con mini barra; proyectos como tarjetas (icono de cuenta, anillo de avance, deadline que se pinta ámbar/rojo cerca de vencer). Se eliminó la lista de propiedades y las tablas.

## Fichas de metas solo lectura
- Se quitó la edición del número en las fichas de Inicio; los valores se cambian únicamente dentro del panel de la meta (tocar la ficha lo abre).

## Resumen consolidado (Foco · Cumplidas · XP + habilidades)
- Las tres fichas y la fila de 6 habilidades se unieron en una sola tarjeta compacta (`.rs`): tres métricas con mini gráfico y variación ▲/▼, y debajo las habilidades en una línea (nombre, nivel y barra). Se quitaron los textos de apoyo («vs. semana pasada», «misiones de hoy»…). Si hay Pomodoro en marcha, su cronómetro aparece en una tarjeta aparte encima.

## Cierre del día + Intangibles
- «Cerrar el día» abre ahora un panel visual de la misión del día: trofeo (con confeti si cumpliste todo), barra de nivel con el XP ganado hoy, 4 tarjetas (misiones, foco/pomodoros, XP, racha), proyectos completados hoy, lo logrado por cuenta y dónde creció cada habilidad. Se abre solo una vez al día cuando completas todas las misiones.
- Cada proyecto completado permite marcar qué «intangibles» reales ganaste (Ingreso, Reputación, Habilidad, Contactos, Libertad, Confianza, Salud, Creatividad; se sugieren según el área). Se guarda en `task.gains`.
- Botón 🏆 en el HUD abre «Tus intangibles»: colección con contadores, filtro y proyectos completados editables. El día cerrado se guarda en `juego.closed[día]` y el botón pasa a «Día cerrado ✓» (pulsa en dorado después de las 20:00 si sigue abierto).
- Nuevo callback `onJuegoUpdate` en `dayActions`.

## Panel de cierre → pantalla de recompensa
- Rediseño inspirado en pantallas de victoria de juegos: sin listas ni tarjetas de texto. Secuencia que se revela sola: título dorado, anillo de misiones, 3 estrellas, 3 fichas (XP, foco, racha), barra de nivel, medallas por cuenta y **cartas de botín** (una por proyecto completado, con rareza Común/Raro/Épico/Legendario según su XP) donde se eligen los intangibles con íconos.
- Un solo botón «Reclamar» (cierra el día) y acceso a la colección con el trofeo.

## Pausar proyectos
- `task.paused` (+`pausedAt`). Clic derecho en un proyecto (lista «Proyectos» de la cuenta, filas de tareas) → «Pausar / Reanudar proyecto»; también botón junto a «Reacomodar fases» dentro del proyecto.
- Un proyecto pausado sale atenuado con etiqueta «Pausa», va al final de la lista, no permite iniciar pomodoro y se excluye de: misiones de hoy, horario, planificador diario/semanal, contadores de pendientes, panel «Hoy» del proyecto y alertas. Sus fechas se pueden revisar abriéndolo. El XP ya ganado no cambia.

## Trofeo = mismo panel de recompensa, en cualquier momento
- El 🏆 del HUD abre ahora el panel de recompensa en modo «Tu día hasta ahora» (botón «Seguir», no cierra el día). «Cerrar el día» abre el mismo panel con «Reclamar».
- Nuevo bloque «lo clave»: hasta 3 filas con lo más importante del día (avance por proyecto con barra y % total + «+N hoy», hábitos, tiempo de foco) y «Ver detalle (n)» con el resto de lo hecho. Reemplaza las medallas.
- La colección de intangibles pasó al botón ★ del pie del panel.

## Añadir misiones por cuenta, día honesto y animaciones
- «Misiones de hoy»: al pasar el mouse bajo la última tarea de una cuenta aparece «＋ Añadir misión» (también un ＋ en la cabecera de la cuenta). Enter crea un recordatorio silencioso (`silent:true`, sin avisos ni alertas) para ese día en esa cuenta y el campo queda abierto para seguir añadiendo.
- Honestidad: lo «no cumplido» cuenta en el total (`tot`); el día solo llega al 100% / «Misión cumplida» si nada quedó sin cumplir. El panel avisa «N misiones sin cumplir».
- Fluidez: `AnimNum` (números que ruedan de un valor a otro con destello dorado al subir) en XP, foco, cumplidas y misiones; «+N XP» flotante sobre el nivel al ganar XP; animación de subida de nivel; las filas nuevas entran con animación.

## Calendario de la cuenta: tipos, preparación e integración con las misiones
- El «Calendario Editorial» de cada cuenta (tabla `contenido_editorial`, la misma que alimenta Enzo) suma tipos Story, Video y Música, y una sección **Preparación** por tarjeta: pasos con «N días antes» (por defecto: Video = guion −4, grabar −2, editar −1; Story = preparar imagen −1; Música = grabar −3, mezclar −1; editable, se guarda en `project.calPrep`, sin tocar el esquema de Supabase). Los pasos pendientes se ven como marcas punteadas ✎ en el día en que toca trabajarlos.
- Las publicaciones del día y sus pasos de preparación (y los atrasados de 3 días) aparecen en «Misiones de hoy» de su cuenta con la etiqueta «Publicar · tipo» / «Preparar · tipo». Marcar publicada cambia el estado en la tabla; marcar un paso lo guarda en la cuenta.
- La app carga las tarjetas de ±días de todas las cuentas y se actualiza al cambiar algo en el calendario.

## Recordatorios sincronizados, sonidos suaves, frases, grafito y bloques fijos editables
- Al marcar un check en Inicio (tarea, hábito o tarjeta del calendario) se marca también como hecho el recordatorio pendiente de esa cuenta con el mismo nombre (`onSyncRem`).
- Sonidos: toda la interfaz (clics, hover, avisos, logros) pasa a tonos senoidales redondos y suaves con filtro pasa-bajos; sin armónicos agudos.
- Frases: 97 frases motivacionales, una por día sin repetirse en ~3 meses (paso 37 coprimo con 97). Ya no aparece «N días seguidos, no rompas la cadena».
- Look grafito en Inicio (tarjetas, HUD, panel de recompensa) y panel de métricas rediseñado (número grande y liviano, deltas en pastilla, línea de acento, habilidades en fila).
- Horario de hoy: se quitó «+ Bloque». Los bloques fijos (rutinas con hora) se arrastran/redimensionan o se tocan para editar y preguntan «Solo hoy» (`habit.timeOv[día]`) u «Hoy y los próximos días» (cambia `time`/`durMin`).

## 2026-12-11 — Cronómetro en la barra lateral, sonidos distintos, frases de pensadores, Calendario
- Barra lateral: la tarjeta de XP se reemplazó por un cronómetro (iniciar/pausar/terminar, barra pomodoro). Se quitó el bloque de niveles por área del HUD y de la barra.
- Sonidos: cada sonido de interfaz y cada aviso tiene ahora su propia voz (altura, forma, armónicos, melodía).
- Frases: 102 citas atribuidas a pensadores (sin dudosas), sin repetir día a día (paso coprimo con el total).
- Nueva vista «Calendario» bajo «Mi semana»: selector de cuenta (por defecto la que contenga "Wolf"), tarjetas con etapa local (idea, diseño, revisión, aprobada, programada) y preparación.
- Más vida: acentos más ricos, brillo ambiental en el HUD, microanimaciones (respeta reduce-motion).

## 2026-12-12 — Calendario simplificado
- Vista Calendario: selector de cuenta y de tipo como botones desplegables (sin círculos de color); cuenta por defecto la que contenga "Wolf".
- Tipos reducidos a WhatsApp, Story, Reel y Serie ("Video" se muestra como Reel). Se quitó el punto de color de las tarjetas.

## 2026-12-12 · Calendario: acciones de trabajo y días de trabajo
- Cada tarjeta del calendario tiene ahora «Acciones de trabajo» en orden (Guion, Grabar audio, Grabar video, Editar, Programar…), cada una con su etiqueta de color y su fecha editable. Plantillas prepicadas por tipo (Reel, Serie, Story, WhatsApp, Música).
- Botón «Días de trabajo»: muestra u oculta en el calendario las acciones de cada pieza, en el día que toca hacerlas.
- Las acciones del día aparecen también como misiones. Datos locales en la cuenta, sin tocar la tabla del servidor.

## 2026-12-12 · Calendario: Reel, panel estable, estados editables, selección múltiple
- Las tarjetas «Feed» se muestran y filtran como «Reel».
- Arreglado: al tocar dentro de una tarjeta abierta, el panel se cerraba (una capa invisible lo tapaba).
- Estados editables por cuenta (Grabar audio, Grabar video, Editar video, Listo, Programado): nombre, color, agregar y borrar. Las acciones de trabajo usan esos mismos estados.
- Plantillas por tipo: «Guardar como plantilla» y «Aplicar plantilla» desde la tarjeta.
- Selección múltiple arrastrando sobre las tarjetas (o Ctrl/Mayús + clic), con «Borrar (n)» y confirmación; ya no se marcan los números del calendario.

## 2026-12-13 · Revisión nocturna (rutina dentro de la sesión con acceso)
- Revisión del Calendario en móvil (390 px): sin desbordes, panel de tarjeta dentro de pantalla, sin errores de consola. No hizo falta cambiar código.
- La rutina nocturna ahora corre en la sesión que tiene permiso de subir cambios (la anterior no podía clonar el repositorio).

## 2026-12-13 · Segunda revisión nocturna (prueba de la rutina)
- Inicio con datos completamente vacíos probado en escritorio (1400 px) y móvil (390 px): carga sin errores de consola ni desbordes, la barra lateral muestra «Sin cuentas aún». Sin cambios de código.

## 2026-12-13 · Nombres completos
- Panel de métricas: las seis habilidades pasan a 3 columnas × 2 filas también en escritorio; «Conocimiento» y «Entrenamiento» se leen completos (antes se cortaban con «…»). Verificado en 1400 y 390 px, sin errores de consola.
- Inicio: los nombres de tareas, planes y tarjetas bajan de línea en vez de cortarse con «…».

## 2026-12-13 · Prueba de rutina completa: foco visible
- Accesibilidad: al navegar con teclado (Tab) los botones, enlaces y selectores muestran un anillo dorado suave (`:focus-visible`); con el mouse o el dedo no aparece. Verificado en escritorio y móvil, sin errores de consola.

## 2026-12-13 · Horario: bloques fijos desde un clic
- Al tocar o arrastrar en el «Horario de hoy», el selector ahora pregunta «¿Qué hábito va aquí?»: lista simple de los hábitos que tocan hoy (con su cuenta); un clic lo convierte en bloque fijo a esa hora y con esa duración (`fixed`, `time`, `durMin`).
- Si no existe, se crea ahí mismo: campo «＋ Hábito nuevo…», cuenta a elegir y Enter/Crear (diario, bloque fijo).
- El bloque de tiempo por cuenta sigue disponible con el enlace «Solo reservar tiempo para una cuenta» (y «Elegir un hábito» para volver).
- Probado en escritorio y móvil con datos inventados, sin errores de consola.

## 2026-12-13 · Misiones de hoy: distintivo de horario
- Cada cuenta en «Misiones de hoy» muestra un reloj junto al contador: dorado con visto si ya tiene un bloque (de tiempo o fijo) en el horario del día, y gris con manecillas si aún no tiene hora (solo si tiene pendientes). Se actualiza al instante al agregar o quitar bloques.
- Probado en escritorio y móvil con datos inventados, sin errores de consola.

## 2026-12-13 · Calendario: mover acciones de trabajo y resaltar la publicación
- Las acciones de trabajo (Grabar audio, Editar video…) se arrastran a otro día; la fecha de la acción se guarda como «días antes» de la publicación (no puede quedar el mismo día ni después de ella).
- Al pasar el mouse sobre una tarjeta o una acción, todas las de la misma publicación destacan y el resto baja la opacidad (solo CSS/DOM, sin volver a pintar el calendario).
- Probado con datos inventados: 5 elementos resaltados (tarjeta + 4 acciones), el resto a 25%; al salir vuelve todo; arrastrar de un día a otro cambia la fecha.

## 2026-12-13 · Calendario: alta rápida con filtros
- Con una cuenta y un tipo elegidos en los filtros, crear una tarjeta (＋ del día, doble clic en un día o «Nueva entrada» en el mes actual) ya no abre el formulario: aparece un campo «Nombre…» en ese día; Enter crea la tarjeta con el tipo filtrado, en borrador y en esa cuenta; Esc cancela. Con «Todos» sigue el formulario completo.
- Probado con datos inventados (tipo Reel): doble clic → campo → «Cover Prueba» + Enter crea la tarjeta tipo Reel. Sin errores de consola.

## 2026-12-13 · Calendario: arrastre de acciones con el mouse (sin arrastrar-y-soltar nativo)
- Las acciones de trabajo ahora se mueven con un arrastre propio (mouse abajo, mover, soltar): aparece una etiqueta flotante, la celda de destino se marca y al soltar cambia la fecha. Ya no depende del arrastre nativo del navegador, que fallaba en algunos equipos.
- Un clic simple sigue abriendo la tarjeta; soltar el mismo día o después de la publicación no hace nada.
- Probado con datos inventados: 14 → 9 cambia; soltar tarde no cambia; clic abre el panel; sin restos de la etiqueta flotante ni errores de consola.

## 2026-12-13 · Calendario: los cambios de la vista Calendario ahora se sincronizan
- La vista «Calendario» guardaba los cambios (mover acciones, estados, plantillas) solo en memoria local sin pedir sincronización inmediata; una sincronización posterior podía devolver el valor anterior y la acción «volvía» a su día. Ahora cada cambio llama a `forceSync()`, igual que el calendario dentro de la cuenta.
- Verificado: tras mover una acción el valor sigue guardado 4 s después; sin errores de consola.

## 2026-12-13 · Calendario: ya no se esconden tarjetas ni acciones
- Cada día muestra todas sus tarjetas y todas sus acciones de trabajo (antes solo 3 tarjetas y 2 acciones, el resto se perdía). Si no caben, la celda se desplaza con una barra fina.
- Probado con 5 elementos en un mismo día: se ven los 5; sin errores de consola.

## Nota de publicación
- GitHub Pages cancela el despliegue en curso si llega otra subida a `main`, y a veces el paso «Deploy» falla o se queda en cola. Tras publicar, comprobar en Actions que el último «pages build and deployment» termine en verde; si falla, reintentar solo ese trabajo, y evitar subidas seguidas.

## 2026-12-13 · Calendario: días de otros meses y acciones que cruzan de mes
- La carga de tarjetas pedía solo el mes visible (más 10 días); por eso en diciembre los días 28–31 y 1–3 no mostraban lo que sí aparecía al pasar a enero (tarjetas de enero y sus acciones de trabajo). Ahora se piden desde 10 días antes del mes hasta 45 días después, así la grilla completa y las acciones de tarjetas posteriores se ven en ambos meses.
- Probado con datos inventados: en diciembre aparecen la tarjeta del 30, las acciones de enero (29–31, 1) y la tarjeta del 2 de enero. `mk_test.py` ahora filtra por fecha igual que el servidor real.
- 2026-12-13: el paso «Deploy» de Pages volvió a fallar y el reintento quedó en cola; se resolvió con una subida nueva (la cola no se puede cancelar por la API).

## 2026-12-14 · Rutina nocturna (en sesión): barra de misiones con vida y celebración
- «Misiones de hoy»: la barra de progreso tiene un destello dorado suave que la recorre (se apaga con «reducir movimiento»); al cumplir todas las misiones del día la barra se engrosa, brilla en dorado y muestra un halo. Solo CSS, sin cambios de datos.
- Probado en 1400 y 390 px con datos inventados: animación activa, sin desbordes ni errores de consola. El estado «completo» se verificó añadiendo la clase a mano (el flujo de cumplir las 7 misiones no se automatizó).

## 2026-12-15 · Rutina nocturna: subida de nivel por habilidad
- Panel de métricas: cuando una habilidad sube de nivel, su casilla destella en dorado, el número crece un instante y aparece «¡Nivel N!» durante ~2 s; la barra de progreso de cada habilidad se anima al avanzar. Se desactiva con «reducir movimiento».
- Probado con datos inventados: con todas las habilidades a 2 XP del nivel 1, al cumplir una misión una habilidad pasó a nivel 1 con destello y etiqueta; se apagó sola a los ~2,5 s. 390 px sin desbordes, sin errores de consola.

## 2026-12-15 · Inicio: «Correr la semana un día»
- Nuevo botón (flecha →) junto a la fecha en Inicio. Muestra cuántas tareas y recordatorios se moverán y, al confirmar, pasa un día adelante todo lo pendiente desde ayer hasta el domingo (ayer → hoy, hoy → mañana, …); lo atrasado de antes pasa a hoy. No toca hábitos ni lo de la semana siguiente. Usa `onPostpone` (que libera la hora/bloque de esas tareas) y sincroniza al instante.
- Probado con datos inventados: ayer→hoy, hoy→mañana, mañana→pasado, atrasado→hoy, y una tarea de la semana siguiente intacta; sin desbordes en 390 px y sin errores de consola.

## 2026-12-15 · Calendario: WhatsApp sin acciones de trabajo y con botón «publicado»
- Las tarjetas WhatsApp ya no generan acciones de trabajo (ni marcas punteadas en el calendario ni misiones de preparación): solo importa si se publicó.
- Cada tarjeta WhatsApp tiene, junto a su etiqueta, un círculo ✓: un toque la marca como publicada (círculo dorado, tarjeta atenuada, `status` = `publicado`); otro toque la devuelve a `borrador`. No abre el panel.
- Probado con datos inventados: sin acciones para la tarjeta WhatsApp, el estado queda guardado como publicado y se deshace; 390 px sin desbordes, sin errores de consola.

## 2026-12-15 · Misiones de hoy: clic derecho recuperado, «no cumplida» pasa a mañana y «Quitar»
- Causa: el menú del clic derecho se dibujaba dentro de una tarjeta con animación, y por eso aparecía fuera de pantalla. Ahora se dibuja directo en la página.
- «Marcar como no cumplida» en una tarea la pasa a mañana (se ve en el proyecto); al deshacer vuelve a hoy.
- Nuevo «Quitar» (con confirmación) para tareas y recordatorios desde el mismo menú.
- Probado con datos inventados: menú visible, quitar tarea/recordatorio, no cumplida mueve la fecha; sin errores de consola.

## 2026-12-15 · Misiones de hoy: sin tarjetas WhatsApp ni de tipo desconocido
- Las tarjetas del calendario de tipo WhatsApp o con un tipo que el calendario no reconoce (p. ej. «Stories») ya no aparecen en Misiones de hoy. Antes aparecían ahí aunque el calendario con filtro no las mostraba.
- No se probó con datos reales; es un filtro simple sobre el tipo.

## 2026-12-16 · Misión nocturna: «¡Día completo!» en Misiones de hoy
- Al completar todas las misiones del día aparece junto al contador un «¡Día completo!» dorado con una entrada suave (sin animación si el sistema pide menos movimiento).
- Probado en la copia simulada con datos inventados: 0/7 sin cartel, 7/7 con cartel; 390 px sin desborde; consola sin errores.

## 2026-12-16 · Misiones de hoy: Pomodoro por actividad
- Cada misión (tarea, hábito, recordatorio, publicación) tiene su botón ▶ para iniciar el Pomodoro sobre esa actividad. El botón de la cabecera de la cuenta se quitó.
- Tarea y hábito registran el tiempo sobre ellos; recordatorio y publicación lo registran en su cuenta. Mientras corre, el ▶ de esa fila se vuelve dorado (■) y detiene el tiempo.
- Probado en la copia simulada: 7 botones, el modal de Pomodoro abre, queda activa 1 fila, 390 px sin desborde, consola limpia.

## 2026-12-16 · Panel «Tus logros» y bloques de hábitos en Misiones de hoy
- Nuevo panel «Tus logros» en Inicio, bajo el resumen: pestañas Semana / Mes / Año con misiones logradas, XP, tiempo de foco y días activos (con ▲ si superas el período anterior; nunca se muestra una baja), gráfico de barras, las 3 habilidades que más crecieron y el mejor día. Se calcula con el libro de XP y las sesiones ya guardadas.
- Los hábitos de un lote (bloque de hábitos del horario) que toca hoy salen juntos en Misiones de hoy bajo el nombre del lote, con su hora, y ya no bajo su cuenta. En esas filas se lee el nombre de la cuenta.
- Probado en la copia simulada con datos inventados: lote con 2 hábitos fuera de su cuenta, pestañas con números distintos, 390 px sin desborde, consola limpia. El año se calcula como 360 días.

## 2026-12-16 · «Tu mes»: panel de proyectos terminados y avance
- Se quitó el panel «Tus logros» de Inicio (no era lo pedido). En su lugar hay un segundo botón junto al trofeo del encabezado (icono de calendario) que abre «Tu mes».
- «Tu mes» muestra, con flechas para ver meses anteriores: proyectos terminados en el mes, proyectos que avanzaron, días con avance, la lista de terminados (con cuenta y fecha) y el avance de cada proyecto en marcha con barra (gris lo que ya había, dorado lo ganado ese mes). Tocar un avance abre su cuenta. Sin XP ni foco como protagonistas.
- El avance del mes sale de las tareas con XP registrado ese mes; las marcadas sin registro de XP no cuentan.
- Probado en la copia simulada con datos inventados; 390 px sin desborde; consola limpia.

## 2026-12-16 · Bloques de hábitos creados en el horario de hoy
- En el horario, «Nuevo bloque» ahora pide un nombre (ej. «Rutina matutina») y deja marcar varios hábitos (incluidos los que hoy no tocan, avisando «hoy no toca»), o crear uno nuevo ahí mismo. Ya no convierte el hábito en uno fijo a esa hora.
- El bloque aparece en el horario con su nombre y, en Misiones de hoy, como un grupo con ese nombre y sus hábitos; esos hábitos ya no salen bajo su cuenta. Se quitó la hora que mostraba el grupo de lote.
- Probado en la copia simulada: bloque con 2 hábitos, grupo propio en Misiones de hoy, 390 px sin desborde, consola limpia.

## 2026-12-16 · Misiones de hoy: solo bloques propios, con icono de rayo
- Misiones de hoy ya no agrupa por «lotes» antiguos (de ahí salía «Tareas rutinarias»); esos hábitos vuelven a su cuenta. Solo aparecen como grupo los bloques que se crean en el horario de hoy, con el nombre elegido.
- El icono de esos grupos es un rayo dorado.
- Probado en la copia simulada con un lote sembrado: no aparece como grupo; el bloque nuevo sí, con su nombre.

## 2026-12-16 · Bloques: solo hábitos que tocan hoy
- El selector de hábitos del bloque nuevo y el grupo en Misiones de hoy muestran solo los hábitos que tocan hoy según su repetición; los de otros días no aparecen aunque estuvieran en el bloque.
- Probado con un hábito semanal de otro día: no sale en el selector ni en el grupo.

## 2026-12-16 · Bloques de hábitos que se repiten
- Al crear un bloque en el horario se puede elegir los días en que se repite (L M X J V S D o «Todos»); sin días vale solo hoy. Los que se repiten se guardan como lotes y salen en el horario de cada día elegido y como grupo (rayo + nombre) en Misiones de hoy, mostrando solo los hábitos que tocan ese día.
- Mover o estirar el bloque repetido cambia su hora para todos los días; «Quitar» pide confirmar y lo borra de todos los días.
- Vuelven a verse como grupo los lotes antiguos que existan (se quitan desde el horario).
- Probado en la copia simulada: bloque «Todos» con 2 hábitos en horario y Misiones de hoy; 390 px sin desborde; consola limpia.

## 2026-12-16 · Misiones de hoy: acciones de preparación de tarjetas de cualquier tipo
- Las acciones de preparación de las tarjetas del calendario (p. ej. «Grabar audio de pista original 1») salen en Misiones de hoy el día que tocan, sea cual sea el tipo de la tarjeta (WhatsApp sigue sin acciones). Antes se perdían si el tipo no era WhatsApp/Story/Reel/Serie.
- La fila «Publicar» sigue saliendo solo para tarjetas Story, Reel y Serie.
- Probado con una tarjeta de tipo «Cover» y una «Stories» inventadas: sale la acción de la primera; la segunda sigue oculta.

## 2026-12-16 · Editar bloques de hábitos (nombre, hábitos, días)
- Los bloques de hábitos (los que se repiten y los de solo hoy) se editan desde el ✎ del grupo en Misiones de hoy o desde el horario: cambiar nombre, ver cuántos hábitos tiene y marcar/desmarcar cuáles incluye, y cambiar los días si se repite.
- Probado en la copia simulada: renombrar, quitar un hábito y un día; el grupo y el lote se actualizan.

## 2026-12-16 · «Dejar sin fecha (para después)» en Misiones de hoy
- Clic derecho (o ⋯) en una tarea de Misiones de hoy → «Dejar sin fecha (para después)»: le quita la fecha sin borrarla; sale de hoy y queda en su proyecto para revisarla luego.
- Probado en la copia simulada: la tarea queda «sin fecha», sale de la lista y las demás no cambian; consola limpia.

## 2026-12-16 · Misiones de hoy: ordenar arrastrando y Pomodoro solo en la fila elegida
- Cada misión pendiente tiene un asa ⋮⋮ a la izquierda (visible al pasar el mouse, siempre en pantallas táctiles). Se arrastra hacia arriba o abajo: la tarjeta sigue el puntero con sombra y las demás se apartan con una transición suave. El orden se guarda en el juego (`ord`) y se sincroniza.
- Corregido: al iniciar un Pomodoro desde una fila, solo esa fila queda activa (■ dorado). Antes se marcaban todas las de la misma tarea porque el tiempo se registra por tarea; ahora la sesión recuerda la fila.
- Probado en la copia simulada: arrastre guarda el orden y se mantiene; una sola fila activa; consola limpia. No se probó con dedo real en móvil.

## 2026-12-16 · Misiones de hoy: cambiar el nombre de tareas y hábitos
- Doble clic sobre el nombre, o clic derecho → «Cambiar nombre», edita en el lugar (Enter guarda, Esc cancela). En una tarea el cambio se guarda en su fase del proyecto; en un hábito, en el hábito.
- Probado en la copia simulada: el nombre cambia en los datos de la tarea; consola limpia.

## 2026-12-16 · Calendario: las acciones de trabajo ya no se cargan solas
- Las tarjetas nuevas (y las que no tengan acciones propias) ya no traen las acciones prepicadas de grabar/editar/programar. Se agregan a mano en el panel de la tarjeta, o con el botón «Aplicar plantilla» si se quieren las de siempre.
- Las acciones que ya estaban guardadas en una tarjeta (editadas, movidas o marcadas) se conservan.
- Probado en la copia simulada: una tarjeta Reel sin acciones propias no genera misiones; consola limpia.

## 2026-12-16 · Calendario: botón «Limpiar acciones»
- Nuevo botón «Limpiar acciones» junto a las flechas del mes: quita las acciones de trabajo guardadas de las tarjetas del mes visible (respeta el filtro de tipo), con confirmación que dice cuántas. Las tarjetas no se borran.
- Probado en la copia simulada: una tarjeta con 2 acciones queda con 0 y la tarjeta sigue; consola limpia. No se tocaron datos reales.

## 2026-12-16 · Calendario para clientes (solo lectura, en vivo)
- Nueva página `calendario.html`: muestra el calendario de una cuenta en solo lectura, con navegación por mes, series, etapa y «De qué trata». Se abre con un enlace que lleva un código (`?t=…`); sin código válido muestra un aviso. Se actualiza sola cada minuto. La página no contiene claves ni datos.
- Los datos salen de una función de Supabase (`calendario-cliente`, sin JWT) que recibe el código y devuelve solo las tarjetas de esa cuenta (título, tipo, fecha, serie, etapa y texto escrito después de «Cliente:» en la descripción). Los códigos viven en la tabla `calendario_compartido` (sin acceso para la clave pública); borrar o desactivar la fila corta el enlace.
- Las notas internas de la descripción no se muestran; la etapa se deduce del estado y de esas notas.

## 2026-12-16 · Calendario: casilla «Guion / notas · lo ve el cliente»
- En el panel de cada tarjeta hay una casilla editable «Guion / notas · lo ve el cliente». Lo escrito se guarda al salir de la casilla, dentro de la descripción después de «Cliente:» (sin cambiar el esquema), y aparece como «De qué trata» en el calendario compartido. Lo que ya había en la descripción queda aparte como «Notas internas» y no se muestra al cliente.
- Probado en la copia simulada: se conserva el texto interno y se agrega la línea «Cliente: …»; consola limpia.

## 2026-12-16 · Calendario compartido: sin serie ni descripciones de etapa; etapa = la de Chronos
- La página `calendario.html` ya no muestra series ni textos explicativos de la etapa. Cada tarjeta muestra su etapa (con su color) tal como está en Chronos; si no tiene etapa elegida, el estado de la tarjeta (Borrador / Listo / Publicado). Publicado manda sobre la etapa, igual que en Chronos.
- La función `calendario-cliente` (v2) lee solo el nombre y color de las etapas de la cuenta y la etapa elegida por tarjeta.
- Probado con el enlace real de la función: 8 tarjetas, texto «Cliente:» reflejado, estado «Borrador» mientras no se elige etapa.

## 12-16 · Comentarios del cliente (calendario compartido)
- El cliente puede escribir comentarios por tarjeta en la página compartida (con límites: 2000 caracteres, 6 por minuto, 300 por tarjeta).
- En el panel de cada tarjeta de Chronos, «Notas internas» se reemplaza por «Comentarios del cliente» (solo lectura, con fecha y hora). El texto interno sigue guardado, solo no se muestra.
- «Guion / notas · lo ve el cliente» sigue editable por Tristan.

## 12-16 · Comentarios: visto bueno y borrar
- Cada comentario tiene un botón ✓ (revisado/corregido, se ve tachado y atenuado) y un botón para borrar; funciona tanto en la página del cliente como en el panel de Chronos, y el estado se comparte.
- Base: columna `resuelto` en `calendario_comentarios`; la función del cliente acepta acciones de marcar y borrar solo dentro de su proyecto.

## 12-16 · Calendario: tarjetas editables, sin «Limpiar acciones»
- Se quitó el botón «Limpiar acciones».
- En el panel de la tarjeta ahora se edita el nombre, la fecha y el tipo (antes solo se podía ver). Se guarda al instante.

## 12-16 · Rediseño visual del calendario (EN REVISIÓN, no publicado en index.html)
- Respaldo del estado anterior: `agente/respaldo/app-antes-rediseno-calendario.html` (y commit 88dc74a en main).
- Solo cambia el aspecto (CSS en app.html, bloque «Rediseño visual del calendario»): calendario centrado, mes grande, botones más grandes y distribuidos, días como cajas con aire, tarjetas con «tipo · etapa» arriba y título completo, panel flotante redondeado.
- Se prueba en `vista-previa.html`. `index.html` sigue con el diseño anterior hasta que Tristan apruebe. Si no le gusta: borrar el bloque CSS y `vista-previa.html`.

## 12-16 · Vuelta atrás: acciones del calendario en Misiones de hoy
- Tristan no quiso ese cambio (acciones solo en su día / rango de 150 días): se restauró el comportamiento anterior. Las acciones prepicadas no deben verse como tarjetas nuevas ni duplicar ruido.
- El rediseño del calendario sigue SOLO en vista-previa.html (index.html sin él).

## 12-16 · Calendario: ocultar tarjetas de tipo «Producción»
- Las tarjetas de tipo «Producción» (9 en la base, creadas el 12-12 por una carga masiva, no por Cron OS) ya no se muestran en el calendario: duplican las acciones de trabajo prepicadas. No se borró nada; para volver a verlas, quitar el filtro `producci[oó]n` en `visibleItems`.

## 12-16 · Rediseño del calendario publicado + tarjeta en cuadro central
- Rediseño visual publicado en index.html (pedido por Tristan). Se eliminó vista-previa.html.
- Al abrir una tarjeta ya no se abre al costado: aparece como cuadro centrado tipo Notion (ancho ~760 px, fondo oscurecido; al tocar fuera se cierra). Solo CSS en escritorio; en celular sigue como antes.
- Volver atrás: `agente/respaldo/app-antes-rediseno-calendario.html`.

## 12-16 · Calendario: tarjetas más delgadas y tres vistas
- Tarjetas con menos alto (menos ruido visual).
- El botón «Días de trabajo» pasó a un selector de 3 vistas: «Días de trabajo» (todo, como estaba), «Solo días de trabajo» (solo las acciones prepicadas) y «Solo publicaciones» (solo el contenido final: reels, stories…).

## 12-16 · Calendario: dos vistas; acciones de tarjetas lejanas en Misiones de hoy
- Selector de vista con 2 botones: «Solo días de trabajo» y «Solo publicaciones» (por defecto, publicaciones).
- Causa de que una acción de hoy no saliera en Misiones de hoy: Inicio solo leía tarjetas hasta 20 días adelante, y los reels de enero/febrero quedaban fuera aunque su acción cayera hoy. Rango ampliado a 200 días. (No se tocó nada más del comportamiento.)

## 12-17 · Misión nocturna: recuento del día completo
- Al cerrar todas las misiones, junto al «¡Día completo!» aparece un pequeño recuento con números que ruedan: misiones cumplidas y minutos de foco del día (si hubo). Sin castigo ni ruido; respeta «reducir movimiento».
- Probado en copia simulada con datos inventados (escritorio y 390 px), consola sin errores nuevos. No probé con minutos de foco reales.

## 12-17 · Nuevo centro de Notas con carpetas
- Nueva vista «Notas» en la barra lateral (componente `NotasHub`): árbol de carpetas con subcarpetas, arrastrar notas a carpetas (mover; con Alt = dejarla también donde estaba), carpetas arrastrables entre sí, renombrar, color, borrar carpeta sin borrar notas.
- Una misma nota puede estar en varias carpetas y vincularse con otras notas («Relacionadas», con vínculo visible desde ambos lados). Búsqueda, fijadas, tarjetas con carpetas, editor completo (el mismo de la Libreta).
- Botón «Traer mis notas de las libretas»: copia (no mueve ni borra) las entradas de las libretas de cuenta y proyecto a carpetas por cuenta/proyecto.
- Datos en `nbk` ({folders,notes}); se guarda en localStorage `chr4_nbk` y se sincroniza en el mismo blob (`nbk`). Móvil: carpetas en cajón, editor a pantalla completa.
- Probado en copia simulada con datos inventados (escritorio y 390 px), consola sin errores nuevos.

## 12-17 · Notas: unificado con las notas de cada cuenta y más simple
- Las notas que ya existen en cada cuenta y proyecto (Libreta) aparecen solas en el centro de Notas, en «Cuentas» (una carpeta por cuenta y subcarpeta por proyecto). Son las MISMAS notas (no copias): editarlas o borrarlas desde Notas cambia la Libreta, y una nota nueva creada dentro de una cuenta queda en la Libreta de esa cuenta. Se quitó el botón de importar.
- «Mis carpetas»: carpetas propias; cualquier nota (también las de cuenta) puede enlazarse a varias carpetas propias y a otras notas. La organización de notas de cuenta se guarda aparte en `nbk.meta`.
- Interfaz simplificada: sin título «Notas» duplicado, un solo botón «Nueva nota», sin panel vacío con botón repetido, sin textos de ayuda sobrantes.

## 12-17 · Notas: una sola vista que se navega por capas
- Se eliminaron los 3 paneles. «Notas» es ahora una sola pantalla: raíz con «Mis carpetas», «Cuentas» (tarjetas) y «Recientes»; al tocar una carpeta o cuenta se entra (animación de deslizamiento) y se ve su contenido; al tocar una nota se abre a pantalla completa. Navegación con flecha atrás y ruta clicable (también se pueden soltar notas sobre la ruta).
- Armar paquetes: carpetas y subcarpetas propias, botón «＋ Agregar notas» (selector con casillas para meter notas existentes), arrastrar notas sobre tarjetas de carpeta (Alt = dejar también donde estaba), carpetas chips dentro de cada nota, notas relacionadas.
- Las notas de cuentas y proyectos siguen siendo las mismas de la Libreta (sin copias).

## 12-17 · Notas: carpetas dentro de cada cuenta
- Dentro de una cuenta (y de sus proyectos) ahora se pueden crear carpetas propias («paquetes de información»): botón «＋ Nueva carpeta» arriba y tarjeta «＋ Nueva carpeta» en la vista. Se pueden renombrar, colorear, eliminar y llenar con notas nuevas, notas existentes («＋ Agregar notas») o arrastrando.
- Las carpetas propias cuelgan de la cuenta (`parent:'acc:<id>'`); si la cuenta se archiva o borra, la carpeta pasa a la raíz en vez de perderse.

## 12-18 · Misión nocturna: caza de bugs del cronómetro + recuento con pomodoros
- Bugs encontrados y reparados (cronómetro/Pomodoro):
  1. Pausar durante un descanso (o un foco) NO detenía el reloj de la fase: al reanudar, el descanso/foco terminaba antes de tiempo (una pausa de 10 min dentro de un descanso de 5 lo cerraba al reanudar). Ahora reanudar corre la fase el tiempo pausado (`handlePause`).
  2. El tiempo pausado dentro de un descanso se restaba DOS veces del tiempo de trabajo (el trabajo bajaba, p. ej. 25:00 → 14:56). Ahora las pausas dentro del descanso no se descuentan dos veces (`breakPauseBase`).
- Reproducido con Playwright (reloj simulado, 25/5) y verificado: foco→descanso→foco→descanso→foco sin pausas sigue funcionando (el caso del botón play que Tristan reportó NO se pudo reproducir sin pausas; si vuelve a ocurrir, anotar los pasos exactos), y con pausas el trabajo se mantiene 25:00 y el segundo foco termina a los 50:00.
- Gamificación: el recuento de «¡Día completo!» suma también los pomodoros del día (número que rueda).

## 12-19 · Misión nocturna: revisión del cronómetro en celular + XP en el recuento del día
- Caza de bugs: recorrí foco→descanso→foco→descanso→foco en 390 px (reloj simulado, 25/5) y en escritorio. El ciclo completo avanza bien (25:00, 50:00, 51:02 al iniciar el tercero). Solo vi que, en la copia con reloj simulado, a veces el texto del botón tarda en refrescarse hasta el siguiente tick; el estado interno sí cambia (lo confirma el tiempo corrido). Lo atribuyo al reloj falso de Playwright, no a un bug real; no se tocó código. NO probado: pestaña cerrada y reabierta, celular físico.
- Gamificación: el recuento de «¡Día completo!» suma ahora la XP ganada ese día (número que rueda).

## 12-19 · Orden visual (pedido de Tristán tras la maqueta)
- Inicio: nueva tarjeta de estado (`HomeOrden`) bajo el nivel: anillo con % bajo control, frase («Todo en orden» / «1 cosa atrasada: resuélvela primero»), conteo al día / por vencer (48 h) / atrasadas, línea «Mañana: …» y botón «Resolver →» que abre el proyecto de la cosa atrasada más antigua. Cuenta subtareas (o fases sin subtareas) con fecha de proyectos activos no terminados. Con todo en orden el anillo y el borde se ponen dorados.
- Proyectos de una cuenta: selector «Ahora / Todo» (se recuerda en `chr4_ahora`). «Ahora» muestra lo atrasado, lo de los próximos 3 días, lo en curso, lo creado hace menos de 3 días y lo activo; el resto queda plegado con aviso «N proyectos más sin urgencia, ninguno atrasado · ver todo».
- Probado en copia simulada con datos inventados (escritorio; móvil solo por CSS responsivo, sin captura útil), consola sin errores nuevos. Falta probar con datos reales.

## 12-19 · Orden visual revertido
- A Tristán no le gustó la tarjeta de estado ni la vista Ahora/Todo, y además contaba como «atrasadas» cosas ya marcadas en Misiones de hoy (la marca vive en `actLog`/`subHandled`, no en `done`). Se revirtió todo (commit de reversa). Si se retoma: usar `subHandled` para no contar lo ya atendido y repensar el diseño con él.

## 12-19 · Cierre del día con «lo que sigue»
- Tras revertir la tarjeta de orden (contaba como atrasado lo marcado en Misiones de hoy), se pasó a lo que Tristán describió: al terminar los pendientes no sabe si va al día ni qué viene. En «Cerrar el día» (DaySummary) hay un bloque nuevo: «✓ Hoy no te queda nada pendiente» (o «Te quedan N cosas para hoy») y «Lo que sigue»: las 3 próximas cosas con fecha futura (proyecto y «mañana»/fecha). No usa el cálculo de atrasados.
- Probado en copia simulada (datos inventados), consola sin errores nuevos.

## 12-19 · Franja de calma en Inicio
- Tras la maqueta aprobada («primera opción, con iconos o minimalista»): `HomeCalma`, una línea delgada arriba de Inicio con tres datos: misiones de hoy (N de M, con barritas que se llenan; al terminar o cerrar el día dice «Hoy cerrado» y se pone dorada), la próxima cosa con fecha («Mañana: …») y la racha. Sin rojos ni conteo de atrasados. En móvil se apila.
- Probado en copia simulada (datos inventados), consola sin errores nuevos.

## 12-19 · Inicio: Metas, Proyectos activos y Misiones de hoy en un mismo recuadro
- Se quitó la franja de calma (sumaba información de más). Ahora las tres cosas viven bajo pestañas en un mismo recuadro: «Metas · Proyectos activos · Misiones de hoy N/M». La pestaña elegida se recuerda (`chr4_hptab`, por defecto Misiones de hoy). El bloque «Misiones de hoy» sigue siendo el mismo componente, ahora pegado a la barra de pestañas.
- Probado en copia simulada (escritorio), consola sin errores nuevos. Móvil no verificado visualmente.

## 12-20 · Se ve durante el día lo que ya llevas
- En «Misiones de hoy» la línea de recuento ya no espera al final del día: apenas hay una hecha aparece «N hechas hoy · min de foco · pomodoros · +XP» (números que ruedan) a la izquierda del encabezado; al completar todo sigue diciendo «¡Día completo!». Primer paso del cierre del día; el «mañana, elige hasta 3» queda para después.
- Probado en copia simulada (datos inventados), consola sin errores nuevos.

## 12-20 · Misión nocturna: caza de bugs (recarga en pleno foco) + propuesta
- Bugs: ninguno nuevo. Probé recargar la página con el foco corriendo (10 min simulados): el temporizador no se reanuda (queda en reposo, por diseño) pero el tiempo trabajado se guarda como sesión (≈9 de 10 min: el respaldo local es cada minuto, se puede perder hasta ~1 min). No se tocó código. NO probado: pestaña oculta por horas, celular físico, el recuadro con pestañas de Inicio en móvil (la captura salió con el menú lateral abierto).
- Gamificación: sin cambios nuevos a propósito; Tristán pidió minimalismo y menos información en el panel. Propuesta pendiente de su visto bueno: en «Cerrar el día», «Hoy lograste…» y «Mañana, elige hasta 3».

## 12-20 · Metas, paso 1: historial de avance
- Hallazgos (código): las metas de número solo se mueven si se edita `cur` a mano; las de hábitos cuentan solo entre `from`/`to` (por defecto 2027-01-01…2027-12-31, así que hoy dan 0); no existía historial de avance.
- Nuevo: `juego.mhist` = `{día:{'Área:idMeta':%, 'h:idMeta':%}}`, una foto por día (el último valor del día), calculada en `HomePanel` y guardada solo cuando cambia; máx. 400 días. Sin cambios visibles. Se sincroniza dentro del mismo blob `juego`. Verificado en copia simulada: se crea, es estable (sin bucles de guardado) y sobrevive a la recarga; consola sin errores nuevos.
- Siguiente (paso 2): tendencia y «esta semana +X%» por meta (maqueta primero, con las reglas de la skill dataviz). Paso 3: hábitos desde antes de 2027 y que las tareas conectadas muevan la meta.

## 12-20 · Metas, paso 2: «Lo que hago por esta meta»
- Diagnóstico (leyendo solo las metas, con permiso): las metas de acción estaban como número manual sin conexión; las de resultado dependen de factores externos. Idea: separar resultado (lo actualizas) de acciones (lo que haces, conectado).
- Nuevo `metAcc`: avance de las fases/tareas de los proyectos (o cuentas) conectados a la meta + hábitos de la semana. En cada tarjeta de meta manual: barra de resultado atenuada y barra dorada «Lo que hago NN%» (+ «+N esta semana» si hay hábitos); sin conexiones aparece «＋ Conectar lo que hago». En el detalle de la meta, chip «Lo que hago». La foto diaria `mhist` guarda también `a:<meta>` para tendencias.
- Probado en copia simulada (datos inventados), consola sin errores nuevos. Pendiente: tendencia/«esta semana +X%» cuando haya historial, y pasada visual más amplia con dataviz.

## 12-20 · Metas: más compactas y «Lo que hago» con nombre
- Cada meta ocupa ahora una fila: nombre a la izquierda, valor a la derecha, barra fina debajo (se quitaron las marcas trimestrales de la tarjeta y se redujeron espacios). La línea dorada muestra QUÉ haces: nombre del proyecto/hábito conectado, «+N» si hay más, y su avance (p. ej. «1/3»); el detalle completo sale al pasar el cursor y el chip del detalle de la meta también lleva el nombre.
- `metAcc` devuelve `items` (proyectos con hechas/total y hábitos con registros de la semana). Probado en copia simulada, consola sin errores nuevos.

## 12-20 · Inicio v2 (parte 1, maqueta aprobada)
- El hexágono de nivel pasó a un anillo dorado con el número grande y el progreso de XP (el anillo se llena con la XP del nivel), tarjetas del Inicio con esquinas más suaves y degradado sutil, barra de XP más fina con brillo, título de rango más discreto. Solo estilos y un SVG en `HomeHud`; la lógica no cambió.
- Pendiente de la maqueta: comparaciones «vs ayer» en las tarjetas de cifras y mini-tendencias con más historial, bloques de horario más sobrios. Probado en copia simulada (escritorio), consola sin errores nuevos; móvil no verificado visualmente.

## 12-20 · Tema «Medianoche» (negro tinta + dorado)
- Nuevo tema `medianoche` (base sobrio): fondos casi negros, bordes finos, esquinas más amplias y el dorado como único acento. Se activa una sola vez por migración (`chr4_theme_medianoche_v1`); se puede cambiar en Ajustes → tema. Probado en copia simulada, consola sin errores nuevos.

## 2026-12-20 · Panel dentro de cada meta
- Metas manuales con número: sección «El camino» (curva plan vs real), estadísticas (mejor, más difícil, mediciones, promedio 30 d), «Registrar avance» con historial por fecha (`m.log`), 4 hitos editables (`m.hit`) y «Lo que hago» plegable. Tono neutro: un mal mes no es castigo.
- Selector de enfoque por meta (todo el año / 1er semestre / 2º semestre) que ajusta from/to; los hitos se reparten en ese rango.
- Una sola vez se agregan las metas «Hombros · contorno (cm)» y «Abdomen · cintura (cm)» (sin números) y los hábitos «Revisar mis metas» (domingo) y «Pesarme y anotarlo» (diario, ligado a la meta de grasa). Marcas en `juego.seed1/seed1h`.
- Corrección: los hábitos de pesarse/revisar no se crean si ya existe uno parecido (peso, medidas, monitorear, medir, revisar avance/metas).
- Camino: hitos como banderines (dorado al cumplirse), marcador «Hoy + valor», eje parte desde hoy/primera medición; historial como tabla Fecha/Medida/Cambio.
- Camino: el eje parte el día de la primera medición registrada (sin tocar la fecha de inicio de la meta); el plan se recorta a ese rango.
- Corrección de cálculo: en metas «desde mi 1ª medición» (contorno/cintura, o elegido en el panel) el punto de partida es la primera medición y los hitos se reparten entre ese valor y la meta (antes partían de 0). Banderines con fecha chica y tooltip (fecha y valor esperado).
- Panel de meta: al tocar el nombre de un hábito conectado se abre el formulario completo (nombre, color, icono, repetición, horario) con Guardar/Eliminar, igual que en una cuenta.
- Inicio: se quitó el texto «Conectar lo que hago» de las metas sin conexión (se conecta desde dentro de la meta).
- Barra lateral: iconos de cuentas en un solo tono (gris; dorado/acento en la activa), trazo más fino, coherente con el tema. La elección de icono por cuenta sigue siendo del usuario.
- Inicio: metas en formato compacto (opción B): una línea por meta (nombre, valor/meta, mini barra, %), punto dorado si hay algo conectado; detalle en tooltip. Iconos de cuentas actualizados en datos del usuario con su permiso (Tristan Wolf→lobo, Gimnasio→mancuerna, Profesional→maletín).
- Metas compactas v2: nombre + valor + % en una línea y la barra debajo (más clara en columnas angostas).
- Metas compactas v3: el nombre completo arriba (hasta 2 líneas); abajo barra + valor + %.
- Metas primero: cada meta muestra una insignia «N hoy» si tiene hábitos que tocan hoy sin marcar o tareas de fase con fecha de hoy sin cerrar (detalle al pasar el mouse); dentro de la meta, un aviso «Hoy te toca · …». Solo cuenta lo de hoy (no atrasados) para no repetir el error de las misiones.
- Metas: texto más chico; se quitó el plegable «Lo que hago» (proyectos y hábitos siempre visibles), el aviso «Hoy te toca» y la insignia «N hoy» (para eso están las Misiones de hoy).

## 2026-12-21 · Corrida nocturna
- Bugs encontrados y reparados: (1) cronómetro: el contador de foco retrocedía 1 s a ratos durante el descanso/pausa (se restaban tres números ya redondeados); ahora se calcula en milisegundos y se redondea una vez. (2) Inicio en móvil (≤390 px): el botón «Cerrar el día» quedaba cortado fuera de la tarjeta de nivel; ahora la fila de botones baja de línea.
- Recorrido foco → descanso → foco (con pausar/reanudar dentro de cada fase, 2 ciclos) en copia simulada: transiciones y botón ▶ de la barra lateral funcionan; no se reprodujo el caso «play del descanso no arranca».
- Mejora: al terminar un foco, el cronómetro lateral brilla en dorado (pulso suave, respeta reducir movimiento) y dice «¡Foco completo! Toca ▶ para descansar»; al terminar el descanso, «Descanso listo · toca ▶ para seguir».
- Panel de metas y Inicio compacto revisados en móvil (390 px): sin desbordes. Consola sin errores nuevos.

## 2026-12-21 · Proyectos: ordenar y copiar/pegar tareas (Línea de tiempo)
- Cada tarea tiene un asa ⠿ a la izquierda del check (aparece al pasar el mouse; siempre visible en táctil). Se arrastra arriba/abajo y una línea dorada marca dónde caerá; si hay varias seleccionadas, se mueven juntas. Se guarda en el orden de la fase.
- Ctrl/Cmd+C copia las tareas seleccionadas (también botón «Copiar»); aparece «N tareas copiadas». Ctrl/Cmd+V las pega como tareas nuevas (sin fecha, sin hacer): tras la última seleccionada, o al final de la fase que hayas tocado/abierta. También botón «Pegar» y clic derecho en una fase → «Pegar N tareas aquí». El portapapeles sobrevive al cambiar de proyecto y los nombres quedan también en el portapapeles del sistema.
- Probado en copia simulada: reordenar, copiar/pegar en la misma fase y a otra fase; guarda; consola limpia. Pendiente: lo mismo en la vista «detallada» (lista + calendario); arrastre entre fases (solo se ve una fase abierta a la vez; para pasar tareas a otra fase usa copiar/pegar).
- Arrastre de tareas más fluido: la fila se «levanta» (sombra, borde dorado, sigue al cursor), las demás se desplazan con animación para abrir el hueco y asientan al soltar; autodesplazamiento cerca de los bordes y cursor «agarrando». Con varias seleccionadas se mantiene la línea dorada de inserción.
- Panel de la cuenta («Proyectos»): los proyectos **sin fecha** se pueden ordenar arrastrando el asa ⠿ (misma animación: fila levantada, huecos que se abren). El orden se guarda en `ord` de cada proyecto; los que tienen fecha siguen ordenados por fecha. Al soltar no se abre el proyecto. Probado en copia simulada.

## 2026-12-21 · Proyecto: vista «Por campaña»
- Nueva pestaña (icono de 4 cuadros, junto a «Línea de tiempo») que cruza por nombre las tareas repetidas en varias fases: una fila por campaña, una columna por fase. Muestra avance (n de N fases), fecha de fin estimada (la mayor fecha de sus tareas), «Siguiente acción» con botón ✓ para marcarla, y la matriz de checks con anillo dorado en la siguiente de cada campaña; cada columna indica cuántas campañas llevan hecha esa fase (trabajo en lote). Marcar aquí es lo mismo que en la línea de tiempo (mismos datos). Sin datos nuevos. Probado en copia simulada.
- Vista «Por campaña» rehecha como **«Por lote»** (a pedido): filas = acciones repetidas (mismo nombre en varias fases), columnas = campañas (fases). Por acción: avance «n de N campañas», «Siguiente campaña» con ✓, checks con anillo dorado en la siguiente, y columna «Plazo» con mini línea de tiempo (rango de fechas, límite = fecha mayor, marcador de hoy; rojo si venció sin terminar). Cada columna muestra cuántas acciones lleva hechas esa campaña. Misma data que la línea de tiempo.
- Línea de tiempo: **Ctrl+V pega una lista de texto como tareas** (una línea = una tarea; se quitan viñetas, numeración y casillas «[ ]»; líneas vacías ignoradas; máx. 200). Va a la fase abierta/tocada o tras la última tarea seleccionada. Sin texto en el portapapeles, pega las tareas copiadas dentro de la app. Clic derecho en una fase → «Pegar lista aquí». Probado en copia simulada.
- «Por lote» rehecha con el mismo aspecto de la línea de tiempo (calendario de días): un grupo por acción repetida, con la tarea de cada campaña dentro. Se agenda: clic en un día del grupo = esa acción en todas las campañas pendientes; arrastrar la barra del grupo las mueve juntas; ☰ reparte una campaña por día hábil; al abrir el grupo, cada campaña se fecha/arrastra/alarga por separado y se marca con el check. Las ya hechas no se mueven. Mismos datos que la línea de tiempo. Probado en copia simulada.
- Línea de tiempo: una fase sin fecha de entrega propia ahora se dibuja desde su primera tarea con fecha hasta la última (solo visual, no se guarda; si la fase tiene fecha propia, manda esa). En el panel de la cuenta, un proyecto con fechas solo en sus tareas ya cuenta como con fechas (barra desde la primera a la última). Probado en copia simulada.
- Color por fase/campaña (`st.color`, opcional): paleta de 8 tonos apagados del mismo brillo (ámbar, salvia, azul acero, violeta ceniza, rosa arcilla, terracota, turquesa, piedra). Se asigna con el punto junto al nombre de la fase o con clic derecho en la fase → «Color». Tiñe la barra de la fase y las barras de sus tareas (en «Línea de tiempo» y en «Por lote», donde el punto está junto a cada campaña). Las atrasadas siguen en rojo. Probado en copia simulada.
- Colores: se quitó el punto junto al check (confundía). Ahora solo con clic derecho en la fase/campaña («Línea de tiempo» y «Por lote») sale un menú con 8 colores grandes en cuadrícula + «Quitar color». La fase muestra una franja de su color a la izquierda y barras teñidas.
- «Por lote»: botón **☰ Reacomodar tareas** (en esa vista se oculta «Reacomodar fases»). Panel con Desde / Hasta (por defecto hoy → cierre del proyecto o +30 días), máx. tareas por día, orden (por lote: una acción en todas las campañas; por campaña: una tras otra), «respetar las que ya tienen fecha» (activado) y «solo días de semana». Calcula el ritmo (reparte parejo: ceil(tareas/días), tope = máx.), muestra vista previa (n tareas, ~por día, fecha de término, aviso si pasa del límite, primeras 6) y aplica; lo hecho no se mueve; botón «Deshacer reacomodo». Probado en copia simulada (24 tareas, 6 campañas: 1 por día hábil hasta el 21 ene; deshacer restaura).

## 2026-12-22 · Corrida nocturna
- Bugs encontrados y reparados: (1) «Deshacer reacomodo» (Por lote) seguía visible tras cualquier cambio posterior y habría revertido trabajo nuevo; ahora solo aparece mientras las fechas sean las recién aplicadas (misma regla que «Deshacer» de fechas del proyecto). (2) Al reacomodar en móvil no hubo desbordes (390 px); consola limpia.
- Revisado en copia simulada: Por lote, panel de reacomodo, línea de tiempo en 390 px. Cronómetro sin cambios desde la corrida anterior.
- Mejora (videojuego sobrio): al completar una acción en TODAS las campañas (grupo en «Por lote» llega a N/N) la fila se ilumina en dorado y aparece «¡Lote completo!» unos segundos (respeta reducir movimiento).

## 2026-12-22 · Panel de métricas reducido y vincular a mano a metas
- Inicio: el panel de métricas (foco, cumplidas, XP con gráficos y 6 habilidades) pasa a una sola línea «Foco · Cumplidas · XP (+ racha)» con botón «Más ▾» que despliega el detalle completo (se recuerda en `chr4_rs_open`; en móvil solo cifras).
- Dentro de una meta: botón visible «↳ Vincular existente» bajo Proyectos y bajo Hábitos (además de «+ Proyecto»/«+ Hábito»), con buscador y agrupado por cuenta. Ahora también se pueden vincular proyectos que aún no tienen fases (antes quedaban fuera). Probado en copia simulada.

## 2026-12-22 · Skin sobrio y logros que apuntan a su meta
- Nuevo tema «Grafito monocromo» (Ajustes → tema): negro tinta, grises y un único dorado; atenúa (saturación .32) los colores de cuentas, hábitos y fases para que nada compita. Las celebraciones (toast, orbes, barra XP) conservan el color.
- Cada logro que corresponde a una meta ahora lo muestra: el aviso añade «↗ nombre de la meta · %» y, si la meta está a la vista (pestaña Metas), las partículas de XP vuelan hacia ella en vez de a la barra de nivel. Aplica a tareas de proyectos, hábitos, proyectos completados, pomodoros y recordatorios (directo o heredado de la cuenta).
- Animaciones más potentes según avanzas el día: con 2, 4 y 8 cumplidas el aviso gana brillo, más chispas, número XP mayor y más partículas (reducción de movimiento respetada por las reglas existentes).
- Probado en copia simulada: aviso «+14 XP · ↗ Lanzar 3 singles · 33%» con clase de potencia; consola limpia.

## 2026-12-22 · Grafito más moderno
- Grafito monocromo: tarjetas de cristal con degradado sutil, borde fino y reflejo superior, esquinas más amplias, resplandor dorado ambiental de fondo, barras de progreso con degradado dorado y brillo, ítem activo del menú con acento dorado, botón primario con relieve, modales con desenfoque. Saturación de colores sube a .5 (menos apagado). Solo afecta a ese tema.

## 2026-12-22 · Métricas compactas fijas y «Misiones de hoy» en una sola tarjeta
- Panel de métricas: sin botón de expandir; siempre una línea compacta (Foco · Cumplidas · XP + racha, y las 4 habilidades principales con su nivel; en móvil se ocultan las habilidades).
- Bug: en «Misiones de hoy» la pestaña y la lista se veían como dos rectángulos. Causa: la regla general `div.hp .hm-card` (más específica) pisaba las reglas que fusionan ambas tarjetas (`.hm-tabonly` / `.hp-joined`). Ahora se fusionan con mayor prioridad, en todos los temas. Verificado en Aurora y Grafito.

## 2026-12-22 · Seguro contra pérdida de progreso del cronómetro
- Mientras corre el cronómetro, el tiempo trabajado se guarda cada minuto como una sesión «viva» (misma id que la definitiva) en las sesiones: cuenta en tiempo acumulado y en XP aunque se corte la luz, se cierre la pestaña o se apague el equipo. Un ciclo de pomodoro completo se registra al instante (cuenta al menos 5 XP). Al detener, la sesión viva se reemplaza por la definitiva (sin duplicar; el total de hoy no suma dos veces: `liveNet`).
- Respaldo en el equipo cada 15 s (antes 60 s); respaldo en la nube cada 3 min como antes. Al reabrir se recupera el último estado, se avisa «Sesión recuperada» y la sesión viva queda definitiva; al traerla de otro equipo deja de ser «viva» (`unLive`).
- La experiencia por sesión viva se actualiza en silencio y se celebra una sola vez al terminar. Probado en copia simulada: 25 min → sesión 1500 s con 1 pomodoro y +5 XP; recarga sin detener → recuperada sin duplicados; detener normalmente → una sola sesión y total hoy correcto.

## 2026-12-22 · Reprogramar en cadena
- Clic derecho en una tarea → «Reprogramar para mañana (y lo que sigue)», en «Misiones de hoy» y en la Línea de tiempo del proyecto. Mueve esa tarea a mañana y corre el mismo desfase a todo lo pendiente de ese proyecto que venía desde su fecha en adelante (tareas y fechas de fases); lo ya hecho y lo anterior no se toca; la fecha de entrega del proyecto no se cambia. Aviso: «N tareas movidas · hasta el …». Función `cascadeSteps`. Probado: Grabar/Editar/Publicar (hoy, +1, +2) → +1, +2, +3 y tarea hecha intacta.
- Reprogramar en cadena: nueva opción «Reprogramar sin fines de semana (y lo que sigue)». El destino pasa al siguiente día hábil y lo que sigue se corre en días hábiles (sábados y domingos se saltan). Probado con casos jueves→viernes y viernes→lunes (la lógica pura) y el menú en la app.

## 2026-12-22 · Maqueta «Lote enfocado» (propuesta, sin tocar la app)
- `agente/maquetas/lote-enfocado.html` (datos inventados): una acción a la vez con check por campaña y «¡Lote completo!», resto de acciones en una línea con puntos de avance, solo los próximos 3 días a la vista y «Ver todo el mes» plegado. Pendiente de aprobación para implementarla en «Por lote».

## 2026-12-22 · «Por lote» enfocado (implementa la maqueta aprobada)
- «Por lote» se abre ahora en modo **Enfocado** (interruptor «Enfocado / Ver todo», se recuerda en `chr4_lote_mode`): una acción a la vez («Hoy toca» si tiene tareas para hoy o atrasadas), con una fila por campaña (check, color de la campaña, fecha editable), barra de avance y «¡Lote completo!» al terminar; las demás acciones quedan en una línea con puntos y n/N; «Próximos 3 días» en chips; «Ver todo el mes» cambia a la vista completa (la anterior, intacta). «Reacomodar tareas» y deshacer están en ambas vistas. La acción mostrada se queda fija mientras la marcas (no salta sola al completarla).
- Probado en copia simulada (escritorio y 390 px, sin desbordes, consola limpia).
- «Por lote» enfocado: botón «✓ Marcar todas las campañas como hechas» (celebra «¡Lote completo!») con «↺ Deshacer». Probado: 5/6 → 6/6 → deshacer → 5/6.

## 2026-12-22 · Fechas del lote: planificar y ver si vas a tiempo («Por lote» enfocado)
- Resumen arriba: «Vas a tiempo» / «N acciones en riesgo» / «N sin fechas», con fin previsto y deadline (días que faltan).
- En cada acción: estado (A tiempo · termina X / N atrasadas / Pasa el deadline / Sin fechas) también en la lista; mini línea de tiempo por día con un punto por campaña (hecho dorado, atrasado rojo, color de campaña si pendiente; hoy resaltado, fines de semana atenuados).
- «Planificar este lote»: Desde → Hasta + «Repartir» reparte las campañas pendientes, parejo, en días hábiles. Probado: sin fechas → repartido (a tiempo, termina 30 dic) → fechas pasadas (6 atrasadas, 1 acción en riesgo).

## 2026-12-22 · Maqueta «Planificador de la semana» (propuesta, sin tocar la app)
- `agente/maquetas/planificador-semana.html` (datos inventados, inspirada en un planificador de línea de tiempo visto por Tristán): filas por cuenta, tareas como píldoras por día, línea de «ahora», cadenas unidas con líneas punteadas (grabar → editar → publicar), arrastrar mueve la tarea y las siguientes de su cadena (misma lógica de «Reprogramar en cadena») con aviso y «Deshacer», panel «Hoy en números» y «Carga por día» con días que aún tienen espacio. Pendiente de aprobación.

## 2026-12-22 · Línea de tiempo: «Mover con las siguientes»
- En la Línea de tiempo del proyecto, botón «Mover con las siguientes» (se recuerda) o Shift al arrastrar: al mover una tarea, todo lo pendiente del proyecto que venía desde su fecha (también en otras fases, y las fechas de esas fases) se corre los mismos días, sin límite de la fase. Lo hecho no se toca. Probado: Grabar/Editar/Publicar en fases distintas, +2 días las tres, tarea hecha intacta. Primer paso hacia el planificador (maqueta `planificador-semana.html`).

## 2026-12-22 · Tema «Brasa» (estilo de un planificador visto por Tristán)
- Nuevo tema «Brasa» (Ajustes → tema), activado una vez para Tristán (`chr4_theme_brasa_v1`; se puede volver a otro tema): negro cálido, acento naranja brasa, tarjetas de cristal oscuro con borde fino y reflejo, tarjeta principal con degradado de fuego, números y títulos grandes en tipografía condensada mayúscula (Barlow Condensed), barras con brillo naranja, botón primario con relieve. Se logra con variables del tema + `hue-rotate` global (los colores dorados fijos pasan a naranja); los degradados propios están precompensados. Solo se copió la estética (colores, tipografía, acabado), no su marca ni su contenido.
- Probado en copia simulada (Inicio). Sin verificar en móvil ni en todas las pantallas.

## 2026-12-22 · Íconos en la paleta y Misiones más limpio
- Brasa y Grafito: los íconos de cuentas, hábitos y proyectos usan un único tono neutro cálido (`--icon-tone`) con trazo más fino y fondo neutro, sin colores fuera de la paleta.
- «Misiones de hoy»: se quitó el contador «8/22» (pestaña y encabezado) y la línea «N hechas hoy · min de foco · pomodoros · XP»; queda la barra de avance y «¡Día completo!».
- Franja de métricas en móvil: vuelven las etiquetas (Foco / Cumplidas / XP) y todos los números con el mismo tamaño.

## 2026-12-22 · Pendiente para las 3 am
- Guardada en `agente/IDEAS.md` (sección «PRIORIDAD PARA LA CORRIDA DE LAS 3 AM») la pizarra libre de mapas mentales/organigrama por cuenta con nodos de agentes de Claude; la corrida nocturna debe implementarla en su versión mínima.

## 2026-12-22 · Biblioteca de 30 íconos para las cuentas
- Al tocar el ícono de una cuenta en el menú lateral se abre una cuadrícula con 30 íconos (`ICON_LIB`, componente `IconPop`); al elegir uno se guarda y sincroniza. Esc o tocar fuera cierra. Probado: 30 botones, cambia, cierra y persiste tras recargar. Sin verificar en móvil.

## 2026-12-22 · App instalable (PWA) y avisos del sistema
- Nuevos `manifest.webmanifest`, `sw.js` e `icons/` (reloj brasa). La app se puede instalar en el celular («Instalar app» / «Añadir a pantalla de inicio») y abre sin barra del navegador. El service worker baja siempre la versión nueva primero (red primero) y guarda copia para abrir sin conexión; revisa si hay versión nueva al volver a la app.
- Avisos del sistema (`window.__sysNotify`) para recordatorios y hábitos cuando la app está abierta pero en segundo plano; permiso pedido una sola vez al primer toque. `sw.js` ya sabe mostrar avisos push.
- PENDIENTE: avisos con la app totalmente cerrada requieren un servidor de avisos (Web Push: claves VAPID + función en Supabase + guardar la suscripción). No se tocó la base real; necesita autorización de Tristán.
- APK real: requiere Android SDK (dl.google.com, bloqueado en este entorno). Pendiente de que se permita el host; sería un envoltorio (TWA) de esta misma PWA.

## 2026-12-22 · APK de Cron OS (Android)
- Se autorizó `dl.google.com` en el entorno y se instaló el Android SDK mínimo (plataforma 34 + build-tools). Nueva carpeta `android/` (fuente) y script `android/construir.sh` (compila sin Gradle: aapt2 + javac + d8 + apksigner). El APK (`cron-os.apk`, 17 KB, mínimo Android 7) es un envoltorio que siempre carga la web publicada, así que se actualiza solo en tiempo real. Reemplaza la API de notificaciones web por avisos nativos de Android (canal «Avisos de Cron OS»; pide permiso en Android 13+).
- Nota técnica: d8 8.2.2 falla con clases anidadas/anónimas compiladas con JDK 21; por eso `Bridge` y `Cliente` son clases de primer nivel.
- Firmado con llave local (no se sube al repo; si se pierde, para actualizar el APK hay que desinstalar e instalar de nuevo). Probado: firma válida y manifiesto correcto; NO se pudo ejecutar en un teléfono/emulador aquí.
- Límite: con la app totalmente cerrada no llegan avisos hasta que exista el servidor de avisos (Web Push/FCM).

## 2026-12-22 · Panel de hábitos tipo calendario (Inicio → pestaña «Hábitos»)
- Nueva pestaña «Hábitos» junto a Metas / Proyectos / Misiones: tira de la semana (con punto de aviso rojo si ese día hay choques) y línea de horas del día elegido con cada hábito como bloque según su hora y duración. Los que se cruzan salen rayados en naranja rojizo con aviso «N hábitos se cruzan» y botón «↧ Acomodar» (lo mueve al próximo hueco libre). Se arrastra el bloque (pasos de 15 min) para cambiar la hora; la hora es del hábito, vale para todos sus días. Check para marcar hecho. Funciona con `onPatchHabit`; no toca el esquema.
- Probado en simulada (escritorio): detecta choques, «Acomodar» los resuelve, arrastre cambia la hora. Sin verificar en móvil ni con arrastre táctil.

## 2026-12-22 · Hábitos pasa al menú de la izquierda
- Se quitó la pestaña «Hábitos» de Inicio; ahora es un ítem del menú lateral («Hábitos», vista `habitos`) con página propia a todo el ancho. Bloques que se cruzan se reparten en columnas solo dentro de su grupo (antes todo el día se estrechaba por un choque), línea de «ahora» en el día de hoy, scroll fino y etiquetas de hora sin fondo. Probado en simulada (escritorio).

## 2026-12-22 · Hábitos: bandeja por cuenta y arrastrar al calendario
- La página «Hábitos» (menú lateral) ahora tiene a la izquierda «Por colocar»: los hábitos de cada cuenta que aún no tienen hora fija, con «+» por cuenta para crear uno. Se arrastran (puntero, también táctil) al calendario; una guía punteada marca la hora (pasos de 15 min). Soltar = `fixed:true` + `time` + `durMin`, que es lo mismo que el «bloque fijo» ya existente, así que aparece solo en «Horario de hoy» de Inicio. «✕» en el bloque lo devuelve a la bandeja (`fixed:false`).
- El calendario muestra solo hábitos colocados (fixed con hora); los demás quedan en la bandeja. Probado en simulada (escritorio): soltar a las 15:00, aparece en Inicio, crear con «+», quitar. Sin verificar en móvil.

## 2026-12-22 · Maqueta «Dashboard fluido» (propuesta, sin tocar la app)
- `agente/maquetas/dashboard-fluido.html` (datos inventados): rediseño completo del Inicio como bento-grid con la paleta Brasa: riel lateral de íconos, saludo + búsqueda + reloj, tarjeta de nivel con anillo y degradado de fuego, tarjeta de foco con anillo de tiempo, 4 KPI con minigráficos, Misiones (marcar = +XP flotante y barras que suben), «Mi día» en línea de tiempo con ahora, Metas con anillos, actividad semanal/mensual, avance por cuenta y mapa de constancia de 12 semanas. Animaciones de entrada escalonadas, números que cuentan, hover con elevación; en móvil, una columna con barra inferior. Pendiente de aprobación de Tristán antes de implementarlo en la app real.

## 2026-12-22 · Maqueta «Dashboard Pro» (productividad), propuesta sin tocar la app
- `agente/maquetas/dashboard-pro.html` (datos inventados), evolución de `dashboard-fluido.html`: captura rápida con lenguaje natural (hora, duración, #cuenta, ! prioridad, vista previa en vivo); tarjeta «AHORA» con la mejor siguiente acción (Empezar foco / Hecho / Mañana); capacidad del día (horas libres vs trabajo pendiente, aviso de sobrecarga y de choques); misiones arrastrables (o botón reloj) a «Mi día» con guía de hora y detección de cruces; bandeja de ideas con triage; revisión semanal; paleta de comandos (Ctrl K); modo foco a pantalla completa; cierre del día con resumen y pasar pendientes a mañana; atajos de teclado (N, F, E, D, Espacio, ?); densidad compacto/cómodo. Probado con Playwright (captura, arrastre, paleta, foco, cierre, móvil 390 px sin desborde).

## 2026-12-22 · Primeras piezas del Dashboard Pro en la app real
- «Mi día»: el panel «Horario de hoy» ahora abre en vista **Lista** (línea de tiempo vertical con hora, nombre y detalle; lo pasado en gris, lo actual en acento con brillo) con botones Lista / Horas; «Horas» es la grilla de siempre para reservar bloques (se recuerda con `chr4_jg_hv`).
- «Metas»: cada meta con anillo de avance (conic-gradient con `--p`), nombre y valor al lado; se ocultó la barra fina.
- «Misiones de hoy»: se quitó el reloj de «hora» de cada cuenta. El pomodoro/cronómetro no se tocó.
- Pendiente (pedido de Tristán como «no prioritario»): tarjetas de Actividad, Cuentas y Constancia 12 semanas. Probado en simulada (escritorio).

## 2026-12-22 · Fix descarga de la APK + maqueta «Metas al centro»
- La descarga de `cron-os.apk` se quedaba pegada: el service worker interceptaba el archivo. Ahora `sw.js` (cache v2) deja pasar directo a la red `.apk/.zip/.pdf`, pedidos con Range y los que no son página/recurso. Se quitó `android/cron-os.apk.idsig` del repo.
- Nueva maqueta `agente/maquetas/dashboard-metas.html` (datos inventados): tablero con la meta «Norte» grande (gráfico real vs ritmo ideal vs proyección, ritmo semanal necesario, llegada estimada), misiones de hoy con a qué meta suman, metas por área con anillos, rumbo de la semana, hitos y «sin meta» para vincular; modo «Solo esta meta» y foco hacia la meta.

## 2026-12-22 · Widgets de pantalla de inicio (APK v1.1, versionCode 2)
- Dos widgets nativos: **«Tu día»** (4x2: anillo con % cumplido + hasta 3 tareas con círculo para marcarlas) y **«Anillo del día»** (2x2: anillo, misiones hechas y minutos de foco). Anillo dibujado con Canvas (degradado ámbar). Clases `Datos, Anillo, Pintor, WidgetDia, WidgetAnillo` (todas de primer nivel por el límite de d8).
- La web manda el resumen con `AndroidBridge.widget(json)` (efecto en `HomePanel`, solo del día de hoy) y aplica las marcas hechas en el widget con `AndroidBridge.pendientes()` (revisa cada 2,5 s, al volver a la app y solo cuando ya hay misiones cargadas, para no perder marcas).
- Instalar la APK nueva una vez; misma llave de firma, así se instala sobre la anterior. Lo de la web se actualiza solo; lo nativo (widgets) requiere reinstalar.
- Pendiente: widget de próxima actividad/racha, y avisos con la app cerrada (requiere función en Supabase, sin autorizar).

## 2026-12-22 · Maquetas: dashboard en teléfono y hábitos en paquetes
- `agente/maquetas/dashboard-movil.html`: la maqueta 1 con versión compacta para teléfono (héroe y foco en una fila, «Mi día» y Misiones primero, KPIs en 2x2 después de Metas).
- `agente/maquetas/habitos-paquetes.html`: propuesta de hábitos en paquetes (3–5 hábitos, ≤30 min) con hora y ancla, versión mínima por hábito, modo guiado, aviso de rescate y límites sugeridos. Sin cambios en la app todavía.

## 2026-12-22 · Inicio rediseñado (bento) + paquetes de hábitos completos
- **Inicio nuevo** (`HomePanel`, clase `hp bn`): grilla de 12 columnas — héroe (8) + resumen/foco (4); Misiones de hoy (7) + Mi día (5); Metas con anillos a todo el ancho (pestañas Metas / Proyectos activos; Misiones ya no es pestaña); Actividad (XP semana/mes), Cuentas hoy (avance por cuenta) y Constancia 12 semanas. En teléfono pasa a una columna con el orden: héroe, resumen, Mi día, Misiones, Metas, Actividad, Cuentas, Constancia. Componentes nuevos `HomeActividad/HomeCuentas/HomeConstancia` (datos reales del libro de XP y de las misiones del día).
- **Paquetes de hábitos** sobre los «lotes» que ya existían (sin migración: campos opcionales nuevos `rem`, `anc` en el lote y `minV` en el hábito):
  - Página Hábitos: los paquetes salen como un bloque en el calendario (anillo x/y, se arrastra, detecta choques), tarjeta de detalle con checklist, «versión mínima» por hábito, sumar hábitos sueltos, aviso si pasa de 5 hábitos o 30 min, botón «＋ Nuevo paquete» (abre el editor de lotes ya en modo nuevo).
  - **Modo guiado** `PackGuide`: un hábito a la vez con temporizador, Hecho / Versión mínima / Saltar y pantalla final celebratoria.
  - **Rescate** `PackRescue` (Inicio y Hábitos): si el paquete ya pasó y quedó a medias, avisa y ofrece hacer lo que falta en versión mínima.
  - «Avisarme cuando empiece»: suena y manda aviso del sistema una vez al día a la hora del paquete (con la app abierta o en segundo plano).
  - El editor de lote ahora tiene duración elegible y casilla de aviso.
- Probado en simulada (escritorio y 390 px, sin desbordes). Pendiente de ver con datos reales.

## 2026-12-22 · Inicio idéntico a la maqueta (segunda pasada)
- Se reactiva el tema **Brasa** una sola vez (`chr4_theme_fluido_v1`) para que toda la app tenga la paleta de la maqueta.
- Cabecera «HOLA, TRISTÁN» en tipografía condensada con reloj; héroe naranja + tarjeta **Foco** con anillo conectada al cronómetro real (`window.__tmr`: iniciar, pausar, seguir, terminar); 4 tarjetas de indicadores con sparklines (Foco hoy, Cumplidas, XP hoy, Racha con mejor racha y niveles de habilidad); Misiones con las cuentas abiertas por defecto, filas limpias (sin etiqueta repetida de cuenta); Mi día, Metas, Actividad, Cuentas y Constancia.
- Teléfono: barra de navegación inferior (Inicio, Analíticas, Hábitos, Calendario, Menú) y orden pensado para el pulgar.
- Se mantiene la barra lateral ancha porque ahí viven las cuentas (iconos, arrastrar, archivar); el rail de iconos de la maqueta no se adoptó para no perder ese acceso.

## 2026-12-23 · Hábitos en el teléfono
- Problema: en móvil la bandeja de hábitos y el calendario competían en una caja con scroll propio; arrastrar era imposible.
- Ahora (≤760 px): sin bandeja ni arrastre; el calendario usa toda la página y se desplaza al «ahora». Botón flotante «Colocar hábito» → hoja inferior (elige hábito → hora → duración → aviso de choque → colocar o sumar a un paquete). Tocar un bloque abre hoja para cambiar hora/duración, marcar hecho o quitarlo del calendario. Detalle de paquete también en hoja.
- Corregido choque de nombre de clase: `.pk` (panel antiguo) estiraba los paquetes; los bloques usan `.hpk`.
- Escritorio no cambia (sigue el arrastre).

## 2026-12-23 · Hábitos móvil: crear, editar y eliminar
- Nueva hoja «Mis hábitos» (botón en la cabecera y botón flotante): lista por cuenta con hora, duración y repetición; tocar uno abre el formulario completo (nombre, color, ícono, repetición, hora, recordatorio, **Eliminar** con confirmación); «+» por cuenta crea uno nuevo.
- La hoja de un bloque del calendario suma «Editar nombre, repetición, color…».
- `HabitDayPanel` recibe `onDeleteHabit`. Probado: renombrar, eliminar, crear.

## 2026-12-23 · Recordatorio rápido
- Botón de reloj con «+» en la barra superior (y atajo Alt+R): una sola línea de texto con lenguaje natural («llamar a Pedro mañana 15:00», «sacar la ropa en 20 min», «reunión viernes a las 10», «pagar cuenta hoy 8pm»). Vista previa de cuándo avisará; si no hay hora, por defecto en 1 h.
- Atajos: En 15 min, En 1 h, Esta tarde, Mañana 9:00; ajuste fino de fecha/hora y cuenta opcional. Usa el mismo almacén `reminders` que el panel de campana (mismas alertas).
- `parseQuickRem` + `QuickRem` en app.html.

## 2026-12-23 · Recordatorio rápido en móvil
- Botón central «+» elevado en la barra inferior (siempre visible); el icono pequeño de la barra superior se oculta en teléfono. Hoja con letra, botones y campos más grandes.

## 2026-12-23 · Arreglos de proporciones en móvil
- Analíticas: la rejilla de 3 columnas (320 px fijos) se salía de la pantalla; en ≤700 px ahora es una sola columna con indicadores 2×2 y tarjetas a todo el ancho.
- Calendario editorial: los botones «Solo días de trabajo / Solo publicaciones» salían sin estilo (su CSS estaba solo para escritorio); ahora tienen estilo también en móvil.
- Hábitos: botones flotantes subidos para no chocar con el «+» central.
- Probado a 360 y 412 px, sin desbordes horizontales.

## 2026-12-23 · Inicio compacto en el teléfono + APK 1.2
- Causa probable de «todo desproporcionado» en la APK: el WebView seguía el tamaño de letra del sistema (la letra salía ~15 % más grande que los iconos). APK 1.2 fija `setTextZoom(100)`; en la web, `text-size-adjust:100%`.
- Inicio en móvil más compacto: título en una línea, héroe más bajo (anillo reducido, XP en una línea), tarjeta de foco más baja y Misiones antes de «Mi día».

## 2026-12-23 · Actualización de la APK desde dentro de la app (APK 1.3)
- La APK es una carcasa: todo lo de la web se actualiza solo. Solo los cambios nativos (widgets, ajustes del WebView) necesitan APK nueva.
- Ahora la app consulta `version.json` (al abrir, al volver a primer plano y cada 4 h). Si `code` > versionCode instalado, muestra una barra «Hay una versión nueva» con botón Actualizar → `Bridge.actualizar` descarga `cron-os.apk` y lo entrega a `PackageInstaller` (`Descarga.java`, `Instalador.java`). Misma firma = se instala encima sin perder datos.
- Android exige una confirmación del usuario (un toque en «Instalar»); en Android 12+ puede ser silencioso cuando la app es quien instaló la versión anterior. Primera vez: activar «Permitir de esta fuente».
- Para publicar una versión nueva: subir `VC`/`VN` en `android/construir.sh` (también escribe `version.json`), construir y mover `cron-os.apk` a la raíz.

## 2026-12-23 · Barra inferior móvil: «+» alineado
- La barra queda con 5 botones iguales: Inicio, Hábitos, **Recordar** (centro exacto), Calendario, Menú. Sin botón elevado ni color resaltado. Analíticas sigue en el menú lateral (Menú).

## 2026-12-23 · Planificar mi día (toca y se acomoda)
- Botón «Planificar» en «Mi día» del Inicio (y Alt+P) → pantalla completa `PlanDia` (clases `pdx-*`; ojo: `pd-*` ya existían): línea de tiempo 06–23 h y lista «Por colocar» (tareas de hoy y atrasadas sin hora, hábitos sueltos).
- Tocar un elemento lo coloca en el primer hueco libre (desde ahora si es hoy) con animación y desplazamiento; barra de progreso «N de M colocadas · tiempo». «Armar mi día» coloca todo en cadena. Tocar un bloque → ±15 min, hora exacta, duración (±5/+15), quitar del horario.
- Guarda en los mismos datos (`subtask.time/dueDate`, nuevo `subtask.dur`; hábitos: `fixed/time/durMin`; recordatorios: `dueAt`). Paquetes se ven pero no se mueven aquí. Si ya pasó de las 21:00 abre en el día siguiente; si no cabe, avisa.
- Probado en móvil (390 px) y escritorio con reloj simulado.

## 2026-12-23 (corrida nocturna) · Pizarra libre + caza de bugs
**Bugs encontrados y reparados**
- Tarjeta de foco del Inicio (mía): en el descanso mostraba «FOCO» (comparaba con `'brk'` pero la fase se llama `'break'`) y los puntitos de pomodoro no marcaban bien el ciclo de 4. Reparado.
- Cronómetro: recorrí con Playwright (reloj simulado, 25/5) foco → descanso → foco, pausar/reanudar en el descanso y saltar de fase: las transiciones funcionan, el botón del descanso responde y el siguiente ciclo arranca. Sin bug reproducible en la lógica.
- No probado: cerrar la pestaña y volver a mitad de una sesión.

**Novedades**
- **Pizarra por cuenta** (pestaña nueva, ícono de organigrama): lienzo con arrastre y zoom (rueda, botones o pellizco), nodos Agente de Claude / Persona / Sistema / Proceso / Nota / Zona, conectores con flecha (botón «Conectar»; clic derecho o tocar el conector para quitarlo), doble toque en el vacío crea una nota, ficha editable (agente: estado, función, tareas recurrentes diaria/semanal/mensual, herramientas, a quién reporta, notas), duplicar, eliminar, Deshacer (Ctrl+Z, Supr, Ctrl+D) y vista «Lista» de agentes. Guarda en `project.pizarra = {nodes,edges,view}` (sin migraciones). Clases `pzr-*` (ojo: `pz-*` ya existían).
- Probado en escritorio y teléfono (390 px) con datos inventados; consola limpia.

## 2026-12-23 · Avisos en el teléfono con la app cerrada (APK 1.4)
- La web calcula los próximos avisos (48 h: recordatorios, hábitos con hora fija/aviso, paquetes con «avisarme», bloques de tiempo con recordatorio) y los entrega a la APK (`AndroidBridge.programar`). La APK los programa con AlarmManager (`Alarmas.java`, `AlarmaReceiver.java`), así suenan aunque la app esté cerrada; se reprograman al reiniciar el teléfono o actualizar la app (`ArranqueReceiver`). Evita duplicados con el aviso de la web.
- Nuevo: aviso al empezar un bloque de tiempo (antes solo sonaba dentro de la app).
- Probado con puente Android simulado (horas correctas Santiago). NO probado en un teléfono real.

## 2026-12-23 · Proyección de finanzas (dentro del panel de Finanzas)
- Tarjeta «Proyección de mis finanzas» en `FinanzasView` (componente `FinProyeccion`, clases `fpj-*`): ingresos/gastos/cuotas del próximo mes, gráfico de barras + línea de saldo, tabla mes a mes (3/6/12 meses) con deuda restante.
- Base: promedio de los últimos 3 meses por fuente de ingreso (descripción) y por categoría de gasto. Cada línea: Variable (promedio) / Fijo (monto y N meses, p. ej. un cliente asegurado) / Excluir. Ingresos o gastos propios a mano. Deudas: cuota estimada = saldo / cuotas restantes, editable.
- Supuestos guardados solo en el dispositivo (`chr4_finproj`); no escribe en MisFinanzas/Supabase. Probado con datos inventados (escritorio). Sin probar en teléfono real; la tasa de interés de las deudas no se usa.

## 2026-12-23 · App de escritorio para Windows (`escritorio/`)
- Electron: carga la plataforma publicada (sincroniza igual que el celular), bandeja del sistema (cerrar = minimizar a bandeja), cronómetro flotante siempre-encima (auto/siempre/nunca, arrastrable, pausar/reanudar), progreso y botón pausar en la barra de tareas, tooltip con el tiempo, iniciar con Windows, actualización automática (electron-updater + GitHub Releases).
- La web expone `window.__cronosDesk.snap()/toggle()` (app.html) para leer/controlar el cronómetro.
- El .exe se construye en GitHub Actions (windows-latest). Probado en Linux con Electron + Xvfb (ventana, widget, pausa). NO probado en Windows real (barra de tareas, instalador, autoactualización).

## 2026-12-23 · «Mi día»: mover la hora + tiempo libre · avisos de bloque abajo a la derecha
- Lista «Mi día» (Inicio): la hora de cada ítem se arrastra hacia arriba/abajo (pasos de 5 min) o se toca para escribirla / −15 / +15; la duración se conserva. Bloques → `onSet` del día; hábitos con hora → `onFixedSave(...,'day')` (solo hoy). Entre ítems aparece «⏳ N libres» (≥20 min) y al final lo que queda hasta las 22:00 (hoy desde ahora); resumen de tiempo libre si hay 2+ huecos.
- Se quitó el botón de la campana (Recordatorios) de la barra superior. El aviso antiguo de inicio de bloque se reemplazó por toasts suaves abajo a la derecha (`bt-*`): «Empieza ahora» y «Bloque terminado» con nombre, horas y duración, para bloques del día, paquetes y hábitos con hora fija; se cierran solos a los 8 s o al tocarlos; en teléfono quedan sobre la barra inferior. Los avisos de recordatorios siguen igual (toast de recordatorio); su panel solo se abre desde «Ver» en ese toast.
- Probado en escritorio con reloj simulado (arrastre, +15, toast de fin). No probado en teléfono real; el «empieza» se probó por lectura del mismo código.

## 2026-12-23 · Mi día: arrastrar misiones, pregunta «hoy / en adelante», huecos sutiles, Misiones comprimidas
- Las misiones (tareas y hábitos pendientes) de «Misiones de hoy» se arrastran a «Mi día»: se acomodan en el primer hueco libre (según dónde las sueltes, desde el ítem anterior o desde ahora), con 30 min o su duración, con animación de entrada y resplandor; línea guía al arrastrar; si no cabe, avisa. Se guardan como bloque del día con la tarea (`k`) → mismo modelo que el arrastre de cuentas. La duración se ajusta tocando la hora (−/+15).
- Hábito fijo movido (arrastrar o escribir hora): ventana «Solo hoy / De ahora en adelante / Cancelar».
- Huecos libres: ya sin pastilla ni reloj; texto tenue «1 h 15 min libres» dentro de la línea de tiempo; se quitó el resumen de total.
- «Misiones de hoy»: los grupos de cada cuenta arrancan comprimidos.
- Probado en escritorio (arrastre real, popup). Sin probar en teléfono (el arrastre HTML5 de las misiones no funciona con el dedo; en móvil se usa «Planificar»).

## 2026-12-23 · Maqueta «Encajar mi día» (pendiente de aprobación)
- `agente/maquetas/encajar-mi-dia.html` (datos inventados, interactiva): al arrastrar una pieza de «Por encajar» el panel Lista se transforma en Horas, aparece un «encaje» (zócalo punteado) con imán a los bordes de otros bloques, rueda/↑↓ cambian la duración, al soltar se encaja con animación, anillo, destellos y vibración; vuelve a la lista con la pieza resaltada; barra «N de M piezas encajadas» y «Día armado». Los bloques colocados se mueven y estiran. NO se ha implementado en la app (esperando aprobación por ser un cambio visual grande).

## 2026-12-23 · «Encajar mi día» implementado + barra de avance del día
- Mantener y arrastrar una misión (tarea o hábito pendiente; con el dedo, mantener ~0,4 s) transforma «Mi día» en horas: hueco punteado que se imanta a los bordes de los demás bloques o salta al hueco libre más cercano; rueda/↑↓ cambian la duración, Alt = sin imán, Esc cancela; al soltar se encaja con rebote, destellos y vibración, y vuelve a la lista con la pieza resaltada. Cabecera: «Encajando · N de M» / «Día armado ✦». Reemplaza el arrastre HTML5 de filas (el arrastre de una cuenta entera sigue igual).
- Lista «Mi día»: la línea de tiempo se va llenando con el avance del reloj (entre el ítem en curso y el siguiente) y una fila «10:28 · Faltan X para «Y»» marca cuánto falta para lo próximo (se actualiza cada 20 s).
- Probado en escritorio con arrastre de mouse real. Táctil (pulsación larga) sin probar en teléfono.
- (corrección) Arrastrar el encabezado de una cuenta de «Misiones de hoy» (p. ej. Banda Norte, Personal) también usa «Encajar mi día» (antes seguía con el arrastre antiguo sin transformación): pieza = todas sus misiones pendientes, duración = suma (30–240 min). Probado con mouse.
- (correcciones de Tristán) Lista «Mi día»: el tiempo asignado («15 min») se arrastra a izquierda/derecha (5 min por paso) o se toca para escribirlo; hábitos fijos preguntan «hoy / en adelante». Encajar: si la pieza no cabe, se ajusta sola al hueco libre más grande («· ajustada»); si el día está lleno lo dice; duración inicial de una cuenta entera ahora 30–90 min (antes hasta 4 h, que no cabía en un día cargado). Probado: arrastre de duración y encaje con mouse; el ajuste automático por falta de hueco NO se pudo reproducir en el entorno de prueba (solo revisado por lectura).

## 2026-12-23 · Tablas en las notas
- Editor de notas: botón «Tabla» (selector de tamaño hasta 6×6; ajustable después). Barra propia al estar dentro de una tabla: + fila abajo/arriba, + columna der./izq., − fila, − columna, «Fila de títulos» y «Columna de títulos» (primera fila/columna destacadas en dorado/negrita, activables), «Borrar tabla». Tab/Mayús+Tab recorre celdas; Tab en la última celda crea fila. Pegar una tabla (web/Excel/Notion) ahora conserva la tabla. Compatibilidad: los bloques heredados guardan cada fila como «a | b | c». Probado con mouse en escritorio; táctil sin probar.

## Metas con Resultado, Plan y Banderines
- Cada meta muestra ahora una barra de **Plan cumplido** (hábitos vinculados + pasos de proyectos, acumulado desde el inicio) y una etiqueta de estado (Al día / Ajustar el plan / Falta ejecución).
- Al abrir la meta: bloque «Resultado y plan» con ambas barras, veredicto del último banderín (T1–T4) y lista de banderines con esperado/real/plan.
- Regla: ≥85 % de lo esperado = al día; atrasado y plan ≥80 % = ajustar el plan; atrasado y plan <80 % = falta ejecución.
- Metas «por proyectos»: el resultado cuenta avance parcial de fases/tareas, no solo proyectos terminados.

### Ajuste de metas (feedback)
- Inicio: la meta lleva doble anillo (afuera plan, adentro resultado) y la etiqueta de estado; se quitó la mini barra.
- Detalle: se quitó la línea de tiempo T1–T4 y el cuadro grande; «El camino» sube a ese lugar y cada banderín muestra en ámbar el número que deberías tener. Debajo, una sola línea «Plan cumplido».

### Plan por sesiones
- El Plan de una meta se mide en **sesiones**: cada día en que tocan hábitos vinculados es una sesión; vale lo hecho/lo que tocaba (4 de 5 = 0,8). Los días omitidos y los días sin hábitos no cuentan. El total sale solo del calendario de hábitos entre el inicio y el fin de la meta; cada banderín compara hasta su fecha.
- Si la meta tiene hábitos vinculados, el plan usa solo sesiones (no mezcla pasos de proyecto).
- En el detalle de la meta: fila «Sesión de hoy» con botón «Completar sesión» (marca todos los hábitos pendientes de hoy de esa meta).

### Maqueta: panel «Sistemas» completo (`agente/maquetas/sistemas-panel-completo.html`)
Pestaña «Sistemas» en el menú; lista por cuenta; sistema = objetivo + detalle + tabla de 3 columnas (qué / cuándo / quién) agrupada en carpetas; pizarra con zoom y carpetas expansibles, engranajes y filtro por persona; calendario que detecta choques con los hábitos y propone mover. Datos inventados.

## Panel «Sistemas» (app real)
- Nueva pestaña «Sistemas» en el menú izquierdo. Los datos viven en `juego.sis` (misma sincronización que las metas; sin cambios en la base de datos).
- Cada sistema: cuenta, nombre, objetivo, detalle, carpetas (fases) y acciones {qué, días, hora, duración, quién}. Vistas: Tabla (3 columnas), Pizarra (zoom/arrastre, carpetas expandibles, filtro por persona) y Calendario semanal con TODOS los hábitos, choques marcados, botón «Mover a las…» y arrastre para reubicar.
- «Cargar a mi calendario de hábitos» crea un hábito semanal por cada acción propia (Tú o sin asignar), guarda su id en la fila (`hid`) para actualizarlo después; las delegadas no se crean como hábito.

## Widget del celular casi en tiempo real
- El resumen del día para el widget (`wgBuild`, que usa `homeItems`, la misma lista de misiones del Inicio) se calcula ahora en la app completa y se envía con cada cambio, esté abierta la pantalla que esté. Antes solo se enviaba mientras estaba abierto el Inicio, por eso se atrasaba al marcar hábitos desde otras vistas.
- Límite conocido: si Android congela la app en segundo plano, o el cambio se hizo en otro dispositivo, el widget se pone al día al volver a abrir la app (no hay sincronización nativa).

## Sistemas: calendarizar arrastrando desde el panel derecho
- Las acciones nuevas nacen «por colocar» (sin día). El panel derecho del Calendario las lista y se arrastran al día/hora (snap 15 min, con tarjeta flotante); ya colocadas quedan en un desplegable para repetirlas en otro día. «Cargar a mi calendario» solo carga las colocadas.

## Meta (panel de detalle): reemplazo completo por «La Cumbre»
- `HomeMetaView` ya no muestra el hero/camino/Plan cumplido anteriores. Nueva cabecera: % grande + frase «X puntos por delante/debajo del plan» + estado; gráfica plan (punteado) contra lo que llevas (relleno ámbar) con 4 banderines sobre el plan y su número esperado encima; tarjeta del banderín elegido; pestañas Resumen / Lo que alimenta la meta / Ajustes; barra fija «Sesión de hoy» con Completar sesión / Deshacer.
- Se conservan todas las funciones: registrar avance, hitos editables, resultados clave, vincular proyectos y hábitos, editar nombre/meta/fechas, eliminar (ahora repartidas en las pestañas).
- Clases nuevas `cmb-*` (ojo: `mc-hd` y `cb-*` ya existían en otros componentes).

## Corrida nocturna 2026-12-24
### Bugs encontrados y reparados
- Cronómetro: probado el ciclo completo foco → descanso → foco con pausa/reanudar (reloj simulado): todo correcto, no se reprodujo ningún fallo del botón del descanso.
- Recorrido de 8 vistas + cuentas en escritorio (1280) y móvil (390): sin desbordes ni errores de consola (solo los 2 esperados de la copia simulada).
- Panel de meta «La Cumbre» con 7 metas de todos los tipos: sin «NaN»/«undefined» en ninguna pestaña.
- Fallo propio detectado al probar: el aviso «Banderín alcanzado» no se quitaba del DOM (un re-render cancelaba su temporizador). Separado en dos efectos; verificado.
### Mejora (dirección videojuego)
- Meta: el % da un «pop» dorado al cambiar; el punto de HOY respira; los banderines alcanzados ondean suavemente; al completar la sesión la barra emite un destello y dice «¡Sesión de hoy completa!»; si el avance cruza un banderín nuevo sale «🚩 ¡Banderín N alcanzado!» sobre la gráfica (se retira solo a los 3 s). Respeta «reducir movimiento».

### Bug: Sistemas no dejaba añadir otra persona
- «＋ Otra persona…» usaba `window.prompt`, bloqueado en el celular/APK. Ahora aparece un campo de texto dentro de la fila (Enter o ✓ guarda, Esc o × cancela) y el nombre queda disponible en las demás filas. Verificado en la copia simulada.

### Sistemas: hábitos automáticos solo para lo tuyo + choques solo de lo tuyo
- Las acciones «Tú»/sin asignar que tienen día se crean y mantienen solas como hábitos en la cuenta del sistema (nombre, hora, duración, días y cuenta se actualizan al editar). Ya no hace falta pulsar «Cargar»: se quitó el botón.
- Lo delegado (Claude, otra persona) no crea hábito ni choca con tu agenda. Si una acción pasa a otra persona o se borra, su hábito se elimina solo si no tiene historial; si tiene historial se conserva sin vínculo.
- Los avisos de choque comparan solo acciones tuyas contra tus hábitos y entre sí.

### Sistemas · calendario: solo lo que tú colocaste
- Solo se muestran como ocupados los hábitos con hora fijada por el usuario (`fixed` y `time`); los que tienen una hora «de relleno» sin fijar ya no aparecen ni cuentan para choques.
- Paquetes de hábitos (`lotes`) y bloques del día (`dayBlocks`) se dibujan como un único bloque con su nombre y horario (sus hábitos no se repiten sueltos esos días). Se pasan a `SistemasView` por props y `SX_CTX`.

### Sistemas · calendario: se quitan los bloques del día
- Solo se dibujan hábitos (con hora fijada) y paquetes de hábitos. Los bloques de tareas de «Tu día» (`dayBlocks`) ya no aparecen en este calendario.

### Sistemas · armar paquetes de hábitos arrastrando
- En el calendario de Sistemas, al soltar una tarjeta (nueva desde «Por colocar» o ya colocada) encima de otra tarjeta tuya ese mismo día, aparece «Juntar en un paquete de hábitos» (nombre + Crear paquete). Crea (o completa) el hábito de cada acción y guarda un paquete (`lotes`: nombre, habitIds, inicio, días, duración) con `onSaveLote`; las filas guardan `pk`. Si la tarjeta de destino ya está en un paquete, se agrega a él.
- Los paquetes formados por acciones del propio sistema no se cuentan como choque contra esas mismas acciones.

### Sistemas · paquetes más fluidos y con hábitos de la rutina
- Al arrastrar una tarjeta sobre otra (o sobre un hábito/paquete gris tuyo) el destino brilla, la tarjeta se eleva y dice «✦ Soltar para juntar». Entra un panel animado.
- Se puede soltar sobre un hábito suelto (crea paquete con él), sobre un paquete existente (se añade) o sobre otra acción del sistema. El panel permite incorporar además hábitos de la rutina del día (chips ＋/✓) que ocurren ese día y no están ya en un paquete.
- Los paquetes se dibujan distintos en el calendario (▤ nombre · N hábitos).
- Bug propio corregido: la clase `pk` (panel lateral) chocaba con mi marca de paquete; renombrada a `pkg`.

### Sistemas · meter acciones dentro de un paquete (p. ej. «Tareas Rutinarias»)
- En cada aviso de choque aparece «▤ Meter en «paquete»» para los paquetes que aplican ese día: la acción pasa a ser un hábito más del paquete (sin alargarlo) y deja de chocar.
- Soltar sobre un paquete tiene zona más generosa (±20 min). Un paquete que contiene la acción ya no cuenta como choque con ella (ni en «Mover a…»).
- Al añadir a un paquete existente se conserva su horario y duración.

### Sistemas · soltar sobre el paquete tiene prioridad
- Al soltar una acción, si bajo ella hay un paquete y también un hábito suelto (o otra acción), el paquete gana. Antes se elegía el primero encontrado y podía ofrecer crear un paquete nuevo con un hábito suelto en vez de entrar a «Tareas Rutinarias».

### Sistemas · fix: «Añadir» al paquete no hacía nada
- Error mío al refactorizar `mkPack` (variable que se referenciaba a sí misma → excepción silenciosa). Corregido; probado pulsando «Añadir» tras arrastrar: el paquete recibe la acción y los hábitos marcados.

### Sistemas · soltar en un paquete existente es directo
- Soltar una acción sobre un paquete (o sobre una acción ya en paquete) la mete al instante, sin panel ni confirmación, y sin duración extra. Se eliminó la lista «Incorporar también de tu rutina». El panel solo aparece para crear un paquete nuevo (pide nombre).

### Sistemas · calendario legible con paquetes
- Si una acción del sistema está dentro de un paquete, ya no se dibuja encima del bloque del paquete (textos pisados): se muestra UN solo bloque «▤ Nombre de la acción» con segunda línea «+ N más · Nombre del paquete». Textos en una línea con elipsis y tooltip con la lista completa.

### Sistemas · calendario menos apretado
- Escala vertical más generosa (34→60 px por hora) y los bloques que coinciden en el mismo horario se reparten en carriles lado a lado en vez de apilarse (ningún texto queda tapado por otro). Altura mínima mayor en bloques cortos.

### Sistemas · acciones dentro de un paquete no cuentan como choque
- Una acción que forma parte de un paquete de hábitos (ese día) ya no se marca como choque ni contra tus hábitos ni contra otras acciones; tampoco bloquea el cálculo de horarios libres de las demás.

### Sistemas · sacar de un paquete, ocultar «+N más», prioridad al juntar tarjetas
- Panel derecho «En paquetes»: lista tus acciones que están dentro de un paquete con botón «Sacar» (sale del paquete y vuelve a ser tarjeta suelta; el paquete conserva su duración).
- Casilla «Mostrar «+N más»» en la leyenda del calendario (se recuerda en el dispositivo).
- Al soltar: una tarjeta tuya suelta tiene prioridad (para armar paquetes nuevos); el paquete ya no tiene margen extra de ±20 min que "se tragaba" las tarjetas cercanas.

### Proyectos · nueva vista «Fases» (lista + línea de tiempo en un solo panel), primera al abrir un proyecto
- Nueva vista `FlowView` (primer ícono del modal de un proyecto; es la vista por defecto, una sola vez para quienes ya tenían un orden guardado). Usa los datos de siempre: fases (`steps` con `startDate`/`dueDate`) y tareas (`subtasks`). No cambia el esquema.
- Línea de tiempo: barras por fase con día (letra+número), meses, «Hoy» y línea «Meta» (= fecha de cierre del proyecto). Arrastrar mueve (y corre las fases siguientes y las fechas de sus tareas), estirar los bordes cambia duración. Chip «Entrega: dd/mm · a tiempo / después de tu meta».
- Toque en barra: agenda de la fase por día (tareas sin fecha se reparten en días hábiles; con fecha, en su día), marcar/desmarcar (sección «Hechas»). Doble toque: abre la lista de esa fase.
- Un botón de ícono alterna lista ↔ tiempo con transición: en la lista se renombran fases, se añaden/quitan tareas (Enter), se marcan/desmarcan, se arrastran entre fases y se agregan fases nuevas. Las demás vistas (Plan, Lote, Detallada, Mapa, Pizarra, Libreta) siguen igual.

### Vista Fases · ritmo por día y mover tareas de día
- En la agenda de una fase: control «− N + por día» (reparte las tareas pendientes en bloques de N por día hábil y ajusta la fecha de cierre de la fase, corriendo las siguientes) y botón «Repartir parejo» (reparte dentro de las fechas actuales). Se guarda `perDay` en la fase y la fecha de cada tarea.
- Cada tarea tiene flechas ‹ › para pasarla al día anterior/siguiente (dentro de la fase, saltando fines de semana) y también se puede arrastrar a otro día.

### Vista Fases · días corridos y línea de tiempo a todo el ancho
- El reparto de tareas, «N por día» y las flechas ‹ › usan días consecutivos (ya no saltan sábado ni domingo).
- La línea de tiempo ajusta el ancho de cada día para llenar el espacio disponible (mínimo 24 px; si hay muchos días, desliza).

### Metas · activar / pausar
- Cada meta tiene un interruptor «Activa» (en Metas). Al pausarla se guarda `off:true` en la meta (no se borra nada: avance, fechas y vínculos quedan).
- Inicio (tarjeta Metas y panel por áreas) muestra solo las activas y, debajo, una línea tenue «En pausa: …» para no perderlas de vista. En la pantalla Metas, las pausadas quedan en un cajón plegable «En pausa (N)» con % y botón «Activar».

## 2026-12-25 · Mejora nocturna
- **Caza de bugs:** recorrí Inicio y el ciclo del cronómetro (foco → descanso → foco ×2, pausa/reanudar en foco y en descanso, pausa no cuenta como tiempo trabajado) sobre datos inventados, escritorio; consola sin errores. No reproduje ningún fallo del play del descanso. Nota de prueba: con reloj simulado los estados se refrescan con un paso de retraso (artefacto de la prueba, no de la app).
- **Mejora (videojuego/dopamina):** al marcar la última tarea pendiente de una fase en la vista Fases, la barra de la fase pulsa en dorado dos veces y aparece «✦ ¡Fase completa!» (se apaga sola; respeta «reducir movimiento»). Solo celebra, no castiga.
- Sin probar: móvil real, ni datos reales. Pendiente: investigar la pérdida de datos que reportó Tristán (esperando respuesta sobre dispositivo y autorización de lectura de fechas de guardado).

### Misiones de hoy · arrastrar tarjetas de contenido al horario
- Las filas de contenido (publicaciones y sus pasos de preparación: «Grabar video · …», «Publicar · Reel») no se podían arrastrar al «Horario de hoy»: el arrastre solo aceptaba tareas y hábitos. Ahora también las acepta (fila suelta y cabecera de cuenta), y el contador «Encajando N de M» las cuenta. Probado: la tarjeta cae como bloque y muestra 0/1.
- Los recordatorios del día también se arrastran al horario (igual que tareas, hábitos y contenido) y cuentan como pendientes en «Encajando N de M». Probado: bloque con 0/1.

## 2026-12-26 · Mejora nocturna
**Bug / datos (reproducido):** con la nube más nueva que lo local y sin cambios «pendientes de subir», al abrir la app se reemplazan las tareas locales por las de la nube (en la prueba, 4 tareas hechas pasaron a 1). Es el mismo síntoma que reportó Tristán. La causa de fondo (otro dispositivo con copia vieja subiendo después) no se puede confirmar sin ver los datos reales.
1. (datos) Antes de reemplazar lo local con lo de la nube, se guarda una copia de seguridad en el equipo (tareas, hábitos, paquetes, Sistemas/metas, horario; las 2 últimas, solo si difieren).
2. (datos) Botón «↶ Restaurar copia de este equipo» en Sincronización; deja lo actual guardado como otra copia (reversible). Probado: vuelve de 1 a 4 tareas hechas.
3. (visual) Selección de texto en dorado.
4. (visual/accesibilidad) Anillo dorado de foco con teclado en botones y selects.
5. (visual) Microinteracción de presión (scale .96) en botones.
6. (visual) Filas de misiones con transición suave de fondo.
7. (visual) Tarjetas clicables de Inicio se elevan al pasar el cursor.
8. (visual) Vista Fases: las barras se animan al reacomodarse (sin lag al arrastrar).
9. (visual) Vista Fases: tarjetas de agenda entran con fundido; checkbox con «pop» al marcar; hover en filas de la lista.
10. (simplifica) Vista Fases: la línea de ayuda «Arrastra una barra…» se muestra solo hasta la primera vez que se usa.
11. (accesibilidad) «Reducir movimiento» desactiva las animaciones nuevas.
Pruebas: Playwright sobre copia simulada (escritorio y móvil 390 px), consola sin errores, sin desborde horizontal. Sin probar: dispositivos reales.

### Sistema de respaldo por capas («Copias de seguridad»)
1. **Copias completas en el equipo (IndexedDB `cronos_bk`)**: todo el estado (tareas con Libreta y Pizarra con imágenes, hábitos, sistemas, metas, horario, notas…) comprimido (gzip). Se guardan: a los 25 s de abrir, cada 5 min, al salir de la pestaña, justo antes de bajar datos de la nube y antes de restaurar. Si nada cambió no repite.
2. **Detector de pérdidas**: si una copia nueva trae menos tareas hechas, menos Libreta o menos imágenes que la anterior, la anterior queda ★ fijada (no se poda) y aparece un aviso.
3. **Poda inteligente**: últimas 2 h todas (máx. 24), 1 por hora hasta 24 h, 1 por día hasta 35 días; las fijadas (manuales, antes de restaurar, alertas) se conservan.
4. **Panel en ☁ Sincronización › Copias de seguridad** (también sin conexión): hacer copia ahora, descargar respaldo (.json con imágenes), importar, ver y restaurar cualquier copia (antes de restaurar se guarda lo actual), medidor de memoria del navegador.
5. **Copia diaria en la nube**: 14 ranuras rotativas (`<uid>:bk:N`) en la misma tabla, sin imágenes de Pizarra; no toca la fila principal ni el esquema.
6. Si la memoria del navegador se llena, `save()` avisa en vez de fallar en silencio.
- Pruebas con datos inventados: copia, detección de caída, restaurar (con imagen), exportar, importar, poda 60→1.

### Corrida nocturna 2026-12-27
Caza de bugs: recorrido de Inicio, Analíticas, Finanzas, Mi semana, Hábitos, Calendario, Sistemas y Notas en escritorio y móvil sobre la copia simulada: consola limpia. Pruebas de respaldo (copia, caída detectada con aviso, restaurar con imagen, exportar/importar, poda) pasan. Sin bugs nuevos reproducidos.
Mejoras (11): modales con entrada suave (visual); barras de progreso que se animan (visual); números de ancho fijo en cronómetros y contadores (visual); scrollbars finas grafito (visual); botón ✕ de modales con giro y fondo (visual); pulsación en tarjetas (visual); copias fijadas con ★ dorada (visual); aviso de recompensa con entrada elástica y, en móvil, por encima de la barra inferior (visual); texto de Sincronización reducido a una línea (simplifica); medidor de memoria calculado una vez (rendimiento); copia automática en tiempo libre del navegador para no trabar la pantalla (rendimiento).

### Corrida nocturna 2026-12-28
Caza de bugs: regresión de Fases (base y mover tareas), arrastre al horario, cronómetro/Pomodoro (4 ciclos con pausas; correcto, la prueba tarda ~3,5 min), respaldo (copia/restaurar/importar) y recorrido de Inicio, Hábitos, Calendario y Sistemas en escritorio y móvil: consola limpia. Sin bugs nuevos reproducidos.
Mejoras (10): botones con transición más suave y borde al pasar (visual); anillo dorado suave al enfocar campos (visual); filas de misiones y tareas con resalte al pasar (visual); sin destello gris al tocar en móvil (visual); placeholders con el tono de la paleta (visual); pulsación en cuentas del menú (visual); aviso de recompensa con ancho máximo y margen de pantalla segura en móvil (visual); botón ✕ de modales más grande en móvil (UX); medidor de memoria del navegador solo visible cuando pasa de 60 % (simplifica); aviso superior respeta la zona segura en móvil (visual).

## 2026-12-29 · Botón de recordatorio rápido (APK 1.5, versionCode 6)
- Widget 1x1 «Recordatorio rápido» (y atajo al mantener pulsado el icono): abre una ventana nativa sobre el teléfono con texto, dictado y cuándo (En 1 hora / Hoy / Mañana 9:00 / Otra…). No carga la app.
- El aviso se programa en el teléfono al guardar. La app lo incorpora a sus recordatorios la próxima vez que está abierta (`Bridge.rapidos` / `rapidosOk`), después de la bajada inicial de la nube, y confirma a los 20 s; hasta entonces queda en la cola nativa. Mismo id en ambos lados, sin duplicados.
- Límites: no aparece en otros dispositivos hasta que se abre la app en el teléfono. La ventana nativa NO se probó en un teléfono ni emulador (sí compila, la firma coincide con la anterior y la parte web se probó con un puente simulado).

## 2026-12-29 · Metas del Inicio compactas
- Cada área muestra 3 metas y «Ver N más» / «Ver menos». Anillo y filas más pequeños.
- Botón ☆ en la pantalla Metas: las marcadas como principales van primero (campo `main` en la meta; no cambia nada más). Sin estrella, el orden es el de siempre.
- Probado en simulada, escritorio y móvil.

### Corrida nocturna 2026-12-29
**Bugs encontrados y reparados** (reproducidos con datos inventados):
1. Antes de bajar de la nube se comparaba «por encima» (cantidad de tareas, hábitos, etc.) sin mirar qué subtareas estaban marcadas: si solo cambiaban las marcas, **no se guardaba copia** y lo marcado se perdía. Ahora siempre se copia lo que había (no repite si no cambió).
2. Un recordatorio creado con el widget y borrado en los primeros 20 s reaparecía. Ahora al borrarlo se confirma a la app nativa.
Mejoras: ★ visible en las metas principales; «Ver más» con mejor zona de toque; metas y botón + con microinteracción; barra inferior del móvil con animación al elegir; aviso superior con borde dorado; metas más juntas en móvil; «En pausa» reducido a «N en pausa»; las metas ocultas ya no se calculan (rendimiento).
Probado: Fases, mover tareas, arrastre al horario, respaldo, widget (simulado), metas en escritorio y móvil. Consola limpia.

### Corrida nocturna 2026-12-30
**Bugs encontrados y reparados:**
1. Al salir de la app con un cambio pendiente, el guardado de cierre escribía sin comprobar la nube y podía pisar lo que había guardado otro dispositivo (reproducido). Ahora es un PATCH condicionado a `updated_at`: si la nube tiene algo más nuevo no escribe, y se combina al volver a abrir. El simulador (`mk_test.py`) ahora entiende PATCH.
2. Los escuchas de cierre/foco no se quitaban al cambiar el estado de sincronización y se acumulaban.
Mejoras: recordatorios con entrada suave, borrar/posponer visibles y más grandes en pantallas táctiles (antes invisibles sin cursor), atrasados en dorado en vez de rojo, casilla de hábito dorada con animación y más grande en móvil, pulsación en el calendario, menos texto en la ventana de Sincronización.

### 2026-12-30 (pedidos del día)
- **Bug reparado, notas «bloqueadas»:** una nota que terminaba en línea divisoria o tabla no dejaba poner el cursor debajo (reproducido en escritorio y móvil). El editor ahora deja siempre un renglón libre al final y tocar el espacio vacío lleva el cursor ahí.
- Panel del día: las publicaciones con estado o etapa «Listo» (y sus pasos) ya no aparecen; siguen en el calendario.
- Memoria del navegador: la base de sincronización (una copia completa de los datos) pasa de localStorage a IndexedDB. Libera cerca de la mitad del espacio usado. Probado: combinación entre dos equipos, respaldo y cierre.

### 2026-12-30 · Cuello de botella de la memoria del navegador
- Imágenes (base64 grandes) a IndexedDB `cronos_img`; en localStorage queda una referencia `idbimg:`. Texto y marcas siguen guardándose al instante. La imagen solo sale de localStorage cuando IndexedDB confirmó la escritura.
- Antes del primer cambio se guarda una copia exacta de las claves `chr4_` (almacén `antes`). No se borran imágenes del almacén.
- Si el almacén no se puede leer y hay referencias, la app no arranca (botón Reintentar); nunca se sube una referencia a la nube.
- Probado con datos inventados: migración, recarga, memoria llena, imagen nueva, fallo del almacén, respaldo/restauración, nube, notas, combinación entre equipos.
- Pruebas: leer localStorage crudo ahora muestra referencias en vez de `data:`.

### Corrida nocturna 2026-12-31
**Bug reparado:** en el teléfono, la línea de tiempo de proyectos de una cuenta quedaba en ~10 px (el nombre ocupaba 290 px) y las fechas se encimaban.
Mejoras: aviso visible si faltara una imagen (antes la subida se detenía en silencio); Analíticas sin cajas vacías ni tarjetas estiradas; Sistemas sin cuatro ceros cuando no hay sistemas; ficha de cuenta sin «0m · —»; entradas suaves en tarjetas y barras; icono vacío con movimiento leve; día de hoy del calendario más marcado y realce al pasar; pestañas de cuenta con pulsación.
Probado: recorrido de 440 clics en escritorio y móvil sin errores, Fases, respaldo, sincronización, imágenes, notas, Pomodoro.

### 2026-12-31 · Desactivar hábitos
- Interruptor en Hábitos → «Mis hábitos» y botón «Desactivar/Activar» en la ventana del hábito. Se guardan los tramos en pausa (`pauses`, `off`): el historial no cambia y los días en pausa no cuentan en contra. La lógica vive en `habitOccursOn`.
- **Bug reparado:** editar un hábito desde la ficha de una cuenta reemplazaba el objeto y borraba `skipLog`, `sysId`, `minV`, `timeOv`. Ahora se combina. Lo que ya se haya perdido así no se recupera solo.

### 2026-12-31 · Misiones del día según el horario
- Las cuentas se ordenan: bloque en curso («ahora»), próximos por hora, atrasados (el más reciente primero) y sin hora; las terminadas al final. Usa los bloques del horario, paquetes y hábitos con hora fija. Se reordena solo cada 30 s. El widget sigue el mismo orden.

### 2026-12-31 · Nota flotante
- Botón «⧉ Flotar» en la barra de cualquier nota: ventana movible y redimensionable que sigue abierta al navegar y al recargar. Mientras flota, la nota no se edita a la vez en su página (evita pisarse).
- **Bug reparado:** al salir de una nota antes de 0,4 s se podía perder lo último escrito (al desmontar, el editor ya no tenía referencia al elemento).

### 2026-12-31 · No se podía escribir en una nota (no reproducido)
- Reporte: en una nota nueva el clic no permite escribir. En pruebas (raíz, cuenta, proyecto) sí se puede. Refuerzo: al hacer clic el editor toma el cursor aunque otro código cancele el clic, y el texto de la nota siempre es seleccionable. Si reaparece: preguntar si el título acepta texto, si parpadea el cursor y probar en la ventana flotante.

### 2027-01-01 · Rutina nocturna
**Bugs reparados**
- Con la nota flotante, Ctrl+Z (reproducido) y Borrar dentro de la nota también llegaban a los atajos de la Pizarra, las tarjetas y el mapa de sistemas. Ahora esos atajos ignoran el texto que se está escribiendo.
- Tocar una nota vacía la marcaba como editada.
- Hábitos desactivados aún aparecían al editar un bloque y en la lista «sin meta».
- Horario en vista Horas: un hábito con hora y un bloque a la misma hora se escribían encima.
- Ficha de cuenta: «sesiónes» y «1 De Enero».
- Teléfono: tocar en el menú la sección actual no cerraba el menú.
**Visual y simplificación**
- La cuenta de «ahora» destacada; nota flotante con «✓ guardado», Esc para achicarla y oculta mientras el menú del teléfono está abierto; barra de notas en una sola línea (computador); zona de escritura más alta; «Mis hábitos» indica cuántos hay activos y desactivados.
**Pendiente:** el reporte «no puedo escribir en una nota» sigue sin reproducirse ni confirmarse.
