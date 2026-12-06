package dev.lunarmodules.modules.chunkborders;

import dev.lunarmodules.core.HudColor;
import java.util.Objects;

/** Portable ChunkBorders owner, including its world geometry and legacy line helper. */
public final class ChunkBorders {
    public static final String ID = "CHUNK_BORDERS";
    public static final int KEYBIND_DEFAULT = 0; // bridge KEY_NONE; not a physical GLFW key
    public static final int EVENT_PRIORITY = 100;
    public record Keybind(int keyCode, boolean shift, boolean control, boolean alt) {}

    public static final class Settings {
        public Keybind toggleChunkBorders = new Keybind(KEYBIND_DEFAULT, false, false, false);
        public boolean grid = true;
        /** Source range [1,5], precision 1. */
        public float gridSize = 1.0f, gridLineThickness = 1.0f;
        public HudColor gridColor = HudColor.constant(0xffffff00);
        public boolean innerCorners = true;
        public float innerCornerThickness = 1.0f;
        public HudColor innerChunkCornerColor = HudColor.constant(0xff0000ff);
        public boolean outerCorners = true;
        public float outerCornerThickness = 1.0f;
        public HudColor outerChunkCornerColor = HudColor.constant(0xffff0000);
        public void setGridSize(float value) { gridSize = numericOption(value); }
        public void setGridLineThickness(float value) { gridLineThickness = numericOption(value); }
        public void setInnerCornerThickness(float value) { innerCornerThickness = numericOption(value); }
        public void setOuterCornerThickness(float value) { outerCornerThickness = numericOption(value); }
        private static float numericOption(float value) {
            if (Float.compare(value, 1.0f) < 0) value = 1.0f;
            if (Float.compare(value, 5.0f) > 0) value = 5.0f;
            return (float)Math.round(value * 1) / 1; // C_02697.m_09785, precision operand 1
        }
    }

    public enum MatrixPath { LEGACY, MODERN }
    public enum Pass { OUTER_CORNERS, GRID, INNER_CORNERS }
    public record BlockPosition(int x, int y, int z) {}
    public record Chunk(int x, int z) {}
    public record Origin(double x, double y, double z) {}
    /** World native methods supply the exact build heights and chunk lookup. */
    public interface ChunkWorld {
        Chunk chunkFromBlockCoordinates(BlockPosition localPlayerBlockPosition);
    }
    public interface BuildHeights {
        int minBuildHeight();
        int maxBuildHeight();
    }
    /** renderOrigin is dispatcher renderPos, not viewerPos, player position, or event XYZ. */
    public record Frame(Origin renderOrigin, BlockPosition localPlayerBlockPosition,
                        ChunkWorld localPlayerWorld, BuildHeights clientWorld,
                        int sourceVersion, MatrixPath matrixPath) {}
    public record Rgba(float red, float green, float blue, float alpha) {}

    /**
     * Only native commands are external. State names retain exact unresolved bridge IDs;
     * no guessed depth/blend/cull semantics are attached to them.
     */
    public interface Backend {
        void disableSource01601();
        void enableSource01600();
        void pushMatrix();
        void translate(double x, double y, double z);
        void popMatrix();
        Lines beginLines(Pass pass, float width, boolean sourceFlag);
    }
    public interface Lines extends AutoCloseable {
        void color(Rgba color);
        void line(double x1, double y1, double z1, double x2, double y2, double z2);
        void coloredLine(double x1, double y1, double z1, double x2, double y2, double z2, Rgba color);
        @Override void close();
    }
    @FunctionalInterface public interface VanillaChunkBorderControl {
        void setRenderChunkBorder(boolean value);
    }
    public interface EnablementSetting {
        boolean isEnabled();
        void setEnabled(boolean enabled);
    }

    private final Settings settings;
    private boolean enabled;
    private boolean visible = true; // source f_09076: transient, not a setting

    public ChunkBorders() { this(new Settings()); }
    public ChunkBorders(Settings settings) { this.settings = Objects.requireNonNull(settings); }
    public Settings settings() { return settings; }
    public boolean isEnabled() { return enabled; }
    public boolean isVisible() { return visible; }

    /** Effective module lifecycle callback; either transition turns off vanilla chunk borders. */
    public void setEnabled(boolean enabled, VanillaChunkBorderControl vanilla) {
        Objects.requireNonNull(vanilla).setRenderChunkBorder(false);
        this.enabled = enabled;
    }
    /** Bound option's press callback; native keybind subscription controls eligibility. */
    public void onToggleKeybind() { visible = !visible; }
    /** Global F3+G listener: exact unknown version predicate supplied without a guessed label. */
    public boolean onF3G(boolean sourceVersionPredicate, boolean keyDown, boolean keyG,
                         boolean f3Pressed, EnablementSetting enablementSetting) {
        if (!sourceVersionPredicate || !keyDown || !keyG || !f3Pressed || enablementSetting == null) return false;
        enablementSetting.setEnabled(!enablementSetting.isEnabled());
        return true;
    }

    /** No HUD/preview/replay/F1/F3 filter exists in the owner's world-render callback. */
    public boolean render(Frame frame, Backend backend) {
        Objects.requireNonNull(frame);
        if (!enabled || !visible || frame.renderOrigin == null) return false;
        Objects.requireNonNull(backend, "World render backend is required");
        ChunkWorld world = Objects.requireNonNull(frame.localPlayerWorld, "Source assumes a live player world");
        Objects.requireNonNull(frame.clientWorld, "Source assumes a live client world");
        Chunk chunk = Objects.requireNonNull(world.chunkFromBlockCoordinates(
                Objects.requireNonNull(frame.localPlayerBlockPosition)), "Source chunk lookup");
        Objects.requireNonNull(frame.matrixPath);
        // Reject invalid portable steps (including zero/negative steps that could hang the loops).
        if (settings.grid && (!(settings.gridSize > 0) || !Float.isFinite(settings.gridSize))) {
            throw new IllegalArgumentException("gridSize must be a finite positive source setting");
        }
        backend.disableSource01601();
        try {
            backend.pushMatrix();
            try {
                Origin o = frame.renderOrigin;
                if (frame.matrixPath == MatrixPath.LEGACY) {
                    backend.translate((float)-o.x, (float)-o.y, (float)-o.z);
                } else {
                    backend.translate(-o.x, -o.y, -o.z);
                }
                if (settings.outerCorners) corners(frame, backend, chunk, true);
                if (settings.grid) grid(frame, backend, chunk);
                if (settings.innerCorners) corners(frame, backend, chunk, false);
            } finally {
                backend.popMatrix();
            }
        } finally {
            // Source forces m_01243, rather than restoring the initial capability value.
            backend.enableSource01600();
        }
        return true;
    }

    private void corners(Frame frame, Backend backend, Chunk chunk, boolean outer) {
        int min = frame.clientWorld.minBuildHeight(), max = frame.clientWorld.maxBuildHeight();
        double cameraY = frame.renderOrigin.y;
        try (Lines lines = backend.beginLines(outer ? Pass.OUTER_CORNERS : Pass.INNER_CORNERS,
                outer ? settings.outerCornerThickness : settings.innerCornerThickness, false)) {
            lines.color(sample(outer ? settings.outerChunkCornerColor : settings.innerChunkCornerColor));
            if (outer) {
                int x = chunk.x - 1, z = chunk.z - 1;
                for (int i = 0; i <= 2; i++) for (int j = 0; j <= 2; j++) {
                    if (i != 1 || j != 1) verticalCorners(lines, x + i << 4, z + j << 4,
                            min, max, cameraY, split(frame.sourceVersion, cameraY, min, max));
                }
            } else {
                verticalCorners(lines, chunk.x << 4, chunk.z << 4, min, max, cameraY,
                        split(frame.sourceVersion, cameraY, min, max));
            }
        }
    }
    private static boolean split(int version, double cameraY, int min, int max) {
        return version > 7 && cameraY < max && cameraY > min;
    }
    private static void verticalCorners(Lines b, int x, int z, int min, int max, double y, boolean split) {
        double end = split ? y : max;
        b.line(x, min, z, x, end, z);
        b.line(x + 16, min, z, x + 16, end, z);
        b.line(x + 16, min, z + 16, x + 16, end, z + 16);
        b.line(x, min, z + 16, x, end, z + 16);
        if (split) {
            b.line(x, y, z, x, max, z);
            b.line(x + 16, y, z, x + 16, max, z);
            b.line(x + 16, y, z + 16, x + 16, max, z + 16);
            b.line(x, y, z + 16, x, max, z + 16);
        }
    }
    private void grid(Frame frame, Backend backend, Chunk chunk) {
        int min = frame.clientWorld.minBuildHeight(), max = frame.clientWorld.maxBuildHeight();
        double cameraY = frame.renderOrigin.y;
        int x = (chunk.x - 1) * 16 + 16, z = (chunk.z - 1) * 16 + 16;
        Rgba c = sample(settings.gridColor);
        double step = settings.gridSize / 2.0f; // float division BEFORE promotion to double
        try (Lines b = backend.beginLines(Pass.GRID, settings.gridLineThickness, false)) {
            b.color(c);
            boolean split = split(frame.sourceVersion, cameraY, min, max);
            for (double n = step; n < 16.0; n += step) {
                double end = split ? cameraY : max;
                b.coloredLine(x + n, min, z, x + n, end, z, c);
                b.coloredLine(x, min, z + n, x, end, z + n, c);
                b.coloredLine(x + 16, min, z + n, x + 16, end, z + n, c);
                b.coloredLine(x + n, min, z + 16, x + n, end, z + 16, c);
                if (split) {
                    b.coloredLine(x + n, cameraY, z, x + n, max, z, c);
                    b.coloredLine(x, cameraY, z + n, x, max, z + n, c);
                    b.coloredLine(x + 16, cameraY, z + n, x + 16, max, z + n, c);
                    b.coloredLine(x + n, cameraY, z + 16, x + n, max, z + 16, c);
                }
            }
            for (double y = min; y < max; y += step) {
                boolean inner = y % 16.0 == 0.0 && settings.innerCorners;
                Rgba levelColor = sample(inner ? settings.innerChunkCornerColor : settings.gridColor);
                b.coloredLine(x, y, z, x + 16, y, z, levelColor);
                b.coloredLine(x, y, z, x, y, z + 16, levelColor);
                b.coloredLine(x + 16, y, z, x + 16, y, z + 16, levelColor);
                b.coloredLine(x, y, z + 16, x + 16, y, z + 16, levelColor);
            }
        }
    }
    private static Rgba sample(HudColor color) {
        // C_02748 samples separately for every component, at source position 0.0f.
        return new Rgba((color.at(0.0f) >> 16 & 255) / 255.0f,
                (color.at(0.0f) >> 8 & 255) / 255.0f,
                (color.at(0.0f) & 255) / 255.0f,
                (color.at(0.0f) >> 24 & 255) / 255.0f);
    }
}
