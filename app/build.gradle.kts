plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    id("kotlin-parcelize")
}

android {
    namespace = "com.ihsan.ihsansurya_mandiri"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.ihsan.ihsansurya_mandiri"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
    }
    buildFeatures {
        viewBinding = true // <-- Tambahkan ini
    }
}

dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)

    implementation("androidx.recyclerview:recyclerview:1.3.2")

    // Untuk membuat tampilan kartu (card)
    implementation("androidx.cardview:cardview:1.0.0")

    // Untuk membuat slider/geser
    implementation("androidx.viewpager2:viewpager2:1.1.0")

    // Untuk memuat gambar dari internet (sangat direkomendasikan)
    implementation("com.github.bumptech.glide:glide:4.16.0")
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    // Untuk Konverter Gson (JSON ke Objek Kotlin)
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")
    // (Opsional tapi sangat direkomendasikan) Untuk logging request API
    implementation("com.squareup.okhttp3:logging-interceptor:4.9.3")
}