package dev.renderhud.cosmetics.render;

import dev.renderhud.cosmetics.particle.ParticleMath.Vec3;
import dev.renderhud.cosmetics.particle.ParticleRuntime.Frame;
import dev.renderhud.cosmetics.particle.ParticleRuntime.Quad;
import dev.renderhud.cosmetics.particle.ParticleScheme.Material;
import net.minecraft.client.render.VertexConsumer;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Vector4f;

import java.util.function.BiFunction;

/** Source billboard assembly. Does not evaluate emitters, select resources or construct GL layers. */
final class NativeParticleMesh {
    private NativeParticleMesh() {}

    /** The consumer must accept the original position/UV/color/light particle format. Its owner
     * resolves the exact texture and material and supplies the camera's native view matrix once. */
    static int emit(Frame frame, Vec3 camera, Matrix4fc view,
                    BiFunction<String, Material, VertexConsumer> consumers) {
        if (frame.quads().isEmpty()) return 0;
        var vertices = consumers.apply(frame.texture(), frame.material());
        int count = 0;
        for (var quad : frame.quads()) {
            Matrix4f billboard = billboard(quad, camera);
            var color = quad.color();
            for (var vertex : quad.vertices()) {
                var corner = vertex.corner();
                var position = billboard.transform(new Vector4f((float) corner.x(), (float) corner.y(), (float) corner.z(), 1));
                view.transform(position);
                vertices.vertex(position.x, position.y, position.z).texture(vertex.u(), vertex.v())
                        .color(color.red(), color.green(), color.blue(), color.alpha()).light(quad.packedLight());
                count++;
            }
        }
        return count;
    }

    static Matrix4f billboard(Quad quad, Vec3 camera) {
        var result = new Matrix4f();
        // Preserve the original degree conversion order, rather than multiplying by a double PI/180.
        if (quad.rotateY()) result.rotateY(quad.cameraY() / 180f * (float) Math.PI);
        if (quad.rotateX()) result.rotateX(quad.cameraX() / 180f * (float) Math.PI);
        result.rotateZ(quad.rotation() / 180f * (float) Math.PI);
        result.setTranslation((float) (quad.worldCenter().x() - camera.x()),
                (float) (quad.worldCenter().y() - camera.y()), (float) (quad.worldCenter().z() - camera.z()));
        // Only the 3x3 rotation basis is scaled; camera-relative translation keeps its source units.
        return result.scale(quad.entityScale());
    }
}
