package dev.lunarmodules.modules.totemcounter;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import static dev.lunarmodules.modules.totemcounter.TotemCounterModule.*;

public final class TotemCounterModuleTest {
    private static int checks;
    private static void eq(Object expected, Object actual) {
        checks++; if (!expected.equals(actual)) throw new AssertionError(expected + " != " + actual);
    }
    private static final class RecordingCanvas implements Canvas {
        final List<String> calls = new ArrayList<>();
        public float textWidth(Component component) { return component.plainText().length() * 6f; }
        // These fixtures have no native styles; native adapters serialize the actual component.
        public String legacyString(Component component) { return component.plainText(); }
        public float stringWidth(String value) { return value.length() * 6f; }
        public float fontHeight() { return 9; }
        public void push() { calls.add("push"); }
        public void pop() { calls.add("pop"); }
        public void translate(float x, float y, float z) { calls.add("translate:" + x + ":" + y + ":" + z); }
        public void scale(float x, float y, float z) { calls.add("scale:" + x); }
        public void fill(float x, float y, float width, float height, int argb) {
            calls.add("fill:" + x + ":" + y + ":" + width + ":" + height + ":" + argb);
        }
        public void component(Component value, float x, float y, int argb, boolean shadow) {
            calls.add("component:" + value.plainText() + ":" + x + ":" + y + ":" + argb + ":" + shadow);
        }
        public void legacyComponent(Component value, float x, float y, int argb, boolean shadow) {
            calls.add("legacy:" + value.plainText() + ":" + x + ":" + y + ":" + argb + ":" + shadow);
        }
        public void beginItemLighting() { calls.add("lighting:on"); }
        public void item(Item item, int x, int y) { calls.add("item:" + item); }
        public void endItemLightingAndResetColor() { calls.add("lighting:off/reset"); }
    }
    private static NametagEvent nametag(UUID who, Component name) {
        return new NametagEvent(who, true, false, List.of(name), null);
    }
    public static void main(String[] args) {
        TotemCounterModule module = new TotemCounterModule(() -> true);
        Settings settings = module.settings(); HudSettings hud = module.hudSettings();
        UUID self = UUID.randomUUID(), other = UUID.randomUUID();
        eq(false, settings.enabled); eq(true, hud.enabled); eq(true, hud.iconMode);
        eq(64, hud.backgroundWidth); eq(18, hud.backgroundHeight);
        eq(Keybind.UNBOUND, settings.resetCountersKeybind);
        module.onTotemPop(other); eq(0, module.pops(other));
        settings.enabled = true;
        module.onTotemPop(other); module.onTotemPop(other); module.onTotemPop(self);
        eq(2, module.pops(other)); eq(1, module.pops(self));
        // TotemCounter.m_16346: every switch interval edge, and default outside 0..8.
        int[] popColors = {0x55ff55,0x55ff55,0x55ff55,0x00aa00,0x00aa00,0xffff55,0xffff55,0xffaa00,0xffaa00,0xff5555};
        int[] inventoryColors = {0xff5555,0xff5555,0xff5555,0xffaa00,0xffaa00,0xffff55,0xffff55,0x00aa00,0x00aa00,0x55ff55};
        for (int i = 0; i < 10; i++) { eq(popColors[i], module.color(i, true)); eq(inventoryColors[i], module.color(i, false)); }
        eq(0xff5555, module.color(-1, true)); eq(0x55ff55, module.color(-1, false));
        settings.countColor = false; eq(0xffffff, module.color(9, true)); settings.countColor = true;
        eq("Totems: -1 | ", module.formatCount(1, true, true, true, false).plainText());
        eq(" | -1 Totem", module.formatCount(1, true, true, true, true).plainText());
        eq("0 Totems", module.formatCount(0, true, false, true, true).plainText());
        eq("2 Totems", module.formatCount(2, false, false, true, true).plainText());
        eq("--1 Totem", module.formatCount(-1, true, false, true, true).plainText());
        eq(0xffff55, module.formatCount(1, true, false, true, true).runs().get(1).rgb());

        Component name = text("Name", 0x123456);
        NametagEvent event = nametag(other, name); module.decorateNametag(event, self);
        eq("-2 | Name", event.name().plainText());
        eq(name, ((Composite) event.name()).children().get(1));
        settings.flip = true;
        NametagEvent flipped = nametag(other, name); module.decorateNametag(flipped, self);
        eq("Name | -2", flipped.name().plainText());
        settings.separateNametag = true; settings.showPrefix = true; settings.renderFirst = false;
        NametagEvent separate = nametag(other, name); module.decorateNametag(separate, self);
        eq(List.of("Name", "-2 Totems"), separate.lines.stream().map(Component::plainText).toList());
        settings.renderFirst = true;
        NametagEvent first = nametag(other, name); module.decorateNametag(first, self);
        eq(List.of("-2 Totems", "Name"), first.lines.stream().map(Component::plainText).toList());
        // With no cached name, C_04494.getName now returns the inserted first line.
        eq("-2 Totems", first.name().plainText());
        NametagEvent cached = new NametagEvent(other, true, false, List.of(name), name);
        module.decorateNametag(cached, self); eq(name, cached.name());
        NametagEvent cancelled = nametag(other, name); cancelled.cancelled = true;
        module.decorateNametag(cancelled, self); eq(1, cancelled.lines.size());
        NametagEvent empty = new NametagEvent(other, true, false, List.of(), null);
        module.decorateNametag(empty, self); eq(0, empty.lines.size());
        NametagEvent nonplayer = new NametagEvent(other, false, false, List.of(name), null);
        module.decorateNametag(nonplayer, self); eq(1, nonplayer.lines.size());
        settings.showForSelf = false;
        NametagEvent own = nametag(self, name); module.decorateNametag(own, self); eq(1, own.lines.size());
        TabEvent ownTab = new TabEvent(self, name); module.decorateTab(ownTab, self); eq(false, ownTab.changed);
        TabEvent tab = new TabEvent(other, name); module.decorateTab(tab, self);
        eq("Name | -2", tab.component.plainText()); eq(true, tab.changed);
        settings.flip = false;
        TabEvent tabLeft = new TabEvent(other, name); module.decorateTab(tabLeft, self); eq("-2 | Name", tabLeft.component.plainText());
        TabEvent absent = new TabEvent(UUID.randomUUID(), name); module.decorateTab(absent, self); eq(false, absent.changed);
        settings.showTabList = false;
        TabEvent hidden = new TabEvent(other, name); module.decorateTab(hidden, self); eq(false, hidden.changed); settings.showTabList = true;

        Inventory inventory = new Inventory(Arrays.asList(new Stack(Item.TOTEM_OF_UNDYING, 2), null, new Stack(Item.OTHER, 99)),
                List.of(new Stack(Item.TOTEM_OF_UNDYING, 1)), List.of(new Stack(Item.TOTEM_OF_UNDYING, 3)));
        Player player = new Player(self, inventory);
        eq(6, module.inventoryCount(inventory));
        eq("Totems: 6", module.hudValue(player, true).plainText());
        RecordingCanvas icon = new RecordingCanvas();
        HudResult iconResult = module.render(icon, new HudFrame(10, 20, 1, player));
        eq(24f, iconResult.width()); eq(24f, iconResult.height()); eq("6", iconResult.value().plainText());
        eq(true, icon.calls.contains("translate:14.0:23.5:0.0"));
        eq(true, icon.calls.contains("translate:0.0:0.0:500.0"));
        eq(true, icon.calls.contains("legacy:6:26.0:34.0:-1:true"));
        eq(true, icon.calls.indexOf("lighting:off/reset") < icon.calls.indexOf("translate:0.0:0.0:500.0"));
        hud.textColor = 0x00010203;
        RecordingCanvas minimumAlpha = new RecordingCanvas(); module.render(minimumAlpha, new HudFrame(10, 20, 1, player));
        eq(true, minimumAlpha.calls.contains("legacy:6:26.0:34.0:67174915:true"));
        hud.textColor = 0x05010203;
        RecordingCanvas retainedAlpha = new RecordingCanvas(); module.render(retainedAlpha, new HudFrame(10, 20, 1, player));
        eq(true, retainedAlpha.calls.contains("legacy:6:26.0:34.0:83952131:true"));
        hud.textColor = -1;
        hud.totemHudType = HudType.POPS;
        eq("-1", module.render(new RecordingCanvas(), new HudFrame(0, 0, 1, player)).value().plainText());
        hud.iconMode = false;
        HudResult textResult = module.render(new RecordingCanvas(), new HudFrame(10, 20, 1, player));
        eq(64f, textResult.width()); eq(18f, textResult.height()); eq("Totems: -1", textResult.value().plainText());
        hud.background = false;
        HudResult bracketed = module.render(new RecordingCanvas(), new HudFrame(0, 0, 1, player));
        eq("[Totems: -1]", bracketed.value().plainText()); eq(72f, bracketed.width()); eq(9f, bracketed.height());
        hud.background = true; hud.staticBackgroundWidth = false; hud.staticBackgroundHeight = false;
        eq(68f, module.render(new RecordingCanvas(), new HudFrame(0, 0, 1, player)).width());
        eq(17f, module.render(new RecordingCanvas(), new HudFrame(0, 0, 1, player)).height());
        hud.iconMode = true; hud.border = true;
        RecordingCanvas bordered = new RecordingCanvas(); module.render(bordered, new HudFrame(10, 20, 1, player));
        eq(true, bordered.calls.contains("fill:9.0:19.0:26.0:1.0:-1627389952"));
        List<String> nativePaints = new ArrayList<>();
        HudColors nativeColors = new HudColors() {
            public int bracketRgb(int configured) { nativePaints.add("bracket"); return 0x123456; }
            public void background(Canvas c, int argb, float x, float y, float w, float h) {
                nativePaints.add("background:" + w + ":" + h); SOLID_HUD_COLORS.background(c, argb, x, y, w, h);
            }
            public void border(Canvas c, int argb, float x, float y, float w, float h, float t) {
                nativePaints.add("border:" + t); SOLID_HUD_COLORS.border(c, argb, x, y, w, h, t);
            }
            public void iconCount(Canvas c, Component value, float x, float y, int argb, boolean shadow) {
                nativePaints.add("count:" + x + ":" + y); SOLID_HUD_COLORS.iconCount(c, value, x, y, argb, shadow);
            }
        };
        module.render(new RecordingCanvas(), new HudFrame(10, 20, 1, player), nativeColors);
        eq(List.of("background:24.0:24.0", "border:0.5", "count:20.0:34.0"), nativePaints);
        hud.iconMode = false; hud.background = false;
        HudResult customBrackets = module.render(new RecordingCanvas(), new HudFrame(0, 0, 1, player), nativeColors);
        eq(0x123456, ((Text) ((Composite) customBrackets.value()).children().get(0)).runs().get(0).rgb());
        hud.iconMode = true; hud.background = true;
        HudResult noPlayer = module.render(new RecordingCanvas(), new HudFrame(0, 0, 1, null));
        eq("Totems", noPlayer.value().plainText()); // Icon mode falls through to text without a player.
        hud.enabled = false; eq(false, module.render(new RecordingCanvas(), new HudFrame(0, 0, 1, player)).visible()); hud.enabled = true;

        module.onChat("unrelated has won the game"); eq(2, module.pops(other));
        for (String message : List.of("§aWinners: a", "a has won the round.", "a has won the game!", "Winner: NONE!")) {
            module.onTotemPop(other); module.onChat(message); eq(0, module.counters().size());
        }
        module.onTotemPop(other); module.onWorldReset(); eq(0, module.counters().size());
        module.onTotemPop(other); module.onLocalPlayerDeath(); eq(0, module.counters().size());
        module.onTotemPop(other); List<String> messages = new ArrayList<>(); module.resetCounters(messages::add);
        eq(List.of(RESET_MESSAGE), messages); eq(0, module.counters().size());
        module.onTotemPop(other); module.resetCounters(null); eq(0, module.counters().size());
        module.onTotemPop(other); settings.enabled = false; module.onLocalPlayerDeath(); eq(1, module.pops(other));
        TotemCounterModule oldVersion = new TotemCounterModule(() -> false); oldVersion.settings().enabled = true;
        oldVersion.onTotemPop(other); eq(0, oldVersion.pops(other));
        eq(false, oldVersion.render(new RecordingCanvas(), new HudFrame(0, 0, 1, player)).visible());
        RecordingCanvas sink = new RecordingCanvas(); module.renderTab(sink, tab, 3, 4, true);
        eq("component:Name | -2:3.0:4.0:-1:true", sink.calls.get(0));
        module.renderNametagLine(sink, cancelled, 0, 3, 4, true); eq(1, sink.calls.size());
        System.out.println("TotemCounterModuleTest: " + checks + " checks passed");
    }
}
