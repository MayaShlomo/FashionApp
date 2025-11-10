// settings.gradle.kts

pluginManagement {
    repositories {
        // מאגרי תוספים (Plugins)
        google {
            // לא תמיד חובה, אבל לפעמים מצמצמים לתכולות הרצויות
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        // מאגרי תלויות
        google()
        mavenCentral()
    }
}

// שם הפרויקט והמודולים
rootProject.name = "FashionApp"
include(":app")
