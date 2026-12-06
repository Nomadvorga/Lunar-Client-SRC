package dev.renderhud.deobfuscated.serverfeatures;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.lunarmodules.modules.teamview.TeamView;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.render.*;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;
import org.joml.Quaternionf;
import org.lwjgl.opengl.GL11;

/** 1.21.4 POSITION_COLOR quads, LEQUAL depth, additive color and no depth writes. */
final class TeamWorldCanvas implements TeamView.Canvas, AutoCloseable {
    private static final RenderLayer OVERLAY = Layers.OVERLAY;
    /** Access protected vanilla phases through their native subclass boundary. */
    private static final class Layers extends RenderLayer {
        private static final java.util.List<RenderPhase> PHASES = java.util.List.of(
                POSITION_COLOR_PROGRAM, LEQUAL_DEPTH_TEST, COLOR_MASK, DISABLE_CULLING,
                new Transparency("renderhud_team_additive", () -> {
                            RenderSystem.enableBlend(); RenderSystem.blendFuncSeparate(GL11.GL_SRC_ALPHA, GL11.GL_ONE, GL11.GL_ONE, GL11.GL_ZERO);
                        }, () -> { RenderSystem.defaultBlendFunc(); RenderSystem.disableBlend(); }));
        private Layers() { super("renderhud_team_overlay", VertexFormats.POSITION_COLOR, VertexFormat.DrawMode.QUADS, 256, false, false,
                () -> PHASES.forEach(RenderPhase::startDrawing), () -> PHASES.forEach(RenderPhase::endDrawing)); }
        static final RenderLayer OVERLAY = new Layers();
    }
    private final MinecraftClient client;
    private final MatrixStack matrices = new MatrixStack();
    private final VertexConsumerProvider.Immediate consumers;
    private int pushes;
    TeamWorldCanvas(MinecraftClient client, WorldRenderContext context) {
        this.client = client;
        matrices.multiplyPositionMatrix(context.positionMatrix());
        consumers = client.getBufferBuilders().getEntityVertexConsumers();
    }
    public void push() { matrices.push(); pushes++; }
    public void pop() { matrices.pop(); pushes--; }
    public void translate(double x, double y, double z) { matrices.translate(x, y, z); }
    public void scale(float x, float y, float z) { matrices.scale(x, y, z); }
    public void rotate(float degrees, float x, float y, float z) {
        matrices.multiply(new Quaternionf().rotationAxis((float)Math.toRadians(degrees), x, y, z));
    }
    public void selectOverlay(TeamView.Pipeline pipeline) { consumers.draw(); }
    public void beginQuads() {}
    public void vertex(double x, double y, double z, float r, float g, float b, float a) {
        consumers.getBuffer(OVERLAY).vertex(matrices.peek().getPositionMatrix(), (float)x, (float)y, (float)z).color(r, g, b, a);
    }
    public void drawBatched() { consumers.draw(OVERLAY); }
    public void nativeState01248() { consumers.draw(); }
    public TeamView.Vec normalize(TeamView.Vec vector) {
        double length = Math.sqrt(vector.dot(vector));
        return length == 0 ? new TeamView.Vec(0, 0, 0) : new TeamView.Vec(vector.x() / length, vector.y() / length, vector.z() / length);
    }
    public float width(String text) { return client.textRenderer.getWidth(text); }
    public float width(TeamView.Text text) { return client.textRenderer.getWidth(ServerText.nativeText(text)); }
    public void shadow(String text, float x, float y, int argb) { text(text, x, y, argb, true); }
    public void shadow(TeamView.Text text, float x, float y, int argb) { text(text, x, y, argb, true); }
    public float text(String text, float x, float y, int argb, boolean shadow) { return draw(Text.literal(text), x, y, argb, shadow); }
    public float text(TeamView.Text text, float x, float y, int argb, boolean shadow) { return draw(ServerText.nativeText(text), x, y, argb, shadow); }
    private float draw(Text text, float x, float y, int argb, boolean shadow) {
        return client.textRenderer.draw(text, x, y, argb, shadow, matrices.peek().getPositionMatrix(), consumers,
                TextRenderer.TextLayerType.NORMAL, 0, 0xf000f0);
    }
    public void close() { try { consumers.draw(); } finally { while (pushes > 0) pop(); } }
}
