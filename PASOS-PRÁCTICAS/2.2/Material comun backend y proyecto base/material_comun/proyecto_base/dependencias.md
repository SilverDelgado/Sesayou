# Dependencias a añadir

## Antes de copiar nada: dos comprobaciones

Esta lista se ha probado con **Kotlin 2.2.10** y **AGP 9**, que es lo que genera
Android Studio en el momento de escribir esto. Dos de los valores dependen de
esas versiones, así que lo primero es mirar cuáles tiene tu proyecto. Abre
`gradle/libs.versions.toml`, sección `[versions]`, y busca estas dos líneas:

    kotlin = "..."
    agp = "..."

### Si tu Kotlin no es 2.2.10

Hay que ajustar exactamente dos valores, y **los dos viven en
`app/build.gradle.kts`, no en el catálogo**:

| Valor | Dónde está | Qué poner |
|---|---|---|
| Plugin de serialización | `app/build.gradle.kts`, bloque `plugins` | **El mismo número** que tu Kotlin |
| KSP | `app/build.gradle.kts`, bloque `plugins` | Una versión de dos partes, `<tu Kotlin>-<build de KSP>`, que debe **empezar por tu número de Kotlin**. La correspondencia está en `github.com/google/ksp/releases` |

Si no encajan, Gradle falla antes de compilar con un mensaje que nombra las dos
versiones en conflicto, así que el error es fácil de reconocer.

### Si tu AGP es 8.x

Con AGP 9, Android Studio aplica Kotlin por su cuenta (lo llaman *built-in
Kotlin*) y el bloque `plugins` del proyecto generado tiene sólo dos alias:
`android-application` y `kotlin-compose`. Con AGP 8 hay un tercero,
`kotlin-android`. **No añadas ni quites ninguno**: deja los que traiga tu
proyecto y limítate a añadir las dos líneas nuevas.

## En `gradle/libs.versions.toml`, sección `[versions]`

    room = "2.8.5"
    retrofit = "2.11.0"
    okhttp = "4.12.0"
    serializacion = "1.11.0"
    lifecycle = "2.8.7"
    navigation = "2.10.2"

Ojo: `serializacion` es la **biblioteca** que lee y escribe JSON, de la serie
1.x. No tiene nada que ver con el **plugin** de serialización del bloque
`plugins`, que lleva el número de Kotlin. Mismo nombre, dos cosas distintas.

## En `[libraries]`

    room-runtime = { module = "androidx.room:room-runtime", version.ref = "room" }
    room-ktx = { module = "androidx.room:room-ktx", version.ref = "room" }
    room-compiler = { module = "androidx.room:room-compiler", version.ref = "room" }
    retrofit = { module = "com.squareup.retrofit2:retrofit", version.ref = "retrofit" }
    retrofit-kotlinx = { module = "com.jakewharton.retrofit:retrofit2-kotlinx-serialization-converter", version = "1.0.0" }
    okhttp-logging = { module = "com.squareup.okhttp3:logging-interceptor", version.ref = "okhttp" }
    kotlinx-serialization = { module = "org.jetbrains.kotlinx:kotlinx-serialization-json", version.ref = "serializacion" }
    lifecycle-viewmodel-compose = { module = "androidx.lifecycle:lifecycle-viewmodel-compose", version.ref = "lifecycle" }
    navigation-compose = { module = "androidx.navigation:navigation-compose", version.ref = "navigation" }

## En `app/build.gradle.kts`, bloque `plugins`

Añade estas dos líneas **debajo** de los `alias(...)` que ya estén ahí, sin
tocarlos. Son las dos que dependen de tu versión de Kotlin:

    id("com.google.devtools.ksp") version "2.2.10-2.0.2"
    kotlin("plugin.serialization") version "2.2.10"

El bloque queda así (con AGP 9; con AGP 8 habrá además `kotlin-android`):

    plugins {
        alias(libs.plugins.android.application)
        alias(libs.plugins.kotlin.compose)
        id("com.google.devtools.ksp") version "2.2.10-2.0.2"
        kotlin("plugin.serialization") version "2.2.10"
    }

## En `app/build.gradle.kts`, bloque `dependencies`

    implementation(libs.room.runtime)
    implementation(libs.room.ktx)
    ksp(libs.room.compiler)
    implementation(libs.retrofit)
    implementation(libs.retrofit.kotlinx)
    implementation(libs.okhttp.logging)
    implementation(libs.kotlinx.serialization)
    implementation(libs.lifecycle.viewmodel.compose)
    implementation(libs.navigation.compose)

## En `gradle.properties`

Este fichero está en la **raíz** del proyecto, al lado de `settings.gradle.kts`,
no dentro de `app/`. Añade al final una línea:

    android.disallowKotlinSourceSets=false

Sin ella, con AGP 9, la compilación se detiene con este mensaje:

    Using kotlin.sourceSets DSL to add Kotlin sources is not allowed with
    built-in Kotlin.
    Kotlin source set 'debug' contains: [...\build\generated\ksp\debug\kotlin,
                                         ...\build\generated\ksp\debug\java]

El apartado final explica por qué, y por qué el error no aparece al sincronizar
sino al ejecutar.

## En `AndroidManifest.xml`

El permiso es una línea nueva. El tráfico en claro **no**: es un atributo y va
dentro de la etiqueta `<application>`, entre los que ya hay. Antes:

    <manifest xmlns:android="http://schemas.android.com/apk/res/android">

        <application
            android:allowBackup="true"
            android:label="AppBase"
            android:theme="@style/Theme.AppBase">

Después:

    <manifest xmlns:android="http://schemas.android.com/apk/res/android">

        <uses-permission android:name="android.permission.INTERNET" />

        <application
            android:allowBackup="true"
            android:label="AppBase"
            android:theme="@style/Theme.AppBase"
            android:usesCleartextTraffic="true">

Fíjate en que el `>` se desplaza al final del atributo nuevo. Si pegas
`usesCleartextTraffic` como una línea suelta entre etiquetas, el proyecto no
compila.

> Ese atributo es exactamente lo que se eliminará en la práctica P3.2.
> Consérvalo por ahora y anota que lo has puesto: forma parte del ejercicio.

## Por qué estas versiones y no otras

**Room** es la que menos margen tiene: el soporte de KSP2 llegó en Room 2.7.0,
así que una versión anterior no compila con las versiones recientes de Kotlin,
que ya usan KSP2. Si al sincronizar aparecen errores del procesador de
anotaciones de Room, la causa es casi siempre ésa.

**KSP** es la que más cuidado pide, porque depende de tres cosas a la vez: de
Kotlin, de AGP y de sí misma. Una versión de KSP anterior a la de esta lista
falla en el sync con un mensaje que no se entiende:

    Cannot invoke "com.android.build.gradle.api.BaseVariant.getSourceSets()"
    because the return value of "...getAndroidVariant()" is null

Significa que ese KSP usa una API de AGP que AGP 9 ya no ofrece. Se arregla
poniendo la versión de KSP de esta lista, no tocando el manifiesto ni las
librerías.

**La línea de `gradle.properties`** cierra el segundo desencuentro entre los
mismos dos. Room no se escribe a mano: KSP lee las anotaciones `@Entity` y
`@Dao` y genera código Kotlin en `build/generated/ksp/`, que luego tiene que
declarar para que se compile junto al nuestro. Lo declara por la vía de Kotlin,
`kotlin.sourceSets`, y AGP 9 reserva esa vía para sí mismo: ahora aplica Kotlin
por su cuenta y exige que las carpetas de fuentes se registren en
`android.sourceSets`. La línea desactiva esa exigencia mientras KSP se adapta.
Es el interruptor que propone Google, no un apaño: el código que genera Room es
el mismo con la línea y sin ella.

Este error aparece al **ejecutar**, no al sincronizar, porque la comprobación
corre cuando Gradle configura los task de compilación. Un sync correcto no
garantiza que la siguiente ejecución lo esté.

Las demás admiten más juego: si Gradle resuelve una versión más alta porque otra
dependencia la arrastra, no pasa nada.
