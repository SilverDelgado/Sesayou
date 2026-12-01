import java.io.FileInputStream
import java.util.Properties

val propsClaves = Properties().apply {
    val fichero = rootProject.file("claves.properties")
    if (fichero.exists()) load(FileInputStream(fichero))
}

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    id("com.google.devtools.ksp") version "2.2.10-2.0.2"
    kotlin("plugin.serialization") version "2.2.10"
}

tasks.register("prepareKotlinBuildScriptModel")

android {
    namespace = "es.uma.seguridad.appbase"
    compileSdk = 37

    defaultConfig {
        applicationId = "es.uma.seguridad.appbase"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildFeatures {
        compose = true
        buildConfig = true
    }

    signingConfigs {
        val almacenProp = propsClaves.getProperty("almacen") ?: "claves-practica.jks"
        val ficheroAlmacen = rootProject.file(almacenProp)
        if (ficheroAlmacen.exists()) {
            create("publicacion") {
                storeFile = ficheroAlmacen
                storePassword = propsClaves.getProperty("clave_almacen")
                keyAlias = propsClaves.getProperty("alias")
                keyPassword = propsClaves.getProperty("clave_alias")
            }
        }
    }

    buildTypes {
        release {
            val almacenProp = propsClaves.getProperty("almacen") ?: "claves-practica.jks"
            if (rootProject.file(almacenProp).exists()) {
                signingConfig = signingConfigs.getByName("publicacion")
            }
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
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
    testImplementation(libs.junit)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)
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
}
