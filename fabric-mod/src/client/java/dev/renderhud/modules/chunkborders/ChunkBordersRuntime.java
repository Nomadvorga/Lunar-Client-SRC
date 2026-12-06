package dev.renderhud.modules.chunkborders;

import com.mojang.blaze3d.systems.RenderSystem;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4fStack;
import org.lwjgl.glfw.GLFW;

import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/** Client adapter for the recovered CHUNK_BORDERS owner. */
public final class ChunkBordersRuntime {
    /** Minecraft's VIEW_OFFSET_Z_LAYERING factor, used by Lunar's "lunarLines" render type. */
    private static final float VIEW_OFFSET = 0.99975586f;
    private static final ChunkBordersSettings SETTINGS = new ChunkBordersSettings();
    private static boolean installed;
    private static KeyBinding visibilityKey;
    /** Lunar's "toggleChunkBorders" keybind flips this session-only flag. */
    private static boolean visible = true;
    private static Consumer<ChunkBordersSettings> persist = settings -> { };

    private ChunkBordersRuntime() { }

    public static void install(Consumer<ChunkBordersSettings> persistSettings) {
        persist = Objects.requireNonNull(persistSettings, "persistSettings");
        if (installed) return;
        installed = true;
        visibilityKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.renderhud.toggle_chunk_borders", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_UNKNOWN,
                "key.categories.renderhud"));
        ClientTickEvents.END_CLIENT_TICK.register(ChunkBordersRuntime::tick);
        WorldRenderEvents.AFTER_TRANSLUCENT.register(ChunkBordersRuntime::render);
    }

    public static ChunkBordersSettings settings() { return SETTINGS; }

    public static void updateSettings(ChunkBordersSettings next) {
        ChunkBordersSettings source = next.copy();
        source.normalize();
        SETTINGS.enabled = source.enabled;
        SETTINGS.grid = source.grid;
        SETTINGS.gridSize = source.gridSize;
        SETTINGS.gridLineThickness = source.gridLineThickness;
        SETTINGS.gridColor = source.gridColor;
        SETTINGS.innerCorners = source.innerCorners;
        SETTINGS.innerCornerThickness = source.innerCornerThickness;
        SETTINGS.innerChunkCornerColor = source.innerChunkCornerColor;
        SETTINGS.outerCorners = source.outerCorners;
        SETTINGS.outerCornerThickness = source.outerCornerThickness;
        SETTINGS.outerChunkCornerColor = source.outerChunkCornerColor;
    }

    public static boolean isEnabled() { return SETTINGS.enabled; }

    /** F3+G: Lunar toggles the CHUNK_BORDERS module instead of the vanilla debug renderer. */
    public static boolean toggleFromDebugKey() {
        var bridge = dev.renderhud.deobfuscated.PortableModuleRegistry.instance().find("chunk-borders");
        if (bridge != null) {
            bridge.enabled(!bridge.enabled());
            dev.renderhud.deobfuscated.PortableModuleRegistry.instance().save(bridge);
            return bridge.enabled();
        }
        ChunkBordersSettings next = SETTINGS.copy();
        next.enabled = !next.enabled;
        updateSettings(next);
        persist.accept(next.copy());
        return SETTINGS.enabled;
    }

    private static void tick(MinecraftClient client) {
        while (visibilityKey.wasPressed()) {
            if (dev.renderhud.client.RenderHudClient.portableOwns("chunk-borders")) continue;
            if (SETTINGS.enabled) visible = !visible;
        }
    }

    private static void render(WorldRenderContext context) {
        if (dev.renderhud.client.RenderHudClient.portableOwns("chunk-borders") || !SETTINGS.enabled || !visible) return;
        MinecraftClient client = MinecraftClient.getInstance();
        ClientWorld world = client.world;
        ClientPlayerEntity player = client.player;
        if (world == null || player == null) return;

        ChunkPos pos = world.getChunk(player.getBlockPos()).getPos();
        Vec3d camera = context.camera().getPos();
        List<ChunkBordersGeometry.Line> lines = ChunkBordersGeometry.build(pos.x, pos.z, world.getBottomY(),
                world.getBottomY() + world.getHeight(), camera.y, true, SETTINGS);
        if (lines.isEmpty()) return;

        Matrix4fStack modelView = RenderSystem.getModelViewStack();
        modelView.pushMatrix();
        modelView.scale(VIEW_OFFSET, VIEW_OFFSET, VIEW_OFFSET);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.enableDepthTest();
        RenderSystem.disableCull();
        RenderSystem.setShader(ShaderProgramKeys.RENDERTYPE_LINES);
        try {
            for (ChunkBordersGeometry.Kind kind : ChunkBordersGeometry.Kind.values()) {
                if (lines.stream().noneMatch(line -> line.kind() == kind)) continue;
                RenderSystem.lineWidth(switch (kind) {
                    case GRID -> SETTINGS.gridLineThickness;
                    case INNER_CORNER -> SETTINGS.innerCornerThickness;
                    case OUTER_CORNER -> SETTINGS.outerCornerThickness;
                });
                BufferBuilder buffer = Tessellator.getInstance().begin(VertexFormat.DrawMode.LINES,
                        VertexFormats.LINES);
                for (ChunkBordersGeometry.Line line : lines) {
                    if (line.kind() != kind) continue;
                    float x1 = (float) (line.x1() - camera.x);
                    float y1 = (float) (line.y1() - camera.y);
                    float z1 = (float) (line.z1() - camera.z);
                    float x2 = (float) (line.x2() - camera.x);
                    float y2 = (float) (line.y2() - camera.y);
                    float z2 = (float) (line.z2() - camera.z);
                    float nx = x2 - x1, ny = y2 - y1, nz = z2 - z1;
                    float length = (float) Math.sqrt(nx * nx + ny * ny + nz * nz);
                    if (length > 0.0f) {
                        nx /= length;
                        ny /= length;
                        nz /= length;
                    }
                    buffer.vertex(x1, y1, z1).color(line.color()).normal(nx, ny, nz);
                    buffer.vertex(x2, y2, z2).color(line.color()).normal(nx, ny, nz);
                }
                BufferRenderer.drawWithGlobalProgram(buffer.end());
            }
        } finally {
            RenderSystem.lineWidth(1.0f);
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
            modelView.popMatrix();
        }
    }
}
