import Dependencies.rxKotlin

plugins {
    id(Plugins.COMMON)
    id("com.google.dagger.hilt.android")
    id("androidx.navigation.safeargs")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.aait.homeui"
}

dependencies {
    implementation(project(Modules.NAVIGATION))
    implementation(project(Modules.Home.HOME_DOMAIN))
    implementation(project(Modules.Core.CORE_UI))
    implementation(project(Modules.Core.CORE_DOMAIN))
    implementation(project(Modules.Common.COMMON_UI))
    implementation(project(Modules.Common.COMMON_DOMAIN))
    rxKotlin()
    implementation("com.prolificinteractive:material-calendarview:1.4.3")

}