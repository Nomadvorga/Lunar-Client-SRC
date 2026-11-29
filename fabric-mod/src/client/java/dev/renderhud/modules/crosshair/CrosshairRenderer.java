package dev.renderhud.modules.crosshair;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.Monster;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Identifier;
import org.joml.Matrix4f;

import java.util.EnumMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;

/**
 * Lunar's CROSSHAIR module renderer: picks the NORMAL/FRIENDLY/ENEMY child for the pointed entity and draws
 * its white bitmap as one tinted quad, followed by the outline quad.
 */
public final class CrosshairRenderer implements AutoCloseable {
    private final MinecraftClient client;
    private final Map<CrosshairSettings.Type, Child> children = new EnumMap<>(CrosshairSettings.Type.class);
    private CrosshairSettings settings = new CrosshairSettings();

    public CrosshairRenderer(MinecraftClient client) {
        this.client = client;
        for (CrosshairSettings.Type type : CrosshairSettings.Type.values()) children.put(type, new Child(type));
        apply(settings);
    }

    public void apply(CrosshairSettings next) {
        settings = next.copy();
        for (Map.Entry<CrosshairSettings.Type, Child> entry : children.entrySet()) {
            CrosshairSettings.Type type = entry.getKey();
            if (settings.enabled && settings.childEnabled(type)) entry.getValue().reload(settings.child(type));
            else entry.getValue().destroy();
        }
    }

    /** Lunar denies the vanilla crosshair texture whenever the module is on. */
    public boolean replacesVanilla() {
        return settings.enabled;
    }

    /**
     * @param screenAllowed whether the open screen (if any) still shows the crosshair; Lunar only allows its
     *                      HUD editor
     */
    public void render(DrawContext context, float tickDelta, boolean screenAllowed) {
        if (!settings.enabled) return;
        if (client.currentScreen != null && !screenAllowed) return;
        if (!client.options.getPerspective().isFirstPerson() && !settings.showInF5) return;
        CrosshairSettings.Type type = target();
        if (!settings.childEnabled(type)) return;
        int x = (int) Math.round(context.getScaledWindowWidth() / 2.0);
        int y = (int) Math.round(context.getScaledWindowHeight() / 2.0);
        children.get(type).draw(context, settings.child(type), x, y, tickDelta);
    }

    private CrosshairSettings.Type target() {
        Entity pointed = client.targetedEntity;
        ClientPlayerEntity player = client.player;
        if (pointed instanceof PlayerEntity other) {
            boolean invisible = player != null && other.isInvisibleTo(player);
            return settings.target(CrosshairSettings.Pointed.PLAYER, false, invisible, false);
        }
        if (pointed instanceof LivingEntity living) {
            return settings.target(CrosshairSettings.Pointed.LIVING, false, false, living instanceof Monster);
        }
        return settings.target(CrosshairSettings.Pointed.NONE, false, false, false);
    }

    @Override public void close() {
        children.values().forEach(Child::destroy);
    }

    private final class Child {
        private final CrosshairTextureLifecycle texture;
        private final CrosshairTextureLifecycle outline;
        private volatile CrosshairSettings snapshot = CrosshairSettings.child();

        private Child(CrosshairSettings.Type type) {
            texture = new CrosshairTextureLifecycle(client, type.id,
                    () -> CrosshairBitmapGenerator.bitmap(snapshot.copy()), false);
            outline = new CrosshairTextureLifecycle(client, type.id + "_outline",
                    () -> CrosshairBitmapGenerator.outline(snapshot.copy()), true);
        }

        private void reload(CrosshairSettings options) {
            snapshot = options.copy();
            texture.reload();
            if (options.outline && options.outlineThickness > 0) outline.reload();
            else outline.destroy();
        }

        private void destroy() {
            texture.destroy();
            outline.destroy();
        }

        private void draw(DrawContext context, CrosshairSettings s, int x, int y, float tickDelta) {
            ClientPlayerEntity player = client.player;
            if (!s.visibleInSpectator && player != null && player.isSpectator()) return;
            Optional<Identifier> crosshair = texture.texture();
            if (crosshair.isEmpty()) return;
            float scale = s.customScale ? s.scale.value / (float) client.getWindow().getScaleFactor() : 1.0f;
            if (player != null && client.currentScreen == null) {
                if (s.dynamicBow) {
                    ItemStack held = player.getMainHandStack();
                    int used = player.getItemUseTime();
                    if (!held.isEmpty() && used > 0 && held.isOf(Items.BOW)) scale += 1.0f - Math.min(1.0f, used / 20.0f);
                }
                if (s.dynamicAttack) {
                    float swing = player.getHandSwingProgress(tickDelta);
                    if (swing != 0.0f) scale += 1.0f - swing;
                }
            }
            Function<Identifier, RenderLayer> layer;
            int color;
            if (s.healthColorShift && player != null && player.getHealth() < s.healthShiftThreshold) {
                layer = RenderLayer::getGuiTextured;
                color = s.healthShiftColor;
            } else if (s.colorVanilla) {
                layer = RenderLayer::getCrosshair;
                color = -1;
            } else {
                layer = RenderLayer::getGuiTextured;
                color = s.color;
            }
            context.getMatrices().push();
            try {
                context.getMatrices().translate(x, y, 0);
                context.getMatrices().scale(scale, scale, 1.0f);
                quad(context, layer.apply(crosshair.get()), 18, 19, color);
                if (s.outline && s.outlineThickness > 0) {
                    outline.texture().ifPresent(id ->
                            quad(context, RenderLayer.getGuiTextured(id), 19, 20, s.outlineColor));
                }
            } finally {
                context.getMatrices().pop();
            }
        }
    }

    /** The texture spans [-low, high] on both axes, matching Lunar's floor/ceil of the half size. */
    private static void quad(DrawContext context, RenderLayer layer, float low, float high, int color) {
        Matrix4f matrix = context.getMatrices().peek().getPositionMatrix();
        context.draw(consumers -> {
            var vertices = consumers.getBuffer(layer);
            vertices.vertex(matrix, -low, high, 0).texture(0, 1).color(color);
            vertices.vertex(matrix, high, high, 0).texture(1, 1).color(color);
            vertices.vertex(matrix, high, -low, 0).texture(1, 0).color(color);
            vertices.vertex(matrix, -low, -low, 0).texture(0, 0).color(color);
        });
    }
}
