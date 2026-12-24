# GastroVote - David Nicolás Sánchez

**Opción elegida:** Kotlin con Jetpack Compose

## Descripción de la app

GastroVote es una app Android para seguir las rutas de la tapa de la Región de Murcia. En la primera entrega era una sola pantalla donde elegías un bar, veías su tapa y escribías una reseña. En esta segunda entrega la app ya tiene varias pantallas: una ruta con todos los bares, la ficha de cada bar desde la que puedes llamar, abrir la web, ver cómo llegar o compartir, y una pantalla aparte para escribir la reseña. Además, ahora la app recuerda tu nombre, tu progreso y tus favoritos aunque la cierres, y te avisa con notificaciones. En la tercera entrega todos los datos pasan a una base de datos Room, se pueden editar y borrar las reseñas, y hay pantallas nuevas para ver tus reseñas, tus favoritos y tus logros, además de un recordatorio diario.

He personalizado la app a mi gusto añadiendo nuevos recursos como el icono de la app, el banner y los estilos, que siguen la paleta de colores de las imágenes.

---

## Entrega 1 - UT2

### Lo implementado

- **Cabecera:** banner, título «GastroVote» y subtítulo «Ruta de la tapa».
- **Selector de bar:** botones ◀ ▶ que recorren los 8 bares de forma circular, con el nombre y la posición («Bar 1 de 8»).
- **Ficha del bar:** tarjeta con tapa, descripción, precio base, puntuación media con estrellas y corazón de favorito.
- **Formulario de reseña:** tamaño (Tapa / Media ración / Ración), puntuación con estrellas, calidad-precio, etiquetas, «Me gusta», descuento de estudiante y comentario de hasta 200 caracteres.
- **Botón «Publicar reseña»:** valida que haya puntuación, calcula el precio según el tamaño y el descuento, y escribe un resumen con un Toast de confirmación.
- **Botón «Limpiar»:** diálogo de confirmación y restauración del formulario.
- **Progreso de la ruta:** barra y texto «Ruta: N de 8 bares», sin contar dos veces el mismo bar.
- **Recursos:** textos en español e inglés, catálogo en `string-array`, modo oscuro y estilos reutilizables (`TituloSeccion`, `EtiquetaCampo`, `BotonPrincipal`, `BotonSecundario`).

Después de terminar la primera versión decidí refactorizarla en funciones y archivos más pequeños para tener un código más limpio. Quizás fue una mala idea por la cantidad de trabajo que supuso, pero las cosas hay que hacerlas de la mejor forma posible, y pensando también en las siguientes entregas (de hecho en la E2 me ha venido muy bien). Los composables de cada sección no guardan estado: reciben el valor que tienen que mostrar y avisan con una lambda cuando el usuario cambia algo.

### Ampliaciones opcionales - E1

- **Contador de caracteres del comentario** («120/200»), que se actualiza mientras se escribe.
- **Logro «Crítico gastronómico»:** al reseñar el tercer bar distinto aparece un diálogo que anuncia el logro.

### Capturas

|                           Pantalla principal (Dark/EN)                           |                 Formulario y resumen (Claro/EN)                  |
|:--------------------------------------------------------------------------------:|:----------------------------------------------------------------:|
| ![Pantalla Principal Dark English](docs/capturas/pantalla_principal_dark_en.png) | ![Formulario y Resumen](docs/capturas/form_resumen_claro_en.png) |

---

## Entrega 2 - UT3

### Navegación entre pantallas

```
Bienvenida (solo la primera vez)
   │
   ▼
Inicio ──▶ Ruta ──▶ Ficha del bar ──▶ Nueva reseña
│                    ▲   │  (la reseña vuelve a la ficha)
│                    │   └─▶ teléfono · navegador · mapas · compartir
│                    │
│      Notificación ─┘  (al tocarla abre la ficha del bar reseñado)
│
└─ menú ⋮ ─▶ Ajustes · Acerca de · Compartir GastroVote
```

### Lo implementado

- **Pantallas:** Inicio, Ruta, Ficha del bar, Nueva reseña y Ajustes y Pantalla de Bienvenida. Todas tienen su barra superior con título y flecha para volver, y están registradas en el manifiesto.
- **De la ruta a la ficha:** al pulsar un bar abro su ficha con un intent explícito y le paso como extra solo la posición del bar en el catálogo. Si la posición no es válida, la pantalla se cierra.
- **La reseña vuelve a la ficha:** «Escribir reseña» abre la pantalla de reseña con un `ActivityResultLauncher` y, al publicar, devuelvo el resumen con `setResult()` para mostrarlo en «Tu reseña». Si le das atrás con el formulario empezado, sale un diálogo preguntando si quieres descartarla (`BackHandler`).
- **Botones de la ficha:** Llamar, Web, Cómo llegar y Compartir abren otras apps con intents implícitos. Antes de lanzarlos compruebo con `resolveActivity()` que hay alguna app que lo pueda abrir, y los he declarado en `<queries>` del manifiesto.
- **Menú del inicio:** Ajustes, Acerca de (un diálogo con el nombre de la app, la versión y mi nombre) y Compartir GastroVote.
- **Guardar datos:** el formulario no se pierde al girar la pantalla gracias a `rememberSaveable`. Con SharedPreferences guardo el nombre, si las notificaciones están activadas, los bares reseñados y los favoritos. Lo he metido todo en una clase `PreferenciasApp` y las claves están en `Constantes.kt`.
- **Notificaciones:** he creado un canal propio y pido el permiso en tiempo de ejecución (Android 13 o superior). Al publicar una reseña llega «¡Reseña publicada! Llevas N de 8 bares» y, al completar todos, «¡Ruta completada!».
- **Conexión:** en el inicio y en la ficha compruebo con `ConnectivityManager` si estoy con Wi-Fi, con datos o sin conexión, y lo muestro con un color distinto según el caso. Sin conexión, el botón Web se desactiva y sale un aviso.

**Cómo he organizado el código ahora:** una carpeta por pantalla dentro de `ui/` (`ruta`, `detalleBar`, `resenia`, `ajustes`) más `ui/components` para lo que se repite (la barra superior, los botones, los intents). Fuera de `ui` están `data/` (preferencias), `notificaciones/`, `red/` (conexión), `model/` (bares y enums) y `logic/` (cálculo del precio).

### Ampliaciones opcionales

- He añadido la pantalla de bienvenida que si se abre por primera vez el programa y detecta que el nombre de las preferencias esta vacío, te abre una pantalla para rellenarlo, solo aparece una vez al utilizar una preferencia de bienvenida realizada
- También he añadido la ampliación del pendingIntent para que si clicas en la notificación de la reseña, te abra su ficha con el resumen realizado

### Capturas

|                                 Inicio                                 |                                  Ruta                                  |                             Ficha del bar                              |                              Nueva reseña                              |
|:----------------------------------------------------------------------:|:----------------------------------------------------------------------:|:----------------------------------------------------------------------:|:----------------------------------------------------------------------:|
| ![recorrido_completo_1.png](docs/capturas_e2/recorrido_completo_1.png) | ![recorrido_completo_2.png](docs/capturas_e2/recorrido_completo_2.png) | ![recorrido_completo_3.png](docs/capturas_e2/recorrido_completo_3.png) | ![recorrido_completo_4.png](docs/capturas_e2/recorrido_completo_4.png) |

|                  Menú                  |                            Ajustes                             |                 Acerca de                  |                          Notificación                          |
|:--------------------------------------:|:--------------------------------------------------------------:|:------------------------------------------:|:--------------------------------------------------------------:|
| ![menu.png](docs/capturas_e2/menu.png) | ![notificaciones_3.png](docs/capturas_e2/notificaciones_3.png) | ![menu_2.png](docs/capturas_e2/menu_2.png) | ![notificaciones_2.png](docs/capturas_e2/notificaciones_2.png) |

## Entrega 3 - UT4

En esta entrega he cambiado la forma de guardar los datos: los bares, las reseñas y los logros ahora están en una base de datos **Room**, y las SharedPreferences solo se usan para los ajustes (nombre y notificaciones). También he pasado todas las pantallas a **ViewModel**, he añadido tres pantallas nuevas (Mis reseñas, Favoritos y Mis logros) y un recordatorio diario con **WorkManager**.

### Navegación entre pantallas

```
Bienvenida (solo la primera vez)
   │
   ▼
Inicio ──▶ Ruta ──▶ Ficha del bar ──▶ Nueva reseña (inserta en la BD)
│                    ▲   │
│                    │   └─▶ teléfono · navegador · mapas · compartir
│      Notificación ─┘  (al tocarla abre la ficha del bar reseñado)
│
└─ menú ⋮ ─┬─▶ Mis reseñas ──▶ editar (Nueva reseña con su id) · borrar (diálogo)
           ├─▶ Favoritos ──▶ Ficha del bar
           ├─▶ Mis logros
           ├─▶ Ajustes (con el botón «Probar recordatorio»)
           └─▶ Acerca de · Compartir GastroVote
```

### Esquema de la base de datos

La base de datos se llama `gastrovote.db` y tiene tres tablas:

```
┌────────────────────────────┐         ┌──────────────────────────────────┐
│ Bar                        │         │ Resenia                          │
├────────────────────────────┤         ├──────────────────────────────────┤
│ id (PK)           Int      │ ◀──┐    │ id (PK, autogenerado)   Int      │
│ nombre            String   │    └────│ barId (FK → Bar.id)     Int      │
│ tapa              String   │  1 : N  │ fecha                   Long     │
│ descripcionTapa   String   │         │ tamanio                 String   │
│ precioTapa        Double   │         │ precioFinal             Double   │
│ direccionBar      String   │         │ puntuacion              Int      │
│ telefonoBar       String   │         │ calidadPrecio           Int      │
│ webBar            String   │         │ etiquetas               String   │
│ favorito          Boolean  │         │ meGusta                 Boolean  │
└────────────────────────────┘         │ comentario              String   │
                                       └──────────────────────────────────┘

┌────────────────────────────┐
│ Logro                      │
├────────────────────────────┤
│ id (PK)           Int      │
│ nombre            String   │
│ descripcion       String   │
│ conseguido        Boolean  │
│ fecha             Long?    │  (null mientras no se ha conseguido)
└────────────────────────────┘
```

- **Relación uno a varios:** un bar puede tener muchas reseñas. En `Resenia` he declarado la clave ajena `barId` con `ForeignKey` (con `onDelete = CASCADE`) y un índice sobre `barId`. Para leer un bar junto con sus reseñas uso la clase `BarConResenas`, que no es una tabla: tiene el bar con `@Embedded` y la lista de reseñas con `@Relation(parentColumn = "id", entityColumn = "barId")`. Las consultas que la devuelven llevan `@Transaction`.
- **Fechas** guardadas como `Long` con `System.currentTimeMillis()`, y **etiquetas** como un texto separado por comas.
- **Tamaño** guardado como el nombre del enum (`TAPA`, `MEDIA`, `RACION`) para poder recuperarlo con `valueOf()` al editar.

### Arquitectura

```
Pantalla (Composable) ──▶ ViewModel ──▶ Repositorio ──▶ DAO ──▶ Room (gastrovote.db)
        ▲                     │
        └── StateFlow ◀───────┘  (los Flow del DAO se convierten con stateIn)
```

- **`GastroVoteDatabase`:** Singleton dentro de un `companion object` (`getInstance()`), sin `allowMainThreadQueries()`.
- **`GastroVoteDAO`:** funciones `suspend` para las operaciones puntuales (insertar, modificar, borrar, contar) y `Flow` para lo que se muestra en pantalla, así la interfaz se actualiza sola cuando cambian las tablas.
- **`GastroVoteRepository`:** es la única clase que conoce el DAO. Además, después de insertar o borrar una reseña o de marcar un favorito, comprueba si se ha desbloqueado algún logro y devuelve la lista de logros nuevos.
- **ViewModels:** uno por pantalla (`MainViewModel`, `RutaViewModel`, `DetalleBarViewModel`, `ReseniaViewModel`, `MisReseniasViewModel`, `FavoritosViewModel`, `LogrosViewModel`). Convierten los `Flow` en `StateFlow` con `stateIn()` y lanzan las escrituras con `viewModelScope.launch`. El id del bar o de la reseña lo leen del intent con `SavedStateHandle`.

### Lo implementado

- **Carga inicial:** la primera vez que se abre la app, si la tabla `Bar` está vacía, leo `assets/bares.json` con `org.json` y se insertan los 8 bares y los 4 logros. Se hace en segundo plano desde el `MainViewModel`.
- **Ruta:** `LazyColumn` con una tarjeta por bar (nombre, tapa, precio, puntuación media, ✓ si está reseñado y ♥ si es favorito).
- **Ficha del bar:** se carga con `BarConResenas`. Muestra los datos, la puntuación media con `AVG(puntuacion)` («Sin valorar» si no hay reseñas) y todas mis reseñas de ese bar. El ♥ se guarda en la base de datos.
- **Nueva reseña:** al publicar se inserta en la base de datos. La misma pantalla sirve para **editar**: si recibe el id de una reseña, la carga y rellena el formulario, y al guardar la modifica con `@Update` en vez de crear otra.
- **Mis reseñas (nueva):** `LazyColumn` con todas las reseñas de la más reciente a la más antigua. Arriba hay un `ExposedDropdownMenuBox` con «Todos los bares» y los 8 bares para filtrar. Al mantener pulsada una reseña sale un menú con **Editar** y **Borrar**; borrar pide confirmación con un diálogo.
- **Favoritos (nueva):** solo los bares con ♥, reutilizando la tarjeta de la ruta.
- **Mis logros (nueva):** `LazyVerticalGrid` de 2 columnas. Los conseguidos salen con su fecha y estrella rellena; los pendientes, en gris.
- **Inicio:** el progreso de la ruta sale de `COUNT(DISTINCT barId)` y el menú tiene las entradas nuevas.
- **Logros:** al publicar o borrar una reseña y al marcar un favorito se comprueba con consultas de recuento si se ha conseguido alguno. Si es así se marca como conseguido, se guarda la fecha y se anuncia con un diálogo.

| Logro                | Condición                    |
|:---------------------|:-----------------------------|
| Primer bocado        | 1 reseña publicada           |
| Crítico gastronómico | Reseñas en 3 bares distintos |
| Corazón tapero       | 3 bares favoritos            |
| Ruta completada      | Reseñas en los 8 bares       |

- **Recordatorio con WorkManager:** `RecordatorioWorker` es un `CoroutineWorker`. Su `doWork()` mira si las notificaciones están activadas, pregunta al repositorio cuántos bares quedan y, si queda alguno, manda la notificación «Te quedan N bares de la ruta. ¡Ánimo!». Se programa al abrir la app con `enqueueUniquePeriodicWork()` y la política `KEEP` (para no duplicarlo cada vez que se abre), cada 1 día y solo si la batería no está baja (`setRequiresBatteryNotLow(true)`). En Ajustes hay un botón **«Probar recordatorio»** que lanza el mismo worker una sola vez con un `OneTimeWorkRequest`.

**Cómo he organizado el código ahora:** a lo de la E2 he añadido `data/database` (base de datos, DAO y la carpeta `entidades`), `data/repository`, `worker/` y las carpetas de las pantallas nuevas dentro de `ui/` (`misresenias`, `favoritos`, `logros`). En `ui/components` están las tarjetas que se reutilizan (`FichaRutaBar`, `TarjetaResenia`, `TarjetaLogro`).

### Ampliaciones opcionales

- La notificación del recordatorio, al pulsarla, abre la app (`PendingIntent`).
- El texto del recordatorio usa `plurals`, así que con un solo bar pone «Te queda 1 bar» en vez de «Te quedan 1 bares».

### Capturas

|                Ruta                |              Ficha del bar               |                    Mis reseñas                    |             Filtro por bar             |
|:----------------------------------:|:----------------------------------------:|:-------------------------------------------------:|:--------------------------------------:|
| ![Ruta](docs/capturas_e3/ruta.png) | ![Ficha](docs/capturas_e3/ficha_bar.png) | ![Mis reseñas](docs/capturas_e3/mis_resenias.png) | ![Filtro](docs/capturas_e3/filtro.png) |

|                 Editar / Borrar                  |                  Favoritos                   |               Mis logros               |                    Recordatorio                    |
|:------------------------------------------------:|:--------------------------------------------:|:--------------------------------------:|:--------------------------------------------------:|
| ![Menú](docs/capturas_e3/menu_editar_borrar.png) | ![Favoritos](docs/capturas_e3/favoritos.png) | ![Logros](docs/capturas_e3/logros.png) | ![Recordatorio](docs/capturas_e3/recordatorio.png) |

### Database Inspector

Con **View → Tool Windows → App Inspection → Database Inspector** he revisado el contenido de las tablas mientras usaba la app. Se ve cómo al publicar una reseña aparece una fila nueva en `Resenia` con su `barId`, y cómo en `Logro` se rellenan `conseguido` y `fecha` al desbloquear un logro.

|              Tabla Bar              |                Tabla Resenia                |               Tabla Logro               |
|:-----------------------------------:|:-------------------------------------------:|:---------------------------------------:|
| ![Bar](docs/capturas_e3/db_bar.png) | ![Resenia](docs/capturas_e3/db_resenia.png) | ![Logro](docs/capturas_e3/db_logro.png) |

También he usado el **Background Task Inspector** (en la misma ventana de App Inspection) para comprobar que el recordatorio diario queda programado (`ENQUEUED`) y que el del botón de prueba termina bien (`SUCCEEDED`).

![Background Task Inspector](docs/capturas_e3/background_task_inspector.png)

---

## Pruebas (RA2.g)

He comprobado el funcionamiento de la app en las siguientes condiciones.

### 1. Pruebas de interfaz y accesibilidad (E1)

| Prueba                                               | Resultado esperado                                                          | Resultado obtenido | Corrección aplicada                                                                                                         | Captura                                                                                                                                     |
|:-----------------------------------------------------|:----------------------------------------------------------------------------|:-------------------|:----------------------------------------------------------------------------------------------------------------------------|:--------------------------------------------------------------------------------------------------------------------------------------------|
| **Tamaño de pantalla** (Small Phone y Medium Tablet) | Se ve todo el contenido y el `verticalScroll` permite llegar hasta el final | ✅ OK              | No fue necesaria                                                                                                            | ![Small Phone](docs/capturas/pantalla_small_phone.png) ![Medium Tablet](docs/capturas/pantalla_medium_tablet.png)                           |
| **Temas** (claro y oscuro)                           | Los textos se leen bien con buen contraste en ambos temas                   | ✅ OK              | He diseñado una nueva paleta de colores y los he ido combinando para que se pueda leer bien todo tanto en oscuro como claro | ![Modo oscuro](docs/capturas/pantalla_principal_dark_en.png) ![Modo claro](docs/capturas/pantalla_princiapal_modo_claro.png)                |
| **Idiomas** (español e inglés)                       | Todos los textos se traducen y no hay desbordamientos                       | ✅ OK              | He usado los string resources con un strings.xml en español y otro en inglés para que todo se traduzca bien                 | ![Inglés - claro](docs/capturas/pantalla_princiapal_modo_claro.png) ![Español - claro](docs/capturas/pantalla_princiapal_espania_claro.png) |
| **Fuente del sistema al máximo**                     | Los textos no se cortan y el scroll permite ver todo                        | ✅ OK              | Las filas de los `RadioButton` y de las etiquetas se desbordaban; las cambié por `FlowRow`                                  | ![Fuente al máximo](docs/capturas/prueba_texto_grande.png)                                                                                  |

### 2. Casos límite (E1)

| Prueba                             | Resultado esperado                                                  | Resultado obtenido | Corrección aplicada                                                                                        | Captura                                                                                               |
|:-----------------------------------|:--------------------------------------------------------------------|:-------------------|:-----------------------------------------------------------------------------------------------------------|:------------------------------------------------------------------------------------------------------|
| **Navegación circular**            | ◀ en el bar 1 pasa al bar 8, y ▶ en el bar 8 pasa al bar 1          | ✅ OK              | Compruebo si el índice es menor o mayor que el número total para volver al primero o al último de la lista | ![Bar 1](docs/capturas/prueba_mayor_que_bar_1.png) ![Bar 8](docs/capturas/prueba_menor_que_bar_8.png) |
| **Publicar sin estrellas**         | No se publica y aparece el Toast «Puntúa la tapa antes de publicar» | ✅ OK              | Compruebo que hay estrellas seleccionadas antes de publicar la reseña                                      | ![Sin puntuar](docs/capturas/prueba_valorar_sin_estrella.png)                                         |
| **Reseñar dos veces el mismo bar** | La barra de progreso no avanza la segunda vez                       | ✅ OK              | Uso un array para saber qué bares están reseñados y no sumo dos veces el mismo                             | ![Varias veces](docs/capturas/prueba_valorar_bar_varias_veces.png)                                    |
| **Cancelar el diálogo de Limpiar** | Los datos del formulario se mantienen intactos                      | ✅ OK              | Si se pulsa cancelar se quita el diálogo y no se borra nada                                                | ![Diálogo limpiar](docs/capturas/prueba_dialogo_limpiar.png)                                          |

### 3. Cálculo del precio (E1)

Bar de prueba: **Taberna La Marinera** (Marinera, precio base 2,50 €).

| Tamaño            | Descuento de estudiante | Resultado esperado | Resultado obtenido | Corrección aplicada | Captura                                                                          |
|:------------------|:-----------------------:|:------------------:|:------------------:|:--------------------|:---------------------------------------------------------------------------------|
| Tapa (×1)         |           No            |       2,50 €       |       ✅ OK        | Ninguna             | ![Tapa sin descuento](docs/capturas/precio_tapa_sin_descuento.png)               |
| Tapa (×1)         |           Sí            |       2,25 €       |       ✅ OK        | Ninguna             | ![Tapa con descuento](docs/capturas/precio_tapa_con_descuento.png)               |
| Media ración (×2) |           No            |       5,00 €       |       ✅ OK        | Ninguna             | ![Media sin descuento](docs/capturas/precio_media_sin_descuento.png)             |
| Media ración (×2) |           Sí            |       4,50 €       |       ✅ OK        | Ninguna             | ![Media con descuento](docs/capturas/prueba_calculo_estudiante_media_racion.png) |
| Ración (×3)       |           No            |       7,50 €       |       ✅ OK        | Ninguna             | ![Ración sin descuento](docs/capturas/precio_racion_sin_descuento.png)           |
| Ración (×3)       |           Sí            |       6,75 €       |       ✅ OK        | Ninguna             | ![Ración con descuento](docs/capturas/precio_racion_con_descuento.png)           |

### 4. Pruebas de la Entrega 2

| Prueba                                                                      | Resultado esperado                                                                                                            | Resultado obtenido | Corrección aplicada                                                                                                                                                                                 | Captura                                                                                                                                                                                                                                                                                                                                                            |
|:----------------------------------------------------------------------------|:------------------------------------------------------------------------------------------------------------------------------|:-------------------|:----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|:-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| **Recorrido completo**                                                      | Inicio → Ruta → Ficha → Reseña. Al publicar, la reseña sale en «Tu reseña» y en la ruta aparece el ✓                         | ✅ OK              | Al principio las tarjetas de la ruta salían vacías porque usaba `weight` dentro de una `Column`; lo metí en una `Row`. El icono del ✓ también salía enorme y tuve que ajustar el tamaño del vector | ![recorrido_completo_1.png](docs/capturas_e2/recorrido_completo_1.png) ![recorrido_completo_2.png](docs/capturas_e2/recorrido_completo_2.png) ![recorrido_completo_3.png](docs/capturas_e2/recorrido_completo_3.png) ![recorrido_completo_4.png](docs/capturas_e2/recorrido_completo_4.png) ![recorrido_completo_5.png](docs/capturas_e2/recorrido_completo_5.png) |
| **Girar con el formulario a medias**                                        | Al girar no se pierde nada de lo que había rellenado                                                                          | ✅ OK              | En la ficha del bar el botón «Escribir reseña» se quedaba fuera de la pantalla en horizontal; le añadí `verticalScroll`                                                                             | ![giro_pantalla_1.png](docs/capturas_e2/giro_pantalla_1.png)![giro_pantalla_2_horizontal.png](docs/capturas_e2/giro_pantalla_2_horizontal.png)                                                                                                                                                                                                                     |
| **Cerrar y volver a abrir la app**                                          | Se mantienen el nombre, el progreso y los favoritos                                                                           | ✅ OK              | El diálogo del logro volvía a salir cada vez que entraba; ahora guardo en las preferencias que ya se ha mostrado                                                                                    | ![guardar_1.png](docs/capturas_e2/guardar_1.png)  ![guardar_2.png](docs/capturas_e2/guardar_2.png)                                                                                                                                                                                                                                                                 |
| **Intents implícitos** (emulador con Google Play)                           | Llamar abre el marcador, Web el navegador, Cómo llegar Maps y Compartir el selector de apps                                   | ✅ OK              | Tuve que declarar los `<queries>` en el manifiesto, porque sin ellos desde Android 11 `resolveActivity()` no encuentra las apps                                                                     | ![intent_implicito:1.png](docs/capturas_e2/intent_implicito_1.png) ![intent_implicito:2.png](docs/capturas_e2/intent_implicito_2.png) ![intent_implicito:3.png](docs/capturas_e2/intent_implicito_3.png)  ![intent_implicito:4.png](docs/capturas_e2/intent_implicito_4.png) ![intent_implicito:5.png](docs/capturas_e2/intent_implicito_5.png)                    |
| **Modo avión**                                                              | Sale «sin conexión», el aviso, y el botón Web está desactivado                                                                | ✅ OK              | La app se cerraba al abrirla porque comprobaba la conexión antes del `onCreate`; ahora lo hago en `onResume`                                                                                        | ![modo_avion_1.png](docs/capturas_e2/modo_avion_1.png)                                                                                                                                                                                                                                                                                                             |
| **Notificaciones** (activadas / desactivadas, permiso concedido / denegado) | Con el permiso y el switch activado llega la notificación. Si deniego el permiso, el switch vuelve a apagarse y sale un Toast | ✅ OK              | Si se quita el permiso desde los ajustes del móvil, al volver el switch sale apagado                                                                                                                | ![notificaciones_1.png](docs/capturas_e2/notificaciones_1.png) ![notificaciones_2.png](docs/capturas_e2/notificaciones_2.png) ![notificaciones_3.png](docs/capturas_e2/notificaciones_3.png) ![notificaciones_4.png](docs/capturas_e2/notificaciones_4.png)                                                                                                        |

### 5. Pruebas de la Entrega 3

| Prueba                                                               | Resultado esperado                                                                                                  | Resultado obtenido | Corrección aplicada                                                                                                                                                                                                                                       | Captura                                                                                                                                       |
|:---------------------------------------------------------------------|:--------------------------------------------------------------------------------------------------------------------|:-------------------|:----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|:----------------------------------------------------------------------------------------------------------------------------------------------|
| **1. Primera ejecución** (app recién instalada)                      | Se cargan los 8 bares desde `bares.json` y los 4 logros sin conseguir                                               | ✅ OK              | Compruebo con `count(*)` si las tablas están vacías antes de insertar, para no duplicar los datos cada vez que se abre la app                                                                                                                             | ![Primera ejecución](docs/capturas_e3/prueba_primera_ejecucion.png)                                                                           |
| **2. Publicar, editar y borrar reseñas**                             | La puntuación media, el progreso y Mis reseñas se actualizan solos                                                  | ✅ OK              | Al editar, si giraba la pantalla se volvían a cargar los datos de la BD y se perdía lo que había cambiado; lo arreglé con un booleano `cargada` en `rememberSaveable`. Las etiquetas se guardaban como ids de recurso (números) y las cambié por el texto | ![Publicar](docs/capturas_e3/prueba_publicar.png) ![Editar](docs/capturas_e3/prueba_editar.png) ![Borrar](docs/capturas_e3/prueba_borrar.png) |
| **3. Filtrar Mis reseñas**                                           | Al elegir un bar solo salen sus reseñas, y con «Todos los bares» vuelven todas                                      | ✅ OK              | Si un bar no tiene reseñas sale un mensaje distinto al de no tener ninguna reseña                                                                                                                                                                         | ![Filtro](docs/capturas_e3/prueba_filtro.png)                                                                                                 |
| **4. Cerrar la app y volver a abrirla**                              | Las reseñas, los favoritos y los logros siguen ahí                                                                  | ✅ OK              | Ninguna, al estar en Room se mantiene todo                                                                                                                                                                                                                | ![Reabrir](docs/capturas_e3/prueba_reabrir.png)                                                                                               |
| **5. Desbloquear cada logro**                                        | Sale el diálogo «¡Logro conseguido!» y en Mis logros aparece con su fecha                                           | ✅ OK              | El diálogo no mostraba el nombre del logro porque la función que saca los textos no devolvía nada; la corregí para que devuelva el nombre y la descripción                                                                                                | ![Logro](docs/capturas_e3/prueba_logro.png) ![Mis logros](docs/capturas_e3/logros.png)                                                        |
| **6. Database Inspector**                                            | Las tablas `Bar`, `Resenia` y `Logro` tienen los datos que se ven en la app                                         | ✅ OK              | Ninguna                                                                                                                                                                                                                                                   | ![Database Inspector](docs/capturas_e3/db_resenia.png)                                                                                        |
| **7. Probar recordatorio** (notificaciones activadas y desactivadas) | Activadas: llega «Te quedan N bares de la ruta. ¡Ánimo!». Desactivadas: el botón sale deshabilitado y no llega nada | ✅ OK              | Ninguna. Con las notificaciones apagadas el botón está deshabilitado para que no parezca que no hace nada                                                                                                                                                 | ![Recordatorio](docs/capturas_e3/recordatorio.png) ![Sin notificaciones](docs/capturas_e3/prueba_recordatorio_desactivado.png)                |

---

## Análisis con Layout Inspector

Usé el **Layout Inspector** de Android Studio para ver el árbol de componentes de Jetpack Compose.

**Problema de diseño que encontré y arreglé:**
Al subir el tamaño de la fuente del sistema, las filas con varios elementos (como la de los `RadioButton` del tamaño) se desbordaban y se salían de la pantalla. Lo solucioné cambiando esas filas por `FlowRow`, que baja los elementos a la línea siguiente cuando no caben.

![Layout Inspector](docs/capturas/prueba_layout_inspector.png)

---

## Limitaciones conocidas

**Solucionadas en la Entrega 2:**
- ~~El estado de la pantalla no se conservaba al girar o al cambiar el idioma o el tema.~~ Ahora el formulario usa `rememberSaveable`.
- ~~Los favoritos y las reseñas solo se guardaban mientras la app estaba abierta.~~ Ahora se guardan con SharedPreferences.

**Solucionadas en la Entrega 3:**
- ~~El catálogo de bares estaba en `string-array`.~~ Ahora los bares se cargan de `bares.json` a la base de datos.
- ~~Solo guardaba que un bar estaba reseñado, no la reseña.~~ Ahora se guardan todas las reseñas completas en Room y se ven en la ficha y en Mis reseñas.
- ~~La ruta se generaba con un bucle dentro de una `Column`.~~ Ahora es una `LazyColumn`.

**Siguen pendientes:**
- Las etiquetas se guardan como texto en el idioma que tenía el móvil al publicar. Si publicas en español y luego editas con el móvil en inglés, las etiquetas no se marcan en el formulario.
- El descuento de estudiante no se guarda en la base de datos; al editar se deduce comparando el precio final con el precio sin descuento.
- El recordatorio no salta a una hora fija: Android decide cuándo lanzarlo dentro de cada día para ahorrar batería.
- Al editar una reseña, el título de la pantalla sigue siendo «Nueva reseña».

---

## Ayudas externas utilizadas

- **Asistentes de IA:** Gemini y Claude
- **Documentación y recursos** de Android, Kotlin y Compose encontrados en Internet (Android Developers).
- **Imágenes** (banner e iconos): generadas con ChatGPT. Los iconos de corazones o estrellas son de internet, con licencia libre.

---
*Desarrollado por David Nicolás Sánchez - dnsdev*
