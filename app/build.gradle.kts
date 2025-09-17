plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    // Required since Kotlin 2.0 for Jetpack Compose
    id("org.jetbrains.kotlin.plugin.compose") version "2.0.0"
}

android {
    namespace = "com.example.traveltrip"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.traveltrip"
        compileSdk = 36
        targetSdk = 36
        minSdk = 24

    }

    buildFeatures {
        compose = true
    }

    // ✅ Fix JVM version mismatch (Kotlin 2.0 requires this)
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlin {
        jvmToolchain(17) // or 21 if your JDK is 21
    }
}

dependencies {
    implementation("androidx.compose.material3:material3:1.2.0-alpha02")
// or latest
    implementation("androidx.compose.material:material-icons-extended:1.5.0")
// for Icons.Filled.*
    // Core
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.6.2")
    implementation("androidx.activity:activity-compose:1.8.2")

    // Jetpack Compose
    implementation("androidx.compose.ui:ui:1.6.0")
    implementation("androidx.compose.ui:ui-tooling-preview:1.6.0")
    implementation("androidx.compose.material3:material3:1.2.0")

    // Navigation for Compose
    implementation("androidx.navigation:navigation-compose:2.7.6")

    // Retrofit + GSON
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")

    // DataStore for saving JWT token
    implementation("androidx.datastore:datastore-preferences:1.0.0")

    // Lifecycle ViewModel + Compose integration
    implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.6.2")

    // Coroutines
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")
    implementation(libs.androidx.compose.animation.core.lint)

    // Debugging tools
    debugImplementation("androidx.compose.ui:ui-tooling:1.6.0")
    debugImplementation("androidx.compose.ui:ui-test-manifest:1.6.0")
}
