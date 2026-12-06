package dev.lunarmodules.modules.reachdisplay;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.core.HudSettings;
import dev.lunarmodules.core.HudSize;
import dev.lunarmodules.render.TextHudRenderer;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;

/** Portable translation of ReachDisplay; the host dispatches the original events. */
public final class ReachDisplayModule {
    public static final String ID = "REACH_DISPLAY";
    public static final HudSize HUD_SIZE = new HudSize(10, 18, 22, 40, 65, 72);

    public static final class Settings {
        public final HudSettings hud = new HudSettings(70, 106, Anchor.TOP_LEFT, HUD_SIZE);
        public boolean reverseOrder = false;
        public boolean hideZero = false;
        public boolean highlightAttackablePlayers = false;
        // C_04929.m_26601 rounds alpha * 255, rather than truncating it.
        public int highlightColor = 0x4d00ff00;
    }

    public record LocalPlayer(UUID id, int ticksExisted, double entityInteractionRange) {}
    public record Player(UUID id, String name, boolean self, String teamName) {}

    public interface PlayerProvider {
        /** Null when the client has no local player. */
        LocalPlayer localPlayer();
        UUID pointedEntityId();
        boolean hypixel();
    }

    @FunctionalInterface
    public interface Labels {
        /** The shared_info/blocks translation, including its original spacing. */
        String blocks();
    }

    @FunctionalInterface
    public interface PlayerHighlightRenderer {
        /** Apply the supplied tint in the host's original player-render hook. */
        void highlight(Player player, int argb);
    }

    public final Settings settings;
    private final DecimalFormat format = new DecimalFormat("#.##", new DecimalFormatSymbols(Locale.ENGLISH));
    private final TextHudRenderer renderer = new TextHudRenderer();
    private boolean resetArmed;
    private long sentTime;
    private double pendingDistance;
    private int entityId;
    private double reach;

    public ReachDisplayModule() { this(new Settings()); }
    public ReachDisplayModule(Settings settings) { this.settings = Objects.requireNonNull(settings); }
    public String getId() { return ID; }
    public double reach() { return reach; }
    public boolean resetArmed() { return resetArmed; }

    /** EventPreAttackEntity: record the target and distance, not a displayed hit yet. */
    public void onPreAttack(int targetEntityId, double distance, LocalPlayer player) {
        entityId = targetEntityId;
        pendingDistance = distance;
        sentTime = Objects.requireNonNull(player).ticksExisted();
    }

    /** C_04539: status 2 for the recorded entity within an inclusive four-tick window. */
    public void onEntityStatus(int status, int targetEntityId, LocalPlayer player) {
        if (status == 2 && targetEntityId == entityId
                && Objects.requireNonNull(player).ticksExisted() - sentTime <= 4L) {
            reach = Math.min(player.entityInteractionRange(), pendingDistance);
        }
    }

    /** C_04595: retain the original alternating flag, including when the player is absent. */
    public void onTimerEvent(LocalPlayer player) {
        if (player == null || player.ticksExisted() - sentTime >= 80L) {
            if (resetArmed) reach = 0.0;
            resetArmed = !resetArmed;
        }
    }

    public String value(Labels labels) { return value(labels, Locale.getDefault()); }

    /** Locale affects capitalization only; the numeric format always uses English symbols. */
    public String value(Labels labels, Locale capitalizationLocale) {
        if (settings.hideZero && reach == 0.0) return null;
        String number = format.format(reach);
        String suffix = Objects.requireNonNull(labels.blocks());
        if (!settings.reverseOrder) return number + suffix;
        String trimmed = suffix.trim();
        // vavi.util.StringUtil.capitalize has the same substring behavior for empty text.
        return trimmed.substring(0, 1).toUpperCase(capitalizationLocale) + trimmed.substring(1) + ": " + number;
    }

    /** Low-level painter, as in TextHudRenderer; host owns module visibility/enable dispatch. */
    public TextHudRenderer.Layout render(HudCanvas canvas, Labels labels, int viewportWidth, int viewportHeight) {
        String text = value(labels);
        return text == null ? null : renderer.render(canvas, settings.hud, text, viewportWidth, viewportHeight);
    }

    public boolean shouldHighlight(Player candidate, PlayerProvider players) {
        if (!settings.hud.enabled || !settings.highlightAttackablePlayers) return false;
        LocalPlayer local = players.localPlayer();
        UUID pointed = players.pointedEntityId();
        return candidate != null && local != null && pointed != null
                && !Objects.equals(candidate.id(), local.id())
                && !isNpc(candidate, players.hypixel()) && candidate.id().equals(pointed);
    }

    public boolean renderPlayerHighlight(Player candidate, PlayerProvider players, PlayerHighlightRenderer target) {
        if (!shouldHighlight(candidate, players)) return false;
        Objects.requireNonNull(target).highlight(candidate, settings.highlightColor);
        return true;
    }

    /** C_04826.m_26212/m_26210, including the Hypixel UUID-v1 exception. */
    public static boolean isNpc(Player player, boolean hypixel) {
        if (player.self()) return false;
        String team = player.teamName();
        if (team != null && (team.contains("npc") || team.startsWith("CIT-"))) return true;
        int version = player.id().version();
        if (version != 4 && !(hypixel && version == 1)) return true;
        String name = player.name();
        return name.contains(" ") || name.isBlank() || name.contains("§");
    }
}
