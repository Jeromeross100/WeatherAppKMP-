@file:Suppress("DEPRECATION", "UnstableApiUsage")

import org.jetbrains.kotlin.gradle.dsl.KotlinJvmCompilerOptions
import org.jetbrains.kotlin.gradle.plugin.mpp.KotlinNativeTarget

plugins {
    kotlin("multiplatform") version "2.0.0"
    id("com.android.library")
    id("org.jetbrains.kotlin.plugin.serialization") version "2.0.0"
    id("org.jetbrains.kotlin.native.cocoapods")
}

kotlin {
    // Deprecated but compatible setup for shared source sets
    targetHierarchy.default()

    androidTarget {
        compilations.all {
            compileTaskProvider.configure {
                compilerOptions {
                    jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_1_8)
                }
            }
        }
    }

    iosArm64()              // ✅ Device
    iosSimulatorArm64()     // ✅ Simulator (Apple Silicon only)

    cocoapods {
        summary = "Shared Kotlin code for WeatherApp"
        homepage = "https://example.com/WeatherApp"
        version = "1.0.0"
        ios.deploymentTarget = "14.1"
        framework {
            baseName = "shared"
            isStatic = false
        }
    }

    targets.withType<KotlinNativeTarget>().configureEach {
        binaries.framework {
            baseName = "shared"
            isStatic = false
        }
    }

    sourceSets {
        val commonMain by getting {
            dependencies {
                implementation(libs.kotlinx.coroutines.core)
                implementation(libs.kotlinx.serialization.json)
                implementation(libs.ktor.client.core)
                implementation(libs.ktor.client.content.negotiation)
                implementation(libs.ktor.serialization.kotlinx.json)
            }
        }

        val commonTest by getting {
            dependencies {
                implementation(libs.kotlin.test)
            }
        }

        val androidMain by getting {
            dependencies {
                implementation(libs.ktor.client.okhttp)
                implementation(libs.androidx.security.crypto)
            }
        }

        val iosMain by getting {
            dependencies {
                implementation(libs.ktor.client.darwin)
            }
        }
    }
}

android {
    namespace = "com.android.weatherapp"
    compileSdk = 35

    defaultConfig {
        minSdk = 24
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
}

// ✅ Manually define XCFramework build task
tasks.register("assembleXCFramework") {
    outputs.upToDateWhen { false } // prevent Gradle config cache issues

    dependsOn(
        "linkReleaseFrameworkIosArm64",
        "linkReleaseFrameworkIosSimulatorArm64"
    )

    doLast {
        val outputDir = layout.buildDirectory.dir("XCFrameworks/release").get().asFile
        outputDir.mkdirs()

        exec {
            commandLine(
                "xcodebuild", "-create-xcframework",
                "-framework", "${buildDir}/bin/iosArm64/releaseFramework/shared.framework",
                "-framework", "${buildDir}/bin/iosSimulatorArm64/releaseFramework/shared.framework",
                "-output", "${outputDir}/shared.xcframework"
            )
        }

        println("✅ XCFramework built at: ${outputDir}/shared.xcframework")
    }
}
