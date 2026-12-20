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
