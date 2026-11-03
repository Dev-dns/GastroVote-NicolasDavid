# GastroVote - David Nicolás Sánchez

## Entrega 1 - UT2 - Kotlin con Compose
Tal y como se especifica en los requisitos de entrega, a continuación se muestran las capturas de la aplicación ejecutándose en **modo vertical, en tema oscuro y con el idioma configurado en inglés**:

|                          Pantalla Principal (Dark/EN)                          |                            Formulario y Resumen (Dark/EN)                             |
|:------------------------------------------------------------------------------:|:-------------------------------------------------------------------------------------:|
| ![Pantalla Principal Dark English](docs/capturas/pantalla_principal_dark_en.png) | ![Pantalla Formulario con Resumen Dark English](docs/capturas/form_resumen_dark_en.png) |

---

## Pruebas (RA2.g)

Para asegurar la robustez y accesibilidad de la aplicación, se ha comprobado el correcto funcionamiento bajo las siguientes condiciones especificadas en la rúbrica:

### 1. Pruebas de Interfaz y Accesibilidad

| Condición              | Descripción de la prueba                                                                                                                           | Estado |                                                                     Captura de evidencia                                                                      |
|:-----------------------|:---------------------------------------------------------------------------------------------------------------------------------------------------|:------:|:-------------------------------------------------------------------------------------------------------------------------------------------------------------:|
| **Tamaño de Pantalla** | Ejecución en *Small Phone* y *Medium Tablet*. El `verticalScroll` funciona correctamente en pantallas pequeñas, permitiendo ver todo el contenido. | ✅ OK  |                  ![APP en Small Phone](docs/capturas/pantalla_small_phone.png) ![APP en Medium Tablet](docs/capturas/pantalla_medium_tablet.png)                  |
| **Temas**              | Visualización correcta y contraste adecuado tanto en **Tema Claro** como en **Tema Oscuro**.                                                       | ✅ OK  |       ![Pantalla en Modo Oscuro](docs/capturas/pantalla_principal_dark_en.png) ![Pantalla en Modo Claro](docs/capturas/pantalla_princiapal_modo_claro.png)        |
| **Idiomas**            | Cambio dinámico del sistema entre **Español** e **Inglés**. Los `strings.xml` se aplican correctamente sin desbordamientos de texto.               | ✅ OK  | ![Pantalla en Ingles - Claro](docs/capturas/pantalla_princiapal_modo_claro.png)  ![Pantalla Español - Claro](docs/capturas/pantalla_princiapal_espania_claro.png) |
| **Accesibilidad**      | Tamaño de fuente del sistema al **máximo**. La interfaz se adapta usando `sp` y el scroll permite navegar sin que se corten los textos.            | ✅ OK  |                                             ![Pantalla con fuente al maximo](docs/capturas/prueba_texto_grande.png)                                             |

### 2. Casos Límite (Lógica de Negocio)

| Caso Límite Evaluado       | Comportamiento esperado y obtenido                                                                                                     | Estado |                                                              Captura                                                              |
|:---------------------------|:---------------------------------------------------------------------------------------------------------------------------------------|:------:|:---------------------------------------------------------------------------------------------------------------------------------:|
| **Navegación Circular**    | Al pulsar `<` en el primer bar se pasa al último (8). Al pulsar `>` en el último, se vuelve al primero (1). Funciona correctamente.    | ✅ OK  | ![Prueba Bar posicion 1](docs/capturas/prueba_mayor_que_bar_1.png) ![Prueba Bar posicion 8](docs/capturas/prueba_menor_que_bar_8.png) |
| **Publicar sin estrellas** | Si `estrellaTuResenia == 0`, se bloquea la acción y se muestra el Toast *"Puntúa la tapa antes de publicar"*.                          | ✅ OK  |                            ![Prueba valorar sin puntuar](docs/capturas/prueba_valorar_sin_estrella.png)                             |
| **Cálculos de precio**     | Probado el tamaño (Tapa x1, Media x2, Ración x3) combinado con el switch de Descuento (10%). La matemática del precio final es exacta. | ✅ OK  |                         ![Prueba calcular precio](docs/capturas/prueba_calculo_estudiante_media_racion.png)                         |
| **Reseñar bar repetido**   | Al reseñar un bar que ya tenía reseña, la barra de progreso de la ruta NO avanza. Solo cuenta bares distintos.                         | ✅ OK  |                          ![Prueba reseñar varias veces](docs/capturas/prueba_valorar_bar_varias_veces.png)                          | 
| **Cancelar Limpieza**      | Al pulsar el botón "Limpiar" y luego elegir "Cancelar" en el `AlertDialog`, los datos introducidos se mantienen intactos.              | ✅ OK  |                                 ![Prueba dialogo limpiar](docs/capturas/prueba_dialogo_limpiar.png)                                 |

---

## Funcionalidades Extra
En mi caso he añadido 2 cosas como extras:
- El contador de la ruta que indica los bares que se han ido marcando y reseñando
- El Logro de Critico Gastronomico que al reseñar 3 bares distintos te aparece un dialogo indicandolo


## Análisis con Layout Inspector

Durante el desarrollo, se utilizó el **Layout Inspector** de Android Studio para analizar el árbol de componentes de Jetpack Compose y optimizar la interfaz.

**Problema de diseño localizado y solucionado:**
> *Me he dado cuenta que al subirle el tamaño a la fuente, se desborda y no se ajusta bien por la pantalla, me toca solucionarlo con los row afectados como los de los radio button, solucionado con FlowRow*

![Layout inspector](docs/capturas/prueba_layout_inspector.png)

## Limitaciones Conocidas
Al cambiar por ejemplo de idioma, tema o fuente como no se guardan los datos por no poder guardar el estado ya que se usa remember y no rememberSaveable

## Ayudas externas utilizadas
Gemini AI - Claude
Busqueda de documentacion y recursos de Androdid ,Kotlin y Compose por internet
Las imagenes utilizadas son generadas por ChatGPT


---
*Desarrollado por David Nicolás Sánchez - dnsdev