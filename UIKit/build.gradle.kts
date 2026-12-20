plugins {
    id("com.android.library") version "8.7.3"
    id("org.jetbrains.kotlin.android") version "2.1.10"
    id("org.jetbrains.kotlin.plugin.compose") version "2.1.10"
}
group = "ru.mikhail.practice"
version = "0.1.0"
android {
    namespace = "ru.mikhail.practice.uikit"
    compileSdk = 34
    defaultConfig { minSdk = 34 }
    buildFeatures { compose = true }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}
kotlin { compilerOptions.jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17) }
dependencies {
    api(platform("androidx.compose:compose-bom:2024.06.00"))
    api("androidx.compose.material3:material3")
    api("androidx.compose.foundation:foundation")
}
