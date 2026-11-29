package dev.renderhud.modules.chunkborders;

import com.mojang.blaze3d.systems.RenderSystem;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.util.math.ChunkPos;
import org.lwjgl.glfw.GLFW;

import java.lang.reflect.Field;

/** Client adapter for the recovered CHUNK_BORDERS owner. */
public final class ChunkBordersRuntime {
    private static final ChunkBordersSettings SETTINGS = new ChunkBordersSettings();
    private static boolean installed;
    private static KeyBinding toggleKey;
    private static Field vanillaChunkBorder;

    private ChunkBordersRuntime() { }

    public static void install() {
        if (installed) return;
        installed = true;
        toggleKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.renderhud.chunk_borders", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_G,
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

    private static void tick(MinecraftClient client) {
        while (toggleKey.wasPressed()) {
            long handle = client.getWindow().getHandle();
            if (GLFW.glfwGetKey(handle, GLFW.GLFW_KEY_F3) == GLFW.GLFW_PRESS) {
                SETTINGS.enabled = !SETTINGS.enabled;
            }
        }
        if (SETTINGS.enabled) disableVanillaChunkBorder(client);
    }

    private static void disableVanillaChunkBorder(MinecraftClient client) {
        try {
            if (vanillaChunkBorder == null) {
                Field debugRenderer = MinecraftClient.class.getDeclaredField("debugRenderer");
                debugRenderer.setAccessible(true);
                Object renderer = debugRenderer.get(client);
                vanillaChunkBorder = renderer.getClass().getDeclaredField("showChunkBorder");
                vanillaChunkBorder.setAccessible(true);
            }
            Object renderer = vanillaChunkBorder.getDeclaringClass().cast(
                    MinecraftClient.class.getDeclaredField("debugRenderer").get(client));
            vanillaChunkBorder.setBoolean(renderer, false);
        } catch (ReflectiveOperationException | RuntimeException ignored) {
            // Field names are mapping-dependent; the local renderer remains functional.
        }
    }

    private static void render(WorldRenderContext context) {
        if (!SETTINGS.enabled) return;
        MinecraftClient client = MinecraftClient.getInstance();
        ClientWorld world = client.world;
        ClientPlayerEntity player = client.player;
        if (world == null || player == null) return;

        Chunk chunk = world.getChunk(player.getBlockPos());
        ChunkPos pos = chunk.getPos();
        Camera camera = client.gameRenderer.getCamera();
        var lines = ChunkBordersGeometry.build(pos.x, pos.z, world.getBottomY(),
                world.getBottomY() + world.getHeight(), camera.getPos().y, true, SETTINGS);
        if (lines.isEmpty()) return;

        MatrixStack pose = context.matrixStack();
        pose.push();
        pose.translate(-camera.getPos().x, -camera.getPos().y, -camera.getPos().z);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableDepthTest();
        var matrix = pose.peek().getPositionMatrix();
        for (ChunkBordersGeometry.Kind kind : ChunkBordersGeometry.Kind.values()) {
            if (lines.stream().noneMatch(line -> line.kind() == kind)) continue;
            RenderSystem.lineWidth(switch (kind) {
                case GRID -> SETTINGS.gridLineThickness;
                case INNER_CORNER -> SETTINGS.innerCornerThickness;
                case OUTER_CORNER -> SETTINGS.outerCornerThickness;
            });
            BufferBuilder buffer = Tessellator.getInstance().begin(VertexFormat.DrawMode.DEBUG_LINES,
                    VertexFormats.POSITION_COLOR);
            for (ChunkBordersGeometry.Line line : lines) {
                if (line.kind() != kind) continue;
                int color = line.color();
                int a = color >>> 24;
                int r = color >>> 16 & 255;
                int g = color >>> 8 & 255;
                int b = color & 255;
                buffer.vertex(matrix, (float) line.x1(), (float) line.y1(), (float) line.z1())
                        .color(r, g, b, a);
                buffer.vertex(matrix, (float) line.x2(), (float) line.y2(), (float) line.z2())
                        .color(r, g, b, a);
            }
            BufferRenderer.drawWithGlobalProgram(buffer.end());
        }
        RenderSystem.enableDepthTest();
        RenderSystem.disableBlend();
        pose.pop();
    }
}
