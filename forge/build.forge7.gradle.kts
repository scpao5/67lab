// 67 Laboratory - Forge loader, 1.21.1 (ForgeGradle 7, obfuscated -> mappings)
plugins {
    id("net.minecraftforge.gradle") version "[7.0.17,8)"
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
    implementation("net.minecraftforge:forge:$mcVer-$forgeVer")
}

java { toolchain.languageVersion.set(JavaLanguageVersion.of(21)) }

// Share the common branch sources (science engine, registries, etc.)
sourceSets.main {
    kotlin.srcDir(rootProject.file("common/src/main/kotlin"))
    resources.srcDir(rootProject.file("common/src/main/resources"))
    kotlin.srcDir(rootProject.file("forge/src/main/kotlin"))
    resources.srcDir(rootProject.file("forge/src/main/resources"))
}

// Expand ${...} placeholders in mod metadata files.
tasks.processResources {
    val props = mapOf(
        "mod_id" to project.property("mod_id"),
        "mod_version" to project.property("mod_version"),
        "mod_name" to project.property("mod_name"),
        "mod_description" to project.property("mod_description"),
        "mod_author" to project.property("mod_author"),
    )
    inputs.properties(props)
    filesMatching(listOf("fabric.mod.json", "META-INF/mods.toml", "META-INF/neoforge.mods.toml")) {
        expand(props)
    }
}
