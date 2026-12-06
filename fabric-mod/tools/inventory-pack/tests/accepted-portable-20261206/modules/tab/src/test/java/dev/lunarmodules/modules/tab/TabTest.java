package dev.lunarmodules.modules.tab;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import static dev.lunarmodules.modules.tab.Tab.*;

public final class TabTest {
    private static int checks;
    private static void check(boolean value, String reason) { checks++; if (!value) throw new AssertionError(reason); }
    private static final UUID SELF = new UUID(0, 1), OTHER = new UUID(0, 2);
    private record Texture(String resource, float x, float y, float width, float height, int tint) {}
    private record Ping(String text, float x, float y, int color, PingFontPath path) {}
    private static final class Recording implements Canvas {
        final List<Texture> textures = new ArrayList<>();
        final List<Ping> pings = new ArrayList<>();
        final List<PositionedText> text = new ArrayList<>();
        final List<Sprite> sprites = new ArrayList<>();
        final List<Head> heads = new ArrayList<>();
        final List<PositionedHead> positionedHeads = new ArrayList<>();
        final List<Integer> fills = new ArrayList<>();
        final List<Rect> fillBounds = new ArrayList<>();
        int pushes, pops, begin, finish, flush, badges;
        int version = 29;
        float pingGlyphWidth = 4;
        float badgeX;
        boolean failTexture;
        Tab.Texture badgeHandle = new Tab.Texture() {};
        @Override public int mcVersion() { return version; }
        @Override public void push() { pushes++; }
        @Override public void pop() { pops++; }
        @Override public void resetColor() {}
        @Override public void beginDecoration() { begin++; }
        @Override public void finishDecoration() { finish++; }
        @Override public void flushBadgeIfImmediate() { flush++; }
        @Override public void texture(String r, float x, float y, float w, float h, int color) {
            if (failTexture) throw new IllegalStateException("missing texture service");
            if (r.equals("badge:test")) { badges++; badgeX = x; check(color == -1, "badge tint"); }
            textures.add(new Texture(r, x, y, w, h, color));
        }
        @Override public Tab.Texture badgeTexture(Badge badge) { return badgeHandle; }
        @Override public float pingTextWidth(String text) { return text.length() * pingGlyphWidth; }
        @Override public void pingText(String text, float x, float y, int color, PingFontPath path) { pings.add(new Ping(text, x, y, color, path)); }
        @Override public void fill(float x, float y, float w, float h, int color) {
            fills.add(color); fillBounds.add(new Rect(x, y, w, h));
        }
        @Override public float richTextWidth(Text value) { return value instanceof PlainText plain ? plain.value().length() * 6 : 42; }
        @Override public float richFontHeight() { return 9; }
        @Override public List<? extends Text> wrapText(Text value, float maxWidth) { return List.of(value); }
        @Override public void richText(Text value, float x, float y, int color, boolean shadow) { text.add(new PositionedText(value, x, y, color, shadow)); }
        @Override public void playerHead(Head head, float x, float y, float size) {
            heads.add(head); positionedHeads.add(new PositionedHead(head, x, y, size));
        }
        @Override public void sprite(Sprite sprite) { sprites.add(sprite); }
    }
    private static Input input(List<Player> players, int guiScale, DecorationProvider decorations) {
        return new Input(players, SELF, new PlainText("Header"), new PlainText("Footer"), false, false, true,
                true, true, guiScale, 2, decorations, STATIC_COLORS);
    }
    private static Player player(UUID id, String name, int ping) {
        return new Player(id, name, "team", false, new PlainText(name), ping, new Head("skin:test", false, true), 20);
    }
    private static Sprite sprite(String resource) { return new Sprite(resource, 1, 2, 9, 9, 0, 0, 9, 9, 256, 256, -1); }
    private static PositionedText text(Text value) { return new PositionedText(value, 5, 10, -1, true); }
    public static void main(String[] args) throws Exception {
        Path refs = args.length == 0 ? Path.of("modules-deobf/modules/tab/refs") : Path.of(args[0], "refs");
        if (args.length == 0 && !Files.isDirectory(refs)) refs = Path.of("refs");
        String original = Files.readString(refs.resolve("original-owner.javap.txt"));
        check(original.contains("bipush        65") && original.contains("bipush        120") && original.contains("sipush        250"), "original dynamic thresholds");
        check(original.contains("sipush        500") && original.contains("Math.round"), "original hide/texture selection evidence");
        Settings settings = new Settings();
        check(settings.enabled && !settings.pingRow && !settings.highlightOwnName && !settings.disableHeader && !settings.disableFooter && !settings.hideNPC, "general defaults");
        check(settings.headerColor == Integer.MIN_VALUE && settings.footerColor == Integer.MIN_VALUE && settings.backgroundColor == Integer.MIN_VALUE && settings.rowsColor == 0x20000000, "panel color defaults");
        check(settings.nameColor == -65536 && settings.nameShadow && !settings.pingNumberShadow && !settings.hidePing && settings.hidePingIfOver500, "name/ping defaults");
        check(!settings.dynamicPingColor && !settings.displayPingAsNumber && settings.pingNumberColor == -171 && settings.lowPingNumberColor == -11141291 && settings.mediumPingNumberColor == -171 && settings.highPingNumberColor == -43691 && settings.extremePingNumberColor == -5636096, "all numeric ping defaults");
        check(!settings.showLunarIconsOnRight && !settings.moveSelfToTop && settings.displayPlayerHead && settings.tabKeybind == Key.KEY_TAB && !settings.toggleKeyTab, "remaining settings defaults");
        Tab module = new Tab(settings);
        long[] timestamp = {-1};
        module.keyPressed(true, value -> timestamp[0] = value);
        check(!module.isActive(), "screen blocks press callback");
        module.keyPressed(false, value -> timestamp[0] = value);
        check(module.isActive() && timestamp[0] == -1, "first press activates");
        module.keyPressed(false, value -> timestamp[0] = value);
        check(module.isActive() && timestamp[0] == 0, "second press sets timestamp, does not directly clear active");
        module.keyReleased(true);
        check(!module.isActive(), "hold mode releases");
        settings.toggleKeyTab = true;
        module.keyPressed(false, value -> timestamp[0] = value); module.keyReleased(true);
        check(module.isActive(), "toggle mode preserves active for true callback");
        module.keyReleased(false);
        check(!module.isActive(), "false callback clears toggle mode");
        settings.enabled = false;
        check(module.playerListKeyState(true), "disabled module uses vanilla key state for replay recorder");
        settings.enabled = true;
        check(!module.playerListKeyState(true), "enabled module uses active state");

        int[] values = {-1, 0, 1, 64, 65, 119, 120, 249, 250, 500, 501};
        int[] colors = {-171, -11141291, -11141291, -11141291, -171, -171, -43691, -43691, -5636096, -5636096, -5636096};
        for (int i = 0; i < values.length; i++) check(module.pingColor(values[i], STATIC_COLORS) == colors[i], "ping threshold " + values[i]);
        check(module.hidePing(-1, false) && module.hidePing(0, false) && !module.hidePing(1, false) && module.hidePing(1, true), "negative/zero/skyblock ping gates");
        check(!module.hidePing(500, false) && module.hidePing(501, false), "strict over-500 threshold");
        settings.enabled = false; settings.hidePing = true;
        check(!module.hidePing(100, false) && module.hidePing(501, false), "over-500 outside enabled, hidePing inside enabled");
        settings.hidePingIfOver500 = false;
        check(!module.hidePing(501, false), "over-500 option can disable gate");
        settings.enabled = true;
        check(module.hidePing(100, false), "enabled hidePing");
        settings.hidePing = false; settings.hidePingIfOver500 = true;
        settings.hideNPC = true; settings.moveSelfToTop = true; settings.showLunarIconsOnRight = true;
        check(module.hideNpc(true) && !module.hideNpc(false) && module.moveSelfToTop() && module.iconsOnRight(), "NPC feature, self and icon predicates");
        settings.enabled = false;
        check(!module.hideNpc(true) && !module.moveSelfToTop() && !module.iconsOnRight(), "enabled gates for hook predicates");
        settings.enabled = true;
        Recording ping = new Recording();
        check(!module.renderPing(ping, 100, 40, 5, STATIC_COLORS) && ping.pushes == 0, "number hook declines when disabled");
        settings.displayPingAsNumber = true;
        check(module.renderPing(ping, -1, 40, 5, STATIC_COLORS), "direct numeric hook accepts negative value");
        check(ping.pings.get(0).equals(new Ping("-1", 32, 5, -171, PingFontPath.UNSHADOWED_09493)), "right alignment and special unshadowed font call");
        settings.dynamicPingColor = true; settings.pingNumberShadow = true;
        module.renderPing(ping, 250, 40, 5, STATIC_COLORS);
        check(ping.pings.get(1).equals(new Ping("250", 28, 5, -5636096, PingFontPath.SHADOW_DRAW)) && ping.pushes == ping.pops, "shadow/dynamic color branch");

        DecorationProvider decorations = id -> id.equals(SELF) ? new Decoration(0xff112233, 0xff445566, new Badge("badge:test")) : null;
        for (int gui : new int[]{1, 2, 3, 4, 5}) {
            Recording logo = new Recording();
            check(Tab.renderLogo(logo, 10.2f, 20.2f, 8, SELF, input(List.of(), gui, decorations)), "logo exists");
            String suffix = gui <= 2 ? "16x16" : gui == 3 ? "24x24" : gui == 4 ? "32x32" : "100x100";
            check(logo.textures.get(0).resource.endsWith("logo-" + suffix + ".png") && logo.textures.get(0).tint == 0xff112233, "GUI-scale logo atlas " + gui);
            check(logo.textures.get(1).equals(new Texture("lunar:icons/add-64x64.png", 15, 21.5f, 3, 3, 0xff445566)), "plus overlay uses pixel snapping");
            check(logo.pushes == logo.pops && logo.begin == logo.finish, "cosmetic matrix/state pairing");
        }
        Recording missing = new Recording();
        check(!Tab.renderLogo(missing, 0, 0, 8, OTHER, input(List.of(), 2, decorations)) && !Tab.renderBadge(missing, 0, 0, 8, OTHER, input(List.of(), 2, decorations)), "missing decoration declines without paint");
        Recording badge = new Recording();
        check(module.renderBadge(badge, 2, 3, SELF, input(List.of(), 2, decorations)) && badge.badgeX == 3 && badge.flush == 1, "instance badge x+1 and immediate flush");
        Input hiddenCosmetics = new Input(List.of(), SELF, null, null, false, false, true, false, false, 2, 2, decorations, STATIC_COLORS);
        check(!module.renderLogo(new Recording(), 0, 0, SELF, hiddenCosmetics) && !module.renderBadge(new Recording(), 0, 0, SELF, hiddenCosmetics), "general cosmetic option gates");
        settings.enabled = false;
        check(module.renderLogo(new Recording(), 0, 0, SELF, input(List.of(), 2, decorations)), "logo instance hook has no enabled check");
        settings.enabled = true;
        class ImageState implements AnimatedImage, ReadyImage, UploadingImage {
            boolean ready, used;
            int updates, uploads;
            Animation animation;
            @Override public void markUsed(boolean value) { used = value; }
            @Override public boolean ready() { return ready; }
            @Override public Animation animation() { return animation; }
            @Override public void uploadFrame() { uploads++; }
        }
        ImageState image = new ImageState(); image.animation = () -> image.updates++;
        Recording animated = new Recording(); animated.badgeHandle = (ImageTexture)() -> image;
        check(module.renderBadge(animated, 0, 0, SELF, input(List.of(), 2, decorations)) && image.used && animated.textures.isEmpty() && animated.flush == 1,
                "unready texture marks used and outer hook succeeds without drawing");
        image.ready = true;
        module.renderBadge(animated, 0, 0, SELF, input(List.of(), 2, decorations));
        check(image.updates == 1 && image.uploads == 1 && animated.textures.size() == 1, "ready animated texture updates then uploads then draws");
        image.animation = null;
        module.renderBadge(animated, 0, 0, SELF, input(List.of(), 2, decorations));
        check(image.updates == 1 && image.uploads == 1 && animated.textures.size() == 2, "null animation still draws without update/upload");
        Recording broken = new Recording(); broken.failTexture = true;
        try { Tab.renderLogo(broken, 0, 0, 8, SELF, input(List.of(), 2, decorations)); throw new AssertionError("service failure must propagate"); }
        catch (IllegalStateException expected) { check(broken.pushes == broken.pops && broken.begin == broken.finish, "restore icon state on service failure"); }

        // This is a typed adapter fixture, NOT evidence for a native column/heart algorithm.
        Player self = player(SELF, "Self", 100), other = player(OTHER, "Other", 501);
        Text rich = new Text() {}; // Rich payload must survive without a string conversion.
        Entry first = new Entry(self, new Rect(0, 0, 100, 9), text(rich), new PositionedHead(self.head(), 0, 0, 8),
                new CosmeticSlot(10, 0), new CosmeticSlot(20, 0), new PingSlot(100, 0, List.of(sprite("ping"))),
                new HeartScore(List.of(sprite("heart-full"), sprite("heart-half")), List.of(text(new PlainText("10")))));
        Entry second = new Entry(other, null, text(other.displayName()), null, null, null,
                new PingSlot(100, 9, List.of(sprite("hidden-ping"))), new NumberScore(text(new PlainText("42"))));
        ListLayout supplied = new ListLayout(new Pane(new Rect(0, 0, 100, 9), List.of(text(new PlainText("Header")))),
                new Rect(0, 9, 100, 18), List.of(new Column(List.of(first)), new Column(List.of(second))),
                new Pane(new Rect(0, 27, 100, 9), List.of(text(new PlainText("Footer")))));
        Input listInput = input(List.of(other, self), 2, decorations);
        Recording list = new Recording();
        module.renderPlayerList(list, () -> listInput, (snapshot, policy, metrics) -> {
            check(snapshot.players().get(0) == other && policy.hideNpc() && policy.moveSelfToTop() && policy.iconsOnRight(), "raw order and recovered policies passed to native compositor");
            check(policy.enabled() && policy.nameColor() == -65536 && policy.nameShadow(), "module/name settings available to native formatter");
            check(policy.displayPingAsNumber() && !policy.hidePing() && policy.hidePingIfOver500(),
                    "native compositor receives ping visibility and numeric-width policies");
            check(metrics.richTextWidth(rich) == 42 && metrics.richFontHeight() == 9 && metrics.wrapText(rich, 100).get(0) == rich,
                    "layout adapter can access native rich-text measurements and wrapping without flattening");
            return supplied;
        });
        check(list.text.get(1).text() == rich && list.heads.equals(List.of(self.head())), "rich component identity and textured head survive paint");
        check(list.sprites.size() == 2 && list.sprites.get(0).resource().equals("heart-full") && list.sprites.get(1).resource().equals("heart-half"), "heart glyph sprites rendered; over-500 icon omitted");
        check(list.pings.size() == 1 && list.pings.get(0).text.equals("100"), "numeric ping used in composed list");
        check(list.fills.equals(List.of(Integer.MIN_VALUE, Integer.MIN_VALUE, 536870912, Integer.MIN_VALUE)), "separate header/body/row/footer fills");
        settings.disableHeader = true; settings.disableFooter = true; settings.displayPlayerHead = false;
        settings.displayPingAsNumber = false;
        Recording suppressed = new Recording(); module.paintLayout(suppressed, supplied, listInput);
        check(suppressed.heads.isEmpty() && suppressed.fills.size() == 2 && suppressed.sprites.stream().anyMatch(s -> s.resource().equals("ping")), "header/footer/head options and vanilla sprite fallback");
        try { module.renderPlayerList(new Recording(), () -> listInput, null); throw new AssertionError("missing compositor must fail"); }
        catch (UnsupportedOperationException expected) { check(expected.getMessage().contains("ordering/filtering"), "explicit unresolved native compositor boundary"); }
        geometryAudit(decorations);
        System.out.println("TabTest: " + checks + " checks passed; supplied layout fixtures do not establish native list/heart parity.");
    }

    private static void geometryAudit(DecorationProvider decorations) {
        Settings settings = new Settings(); settings.displayPingAsNumber = true;
        Tab module = new Tab(settings);
        Recording doubled = new Recording();
        Tab.renderLogo(doubled, 10.2f, 20.2f, 16, SELF, input(List.of(), 1, decorations));
        check(doubled.textures.equals(List.of(new Texture("lunar:logo/logo-16x16.png", 10.2f, 20.2f, 16, 16, 0xff112233),
                new Texture("lunar:icons/add-64x64.png", 20, 23, 6, 6, 0xff445566))),
                "size/8 affects logo selection and plus offsets; base texture coordinates stay unsnapped");
        Recording fractional = new Recording();
        Tab.renderLogo(fractional, 10.2f, 20.2f, 5, SELF, input(List.of(), 5, decorations));
        check(fractional.textures.equals(List.of(new Texture("lunar:logo/logo-24x24.png", 10.2f, 20.2f, 5, 5, 0xff112233),
                new Texture("lunar:icons/add-64x64.png", 13.5f, 21, 2, 2, 0xff445566))),
                "fractional cosmetic size retains independent 3,5,1.5 offsets and half-pixel rounding");
        Recording halfTie = new Recording();
        Tab.renderLogo(halfTie, 0, 0, 12, SELF, input(List.of(), 3, decorations));
        check(halfTie.textures.get(0).resource.equals("lunar:logo/logo-100x100.png"),
                "Math.round GUI-scale 4.5 selects default logo resource");
        for (int version : new int[]{30, 31}) {
            Recording modern = new Recording(); modern.version = version;
            Tab.renderLogo(modern, 10.2f, 20.2f, 5, SELF, input(List.of(), 5, decorations));
            check(modern.textures.equals(List.of(new Texture("lunar:logo/logo-24x24.png", 10, 20, 5, 5, 0xff112233),
                    new Texture("lunar:icons/add-64x64.png", 14, 21, 2, 2, 0xff445566))),
                    "m_09547 version " + version + " rounds the pre-snapped plus destination again");
            Tab.renderBadge(modern, 12.25f, -7.75f, 5.5f, SELF, input(List.of(), 2, decorations));
            check(modern.textures.get(2).equals(new Texture("badge:test", 12, -8, 6, 6, -1)),
                    "m_09547 version " + version + " rounds badge origin and each size independently");
        }
        Recording badge = new Recording();
        Tab.renderBadge(badge, 12.25f, -7.75f, 5.5f, SELF, input(List.of(), 2, decorations));
        check(badge.textures.equals(List.of(new Texture("badge:test", 12.25f, -7.75f, 5.5f, 5.5f, -1))),
                "static badge hook preserves caller coordinates; instance-only x+1 is not duplicated");
        Recording ping = new Recording(); ping.pingGlyphWidth = 3.25f;
        module.renderPing(ping, 123, 117.125f, -2.25f, STATIC_COLORS);
        check(ping.pings.equals(List.of(new Ping("123", 107.375f, -2.25f, -171, PingFontPath.UNSHADOWED_09493))),
                "numeric ping subtracts native float width with no added text/icon gap or baseline shift");

        // Coordinates are deliberately asymmetric adapter outputs, not reconstructed native tab spacing.
        Player self = player(SELF, "Self", 123), other = player(OTHER, "Other", 64);
        PositionedText firstName = new PositionedText(self.displayName(), 17.25f, 31.75f, -1, true);
        PositionedText secondName = new PositionedText(other.displayName(), 167.75f, 42.25f, -1, true);
        PositionedText score = new PositionedText(new PlainText("42"), 113.5f, 31.75f, -1, false);
        PositionedText header1 = new PositionedText(new PlainText("Header 1"), 33.5f, 2.25f, -1, true);
        PositionedText header2 = new PositionedText(new PlainText("Header 2"), 34.25f, 12.75f, -1, true);
        PositionedText footer = new PositionedText(new PlainText("Footer"), 22.5f, 93.25f, -1, false);
        PositionedHead head = new PositionedHead(self.head(), 7.25f, 30.25f, 8);
        Sprite heart = new Sprite("heart", 263.25f, 42.25f, 9, 9, 16, 0, 9, 9, 256, 256, -1);
        Rect headerBounds = new Rect(3.25f, .5f, 297.5f, 24.25f);
        Rect bodyBounds = new Rect(4.5f, 28.25f, 296.25f, 61.5f);
        Rect firstRow = new Rect(5.25f, 30.5f, 139.75f, 9.5f);
        Rect secondRow = new Rect(155.5f, 41.25f, 140.25f, 10);
        Rect footerBounds = new Rect(2.5f, 91.75f, 298, 13.5f);
        Entry first = new Entry(self, firstRow, firstName, head, new CosmeticSlot(98.25f, 31.5f),
                new CosmeticSlot(107.25f, 31.5f), new PingSlot(144.5f, 31.75f, List.of()), new NumberScore(score));
        Entry second = new Entry(other, secondRow, secondName, null, null, null,
                new PingSlot(294.25f, 42.25f, List.of()), new HeartScore(List.of(heart), List.of()));
        ListLayout supplied = new ListLayout(new Pane(headerBounds, List.of(header1, header2)), bodyBounds,
                List.of(new Column(List.of(first)), new Column(List.of(second))), new Pane(footerBounds, List.of(footer)));
        Recording list = new Recording();
        module.paintLayout(list, supplied, input(List.of(self, other), 2, decorations));
        check(list.fillBounds.equals(List.of(headerBounds, bodyBounds, firstRow, secondRow, footerBounds)),
                "adapter panel bounds and asymmetric column/row spacing are passed through exactly");
        check(list.text.equals(List.of(header1, header2, firstName, score, secondName, footer))
                && list.positionedHeads.equals(List.of(head)) && list.sprites.equals(List.of(heart)),
                "adapter multiline spacing, text/head gap, scores and heart positions receive no extra scalar padding");
        check(list.pings.equals(List.of(new Ping("123", 132.5f, 31.75f, -171, PingFontPath.UNSHADOWED_09493),
                new Ping("64", 286.25f, 42.25f, -171, PingFontPath.UNSHADOWED_09493)))
                && list.textures.get(0).x == 98.25f && list.textures.get(0).y == 31.5f
                && list.badgeX == 108.25f,
                "each column keeps supplied ping edge/cosmetic gap with badge x+1 applied once");
    }
}
