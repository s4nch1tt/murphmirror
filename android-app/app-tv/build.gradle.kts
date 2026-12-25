plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose") version "1.9.23"
}

val resolvedVersionName = (project.findProperty("mirrorVersionName") as String?)
    ?.trim()
    ?.removePrefix("v")
    ?.ifEmpty { null }
    ?: "0.5.3"

val resolvedVersionCode = (project.findProperty("mirrorVersionCode") as String?)
    ?.trim()
    ?.toIntOrNull()
    ?: run {
        val parts = resolvedVersionName.substringBefore('-').split('.')
        val major = parts.getOrNull(0)?.toIntOrNull() ?: 0
        val minor = parts.getOrNull(1)?.toIntOrNull() ?: 3
        val patch = parts.getOrNull(2)?.toIntOrNull() ?: 0
        (major * 10000 + minor * 100 + patch).coerceAtLeast(1)
    }

android {
    namespace = "com.personal.murphmirror.tv"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.personal.murphmirror.tv"
        manifestPlaceholders["appLabel"] = "Mirror TV"
        minSdk = 24
        targetSdk = 36
        versionCode = resolvedVersionCode
        versionName = resolvedVersionName
        vectorDrawables.useSupportLibrary = true
    }

    buildTypes {
        release {
            // R8 minification + resource shrinking keeps the TV APK and DEX footprint small
            // for low-RAM Android TV sticks (1–1.5 GB RAM, 8 GB eMMC).
            isMinifyEnabled = true
            isShrinkResources = true
            // Sign with the debug key so the release APK can be sideloaded on Fire TV
            // without needing a separate keystore.
            signingConfig = signingConfigs.getByName("debug")
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
            )
        }
        create("beta") {
            initWith(getByName("release"))
            applicationIdSuffix = ".beta"
            versionNameSuffix = "-beta"
            signingConfig = signingConfigs.getByName("debug")
            matchingFallbacks += listOf("release", "debug")
            manifestPlaceholders["appLabel"] = "Mirror TV Beta"
        }
    }

    buildFeatures {
        compose = true
        buildConfig = true
    }

    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.13"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    testOptions {
        unitTests.isReturnDefaultValues = true
        unitTests.isIncludeAndroidResources = true
    }
}

dependencies {
    implementation(project(":android-app:core-data"))
    implementation(project(":android-app:core-player"))
    implementation(project(":android-app:core-cast"))

    // Lean Compose stack
    val composeBom = platform("androidx.compose:compose-bom:2024.01.00")
    implementation(composeBom)
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.foundation:foundation")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material:material-icons-extended")

    implementation("androidx.activity:activity-compose:1.8.2")
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.7.0")
    implementation("androidx.lifecycle:lifecycle-runtime-compose:2.7.0")

    // Image loading
    implementation("io.coil-kt:coil-compose:2.6.0")

    // Media3 UI
    implementation("androidx.media3:media3-ui:1.2.0")

    testImplementation("junit:junit:4.13.2")
    testImplementation(composeBom)
    testImplementation("androidx.compose.ui:ui-test-junit4")
    debugImplementation(composeBom)
    debugImplementation("androidx.compose.ui:ui-test-manifest")
}
