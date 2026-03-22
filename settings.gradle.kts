import dev.scaffoldit.hytale.wire.HytaleManifest

rootProject.name = "Computation"

plugins {
    // See documentation on https://scaffoldit.dev
    id("dev.scaffoldit") version "0.2.+"
}

// Would you like to do a split project?
// Create a folder named "common", then configure details with `common { }`

hytale {
    usePatchline("release")
    useVersion("latest")

    repositories {
        // Any external repositories besides: MavenLocal, MavenCentral, HytaleMaven, and CurseMaven
    }

    dependencies {
        // Any external dependency you also want to include
    }

    manifest {
        Group = "TechTastic"
        Name = "Computation"
        Main = "io.github.techtastic.computation.ComputationPlugin"
        Version = "1.0.0"
        Description = "Adding multi-language Computers to Hytale!"
        Authors = listOf(HytaleManifest.Author("TechTastic"))
        Website = "https://github.com/TechTastic/Computation"
    }
}
