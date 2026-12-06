package dev.renderhud.deobfuscated.model;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.lunarmodules.modules.shulkerpreview.ShulkerPreview;
import dev.renderhud.deobfuscated.model.mixin.ContainerComponentAccess;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.util.InputUtil;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.opengl.GL11;

import java.util.List;

public final class ShulkerNative {
    private ShulkerNative() {}
    private record NativeText(Text value) implements ShulkerPreview.Text {}
    private record Stack(ItemStack value) implements ShulkerPreview.Stack {
        public boolean itemIsBlock() { return value.getItem() instanceof BlockItem; }
        public boolean hasBlock() { return itemIsBlock(); }
        public boolean blockIsShulker() { return value.getItem() instanceof BlockItem b && b.getBlock() instanceof ShulkerBoxBlock; }
        public int blockColor() { var color = ((ShulkerBoxBlock) ((BlockItem) value.getItem()).getBlock()).getColor(); return color == null ? -1 : 0xff000000 | color.getEntityColor(); }
        public ShulkerPreview.Text displayName() { return new NativeText(value.getName()); }
        public List<? extends ShulkerPreview.Stack> containerItems() {
            var contents = value.get(DataComponentTypes.CONTAINER);
            // Public stream() copies stacks in 1.21.4. Source snapshots the list, retaining references.
            return contents == null ? null : ((ContainerComponentAccess) (Object) contents).model$stacks().stream().map(Stack::new).toList();
        }
    }
    public static boolean preview(DrawContext context, ItemStack stack, int x, int y) {
        if (stack.isEmpty()) return false;
        var c = MinecraftClient.getInstance();
        int code = GLFW.GLFW_KEY_TAB;
        String configured = ModelModules.SHULKERS.settings.previewKey;
        if (configured != null && !configured.equals("KEY_TAB")) {
            try { code = InputUtil.fromTranslationKey(configured.startsWith("key.") ? configured : "key.keyboard." + configured.replace("KEY_", "").toLowerCase(java.util.Locale.ROOT)).getCode(); }
            catch (IllegalArgumentException invalid) { return false; }
        }
        boolean key = code >= 0 && InputUtil.isKeyPressed(c.getWindow().getHandle(), code);
        Painter painter = new Painter(context);
        try {
            boolean painted = ModelModules.SHULKERS.preview(new ShulkerPreview.Tooltip() {
                public ShulkerPreview.Stack hovered() { return new Stack(stack); }
                public int x() { return x; }
                public int y() { return y; }
                public void cancelled(boolean value) {} // Return value cancels the actual native tooltip after the painter finishes.
            }, key, true, ModelModules.VERSION, painter);
            if (painted) ModelEvidence.observe("shulker-tooltip");
            return painted;
        } finally { painter.restore(); }
    }
    private static final class Painter implements ShulkerPreview.Painter {
        private final DrawContext context;
        private float itemZ;
        private double textureZ;
        private boolean began, blend, depth;
        private int pushes;
        Painter(DrawContext context) { this.context = context; }
        public void native01253() {
            context.draw(); blend = GL11.glIsEnabled(GL11.GL_BLEND); depth = GL11.glIsEnabled(GL11.GL_DEPTH_TEST); began = true;
            RenderSystem.enableBlend();
        }
        void restore() {
            if (!began) return;
            try { context.draw(); }
            finally {
                while (pushes > 0) { context.getMatrices().pop(); pushes--; }
                if (blend) RenderSystem.enableBlend(); else RenderSystem.disableBlend();
                if (depth) RenderSystem.enableDepthTest(); else RenderSystem.disableDepthTest();
            }
        }
        public void globalTextureZ(double z) { textureZ = z; }
        public void texturedQuad(String resource, List<ShulkerPreview.TextureVertex> vertices) {
            var a = vertices.getFirst(); var b = vertices.get(2);
            context.getMatrices().push();
            try {
                context.getMatrices().translate(0, 0, textureZ);
                context.drawTexture(RenderLayer::getGuiTextured, Identifier.of(resource), (int) a.x(), (int) a.y(), a.u() * 256, a.v() * 256,
                        (int) (b.x() - a.x()), (int) (b.y() - a.y()), 256, 256, a.argb());
            } finally { context.getMatrices().pop(); }
        }
        public void modernBlit(String r, int x, int y, int u, int v, int w, int h, int aw, int ah, int color) { context.drawTexture(RenderLayer::getGuiTextured, Identifier.of(r), x, y, u, v, w, h, aw, ah, color); }
        public void push() { context.getMatrices().push(); pushes++; }
        public void pop() { context.getMatrices().pop(); pushes--; }
        public void native01252() { RenderSystem.defaultBlendFunc(); }
        public void translate(double x, double y, double z) { context.getMatrices().translate(x, y, z); }
        public float text(ShulkerPreview.Text name, int x, int y, int color, boolean shadow) { return context.drawText(MinecraftClient.getInstance().textRenderer, ((NativeText) name).value(), x, y, color, shadow); }
        public void modernText(ShulkerPreview.Text name, int x, int y, int color, boolean shadow) { text(name, x, y, color, shadow); }
        public void native01491Begin() { context.draw(); RenderSystem.enableDepthTest(); }
        public void native01491End() { context.draw(); }
        // 1.21.4 removed the shared ItemRenderer z field. DrawContext owns item-model depth.
        public float itemZ() { return itemZ; }
        public void itemZ(float z) { itemZ = z; }
        public void native01498() { context.draw(); }
        public void item(ShulkerPreview.Stack value, int x, int y, boolean effects) {
            ItemStack stack = ((Stack) value).value(); if (stack.isEmpty()) return;
            context.drawItem(stack, x, y);
            ModelEvidence.observe("shulker-item");
            if (effects) context.drawStackOverlay(MinecraftClient.getInstance().textRenderer, stack, x, y);
        }
        public void blendSrcAlphaOneMinusSrcAlpha() { RenderSystem.enableBlend(); RenderSystem.defaultBlendFunc(); }
    }
}
