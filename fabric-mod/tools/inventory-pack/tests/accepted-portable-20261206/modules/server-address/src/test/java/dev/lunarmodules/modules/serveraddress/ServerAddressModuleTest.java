package dev.lunarmodules.modules.serveraddress;

import dev.lunarmodules.core.Anchor;
import dev.lunarmodules.core.HudColor;
import dev.lunarmodules.core.HudPlacement;
import dev.lunarmodules.core.TextAlignment;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import javax.imageio.ImageIO;

/** ServerAddress2.m_15366/m_15191/m_16876..m_16879 and C_04879.m_26461 fixtures. */
public final class ServerAddressModuleTest {
    private static int assertions;
    private static final ServerAddressModule.ReplayValues LIVE = ServerAddressModule.ReplayValues.live();
    public static void main(String[] args) throws Exception {
        valuesAndRender();
        colorsAndAlignment();
        rightAnchor();
        absoluteCoordinates();
        fractionalBounds();
        lifecycle();
        decoder();
        System.out.println("ServerAddressModuleTest: " + assertions + " assertions passed");
    }

    private static void valuesAndRender() {
        ServerAddressModule module = new ServerAddressModule();
        Environment env = new Environment();
        eq(false, module.settings.hud.enabled);
        eq(true, module.settings.serverIcon);
        eq(false, module.settings.hud.effectiveStaticWidth("HOST"));
        eq("HOST:25565", module.value(env, () -> "'s World", LIVE, false));
        env.owner = "Alex";
        eq("Alex's World", module.value(env, () -> "'s World", LIVE, false));
        env.data = null;
        eq("", module.value(env, () -> "'s World", LIVE, false));
        eq("na.lunar.gg", module.value(env, () -> "'s World", LIVE, true));
        List<String> intercepted = new ArrayList<>();
        eq("hidden", module.value(env, () -> "'s World", (id, key, value) -> {
            intercepted.add(id + "/" + key + "/" + value); return "hidden";
        }, true));
        eq(List.of("SERVER_ADDRESS/ip/na.lunar.gg"), intercepted);
        RecordingCanvas canvas = new RecordingCanvas();
        eq(null, module.render(canvas, env, () -> "'s World", LIVE, false, 800, 600));
        eq(0, canvas.draws.size());
        env.data = new ServerAddressModule.ServerData("HOST:25565", null);
        env.owner = null;
        var layout = module.render(canvas, env, () -> "'s World", LIVE, false, 800, 600);
        eq("HOST:25565", layout.text());
        eq(86.0f, layout.placement().width()); // 10 * 6 + 8 + 18 icon
        eq(18.0f, layout.placement().height());
        eq(72.0f, layout.placement().x());
        eq(68.0f, layout.placement().y());
        eq(22.0f, layout.textX());
        near(5.574468f, layout.textY());
        eq(ServerAddressModule.UNKNOWN_SERVER, layout.icon());
        eq(18.0f, canvas.icons.get(0).width());
        eq(18.0f, canvas.icons.get(0).height());
        eq(0, canvas.depth);
        module.settings.hud.backgroundWidth = 999;
        eq(86.0f, module.render(canvas, env, () -> "", LIVE, false, 800, 600).placement().width());

        module.settings.hud.background = false;
        module.settings.hud.border = true;
        module.settings.hud.bracketColor = 0xff00ff00;
        canvas.fills.clear();
        canvas.draws.clear();
        layout = module.render(canvas, env, () -> "", LIVE, false, 800, 600);
        eq("[HOST:25565]", layout.text());
        eq(98.0f, layout.placement().width());
        eq(18.0f, layout.placement().height()); // custom renderer uses backgroundHeight even when transparent
        eq(0, canvas.fills.size()); // border only lives inside background branch
        eq(List.of("[", "HOST:25565", "]"), canvas.draws.stream().map(Draw::text).toList());
        eq(0xff00ff00, canvas.draws.get(0).color());
        eq(94.0f, canvas.draws.get(0).x());
        eq(100.0f, canvas.draws.get(1).x());
        module.settings.serverIcon = false;
        canvas.icons.clear();
        layout = module.render(canvas, env, () -> "", LIVE, false, 800, 600);
        eq(80.0f, layout.placement().width());
        eq(null, layout.icon());
        eq(0, canvas.icons.size());
        eq(4.0f, layout.textX());
        module.settings.hud.background = true;
        module.settings.hud.backgroundHeight = 22;
        canvas.fills.clear();
        layout = module.render(canvas, env, () -> "", LIVE, false, 800, 600);
        eq(68.0f, layout.placement().width());
        eq(22.0f, layout.placement().height());
        eq(5, canvas.fills.size());
        eq(71.0f, canvas.fills.get(1).x());

        ServerAddressModule anchored = new ServerAddressModule();
        anchored.settings.hud.anchor = Anchor.BOTTOM_RIGHT;
        anchored.settings.hud.x = anchored.settings.hud.y = 0;
        var first = anchored.render(canvas, env, () -> "", LIVE, false, 800, 600);
        eq(798.0f, first.placement().x()); // original first anchor sees zero dimensions
        var second = anchored.render(canvas, env, () -> "", LIVE, false, 800, 600);
        eq(712.0f, second.placement().x());
        eq(580.0f, second.placement().y());
    }

    private static void lifecycle() {
        ServerAddressModule module = new ServerAddressModule();
        Environment env = new Environment();
        BufferedImage image = new BufferedImage(1, 1, BufferedImage.TYPE_INT_ARGB);
        int[] decodes = {0};
        ServerAddressModule.IconDecoder decoder = encoded -> { decodes[0]++; return Optional.of(image); };
        Textures textures = new Textures();
        env.data = new ServerAddressModule.ServerData("host", "encoded");
        module.onEnabledChanged(false, env, decoder);
        eq(0, decodes[0]);
        module.onEnabledChanged(true, env, decoder);
        eq(1, decodes[0]);
        eq(true, module.hasPendingImage());
        eq(null, module.dynamicTexture());
        module.onTick(textures);
        eq(List.of("upload:server-icon-thumbnail"), textures.events);
        eq(false, module.hasPendingImage());
        eq(new ServerAddressModule.TextureId("dynamic", "1"), module.dynamicTexture());
        module.onTick(textures);
        eq(1, textures.events.size());
        module.onServerChanged(env, decoder);
        module.onTick(textures);
        eq(List.of("upload:server-icon-thumbnail", "delete:1", "upload:server-icon-thumbnail"), textures.events);
        module.onEnabledChanged(false, env, decoder);
        eq(new ServerAddressModule.TextureId("dynamic", "2"), module.dynamicTexture());
        module.onDisconnect(textures);
        eq(null, module.dynamicTexture());
        eq("delete:2", textures.events.get(3));

        module.onServerChanged(env, decoder);
        module.onServerChanged(env, encoded -> Optional.empty());
        eq(true, module.hasPendingImage()); // failed decode leaves previous pending image
        module.onDisconnect(textures);
        eq(true, module.hasPendingImage()); // disconnect does not cancel pending upload
        module.onTick(textures);
        eq(new ServerAddressModule.TextureId("dynamic", "3"), module.dynamicTexture());
        env.data = new ServerAddressModule.ServerData("host", "");
        int events = textures.events.size();
        module.onServerChanged(env, decoder);
        eq(null, module.dynamicTexture());
        eq(events, textures.events.size()); // original absent-icon path forgets without deletion
        env.data = new ServerAddressModule.ServerData("host", "encoded");
        module.onServerChanged(env, decoder);
        env.data = null;
        module.onServerChanged(env, decoder);
        eq(true, module.hasPendingImage());
        module.onTick(textures);
        eq(new ServerAddressModule.TextureId("dynamic", "4"), module.dynamicTexture());
        RecordingCanvas canvas = new RecordingCanvas();
        env.data = new ServerAddressModule.ServerData("host", null);
        eq(module.dynamicTexture(), module.render(canvas, env, () -> "", LIVE, false, 800, 600).icon());
    }

    private static void colorsAndAlignment() {
        ServerAddressModule module = new ServerAddressModule();
        Environment env = new Environment();
        env.data = new ServerAddressModule.ServerData("HOST", null);
        RecordingCanvas canvas = new RecordingCanvas();
        module.settings.hud.textAlignment = TextAlignment.LEFT;
        module.settings.hud.background = false;
        eq(18.0f, module.render(canvas, env, () -> "", LIVE, false, 800, 600).textX());
        module.settings.hud.textAlignment = TextAlignment.RIGHT;
        eq(26.0f, module.render(canvas, env, () -> "", LIVE, false, 800, 600).textX());
        module.settings.hud.background = true;
        module.settings.hud.textAlignment = TextAlignment.CENTER;
        List<Float> textPositions = new ArrayList<>();
        module.settings.hud.textColorEffect = new HudColor() {
            public boolean animated() { return true; }
            public int at(float position) { textPositions.add(position); return 0xff000000 | (int) position; }
        };
        List<Float> backgroundPositions = new ArrayList<>();
        module.settings.hud.backgroundColorEffect = position -> {
            backgroundPositions.add(position); return 0xff123456;
        };
        List<Float> borderPositions = new ArrayList<>();
        module.settings.hud.border = true;
        module.settings.hud.borderColorEffect = new HudColor() {
            public boolean animated() { return true; }
            public int at(float position) { borderPositions.add(position); return 0xff000000 | (int) position; }
        };
        canvas.draws.clear();
        var layout = module.render(canvas, env, () -> "", LIVE, false, 800, 600);
        eq(List.of("H", "O", "S", "T"), canvas.draws.stream().map(Draw::text).toList());
        near(167.57446f, textPositions.get(0));
        near(185.57446f, textPositions.get(3));
        eq(94.0f, canvas.draws.get(0).x());
        eq(112.0f, canvas.draws.get(3).x());
        eq(List.of(190f, 190f), backgroundPositions);
        eq(List.of(158f, 209f, 190f, 139f), borderPositions);
        eq(50.0f, layout.placement().width());
        eq(5, canvas.gradients.size());
        module.settings.hud.textColorEffect = null;
        module.settings.hud.textColor = 0x00010203;
        canvas.draws.clear();
        module.render(canvas, env, () -> "", LIVE, false, 800, 600);
        eq(0x04010203, canvas.draws.get(0).color()); // C_04929.m_26604 minimum alpha
    }

    private static void decoder() throws Exception {
        BufferedImage image = new BufferedImage(2, 3, BufferedImage.TYPE_INT_ARGB);
        image.setRGB(1, 2, 0xff123456);
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        ImageIO.write(image, "png", bytes);
        String encoded = Base64.getEncoder().encodeToString(bytes.toByteArray());
        var decoder = new ServerAddressModule.ImageIoIconDecoder(error -> { throw new AssertionError(error); });
        BufferedImage decoded = decoder.decodeBase64(" \n" + encoded + "\r\t").orElseThrow();
        eq(2, decoded.getWidth()); // original helper does not coerce icons to 64x64
        eq(3, decoded.getHeight());
        eq(0xff123456, decoded.getRGB(1, 2));
        eq(Optional.empty(), decoder.decodeBase64(Base64.getEncoder().encodeToString(new byte[] {1, 2, 3})));
        boolean rejected = false;
        try { decoder.decodeBase64("data:image/png;base64," + encoded); } catch (IllegalArgumentException expected) { rejected = true; }
        eq(true, rejected); // original input is plain Base64, not a data URL
    }

    private static void rightAnchor() {
        ServerAddressModule module = new ServerAddressModule();
        module.settings.hud.anchor = Anchor.TOP_RIGHT;
        module.settings.hud.x = module.settings.hud.y = 0;
        Environment env = new Environment();
        env.data = new ServerAddressModule.ServerData("A", null);
        RecordingCanvas canvas = new RecordingCanvas();
        var first = module.render(canvas, env, () -> "", LIVE, false, 800, 600);
        eq(798.0f, first.placement().x());
        eq(32.0f, first.placement().width());
        eq(766.0f, module.render(canvas, env, () -> "", LIVE, false, 800, 600).placement().x());
        env.data = new ServerAddressModule.ServerData("LONG", null);
        var changed = module.render(canvas, env, () -> "", LIVE, false, 800, 600);
        eq(766.0f, changed.placement().x());
        eq(50.0f, changed.placement().width());
        eq(748.0f, module.render(canvas, env, () -> "", LIVE, false, 800, 600).placement().x());
        env.data = null;
        eq(null, module.render(canvas, env, () -> "", LIVE, false, 800, 600));
        env.data = new ServerAddressModule.ServerData("A", null);
        eq(748.0f, module.render(canvas, env, () -> "", LIVE, false, 800, 600).placement().x());
    }

    /** C_04309 + C_03218: font arguments are absolute before the font bridge quantizes its return. */
    private static void absoluteCoordinates() {
        float[][] offsets = {{0.125f, -23.875f, 1.25f, 0}, {-31.375f, 14.125f, 0.75f, 0}, {13.25f, -8.75f, 1.5f, 2}};
        for (Anchor anchor : Anchor.values()) for (float[] offset : offsets) {
            for (TextAlignment alignment : TextAlignment.values()) {
                for (boolean background : new boolean[] {false, true}) for (boolean icon : new boolean[] {false, true}) {
                    ServerAddressModule module = new ServerAddressModule();
                    var hud = module.settings.hud;
                    hud.anchor = anchor;
                    hud.x = offset[0]; hud.y = offset[1]; hud.scale = offset[2]; hud.positionGridFactor = offset[3];
                    hud.background = background; hud.textAlignment = alignment; hud.textShadow = !icon;
                    module.settings.serverIcon = icon;
                    List<Float> samples = new ArrayList<>();
                    hud.textColorEffect = new HudColor() {
                        public boolean animated() { return true; }
                        public int at(float position) { samples.add(position); return -1; }
                    };
                    hud.bracketColorEffect = position -> { samples.add(position); return -1; };
                    Environment env = new Environment();
                    RecordingCanvas canvas = new RecordingCanvas();
                    canvas.glyphWidth = 5.55f; canvas.quantized = true;
                    float oldWidth = 0, oldHeight = 0;
                    for (String value : new String[] {"AB", "LONG", "LONG"}) {
                        canvas.clear(); samples.clear();
                        env.data = new ServerAddressModule.ServerData(value, null);
                        HudPlacement source = HudPlacement.calculate(anchor, 853, 487, oldWidth, oldHeight,
                                offset[0], offset[1], offset[2]);
                        if (offset[3] > 0) source = source.pixelAligned(offset[3]);
                        String displayed = background ? value : "[" + value + "]";
                        float measured = canvas.textWidth(displayed), h = 18;
                        float w = measured + 8 + (icon ? h : 0);
                        float areaX = source.x(), areaWidth = w;
                        if (icon) { areaX += h; areaWidth -= h; }
                        float x = switch (alignment) {
                            case LEFT -> areaX + (background ? 4.0f : 0.0f);
                            case CENTER -> areaX + areaWidth / 2 - measured / 2;
                            case RIGHT -> areaX + areaWidth - (background ? 4.0f : 0.0f) - measured;
                        };
                        float y = source.y() + (h / 1.88f - canvas.fontHeight() / 2 + 0.5f);
                        var layout = module.render(canvas, env, () -> "", LIVE, false, 853, 487);
                        eq(source.x(), layout.placement().x()); eq(source.y(), layout.placement().y());
                        eq(w, layout.placement().width());
                        eq(List.of(new Push(0, 0, offset[2])), canvas.pushes);
                        eq(displayed.length(), canvas.draws.size());
                        List<Float> expectedSamples = new ArrayList<>();
                        float cursor = x;
                        for (int i = 0; i < displayed.length(); i++) {
                            Draw draw = canvas.draws.get(i);
                            eq(String.valueOf(displayed.charAt(i)), draw.text());
                            eq(cursor, draw.x()); eq(y, draw.y());
                            expectedSamples.add(cursor + y);
                            float end = (float) (int) (cursor + canvas.textWidth(draw.text())) + (hud.textShadow ? 1 : 0);
                            eq(end, canvas.ends.get(i));
                            cursor = end;
                            if (hud.textShadow) cursor--;
                        }
                        eq(expectedSamples, samples);
                        if (background) {
                            Gradient bg = canvas.gradients.get(0);
                            float iconWidth = icon ? h : 0;
                            eq(areaX - iconWidth, bg.x()); eq(source.y(), bg.y());
                            eq(areaWidth + iconWidth, bg.width()); eq(h, bg.height());
                        }
                        if (icon) eq(List.of(new Icon(ServerAddressModule.UNKNOWN_SERVER, areaX - h, source.y(), h, h)), canvas.icons);
                        else eq(List.of(), canvas.icons);
                        eq(0, canvas.depth);
                        oldWidth = w; oldHeight = h;
                    }
                }
            }
        }
    }

    private static void fractionalBounds() {
        ServerAddressModule module = new ServerAddressModule();
        var hud = module.settings.hud;
        hud.x = 0.125f; hud.y = -23.875f; hud.scale = 1.25f;
        hud.border = true; hud.borderThickness = 0.7f;
        List<Float> border = new ArrayList<>(), background = new ArrayList<>();
        hud.borderColorEffect = new HudColor() {
            public boolean animated() { return true; }
            public int at(float position) { border.add(position); return 0xff123456; }
        };
        hud.backgroundColorEffect = position -> { background.add(position); return -1; };
        Environment env = new Environment();
        env.data = new ServerAddressModule.ServerData("AB", null);
        RecordingCanvas canvas = new RecordingCanvas();
        canvas.glyphWidth = 5.55f; canvas.quantized = true;
        var layout = module.render(canvas, env, () -> "", LIVE, false, 853, 487);
        var p = layout.placement();
        float x0 = p.x() - 0.7f, y0 = p.y() - 0.7f;
        float x1 = p.x() + p.width() + 0.7f, y1 = p.y() + p.height() + 0.7f;
        eq(List.of(x0 + y1, x1 + y1, x1 + y0, x0 + y0), border);
        eq(false, Float.valueOf(x0 + y1).equals(p.x() - 0.7f + p.y() + p.height() + 0.7f));
        float areaX = p.x() + p.height(), areaWidth = p.width() - p.height();
        float bgX = areaX - p.height(), bgWidth = areaWidth + p.height();
        eq(List.of((bgX + bgWidth) + p.y(), bgX + (p.y() + bgWidth)), background);
        eq(bgX, canvas.icons.get(0).x());
        eq(false, Float.valueOf(bgX).equals(p.x())); // preserve source add-then-subtract icon bounds
        float sourceX = areaX + areaWidth / 2 - canvas.textWidth("AB") / 2;
        eq(sourceX, canvas.draws.get(0).x());
        eq(false, Float.valueOf(sourceX).equals(p.x() + layout.textX()));
        float t = 1.4f, left = bgX - t, right = bgX + bgWidth + t;
        float top = p.y() - t, bottom = p.y() + p.height() + t;
        eq(new Fill(left, top, right - left, p.y() - top, 0xff123456), canvas.fills.get(1));
        eq(new Fill(left, p.y() + p.height(), right - left, bottom - (p.y() + p.height()), 0xff123456), canvas.fills.get(2));
        eq(new Fill(left, p.y(), bgX - left, p.y() + p.height() - p.y(), 0xff123456), canvas.fills.get(3));
        eq(new Fill(bgX + bgWidth, p.y(), right - (bgX + bgWidth), p.y() + p.height() - p.y(), 0xff123456), canvas.fills.get(4));
        hud.borderColorEffect = null;
        canvas.clear();
        ServerAddressPainter.background(canvas, hud, p, bgX, bgWidth);
        eq(List.of(new Fill(left, top, right - left, p.y() - top, hud.borderColor),
                new Fill(left, p.y() + p.height(), right - left, bottom - (p.y() + p.height()), hud.borderColor),
                new Fill(left, p.y(), bgX - left, p.y() + p.height() - p.y(), hud.borderColor),
                new Fill(bgX + bgWidth, p.y(), right - (bgX + bgWidth), p.y() + p.height() - p.y(), hud.borderColor)), canvas.fills.subList(1, 5));

        // C_04338's same-option bracket shortcut samples the actual absoluteX + absoluteY once.
        hud.background = false;
        hud.x = 13.25f; hud.y = 0.125f;
        List<Float> textSamples = new ArrayList<>();
        HudColor same = position -> { textSamples.add(position); return -1; };
        hud.textColorEffect = hud.bracketColorEffect = same;
        canvas.clear();
        layout = module.render(canvas, env, () -> "", LIVE, false, 853, 487);
        Draw draw = canvas.draws.get(0);
        eq(1, canvas.draws.size()); eq("[AB]", draw.text());
        eq(List.of(draw.x() + draw.y()), textSamples);
        eq(false, Float.valueOf(draw.x() + draw.y()).equals(layout.placement().x() + layout.textX()
                + layout.placement().y() + layout.textY()));
        eq(new Push(0, 0, 1.25f), canvas.pushes.get(0));
    }
    private static void eq(Object expected, Object actual) {
        assertions++;
        if (!Objects.equals(expected, actual)) throw new AssertionError("Expected " + expected + ", got " + actual);
    }
    private static void near(float expected, float actual) {
        assertions++;
        if (Math.abs(expected - actual) > 0.00001f) throw new AssertionError("Expected " + expected + ", got " + actual);
    }
    private static final class Environment implements ServerAddressModule.ServerProvider {
        ServerAddressModule.ServerData data = new ServerAddressModule.ServerData("HOST:25565", null);
        String owner;
        public ServerAddressModule.ServerData currentServer() { return data; }
        public String hostedWorldOwner() { return owner; }
    }
    private static final class Textures implements ServerAddressModule.TextureService {
        final List<String> events = new ArrayList<>();
        int uploads;
        public void delete(ServerAddressModule.TextureId id) { events.add("delete:" + id.path()); }
        public ServerAddressModule.TextureId uploadDynamic(String name, BufferedImage image) {
            events.add("upload:" + name);
            return new ServerAddressModule.TextureId("dynamic", Integer.toString(++uploads));
        }
    }
    private record Fill(float x, float y, float width, float height, int color) {}
    private record Draw(String text, float x, float y, int color) {}
    private record Icon(ServerAddressModule.TextureId id, float x, float y, float width, float height) {}
    private record Push(float x, float y, float scale) {}
    private record Gradient(float x, float y, float width, float height, int tl, int tr, int br, int bl) {}
    private static final class RecordingCanvas implements ServerAddressModule.TextureCanvas {
        final List<Fill> fills = new ArrayList<>();
        final List<Draw> draws = new ArrayList<>();
        final List<Icon> icons = new ArrayList<>();
        final List<Gradient> gradients = new ArrayList<>();
        final List<Push> pushes = new ArrayList<>();
        final List<Float> ends = new ArrayList<>();
        float glyphWidth = 6;
        boolean quantized;
        int depth;
        void clear() { fills.clear(); draws.clear(); icons.clear(); gradients.clear(); pushes.clear(); ends.clear(); }
        public float textWidth(String text) { return text.length() * glyphWidth; }
        public float fontHeight() { return 9; }
        public void push(float x, float y, float scale) { depth++; pushes.add(new Push(x, y, scale)); }
        public void pop() { depth--; }
        public void fill(float x, float y, float width, float height, int color) { fills.add(new Fill(x, y, width, height, color)); }
        public void gradient(float x, float y, float width, float height, int tl, int tr, int br, int bl) {
            gradients.add(new Gradient(x, y, width, height, tl, tr, br, bl));
            if (tl == tr && tr == br && br == bl) fill(x, y, width, height, tl);
        }
        public void text(String text, float x, float y, int color, boolean shadow) {
            draws.add(new Draw(text, x, y, color));
            float end = x + textWidth(text);
            if (quantized) end = (int) end;
            ends.add(end + (shadow ? 1 : 0));
        }
        public float drawText(String text, float x, float y, int color, boolean shadow) {
            text(text, x, y, color, shadow);
            return ends.get(ends.size() - 1);
        }
        public void texture(ServerAddressModule.TextureId id, float x, float y, float width, float height, int color) { icons.add(new Icon(id, x, y, width, height)); }
    }
}
