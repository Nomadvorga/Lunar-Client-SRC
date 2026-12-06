package dev.lunarmodules.modules.chunkborders;

import java.util.Objects;

/** C_00329 + C_00452.m_01541: all recovered legacy buffer/state transitions. */
public final class LegacyLines implements ChunkBorders.Lines {
    /** Exact C_00353 field identities; native layouts are injected, not described here. */
    public enum Format { SOURCE_F00680, SOURCE_F00682 }
    public interface Backend {
        void beginLines(Format format);
        boolean sourceCapability01602();
        void sourceLineWidth01639(float width);
        void disableSource01601();
        void enableSource01600();
        void position(float x, float y, float z);
        void color(float red, float green, float blue, float alpha);
        void endVertex();
        void endBuffer();
    }
    private final Backend backend;
    private final float width;
    private boolean colored, savedCapability, closed;
    private ChunkBorders.Rgba color = new ChunkBorders.Rgba(0, 0, 0, 0);
    public LegacyLines(Backend backend, float width) {
        this.backend = Objects.requireNonNull(backend);
        this.width = width;
        begin(Format.SOURCE_F00680);
    }
    private void begin(Format format) {
        backend.beginLines(format);
        savedCapability = backend.sourceCapability01602();
    }
    @Override public void color(ChunkBorders.Rgba color) {
        ensureOpen();
        if (!colored) {
            colored = true;
            backend.sourceLineWidth01639(width);
            backend.endBuffer();
            begin(Format.SOURCE_F00682);
        }
        this.color = Objects.requireNonNull(color);
    }
    @Override public void line(double x1, double y1, double z1, double x2, double y2, double z2) {
        coloredLine(x1, y1, z1, x2, y2, z2, color);
    }
    @Override public void coloredLine(double x1, double y1, double z1, double x2, double y2, double z2,
                                      ChunkBorders.Rgba color) {
        ensureOpen();
        vertex(x1, y1, z1, color);
        vertex(x2, y2, z2, color);
    }
    private void vertex(double x, double y, double z, ChunkBorders.Rgba c) {
        backend.position((float)x, (float)y, (float)z);
        if (colored) backend.color(c.red(), c.green(), c.blue(), c.alpha());
        backend.endVertex();
    }
    @Override public void close() {
        if (closed) return;
        closed = true;
        backend.sourceLineWidth01639(width);
        backend.disableSource01601();
        try {
            backend.endBuffer();
        } finally {
            if (savedCapability) backend.enableSource01600();
        }
    }
    private void ensureOpen() { if (closed) throw new IllegalStateException("Line buffer already ended"); }
}
