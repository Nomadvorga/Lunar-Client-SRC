package dev.renderhud.menu;

import dev.renderhud.menu.ModBrowserLayout.Rect;
import dev.renderhud.menu.ModBrowserLayout.Transform;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.function.ToDoubleFunction;

/** Lunar settings geometry for every installed non-FPS module page. */
public final class NativeModuleSettingsLayout {
    public enum Target {
        NONE, BACK, SEARCH, RESET_ALL, OPTION, RESET_OPTION, VALUE, SLIDER, EXPAND_GROUP, ACTION,
        CHOICE_PREVIOUS, CHOICE_NEXT,
        COLOR_SV, COLOR_HUE, COLOR_ALPHA, COLOR_PRESET
    }

    public record Hit(Target target, String id, int index) {
        public Hit(Target target) { this(target, null, -1); }
        public Hit(Target target, String id) { this(target, id, -1); }
    }

    public record Row(NativeModuleSettings.Option option, Rect bounds, Rect control, Rect value,
                      Rect reset, Rect expanded) {
        public Rect choicePrevious() { return NativeModuleSettingsLayout.choicePrevious(this); }
        public Rect choiceNext() { return NativeModuleSettingsLayout.choiceNext(this); }
    }

    public record Section(String label, Rect bounds) {}

    public record Group(String id, String label, Rect bounds, Rect header, Rect body, boolean expanded) {}

    /** Top-level groups with this id prefix render as Lunar category headers. */
    public static final String SECTION_PREFIX = "section:";
    private static final Set<String> SECTION_IDS = Set.of("GENERAL", "COLORS", "COLOR", "SETTINGS");
    private static final double ROW_HEIGHT = 14;
    private static final double SECTION_HEIGHT = 12;
    private static final double COLOR_EXTRA_HEIGHT = 66;
    private static final double ROW_WIDTH = ModBrowserLayout.CONTENT.width() - 30;

    private final Transform transform;
    private final NativeModuleSettings.Page page;
    private final Rect back;
    private final Rect search;
    private final Rect resetAll;
    private final Rect viewport;
    private final Rect scrollbar;
    private final Rect thumb;
    private final List<Row> rows;
    private final List<Section> sections;
    private final List<Group> groups;
    private final double scroll;
    private final double maxScroll;

    public NativeModuleSettingsLayout(Transform transform, NativeModuleSettings.Page page,
                                      String query, String expandedColor, double requestedScroll,
                                      ToDoubleFunction<String> labelWidth) {
        this(transform, page, query, expandedColor, requestedScroll, Set.of(), labelWidth);
    }

    public NativeModuleSettingsLayout(Transform transform, NativeModuleSettings.Page page,
                                      String query, String expandedColor, double requestedScroll,
                                      Set<String> expandedGroups, ToDoubleFunction<String> labelWidth) {
        this.transform = Objects.requireNonNull(transform, "transform");
        this.page = Objects.requireNonNull(page, "page");
        Objects.requireNonNull(labelWidth, "labelWidth");
        Objects.requireNonNull(expandedGroups, "expandedGroups");
        Rect panel = panel();
        back = new Rect(panel.x() + 4, panel.y() + 3, 21, 18);
        search = new Rect(panel.right() - 144, panel.y() + 6, 100, 14);
        resetAll = new Rect(panel.right() - 22, panel.y() + 6, 14, 14);
        viewport = new Rect(panel.x(), panel.y() + 43, panel.width(), panel.height() - 56);
        scrollbar = new Rect(panel.right() - 6, viewport.y(), 4, viewport.height());

        String needle = ModBrowserLayout.normalizeQuery(query);
        List<NativeModuleSettings.Node> sourceNodes = page.nodes();
        boolean structured = page.structured() || sourceNodes.stream().anyMatch(node -> node instanceof NativeModuleSettings.Group
                || node instanceof NativeModuleSettings.Action);
        List<NativeModuleSettings.Node> visible = filter(sourceNodes, page, needle, false);
        Content content = new Content(page, expandedColor, expandedGroups, !needle.isEmpty(), labelWidth);
        double y = viewport.y();
        if (structured) {
            y += content.pack(visible, panel.x() + 15, y, ROW_WIDTH, false, true);
        } else {
            List<NativeModuleSettings.Node> general = visible.stream()
                    .filter(node -> ((NativeModuleSettings.Item) node).option().kind() != NativeModuleSettings.Kind.COLOR).toList();
            List<NativeModuleSettings.Node> colors = visible.stream()
                    .filter(node -> ((NativeModuleSettings.Item) node).option().kind() == NativeModuleSettings.Kind.COLOR).toList();
            if (!general.isEmpty()) {
                content.sections.add(new Section("GENERAL", new Rect(panel.x(), y, ROW_WIDTH, SECTION_HEIGHT)));
                y += SECTION_HEIGHT;
                y += content.pack(general, panel.x() + 15, y, ROW_WIDTH, false, false);
            }
            if (!colors.isEmpty()) {
                content.sections.add(new Section("COLORS", new Rect(panel.x(), y, ROW_WIDTH, SECTION_HEIGHT)));
                y += SECTION_HEIGHT;
                y += content.pack(colors, panel.x() + 15, y, ROW_WIDTH, false, false);
            }
        }
        double contentHeight = y - viewport.y();
        maxScroll = Math.max(0, contentHeight - viewport.height());
        scroll = Double.isFinite(requestedScroll) ? Math.clamp(requestedScroll, 0, maxScroll) : 0;
        rows = content.rows.stream().map(row -> new Row(row.option(), shifted(row.bounds(), scroll),
                shifted(row.control(), scroll), shifted(row.value(), scroll), shifted(row.reset(), scroll),
                shifted(row.expanded(), scroll))).toList();
        sections = content.sections.stream().map(section -> new Section(section.label(), shifted(section.bounds(), scroll))).toList();
        groups = content.groups.stream().map(group -> new Group(group.id(), group.label(), shifted(group.bounds(), scroll),
                shifted(group.header(), scroll), shifted(group.body(), scroll), group.expanded())).toList();
        double thumbHeight = maxScroll == 0 ? scrollbar.height()
                : Math.min(scrollbar.height(), Math.max(12, scrollbar.height() * viewport.height() / contentHeight));
        double thumbOffset = maxScroll == 0 ? 0 : scroll / maxScroll * (scrollbar.height() - thumbHeight);
        thumb = new Rect(scrollbar.x(), scrollbar.y() + thumbOffset, scrollbar.width(), thumbHeight);
    }

    /** Search never reveals a hidden ancestor or descendant, even when its category matches. */
    private static List<NativeModuleSettings.Node> filter(List<NativeModuleSettings.Node> nodes,
                                                          NativeModuleSettings.Page page, String needle,
                                                          boolean ancestorMatches) {
        List<NativeModuleSettings.Node> result = new ArrayList<>();
        for (NativeModuleSettings.Node node : nodes) {
            if (!node.visible(page)) continue;
            boolean ownMatch = ancestorMatches || ModBrowserLayout.normalizeQuery(node.id()).contains(needle)
                    || ModBrowserLayout.normalizeQuery(node.label()).contains(needle);
            if (node instanceof NativeModuleSettings.Group group) {
                List<NativeModuleSettings.Node> children = filter(group.children(), page, needle, ownMatch);
                // Categories are structural: an empty category has no source widget to display.
                // Ordinary groups may still represent a meaningful expandable owner with no children.
                if ((!isSection(group) || !children.isEmpty()) && (ownMatch || !children.isEmpty())) {
                    result.add(new NativeModuleSettings.Group(group.id(), group.label(),
                            children, group.expandedByDefault(), group.visibleWhen()));
                }
            } else if (ownMatch) result.add(node);
        }
        return List.copyOf(result);
    }

    private static boolean isSection(NativeModuleSettings.Group group) {
        return SECTION_IDS.contains(group.id()) || group.id().startsWith(SECTION_PREFIX);
    }

    /** Measure and place the same filtered nodes; neither pass re-evaluates visibility. */
    private static final class Content {
        private final NativeModuleSettings.Page page;
        private final String expandedColor;
        private final Set<String> expandedGroups;
        private final boolean searching;
        private final ToDoubleFunction<String> labelWidth;
        private final List<Row> rows = new ArrayList<>();
        private final List<Section> sections = new ArrayList<>();
        private final List<Group> groups = new ArrayList<>();

        private Content(NativeModuleSettings.Page page, String expandedColor, Set<String> expandedGroups,
                        boolean searching, ToDoubleFunction<String> labelWidth) {
            this.page = page;
            this.expandedColor = expandedColor;
            this.expandedGroups = expandedGroups;
            this.searching = searching;
            this.labelWidth = labelWidth;
        }

        private boolean expanded(NativeModuleSettings.Group group) {
            return searching || !expandedGroups.contains("!" + group.id())
                    && (expandedGroups.contains(group.id()) || group.expandedByDefault());
        }

        private boolean half(NativeModuleSettings.Node node) {
            return node instanceof NativeModuleSettings.Item item
                    && item.option().kind() == NativeModuleSettings.Kind.TOGGLE;
        }

        private double height(NativeModuleSettings.Node node, boolean categories) {
            if (node instanceof NativeModuleSettings.Group group) {
                if (categories && isSection(group)) return SECTION_HEIGHT + packedHeight(group.children(), true);
                return expanded(group) ? 21 + packedHeight(group.children(), false) : ROW_HEIGHT;
            }
            return ROW_HEIGHT + (node instanceof NativeModuleSettings.Item item
                    && item.option().kind() == NativeModuleSettings.Kind.COLOR
                    && item.id().equals(expandedColor) ? COLOR_EXTRA_HEIGHT : 0);
        }

        private double packedHeight(List<NativeModuleSettings.Node> nodes, boolean categories) {
            double total = 0, pending = 0;
            int column = 0;
            for (NativeModuleSettings.Node node : nodes) {
                if (!half(node) || column == 2) {
                    total += pending;
                    pending = 0;
                    column = 0;
                }
                if (half(node)) {
                    pending = Math.max(pending, height(node, categories));
                    column++;
                } else total += height(node, categories);
            }
            return total + pending;
        }

        private double pack(List<NativeModuleSettings.Node> nodes, double x, double y, double width,
                            boolean nested, boolean categories) {
            double offset = 0, pending = 0;
            int column = 0;
            for (NativeModuleSettings.Node node : nodes) {
                if (!half(node) || column == 2) {
                    offset += pending;
                    pending = 0;
                    column = 0;
                }
                double height = height(node, categories);
                if (node instanceof NativeModuleSettings.Group group && categories && isSection(group)) {
                    sections.add(new Section(group.label(), new Rect(x - 15, y + offset, width, SECTION_HEIGHT)));
                    pack(group.children(), x, y + offset + SECTION_HEIGHT, width, nested, true);
                } else {
                    // W/OOCOIO...:171 and RCORHCH...:58-79: +4 X, +17 Y,
                    // -10 width for each expanded boolean group, +21 total overhead.
                    double rowWidth = Math.max(0, (half(node) ? width / 2 : width) - (nested ? 10 : 0));
                    Rect allocation = new Rect(x + column * width / 2 + (nested ? 4 : 0),
                            y + offset, rowWidth, ROW_HEIGHT);
                    if (node instanceof NativeModuleSettings.Group group) {
                        boolean expanded = expanded(group);
                        Rect bounds = new Rect(allocation.x(), allocation.y(), rowWidth, height);
                        Rect body = expanded ? new Rect(bounds.x(), bounds.y() + 15,
                                Math.max(0, rowWidth - 2), height - 15) : null;
                        groups.add(new Group(group.id(), group.label(), bounds, allocation, body, expanded));
                        if (expanded) pack(group.children(), bounds.x(), bounds.y() + 17, rowWidth, true, false);
                    } else {
                        NativeModuleSettings.Option option = node instanceof NativeModuleSettings.Item item
                                ? item.option() : NativeModuleSettings.Option.action(node.id(), node.label());
                        rows.add(createRow(option, allocation, page, expandedColor, labelWidth));
                    }
                }
                if (half(node)) {
                    pending = Math.max(pending, height);
                    column++;
                } else offset += height;
            }
            return offset + pending;
        }
    }

    private static Row createRow(NativeModuleSettings.Option option, Rect allocation,
                                 NativeModuleSettings.Page page, String expandedColor,
                                 ToDoubleFunction<String> labelWidth) {
        if (option.kind() == NativeModuleSettings.Kind.ACTION) {
            return new Row(option, allocation, allocation, null, null, null);
        }
        if (option.kind() == NativeModuleSettings.Kind.KEYBIND) {
            // W/CRHICOO...:99-103 and IHRRIHOR...:84-87: the label belongs to
            // the row; only the right-aligned key field is painted as a button.
            double fieldWidth = Math.min(70, Math.max(0, allocation.width() - 12));
            Rect control = new Rect(allocation.right() - fieldWidth - 12, allocation.y() + 2, fieldWidth, 12);
            return new Row(option, allocation, control, null,
                    new Rect(allocation.right() - 9, allocation.y() + 3, 8, 8), null);
        }
        if (option.kind() == NativeModuleSettings.Kind.TOGGLE) {
            return new Row(option, allocation, allocation, null, null, null);
        }
        if (option.kind() == NativeModuleSettings.Kind.COLOR) {
            return new Row(option, allocation,
                    new Rect(allocation.right() - 84, allocation.y() + 2, 10, 10),
                    new Rect(allocation.right() - 68, allocation.y() + 2.5, 45, 10),
                    new Rect(allocation.right() - 10, allocation.y(), 10, ROW_HEIGHT),
                    option.id().equals(expandedColor) ? new Rect(allocation.x(), allocation.bottom(),
                            allocation.width(), COLOR_EXTRA_HEIGHT) : null);
        }
        if (option.kind() == NativeModuleSettings.Kind.CHOICE) {
            // W/COCIOCR...:63-67: two 13-square arrow buttons, separate center
            // value and reset. The original arrow component is 2 * 4.5 + 4 wide.
            double selectorWidth = Math.min(115, allocation.width());
            double selectorX = allocation.right() - selectorWidth;
            double button = Math.min(13, selectorWidth / 3);
            double nextX = Math.max(selectorX + button, allocation.right() - 30);
            Rect control = new Rect(selectorX, allocation.y(), nextX + button - selectorX, 13);
            Rect value = new Rect(selectorX + button, allocation.y() + 1,
                    Math.max(0, nextX - selectorX - button), 12);
            return new Row(option, allocation, control, value,
                    new Rect(allocation.right() - 9, allocation.y() + 3, 8, 8), null);
        }
        if (option.kind() == NativeModuleSettings.Kind.TEXT || option.kind() == NativeModuleSettings.Kind.NUMBER) {
            double fieldWidth = Math.min(option.kind() == NativeModuleSettings.Kind.NUMBER ? 94 : 148,
                    Math.max(0, allocation.width() - 12));
            Rect field = new Rect(allocation.right() - fieldWidth - 12, allocation.y() + 1, fieldWidth, 12);
            return new Row(option, allocation, field, field,
                    new Rect(allocation.right() - 9, allocation.y() + 3, 8, 8), null);
        }
        double w = allocation.width();
        double radius = ROW_HEIGHT / 3;
        double label = Math.min(measured(labelWidth, option.label()), w - 25 - 8 - 2 * radius - 1);
        double sliderWidth = w - w / 3;
        double sliderX = allocation.x() + w / 3;
        if (sliderWidth > w - (label + 15)) {
            sliderWidth = w - (label + 15);
            sliderX = allocation.x() + label + 5;
        }
        Rect control = new Rect(sliderX + 4 + radius, allocation.y(),
                Math.max(1, sliderWidth - 10 - 8 - 2 * radius), ROW_HEIGHT);
        String shown = format(page.value(option.id()));
        double valueWidth = Math.clamp(measured(labelWidth, shown) + 12, 16, 60);
        Rect bounds = new Rect(allocation.x(), allocation.y(), w + 8, ROW_HEIGHT);
        Rect value = new Rect(bounds.x() + bounds.width() / 3 - 4 - valueWidth,
                bounds.y() + 1, valueWidth, 12);
        Rect reset = new Rect(allocation.right() - 9, allocation.y() + 3, 8, 8);
        return new Row(option, bounds, control, value, reset, null);
    }

    private static String format(Object value) {
        if (value instanceof Number number && Double.isFinite(number.doubleValue())) {
            return BigDecimal.valueOf(number.doubleValue()).stripTrailingZeros().toPlainString();
        }
        return String.valueOf(value);
    }

    private static double measured(ToDoubleFunction<String> labelWidth, String text) {
        double width = labelWidth.applyAsDouble(text);
        return Double.isFinite(width) ? Math.max(0, width) : 0;
    }

    private static Rect shifted(Rect rect, double scroll) {
        return rect == null ? null : new Rect(rect.x(), rect.y() - scroll, rect.width(), rect.height());
    }

    public Transform transform() { return transform; }
    public Rect panel() { return ModBrowserLayout.CONTENT; }
    public Rect back() { return back; }
    public Rect search() { return search; }
    public Rect resetAll() { return resetAll; }
    public Rect viewport() { return viewport; }
    public Rect scrollbar() { return scrollbar; }
    public Rect thumb() { return thumb; }
    public List<Row> rows() { return rows; }
    public List<Section> sections() { return sections; }
    public List<Group> groups() { return groups; }
    public Optional<Row> row(String id) { return rows.stream().filter(row -> row.option().id().equals(id)).findFirst(); }
    public double scroll() { return scroll; }
    public double maxScroll() { return maxScroll; }

    public Hit hitTest(double viewportX, double viewportY) {
        return hitTestLogical(transform.logicalX(viewportX), transform.logicalY(viewportY));
    }

    /** Hit-test coordinates that are already in the recovered logical layout. */
    public Hit hitTestLogical(double x, double y) {
        if (back.contains(x, y)) return new Hit(Target.BACK);
        if (search.contains(x, y)) return new Hit(Target.SEARCH);
        if (resetAll.contains(x, y)) return new Hit(Target.RESET_ALL);
        if (!viewport.contains(x, y)) return new Hit(Target.NONE);
        for (Group group : groups) {
            if (group.header().contains(x, y)) return new Hit(Target.EXPAND_GROUP, group.id());
        }
        for (Row row : rows) {
            if (row.expanded() == null) continue;
            String id = row.option().id();
            if (!page.enabled(id)) continue;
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
            if (!page.enabled(id)) continue;
            if (row.reset() != null && row.reset().contains(x, y)) {
                return new Hit(resettable(id) ? Target.RESET_OPTION : Target.NONE, id);
            }
            if (row.option().kind() == NativeModuleSettings.Kind.CHOICE) {
                if (choicePrevious(row).contains(x, y)) return new Hit(Target.CHOICE_PREVIOUS, id);
                if (choiceNext(row).contains(x, y)) return new Hit(Target.CHOICE_NEXT, id);
            }
            if (row.option().kind() == NativeModuleSettings.Kind.CHOICE && row.bounds().contains(x, y))
                return new Hit(Target.OPTION, id);
            if (row.value() != null && row.value().contains(x, y)) return new Hit(Target.VALUE, id);
            if ((row.option().kind() == NativeModuleSettings.Kind.TEXT || row.option().kind() == NativeModuleSettings.Kind.NUMBER)
                    && row.bounds().contains(x, y)) return new Hit(Target.VALUE, id);
            if (row.option().kind() == NativeModuleSettings.Kind.SLIDER && row.control().contains(x, y))
                return new Hit(Target.SLIDER, id);
            // Retain the shell's full-row drag affordance outside the separate numeric
            // editor and reset, while the track itself measures knob-center travel.
            if (row.option().kind() == NativeModuleSettings.Kind.SLIDER && row.bounds().contains(x, y))
                return new Hit(Target.SLIDER, id);
            if (row.option().kind() == NativeModuleSettings.Kind.TOGGLE && row.control().contains(x, y))
                return new Hit(Target.OPTION, id);
            if ((row.option().kind() == NativeModuleSettings.Kind.ACTION || row.option().kind() == NativeModuleSettings.Kind.KEYBIND)
                    && row.bounds().contains(x, y))
                return new Hit(Target.ACTION, id);
            if (row.option().kind() == NativeModuleSettings.Kind.COLOR && row.bounds().contains(x, y))
                return new Hit(Target.OPTION, id);
        }
        return new Hit(Target.NONE);
    }

    /** Whether a reset glyph is both available and different from the owner's current default. */
    public boolean resettable(String id) {
        if (!page.enabled(id) || !page.canReset(id)) return false;
        Object current = page.value(id), defaults = page.defaultValue(id);
        if (current instanceof Number left && defaults instanceof Number right) {
            try { return new BigDecimal(left.toString()).compareTo(new BigDecimal(right.toString())) != 0; }
            catch (NumberFormatException ignored) { /* Non-finite values still compare by identity/value. */ }
        }
        return !Objects.equals(current, defaults);
    }

    /** Source enum previous button; null for other kinds. Coordinates include scrolling. */
    public static Rect choicePrevious(Row row) {
        if (row.option().kind() != NativeModuleSettings.Kind.CHOICE) return null;
        return new Rect(row.control().x(), row.bounds().y(), Math.min(13, row.control().width() / 2), 13);
    }

    /** Source enum next button; null for other kinds. Coordinates include scrolling. */
    public static Rect choiceNext(Row row) {
        if (row.option().kind() != NativeModuleSettings.Kind.CHOICE) return null;
        double button = Math.min(13, row.control().width() / 2);
        return new Rect(row.control().right() - button, row.bounds().y(), button, 13);
    }

    public static Rect saturation(Row row) {
        return pickerRect(row, 119, 15, 112, 58);
    }

    public static Rect hue(Row row) {
        return pickerRect(row, 239, 15, 7, 58);
    }

    public static Rect alpha(Row row) {
        return pickerRect(row, 253, 15, 7, 58);
    }

    public static List<Rect> presets(Row row) {
        if (row.expanded() == null) return List.of();
        List<Rect> result = new ArrayList<>(12);
        for (int index = 0; index < 12; index++) {
            result.add(pickerRect(row, 271.5 + 10 * (index % 2), 15 + 10 * (index / 2), 8, 8));
        }
        return List.copyOf(result);
    }

    private static Rect pickerRect(Row row, double x, double y, double width, double height) {
        if (row.expanded() == null) return null;
        // Preserve the recovered picker offsets at native widths. Deep owner hierarchies
        // can be narrower than its 289.5-unit controls; fit those controls horizontally.
        double scale = Math.min(1, row.expanded().width() / 289.5);
        return new Rect(row.bounds().x() + x * scale, row.bounds().y() + y, width * scale, height);
    }
}
