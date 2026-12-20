// 67 Laboratory - Fabric loader, 1.x era (obfuscated; remapping loom)
plugins {
    id("net.fabricmc.fabric-loom-remap") version "1.17.21"
    kotlin("jvm") version "2.5.0"
}

val mcVer = sc.current.version

val (fabricApiVer, javaVer) = when (mcVer) {
    "1.20.1" -> "0.92.13+1.20.1" to 17
    else     -> "0.116.19+1.21.1" to 21  // 1.21.1
}
val loaderVer = "0.20.1"
val flkVer = "1.14.4+kotlin.2.5.0"

base { archivesName.set("sslab-fabric-$mcVer") }

repositories {
    maven("https://dl.cloudsmith.io/public/geckolib3/geckolib/maven/") {
        name = "GeckoLib"
        content {
            includeGroup("software.bernie.geckolib")
            includeGroup("com.eliotlash.mclib")
        }
    }
}

dependencies {
    minecraft("com.mojang:minecraft:$mcVer")
    // Official Mojang names, matching Forge/NeoForge and 26.x -> one codebase for all.
    mappings(loom.officialMojangMappings())
    modImplementation("net.fabricmc:fabric-loader:$loaderVer")
    modImplementation("net.fabricmc.fabric-api:fabric-api:$fabricApiVer")
    implementation("net.fabricmc:fabric-language-kotlin:$flkVer")
    // GeckoLib 4 (1.20.1 -> 4.8.6, 1.21.1 -> 4.9.6)
    modImplementation("software.bernie.geckolib:geckolib-fabric-$mcVer:${geckolib4Ver(mcVer)}")
}

fun geckolib4Ver(v: String): String = if (v == "1.20.1") "4.8.6" else "4.9.6"

java { toolchain.languageVersion.set(JavaLanguageVersion.of(javaVer)) }

// Share the common branch sources (science engine, registries, etc.)

// Expand ${...} placeholders in mod metadata files.
tasks.processResources {
    val props = mapOf(
        "mod_id" to project.property("mod_id"),
        "mod_version" to project.property("mod_version"),
        "mod_name" to project.property("mod_name"),
        "mod_description" to project.property("mod_description"),
        "mod_author" to project.property("mod_author"),
        "loader_version" to loaderVer,
        "minecraft_version" to mcVer,
    )
    inputs.properties(props)
    filesMatching(listOf("fabric.mod.json", "META-INF/mods.toml", "META-INF/neoforge.mods.toml")) {
        expand(props)
    }
}

// Let Stonecutter add its generated (processed) sources to the main source set.
sc.tasks.configureSource(sourceSets.main.get())

// Make sure Stonecutter has generated the processed sources before compiling.
tasks.named("compileKotlin") {
    dependsOn("stonecutterGenerate")
}

