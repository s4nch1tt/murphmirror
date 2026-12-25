plugins {
    id("com.android.library")
    id("org.jetbrains.kotlin.android") version "1.9.20"
}

android {
    namespace = "com.personal.murphmirror.core.player"
    compileSdk = 36

    defaultConfig {
        minSdk = 24
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    testOptions {
        unitTests.isReturnDefaultValues = true
    }
}

dependencies {
    api(project(":android-app:core-data"))
    implementation("androidx.core:core-ktx:1.16.0")

    val media3 = "1.11.1"
    api("androidx.media3:media3-exoplayer:$media3")
    api("androidx.media3:media3-exoplayer-hls:$media3")
    api("androidx.media3:media3-datasource-okhttp:$media3")

    testImplementation("junit:junit:4.13.2")
    testImplementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:1.10.2")
}
