package dev.renderhud.menu;

import org.junit.jupiter.api.Test;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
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

    private static NativeModuleSettings.Page page(List<NativeModuleSettings.Option> options) {
        return page(options, null);
    }

    private static NativeModuleSettings.Page page(List<NativeModuleSettings.Option> options,
                                                  List<NativeModuleSettings.Node> nodes) {
        Map<String, Object> values = new LinkedHashMap<>();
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
        return new NativeModuleSettings.Page() {
            public String id() { return "test"; }
            public String title() { return "Test"; }
            public String description() { return "Test page"; }
            public List<NativeModuleSettings.Option> options() { return options; }
            public List<NativeModuleSettings.Node> nodes() {
                return nodes == null ? NativeModuleSettings.Page.super.nodes() : nodes;
            }
            public Object value(String id) { return values.get(id); }
            public Object defaultValue(String id) { return values.get(id); }
            public void update(String id, String encoded) { }
            public void reset(String id) { }
            public void resetAll() { }
        };
    }
}
