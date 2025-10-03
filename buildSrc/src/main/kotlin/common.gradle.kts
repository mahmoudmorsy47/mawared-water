import Dependencies.common
import Dependencies.dataStore
import Dependencies.google
import Dependencies.hilt
import Dependencies.lifecycle
import Dependencies.navigation
import Dependencies.paging
import Dependencies.retrofit

apply(plugin = Plugins.KOTLIN_KSP)
apply(plugin = "dagger.hilt.android.plugin")

// don't add plugins with constant values
plugins {
    id("com.android.library")
    id("com.google.dagger.hilt.android")
    id("androidx.navigation.safeargs")
    kotlin("android")
    kotlin("kapt")
}

android {
    namespace = AndroidConsts.APP_ID

    compileSdk = (Versions.App.COMPILE_SDK)

    defaultConfig {
        multiDexEnabled = true
        minSdk = (Versions.App.MIN_SDK)
        vectorDrawables.useSupportLibrary = true
        targetSdk = (Versions.App.TARGET_SDK)
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    compileOptions {
        sourceCompatibility = Versions.JAVA
        targetCompatibility = Versions.JAVA
    }

    buildFeatures.apply {
        @Incubating
        viewBinding = true
        dataBinding = true
    }


//    kotlinOptions {
//        jvmTarget = Versions.JAVA.toString()
//    }
}

dependencies {
//    api("com.google.dagger:hilt-android:2.44.2")
//    kapt("com.google.dagger:hilt-android-compiler:2.44.2")

    common()
    lifecycle()
    google()
    navigation()
    dataStore()
    hilt()
    retrofit()
    paging()
    testImplementation(Dependencies.Test.Unit.JUNIT)
}

