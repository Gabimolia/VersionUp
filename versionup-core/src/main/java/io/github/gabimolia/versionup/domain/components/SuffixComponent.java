/*
 * Copyright (c) 2026 Gabimolia
 * SPDX-License-Identifier: Apache-2.0
 */

package io.github.gabimolia.versionup.domain.components;

/**
 * An affix whose spacer precedes its value.
 *
 * <p>For example, the value {@code rc.1} and spacer {@code -} render as {@code -rc.1}.
 * An empty spacer appends the value directly to the preceding component.
 *
 * @param value  the text to append, which may be empty or {@code null}
 * @param spacer the separator before the value, which may be empty or {@code null}
 */
public record SuffixComponent(String value, String spacer)
  implements AffixComponent {
  /**
   * Concatenates the stored spacer and value in that order. Each {@code null} operand contributes
   * the literal text {@code "null"} through Java string concatenation.
   *
   * @return the spacer followed by the value
   */
  @Override
  public String render() {
    return spacer + value;
  }
}
