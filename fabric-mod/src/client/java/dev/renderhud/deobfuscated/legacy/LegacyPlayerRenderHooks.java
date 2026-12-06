package dev.renderhud.deobfuscated.legacy;

import dev.lunarmodules.modules.reachdisplay.ReachDisplayModule;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.hit.EntityHitResult;

import java.util.UUID;

/** Native player-model color boundary; selection and highlight enablement remain source-owned. */
public final class LegacyPlayerRenderHooks {
    private LegacyPlayerRenderHooks() {}

    public static int mixColor(LivingEntityRenderState state, int original) {
        if (!LegacyModules.replaces("reach-display") || !(state instanceof PlayerEntityRenderState playerState)) return original;
        var reach = LegacyHudModules.reach();
        if (!reach.settings.hud.enabled || !reach.settings.highlightAttackablePlayers) return original;
        var client = MinecraftClient.getInstance();
        if (client.world == null || !(client.world.getEntityById(playerState.id) instanceof PlayerEntity player)) return original;
        var team = player.getScoreboardTeam();
        var candidate = new ReachDisplayModule.Player(player.getUuid(), player.getGameProfile().getName(),
                player == client.player, team == null ? null : team.getName());
        var players = new ReachDisplayModule.PlayerProvider() {
            public ReachDisplayModule.LocalPlayer localPlayer() { return LegacyHudModules.localPlayer(client); }
            public UUID pointedEntityId() {
                return client.crosshairTarget instanceof EntityHitResult hit ? hit.getEntity().getUuid() : null;
            }
            public boolean hypixel() { return LegacyHudModules.hypixel(client); }
        };
        int[] color = {original};
        reach.renderPlayerHighlight(candidate, players, (selected, argb) -> color[0] = compose(original, argb));
        return color[0];
    }

    /** Highlight alpha is tint coverage; retain native alpha for invisible/transparent model rendering. */
    private static int compose(int original, int highlight) {
        int alpha = highlight >>> 24;
        int red = blend(original >> 16 & 255, highlight >> 16 & 255, alpha);
        int green = blend(original >> 8 & 255, highlight >> 8 & 255, alpha);
        int blue = blend(original & 255, highlight & 255, alpha);
        return original & 0xff000000 | red << 16 | green << 8 | blue;
    }

    private static int blend(int original, int highlight, int alpha) {
        return (original * (255 - alpha) + highlight * alpha + 127) / 255;
    }
}
