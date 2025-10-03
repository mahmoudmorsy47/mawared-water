import Dependencies.design

plugins {
    id(Plugins.COMMON)
    id("org.jetbrains.kotlin.android")
    kotlin(Plugins.KOTLIN_KAPT)
}

android {
    namespace = "com.aait.coreui"
}

dependencies {

    implementation(project(Modules.NAVIGATION))
    implementation(project(Modules.Core.CORE_DOMAIN))
    api(platform(Dependencies.Firebase.FIREBASE_BOM))
    api("com.google.firebase:firebase-messaging")
    api("com.google.firebase:firebase-analytics-ktx")

    api("org.greenrobot:eventbus:3.3.1")
    api("androidx.work:work-runtime:2.8.1")
    api("org.jetbrains.kotlin:kotlin-stdlib:${Versions.KOTLIN}")
    api("com.google.firebase:firebase-config")
    api("com.google.firebase:firebase-bom:32.7.0")
    api(Dependencies.Design.CHOCO_BAR)
    api(Dependencies.Design.AWESOME_DIALOG)
    design()
}