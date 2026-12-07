package dev.lunarmodules.modules.cooldowns;

import dev.lunarmodules.api.HudCanvas;
import dev.lunarmodules.core.Anchor;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CooldownsLayoutTest {
    @Test
    void viewportLayoutReportsActualAnchorOriginAndPaintedBounds() {
        var module = new Cooldowns();
        module.settings.position = Anchor.BOTTOM_LEFT;
        module.settings.x = 10;
        module.settings.y = -8;
        module.settings.scale = 2;
        var layout = module.renderAtViewportLayout(new Canvas(), new Services(), new Items(), 1_000,
                true, 320, 180, 2);

        assertEquals(7, layout.placement().x());
        assertEquals(84, layout.placement().y());
        assertEquals(2, layout.placement().scale());
        assertEquals(52, layout.placement().width());
        assertEquals(88, layout.placement().height());
        assertEquals(layout.placement().width(), layout.size().width());
        assertEquals(layout.placement().height(), layout.size().height());
    }

    private static final class Canvas implements HudCanvas {
        @Override public float textWidth(String text) { return text.length(); }
        @Override public float fontHeight() { return 9; }
        @Override public void push(float x, float y, float scale) {}
        @Override public void pop() {}
        @Override public void fill(float x, float y, float width, float height, int argb) {}
        @Override public void text(String text, float x, float y, int argb, boolean shadow) {}
    }

    private static final class Items implements Cooldowns.ItemRegistry {
        @Override public Cooldowns.Item byId(int id) { return null; }
        @Override public Cooldowns.Item byName(String name) { return new Cooldowns.Item(name, name); }
    }

    private static final class Services implements Cooldowns.RenderServices {
        @Override public void item(HudCanvas canvas, Cooldowns.Item item, float x, float y, float scale, float zLevel) {}
        @Override public void texture(HudCanvas canvas, String resource, float x, float y, float width, float height,
                                      float minU, float minV, float maxU, float maxV, int argb) {}
        @Override public void triangles(HudCanvas canvas, double[] xy, int argb) {}
        @Override public void quad(HudCanvas canvas, double[] xy, int argb) {}
    }
}
