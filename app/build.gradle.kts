plugins {
    id("com.android.application")
}

android {
    namespace = "id.yantekpintar.app"
    compileSdk = 34

    defaultConfig {
        applicationId = "id.yantekpintar.app"
        minSdk = 26
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }
}
