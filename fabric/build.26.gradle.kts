// 67 Laboratory - Fabric loader, 26.x era (unobfuscated; no mappings)
plugins {
    id("net.fabricmc.fabric-loom") version "1.20.1"
    kotlin("jvm") version "2.5.0"
}

val mcVer = sc.current.version
val loaderVer = "0.20.1"
val fabricApiVer = "0.170.0+26.4.1"
val flkVer = "1.14.4+kotlin.2.5.0"

base { archivesName.set("sslab-fabric-$mcVer") }

repositories {
    maven("https://dl.cloudsmith.io/public/geckolib3/geckolib/maven/") {
        name = "GeckoLib"
        content {
            includeGroup("com.geckolib")
        }
    }
}

dependencies {
    minecraft("com.mojang:minecraft:$mcVer")
    // 26.1+ ships unobfuscated -> no mappings line
    implementation("net.fabricmc:fabric-loader:$loaderVer")
    implementation("net.fabricmc.fabric-api:fabric-api:$fabricApiVer")
    implementation("net.fabricmc:fabric-language-kotlin:$flkVer")
    // GeckoLib 5 (26.4 -> 5.6)
    implementation("com.geckolib:geckolib-fabric-$mcVer:5.6")
}

java { toolchain.languageVersion.set(JavaLanguageVersion.of(25)) }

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
