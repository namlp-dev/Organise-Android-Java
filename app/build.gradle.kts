plugins {
    // Đây là phần quan trọng nhất để Gradle hiểu lệnh "android"
    id("com.android.application")
}

android {
    namespace = "com.example.organise" // Đổi lại theo package name thực tế của bạn
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.organise"
        minSdk = 29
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

    // Vì bạn làm Java nên bắt buộc phải có đoạn này để hỗ trợ Java 8 trở lên
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11 // Hoặc VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_11 // Hoặc VERSION_1_8
    }
}

dependencies {
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("com.google.android.material:material:1.11.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
    implementation(libs.androidx.activity)
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
}