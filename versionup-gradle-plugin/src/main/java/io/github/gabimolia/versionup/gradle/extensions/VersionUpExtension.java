/*
 * Copyright (c) 2026 Gabimolia
 * SPDX-License-Identifier: Apache-2.0
 */

package io.github.gabimolia.versionup.gradle.extensions;

import org.gradle.api.Action;
import org.gradle.api.tasks.Nested;

/**
 * Groups the Gradle configuration for calendar and semantic versions.
 *
 * <p>Each scheme has a nested configuration object. The corresponding configuration method
 * immediately applies the supplied Gradle action to that object.
 */
abstract public class VersionUpExtension {

  /**
   * Returns the nested calendar version settings.
   *
   * @return the configuration for calendar version formats
   */
  @Nested
  abstract public CalVerConfig calVerConfig();

  /**
   * Returns the nested semantic version settings.
   *
   * @return the configuration for semantic version formats
   */
  @Nested
  abstract public SemVerConfig semVerConfig();

  /**
   * Applies an action to the existing semantic version configuration.
   *
   * @param action the configuration action to run immediately
   */
  public void semVer(Action<? super SemVerConfig> action) {
    action.execute(semVerConfig());
  }

  /**
   * Applies an action to the existing calendar version configuration.
   *
   * @param action the configuration action to run immediately
   */
  public void calVer(Action<? super CalVerConfig> action) {
    action.execute(calVerConfig());
  }

}
