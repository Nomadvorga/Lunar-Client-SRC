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
    private static final int RING_SEGMENTS = 32;
    private static final float ICON_SCALE = 1.4f;
    private static final float ICON_BOX = 40.0f;

    private CooldownHudRenderer() {
    }

    public static void render(DrawContext context, MinecraftClient client, CooldownRenderPlan plan) {
        if (plan == null || plan.items().isEmpty()) return;
        for (CooldownRenderPlan.Item item : plan.items()) {
            drawItem(context, client, item);
        }
    }

    private static void drawItem(DrawContext context, MinecraftClient client, CooldownRenderPlan.Item item) {
        drawIcon(context, item);
        double length = item.durationMillis();
        double remaining = item.remainingMillis();
        if (remaining <= 0 || length < 1) return;
        double cx = item.circleCenterX();
        double cy = item.circleCenterY();
        double start = (float) length / 3.95f;
        int total = (int) length;
        pie(context, cx, cy, 20.0, 0.0, start, total, remaining, 0x33FFFFFF);
        pie(context, cx, cy, 20.0, 0.0, start, total, remaining, 0x33000000);
        ring(context, cx, cy, 20.3, 16.7, item.circleEnd());
        pie(context, cx, cy, 20.3, 16.7, start, total, remaining, item.circleStart());
        ring(context, cx, cy, 21.0, 20.0, item.circleEdge());
        ring(context, cx, cy, 17.0, 16.0, item.circleEdge());
        context.getMatrices().push();
        context.getMatrices().translate(item.textX(), item.textY(), 0);
        context.drawText(client.textRenderer, item.text(), 0, 0, item.textColor(), true);
        context.getMatrices().pop();
    }

    private static void drawIcon(DrawContext context, CooldownRenderPlan.Item item) {
        Identifier id;
        try {
            id = item.iconId().indexOf(':') >= 0
                    ? Identifier.of(item.iconId()) : Identifier.of("minecraft", item.iconId());
        } catch (RuntimeException invalid) {
            id = Identifier.of("minecraft", "barrier");
        }
        ItemStack stack = Registries.ITEM.containsId(id) ? new ItemStack(Registries.ITEM.get(id)) : ItemStack.EMPTY;
        if (stack.isEmpty()) return;
        float inset = (ICON_BOX - 16.0f * ICON_SCALE) / 2.0f;
        context.getMatrices().push();
        context.getMatrices().translate(item.originX() + inset, item.originY() + inset, 0);
        context.getMatrices().scale(ICON_SCALE, ICON_SCALE, ICON_SCALE);
        context.drawItem(stack, 0, 0);
        context.getMatrices().pop();
    }

    /** Lunar's partial annulus: one-degree quads from {@code 360/total*start}, counter-clockwise. */
    private static void pie(DrawContext context, double cx, double cy, double r1, double r2,
                            double start, int total, double amount, int color) {
        if (color >>> 24 == 0 || total <= 0) return;
        double offset = (start + total) % total;
        double from = 360.0 / total * offset;
        double to = 360.0 / total * (offset + amount);
        var matrix = context.getMatrices().peek().getPositionMatrix();
        context.draw(consumers -> {
            var vertices = consumers.getBuffer(RenderLayer.getGui());
            for (double degree = from; degree < to; degree += 1.0) {
                double a = Math.toRadians(degree);
                double b = Math.toRadians(degree - 1.0);
                vertices.vertex(matrix, (float) (cx + Math.cos(a) * r2), (float) (cy - Math.sin(a) * r2), 0).color(color);
                vertices.vertex(matrix, (float) (cx + Math.cos(b) * r2), (float) (cy - Math.sin(b) * r2), 0).color(color);
                vertices.vertex(matrix, (float) (cx + Math.cos(b) * r1), (float) (cy - Math.sin(b) * r1), 0).color(color);
                vertices.vertex(matrix, (float) (cx + Math.cos(a) * r1), (float) (cy - Math.sin(a) * r1), 0).color(color);
            }
        });
    }

    /** Lunar's full ring between two radii in 32 segments. */
    private static void ring(DrawContext context, double cx, double cy, double inner, double outer, int color) {
        if (color >>> 24 == 0) return;
        var matrix = context.getMatrices().peek().getPositionMatrix();
        context.draw(consumers -> {
            var vertices = consumers.getBuffer(RenderLayer.getGui());
            for (int i = 0; i < RING_SEGMENTS; i++) {
                double a = -Math.toRadians(360.0 * i / RING_SEGMENTS);
                double b = -Math.toRadians(360.0 * (i + 1) / RING_SEGMENTS);
                vertices.vertex(matrix, (float) (cx + Math.cos(a) * outer), (float) (cy - Math.sin(a) * outer), 0).color(color);
                vertices.vertex(matrix, (float) (cx + Math.cos(b) * outer), (float) (cy - Math.sin(b) * outer), 0).color(color);
                vertices.vertex(matrix, (float) (cx + Math.cos(b) * inner), (float) (cy - Math.sin(b) * inner), 0).color(color);
                vertices.vertex(matrix, (float) (cx + Math.cos(a) * inner), (float) (cy - Math.sin(a) * inner), 0).color(color);
            }
        });
    }
}
