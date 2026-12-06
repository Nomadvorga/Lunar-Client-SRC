package dev.lunarmodules.modules.itemtracker;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.core.HudPlacement;
import dev.lunarmodules.core.HudPositionState;
import dev.lunarmodules.core.HudSettings;
import dev.lunarmodules.core.HudSize;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/** ItemTracker.m_16310..m_16327 and C_03181, without game/native dependencies. */
public final class ItemTracker {
    public static final String ID = "ITEM_TRACKER";
    public record Stack(String rawDisplayName, String displayName, int count) {
        public Stack { Objects.requireNonNull(rawDisplayName); Objects.requireNonNull(displayName); }
    }
    public record Inventory(List<Stack> main, List<Stack> offhand, List<Stack> armor) {
        public Inventory { Objects.requireNonNull(main); Objects.requireNonNull(offhand); Objects.requireNonNull(armor); }
    }
    public record Tick(boolean playerPresent, boolean currentScreenOpen, boolean skyblockPredicate,
                       boolean skyblockOptionHidden, Inventory inventory) {}
    public record Delta(int amount, int duration) {}
    public record State(boolean enabled, boolean textShadow, boolean skyblockOnly, float popupDurationSec,
                        List<String> itemBlacklist, List<String> ignoreSlots, Map<String, Object> position, float scale) {
        public State { itemBlacklist = List.copyOf(itemBlacklist); ignoreSlots = List.copyOf(ignoreSlots); position = Map.copyOf(position); }
    }
    public final class Settings {
        public boolean enabled, textShadow, skyblockOnly;
        private float popupDurationSec = 5.0f;
        private final List<String> itemBlacklist = new ArrayList<>(), ignoreSlots = new ArrayList<>();
        public float popupDurationSec() { return popupDurationSec; }
        public List<String> itemBlacklist() { return Collections.unmodifiableList(itemBlacklist); }
        public List<String> ignoreSlots() { return Collections.unmodifiableList(ignoreSlots); }
        public void setPopupDurationSec(float value) {
            popupDurationSec = Math.max(.1f, Math.min(30f, value));
            durationTicks = Math.round(popupDurationSec * 20.0f);
        }
        public void addBlacklist(String value) { invalidateSnapshot(); itemBlacklist.add(value); }
        public boolean removeBlacklist(String value) { invalidateSnapshot(); return itemBlacklist.remove(value); }
        public void addIgnoreSlot(String value) {
            ignored.put(parseSlot(value), ignoreSlots.contains(value));
            invalidateSnapshot(); ignoreSlots.add(value); publishIgnoreSelection();
        }
        public boolean removeIgnoreSlot(String value) {
            // C_02067 invokes the element callback BEFORE replacing the option value.
            ignored.put(parseSlot(value), ignoreSlots.contains(value));
            invalidateSnapshot(); boolean result = ignoreSlots.remove(value); publishIgnoreSelection(); return result;
        }
        private void publishIgnoreSelection() { for (String value : ignoreSlots) ignored.put(parseSlot(value), ignoreSlots.contains(value)); }
    }
    private final Settings settings = new Settings();
    private final HudSettings hud = new HudSettings(10, 75, Anchor.MIDDLE_LEFT, new HudSize(25, 25, 25, 90, 90, 90));
    private final HudPositionState position = new HudPositionState(hud);
    private final LinkedHashMap<String, String> displayNames = new LinkedHashMap<>(42, .25f);
    private final LinkedHashMap<String, MutableDelta> deltas = new LinkedHashMap<>();
    private final Map<Integer, Boolean> ignored = new LinkedHashMap<>();
    private InventorySnapshot previous;
    private int durationTicks, cooldown = 10;
    private boolean suppressed = true, dirty;
    public ItemTracker() {
        hud.background = false; hud.textShadow = false;
        // C_02712.m_12599 immediately invokes its consumer, so the original initial duration is 100.
        settings.setPopupDurationSec(5.0f);
    }
    public Settings settings() { return settings; }
    public HudSettings hud() { return hud; }
    public int durationTicks() { return durationTicks; }
    public int cooldown() { return cooldown; }
    public boolean dirty() { return dirty; }
    public boolean suppressed() { return suppressed; }
    public Map<String, String> displayNames() { return Collections.unmodifiableMap(new LinkedHashMap<>(displayNames)); }
    public Map<String, Delta> deltas() {
        Map<String, Delta> result = new LinkedHashMap<>();
        deltas.forEach((key, d) -> result.put(key, new Delta(d.amount, d.duration)));
        return Collections.unmodifiableMap(result);
    }
    public boolean ignored(int slot) { return ignored.getOrDefault(slot, false); }
    /** C_04533 is the dirty event; snapshots are deferred until a tick with no current screen. */
    public void inventoryChanged() { if (settings.enabled) dirty = true; }
    public void reset() { deltas.clear(); displayNames.clear(); previous = null; cooldown = 20; dirty = false; }
    private void invalidateSnapshot() { deltas.clear(); previous = null; dirty = true; }
    public void tick(Tick input) {
        if (!settings.enabled) return;
        if (!input.skyblockOptionHidden() && settings.skyblockOnly && !input.skyblockPredicate()) {
            suppressed = true; deltas.clear(); return;
        }
        suppressed = false;
        if (cooldown > 0) { cooldown--; return; }
        if (!input.playerPresent()) return;
        deltas.values().removeIf(d -> --d.duration == 0);
        if (!input.currentScreenOpen() && dirty) {
            compare(snapshot(Objects.requireNonNull(input.inventory(), "Native inventory snapshot required")));
            dirty = false;
        }
    }
    private InventorySnapshot snapshot(Inventory input) {
        InventorySnapshot result = new InventorySnapshot(); int slot = 1;
        slot = add(result, input.main(), slot); slot = add(result, input.offhand(), slot); add(result, input.armor(), slot);
        return result;
    }
    private int add(InventorySnapshot result, List<Stack> stacks, int slot) {
        for (Stack stack : stacks) {
            if (stack != null) {
                String key = stack.rawDisplayName().toLowerCase(Locale.ROOT);
                result.add(key, slot, stack.count());
                if (!displayNames.containsKey(key)) {
                    if (displayNames.size() == 42) displayNames.remove(displayNames.keySet().iterator().next());
                    displayNames.put(key, stack.displayName());
                }
            }
            slot++;
        }
        return slot;
    }
    private void compare(InventorySnapshot next) {
        if (previous != null) {
            InventorySnapshot remaining = new InventorySnapshot(next);
            for (String key : previous.keys()) {
                int oldCount = previous.count(key, ignored), newCount = remaining.count(key, ignored);
                remaining.remove(key);
                if (oldCount != newCount && previous.total(key) != next.total(key)) change(key, newCount - oldCount);
            }
            for (String key : remaining.keys()) {
                int count = remaining.count(key, ignored);
                if (count != 0) change(key, count);
            }
        }
        previous = next;
    }
    private void change(String key, int amount) {
        MutableDelta existing = deltas.get(key);
        if (existing == null) deltas.put(key, new MutableDelta(amount, durationTicks));
        else { existing.duration = durationTicks; if ((existing.amount += amount) == 0) deltas.remove(key); }
    }
    public static int parseSlot(String value) {
        String[] parts = value.split(":", 3);
        return switch (parts[0]) {
            case "hotbar" -> parts.length > 1 ? Integer.parseInt(parts[1]) : -1;
            case "inv" -> parts.length > 2 ? Integer.parseInt(parts[1]) * 9 + Integer.parseInt(parts[2]) : -1;
            case "offhand" -> 37; case "boots" -> 38; case "leggings" -> 39;
            case "chestplate" -> 40; case "helmet" -> 41; default -> -1;
        };
    }
    public boolean visible(boolean preview) { return preview || !suppressed && !deltas.isEmpty(); }
    public HudPlacement render(HudCanvas canvas, int viewportWidth, int viewportHeight, boolean preview) {
        Objects.requireNonNull(canvas, "Native font/matrix backend required");
        HudPlacement p = HudPlacement.calculate(hud.anchor, viewportWidth, viewportHeight, 90, 25, hud.x, hud.y, hud.scale);
        if (hud.positionGridFactor > 0) p = p.pixelAligned(hud.positionGridFactor);
        if ((!settings.enabled && !preview) || !visible(preview)) return p;
        canvas.push(0, 0, hud.scale);
        try { paint(canvas, p.x(), p.y(), preview); } finally { canvas.pop(); }
        return p;
    }
    public void paint(HudCanvas canvas, float x, float y, boolean preview) {
        if (preview) {
            canvas.drawText("§7[§a+§7]§a 1 §fCobblestone", x, y, -16711936, settings.textShadow);
            canvas.drawText("§7[§c-§7]§c 1 §fCobblestone", x, y + 10.0f, -65536, settings.textShadow);
            return;
        }
        int row = 0, step = hud.anchor.name().toLowerCase(Locale.ROOT).contains("bottom_") ? -10 : 10;
        for (Map.Entry<String, MutableDelta> entry : deltas.entrySet()) {
            String key = entry.getKey();
            if (settings.itemBlacklist.contains(key) || key.equals("air")) continue;
            int amount = entry.getValue().amount;
            String name = displayNames.containsKey(key) ? displayNames.get(key) : capitalize(key, 3);
            String text = (amount > 0 ? "§7[§a+§7]§a " : "§7[§c-§7]§c ") + formatCount(amount) + " §f" + name;
            canvas.drawText(text, x, y + row * step, amount > 0 ? -16711936 : -65536, settings.textShadow);
            if (++row > 5) break;
        }
    }
    public static String capitalize(String text, int threshold) {
        StringBuilder out = new StringBuilder();
        for (String word : text.split(" ")) {
            if (word.length() < threshold) out.append(word).append(' ');
            else out.append(Character.toUpperCase(word.charAt(0))).append(word.substring(1)).append(' ');
        }
        return out.toString().trim();
    }
    public static String formatCount(int count) {
        count = Math.abs(count);
        if (count < 1000) return "" + count;
        return count < 1_000_000 ? String.format("%.2fK", count / 1000.0f) : String.format("%.2fM", count / 1_000_000.0f);
    }
    public State save() { return new State(settings.enabled, settings.textShadow, settings.skyblockOnly,
            settings.popupDurationSec, settings.itemBlacklist, settings.ignoreSlots, position.save(hud), hud.scale); }
    public void load(State state) {
        reset(); ignored.clear(); settings.itemBlacklist.clear(); settings.ignoreSlots.clear();
        settings.enabled = state.enabled(); settings.textShadow = state.textShadow(); settings.skyblockOnly = state.skyblockOnly();
        settings.setPopupDurationSec(state.popupDurationSec()); settings.itemBlacklist.addAll(state.itemBlacklist());
        settings.ignoreSlots.addAll(state.ignoreSlots()); settings.publishIgnoreSelection();
        position.load(hud, state.position()); hud.scale = state.scale();
    }
    public void resetSettings() {
        load(new State(false, false, false, 5, List.of(), List.of(), Map.of("x", 10, "y", 75), 1));
    }
    private static final class MutableDelta {
        int amount, duration; MutableDelta(int amount, int duration) { this.amount = amount; this.duration = duration; }
    }
}
