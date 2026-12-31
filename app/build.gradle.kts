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
        versionCode = 2
        versionName = "1.1"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
        }
    }
}
