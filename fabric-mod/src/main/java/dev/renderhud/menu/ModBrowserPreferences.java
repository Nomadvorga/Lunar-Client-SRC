package dev.renderhud.menu;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.renderhud.menu.ModBrowserLayout.Category;
import dev.renderhud.menu.ModBrowserLayout.Sort;
import dev.renderhud.menu.ModBrowserLayout.View;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;

/**
 * Native compactMenu/sortingOptions semantics with a local UiStateStore encoding.
 * Category/scroll, ordering ids and modification timestamps live in this explicit port namespace;
 * this is not a claim that the original profile JSON used this schema.
 */
public final class ModBrowserPreferences {
    public static final String NAMESPACE = "nativeModBrowser";

    /** Namespace for the root host's latest-file merge; the host owns the enclosing document. */
    public static String namespace() { return NAMESPACE; }
    private static final Map<UiStateStore, State> BASELINES = new WeakHashMap<>();

    public record State(View view, Sort sort, Category category, double cardsScroll,
                        List<String> customOrder, Map<String, Long> lastModified) {
        public State {
            Objects.requireNonNull(view);
            Objects.requireNonNull(sort);
            Objects.requireNonNull(category);
            cardsScroll = Double.isFinite(cardsScroll) ? Math.max(0, cardsScroll) : 0;
            LinkedHashSet<String> order = new LinkedHashSet<>();
            for (String id : Objects.requireNonNull(customOrder)) if (validId(id)) order.add(id);
            customOrder = List.copyOf(order);
            Map<String, Long> modified = new LinkedHashMap<>();
            Objects.requireNonNull(lastModified).forEach((id, timestamp) -> {
                if (validId(id) && timestamp != null && timestamp >= 0) modified.put(id, timestamp);
            });
            lastModified = Map.copyOf(modified);
        }

        public static State defaults() {
            return new State(View.CARDS, Sort.CUSTOM, Category.ALL, 0, List.of(), Map.of());
        }

        public State withView(View value) { return new State(value, sort, category, 0, customOrder, lastModified); }
        public State withSort(Sort value) { return new State(view, value, category, 0, customOrder, lastModified); }
        public State withCategory(Category value) { return new State(view, sort, value, 0, customOrder, lastModified); }
        public State withScroll(double value) { return new State(view, sort, category, value, customOrder, lastModified); }
        public State withCustomOrder(List<String> value) { return new State(view, sort, category, cardsScroll, value, lastModified); }

        /** Supply an actual interaction time; merely listing/rendering a card must never touch it. */
        public State touched(String id, long timestamp) {
            if (!validId(id) || timestamp < 0) throw new IllegalArgumentException("Invalid module modification");
            Map<String, Long> modified = new LinkedHashMap<>(lastModified);
            modified.put(id, timestamp);
            return new State(view, sort, category, cardsScroll, customOrder, modified);
        }
    }

    private ModBrowserPreferences() { }

    public static State load(UiStateStore store) throws IOException {
        Objects.requireNonNull(store);
        State state = read(store.load());
        synchronized (BASELINES) { BASELINES.put(store, state); }
        return state;
    }

    /** Tolerate invalid individual preference fields without touching or rewriting the file. */
    public static State read(JsonObject root) {
        JsonElement raw = Objects.requireNonNull(root).get(NAMESPACE);
        if (raw == null || !raw.isJsonObject()) return State.defaults();
        JsonObject saved = raw.getAsJsonObject();
        JsonElement compact = saved.get("compactMenu");
        View view = compact != null && compact.isJsonPrimitive() && compact.getAsJsonPrimitive().isBoolean()
                && compact.getAsBoolean() ? View.COMPACT : View.CARDS;
        Sort sort = enumValue(saved.get("sortingOptions"), Sort.class, Sort.CUSTOM);
        Category category = enumValue(saved.get("category"), Category.class, Category.ALL);
        double scroll = 0;
        JsonElement rawScroll = saved.get("cardsScroll");
        if (rawScroll != null && rawScroll.isJsonPrimitive() && rawScroll.getAsJsonPrimitive().isNumber()) {
            try { scroll = rawScroll.getAsDouble(); } catch (NumberFormatException ignored) { }
        }
        var order = new java.util.ArrayList<String>();
        JsonElement rawOrder = saved.get("customOrder");
        if (rawOrder != null && rawOrder.isJsonArray()) for (JsonElement element : rawOrder.getAsJsonArray()) {
            if (element.isJsonPrimitive() && element.getAsJsonPrimitive().isString()) order.add(element.getAsString());
        }
        Map<String, Long> modified = new LinkedHashMap<>();
        JsonElement rawModified = saved.get("lastModified");
        if (rawModified != null && rawModified.isJsonObject()) rawModified.getAsJsonObject().entrySet().forEach(entry -> {
            JsonElement element = entry.getValue();
            if (element.isJsonPrimitive() && element.getAsJsonPrimitive().isNumber()) {
                try { modified.put(entry.getKey(), element.getAsBigDecimal().longValueExact()); }
                catch (ArithmeticException | NumberFormatException ignored) { }
            }
        });
        return new State(view, sort, category, scroll, order, modified);
    }

    /**
     * Saves against the baseline captured by {@link #load(UiStateStore)}. Only fields changed by
     * this browser instance are applied to the latest document; another owner can therefore change
     * nativeBrowser fields after screen initialization without being overwritten by a stale State.
     *
     * Prefer {@link #save(UiStateStore, State, State)} when the caller already owns an explicit
     * baseline. This overload remains source-compatible for existing screens while making the
     * baseline explicit inside this helper rather than reusing the whole stale State as a patch.
     */
    public static void save(UiStateStore store, State state) throws IOException {
        Objects.requireNonNull(store);
        Objects.requireNonNull(state);
        State previous;
        synchronized (BASELINES) { previous = BASELINES.get(store); }
        if (previous == null) previous = load(store);
        save(store, previous, state);
    }

    /**
     * Applies only {@code next - previous} inside the native browser namespace to the latest
     * document. Unknown namespace fields and every unrelated root namespace come from the latest
     * load, not from either screen snapshot.
     */
    public static void save(UiStateStore store, State previous, State next) throws IOException {
        Objects.requireNonNull(store);
        Objects.requireNonNull(previous);
        Objects.requireNonNull(next);
        JsonObject latest = store.load();
        JsonElement raw = latest.get(NAMESPACE);
        if (raw != null && !raw.isJsonObject())
            throw new IOException("Invalid " + NAMESPACE + " state; original left unchanged");
        JsonObject merged = latest.deepCopy();
        JsonObject current = raw == null ? new JsonObject() : raw.getAsJsonObject().deepCopy();
        JsonObject before = encode(previous), after = encode(next);
        LinkedHashSet<String> keys = new LinkedHashSet<>(before.keySet());
        keys.addAll(after.keySet());
        for (String key : keys) {
            if (Objects.equals(before.get(key), after.get(key))) continue;
            if (after.has(key)) current.add(key, after.get(key).deepCopy());
            else current.remove(key);
        }
        merged.add(NAMESPACE, current);
        store.save(merged);
        synchronized (BASELINES) { BASELINES.put(store, next); }
    }

    private static JsonObject encode(State state) {
        JsonObject encoded = new JsonObject();
        encoded.addProperty("compactMenu", state.view() == View.COMPACT);
        encoded.addProperty("sortingOptions", state.sort().name());
        encoded.addProperty("category", state.category().name());
        encoded.addProperty("cardsScroll", state.cardsScroll());
        JsonArray order = new JsonArray();
        state.customOrder().forEach(order::add);
        encoded.add("customOrder", order);
        JsonObject modified = new JsonObject();
        state.lastModified().forEach(modified::addProperty);
        encoded.add("lastModified", modified);
        return encoded;
    }

    /** Detached merge preserves unrelated root keys and unknown keys inside our namespace. */
    public static JsonObject merge(JsonObject latest, State state) throws IOException {
        Objects.requireNonNull(state);
        JsonObject merged = Objects.requireNonNull(latest).deepCopy();
        JsonElement existing = merged.get(NAMESPACE);
        if (existing != null && !existing.isJsonObject())
            throw new IOException("Invalid " + NAMESPACE + " state; original left unchanged");
        JsonObject saved = existing == null ? new JsonObject() : existing.getAsJsonObject();
        saved.addProperty("compactMenu", state.view() == View.COMPACT);
        saved.addProperty("sortingOptions", state.sort().name());
        saved.addProperty("category", state.category().name());
        saved.addProperty("cardsScroll", state.cardsScroll());
        JsonArray order = new JsonArray();
        state.customOrder().forEach(order::add);
        saved.add("customOrder", order);
        JsonObject modified = new JsonObject();
        state.lastModified().forEach(modified::addProperty);
        saved.add("lastModified", modified);
        merged.add(NAMESPACE, saved);
        return merged;
    }

    private static <E extends Enum<E>> E enumValue(JsonElement raw, Class<E> type, E fallback) {
        if (raw == null || !raw.isJsonPrimitive() || !raw.getAsJsonPrimitive().isString()) return fallback;
        try { return Enum.valueOf(type, raw.getAsString().toUpperCase(Locale.ROOT)); }
        catch (IllegalArgumentException invalid) { return fallback; }
    }

    private static boolean validId(String value) {
        return value != null && value.matches("[a-z0-9]+(?:-[a-z0-9]+)*");
    }
}
