package dev.lunarmodules.modules.shields;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

/** Recovered shared cosmetic consumer pieces that actually reach Shields' tint hook. */
public final class ShieldCosmetics {
    public record Texture(String domain, String path) {
        public Texture { Objects.requireNonNull(domain); Objects.requireNonNull(path); }
    }
    public record Candidate(Texture texture, String molangExpression) {}
    @FunctionalInterface public interface MolangEvaluator { double evaluate(String expression); }
    public interface Matrix {
        void scale(float x, float y, float z);
        void translate(double x, double y, double z);
        void euler(float x, float y, float z);
    }
    private ShieldCosmetics() {}
    /** C_02863.m_13307: substring test is case-sensitive; preserve dev asset domains. */
    public static Texture normalizeTexture(Texture texture) {
        return texture != null && !texture.domain().equals("lunar-jit") && !texture.path().contains("dev_cosmetics")
                ? new Texture("lunar-jit", texture.path()) : texture;
    }
    /** C_02314.m_11264: first exact 1.0 match; otherwise first resource, even with an evaluator. */
    public static Texture selectResource(List<Candidate> resources, MolangEvaluator evaluator) {
        if (evaluator != null) for (Candidate c : resources) if (evaluator.evaluate(c.molangExpression()) == 1.0) return c.texture();
        return resources.get(0).texture();
    }
    /** C_01857.m_01464: no evaluator or absent selected model means an empty texture optional. */
    public static Optional<Texture> layerTexture(boolean modelProviderPresent, List<Candidate> resources, MolangEvaluator evaluator) {
        if (evaluator == null || !modelProviderPresent) return Optional.empty();
        return Optional.ofNullable(selectResource(resources, evaluator));
    }
    /** C_01852.m_08232's held cosmetic frame, inside the caller-owned source matrix scopes. */
    public static void firstPersonHeldFrame(Matrix matrix) {
        matrix.scale(-1.0F, 1.0F, -1.0F);
        matrix.translate(0.12F, 1.52F, -0.03F);
        matrix.euler(-1.67F, -180.0F, -175.0F);
    }
}
