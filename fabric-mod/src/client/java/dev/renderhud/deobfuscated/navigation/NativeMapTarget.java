package dev.renderhud.deobfuscated.navigation;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import dev.lunarmodules.modules.minimap.MapMask;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.SimpleFramebuffer;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.util.Identifier;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;

/** Color target alias has borrowed GL ownership; only the framebuffer deletes it. */
final class NativeMapTarget implements MapMask.Targets {
    private static NativeMapTarget active;
    private SimpleFramebuffer target;
    private FramebufferState incoming;
    private BorrowedTexture alias;
    private Identifier aliasId;
    public void create(int width, int height, boolean depth) {
        RenderSystem.assertOnRenderThread();
        var previous = FramebufferState.capture();
        try {
            target = new SimpleFramebuffer(width, height, depth);
            target.setClearColor(0, 0, 0, 0);
        } finally { previous.restore(); }
    }
    public void delete() {
        RenderSystem.assertOnRenderThread();
        if (active == this) endMask();
        if (alias != null) alias.borrow(0);
        if (target != null) {
            var previous = FramebufferState.capture();
            try { target.delete(); target = null; }
            finally { previous.restore(); }
        }
    }
    public void registerAlias(String texture) {
        RenderSystem.assertOnRenderThread();
        aliasId = Identifier.of(texture);
        alias = new BorrowedTexture();
        MinecraftClient.getInstance().getTextureManager().registerTexture(aliasId, alias);
    }
    public void aliasColorTexture(String texture, boolean flag) {
        RenderSystem.assertOnRenderThread();
        if (alias == null || target == null) throw new IllegalStateException("Map target alias is not ready");
        alias.borrow(target.getColorAttachment());
    }
    public void override(boolean useMask, boolean flag1, boolean flag2) {
        RenderSystem.assertOnRenderThread();
        if (!useMask) { endMask(); return; }
        if (target == null || active != null) throw new IllegalStateException("Map mask target is missing or already active");
        incoming = FramebufferState.capture();
        boolean scissor = GL11.glIsEnabled(GL11.GL_SCISSOR_TEST);
        float[] clearColor = new float[4]; GL11.glGetFloatv(GL11.GL_COLOR_CLEAR_VALUE, clearColor);
        try {
            // A prior HUD clip must not leave stale alpha elsewhere in this reused target.
            RenderSystem.disableScissor(); target.clear(); target.beginWrite(false); active = this;
        } catch (RuntimeException | Error failure) {
            incoming.restore(); incoming = null; throw failure;
        } finally {
            GlStateManager._clearColor(clearColor[0], clearColor[1], clearColor[2], clearColor[3]);
            if (scissor) GlStateManager._enableScissorTest();
        }
    }
    static boolean maskActive() { return active != null; }
    static void bindMask() {
        RenderSystem.assertOnRenderThread();
        if (active == null) throw new IllegalStateException("Map draw layer outside its mask scope");
        active.target.beginWrite(false);
    }
    static void endActiveMask() { if (active != null) active.endMask(); }
    private void endMask() {
        RenderSystem.assertOnRenderThread();
        if (active != this) return;
        active = null;
        var previous = incoming; incoming = null; previous.restore();
    }
    /** beginWrite binds both read and draw targets; preserve them and the viewport independently. */
    record FramebufferState(int read, int draw, int[] viewport) {
        static FramebufferState capture() {
            RenderSystem.assertOnRenderThread();
            int[] viewport = new int[4]; GL11.glGetIntegerv(GL11.GL_VIEWPORT, viewport);
            return new FramebufferState(GL11.glGetInteger(GL30.GL_READ_FRAMEBUFFER_BINDING),
                    GL11.glGetInteger(GL30.GL_DRAW_FRAMEBUFFER_BINDING), viewport);
        }
        void restore() {
            RenderSystem.assertOnRenderThread();
            GlStateManager._glBindFramebuffer(GL30.GL_READ_FRAMEBUFFER, read);
            GlStateManager._glBindFramebuffer(GL30.GL_DRAW_FRAMEBUFFER, draw);
            RenderSystem.viewport(viewport[0], viewport[1], viewport[2], viewport[3]);
        }
    }
    void closeAlias() {
        RenderSystem.assertOnRenderThread();
        delete();
        if (aliasId != null) MinecraftClient.getInstance().getTextureManager().destroyTexture(aliasId);
        alias = null; aliasId = null;
    }
    private static final class BorrowedTexture extends AbstractTexture {
        private int borrowed;
        void borrow(int id) { borrowed = id; }
        @Override public int getGlId() { return borrowed; }
        @Override public void clearGlId() { borrowed = 0; }
        @Override public void close() { borrowed = 0; }
    }
}
