import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.ksp)
    alias(libs.plugins.kotlinx.serialization)
}

val configProperties = Properties().apply {
    val configFile = File("config.properties")
    if (configFile.exists()) {
        load(configFile.inputStream())
    }
}

android {
    namespace = "io.github.kavipriyanrk99.assetcapture"
    compileSdk {
        version = release(37) {
            minorApiLevel = 1
        }
    }

    defaultConfig {
        applicationId = "io.github.kavipriyanrk99.assetcapture"
        minSdk = 26
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        manifestPlaceholders["applicationId"] = "io.github.kavipriyanrk99.assetcapture"
        manifestPlaceholders["appAuthRedirectScheme"] = "io.github.kavipriyanrk99.assetcapture"

        buildConfigField(
            "String",
            "FUSION_ESSENCE_URL",
            "\"${configProperties.getProperty("FUSION_ESSENCE_URL")}\""
        )
        buildConfigField(
            "String",
            "KEYCLOAK_ISSUER",
            "\"${configProperties.getProperty("KEYCLOAK_ISSUER")}\""
        )
        buildConfigField(
            "String",
            "KEYCLOAK_CLIENT_ID",
            "\"${configProperties.getProperty("KEYCLOAK_CLIENT_ID")}\""
        )
        buildConfigField(
            "String",
            "AUTH_REDIRECT_URI",
            "\"${configProperties.getProperty("AUTH_REDIRECT_URI")}\""
        )

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            optimization {
                enable = false
            }
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    buildFeatures {
        compose = true
        buildConfig = true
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

    // ViewModel
    implementation(libs.androidx.lifecycle.viewmodel.ktx)
    implementation(libs.androidx.lifecycle.viewmodel.compose)
    implementation(libs.androidx.lifecycle.runtime.compose)

    // Compose Navigation
    implementation(libs.androidx.navigation.compose)


    // Network
    // Retrofit
    implementation(libs.retrofit)
    // Converter-kotlinx-serialization
    implementation(libs.retrofit.converter.kotlinx.serialization)
    // OkHttp
    implementation(libs.okhttp)
    implementation(libs.okhtt.logging.interceptor)
    // Kotlinx-serialization
    implementation(libs.kotlinx.serialization.json)


    // Storage
    // Room
    ksp(libs.androidx.room.compiler)
    implementation(libs.androidx.room.runtime)
    implementation(libs.androidx.room.ktx)
    // Preferences DataStore
    implementation(libs.androidx.datastore.preferences)

    // Auth / Browser
    implementation(libs.androidx.browser)

    // Camera
    implementation(libs.androidx.camera.core)
    implementation(libs.androidx.camera.camera2)
    implementation(libs.androidx.camera.lifecycle)

    // Location
    implementation(libs.google.play.services.location)
    implementation(libs.kotlinx.coroutines.play.services)

    // Coil
    implementation(libs.coil.compose)

    // Workmanager: Kotlin + coroutines
    implementation(libs.androidx.work.runtime.ktx)

    testImplementation(libs.junit)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)
}