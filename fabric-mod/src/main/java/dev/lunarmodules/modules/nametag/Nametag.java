package dev.lunarmodules.modules.nametag;

import dev.lunarmodules.core.HudColor;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.function.IntSupplier;
import java.util.regex.Pattern;

/** Nametag2's exact module calculations and event mutations; no substitute text renderer. */
public final class Nametag<C> {
    public static final String ID = "NAMETAG";
    public static final int NAME_EVENT_PRIORITY = Integer.MAX_VALUE;
    public static final int NAME_CACHE_RESET_PRIORITY = 100;
    public static final int KEY_NONE = 0;
    public record Keybind(int keyCode, boolean shift, boolean control, boolean alt) {}
    public static final class Settings {
        /** Source range [0,1], float. */
        public float nametagBackgroundOpacity = 1.0f;
        public Keybind toggleNametagsKeybind = new Keybind(KEY_NONE, false, false, false);
        public Keybind togglePlayerNametagsKeybind = new Keybind(KEY_NONE, false, false, false);
        public boolean nametag = true;
        public boolean nametagShadow = false;
        public boolean toggleNametags = true; // chat notices, NOT the visibility switch
        public boolean hideNametagsInF1 = false;
        public boolean replaceOwnNametagColor = false;
        /** Source color disables opacity; replacement uses TextColor RGB only. */
        public HudColor ownNametagColor = HudColor.constant(-1);
        public void setNametagBackgroundOpacity(float value) {
            if (Float.compare(value, 0.0f) < 0) value = 0.0f;
            if (Float.compare(value, 1.0f) > 0) value = 1.0f;
            nametagBackgroundOpacity = value; // source precision operand 0
        }
    }
    public interface Entity {
        /** Exactly instanceof C_00416, not the broader Hitbox C_00777 predicate. */
        boolean isNamePlayer();
        UUID uniqueId();
        String name();
        Entity vehicle();
    }
    /**
     * Required Adventure immutable component operation. Preserve styles, fonts, decorations,
     * click/hover data and component structure; do not flatten to a string. colorPerMatch is
     * evaluated once per matching replacement, just as the original replacement lambda.
     */
    @FunctionalInterface public interface Components<C> {
        C replaceColor(C component, Pattern literalName, IntSupplier rgbPerMatch);
    }
    /** Mutable original C_04494 event, including selected-main-line replacement semantics. */
    public static final class NameEvent<C> {
        public final Entity entity;
        public double x, y, z;
        public boolean cancelled;
        private List<C> lines;
        private C mainLine;
        public NameEvent(Entity entity, double x, double y, double z, List<C> lines, C mainLine) {
            this.entity = entity; this.x = x; this.y = y; this.z = z;
            this.lines = Objects.requireNonNull(lines); this.mainLine = mainLine;
        }
        public List<C> lines() { return lines; }
        public void setLines(List<C> lines) { this.lines = Objects.requireNonNull(lines); }
        public C mainLine() { return lines.isEmpty() ? null : mainLine == null ? lines.get(0) : mainLine; }
        public void setMainLine(C line) {
            if (!lines.isEmpty()) {
                int index = Math.max(0, lines.indexOf(mainLine()));
                lines.set(index, line);
                mainLine = line;
            }
        }
    }
    /** C_04474 branch carries a list, modified flag and vehicle-chain lookup. */
    public static final class ModernNameEvent<C> {
        public final Entity entity;
        public final List<C> lines;
        public boolean cancelled;
        private boolean modified;
        public ModernNameEvent(Entity entity, List<C> lines) {
            this.entity = entity; this.lines = Objects.requireNonNull(lines);
        }
        public boolean modified() { return modified; }
        public void setLine(int index, C line) { lines.set(index, Objects.requireNonNull(line)); modified = true; }
        /**
         * Preserve C_04472.m_24886 literally: a directly supplied player returns null;
         * only a player reached as a vehicle is returned. Do not "fix" this asymmetry.
         */
        public Entity associatedPlayer() {
            Entity current = entity;
            while (!Objects.requireNonNull(current).isNamePlayer()) {
                current = current.vehicle();
                if (current != null && current.isNamePlayer()) return current;
                if (current == null) break;
            }
            return null;
        }
    }

    private final Settings settings;
    private final Components<C> components;
    private boolean enabled = true;
    private boolean allNamesHidden, playerNamesHidden;
    private Pattern cachedOwnName;
    public Nametag() { this(new Settings(), null); }
    public Nametag(Components<C> components) { this(new Settings(), Objects.requireNonNull(components)); }
    public Nametag(Settings settings, Components<C> components) {
        this.settings = Objects.requireNonNull(settings); this.components = components;
    }
    public Settings settings() { return settings; }
    public boolean isEnabled() { return enabled; }
    public void setEnabled(boolean enabled) { this.enabled = enabled; }
    public boolean allNamesHidden() { return allNamesHidden; }
    public boolean playerNamesHidden() { return playerNamesHidden; }
    public Pattern cachedOwnName() { return cachedOwnName; }

    /** Source keybinds have both m_12548(true) and m_12547(true); adapter preserves those flags. */
    public boolean onToggleAllKeybind(boolean worldPresent, Consumer<String> chat) {
        if (!worldPresent) return false;
        allNamesHidden = !allNamesHidden;
        if (settings.toggleNametags) Objects.requireNonNull(chat).accept(
                "All nametags are " + (!allNamesHidden ? "now" : "no longer") + " enabled.");
        return true;
    }
    public boolean onTogglePlayerKeybind(boolean worldPresent, Consumer<String> chat) {
        if (!worldPresent) return false;
        playerNamesHidden = !playerNamesHidden;
        if (settings.toggleNametags) Objects.requireNonNull(chat).accept(
                "Player nametags are " + (!playerNamesHidden ? "now" : "no longer") + " enabled.");
        return true;
    }
    public boolean shouldRender(Entity entity, boolean hideGui) {
        if (!enabled) return true;
        if (settings.hideNametagsInF1 && hideGui) return false;
        return !allNamesHidden && (!playerNamesHidden || entity == null || !entity.isNamePlayer());
    }
    /** Predicate OICOHIHIOROHRIRIIHCHOCOHHCCHOH is intentionally not relabeled by version. */
    public float backgroundOpacity(boolean sourceFullOpacityPredicate) {
        float multiplier = sourceFullOpacityPredicate ? 1.0f : 0.25f;
        return enabled ? settings.nametagBackgroundOpacity * multiplier : multiplier;
    }
    /** Source C_04380 reset callback is subscribed only while the module is active. */
    public void onNameCacheResetEvent() { if (enabled) cachedOwnName = null; }

    public void onNameEvent(NameEvent<C> event, Entity localPlayer, boolean hideGui) {
        Objects.requireNonNull(event);
        if (!enabled) return; // no subscription while disabled
        if (!shouldRender(event.entity, hideGui)) {
            event.cancelled = true;
            event.setLines(new ArrayList<>());
        } else if (settings.replaceOwnNametagColor) {
            if (localPlayer == null || event.entity == null || !event.entity.isNamePlayer()
                    || !event.entity.uniqueId().equals(localPlayer.uniqueId())) return;
            event.setMainLine(replace(Objects.requireNonNull(event.mainLine()), localPlayer));
        }
    }
    public void onModernNameEvent(ModernNameEvent<C> event, Entity localPlayer, boolean hideGui, int sourceVersion) {
        Objects.requireNonNull(event);
        if (!enabled || sourceVersion < 16) return;
        Entity player = event.associatedPlayer();
        if (player == null) return;
        if (!shouldRender(player, hideGui)) {
            event.cancelled = true;
        } else if (player == localPlayer) {
            // Original modern handler DOES NOT check replaceOwnNametagColor.
            for (int i = 0; i < event.lines.size(); i++) event.setLine(i, replace(event.lines.get(i), localPlayer));
        }
    }
    private C replace(C component, Entity localPlayer) {
        if (components == null) throw new UnsupportedOperationException(
                "Native Adventure component replacement service is required; strings are not a substitute");
        if (cachedOwnName == null) cachedOwnName = Pattern.compile(localPlayer.name(), Pattern.LITERAL);
        return components.replaceColor(component, cachedOwnName,
                () -> settings.ownNametagColor.at(0.0f) & 0xffffff);
    }
    /** Rendering is reached through the original events, which are emitted by missing native code. */
    public void renderNativeName() {
        throw new UnsupportedOperationException("Missing C_00231.m_00889/m_00890 native name compositor and "
                + "C_00239 cache implementation (C_00142.m_00736). Native glyph metrics, billboard matrices, "
                + "background dimensions, depth/blend/cull passes and text rasterization are not bundled.");
    }
}
