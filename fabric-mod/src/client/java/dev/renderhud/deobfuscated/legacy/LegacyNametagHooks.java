package dev.renderhud.deobfuscated.legacy;

import dev.lunarmodules.modules.ping.PingModule;
import dev.lunarmodules.modules.ping.PingNametag;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;

import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

/** Shared nametag host calls this after cancellation, for the primary player-name label only. */
public final class LegacyNametagHooks {
    private LegacyNametagHooks() {}

    /** Returns the original list on a source-policy no-op; existing native components are never copied or flattened. */
    public static List<Text> decorate(PlayerEntity player, List<Text> lines) {
        if (player == null || !LegacyModules.replaces("ping")) return lines;
        var ping = LegacyHudModules.ping();
        if (!ping.settings.enabled || !ping.nametag.settings.enabled) return lines;
        var client = MinecraftClient.getInstance();
        var team = player.getScoreboardTeam();
        var customName = player.getCustomName();
        var candidate = new PingNametag.Player(player.getUuid(), player.getGameProfile().getName(),
                team == null ? null : team.getName(), player == client.player,
                customName != null && customName.getStyle().isObfuscated());

        // The source only inserts lines. Unique opaque placeholders let it choose the order
        // without converting the host's styled/translatable components into portable runs.
        List<PingModule.RichText> portable = new ArrayList<>(lines.size());
        Map<PingModule.RichText, Text> originals = new IdentityHashMap<>();
        for (Text line : lines) {
            var placeholder = new PingModule.RichText(List.of());
            portable.add(placeholder); originals.put(placeholder, line);
        }
        if (!ping.nametag.onNametag(new PingNametag.Event(false, candidate, portable),
                LegacyHudModules.network(client), LegacyHudModules.hypixel(client),
                () -> LegacyHudModules.label("shared_info", "ms"))) return lines;

        List<Text> result = new ArrayList<>(portable.size());
        for (var line : portable) {
            if (originals.containsKey(line)) result.add(originals.get(line));
            else {
                var inserted = Text.empty();
                for (var run : line.runs()) inserted.append(Text.literal(run.text()).withColor(run.argb() & 0x00ffffff));
                result.add(inserted);
            }
        }
        return result;
    }
}
