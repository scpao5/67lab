// 67 Chemistry Laboratory - Fabric loader, 1.x era (obfuscated; remapping loom)
plugins {
    id("net.fabricmc.fabric-loom-remap") version "1.17.21"
    kotlin("jvm") version "2.3.21"
}

val mcVer = sc.current.version

val (yarnVer, fabricApiVer, javaVer) = when (mcVer) {
    "1.20.1" -> Triple("1.20.1+build.10", "0.92.13+1.20.1", 17)
    else     -> Triple("1.21.1+build.3", "0.116.19+1.21.1", 21)  // 1.21.1
}
val loaderVer = "0.20.1"
val flkVer = "1.14.4+kotlin.2.5.0"

base { archivesName.set("sslab-fabric-$mcVer") }

dependencies {
    minecraft("com.mojang:minecraft:$mcVer")
    mappings("net.fabricmc:yarn:$yarnVer:v2")
    modImplementation("net.fabricmc:fabric-loader:$loaderVer")
    modImplementation("net.fabricmc.fabric-api:fabric-api:$fabricApiVer")
    modImplementation("net.fabricmc:fabric-language-kotlin:$flkVer")
}

java { toolchain.languageVersion.set(JavaLanguageVersion.of(javaVer)) }

// Share the common branch sources (chemistry engine, registries, etc.)
sourceSets.main {
    kotlin.srcDir(rootProject.file("common/src/main/kotlin"))
    resources.srcDir(rootProject.file("common/src/main/resources"))
}
