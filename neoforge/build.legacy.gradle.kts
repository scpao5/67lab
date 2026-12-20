// 67 Laboratory - NeoForge loader, 1.21.1 (the only NeoForge target)
plugins {
    id("net.neoforged.moddev") version "2.0.144"
    kotlin("jvm") version "2.5.0"
}

val mcVer = sc.current.version
val neoVer = "21.1.268"

neoForge {
    version = neoVer
}

repositories {
    maven("https://dl.cloudsmith.io/public/geckolib3/geckolib/maven/") {
        name = "GeckoLib"
        content {
            includeGroup("software.bernie.geckolib")
        }
    }
}

dependencies {
    // GeckoLib 4 for 1.21.1 (NeoForge)
    implementation("software.bernie.geckolib:geckolib-neoforge-1.21.1:4.9.6")
    interfaceInjectionData("software.bernie.geckolib:geckolib-neoforge-1.21.1:4.9.6")
}

java { toolchain.languageVersion.set(JavaLanguageVersion.of(21)) }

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
