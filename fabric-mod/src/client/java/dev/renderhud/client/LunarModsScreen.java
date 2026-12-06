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
import dev.renderhud.menu.NativeFpsSettings;
import dev.renderhud.menu.NativeFpsSettingsLayout;
import dev.renderhud.menu.NativeFpsSettingsLayout.Row;
import dev.renderhud.menu.LunarShapeGeometry;
import dev.renderhud.menu.NativeModuleSettings;
import dev.renderhud.menu.NativeModuleSettingsLayout;
import dev.renderhud.deobfuscated.PortableModuleRegistry;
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
    private String notice;
    private int searchStart;
    private boolean settingsOpen;
    private String browserQuery = "", settingsQuery = "", expandedColor;
    private NativeFpsSettingsLayout settingsLayout;
    private NativeModuleSettings.Page moduleSettingsPage;
    private NativeModuleSettingsLayout moduleSettingsLayout;
    private double settingsScroll;
    private double cardsScroll;
    private NativeFpsSettingsLayout.Hit dragging;
    private NativeModuleSettingsLayout.Hit moduleDragging;
    private boolean draggingScrollbar;
    private TextFieldWidget valueField;
    private String editingId;
    private int valueStart;
    private boolean awaitingEditor;
    private boolean suppressCapturedCharacter;
    private final Deque<SettingsState> settingsAncestors = new ArrayDeque<>();
    private final Map<Screen, LunarWidgetSettingsPage> editorPages = new IdentityHashMap<>();
    private static WeakReference<LunarModsScreen> nestedOwner = new WeakReference<>(null);
    private record SettingsState(NativeModuleSettings.Page page, String query, double scroll,
                                 String expandedColor, Set<String> expandedGroups) { }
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
        releaseFonts();
        availableGraphics.clear();
        for (Face face : Face.values()) loadFont(face);
        layout = new ModBrowserLayout(width, height, 2.0 / client.getWindow().getScaleFactor(),
                view, text -> textWidth(Face.LABEL, text));
        searchField = new TextFieldWidget(textRenderer, 0, 0, 200, 14, Text.literal("Search"));
        searchField.setMaxLength(128);
        searchField.setText(query);
        searchField.setChangedListener(value -> {
            query = value; notice = null; settingsScroll = 0; dragging = null;
            if (!settingsOpen) cardsScroll = 0;
            if (settingsOpen) rebuildSettings();
        });
        valueField = new TextFieldWidget(textRenderer, 0, 0, 100, 12, Text.literal("Setting value"));
        valueField.setMaxLength(32);
        editingId = null;
        dragging = null;
        rebuildSettings();
        searchStart = 0;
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
        return visibleMods(query, category, fpsEnabled(), true, implementedModuleIds(), localHudEnabled());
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
        Hit hit = layout.hitTest(mouseX, mouseY, query, category, fpsEnabled(), true,
                implementedModuleIds(), localHudEnabled(), cardsScroll);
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
        String tooltip = !settingsOpen && MODULE_CATALOG.contains(mx, my) ? "All module settings and source availability"
                : settingsOpen ? settingsTooltip(mouseX, mouseY) : switch (hit.target()) {
            case SETTINGS_TAB, FPS_SETTINGS -> "Open FPS HUD settings";
            case CARD_SETTINGS -> hit.modId().equals("coordinates") ? "Open Coordinates settings" : "Open module settings";
            case WAYPOINTS_TAB -> "Waypoints are not installed in this local port";
            case PROFILE -> "Local settings — installed local modules";
            case VIEW_MODE -> view == View.CARDS ? "Compact mod view" : "Large mod cards";
            case SORT_MODE -> "Alphabetical order — installed local modules";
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
            framed(c, r, 4, 0, 0x20A2A2A2, i == 0 || r.contains(mx, my) && i != 2 ? 0x20FFFFFF : 540752699);
            centered(c, Face.LABEL, spaced(tabs[i]), r.x() + r.width() / 2,
                    r.y() + r.height() / 2 - fontHeight(Face.LABEL), i == 2 ? 0x55FFFFFF
                            : r.contains(mx, my) ? 0xFFBEBBBD : 0x96BEBBBD);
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
        if (!graphic(c, "icons/sort_icons/alphabetical.png", new Rect(s.x() + 1, s.y() + 1, 12, 12), 24, 24, s.contains(mx, my) ? -1 : 0xA0FFFFFF))
            centered(c, Face.SMALL, "AZ", s.x() + 7, s.y() + 3, 0xA0FFFFFF);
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
            double travel = CONTENT.height() - 8;
            double thumbHeight = Math.max(18, travel * travel / (travel + maxCardsScroll()));
            double thumbY = CONTENT.y() + 22 + (travel - thumbHeight) * cardsScroll / maxCardsScroll();
            round(c, new Rect(CONTENT.right() - 4, CONTENT.y() + 22, 2, travel), 1, 0x30000000, 15);
            round(c, new Rect(CONTENT.right() - 4, thumbY, 2, thumbHeight), 1, 0xA0FFFFFF, 15);
        }
    }

    private double maxCardsScroll() {
        int rows = (visibleModules().size() + 2) / 3;
        return Math.max(0, (rows - 2) * 120.0);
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
            if (!graphic(c, "icons/features/coordinates-52x52.png", icon, 52, 52, 0xD9FFFFFF))
                centered(c, Face.LABEL, "XYZ", icon.x() + 13, icon.y() + 8, 0xD9FFFFFF);
            centered(c, Face.TITLE, module.name(), card.x() + card.width() / 2,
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
            text(c, Face.SMALL, "XYZ", card.x() + 7, card.y() + 7, -1);
            text(c, Face.LABEL, module.name(), card.x() + 28, card.y() + 7, 0xFFB5B5B5);
            fill(c, new Rect(options.x(), options.y() + 6, .5, options.height() - 12), 0x1FFFFFFF);
            cog(c, new Rect(options.x() + 6, options.y() + 6, 9, 9), options.contains(mx, my) ? -1 : 0xA0FFFFFF);
        }
    }

    private void cog(DrawContext c, Rect r, int color) {
        if (!graphic(c, "icons/mainmenu/cog-20x20.png", r, 20, 20, color))
            centered(c, Face.LABEL, "*", r.x() + r.width() / 2, r.y(), color);
    }

    private Rect activeSettingsSearch() {
        return moduleSettingsPage == null ? settingsLayout.search() : moduleSettingsLayout.search();
    }

    private void renderSearch(DrawContext c) {
        Rect r = settingsOpen ? activeSettingsSearch() : layout.search();
        framed(c, r, 5, 0, 0x20FFFFFF, searchField.isFocused() ? 0x35FFFFFF : 0x20FFFFFF);
        if (!graphic(c, "icons/assets/magnifying-glass-12x12.png", new Rect(r.x() + 7, r.y() + 4.5, 5.5, 5.5), 12, 12, 0x33FFFFFF))
            text(c, Face.SMALL, "?", r.x() + 7, r.y() + 4.5, 0x33FFFFFF);
        int cursor = searchField.getCursor();
        searchStart = Math.min(searchStart, cursor);
        double space = Math.max(1, r.width() - 20);
        while (searchStart < cursor && textWidth(Face.SEARCH, query.substring(searchStart, cursor)) > space) searchStart++;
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
        if (settingsOpen) showSettings(false);
        category = Category.ALL;
        query = "";
        searchField.setText("");
        cardsScroll = 0;
        notice = null;
    }
    double cardsScroll() { return cardsScroll; }
    NativeFpsSettingsLayout fpsSettingsLayout() { return settingsLayout; }
    NativeModuleSettingsLayout moduleSettingsLayout() { return moduleSettingsLayout; }

    private void rebuildSettings() {
        if (layout == null) return;
        if (moduleSettingsPage == null) {
            settingsLayout = new NativeFpsSettingsLayout(layout.transform(), settingsOpen ? query : settingsQuery,
                    expandedColor, settingsScroll, RenderHudClient.instance().settings(), expandedGroups,
                    value -> textWidth(Face.OPTION, value));
            settingsScroll = settingsLayout.scroll();
            moduleSettingsLayout = null;
        } else {
            moduleSettingsLayout = new NativeModuleSettingsLayout(layout.transform(), moduleSettingsPage,
                    settingsOpen ? query : settingsQuery, expandedColor, settingsScroll,
                    moduleExpandedGroups, value -> textWidth(Face.OPTION, value));
            settingsScroll = moduleSettingsLayout.scroll();
            settingsLayout = null;
        }
    }

    private void showSettings(boolean open) {
        if (!commitValue()) return;
        if (open == settingsOpen) return;
        double preservedCardsScroll = cardsScroll;
        if (open) browserQuery = query; else settingsQuery = query;
        settingsOpen = open;
        moduleSettingsPage = null;
        settingsAncestors.clear();
        editorPages.clear();
        awaitingEditor = false;
        if (nestedOwner.get() == this) nestedOwner.clear();
        query = open ? settingsQuery : browserQuery;
        searchField.setText(query);
        searchField.setFocused(false);
        searchStart = 0; notice = null; dragging = null; moduleDragging = null; draggingScrollbar = false;
        cardsScroll = preservedCardsScroll;
        rebuildSettings();
    }

    void openModuleSettings(NativeModuleSettings.Page page) {
        openRootSettings(Objects.requireNonNull(page, "page"));
    }

    private void openRootSettings(NativeModuleSettings.Page page) {
        if (!commitValue()) return;
        if (!settingsOpen) browserQuery = query;
        moduleSettingsPage = page;
        settingsAncestors.clear();
        editorPages.clear();
        awaitingEditor = false;
        if (nestedOwner.get() == this) nestedOwner.clear();
        settingsOpen = true;
        query = "";
        searchField.setText("");
        searchField.setFocused(false);
        searchStart = 0;
        settingsQuery = "";
        settingsScroll = 0;
        expandedColor = null;
        moduleExpandedGroups.clear();
        dragging = null;
        moduleDragging = null;
        draggingScrollbar = false;
        notice = null;
        rebuildSettings();
    }

    private SettingsState settingsState() {
        return new SettingsState(moduleSettingsPage, query, settingsScroll, expandedColor, Set.copyOf(moduleExpandedGroups));
    }

    private void restoreSettingsState(SettingsState state) {
        moduleSettingsPage = state.page();
        settingsOpen = true;
        query = state.query();
        searchField.setText(query);
        searchField.setFocused(false);
        settingsScroll = state.scroll();
        expandedColor = state.expandedColor();
        moduleExpandedGroups.clear();
        moduleExpandedGroups.addAll(state.expandedGroups());
        editingId = null;
        searchStart = valueStart = 0;
        dragging = null;
        moduleDragging = null;
        draggingScrollbar = false;
        rebuildSettings();
    }

    private void backSettings() {
        if (!commitValue()) return;
        if (moduleSettingsPage instanceof LunarWidgetSettingsPage widgetPage) {
            try { invokePageInteraction(widgetPage::closeEditor); }
            catch (RuntimeException failure) { settingFailure("Could not close editor", failure); }
        } else if (!settingsAncestors.isEmpty()) restoreSettingsState(settingsAncestors.pop());
        else showSettings(false);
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
                destination = new SettingsState(page, "", 0, null, Set.of());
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
        if (option.kind() == NativeModuleSettings.Kind.ACTION || option.kind() == NativeModuleSettings.Kind.KEYBIND) {
            framed(c, b, 3, 0, 0x25FFFFFF, hover ? 0x45FFFFFF : 0x18000000);
            String label = option.kind() == NativeModuleSettings.Kind.KEYBIND
                    ? option.label() + ": " + prettyValue(moduleSettingsPage.value(option.id())) : option.label();
            text(c, Face.OPTION, fitText(Face.OPTION, label, b.width() - 16), b.x() + 8, b.y() + 1.5, -1);
            if (!enabled) fill(c, b, 0x88000000);
            return;
        }
        if (option.kind() == NativeModuleSettings.Kind.TOGGLE) {
            boolean on = Boolean.TRUE.equals(moduleSettingsPage.value(option.id()));
            round(c, new Rect(b.x(), b.y() + 2, 30, 10), 5, hover ? 0x40E2E2E2 : 0x20E2E2E2, 15);
            outline(c, new Rect(b.x() + 1, b.y() + 3, 28, 8), 2.5, 0x35FFFFFF);
            Boolean previous = lastToggle.put("module:" + option.id(), on);
            if (previous != null && previous != on) toggleStarted.put("module:" + option.id(), System.nanoTime());
            double progress = Math.clamp((System.nanoTime() - toggleStarted.getOrDefault("module:" + option.id(), 0L)) / 100_000_000.0, 0, 1);
            double start = b.x() + 10 * (on ? progress * progress : 1 - progress * progress);
            round(c, new Rect(start, b.y() + 2, 20, 10), 5, on ? ENABLED : DISABLED, 15);
            outline(c, new Rect(start + 1, b.y() + 3, 18, 8), 2.5, 0x35FFFFFF);
            centered(c, Face.SWITCH, on ? "ON" : "OFF", start + 10, b.y() + 3, -1);
            text(c, Face.OPTION, fitText(Face.OPTION, option.label(), b.width() - 40), b.x() + 36, b.y() + 1.5, -4079426);
            if (!enabled) fill(c, b, 0x88000000);
            return;
        }
        Face labelFace = option.kind() == NativeModuleSettings.Kind.COLOR ? Face.COLOR : Face.OPTION;
        double labelSpace = option.kind() == NativeModuleSettings.Kind.TEXT || option.kind() == NativeModuleSettings.Kind.NUMBER
                || option.kind() == NativeModuleSettings.Kind.CHOICE ? row.value().x() - b.x() - 5 : b.width() / 3 - 10;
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
            framed(c, row.value(), 3, 0, 0x25FFFFFF, hover ? 0x30FFFFFF : 0x18000000);
            renderModuleValue(c, row, prettyValue(moduleSettingsPage.value(option.id())));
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
        return moduleSettingsPage.options().stream().filter(option -> option.kind() != NativeModuleSettings.Kind.ACTION
                        && option.kind() != NativeModuleSettings.Kind.KEYBIND)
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
        round(c, new Rect(b.x(), b.y() + 14, 112, 60), 4, 0x20000000, 15);
        text(c, Face.COLOR, "Static", b.x() + 7, b.y() + 31, 0x70C1C0BE);
        round(c, new Rect(sv.x() - 1, sv.y() - 1, sv.width() + 2, sv.height() + 2), 4, -1, 15);
        updateColorPlane(hsv[0]);
        c.getMatrices().push();
        c.getMatrices().translate(sv.x(), sv.y(), 0);
        c.drawTexture(RenderLayer::getGuiTextured, COLOR_PLANE, 0, 0, 0, 0, 112, 58, 114, 60);
        c.getMatrices().pop();
        circle(c, sv.x() + hsv[1] * sv.width(), sv.y() + (1 - hsv[2]) * sv.height(), 2, 0xFF000000);
        circle(c, sv.x() + hsv[1] * sv.width(), sv.y() + (1 - hsv[2]) * sv.height(), 1, -1);
        round(c, new Rect(hue.x() - 1, hue.y() - 1, 9, 60), 4, -1, 15);
        round(c, new Rect(alpha.x() - 1, alpha.y() - 1, 9, 60), 4, -1, 15);
        graphicNatural(c, "ui/components/hue_selector.png", hue, -1);
        graphicNatural(c, "ui/components/alpha_selector.png", alpha, -1);
        arrow(c, hue.x() + 5.5, hue.y() - 1.75 + hue.height() * hsv[0], 3.5, -1);
        arrow(c, alpha.x() + 5.5, alpha.y() - 1.75 + alpha.height() * (1 - (argb >>> 24) / 255.0), 3.5, -52429);
        List<Rect> presets = NativeModuleSettingsLayout.presets(row);
        for (int i = 0; i < presets.size(); i++) {
            round(c, presets.get(i), 4, PRESETS[i], 15);
            outline(c, new Rect(presets.get(i).x() + 1, presets.get(i).y() + 1, 6, 6), 2, 0x60FFFFFF);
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
        c.drawTexture(RenderLayer::getGuiTextured, COLOR_PLANE, 0, 0, 0, 0, 112, 58, 114, 60);
        c.getMatrices().pop();
        circle(c, sv.x() + hsv[1] * sv.width(), sv.y() + (1 - hsv[2]) * sv.height(), 2, 0xFF000000);
        circle(c, sv.x() + hsv[1] * sv.width(), sv.y() + (1 - hsv[2]) * sv.height(), 1, -1);
        round(c, new Rect(hue.x() - 1, hue.y() - 1, 9, 60), 4, -1, 15);
        round(c, new Rect(alpha.x() - 1, alpha.y() - 1, 9, 60), 4, -1, 15);
        graphicNatural(c, "ui/components/hue_selector.png", hue, -1);
        graphicNatural(c, "ui/components/alpha_selector.png", alpha, -1);
        arrow(c, hue.x() + 5.5, hue.y() - 1.75 + hue.height() * hsv[0], 3.5, -1);
        arrow(c, alpha.x() + 5.5, alpha.y() - 1.75 + alpha.height() * (1 - (argb >>> 24) / 255.0), 3.5, -52429);
        for (double x : new double[]{266, 295, 314}) fill(c, new Rect(b.x() + x, b.y() + 14, .5, 60), 0x20A2A2A2);
        List<Rect> presets = NativeFpsSettingsLayout.presets(row);
        for (int i = 0; i < presets.size(); i++) {
            round(c, presets.get(i), 4, PRESETS[i], 15);
            outline(c, new Rect(presets.get(i).x() + 1, presets.get(i).y() + 1, 6, 6), 2, 0x60FFFFFF);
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
            case ACTION -> option == null ? "Run action" : option.kind() == NativeModuleSettings.Kind.KEYBIND ? "Click, then press a key" : option.label();
            case OPTION -> option != null && option.kind() == NativeModuleSettings.Kind.CHOICE
                    ? "Click: next · Shift+click: previous · " + String.join(", ", option.choices()) : option == null ? null : option.label();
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
        double mx = layout.transform().logicalX(x), my = layout.transform().logicalY(y);
        switch (hit.target()) {
            case BACK -> showSettings(false);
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
                if (shell.target() == Target.CLOSE) close();
                else if (shell.target() == Target.MODS_TAB) showSettings(false);
                else if (shell.target() == Target.EDIT_HUD) openHudEditor.run();
                else return WINDOW.contains(mx, my);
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
            case ACTION -> {
                awaitingEditor = true;
                nestedOwner = new WeakReference<>(this);
                try { invokePageInteraction(() -> moduleSettingsPage.performAction(hit.id())); notice = null; }
                catch (RuntimeException failure) { settingFailure("Could not run action", failure); }
            }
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
                } else if (option.kind() == NativeModuleSettings.Kind.CHOICE) {
                    List<String> choices = option.choices();
                    Object value = moduleSettingsPage.value(hit.id());
                    String current = value instanceof Enum<?> enumValue ? enumValue.name() : String.valueOf(value);
                    int index = choices.indexOf(current);
                    if (index < 0) for (int i = 0; i < choices.size(); i++) if (choices.get(i).equalsIgnoreCase(current)) { index = i; break; }
                    changeModuleSetting(hit.id(), choices.get(Math.floorMod(index + (hasShiftDown() ? -1 : 1), choices.size())));
                } else if (option.kind() == NativeModuleSettings.Kind.COLOR) {
                    expandedColor = hit.id().equals(expandedColor) ? null : hit.id(); rebuildSettings();
                }
            }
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
                if (shell.target() == Target.CLOSE) close();
                else if (shell.target() == Target.MODS_TAB) showSettings(false);
                else return WINDOW.contains(mx, my);
            }
            default -> { }
        }
        return true;
    }

    private void positionValueCursor(Rect field, double x, Face face) {
        String value = valueField.getText();
        int cursor = Math.min(valueStart, value.length());
        while (cursor < value.length() && textWidth(face, value.substring(valueStart, cursor + 1)) < x - field.x() - 4) cursor++;
        valueField.setCursor(cursor, hasShiftDown());
    }

    private boolean changeModuleSetting(String id, String encoded) {
        try { invokePageInteraction(() -> moduleSettingsPage.update(id, encoded)); notice = null; return true; }
        catch (RuntimeException failure) { settingFailure("Invalid value or setting could not be saved", failure); return false; }
    }

    /**
     * Minecraft normally supplies viewport coordinates, but a few Windows/DPI paths
     * deliver coordinates already converted to the logical GUI size.  Try the native
     * viewport hit-test first, then the logical form once; this keeps the drawn control
     * and the clickable control aligned on both paths without changing layout geometry.
     */
    private NativeFpsSettingsLayout.Hit fpsSettingsHitTest(double x, double y) {
        var hit = settingsLayout.hitTest(x, y);
        if (hit.target() != NativeFpsSettingsLayout.Target.NONE) return hit;
        var logical = settingsLayout.hitTestLogical(x, y);
        if (logical.target() != NativeFpsSettingsLayout.Target.NONE) return logical;
        return settingsLayout.hitTestLogical(layout.transform().logicalX(x), layout.transform().logicalY(y));
    }

    private NativeModuleSettingsLayout.Hit moduleSettingsHitTest(double x, double y) {
        var hit = moduleSettingsLayout.hitTest(x, y);
        if (hit.target() != NativeModuleSettingsLayout.Target.NONE) return hit;
        var logical = moduleSettingsLayout.hitTestLogical(x, y);
        if (logical.target() != NativeModuleSettingsLayout.Target.NONE) return logical;
        return moduleSettingsLayout.hitTestLogical(layout.transform().logicalX(x), layout.transform().logicalY(y));
    }

    private boolean saveSettings(HudSettings copy) {
        try {
            var hud = RenderHudClient.instance();
            if (!GSON.toJsonTree(copy).equals(GSON.toJsonTree(hud.settings()))) hud.applyAndSave(copy);
            rebuildSettings();
            notice = null; return true;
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
                double value = option.min() + (option.max() - option.min()) * fraction;
                double steps = Math.round((value - option.min()) / option.step());
                value = option.min() + steps * option.step();
                moduleSettingsPage.update(option.id(), formatNativeValue(Math.clamp(value, option.min(), option.max())));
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
                moduleSettingsPage.update(moduleDragging.id(), patch.toString());
            }
            notice = null;
            rebuildSettings();
        } catch (RuntimeException failure) {
            settingFailure("Invalid value or setting could not be saved", failure);
        }
    }

    @Override public boolean mouseDragged(double x, double y, int button, double dx, double dy) {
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
        if (button == 0 && (dragging != null || moduleDragging != null || draggingScrollbar)) {
            dragging = null; moduleDragging = null; draggingScrollbar = false; return true;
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
            return true;
        }
        return super.mouseScrolled(x, y, horizontal, vertical);
    }

    @Override public boolean mouseClicked(double x, double y, int button) {
        if (settingsOpen && editingId == null && moduleSettingsPage != null) {
            boolean[] handled = {false};
            try { invokePageInteraction(() -> handled[0] = moduleSettingsPage.mousePressed(button)); }
            catch (RuntimeException failure) { settingFailure("Could not save mouse binding", failure); return true; }
            if (handled[0]) return true;
        }
        if (button != GLFW.GLFW_MOUSE_BUTTON_LEFT || layout == null) return false;
        if (!settingsOpen && MODULE_CATALOG.contains(layout.transform().logicalX(x), layout.transform().logicalY(y))) {
            RenderHudClient.instance().openSettingsCatalog(this); return true;
        }
        if (settingsOpen) return settingsClicked(x, y);
        Hit hit = layout.hitTest(x, y, query, category, fpsEnabled(), true,
                implementedModuleIds(), localHudEnabled(), cardsScroll);
        searchField.setFocused(hit.target() == Target.SEARCH);
        switch (hit.target()) {
            case CLOSE -> close();
            case SETTINGS_TAB -> openFpsSettings();
            case FPS_SETTINGS -> openFpsSettings();
            case CARD_SETTINGS -> routeModuleSettings(hit.modId());
            case EDIT_HUD -> openHudEditor.run();
            case CATEGORY -> { category = hit.category(); notice = null; cardsScroll = 0; }
            case VIEW_MODE -> { view = view == View.CARDS ? View.COMPACT : View.CARDS; cardsScroll = 0; rebuildLayout(); }
            case FPS_TOGGLE -> toggleFps();
            case CARD_TOGGLE -> toggleModule(hit.modId());
            case SEARCH -> {
                double local = layout.transform().logicalX(x) - layout.search().x() - 16;
                int cursor = searchStart;
                while (cursor < query.length() && textWidth(Face.SEARCH, query.substring(searchStart, cursor + 1)) < local) cursor++;
                searchField.setCursor(cursor, hasShiftDown());
            }
            case SORT_MODE -> notice = "Installed modules are sorted alphabetically.";
            default -> { return hit.target() != Target.NONE; }
        }
        return true;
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
        } catch (RuntimeException failure) {
            LOGGER.error("Cannot change or save {} module toggle", id, failure);
            notice = "Could not save " + id + ". Open its settings to retry.";
        }
    }

    @Override public boolean keyPressed(int key, int scanCode, int modifiers) {
        if (editingId != null) {
            if (key == GLFW.GLFW_KEY_ESCAPE) { editingId = null; valueField.setFocused(false); return true; }
            if (key == GLFW.GLFW_KEY_ENTER || key == GLFW.GLFW_KEY_KP_ENTER || key == GLFW.GLFW_KEY_TAB) {
                commitValue(); return true;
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
        if ((key == GLFW.GLFW_KEY_F && hasControlDown()) || key == GLFW.GLFW_KEY_TAB) {
            searchField.setFocused(true);
            return true;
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
        searchField.setFocused(true);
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
