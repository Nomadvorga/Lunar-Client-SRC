package dev.renderhud.client;

import com.google.gson.Gson;
import dev.renderhud.core.HudSettings;
import dev.renderhud.core.LocalHudModule;
import dev.renderhud.menu.ModBrowserLayout;
import dev.renderhud.menu.ModBrowserLayout.Category;
import dev.renderhud.menu.ModBrowserLayout.Hit;
import dev.renderhud.menu.ModBrowserLayout.Rect;
import dev.renderhud.menu.ModBrowserLayout.Target;
import dev.renderhud.menu.ModBrowserLayout.View;
import dev.renderhud.menu.ModBrowserMetadata;
import dev.renderhud.menu.ModBrowserPreferences;
import dev.renderhud.menu.UiStateStore;
import dev.renderhud.menu.NativeFpsSettings;
import dev.renderhud.menu.NativeFpsSettingsLayout;
import dev.renderhud.menu.NativeFpsSettingsLayout.Row;
import dev.renderhud.menu.LunarShapeGeometry;
import dev.renderhud.menu.NativeModuleSettings;
import dev.renderhud.menu.NativeModuleSettingsLayout;
import dev.renderhud.deobfuscated.PortableModuleRegistry;
import dev.renderhud.deobfuscated.navigation.LunarWaypointPages;
import dev.renderhud.deobfuscated.settings.DeobfuscatedSettingsCatalog;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.CubeMapRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.RotatingCubeMapRenderer;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ConfirmScreen;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.RotationAxis;
import net.fabricmc.loader.api.FabricLoader;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.EnumMap;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.IdentityHashMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Consumer;
import java.lang.ref.WeakReference;

import static dev.renderhud.menu.ModBrowserLayout.*;

/** Recovered native Lunar mod-selection shell backed by the locally implemented modules. */
public final class LunarModsScreen extends Screen {
    private static final Logger LOGGER = LoggerFactory.getLogger("renderhud-native-mods");
    private static final Gson GSON = new Gson();
    private static final RotatingCubeMapRenderer PANORAMA = new RotatingCubeMapRenderer(
            new CubeMapRenderer(Identifier.of("renderhud", "textures/menu/panorama")));
    private final Screen parent;
    private final Runnable openHudEditor;
    private final Consumer<String> openModuleSettings;
    private final Map<Face, Atlas> fonts = new EnumMap<>(Face.class);
    private final Map<String, Boolean> availableGraphics = new HashMap<>();
    private ModBrowserLayout layout;
    private TextFieldWidget searchField;
    private String query = "";
    private Category category = Category.ALL;
    private View view = View.CARDS;
    private ModBrowserPreferences.State browserPreferences = ModBrowserPreferences.State.defaults();
    private UiStateStore browserStore;
    private boolean browserPreferencesLoaded;
    private String notice;
    private int searchStart;
    private boolean settingsOpen;
    private String expandedColor;
    private enum Tab { MODS, SETTINGS, WAYPOINTS }
    private Tab activeTab = Tab.MODS;
    private final Map<Tab, TabState> tabStates = new EnumMap<>(Tab.class);
    private SearchState browserSearch = SearchState.EMPTY;
    private boolean restoringNavigation;
    private String focusedOption;
    private NativeFpsSettingsLayout settingsLayout;
    private NativeModuleSettings.Page moduleSettingsPage;
    private NativeModuleSettingsLayout moduleSettingsLayout;
    private double settingsScroll;
    private double cardsScroll;
    private NativeFpsSettingsLayout.Hit dragging;
    private NativeModuleSettingsLayout.Hit moduleDragging;
    private boolean draggingScrollbar;
    private boolean draggingCardsScrollbar;
    private TextFieldWidget valueField;
    private String editingId;
    private int valueStart;
    private boolean awaitingEditor;
    private boolean suppressCapturedCharacter;
    private final Deque<SettingsState> settingsAncestors = new ArrayDeque<>();
    private final Map<Screen, LunarWidgetSettingsPage> editorPages = new IdentityHashMap<>();
    private static WeakReference<LunarModsScreen> nestedOwner = new WeakReference<>(null);
    private record SearchState(String query, int cursor, int selection, int start, boolean focused) {
        private static final SearchState EMPTY = new SearchState("", 0, 0, 0, false);
    }
    private record SettingsState(NativeModuleSettings.Page page, SearchState search, double scroll,
                                 String expandedColor, Set<String> expandedGroups,
                                 Set<String> fpsExpandedGroups, String focusedOption) { }
    private record TabState(boolean settingsOpen, SettingsState current, List<SettingsState> ancestors,
                            String notice, boolean awaitingEditor) { }
    private final Set<String> expandedGroups = new HashSet<>();
    private final Set<String> moduleExpandedGroups = new HashSet<>();
    private final Map<String, int[]> graphicSizes = new HashMap<>();
    private final Map<String, Boolean> lastToggle = new HashMap<>();
    private final Map<String, Long> toggleStarted = new HashMap<>();
    private NativeImageBackedTexture colorPlane;
    private float planeHue = Float.NaN;
    private static final Identifier COLOR_PLANE = Identifier.of("renderhud", "dynamic/native-color-plane");
    private static final int[] PRESETS = {-5636096, -43691, -22016, -171, -16733696, -11141291,
            -11141121, -16733526, -16777046, -11184641, -43521, -5635926};
    private static final Set<String> LOCAL_HUD_CARDS = java.util.stream.Stream.concat(java.util.stream.Stream.of("clock", "memory",
            "day-counter", "armor-status", "playtime", "f3-display", "direction-hud", "time-changer", "zoom",
            "lighting", "crosshair", "chunk-borders", "cooldowns", "hitbox", "cps", "combo", "reach-display",
            "server-address", "ping"), SimpleModules.ids().stream()).collect(java.util.stream.Collectors.toUnmodifiableSet());

    static Set<String> implementedModuleIds() {
        var ids = new HashSet<>(LOCAL_HUD_CARDS);
        ids.addAll(DeobfuscatedSettingsCatalog.nativeIds());
        ids.addAll(DeobfuscatedSettingsCatalog.bridgeIds());
        return Set.copyOf(ids);
    }

    private static final Rect MODULE_CATALOG = new Rect(8, HEIGHT - 51, 88, 21);

    private void routeModuleSettings(String id) {
        RenderHudClient.instance().openModuleSettings(id, this);
    }

    public LunarModsScreen(Screen parent, Runnable openHudEditor) {
        this(parent, openHudEditor, id -> { });
    }

    public LunarModsScreen(Screen parent, Runnable openHudEditor, Consumer<String> openModuleSettings) {
        super(Text.literal("Lunar Client"));
        this.parent = parent;
        this.openHudEditor = Objects.requireNonNull(openHudEditor);
        this.openModuleSettings = Objects.requireNonNull(openModuleSettings);
    }

    @Override protected void init() {
        SearchState previousSearch = searchField == null ? SearchState.EMPTY : searchState();
        String previousValue = valueField == null ? "" : valueField.getText();
        int previousCursor = valueField == null ? 0 : valueField.getCursor();
        int previousSelection = valueField == null ? 0 : selectionAnchor(valueField);
        releaseFonts();
        availableGraphics.clear();
        for (Face face : Face.values()) loadFont(face);
        if (!browserPreferencesLoaded) {
            browserPreferencesLoaded = true;
            browserStore = new UiStateStore(FabricLoader.getInstance().getConfigDir().resolve("renderhud-ui.json"));
            try {
                browserPreferences = ModBrowserPreferences.load(browserStore);
                view = browserPreferences.view();
                category = browserPreferences.category();
                cardsScroll = browserPreferences.cardsScroll();
            } catch (IOException failure) {
                LOGGER.warn("Could not load native mod browser preferences", failure);
                notice = "Could not load mod browser preferences.";
            }
        }
        layout = new ModBrowserLayout(width, height, 2.0 / client.getWindow().getScaleFactor(),
                view, text -> textWidth(Face.LABEL, text));
        searchField = new TextFieldWidget(textRenderer, 0, 0, 200, 14, Text.literal("Search"));
        searchField.setMaxLength(128);
        searchField.setChangedListener(value -> {
            query = value;
            if (restoringNavigation) return;
            notice = null; settingsScroll = 0; dragging = null; moduleDragging = null; focusedOption = null;
            if (!settingsOpen) cardsScroll = 0;
            if (settingsOpen) rebuildSettings();
        });
        restoreSearch(previousSearch);
        valueField = new TextFieldWidget(textRenderer, 0, 0, 100, 12, Text.literal("Setting value"));
        NativeModuleSettings.Option editing = moduleOption(editingId);
        valueField.setMaxLength(editing != null && editing.kind() == NativeModuleSettings.Kind.TEXT
                ? (int) editing.max() : 1024);
        valueField.setText(previousValue);
        valueField.setCursor(previousCursor, false);
        valueField.setSelectionStart(previousSelection);
        valueField.setFocused(editingId != null);
        dragging = null;
        moduleDragging = null;
        draggingScrollbar = false;
        draggingCardsScrollbar = false;
        cardsScroll = Math.clamp(cardsScroll, 0, maxCardsScroll());
        rebuildSettings();
    }

    private boolean fpsEnabled() {
        var bridge = PortableModuleRegistry.instance().find("fps");
        return bridge != null ? bridge.enabled() : RenderHudClient.instance().settings().enabled;
    }
    private boolean coordinatesEnabled() { return RenderHudClient.instance().coordinatesEnabled(); }
    private Map<String, Boolean> localHudEnabled() {
        RenderHudClient hud = RenderHudClient.instance();
        Map<String, Boolean> enabled = new HashMap<>(SimpleModules.enabledMap());
        enabled.putAll(Map.ofEntries(
                Map.entry("clock", hud.localHudEnabled(LocalHudModule.CLOCK)),
                Map.entry("memory", hud.localHudEnabled(LocalHudModule.MEMORY)),
                Map.entry("day-counter", hud.localHudEnabled(LocalHudModule.DAY_COUNTER)),
                Map.entry("armor-status", hud.armorEnabled()),
                Map.entry("playtime", hud.localHudEnabled(LocalHudModule.PLAYTIME)),
                Map.entry("f3-display", hud.f3Enabled()),
                Map.entry("direction-hud", hud.directionEnabled()),
                Map.entry("time-changer", hud.timeChangerEnabled()),
                Map.entry("zoom", hud.zoomEnabled()),
                Map.entry("lighting", hud.lightingSettings().enabled),
                Map.entry("crosshair", hud.crosshairSettings().enabled),
                Map.entry("chunk-borders", hud.chunkBordersSettings().enabled),
                Map.entry("cooldowns", hud.cooldownSettings().enabled),
                Map.entry("hitbox", hud.hitboxSettings().enabled),
                Map.entry("cps", hud.localHudEnabled(LocalHudModule.CPS)),
                Map.entry("combo", hud.localHudEnabled(LocalHudModule.COMBO)),
                Map.entry("reach-display", hud.localHudEnabled(LocalHudModule.REACH_DISPLAY)),
                Map.entry("server-address", hud.localHudEnabled(LocalHudModule.SERVER_ADDRESS)),
                Map.entry("ping", hud.localHudEnabled(LocalHudModule.PING))));
        for (var bridge : PortableModuleRegistry.instance().entries()) enabled.put(bridge.id(), bridge.enabled());
        for (var module : DeobfuscatedSettingsCatalog.nativeModules()) enabled.put(module.id(), module.enabled().getAsBoolean());
        return enabled;
    }
    private List<Mod> visibleModules() {
        return sortMods(visibleMods(query, category, fpsEnabled(), true, implementedModuleIds(), localHudEnabled()), browserPreferences);
    }
    private boolean moduleEnabled(String id) {
        var nativeModule = DeobfuscatedSettingsCatalog.nativeModule(id);
        if (nativeModule != null) return nativeModule.enabled().getAsBoolean();
        var bridge = PortableModuleRegistry.instance().find(id);
        if (bridge != null) return bridge.enabled();
        if (id.equals("fps")) return fpsEnabled();
        if (id.equals("coordinates")) return coordinatesEnabled();
        if (id.equals("armor-status")) return RenderHudClient.instance().armorEnabled();
        if (id.equals("f3-display")) return RenderHudClient.instance().f3Enabled();
        if (id.equals("direction-hud")) return RenderHudClient.instance().directionEnabled();
        if (id.equals("time-changer")) return RenderHudClient.instance().timeChangerEnabled();
        if (id.equals("zoom")) return RenderHudClient.instance().zoomEnabled();
        if (id.equals("lighting")) return RenderHudClient.instance().lightingSettings().enabled;
        if (id.equals("crosshair")) return RenderHudClient.instance().crosshairSettings().enabled;
        if (id.equals("chunk-borders")) return RenderHudClient.instance().chunkBordersSettings().enabled;
        if (id.equals("cooldowns")) return RenderHudClient.instance().cooldownSettings().enabled;
        if (id.equals("hitbox")) return RenderHudClient.instance().hitboxSettings().enabled;
        if (SimpleModules.find(id).isPresent()) return SimpleModules.enabled(id);
        LocalHudModule module = LocalHudModule.fromId(id);
        return module != null && RenderHudClient.instance().localHudEnabled(module);
    }
    private boolean modulesVisible() { return !visibleModules().isEmpty(); }

    @Override public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        if (layout == null) return;
        if (client.world == null) PANORAMA.render(context, width, height, 1, delta);
        context.fill(0, 0, width, height, 0x66000000);
        var transform = layout.transform();
        double mx = transform.logicalX(mouseX), my = transform.logicalY(mouseY);
        Hit hit = layout.hitTest(mouseX, mouseY, visibleModules(), cardsScroll);
        context.getMatrices().push();
        try {
            context.getMatrices().translate(transform.x(), transform.y(), 0);
            context.getMatrices().scale((float) transform.scale(), (float) transform.scale(), 1);
            renderShell(context, mx, my);
            if (settingsOpen) renderSettings(context, mx, my);
            else if (modulesVisible()) { renderFilters(context, mx, my); renderCards(context, mx, my); }
            else {
                renderFilters(context, mx, my);
                centered(context, Face.SEARCH, "No installed mods match these filters.", 298.5, 102, 0x99FFFFFF);
                centered(context, Face.SMALL, "Only locally complete modules are shown.", 298.5, 116, 0x80FFFFFF);
            }
            if (notice != null) {
                fill(context, new Rect(CONTENT.x(), 284, CONTENT.width(), 13), 0xD01A1818);
                text(context, Face.SMALL, fitText(Face.SMALL, notice, CONTENT.width() - 12), CONTENT.x() + 6, 286, 0xFFFFAAAA);
            }
        } finally {
            context.getMatrices().pop();
        }
        String tooltip = shellTooltip(hit, mx, my);
        if (tooltip == null) tooltip = settingsOpen ? settingsTooltip(mouseX, mouseY) : switch (hit.target()) {
            case FPS_SETTINGS -> "Open FPS HUD settings";
            case CARD_SETTINGS -> hit.modId().equals("coordinates") ? "Open Coordinates settings" : "Open module settings";
            case PROFILE -> "Local settings — installed local modules";
            case VIEW_MODE -> view == View.CARDS ? "Compact mod view" : "Large mod cards";
            case SORT_MODE -> browserPreferences.sort().label() + " · Left click: next · Right click: previous";
            case FPS_TOGGLE -> fpsEnabled() ? "Disable FPS HUD (saved immediately)" : "Enable FPS HUD (saved immediately)";
            case CARD_TOGGLE -> moduleEnabled(hit.modId()) ? "Disable " + hit.modId() + " (saved immediately)"
                    : "Enable " + hit.modId() + " (saved immediately)";
            case EDIT_HUD -> "Edit FPS HUD position and scale";
            default -> null;
        };
        if (tooltip != null) {
            context.getMatrices().push();
            context.getMatrices().translate(transform.x(), transform.y(), 200);
            context.getMatrices().scale((float) transform.scale(), (float) transform.scale(), 1);
            double tw = textWidth(Face.DESCRIPTION, tooltip);
            double tx = Math.min(mx + 8, (width - transform.x()) / transform.scale() - tw - 12);
            framed(context, new Rect(tx, my + 6, tw + 10, 14), 4, 1076176165, 0x20FFFFFF, 0x90000000);
            text(context, Face.DESCRIPTION, tooltip, tx + 4.5, my + 9, -1);
            context.getMatrices().pop();
        }
    }

    private String shellTooltip(Hit hit, double mx, double my) {
        if (MODULE_CATALOG.contains(mx, my)) return "All module settings";
        return switch (hit.target()) {
            case MODS_TAB -> "Mods";
            case SETTINGS_TAB -> "Lunar Client settings";
            case WAYPOINTS_TAB -> "Waypoints";
            case EDIT_HUD -> "Edit HUD layout";
            default -> null;
        };
    }

    private void renderShell(DrawContext c, double mx, double my) {
        outline(c, new Rect(-1, 0, WIDTH + 2, HEIGHT), 4, WINDOW_OUTLINE);
        outline(c, new Rect(0, 1, WIDTH, HEIGHT - 2), 3.25, WINDOW_INNER_OUTLINE);
        round(c, new Rect(0, 1, WIDTH, HEIGHT - 2), 5, WINDOW_FILL, 15);
        round(c, new Rect(0, 1, WIDTH, 32), 5, HEADER_FILL, 3);
        fill(c, new Rect(0, 32.5, WIDTH, .5), 0x20FFFFFF);
        round(c, new Rect(0, 42, 105, HEIGHT - 70), 8, 0x20000000, 10);
        round(c, new Rect(0, HEIGHT - 52, 105, 24), 8, 0x40000000, 8);
        round(c, new Rect(0, HEIGHT - 20, 105, 19), 7, 0x20000000, 6);
        if (!graphic(c, "logo/logo-branding-light-215x33.png", new Rect(9, 8, 107.5, 16.5), 215, 33, -1))
            text(c, Face.LABEL, "LUNAR CLIENT", 9, 11, -1);
        String[] tabs = {"MODS", "SETTINGS", "WAYPOINTS"};
        for (int i = 0; i < tabs.length; i++) {
            Rect r = layout.headerTabs().get(i);
            framed(c, r, 4, 0, 0x20A2A2A2, i == activeTab.ordinal() || r.contains(mx, my) ? 0x20FFFFFF : 540752699);
            centered(c, Face.LABEL, spaced(tabs[i]), r.x() + r.width() / 2,
                    r.y() + r.height() / 2 - fontHeight(Face.LABEL), r.contains(mx, my) ? 0xFFBEBBBD : 0x96BEBBBD);
        }
        if (!graphic(c, "icons/mainmenu/exit-17x17.png", CLOSE, 17, 17, CLOSE.contains(mx, my) ? -1 : 0xA0FFFFFF))
            centered(c, Face.LABEL, "x", CLOSE.x() + 8, CLOSE.y() + 3, 0xA0FFFFFF);
        round(c, PROFILE, 8, 0x20FFFFFF, 2);
        text(c, Face.SMALL, spaced("LOCAL"), 8, 46.5, 0xAFFFFFFF);
        int installedCount = installedMods(fpsEnabled(), true, implementedModuleIds(), localHudEnabled()).size();
        text(c, Face.SMALL, installedCount + " installed mod" + (installedCount == 1 ? "" : "s"), 8, 70, 0x99FFFFFF);
        text(c, Face.SMALL, "Installed modules", 8, 81, 0x66FFFFFF);
        framed(c, MODULE_CATALOG, 4, 0, 0x40A2A2A2, MODULE_CATALOG.contains(mx, my) ? 0x405788D2 : 0x20000000);
        centered(c, Face.SMALL, "ALL MODULE SETTINGS", 52.5, HEIGHT - 44, 0xC0FFFFFF);
        framed(c, EDIT_HUD, 4, 0, 0x60A2A2A2, EDIT_HUD.contains(mx, my) ? 0xFF4F94FC : -11040558);
        centered(c, Face.SMALL, spaced("EDIT HUD LAYOUT"), EDIT_HUD.x() + EDIT_HUD.width() / 2,
                EDIT_HUD.y() + EDIT_HUD.height() / 2 - fontHeight(Face.SMALL) - 1, -1);
    }

    private void renderFilters(DrawContext c, double mx, double my) {
        for (Category candidate : Category.values()) {
            Rect r = layout.categories().get(candidate);
            boolean active = candidate == category || r.contains(mx, my);
            int color = candidate == Category.NEW ? (active ? 0xFF4F9400 : 0x804F9400)
                    : (active ? 0xFF4F94FC : 0x805788D2);
            framed(c, r, 4, 0, active ? 0x60A2A2A2 : 0x20A2A2A2, color);
            centered(c, Face.LABEL, spaced(candidate.name()), r.x() + r.width() / 2,
                    r.y() + r.height() / 2 - fontHeight(Face.LABEL), active ? -1 : 0xAFFFFFFF);
        }
        Rect v = layout.viewButton(), s = layout.sortButton();
        String icon = view == View.CARDS ? "icons/compact-menu-24x24.png" : "icons/large-menu-24x24.png";
        if (!graphic(c, icon, new Rect(v.x() + 1, v.y() + 1, 12, 12), 24, 24, v.contains(mx, my) ? -1 : 0xA0FFFFFF))
            centered(c, Face.SMALL, view == View.CARDS ? "=" : "+", v.x() + 7, v.y() + 3, 0xA0FFFFFF);
        if (!graphic(c, browserPreferences.sort().iconPath(), new Rect(s.x() + 1, s.y() + 1, 12, 12), 24, 24, s.contains(mx, my) ? -1 : 0xA0FFFFFF))
            centered(c, Face.SMALL, browserPreferences.sort().name().substring(0, 1), s.x() + 7, s.y() + 3, 0xA0FFFFFF);
        renderSearch(c);
    }

    private void renderCards(DrawContext c, double mx, double my) {
        List<Mod> modules = visibleModules();
        enableSettingsScissor(c, layout.cardViewport());
        try {
            c.getMatrices().push();
            c.getMatrices().translate(0, -cardsScroll, 0);
            try {
                for (int index = 0; index < modules.size(); index++) {
                    Mod module = modules.get(index);
                    Rect card = layout.card(index);
                    double cardTop = card.y() - cardsScroll;
                    double cardBottom = card.bottom() - cardsScroll;
                    if (cardBottom <= layout.cardViewport().y()
                            || cardTop >= layout.cardViewport().bottom()) continue;
                    if (module.id().equals("fps")) renderFpsCard(c, mx, my + cardsScroll, index);
                    else renderGenericCard(c, mx, my + cardsScroll, module, index);
                }
            } finally {
                c.getMatrices().pop();
            }
        } finally { disableSettingsScissor(c); }
        if (maxCardsScroll() > 0) {
            Rect track = cardsScrollbar(), thumb = cardsThumb();
            round(c, new Rect(track.x() + 1, track.y(), 2, track.height()), 1, 0x30000000, 15);
            round(c, new Rect(thumb.x() + 1, thumb.y(), 2, thumb.height()), 1, 0xA0FFFFFF, 15);
        }
    }

    private double maxCardsScroll() {
        int count = visibleModules().size();
        return count == 0 ? 0 : Math.max(0, layout.card(count - 1).bottom() - layout.cardViewport().bottom());
    }

    private Rect cardsScrollbar() {
        Rect viewport = layout.cardViewport();
        return new Rect(CONTENT.right() - 5, viewport.y(), 4, viewport.height());
    }

    private Rect cardsThumb() {
        Rect track = cardsScrollbar();
        double max = maxCardsScroll();
        double height = Math.max(18, track.height() * track.height() / (track.height() + max));
        return new Rect(track.x(), track.y() + (max == 0 ? 0 : (track.height() - height) * cardsScroll / max), track.width(), height);
    }

    private void dragCardsScrollbar(double y) {
        Rect track = cardsScrollbar(), thumb = cardsThumb();
        double travel = track.height() - thumb.height();
        cardsScroll = travel <= 0 ? 0 : Math.clamp((y - track.y() - thumb.height() / 2) / travel * maxCardsScroll(), 0, maxCardsScroll());
    }

    private void renderFpsCard(DrawContext c, double mx, double my, int index) {
        Rect card = layout.card(index), options = layout.cardSettings(index), toggle = layout.cardToggle(index);
        boolean enabled = fpsEnabled();
        if (view == View.CARDS) {
            round(c, card, 7, card.contains(mx, my) ? CARD_HOVER : CARD_FILL, 15);
            outline(c, card, 6, CARD_OUTLINE);
            Rect icon = new Rect(card.x() + card.width() / 2 - 13, card.y() + card.height() / 2 - 40, 26, 26);
            if (!graphic(c, "icons/features/fps-52x52.png", icon, 52, 52, 0xD9FFFFFF))
                centered(c, Face.LABEL, "FPS", icon.x() + 13, icon.y() + 8, 0xD9FFFFFF);
            centered(c, Face.TITLE, "FPS", card.x() + card.width() / 2, card.y() + card.height() / 2 - 3, 0xFF7E7D7D);
            fill(c, options, options.contains(mx, my) ? 0x50FFFFFF : 0x20FFFFFF);
            outline(c, options, 0, 0x20FFFFFF);
            fill(c, new Rect(options.right() - 21, options.y() + 1, 1, 18), 0x20FFFFFF);
            centered(c, Face.LABEL, spaced("OPTIONS"), options.x() + (options.width() - 21) / 2, options.y() + 6, -1);
            cog(c, new Rect(options.right() - 15, options.y() + 5.5, 9, 9), -1);
            int color = enabled ? (toggle.contains(mx, my) ? ENABLED_HOVER : ENABLED)
                    : (toggle.contains(mx, my) ? DISABLED_HOVER : DISABLED);
            round(c, toggle, 10, color, 12);
            outline(c, new Rect(toggle.x() + 1, toggle.y() + 1, toggle.width() - 2, toggle.height() - 2), 5, 0x35FFFFFF, 12);
            centered(c, Face.LABEL, spaced(enabled ? "ENABLED" : "DISABLED"), toggle.x() + toggle.width() / 2, toggle.y() + 6, -1);
        } else {
            fill(c, card, card.contains(mx, my) ? CARD_HOVER : CARD_FILL);
            outline(c, card, 3, enabled ? (card.contains(mx, my) ? 0xB029D67A : 0x7029D67A)
                    : (card.contains(mx, my) ? 0xB0DE2152 : 0x70DE2152));
            if (!graphic(c, "icons/features/fps-20x20.png", new Rect(card.x() + 6, card.y() + 6, 10, 10), 20, 20, 0xAFFFFFFF))
                text(c, Face.SMALL, "F", card.x() + 7, card.y() + 7, -1);
            text(c, Face.LABEL, "FPS", card.x() + 20, card.y() + 7, 0xFFB5B5B5);
            fill(c, new Rect(options.x(), options.y() + 6, .5, options.height() - 12), 0x1FFFFFFF);
            cog(c, new Rect(options.x() + 6, options.y() + 6, 9, 9), options.contains(mx, my) ? -1 : 0xA0FFFFFF);
        }
    }

    private void renderGenericCard(DrawContext c, double mx, double my, Mod module, int index) {
        Rect card = layout.card(index), options = layout.cardSettings(index), toggle = layout.cardToggle(index);
        boolean enabled = moduleEnabled(module.id());
        if (view == View.CARDS) {
            round(c, card, 7, card.contains(mx, my) ? CARD_HOVER : CARD_FILL, 15);
            outline(c, card, 6, CARD_OUTLINE);
            Rect icon = new Rect(card.x() + card.width() / 2 - 13, card.y() + card.height() / 2 - 40, 26, 26);
            renderModuleIcon(c, module.id(), icon, 0xD9FFFFFF);
            centered(c, Face.TITLE, fitText(Face.TITLE, module.name(), card.width() - 8), card.x() + card.width() / 2,
                    card.y() + card.height() / 2 - 3, 0xFF7E7D7D);
            fill(c, options, options.contains(mx, my) ? 0x50FFFFFF : 0x20FFFFFF);
            outline(c, options, 0, 0x20FFFFFF);
            fill(c, new Rect(options.right() - 21, options.y() + 1, 1, 18), 0x20FFFFFF);
            centered(c, Face.LABEL, spaced("OPTIONS"), options.x() + (options.width() - 21) / 2,
                    options.y() + 6, -1);
            cog(c, new Rect(options.right() - 15, options.y() + 5.5, 9, 9), -1);
            int color = enabled ? (toggle.contains(mx, my) ? ENABLED_HOVER : ENABLED)
                    : (toggle.contains(mx, my) ? DISABLED_HOVER : DISABLED);
            round(c, toggle, 10, color, 12);
            outline(c, new Rect(toggle.x() + 1, toggle.y() + 1, toggle.width() - 2, toggle.height() - 2), 5, 0x35FFFFFF, 12);
            centered(c, Face.LABEL, spaced(enabled ? "ENABLED" : "DISABLED"), toggle.x() + toggle.width() / 2,
                    toggle.y() + 6, -1);
        } else {
            fill(c, card, card.contains(mx, my) ? CARD_HOVER : CARD_FILL);
            outline(c, card, 3, enabled ? (card.contains(mx, my) ? 0xB029D67A : 0x7029D67A)
                    : (card.contains(mx, my) ? 0xB0DE2152 : 0x70DE2152));
            renderModuleIcon(c, module.id(), new Rect(card.x() + 6, card.y() + 6, 10, 10), 0xAFFFFFFF);
            text(c, Face.LABEL, fitText(Face.LABEL, module.name(), options.x() - card.x() - 24), card.x() + 20, card.y() + 7, 0xFFB5B5B5);
            fill(c, new Rect(options.x(), options.y() + 6, .5, options.height() - 12), 0x1FFFFFFF);
            cog(c, new Rect(options.x() + 6, options.y() + 6, 9, 9), options.contains(mx, my) ? -1 : 0xA0FFFFFF);
        }
    }

    private void cog(DrawContext c, Rect r, int color) {
        if (!graphic(c, "icons/mainmenu/cog-20x20.png", r, 20, 20, color))
            centered(c, Face.LABEL, "*", r.x() + r.width() / 2, r.y(), color);
    }

    private void renderModuleIcon(DrawContext c, String id, Rect bounds, int color) {
        ModBrowserMetadata.icon(id, view).ifPresent(icon -> graphic(c, icon.path(), bounds, icon.sourceWidth(), icon.sourceHeight(), color));
    }

    private boolean saveBrowserPreferences(ModBrowserPreferences.State next) {
        if (next.equals(browserPreferences)) return true;
        try {
            ModBrowserPreferences.save(browserStore, next);
            browserPreferences = next;
            view = next.view();
            category = next.category();
            cardsScroll = next.cardsScroll();
            notice = null;
            return true;
        } catch (IOException failure) {
            LOGGER.warn("Could not save native mod browser preferences", failure);
            notice = "Could not save mod browser preferences. Previous preferences retained.";
            return false;
        }
    }

    private void saveBrowserScroll() {
        if (browserStore != null) saveBrowserPreferences(browserPreferences.withView(view).withCategory(category).withScroll(cardsScroll));
    }

    private void touchModule(String id) {
        if (id != null && id.matches("[a-z0-9]+(?:-[a-z0-9]+)*"))
            saveBrowserPreferences(browserPreferences.withView(view).withCategory(category).withScroll(cardsScroll).touched(id, System.currentTimeMillis()));
    }

    private String activeModuleId() {
        if (activeTab != Tab.MODS) return null;
        NativeModuleSettings.Page root = settingsAncestors.isEmpty() ? moduleSettingsPage : settingsAncestors.peekLast().page();
        return root == null ? "fps" : root.id();
    }

    private Rect activeSettingsSearch() {
        return moduleSettingsPage == null ? settingsLayout.search() : moduleSettingsLayout.search();
    }

    private void renderSearch(DrawContext c) {
        Rect r = settingsOpen ? activeSettingsSearch() : layout.search();
        framed(c, r, 5, 0, 0x20FFFFFF, searchField.isFocused() ? 0x35FFFFFF : 0x20FFFFFF);
        if (!graphic(c, "icons/assets/magnifying-glass-12x12.png", new Rect(r.x() + 7, r.y() + 4.5, 5.5, 5.5), 12, 12, 0x33FFFFFF))
            text(c, Face.SMALL, "?", r.x() + 7, r.y() + 4.5, 0x33FFFFFF);
        int cursor = Math.clamp(searchField.getCursor(), 0, query.length());
        searchStart = Math.clamp(searchStart, 0, cursor);
        double space = Math.max(1, r.width() - 20);
        while (searchStart < cursor && textWidth(Face.SEARCH, query.substring(searchStart, cursor)) > space) searchStart++;
        while (searchStart > 0 && textWidth(Face.SEARCH, query.substring(searchStart - 1, cursor)) <= space) searchStart--;
        String shown = query.substring(searchStart);
        while (!shown.isEmpty() && textWidth(Face.SEARCH, shown) > space) shown = shown.substring(0, shown.length() - 1);
        String selected = searchField.getSelectedText();
        if (!selected.isEmpty()) {
            int start = query.startsWith(selected, cursor) ? cursor : cursor - selected.length();
            int end = Math.min(start + selected.length(), searchStart + shown.length());
            start = Math.max(start, searchStart);
            if (end > start) fill(c, new Rect(r.x() + 16 + textWidth(Face.SEARCH, query.substring(searchStart, start)),
                    r.y() + 2, textWidth(Face.SEARCH, query.substring(start, end)), 10), 0x805788D2);
        }
        text(c, Face.SEARCH, query.isEmpty() ? "search..." : shown, r.x() + 16, r.y() + 3,
                query.isEmpty() ? 0x30FFFFFF : 0x90FFFFFF);
        if (searchField.isFocused() && System.currentTimeMillis() / 500 % 2 == 0)
            fill(c, new Rect(r.x() + 16 + textWidth(Face.SEARCH, query.substring(searchStart, cursor)), r.y() + 2, .5, 10), -1);
    }

    boolean fpsSettingsOpen() { return settingsOpen; }
    void openFpsSettings() {
        if (PortableModuleRegistry.instance().find("fps") != null) routeModuleSettings("fps");
        else openLocalFpsSettings();
    }
    void openLocalFpsSettings() { openRootSettings(null); }

    void showModuleCatalog() {
        if (!commitValue()) return;
        selectTab(Tab.MODS);
        if (settingsOpen) showBrowser();
        category = Category.ALL;
        query = "";
        searchField.setText("");
        browserSearch = SearchState.EMPTY;
        cardsScroll = 0;
        notice = null;
        saveBrowserScroll();
    }
    double cardsScroll() { return cardsScroll; }
    NativeFpsSettingsLayout fpsSettingsLayout() { return settingsLayout; }
    NativeModuleSettingsLayout moduleSettingsLayout() { return moduleSettingsLayout; }

    private void rebuildSettings() {
        if (layout == null) return;
        if (moduleSettingsPage == null) {
            settingsLayout = new NativeFpsSettingsLayout(layout.transform(), settingsOpen ? query : "",
                    expandedColor, settingsScroll, RenderHudClient.instance().settings(), expandedGroups,
                    value -> textWidth(Face.OPTION, value));
            settingsScroll = settingsLayout.scroll();
            moduleSettingsLayout = null;
        } else {
            moduleSettingsLayout = new NativeModuleSettingsLayout(layout.transform(), moduleSettingsPage,
                    query, expandedColor, settingsScroll,
                    moduleExpandedGroups, value -> textWidth(Face.OPTION, value));
            settingsScroll = moduleSettingsLayout.scroll();
            settingsLayout = null;
        }
    }

    private static int selectionAnchor(TextFieldWidget field) {
        int cursor = field.getCursor();
        String selected = field.getSelectedText();
        return field.getText().startsWith(selected, cursor) ? cursor + selected.length() : cursor - selected.length();
    }

    private SearchState searchState() {
        return new SearchState(query, searchField.getCursor(), selectionAnchor(searchField), searchStart, searchField.isFocused());
    }

    private void restoreSearch(SearchState state) {
        restoringNavigation = true;
        try {
            query = state.query();
            searchField.setText(query);
            searchField.setCursor(Math.clamp(state.cursor(), 0, query.length()), false);
            searchField.setSelectionStart(Math.clamp(state.selection(), 0, query.length()));
            searchField.setFocused(state.focused());
            searchStart = Math.clamp(state.start(), 0, query.length());
        } finally { restoringNavigation = false; }
    }

    private void clearInteraction() {
        editingId = null;
        if (valueField != null) valueField.setFocused(false);
        valueStart = 0;
        dragging = null;
        moduleDragging = null;
        draggingScrollbar = false;
        draggingCardsScrollbar = false;
        focusedOption = null;
        suppressCapturedCharacter = false;
    }

    private void rememberTab() {
        tabStates.put(activeTab, new TabState(settingsOpen, settingsState(), List.copyOf(settingsAncestors), notice, awaitingEditor));
    }

    private void selectTab(Tab tab) {
        if (!commitValue()) return;
        if (tab == Tab.WAYPOINTS) {
            LunarWaypointScreenOpener.open(this, LunarWaypointPages.catalog());
            return;
        }
        if (tab == activeTab) {
            if (tab == Tab.MODS && settingsOpen) showBrowser();
            return;
        }
        rememberTab();
        activeTab = tab;
        clearInteraction();
        settingsAncestors.clear();
        awaitingEditor = false;
        notice = null;
        TabState saved = tabStates.get(tab);
        if (saved != null) {
            settingsAncestors.addAll(saved.ancestors());
            restoreSettingsState(saved.current());
            settingsOpen = saved.settingsOpen();
            awaitingEditor = saved.awaitingEditor();
            notice = saved.notice();
            rebuildSettings();
        } else if (tab == Tab.MODS) {
            settingsOpen = false;
            moduleSettingsPage = null;
            restoreSearch(browserSearch);
            rebuildSettings();
        } else {
            beginSettings(tab == Tab.SETTINGS ? LunarGlobalSettingsPage.create() : LunarWaypointPages.catalog());
        }
    }

    private void showBrowser() {
        if (!commitValue()) return;
        settingsOpen = false;
        moduleSettingsPage = null;
        settingsAncestors.clear();
        awaitingEditor = false;
        clearInteraction();
        restoreSearch(browserSearch);
        notice = null;
        rebuildSettings();
    }

    void openModuleSettings(NativeModuleSettings.Page page) {
        openRootSettings(Objects.requireNonNull(page, "page"));
    }

    private void openRootSettings(NativeModuleSettings.Page page) {
        if (!commitValue()) return;
        if (activeTab != Tab.MODS) selectTab(Tab.MODS);
        if (!settingsOpen) browserSearch = searchState();
        beginSettings(page);
    }

    private void beginSettings(NativeModuleSettings.Page page) {
        moduleSettingsPage = page;
        settingsAncestors.clear();
        awaitingEditor = false;
        settingsOpen = true;
        clearInteraction();
        restoreSearch(SearchState.EMPTY);
        settingsScroll = 0;
        expandedColor = null;
        expandedGroups.clear();
        moduleExpandedGroups.clear();
        notice = null;
        rebuildSettings();
    }

    private SettingsState settingsState() {
        return new SettingsState(moduleSettingsPage, searchState(), settingsScroll, expandedColor,
                Set.copyOf(moduleExpandedGroups), Set.copyOf(expandedGroups), focusedOption);
    }

    private void restoreSettingsState(SettingsState state) {
        moduleSettingsPage = state.page();
        settingsOpen = true;
        clearInteraction();
        restoreSearch(state.search());
        settingsScroll = state.scroll();
        expandedColor = state.expandedColor();
        moduleExpandedGroups.clear();
        moduleExpandedGroups.addAll(state.expandedGroups());
        expandedGroups.clear();
        expandedGroups.addAll(state.fpsExpandedGroups());
        focusedOption = state.focusedOption();
        rebuildSettings();
    }

    private void openChildSettings(NativeModuleSettings.Page page) {
        SettingsState before = settingsState();
        List<SettingsState> ancestors = List.copyOf(settingsAncestors);
        beginSettings(Objects.requireNonNull(page, "child page"));
        settingsAncestors.addAll(ancestors);
        settingsAncestors.push(before);
    }

    private void backSettings() {
        if (!commitValue()) return;
        if (moduleSettingsPage instanceof LunarWidgetSettingsPage widgetPage) {
            try { invokePageInteraction(widgetPage::closeEditor); }
            catch (RuntimeException failure) { settingFailure("Could not close editor", failure); }
        } else if (!settingsAncestors.isEmpty()) restoreSettingsState(settingsAncestors.pop());
        else if (activeTab == Tab.MODS) showBrowser();
        else selectTab(Tab.MODS);
    }

    /** Run recovered callbacks with their original screen as parent, then fold navigation into Lunar. */
    private void invokePageInteraction(Runnable action) {
        NativeModuleSettings.Page sourcePage = moduleSettingsPage;
        SettingsState before = settingsState();
        Screen source = sourcePage instanceof LunarWidgetSettingsPage widgetPage ? widgetPage.screen() : this;
        // No lifecycle change is needed for a callback. setScreen inside that callback still initializes its destination.
        client.currentScreen = source;
        try { action.run(); }
        finally {
            Screen next = client.currentScreen;
            if (next == source) {
                client.currentScreen = this;
                if (sourcePage instanceof LunarWidgetSettingsPage widgetPage) widgetPage.refresh();
                rebuildSettings();
            } else captureEditor(next, sourcePage, before);
        }
    }

    private void captureEditor(Screen next, NativeModuleSettings.Page sourcePage, SettingsState before) {
        if (next == this) {
            if (sourcePage instanceof LunarWidgetSettingsPage && !settingsAncestors.isEmpty())
                restoreSettingsState(settingsAncestors.pop());
            return;
        }
        LunarWidgetSettingsPage existing = editorPages.get(next);
        boolean recovered = isTechnicalEditor(next);
        if (existing != null || recovered || next instanceof ConfirmScreen) {
            SettingsState destination = existing != null && existing == sourcePage ? before : null;
            if (existing != null && existing != sourcePage
                    && settingsAncestors.stream().anyMatch(ancestor -> ancestor.page() == existing)) {
                while (!settingsAncestors.isEmpty()) {
                    SettingsState ancestor = settingsAncestors.pop();
                    if (ancestor.page() == existing) { destination = ancestor; break; }
                }
            }
            if (destination == null) {
                settingsAncestors.push(before);
                LunarWidgetSettingsPage page = existing == null ? new LunarWidgetSettingsPage(next) : existing;
                editorPages.put(next, page);
                destination = new SettingsState(page, SearchState.EMPTY, 0, null, Set.of(), Set.of(), null);
            }
            if (destination.page() instanceof LunarWidgetSettingsPage widgetPage) widgetPage.refresh();
            nestedOwner = new WeakReference<>(this);
            // The captured screen remains alive: removed() may cancel a confirmation or release editor state.
            client.currentScreen = this;
            init(client, width, height);
            restoreSettingsState(destination);
        } else if (next != null) {
            // Vanilla resource-pack and other game UIs keep their native presentation and can return to a stored editor.
            awaitingEditor = false;
            nestedOwner = new WeakReference<>(this);
        } else awaitingEditor = false;
    }

    private static boolean isTechnicalEditor(Screen screen) {
        return screen != null && screen.getClass().getName().startsWith("dev.renderhud.")
                && !(screen instanceof LunarModsScreen) && !(screen instanceof HudEditorScreen)
                && !Set.of("NavigationMapScreen", "InventorySearchScreen", "FabricPackOrganizerScreen", "NativeInventorySettingsScreen")
                .contains(screen.getClass().getSimpleName());
    }

    static void resumeNestedSettings(MinecraftClient client) {
        LunarModsScreen owner = nestedOwner.get();
        if (owner != null && client.currentScreen != owner && (owner.editorPages.containsKey(client.currentScreen)
                || owner.awaitingEditor && (isTechnicalEditor(client.currentScreen) || client.currentScreen instanceof ConfirmScreen)))
            owner.captureEditor(client.currentScreen, owner.moduleSettingsPage, owner.settingsState());
    }

    @Override public void tick() {
        suppressCapturedCharacter = false;
        if (settingsOpen && moduleSettingsPage != null) {
            try { invokePageInteraction(moduleSettingsPage::tick); }
            catch (RuntimeException failure) { settingFailure("Could not update editor", failure); }
        }
    }

    private void settingFailure(String message, RuntimeException failure) {
        LOGGER.warn(message, failure);
        String detail = failure.getMessage();
        notice = message + (detail == null || detail.isBlank() ? "." : ": " + detail.replace('\n', ' '));
    }

    private void renderSettings(DrawContext c, double mx, double my) {
        if (moduleSettingsPage != null) {
            renderModuleSettings(c, mx, my);
            return;
        }
        Rect p = settingsLayout.panel();
        round(c, new Rect(p.x(), p.y(), p.width(), 25), 8, 0x35000000, 3);
        round(c, new Rect(p.x(), p.y() + 25, p.width(), p.height() - 25), 12, 0x20000000, 12);
        fill(c, new Rect(p.x(), p.y() + 24, p.width(), 1), 0x20FFFFFF);
        text(c, Face.HEADING, spaced("FPS"), p.x() + 30, p.y() + 7, -1);
        graphic(c, "icons/settings/arrow-left-32x32.png", new Rect(p.x() + 7, p.y() + 4, 16, 16), 32, 32,
                settingsLayout.back().contains(mx, my) ? -1 : 0xC0FFFFFF);
        fill(c, new Rect(p.x(), p.y() + 25, p.width(), 16), 0x15000000);
        text(c, Face.DESCRIPTION, "Display your FPS on the HUD.", p.x() + 6, p.y() + 28.5, -1);
        fill(c, new Rect(p.x(), p.y() + 41, p.width(), 1), 0x20FFFFFF);
        Rect position = settingsLayout.resetPosition(), reset = settingsLayout.resetAll();
        graphic(c, "icons/reset-position-24x24.png", new Rect(position.x() + 1, position.y() + 1, 12, 12), 24, 24,
                position.contains(mx, my) ? 0xE5FFFFFF : 0xA5FFFFFF);
        graphic(c, "icons/reset-settings-24x24.png", new Rect(reset.x() + 1, reset.y() + 1, 12, 12), 24, 24,
                reset.contains(mx, my) ? 0xE5FFFFFF : 0xA5FFFFFF);
        renderSearch(c);
        enableSettingsScissor(c, settingsLayout.viewport());
        try {
            HudSettings settings = RenderHudClient.instance().settings();
            for (var group : settingsLayout.groups()) if (group.expanded())
                round(c, group.body(), 6, 0x20B0B0B0, 15);
            for (var section : settingsLayout.sections())
                text(c, Face.SWITCH, section.label(), section.bounds().x() + 8, section.bounds().y() + 3, 1356059603);
            for (Row row : settingsLayout.rows()) renderSetting(c, row, settings, mx, my);
            if (settingsLayout.rows().isEmpty())
                centered(c, Face.DESCRIPTION, "No matching FPS settings.", p.x() + p.width() / 2, p.y() + 58, 0x99FFFFFF);
            if (settingsLayout.maxScroll() > 0) {
                round(c, settingsLayout.scrollbar(), 2, 0x20000000, 15);
                round(c, settingsLayout.thumb(), 2, 0x60FFFFFF, 15);
            }
        } finally { disableSettingsScissor(c); }
    }

    private void renderModuleSettings(DrawContext c, double mx, double my) {
        Rect p = moduleSettingsLayout.panel();
        round(c, new Rect(p.x(), p.y(), p.width(), 25), 8, 0x35000000, 3);
        round(c, new Rect(p.x(), p.y() + 25, p.width(), p.height() - 25), 12, 0x20000000, 12);
        fill(c, new Rect(p.x(), p.y() + 24, p.width(), 1), 0x20FFFFFF);
        text(c, Face.HEADING, fitText(Face.HEADING, spaced(moduleSettingsPage.title()),
                moduleSettingsLayout.search().x() - p.x() - 38), p.x() + 30, p.y() + 7, -1);
        graphic(c, "icons/settings/arrow-left-32x32.png", new Rect(p.x() + 7, p.y() + 4, 16, 16), 32, 32,
                moduleSettingsLayout.back().contains(mx, my) ? -1 : 0xC0FFFFFF);
        fill(c, new Rect(p.x(), p.y() + 25, p.width(), 16), 0x15000000);
        text(c, Face.DESCRIPTION, fitText(Face.DESCRIPTION, moduleSettingsPage.description(), p.width() - 12),
                p.x() + 6, p.y() + 28.5, -1);
        fill(c, new Rect(p.x(), p.y() + 41, p.width(), 1), 0x20FFFFFF);
        Rect reset = moduleSettingsLayout.resetAll();
        graphic(c, "icons/reset-settings-24x24.png", new Rect(reset.x() + 1, reset.y() + 1, 12, 12), 24, 24,
                canResetModule() ? reset.contains(mx, my) ? 0xE5FFFFFF : 0xA5FFFFFF : 0x35FFFFFF);
        renderSearch(c);
        enableSettingsScissor(c, moduleSettingsLayout.viewport());
        try {
            for (var group : moduleSettingsLayout.groups()) {
                if (group.expanded() && group.body() != null) round(c, group.body(), 6, 0x20B0B0B0, 15);
                text(c, Face.OPTION, fitText(Face.OPTION, group.label(), group.header().width() - 20),
                        group.header().x(), group.header().y() + 1.5, -4079426);
                c.getMatrices().push();
                c.getMatrices().translate(group.header().right() - 11, group.header().y() + 7, 0);
                c.getMatrices().multiply(RotationAxis.POSITIVE_Z.rotationDegrees(group.expanded() ? 90 : 0));
                graphic(c, "icons/settings/arrow-right-18x18.png", new Rect(-4, -4, 8, 8), 18, 18, 0x99FFFFFF);
                c.getMatrices().pop();
            }
            for (var section : moduleSettingsLayout.sections())
                text(c, Face.SWITCH, section.label(), section.bounds().x() + 8, section.bounds().y() + 3, 1356059603);
            for (var row : moduleSettingsLayout.rows()) renderModuleSetting(c, row, mx, my);
            if (moduleSettingsLayout.rows().isEmpty())
                centered(c, Face.DESCRIPTION, "No matching settings.", p.x() + p.width() / 2, p.y() + 58, 0x99FFFFFF);
            if (moduleSettingsLayout.maxScroll() > 0) {
                round(c, moduleSettingsLayout.scrollbar(), 2, 0x20000000, 15);
                round(c, moduleSettingsLayout.thumb(), 2, 0x60FFFFFF, 15);
            }
        } finally { disableSettingsScissor(c); }
    }

    /**
     * Convert the recovered logical viewport to the framebuffer scissor space. DrawContext batches its
     * geometry, so it is flushed on both sides of the raw scissor change.
     */
    private void enableSettingsScissor(DrawContext c, Rect logicalViewport) {
        c.draw();
        Rect screen = layout.transform().toViewport(logicalViewport);
        double framebufferScale = client.getWindow().getScaleFactor();
        int framebufferWidth = client.getWindow().getFramebufferWidth();
        int framebufferHeight = client.getWindow().getFramebufferHeight();
        int left = clampFramebuffer((int) Math.floor(screen.x() * framebufferScale), framebufferWidth);
        int right = clampFramebuffer((int) Math.ceil(screen.right() * framebufferScale), framebufferWidth);
        int top = clampFramebuffer((int) Math.floor(framebufferHeight - screen.bottom() * framebufferScale), framebufferHeight);
        int bottom = clampFramebuffer((int) Math.ceil(framebufferHeight - screen.y() * framebufferScale), framebufferHeight);
        RenderSystem.enableScissor(left, top, Math.max(0, right - left), Math.max(0, bottom - top));
    }

    private static int clampFramebuffer(int value, int size) {
        return Math.max(0, Math.min(Math.max(0, size), value));
    }

    private static void disableSettingsScissor(DrawContext c) {
        c.draw();
        RenderSystem.disableScissor();
    }

    private void renderModuleSetting(DrawContext c, NativeModuleSettingsLayout.Row row, double mx, double my) {
        Rect b = row.bounds();
        if (b.y() > moduleSettingsLayout.viewport().bottom()
                || (row.expanded() == null ? b.bottom() : row.expanded().bottom()) < moduleSettingsLayout.viewport().y()) return;
        NativeModuleSettings.Option option = row.option();
        boolean enabled = moduleSettingsPage.enabled(option.id());
        boolean hover = enabled && moduleSettingsLayout.viewport().contains(mx, my) && b.contains(mx, my);
        if (enabled && option.id().equals(focusedOption) && editingId == null)
            outline(c, b, 2, 0x35FFFFFF);
        if (option.kind() == NativeModuleSettings.Kind.ACTION) {
            framed(c, b, 3, 0, option.id().equals(focusedOption) ? 0x60FFFFFF : 0x25FFFFFF, hover ? 0x45FFFFFF : 0x18000000);
            text(c, Face.OPTION, fitText(Face.OPTION, option.label(), b.width() - 16), b.x() + 8, b.y() + 1.5, -1);
            if (!enabled) fill(c, b, 0x88000000);
            return;
        }
        if (option.kind() == NativeModuleSettings.Kind.KEYBIND) {
            Rect field = row.control();
            text(c, Face.OPTION, fitText(Face.OPTION, option.label(), field.x() - b.x() - 5), b.x(), b.y() + 1.5, -4079426);
            framed(c, field, 3, 0, 0x25FFFFFF, hover ? 0x35FFFFFF : 0x18000000);
            centered(c, Face.VALUE, fitText(Face.VALUE, prettyValue(moduleSettingsPage.value(option.id())), field.width() - 8),
                    field.x() + field.width() / 2, field.y() + (field.height() - fontHeight(Face.VALUE)) / 2 - 2, 0xB0FFFFFF);
            if (moduleSettingsLayout.resettable(option.id())) {
                Rect reset = row.reset();
                graphic(c, "icons/settings/reset-16x16.png", reset, 16, 16, reset.contains(mx, my) ? 0xE5FFFFFF : 0xA5FFFFFF);
            }
            if (!enabled) fill(c, b, 0x88000000);
            return;
        }
        if (option.kind() == NativeModuleSettings.Kind.TOGGLE) {
            boolean on = Boolean.TRUE.equals(moduleSettingsPage.value(option.id()));
            round(c, new Rect(b.x(), b.y() + 2, 30, 10), 5, hover ? 0x40E2E2E2 : 0x20E2E2E2, 15);
            outline(c, new Rect(b.x() + 1, b.y() + 3, 28, 8), 2.5, 0x35FFFFFF);
            String toggleId = "module:" + moduleSettingsPage.id() + ":" + option.id();
            Boolean previous = lastToggle.put(toggleId, on);
            if (previous != null && previous != on) toggleStarted.put(toggleId, System.nanoTime());
            double progress = Math.clamp((System.nanoTime() - toggleStarted.getOrDefault(toggleId, 0L)) / 100_000_000.0, 0, 1);
            double start = b.x() + 10 * (on ? progress * progress : 1 - progress * progress);
            round(c, new Rect(start, b.y() + 2, 20, 10), 5, on ? ENABLED : DISABLED, 15);
            outline(c, new Rect(start + 1, b.y() + 3, 18, 8), 2.5, 0x35FFFFFF);
            centered(c, Face.SWITCH, on ? "ON" : "OFF", start + 10, b.y() + 3, -1);
            text(c, Face.OPTION, fitText(Face.OPTION, option.label(), b.width() - 40), b.x() + 36, b.y() + 1.5, -4079426);
            if (!enabled) fill(c, b, 0x88000000);
            return;
        }
        Face labelFace = option.kind() == NativeModuleSettings.Kind.COLOR ? Face.COLOR : Face.OPTION;
        double labelSpace = option.kind() == NativeModuleSettings.Kind.CHOICE ? row.choicePrevious().x() - b.x() - 5
                : option.kind() == NativeModuleSettings.Kind.TEXT || option.kind() == NativeModuleSettings.Kind.NUMBER
                ? row.value().x() - b.x() - 5 : b.width() / 3 - 10;
        text(c, labelFace, fitText(labelFace, option.label(), labelSpace), b.x(), b.y() + 1.5, -4079426);
        if (option.kind() == NativeModuleSettings.Kind.TEXT || option.kind() == NativeModuleSettings.Kind.NUMBER) {
            Rect field = row.value();
            boolean editing = option.id().equals(editingId);
            framed(c, field, 3, 0, 0x25FFFFFF, editing ? 0x35FFFFFF : hover ? 0x30FFFFFF : 0x18000000);
            if (editing) renderEditableValue(c, Face.VALUE, field);
            else text(c, Face.VALUE, fitText(Face.VALUE, String.valueOf(moduleSettingsPage.value(option.id())), field.width() - 8),
                    field.x() + 4, field.y() + 6 - fontHeight(Face.VALUE) / 2 - 2, 0xB0FFFFFF);
        } else if (option.kind() == NativeModuleSettings.Kind.SLIDER) {
            double value = ((Number) moduleSettingsPage.value(option.id())).doubleValue();
            renderModuleValue(c, row, formatNativeValue(value));
            Rect track = row.control();
            fill(c, new Rect(track.x(), track.y() + 5.25, track.width(), 3.5), -15066341);
            double fraction = option.max() == option.min() ? 0 : Math.clamp((value - option.min()) / (option.max() - option.min()), 0, 1);
            double x = track.x() + fraction * track.width();
            circle(c, x, track.y() + 7, 14.0 / 3, -11561732);
            outline(c, new Rect(x - 14.0 / 3 + 1, track.y() + 7 - 14.0 / 3 + 1,
                    28.0 / 3 - 2, 28.0 / 3 - 2), 14.0 / 3, 0x24FFFFFF);
        } else if (option.kind() == NativeModuleSettings.Kind.CHOICE) {
            renderChoice(c, row, mx, my, enabled);
        } else if (option.kind() == NativeModuleSettings.Kind.COLOR) {
            int color = ((Number) moduleSettingsPage.value(option.id())).intValue();
            renderModuleValue(c, row, "#" + String.format(java.util.Locale.ROOT, "%08x", color));
            round(c, row.control(), 8, color, 15);
            outline(c, new Rect(row.control().x() + 1, row.control().y() + 1, 8, 8), 3, 0xAFFFFFFF);
            if (row.expanded() != null) renderModuleColor(c, row, color);
        }
        if (enabled && moduleSettingsPage.canReset(option.id()) && row.reset() != null
                && !sameValue(moduleSettingsPage.value(option.id()), moduleSettingsPage.defaultValue(option.id()))) {
            Rect reset = row.reset();
            graphic(c, "icons/settings/reset-16x16.png", option.kind() == NativeModuleSettings.Kind.COLOR
                            ? new Rect(reset.x() + 2, reset.y() + 4, 6, 6) : reset, 16, 16,
                    reset.contains(mx, my) ? 0xE5FFFFFF : 0xA5FFFFFF);
        }
        if (!enabled) fill(c, new Rect(b.x(), b.y(), b.width(), b.height() + (row.expanded() == null ? 0 : row.expanded().height())), 0x88000000);
    }

    private void renderChoice(DrawContext c, NativeModuleSettingsLayout.Row row, double mx, double my, boolean enabled) {
        Rect previous = row.choicePrevious(), next = row.choiceNext();
        renderChoiceArrow(c, previous, false, enabled && previous.contains(mx, my));
        renderChoiceArrow(c, next, true, enabled && next.contains(mx, my));
        String value = fitText(Face.COLOR, prettyValue(moduleSettingsPage.value(row.option().id())), next.x() - previous.right() - 6);
        centered(c, Face.COLOR, value, (previous.right() + next.x()) / 2, row.bounds().y() + 2.5, 0xAFC1C0BE);
    }

    private void renderChoiceArrow(DrawContext c, Rect bounds, boolean next, boolean hovered) {
        fill(c, bounds, 100876083);
        Rect icon = new Rect(bounds.x() + 2.25, bounds.y() + 2.25, 9, 9);
        String path = "icons/settings/arrow-" + (next ? "right" : "left") + "-18x18.png";
        int color = hovered ? -1 : 0x80FFFFFF;
        if (!graphic(c, path, icon, 18, 18, color)) {
            c.getMatrices().push();
            try {
                c.getMatrices().translate(icon.x() + 4.5, icon.y() + 4.5, 0);
                if (next) c.getMatrices().multiply(RotationAxis.POSITIVE_Z.rotationDegrees(180));
                arrow(c, 0, -2.25, 4.5, color);
            } finally { c.getMatrices().pop(); }
        }
    }

    private void renderModuleValue(DrawContext c, NativeModuleSettingsLayout.Row row, String shown) {
        Rect r = row.value();
        if (r == null) return;
        Face face = row.option().kind() == NativeModuleSettings.Kind.COLOR ? Face.COLOR : Face.VALUE;
        if (row.option().id().equals(editingId)) {
            framed(c, r, 2, 0, 0x60FFFFFF, 0x60000000);
            renderEditableValue(c, face, r);
        } else text(c, face, fitText(face, shown, r.width() - 8), r.x() + 4,
                r.y() + (r.height() - fontHeight(face)) / 2 - 2, 0xB0FFFFFF);
    }

    private boolean canResetModule() {
        return moduleSettingsPage.options().stream().filter(option -> option.kind() != NativeModuleSettings.Kind.ACTION)
                .anyMatch(option -> moduleSettingsPage.canReset(option.id()));
    }

    /** Keep the cursor and selection visible even when a setting contains a long string. */
    private void renderEditableValue(DrawContext c, Face face, Rect field) {
        String value = valueField.getText();
        int cursor = Math.min(valueField.getCursor(), value.length());
        valueStart = Math.min(valueStart, cursor);
        double space = Math.max(1, field.width() - 8);
        while (valueStart < cursor && textWidth(face, value.substring(valueStart, cursor)) > space) valueStart++;
        while (valueStart > 0 && textWidth(face, value.substring(valueStart - 1, cursor)) <= space) valueStart--;
        int end = valueStart;
        while (end < value.length() && textWidth(face, value.substring(valueStart, end + 1)) <= space) end++;
        String selected = valueField.getSelectedText();
        if (!selected.isEmpty()) {
            int selectionStart = value.startsWith(selected, cursor) ? cursor : cursor - selected.length();
            int selectionEnd = Math.min(end, selectionStart + selected.length());
            selectionStart = Math.max(valueStart, selectionStart);
            if (selectionEnd > selectionStart) fill(c, new Rect(field.x() + 4 + textWidth(face, value.substring(valueStart, selectionStart)),
                    field.y() + 1, textWidth(face, value.substring(selectionStart, selectionEnd)), field.height() - 2), 0x805788D2);
        }
        text(c, face, value.substring(valueStart, end), field.x() + 4, field.y() + (field.height() - fontHeight(face)) / 2 - 2, -1);
        if (System.currentTimeMillis() / 500 % 2 == 0)
            fill(c, new Rect(field.x() + 4 + textWidth(face, value.substring(valueStart, cursor)), field.y() + 2, .5,
                    Math.max(1, field.height() - 4)), -1);
    }

    private void renderModuleColor(DrawContext c, NativeModuleSettingsLayout.Row row, int argb) {
        float[] hsv = Color.RGBtoHSB(argb >> 16 & 255, argb >> 8 & 255, argb & 255, null);
        Rect sv = NativeModuleSettingsLayout.saturation(row), hue = NativeModuleSettingsLayout.hue(row), alpha = NativeModuleSettingsLayout.alpha(row);
        Rect b = row.bounds();
        double pickerScale = Math.min(1, row.expanded().width() / 289.5);
        round(c, new Rect(b.x(), b.y() + 14, 112 * pickerScale, 60), 4, 0x20000000, 15);
        text(c, Face.COLOR, fitText(Face.COLOR, "Static", 98 * pickerScale), b.x() + 7 * pickerScale, b.y() + 31, 0x70C1C0BE);
        round(c, new Rect(sv.x() - 1, sv.y() - 1, sv.width() + 2, sv.height() + 2), 4, -1, 15);
        updateColorPlane(hsv[0]);
        c.getMatrices().push();
        c.getMatrices().translate(sv.x(), sv.y(), 0);
        c.getMatrices().scale((float) (sv.width() / 112), (float) (sv.height() / 58), 1);
        c.drawTexture(RenderLayer::getGuiTextured, COLOR_PLANE, 0, 0, 0, 0, 112, 58, 114, 60);
        c.getMatrices().pop();
        circle(c, sv.x() + hsv[1] * sv.width(), sv.y() + (1 - hsv[2]) * sv.height(), 2, 0xFF000000);
        circle(c, sv.x() + hsv[1] * sv.width(), sv.y() + (1 - hsv[2]) * sv.height(), 1, -1);
        round(c, new Rect(hue.x() - 1, hue.y() - 1, hue.width() + 2, hue.height() + 2), 4, -1, 15);
        round(c, new Rect(alpha.x() - 1, alpha.y() - 1, alpha.width() + 2, alpha.height() + 2), 4, -1, 15);
        graphicNatural(c, "ui/components/hue_selector.png", hue, -1);
        graphicNatural(c, "ui/components/alpha_selector.png", alpha, -1);
        arrow(c, hue.x() + hue.width() / 2, hue.y() - 1.75 + hue.height() * hsv[0], 3.5 * pickerScale, -1);
        arrow(c, alpha.x() + alpha.width() / 2, alpha.y() - 1.75 + alpha.height() * (1 - (argb >>> 24) / 255.0), 3.5 * pickerScale, -52429);
        List<Rect> presets = NativeModuleSettingsLayout.presets(row);
        for (int i = 0; i < presets.size(); i++) {
            round(c, presets.get(i), 4, PRESETS[i], 15);
            Rect preset = presets.get(i);
            outline(c, new Rect(preset.x() + pickerScale, preset.y() + 1, Math.max(0, preset.width() - 2 * pickerScale), preset.height() - 2), 2, 0x60FFFFFF);
        }
    }

    private static boolean sameValue(Object a, Object b) {
        if (a instanceof Number left && b instanceof Number right) {
            try { return new java.math.BigDecimal(left.toString()).compareTo(new java.math.BigDecimal(right.toString())) == 0; }
            catch (NumberFormatException ignored) { return Objects.equals(a, b); }
        }
        return Objects.equals(a, b);
    }

    private static String formatNativeValue(double value) {
        return java.math.BigDecimal.valueOf(value).stripTrailingZeros().toPlainString();
    }

    private static String encodedNumber(Number number) {
        return number instanceof java.math.BigDecimal decimal ? decimal.stripTrailingZeros().toPlainString() : number.toString();
    }

    private static String prettyValue(Object value) {
        if (value instanceof Enum<?> enumValue) return enumValue.name().replace('_', ' ');
        return String.valueOf(value);
    }

    private void renderSetting(DrawContext c, Row row, HudSettings settings, double mx, double my) {
        Rect b = row.bounds();
        if (b.y() > settingsLayout.viewport().bottom() || (row.expanded() == null ? b.bottom() : row.expanded().bottom()) < settingsLayout.viewport().y()) return;
        var option = row.option();
        boolean hover = settingsLayout.viewport().contains(mx, my) && b.contains(mx, my);
        if (option.kind() == NativeFpsSettings.Kind.TOGGLE) {
            boolean on = NativeFpsSettings.toggleValue(settings, option.id());
            round(c, new Rect(b.x(), b.y() + 2, 30, 10), 5, hover ? 0x40E2E2E2 : 0x20E2E2E2, 15);
            outline(c, new Rect(b.x() + 1, b.y() + 3, 28, 8), 2.5, 0x35FFFFFF);
            Boolean previous = lastToggle.put(option.id(), on);
            if (previous != null && previous != on) toggleStarted.put(option.id(), System.nanoTime());
            double progress = Math.clamp((System.nanoTime() - toggleStarted.getOrDefault(option.id(), 0L)) / 100_000_000.0, 0, 1);
            double start = b.x() + 10 * (on ? progress * progress : 1 - progress * progress);
            round(c, new Rect(start, b.y() + 2, 20, 10), 5, on ? ENABLED : DISABLED, 15);
            outline(c, new Rect(start + 1, b.y() + 3, 18, 8), 2.5, 0x35FFFFFF);
            centered(c, Face.SWITCH, on ? "ON" : "OFF", start + 10, b.y() + 3, -1);
            text(c, Face.OPTION, option.label(), b.x() + 36, b.y() + 1.5, -4079426);
            var group = settingsLayout.groups().stream().filter(g -> g.id().equals(option.id())).findFirst();
            if (group.isPresent()) {
                Rect header = group.get().header();
                c.getMatrices().push();
                c.getMatrices().translate(header.right() - 11, header.y() + 7, 0);
                c.getMatrices().multiply(RotationAxis.POSITIVE_Z.rotationDegrees(group.get().expanded() ? 90 : 0));
                graphic(c, "icons/settings/arrow-right-18x18.png", new Rect(-4, -4, 8, 8), 18, 18, hover ? -1 : 0x99FFFFFF);
                c.getMatrices().pop();
            }
        } else {
            text(c, option.kind() == NativeFpsSettings.Kind.COLOR ? Face.COLOR : Face.OPTION,
                    option.label(), b.x(), b.y() + 1.5, -4079426);
            if (option.kind() == NativeFpsSettings.Kind.SLIDER) {
                double value = NativeFpsSettings.numberValue(settings, option.id());
                String shown = java.math.BigDecimal.valueOf(value).stripTrailingZeros().toPlainString();
                renderValue(c, row, shown);
                Rect track = row.control();
                fill(c, new Rect(track.x(), track.y() + 5.25, track.width(), 3.5), -15066341);
                double fraction = Math.clamp((value - option.min()) / (option.max() - option.min()), 0, 1);
                double x = track.x() + fraction * track.width();
                circle(c, x, track.y() + 7, 14.0 / 3, -11561732);
                outline(c, new Rect(x - 14.0 / 3 + 1, track.y() + 7 - 14.0 / 3 + 1,
                        28.0 / 3 - 2, 28.0 / 3 - 2), 14.0 / 3, 0x24FFFFFF);
            } else {
                int color = NativeFpsSettings.colorValue(settings, option.id());
                renderValue(c, row, String.format(java.util.Locale.ROOT, "%08X", color));
                round(c, row.control(), 8, color, 15);
                outline(c, new Rect(row.control().x() + 1, row.control().y() + 1, 8, 8), 3, 0xAFFFFFFF);
                if (row.expanded() != null) renderColor(c, row, color);
            }
        }
        if (row.reset() != null && !defaultValue(settings, option.id())) {
            Rect reset = row.reset();
            graphic(c, "icons/settings/reset-16x16.png", option.kind() == NativeFpsSettings.Kind.COLOR
                            ? new Rect(reset.x() + 2, reset.y() + 4, 6, 6) : reset, 16, 16,
                    reset.contains(mx, my) ? 0xE5FFFFFF : 0xA5FFFFFF);
        }
    }

    private void renderValue(DrawContext c, Row row, String shown) {
        Rect r = row.value();
        boolean editing = row.option().id().equals(editingId);
        Face face = row.option().kind() == NativeFpsSettings.Kind.COLOR ? Face.COLOR : Face.VALUE;
        if (editing) {
            fill(c, r, 0x60000000); outline(c, r, 1, 0x60FFFFFF);
            renderEditableValue(c, face, r);
            return;
        }
        if (row.option().kind() == NativeFpsSettings.Kind.COLOR && !editing) shown = "#" + shown.toLowerCase(java.util.Locale.ROOT);
        text(c, face, shown, row.option().kind() == NativeFpsSettings.Kind.COLOR ? r.x()
                        : row.bounds().x() + row.bounds().width() / 3 - 8 - textWidth(face, shown),
                row.bounds().y() + (row.option().kind() == NativeFpsSettings.Kind.COLOR ? 2.5 : 7 - fontHeight(face) / 2 - 2),
                editing ? -1 : row.option().kind() == NativeFpsSettings.Kind.COLOR ? -2134785858 : 0x90FFFFFF);
    }

    private static boolean defaultValue(HudSettings settings, String id) {
        var option = NativeFpsSettings.option(id);
        var defaults = new HudSettings();
        return switch (option.kind()) {
            case TOGGLE -> NativeFpsSettings.toggleValue(settings, id) == NativeFpsSettings.toggleValue(defaults, id);
            case SLIDER -> NativeFpsSettings.numberValue(settings, id) == NativeFpsSettings.numberValue(defaults, id);
            case COLOR -> NativeFpsSettings.colorValue(settings, id) == NativeFpsSettings.colorValue(defaults, id);
        };
    }

    private void renderColor(DrawContext c, Row row, int argb) {
        float[] hsv = Color.RGBtoHSB(argb >> 16 & 255, argb >> 8 & 255, argb & 255, null);
        Rect sv = NativeFpsSettingsLayout.saturation(row), hue = NativeFpsSettingsLayout.hue(row), alpha = NativeFpsSettingsLayout.alpha(row);
        Rect b = row.bounds();
        // Original left chroma block. This port supports static colors only: disabled, never fake animation.
        round(c, new Rect(b.x(), b.y() + 14, 112, 60), 4, 0x20000000, 15);
        round(c, new Rect(b.x() + 7, b.y() + 19, 30, 10), 5, 0x20E2E2E2, 15);
        round(c, new Rect(b.x() + 7, b.y() + 19, 20, 10), 5, 0x70DE2152, 15);
        centered(c, Face.SWITCH, "OFF", b.x() + 17, b.y() + 20, 0x80FFFFFF);
        text(c, Face.COLOR, "Chroma", b.x() + 43, b.y() + 18.5, 0x70C1C0BE);
        text(c, Face.COLOR, "Speed", b.x() + 7, b.y() + 31, 0x70C1C0BE);
        text(c, Face.COLOR, "40", b.x() + 45, b.y() + 31, 0x70C1C0BE);
        fill(c, new Rect(b.x() + 65, b.y() + 36, 38, 3), 0xFF1A1A1B);
        circle(c, b.x() + 80, b.y() + 37, 3, 0x705788D2);
        text(c, Face.COLOR, "Static", b.x() + 7, b.y() + 49, 0x70C1C0BE);
        round(c, new Rect(sv.x() - 1, sv.y() - 1, sv.width() + 2, sv.height() + 2), 4, -1, 15);
        updateColorPlane(hsv[0]);
        c.getMatrices().push();
        c.getMatrices().translate(sv.x(), sv.y(), 0);
        c.getMatrices().scale((float) (sv.width() / 112), (float) (sv.height() / 58), 1);
        c.drawTexture(RenderLayer::getGuiTextured, COLOR_PLANE, 0, 0, 0, 0, 112, 58, 114, 60);
        c.getMatrices().pop();
        circle(c, sv.x() + hsv[1] * sv.width(), sv.y() + (1 - hsv[2]) * sv.height(), 2, 0xFF000000);
        circle(c, sv.x() + hsv[1] * sv.width(), sv.y() + (1 - hsv[2]) * sv.height(), 1, -1);
        round(c, new Rect(hue.x() - 1, hue.y() - 1, hue.width() + 2, hue.height() + 2), 4, -1, 15);
        round(c, new Rect(alpha.x() - 1, alpha.y() - 1, alpha.width() + 2, alpha.height() + 2), 4, -1, 15);
        graphicNatural(c, "ui/components/hue_selector.png", hue, -1);
        graphicNatural(c, "ui/components/alpha_selector.png", alpha, -1);
        arrow(c, hue.x() + hue.width() / 2, hue.y() - 1.75 + hue.height() * hsv[0], 3.5 * hue.width() / 7, -1);
        arrow(c, alpha.x() + alpha.width() / 2, alpha.y() - 1.75 + alpha.height() * (1 - (argb >>> 24) / 255.0), 3.5 * alpha.width() / 7, -52429);
        for (double x : new double[]{266, 295, 314}) fill(c, new Rect(b.x() + x, b.y() + 14, .5, 60), 0x20A2A2A2);
        List<Rect> presets = NativeFpsSettingsLayout.presets(row);
        for (int i = 0; i < presets.size(); i++) {
            round(c, presets.get(i), 4, PRESETS[i], 15);
            Rect preset = presets.get(i);
            double scale = preset.width() / 8;
            outline(c, new Rect(preset.x() + scale, preset.y() + 1,
                    Math.max(0, preset.width() - 2 * scale), Math.max(0, preset.height() - 2)), 2, 0x60FFFFFF);
        }
        for (int i = 0; i < 6; i++) {
            round(c, new Rect(b.x() + 301, b.y() + 15 + 10 * i, 8, 8), 4, 0x35000000, 15);
            for (int j = 0; j < 2; j++) round(c, new Rect(b.x() + 318.5 + j * 10, b.y() + 15 + 10 * i, 8, 8), 4, 0x35000000, 15);
        }
    }

    private void updateColorPlane(float hue) {
        if (colorPlane == null) {
            colorPlane = new NativeImageBackedTexture(new NativeImage(114, 60, true));
            colorPlane.setFilter(true, false); colorPlane.setClamp(true);
            client.getTextureManager().registerTexture(COLOR_PLANE, colorPlane);
        }
        if (Float.compare(planeHue, hue) == 0) return;
        NativeImage image = colorPlane.getImage();
        for (int x = 0; x < 114; x++) for (int y = 0; y < 60; y++)
            image.setColorArgb(x, y, Color.HSBtoRGB(hue, x / 114f, 1 - y / 60f));
        colorPlane.upload(); planeHue = hue;
    }

    private static void arrow(DrawContext c, double x, double y, double size, int color) {
        mesh(c, List.of(new LunarShapeGeometry.Quad(new LunarShapeGeometry.Vertex(x + size / 2, y + size),
                new LunarShapeGeometry.Vertex(x + size / 2, y), new LunarShapeGeometry.Vertex(x - size / 2, y + size / 2),
                new LunarShapeGeometry.Vertex(x - size / 2, y + size / 2))), color);
    }

    private String settingsTooltip(double x, double y) {
        if (moduleSettingsPage != null) return moduleSettingsTooltip(x, y);
        double mx = layout.transform().logicalX(x), my = layout.transform().logicalY(y);
        for (Row row : settingsLayout.rows()) if (row.expanded() != null && settingsLayout.viewport().contains(mx, my)
                && new Rect(row.bounds().x(), row.bounds().y() + 14, 112, 60).contains(mx, my))
            return "Animated chroma is unavailable in this local FPS port";
        var hit = fpsSettingsHitTest(x, y);
        return switch (hit.target()) {
            case BACK -> "Back to mods";
            case RESET_ALL -> "Reset FPS settings to defaults";
            case RESET_POSITION -> "Reset HUD position";
            case RESET_OPTION -> "Reset this setting";
            case EXPAND_GROUP -> expandedGroups.contains(hit.id()) ? "Collapse settings" : "Expand settings";
            case COLOR_PRESET -> "Apply color preset";
            case VALUE -> NativeFpsSettings.option(hit.id()).kind() == NativeFpsSettings.Kind.COLOR
                    ? "Edit AARRGGBB hex; Enter to save, Esc to cancel" : "Type a number; Enter to save, Esc to cancel";
            default -> null;
        };
    }

    private String moduleSettingsTooltip(double x, double y) {
        var hit = moduleSettingsHitTest(x, y);
        var option = moduleOption(hit.id());
        if (option != null && !moduleSettingsPage.enabled(option.id()))
            return option.id().startsWith("context:") ? option.label() : option.label() + " is unavailable";
        return switch (hit.target()) {
            case BACK -> settingsAncestors.isEmpty() ? "Back to mods" : "Back to previous settings";
            case RESET_ALL -> canResetModule() ? "Reset " + moduleSettingsPage.title() + " settings to defaults" : "This editor uses its own save controls";
            case RESET_OPTION -> moduleSettingsPage.canReset(hit.id()) ? "Reset this setting" : null;
            case EXPAND_GROUP -> moduleSettingsLayout.groups().stream().anyMatch(group -> group.id().equals(hit.id()) && group.expanded())
                    ? "Collapse settings" : "Expand settings";
            case CHOICE_PREVIOUS -> "Previous " + (option == null ? "value" : option.label());
            case CHOICE_NEXT -> "Next " + (option == null ? "value" : option.label());
            case ACTION -> option == null ? "Run action" : option.kind() == NativeModuleSettings.Kind.KEYBIND ? "Click, then press a key" : option.label();
            case OPTION -> option != null && option.kind() == NativeModuleSettings.Kind.CHOICE
                    ? "Select with the left and right arrows" : option == null ? null : option.label();
            case VALUE -> option == null ? null : option.kind() == NativeModuleSettings.Kind.COLOR
                    ? "Edit AARRGGBB hex; Enter to save, Esc to cancel" : option.label() + "; Enter to apply, Esc to cancel";
            case COLOR_PRESET -> "Apply color preset";
            default -> null;
        };
    }

    private NativeModuleSettings.Option moduleOption(String id) {
        if (id == null || moduleSettingsPage == null) return null;
        return moduleSettingsPage.options().stream().filter(option -> option.id().equals(id)).findFirst()
                .orElseGet(() -> moduleSettingsLayout == null ? null : moduleSettingsLayout.row(id)
                        .map(NativeModuleSettingsLayout.Row::option).orElse(null));
    }

    private boolean settingsClicked(double x, double y) {
        if (moduleSettingsPage != null) return moduleSettingsClicked(x, y);
        var hit = fpsSettingsHitTest(x, y);
        if (hit.target() == NativeFpsSettingsLayout.Target.VALUE && hit.id().equals(editingId)) return true;
        if (!commitValue()) return true;
        searchField.setFocused(hit.target() == NativeFpsSettingsLayout.Target.SEARCH);
        focusedOption = hit.id();
        double mx = layout.transform().logicalX(x), my = layout.transform().logicalY(y);
        switch (hit.target()) {
            case BACK -> backSettings();
            case SEARCH -> {
                int cursor = searchStart;
                double local = mx - settingsLayout.search().x() - 16;
                while (cursor < query.length() && textWidth(Face.SEARCH, query.substring(searchStart, cursor + 1)) < local) cursor++;
                searchField.setCursor(cursor, hasShiftDown());
            }
            case RESET_ALL -> {
                if (saveSettings(new HudSettings())) { expandedGroups.clear(); expandedColor = null; settingsScroll = 0; rebuildSettings(); }
            }
            case RESET_POSITION -> {
                HudSettings copy = NativeFpsSettings.copy(RenderHudClient.instance().settings());
                copy.x = new HudSettings().x; copy.y = new HudSettings().y; saveSettings(copy);
            }
            case RESET_OPTION -> { if (!defaultValue(RenderHudClient.instance().settings(), hit.id())) changeSetting(hit.id(), "null", true); }
            case EXPAND_GROUP -> {
                if (!expandedGroups.remove(hit.id())) expandedGroups.add(hit.id());
                rebuildSettings();
            }
            case COLOR_PRESET -> changeSetting(hit.id(), NativeFpsSettings.colorPatch(String.format(java.util.Locale.ROOT, "%08X", PRESETS[hit.index()])), false);
            case VALUE -> {
                editingId = hit.id();
                var settings = RenderHudClient.instance().settings();
                valueField.setMaxLength(128);
                valueField.setText(NativeFpsSettings.option(editingId).kind() == NativeFpsSettings.Kind.COLOR
                        ? String.format(java.util.Locale.ROOT, "%08X", NativeFpsSettings.colorValue(settings, editingId))
                        : java.math.BigDecimal.valueOf(NativeFpsSettings.numberValue(settings, editingId)).stripTrailingZeros().toPlainString());
                valueStart = 0;
                valueField.setFocused(true); valueField.setCursorToEnd(false); valueField.setSelectionStart(0);
            }
            case OPTION -> {
                if (NativeFpsSettings.option(hit.id()).kind() == NativeFpsSettings.Kind.TOGGLE) {
                    boolean on = !NativeFpsSettings.toggleValue(RenderHudClient.instance().settings(), hit.id());
                    boolean group = settingsLayout.groups().stream().anyMatch(g -> g.id().equals(hit.id()));
                    if (changeSetting(hit.id(), Boolean.toString(on), false) && group) {
                        if (on) expandedGroups.add(hit.id()); else expandedGroups.remove(hit.id());
                        rebuildSettings();
                    }
                } else {
                    expandedColor = hit.id().equals(expandedColor) ? null : hit.id(); rebuildSettings();
                }
            }
            case SLIDER, COLOR_SV, COLOR_HUE, COLOR_ALPHA -> { dragging = hit; dragSetting(mx, my); }
            case NONE -> {
                if (settingsLayout.maxScroll() > 0 && settingsLayout.scrollbar().contains(mx, my)) {
                    draggingScrollbar = true; dragScrollbar(my); return true;
                }
                Hit shell = layout.hitTest(x, y, "", category, fpsEnabled(), true,
                        implementedModuleIds(), localHudEnabled());
                if (!shellClicked(shell, mx, my)) return WINDOW.contains(mx, my);
            }
        }
        return true;
    }

    private boolean moduleSettingsClicked(double x, double y) {
        var hit = moduleSettingsHitTest(x, y);
        var option = moduleOption(hit.id());
        if (option != null && !moduleSettingsPage.enabled(option.id())) return true;
        if (hit.target() == NativeModuleSettingsLayout.Target.RESET_OPTION && !moduleSettingsPage.canReset(hit.id())) return true;
        if (hit.target() == NativeModuleSettingsLayout.Target.VALUE && hit.id().equals(editingId)) {
            var row = moduleSettingsLayout.row(hit.id()).orElse(null);
            if (row != null) positionValueCursor(row.value(), layout.transform().logicalX(x),
                    option.kind() == NativeModuleSettings.Kind.COLOR ? Face.COLOR : Face.VALUE);
            return true;
        }
        if (!commitValue()) return true;
        searchField.setFocused(hit.target() == NativeModuleSettingsLayout.Target.SEARCH);
        focusedOption = hit.id();
        double mx = layout.transform().logicalX(x), my = layout.transform().logicalY(y);
        switch (hit.target()) {
            case BACK -> backSettings();
            case SEARCH -> {
                int cursor = searchStart;
                double local = mx - moduleSettingsLayout.search().x() - 16;
                while (cursor < query.length() && textWidth(Face.SEARCH, query.substring(searchStart, cursor + 1)) < local) cursor++;
                searchField.setCursor(cursor, hasShiftDown());
            }
            case RESET_ALL -> {
                if (canResetModule()) {
                    try { invokePageInteraction(moduleSettingsPage::resetAll); notice = null; }
                    catch (RuntimeException failure) { settingFailure("Could not reset settings", failure); }
                }
            }
            case RESET_OPTION -> {
                try { invokePageInteraction(() -> moduleSettingsPage.reset(hit.id())); notice = null; }
                catch (RuntimeException failure) { settingFailure("Could not reset setting", failure); }
            }
            case EXPAND_GROUP -> {
                boolean expanded = moduleSettingsLayout.groups().stream().anyMatch(group -> group.id().equals(hit.id()) && group.expanded());
                moduleExpandedGroups.remove(hit.id());
                moduleExpandedGroups.remove("!" + hit.id());
                moduleExpandedGroups.add(expanded ? "!" + hit.id() : hit.id());
                rebuildSettings();
            }
            case ACTION -> performModuleAction(hit.id());
            case VALUE -> {
                if (option == null) return true;
                editingId = hit.id();
                Object value = moduleSettingsPage.value(editingId);
                valueField.setMaxLength(option.kind() == NativeModuleSettings.Kind.TEXT ? (int) option.max() : 1024);
                valueField.setText(value instanceof Number number ? encodedNumber(number)
                        : value instanceof String raw ? raw : prettyValue(value));
                if (value instanceof Number number && option.kind() == NativeModuleSettings.Kind.COLOR)
                    valueField.setText(String.format(Locale.ROOT, "%08X", number.intValue()));
                valueStart = 0;
                valueField.setFocused(true); valueField.setCursorToEnd(false); valueField.setSelectionStart(0);
            }
            case OPTION -> {
                if (option == null) return true;
                if (option.kind() == NativeModuleSettings.Kind.TOGGLE) {
                    boolean next = !Boolean.TRUE.equals(moduleSettingsPage.value(hit.id()));
                    changeModuleSetting(hit.id(), Boolean.toString(next));
                } else if (option.kind() == NativeModuleSettings.Kind.COLOR) {
                    expandedColor = hit.id().equals(expandedColor) ? null : hit.id(); rebuildSettings();
                }
            }
            case CHOICE_PREVIOUS -> changeChoice(option, -1);
            case CHOICE_NEXT -> changeChoice(option, 1);
            case SLIDER, COLOR_SV, COLOR_HUE, COLOR_ALPHA -> { dragging = null; moduleDragging = hit; moduleDragSetting(mx, my); }
            case COLOR_PRESET -> {
                changeModuleSetting(hit.id(), String.format(Locale.ROOT, "%08X", PRESETS[hit.index()]));
            }
            case NONE -> {
                if (moduleSettingsLayout.maxScroll() > 0 && moduleSettingsLayout.scrollbar().contains(mx, my)) {
                    draggingScrollbar = true; dragScrollbar(my); return true;
                }
                Hit shell = layout.hitTest(x, y, "", category, fpsEnabled(), true,
                        implementedModuleIds(), localHudEnabled());
                if (!shellClicked(shell, mx, my)) return WINDOW.contains(mx, my);
            }
            default -> { }
        }
        return true;
    }

    private void changeChoice(NativeModuleSettings.Option option, int direction) {
        if (option == null || option.kind() != NativeModuleSettings.Kind.CHOICE) return;
        List<String> choices = option.choices();
        Object value = moduleSettingsPage.value(option.id());
        String current = value instanceof Enum<?> enumValue ? enumValue.name() : String.valueOf(value);
        int index = choices.indexOf(current);
        if (index < 0) for (int i = 0; i < choices.size(); i++) {
            if (choices.get(i).equalsIgnoreCase(current)) { index = i; break; }
        }
        changeModuleSetting(option.id(), choices.get(Math.floorMod(Math.max(0, index) + direction, choices.size())));
    }

    private void performModuleAction(String id) {
        try {
            NativeModuleSettings.Page child = moduleSettingsPage.childPage(id);
            if (child != null) openChildSettings(child);
            else {
                awaitingEditor = true;
                nestedOwner = new WeakReference<>(this);
                invokePageInteraction(() -> moduleSettingsPage.performAction(id));
            }
            notice = null;
        } catch (RuntimeException failure) { settingFailure("Could not run action", failure); }
    }

    private void positionValueCursor(Rect field, double x, Face face) {
        String value = valueField.getText();
        int cursor = Math.min(valueStart, value.length());
        while (cursor < value.length() && textWidth(face, value.substring(valueStart, cursor + 1)) < x - field.x() - 4) cursor++;
        valueField.setCursor(cursor, hasShiftDown());
    }

    private boolean changeModuleSetting(String id, String encoded) {
        try {
            String module = activeModuleId();
            invokePageInteraction(() -> moduleSettingsPage.update(id, encoded));
            notice = null;
            touchModule(module);
            return true;
        }
        catch (RuntimeException failure) { settingFailure("Invalid value or setting could not be saved", failure); return false; }
    }

    private void focusSearch(boolean selectAll) {
        focusedOption = null;
        searchField.setFocused(true);
        if (selectAll) {
            searchField.setCursorToEnd(false);
            searchField.setSelectionStart(0);
        }
    }

    private void focusNextSetting(boolean backwards) {
        if (!settingsOpen) { focusSearch(false); return; }
        List<String> ids = moduleSettingsPage == null
                ? settingsLayout.rows().stream().map(row -> row.option().id()).toList()
                : moduleSettingsLayout.rows().stream().map(row -> row.option().id()).filter(moduleSettingsPage::enabled).toList();
        if (ids.isEmpty()) { focusSearch(false); return; }
        int current = focusedOption == null ? -1 : ids.indexOf(focusedOption);
        int next = current < 0 ? backwards ? ids.size() - 1 : 0 : current + (backwards ? -1 : 1);
        if (next < 0 || next >= ids.size()) { focusSearch(false); return; }
        focusedOption = ids.get(next);
        searchField.setFocused(false);
        Rect bounds = moduleSettingsPage == null ? settingsLayout.row(focusedOption).orElseThrow().bounds()
                : moduleSettingsLayout.row(focusedOption).orElseThrow().bounds();
        Rect viewport = moduleSettingsPage == null ? settingsLayout.viewport() : moduleSettingsLayout.viewport();
        if (bounds.y() < viewport.y()) settingsScroll += bounds.y() - viewport.y();
        else if (bounds.bottom() > viewport.bottom()) settingsScroll += bounds.bottom() - viewport.bottom();
        rebuildSettings();
        NativeModuleSettings.Option option = moduleOption(focusedOption);
        if (option != null && (option.kind() == NativeModuleSettings.Kind.TEXT || option.kind() == NativeModuleSettings.Kind.NUMBER))
            activateFocusedSetting();
    }

    private void activateFocusedSetting() {
        Rect control;
        if (moduleSettingsPage == null) {
            Row row = settingsLayout.row(focusedOption).orElse(null);
            if (row == null) return;
            control = row.option().kind() == NativeFpsSettings.Kind.SLIDER ? row.value() : row.control();
        } else {
            var row = moduleSettingsLayout.row(focusedOption).orElse(null);
            if (row == null || !moduleSettingsPage.enabled(focusedOption)) return;
            if (row.option().kind() == NativeModuleSettings.Kind.CHOICE) { changeChoice(row.option(), 1); return; }
            control = switch (row.option().kind()) {
                case TEXT, NUMBER, SLIDER -> row.value();
                default -> row.control();
            };
        }
        if (control == null) return;
        Rect screen = layout.transform().toViewport(control);
        settingsClicked(screen.x() + screen.width() / 2, screen.y() + screen.height() / 2);
    }

    private boolean adjustFocusedSetting(int key) {
        boolean decrease = key == GLFW.GLFW_KEY_LEFT || key == GLFW.GLFW_KEY_DOWN;
        boolean increase = key == GLFW.GLFW_KEY_RIGHT || key == GLFW.GLFW_KEY_UP;
        boolean first = key == GLFW.GLFW_KEY_HOME, last = key == GLFW.GLFW_KEY_END;
        if (!decrease && !increase && !first && !last) return false;
        if (moduleSettingsPage != null) {
            var option = moduleOption(focusedOption);
            if (option == null || !moduleSettingsPage.enabled(option.id())) return false;
            if (option.kind() == NativeModuleSettings.Kind.CHOICE) {
                if (first || last) changeModuleSetting(option.id(), first ? option.choices().getFirst() : option.choices().getLast());
                else changeChoice(option, decrease ? -1 : 1);
                return true;
            }
            if (option.kind() != NativeModuleSettings.Kind.SLIDER) return false;
            double value = ((Number) moduleSettingsPage.value(option.id())).doubleValue();
            value = first ? option.min() : last ? option.max() : value + option.step() * (decrease ? -1 : 1);
            changeModuleSetting(option.id(), formatNativeValue(Math.clamp(value, option.min(), option.max())));
            return true;
        }
        var option = NativeFpsSettings.option(focusedOption);
        if (option.kind() != NativeFpsSettings.Kind.SLIDER) return false;
        double value = NativeFpsSettings.numberValue(RenderHudClient.instance().settings(), focusedOption);
        value = first ? option.min() : last ? option.max() : value + option.step() * (decrease ? -1 : 1);
        changeSetting(focusedOption, formatNativeValue(Math.clamp(value, option.min(), option.max())), false);
        return true;
    }

    /** Input and drawing share the same viewport transform and clipping boundaries. */
    private NativeFpsSettingsLayout.Hit fpsSettingsHitTest(double x, double y) {
        return settingsLayout.hitTest(x, y);
    }

    private NativeModuleSettingsLayout.Hit moduleSettingsHitTest(double x, double y) {
        return moduleSettingsLayout.hitTest(x, y);
    }

    private boolean saveSettings(HudSettings copy) {
        try {
            var hud = RenderHudClient.instance();
            boolean changed = !GSON.toJsonTree(copy).equals(GSON.toJsonTree(hud.settings()));
            if (changed) hud.applyAndSave(copy);
            rebuildSettings();
            notice = null;
            if (changed) touchModule("fps");
            return true;
        } catch (UncheckedIOException failure) {
            LOGGER.error("Cannot save FPS HUD settings", failure);
            notice = "Could not save FPS settings. Previous state retained."; return false;
        }
    }

    private boolean changeSetting(String id, String encoded, boolean reset) {
        try { return saveSettings(NativeFpsSettings.update(RenderHudClient.instance().settings(), id, encoded, reset)); }
        catch (IllegalArgumentException failure) { notice = "Invalid value. Enter a number or an AARRGGBB color."; return false; }
    }

    private boolean commitValue() {
        if (editingId == null) return true;
        String encoded = valueField.getText().trim();
        try {
            if (moduleSettingsPage != null) {
                String id = editingId;
                var option = moduleOption(id);
                if (option == null || !moduleSettingsPage.enabled(id)) { editingId = null; valueField.setFocused(false); return true; }
                if (!changeModuleSetting(id, option.kind() == NativeModuleSettings.Kind.TEXT ? valueField.getText() : encoded)) return false;
                valueField.setMaxLength(32);
                editingId = null; valueField.setFocused(false); notice = null; rebuildSettings(); return true;
            }
            if (NativeFpsSettings.option(editingId).kind() == NativeFpsSettings.Kind.COLOR) encoded = NativeFpsSettings.colorPatch(encoded);
            if (!changeSetting(editingId, encoded, false)) return false;
        } catch (RuntimeException failure) { settingFailure("Invalid value or setting could not be saved", failure); return false; }
        editingId = null; valueField.setFocused(false); return true;
    }

    private void dragSetting(double mx, double my) {
        if (dragging == null) return;
        Row row = settingsLayout.row(dragging.id()).orElse(null);
        if (row == null) { dragging = null; return; }
        if (dragging.target() == NativeFpsSettingsLayout.Target.SLIDER) {
            changeSetting(row.option().id(), NativeFpsSettings.sliderValue(row.option(), (mx - row.control().x()) / row.control().width()), false);
        } else {
            Rect r = switch (dragging.target()) {
                case COLOR_SV -> NativeFpsSettingsLayout.saturation(row);
                case COLOR_HUE -> NativeFpsSettingsLayout.hue(row);
                default -> NativeFpsSettingsLayout.alpha(row);
            };
            if (r == null) { dragging = null; return; }
            var patch = new com.google.gson.JsonObject();
            double fraction = Math.clamp((my - r.y()) / r.height(), 0, 1);
            if (dragging.target() == NativeFpsSettingsLayout.Target.COLOR_SV) {
                patch.addProperty("saturation", Math.clamp((mx - r.x()) / r.width(), 0, 1));
                patch.addProperty("brightness", 1 - fraction);
            } else patch.addProperty(dragging.target() == NativeFpsSettingsLayout.Target.COLOR_HUE ? "hue" : "opacity",
                    dragging.target() == NativeFpsSettingsLayout.Target.COLOR_HUE ? Math.min(fraction, .999999) : 1 - fraction);
            changeSetting(row.option().id(), patch.toString(), false);
        }
    }

    private void dragScrollbar(double y) {
        Rect scrollbar = moduleSettingsPage == null ? settingsLayout.scrollbar() : moduleSettingsLayout.scrollbar();
        Rect thumb = moduleSettingsPage == null ? settingsLayout.thumb() : moduleSettingsLayout.thumb();
        double max = moduleSettingsPage == null ? settingsLayout.maxScroll() : moduleSettingsLayout.maxScroll();
        double travel = scrollbar.height() - thumb.height();
        settingsScroll = travel <= 0 ? 0 : (y - scrollbar.y() - thumb.height() / 2) / travel * max;
        rebuildSettings();
    }

    private void moduleDragSetting(double mx, double my) {
        if (moduleDragging == null) return;
        var row = moduleSettingsLayout.row(moduleDragging.id()).orElse(null);
        if (row == null) { moduleDragging = null; return; }
        if (!moduleSettingsPage.enabled(row.option().id())) { moduleDragging = null; return; }
        try {
            if (moduleDragging.target() == NativeModuleSettingsLayout.Target.SLIDER) {
                var option = row.option();
                double fraction = Math.clamp((mx - row.control().x()) / row.control().width(), 0, 1);
                var min = java.math.BigDecimal.valueOf(option.min());
                var max = java.math.BigDecimal.valueOf(option.max());
                var step = java.math.BigDecimal.valueOf(option.step());
                var offset = max.subtract(min).multiply(java.math.BigDecimal.valueOf(fraction));
                var steps = offset.divide(step, 0, java.math.RoundingMode.HALF_UP);
                var value = min.add(steps.multiply(step)).max(min).min(max);
                if (fraction == 0) value = min;
                else if (fraction == 1) value = max;
                if (sameValue(moduleSettingsPage.value(option.id()), value)) return;
                changeModuleSetting(option.id(), value.stripTrailingZeros().toPlainString());
            } else {
                Rect r = switch (moduleDragging.target()) {
                    case COLOR_SV -> NativeModuleSettingsLayout.saturation(row);
                    case COLOR_HUE -> NativeModuleSettingsLayout.hue(row);
                    default -> NativeModuleSettingsLayout.alpha(row);
                };
                if (r == null) return;
                var patch = new com.google.gson.JsonObject();
                double fraction = Math.clamp((my - r.y()) / r.height(), 0, 1);
                if (moduleDragging.target() == NativeModuleSettingsLayout.Target.COLOR_SV) {
                    patch.addProperty("saturation", Math.clamp((mx - r.x()) / r.width(), 0, 1));
                    patch.addProperty("brightness", 1 - fraction);
                } else {
                    patch.addProperty(moduleDragging.target() == NativeModuleSettingsLayout.Target.COLOR_HUE ? "hue" : "opacity",
                            moduleDragging.target() == NativeModuleSettingsLayout.Target.COLOR_HUE ? Math.min(fraction, .999999) : 1 - fraction);
                }
                // Generic pages use the same AARRGGBB value boundary as the FPS page.
                changeModuleSetting(moduleDragging.id(), patch.toString());
            }
        } catch (RuntimeException failure) {
            settingFailure("Invalid value or setting could not be saved", failure);
        }
    }

    @Override public boolean mouseDragged(double x, double y, int button, double dx, double dy) {
        if (!settingsOpen && button == 0 && draggingCardsScrollbar) {
            dragCardsScrollbar(layout.transform().logicalY(y));
            return true;
        }
        if (settingsOpen && moduleSettingsPage == null && button == 0 && (dragging != null || draggingScrollbar)) {
            if (draggingScrollbar) dragScrollbar(layout.transform().logicalY(y));
            else dragSetting(layout.transform().logicalX(x), layout.transform().logicalY(y));
            return true;
        }
        if (settingsOpen && moduleSettingsPage != null && button == 0 && (moduleDragging != null || draggingScrollbar)) {
            if (draggingScrollbar) dragScrollbar(layout.transform().logicalY(y));
            else moduleDragSetting(layout.transform().logicalX(x), layout.transform().logicalY(y));
            return true;
        }
        return super.mouseDragged(x, y, button, dx, dy);
    }

    @Override public boolean mouseReleased(double x, double y, int button) {
        if (button == 0 && (dragging != null || moduleDragging != null || draggingScrollbar || draggingCardsScrollbar)) {
            if (draggingCardsScrollbar) saveBrowserScroll();
            dragging = null; moduleDragging = null; draggingScrollbar = false; draggingCardsScrollbar = false; return true;
        }
        return super.mouseReleased(x, y, button);
    }

    @Override public boolean mouseScrolled(double x, double y, double horizontal, double vertical) {
        if (settingsOpen && moduleSettingsPage == null && settingsLayout.viewport().contains(layout.transform().logicalX(x), layout.transform().logicalY(y))) {
            if (!commitValue()) return true;
            dragging = null; draggingScrollbar = false;
            settingsScroll -= vertical * 14; rebuildSettings(); return true;
        }
        if (settingsOpen && moduleSettingsPage != null && moduleSettingsLayout.viewport().contains(layout.transform().logicalX(x), layout.transform().logicalY(y))) {
            if (!commitValue()) return true;
            moduleDragging = null; draggingScrollbar = false;
            settingsScroll -= vertical * 14; rebuildSettings(); return true;
        }
        if (!settingsOpen && CONTENT.contains(layout.transform().logicalX(x), layout.transform().logicalY(y))
                && maxCardsScroll() > 0) {
            cardsScroll = Math.clamp(cardsScroll - vertical * 24, 0, maxCardsScroll());
            saveBrowserScroll();
            return true;
        }
        return super.mouseScrolled(x, y, horizontal, vertical);
    }

    @Override public boolean mouseClicked(double x, double y, int button) {
        if (layout == null) return false;
        if (settingsOpen && editingId == null && moduleSettingsPage != null) {
            boolean[] handled = {false};
            try { invokePageInteraction(() -> handled[0] = moduleSettingsPage.mousePressed(button)); }
            catch (RuntimeException failure) { settingFailure("Could not save mouse binding", failure); return true; }
            if (handled[0]) return true;
        }
        double mx = layout.transform().logicalX(x), my = layout.transform().logicalY(y);
        if (!settingsOpen && button == GLFW.GLFW_MOUSE_BUTTON_RIGHT && layout.sortButton().contains(mx, my)) {
            saveBrowserPreferences(browserPreferences.withSort(browserPreferences.sort().cycle(false)));
            return true;
        }
        if (button != GLFW.GLFW_MOUSE_BUTTON_LEFT) return false;
        if (MODULE_CATALOG.contains(mx, my)) {
            if (!commitValue()) return true;
            RenderHudClient.instance().openSettingsCatalog(this); return true;
        }
        Hit hit = layout.hitTest(x, y, visibleModules(), cardsScroll);
        if (shellClicked(hit, mx, my)) return true;
        if (settingsOpen) return settingsClicked(x, y);
        if (maxCardsScroll() > 0 && cardsScrollbar().contains(mx, my)) {
            searchField.setFocused(false);
            draggingCardsScrollbar = true;
            dragCardsScrollbar(my);
            return true;
        }
        searchField.setFocused(hit.target() == Target.SEARCH);
        switch (hit.target()) {
            case FPS_SETTINGS -> openFpsSettings();
            case CARD_SETTINGS -> routeModuleSettings(hit.modId());
            case CATEGORY -> saveBrowserPreferences(browserPreferences.withCategory(hit.category()));
            case VIEW_MODE -> {
                if (saveBrowserPreferences(browserPreferences.withView(view == View.CARDS ? View.COMPACT : View.CARDS))) rebuildLayout();
            }
            case FPS_TOGGLE -> toggleFps();
            case CARD_TOGGLE -> toggleModule(hit.modId());
            case SEARCH -> {
                double local = layout.transform().logicalX(x) - layout.search().x() - 16;
                int cursor = searchStart;
                while (cursor < query.length() && textWidth(Face.SEARCH, query.substring(searchStart, cursor + 1)) < local) cursor++;
                searchField.setCursor(cursor, hasShiftDown());
            }
            case SORT_MODE -> saveBrowserPreferences(browserPreferences.withSort(browserPreferences.sort().cycle(true)));
            default -> { return hit.target() != Target.NONE; }
        }
        return true;
    }

    private boolean shellClicked(Hit hit, double mx, double my) {
        if (!WINDOW.contains(mx, my)) return false;
        switch (hit.target()) {
            case CLOSE, MODS_TAB, SETTINGS_TAB, WAYPOINTS_TAB, EDIT_HUD -> {
                if (!commitValue()) return true;
                switch (hit.target()) {
                    case CLOSE -> close();
                    case MODS_TAB -> selectTab(Tab.MODS);
                    case SETTINGS_TAB -> selectTab(Tab.SETTINGS);
                    case WAYPOINTS_TAB -> selectTab(Tab.WAYPOINTS);
                    case EDIT_HUD -> {
                        if (parent instanceof HudEditorScreen) client.setScreen(parent);
                        else openHudEditor.run();
                    }
                    default -> { }
                }
                return true;
            }
            default -> { return false; }
        }
    }

    private void rebuildLayout() {
        layout = new ModBrowserLayout(width, height, 2.0 / client.getWindow().getScaleFactor(),
                view, value -> textWidth(Face.LABEL, value));
        cardsScroll = Math.clamp(cardsScroll, 0, maxCardsScroll());
        rebuildSettings();
    }

    private void toggleFps() {
        if (PortableModuleRegistry.instance().find("fps") != null) { toggleModule("fps"); return; }
        RenderHudClient hud = RenderHudClient.instance();
        HudSettings copy = GSON.fromJson(GSON.toJsonTree(hud.settings()), HudSettings.class);
        copy.enabled = !copy.enabled;
        try {
            hud.applyAndSave(copy);
            notice = null;
            touchModule("fps");
        } catch (UncheckedIOException failure) {
            LOGGER.error("Cannot save FPS HUD toggle", failure);
            notice = "Could not save FPS HUD. Previous state retained.";
        }
    }

    void toggleModule(String id) {
        RenderHudClient hud = RenderHudClient.instance();
        try {
            var nativeModule = DeobfuscatedSettingsCatalog.nativeModule(id);
            var bridge = PortableModuleRegistry.instance().find(id);
            if (nativeModule != null) {
                nativeModule.setEnabled().accept(!nativeModule.enabled().getAsBoolean());
            } else if (bridge != null) {
                bridge.enabled(!bridge.enabled());
                PortableModuleRegistry.instance().save(bridge);
            } else if (id.equals("coordinates")) {
                var next = dev.renderhud.menu.NativeCoordinatesSettings.copy(hud.coordinatesSettings());
                next.enabled = !next.enabled;
                hud.applyCoordinatesAndSave(next);
            } else if (id.equals("f3-display")) {
                var next = hud.f3State().settings().copy();
                next.enabled = !next.enabled;
                hud.applyF3AndSave(next);
            } else if (id.equals("direction-hud")) {
                var next = hud.directionState().settings().copy();
                next.enabled = !next.enabled;
                hud.applyDirectionAndSave(next);
            } else if (id.equals("time-changer")) {
                var next = hud.timeChangerSettings();
                next.enabled = !next.enabled;
                hud.applyTimeChangerAndSave(next);
            } else if (id.equals("zoom")) {
                var next = hud.zoomSettings();
                next.enabled = !next.enabled;
                hud.applyZoomAndSave(next);
            } else if (id.equals("lighting")) {
                var next = hud.lightingSettings();
                next.enabled = !next.enabled;
                hud.applyLightingAndSave(next);
            } else if (id.equals("crosshair")) {
                var next = hud.crosshairSettings();
                next.enabled = !next.enabled;
                hud.applyCrosshairAndSave(next);
            } else if (id.equals("chunk-borders")) {
                var next = hud.chunkBordersSettings();
                next.enabled = !next.enabled;
                hud.applyChunkBordersAndSave(next);
            } else if (id.equals("cooldowns")) {
                var next = hud.cooldownSettings();
                next.enabled = !next.enabled;
                hud.applyCooldownsAndSave(next);
            } else if (id.equals("hitbox")) {
                var next = hud.hitboxSettings();
                next.enabled = !next.enabled;
                hud.applyHitboxAndSave(next);
            } else if (SimpleModules.find(id).isPresent()) {
                SimpleModules.toggleEnabled(id);
            } else {
                LocalHudModule module = LocalHudModule.fromId(id);
                if (module != null && LOCAL_HUD_CARDS.contains(id)) {
                    var next = hud.localHudState(module).settings().copy();
                    next.enabled = !next.enabled;
                    hud.applyLocalHudAndSave(module, next);
                } else if (id.equals("armor-status")) {
                    var next = hud.armorState().settings().copy();
                    next.enabled = !next.enabled;
                    hud.applyArmorAndSave(next);
                } else return;
            }
            notice = null;
            touchModule(id);
        } catch (RuntimeException failure) {
            LOGGER.error("Cannot change or save {} module toggle", id, failure);
            notice = "Could not save " + id + ". Open its settings to retry.";
        }
    }

    @Override public boolean keyPressed(int key, int scanCode, int modifiers) {
        if (editingId != null) {
            if (key == GLFW.GLFW_KEY_ESCAPE) { editingId = null; valueField.setFocused(false); return true; }
            if (key == GLFW.GLFW_KEY_ENTER || key == GLFW.GLFW_KEY_KP_ENTER || key == GLFW.GLFW_KEY_TAB) {
                if (commitValue() && key == GLFW.GLFW_KEY_TAB) focusNextSetting(hasShiftDown());
                return true;
            }
            return valueField.keyPressed(key, scanCode, modifiers);
        }
        if (settingsOpen && moduleSettingsPage != null) {
            boolean[] handled = {false};
            try { invokePageInteraction(() -> handled[0] = moduleSettingsPage.keyPressed(key, scanCode, modifiers)); }
            catch (RuntimeException failure) { settingFailure("Could not apply key", failure); return true; }
            if (handled[0]) { suppressCapturedCharacter = true; return true; }
        }
        if (key == GLFW.GLFW_KEY_ESCAPE) { if (settingsOpen) backSettings(); else close(); return true; }
        if (key == GLFW.GLFW_KEY_F && hasControlDown()) {
            focusSearch(true);
            suppressCapturedCharacter = true;
            return true;
        }
        if (key == GLFW.GLFW_KEY_TAB) { focusNextSetting(hasShiftDown()); return true; }
        if (settingsOpen && focusedOption != null && !searchField.isFocused()) {
            if (adjustFocusedSetting(key)) return true;
            if (key == GLFW.GLFW_KEY_ENTER || key == GLFW.GLFW_KEY_KP_ENTER || key == GLFW.GLFW_KEY_SPACE) {
                activateFocusedSetting();
                suppressCapturedCharacter = true;
                return true;
            }
        }
        if (key == GLFW.GLFW_KEY_ENTER || key == GLFW.GLFW_KEY_KP_ENTER) {
            if (!settingsOpen) {
                List<Mod> modules = visibleModules();
                if (modules.stream().anyMatch(module -> module.id().equals("fps"))) openFpsSettings();
                else if (modules.size() == 1) routeModuleSettings(modules.getFirst().id());
            }
            return true;
        }
        return searchField.isFocused() && searchField.keyPressed(key, scanCode, modifiers) || super.keyPressed(key, scanCode, modifiers);
    }

    @Override public boolean charTyped(char chr, int modifiers) {
        if (suppressCapturedCharacter) { suppressCapturedCharacter = false; return true; }
        if (Character.isISOControl(chr)) return false;
        if (editingId != null) return valueField.charTyped(chr, modifiers);
        if (settingsOpen && focusedOption != null) return false;
        focusSearch(false);
        return searchField.charTyped(chr, modifiers);
    }

    @Override public void close() {
        if (commitValue()) {
            if (moduleSettingsPage instanceof LunarWidgetSettingsPage widgetPage) {
                try { invokePageInteraction(widgetPage::closeEditor); }
                catch (RuntimeException failure) { settingFailure("Could not close editor", failure); return; }
                if (moduleSettingsPage == widgetPage && client.currentScreen == this) return;
            }
            if (nestedOwner.get() == this) nestedOwner.clear();
            awaitingEditor = false;
            client.setScreen(parent);
        }
    }
    @Override public boolean shouldPause() { return true; }
    @Override public void renderBackground(DrawContext context, int x, int y, float delta) { }
    @Override public void removed() { releaseFonts(); }

    private static Identifier resource(String path) { return Identifier.of("renderhud", "lunar-ui/" + path); }

    private boolean graphic(DrawContext c, String path, Rect r, int textureWidth, int textureHeight, int color) {
        if (!availableGraphics.computeIfAbsent(path, key -> client.getResourceManager().getResource(resource(key)).isPresent())) return false;
        c.getMatrices().push();
        try {
            c.getMatrices().translate(r.x(), r.y(), 0);
            c.getMatrices().scale((float) (r.width() / textureWidth), (float) (r.height() / textureHeight), 1);
            c.drawTexture(RenderLayer::getGuiTextured, resource(path), 0, 0, 0, 0,
                    textureWidth, textureHeight, textureWidth, textureHeight, color);
        } finally { c.getMatrices().pop(); }
        return true;
    }

    private void graphicNatural(DrawContext c, String path, Rect bounds, int color) {
        int[] size = graphicSizes.computeIfAbsent(path, key -> {
            try (var input = client.getResourceManager().getResource(resource(key)).orElseThrow().getInputStream()) {
                BufferedImage image = javax.imageio.ImageIO.read(input);
                return new int[]{image.getWidth(), image.getHeight()};
            } catch (IOException | java.util.NoSuchElementException failure) { return new int[]{1, 1}; }
        });
        graphic(c, path, bounds, size[0], size[1], color);
    }

    private enum Face {
        LABEL("roboto-bold.ttf", 14), SMALL("roboto-bold.ttf", 10),
        TITLE("roboto-light.ttf", 22), SEARCH("roboto-medium.ttf", 13),
        OPTION("roboto-light.ttf", 18), DESCRIPTION("roboto-light.ttf", 12),
        HEADING("roboto-bold.ttf", 18), VALUE("roboto-bold.ttf", 10), SWITCH("roboto-bold.ttf", 12),
        COLOR("roboto-light.ttf", 16), OPTION_SMALL("roboto-light.ttf", 14);
        final String file;
        final float size;
        Face(String file, float size) { this.file = file; this.size = size; }
    }

    private void loadFont(Face face) {
        var resource = client.getResourceManager().getResource(resource("fonts/" + face.file));
        if (resource.isEmpty()) return;
        try (var input = resource.get().getInputStream()) {
            fonts.put(face, new Atlas(face, Font.createFont(Font.TRUETYPE_FONT, input).deriveFont(face.size)));
        } catch (IOException | java.awt.FontFormatException failure) {
            LOGGER.warn("Cannot load recovered native menu font {}", face.file, failure);
        }
    }

    private void releaseFonts() {
        if (client != null) for (Atlas atlas : fonts.values()) client.getTextureManager().destroyTexture(atlas.id);
        fonts.clear();
        if (client != null && colorPlane != null) client.getTextureManager().destroyTexture(COLOR_PLANE);
        colorPlane = null; planeHue = Float.NaN; graphicSizes.clear();
    }

    private double textWidth(Face face, String value) {
        Atlas atlas = fonts.get(face);
        return atlas == null ? textRenderer.getWidth(value) * face.size / 18 : atlas.width(value);
    }

    private String fitText(Face face, String value, double maxWidth) {
        if (value == null || maxWidth <= 0) return "";
        String singleLine = value.replace('\n', ' ').replace('\r', ' ');
        if (textWidth(face, singleLine) <= maxWidth) return singleLine;
        String suffix = "…";
        if (textWidth(face, suffix) > maxWidth) return "";
        int low = 0, high = singleLine.length();
        while (low < high) {
            int middle = (low + high + 1) / 2;
            if (textWidth(face, singleLine.substring(0, middle) + suffix) <= maxWidth) low = middle;
            else high = middle - 1;
        }
        return singleLine.substring(0, low) + suffix;
    }

    private double fontHeight(Face face) {
        Atlas atlas = fonts.get(face);
        return atlas == null ? Math.max(1, (face.size - 6) / 2) : atlas.height;
    }

    private void centered(DrawContext c, Face face, String value, double x, double y, int color) {
        text(c, face, value, x - textWidth(face, value) / 2, y, color);
    }

    private void text(DrawContext c, Face face, String value, double x, double y, int color) {
        Atlas atlas = fonts.get(face);
        if (atlas != null) { atlas.draw(c, value, x, y, color); return; }
        c.getMatrices().push();
        try {
            c.getMatrices().translate(x, y, 0);
            c.getMatrices().scale(face.size / 18, face.size / 18, 1);
            c.drawText(textRenderer, value, 0, 0, color, false);
        } finally { c.getMatrices().pop(); }
    }

    /**
     * Same AWT atlas/metrics and half-scale advances as the recovered CFont renderer; CFont stops at 256
     * glyphs, which is extended with Cyrillic and common punctuation for the translated labels.
     */
    private final class Atlas {
        private static final int SIZE = 1048;
        private static final char[] EXTRA = extraCharacters();
        private final Identifier id;
        private final Glyph[] glyphs = new Glyph[256];
        private final Map<Character, Glyph> extra = new HashMap<>();
        private final int height;

        private static char[] extraCharacters() {
            StringBuilder characters = new StringBuilder();
            for (char c = '\u0400'; c <= '\u045F'; c++) characters.append(c);
            characters.append("\u0490\u0491\u2013\u2014\u2018\u2019\u201C\u201D\u201E\u2026\u2116");
            return characters.toString().toCharArray();
        }

        Atlas(Face face, Font font) {
            id = Identifier.of("renderhud", "dynamic/native-mods/" + face.name().toLowerCase(java.util.Locale.ROOT));
            BufferedImage bitmap = new BufferedImage(SIZE, SIZE, BufferedImage.TYPE_INT_ARGB);
            Graphics2D graphics = bitmap.createGraphics();
            int maxHeight = 0;
            try {
                graphics.setFont(font);
                graphics.setColor(Color.WHITE);
                graphics.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_ON);
                graphics.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                graphics.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                var metrics = graphics.getFontMetrics();
                int x = 0, y = 1, rowHeight = 0;
                for (int i = 0; i < glyphs.length + EXTRA.length; i++) {
                    char c = i < glyphs.length ? (char) i : EXTRA[i - glyphs.length];
                    if (i >= glyphs.length && !font.canDisplay(c)) continue;
                    String character = String.valueOf(c);
                    var bounds = metrics.getStringBounds(character, graphics).getBounds();
                    int w = bounds.width + 8, h = bounds.height;
                    if (x + w >= SIZE) { x = 0; y += rowHeight; rowHeight = 0; }
                    if (y + h > SIZE) break;
                    rowHeight = Math.max(rowHeight, h);
                    maxHeight = Math.max(maxHeight, h);
                    Glyph glyph = new Glyph(x, y, w, h);
                    if (i < glyphs.length) glyphs[i] = glyph;
                    else extra.put(c, glyph);
                    graphics.drawString(character, x + 2, y + metrics.getAscent());
                    x += w;
                }
            } finally { graphics.dispose(); }
            height = (maxHeight - 8) / 2;
            NativeImage image = new NativeImage(SIZE, SIZE, true);
            for (int y = 0; y < SIZE; y++) for (int x = 0; x < SIZE; x++) image.setColorArgb(x, y, bitmap.getRGB(x, y));
            NativeImageBackedTexture texture = new NativeImageBackedTexture(image);
            texture.setFilter(true, false);
            texture.setClamp(true);
            client.getTextureManager().registerTexture(id, texture);
            texture.upload();
        }

        Glyph glyph(char c) {
            if (c < glyphs.length) return glyphs[c];
            return extra.getOrDefault(c, glyphs['?']);
        }
        double width(String text) {
            double width = 0;
            for (char c : text.toCharArray()) width += (glyph(c).width - 8) / 2.0;
            return width;
        }

        void draw(DrawContext c, String text, double x, double y, int color) {
            c.getMatrices().push();
            try {
                c.getMatrices().translate(x - 1, y, 0);
                c.getMatrices().scale(.5f, .5f, 1);
                int advance = 0;
                for (char character : text.toCharArray()) {
                    Glyph g = glyph(character);
                    c.drawTexture(RenderLayer::getGuiTextured, id, advance, 0, g.x, g.y, g.width, g.height, SIZE, SIZE, color);
                    advance += g.width - 8;
                }
            } finally { c.getMatrices().pop(); }
        }
    }

    private record Glyph(int x, int y, int width, int height) { }

    /** Native fractional vertices, submitted through Minecraft's GUI layer (no raw GL state). */
    private static void fill(DrawContext c, Rect r, int color) {
        if (r.width() <= 0 || r.height() <= 0 || color >>> 24 == 0) return;
        var matrix = c.getMatrices().peek().getPositionMatrix();
        c.draw(consumers -> {
            var vertices = consumers.getBuffer(RenderLayer.getGui());
            vertices.vertex(matrix, (float) r.x(), (float) r.bottom(), 0).color(color);
            vertices.vertex(matrix, (float) r.right(), (float) r.bottom(), 0).color(color);
            vertices.vertex(matrix, (float) r.right(), (float) r.y(), 0).color(color);
            vertices.vertex(matrix, (float) r.x(), (float) r.y(), 0).color(color);
        });
    }

    private record Shape(Rect bounds, double argument, int corners, boolean outline) { }
    private static final Map<Shape, List<LunarShapeGeometry.Quad>> SHAPES = new LinkedHashMap<>(128, .75f, true) {
        @Override protected boolean removeEldestEntry(Map.Entry<Shape, List<LunarShapeGeometry.Quad>> entry) { return size() > 512; }
    };

    /** Original fill argument is a DIAMETER; outline argument is an outer radius. */
    private static void round(DrawContext c, Rect r, double radius, int color, int corners) {
        if (r == null || color >>> 24 == 0) return;
        mesh(c, SHAPES.computeIfAbsent(new Shape(r, radius, corners, false),
                key -> LunarShapeGeometry.fillQuads(r, radius, corners)), color);
    }

    /** Source composite helper S:555–558: fill argument +1, separate outer and inset strokes. */
    private static void framed(DrawContext c, Rect bounds, double argument, int outer, int inner, int fill) {
        round(c, bounds, argument + 1, fill, 15);
        outline(c, bounds, argument, outer);
        outline(c, new Rect(bounds.x() + 1, bounds.y() + 1, bounds.width() - 2, bounds.height() - 2), argument - 1.25, inner);
    }

    private static void outline(DrawContext c, Rect r, double radius, int color) {
        outline(c, r, radius, color, 15);
    }

    private static void outline(DrawContext c, Rect r, double radius, int color, int corners) {
        if (r == null || color >>> 24 == 0) return;
        mesh(c, SHAPES.computeIfAbsent(new Shape(r, radius, corners, true),
                key -> LunarShapeGeometry.outlineQuads(r, radius, corners)), color);
    }

    private static void circle(DrawContext c, double x, double y, double radius, int color) {
        mesh(c, LunarShapeGeometry.circleQuads(x, y, radius), color);
    }

    private static void mesh(DrawContext c, List<LunarShapeGeometry.Quad> mesh, int color) {
        if (mesh.isEmpty() || color >>> 24 == 0) return;
        var matrix = c.getMatrices().peek().getPositionMatrix();
        c.draw(consumers -> {
            var vertices = consumers.getBuffer(RenderLayer.getGui());
            for (var quad : mesh) {
                vertices.vertex(matrix, (float) quad.a().x(), (float) quad.a().y(), 0).color(color);
                vertices.vertex(matrix, (float) quad.b().x(), (float) quad.b().y(), 0).color(color);
                vertices.vertex(matrix, (float) quad.c().x(), (float) quad.c().y(), 0).color(color);
                vertices.vertex(matrix, (float) quad.d().x(), (float) quad.d().y(), 0).color(color);
            }
        });
    }
}
