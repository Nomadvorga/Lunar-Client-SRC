package dev.renderhud.cosmetics.render;

import dev.renderhud.cosmetics.model.CosmeticModel;
import dev.renderhud.cosmetics.model.ModelTransform;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import org.joml.Vector3f;
import org.joml.Vector4f;

import java.util.function.Function;

/** Emits recovered quads with their original UV and normal conventions into real native buffers. */
public final class NativeCosmeticMesh {
    private NativeCosmeticMesh() {}

    public record Pose(ModelTransform position, ModelTransform normal, boolean hidden) {}
    /** Atlas UV window supplied by the original frame metadata, in normalized atlas coordinates. */
    public record Uv(float offsetU, float offsetV, float scaleU, float scaleV) {
        public static final Uv FULL = new Uv(0, 0, 1, 1);
    }

    /** Pose is optional and contains absolute recovered animation transforms, never guessed movements. */
    public static int draw(CosmeticModel model, MatrixStack matrices, VertexConsumerProvider buffers,
                           Identifier texture, int light, Function<CosmeticModel.Bone, Pose> pose) {
        return draw(model, matrices, buffers, texture, Uv.FULL, light, pose);
    }

    public static int draw(CosmeticModel model, MatrixStack matrices, VertexConsumerProvider buffers,
                           Identifier texture, Uv uv, int light, Function<CosmeticModel.Bone, Pose> pose) {
        VertexConsumer vertices = CosmeticPreviewBuffers.cutout(buffers, texture);
        int count = 0;
        for (var bone : model.roots()) count += bone(bone, ModelTransform.identity(), ModelTransform.identity(),
                matrices, vertices, uv, light, pose);
        return count;
    }

    private static int bone(CosmeticModel.Bone bone, ModelTransform parent, ModelTransform parentNormal,
                            MatrixStack matrices, VertexConsumer vertices, Uv uv, int light,
                            Function<CosmeticModel.Bone, Pose> pose) {
        Pose local = pose == null ? null : pose.apply(bone);
        if (local != null && local.hidden()) return 0;
        ModelTransform transform = parent.multiply(local == null ? ModelTransform.bone(bone) : local.position());
        ModelTransform normal = parentNormal.multiply(local == null
                ? ModelTransform.boneNormal(bone.rotationRadians(), CosmeticModel.Vec3.ONE) : local.normal());
        int count = 0;
        if (!bone.declaredNeverRender()) for (var cube : bone.cubes()) {
            ModelTransform cubeTransform = transform.multiply(ModelTransform.cube(cube));
            ModelTransform cubeNormal = normal.multiply(ModelTransform.identity().rotateZYX(cube.rotationRadians()));
            for (var quad : cube.quads()) {
                CosmeticModel.Vec3 direction = cubeNormal.direction(quad.normal());
                Vector3f nativeNormal = matrices.peek().getNormalMatrix().transform(
                        new Vector3f((float) direction.x(), (float) direction.y(), (float) direction.z())).normalize();
                for (var vertex : quad.vertices()) {
                    CosmeticModel.Vec3 p = cubeTransform.position(vertex.position());
                    Vector4f nativePosition = matrices.peek().getPositionMatrix().transform(
                            new Vector4f((float) p.x(), (float) p.y(), (float) p.z(), 1));
                    vertices.vertex(nativePosition.x, nativePosition.y, nativePosition.z).color(255, 255, 255, 255)
                            .texture(uv.offsetU() + (float) vertex.u() * uv.scaleU(), uv.offsetV() + (float) vertex.v() * uv.scaleV())
                            .overlay(OverlayTexture.DEFAULT_UV).light(light)
                            .normal(nativeNormal.x, nativeNormal.y, nativeNormal.z);
                    count++;
                }
            }
        }
        for (var child : bone.children()) count += bone(child, transform, normal, matrices, vertices, uv, light, pose);
        return count;
    }
}
