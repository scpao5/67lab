// 67 Chemistry Laboratory - central build script (Stonecutter)
// Per-version build logic lives in versions/<version>/build.gradle.kts

allprojects {
    group = property("mod_group") as String
    version = property("mod_version") as String
}
