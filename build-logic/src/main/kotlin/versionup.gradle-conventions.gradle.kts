/*
 * Copyright (c) 2026 Gabimolia
 * SPDX-License-Identifier: Apache-2.0
 */

import com.diffplug.spotless.LineEnding
import java.nio.charset.StandardCharsets
import java.time.OffsetDateTime
import java.time.ZoneOffset
import org.apache.tools.ant.filters.ReplaceTokens
import org.gradle.accessors.dm.LibrariesForLibs
import org.gradle.api.tasks.testing.logging.TestExceptionFormat
import org.gradle.api.tasks.testing.logging.TestLogEvent
import org.gradle.api.tasks.testing.logging.TestStackTraceFilter
import org.gradle.jvm.tasks.Jar

plugins {
  checkstyle
  `java-library`
  id("com.diffplug.spotless")
}

val libs = extensions.getByType(LibrariesForLibs::class)

java {
  sourceCompatibility = JavaVersion.VERSION_27
  targetCompatibility = JavaVersion.VERSION_27
  toolchain {
    vendor = JvmVendorSpec.AZUL
    languageVersion = JavaLanguageVersion.of(27)
  }
}

tasks {
  withType<Jar>().configureEach {
    manifest.attributes(
      "Implementation-Title" to "VersionUp",
      "Implementation-Vendor" to "Gabimolia",
      "Implementation-Version" to project.version,
      "Build-Time" to OffsetDateTime.now(ZoneOffset.UTC).toString(),
    )
  }

  withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
    options.isIncremental = true
    options.compilerArgs.add("-proc:full")
    options.compilerArgs.add("-parameters")
    options.compilerArgs.add("--enable-preview")
  }

  compileJava {
    options.compilerArgs.addAll(
      listOf(
        "-Xlint:all",         // enable all warnings
        "-Xlint:-serial",     // reduce warning size for the following warning types
        "-Xlint:-module",
        "-Xlint:-preview",
        "-Xlint:-unchecked",
        "-Xlint:-classfile",
        "-Xlint:-processing",
        "-Xlint:-deprecation",
        "-Xlint:-requires-automatic",
        "-Xlint:-missing-explicit-ctor",
        "-Xlint:-requires-transitive-automatic",
      )
    )
  }

  processResources {
    val tokens = mapOf("project.version" to version)
    inputs.properties(tokens)
    filesMatching("*.yaml") {
      filter(ReplaceTokens::class, mapOf("tokens" to tokens))
    }
  }

  test {
    useJUnitPlatform()
    jvmArgs(
      "--enable-preview",
      "--enable-native-access=ALL-UNNAMED",
      "--sun-misc-unsafe-memory-access=deny",
      "--add-opens=java.base/java.lang=ALL-UNNAMED",
      "--add-opens=java.base/java.util=ALL-UNNAMED",
    )
    outputs.upToDateWhen { false } // forces re-running of tests
    testLogging {
      exceptionFormat = TestExceptionFormat.FULL
      events(*TestLogEvent.entries.toTypedArray())
      stackTraceFilters(TestStackTraceFilter.TRUNCATE)
    }
    finalizedBy(jacocoTestReport)
  }

  checkstyle {
    maxErrors = 0
    maxWarnings = 0
    configFile = rootProject.isolated.projectDirectory.file("checkstyle.xml").asFile
  }

  // disable checkstyle for test files
  checkstyleTest {
    enabled = false
  }
}

spotless {
  java {
    endWithNewline()
    removeUnusedImports()
    lineEndings = LineEnding.UNIX
    encoding = StandardCharsets.UTF_8
    licenseHeaderFile(project.isolated.rootProject.projectDirectory.file("LICENSE_HEADER"))
    target("src/**/*.java")
  }
}

checkstyle {
  toolVersion = libs.versions.checkstyleTools.get()
}

// add all compileOnly dependencies to the test classpath as well
configurations {
  testCompileClasspath {
    extendsFrom(compileOnly.get(), compileOnlyApi.get())
  }
  testRuntimeClasspath {
    extendsFrom(compileOnly.get(), compileOnlyApi.get())
  }
}

// just drop checkstyle from the classpath, it's not needed anyway
configurations.all {
  exclude("org.checkerframework", "checker-qual")
}
