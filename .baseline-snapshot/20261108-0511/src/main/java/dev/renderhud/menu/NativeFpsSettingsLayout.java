package dev.renderhud.menu;

import dev.renderhud.core.HudSettings;
import dev.renderhud.menu.ModBrowserLayout.Rect;
import dev.renderhud.menu.ModBrowserLayout.Transform;
import dev.renderhud.menu.NativeFpsSettings.Kind;
import dev.renderhud.menu.NativeFpsSettings.Option;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.function.ToDoubleFunction;

/** Minecraft-independent, source-derived native FPS settings geometry and clipped hit testing. */
public final class NativeFpsSettingsLayout {
    public enum Target {
        NONE, BACK, SEARCH, RESET_ALL, RESET_POSITION, OPTION, RESET_OPTION, VALUE, SLIDER,
        COLOR_SV, COLOR_HUE, COLOR_ALPHA, EXPAND_GROUP, COLOR_PRESET
    }

    public record Hit(Target target, String id, int index) {
        public Hit(Target target, String id) { this(target, id, -1); }
        public Hit(Target target) { this(target, null); }
    }

    /** Scrolled 14-high headers; toggles have no value/reset, closed colors have no expanded area. */
    public record Row(Option option, Rect bounds, Rect control, Rect value, Rect reset, Rect expanded) {}

    /** Full allocated bounds, the half-width source header, and painted body (null when collapsed). */
    public record Group(String id, Rect bounds, Rect header, Rect body, boolean expanded) {}

    public record Section(String label, Rect bounds) {}

    private static final double ROW_HEIGHT = 14;
    private static final double SECTION_HEIGHT = 12;
    // CRIHCRIRROOHHOHCCHOCIICHHIRRHR#getHeight: 80 total, not 80 extra after the header.
    private static final double COLOR_EXTRA_HEIGHT = 66;
    private static final double ROW_WIDTH = ModBrowserLayout.CONTENT.width() - 30;

    private final Transform transform;
    private final Rect back;
    private final Rect search;
    private final Rect resetAll;
    private final Rect resetPosition;
    private final Rect viewport;
    private final Rect scrollbar;
    private final Rect thumb;
    private final List<Row> rows;
    private final List<Group> groups;
    private final List<Section> sections;
    private final double scroll;
    private final double maxScroll;

    public NativeFpsSettingsLayout(Transform transform, String query, String expandedColor, double requestedScroll) {
        this(transform, query, expandedColor, requestedScroll, new HudSettings(), Set.of(),
                text -> text.length() * 3.5);
    }

    /** labelWidth measures logical text widths; the old overload uses an approximate fallback. */
    public NativeFpsSettingsLayout(Transform transform, String query, String expandedColor, double requestedScroll,
                                   HudSettings settings, Set<String> expandedGroups,
                                   ToDoubleFunction<String> labelWidth) {
        this.transform = Objects.requireNonNull(transform);
        Objects.requireNonNull(settings);
        Objects.requireNonNull(expandedGroups);
        Objects.requireNonNull(labelWidth);
        Rect panel = panel();
        back = new Rect(panel.x() + 4, panel.y() + 3, 21, 18);
        search = new Rect(panel.right() - 144, panel.y() + 6, 100, 14);
        resetAll = new Rect(panel.right() - 22, panel.y() + 6, 14, 14);
        resetPosition = new Rect(panel.right() - 40, panel.y() + 6, 14, 14);
        // Native header (25), single-line description (16), and two-unit gap.
        viewport = new Rect(panel.x(), panel.y() + 43, panel.width(), panel.height() - 56);
        scrollbar = new Rect(panel.right() - 6, viewport.y(), 4, viewport.height());

        String needle = ModBrowserLayout.normalizeQuery(query);
        Content content = new Content(settings, expandedColor, labelWidth);
        // FPS-specific CIOOHHCHIIHOOIIRRIIHHRCOICOIOC:27-28 adds reverseOrder before GENERAL.
        double offset = content.pack(filter(List.of(leaf("reverseOrder")), needle, false, expandedGroups),
                panel.x() + 15, viewport.y(), ROW_WIDTH, false);
        // General HUD source OHICCRROROHOORIOHHOIHIHHIRCOHC:289-314: two categories,
        // 14 supported option headers (including two boolean groups), not 18 flat local fields.
        // enabled/x/y/scale belong to the mod card/editor; their configuration metadata is retained.
        List<Entry> background = new ArrayList<>();
        // FPS uses the ANY width/height flags. Source :293 has no background guard for static width;
        // :294 hides static height with background off; :295-296 test only the corresponding static flag.
        background.add(leaf("staticBackgroundWidth"));
        if (settings.background) background.add(leaf("staticBackgroundHeight"));
        if (settings.staticBackgroundWidth) background.add(leaf("backgroundWidth"));
        if (settings.staticBackgroundHeight) background.add(leaf("backgroundHeight"));
        background.add(new Entry(NativeFpsSettings.option("border"), List.of(leaf("borderThickness")), true, false));
        List<Entry> general = new ArrayList<>();
        general.add(leaf("textShadow"));
        if (!settings.background) general.add(leaf("brackets"));
        general.add(new Entry(NativeFpsSettings.option("background"), List.copyOf(background), true, false));
        offset += content.section("GENERAL", general, needle, expandedGroups, viewport.y() + offset);

        List<Entry> colors = new ArrayList<>();
        colors.add(leaf("textColor"));
        if (!settings.background && settings.brackets) colors.add(leaf("bracketColor"));
        if (settings.background) colors.add(leaf("backgroundColor"));
        if (settings.background && settings.border) colors.add(leaf("borderColor"));
        offset += content.section("COLORS", colors, needle, expandedGroups, viewport.y() + offset);

        maxScroll = Math.max(0, offset - viewport.height());
        scroll = Double.isFinite(requestedScroll) ? Math.clamp(requestedScroll, 0, maxScroll) : 0;
        rows = content.rows.stream().map(row -> new Row(row.option(), shifted(row.bounds(), scroll),
                shifted(row.control(), scroll), shifted(row.value(), scroll), shifted(row.reset(), scroll),
                shifted(row.expanded(), scroll))).toList();
        groups = content.groups.stream().map(group -> new Group(group.id(), shifted(group.bounds(), scroll),
                shifted(group.header(), scroll), shifted(group.body(), scroll), group.expanded())).toList();
        sections = content.sections.stream().map(section -> new Section(section.label(),
                shifted(section.bounds(), scroll))).toList();

        double thumbHeight = maxScroll == 0 ? scrollbar.height()
                : Math.min(scrollbar.height(), Math.max(12, scrollbar.height() * viewport.height() / offset));
        double thumbOffset = maxScroll == 0 ? 0 : scroll / maxScroll * (scrollbar.height() - thumbHeight);
        thumb = new Rect(scrollbar.x(), scrollbar.y() + thumbOffset, scrollbar.width(), thumbHeight);
    }

    private record Entry(Option option, List<Entry> children, boolean group, boolean expanded) {
        boolean halfWidth() { return option.kind() == Kind.TOGGLE && !expanded; }
    }

    private static Entry leaf(String id) {
        return new Entry(NativeFpsSettings.option(id), List.of(), false, false);
    }

    private static boolean matches(Option option, String needle) {
        return ModBrowserLayout.normalizeQuery(option.id()).contains(needle)
                || ModBrowserLayout.normalizeQuery(option.label()).contains(needle);
    }

    /** Filter the already-visible tree, retaining ancestors and revealing matched descendants. */
    private static List<Entry> filter(List<Entry> entries, String needle, boolean ancestorMatches,
                                      Set<String> expandedGroups) {
        List<Entry> result = new ArrayList<>();
        for (Entry entry : entries) {
            boolean ownMatch = ancestorMatches || matches(entry.option(), needle);
            List<Entry> children = filter(entry.children(), needle, ownMatch, expandedGroups);
            if (!ownMatch && children.isEmpty()) continue;
            boolean expanded = entry.group() && (expandedGroups.contains(entry.option().id())
                    || !needle.isEmpty() && !children.isEmpty());
            result.add(new Entry(entry.option(), children, entry.group(), expanded));
        }
        return List.copyOf(result);
    }

    private static final class Content {
        private final HudSettings settings;
        private final String expandedColor;
        private final ToDoubleFunction<String> labelWidth;
        private final List<Row> rows = new ArrayList<>();
        private final List<Group> groups = new ArrayList<>();
        private final List<Section> sections = new ArrayList<>();

        private Content(HudSettings settings, String expandedColor, ToDoubleFunction<String> labelWidth) {
            this.settings = settings;
            this.expandedColor = expandedColor;
            this.labelWidth = labelWidth;
        }

        private double section(String label, List<Entry> entries, String needle, Set<String> expandedGroups, double y) {
            List<Entry> visible = filter(entries, needle,
                    ModBrowserLayout.normalizeQuery(label).contains(needle), expandedGroups);
            if (visible.isEmpty()) return 0;
            sections.add(new Section(label, new Rect(ModBrowserLayout.CONTENT.x(), y, ROW_WIDTH, SECTION_HEIGHT)));
            return SECTION_HEIGHT + pack(visible, ModBrowserLayout.CONTENT.x() + 15,
                    y + SECTION_HEIGHT, ROW_WIDTH, false);
        }

        private double height(Entry entry) {
            if (entry.group() && entry.expanded()) return packedHeight(entry.children()) + 21;
            return ROW_HEIGHT + (colorExpanded(entry.option()) ? COLOR_EXTRA_HEIGHT : 0);
        }

        private double packedHeight(List<Entry> entries) {
            double total = 0;
            double pending = 0;
            int column = 0;
            for (Entry entry : entries) {
                if (!entry.halfWidth() || column == 2) {
                    total += pending;
                    pending = 0;
                    column = 0;
                }
                if (entry.halfWidth()) {
                    pending = Math.max(pending, height(entry));
                    column++;
                } else total += height(entry);
            }
            return total + pending;
        }

        /** B/CRRRHII...:320-345 and W/OOCOIO...:147-182 share this half/full-width packing. */
        private double pack(List<Entry> entries, double x, double y, double width, boolean nested) {
            double offset = 0;
            double pending = 0;
            int column = 0;
            for (Entry entry : entries) {
                if (!entry.halfWidth() || column == 2) {
                    offset += pending;
                    pending = 0;
                    column = 0;
                }
                double allocatedWidth = (entry.halfWidth() ? width / 2 : width) - (nested ? 10 : 0);
                double rowX = x + column * width / 2 + (nested ? 4 : 0);
                place(entry, new Rect(rowX, y + offset, allocatedWidth, ROW_HEIGHT));
                if (entry.halfWidth()) {
                    pending = Math.max(pending, height(entry));
                    column++;
                } else offset += height(entry);
            }
            return offset + pending;
        }

        private void place(Entry entry, Rect allocation) {
            if (!entry.group()) {
                rows.add(createRow(entry.option(), allocation));
                return;
            }
            // W/RCORHCH...:58-84,91,119: children start at +4,+17, each width loses 10;
            // expanded allocation is childrenHeight + 21, painted body starts at +15.
            Rect header = new Rect(allocation.x(), allocation.y(),
                    entry.expanded() ? allocation.width() / 2 : allocation.width(), ROW_HEIGHT);
            Rect bounds = new Rect(allocation.x(), allocation.y(), allocation.width(), height(entry));
            Rect body = entry.expanded() ? new Rect(bounds.x(), bounds.y() + 15,
                    bounds.width() - 2, bounds.height() - 15) : null;
            groups.add(new Group(entry.option().id(), bounds, header, body, entry.expanded()));
            rows.add(new Row(entry.option(), header, new Rect(header.x(), header.y(), 32, ROW_HEIGHT),
                    null, null, null));
            if (entry.expanded()) pack(entry.children(), bounds.x(), bounds.y() + 17, bounds.width(), true);
        }

        private boolean colorExpanded(Option option) {
            return option.kind() == Kind.COLOR && option.id().equals(expandedColor);
        }

        private double measured(String text) {
            double width = labelWidth.applyAsDouble(text);
            return Double.isFinite(width) ? Math.max(0, width) : 0;
        }

        private Row createRow(Option option, Rect allocation) {
            if (option.kind() == Kind.TOGGLE) return new Row(option, allocation, allocation, null, null, null);
            if (option.kind() == Kind.COLOR) {
                return new Row(option, allocation,
                        new Rect(allocation.right() - 84, allocation.y() + 2, 10, 10),
                        new Rect(allocation.right() - 68, allocation.y() + 2.5, 45, 10),
                        new Rect(allocation.right() - 10, allocation.y(), 10, ROW_HEIGHT),
                        colorExpanded(option) ? new Rect(allocation.x(), allocation.bottom(),
                                allocation.width(), COLOR_EXTRA_HEIGHT) : null);
            }
            // W/IHIHRO...:106-134 deliberately stores a numeric parent width of w+8, while
            // label-dependent slider positioning and the 8x8 reset use the original allocation w.
            double w = allocation.width();
            Rect bounds = new Rect(allocation.x(), allocation.y(), w + 8, ROW_HEIGHT);
            double radius = ROW_HEIGHT / 3;
            // Leave positive center travel even if a supplied font metric is wider than the row.
            double label = Math.min(measured(option.label()), w - 25 - 8 - 2 * radius - 1);
            double sliderWidth = w - w / 3;
            double sliderX = allocation.x() + w / 3;
            if (sliderWidth > w - (label + 15)) {
                sliderWidth = w - (label + 15);
                sliderX = allocation.x() + label + 5;
            }
            // W/IROOIC...:34-35,186-191: inset parent by 4, then inset knob centers by 14/3.
            Rect control = new Rect(sliderX + 4 + radius, allocation.y(),
                    sliderWidth - 10 - 8 - 2 * radius, ROW_HEIGHT);
            String number = BigDecimal.valueOf(NativeFpsSettings.numberValue(settings, option.id()))
                    .stripTrailingZeros().toPlainString();
            double valueWidth = Math.clamp(measured(number) + 12, 16, 60);
            Rect value = new Rect(bounds.x() + bounds.width() / 3 - 4 - valueWidth,
                    bounds.y() + 1, valueWidth, 12);
            Rect reset = new Rect(allocation.right() - 9, allocation.y() + 3, 8, 8);
            return new Row(option, bounds, control, value, reset, null);
        }
    }

    private static Rect shifted(Rect rect, double scroll) {
        return rect == null ? null : new Rect(rect.x(), rect.y() - scroll, rect.width(), rect.height());
    }

    public Transform transform() { return transform; }
    public Rect panel() { return ModBrowserLayout.CONTENT; }
    public Rect back() { return back; }
    public Rect search() { return search; }
    public Rect resetAll() { return resetAll; }
    public Rect resetPosition() { return resetPosition; }
    public Rect viewport() { return viewport; }
    public Rect scrollbar() { return scrollbar; }
    public Rect thumb() { return thumb; }
    public List<Row> rows() { return rows; }
    public List<Group> groups() { return groups; }
    public List<Section> sections() { return sections; }
    public Optional<Row> row(String id) {
        return rows.stream().filter(row -> row.option().id().equals(id)).findFirst();
    }
    public double scroll() { return scroll; }
    public double maxScroll() { return maxScroll; }

    /** Header stays fixed; all body actions, including expanded pickers, share the viewport clip. */
    public Hit hitTest(double viewportX, double viewportY) {
        return hitTestLogical(transform.logicalX(viewportX), transform.logicalY(viewportY));
    }

    /** Hit-test coordinates that are already in the recovered logical layout. */
    public Hit hitTestLogical(double x, double y) {
        if (back.contains(x, y)) return new Hit(Target.BACK);
        if (search.contains(x, y)) return new Hit(Target.SEARCH);
        if (resetAll.contains(x, y)) return new Hit(Target.RESET_ALL);
        if (resetPosition.contains(x, y)) return new Hit(Target.RESET_POSITION);
        if (!viewport.contains(x, y)) return new Hit(Target.NONE);

        for (Row row : rows) {
            if (row.expanded() == null) continue;
            String id = row.option().id();
            if (saturation(row).contains(x, y)) return new Hit(Target.COLOR_SV, id);
            if (hue(row).contains(x, y)) return new Hit(Target.COLOR_HUE, id);
            if (alpha(row).contains(x, y)) return new Hit(Target.COLOR_ALPHA, id);
            List<Rect> presets = presets(row);
            for (int index = 0; index < presets.size(); index++) {
                if (presets.get(index).contains(x, y)) return new Hit(Target.COLOR_PRESET, id, index);
            }
        }
        for (Row row : rows) {
            String id = row.option().id();
            if (row.reset() != null && row.reset().contains(x, y)) return new Hit(Target.RESET_OPTION, id);
            if (row.value() != null && row.value().contains(x, y)) return new Hit(Target.VALUE, id);
            if (row.option().kind() == Kind.SLIDER && row.control().contains(x, y)) {
                return new Hit(Target.SLIDER, id);
            }
            if (row.option().kind() == Kind.TOGGLE && row.control().contains(x, y)
                    || row.option().kind() == Kind.COLOR && row.bounds().contains(x, y)) {
                return new Hit(Target.OPTION, id);
            }
        }
        for (Group group : groups) {
            if (group.header().contains(x, y)) return new Hit(Target.EXPAND_GROUP, group.id());
        }
        return new Hit(Target.NONE);
    }

    /** Returns null when the row has no expanded color picker. */
    public static Rect saturation(Row row) {
        return row.expanded() == null ? null : new Rect(row.bounds().x() + 119, row.bounds().y() + 15, 112, 58);
    }

    /** Returns null when the row has no expanded color picker. */
    public static Rect hue(Row row) {
        return row.expanded() == null ? null : new Rect(row.bounds().x() + 239, row.bounds().y() + 15, 7, 58);
    }

    /** Returns null when the row has no expanded color picker. */
    public static Rect alpha(Row row) {
        return row.expanded() == null ? null : new Rect(row.bounds().x() + 253, row.bounds().y() + 15, 7, 58);
    }

    /** Source creates exactly 12 presets (six rows, two columns), despite a 14-entry color constant.
     * The left 112-unit chroma controls are unsupported by the local ARGB model; their source space
     * is retained. Favorites/recent colors are not synthesized, so this is not a complete 1:1 picker.
     */
    public static List<Rect> presets(Row row) {
        if (row.expanded() == null) return List.of();
        List<Rect> presets = new ArrayList<>(12);
        for (int index = 0; index < 12; index++) {
            presets.add(new Rect(row.bounds().x() + 271.5 + 10 * (index % 2),
                    row.bounds().y() + 15 + 10 * (index / 2), 8, 8));
        }
        return List.copyOf(presets);
    }
}
