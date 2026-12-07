/*
 * Copyright (c) 2026 Gabimolia
 * SPDX-License-Identifier: Apache-2.0
 */

package io.github.gabimolia.versionup.domain.components;

/**
 * The numeric part of a version, independent of any prefix or suffix.
 *
 * <p>{@link SemVerComponent} uses major, minor, and patch numbers. {@link CalVerComponent} uses a
 * year, a month, and a micro number. Each scheme defines its own validation and formatting rules.
 */
public sealed interface MainComponent extends VersionComponent
  permits SemVerComponent, CalVerComponent {
}
