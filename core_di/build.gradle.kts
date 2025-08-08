import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidLibrary)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
}

kotlin {
    androidTarget {
        @OptIn(ExperimentalKotlinGradlePluginApi::class)
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_11)
        }
    }

    listOf(
        iosX64(),
        iosArm64(),
        iosSimulatorArm64()
    ).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "core_di"
            isStatic = true
        }
    }

    sourceSets {
        androidMain.dependencies {
            implementation(libs.koin.android)
        }

        commonMain.dependencies {
            implementation(compose.runtime)
            implementation(compose.foundation)
            implementation(compose.material3)
            implementation(compose.ui)
            implementation(compose.components.resources)
            implementation(compose.components.uiToolingPreview)
            implementation(libs.androidx.lifecycle.viewmodelCompose)
            implementation(libs.androidx.lifecycle.runtimeCompose)
            implementation(libs.koin.core)
            implementation(libs.koin.compose)

            implementation(project(":feature:auth:data"))
            implementation(project(":feature:auth:domain"))
            implementation(project(":feature:auth:ui"))

            implementation(project(":feature:Home:data"))
            implementation(project(":feature:Home:domain"))
            implementation(project(":feature:Home:ui"))

            implementation(project(":feature:profile:data"))
            implementation(project(":feature:profile:domain"))
            implementation(project(":feature:profile:ui"))

            implementation(project(":feature:adminpanel:data"))
            implementation(project(":feature:adminpanel:domain"))
            implementation(project(":feature:adminpanel:ui"))

            implementation(project(":feature:manageproduct:data"))
            implementation(project(":feature:manageproduct:domain"))
            implementation(project(":feature:manageproduct:ui"))

            implementation(project(":feature:product_details:data"))
            implementation(project(":feature:product_details:domain"))
            implementation(project(":feature:product_details:ui"))

            implementation(project(":feature:cart:data"))
            implementation(project(":feature:cart:domain"))
            implementation(project(":feature:cart:ui"))



            implementation(project(":feature:product_overview:domain"))
            implementation(project(":feature:product_overview:ui"))

            implementation(project(":core_network"))
        }

    }
}

android {
    namespace = "com.example.core_di"
    compileSdk = libs.versions.android.compileSdk.get().toInt()

    defaultConfig {
        minSdk = libs.versions.android.minSdk.get().toInt()
        targetSdk = libs.versions.android.targetSdk.get().toInt()

    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
}
