// 67 Chemistry Laboratory - Forge loader, 1.20.1 (ModDevGradle legacyforge)
plugins {
    id("net.neoforged.moddev.legacyforge") version "2.0.91"
    kotlin("jvm") version "2.3.21"
}

val mcVer = sc.current.version
val forgeVer = "1.20.1-47.4.10"

legacyForge {
    version = forgeVer
}

java { toolchain.languageVersion.set(JavaLanguageVersion.of(17)) }

// Share the common branch sources (chemistry engine, registries, etc.)
sourceSets.main {
    kotlin.srcDir(rootProject.file("common/src/main/kotlin"))
    resources.srcDir(rootProject.file("common/src/main/resources"))
}
