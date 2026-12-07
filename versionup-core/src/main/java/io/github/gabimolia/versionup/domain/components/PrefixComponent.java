/*
 * Copyright (c) 2026 Gabimolia
 * SPDX-License-Identifier: Apache-2.0
 */

package io.github.gabimolia.versionup.domain.components;

/**
 * An affix whose spacer follows its value.
 *
 * <p>For example, the value {@code release} and spacer {@code -} render as {@code release-}.
 * An empty spacer supports a prefix such as {@code v} immediately followed by the main component.
 *
 * @param value  the text to prepend, which may be empty or {@code null}
 * @param spacer the separator after the value, which may be empty or {@code null}
 */
public record PrefixComponent(String value, String spacer)
  implements AffixComponent {

  /**
   * Concatenates the stored value and spacer in that order. Each {@code null} operand contributes
   * the literal text {@code "null"} through Java string concatenation.
   *
   * @return the value followed by the spacer
   */
  @Override
  public String render() {
    return value + spacer;
  }
}
