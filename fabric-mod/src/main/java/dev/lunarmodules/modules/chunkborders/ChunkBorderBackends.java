package dev.lunarmodules.modules.chunkborders;

import java.util.Objects;

/** Recovered C_00373/C_00388 dispatch; only actual native operations remain external. */
public final class ChunkBorderBackends {
    private ChunkBorderBackends() {}

    public interface MatrixState {
        void disableSource01601();
        void enableSource01600();
        void pushMatrix();
        void popMatrix();
    }
    /** Bound to the original legacy matrix API and C_00452 vertex buffer. */
    public interface LegacyNative extends MatrixState, LegacyLines.Backend {
        void translate(float x, float y, float z);
    }
    /** Bound to the exact modern context; C_00471.C_00473 is external. */
    public interface ModernNative extends MatrixState {
        void translate(double x, double y, double z);
        ChunkBorders.Lines beginSource01659(float width, boolean sourceFlag);
    }

    public static ChunkBorders.Backend legacy(LegacyNative commands) {
        Objects.requireNonNull(commands);
        return new ChunkBorders.Backend() {
            public void disableSource01601() { commands.disableSource01601(); }
            public void enableSource01600() { commands.enableSource01600(); }
            public void pushMatrix() { commands.pushMatrix(); }
            public void translate(double x, double y, double z) {
                commands.translate((float)x, (float)y, (float)z);
            }
            public void popMatrix() { commands.popMatrix(); }
            public ChunkBorders.Lines beginLines(ChunkBorders.Pass pass, float width, boolean sourceFlag) {
                // C_00373.m_01389 ignores its boolean; construction/lifecycle are portable.
                return new LegacyLines(commands, width);
            }
        };
    }

    public static ChunkBorders.Backend modern(ModernNative commands) {
        Objects.requireNonNull(commands);
        return new ChunkBorders.Backend() {
            public void disableSource01601() { commands.disableSource01601(); }
            public void enableSource01600() { commands.enableSource01600(); }
            public void pushMatrix() { commands.pushMatrix(); }
            public void translate(double x, double y, double z) { commands.translate(x, y, z); }
            public void popMatrix() { commands.popMatrix(); }
            public ChunkBorders.Lines beginLines(ChunkBorders.Pass pass, float width, boolean sourceFlag) {
                return Objects.requireNonNull(commands.beginSource01659(width, sourceFlag),
                        "External C_00471.C_00473.m_01659 must supply the modern native line builder");
            }
        };
    }
}
