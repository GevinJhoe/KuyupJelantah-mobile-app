// File: android/app/build.gradle.kts
// PENTING: Ini adalah isi untuk file yang berada di dalam folder "android/app/"

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("dev.flutter.flutter-gradle-plugin")
}

// ======================================================================
// BAGIAN 1: Kode untuk membaca file key.properties
// ======================================================================
val keystorePropertiesFile = rootProject.file("key.properties")
val keystoreProperties = java.util.Properties()
if (keystorePropertiesFile.exists()) {
    keystoreProperties.load(java.io.FileInputStream(keystorePropertiesFile))
}
// ======================================================================

// Fungsi untuk membaca versi dari local.properties
fun localProperties(key: String, file: File = rootProject.file("local.properties")): String {
    val properties = java.util.Properties()
    if (file.exists()) {
        properties.load(file.reader())
    }
    return properties.getProperty(key) ?: ""
}

android {
    namespace = "com.example.kuyupjelantah_mobile" // <-- Ganti jika namespace Anda berbeda
    compileSdk = localProperties("flutter.compileSdkVersion").toInt()
    defaultConfig {
        applicationId = "com.example.kuyupjelantah_mobile" // <-- Ganti jika applicationId Anda berbeda
        minSdk = localProperties("flutter.minSdkVersion").toInt()
        targetSdk = localProperties("flutter.targetSdkVersion").toInt()
        versionCode = localProperties("flutter.versionCode").toIntOrNull() ?: 1
        versionName = localProperties("flutter.versionName")
    }

    // ======================================================================
    // BAGIAN 2: Mendefinisikan konfigurasi penandatanganan (signing)
    // ======================================================================
    signingConfigs {
        create("release") {
            if (keystorePropertiesFile.exists()) {
                storeFile = file(keystoreProperties.getProperty("storeFile"))
                storePassword = keystoreProperties.getProperty("storePassword")
                keyAlias = keystoreProperties.getProperty("keyAlias")
                keyPassword = keystoreProperties.getProperty("keyPassword")
            }
        }
    }
    // ======================================================================

    buildTypes {
        getByName("release") {
            // ======================================================================
            // BAGIAN 3: Menggunakan konfigurasi penandatanganan untuk build release
            // ======================================================================
            signingConfig = signingConfigs.getByName("release")
            // ======================================================================
            
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
        }
    }

    // Konfigurasi standar lainnya
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }

    kotlinOptions {
        jvmTarget = "1.8"
    }

    sourceSets {
        getByName("main") {
            java.srcDirs("src/main/kotlin")
        }
    }
}

flutter {
    source = "../.."
}

dependencies {
    // Dependensi standar, jangan diubah jika tidak perlu
    implementation(kotlin("stdlib-jdk8"))
    // ... dependensi lain mungkin ada di sini
}