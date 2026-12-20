// 67 Chemistry Laboratory - Forge loader, 1.21.1 (ForgeGradle 6)
// NOTE: ForgeGradle 6 requires Gradle 8.x; CI switches the wrapper for this node.
plugins {
    id("net.minecraftforge.gradle") version "[6.0.31,7)"
    kotlin("jvm") version "2.3.21"
}

val mcVer = sc.current.version
val forgeVer = "52.1.21"

base { archivesName.set("sslab-forge-$mcVer") }

minecraft {
    mappings("official", mcVer)
}

repositories {
    maven("https://maven.minecraftforge.net/")
    mavenCentral()
}

dependencies {
    minecraft("net.minecraftforge:forge:$mcVer-$forgeVer")
}

java { toolchain.languageVersion.set(JavaLanguageVersion.of(21)) }
