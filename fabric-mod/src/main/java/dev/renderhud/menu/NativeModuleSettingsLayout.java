package dev.renderhud.menu;

import dev.renderhud.menu.ModBrowserLayout.Rect;
import dev.renderhud.menu.ModBrowserLayout.Transform;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.function.ToDoubleFunction;

/** Lunar settings geometry for every installed non-FPS module page. */
public final class NativeModuleSettingsLayout {
    public enum Target {
        NONE, BACK, SEARCH, RESET_ALL, OPTION, RESET_OPTION, VALUE, SLIDER, EXPAND_GROUP, ACTION,
        COLOR_SV, COLOR_HUE, COLOR_ALPHA, COLOR_PRESET
    }

    public record Hit(Target target, String id, int index) {
        public Hit(Target target) { this(target, null, -1); }
        public Hit(Target target, String id) { this(target, id, -1); }
    }

    public record Row(NativeModuleSettings.Option option, Rect bounds, Rect control, Rect value,
                      Rect reset, Rect expanded) {}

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
        Objects.requireNonNull(page, "page");
        Objects.requireNonNull(labelWidth, "labelWidth");
        Objects.requireNonNull(expandedGroups, "expandedGroups");
        Rect panel = panel();
        back = new Rect(panel.x() + 4, panel.y() + 3, 21, 18);
        search = new Rect(panel.right() - 144, panel.y() + 6, 100, 14);
        resetAll = new Rect(panel.right() - 22, panel.y() + 6, 14, 14);
        viewport = new Rect(panel.x(), panel.y() + 43, panel.width(), panel.height() - 56);
        scrollbar = new Rect(panel.right() - 6, viewport.y(), 4, viewport.height());

        String needle = ModBrowserLayout.normalizeQuery(query);
        Set<String> activeGroups = needle.isEmpty() ? expandedGroups : expandedGroups.stream()
                .filter(id -> !id.startsWith("!")).collect(java.util.stream.Collectors.toSet());
        List<NativeModuleSettings.Node> sourceNodes = page.nodes();
        boolean structured = page.structured() || sourceNodes.stream().anyMatch(node -> node instanceof NativeModuleSettings.Group
                || node instanceof NativeModuleSettings.Action);
        List<Row> rawRows = new ArrayList<>();
        List<Section> rawSections = new ArrayList<>();
        List<Group> rawGroups = new ArrayList<>();
        double y = viewport.y();
        if (structured) {
            List<NativeModuleSettings.Node> visible = filter(sourceNodes, page, needle);
            y += packNodes(visible, page, expandedColor, activeGroups, rawRows, rawGroups, rawSections,
                    y, labelWidth, false);
        } else {
            List<NativeModuleSettings.Option> visible = page.options().stream()
                    .filter(option -> matches(option, needle)).toList();
            List<NativeModuleSettings.Option> general = visible.stream()
                    .filter(option -> option.kind() != NativeModuleSettings.Kind.COLOR).toList();
            List<NativeModuleSettings.Option> colors = visible.stream()
                    .filter(option -> option.kind() == NativeModuleSettings.Kind.COLOR).toList();
            if (!general.isEmpty()) {
                rawSections.add(new Section("GENERAL", new Rect(ModBrowserLayout.CONTENT.x(), y, ROW_WIDTH, SECTION_HEIGHT)));
                y += SECTION_HEIGHT;
                y += pack(general, page, expandedColor, rawRows, y, labelWidth);
            }
            if (!colors.isEmpty()) {
                rawSections.add(new Section("COLORS", new Rect(ModBrowserLayout.CONTENT.x(), y, ROW_WIDTH, SECTION_HEIGHT)));
                y += SECTION_HEIGHT;
                y += pack(colors, page, expandedColor, rawRows, y, labelWidth);
            }
        }
        double contentHeight = y - viewport.y();
        maxScroll = Math.max(0, contentHeight - viewport.height());
        scroll = Double.isFinite(requestedScroll) ? Math.clamp(requestedScroll, 0, maxScroll) : 0;
        rows = rawRows.stream().map(row -> new Row(row.option(), shifted(row.bounds(), scroll),
                shifted(row.control(), scroll), shifted(row.value(), scroll), shifted(row.reset(), scroll),
                shifted(row.expanded(), scroll))).toList();
        sections = rawSections.stream().map(section -> new Section(section.label(), shifted(section.bounds(), scroll))).toList();
        groups = rawGroups.stream().map(group -> new Group(group.id(), group.label(), shifted(group.bounds(), scroll),
                shifted(group.header(), scroll), shifted(group.body(), scroll), group.expanded())).toList();
        double thumbHeight = maxScroll == 0 ? scrollbar.height()
                : Math.min(scrollbar.height(), Math.max(12, scrollbar.height() * viewport.height() / contentHeight));
        double thumbOffset = maxScroll == 0 ? 0 : scroll / maxScroll * (scrollbar.height() - thumbHeight);
        thumb = new Rect(scrollbar.x(), scrollbar.y() + thumbOffset, scrollbar.width(), thumbHeight);
    }

    private static boolean matches(NativeModuleSettings.Option option, String needle) {
        return ModBrowserLayout.normalizeQuery(option.id()).contains(needle)
                || ModBrowserLayout.normalizeQuery(option.label()).contains(needle);
    }

    private static List<NativeModuleSettings.Node> filter(List<NativeModuleSettings.Node> nodes,
                                                           NativeModuleSettings.Page page, String needle) {
        List<NativeModuleSettings.Node> result = new ArrayList<>();
        for (NativeModuleSettings.Node node : nodes) {
            if (!node.visible(page)) continue;
            boolean ownMatch = ModBrowserLayout.normalizeQuery(node.id()).contains(needle)
                    || ModBrowserLayout.normalizeQuery(node.label()).contains(needle);
            if (node instanceof NativeModuleSettings.Item item) {
                if (needle.isEmpty() || ownMatch || matches(item.option(), needle)) result.add(node);
            } else if (node instanceof NativeModuleSettings.Action) {
                if (needle.isEmpty() || ownMatch) result.add(node);
            } else if (node instanceof NativeModuleSettings.Group group) {
                List<NativeModuleSettings.Node> children = filter(group.children(), page, needle);
                if (needle.isEmpty() || ownMatch || !children.isEmpty()) {
                    result.add(new NativeModuleSettings.Group(group.id(), group.label(),
                            ownMatch ? filter(group.children(), page, "") : children,
                            !needle.isEmpty() || group.expandedByDefault(), group.visibleWhen()));
                }
            }
        }
        return List.copyOf(result);
    }

    private static double packNodes(List<NativeModuleSettings.Node> nodes, NativeModuleSettings.Page page,
                                    String expandedColor, Set<String> expandedGroups, List<Row> rows,
                                    List<Group> groups, List<Section> sections, double y,
                                    ToDoubleFunction<String> labelWidth, boolean nested) {
        double offset = 0;
        double pending = 0;
        int column = 0;
        for (NativeModuleSettings.Node node : nodes) {
            if (node instanceof NativeModuleSettings.Group group && !nested
                    && (SECTION_IDS.contains(group.id()) || group.id().startsWith(SECTION_PREFIX))) {
                offset += pending;
                pending = 0;
                column = 0;
                double sectionY = y + offset;
                sections.add(new Section(group.label(), new Rect(ModBrowserLayout.CONTENT.x(), sectionY,
                        ROW_WIDTH, SECTION_HEIGHT)));
                offset += SECTION_HEIGHT;
                offset += packNodes(group.children(), page, expandedColor, expandedGroups, rows, groups, sections,
                        y + offset, labelWidth, nested);
                continue;
            }
            if (node instanceof NativeModuleSettings.Group group) {
                offset += pending;
                pending = 0;
                column = 0;
                double width = ROW_WIDTH - (nested ? 10 : 0);
                Rect bounds = new Rect(ModBrowserLayout.CONTENT.x() + (nested ? 4 : 0), y + offset,
                        width, groupHeight(group, page, expandedColor, expandedGroups, labelWidth));
                Rect header = new Rect(bounds.x(), bounds.y(), bounds.width(), ROW_HEIGHT);
                 boolean expanded = expanded(group, expandedGroups);
                Rect body = expanded ? new Rect(bounds.x(), bounds.y() + 15, bounds.width() - 2, bounds.height() - 15) : null;
                groups.add(new Group(group.id(), group.label(), bounds, header, body, expanded));
                if (expanded) offset += 21 + packNodes(group.children(), page, expandedColor, expandedGroups,
                        rows, groups, sections, y + offset + 17, labelWidth, true);
                else offset += ROW_HEIGHT;
                continue;
            }
            NativeModuleSettings.Option option = node instanceof NativeModuleSettings.Item item
                    ? item.option() : NativeModuleSettings.Option.action(node.id(), node.label());
            boolean half = option.kind() == NativeModuleSettings.Kind.TOGGLE;
            if (!half || column == 2) {
                offset += pending;
                pending = 0;
                column = 0;
            }
            double width = (half ? ROW_WIDTH / 2 : ROW_WIDTH) - (nested ? 10 : 0);
            double x = ModBrowserLayout.CONTENT.x() + column * ROW_WIDTH / 2 + (nested ? 4 : 0);
            Rect allocation = new Rect(x, y + offset, width, ROW_HEIGHT);
            rows.add(createRow(option, allocation, page, expandedColor, labelWidth));
            double height = ROW_HEIGHT + (option.kind() == NativeModuleSettings.Kind.COLOR
                    && option.id().equals(expandedColor) ? COLOR_EXTRA_HEIGHT : 0);
            if (half) {
                pending = Math.max(pending, height);
                column++;
            } else offset += height;
        }
        return offset + pending;
    }

    private static double groupHeight(NativeModuleSettings.Group group, NativeModuleSettings.Page page,
                                      String expandedColor, Set<String> expandedGroups,
                                      ToDoubleFunction<String> labelWidth) {
        if (!expanded(group, expandedGroups)) return ROW_HEIGHT;
        double height = packHeight(filter(group.children(), page, ""), page, expandedColor, expandedGroups, labelWidth);
        return 21 + height;
    }

    private static double packHeight(List<NativeModuleSettings.Node> nodes, NativeModuleSettings.Page page,
                                     String expandedColor, Set<String> expandedGroups,
                                     ToDoubleFunction<String> labelWidth) {
        double total = 0, pending = 0;
        int column = 0;
        for (NativeModuleSettings.Node node : nodes) {
            if (node instanceof NativeModuleSettings.Group group) {
                total += pending; pending = 0; column = 0;
                total += groupHeight(group, page, expandedColor, expandedGroups, labelWidth);
                continue;
            }
            NativeModuleSettings.Option option = node instanceof NativeModuleSettings.Item item
                    ? item.option() : NativeModuleSettings.Option.action(node.id(), node.label());
            boolean half = option.kind() == NativeModuleSettings.Kind.TOGGLE;
            double height = ROW_HEIGHT + (option.kind() == NativeModuleSettings.Kind.COLOR
                    && option.id().equals(expandedColor) ? COLOR_EXTRA_HEIGHT : 0);
            if (half) { pending = Math.max(pending, height); column++; if (column == 2) { total += pending; pending = 0; column = 0; } }
            else { total += pending + height; pending = 0; column = 0; }
        }
        return total + pending;
    }

    private static double pack(List<NativeModuleSettings.Option> options, NativeModuleSettings.Page page,
                               String expandedColor, List<Row> rows, double y,
                               ToDoubleFunction<String> labelWidth) {
        double offset = 0;
        double pending = 0;
        int column = 0;
        for (NativeModuleSettings.Option option : options) {
            boolean half = option.kind() == NativeModuleSettings.Kind.TOGGLE;
            if (!half || column == 2) {
                offset += pending;
                pending = 0;
                column = 0;
            }
            double width = (half ? ROW_WIDTH / 2 : ROW_WIDTH);
            double x = ModBrowserLayout.CONTENT.x() + 15 + column * ROW_WIDTH / 2;
            Rect allocation = new Rect(x, y + offset, width, ROW_HEIGHT);
            rows.add(createRow(option, allocation, page, expandedColor, labelWidth));
            double height = ROW_HEIGHT + (option.kind() == NativeModuleSettings.Kind.COLOR
                    && option.id().equals(expandedColor) ? COLOR_EXTRA_HEIGHT : 0);
            if (half) {
                pending = Math.max(pending, height);
                column++;
            } else {
                offset += height;
            }
        }
        return offset + pending;
    }

    private static Row createRow(NativeModuleSettings.Option option, Rect allocation,
                                 NativeModuleSettings.Page page, String expandedColor,
                                 ToDoubleFunction<String> labelWidth) {
        if (option.kind() == NativeModuleSettings.Kind.ACTION || option.kind() == NativeModuleSettings.Kind.KEYBIND) {
            return new Row(option, allocation, allocation, null, null, null);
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
        if (option.kind() == NativeModuleSettings.Kind.TEXT || option.kind() == NativeModuleSettings.Kind.NUMBER
                || option.kind() == NativeModuleSettings.Kind.CHOICE) {
            double fieldWidth = option.kind() == NativeModuleSettings.Kind.NUMBER ? 94 : 148;
            Rect field = new Rect(allocation.right() - fieldWidth - 12, allocation.y() + 1, fieldWidth, 12);
            return new Row(option, allocation, field, field,
                    new Rect(allocation.right() - 9, allocation.y() + 3, 8, 8), null);
        }
        double w = allocation.width();
        double measured = Math.max(0, labelWidth.applyAsDouble(option.label()));
        double label = Math.min(measured, w - 25 - 8 - 6 - 1);
        double sliderWidth = w - w / 3;
        double sliderX = allocation.x() + w / 3;
        if (sliderWidth > w - (label + 15)) {
            sliderWidth = w - (label + 15);
            sliderX = allocation.x() + label + 5;
        }
        Rect control = new Rect(sliderX + 4 + 2, allocation.y(),
                Math.max(8, sliderWidth - 10 - 8 - 6), ROW_HEIGHT);
        String shown = format(page.value(option.id()));
        double valueWidth = Math.clamp(labelWidth.applyAsDouble(shown) + 12, 16, 60);
        Rect bounds = new Rect(allocation.x(), allocation.y(), w + 8, ROW_HEIGHT);
        Rect value = new Rect(bounds.x() + bounds.width() / 3 - 4 - valueWidth,
                bounds.y() + 1, valueWidth, 12);
        Rect reset = new Rect(allocation.right() - 9, allocation.y() + 3, 8, 8);
        return new Row(option, bounds, control, value, reset, null);
    }

    private static String format(Object value) {
        if (value instanceof Number number) {
            return BigDecimal.valueOf(number.doubleValue()).stripTrailingZeros().toPlainString();
        }
        return String.valueOf(value);
    }

    private static boolean expanded(NativeModuleSettings.Group group, Set<String> groups) {
        return !groups.contains("!" + group.id()) && (groups.contains(group.id()) || group.expandedByDefault());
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
            if (saturation(row).contains(x, y)) return new Hit(Target.COLOR_SV, id);
            if (hue(row).contains(x, y)) return new Hit(Target.COLOR_HUE, id);
            if (alpha(row).contains(x, y)) return new Hit(Target.COLOR_ALPHA, id);
            for (int index = 0; index < presets(row).size(); index++) {
                if (presets(row).get(index).contains(x, y)) return new Hit(Target.COLOR_PRESET, id, index);
            }
        }
        for (Row row : rows) {
            String id = row.option().id();
            if (row.reset() != null && row.reset().contains(x, y)) return new Hit(Target.RESET_OPTION, id);
            if (row.option().kind() == NativeModuleSettings.Kind.CHOICE && row.bounds().contains(x, y))
                return new Hit(Target.OPTION, id);
            if (row.value() != null && row.value().contains(x, y)) return new Hit(Target.VALUE, id);
            if ((row.option().kind() == NativeModuleSettings.Kind.TEXT || row.option().kind() == NativeModuleSettings.Kind.NUMBER)
                    && row.bounds().contains(x, y)) return new Hit(Target.VALUE, id);
            if (row.option().kind() == NativeModuleSettings.Kind.SLIDER && row.control().contains(x, y))
                return new Hit(Target.SLIDER, id);
            // The native value control is visually wider than the slider track.  Keep the
            // complete row interactive, as Lunar does, so clicking the label/value area
            // still moves the slider instead of becoming a dead click.
            if (row.option().kind() == NativeModuleSettings.Kind.SLIDER && row.bounds().contains(x, y))
                return new Hit(Target.SLIDER, id);
            if (row.option().kind() == NativeModuleSettings.Kind.TOGGLE && row.control().contains(x, y))
                return new Hit(Target.OPTION, id);
            if ((row.option().kind() == NativeModuleSettings.Kind.ACTION || row.option().kind() == NativeModuleSettings.Kind.KEYBIND)
                    && row.bounds().contains(x, y))
                return new Hit(Target.ACTION, id);
            if (row.option().kind() == NativeModuleSettings.Kind.CHOICE && row.bounds().contains(x, y))
                return new Hit(Target.OPTION, id);
            if (row.option().kind() == NativeModuleSettings.Kind.COLOR && row.bounds().contains(x, y))
                return new Hit(Target.OPTION, id);
        }
        return new Hit(Target.NONE);
    }

    public static Rect saturation(Row row) {
        return row.expanded() == null ? null : new Rect(row.bounds().x() + 119, row.bounds().y() + 15, 112, 58);
    }

    public static Rect hue(Row row) {
        return row.expanded() == null ? null : new Rect(row.bounds().x() + 239, row.bounds().y() + 15, 7, 58);
    }

    public static Rect alpha(Row row) {
        return row.expanded() == null ? null : new Rect(row.bounds().x() + 253, row.bounds().y() + 15, 7, 58);
    }

    public static List<Rect> presets(Row row) {
        if (row.expanded() == null) return List.of();
        List<Rect> result = new ArrayList<>(12);
        for (int index = 0; index < 12; index++) {
            result.add(new Rect(row.bounds().x() + 271.5 + 10 * (index % 2),
                    row.bounds().y() + 15 + 10 * (index / 2), 8, 8));
        }
        return List.copyOf(result);
    }
}
