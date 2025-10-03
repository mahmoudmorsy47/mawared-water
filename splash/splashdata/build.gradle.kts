plugins {
    id("com.android.library")
    id("org.jetbrains.kotlin.android")
    id(Plugins.COMMON)
}

android {
    namespace = "com.aait.splashdata"
}

dependencies {

    implementation(project(Modules.Common.COMMON_DATA))
    implementation(project(Modules.Common.COMMON_DOMAIN))
    implementation(project(Modules.Core.CORE_DATA))
    implementation(project(Modules.Core.CORE_DOMAIN))
    implementation(project(Modules.Splash.SPLASH_DOMAIN))
}