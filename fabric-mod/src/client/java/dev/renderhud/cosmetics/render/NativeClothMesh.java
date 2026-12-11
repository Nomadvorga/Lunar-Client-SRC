package dev.renderhud.cosmetics.render;

import dev.renderhud.cosmetics.cloth.ClothCloakMesh;
import dev.renderhud.cosmetics.cloth.ClothCloakSimulation;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import org.joml.Vector3f;

/** Converts the published original strip order to native quads without replacing solver geometry. */
final class NativeClothMesh {
    private NativeClothMesh() {}
    static int draw(ClothCloakSimulation.Snapshot snapshot, ClothCloakMesh.Layout layout,
                    MatrixStack matrices, VertexConsumerProvider buffers, Identifier texture, int light) {
        var vertices = CosmeticPreviewBuffers.cutout(buffers, texture);
        int count = 0;
        for (var strip : ClothCloakMesh.build(snapshot, layout)) {
            var points = strip.vertices();
            for (int i = 0; i + 3 < points.size(); i += 2) for (int index : new int[]{i, i + 2, i + 3, i + 1}) {
                var vertex = points.get(index); var p = vertex.position(); var n = vertex.normal();
                var normal = matrices.peek().getNormalMatrix().transform(new Vector3f(n.x(), n.y(), n.z())).normalize();
                vertices.vertex(matrices.peek().getPositionMatrix(), p.x(), p.y(), p.z()).color(255, 255, 255, 255)
                        .texture(vertex.u(), vertex.v()).overlay(OverlayTexture.DEFAULT_UV).light(light)
                        .normal(normal.x, normal.y, normal.z);
                count++;
            }
        }
        return count;
    }
}
