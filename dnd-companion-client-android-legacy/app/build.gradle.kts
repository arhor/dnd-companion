import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.dsl.KotlinVersion

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "io.github.arhor.dnd.companion"
    compileSdk = 37

    defaultConfig {
        applicationId = "io.github.arhor.dnd.companion"
        minSdk = 33
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"
    }

    buildFeatures {
        buildConfig = false
    }

    lint {
        abortOnError = false
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

kotlin {
    compilerOptions {
        jvmTarget = JvmTarget.JVM_17
        languageVersion = KotlinVersion.KOTLIN_2_4
    }
}

dependencies {
    implementation("androidx.appcompat:appcompat:1.8.0")
    implementation("androidx.activity:activity:1.13.0")
    implementation("androidx.fragment:fragment:1.5.4")
    implementation("androidx.viewpager:viewpager:1.0.0")
    implementation("androidx.core:core:1.15.0")
    implementation("androidx.window:window:1.5.1")
    implementation("androidx.room:room-runtime:2.8.5")

    implementation("com.google.android.ump:user-messaging-platform:4.0.0")
    implementation("com.google.android.gms:play-services-measurement-api:20.1.2")
    implementation("com.google.guava:guava:33.5.0-android")
    implementation("org.jetbrains.kotlin:kotlin-stdlib:2.4.10")

    testImplementation("junit:junit:4.13.2")
}
