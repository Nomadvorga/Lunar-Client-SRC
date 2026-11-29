package dev.renderhud.modules.lighting;

/** Render-thread bridge used by the lightmap mixin; it never writes GameOptions. */
public final class ClientLightingGammaBridge implements LightingGammaBridge {
    private volatile Float override;

    @Override
    public void setGammaOverride(float gamma) {
        if (!Float.isFinite(gamma) || gamma < 0.0f) throw new IllegalArgumentException("Invalid gamma");
        override = gamma;
    }

    @Override
    public void removeGammaOverride() {
        override = null;
    }

    @Override
    public Float gammaOverride() {
        return override;
    }
}
