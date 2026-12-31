import buildlogic.Utils

plugins {
    id("build.fabric")
    id("build.publish")
}

Utils.setupResources(project, rootProject, "fabric.mod.json")

dependencies {

    minecraft("com.mojang:minecraft:${project.findProperty("minecraft-version")}")
    implementation("net.fabricmc:fabric-loader:${project.findProperty("fabric-loader-version")}")

    listOf(
        "fabric-api-base",
        "fabric-resource-loader-v0",
        "fabric-lifecycle-events-v1"
    ).forEach { mod ->
        implementation(include(fabricApi.module(mod, "${project.findProperty("fabric-api-version")}")!!)!!)
    }

    compileOnly(libs.jetbrains.annotations)

    shadow(project(":api")) {
        isTransitive = false
    }
    shadow(project(":lang")) {
        isTransitive = false
    }

    implementation(project(":api"))
    implementation(project(":lang"))
    implementation(libs.midnightcfg.api)
    implementation(libs.midnightcfg.api)
    implementation(libs.midnightcfg.api.sql)
    implementation(libs.midnightcfg.api.sqlv2)
    implementation(libs.midnightcfg.codec.json)
    implementation(libs.midnightcfg.minecraft)
    implementation("dev.jwall64:databridge:0.13.0-SNAPSHOT")

    // Gametest API modules
    val testApiModules = listOf(
        "fabric-gametest-api-v1",
        "fabric-registry-sync-v0"
    )
    for(mod in testApiModules) {
        gametestImplementation(fabricApi.module(mod, "${project.findProperty("fabric-api-version")}"))
    }
}
