package dev.renderhud.deobfuscated.serverfeatures;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.scoreboard.*;
import net.minecraft.text.Text;

import java.util.*;

final class ServerSnapshots {
    private ServerSnapshots() {}
    static List<Text> sidebar(MinecraftClient client) {
        if (client.world == null) return List.of();
        var board = client.world.getScoreboard();
        var objective = board.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
        if (objective == null) return List.of();
        return board.getScoreboardEntries(objective).stream().filter(entry -> !entry.hidden())
                .sorted(Comparator.comparingInt(ScoreboardEntry::value).reversed().thenComparing(ScoreboardEntry::owner, String.CASE_INSENSITIVE_ORDER))
                .limit(15).map(entry -> (Text) Team.decorateName(board.getScoreHolderTeam(entry.owner()), entry.name())).toList();
    }
    static Text tab(MinecraftClient client, PlayerListEntry entry) {
        // Native default formatting without reusing a flattened legacy name.
        return entry.getDisplayName() != null ? entry.getDisplayName() : Team.decorateName(entry.getScoreboardTeam(), Text.literal(entry.getProfile().getName()));
    }
    static List<PlayerListEntry> players(MinecraftClient client) {
        return client.getNetworkHandler() == null ? List.of() : List.copyOf(client.getNetworkHandler().getPlayerList());
    }
}
