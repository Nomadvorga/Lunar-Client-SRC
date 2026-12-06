package dev.renderhud.deobfuscated.visual;

import dev.lunarmodules.modules.blockoutline.BlockOutline;
import dev.lunarmodules.modules.blockoutline.BlockOutlineBoundary.*;
import dev.lunarmodules.modules.blockoutline.BlockOutlineGeometry;
import dev.lunarmodules.modules.blockoutline.BlockOutlineSettings;
import dev.renderhud.deobfuscated.visual.mixin.VoxelShapeAccess;
import dev.renderhud.deobfuscated.visual.mixin.VoxelSetAccess;
import net.minecraft.block.*;
import net.minecraft.block.enums.BedPart;
import net.minecraft.block.enums.DoubleBlockHalf;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.*;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.AxisCycleDirection;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.*;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import java.util.ArrayList;
import java.util.List;

/** Native primitives only. All vertex geometry and color traversal are emitted by BlockOutline. */
public final class VisualOutline {
    private VisualOutline() {}
    private record PositionMatrix(Matrix4f matrix) implements PoseMatrix {}
    private record Normals(Matrix3f matrix) implements NormalMatrix {}
    public static boolean render(MatrixStack matrices, Entity entity, double x, double y, double z,
                                 BlockPos pos, net.minecraft.block.BlockState state) {
        if (!VisualModules.OUTLINE.settings.enabled) return false;
        var client = MinecraftClient.getInstance();
        if (client.world == null) return false;
        VoxelShape nativeShape = state.getOutlineShape(client.world, pos, ShapeContext.of(entity));
        if (nativeShape.isEmpty()) return true;
        try (BufferAllocator allocator = new BufferAllocator(4096)) {
            var consumers = VertexConsumerProvider.immediate(allocator);
            int[] vertices = {0};
            var renderer = new NativeRenderer(matrices, consumers, client.getRenderTickCounter().getTickDelta(false), vertices);
            var selection = new ModernSelection(new NativeShape(nativeShape.offset(pos.getX() - x, pos.getY() - y, pos.getZ() - z)),
                    new Pose(new PositionMatrix(matrices.peek().getPositionMatrix()), new Normals(matrices.peek().getNormalMatrix())));
            final boolean[] cancelled = {false};
            VisualModules.OUTLINE.onSelection(new Event() {
                public void cancel() { cancelled[0] = true; }
                public Selection selection() { return selection; }
                public Renderer renderer() { return renderer; }
            }, VisualModules.VERSION, new NativeGame(x, y, z, entity),
                    new BlockOutlineSettings.ColorContext(VisualEnvironment.width(), VisualEnvironment.height(), System::nanoTime),
                    new JomlPrimitives() {
                        public double length(double a, double b, double c) { return org.joml.Vector3d.length(a, b, c); }
                        public double fma(double a, double b, double c) { return org.joml.Math.fma(a, b, c); }
                    });
            consumers.draw();
            if (VisualEvidence.watches("block-outline")) VisualEvidence.receipt("block-outline", new VisualEvidence.OutlineDraw(pos, VisualModules.OUTLINE.settings.blockOutlineWidth(), vertices[0]));
            return cancelled[0];
        }
    }
    private record NativeShape(VoxelShape shape) implements Shape {
        public Box bounds() { return box(shape.getBoundingBox()); }
        public List<Box> boxes() { return shape.getBoundingBoxes().stream().map(VisualOutline::box).toList(); }
        public List<Edge> allEdges() {
            List<Edge> edges = new ArrayList<>(); shape.forEachEdge((a,b,c,d,e,f) -> edges.add(new Edge(a,b,c,d,e,f))); return edges;
        }
        public List<Edge> edgesExcluding(AxisCycle cycle) {
            List<Edge> edges = new ArrayList<>();
            var access = (VoxelShapeAccess) shape;
            var xs = shape.getPointPositions(Direction.Axis.X);
            var ys = shape.getPointPositions(Direction.Axis.Y);
            var zs = shape.getPointPositions(Direction.Axis.Z);
            for (AxisCycleDirection nativeCycle : AxisCycleDirection.values()) {
                if (nativeCycle.name().equals(cycle.name())) continue;
                ((VoxelSetAccess) access.renderhud$voxels()).renderhud$edges((a,b,c,d,e,f) ->
                        edges.add(new Edge(xs.getDouble(a), ys.getDouble(b), zs.getDouble(c), xs.getDouble(d), ys.getDouble(e), zs.getDouble(f))), nativeCycle, true);
            }
            return edges;
        }
        public Shape move(double x, double y, double z) { return new NativeShape(shape.offset(x, y, z)); }
        public Shape join(Shape other) { return new NativeShape(VoxelShapes.union(shape, ((NativeShape) other).shape)); }
    }
    private static Box box(net.minecraft.util.math.Box box) { return new Box(box.minX, box.minY, box.minZ, box.maxX, box.maxY, box.maxZ); }
    private record NativeGame(double x, double y, double z, Entity entity) implements Game {
        public OverlayState overlayMod() { return new OverlayState(VisualEnvironment.hiddenFoliage(), VisualEnvironment.hiddenFoliage()); }
        public Hit mouseOver() {
            var hit = MinecraftClient.getInstance().crosshairTarget;
            if (hit instanceof BlockHitResult block && hit.getType() == HitResult.Type.BLOCK)
                return new Hit(true, Side.valueOf(block.getSide().name()), position(block.getBlockPos()));
            return new Hit(false, null, null);
        }
        public dev.lunarmodules.modules.blockoutline.BlockOutlineBoundary.Camera camera() {
            return new dev.lunarmodules.modules.blockoutline.BlockOutlineBoundary.Camera(x, y, z);
        }
        public World world() { return new World() {
            public dev.lunarmodules.modules.blockoutline.BlockOutlineBoundary.BlockState state(Position pos) {
                var world = MinecraftClient.getInstance().world;
                BlockPos nativePos = new BlockPos(pos.x(), pos.y(), pos.z());
                var state = world.getBlockState(nativePos);
                return new dev.lunarmodules.modules.blockoutline.BlockOutlineBoundary.BlockState() {
                    public Side multiBlockDirection(World unused, Position p) {
                        if (state.getBlock() instanceof DoorBlock)
                            return state.get(DoorBlock.HALF) == DoubleBlockHalf.LOWER ? Side.UP : Side.DOWN;
                        if (state.getBlock() instanceof BedBlock) {
                            Direction facing = state.get(BedBlock.FACING);
                            return Side.valueOf((state.get(BedBlock.PART) == BedPart.FOOT ? facing : facing.getOpposite()).name());
                        }
                        return null;
                    }
                    public Shape shape(World unused, Position p) { return new NativeShape(state.getOutlineShape(world, nativePos, ShapeContext.of(entity))); }
                };
            }
            public boolean foliage(Position p) {
                var block = MinecraftClient.getInstance().world.getBlockState(new BlockPos(p.x(), p.y(), p.z())).getBlock();
                return block instanceof LeavesBlock || block instanceof PlantBlock;
            }
        }; }
    }
    private static Position position(BlockPos pos) { return new Position(pos.getX(), pos.getY(), pos.getZ()); }
    private record NativeRenderer(MatrixStack matrices, VertexConsumerProvider consumers, float partialTicks, int[] vertices) implements Renderer {
        // RenderLayer owns the modern blend/depth/line state; the portable per-vertex stream owns color.
        public void shade(Shade shade) {}
        public void globalColor(float r, float g, float b, float a) {}
        public void state(StateCall call) {}
        public boolean query(StateQuery query) { throw new UnsupportedOperationException("Legacy selection path"); }
        public void blend(Blend source, Blend dest) {}
        public void lineWidth(float width) {}
        public Buffer legacyLines(Format format) { throw new UnsupportedOperationException("Legacy selection path"); }
        public ModernLines modernLines(float width, boolean sourceFlag) { return new NativeBuffer(consumers.getBuffer(VisualRenderLayers.outline(width)), matrices, vertices); }
        public Buffer quads(Pipeline pipeline, boolean modern) { return new NativeBuffer(consumers.getBuffer(VisualRenderLayers.overlay(pipeline)), matrices, vertices); }
        public PoseMatrix overlayPose() { return new PositionMatrix(matrices.peek().getPositionMatrix()); }
        public void setup(Pipeline pipeline) {}
        public void clear(Pipeline pipeline) {}
    }
    private static final class NativeBuffer implements BlockOutline.ModernSegmentLines {
        private final VertexConsumer consumer;
        private final MatrixStack matrices;
        private final int[] vertices;
        NativeBuffer(VertexConsumer consumer, MatrixStack matrices, int[] vertices) { this.consumer = consumer; this.matrices = matrices; this.vertices = vertices; }
        public void position(double x, double y, double z) { consumer.vertex((float) x, (float) y, (float) z); vertices[0]++; }
        public void position(PoseMatrix pose, float x, float y, float z) { consumer.vertex(((PositionMatrix) pose).matrix, x, y, z); vertices[0]++; }
        public void color(float r, float g, float b, float a) { consumer.color(r, g, b, a); }
        public void color(int r, int g, int b, int a) { consumer.color(r, g, b, a); }
        public void normal(NormalMatrix normal, float x, float y, float z) {
            var n = ((Normals) normal).matrix.transform(x, y, z, new org.joml.Vector3f()); consumer.normal(n.x, n.y, n.z);
        }
        public void endVertex() {}
        public void end() {}
        public void defaultColor(BlockOutlineGeometry.Rgba color) {}
        public void line(double x, double y, double z, double X, double Y, double Z,
                         BlockOutlineGeometry.Rgba first, BlockOutlineGeometry.Rgba second) {
            float nx = (float)(X-x), ny = (float)(Y-y), nz = (float)(Z-z);
            float length = (float)Math.sqrt(nx*nx+ny*ny+nz*nz); nx/=length; ny/=length; nz/=length;
            PoseMatrix pose = new PositionMatrix(matrices.peek().getPositionMatrix());
            NormalMatrix normals = new Normals(matrices.peek().getNormalMatrix());
            position(pose, (float)x, (float)y, (float)z); color(first.r(),first.g(),first.b(),first.a()); normal(normals,nx,ny,nz);
            position(pose, (float)X, (float)Y, (float)Z); color(second.r(),second.g(),second.b(),second.a()); normal(normals,nx,ny,nz);
        }
    }
}
