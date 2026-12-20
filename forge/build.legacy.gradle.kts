// 67 Laboratory - Forge loader, 1.20.1 (ModDevGradle legacyforge)
plugins {
    id("net.neoforged.moddev.legacyforge") version "2.0.91"
    kotlin("jvm") version "2.5.0"
}

val mcVer = sc.current.version
val forgeVer = "1.20.1-47.4.10"

legacyForge {
    version = forgeVer
}

repositories {
    maven("https://dl.cloudsmith.io/public/geckolib3/geckolib/maven/") {
        name = "GeckoLib"
        content {
            includeGroupByRegex("software\\.bernie.*")
            includeGroup("com.eliotlash.mclib")
        }
    }
}

dependencies {
    // GeckoLib 4 for 1.20.1
    modImplementation("software.bernie.geckolib:geckolib-forge-1.20.1:4.8.6")
    implementation("com.eliotlash.mclib:mclib:20")
}

java { toolchain.languageVersion.set(JavaLanguageVersion.of(17)) }

// Share the common branch sources (science engine, registries, etc.)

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

// Let Stonecutter add its generated (processed) sources to the main source set.
sc.tasks.configureSource(sourceSets.main.get())

// Make sure Stonecutter has generated the processed sources before compiling.
tasks.named("compileKotlin") {
    dependsOn("stonecutterGenerate")
}
