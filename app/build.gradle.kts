import java.io.FileInputStream
import java.io.File
import java.util.Properties

// P3.3 paso 1: la contraseña de la firma no va aquí, va en claves.properties
// (en la raíz y fuera de git)
val ficheroClaves = providers.environmentVariable("SESAYOU_SIGNING_PROPERTIES").orNull
    ?.let { File(it) } ?: rootProject.file("claves.properties")
val propsClaves = Properties().apply {
    if (ficheroClaves.exists()) FileInputStream(ficheroClaves).use { load(it) }
}

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    id("com.google.devtools.ksp") version "2.2.10-2.0.2"
    kotlin("plugin.serialization") version "2.2.10"
}

android {
    namespace = "es.uma.seguridad.appbase"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "es.uma.seguridad.appbase"
        minSdk = 26
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildFeatures {
        buildConfig = true            // hace falta en el paso 5b (BuildConfig.DEBUG)
    }

    signingConfigs {
        create("publicacion") {
            val rutaAlmacen = File(propsClaves.getProperty("almacen") ?: "claves-practica.jks")
            storeFile = if (rutaAlmacen.isAbsolute) rutaAlmacen else File(ficheroClaves.parentFile, rutaAlmacen.path)
            storePassword = propsClaves.getProperty("clave_almacen")
            keyAlias = propsClaves.getProperty("alias")
            keyPassword = propsClaves.getProperty("clave_alias")
        }
    }

    buildTypes {
        release {
            signingConfig = signingConfigs.getByName("publicacion")

            // P3.3 paso 6: reducción y ofuscación para TODA la aplicación.
            // Se quita packageScope, que la limitaba a androidx/kotlin y dejaba
            // nuestro código sin tocar. Reglas propias en src/main/keepRules/.
            optimization {
                enable = true
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.room.runtime)
    implementation(libs.room.ktx)
    ksp(libs.room.compiler)
    implementation(libs.retrofit)
    implementation(libs.retrofit.kotlinx)
    implementation(libs.okhttp.logging)
    implementation(libs.kotlinx.serialization)
    implementation(libs.lifecycle.viewmodel.compose)
    implementation(libs.navigation.compose)
    implementation(libs.biometric)
    implementation(libs.fragment.ktx)
    testImplementation(libs.junit)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)
}
