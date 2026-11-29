package dev.renderhud.modules.cooldown;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Collections;

/**
 * Reconstructs the owner module's two cooldown maps. Messages replace entries in
 * the message map; fallback entries are kept separately and are only selected
 * when previewing or when no message-fed cooldowns exist.
 */
public final class CooldownStore {
    private final Map<String, CooldownEntry> messageEntries = new LinkedHashMap<>();
    private final Map<String, CooldownEntry> fallbackEntries = new LinkedHashMap<>();

    public void display(CooldownMessage message, long nowMillis) {
        Objects.requireNonNull(message, "message");
        messageEntries.put(message.name(), CooldownEntry.start(message, nowMillis));
    }

    public void display(String name, long durationMillis, String iconId, ApolloCooldownStyle style,
                        long nowMillis) {
        display(new CooldownMessage(name, durationMillis, iconId, style), nowMillis);
    }

    public void remove(String name) {
        if (name != null) messageEntries.remove(name);
    }

    public void reset() {
        messageEntries.clear();
    }

    public void addFallback(CooldownMessage message, long nowMillis) {
        Objects.requireNonNull(message, "message");
        fallbackEntries.put(message.name(), CooldownEntry.start(message, nowMillis));
    }

    public void clearFallbacks() {
        fallbackEntries.clear();
    }

    /** Removes expired entries from both source maps, matching the owner tick cleanup. */
    public void purgeExpired(long nowMillis) {
        messageEntries.values().removeIf(entry -> entry.expired(nowMillis));
        fallbackEntries.values().removeIf(entry -> entry.expired(nowMillis));
    }

    /** Selects the map exactly as the owner renderer does. */
    public Map<String, CooldownEntry> active(boolean preview, long nowMillis) {
        purgeExpired(nowMillis);
        if (preview || messageEntries.isEmpty()) {
            ensureFallbacks(nowMillis);
            return immutableCopy(fallbackEntries);
        }
        return immutableCopy(messageEntries);
    }

    public Map<String, CooldownEntry> messageEntries(long nowMillis) {
        purgeExpired(nowMillis);
        return immutableCopy(messageEntries);
    }

    public Map<String, CooldownEntry> fallbackEntries(long nowMillis) {
        purgeExpired(nowMillis);
        return immutableCopy(fallbackEntries);
    }

    private void ensureFallbacks(long nowMillis) {
        if (!fallbackEntries.isEmpty()) return;
        fallbackEntries.put("CombatTag", new CooldownEntry("CombatTag", 30_000L,
                "minecraft:golden_sword", null, nowMillis));
        fallbackEntries.put("EnderPearl", new CooldownEntry("EnderPearl", 12_000L,
                "minecraft:ender_pearl", null, nowMillis));
    }

    private static Map<String, CooldownEntry> immutableCopy(Map<String, CooldownEntry> source) {
        return Collections.unmodifiableMap(new LinkedHashMap<>(source));
    }
}
