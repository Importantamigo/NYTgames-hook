plugins {
    alias(libs.plugins.android.application)
}

android {
    namespace = "com.amigo.nytgameshook"
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        applicationId = "com.amigo.nytgameshook"
        minSdk = 16
        targetSdk = 37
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

}

dependencies {
    compileOnly(libs.api)
}
base.archivesName = "NYTGamesHook-v${android.defaultConfig.versionName}"