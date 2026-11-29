plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("org.jetbrains.kotlin.plugin.compose")
}

val pinnedDroidDeckNdk = "30.0.16248370"
val androidSdk = System.getenv("ANDROID_HOME") ?: System.getenv("ANDROID_SDK_ROOT") ?: ""
val nativeSourceArchive = file("src/main/cpp/CMakeLists.txt").isFile
val nativeToolchainAvailable = nativeSourceArchive &&
    androidSdk.isNotBlank() && file("$androidSdk/ndk/$pinnedDroidDeckNdk").isDirectory

android {
    namespace = "dev.ddlinux.app"
    compileSdk = 35
    if (nativeToolchainAvailable) {
        ndkVersion = pinnedDroidDeckNdk
        externalNativeBuild {
            cmake {
                path = file("src/main/cpp/CMakeLists.txt")
                version = "3.22.1"
            }
        }
    }

    sourceSets.getByName("main").jniLibs.srcDir(
        if (nativeToolchainAvailable) "src/main/jniLibs" else "src/main/jniLibs-fallback"
    )

    defaultConfig {
        applicationId = "dev.ddlinux.app"
        minSdk = 26
        targetSdk = 35
        // CI supplies a monotonically increasing value for install-over updates.
        versionCode = System.getenv("DD_VERSION_CODE")?.toIntOrNull() ?: 1
        versionName = System.getenv("DD_VERSION_NAME") ?: "0.1.0"
        ndk { abiFilters += listOf("arm64-v8a") }
        if (nativeToolchainAvailable) {
            externalNativeBuild {
                cmake { arguments += listOf("-DANDROID_STL=c++_shared") }
            }
        }
    }

    signingConfigs {
        val keystorePath = System.getenv("ANDROID_KEYSTORE_PATH")
        if (System.getenv("CI") == "true" && keystorePath.isNullOrBlank()) {
            throw GradleException("CI APK builds require the permanent Android signing keystore. Configure the four ANDROID_KEYSTORE_* repository secrets.")
        }
        if (!keystorePath.isNullOrBlank()) {
            create("persistent") {
                storeFile = file(keystorePath)
                storePassword = System.getenv("ANDROID_KEYSTORE_PASSWORD")
                keyAlias = System.getenv("ANDROID_KEY_ALIAS")
                keyPassword = System.getenv("ANDROID_KEY_PASSWORD")
            }
        }
    }

    buildTypes {
        getByName("debug") {
            // CI debug APKs must use the same permanent key as release APKs,
            // otherwise Android rejects installing one build over the other.
            if (!System.getenv("ANDROID_KEYSTORE_PATH").isNullOrBlank()) {
                signingConfig = signingConfigs.getByName("persistent")
            }
        }
        getByName("release") {
            isMinifyEnabled = false
            if (!System.getenv("ANDROID_KEYSTORE_PATH").isNullOrBlank()) {
                signingConfig = signingConfigs.getByName("persistent")
            }
        }
    }

    packaging {
        jniLibs { useLegacyPackaging = true }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
}

dependencies {
    implementation(platform("androidx.compose:compose-bom:2024.10.00"))
    implementation("androidx.activity:activity-compose:1.9.3")
    implementation("androidx.work:work-runtime-ktx:2.10.0")
    implementation("androidx.compose.runtime:runtime-livedata")
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material:material-icons-extended")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.9.0")
    implementation("org.apache.commons:commons-compress:1.27.1")
    // Android AAR supplies the ARM64 native Zstandard decoder required by the rootfs archive.
    implementation("com.github.luben:zstd-jni:1.5.6-9@aar")
    debugImplementation("androidx.compose.ui:ui-tooling")
}