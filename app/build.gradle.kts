plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    id("androidx.navigation.safeargs")
}

android {
    namespace = "com.harshkr.flagquiz"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        applicationId = "com.harshkr.flagquiz"
        minSdk = 27
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildFeatures {
        viewBinding = true
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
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

val navVersion = "2.9.5"
dependencies {

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.fragment)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)

    //chart
    //noinspection UseTomlInstead
    implementation("com.github.PhilJay:MPAndroidChart:v3.1.0")

    //Kotlin - Navigation
    //noinspection UseTomlInstead
    implementation("androidx.navigation:navigation-fragment:${navVersion}")
    //noinspection UseTomlInstead
    implementation("androidx.navigation:navigation-ui:${navVersion}")
    //Lottie Animation
    //noinspection UseTomlInstead
    implementation("com.airbnb.android:lottie:6.6.10")
}