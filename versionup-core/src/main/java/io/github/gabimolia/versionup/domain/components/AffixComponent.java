/*
 * Copyright (c) 2026 Gabimolia
 * SPDX-License-Identifier: Apache-2.0
 */

package io.github.gabimolia.versionup.domain.components;

/**
 * Text that can appear before or after a main version component.
 *
 * <p>The affix owns the separator next to its value. A {@link PrefixComponent} renders the spacer
 * after its value, and a {@link SuffixComponent} renders the spacer before its value. An empty
 * spacer joins the affix directly to the adjacent component.
 */
public sealed interface AffixComponent extends VersionComponent
  permits PrefixComponent, SuffixComponent {

  /**
   * Returns the text of the affix itself.
   *
   * @return the stored value without its spacer, which may be empty or {@code null}
   */
  String value();

  /**
   * Returns the separator contributed by this affix.
   *
   * @return the stored separator, which may be empty or {@code null}
   */
  String spacer();
}
