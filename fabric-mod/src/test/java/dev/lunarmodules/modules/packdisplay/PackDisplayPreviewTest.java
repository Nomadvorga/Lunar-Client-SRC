package dev.lunarmodules.modules.packdisplay;

import dev.lunarmodules.core.Anchor;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class PackDisplayPreviewTest {
    @Test
    void realSelectedResourcePackPngReachesBothHudAndEditorAndIconToggle(@TempDir java.nio.file.Path directory) throws Exception {
        var file = PackDisplayTestResourcePack.write(directory.resolve("PackDisplay-Icon-Regression.zip"));
        PackDisplayModule.Pack selected = new PackDisplayModule.Pack() {
            public String name() { return file.getFileName().toString(); }
            public Optional<BufferedImage> image() {
                try (var zip = new java.util.zip.ZipFile(file.toFile()); var input = zip.getInputStream(zip.getEntry("pack.png"))) {
                    return Optional.of(javax.imageio.ImageIO.read(input));
                } catch (java.io.IOException failure) { throw new java.io.UncheckedIOException(failure); }
            }
            public List<String> wrappedDescription(int width) { return List.of("Magenta and cyan pack.png"); }
        };
        var settings = new PackDisplayModule.Settings(); var services = new Services();
        var module = new PackDisplayModule(settings, services, pack("vanilla", false));
        module.setEnabled(true, selected, List.of(selected));
        assertSame(selected, module.selected());
        assertEquals(PackDisplayTestResourcePack.MAGENTA, services.registered.getRGB(0, 0));
        assertEquals(PackDisplayTestResourcePack.CYAN, services.registered.getRGB(16, 0));
        var live = new Canvas(); module.render(live, 640, 360);
        var editor = new Canvas(); module.renderAt(editor, 20, 30);
        assertSame(module.thumbnail(), live.icons.getFirst().texture());
        assertSame(live.icons.getFirst().texture(), editor.icons.getFirst().texture());
        settings.packIcon = false;
        live = new Canvas(); editor = new Canvas();
        module.render(live, 640, 360); module.renderAt(editor, 20, 30);
        assertTrue(live.icons.isEmpty()); assertTrue(editor.icons.isEmpty());
    }
    @Test
    void nativeBuiltinFallbackRemainsVisibleWhenNeitherPackHasPackPng() {
        var settings = new PackDisplayModule.Settings();
        var services = new Services();
        var module = new PackDisplayModule(settings, services, pack("vanilla", false));
        module.setEnabled(true, pack("No icon.zip", false), List.of());
        var canvas = new Canvas();

        var placement = module.render(canvas, 320, 180);

        assertEquals(services.builtin, module.thumbnail());
        assertEquals(services.builtin, canvas.icons.getFirst().texture());
        var editor = new Canvas();
        module.renderAt(editor, 30, 40);
        assertSame(canvas.icons.getFirst().texture(), editor.icons.getFirst().texture());
        assertEquals(placement.height(), canvas.icons.getFirst().width());
        assertEquals(placement.height(), canvas.icons.getFirst().height());
        assertEquals(318, placement.screenX() + placement.screenWidth());
        assertEquals("No icon", canvas.texts.getFirst().value());
    }

    @Test
    void reloadUsesTheCurrentPackImageAndFallsBackAgainWhenItLosesItsIcon() {
        var settings = new PackDisplayModule.Settings();
        var services = new Services();
        var module = new PackDisplayModule(settings, services, pack("vanilla", false));
        var selected = pack("Current.zip", true);
        module.setEnabled(true, selected, List.of(selected));
        assertEquals("pack-display-thumbnail", module.thumbnail().id());
        assertSame(selected, module.selected());

        module.refresh(pack("Current.zip", false), List.of());

        assertEquals(services.builtin, module.thumbnail());
    }

    @Test
    void firstFrameAndSizeChangesKeepRightAnchorAndEditorBoundsOnThePaintedHud() {
        var settings = new PackDisplayModule.Settings();
        settings.hud.scale = 2;
        settings.hud.x = -12;
        settings.hud.y = 8;
        var module = new PackDisplayModule(settings, new Services(), pack("vanilla", false));
        module.setEnabled(true, pack("Short", false), List.of());
        var canvas = new Canvas();
        var first = module.render(canvas, 640, 360);
        assertEquals(624, first.screenX() + first.screenWidth());
        assertEquals(12, first.screenY());
        assertEquals(first.x(), canvas.icons.getFirst().x());
        assertEquals(2, canvas.scale);

        settings.hud.backgroundHeight = 54;
        module.refresh(pack("A much longer pack name", false), List.of());
        canvas = new Canvas();
        var changed = module.render(canvas, 640, 360);
        assertEquals(624, changed.screenX() + changed.screenWidth());
        assertEquals(58, changed.height());
        assertEquals(changed.x(), canvas.icons.getFirst().x());
        assertTrue(changed.width() > first.width());
    }

    @Test
    void realSettingsControlIconDescriptionColorsBackgroundBorderAndPlacement() {
        var settings = new PackDisplayModule.Settings();
        settings.hud.anchor = Anchor.TOP_LEFT;
        settings.hud.x = 10;
        settings.hud.y = 20;
        settings.hud.border = true;
        settings.hud.borderThickness = 1.5f;
        settings.hud.backgroundColor = 0x88112233;
        settings.hud.borderColor = 0xff445566;
        settings.titleReplacement = PackDisplayModule.Replacement.FULL;
        settings.textColor = 0xffaabbcc;
        settings.packDescription = true;
        settings.descriptionReplacement = PackDisplayModule.Replacement.FULL;
        settings.descriptionReplacementColor = 0xff778899;
        var module = new PackDisplayModule(settings, new Services(), pack("vanilla", false));
        module.setEnabled(true, pack("§aCurrent.zip", false), List.of());
        var canvas = new Canvas();

        var placement = module.render(canvas, 640, 360);

        assertEquals(12, placement.x());
        assertEquals(22, placement.y());
        assertEquals(new Text("Current", settings.textColor), canvas.texts.get(0));
        assertEquals(new Text("Pack description", settings.descriptionReplacementColor), canvas.texts.get(1));
        assertEquals(settings.hud.backgroundColor, canvas.fills.getFirst().color());
        assertEquals(4, canvas.fills.stream().filter(fill -> fill.color() == settings.hud.borderColor).count());
        assertEquals(3, canvas.fills.get(1).height());
        assertEquals(1, canvas.icons.size());

        settings.packIcon = false;
        settings.packDescription = false;
        settings.hud.background = false;
        settings.hud.brackets = true;
        canvas = new Canvas();
        var withoutIcon = module.render(canvas, 640, 360);
        assertTrue(canvas.icons.isEmpty());
        assertTrue(canvas.fills.isEmpty());
        assertEquals("[", canvas.texts.getFirst().value());
        assertTrue(withoutIcon.width() < placement.width());
    }

    @Test
    void recoveredOrderSelectsOppositeEndsOfTheNativePriorityList() {
        var settings = new PackDisplayModule.Settings();
        var module = new PackDisplayModule(settings, new Services(), pack("vanilla", false));
        var bottom = pack("Bottom", false);
        var top = pack("Top", true);
        module.setEnabled(true, bottom, List.of(bottom, top));
        assertSame(top, module.selected());

        module.setOrder(PackDisplayModule.Order.LAST, bottom, List.of(bottom, top));

        assertSame(bottom, module.selected());
        settings.hud.enabled = false;
        assertNull(module.render(new Canvas(), 640, 360));
    }

    private static PackDisplayModule.Pack pack(String name, boolean image) {
        return new PackDisplayModule.Pack() {
            public String name() { return name; }
            public Optional<BufferedImage> image() {
                return image ? Optional.of(new BufferedImage(2, 2, BufferedImage.TYPE_INT_ARGB)) : Optional.empty();
            }
            public List<String> wrappedDescription(int width) { return List.of("§bPack description"); }
        };
    }

    private static final class Services implements PackDisplayModule.Services {
        BufferedImage registered;
        final PackDisplayModule.Texture builtin = new PackDisplayModule.Texture("minecraft:textures/misc/unknown_pack.png");
        public PackDisplayModule.Texture registerDynamicTexture(String name, BufferedImage image) { registered = image; return new PackDisplayModule.Texture(name); }
        public PackDisplayModule.Texture fallbackTexture() { return builtin; }
        public String translation(String key) { return "Default"; }
        public void warning(String message) {}
    }

    private record Icon(PackDisplayModule.Texture texture, float x, float y, float width, float height) {}
    private record Fill(float x, float y, float width, float height, int color) {}
    private record Text(String value, int color) {}
    private static final class Canvas implements PackDisplayModule.Canvas {
        final List<Icon> icons = new ArrayList<>();
        final List<Fill> fills = new ArrayList<>();
        final List<Text> texts = new ArrayList<>();
        float scale;
        public float textWidth(String text) { return text.replaceAll("(?i)§[0-9A-FK-OR]", "").length() * 6; }
        public float fontHeight() { return 9; }
        public void push(float x, float y, float scale) { this.scale = scale; }
        public void pop() {}
        public void fill(float x, float y, float width, float height, int color) { fills.add(new Fill(x, y, width, height, color)); }
        public void text(String text, float x, float y, int color, boolean shadow) { texts.add(new Text(text, color)); }
        public float legacyText(String text, float x, float y, int color, boolean shadow) {
            text(text, x, y, color, shadow);
            return x + textWidth(text) + (shadow ? 1 : 0);
        }
        public void texture(PackDisplayModule.Texture texture, float x, float y, float width, float height, int color) {
            icons.add(new Icon(texture, x, y, width, height));
        }
    }
}
