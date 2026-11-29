package dev.renderhud.modules.crosshair;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.util.Identifier;
import net.minecraft.entity.LivingEntity;

import java.awt.image.BufferedImage;

/** Actual textured quad path; the native implementation draws white bitmaps and tints the quad. */
public final class CrosshairRenderer {
    private CrosshairRenderer() { }

    public static void render(DrawContext context, MinecraftClient client, CrosshairSettings settings,
                              CrosshairTextureLifecycle normal, CrosshairTextureLifecycle outline,
                              boolean preview, float guiScale, float tickDelta) {
        if (!settings.enabled || client.player == null) return;
        if (!settings.visibleInSpectator && client.player.isSpectator()) return;
        float scale = settings.customScale ? settings.scale.value / (preview ? 2.0f : guiScale) : (preview ? .5f : 1.0f);
        float dynamic = dynamicScale(client, settings, tickDelta);
        Identifier normalId = normal.id();
        normal.ensure(CrosshairBitmapGenerator.bitmap(settings));
        context.getMatrices().push();
        try { context.getMatrices().translate(context.getScaledWindowWidth() / 2f, context.getScaledWindowHeight() / 2f, 0); context.getMatrices().scale(scale * dynamic, scale * dynamic, 1); quad(context, normalId, 37, tint(client, settings));
            if (settings.outline && settings.outlineThickness > 0) { outline.ensure(CrosshairBitmapGenerator.outline(settings)); quad(context, outline.id(), 39, settings.outlineColor); }
        } finally { context.getMatrices().pop(); }
    }

    private static float dynamicScale(MinecraftClient client, CrosshairSettings s, float tickDelta) {
        float value = 1;
        if (s.dynamicBow && client.player.isUsingItem() && client.player.getActiveItem().isOf(net.minecraft.item.Items.BOW)) {
            value += 1 - Math.min(1, client.player.getItemUseTime() / 20f);
        }
        if (s.dynamicAttack) { float swing = client.player.getHandSwingProgress(tickDelta); if (swing != 0) value += 1 - swing; }
        return value;
    }
    private static int tint(MinecraftClient client, CrosshairSettings s) {
        if (s.healthColorShift && client.player != null && client.player.getHealth() < s.healthShiftThreshold) return s.healthShiftColor;
        if (s.colorMode == CrosshairSettings.ColorMode.FRIENDLY) return s.friendlyColor;
        if (s.colorMode == CrosshairSettings.ColorMode.ENEMY) return s.enemyColor;
        if (s.colorMode == CrosshairSettings.ColorMode.DYNAMIC && client.targetedEntity instanceof LivingEntity living
                && client.player != null) {
            return client.player.isTeammate(living) ? s.friendlyColor : s.enemyColor;
        }
        return s.colorVanilla ? 0xFFFFFFFF : s.color;
    }

    private static void quad(DrawContext context, Identifier id, int size, int color) {
        float half = size / 2f, u = 1f, v = 1f;
        var matrix = context.getMatrices().peek().getPositionMatrix();
        context.draw(consumers -> {
            var vertices = consumers.getBuffer(RenderLayer.getGuiTextured(id));
            vertices.vertex(matrix, -half, half, 0).color(color).texture(0, v);
            vertices.vertex(matrix, half, half, 0).color(color).texture(u, v);
            vertices.vertex(matrix, half, -half, 0).color(color).texture(u, 0);
            vertices.vertex(matrix, -half, -half, 0).color(color).texture(0, 0);
        });
    }
}
