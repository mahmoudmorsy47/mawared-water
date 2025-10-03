import Dependencies.retrofit


plugins {
    id("com.android.library")
    id("org.jetbrains.kotlin.android")
    id(Plugins.COMMON)
}

android {
    namespace = "com.aait.commondata"
}

dependencies {

    implementation(project(Modules.Core.CORE_DATA))
    implementation(project(Modules.Core.CORE_DOMAIN))
    implementation(project(Modules.Common.COMMON_DOMAIN))

}