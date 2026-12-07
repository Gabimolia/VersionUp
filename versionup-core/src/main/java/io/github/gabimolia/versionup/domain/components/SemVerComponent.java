/*
 * Copyright (c) 2026 Gabimolia
 * SPDX-License-Identifier: Apache-2.0
 */

package io.github.gabimolia.versionup.domain.components;

/**
 * The major, minor, and patch numbers of a semantic version.
 *
 * <p>Each number is a non-negative integer. Text such as a pre-release identifier can be represented
 * separately by a {@link SuffixComponent}.
 *
 * @param major the major version number
 * @param minor the minor version number
 * @param patch the patch version number
 */
public record SemVerComponent(int major, int minor, int patch)
  implements MainComponent {

  /**
   * Creates a semantic version component from three non-negative numbers.
   *
   * @param major the major version number
   * @param minor the minor version number
   * @param patch the patch version number
   * @throws IllegalArgumentException if any number is negative
   */
  public SemVerComponent {
    if (major < 0 || minor < 0 || patch < 0) {
      throw new IllegalArgumentException(
        "Version numbers must be non negative"
      );
    }
  }

  /**
   * Formats the three numbers as {@code major.minor.patch}, using decimal digits and dots.
   *
   * @return the unpadded numeric version, for example {@code 1.2.0}
   */
  @Override
  public String render() {
    return major + "." + minor + "." + patch;
  }
}
