/*
plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.example.riyadAirs"
    compileSdk = 34   // Recommended stable SDK

    defaultConfig {
        applicationId = "com.example.riyadair"
        minSdk = 30
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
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

    useLibrary("wear-sdk")
    buildFeatures { compose = true }
}

dependencies {
    // Use the Compose BOM to manage versions of Compose libraries.
    implementation(platform(libs.androidx.compose.bom))

    // ------------------------
    // 🔹 Wear OS Compose
    // ------------------------
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.foundation) // Included via wear-compose-foundation
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.wear.tooling.preview)
    implementation(libs.androidx.compose.material) // This is androidx.wear.compose:compose-material

    // Optional: If you intend to use Material 3 components for Wear
    implementation(libs.androidx.wear.compose.material3)

    // ------------------------
    // 🔹 AndroidX Core & Activity
    // ------------------------
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.core.splashscreen)

    // ------------------------
    // 🔹 Wear Services & Horologist
    // ------------------------
    implementation(libs.play.services.wearable)
    implementation(libs.androidx.tiles)
    implementation(libs.androidx.tiles.tooling.preview)
    implementation(libs.androidx.watchface.complications.data.source.ktx)
    implementation(libs.horologist.compose.tools)
    implementation(libs.horologist.tiles)

    // ------------------------
    // 🔹 Coroutines
    // ------------------------
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.7.3")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")

    // ------------------------
    // 🔹 Testing
    // ------------------------
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
}
 */
plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.example.riyadairwatch"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.riyadairwatch"
        minSdk = 30
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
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

    useLibrary("wear-sdk")

    buildFeatures {
        compose = true
    }
}

dependencies {

    // -------------------------------------------------
    // ✅ Jetpack Compose BOM (correct versions together)
    // -------------------------------------------------
    implementation(platform("androidx.compose:compose-bom:2024.12.01"))
    implementation("androidx.wear.compose:compose-material3:1.0.0-alpha23")
    implementation("androidx.compose.material3:material3:1.3.0")
    implementation("androidx.compose.animation:animation:1.7.5")


    //implementation("androidx.wear.compose:compose-material3:1.2.0")
    // Core Compose
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.foundation:foundation")
   implementation("androidx.compose.material:material")
    implementation("androidx.compose.ui:ui-tooling-preview")

    // -------------------------------------------------
    // ✅ Wear OS Compose — ONLY THESE
    // -------------------------------------------------
    implementation("androidx.wear.compose:compose-material:1.4.0")
    implementation("androidx.wear.compose:compose-foundation:1.4.0")
    implementation("androidx.wear.compose:compose-navigation:1.4.0")
    implementation("androidx.wear.compose:compose-ui-tooling:1.4.0")

    // Wear Material3 (optional)
    //implementation("androidx.wear.compose:compose-material3:1.0.0-alpha23")

    // Wear UI Preview
    implementation(libs.androidx.wear.tooling.preview)

    // -------------------------------------------------
    // AndroidX Core
    // -------------------------------------------------
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.core:core-splashscreen:1.0.1")
    implementation(libs.androidx.activity.compose)
    // -------------------------------------------------
    // Wear OS services
    // -------------------------------------------------
    implementation(libs.play.services.wearable)
    implementation(libs.androidx.tiles)
    implementation(libs.androidx.tiles.tooling.preview)
    implementation(libs.androidx.watchface.complications.data.source.ktx)

    // -------------------------------------------------
    // Horologist
    // -------------------------------------------------
    implementation(libs.horologist.compose.tools)
    implementation(libs.horologist.tiles)
    implementation("androidx.wear.compose:compose-material:1.3.0")
    // Coroutines
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.7.3")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")

    // Testing
    androidTestImplementation(platform("androidx.compose:compose-bom:2024.12.01"))
    androidTestImplementation("androidx.compose.ui:ui-test-junit4")
   // debugImplementation("androidx.compose.ui:ui-tooling")
    debugImplementation("androidx.compose.ui:ui-test-manifest")
}
