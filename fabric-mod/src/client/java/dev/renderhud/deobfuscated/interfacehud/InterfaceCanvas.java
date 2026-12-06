package dev.renderhud.deobfuscated.interfacehud;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.lunarmodules.modules.bossbar.Bossbar;
import dev.lunarmodules.modules.scoreboard.Scoreboard;
import dev.lunarmodules.modules.tab.Tab;
import dev.lunarmodules.modules.titles.TitlesModule;
import dev.renderhud.deobfuscated.interfacehud.mixin.BossBarHudAccess;
import dev.renderhud.inventorypack.render.PortableDrawContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.PlayerSkinDrawer;
import net.minecraft.client.gui.hud.ClientBossBar;
import net.minecraft.entity.boss.BossBar;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;

import java.util.List;
import java.util.Map;
import java.util.UUID;

/** Frame-scoped native primitives; the portable painters retain layout and draw order. */
final class InterfaceCanvas implements Bossbar.Canvas, Scoreboard.Canvas, TitlesModule.Canvas, Tab.Canvas, AutoCloseable {
    private final MinecraftClient client;
    private final DrawContext context;
    private final PortableDrawContext draw;
    private final Map<UUID, ClientBossBar> bosses;
    InterfaceCanvas(DrawContext context) { this(context, Map.of()); }
    InterfaceCanvas(DrawContext context, Map<UUID, ClientBossBar> bosses) {
        this.client = MinecraftClient.getInstance(); this.context = context; this.bosses = bosses;
        draw = new PortableDrawContext(client, context);
    }
    void physicalCoordinates() { float factor = (float)(1 / client.getWindow().getScaleFactor()); draw.scale(factor, factor, 1); }
    @Override public int mcVersion() { return 28; }
    @Override public float textWidth(Bossbar.Text text) { return width(text); }
    @Override public float textWidth(Scoreboard.Text text) { return width(text); }
    @Override public float textWidth(TitlesModule.Component text) { return width(text); }
    @Override public float textWidth(String text) { return client.textRenderer.getWidth(text); }
    private float width(Object text) { return client.textRenderer.getWidth(NativeHudText.unwrap(text)); }
    @Override public int fontHeight() { return client.textRenderer.fontHeight; }
    @Override public double positionGridFactor() { return client.getWindow().getScaleFactor(); }
    @Override public void push() { draw.push(); }
    @Override public void push(float x, float y, float scale) { draw.push(x, y, scale); }
    @Override public void pop() { draw.pop(); }
    @Override public void transform(float x, float y, float scale) { draw.scale(scale, scale, 1); draw.translate(x, y, 0); }
    @Override public void translate(float x, float y, float z) { draw.translate(x, y, z); }
    @Override public void scale(float x, float y, float z) { draw.scale(x, y, z); }
    @Override public void depth(double z) { draw.translate(0, 0, z); }
    private void text(Object component, float x, float y, int argb, boolean shadow) {
        if ((argb >>> 24) == 0) return;
        draw.flush(); draw.push();
        try { draw.translate(x, y, 0); context.drawText(client.textRenderer, NativeHudText.unwrap(component), 0, 0, argb, shadow); draw.flush(); }
        finally { draw.pop(); }
    }
    @Override public void text(Bossbar.Text text, float x, float y, int argb, boolean shadow) { text((Object)text, x, y, argb, shadow); }
    @Override public void text(Scoreboard.Text text, float x, float y, int argb, boolean shadow) { text((Object)text, x, y, argb, shadow); }
    @Override public void text(TitlesModule.Component text, float x, float y, int argb, boolean shadow, TitlesModule.DrawPath path) { text((Object)text, x, y, argb, shadow); }
    @Override public void fill(float x, float y, float width, float height, int argb) { draw.fill(x, y, width, height, argb); }
    @Override public void gradient(float x, float y, float width, float height, int tl, int tr, int br, int bl) { draw.gradient(x, y, width, height, tl, tr, br, bl); }
    @Override public void resetColor() { draw.flush(); RenderSystem.setShaderColor(1, 1, 1, 1); }
    @Override public void texture(String resource, float x, float y, int u, int v, int width, int height, int argb) {
        draw.textureRegion(resource, x, y, width, height, u / 256f, v / 256f, (u + width) / 256f, (v + height) / 256f, argb);
    }
    @Override public void bossBar(Bossbar.Boss boss, float x, float y, float red, float green, float blue) {
        ClientBossBar nativeBoss = bosses.get(UUID.fromString(boss.id()));
        if (nativeBoss == null) return;
        int tint = 0xff000000 | (Math.round(red * 255) << 16) | (Math.round(green * 255) << 8) | Math.round(blue * 255);
        barPass(nativeBoss, x, y, 182, BossBarHudAccess.interfacehud$backgrounds(), BossBarHudAccess.interfacehud$notchedBackgrounds(), tint);
        int progress = MathHelper.lerpPositive(nativeBoss.getPercent(), 0, 182);
        if (progress > 0) barPass(nativeBoss, x, y, progress, BossBarHudAccess.interfacehud$progress(), BossBarHudAccess.interfacehud$notchedProgress(), tint);
    }
    private void barPass(ClientBossBar boss, float x, float y, int width, Identifier[] textures, Identifier[] notched, int tint) {
        sprite(textures[boss.getColor().ordinal()], x, y, width, tint);
        if (boss.getStyle() != BossBar.Style.PROGRESS) sprite(notched[boss.getStyle().ordinal() - 1], x, y, width, tint);
    }
    private void sprite(Identifier id, float x, float y, int width, int tint) {
        var sprite = client.getGuiAtlasManager().getSprite(id);
        float right = sprite.getMinU() + (sprite.getMaxU() - sprite.getMinU()) * width / 182f;
        draw.textureRegion(sprite.getAtlasId().toString(), x, y, width, 5, sprite.getMinU(), sprite.getMinV(), right, sprite.getMaxV(), tint);
    }
    @Override public void beginDecoration() { draw.flush(); }
    @Override public void finishDecoration() { resetColor(); }
    @Override public void flushBadgeIfImmediate() { draw.flush(); }
    @Override public void texture(String resource, float x, float y, float width, float height, int tint) { draw.texture(resource, x, y, width, height, tint); }
    @Override public Tab.Texture badgeTexture(Tab.Badge badge) { return null; }
    @Override public float pingTextWidth(String text) { return textWidth(text); }
    @Override public void pingText(String text, float x, float y, int argb, Tab.PingFontPath path) { draw.text(text, x, y, argb, path == Tab.PingFontPath.SHADOW_DRAW); }
    @Override public float richTextWidth(Tab.Text text) { return width(text); }
    @Override public float richFontHeight() { return fontHeight(); }
    @Override public List<NativeHudText> wrapText(Tab.Text text, float maxWidth) {
        // No portable list compositor is installed: vanilla performs its native OrderedText wrapping.
        throw new UnsupportedOperationException("The native PlayerListHud owns wrapping");
    }
    @Override public void richText(Tab.Text text, float x, float y, int argb, boolean shadow) { text((Object)text, x, y, argb, shadow); }
    @Override public void playerHead(Tab.Head head, float x, float y, float size) {
        draw.flush(); draw.push();
        try { draw.translate(x, y, 0); draw.scale(size / 8, size / 8, 1); PlayerSkinDrawer.draw(context, Identifier.of(head.skinResource()), 0, 0, 8, head.hat(), head.upsideDown(), -1); draw.flush(); }
        finally { draw.pop(); }
    }
    @Override public void sprite(Tab.Sprite sprite) {
        draw.textureRegion(sprite.resource(), sprite.x(), sprite.y(), sprite.width(), sprite.height(), sprite.u() / sprite.textureWidth(), sprite.v() / sprite.textureHeight(),
                (sprite.u() + sprite.sourceWidth()) / sprite.textureWidth(), (sprite.v() + sprite.sourceHeight()) / sprite.textureHeight(), sprite.tint());
    }
    @Override public void close() { draw.close(); }
}
