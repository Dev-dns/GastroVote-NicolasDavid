# GastroVote - David Nicolás Sánchez

**Opción elegida:** Kotlin con Jetpack Compose

## Descripción de la app

GastroVote es una app Android para seguir las rutas de la tapa de la Región de Murcia. El usuario elige un bar de la ruta, consulta la ficha de su tapa (descripción, precio y puntuación media) y escribe una reseña con puntuación, tamaño de la ración, etiquetas, comentario y descuento de estudiante. Al publicarla, la app calcula el precio final y muestra el progreso de la ruta.

He personalizado la app a mi gusto añadiendo nuevos recursos como el icono de la app, banner, y los estilos, que siguen la paleta de colores de las imágenes

---

## Entrega 1 - UT2

### Lo implementado

- **Cabecera:** banner, título «GastroVote» y subtítulo «Ruta de la tapa».
- **Selector de bar:** botones ◀ ▶ que recorren los 8 bares de forma circular, con el nombre y la posición («Bar 1 de 8»).
- **Ficha del bar:** tarjeta con tapa, descripción, precio base, puntuación media con estrellas y corazón de favorito (cada bar recuerda su estado mientras la app está abierta).
- **Formulario de reseña:** tamaño (Tapa / Media ración / Ración), puntuación con estrellas y texto de opinión, calidad-precio (barra de 0 a 10), etiquetas (Vegetariana, Sin gluten, Picante), «Me gusta», descuento de estudiante y comentario de hasta 200 caracteres.
- **Botón «Publicar reseña»:** válida que haya puntuación, calcula el precio según el tamaño y el descuento, y escribe un resumen completo con un Toast de confirmación.
- **Botón «Limpiar»:** diálogo de confirmación y restauración del formulario sin tocar el bar elegido ni el progreso.
- **Progreso de la ruta:** barra y texto «Ruta: N de 8 bares», sin contar dos veces el mismo bar.
- **Recursos:** textos en español e inglés, catálogo en `string-array`, modo oscuro y estilos reutilizables (`TituloSeccion`, `EtiquetaCampo`, `BotonPrincipal`, `BotonSecundario`).
- **Estructura de ficheros nueva implementada:** Tras terminar la primera version, decidí refactorizarlo para cumplir objetivos como la de funciones pequeñas, pero también para tener un código más limpio, quizás fue una mala idea por la cantidad de trabajo que se realizó, pero las cosas hay que realizarlas de la mejor forma posible, también pensando de cara a futuras entregas
  - `MainActivity.kt`: la actividad y `PantallaResenia`, que guarda todo el estado de la pantalla y decide qué hacer ante cada evento (publicar, limpiar, favoritos...). Aquí está también `construirResumen`, que crea el texto del resumen.
  - `ui/resenia/`: las secciones de la pantalla como composables propios: `ElegirBar.kt` (selector y ficha del bar), `CabeceraResumen.kt` (cabecera, resumen y barra de progreso), `FormularioResenia.kt` (tamaño, puntuación, calidad-precio, etiquetas, «Me gusta», descuento, comentario y botones) y `Dialogos.kt` (confirmación de «Limpiar» y logro).
  - `ui/components/Estilos.kt`: estilos reutilizables (`TituloSeccion`, `EtiquetaCampo`, `BotonPrincipal`, `BotonSecundario`).
  - `ui/theme/`: colores, tipografía y tema claro/oscuro.
  - `model/`: datos del catálogo (`Bar`, `crearListaBares`) y el enum `TamanioTapa`.
  - `logic/`: reglas de negocio sin interfaz (`calcularPrecio`).

Los composables de sección **no guardan estado**: reciben el valor que deben mostrar y avisan con una lambda (`onXxxChange`) cuando el usuario cambia algo, y es `PantallaResenia` quien lo guarda. Así cada pieza se entiende y se prueba por separado.

### Ampliaciones opcionales

- **Contador de caracteres del comentario** («120/200»), que se actualiza mientras se escribe.
- **Logro «Crítico gastronómico»:** al reseñar el tercer bar distinto aparece un diálogo que anuncia el logro.

### Capturas

Capturas de la aplicación ejecutándose en **modo vertical, tema oscuro e idioma inglés**:

|                           Pantalla principal (Dark/EN)                           |                 Formulario y resumen (Claro/EN)                  |
|:--------------------------------------------------------------------------------:|:----------------------------------------------------------------:|
| ![Pantalla Principal Dark English](docs/capturas/pantalla_principal_dark_en.png) | ![Formulario y Resumen](docs/capturas/form_resumen_claro_en.png) |


---

## Pruebas (RA2.g)

Se ha comprobado el funcionamiento de la app en las siguientes condiciones.

### 1. Pruebas de interfaz y accesibilidad

| Prueba                                               | Resultado esperado                                                          | Resultado obtenido | Corrección aplicada                                                                                                         | Captura                                                                                                                                     |
|:-----------------------------------------------------|:----------------------------------------------------------------------------|:-------------------|:----------------------------------------------------------------------------------------------------------------------------|:--------------------------------------------------------------------------------------------------------------------------------------------|
| **Tamaño de pantalla** (Small Phone y Medium Tablet) | Se ve todo el contenido y el `verticalScroll` permite llegar hasta el final | ✅ OK              | No fue necesaria                                                                                                            | ![Small Phone](docs/capturas/pantalla_small_phone.png) ![Medium Tablet](docs/capturas/pantalla_medium_tablet.png)                           |
| **Temas** (claro y oscuro)                           | Los textos se leen bien con buen contraste en ambos temas                   | ✅ OK              | He diseñado una nueva paleta de colores y los he ido combinando para que se pueda leer bien todo tanto en oscuro como claro | ![Modo oscuro](docs/capturas/pantalla_principal_dark_en.png) ![Modo claro](docs/capturas/pantalla_princiapal_modo_claro.png)                |
| **Idiomas** (español e inglés)                       | Todos los textos se traducen y no hay desbordamientos                       | ✅ OK              | Utilizado los string resources y los archivos de strings.xml tanto español como ingles para asegurar la correcta traduccion | ![Inglés - claro](docs/capturas/pantalla_princiapal_modo_claro.png) ![Español - claro](docs/capturas/pantalla_princiapal_espania_claro.png) |
| **Fuente del sistema al máximo**                     | Los textos no se cortan y el scroll permite ver todo                        | ✅ OK              | Las filas de los `RadioButton` y de las etiquetas se desbordaban; se sustituyeron por `FlowRow`                             | ![Fuente al máximo](docs/capturas/prueba_texto_grande.png)                                                                                  |

### 2. Casos límite

| Prueba                             | Resultado esperado                                                  | Resultado obtenido | Corrección aplicada                                                                                         | Captura                                                                                               |
|:-----------------------------------|:--------------------------------------------------------------------|:-------------------|:------------------------------------------------------------------------------------------------------------|:------------------------------------------------------------------------------------------------------|
| **Navegación circular**            | ◀ en el bar 1 pasa al bar 8, y ▶ en el bar 8 pasa al bar 1          | ✅ OK              | Me aseguro si el indice es menor o mayor que el numero total para volver al primero o al ultimo de la lista | ![Bar 1](docs/capturas/prueba_mayor_que_bar_1.png) ![Bar 8](docs/capturas/prueba_menor_que_bar_8.png) |
| **Publicar sin estrellas**         | No se publica y aparece el Toast «Puntúa la tapa antes de publicar» | ✅ OK              | Se comprueba que hay estrellas seleccionadas para poder publicar la reseña                                  | ![Sin puntuar](docs/capturas/prueba_valorar_sin_estrella.png)                                         |
| **Reseñar dos veces el mismo bar** | La barra de progreso no avanza la segunda vez                       | ✅ OK              | Utilizo un array para verificar si los bares han sido reseñados, en ese caso no se suma su reseña           | ![Varias veces](docs/capturas/prueba_valorar_bar_varias_veces.png)                                    |
| **Cancelar el diálogo de Limpiar** | Los datos del formulario se mantienen intactos                      | ✅ OK              | Aparece el dialogo, si se pulsa cancelar se quita el dialogo y no se ejecuta nada                           | ![Diálogo limpiar](docs/capturas/prueba_dialogo_limpiar.png)                                          |

### 3. Cálculo del precio

Bar de prueba: **Taberna La Marinera** (Marinera, precio base 2,50 €).

| Tamaño            | Descuento de estudiante | Resultado esperado | Resultado obtenido | Corrección aplicada | Captura                                                                          |
|:------------------|:-----------------------:|:------------------:|:------------------:|:--------------------|:---------------------------------------------------------------------------------|
| Tapa (×1)         |           No            |       2,50 €       |       ✅ OK        | Ninguna             | ![Tapa sin descuento](docs/capturas/precio_tapa_sin_descuento.png)               |
| Tapa (×1)         |           Sí            |       2,25 €       |       ✅ OK        | Ninguna             | ![Tapa con descuento](docs/capturas/precio_tapa_con_descuento.png)               |
| Media ración (×2) |           No            |       5,00 €       |       ✅ OK        | Ninguna             | ![Media sin descuento](docs/capturas/precio_media_sin_descuento.png)             |
| Media ración (×2) |           Sí            |       4,50 €       |       ✅ OK        | Ninguna             | ![Media con descuento](docs/capturas/prueba_calculo_estudiante_media_racion.png) |
| Ración (×3)       |           No            |       7,50 €       |       ✅ OK        | Ninguna             | ![Ración sin descuento](docs/capturas/precio_racion_sin_descuento.png)           |
| Ración (×3)       |           Sí            |       6,75 €       |       ✅ OK        | Ninguna             | ![Ración con descuento](docs/capturas/precio_racion_con_descuento.png)           |

---

## Análisis con Layout Inspector

Se utilizó el **Layout Inspector** de Android Studio para analizar el árbol de componentes de Jetpack Compose.

**Problema de diseño localizado y solucionado:**
Al subir el tamaño de la fuente del sistema, las filas con varios elementos (como la de los `RadioButton` de tamaño) se desbordaban y se salían de la pantalla. Se solucionó sustituyendo esas filas por `FlowRow`, que baja los elementos a la línea siguiente cuando no caben.


![Layout Inspector](docs/capturas/prueba_layout_inspector.png)

---

## Limitaciones conocidas

- El estado de la pantalla (reseña, favoritos y progreso) no se conserva al cambiar el idioma, el tema o el tamaño de fuente, porque la actividad se recrea y se usa `remember` en lugar de `rememberSaveable`.
- Los favoritos y las reseñas solo se guardan mientras la app está abierta (todavía no hay base de datos).

---

## Ayudas externas utilizadas

- **Asistentes de IA:** Gemini y Claude 
- **Documentación y recursos** de Android, Kotlin y Compose encontrados en Internet. (Android Developers)
- **Imágenes** (banner e iconos): generadas con ChatGPT. Los iconos de corazones o estrellas son de internet, licencia libre

---
*Desarrollado por David Nicolás Sánchez - dnsdev*