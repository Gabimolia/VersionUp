/*
 * Copyright (c) 2026 Gabimolia
 * SPDX-License-Identifier: Apache-2.0
 */

package io.github.gabimolia.versionup.gradle.extension;

import org.gradle.api.provider.Property;

import javax.inject.Inject;

abstract public class VersionComponent {
  private final Type componentType;

  @Inject
  public VersionComponent(Type componentType) {
    this.componentType = componentType;
  }

  public Type getComponentType() {
    return componentType;
  }

  abstract public Property<String> value();

  abstract public Property<String> spacer();

  public enum Type { PREFIX, SUFFIX }
}
