# GastroVote - David Nicolás Sánchez

**Opción elegida:** Kotlin con Jetpack Compose

## Descripción de la app

GastroVote es una app Android para seguir las rutas de la tapa de la Región de Murcia. En la primera entrega era una sola pantalla donde elegías un bar, veías su tapa y escribías una reseña. En esta segunda entrega la app ya tiene varias pantallas: una ruta con todos los bares, la ficha de cada bar desde la que puedes llamar, abrir la web, ver cómo llegar o compartir, y una pantalla aparte para escribir la reseña. Además, ahora la app recuerda tu nombre, tu progreso y tus favoritos aunque la cierres, y te avisa con notificaciones.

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

**Siguen pendientes:**
- El catálogo de bares sigue en `string-array`; todavía no hay base de datos.
- Solo guardo que un bar está reseñado, no el texto de la reseña. Si sales de la ficha y vuelves a entrar más tarde, ya no aparece tu reseña.
- La lista de la ruta se genera con un bucle dentro de una `Column`; en la E3 se cambiará por una `LazyColumn`.

---

## Ayudas externas utilizadas

- **Asistentes de IA:** Gemini y Claude
- **Documentación y recursos** de Android, Kotlin y Compose encontrados en Internet (Android Developers).
- **Imágenes** (banner e iconos): generadas con ChatGPT. Los iconos de corazones o estrellas son de internet, con licencia libre.

---
*Desarrollado por David Nicolás Sánchez - dnsdev*
