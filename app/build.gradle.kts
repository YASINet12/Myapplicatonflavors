plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
}

android {
    namespace = "com.example.flavorapp"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.example.flavorapp"
        minSdk = 26
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"


        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }
    buildFeatures {
        buildConfig = true
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
        debug {
            applicationIdSuffix = ".debug"
            versionNameSuffix = "-debug"
        }
    }


    flavorDimensions += "flavor"


    productFlavors {
        create("vanillaflavor") {
            dimension = "flavor"
            applicationIdSuffix = ".vanilla"
            versionNameSuffix = "-vanilla"
            buildConfigField("String", "FLAVOR_NAME", "\"Vanilla\"")
            buildConfigField("String", "THEME_COLOR", "\"#F3E5AB\"") // beige clair
        }

        create("chocolatflavor") {
            dimension = "flavor"
            applicationIdSuffix = ".chocolate"
            versionNameSuffix = "-chocolate"
            buildConfigField("String", "FLAVOR_NAME", "\"Chocolate\"")
            buildConfigField("String", "THEME_COLOR", "\"#4E342E\"") // brun
        }

        create("strawberryflavor") {
            dimension = "flavor"
            applicationIdSuffix = ".strawberry"
            versionNameSuffix = "-strawberry"
            buildConfigField("String", "FLAVOR_NAME", "\"Strawberry\"")
            buildConfigField("String", "THEME_COLOR", "\"#E91E63\"") // rose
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

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}
