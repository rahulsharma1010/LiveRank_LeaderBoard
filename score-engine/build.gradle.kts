plugins {
    id("java-library")
    alias(libs.plugins.jetbrains.kotlin.jvm)
}
java {
    sourceCompatibility = JavaVersion.VERSION_21
    targetCompatibility = JavaVersion.VERSION_21
}
kotlin {
    compilerOptions {
        jvmTarget = org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_21
    }
}

dependencies {
    // Project modules
    implementation(project(":core-model"))

    // Coroutines
    implementation(libs.kotlinx.coroutines.core)

    // Tests
    testImplementation(libs.junit)
    testImplementation(libs.turbine)
}

