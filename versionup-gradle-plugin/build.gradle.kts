plugins {
  `java-gradle-plugin`
  id("versionup.gradle-conventions")
}

dependencies {
  implementation(projects.versionupCore)
}

gradlePlugin {
  plugins {
    create("versionUp") {
      id = "io.github.gabimolia.versionup"
      implementationClass =
        "io.github.gabimolia.versionup.gradle.VersionUpPlugin"

      displayName = "VersionUp"
      description = "Effortless version management for Gradle."
    }
  }
}
