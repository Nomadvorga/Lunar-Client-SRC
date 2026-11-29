package dev.renderhud.modules;

/** Base for small modules whose options are plain public fields persisted as one JSON object. */
public abstract class SimpleModuleSettings {
    public boolean enabled = false;

    /** Clamps every option into its recovered range. */
    public void normalize() {
    }
}
