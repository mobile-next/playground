import org.jetbrains.kotlin.gradle.plugin.mpp.apple.XCFramework

plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.android.kotlin.multiplatform.library)
}

kotlin {
    android {
        namespace = "com.mobilenext.playground.shared"
        compileSdk = 37
        minSdk = 26
    }

    // static, so the iOS app only links it and has no framework to embed and sign
    val xcframework = XCFramework("Shared")
    listOf(iosArm64(), iosSimulatorArm64(), iosX64()).forEach {
        it.binaries.framework {
            baseName = "Shared"
            binaryOption("bundleId", "com.mobilenext.playground.shared")
            isStatic = true
            xcframework.add(this)
        }
    }

    sourceSets {
        commonMain.dependencies {
            // OkHttp on Android, Darwin (URLSession) on iOS
            implementation(libs.ktor.client.engine.defaults)
        }
    }
}
