plugins {
    id(Plugins.COMMON)
    id("com.google.dagger.hilt.android")
    id("androidx.navigation.safeargs")
    id("org.jetbrains.kotlin.android")

}

android {
    namespace = "com.aait.authui"
}

dependencies {
    implementation("com.google.android.gms:play-services-auth:20.6.0")

    implementation(project(Modules.NAVIGATION))
    implementation(project(Modules.Auth.AUTH_DOMAIN))
    implementation(project(Modules.Core.CORE_UI))
    implementation(project(Modules.Core.CORE_DOMAIN))
    implementation(project(Modules.Common.COMMON_DOMAIN))
    implementation(project(Modules.Common.COMMON_UI))
}