/*
 * Copyright (c) 2026 Gabimolia
 * SPDX-License-Identifier: Apache-2.0
 */

package io.github.gabimolia.versionup.domain.components;

/**
 * A calendar version made up of a year, a month, and a micro number.
 *
 * <p>The month must be in the inclusive range 1 to 12. The year and micro fields accept any
 * {@code int} value.
 *
 * @param year  the year of the calendar version
 * @param month the month of the year, from 1 through 12
 * @param micro the trailing numeric field of the calendar version
 */
public record CalVerComponent(int year, int month, int micro) implements MainComponent {

  /**
   * Creates a calendar version component and validates its month.
   *
   * @param year  the year of the calendar version
   * @param month the month of the year, from 1 through 12
   * @param micro the trailing numeric field of the calendar version
   * @throws IllegalArgumentException if {@code month} is outside 1 through 12
   */
  public CalVerComponent {
    if (month > 12 || month < 1) {
      throw new IllegalArgumentException("Month has to be between 1 and 12");
    }
  }

  /**
   * Formats the fields as {@code year.month.micro} using the default formatting locale.
   *
   * <p>The year and month are zero-padded to minimum widths of four and two characters,
   * respectively. The micro field uses its decimal representation without padding.
   *
   * @return the formatted calendar version, for example {@code 2026.01.7} in an English locale
   */
  @Override
  public String render() {
    return "%04d.%02d.%d".formatted(year, month, micro);
  }
}
