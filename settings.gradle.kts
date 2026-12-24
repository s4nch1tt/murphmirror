pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "murphmirror"
include(":android-app:core-data")
include(":android-app:core-player")
include(":android-app:core-cast")
include(":android-app:app-tv")
