// app/build.gradle.kts

plugins {
    alias(libs.plugins.android.application) // למשל: "com.android.application"
    alias(libs.plugins.kotlin.android)      // למשל: "org.jetbrains.kotlin.android"
}

android {
    namespace = "com.example.fashionapp"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.fashionapp"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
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
}

dependencies {
    // ספריות מרכזיות מ-Libs שהוגדרו בגרסת Version Catalog
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)

    // בדיקות
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)

    // הוספת RecyclerView (חשוב כדי למנוע Unresolved reference: RecyclerView)
    implementation("androidx.recyclerview:recyclerview:1.3.0")
}
