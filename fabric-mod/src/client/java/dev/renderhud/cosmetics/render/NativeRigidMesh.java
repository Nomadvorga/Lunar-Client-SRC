package dev.renderhud.cosmetics.render;

import dev.renderhud.cosmetics.rigid.RigidMesh;
import dev.renderhud.cosmetics.rigid.RigidTransform;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.RotationAxis;
import org.joml.Quaternionf;
import org.joml.Vector3f;

/** Native adapter only: all rigid geometry, UVs and ordered attachment operations come from the portable API. */
final class NativeRigidMesh {
    private NativeRigidMesh() {}

    static void transform(RigidTransform transform, MatrixStack matrices) {
        for (var operation : transform.operations()) switch (operation) {
            case RigidTransform.Translate t -> matrices.translate(t.x(), t.y(), t.z());
            case RigidTransform.Scale s -> matrices.scale(s.x(), s.y(), s.z());
            case RigidTransform.ModelPartRotation r -> matrices.multiply(new Quaternionf().rotationZYX(r.roll(), r.yaw(), r.pitch()));
            case RigidTransform.Rotate r -> {
                var axis = switch (r.axis()) { case X -> RotationAxis.POSITIVE_X; case Y -> RotationAxis.POSITIVE_Y; case Z -> RotationAxis.POSITIVE_Z; };
                matrices.multiply(r.unit() == RigidTransform.Unit.DEGREES ? axis.rotationDegrees(r.angle()) : axis.rotation(r.angle()));
            }
        }
    }

    static int draw(RigidMesh mesh, MatrixStack matrices, VertexConsumerProvider buffers, Identifier texture, int light) {
        return emit(mesh, matrices, CosmeticPreviewBuffers.cutout(buffers, texture), light);
    }

    static int emit(RigidMesh mesh, MatrixStack matrices, VertexConsumer vertices, int light) {
        int count = 0;
        for (var quad : mesh.quads()) for (var vertex : quad.vertices()) {
            var p = vertex.position(); var n = vertex.normal();
            var normal = matrices.peek().getNormalMatrix().transform(new Vector3f(n.x(), n.y(), n.z())).normalize();
            vertices.vertex(matrices.peek().getPositionMatrix(), p.x() / 16, p.y() / 16, p.z() / 16).color(255, 255, 255, 255)
                    .texture(vertex.u(), vertex.v()).overlay(OverlayTexture.DEFAULT_UV).light(light)
                    .normal(normal.x, normal.y, normal.z);
            count++;
        }
        return count;
    }
}
