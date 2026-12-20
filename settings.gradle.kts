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
        fun mc(version: String, vararg loaders: String) {
            for (loader in loaders) version("$version-$loader", version)
        }
        mc("1.20.1", "fabric", "forge", "neoforge")
        mc("1.21.1", "fabric", "forge", "neoforge")
        mc("26.4.1", "fabric", "forge", "neoforge")
        vcsVersion = "1.21.1-fabric"
    }
}

rootProject.name = "sslab"
