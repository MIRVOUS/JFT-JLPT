import java.util.Base64
plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.ksp)
}
// UPDATE-SAFE: applicationId is locked. Never change it.
val lockedApplicationId = "com.musa.jftjapanese"
val ciRunNumber = System.getenv("GITHUB_RUN_NUMBER")?.toIntOrNull() ?: 0
val ciVersionName = System.getenv("VERSION_NAME")?.takeIf { it.isNotBlank() } ?: "1.0.0"
val ksBase64 = System.getenv("ANDROID_KEYSTORE_BASE64")
val ksFile = layout.buildDirectory.file("keystore/release.jks").get().asFile
if (!ksBase64.isNullOrBlank()) {
    ksFile.parentFile.mkdirs()
    ksFile.writeBytes(Base64.getDecoder().decode(ksBase64.replace("\\s".toRegex(), "")))
}
android {
    namespace = lockedApplicationId
    compileSdk = 34
    defaultConfig {
        applicationId = lockedApplicationId
        minSdk = 24
        targetSdk = 34
        // versionCode always increases in CI: 100 + run number. Never decrease.
        versionCode = 100 + ciRunNumber
        versionName = ciVersionName
        vectorDrawables { useSupportLibrary = true }
    }
    signingConfigs {
        if (!ksBase64.isNullOrBlank()) {
            create("release") {
                storeFile = ksFile
                storePassword = System.getenv("KEYSTORE_PASSWORD")
                keyAlias = System.getenv("KEY_ALIAS")
                keyPassword = System.getenv("KEY_PASSWORD")
            }
        }
    }
    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
            if (!ksBase64.isNullOrBlank()) signingConfig = signingConfigs.getByName("release")
        }
        debug { isMinifyEnabled = false }
    }
    compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
    kotlinOptions { jvmTarget = "17" }
    buildFeatures { compose = true }
    packaging { resources { excludes += "/META-INF/{AL2.0,LGPL2.1}" } }
}
dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.lifecycle.viewmodel.compose)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)
    implementation(libs.androidx.material.icons)
    implementation(libs.androidx.room.runtime)
    implementation(libs.androidx.room.ktx)
    ksp(libs.androidx.room.compiler)
    implementation(libs.androidx.datastore)
    implementation(libs.androidx.work.runtime)
    implementation(libs.androidx.navigation.compose)
    debugImplementation(libs.androidx.ui.tooling)
}
