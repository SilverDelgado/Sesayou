# Proyecto base · Práctica P2.2

Este paquete contiene la **aplicación completa y funcionando**: la interfaz y
la capa de datos están escritas y comentadas. En P2.2 no se implementa nada: se
lee el código, se ejecuta y se comprueba con evidencias propias por qué esta
aplicación es insegura. La interfaz se estudia en la sesión 2.5 y se trabaja en
la práctica P2.3.

Para leer el código en orden, empieza por `GUIA_DEL_CODIGO.md`.

## Cómo montar el proyecto

1. Crea un proyecto en Android Studio con la plantilla **Empty Activity** y
   **exactamente** estos valores:

       Name                          AppBase
       Package name                  es.uma.seguridad.appbase
       Language                      Kotlin
       Build configuration language  Kotlin DSL  (build.gradle.kts)
       Minimum SDK                   API 26

   No son opcionales: los ficheros de este paquete declaran
   `package es.uma.seguridad.appbase`, y `MainActivity.kt` usa el tema
   `AppBaseTheme`, que Android Studio genera a partir del nombre del proyecto.
   Con otro nombre o otro paquete habría que renombrarlos en todos los ficheros.

2. Copia los ficheros dentro de `app/src/main/java/es/uma/seguridad/appbase/`,
   respetando las carpetas, hasta que quede así:

       app/src/main/java/es/uma/seguridad/appbase/
       ├── MainActivity.kt      SUSTITUYE al que generó la plantilla
       ├── VistaModelo.kt
       ├── modelo/
       │   └── Modelo.kt
       ├── datos/
       │   ├── ApiServicio.kt
       │   ├── BaseDatos.kt
       │   ├── Repositorio.kt
       │   └── SesionLocal.kt
       └── ui/
           ├── Navegacion.kt
           ├── PantallaLista.kt
           ├── PantallaLogin.kt
           └── theme/           ya existe: NO la toques

   `LEEME.md`, `GUIA_DEL_CODIGO.md` y `dependencias.md` son documentación, no
   código: no van dentro de `java/`.

   **Sustituir un fichero se hace así: abrirlo, `Ctrl+A`, y pegar encima.**
   Nunca colocando el cursor y pegando debajo, porque la línea `package` y los
   `import` tienen que venir del fichero nuevo. `MainActivity.kt` es el caso
   peligroso: si el de la plantilla se queda arriba, acaban dos clases
   `MainActivity` en el mismo fichero y salen veinte errores que no se
   entienden, ninguno de los cuales señala la causa. La misma precaución vale
   para cualquier cambio posterior: si una constante como `BASE_URL` termina
   declarada dos veces, el proyecto compila igual y la aplicación usa la que
   no esperabas.

3. Añade las dependencias y los permisos indicados en `dependencias.md`,
   empezando por la comprobación de la versión de Kotlin que explica ese
   fichero.
4. Sincroniza Gradle y ejecuta.

## Qué debe pasar al ejecutar

La aplicación arranca, muestra la pantalla de acceso y, con el backend en
marcha, deja entrar con cualquiera de los usuarios de prueba y muestra el
listado. Si eso ocurre, el montaje está bien.

Si no conecta, repasa dos cosas antes que nada: que el backend esté arrancado y
que la dirección de `ClienteRed.BASE_URL` sea la de tu entorno (`10.0.2.2` desde
el emulador).

Si aun así no conecta, hay una ruta alternativa que funciona siempre, porque no
usa la red virtual del emulador. En un terminal del ordenador:

    adb reverse tcp:8080 tcp:8080

y en `ApiServicio.kt`, **cambiando** la constante que ya existe dentro de
`ClienteRed` (no añadiendo una segunda):

    const val BASE_URL = "http://localhost:8080/"

El tráfico pasa entonces por el canal de adb, el mismo que usas para `logcat`, y
evita a la vez la red virtual del emulador y el cortafuegos del ordenador. Vale
igual con un teléfono físico por USB. Para P2.2 es una ruta válida y no cambia
nada de lo que hay que observar; deshazla antes de P3.2, donde se intercepta el
tráfico con un proxy y los proxys excluyen `localhost`.

## Estructura

    modelo/Modelo.kt            Clases de datos y estados
    datos/SesionLocal.kt        Preferencias: el token, en claro
    datos/BaseDatos.kt          Room: la copia local, sin cifrar
    datos/ApiServicio.kt        Retrofit: llamadas y cliente HTTP
    datos/Repositorio.kt        Une las tres piezas, con corrutinas
    VistaModelo.kt              Estado de las pantallas
    ui/PantallaLogin.kt         Interfaz de acceso
    ui/PantallaLista.kt         Interfaz del listado
    ui/Navegacion.kt            Navegación entre pantallas
    MainActivity.kt             Punto de entrada y construcción de dependencias

## Advertencia

La aplicación que se construye en P2.2 es **deliberadamente insegura**: guarda
credenciales en claro, registra datos sensibles y se comunica por HTTP. Es el
punto de partida del Bloque III, donde se corregirá cada uno de esos puntos.
