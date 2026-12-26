plugins {
    id("com.android.application")
}

android {
    namespace = "com.personal.murphmirror.bridge"
    compileSdk = 36

    defaultConfig {
        // Fire TV's Alexa sends "on YouTube" voice requests to this package name.
        // Personal sideloading only: it cannot be installed next to another app with this id.
        applicationId = "com.amazon.firetv.youtube"
        minSdk = 24
        targetSdk = 34
        versionCode = 100
        versionName = "1.0"
    }

    buildTypes {
        release {
            signingConfig = signingConfigs.getByName("debug")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
