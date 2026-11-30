plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.verifiedprosper.launcher"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.verifiedprosper.launcher"
        minSdk = 23
        targetSdk = 32
        versionCode = 41
        versionName = "4.1"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }
}
