package dev.renderhud.menu;

import java.text.Normalizer;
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
        CARD_SETTINGS, CARD_TOGGLE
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
        double height = view == View.COMPACT ? 22 : 112;
        return new Rect(CONTENT.x + (CARD_WIDTH + GAP) * (index % 3),
                CONTENT.y + 22 + (height + GAP) * (index / 3), CARD_WIDTH, height);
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
        Objects.requireNonNull(category);
        String needle = normalizeQuery(query);
        return installedMods(fpsEnabled, coordinatesEnabled, localHudModules, localHudEnabled).stream()
                .filter(mod -> category == Category.ALL || mod.categories.contains(category))
                .filter(mod -> normalizeQuery(mod.name).contains(needle)
                        || mod.keywords.stream().anyMatch(word -> normalizeQuery(word).contains(needle)))
                .toList();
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
        double x = transform.logicalX(viewportX);
        double y = transform.logicalY(viewportY);
        double cardY = y + Math.max(0, cardsScroll);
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
        if (!cardViewport().contains(x, y)) return new Hit(Target.NONE);
        List<Mod> visible = visibleMods(query, category, fpsEnabled, coordinatesEnabled,
                localHudModules, localHudEnabled);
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
