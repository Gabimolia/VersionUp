/*
 * Copyright (c) 2026 Gabimolia
 * SPDX-License-Identifier: Apache-2.0
 */

package io.github.gabimolia.versionup.parse;

import io.github.gabimolia.versionup.domain.Version;

@FunctionalInterface
public interface VersionParser {

  Version parse(String version);

}
