plugins { id("com.android.application"); id("org.jetbrains.kotlin.android") }
android {
    namespace = "br.vcasal.hd"; compileSdk = 34
    defaultConfig { applicationId = "br.vcasal.hd"; minSdk = 26; targetSdk = 33; versionCode = 2; versionName = "2.0" }
    buildTypes { release { isMinifyEnabled = false } }
    compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
    kotlinOptions { jvmTarget = "17" }
}
dependencies { implementation("com.squareup.okhttp3:okhttp:4.12.0") }
plugins { id("com.android.application"); id("org.jetbrains.kotlin.android") }
android {
    namespace = "br.vcasal.hd"; compileSdk = 34
    defaultConfig { applicationId = "br.vcasal.hd"; minSdk = 26; targetSdk = 33; versionCode = 3; versionName = "3.0" }
    buildTypes { release { isMinifyEnabled = false } }
    compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
    kotlinOptions { jvmTarget = "17" }
}
dependencies { implementation("com.squareup.okhttp3:okhttp:4.12.0") }
