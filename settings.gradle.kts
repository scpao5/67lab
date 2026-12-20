pluginManagement {
    repositories {
        mavenCentral()
        gradlePluginPortal()
        maven("https://maven.kikugie.dev/releases") { name = "Kikugie Releases" }
        maven("https://maven.kikugie.dev/snapshots") { name = "Kikugie Snapshots" }
        maven("https://maven.fabricmc.net/") { name = "Fabric" }
        maven("https://maven.architectury.dev") { name = "Architectury" }
        maven("https://maven.minecraftforge.net") { name = "Forge" }
        maven("https://maven.neoforged.net/releases/") { name = "NeoForge" }
    }
    plugins {
        id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
    }
}

plugins {
    id("dev.kikugie.stonecutter") version "0.9.8"
}

stonecutter {
    centralScript = "build.gradle.kts"
    kotlinController = true
    create(rootProject) {
        // Each loader branch carries the Minecraft versions it can actually target.
        branch("common")   { versions("1.20.1", "1.21.1", "26.4.1") }
        branch("fabric")   { versions("1.20.1", "1.21.1", "26.4.1") }
        branch("forge")    { versions("1.20.1", "1.21.1", "26.4.1") }
        branch("neoforge") { versions("1.21.1") }   // 1.20.1 is EOL; 26.x is beta-only for now

        // Pick the right build script per loader + era.
        //  1.x  era (1.20.1, 1.21.1): obfuscated -> remapping toolchain
        //  26.x era (26.4.1):         unobfuscated -> no mappings
        mapBuilds { branch, node ->
            val v = node.version
            val era = when {
                // 26.x is unobfuscated -> official names, no mappings
                v.startsWith("26.") -> "26"
                // Forge 1.21.1 & 26.x both use ForgeGradle 7 (requires Gradle 9)
                branch == "forge" && v == "1.21.1" -> "forge7"
                else -> "legacy"
            }
            // Node build scripts live in the branch directory -> relative path only.
            "build.$era.gradle.kts"
        }
    }
}

rootProject.name = "sslab"
