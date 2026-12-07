/*
 * Copyright (c) 2026 Gabimolia
 * SPDX-License-Identifier: Apache-2.0
 */

package io.github.gabimolia.versionup.domain.components;

/**
 * A part of a version with its own textual representation.
 *
 * <p>A {@link MainComponent} represents the numeric version. An {@link AffixComponent} represents
 * surrounding text and carries its own separator.
 */
public sealed interface VersionComponent
  permits MainComponent, AffixComponent {

  /**
   * Formats this component as it appears within a version.
   *
   * @return the component text, including any separator contributed by this component
   */
  String render();
}
