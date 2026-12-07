/*
 * Copyright (c) 2026 Gabimolia
 * SPDX-License-Identifier: Apache-2.0
 */

package io.github.gabimolia.versionup.gradle.extensions;

import org.gradle.api.provider.Property;

/**
 * Holds the semantic version format configured through {@link VersionUpExtension#semVer}.
 *
 * <p>The format is currently stored as a Gradle property. Its syntax and interpretation are
 * pending the semantic version parser implementation.
 */
abstract public class SemVerConfig {

  /**
   * Exposes the configurable format for the semantic version.
   *
   * @return the string property for the format, which can be unset
   */
  abstract public Property<String> format();

}
