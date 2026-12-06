package dev.renderhud.deobfuscated.interfacehud;

import dev.lunarmodules.modules.totemcounter.TotemCounterModule;
import dev.renderhud.deobfuscated.hud.AdditionalHudModules;
import dev.renderhud.deobfuscated.legacy.LegacyNametagHooks;
import dev.renderhud.deobfuscated.serverfeatures.ServerFeatureModules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;

import java.util.ArrayList;
import java.util.List;

public final class InterfaceNameHooks {
    public record Lines(boolean cancelled, List<Text> values, int mainIndex) {}
    private InterfaceNameHooks() {}
    /** Synthetic admission is confined to the opt-in Tier evidence scene; painting remains native. */
    public static boolean admitEvidenceSelfLabel(LivingEntity entity) {
        return InterfaceHudEvidence.admitSelfLabel(entity);
    }
    public static Lines compose(EntityRenderState state, Text original) {
        var client = MinecraftClient.getInstance();
        var entity = ((LabelEntity)state).interfacehud$entity();
        var nametags = InterfaceHudModules.nametag();
        var event = nametags.apply(entity, state.x, state.y, state.z, new ArrayList<>(List.of(original)), original);
        if (event.cancelled) { InterfaceHudEvidence.labelCancelled(entity); return new Lines(true, List.of(), 0); }
        List<Text> lines = event.lines(); Text main = event.mainLine();
        // PlayerEntityRenderer also emits a below-name scoreboard line. Decorate the selected native name only.
        boolean primary = original == state.displayName;
        if (entity instanceof PlayerEntity player && primary) {
            // LevelHead retains the native name object while inserting lines above or below it.
            lines = ServerFeatureModules.levelHeadLines(player, lines);
            lines = LegacyNametagHooks.decorate(player, lines);
            var tier = InterfaceHudModules.tiers().decorate(player, lines, main); lines = tier.lines(); main = tier.main();
            var values = new ArrayList<TotemCounterModule.Component>(); TotemCounterModule.Component selected = null;
            for (var line : lines) { var value = new NativeHudText(line); values.add(value); if (line == main) selected = value; }
            var totems = new TotemCounterModule.NametagEvent(player.getUuid(), true, false, values, selected);
            AdditionalHudModules.totems().decorateNametag(totems, client.player == null ? null : client.player.getUuid());
            var result = totems.lines.stream().map(NativeHudText::unwrap).toList();
            return new Lines(totems.cancelled, result, mainIndex(totems.lines, totems.name()));
        }
        return new Lines(false, List.copyOf(lines), mainIndex(lines, main));
    }
    private static int mainIndex(List<?> lines, Object main) {
        for (int i = 0; i < lines.size(); i++) if (lines.get(i) == main) return i;
        return 0;
    }
    public static void key(long window, int key, int scan, int action, int modifiers, boolean mouse) {
        if (!InterfaceHudModules.installed() || window != MinecraftClient.getInstance().getWindow().getHandle()) return;
        InterfaceHudModules.tab().input(key, scan, action, mouse);
        InterfaceHudModules.nametag().input(key, action, modifiers, mouse);
        InterfaceHudModules.tiers().input(key, scan, action, mouse);
    }
    public static void labelDrawn(EntityRenderState state, Lines lines, boolean shadow) {
        InterfaceHudEvidence.labelDrawn(((LabelEntity)state).interfacehud$entity(), lines, shadow);
    }
}
