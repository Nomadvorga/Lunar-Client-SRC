package dev.renderhud.cosmetics.render;

import dev.renderhud.cosmetics.model.CosmeticModel;
import dev.renderhud.cosmetics.model.LegacyObjDecoder;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import org.joml.Vector3f;
import org.joml.Vector4f;

/** Native adapter for the model worker's portable OBJ polygons; no alternate OBJ decoder. */
final class NativeObjMesh {
    private NativeObjMesh() {}
    static int draw(LegacyObjDecoder.Mesh mesh, MatrixStack matrices, VertexConsumerProvider buffers,
                    Identifier texture, NativeCosmeticMesh.Uv uv, int light) {
        return emit(mesh, matrices, CosmeticPreviewBuffers.cutout(buffers, texture), uv, light);
    }
    static int emit(LegacyObjDecoder.Mesh mesh, MatrixStack matrices, net.minecraft.client.render.VertexConsumer consumer,
                    NativeCosmeticMesh.Uv uv, int light) {
        int count = 0;
        for (var face : mesh.polygons()) {
            if (face.vertices().size() < 3 || face.vertices().size() > 4) continue;
            var a = face.vertices().get(0).position();
            var b = face.vertices().get(1).position();
            var c = face.vertices().get(2).position();
            CosmeticModel.Vec3 fallback;
            try { fallback = b.subtract(a).cross(c.subtract(a)).normalized(); }
            catch (IllegalArgumentException degenerate) { continue; }
            if (face.vertices().stream().anyMatch(vertex -> vertex.uv() == null)) continue;
            for (int i = 0; i < 4; i++) {
                var vertex = face.vertices().get(Math.min(i, face.vertices().size() - 1));
                var point = vertex.position();
                var normal = vertex.normal() == null ? fallback : vertex.normal();
                var nativePoint = matrices.peek().getPositionMatrix().transform(new Vector4f((float) point.x(), (float) point.y(), (float) point.z(), 1));
                var nativeNormal = matrices.peek().getNormalMatrix().transform(new Vector3f((float) normal.x(), (float) normal.y(), (float) normal.z()));
                if (nativeNormal.lengthSquared() > 0) nativeNormal.normalize();
                consumer.vertex(nativePoint.x, nativePoint.y, nativePoint.z).color(255, 255, 255, 255)
                        .texture(uv.offsetU() + (float) vertex.uv().u() * uv.scaleU(), uv.offsetV() + (float) vertex.uv().v() * uv.scaleV())
                        .overlay(OverlayTexture.DEFAULT_UV).light(light).normal(nativeNormal.x, nativeNormal.y, nativeNormal.z);
                count++;
            }
        }
        return count;
    }
}
