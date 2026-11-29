package dev.renderhud.client;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.renderhud.modules.damagetint.DamageTint;
import dev.renderhud.modules.damagetint.DamageTintSettings;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;

/** Minecraft side of Damage Tint: the heartbeat on ticks and the vignette after the misc overlays. */
public final class DamageTintClient {
    private static final Identifier VIGNETTE = Identifier.ofVanilla("textures/misc/vignette.png");
    private static final SoundEvent HEARTBEAT = SoundEvent.of(Identifier.of("renderhud", "heartbeat"));
    private static final DamageTint TINT = new DamageTint();

    private DamageTintClient() {
    }

    static void tick(MinecraftClient client) {
        DamageTintSettings settings = SimpleModules.settings(DamageTintSettings.class);
        ClientPlayerEntity player = client.player;
        if (!settings.enabled || player == null || excluded(player)) return;
        if (!settings.heartbeatAudio || client.isPaused()) return;
        float health = player.getHealth();
        if (TINT.heartbeatTick(settings, health, health / player.getMaxHealth())) {
            client.getSoundManager().play(PositionedSoundInstance.master(HEARTBEAT, 1.0f, settings.heartbeatAudioVolume));
        }
    }

    public static void render(DrawContext context) {
        DamageTintSettings settings = SimpleModules.settings(DamageTintSettings.class);
        ClientPlayerEntity player = MinecraftClient.getInstance().player;
        if (!settings.enabled || player == null || excluded(player)) return;
        DamageTint.vignetteColor(settings, player.getHealth() / player.getMaxHealth()).ifPresent(color -> {
            int width = context.getScaledWindowWidth(), height = context.getScaledWindowHeight();
            RenderSystem.disableDepthTest();
            RenderSystem.depthMask(false);
            context.drawTexture(RenderLayer::getVignette, VIGNETTE, 0, 0, 0.0f, 0.0f, width, height, width, height, color);
            RenderSystem.depthMask(true);
            RenderSystem.enableDepthTest();
        });
    }

    private static boolean excluded(ClientPlayerEntity player) {
        return player.getAbilities().creativeMode || player.isSpectator();
    }
}
