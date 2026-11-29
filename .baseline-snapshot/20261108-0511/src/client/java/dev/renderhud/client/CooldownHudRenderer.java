package dev.renderhud.client;

import dev.renderhud.modules.cooldown.CooldownRenderPlan;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

/** Client-only Apollo cooldown renderer; deliberately independent of vanilla item cooldowns. */
public final class CooldownHudRenderer {
    private static final int SEGMENTS = 32;

    private CooldownHudRenderer() {
    }

    public static void render(DrawContext context, MinecraftClient client, CooldownRenderPlan plan) {
        if (plan == null || plan.items().isEmpty()) return;
        for (CooldownRenderPlan.Item item : plan.items()) {
            drawItem(context, client, plan.textPosition(), item);
        }
    }

    private static void drawItem(DrawContext context, MinecraftClient client,
                                 CooldownRenderPlan.TextPosition textPosition,
                                 CooldownRenderPlan.Item item) {
        drawCircle(context, item.circleCenterX(), item.circleCenterY(), item.radius(),
                item.progress(), item.circleStart(), item.circleEnd(), item.circleEdge());
        Identifier id;
        try {
            id = item.iconId().indexOf(':') >= 0
                    ? Identifier.of(item.iconId()) : Identifier.of("minecraft", item.iconId());
        } catch (RuntimeException invalid) {
            id = Identifier.of("minecraft", "barrier");
        }
        ItemStack stack = Registries.ITEM.containsId(id)
                ? new ItemStack(Registries.ITEM.get(id)) : ItemStack.EMPTY;
        if (!stack.isEmpty()) {
            context.getMatrices().push();
            try {
                context.getMatrices().translate(item.x() + 1, item.y() + 1, 0);
                context.getMatrices().scale(1.4f, 1.4f, 1.0f);
                context.drawItem(stack, 0, 0);
            } finally {
                context.getMatrices().pop();
            }
        }
        String remaining = item.text();
        int textWidth = client.textRenderer.getWidth(remaining);
        float textX;
        float textY;
        switch (textPosition) {
            case LEFT -> { textX = item.x(); textY = item.y() + 21 - client.textRenderer.fontHeight / 2.0f; }
            case RIGHT -> { textX = item.x() + 46; textY = item.y() + 21 - client.textRenderer.fontHeight / 2.0f; }
            case ABOVE -> { textX = item.x() + item.width() / 2.0f - textWidth / 2.0f; textY = item.y(); }
            case BELOW -> { textX = item.x() + item.width() / 2.0f - textWidth / 2.0f; textY = item.y() + 46; }
            default -> throw new IllegalStateException("Unhandled text position");
        }
        context.drawText(client.textRenderer, remaining, Math.round(textX), Math.round(textY),
                item.textColor(), true);
    }

    /** Progress ring matching the owner's 20px radius, 32-step circle helpers and edge bands. */
    private static void drawCircle(DrawContext context, float centerX, float centerY, float radius,
                                   double progress, int start, int end, int edge) {
        double visible = Math.clamp(progress, 0.0, 1.0);
        mesh(context, centerX, centerY, radius + 0.3f, radius - 0.3f, visible, edge);
        mesh(context, centerX, centerY, radius, 0, visible, gradient(start, end, 0.0));
        mesh(context, centerX, centerY, radius, 0, 1.0 - visible, gradient(start, end, visible));
    }

    private static int gradient(int start, int end, double amount) {
        double t = Math.clamp(amount, 0.0, 1.0);
        int a = (int) Math.round(((start >>> 24) & 255) * (1 - t) + ((end >>> 24) & 255) * t);
        int r = (int) Math.round(((start >>> 16) & 255) * (1 - t) + ((end >>> 16) & 255) * t);
        int g = (int) Math.round(((start >>> 8) & 255) * (1 - t) + ((end >>> 8) & 255) * t);
        int b = (int) Math.round((start & 255) * (1 - t) + (end & 255) * t);
        return a << 24 | r << 16 | g << 8 | b;
    }

    private static void mesh(DrawContext context, float cx, float cy, float outer, float inner,
                             double fraction, int color) {
        if (fraction <= 0 || color >>> 24 == 0) return;
        double end = Math.PI * 2 * fraction;
        var matrix = context.getMatrices().peek().getPositionMatrix();
        context.draw(consumers -> {
            var vertices = consumers.getBuffer(RenderLayer.getGui());
            for (int i = 0; i < SEGMENTS * fraction; i++) {
                double a = -Math.PI / 2 + end * i / SEGMENTS;
                double b = -Math.PI / 2 + end * (i + 1) / SEGMENTS;
                float ix = (float) (cx + Math.cos(a) * inner), iy = (float) (cy + Math.sin(a) * inner);
                float jx = (float) (cx + Math.cos(b) * inner), jy = (float) (cy + Math.sin(b) * inner);
                float ox = (float) (cx + Math.cos(a) * outer), oy = (float) (cy + Math.sin(a) * outer);
                float px = (float) (cx + Math.cos(b) * outer), py = (float) (cy + Math.sin(b) * outer);
                vertices.vertex(matrix, ix, iy, 0).color(color);
                vertices.vertex(matrix, jx, jy, 0).color(color);
                vertices.vertex(matrix, px, py, 0).color(color);
                vertices.vertex(matrix, ox, oy, 0).color(color);
            }
        });
    }
}
