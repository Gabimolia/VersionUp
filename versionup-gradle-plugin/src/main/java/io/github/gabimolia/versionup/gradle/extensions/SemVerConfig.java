/*
 * Copyright (c) 2026 Gabimolia
 * SPDX-License-Identifier: Apache-2.0
 */

package io.github.gabimolia.versionup.gradle.extension;

import org.gradle.api.provider.Property;

abstract public class SemVerConfig {

  abstract public Property<String> format();

}
