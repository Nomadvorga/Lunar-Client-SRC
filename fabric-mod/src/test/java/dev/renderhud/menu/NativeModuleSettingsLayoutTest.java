package dev.renderhud.menu;

import org.junit.jupiter.api.Test;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class NativeModuleSettingsLayoutTest {
    @Test
    void everyModulePageUsesTheSameLunarRowsSectionsAndControls() {
        var page = page(List.of(
                NativeModuleSettings.Option.toggle("enabled", "Enabled"),
                NativeModuleSettings.Option.slider("scale", "Scale", .25, 5, .05),
                NativeModuleSettings.Option.choice("style", "Style", List.of("NORMAL", "COMPACT")),
                NativeModuleSettings.Option.color("textColor", "Text Color")));
        var transform = new ModBrowserLayout(960, 540, 2, ModBrowserLayout.View.CARDS,
                text -> text.length() * 3).transform();
        var layout = new NativeModuleSettingsLayout(transform, page, "", "textColor", 0,
                text -> text.length() * 3);

        assertEquals(4, layout.rows().size());
        assertEquals(List.of("GENERAL", "COLORS"), layout.sections().stream().map(NativeModuleSettingsLayout.Section::label).toList());
        assertTrue(layout.row("enabled").orElseThrow().control().width() > 0);
        assertTrue(layout.row("textColor").orElseThrow().expanded() != null);
        assertEquals(NativeModuleSettingsLayout.Target.OPTION,
                layout.hitTest(layout.transform().toViewport(layout.row("enabled").orElseThrow().control()).x() + 2,
                        layout.transform().toViewport(layout.row("enabled").orElseThrow().control()).y() + 2).target());
    }

    @Test
    void searchAndScrollRemainClippedToTheFixedLunarViewport() {
        var options = java.util.stream.IntStream.range(0, 32)
                .mapToObj(i -> NativeModuleSettings.Option.slider("value" + i, "Value " + i, 0, 100, 1))
                .toList();
        var page = page(options);
        var transform = new ModBrowserLayout(960, 540, 2, ModBrowserLayout.View.CARDS,
                text -> text.length() * 3).transform();
        var layout = new NativeModuleSettingsLayout(transform, page, "value31", null, 1000,
                text -> text.length() * 3);

        assertEquals(1, layout.rows().size());
        assertEquals("value31", layout.rows().getFirst().option().id());
        assertEquals(layout.maxScroll(), layout.scroll());
        assertTrue(layout.hitTest(0, 0).target() == NativeModuleSettingsLayout.Target.BACK
                || layout.hitTest(0, 0).target() == NativeModuleSettingsLayout.Target.NONE);
    }

    @Test
    void structuredGroupsExposeHeadersNestedRowsAndActions() {
        var enabled = NativeModuleSettings.Option.toggle("enabled", "Enabled");
        var action = NativeModuleSettings.Option.action("copy", "Copy Coordinates");
        var nested = new NativeModuleSettings.Group("settings", "SETTINGS", List.of(
                new NativeModuleSettings.Item(enabled),
                new NativeModuleSettings.Action("copy", "Copy Coordinates")), false);
        var group = new NativeModuleSettings.Group("GENERAL", "GENERAL", List.of(nested), false);
        var page = page(List.of(enabled, action), List.of(group));
        var transform = new ModBrowserLayout(960, 540, 2, ModBrowserLayout.View.CARDS,
                text -> text.length() * 3).transform();
        var layout = new NativeModuleSettingsLayout(transform, page, "", null, 0,
                java.util.Set.of("settings"), text -> text.length() * 3);

        assertEquals(List.of("GENERAL"), layout.sections().stream()
                .map(NativeModuleSettingsLayout.Section::label).toList());
        assertEquals(1, layout.groups().size());
        assertTrue(layout.groups().getFirst().expanded());
        assertEquals(NativeModuleSettingsLayout.Target.EXPAND_GROUP,
                layout.hitTest(transform.toViewport(layout.groups().getFirst().header()).x() + 1,
                        transform.toViewport(layout.groups().getFirst().header()).y() + 1).target());
        assertEquals(NativeModuleSettingsLayout.Target.ACTION,
                layout.hitTest(transform.toViewport(layout.row("copy").orElseThrow().bounds()).x() + 1,
                        transform.toViewport(layout.row("copy").orElseThrow().bounds()).y() + 1).target());
    }

    @Test
    void controlsRemainClickableAcrossViewportAndLogicalCoordinateInputs() {
        var page = page(List.of(
                NativeModuleSettings.Option.toggle("enabled", "Enabled"),
                NativeModuleSettings.Option.slider("scale", "Scale", 0, 10, 1),
                NativeModuleSettings.Option.choice("position", "Position", List.of("LEFT", "RIGHT"))));
        var transform = new ModBrowserLayout(960, 540, 2, ModBrowserLayout.View.CARDS,
                text -> text.length() * 3).transform();
        var layout = new NativeModuleSettingsLayout(transform, page, "", null, 0,
                text -> text.length() * 3);

        var toggle = layout.row("enabled").orElseThrow();
        var slider = layout.row("scale").orElseThrow();
        var choice = layout.row("position").orElseThrow();
        var toggleViewport = transform.toViewport(toggle.control());
        var choiceViewport = transform.toViewport(choice.bounds());

        assertEquals(NativeModuleSettingsLayout.Target.OPTION,
                layout.hitTest(toggleViewport.x() + toggleViewport.width() / 2,
                        toggleViewport.y() + toggleViewport.height() / 2).target());
        assertEquals(NativeModuleSettingsLayout.Target.OPTION,
                layout.hitTestLogical(toggle.control().x() + 1, toggle.control().y() + 1).target());
        assertEquals(NativeModuleSettingsLayout.Target.SLIDER,
                layout.hitTestLogical(slider.bounds().x() + 1, slider.bounds().y() + 1).target());
        assertEquals(NativeModuleSettingsLayout.Target.OPTION,
                layout.hitTest(choiceViewport.x() + 1, choiceViewport.y() + 1).target());
    }

    @Test
    void typedNumbersAndChoicesHaveSeparateInputSemantics() {
        var page = page(List.of(NativeModuleSettings.Option.number("timeout", "Timeout"),
                NativeModuleSettings.Option.choice("style", "Style", List.of("Skyblock Only", "Never")),
                NativeModuleSettings.Option.keybind("key", "Open key")));
        var transform = new ModBrowserLayout(960, 540, 2, ModBrowserLayout.View.CARDS,
                text -> text.length() * 3).transform();
        var layout = new NativeModuleSettingsLayout(transform, page, "", null, 0, text -> text.length() * 3);
        var number = layout.row("timeout").orElseThrow().value();
        var choice = layout.row("style").orElseThrow().value();
        var key = layout.row("key").orElseThrow().control();
        assertEquals(NativeModuleSettingsLayout.Target.VALUE, layout.hitTestLogical(number.x() + 1, number.y() + 1).target());
        assertEquals(NativeModuleSettingsLayout.Target.OPTION, layout.hitTestLogical(choice.x() + 1, choice.y() + 1).target());
        assertEquals(NativeModuleSettingsLayout.Target.ACTION, layout.hitTestLogical(key.x() + 1, key.y() + 1).target());
    }

    @Test
    void searchOpensNestedMatchesAndDefaultExpandedGroupsCanCollapse() {
        var color = NativeModuleSettings.Option.color("child.highlightColor", "Highlight Color");
        var child = new NativeModuleSettings.Group("child", "Search", List.of(new NativeModuleSettings.Item(color)), true);
        var page = page(List.of(color), List.of(child));
        var transform = new ModBrowserLayout(960, 540, 2, ModBrowserLayout.View.CARDS,
                text -> text.length() * 3).transform();
        var collapsed = new NativeModuleSettingsLayout(transform, page, "", null, 0,
                java.util.Set.of("!child"), text -> text.length() * 3);
        assertTrue(collapsed.rows().isEmpty());
        var searched = new NativeModuleSettingsLayout(transform, page, "Highlight", null, 0,
                java.util.Set.of("!child"), text -> text.length() * 3);
        assertEquals("child.highlightColor", searched.rows().getFirst().option().id());
        var parentSearch = new NativeModuleSettingsLayout(transform, page, "Search", null, 0,
                text -> text.length() * 3);
        assertEquals(1, parentSearch.rows().size());
    }

    @Test
    void nestedGroupsKeepTheirOwnOriginsAndDoNotOverlapFollowingControls() {
        var color = NativeModuleSettings.Option.color("ink", "Ink");
        var after = NativeModuleSettings.Option.action("after", "Apply");
        var inner = new NativeModuleSettings.Group("inner", "Inner", List.of(new NativeModuleSettings.Item(color)), true);
        var middle = new NativeModuleSettings.Group("middle", "Middle", List.of(inner), true);
        var outer = new NativeModuleSettings.Group("outer", "Outer", List.of(middle), true);
        var layout = layout(page(List.of(color, after), List.of(outer, new NativeModuleSettings.Item(after))),
                "", "ink", 0, Set.of());
        var groups = layout.groups();
        var picker = layout.row("ink").orElseThrow();
        assertEquals(125, groups.get(0).bounds().x());
        assertEquals(129, groups.get(1).bounds().x());
        assertEquals(133, groups.get(2).bounds().x());
        assertEquals(137, picker.bounds().x());
        assertEquals(317, picker.bounds().width());
        for (var group : groups) {
            assertTrue(group.body().x() <= picker.bounds().x());
            assertTrue(group.body().right() >= picker.bounds().right());
            assertTrue(group.body().bottom() >= picker.expanded().bottom());
        }
        assertEquals(groups.getFirst().bounds().bottom(), layout.row("after").orElseThrow().bounds().y());
        assertEquals(picker.bounds().y(), groups.getLast().bounds().y() + 17);
        var lastPreset = NativeModuleSettingsLayout.presets(picker).getLast();
        assertEquals(new NativeModuleSettingsLayout.Hit(NativeModuleSettingsLayout.Target.COLOR_PRESET, "ink", 11),
                layout.hitTestLogical(lastPreset.x() + 1, lastPreset.y() + 1));
    }

    @Test
    void searchingAGroupOpensEveryDescendantWithoutChangingCollapsedState() {
        var option = NativeModuleSettings.Option.text("name", "Name", 64);
        var child = new NativeModuleSettings.Group("child", "Editor", List.of(new NativeModuleSettings.Item(option)), false);
        var parent = new NativeModuleSettings.Group("parent", "Waypoints", List.of(child), false);
        var page = page(List.of(option), List.of(parent));
        var expanded = Set.of("!parent", "!child");
        var search = layout(page, "waypoints", null, 0, expanded);
        assertTrue(search.groups().stream().allMatch(NativeModuleSettingsLayout.Group::expanded));
        assertEquals(List.of("name"), search.rows().stream().map(row -> row.option().id()).toList());
        assertTrue(layout(page, "", null, 0, expanded).rows().isEmpty());
        assertEquals(Set.of("!parent", "!child"), expanded);
    }

    @Test
    void searchedGroupBoundsContainExactlyTheFilteredChildren() {
        var keep = NativeModuleSettings.Option.number("keep", "Keep");
        var omit = NativeModuleSettings.Option.number("omit", "Omit");
        var child = new NativeModuleSettings.Group("child", "Child", List.of(
                new NativeModuleSettings.Item(keep), new NativeModuleSettings.Item(omit)), false);
        var parent = new NativeModuleSettings.Group("parent", "Parent", List.of(child), false);
        var layout = layout(page(List.of(keep, omit), List.of(parent)), "keep", null, 0, Set.of());
        var row = layout.row("keep").orElseThrow();
        assertTrue(layout.row("omit").isEmpty());
        // Each expanded owner allocates four units below its last visible child.
        assertEquals(row.bounds().bottom() + 4, layout.groups().getLast().bounds().bottom());
        assertEquals(layout.groups().getLast().bounds().bottom() + 4, layout.groups().getFirst().bounds().bottom());
        var header = layout.groups().getLast().header();
        assertEquals(new NativeModuleSettingsLayout.Hit(NativeModuleSettingsLayout.Target.EXPAND_GROUP, "child"),
                layout.hitTestLogical(header.x() + 1, header.y() + 1));
    }

    @Test
    void hiddenAncestorsAreNeverTraversedAndEmptyCategoriesLeaveNoHeadingOrScroll() {
        var secret = NativeModuleSettings.Option.color("secret", "Secret");
        var visited = new AtomicInteger();
        var hiddenParent = new NativeModuleSettings.Group("hidden", "Secret", List.of(
                new NativeModuleSettings.Item(secret, ignored -> { visited.incrementAndGet(); return true; })),
                true, ignored -> false);
        var emptyCategory = new NativeModuleSettings.Group("section:empty", "Empty", List.of(
                new NativeModuleSettings.Item(secret, ignored -> false)), true);
        var page = page(List.of(secret), List.of(hiddenParent, emptyCategory));
        for (String query : List.of("", "secret", "empty")) {
            var layout = layout(page, query, "secret", 500, Set.of());
            assertTrue(layout.rows().isEmpty());
            assertTrue(layout.groups().isEmpty());
            assertTrue(layout.sections().isEmpty());
            assertEquals(0, layout.maxScroll());
            assertEquals(0, layout.scroll());
        }
        assertEquals(0, visited.get());
    }

    @Test
    void visibilityPredicatesAlsoApplyToTheFlatFallback() {
        var hidden = NativeModuleSettings.Option.toggle("hidden", "Hidden");
        var shown = NativeModuleSettings.Option.toggle("shown", "Shown");
        var page = page(List.of(hidden, shown), List.of(new NativeModuleSettings.Item(hidden, ignored -> false),
                new NativeModuleSettings.Item(shown)));
        var layout = layout(page, "", null, 0, Set.of());
        assertEquals(List.of("shown"), layout.rows().stream().map(row -> row.option().id()).toList());
        assertEquals(ModBrowserLayout.CONTENT.x() + 15, layout.row("shown").orElseThrow().bounds().x());
    }

    @Test
    void choiceArrowsHaveSeparateDirectionsAcrossScreenTransforms() {
        var option = NativeModuleSettings.Option.choice("mode", "Mode", List.of("A", "B", "C"));
        var page = page(List.of(option));
        for (double scale : new double[] {.75, 1.5, 2}) {
            var transform = new ModBrowserLayout.Transform(37, 23, scale);
            var layout = new NativeModuleSettingsLayout(transform, page, "", null, 0, text -> text.length() * 3);
            var row = layout.row("mode").orElseThrow();
            var previous = row.choicePrevious();
            var next = row.choiceNext();
            assertEquals(row.bounds().right() - 115, previous.x());
            assertEquals(row.bounds().right() - 30, next.x());
            assertEquals(13, previous.width());
            assertEquals(13, next.height());
            assertTrue(previous.right() <= row.value().x());
            assertTrue(row.value().right() <= next.x());
            assertTrue(next.right() < row.reset().x());
            assertEquals(new NativeModuleSettingsLayout.Hit(NativeModuleSettingsLayout.Target.CHOICE_PREVIOUS, "mode"),
                    centerHit(layout, previous));
            assertEquals(new NativeModuleSettingsLayout.Hit(NativeModuleSettingsLayout.Target.CHOICE_NEXT, "mode"),
                    centerHit(layout, next));
            assertEquals(NativeModuleSettingsLayout.Target.OPTION, centerHit(layout, row.value()).target());
            assertEquals(NativeModuleSettingsLayout.Target.OPTION,
                    layout.hitTestLogical(previous.right(), previous.y() + 1).target());
        }
    }

    @Test
    void partiallyScrolledPickerClipsHiddenControlsAndPreservesPresetIndices() {
        var color = NativeModuleSettings.Option.color("color", "Color");
        var options = new java.util.ArrayList<NativeModuleSettings.Option>();
        options.add(color);
        for (int i = 0; i < 30; i++) options.add(NativeModuleSettings.Option.number("value" + i, "Value " + i));
        var page = page(options, options.stream().map(option -> (NativeModuleSettings.Node) new NativeModuleSettings.Item(option)).toList());
        page.structured = true;
        var layout = layout(page, "", "color", 50, Set.of());
        var row = layout.row("color").orElseThrow();
        var sv = NativeModuleSettingsLayout.saturation(row);
        assertTrue(sv.y() < layout.viewport().y());
        assertEquals(NativeModuleSettingsLayout.Target.NONE,
                layout.hitTestLogical(sv.x() + 2, layout.viewport().y() - .01).target());
        assertEquals(new NativeModuleSettingsLayout.Hit(NativeModuleSettingsLayout.Target.COLOR_SV, "color"),
                layout.hitTestLogical(sv.x() + 2, layout.viewport().y() + .01));
        var presets = NativeModuleSettingsLayout.presets(row);
        // A scrolled-away preset behind the fixed search field must address the header.
        assertEquals(NativeModuleSettingsLayout.Target.SEARCH, centerHit(layout, presets.getFirst()).target());
        assertEquals(new NativeModuleSettingsLayout.Hit(NativeModuleSettingsLayout.Target.COLOR_PRESET, "color", 11),
                centerHit(layout, presets.getLast()));
        assertEquals(NativeModuleSettingsLayout.Target.NONE,
                layout.hitTestLogical(layout.rows().getLast().value().x(), layout.viewport().bottom()).target());
    }

    @Test
    void resetAndDisabledHitsFollowLiveOwnerDefaults() {
        var option = NativeModuleSettings.Option.slider("amount", "Amount", 0, 10, 1);
        var page = page(List.of(option));
        page.values.put("amount", 1.0);
        page.defaults.put("amount", 1);
        var layout = layout(page, "", null, 0, Set.of());
        var row = layout.row("amount").orElseThrow();
        assertFalse(layout.resettable("amount"));
        assertEquals(NativeModuleSettingsLayout.Target.NONE, centerHit(layout, row.reset()).target());
        page.values.put("amount", 2.0);
        assertTrue(layout.resettable("amount"));
        assertEquals(NativeModuleSettingsLayout.Target.RESET_OPTION, centerHit(layout, row.reset()).target());
        page.nonresettable.add("amount");
        assertEquals(NativeModuleSettingsLayout.Target.NONE, centerHit(layout, row.reset()).target());
        assertEquals(NativeModuleSettingsLayout.Target.VALUE, centerHit(layout, row.value()).target());
        page.disabled.add("amount");
        assertEquals(NativeModuleSettingsLayout.Target.NONE, centerHit(layout, row.control()).target());
        assertEquals(NativeModuleSettingsLayout.Target.NONE, centerHit(layout, row.value()).target());
    }

    @Test
    void sliderTrackTravelIncludesKnobRadiusAndRemainsFiniteForExtremeFontMetrics() {
        var option = NativeModuleSettings.Option.slider("scale", "An unusually long slider label", 0, 100, .1);
        var page = page(List.of(option));
        var transform = new ModBrowserLayout.Transform(0, 0, 1);
        for (double metric : new double[] {10_000, Double.NaN, Double.POSITIVE_INFINITY, -1}) {
            var layout = new NativeModuleSettingsLayout(transform, page, "", null, 0, text -> metric);
            var row = layout.row("scale").orElseThrow();
            assertTrue(Double.isFinite(row.control().x()));
            assertTrue(row.control().width() > 0);
            assertTrue(row.control().right() + 14.0 / 3 < row.reset().x());
            assertEquals(NativeModuleSettingsLayout.Target.SLIDER, centerHit(layout, row.control()).target());
            assertEquals(NativeModuleSettingsLayout.Target.VALUE, centerHit(layout, row.value()).target());
        }
    }

    @Test
    void deeplyNestedPickerControlsStayInsideTheirOwnerAndUseTheVisibleHitGeometry() {
        var color = NativeModuleSettings.Option.color("ink", "Ink");
        NativeModuleSettings.Node root = new NativeModuleSettings.Item(color);
        for (int i = 0; i < 8; i++) root = new NativeModuleSettings.Group("group" + i, "Group " + i, List.of(root), true);
        var layout = layout(page(List.of(color), List.of(root)), "", "ink", 1000, Set.of());
        var row = layout.row("ink").orElseThrow();
        assertTrue(row.bounds().width() < 289.5);
        var controls = new java.util.ArrayList<ModBrowserLayout.Rect>(NativeModuleSettingsLayout.presets(row));
        controls.addAll(List.of(NativeModuleSettingsLayout.saturation(row), NativeModuleSettingsLayout.hue(row),
                NativeModuleSettingsLayout.alpha(row)));
        for (var control : controls) {
            assertTrue(control.x() >= row.expanded().x());
            assertTrue(control.right() <= row.expanded().right() + .0001);
            assertTrue(control.y() >= row.expanded().y());
            assertTrue(control.bottom() <= row.expanded().bottom());
        }
        assertEquals(NativeModuleSettingsLayout.Target.COLOR_ALPHA,
                centerHit(layout, NativeModuleSettingsLayout.alpha(row)).target());
        assertEquals(new NativeModuleSettingsLayout.Hit(NativeModuleSettingsLayout.Target.COLOR_PRESET, "ink", 11),
                centerHit(layout, NativeModuleSettingsLayout.presets(row).getLast()));
    }

    @Test
    void keyCaptureAndResetHaveSeparateSourceBoundsAndFollowTheOwnerState() {
        var page = page(List.of(NativeModuleSettings.Option.keybind("openKey", "Open Key")));
        page.values.put("openKey", "KEY_K");
        page.defaults.put("openKey", "KEY_NONE");
        var layout = layout(page, "", null, 0, Set.of());
        var row = layout.row("openKey").orElseThrow();
        assertEquals(new ModBrowserLayout.Rect(row.bounds().right() - 82, row.bounds().y() + 2, 70, 12),
                row.control());
        assertEquals(new ModBrowserLayout.Rect(row.bounds().right() - 9, row.bounds().y() + 3, 8, 8),
                row.reset());
        assertEquals(new NativeModuleSettingsLayout.Hit(NativeModuleSettingsLayout.Target.ACTION, "openKey"),
                centerHit(layout, row.control()));
        assertEquals(new NativeModuleSettingsLayout.Hit(NativeModuleSettingsLayout.Target.RESET_OPTION, "openKey"),
                centerHit(layout, row.reset()));
        page.reset("openKey");
        assertEquals(NativeModuleSettingsLayout.Target.NONE, centerHit(layout, row.reset()).target());
        assertEquals(NativeModuleSettingsLayout.Target.ACTION, centerHit(layout, row.control()).target());
    }

    @Test
    void nestedTogglePairsSkipHiddenItemsAndFlushBeforeFullWidthControls() {
        var a = NativeModuleSettings.Option.toggle("a", "A");
        var hidden = NativeModuleSettings.Option.toggle("hidden", "Hidden");
        var b = NativeModuleSettings.Option.toggle("b", "B");
        var c = NativeModuleSettings.Option.toggle("c", "C");
        var number = NativeModuleSettings.Option.number("number", "Number");
        var d = NativeModuleSettings.Option.toggle("d", "D");
        var nodes = List.<NativeModuleSettings.Node>of(new NativeModuleSettings.Item(a),
                new NativeModuleSettings.Item(hidden, ignored -> false), new NativeModuleSettings.Item(b),
                new NativeModuleSettings.Item(c), new NativeModuleSettings.Item(number), new NativeModuleSettings.Item(d));
        var owner = new NativeModuleSettings.Group("owner", "Owner", nodes, true);
        var layout = layout(page(List.of(a, hidden, b, c, number, d), List.of(owner)), "", null, 0, Set.of());
        var left = layout.row("a").orElseThrow().bounds();
        var right = layout.row("b").orElseThrow().bounds();
        assertEquals(163.5, left.width());
        assertEquals(left.width(), right.width());
        assertEquals(left.y(), right.y());
        assertEquals(left.x() + 173.5, right.x());
        assertEquals(left.bottom(), layout.row("c").orElseThrow().bounds().y());
        assertEquals(layout.row("c").orElseThrow().bounds().bottom(), layout.row("number").orElseThrow().bounds().y());
        assertEquals(layout.row("number").orElseThrow().bounds().bottom(), layout.row("d").orElseThrow().bounds().y());
        assertTrue(layout.row("hidden").isEmpty());
        assertEquals(layout.row("d").orElseThrow().bounds().bottom() + 4, layout.groups().getFirst().bounds().bottom());
    }

    private static NativeModuleSettingsLayout layout(NativeModuleSettings.Page page, String query,
                                                       String expandedColor, double scroll, Set<String> groups) {
        return new NativeModuleSettingsLayout(new ModBrowserLayout.Transform(0, 0, 1), page, query,
                expandedColor, scroll, groups, text -> text.length() * 3);
    }

    private static NativeModuleSettingsLayout.Hit centerHit(NativeModuleSettingsLayout layout, ModBrowserLayout.Rect rect) {
        var screen = layout.transform().toViewport(rect);
        return layout.hitTest(screen.x() + screen.width() / 2, screen.y() + screen.height() / 2);
    }

    private static TestPage page(List<NativeModuleSettings.Option> options) {
        return page(options, null);
    }

    private static TestPage page(List<NativeModuleSettings.Option> options, List<NativeModuleSettings.Node> nodes) {
        return new TestPage(options, nodes);
    }

    private static final class TestPage implements NativeModuleSettings.Page {
        private final List<NativeModuleSettings.Option> options;
        private final List<NativeModuleSettings.Node> nodes;
        private final Map<String, Object> values = new LinkedHashMap<>();
        private final Map<String, Object> defaults = new LinkedHashMap<>();
        private final Set<String> disabled = new java.util.HashSet<>();
        private final Set<String> nonresettable = new java.util.HashSet<>();
        private boolean structured;

        private TestPage(List<NativeModuleSettings.Option> options, List<NativeModuleSettings.Node> nodes) {
            this.options = options;
            this.nodes = nodes;
            for (NativeModuleSettings.Option option : options) {
                values.put(option.id(), switch (option.kind()) {
                    case TOGGLE -> false;
                    case SLIDER, NUMBER -> 1.0;
                    case CHOICE -> option.choices().getFirst();
                    case COLOR -> 0xFFFFFFFF;
                    case ACTION, KEYBIND -> null;
                    case TEXT -> "";
                });
            }
            defaults.putAll(values);
        }

        public String id() { return "test"; }
        public String title() { return "Test"; }
        public String description() { return "Test page"; }
        public List<NativeModuleSettings.Option> options() { return options; }
        public List<NativeModuleSettings.Node> nodes() { return nodes == null ? NativeModuleSettings.Page.super.nodes() : nodes; }
        public boolean structured() { return structured; }
        public Object value(String id) { return values.get(id); }
        public Object defaultValue(String id) { return defaults.get(id); }
        public boolean enabled(String id) { return !disabled.contains(id); }
        public boolean canReset(String id) { return !nonresettable.contains(id); }
        public void update(String id, String encoded) { }
        public void reset(String id) { values.put(id, defaults.get(id)); }
        public void resetAll() { values.putAll(defaults); }
    }
}
