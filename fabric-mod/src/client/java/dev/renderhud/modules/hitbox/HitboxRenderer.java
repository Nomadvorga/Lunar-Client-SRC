package dev.renderhud.modules.hitbox;

import net.minecraft.client.render.VertexRendering;
import net.minecraft.client.render.VertexConsumer;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.joml.Vector3f;

/** Renders only the entity callback that vanilla debug bounding boxes own. */
public final class HitboxRenderer {
    private static final int VECTOR_COLOR = 0xFF0000FF;
    private static final int SEGMENTS = 16;

    private HitboxRenderer() { }

    public static void render(MatrixStack matrices, VertexConsumer lines, Entity entity,
                              float tickDelta, float vanillaRed, float vanillaGreen,
                              float vanillaBlue, float vanillaAlpha) {
        HitboxSettings settings = HitboxRuntime.settings();
        HitboxEntityFamily family = HitboxEntityFamily.classify(entity);
        if (family == null) return;
        HitboxSettings.Family familySettings = settings.family(family);
        if (!familySettings.show || !withinDistance(entity, settings)) return;

        int color = familySettings.lineColor;
        float red = ((color >>> 16) & 255) / 255.0f;
        float green = ((color >>> 8) & 255) / 255.0f;
        float blue = (color & 255) / 255.0f;
        float alpha = ((color >>> 24) & 255) / 255.0f * vanillaAlpha;
        Box box = entity.getBoundingBox().offset(-entity.getX(), -entity.getY(), -entity.getZ());
        RenderSystem.lineWidth(familySettings.lineWidth);
        try {
            drawPattern(matrices, lines, box, red, green, blue, alpha, settings.linePattern);
            if (familySettings.lookVector) {
                Vec3d vector = entity.getRotationVector().multiply(2.0);
                VertexRendering.drawVector(matrices, lines, new Vector3f(0.0f, entity.getStandingEyeHeight(), 0.0f),
                        vector, VECTOR_COLOR);
            }
        } finally {
            // EntityRenderDispatcher leaves the line state shared with later
            // renderers; restore vanilla's default after every callback.
            RenderSystem.lineWidth(1.0f);
        }
    }

    static boolean withinDistance(Entity entity, HitboxSettings settings) {
        if (!settings.maxDistanceToggle) return true;
        var camera = net.minecraft.client.MinecraftClient.getInstance().getCameraEntity();
        if (camera == null) return false;
        return HitboxDistance.withinSquared(camera.getBlockX(), camera.getBlockY(), camera.getBlockZ(),
                entity.getBlockX(), entity.getBlockY(), entity.getBlockZ(), settings.maxDistance);
    }

    private static void drawPattern(MatrixStack matrices, VertexConsumer lines, Box box,
                                    float red, float green, float blue, float alpha,
                                    HitboxLinePattern pattern) {
        if (pattern == HitboxLinePattern.SOLID) {
            VertexRendering.drawBox(matrices, lines, box, red, green, blue, alpha);
            return;
        }
        Vec3d[] corners = {
                new Vec3d(box.minX, box.minY, box.minZ), new Vec3d(box.maxX, box.minY, box.minZ),
                new Vec3d(box.maxX, box.minY, box.maxZ), new Vec3d(box.minX, box.minY, box.maxZ),
                new Vec3d(box.minX, box.maxY, box.minZ), new Vec3d(box.maxX, box.maxY, box.minZ),
                new Vec3d(box.maxX, box.maxY, box.maxZ), new Vec3d(box.minX, box.maxY, box.maxZ)
        };
        int[][] edges = {{0,1},{1,2},{2,3},{3,0},{4,5},{5,6},{6,7},{7,4},{0,4},{1,5},{2,6},{3,7}};
        for (int[] edge : edges) {
            Vec3d start = corners[edge[0]], end = corners[edge[1]];
            for (int i = 0; i < SEGMENTS; i++) {
                if (!pattern.visible(i)) continue;
                double a = i / (double) SEGMENTS;
                double b = (i + 1) / (double) SEGMENTS;
                Box segment = new Box(
                        Math.min(start.x + (end.x - start.x) * a, start.x + (end.x - start.x) * b),
                        Math.min(start.y + (end.y - start.y) * a, start.y + (end.y - start.y) * b),
                        Math.min(start.z + (end.z - start.z) * a, start.z + (end.z - start.z) * b),
                        Math.max(start.x + (end.x - start.x) * a, start.x + (end.x - start.x) * b),
                        Math.max(start.y + (end.y - start.y) * a, start.y + (end.y - start.y) * b),
                        Math.max(start.z + (end.z - start.z) * a, start.z + (end.z - start.z) * b));
                VertexRendering.drawBox(matrices, lines, segment, red, green, blue, alpha);
            }
        }
    }
}
