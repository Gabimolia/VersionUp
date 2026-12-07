/**
 * Provides VersionUp's version model, component formatting, and version increment interfaces.
 */
module versionup.core {
  requires java.base; requires org.jspecify;

  exports io.github.gabimolia.versionup.bump;
  exports io.github.gabimolia.versionup.domain.components;
}
