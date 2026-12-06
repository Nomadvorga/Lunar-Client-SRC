package dev.lunarmodules.modules.ping;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.OptionalInt;
import java.util.UUID;

/** PING_NAMETAG's line-insertion hook; the host's world nametag renderer consumes these runs. */
public final class PingNametag {
    public static final String ID = "PING_NAMETAG";
    public static final class Settings {
        public boolean enabled = false;
        public boolean pingAbove = true;
    }
    public record Player(UUID id, String name, String teamName, boolean self, boolean obfuscatedCustomName) {}
    public record Event(boolean cancelled, Player player, List<PingModule.RichText> lines) {}
    public final Settings settings = new Settings();
    private final PingModule parent;
    public PingNametag(PingModule parent) { this.parent = Objects.requireNonNull(parent); }
    public String getId() { return ID; }

    /** Call only when the host enables this child; a null player means a non-player entity. */
    public boolean onNametag(Event event, PingModule.NetworkProvider network, boolean hypixel, PingModule.Labels labels) {
        if (network.localPlayerId() == null || event.cancelled() || event.player() == null) return false;
        Player player = event.player();
        if (isNpc(player, hypixel)) return false;
        int value = 0;
        boolean ownSpike = false;
        if (player.self()) {
            value = parent.displayedPing();
            ownSpike = true;
        } else {
            if (player.obfuscatedCustomName()) return false;
            OptionalInt latency = network.playerLatency(player.id());
            if (latency.isPresent()) value = Math.max(latency.getAsInt(), 0);
        }
        PingModule.RichText number = parent.format(value, ownSpike, null, labels);
        List<PingModule.Run> runs = new ArrayList<>();
        String prefix = parent.settings.pingPrefix;
        if (parent.settings.showPingPrefix && prefix != null && !prefix.trim().isEmpty()) {
            runs.add(new PingModule.Run(prefix, PingModule.opaque(parent.settings.pingPrefixColor)));
        }
        runs.addAll(number.runs());
        PingModule.RichText line = new PingModule.RichText(runs);
        if (settings.pingAbove) event.lines().add(line);
        else event.lines().add(0, line);
        return true;
    }

    private static boolean isNpc(Player player, boolean hypixel) {
        if (player.self()) return false;
        String team = player.teamName();
        if (team != null && (team.contains("npc") || team.startsWith("CIT-"))) return true;
        int version = player.id().version();
        if (version != 4 && !(hypixel && version == 1)) return true;
        return player.name().contains(" ") || player.name().isBlank() || player.name().contains("§");
    }
}
