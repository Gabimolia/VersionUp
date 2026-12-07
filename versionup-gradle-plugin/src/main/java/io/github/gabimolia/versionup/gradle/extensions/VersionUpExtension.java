/*
 * Copyright (c) 2026 Gabimolia
 * SPDX-License-Identifier: Apache-2.0
 */

package io.github.gabimolia.versionup.gradle.extension;

import org.gradle.api.Action;

abstract public class VersionUpExtension {

  abstract public CalVerConfig calVerConfig();

  abstract public SemVerConfig semVerConfig();

  public void semVer(Action<? super SemVerConfig> action) {
    action.execute(semVerConfig());
  }

  public void calVer(Action<? super CalVerConfig> action) {
    action.execute(calVerConfig());
  }

}
