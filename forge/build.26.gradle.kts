// 67 Chemistry Laboratory - Forge loader, 26.4.1 (ForgeGradle 7)
// 26.1+ ships unobfuscated -> official names, no mappings; Java 25.
plugins {
    id("net.minecraftforge.gradle") version "[7.0.17,8)"
    kotlin("jvm") version "2.3.21"
}

val mcVer = sc.current.version
val forgeVer = "68.0.1"

base { archivesName.set("sslab-forge-$mcVer") }

repositories {
    maven("https://maven.minecraftforge.net/")
    mavenCentral()
}

dependencies {
    implementation("net.minecraftforge:forge:$mcVer-$forgeVer")
}

java { toolchain.languageVersion.set(JavaLanguageVersion.of(25)) }

// Share the common branch sources (chemistry engine, registries, etc.)
sourceSets.main {
    kotlin.srcDir(rootProject.file("common/src/main/kotlin"))
    resources.srcDir(rootProject.file("common/src/main/resources"))
}
