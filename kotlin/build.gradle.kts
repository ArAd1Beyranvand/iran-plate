import org.jetbrains.kotlin.gradle.ExperimentalWasmDsl
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    kotlin("multiplatform") version "2.2.20"
    id("com.vanniktech.maven.publish") version "0.34.0"
}

group = "io.github.arad1beyranvand"
version = "0.6.1"

// What a plate paints from files (a seal, a sticker), on the classpath where plate_core looks: packages/iran_plate/assets/.
val plateAssets = tasks.register<Sync>("plateAssets") {
    from("../flutter/assets")
    into(layout.buildDirectory.dir("plateAssets/packages/iran_plate/assets"))
}

kotlin {
    jvmToolchain(21)
    jvm { compilerOptions { jvmTarget.set(JvmTarget.JVM_11); freeCompilerArgs.add("-Xjdk-release=11") } }
    js(IR) { browser() }
    @OptIn(ExperimentalWasmDsl::class)
    wasmJs { browser() }

    sourceSets {
        commonMain {
            resources.srcDir(plateAssets.map { layout.buildDirectory.dir("plateAssets") })
            dependencies { api("io.github.arad1beyranvand:plate_core:0.1.0") }
        }
        // The vector tests use the harness in plate_core's gallery build, which compiles every country: they run there.
        jvmTest { kotlin.setSrcDirs(emptyList<String>()) }
    }
}

mavenPublishing {
    publishToMavenCentral(automaticRelease = true)
    if (providers.gradleProperty("signingInMemoryKey").isPresent || providers.gradleProperty("signing.keyId").isPresent) signAllPublications()  // dry runs have no key
    coordinates("io.github.arad1beyranvand", "iran_plate", "0.6.1")
    pom {
        name.set("iran_plate")
        description.set("Licence plates of Iran: specs, themes and validator for the plates library.")
        url.set("https://github.com/ArAd1Beyranvand/iran-plate")
        licenses { license { name.set("MIT License"); url.set("https://opensource.org/licenses/MIT") } }
        developers { developer { id.set("arad1beyranvand"); name.set("ArAd Beyranvand") } }
        scm { url.set("https://github.com/ArAd1Beyranvand/iran-plate"); connection.set("scm:git:https://github.com/ArAd1Beyranvand/iran-plate.git") }
    }
}
