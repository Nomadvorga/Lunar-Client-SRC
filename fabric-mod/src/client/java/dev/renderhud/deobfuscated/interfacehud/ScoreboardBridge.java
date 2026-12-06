package dev.renderhud.deobfuscated.interfacehud;

import dev.lunarmodules.modules.scoreboard.Scoreboard;
import dev.renderhud.deobfuscated.interfacehud.mixin.InGameHudAccess;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.Team;
import net.minecraft.scoreboard.number.StyledNumberFormat;

public final class ScoreboardBridge extends HudBridge {
    private final Scoreboard.Settings settings = new Scoreboard.Settings();
    private final Scoreboard module = new Scoreboard(settings);
    ScoreboardBridge() { super("scoreboard", Scoreboard.ID); }
    @Override public Object settings() { return settings; }
    @Override public boolean enabled() { return settings.enabled; }
    @Override public void enabled(boolean value) { settings.enabled = value; }
    @Override public void changed() { settings.scale = scale(settings.scale, .25f, 5); settings.borderThickness = scale(settings.borderThickness, .5f, 3); }
    @Override public String limitations() { return "Native scoreboard, teams and number formats. Unknown original special-slot predicate/replay/nick-hider gates are not asserted; source catalog retains MISMATCH."; }
    public boolean render(DrawContext context) {
        if (!InterfaceHudModules.installed() || !enabled()) return false;
        var client = MinecraftClient.getInstance();
        if (client.world == null || client.player == null) return false;
        var board = client.world.getScoreboard();
        Scoreboard.Board nativeBoard = new Scoreboard.Board() {
            @Override public Scoreboard.Objective objectiveInDisplaySlot(int slot) {
                ScoreboardObjective objective = board.getObjectiveForSlot(ScoreboardDisplaySlot.FROM_ID.apply(slot));
                return objective == null ? null : objective(board, objective);
            }
            @Override public Integer localTeamColorIndex() { Team team = client.player.getScoreboardTeam(); return team == null ? null : team.getColor().getColorIndex(); }
        };
        var input = new Scoreboard.Input(true, nativeBoard, false, 28, false, false, false,
                new Scoreboard.ReplayGate(false, false, false, false), null);
        try (var canvas = new InterfaceCanvas(context)) {
            var result = module.render(canvas, () -> input, false, context.getScaledWindowWidth(), context.getScaledWindowHeight(), Scoreboard.STATIC_COLORS);
            if (result != null && !result.rows().isEmpty()) InterfaceHudEvidence.scoreboardPainted(result);
        }
        return true;
    }
    private static Scoreboard.Objective objective(net.minecraft.scoreboard.Scoreboard board, ScoreboardObjective objective) {
        return new Scoreboard.Objective() {
            @Override public Scoreboard.Text displayName() { return new NativeHudText(objective.getDisplayName()); }
            @Override public java.util.List<Scoreboard.Score> sortedScores() {
                // Portable geometry reverses its input. Retain all entries before its own hidden/15-row policy.
                var format = objective.getNumberFormatOr(StyledNumberFormat.RED);
                return board.getScoreboardEntries(objective).stream().sorted(InGameHudAccess.interfacehud$scoreOrder().reversed())
                        .map(entry -> { var score = new NativeHudText(entry.formatted(format)); return new Scoreboard.Score(entry.owner(), new NativeHudText(entry.name()), score, score); }).toList();
            }
            @Override public Scoreboard.Team team(String name) {
                Team team = board.getScoreHolderTeam(name);
                return team == null ? null : player -> new NativeHudText(Team.decorateName(team, NativeHudText.unwrap(player)));
            }
        };
    }
}
