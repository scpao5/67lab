// 67 Laboratory - Forge loader, 1.21.1 (ForgeGradle 7, obfuscated -> mappings)
plugins {
    id("net.minecraftforge.gradle") version "[7.0.17,8)"
    kotlin("jvm") version "2.5.0"
}

val mcVer = sc.current.version
val forgeVer = "52.1.21"

base { archivesName.set("sslab-forge-$mcVer") }

minecraft {
    mappings("official", mcVer)
}

repositories {
    minecraft.mavenizer(this)
    maven("https://maven.minecraftforge.net/")
    maven("https://libraries.minecraft.net/")
    mavenCentral()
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
    implementation(minecraft.dependency("net.minecraftforge:forge:$mcVer-$forgeVer"))
    // GeckoLib 4 for 1.21.1
    implementation(minecraft.dependency("software.bernie.geckolib:geckolib-forge-1.21.1:4.9.6"))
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
