package dev.renderhud.deobfuscated.model;

import dev.lunarmodules.modules.threedskins.Direction;
import dev.lunarmodules.modules.threedskins.MeshPart;
import dev.lunarmodules.modules.onesevenvisuals.RenderMatrix;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.util.math.MatrixStack;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector4f;

/** Adapters keep the portable arithmetic and use the real JOML/native matrix entries. */
public final class NativeMatrices implements MeshPart.PoseStack, RenderMatrix {
    private final MatrixStack stack;
    public NativeMatrices(MatrixStack stack) { this.stack = stack; }
    public void push() { stack.push(); }
    public void pop() { stack.pop(); }
    public void translate(double x, double y, double z) { stack.translate(x, y, z); }
    public void scale(float x, float y, float z) { stack.scale(x, y, z); }
    public void rotateRadians(Direction.Axis axis, float angle) {
        stack.multiply(new Quaternionf().rotationAxis(angle, axis == Direction.Axis.X ? 1 : 0, axis == Direction.Axis.Y ? 1 : 0, axis == Direction.Axis.Z ? 1 : 0));
    }
    public void rotate(float angle, float x, float y, float z) { stack.multiply(new Quaternionf().rotationAxis((float) Math.toRadians(angle), x, y, z)); }
    public void euler(float x, float y, float z) { stack.multiply(new Quaternionf().rotationXYZ((float) Math.toRadians(x), (float) Math.toRadians(y), (float) Math.toRadians(z))); }
    public void quaternion(float x, float y, float z, float w) { stack.multiply(new Quaternionf(x, y, z, w)); }
    public MeshPart.Matrices last() {
        var entry = stack.peek();
        return new MeshPart.Matrices() {
            private Vector4f position(float x, float y, float z, float w) { return entry.getPositionMatrix().transform(new Vector4f(x, y, z, w)); }
            private Vector3f normal(float x, float y, float z) { return entry.getNormalMatrix().transform(new Vector3f(x, y, z)); }
            public float positionX(float x, float y, float z, float w) { return position(x, y, z, w).x; }
            public float positionY(float x, float y, float z, float w) { return position(x, y, z, w).y; }
            public float positionZ(float x, float y, float z, float w) { return position(x, y, z, w).z; }
            public float normalX(float x, float y, float z) { return normal(x, y, z).x; }
            public float normalY(float x, float y, float z) { return normal(x, y, z).y; }
            public float normalZ(float x, float y, float z) { return normal(x, y, z).z; }
        };
    }
    public static MeshPart.VertexSink sink(VertexConsumer v) {
        return p -> {
            v.vertex(p.x(), p.y(), p.z()).color(p.red(), p.green(), p.blue(), p.alpha())
                    .texture(p.u(), p.v()).overlay(p.overlay()).light(p.light()).normal(p.normalX(), p.normalY(), p.normalZ());
            ModelEvidence.skinVertex();
        };
    }
    public static dev.lunarmodules.modules.threedskins.ThreeDSkinsModule.NativePart part(ModelPart p) {
        return new dev.lunarmodules.modules.threedskins.ThreeDSkinsModule.NativePart() {
            public boolean visible() { return p.visible; }
            public MeshPart.PartPose pose() { return new MeshPart.PartPose(p.pitch, p.yaw, p.roll, p.pivotX, p.pivotY, p.pivotZ); }
            public void translateAndRotate(MeshPart.PoseStack s) { p.rotate(((NativeMatrices) s).stack); }
        };
    }
}
