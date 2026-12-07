package dev.renderhud.menu;

import java.text.Normalizer;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.ToDoubleFunction;

/** Minecraft-independent recovered native browser geometry. See docs/NATIVE-GUI-EVIDENCE.md. */
public final class ModBrowserLayout {
    public static final double WIDTH = 492;
    public static final double HEIGHT = 303;
    public static final double CARD_WIDTH = 115;
    public static final double GAP = 8;
    public static final int COLUMNS = 3;
    public static final Rect WINDOW = new Rect(0, 0, WIDTH, HEIGHT);
    public static final Rect CONTENT = new Rect(110, 42.5, WIDTH - 115, HEIGHT - 48);
    public static final Rect CLOSE = new Rect(WIDTH - 24, 8, 16, 16);
    public static final Rect PROFILE = new Rect(0, 42, 105, 16);
    public static final Rect EDIT_HUD = new Rect(8, HEIGHT - 15.5, 88, 11);

    // Literal recovered ARGB values, rather than a newly designed palette.
    public static final int WINDOW_OUTLINE = 0x601E1E1E;
    public static final int WINDOW_INNER_OUTLINE = 0x401E1E1E;
    public static final int WINDOW_FILL = 0xB21A1818;
    public static final int HEADER_FILL = 0x36000000;
    public static final int CARD_OUTLINE = 0x20E2E2E2;
    public static final int CARD_FILL = 0x20575757;
    public static final int CARD_HOVER = 0x50676767;
    public static final int ENABLED = 0xAF29D67A;
    public static final int ENABLED_HOVER = 0xFF29D67A;
    public static final int DISABLED = 0xAFDE2152;
    public static final int DISABLED_HOVER = 0xFFDE2152;

    public enum View { CARDS, COMPACT }

    /** Literal enum order recovered from the native sortingOptions setting. */
    public enum Sort {
        LAST_MODIFIED("Last modified"), ALPHABETICAL("Alphabetical"), CUSTOM("Custom");

        private final String label;
        Sort(String label) { this.label = label; }
        public String label() { return label; }
        public String iconPath() { return "icons/sort_icons/" + name().toLowerCase(Locale.ROOT) + ".png"; }
        /** Left click advances, right click reverses, including across the first enum value. */
        public Sort cycle(boolean forward) {
            return values()[Math.floorMod(ordinal() + (forward ? 1 : -1), values().length)];
        }
    }

    /** Original public/release category order; DEV is a development-only category. */
    public enum Category {
        ALL("All"), NEW("New"), HUD("Hud"), SERVER("Server"), MECHANIC("Mechanic");
        private final String label;
        Category(String label) { this.label = label; }
        public String label() { return label; }
    }

    public enum Target {
        NONE, CLOSE, MODS_TAB, SETTINGS_TAB, WAYPOINTS_TAB, PROFILE, EDIT_HUD,
        CATEGORY, VIEW_MODE, SORT_MODE, SEARCH, FPS_SETTINGS, FPS_TOGGLE,
        CARD_SETTINGS, CARD_TOGGLE, CARDS_SCROLLBAR
    }

    public record Hit(Target target, Category category, String modId) {
        public Hit(Target target) { this(target, null, null); }
        public Hit(Target target, Category category) { this(target, category, null); }
    }

    public record Rect(double x, double y, double width, double height) {
        public double right() { return x + width; }
        public double bottom() { return y + height; }
        public boolean contains(double px, double py) {
            return px >= x && px < right() && py >= y && py < bottom();
        }
    }

    public record Transform(double x, double y, double scale) {
        public double logicalX(double viewportX) { return (viewportX - x) / scale; }
        public double logicalY(double viewportY) { return (viewportY - y) / scale; }
        public Rect toViewport(Rect rect) {
            return new Rect(x + rect.x * scale, y + rect.y * scale,
                    rect.width * scale, rect.height * scale);
        }
    }

    public record Mod(String id, String name, Set<Category> categories, List<String> keywords, boolean enabled) {
        public Mod {
            categories = Set.copyOf(categories);
            keywords = List.copyOf(keywords);
        }
    }

    /** Positive logical scroll offsets; rendering translates by -scroll. */
    public record CardsScroll(double contentHeight, double maxScroll, double scroll, Rect track, Rect thumb) {
        public boolean scrollable() { return maxScroll > 0; }

        /** Retain the mouse's original grab offset inside the thumb when dragging. */
        public double scrollAt(double logicalMouseY, double grabOffset) {
            double travel = track.height() - thumb.height();
            if (!scrollable() || travel <= 0 || !Double.isFinite(logicalMouseY)
                    || !Double.isFinite(grabOffset)) return scroll;
            return Math.clamp((logicalMouseY - track.y() - grabOffset) / travel, 0, 1) * maxScroll;
        }
    }

    private final Transform transform;
    private final View view;
    private final List<Rect> headerTabs;
    private final Map<Category, Rect> categories;
    private final Rect viewButton;
    private final Rect sortButton;
    private final Rect search;

    /** textWidth measures the recovered Roboto Bold 14 font at its original half scale. */
    public ModBrowserLayout(double viewportWidth, double viewportHeight, double preferredScale,
                            View view, ToDoubleFunction<String> textWidth) {
        this.transform = fit(viewportWidth, viewportHeight, preferredScale);
        this.view = Objects.requireNonNull(view);
        Objects.requireNonNull(textWidth);
        List<String> labels = List.of("MODS", "SETTINGS", "WAYPOINTS");
        double[] widths = labels.stream().mapToDouble(label -> textWidth.applyAsDouble(spaced(label)) + 16).toArray();
        double start = WIDTH / 2 - (widths[0] + widths[1] + widths[2] + 16) / 2;
        headerTabs = List.of(new Rect(start, 8, widths[0], 16),
                new Rect(start + widths[0] + 8, 8, widths[1], 16),
                new Rect(start + widths[0] + widths[1] + 16, 8, widths[2], 16));
        EnumMap<Category, Rect> bounds = new EnumMap<>(Category.class);
        double offset = 0;
        for (Category category : Category.values()) {
            // The source measures the localized title case, then draws uppercase inside that box.
            double width = textWidth.applyAsDouble(spaced(category.label())) + 16;
            bounds.put(category, new Rect(CONTENT.x + offset, CONTENT.y + 1, width, 14));
            offset += width + 4;
        }
        categories = Map.copyOf(bounds);
        viewButton = new Rect(CONTENT.x + offset, CONTENT.y + 1, 14, 14);
        sortButton = new Rect(CONTENT.x + offset + 16, CONTENT.y + 1, 14, 14);
        search = new Rect(CONTENT.x + offset + 32, CONTENT.y + 1, CONTENT.width - offset - 34, 14);
    }

    /** Keep native logical dimensions. Fit the outer one-unit border as well as the window. */
    public static Transform fit(double viewportWidth, double viewportHeight, double preferredScale) {
        double width = positive(viewportWidth);
        double height = positive(viewportHeight);
        double scale = Math.min(positive(preferredScale), Math.min(width / (WIDTH + 2), height / HEIGHT));
        return new Transform((width - WIDTH * scale) / 2, (height - HEIGHT * scale) / 2, scale);
    }

    private static double positive(double value) {
        return Double.isFinite(value) && value > 0 ? value : 1;
    }

    public Transform transform() { return transform; }
    public View view() { return view; }
    public List<Rect> headerTabs() { return headerTabs; }
    public Map<Category, Rect> categories() { return categories; }
    public Rect viewButton() { return viewButton; }
    public Rect sortButton() { return sortButton; }
    public Rect search() { return search; }
    /** The scrollable card viewport; cards must not draw or receive clicks outside it. */
    public Rect cardViewport() {
        return new Rect(CONTENT.x(), CONTENT.y() + 22, CONTENT.width(), CONTENT.height() - 22);
    }

    public Rect card(int index) {
        if (index < 0) throw new IllegalArgumentException("Negative card index");
        double height = cardHeight();
        return new Rect(CONTENT.x + (CARD_WIDTH + GAP) * (index % COLUMNS),
                CONTENT.y + 22 + (height + GAP) * (index / COLUMNS), CARD_WIDTH, height);
    }

    public double cardHeight() { return view == View.COMPACT ? 22 : 112; }
    public double rowPitch() { return cardHeight() + GAP; }

    /** Native browser: right-6, top+20, width4, height-20 (CRIH...:303). */
    public Rect cardsScrollbar() {
        return new Rect(CONTENT.right() - 6, CONTENT.y() + 20, 4, CONTENT.height() - 20);
    }

    /**
     * Last occupied row's bottom plus the native four-unit padding. An empty result has no extent.
     * The malformed single-row branch in CFR is deliberately not used as evidence for card width
     * being a vertical extent; multi-row source and actual card heights determine this geometry.
     */
    public double cardsContentHeight(int count) {
        if (count < 0) throw new IllegalArgumentException("Negative card count");
        return count == 0 ? 0 : cardHeight() + rowPitch() * ((count - 1) / COLUMNS) + 4;
    }

    public double maxCardsScroll(int count) {
        return Math.max(0, cardsContentHeight(count) - cardsScrollbar().height());
    }

    public double clampCardsScroll(int count, double requested) {
        return Double.isNaN(requested) ? 0 : Math.clamp(requested, 0, maxCardsScroll(count));
    }

    /** Source scrollbar thumb height is viewportHeight squared / contentHeight. */
    public CardsScroll cardsScroll(int count, double requested) {
        Rect track = cardsScrollbar();
        double content = cardsContentHeight(count);
        double maximum = Math.max(0, content - track.height());
        double scroll = clampCardsScroll(count, requested);
        double thumbHeight = maximum == 0 ? track.height() : track.height() * track.height() / content;
        double thumbY = track.y() + (maximum == 0 ? 0 : scroll * track.height() / content);
        return new CardsScroll(content, maximum, scroll, track,
                new Rect(track.x(), thumbY, track.width(), thumbHeight));
    }

    public Rect cardIcon(int index) {
        Rect card = card(index);
        return view == View.COMPACT ? new Rect(card.x() + 6, card.y() + 6, 10, 10)
                : new Rect(card.x() + card.width() / 2 - 13, card.y() + card.height() / 2 - 40, 26, 26);
    }

    public Rect cardSettings(int index) {
        Rect card = card(index);
        return view == View.COMPACT ? new Rect(card.right() - 22, card.y, 22, 22)
                : new Rect(card.x, card.bottom() - 40, card.width, 20);
    }

    public Rect cardToggle(int index) {
        Rect card = card(index);
        return view == View.COMPACT ? new Rect(card.x, card.y, card.width - 22, 22)
                : new Rect(card.x, card.bottom() - 20, card.width, 20);
    }

    /** Locally implemented modules; enabled is read from live module state. */
    public static List<Mod> installedMods(boolean fpsEnabled) {
        return LocalModuleRegistry.browserMods(fpsEnabled);
    }

    public static List<Mod> installedMods(boolean fpsEnabled, boolean coordinatesEnabled) {
        return LocalModuleRegistry.browserMods(fpsEnabled, coordinatesEnabled);
    }

    public static List<Mod> installedMods(boolean fpsEnabled, boolean coordinatesEnabled,
                                          Set<String> localHudModules) {
        return LocalModuleRegistry.browserMods(fpsEnabled, coordinatesEnabled, localHudModules);
    }

    public static List<Mod> installedMods(boolean fpsEnabled, boolean coordinatesEnabled,
                                          Set<String> localHudModules,
                                          Map<String, Boolean> localHudEnabled) {
        return LocalModuleRegistry.browserMods(fpsEnabled, coordinatesEnabled,
                localHudModules, localHudEnabled);
    }

    public static List<Mod> visibleMods(String query, Category category, boolean fpsEnabled) {
        return visibleMods(query, category, fpsEnabled, false);
    }

    public static List<Mod> visibleMods(String query, Category category, boolean fpsEnabled,
                                        boolean coordinatesEnabled) {
        return visibleMods(query, category, fpsEnabled, coordinatesEnabled, Set.of(), Map.of());
    }

    public static List<Mod> visibleMods(String query, Category category, boolean fpsEnabled,
                                        boolean coordinatesEnabled, Set<String> localHudModules,
                                        Map<String, Boolean> localHudEnabled) {
        return filterMods(installedMods(fpsEnabled, coordinatesEnabled, localHudModules, localHudEnabled),
                query, category);
    }

    /** Applies source metadata only to supplied installed modules; metadata never installs a card. */
    public static List<Mod> filterMods(List<Mod> installed, String query, Category category) {
        Objects.requireNonNull(category);
        String needle = normalizeQuery(query);
        return installed.stream().map(ModBrowserMetadata::apply)
                .filter(mod -> category == Category.ALL || mod.categories.contains(category))
                .filter(mod -> normalizeQuery(mod.name).contains(needle)
                        || mod.keywords.stream().anyMatch(word -> normalizeQuery(word).contains(needle)))
                .toList();
    }

    /** Stable ties retain supplied registry order; no timestamps or custom positions are fabricated. */
    public static List<Mod> sortMods(List<Mod> mods, ModBrowserPreferences.State preferences) {
        return sortMods(mods, preferences, "");
    }

    /** Native custom positions are active only in All with a literally empty search field. */
    public static List<Mod> sortMods(List<Mod> mods, ModBrowserPreferences.State preferences, String query) {
        Objects.requireNonNull(mods);
        Objects.requireNonNull(preferences);
        return switch (preferences.sort()) {
            case ALPHABETICAL -> mods.stream().sorted(Comparator.comparing(
                    mod -> Objects.requireNonNullElse(mod.name(), mod.id()))).toList();
            case LAST_MODIFIED -> mods.stream().sorted(Comparator.comparingLong(
                    (Mod mod) -> preferences.lastModified().getOrDefault(mod.id(), 0L)).reversed()).toList();
            case CUSTOM -> {
                if (preferences.category() != Category.ALL || !Objects.requireNonNullElse(query, "").isEmpty())
                    yield List.copyOf(mods);
                Map<String, Integer> positions = new java.util.HashMap<>();
                for (int i = 0; i < preferences.customOrder().size(); i++)
                    positions.put(preferences.customOrder().get(i), i);
                yield mods.stream().sorted(Comparator.comparingInt(
                        mod -> positions.getOrDefault(mod.id(), Integer.MAX_VALUE))).toList();
            }
        };
    }

    /** Recovered accent/punctuation stripping, with locale-independent lowercasing. */
    public static String normalizeQuery(String query) {
        return Normalizer.normalize(Objects.requireNonNullElse(query, ""), Normalizer.Form.NFD)
                .replaceAll("[^A-Za-z0-9.]", "").toLowerCase(Locale.ROOT);
    }

    public static String spaced(String text) {
        return String.join(" ", text.split(""));
    }

    /** Viewport coordinates, shared by rendering and all mouse actions. Hidden cards never receive hits. */
    public Hit hitTest(double viewportX, double viewportY, String query, Category category, boolean fpsEnabled) {
        return hitTest(viewportX, viewportY, query, category, fpsEnabled, false);
    }

    /** Viewport coordinates for the live native module set. Hidden cards never receive hits. */
    public Hit hitTest(double viewportX, double viewportY, String query, Category category,
                       boolean fpsEnabled, boolean coordinatesEnabled) {
        return hitTest(viewportX, viewportY, query, category, fpsEnabled, coordinatesEnabled,
                Set.of(), Map.of());
    }

    /** Viewport coordinates for live local HUD batches and their enabled values. */
    public Hit hitTest(double viewportX, double viewportY, String query, Category category,
                       boolean fpsEnabled, boolean coordinatesEnabled,
                       Set<String> localHudModules, Map<String, Boolean> localHudEnabled) {
        return hitTest(viewportX, viewportY, query, category, fpsEnabled, coordinatesEnabled,
                localHudModules, localHudEnabled, 0);
    }

    /** Same hitboxes with the card viewport scrolled by logical units. */
    public Hit hitTest(double viewportX, double viewportY, String query, Category category,
                       boolean fpsEnabled, boolean coordinatesEnabled,
                        Set<String> localHudModules, Map<String, Boolean> localHudEnabled,
                        double cardsScroll) {
        return hitTest(viewportX, viewportY, visibleMods(query, category, fpsEnabled, coordinatesEnabled,
                localHudModules, localHudEnabled), cardsScroll);
    }

    /** Pass the exact filtered/sorted list used to draw cards, so reordered cards keep their own hits. */
    public Hit hitTest(double viewportX, double viewportY, List<Mod> visible, double cardsScroll) {
        Objects.requireNonNull(visible);
        double x = transform.logicalX(viewportX);
        double y = transform.logicalY(viewportY);
        CardsScroll metrics = cardsScroll(visible.size(), cardsScroll);
        double cardY = y + metrics.scroll();
        if (!WINDOW.contains(x, y)) return new Hit(Target.NONE);
        if (CLOSE.contains(x, y)) return new Hit(Target.CLOSE);
        for (int i = 0; i < headerTabs.size(); i++) {
            if (headerTabs.get(i).contains(x, y)) {
                return new Hit(switch (i) { case 0 -> Target.MODS_TAB; case 1 -> Target.SETTINGS_TAB; default -> Target.WAYPOINTS_TAB; });
            }
        }
        if (PROFILE.contains(x, y)) return new Hit(Target.PROFILE);
        if (EDIT_HUD.contains(x, y)) return new Hit(Target.EDIT_HUD);
        for (Category candidate : Category.values()) {
            if (categories.get(candidate).contains(x, y)) return new Hit(Target.CATEGORY, candidate);
        }
        if (viewButton.contains(x, y)) return new Hit(Target.VIEW_MODE);
        if (sortButton.contains(x, y)) return new Hit(Target.SORT_MODE);
        if (search.contains(x, y)) return new Hit(Target.SEARCH);
        if (metrics.scrollable() && metrics.track().contains(x, y)) return new Hit(Target.CARDS_SCROLLBAR);
        if (!cardViewport().contains(x, y)) return new Hit(Target.NONE);
        for (int index = 0; index < visible.size(); index++) {
            Mod mod = visible.get(index);
            if (cardSettings(index).contains(x, cardY)) {
                Target target = mod.id().equals("fps") ? Target.FPS_SETTINGS : Target.CARD_SETTINGS;
                return new Hit(target, null, mod.id());
            }
            if (cardToggle(index).contains(x, cardY)) {
                Target target = mod.id().equals("fps") ? Target.FPS_TOGGLE : Target.CARD_TOGGLE;
                return new Hit(target, null, mod.id());
            }
        }
        return new Hit(Target.NONE);
    }
}
