// 67 Chemistry Laboratory - Fabric loader, 26.x era (unobfuscated; no mappings)
plugins {
    id("net.fabricmc.fabric-loom") version "1.17.21"
    kotlin("jvm") version "2.3.21"
}

val mcVer = sc.current.version
val loaderVer = "0.20.1"
val fabricApiVer = "0.170.0+26.4.1"
val flkVer = "1.14.4+kotlin.2.5.0"

base { archivesName.set("sslab-fabric-$mcVer") }

dependencies {
    minecraft("com.mojang:minecraft:$mcVer")
    // 26.1+ ships unobfuscated -> no mappings line
    implementation("net.fabricmc:fabric-loader:$loaderVer")
    implementation("net.fabricmc.fabric-api:fabric-api:$fabricApiVer")
    implementation("net.fabricmc:fabric-language-kotlin:$flkVer")
}

java { toolchain.languageVersion.set(JavaLanguageVersion.of(25)) }

// Share the common branch sources (chemistry engine, registries, etc.)
sourceSets.main {
    kotlin.srcDir(rootProject.file("common/src/main/kotlin"))
    resources.srcDir(rootProject.file("common/src/main/resources"))
}
