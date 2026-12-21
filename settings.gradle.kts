pluginManagement {
    repositories {
        gradlePluginPortal()
        maven {
            name = "centralSnapshots"
            url = uri("https://central.sonatype.com/repository/maven-snapshots/")
            mavenContent { snapshotsOnly() }
        }
    }
}

rootProject.name = "clearwave-kotest-example"
