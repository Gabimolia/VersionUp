/*
 * Copyright (c) 2026 Gabimolia
 * SPDX-License-Identifier: Apache-2.0
 */

package io.github.gabimolia.versionup.gradle;

import io.github.gabimolia.versionup.gradle.extensions.VersionComponent;
import io.github.gabimolia.versionup.gradle.tasks.PrintVersionTask;
import org.gradle.api.Plugin;
import org.gradle.api.Project;
import org.jspecify.annotations.NonNull;

/**
 * Registers version configuration and reporting for the Gradle project that applies VersionUp.
 *
 * <p>The plugin registers a named container of affix definitions as the {@code components}
 * extension and registers {@code printVersion} to report the project's version.
 */
@SuppressWarnings("unused")
public class VersionUpPlugin implements Plugin<Project> {
  /**
   * Adds the {@code components} extension and lazily registers the {@code printVersion} task.
   *
   * <p>The component factory passes each requested entry name to Gradle's object factory. The task
   * obtains the project version through a provider that calls {@code toString()} on the version
   * object when the input is queried.
   *
   * @param project the project that receives the extension and task
   */
  @Override
  public void apply( final Project project) {
    var objects = project.getObjects();

    var versionComponentContainer =
      objects.domainObjectContainer(VersionComponent.class, name -> objects.newInstance(VersionComponent.class, name));
    project.getExtensions().add("components", versionComponentContainer);

    // Register Tasks
    project.getTasks().register(
      "printVersion",
      PrintVersionTask.class,
      task ->
        task.getVersion().set(
          project.provider(() -> project.getVersion().toString())
        )
    );
  }
}
