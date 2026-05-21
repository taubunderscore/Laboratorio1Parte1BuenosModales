plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    // Agregá esta línea para activar el plugin del compilador de Compose
    id("org.jetbrains.kotlin.plugin.compose") version "2.0.0" // O la versión exacta de Kotlin 2.x que estés usando
}

android {
    namespace = "com.catedra.opcionb"
    compileSdk = 36

    buildFeatures {
        compose = true
    }


    buildFeatures{
        viewBinding=true
    }
    defaultConfig {
        applicationId = "com.catedra.opcionb"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
}

dependencies {
    // Jetpack Compose
    val composeBom = platform("androidx.compose:compose-bom:2024.02.02") // Podés usar una versión del 2026 estable
    implementation(composeBom)
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3") // Material 3 como pide el PDF

    // Para manejar estados con actividades
    implementation("androidx.activity:activity-compose:1.8.2")
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation("androidx.activity:activity-ktx:1.9.3")  // ← versión fija, no 1.13.0
    implementation(libs.androidx.constraintlayout)
    // Quitá esta línea, no la necesitás con viewBinding:
    // implementation(libs.androidx.databinding.runtime)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}