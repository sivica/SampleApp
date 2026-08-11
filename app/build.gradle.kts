import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
}

val buildVersionCode = providers.gradleProperty("versionCode").orNull?.toIntOrNull() ?: 1
val buildVersionName = providers.gradleProperty("versionName").orNull ?: "1.0"
val localProperties = Properties().apply {
    val localPropertiesFile = rootProject.file("local.properties")
    if (localPropertiesFile.exists()) {
        localPropertiesFile.inputStream().use { load(it) }
    }
}
val uploadKeystore = providers.gradleProperty("sampleappUploadKeystore").orNull
    ?.let { rootProject.file(it) }
    ?: rootProject.file("upload-key.jks")
val uploadStorePassword = providers.gradleProperty("sampleappUploadStorePassword").orNull
    ?: System.getenv("SAMPLEAPP_UPLOAD_STORE_PASSWORD")
    ?: localProperties.getProperty("sampleapp.upload.storePassword")
val uploadKeyAlias = providers.gradleProperty("sampleappUploadKeyAlias").orNull
    ?: System.getenv("SAMPLEAPP_UPLOAD_KEY_ALIAS")
    ?: localProperties.getProperty("sampleapp.upload.keyAlias", "sampleapp-upload")
val uploadKeyPassword = providers.gradleProperty("sampleappUploadKeyPassword").orNull
    ?: System.getenv("SAMPLEAPP_UPLOAD_KEY_PASSWORD")
    ?: localProperties.getProperty("sampleapp.upload.keyPassword")

android {
    namespace = "com.example.sampleapp"
    compileSdk {
        version = release(36) {
            minorApiLevel = 1
        }
    }

    defaultConfig {
        applicationId = "com.ivicastojanoski.sampleapp2026"
        minSdk = 24
        targetSdk = 36
        versionCode = buildVersionCode
        versionName = buildVersionName

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    signingConfigs {
        create("release") {
            if (uploadKeystore.exists()) {
                storeFile = uploadKeystore
                storePassword = uploadStorePassword.orEmpty()
                keyAlias = uploadKeyAlias
                keyPassword = uploadKeyPassword.orEmpty()
            }
        }
    }

    buildTypes {
        release {
            signingConfig = signingConfigs.getByName("release")
            optimization {
                enable = false
            }
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(project(":shared"))
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    testImplementation(libs.junit)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)
}
