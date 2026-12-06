package dev.lunarmodules.modules.combo;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.core.HudSettings;
import dev.lunarmodules.core.HudSize;
import dev.lunarmodules.render.TextHudRenderer;
import java.util.Objects;

/** Combo.m_19840/m_19841/m_19843; status bytes are deliberately not filtered. */
public final class ComboModule {
    public static final String ID = "COMBO";
    public static final HudSize SIZE = new HudSize(10, 18, 22, 46, 56, 62);
    public final Settings settings = new Settings();
    private final ReplayValues replay;
    private final Translations translations;
    private final TextHudRenderer renderer = new TextHudRenderer();
    private int combo;
    private boolean timeoutToggle;
    private int lastAttackerTick;

    public static final class Settings {
        public final HudSettings hud = new HudSettings(-10.0F, 90.0F, Anchor.TOP_RIGHT, SIZE);
    }

    /** Wrappers must retain object identity across snapshots and event callbacks. */
    public interface Entity {}
    /** Original instanceof C_00777 is a player check, not a living-entity check. */
    public interface PlayerEntity extends Entity {}
    public record EntityStatus(Entity entity, byte status) {}
    /** lastAttacker may be null (Optional.empty in the source). */
    public record PlayerSnapshot(Entity lastAttacker, int lastAttackerTime,
                                 int ticksExisted, boolean wasJustHurt) {}

    @FunctionalInterface
    public interface ReplayValues {
        int value(String key, int liveValue);
        ReplayValues LIVE = (key, liveValue) -> liveValue;
    }

    @FunctionalInterface
    public interface Translations { String translate(String key, Object... arguments); }

    public ComboModule(Translations translations) { this(ReplayValues.LIVE, translations); }

    public ComboModule(ReplayValues replay, Translations translations) {
        this.replay = Objects.requireNonNull(replay);
        this.translations = Objects.requireNonNull(translations);
    }

    public String getId() { return ID; }
    public int combo() { return combo; }
    public int lastAttackerTick() { return lastAttackerTick; }
    public boolean timeoutToggle() { return timeoutToggle; }

    /** C_04508: hurt resets the count alone. Null is an absent local player. */
    public void onTick(PlayerSnapshot player) {
        if (player != null && player.wasJustHurt()) {
            combo = 0;
        }
    }

    /** C_04539 carries an entity and byte; the byte is unused by Combo. */
    public void onEntityStatus(EntityStatus event, PlayerSnapshot player) {
        Objects.requireNonNull(event);
        if (event.entity() instanceof PlayerEntity && player != null
                && player.lastAttacker() != null && player.lastAttacker() == event.entity()) {
            int attackerTime = player.lastAttackerTime();
            if (lastAttackerTick != attackerTime) {
                lastAttackerTick = attackerTime;
                // Preserve Java int subtraction and Math.abs, including overflow.
                if (Math.abs(attackerTime - player.ticksExisted()) <= 4) {
                    combo++;
                }
            }
        }
    }

    /** C_04595: caller dispatches the original event, rather than a guessed timer. */
    public void onTimeoutEvent(PlayerSnapshot player) {
        if (player != null && (player.lastAttacker() == null
                || player.ticksExisted() - player.lastAttackerTime() >= 80)) {
            if (timeoutToggle) {
                combo = 0;
            }
            timeoutToggle = !timeoutToggle;
        }
    }

    public String text() {
        int displayed = replay.value("combo", combo);
        return displayed == 0 ? translations.translate("noCombo")
                : translations.translate("combo", displayed);
    }

    public TextHudRenderer.Layout render(HudCanvas canvas, int viewportWidth, int viewportHeight) {
        return renderer.render(canvas, settings.hud, text(), viewportWidth, viewportHeight);
    }
}
