package dev.renderhud.modules.lighting;

/** Narrow bridge mirroring Lunar's set/remove gamma override contract. */
public interface LightingGammaBridge {
    void setGammaOverride(float gamma);

    void removeGammaOverride();

    /** Returns the current override, or {@code null} when vanilla gamma applies. */
    Float gammaOverride();
}
