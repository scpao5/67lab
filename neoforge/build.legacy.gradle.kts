// 67 Chemistry Laboratory - NeoForge loader, 1.21.1 (the only NeoForge target)
plugins {
    id("net.neoforged.moddev") version "2.0.144"
    kotlin("jvm") version "2.3.21"
}

val mcVer = sc.current.version
val neoVer = "21.1.268"

neoForge {
    version = neoVer
}

java { toolchain.languageVersion.set(JavaLanguageVersion.of(21)) }

// Share the common branch sources (chemistry engine, registries, etc.)
sourceSets.main {
    kotlin.srcDir(rootProject.file("common/src/main/kotlin"))
    resources.srcDir(rootProject.file("common/src/main/resources"))
}
