package dev.renderhud.cosmetics.render;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import dev.renderhud.cosmetics.render.mixin.PreviewRenderSystemAccessor;
import net.minecraft.client.render.BufferRenderer;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.lwjgl.opengl.*;

/** A preview owns neither the caller's framebuffer nor its GL/RenderSystem state. */
final class PreviewRenderState implements AutoCloseable {
    private final int read = GL11.glGetInteger(GL30.GL_READ_FRAMEBUFFER_BINDING);
    private final int draw = GL11.glGetInteger(GL30.GL_DRAW_FRAMEBUFFER_BINDING);
    private final int[] viewport = integers(GL11.GL_VIEWPORT, 4);
    private final int[] scissorBox = integers(GL11.GL_SCISSOR_BOX, 4);
    private final float[] clear = floats(GL11.GL_COLOR_CLEAR_VALUE, 4);
    private final double clearDepth = GL11.glGetDouble(GL11.GL_DEPTH_CLEAR_VALUE);
    private final boolean scissor = GL11.glIsEnabled(GL11.GL_SCISSOR_TEST);
    private final boolean depth = GL11.glIsEnabled(GL11.GL_DEPTH_TEST);
    private final boolean blend = GL11.glIsEnabled(GL11.GL_BLEND);
    private final boolean cull = GL11.glIsEnabled(GL11.GL_CULL_FACE);
    private final boolean depthMask = GL11.glGetBoolean(GL11.GL_DEPTH_WRITEMASK);
    private final int depthFunc = GL11.glGetInteger(GL11.GL_DEPTH_FUNC);
    private final int[] colorMask = integers(GL11.GL_COLOR_WRITEMASK, 4);
    private final int srcRgb = GL11.glGetInteger(GL14.GL_BLEND_SRC_RGB);
    private final int dstRgb = GL11.glGetInteger(GL14.GL_BLEND_DST_RGB);
    private final int srcAlpha = GL11.glGetInteger(GL14.GL_BLEND_SRC_ALPHA);
    private final int dstAlpha = GL11.glGetInteger(GL14.GL_BLEND_DST_ALPHA);
    private final int equationRgb = GL11.glGetInteger(GL20.GL_BLEND_EQUATION_RGB);
    private final int equationAlpha = GL11.glGetInteger(GL20.GL_BLEND_EQUATION_ALPHA);
    private final int packBuffer = GL11.glGetInteger(GL21.GL_PIXEL_PACK_BUFFER_BINDING);
    private final int[] pack = {GL11.glGetInteger(GL11.GL_PACK_ALIGNMENT), GL11.glGetInteger(GL11.GL_PACK_ROW_LENGTH),
            GL11.glGetInteger(GL11.GL_PACK_SKIP_ROWS), GL11.glGetInteger(GL11.GL_PACK_SKIP_PIXELS)};
    private final int[] unpack = {GL11.glGetInteger(GL11.GL_UNPACK_ALIGNMENT), GL11.glGetInteger(GL11.GL_UNPACK_ROW_LENGTH),
            GL11.glGetInteger(GL11.GL_UNPACK_SKIP_ROWS), GL11.glGetInteger(GL11.GL_UNPACK_SKIP_PIXELS)};
    private final int unpackBuffer = GL11.glGetInteger(GL21.GL_PIXEL_UNPACK_BUFFER_BINDING);
    private final int program = GL11.glGetInteger(GL20.GL_CURRENT_PROGRAM);
    private final int vao = GL11.glGetInteger(GL30.GL_VERTEX_ARRAY_BINDING);
    private final int arrayBuffer = GL11.glGetInteger(GL15.GL_ARRAY_BUFFER_BINDING);
    private final int activeTexture = GL11.glGetInteger(GL13.GL_ACTIVE_TEXTURE);
    private final int[] textureBindings = new int[GlStateManager.TEXTURE_COUNT];
    private final int[] shaderTextures = new int[12];
    private final Matrix4f projection = new Matrix4f(RenderSystem.getProjectionMatrix());
    private final com.mojang.blaze3d.systems.ProjectionType projectionType = RenderSystem.getProjectionType();
    private final net.minecraft.client.render.Fog fog = RenderSystem.getShaderFog();
    private final net.minecraft.client.gl.ShaderProgram shader = RenderSystem.getShader();
    private final float[] color = RenderSystem.getShaderColor().clone();
    private final Vector3f[] lights = PreviewRenderSystemAccessor.renderhud$lightDirections();
    private final Vector3f light0 = new Vector3f(lights[0]), light1 = new Vector3f(lights[1]);

    PreviewRenderState() {
        for (int unit = 0; unit < textureBindings.length; unit++) {
            RenderSystem.activeTexture(GL13.GL_TEXTURE0 + unit);
            textureBindings[unit] = GL11.glGetInteger(GL11.GL_TEXTURE_BINDING_2D);
        }
        RenderSystem.activeTexture(activeTexture);
        for (int unit = 0; unit < shaderTextures.length; unit++) shaderTextures[unit] = RenderSystem.getShaderTexture(unit);
        RenderSystem.getModelViewStack().pushMatrix().identity();
        BufferRenderer.resetCurrentVertexBuffer(); // The first preview batch must bind its actual VAO.
    }

    void prepare(int width, int height) {
        GlStateManager._glBindBuffer(GL21.GL_PIXEL_UNPACK_BUFFER, 0);
        RenderSystem.pixelStore(GL11.GL_UNPACK_ALIGNMENT, 1);
        RenderSystem.pixelStore(GL11.GL_UNPACK_ROW_LENGTH, 0);
        RenderSystem.pixelStore(GL11.GL_UNPACK_SKIP_ROWS, 0);
        RenderSystem.pixelStore(GL11.GL_UNPACK_SKIP_PIXELS, 0);
        RenderSystem.disableScissor();
        RenderSystem.colorMask(true, true, true, true);
        RenderSystem.enableDepthTest();
        RenderSystem.depthMask(true);
        RenderSystem.depthFunc(GL11.GL_LEQUAL);
        RenderSystem.clearDepth(1);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        GL20.glBlendEquationSeparate(GL14.GL_FUNC_ADD, GL14.GL_FUNC_ADD);
        RenderSystem.enableCull();
        RenderSystem.viewport(0, 0, width, height);
        RenderSystem.setProjectionMatrix(new Matrix4f().setOrtho(0, width, height, 0, 1, 1000),
                com.mojang.blaze3d.systems.ProjectionType.ORTHOGRAPHIC);
        RenderSystem.setShaderColor(1, 1, 1, 1);
        RenderSystem.setShaderFog(net.minecraft.client.render.Fog.DUMMY);
        net.minecraft.client.render.DiffuseLighting.enableGuiDepthLighting();
    }

    void readPixels(int width, int height, java.nio.ByteBuffer pixels) {
        GlStateManager._glBindBuffer(GL21.GL_PIXEL_PACK_BUFFER, 0);
        RenderSystem.pixelStore(GL11.GL_PACK_ALIGNMENT, 1);
        RenderSystem.pixelStore(GL11.GL_PACK_ROW_LENGTH, 0);
        RenderSystem.pixelStore(GL11.GL_PACK_SKIP_ROWS, 0);
        RenderSystem.pixelStore(GL11.GL_PACK_SKIP_PIXELS, 0);
        pixels.clear();
        RenderSystem.readPixels(0, 0, width, height, GL12.GL_BGRA, GL11.GL_UNSIGNED_BYTE, pixels);
        pixels.position(0).limit(width * height * 4);
    }

    @Override public void close() {
        GlStateManager._glBindFramebuffer(GL30.GL_READ_FRAMEBUFFER, read);
        GlStateManager._glBindFramebuffer(GL30.GL_DRAW_FRAMEBUFFER, draw);
        RenderSystem.viewport(viewport[0], viewport[1], viewport[2], viewport[3]);
        RenderSystem.setProjectionMatrix(projection, projectionType);
        RenderSystem.getModelViewStack().popMatrix();
        RenderSystem.setShaderFog(fog);
        RenderSystem.setShaderColor(color[0], color[1], color[2], color[3]);
        RenderSystem.setShaderLights(light0, light1);
        if (shader == null) RenderSystem.clearShader(); else RenderSystem.setShader(shader);
        GlStateManager._glUseProgram(program);
        RenderSystem.clearColor(clear[0], clear[1], clear[2], clear[3]);
        RenderSystem.clearDepth(clearDepth);
        RenderSystem.depthMask(depthMask);
        RenderSystem.depthFunc(depthFunc);
        RenderSystem.colorMask(colorMask[0] != 0, colorMask[1] != 0, colorMask[2] != 0, colorMask[3] != 0);
        RenderSystem.blendFuncSeparate(srcRgb, dstRgb, srcAlpha, dstAlpha);
        GL20.glBlendEquationSeparate(equationRgb, equationAlpha);
        if (depth) RenderSystem.enableDepthTest(); else RenderSystem.disableDepthTest();
        if (blend) RenderSystem.enableBlend(); else RenderSystem.disableBlend();
        if (cull) RenderSystem.enableCull(); else RenderSystem.disableCull();
        RenderSystem.enableScissor(scissorBox[0], scissorBox[1], scissorBox[2], scissorBox[3]);
        if (!scissor) RenderSystem.disableScissor();
        RenderSystem.pixelStore(GL11.GL_PACK_ALIGNMENT, pack[0]);
        RenderSystem.pixelStore(GL11.GL_PACK_ROW_LENGTH, pack[1]);
        RenderSystem.pixelStore(GL11.GL_PACK_SKIP_ROWS, pack[2]);
        RenderSystem.pixelStore(GL11.GL_PACK_SKIP_PIXELS, pack[3]);
        RenderSystem.pixelStore(GL11.GL_UNPACK_ALIGNMENT, unpack[0]);
        RenderSystem.pixelStore(GL11.GL_UNPACK_ROW_LENGTH, unpack[1]);
        RenderSystem.pixelStore(GL11.GL_UNPACK_SKIP_ROWS, unpack[2]);
        RenderSystem.pixelStore(GL11.GL_UNPACK_SKIP_PIXELS, unpack[3]);
        GlStateManager._glBindBuffer(GL21.GL_PIXEL_PACK_BUFFER, packBuffer);
        GlStateManager._glBindBuffer(GL21.GL_PIXEL_UNPACK_BUFFER, unpackBuffer);
        BufferRenderer.resetCurrentVertexBuffer(); // Raw restoration must not retain the preview buffer's cached binding.
        GlStateManager._glBindVertexArray(vao);
        GlStateManager._glBindBuffer(GL15.GL_ARRAY_BUFFER, arrayBuffer);
        for (int unit = 0; unit < shaderTextures.length; unit++) RenderSystem.setShaderTexture(unit, shaderTextures[unit]);
        for (int unit = 0; unit < textureBindings.length; unit++) {
            RenderSystem.activeTexture(GL13.GL_TEXTURE0 + unit);
            RenderSystem.bindTexture(textureBindings[unit]);
        }
        RenderSystem.activeTexture(activeTexture);
    }

    private static int[] integers(int name, int length) { int[] result = new int[length]; GL11.glGetIntegerv(name, result); return result; }
    private static float[] floats(int name, int length) { float[] result = new float[length]; GL11.glGetFloatv(name, result); return result; }
}
