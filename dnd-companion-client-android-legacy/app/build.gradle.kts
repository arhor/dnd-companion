plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "io.github.arhor.dnd.companion"
    compileSdk = 36
    defaultConfig {
        applicationId = "io.github.arhor.dnd.companion"
        minSdk = 24
        targetSdk = 36
        versionCode = 170
        versionName = "1.84"
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }
    kotlinOptions {
        jvmTarget = "1.8"
    }
    buildFeatures { buildConfig = false }
    lint { abortOnError = false }
}

dependencies {

    implementation("androidx.appcompat:appcompat:1.8.0")
    implementation("androidx.activity:activity:1.8.0")
    implementation("androidx.fragment:fragment:1.5.4")
    implementation("androidx.viewpager:viewpager:1.0.0")
    implementation("androidx.core:core:1.15.0")
    implementation("androidx.window:window:1.5.1")
    implementation("androidx.room:room-runtime:2.8.5")

    implementation("com.android.billingclient:billing:9.1.0")
    implementation("com.google.android.gms:play-services-ads:25.5.0")
    implementation("com.google.android.ump:user-messaging-platform:4.0.0")
    implementation("com.google.android.gms:play-services-measurement-api:20.1.2")
    implementation("com.google.guava:guava:33.5.0-android")
    implementation("org.jetbrains.kotlin:kotlin-stdlib:2.2.20")

    testImplementation("junit:junit:4.13.2")
}
