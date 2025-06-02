import org.gradle.kotlin.dsl.implementation
import java.io.FileInputStream
import java.util.Properties
val localSecretsFile = rootProject.file("secrets.properties")
val localSecrets = Properties()

if (localSecretsFile.exists()) {
    FileInputStream(localSecretsFile).use { input ->
        localSecrets.load(input)
    }
}

plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "de.whz.harmonywalk"
    compileSdk = 35

    defaultConfig {
        applicationId = "de.whz.harmonywalk"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"


        val mapsApiKey = localSecrets.getProperty("MAPS_API_KEY") ?: ""
        resValue("string", "google_maps_key", mapsApiKey)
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
}

dependencies {

    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
    implementation ("com.google.android.gms:play-services-maps:19.2.0")
    implementation ("com.google.android.gms:play-services-location:21.0.1")  // for location services
}