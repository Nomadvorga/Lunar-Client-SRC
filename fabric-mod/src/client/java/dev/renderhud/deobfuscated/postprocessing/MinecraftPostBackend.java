package dev.renderhud.deobfuscated.postprocessing;

import com.google.gson.JsonParser;
import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.serialization.JsonOps;
import dev.lunarmodules.modules.colorsaturation.GpuPipeline;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.CompiledShader;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.ShaderProgram;
import net.minecraft.client.gl.ShaderProgramDefinition;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL14;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** The portable graphs own passes and lifetimes; this class supplies the 1.21.4 GL primitives. */
final class MinecraftPostBackend implements GpuPipeline.Backend,
        dev.lunarmodules.modules.menublur.GpuPipeline.Backend,
        dev.lunarmodules.modules.motionblur.GpuPipeline.Backend {
    record Target(Framebuffer framebuffer, boolean owned) implements GpuPipeline.Target,
            dev.lunarmodules.modules.menublur.GpuPipeline.Target,
            dev.lunarmodules.modules.motionblur.GpuPipeline.Target {}
    record Program(ShaderProgram shader) implements GpuPipeline.Program,
            dev.lunarmodules.modules.menublur.GpuPipeline.Program,
            dev.lunarmodules.modules.motionblur.GpuPipeline.Program {}

    static final class State implements GpuPipeline.SavedState,
            dev.lunarmodules.modules.menublur.GpuPipeline.SavedState,
            dev.lunarmodules.modules.motionblur.GpuPipeline.SavedState {
        final int drawFbo = GL11.glGetInteger(GL30.GL_DRAW_FRAMEBUFFER_BINDING);
        final int readFbo = GL11.glGetInteger(GL30.GL_READ_FRAMEBUFFER_BINDING);
        final int program = GL11.glGetInteger(GL20.GL_CURRENT_PROGRAM);
        final ShaderProgram shader = RenderSystem.getShader();
        final int activeTexture = GL11.glGetInteger(GL13.GL_ACTIVE_TEXTURE);
        final int shaderTexture0 = RenderSystem.getShaderTexture(0), shaderTexture1 = RenderSystem.getShaderTexture(1);
        final int vao = GL11.glGetInteger(GL30.GL_VERTEX_ARRAY_BINDING);
        final int arrayBuffer = GL11.glGetInteger(GL15.GL_ARRAY_BUFFER_BINDING);
        final int elementBuffer = GL11.glGetInteger(GL15.GL_ELEMENT_ARRAY_BUFFER_BINDING);
        final int[] viewport = ints(GL11.GL_VIEWPORT, 4), scissor = ints(GL11.GL_SCISSOR_BOX, 4);
        final int[] polygonMode = ints(GL11.GL_POLYGON_MODE, 2);
        final int[] colorMask = ints(GL11.GL_COLOR_WRITEMASK, 4);
        final float[] clearColor = floats(GL11.GL_COLOR_CLEAR_VALUE, 4);
        final float lineWidth = RenderSystem.getShaderLineWidth();
        final float[] shaderColor = RenderSystem.getShaderColor().clone();
        final boolean depth = GL11.glIsEnabled(GL11.GL_DEPTH_TEST), depthMask = GL11.glGetBoolean(GL11.GL_DEPTH_WRITEMASK);
        final boolean blend = GL11.glIsEnabled(GL11.GL_BLEND), cull = GL11.glIsEnabled(GL11.GL_CULL_FACE);
        final boolean scissorEnabled = GL11.glIsEnabled(GL11.GL_SCISSOR_TEST);
        final boolean stencil = GL11.glIsEnabled(GL11.GL_STENCIL_TEST), logic = GL11.glIsEnabled(GL11.GL_COLOR_LOGIC_OP);
        final int srcRgb = GL11.glGetInteger(GL14.GL_BLEND_SRC_RGB), dstRgb = GL11.glGetInteger(GL14.GL_BLEND_DST_RGB);
        final int srcAlpha = GL11.glGetInteger(GL14.GL_BLEND_SRC_ALPHA), dstAlpha = GL11.glGetInteger(GL14.GL_BLEND_DST_ALPHA);
        final int equationRgb = GL11.glGetInteger(GL20.GL_BLEND_EQUATION_RGB), equationAlpha = GL11.glGetInteger(GL20.GL_BLEND_EQUATION_ALPHA);
        final Map<Integer, Integer> textures = new LinkedHashMap<>();
        final Map<Integer, int[]> filters = new LinkedHashMap<>();

        State() {
            // ShaderProgram.bind uses units 0/1; FBO allocation may use the previously active unit.
            for (int unit : new int[]{GL13.GL_TEXTURE0, GL13.GL_TEXTURE1, activeTexture}) {
                RenderSystem.activeTexture(unit);
                textures.put(unit, GL11.glGetInteger(GL11.GL_TEXTURE_BINDING_2D));
            }
            RenderSystem.activeTexture(activeTexture);
        }
    }

    private final ArrayDeque<State> states = new ArrayDeque<>();
    final Set<Target> targets = new HashSet<>();
    final Set<Program> programs = new HashSet<>();
    long draws, programBuilds, targetBuilds, targetDeletes, historySeeds;
    private Program current;

    static byte[] bundled(String path) throws IOException {
        // The portable graphs retain their original paths and hashes. These raw,
        // cross-version files must stay outside Minecraft's native shader discovery.
        String resource = path.startsWith("assets/minecraft/shaders/") || path.startsWith("assets/minecraft/post_effect/")
                ? "assets/renderhud/recovered/minecraft/" + path.substring("assets/minecraft/".length()) : path;
        try (InputStream in = MinecraftPostBackend.class.getClassLoader().getResourceAsStream(resource)) {
            if (in == null) throw new IOException("Missing bundled postprocessing asset: " + path);
            return in.readAllBytes();
        }
    }

    private static byte[] nativeAsset(String name) throws IOException {
        var id = Identifier.of("renderhud", "shaders/deobfuscated/" + name);
        var resource = MinecraftClient.getInstance().getResourceManager().getResource(id)
                .orElseThrow(() -> new IOException("Missing native shader: " + id));
        try (InputStream in = resource.getInputStream()) { return in.readAllBytes(); }
    }

    @Override public State captureState() {
        RenderSystem.assertOnRenderThread();
        State state = new State(); states.push(state); return state;
    }

    private void restore(State s) {
        RenderSystem.assertOnRenderThread();
        if (states.peek() != s) throw new IllegalStateException("Unbalanced postprocessing GL state");
        try {
            for (var entry : s.filters.entrySet()) if (GL11.glIsTexture(entry.getKey())) {
                RenderSystem.bindTexture(entry.getKey());
                RenderSystem.texParameter(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, entry.getValue()[0]);
                RenderSystem.texParameter(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, entry.getValue()[1]);
            }
            for (var entry : s.textures.entrySet()) {
                RenderSystem.activeTexture(entry.getKey());
                int texture = entry.getValue();
                RenderSystem.bindTexture(texture == 0 || GL11.glIsTexture(texture) ? texture : 0);
            }
            RenderSystem.activeTexture(s.activeTexture);
            RenderSystem.setShaderTexture(0, s.shaderTexture0 == 0 || GL11.glIsTexture(s.shaderTexture0) ? s.shaderTexture0 : 0);
            RenderSystem.setShaderTexture(1, s.shaderTexture1 == 0 || GL11.glIsTexture(s.shaderTexture1) ? s.shaderTexture1 : 0);
            // Invalidate BufferRenderer's cached VAO before restoring an external binding.
            BufferRenderer.resetCurrentVertexBuffer();
            GlStateManager._glBindVertexArray(s.vao);
            GlStateManager._glBindBuffer(GL15.GL_ARRAY_BUFFER, s.arrayBuffer);
            if (s.vao != 0) GlStateManager._glBindBuffer(GL15.GL_ELEMENT_ARRAY_BUFFER, s.elementBuffer);
            GlStateManager._glBindFramebuffer(GL30.GL_DRAW_FRAMEBUFFER, s.drawFbo);
            GlStateManager._glBindFramebuffer(GL30.GL_READ_FRAMEBUFFER, s.readFbo);
            RenderSystem.viewport(s.viewport[0], s.viewport[1], s.viewport[2], s.viewport[3]);
            RenderSystem.polygonMode(GL11.GL_FRONT_AND_BACK, s.polygonMode[0]);
            RenderSystem.lineWidth(s.lineWidth);
            RenderSystem.setShaderColor(s.shaderColor[0], s.shaderColor[1], s.shaderColor[2], s.shaderColor[3]);
            RenderSystem.clearColor(s.clearColor[0], s.clearColor[1], s.clearColor[2], s.clearColor[3]);
            RenderSystem.colorMask(s.colorMask[0] != 0, s.colorMask[1] != 0, s.colorMask[2] != 0, s.colorMask[3] != 0);
            RenderSystem.depthMask(s.depthMask);
            if (s.depth) RenderSystem.enableDepthTest(); else RenderSystem.disableDepthTest();
            if (s.cull) RenderSystem.enableCull(); else RenderSystem.disableCull();
            if (s.blend) RenderSystem.enableBlend(); else RenderSystem.disableBlend();
            RenderSystem.blendFuncSeparate(s.srcRgb, s.dstRgb, s.srcAlpha, s.dstAlpha);
            GL20.glBlendEquationSeparate(s.equationRgb, s.equationAlpha);
            if (s.scissorEnabled) RenderSystem.enableScissor(s.scissor[0], s.scissor[1], s.scissor[2], s.scissor[3]);
            else { RenderSystem.disableScissor(); GL11.glScissor(s.scissor[0], s.scissor[1], s.scissor[2], s.scissor[3]); }
            if (s.stencil) GL11.glEnable(GL11.GL_STENCIL_TEST); else GL11.glDisable(GL11.GL_STENCIL_TEST);
            if (s.logic) RenderSystem.enableColorLogicOp(); else RenderSystem.disableColorLogicOp();
            if (s.shader != null && GL20.glIsProgram(s.shader.getGlRef())) RenderSystem.setShader(s.shader);
            else RenderSystem.clearShader();
            GlStateManager._glUseProgram(s.program == 0 || GL20.glIsProgram(s.program) ? s.program : 0);
        } finally { current = null; states.pop(); }
    }

    @Override public void restoreState(GpuPipeline.SavedState s) { restore((State) s); }
    @Override public void restoreState(dev.lunarmodules.modules.menublur.GpuPipeline.SavedState s) { restore((State) s); }
    @Override public void restoreState(dev.lunarmodules.modules.motionblur.GpuPipeline.SavedState s) { restore((State) s); }

    Target createTarget(int width, int height) {
        // Separate construction from resize so a failed native allocation is still reachable for deletion.
        Framebuffer fbo = new Framebuffer(false) {};
        try {
            fbo.resize(width, height);
            RenderSystem.disableScissor(); RenderSystem.colorMask(true, true, true, true);
            fbo.setClearColor(0, 0, 0, 0); fbo.clear();
            Target target = new Target(fbo, true); targets.add(target); targetBuilds++;
            return target;
        } catch (RuntimeException | Error failure) {
            try { fbo.delete(); } catch (RuntimeException | Error cleanup) { failure.addSuppressed(cleanup); }
            throw failure;
        }
    }
    private void delete(Target target) {
        if (target.owned()) { target.framebuffer().delete(); if (targets.remove(target)) targetDeletes++; }
    }
    @Override public Target createTarget(GpuPipeline.TargetSpec s) { return createTarget(s.width(), s.height()); }
    @Override public Target createTarget(dev.lunarmodules.modules.menublur.GpuPipeline.TargetSpec s) { return createTarget(s.width(), s.height()); }
    @Override public Target createTarget(dev.lunarmodules.modules.motionblur.GpuPipeline.TargetSpec s) { return createTarget(s.width(), s.height()); }
    @Override public void deleteTarget(GpuPipeline.Target t) { delete((Target) t); }
    @Override public void deleteTarget(dev.lunarmodules.modules.menublur.GpuPipeline.Target t) { delete((Target) t); }
    @Override public void deleteTarget(dev.lunarmodules.modules.motionblur.GpuPipeline.Target t) { delete((Target) t); }

    private Program compile(String identity, byte[] fragment, byte[] descriptor) {
        ShaderProgram shader = null;
        try {
            // Effect bytes/JSON were hash-checked by the portable graph. Only vanilla's blit is namespaced here.
            if (fragment == null) { fragment = nativeAsset("blit.fsh"); descriptor = nativeAsset("blit.json"); }
            if (descriptor == null) throw new IOException("1.21.4 requires a shader descriptor: " + identity);
            var definition = ShaderProgramDefinition.CODEC.parse(JsonOps.INSTANCE,
                    JsonParser.parseString(new String(descriptor, StandardCharsets.UTF_8))).getOrThrow();
            var id = Identifier.of("renderhud", "deobfuscated/" + identity.replace(':', '/'));
            try (var vertex = CompiledShader.compile(Identifier.of("renderhud", "deobfuscated/fullscreen"),
                         CompiledShader.Type.VERTEX, new String(nativeAsset("fullscreen.vsh"), StandardCharsets.UTF_8));
                 var pixel = CompiledShader.compile(id, CompiledShader.Type.FRAGMENT, new String(fragment, StandardCharsets.UTF_8))) {
                shader = ShaderProgram.create(vertex, pixel, VertexFormats.POSITION);
                shader.set(definition.uniforms(), definition.samplers());
                Program program = new Program(shader); programs.add(program); programBuilds++;
                return program;
            }
        } catch (IOException failure) {
            if (shader != null) shader.close();
            throw new UncheckedIOException("Could not load " + identity, failure);
        } catch (Exception failure) {
            if (shader != null) shader.close();
            throw new IllegalStateException("Could not compile " + identity, failure);
        }
    }
    @Override public Program createProgram(GpuPipeline.ProgramSpec s, byte[] f, byte[] d, byte[] c) { return compile(s.identity(), f, d); }
    @Override public Program createProgram(dev.lunarmodules.modules.menublur.GpuPipeline.ProgramSpec s, byte[] f, byte[] d, byte[] c) { return compile(s.identity(), f, d); }
    @Override public Program createProgram(dev.lunarmodules.modules.motionblur.GpuPipeline.ProgramSpec s, byte[] f, byte[] d, byte[] c) { return compile(s.identity(), f, d); }
    private void delete(Program program) { program.shader().close(); programs.remove(program); }
    @Override public void deleteProgram(GpuPipeline.Program p) { delete((Program) p); }
    @Override public void deleteProgram(dev.lunarmodules.modules.menublur.GpuPipeline.Program p) { delete((Program) p); }
    @Override public void deleteProgram(dev.lunarmodules.modules.motionblur.GpuPipeline.Program p) { delete((Program) p); }

    private void fullscreen() {
        RenderSystem.disableDepthTest(); RenderSystem.depthMask(false); RenderSystem.disableCull();
        RenderSystem.disableBlend(); RenderSystem.disableScissor(); RenderSystem.disableColorLogicOp();
        RenderSystem.polygonMode(GL11.GL_FRONT_AND_BACK, GL11.GL_FILL);
        GL11.glDisable(GL11.GL_STENCIL_TEST);
        RenderSystem.colorMask(true, true, true, true);
    }
    @Override public void prepareFullscreen(GpuPipeline.Profile p, int w, int h, float delta) { fullscreen(); }
    @Override public void prepareFullscreen(dev.lunarmodules.modules.menublur.GpuPipeline.Profile p, int w, int h, float delta) { fullscreen(); }
    @Override public void prepareFullscreen(dev.lunarmodules.modules.motionblur.GpuPipeline.Profile p, int w, int h, float delta) { fullscreen(); }
    @Override public void bindTarget(GpuPipeline.Target t) { ((Target) t).framebuffer().beginWrite(true); }
    @Override public void bindTarget(dev.lunarmodules.modules.menublur.GpuPipeline.Target t) { ((Target) t).framebuffer().beginWrite(true); }
    @Override public void bindTarget(dev.lunarmodules.modules.motionblur.GpuPipeline.Target t) { ((Target) t).framebuffer().beginWrite(true); }
    private void use(Program p) { current = p; RenderSystem.setShader(p.shader()); }
    @Override public void useProgram(GpuPipeline.Program p) { use((Program) p); }
    @Override public void useProgram(dev.lunarmodules.modules.menublur.GpuPipeline.Program p) { use((Program) p); }
    @Override public void useProgram(dev.lunarmodules.modules.motionblur.GpuPipeline.Program p) { use((Program) p); }
    @Override public void blendAddOneZero() {
        RenderSystem.enableBlend(); RenderSystem.blendEquation(GL14.GL_FUNC_ADD);
        RenderSystem.blendFuncSeparate(GL11.GL_ONE, GL11.GL_ZERO, GL11.GL_ONE, GL11.GL_ZERO);
    }

    private void sampler(int unit, String name, Target target, boolean linear) {
        if (current == null || name == null) throw new IllegalStateException("Missing 1.21.4 sampler/program");
        int texture = target.framebuffer().getColorAttachment();
        RenderSystem.activeTexture(GL13.GL_TEXTURE0 + unit); RenderSystem.bindTexture(texture);
        if (linear) {
            states.element().filters.computeIfAbsent(texture, ignored -> new int[]{
                    GL11.glGetTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER),
                    GL11.glGetTexParameteri(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER)});
            RenderSystem.texParameter(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, GL11.GL_LINEAR);
            RenderSystem.texParameter(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, GL11.GL_LINEAR);
        } else {
            int[] original = states.element().filters.get(texture);
            if (original != null) {
                RenderSystem.texParameter(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MIN_FILTER, original[0]);
                RenderSystem.texParameter(GL11.GL_TEXTURE_2D, GL11.GL_TEXTURE_MAG_FILTER, original[1]);
            }
        }
        current.shader().addSamplerTexture(name, texture);
    }
    @Override public void bindSampler(int u, String n, GpuPipeline.Target t, GpuPipeline.Filter f) { sampler(u, n, (Target) t, f != GpuPipeline.Filter.NATIVE_DEFAULT); }
    @Override public void bindSampler(int u, String n, dev.lunarmodules.modules.menublur.GpuPipeline.Target t, dev.lunarmodules.modules.menublur.GpuPipeline.Filter f) { sampler(u, n, (Target) t, f != dev.lunarmodules.modules.menublur.GpuPipeline.Filter.NATIVE_DEFAULT); }
    @Override public void bindSampler(int u, String n, dev.lunarmodules.modules.motionblur.GpuPipeline.Target t, dev.lunarmodules.modules.motionblur.GpuPipeline.Filter f) { sampler(u, n, (Target) t, f != dev.lunarmodules.modules.motionblur.GpuPipeline.Filter.NATIVE_DEFAULT); }

    private boolean set(Program p, String block, String name, List<Float> values) {
        if (!block.isEmpty()) throw new IllegalArgumentException("Uniform blocks are not used by the 1.21.4 profile");
        var uniform = p.shader().getUniform(name);
        if (uniform == null) return false;
        switch (values.size()) {
            case 1 -> uniform.set(values.get(0));
            case 2 -> uniform.set(values.get(0), values.get(1));
            case 3 -> uniform.set(values.get(0), values.get(1), values.get(2));
            case 4 -> uniform.set(values.get(0), values.get(1), values.get(2), values.get(3));
            default -> throw new IllegalArgumentException("Unsupported uniform: " + name);
        }
        return true;
    }
    @Override public boolean uniform(GpuPipeline.Program p, String b, String n, List<Float> v) { return set((Program) p, b, n, v); }
    @Override public boolean uniform(dev.lunarmodules.modules.menublur.GpuPipeline.Program p, String b, String n, List<Float> v) { return set((Program) p, b, n, v); }
    @Override public boolean uniform(dev.lunarmodules.modules.motionblur.GpuPipeline.Program p, String b, String n, List<Float> v) { return set((Program) p, b, n, v); }

    @Override public void drawFullscreen(String vertexIdentity, int width, int height) {
        var projection = current.shader().getUniform("ProjMat");
        if (projection == null) throw new IllegalStateException("Missing ProjMat");
        projection.set(new Matrix4f().setOrtho(0, width, 0, height, 0, 1));
        var buffer = Tessellator.getInstance().begin(VertexFormat.DrawMode.QUADS, VertexFormats.POSITION);
        buffer.vertex(0, 0, 0); buffer.vertex(width, 0, 0);
        buffer.vertex(width, height, 0); buffer.vertex(0, height, 0);
        current.shader().bind();
        try { BufferRenderer.draw(buffer.end()); draws++; }
        finally { current.shader().unbind(); }
    }

    void seedHistory(Target history, Framebuffer main) {
        State state = captureState();
        try {
            RenderSystem.disableScissor(); RenderSystem.colorMask(true, true, true, true);
            GlStateManager._glBindFramebuffer(GL30.GL_READ_FRAMEBUFFER, main.fbo);
            GlStateManager._glBindFramebuffer(GL30.GL_DRAW_FRAMEBUFFER, history.framebuffer().fbo);
            GL30.glBlitFramebuffer(0, 0, main.viewportWidth, main.viewportHeight,
                    0, 0, history.framebuffer().viewportWidth, history.framebuffer().viewportHeight,
                    GL11.GL_COLOR_BUFFER_BIT, GL11.GL_NEAREST);
            historySeeds++;
        } finally { restore(state); }
    }

    boolean nativeObjectsValid() {
        RenderSystem.assertOnRenderThread();
        State state = captureState();
        try {
            return programs.stream().allMatch(p -> GL20.glIsProgram(p.shader().getGlRef())
                    && GL20.glGetProgrami(p.shader().getGlRef(), GL20.GL_LINK_STATUS) == GL11.GL_TRUE)
                    && targets.stream().allMatch(t -> {
                        if (!GL30.glIsFramebuffer(t.framebuffer().fbo)
                                || !GL11.glIsTexture(t.framebuffer().getColorAttachment())) return false;
                        GlStateManager._glBindFramebuffer(GL30.GL_DRAW_FRAMEBUFFER, t.framebuffer().fbo);
                        return GL30.glCheckFramebufferStatus(GL30.GL_DRAW_FRAMEBUFFER) == GL30.GL_FRAMEBUFFER_COMPLETE;
                    });
        } finally { restore(state); }
    }

    float[] phosphor() {
        RenderSystem.assertOnRenderThread();
        for (Program program : programs) {
            int location = GL20.glGetUniformLocation(program.shader().getGlRef(), "Phosphor");
            if (location >= 0) {
                float[] value = new float[3];
                GL20.glGetUniformfv(program.shader().getGlRef(), location, value);
                return value;
            }
        }
        throw new IllegalStateException("No linked native Phosphor uniform");
    }

    private static int[] ints(int parameter, int size) {
        int[] result = new int[size]; GL11.glGetIntegerv(parameter, result); return result;
    }
    private static float[] floats(int parameter, int size) {
        float[] result = new float[size]; GL11.glGetFloatv(parameter, result); return result;
    }
}
