package dev.renderhud.deobfuscated.postprocessing.world;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.lunarmodules.modules.chunkborders.ChunkBorders;
import dev.lunarmodules.modules.damagetint.DamageTint;
import dev.lunarmodules.modules.hitbox.Hitbox;
import dev.renderhud.deobfuscated.postprocessing.PostProcessingModules;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.ShaderProgram;
import net.minecraft.client.gl.ShaderProgramKeys;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.BufferRenderer;
import net.minecraft.client.render.Tessellator;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ExperienceOrbEntity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.decoration.ItemFrameEntity;
import net.minecraft.entity.mob.Monster;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ArrowEntity;
import net.minecraft.entity.projectile.FireballEntity;
import net.minecraft.entity.projectile.FireworkRocketEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.entity.projectile.WitherSkullEntity;
import net.minecraft.entity.projectile.thrown.SnowballEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.opengl.GL14;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/** Native primitives only: chunk coordinates and entity admission come from the recovered policies. */
final class NativeWorldBackend {
    // Armed only by opted-in evidence; no entity/world reference is retained.
    static UUID observedEntity;
    static long observedCalls, observedDraws;
    private NativeWorldBackend() {}

    static final class Vignette implements DamageTint.RenderBackend {
        final DrawContext context;
        Vignette(DrawContext context) { this.context = context; }
        public void drawQuad(DamageTint.Pipeline pipeline, DamageTint.RenderType type, String texture, List<DamageTint.Vertex> vertices) {
            if (!DamageTint.PIPELINE.equals(pipeline) || !DamageTint.VIGNETTE_RENDER_TYPE.equals(type))
                throw new IllegalArgumentException("Unknown recovered vignette pipeline");
            context.draw();
            PostProcessingModules.withRenderState(() -> {
                RenderSystem.disableDepthTest(); RenderSystem.depthMask(pipeline.depthWrite());
                RenderSystem.disableCull(); RenderSystem.enableBlend(); RenderSystem.blendEquation(GL14.GL_FUNC_ADD);
                RenderSystem.setShaderColor(1, 1, 1, 1);
                RenderSystem.blendFuncSeparate(pipeline.sourceRgb(), pipeline.destRgb(), pipeline.sourceAlpha(), pipeline.destAlpha());
                RenderSystem.setShaderTexture(0, Identifier.ofVanilla(texture));
                Objects.requireNonNull(RenderSystem.setShader(ShaderProgramKeys.POSITION_TEX_COLOR));
                BufferBuilder buffer = Tessellator.getInstance().begin(VertexFormat.DrawMode.QUADS, VertexFormats.POSITION_TEXTURE_COLOR);
                for (DamageTint.Vertex vertex : vertices) buffer.vertex(context.getMatrices().peek().getPositionMatrix(), vertex.x(), vertex.y(), vertex.z())
                        .texture(vertex.u(), vertex.v()).color(vertex.argb());
                BufferRenderer.drawWithGlobalProgram(buffer.end());
                RecoveredWorldModules.lastDamageArgb = vertices.getFirst().argb();
            });
        }
        public void blitV1216(DamageTint.Blit blit) { throw new UnsupportedOperationException("Minecraft 1.21.4 uses the recovered pre-30 quad path"); }
    }

    static void renderChunks(WorldRenderContext context) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (!RecoveredWorldModules.CHUNKS.isEnabled() || client.world == null || client.player == null
                || RecoveredWorldModules.failures.containsKey("chunk-borders")) return;
        try {
            var camera = context.camera().getPos();
            MatrixStack matrices = Objects.requireNonNull(context.matrixStack(), "Missing native world matrices");
            PostProcessingModules.withRenderState(() -> {
                var backend = new ChunkBackend(matrices);
                var position = client.player.getBlockPos();
                boolean rendered = RecoveredWorldModules.CHUNKS.render(new ChunkBorders.Frame(
                        new ChunkBorders.Origin(camera.x, camera.y, camera.z),
                        new ChunkBorders.BlockPosition(position.getX(), position.getY(), position.getZ()),
                        block -> {
                            var chunk = client.world.getChunk(new net.minecraft.util.math.BlockPos(block.x(), block.y(), block.z())).getPos();
                            return new ChunkBorders.Chunk(chunk.x, chunk.z);
                        }, new ChunkBorders.BuildHeights() {
                            public int minBuildHeight() { return client.world.getBottomY(); }
                            public int maxBuildHeight() { return client.world.getBottomY() + client.world.getHeight(); }
                        }, 28, ChunkBorders.MatrixPath.MODERN), backend);
                if (rendered && backend.lines > 0) { RecoveredWorldModules.chunkFrames++; RecoveredWorldModules.chunkLines += backend.lines; }
            });
        } catch (RuntimeException failure) { RecoveredWorldModules.failed("chunk-borders", failure); }
    }

    private static final class ChunkBackend implements ChunkBorders.Backend {
        final MatrixStack matrices;
        long lines;
        ChunkBackend(MatrixStack matrices) { this.matrices = matrices; }
        // These source bridge IDs have no bundled implementation. This native adapter maps
        // them to scoped blend/cull setup, with depth testing and no depth writes.
        public void disableSource01601() { prepareLines(); }
        public void enableSource01600() { } // outer native state scope restores actual incoming values
        public void pushMatrix() { matrices.push(); }
        public void popMatrix() { matrices.pop(); }
        public void translate(double x, double y, double z) { matrices.translate(x, y, z); }
        public ChunkBorders.Lines beginLines(ChunkBorders.Pass pass, float width, boolean sourceFlag) {
            List<Segment> vertices = new ArrayList<>();
            return new ChunkBorders.Lines() {
                ChunkBorders.Rgba color;
                public void color(ChunkBorders.Rgba next) { color = next; }
                public void line(double x1, double y1, double z1, double x2, double y2, double z2) {
                    coloredLine(x1, y1, z1, x2, y2, z2, Objects.requireNonNull(color));
                }
                public void coloredLine(double x1, double y1, double z1, double x2, double y2, double z2, ChunkBorders.Rgba value) {
                    vertices.add(new Segment(new Vec3d(x1, y1, z1), new Vec3d(x2, y2, z2), rgba(value)));
                }
                public void close() {
                    drawLines(vertices, matrices.peek().getPositionMatrix(), width);
                    if (dev.renderhud.deobfuscated.evidence.ModuleEvidence.enabled()) chunkColors.put(pass,
                            vertices.stream().map(Segment::color).collect(java.util.stream.Collectors.toSet()));
                    lines += vertices.size();
                }
            };
        }
    }
    static final java.util.Map<ChunkBorders.Pass, java.util.Set<Integer>> chunkColors = new java.util.EnumMap<>(ChunkBorders.Pass.class);
    private static int rgba(ChunkBorders.Rgba value) {
        return (int) (value.alpha() * 255) << 24 | (int) (value.red() * 255) << 16
                | (int) (value.green() * 255) << 8 | (int) (value.blue() * 255);
    }

    static Hitbox.Entity facts(Entity entity) {
        if (entity == null) return null;
        return new Hitbox.Entity() {
            public boolean has(Hitbox.Trait trait) {
                return switch (trait) {
                    case PLAYER -> entity instanceof PlayerEntity;
                    case ITEM -> entity instanceof ItemEntity;
                    case EXP_ORB -> entity instanceof ExperienceOrbEntity;
                    case ITEM_FRAME -> entity instanceof ItemFrameEntity;
                    case FIREWORK -> entity instanceof FireworkRocketEntity;
                    case WITHER_SKULL -> entity instanceof WitherSkullEntity;
                    case SNOWBALL -> entity instanceof SnowballEntity;
                    case FIREBALL -> entity instanceof FireballEntity;
                    case ARROW -> entity instanceof ArrowEntity;
                    case PROJECTILE -> entity instanceof ProjectileEntity;
                    case MONSTER -> entity instanceof Monster;
                    case PASSIVE_00783 -> entity instanceof AnimalEntity;
                    case PASSIVE_00799 -> entity instanceof PlayerEntity;
                };
            }
            public int blockX() { return entity.getBlockX(); }
            public int blockY() { return entity.getBlockY(); }
            public int blockZ() { return entity.getBlockZ(); }
        };
    }

    static void renderHitbox(MatrixStack matrices, Entity entity, float nativeTickDelta) {
        boolean observed = entity.getUuid().equals(observedEntity);
        if (observed) observedCalls++;
        var policy = RecoveredWorldModules.HITBOX;
        Hitbox.Entity target = facts(entity), local = facts(MinecraftClient.getInstance().player);
        Hitbox.Config config = policy.classify(target);
        RecoveredWorldModules.lastHitboxType = config.type();
        if (!config.shouldRender(local, target)) return;
        Box box = entity.getBoundingBox().offset(-entity.getX(), -entity.getY(), -entity.getZ());
        Vec3d[] corners = {
                new Vec3d(box.minX, box.minY, box.minZ), new Vec3d(box.maxX, box.minY, box.minZ),
                new Vec3d(box.maxX, box.minY, box.maxZ), new Vec3d(box.minX, box.minY, box.maxZ),
                new Vec3d(box.minX, box.maxY, box.minZ), new Vec3d(box.maxX, box.maxY, box.minZ),
                new Vec3d(box.maxX, box.maxY, box.maxZ), new Vec3d(box.minX, box.maxY, box.maxZ)
        };
        int[][] edges = {{0,1},{1,2},{2,3},{3,0},{4,5},{5,6},{6,7},{7,4},{0,4},{1,5},{2,6},{3,7}};
        List<Segment> segments = new ArrayList<>();
        int color = config.lineColor.at(0);
        for (int[] edge : edges) patterned(segments, corners[edge[0]], corners[edge[1]], color,
                policy.settings().hitboxLinePattern, matrices.peek().getPositionMatrix());
        if (config.lookVector) {
            Vec3d eye = new Vec3d(0, entity.getStandingEyeHeight(), 0);
            // Geometry is this adapter's explicit native choice; original injected consumer is unavailable.
            segments.add(new Segment(eye, eye.add(entity.getRotationVec(nativeTickDelta).multiply(2)), 0xff0000ff));
        }
        PostProcessingModules.withRenderState(() -> {
            prepareLines(); drawLines(segments, matrices.peek().getPositionMatrix(), config.lineWidth);
            RecoveredWorldModules.hitboxDraws++; RecoveredWorldModules.hitboxLines += segments.size();
            if (observed) observedDraws++;
        });
    }

    private record Segment(Vec3d from, Vec3d to, int color) {}
    private static void prepareLines() {
        RenderSystem.enableDepthTest(); RenderSystem.depthMask(false); RenderSystem.disableCull();
        RenderSystem.setShaderColor(1, 1, 1, 1);
        RenderSystem.enableBlend(); RenderSystem.blendEquation(GL14.GL_FUNC_ADD); RenderSystem.defaultBlendFunc();
    }
    private static void drawLines(List<Segment> segments, Matrix4f localTransform, float width) {
        if (segments.isEmpty()) return;
        ShaderProgram shader = Objects.requireNonNull(RenderSystem.setShader(ShaderProgramKeys.RENDERTYPE_LINES));
        RenderSystem.lineWidth(width);
        BufferBuilder buffer = Tessellator.getInstance().begin(VertexFormat.DrawMode.LINES, VertexFormats.LINES);
        for (Segment line : segments) {
            Vec3d normal = line.to.subtract(line.from).normalize();
            Vector3f direction = localTransform.transformDirection(new Vector3f((float) normal.x, (float) normal.y, (float) normal.z)).normalize();
            for (Vec3d point : new Vec3d[]{line.from, line.to}) buffer.vertex(localTransform, (float) point.x, (float) point.y, (float) point.z)
                    .color(line.color).normal(direction.x, direction.y, direction.z);
        }
        // rendertype_lines.vsh computes fog_distance(Position, FogShape) BEFORE ModelViewMat.
        // Bake the local/camera translation into both positions and line directions, as native
        // vertex consumers do, so nearby chunk lines do not receive fog from absolute world XYZ.
        shader.initializeUniforms(VertexFormat.DrawMode.LINES, RenderSystem.getModelViewMatrix(), RenderSystem.getProjectionMatrix(), MinecraftClient.getInstance().getWindow());
        shader.bind();
        try { BufferRenderer.draw(buffer.end()); } finally { shader.unbind(); }
    }

    private static void patterned(List<Segment> out, Vec3d from, Vec3d to, int color, Hitbox.LinePattern pattern, Matrix4f view) {
        if (pattern == Hitbox.LinePattern.SOLID) { out.add(new Segment(from, to, color)); return; }
        Matrix4f projection = new Matrix4f(RenderSystem.getProjectionMatrix()).mul(RenderSystem.getModelViewMatrix()).mul(view);
        Vector4f a = projection.transform(new Vector4f((float) from.x, (float) from.y, (float) from.z, 1));
        Vector4f b = projection.transform(new Vector4f((float) to.x, (float) to.y, (float) to.z, 1));
        var window = MinecraftClient.getInstance().getWindow();
        double pixels = a.w > .0001 && b.w > .0001 ? Math.hypot((a.x / a.w - b.x / b.w) * window.getFramebufferWidth() / 2,
                (a.y / a.w - b.y / b.w) * window.getFramebufferHeight() / 2) : 16 * pattern.factor();
        int steps = Math.max(1, Math.min(8192, (int) Math.ceil(pixels / pattern.factor())));
        for (int i = 0; i < steps; i++) if ((pattern.pattern() >>> (i & 15) & 1) != 0)
            out.add(new Segment(from.lerp(to, i / (double) steps), from.lerp(to, (i + 1) / (double) steps), color));
    }
}
