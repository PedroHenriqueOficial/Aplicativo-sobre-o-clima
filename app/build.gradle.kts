plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
}

android {
    namespace = "com.example.clima"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        applicationId = "com.example.clima"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

        buildFeatures {
            viewBinding = true
        }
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
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    implementation("com.squareup.retrofit2:retrofit:2.9.0") // Retrofit (o cliente HTTP)
    implementation("com.squareup.retrofit2:converter-gson:2.9.0") // GSON (o conversor de JSON para classes Kotlin)
    implementation("io.coil-kt:coil:2.6.0") // Coil para carregar imagens (para os ícones de clima da API)
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.8.3") // Para ViewModel
    implementation("androidx.lifecycle:lifecycle-livedata-ktx:2.8.3") // Para LiveData
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}