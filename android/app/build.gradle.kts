import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
}

android {
    namespace = "com.mobilenext.playground"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.mobilenext.playground"
        minSdk = 26
        targetSdk = 36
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

    // Network tools hook OkHttp, and an app can only have one version of it. So there is an
    // app for each. Ktor needs OkHttp 5, so only that one has the Ktor buttons.
    flavorDimensions += "okhttp"
    productFlavors {
        create("okhttp5") {
            dimension = "okhttp"
            isDefault = true
        }
        create("okhttp4") {
            dimension = "okhttp"
        }
    }
}

kotlin {
    compilerOptions {
        jvmTarget = JvmTarget.JVM_11
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.google.material)
    implementation(libs.glide)
    implementation(libs.androidx.security.crypto)
    "okhttp4Implementation"(libs.okhttp4)
    "okhttp5Implementation"(libs.okhttp5)
    "okhttp5Implementation"(project(":shared"))
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}
