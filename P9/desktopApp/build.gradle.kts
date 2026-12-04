import java.util.Properties
import org.jetbrains.compose.desktop.application.dsl.TargetFormat

plugins {
    alias(libs.plugins.kotlinJvm)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
}

dependencies {
    implementation(project(":shared"))

    implementation(libs.compose.ui)
    implementation(libs.kotlinx.coroutinesSwing)

    implementation(libs.compose.uiToolingPreview)
}

compose.desktop {
    application {
        mainClass = "com.example.jurnalkebunkampus.MainKt"

        nativeDistributions {
            modules("java.sql") // dibutuhkan driver SQLite
            targetFormats(TargetFormat.Dmg, TargetFormat.Msi, TargetFormat.Deb)
            packageName = "com.example.jurnalkebunkampus"
            packageVersion = "1.0.0"
        }
    }
}

// Kunci Gemini dari local.properties diberikan sebagai variabel lingkungan saat ./gradlew :desktopApp:run.
// Tidak ikut masuk ke paket aplikasi dan tidak ditulis di kode.
val lokal = Properties().apply {
    val f = rootProject.file("local.properties")
    if (f.exists()) f.inputStream().use { load(it) }
}
tasks.withType<JavaExec>().configureEach {
    environment("GEMINI_API_KEY", lokal.getProperty("GEMINI_API_KEY", ""))
}
