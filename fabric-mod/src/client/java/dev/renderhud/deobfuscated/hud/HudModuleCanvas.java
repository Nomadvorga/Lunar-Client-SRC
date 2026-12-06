package dev.renderhud.deobfuscated.hud;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.lunarmodules.modules.horsestats.HorseStatsModule;
import dev.lunarmodules.modules.itemcounter.ItemCounter;
import dev.lunarmodules.modules.packdisplay.PackDisplayModule;
import dev.lunarmodules.modules.potioneffects.PotionEffects;
import dev.lunarmodules.modules.saturation.SaturationModule;
import dev.lunarmodules.modules.totemcounter.TotemCounterModule;
import dev.renderhud.inventorypack.render.PortableDrawContext;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

import java.util.List;

/** Native primitives for the source-owned HUD painters. No layout decisions live here. */
public final class HudModuleCanvas extends PortableDrawContext implements ItemCounter.Canvas,
        PotionEffects.Canvas, SaturationModule.Canvas, HorseStatsModule.Canvas,
        PackDisplayModule.Canvas, TotemCounterModule.Canvas {
    private float itemDepth;
    public HudModuleCanvas(DrawContext context) { super(context); }
    @Override public void pushDepth(float z) { push(); translate(0, 0, z); }
    @Override public void colorWhite() { flush(); RenderSystem.setShaderColor(1, 1, 1, 1); }
    @Override public float itemDepth() { return itemDepth; }
    @Override public void itemDepth(float value) { itemDepth = value; }
    @Override public void beginItemLighting() { flush(); }
    @Override public void endItemLighting() { flush(); }
    @Override public void endItemLightingAndResetColor() { endItemLighting(); colorWhite(); }
    @Override public void item(ItemCounter.Stack value, int x, int y) { nativeItem(nativeStack(value), x, y); }
    @Override public void item(TotemCounterModule.Item item, int x, int y) {
        nativeItem(item == TotemCounterModule.Item.TOTEM_OF_UNDYING ? new ItemStack(Items.TOTEM_OF_UNDYING) : ItemStack.EMPTY, x, y);
    }
    private void nativeItem(ItemStack stack, int x, int y) {
        flush(); push();
        try { translate(0, 0, itemDepth); context.drawItem(stack, x, y); flush(); }
        finally { pop(); }
    }
    public static ItemStack nativeStack(ItemCounter.Stack value) {
        if (value == null) return ItemStack.EMPTY;
        Identifier id = Identifier.tryParse(value.item().registryName());
        if (id == null || !Registries.ITEM.containsId(id)) return ItemStack.EMPTY;
        ItemStack stack = new ItemStack(Registries.ITEM.get(id), Math.max(1, value.count()));
        if (stack.isDamageable()) stack.setDamage(value.damage());
        if (value.potionType() != null) {
            Identifier potion = Identifier.tryParse(value.potionType());
            if (potion != null) Registries.POTION.getEntry(potion)
                    .ifPresent(entry -> stack.set(DataComponentTypes.POTION_CONTENTS, new PotionContentsComponent(entry)));
        }
        return stack;
    }
    @Override public void texture(String resource, int x, int y, int width, int height, int argb) {
        super.texture(resource, x, y, width, height, argb);
    }
    @Override public void texture(String resource, float x, float y, int u, int v, int width, int height, int argb) {
        textureRegion(resource, x, y, width, height, u / 256f, v / 256f, (u + width) / 256f, (v + height) / 256f, argb);
    }
    @Override public void texture(String resource, float x, float y, float u, float v,
                                 float width, float height, float textureWidth, float textureHeight, int argb) {
        textureRegion(resource, x, y, width, height, u / textureWidth, v / textureHeight,
                (u + width) / textureWidth, (v + height) / textureHeight, argb);
    }
    @Override public void effectIcon(PotionEffects.Effect effect, float x, float y) {
        var nativeEffect = AdditionalHudModules.statusEffect(effect.id());
        if (nativeEffect == null) return;
        var sprite = client.getStatusEffectSpriteManager().getSprite(nativeEffect);
        textureRegion(sprite.getAtlasId().toString(), x, y, 18, 18, sprite.getMinU(), sprite.getMinV(), sprite.getMaxU(), sprite.getMaxV(), -1);
    }
    @Override public float legacyText(String text, float x, float y, int argb, boolean shadow) { return drawText(text, x, y, argb, shadow); }
    @Override public void texture(PackDisplayModule.Texture value, float x, float y, float width, float height, int argb) {
        super.texture(value.id(), x, y, width, height, argb);
    }
    @Override public void prepareHorseStats() { flush(); }
    @Override public void beginOverlay() { flush(); RenderSystem.enableBlend(); RenderSystem.defaultBlendFunc(); }
    @Override public void endOverlay() { flush(); }
    @Override public void bindTexture(String resource) { flush(); }
    @Override public void beginTooltip() { flush(); }
    @Override public void endTooltip() { flush(); }
    @Override public void pushTooltip(float x, float y, float scale) { push(); translate(x, y, 0); scale(scale, scale, 1); }
    @Override public float textWidth(TotemCounterModule.Component value) { return textWidth(legacyString(value)); }
    @Override public void component(TotemCounterModule.Component value, float x, float y, int argb, boolean shadow) { legacyComponent(value, x, y, argb, shadow); }
    @Override public void legacyComponent(TotemCounterModule.Component value, float x, float y, int argb, boolean shadow) {
        flush(); push();
        try {
            translate(x, y, 0);
            context.drawText(font, nativeComponent(value), 0, 0, argb, shadow);
            flush();
        } finally { pop(); }
    }
    @Override public void translate(float x, float y, float z) { super.translate(x, y, z); }
    public static net.minecraft.text.Text nativeComponent(TotemCounterModule.Component value) {
        var result = net.minecraft.text.Text.empty();
        if (value instanceof TotemCounterModule.Text text) {
            for (var run : text.runs()) result.append(net.minecraft.text.Text.literal(run.text()).withColor(run.rgb()));
        } else if (value instanceof TotemCounterModule.Composite composite) {
            for (var child : composite.children()) result.append(nativeComponent(child));
        } else result.append(value.plainText());
        return result;
    }
    @Override public String legacyString(TotemCounterModule.Component value) {
        if (value instanceof TotemCounterModule.Text text) {
            StringBuilder result = new StringBuilder();
            for (var run : text.runs()) {
                // RGB is preserved by nativeComponent for drawing; width uses the same glyph sequence.
                result.append(run.text());
            }
            return result.toString();
        }
        return value.plainText();
    }
    @Override public float stringWidth(String value) { return textWidth(value); }
    @Override public float drawLegacyString(String value, float x, float y, int argb, boolean shadow) { return drawText(value, x, y, argb, shadow); }
    @Override public void gradient(float left, float top, float right, float bottom,
                                   int tl, int tr, int br, int bl, boolean forward) {
        var a = new ColorVertex(left, top, 0, tl); var b = new ColorVertex(right, top, 0, tr);
        var c = new ColorVertex(right, bottom, 0, br); var d = new ColorVertex(left, bottom, 0, bl);
        colorQuad(forward ? List.of(a, b, c, c, a, c, d, d) : List.of(a, b, d, d, b, c, d, d));
    }
}
