package dev.lunarmodules.modules.threedskins;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** C_03410: persistent pose, actual vertex emission, and the legacy compiled-batch lifetime. */
public final class MeshPart implements AutoCloseable {
    public float x, y, z, xRot, yRot, zRot;
    public boolean visible = true;
    private final List<VoxelCube> cubes;
    private boolean compiledWithShaders;
    private float compiledScale;
    private LegacyBatch compiled;
    private LegacyBackend owner;

    public MeshPart(List<VoxelCube> cubes) { this.cubes = List.copyOf(cubes); }
    public List<VoxelCube> cubes() { return cubes; }
    public record PartPose(float xRot, float yRot, float zRot, float x, float y, float z) {
        public static final PartPose ZERO = new PartPose(0, 0, 0, 0, 0, 0);
    }
    public void copyPose(PartPose p) { xRot = p.xRot; yRot = p.yRot; zRot = p.zRot; x = p.x; y = p.y; z = p.z; }
    public void position(float x, float y, float z) { this.x = x; this.y = y; this.z = z; }
    public void rotation(float x, float y, float z) { xRot = x; yRot = y; zRot = z; }

    /** Native matrix endpoints: their internal multiply/FMA order belongs to the version bridge. */
    public interface Matrices {
        float positionX(float x, float y, float z, float w);
        float positionY(float x, float y, float z, float w);
        float positionZ(float x, float y, float z, float w);
        float normalX(float x, float y, float z);
        float normalY(float x, float y, float z);
        float normalZ(float x, float y, float z);
    }
    public interface PoseStack {
        void push();
        void pop();
        void translate(double x, double y, double z);
        void scale(float x, float y, float z);
        void rotateRadians(Direction.Axis axis, float radians);
        Matrices last();
    }
    public record RenderVertex(float x, float y, float z, float red, float green, float blue, float alpha,
                               float u, float v, int overlay, int light, float normalX, float normalY, float normalZ) {}
    @FunctionalInterface public interface VertexSink { void vertex(RenderVertex vertex); }
    public void render(PoseStack stack, VertexSink sink, int light, int overlay) {
        render(stack, sink, light, overlay, 1.0F, 1.0F, 1.0F, 1.0F, 0.0625F);
    }
    public void render(PoseStack stack, VertexSink sink, int light, int overlay,
                       float red, float green, float blue, float alpha, float scale) {
        if (!visible || cubes.isEmpty()) return;
        Objects.requireNonNull(stack).push();
        try {
            applyModernPose(stack, scale);
            emitModern(stack.last(), sink, light, overlay, red, green, blue, alpha, scale);
        } finally { stack.pop(); }
    }
    public void applyModernPose(PoseStack stack, float scale) {
        stack.translate(x * scale, y * scale, z * scale);
        if (zRot != 0.0F) stack.rotateRadians(Direction.Axis.Z, zRot);
        if (yRot != 0.0F) stack.rotateRadians(Direction.Axis.Y, yRot);
        if (xRot != 0.0F) stack.rotateRadians(Direction.Axis.X, xRot);
    }
    public void emitModern(Matrices matrix, VertexSink sink, int light, int overlay,
                           float red, float green, float blue, float alpha, float scale) {
        for (VoxelCube cube : cubes) for (VoxelCube.Quad quad : cube.quads()) {
            float nx = matrix.normalX(quad.normalX(), quad.normalY(), quad.normalZ());
            float ny = matrix.normalY(quad.normalX(), quad.normalY(), quad.normalZ());
            float nz = matrix.normalZ(quad.normalX(), quad.normalY(), quad.normalZ());
            for (VoxelCube.Vertex vertex : quad.vertices()) {
                float sx = vertex.x() * scale, sy = vertex.y() * scale, sz = vertex.z() * scale;
                float px = matrix.positionX(sx, sy, sz, 1.0F);
                float py = matrix.positionY(sx, sy, sz, 1.0F);
                float pz = matrix.positionZ(sx, sy, sz, 1.0F);
                sink.vertex(new RenderVertex(px, py, pz, red, green, blue, alpha, vertex.u(), vertex.v(), overlay, light, nx, ny, nz));
            }
        }
    }

    public record LegacyVertex(float x, float y, float z, float u, float v, float normalX, float normalY, float normalZ) {}
    /** Opaque GPU allocation only; it does not own the known geometry or source render algorithm. */
    public interface LegacyBatch {}
    public record BlendFunction(String sourceColor, String destinationColor, String sourceAlpha, String destinationAlpha) {}
    public record LegacyType(String name, int bufferSize, String pipelineLocation, String fragmentShader,
                             String vertexShader, String vertexFormat, String drawMode, BlendFunction blend,
                             boolean flag1, boolean flag2, boolean affectsOutline, boolean sourceFlag_m_01281,
                             boolean textureAtlas, boolean textureBlur, boolean textureMipmap) {
        public static final LegacyType SOURCE = new LegacyType("lunar_3d_skins", 4096, "none", "none", "none",
                "C_00353.f_00684", "QUADS", new BlendFunction("SRC_ALPHA", "ONE_MINUS_SRC_ALPHA", "SRC_ALPHA", "ONE_MINUS_SRC_ALPHA"),
                false, false, true, true, false, false, false);
    }
    public interface LegacyBackend {
        void push();
        void pop();
        void translate(double x, double y, double z);
        void scale(float x, float y, float z);
        void rotateDegrees(float angle, float x, float y, float z);
        boolean shadersEnabled();
        /** QUADS + BATCHED; shaders use the external entity-model vertex format. */
        LegacyBatch compile(List<LegacyVertex> vertices, boolean shaders);
        void delete(LegacyBatch batch);
        void setupTextureRenderState(String texture, LegacyType type);
        void clearTextureRenderState(String texture, LegacyType type);
        void draw(LegacyBatch batch);
    }
    public List<LegacyVertex> legacyVertices(float scale) {
        ArrayList<LegacyVertex> vertices = new ArrayList<>();
        for (VoxelCube cube : cubes) for (VoxelCube.Quad quad : cube.quads()) for (VoxelCube.Vertex v : quad.vertices()) {
            vertices.add(new LegacyVertex(v.x() * scale, v.y() * scale, v.z() * scale, v.u(), v.v(), quad.normalX(), quad.normalY(), quad.normalZ()));
        }
        return List.copyOf(vertices);
    }
    public void renderLegacy(LegacyBackend backend, float scale, String texture) {
        renderLegacy(backend, scale, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, texture);
    }
    public void renderLegacy(LegacyBackend backend, float scale, float dx, float dy,
                             float scaleX, float scaleY, float scaleZ, String texture) {
        if (!visible || cubes.isEmpty()) return;
        if (owner != null && owner != backend) throw new IllegalStateException("Legacy batch belongs to a different native context; close it first");
        backend.push();
        try {
            backend.translate(x * scale, y * scale, z * scale);
            if (yRot != 0.0F) backend.rotateDegrees(yRot * (float)(180.0 / Math.PI), 0.0F, 1.0F, 0.0F);
            if (xRot != 0.0F) backend.rotateDegrees(xRot * (float)(180.0 / Math.PI), 1.0F, 0.0F, 0.0F);
            if (zRot != 0.0F) backend.rotateDegrees(zRot * (float)(180.0 / Math.PI), 0.0F, 0.0F, 1.0F);
            backend.translate(dx * scale, dy * scale, 0.0);
            backend.scale(scaleX, scaleY, scaleZ);
            boolean shaders = backend.shadersEnabled();
            if (shaders != compiledWithShaders || scale != compiledScale) {
                if (compiled != null) backend.delete(compiled);
                compiled = null;
                compiledWithShaders = shaders;
                compiledScale = scale;
            }
            if (compiled == null) {
                owner = backend;
                compiled = Objects.requireNonNull(backend.compile(legacyVertices(compiledScale), compiledWithShaders), "native compiled batch");
            }
            backend.setupTextureRenderState(texture, LegacyType.SOURCE);
            try { backend.draw(compiled); }
            finally { backend.clearTextureRenderState(texture, LegacyType.SOURCE); }
        } finally { backend.pop(); }
    }
    /** Explicit adapter unload extension. Original invalidation does not delete discarded batches. */
    @Override public void close() {
        if (compiled != null) { owner.delete(compiled); compiled = null; }
        owner = null;
    }
}
