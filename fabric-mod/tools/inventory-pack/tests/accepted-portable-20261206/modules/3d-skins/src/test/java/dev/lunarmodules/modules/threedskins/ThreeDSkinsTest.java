package dev.lunarmodules.modules.threedskins;

import dev.lunarmodules.modules.threedskins.SkinDataCache.TextureKey;
import dev.lunarmodules.modules.threedskins.ThreeDSkinsModule.BodyPart;
import dev.lunarmodules.modules.threedskins.ThreeDSkinsModule.Player;
import java.nio.IntBuffer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicInteger;

/** Fixtures are derived from the saved C_03411/07/10/13 and feature helper operands. */
public final class ThreeDSkinsTest {
    private static int checks;
    private static final UUID SELF = UUID.fromString("00000000-0000-4000-8000-000000000001");
    private static final UUID OTHER = UUID.fromString("00000000-0000-4000-8000-000000000002");
    private static final TextureKey SKIN = new TextureKey("fixture:skin");
    public static void main(String[] args) throws Exception {
        settings(); imageAndHatScan(); faceMappings(); extrusion(); cubeGeometry(); emissionAndTransforms();
        legacyLifecycle(); cache(); cacheOwnership(); gates(); featuresAndFirstPerson(); skulls(); localEvidence();
        System.out.println("ThreeDSkinsTest PASS (" + checks + " assertions; source-derived fixtures, no native/client execution)");
    }
    private static void check(boolean condition, String message) { checks++; if (!condition) throw new AssertionError(message); }
    private static void eq(Object expected, Object actual) { check(expected.equals(actual), "expected " + expected + " but got " + actual); }
    private static void bits(float expected, float actual) { check(Float.floatToRawIntBits(expected) == Float.floatToRawIntBits(actual), "float bits " + expected + " != " + actual); }
    private static void throwsType(Class<? extends Throwable> type, Runnable run) {
        checks++;
        try { run.run(); } catch (Throwable failure) { if (type.isInstance(failure)) return; throw new AssertionError(failure); }
        throw new AssertionError("Expected " + type.getSimpleName());
    }
    private static SkinImage image(int... coordinates) {
        int[] argb = new int[64 * 64];
        for (int i = 0; i < coordinates.length; i += 3) argb[coordinates[i + 1] * 64 + coordinates[i]] = coordinates[i + 2] << 24;
        return SkinImage.argb(64, 64, argb);
    }
    private static MeshPart head(SkinImage image) { return SolidPixelWrapper.head(image, e -> { throw new AssertionError(e); }); }
    private static Player player(UUID id) { return player(id, true, false, true, false, false, false, true, 196.0, false, false, false, false, false); }
    private static Player player(UUID id, boolean uploaded, boolean defaultSkin, boolean suitsEmpty,
                                  boolean invisible, boolean dummy, boolean emoting, boolean camera, double distance,
                                  boolean crouching, boolean red, boolean skull, boolean limbHidden, boolean otherHidden) {
        return new Player(id, SKIN, uploaded, defaultSkin, suitsEmpty, invisible, dummy, emoting, camera, distance,
                new ThreeDSkinsModule.Vec3(14.0, 0, 0), EnumSet.allOf(BodyPart.class), crouching, red, skull, limbHidden, otherHidden);
    }
    private static ThreeDSkinsModule module(SkinImage image, int version) {
        return new ThreeDSkinsModule(key -> new SkinDataCache.NativeImageTexture(image), version,
                e -> { throw new AssertionError(e); }, e -> { throw new AssertionError(e); });
    }
    private static void settings() {
        SkinSettings s = new SkinSettings();
        check(!s.enabled && s.enableHat && s.enableJacket && s.enableLeftSleeve && s.enableRightSleeve && s.enableLeftPants && s.enableRightPants && s.enableSkulls && s.enableSkullsItems && s.showOthers, "boolean defaults");
        bits(1.15F, s.baseVoxelSize.get()); bits(1.05F, s.bodyVoxelWidthSize.get()); bits(1.18F, s.headVoxelSize.get());
        bits(1.1F, s.firstPersonVoxelSize.get()); bits(1.1F, s.skullVoxelSize.get()); eq(196, s.distanceSquared());
        s.baseVoxelSize.set(-1); bits(1.001F, s.baseVoxelSize.get()); s.baseVoxelSize.set(Float.NaN); bits(1.4F, s.baseVoxelSize.get());
        s.headVoxelSize.set(Float.POSITIVE_INFINITY); bits(1.25F, s.headVoxelSize.get());
        s.firstPersonVoxelSize.set(100); bits(1.3F, s.firstPersonVoxelSize.get()); s.skullVoxelSize.set(100); bits(1.2F, s.skullVoxelSize.get());
        s.renderDistanceLod(0); eq(25, s.distanceSquared()); s.renderDistanceLod(41); eq(1600, s.distanceSquared());
        s.enabled = true; s.enableHat = false;
        SkinSettings loaded = new SkinSettings(); loaded.load(s.save()); eq(s.save(), loaded.save());
        loaded.reset(); eq(new SkinSettings().save(), loaded.save());
        check(loaded.save().keySet().containsAll(Set.of("baseVoxelSize", "bodyVoxelWidthSize", "headVoxelSize", "firstPersonVoxelSize", "renderDistanceLod", "skullVoxelSize")), "exact config keys");
    }
    private static void imageAndHatScan() {
        SkinImage rgba = SkinImage.rgba8(3, 1, IntBuffer.wrap(new int[]{0xAABBCC00, 0x11223301, 0x445566FF}));
        check(!rgba.present(0, 0) && rgba.present(1, 0) && !rgba.opaque(1, 0) && rgba.opaque(2, 0), "low alpha byte");
        SkinImage argb = image(32, 0, 1, 63, 15, 255);
        check(argb.present(32, 0) && !argb.opaque(32, 0) && argb.opaque(63, 15), "ARGB conversion");
        check(SolidPixelWrapper.hasHatPixels(argb), "hat endpoints inclusive");
        check(!SolidPixelWrapper.hasHatPixels(image(31, 0, 255, 32, 16, 255)), "hat rectangle excludes outside");
        check(!SolidPixelWrapper.hasHatPixels(SkinImage.argb(64, 32, new int[2048])), "legacy 64x32 hat scan false");
        AtomicInteger errors = new AtomicInteger();
        MeshPart failed = SolidPixelWrapper.wrap(SkinImage.argb(1, 1, new int[1]), 8, 8, 8, 32, 0, false, 0.6F, e -> errors.incrementAndGet());
        check(failed.cubes().isEmpty() && errors.get() == 1, "source discards partial mesh after invalid image");
    }
    private static void faceMappings() {
        SolidPixelWrapper.Dimensions d = new SolidPixelWrapper.Dimensions(8, 12, 4);
        SolidPixelWrapper.UV base = new SolidPixelWrapper.UV(16, 32), uv = new SolidPixelWrapper.UV(2, 1);
        int[][] expected = {{22,33}, {30,33}, {22,37}, {34,37}, {18,37}, {30,37}};
        int[][] expectedPos = {{2,0,2}, {2,11,2}, {2,1,0}, {5,1,3}, {0,1,1}, {7,1,2}};
        for (Direction face : Direction.values()) {
            int n = face.ordinal();
            eq(new SolidPixelWrapper.UV(expected[n][0], expected[n][1]), SolidPixelWrapper.textureUV(base, uv, d, face));
            eq(new SolidPixelWrapper.Position(expectedPos[n][0], expectedPos[n][1], expectedPos[n][2]), SolidPixelWrapper.voxel(uv, d, face));
            SolidPixelWrapper.UV size = SolidPixelWrapper.faceSize(d, face);
            for (int u = 0; u < size.u(); u++) for (int v = 0; v < size.v(); v++) {
                SolidPixelWrapper.UV point = new SolidPixelWrapper.UV(u, v);
                eq(point, SolidPixelWrapper.faceUV(SolidPixelWrapper.voxel(point, d, face), d, face));
            }
            eq(face, face.opposite().opposite());
        }
    }
    private static int quads(MeshPart mesh) { return mesh.cubes().stream().mapToInt(c -> c.quads().size()).sum(); }
    private static void extrusion() {
        check(head(image()).cubes().isEmpty(), "transparent image emits no geometry");
        MeshPart one = head(image(43, 11, 255));
        eq(1, one.cubes().size()); eq(5, quads(one));
        eq(List.of(Direction.DOWN, Direction.UP, Direction.NORTH, Direction.WEST, Direction.EAST), one.cubes().get(0).quads().stream().map(VoxelCube.Quad::face).toList());
        VoxelCube.Quad north = one.cubes().get(0).quads().get(2);
        bits(-1.0F, north.vertices().get(1).x()); bits(-8 + 0.6F + 3, north.vertices().get(1).y()); bits(-4, north.vertices().get(1).z());
        bits(44.0F / 64, north.vertices().get(0).u()); bits(11.0F / 64, north.vertices().get(0).v());
        bits(0, north.normalX()); bits(0, north.normalY()); bits(-1, north.normalZ());
        eq(8, quads(head(image(43, 11, 255, 44, 11, 255))));
        eq(9, quads(head(image(43, 11, 255, 44, 11, 128))));
        eq(8, quads(head(image(43, 11, 128, 44, 11, 128))));
        eq(6, quads(head(image(40, 11, 255)))); // lone face-edge pixel keeps the inward face
        MeshPart corner = head(image(40, 11, 255, 39, 11, 255));
        eq(2, corner.cubes().size()); eq(8, quads(corner));
        check(corner.cubes().stream().flatMap(c -> c.quads().stream()).anyMatch(q -> {
            VoxelCube.Vertex a = q.vertices().get(2), b = q.vertices().get(3);
            return a.x() == b.x() && a.y() == b.y() && a.z() == b.z();
        }), "cross-face edge connection produces source corner reduction");
        // Each overlay fixture comes from C_03413's exact atlas base and dimensions.
        MeshPart[] standard = SolidPixelWrapper.body(image(5,55,255, 5,39,255, 53,55,255, 45,39,255, 21,39,255), false, e -> { throw new AssertionError(e); });
        for (MeshPart part : standard) eq(1, part.cubes().size());
        bits(-2.5F + 3, standard[2].cubes().get(0).quads().get(0).vertices().get(0).y());
        MeshPart[] slim = SolidPixelWrapper.body(image(53,55,255), true, e -> { throw new AssertionError(e); });
        bits(-0.5F, slim[2].cubes().get(0).quads().get(0).vertices().get(1).x());
    }
    private static void cubeGeometry() {
        VoxelCube cube = new VoxelCube(4, 8, 1, 2, 3, 1, false, 64, 32, Set.of(), List.of());
        eq(6, cube.quads().size());
        float[][] first = {{2,2,4}, {2,3,3}, {2,2,3}, {1,2,4}, {1,2,3}, {2,2,4}};
        for (Direction side : Direction.values()) {
            VoxelCube.Quad q = cube.quads().get(side.ordinal()); VoxelCube.Vertex v = q.vertices().get(0);
            bits(first[side.ordinal()][0], v.x()); bits(first[side.ordinal()][1], v.y()); bits(first[side.ordinal()][2], v.z());
            bits(5.0F / 64, v.u()); bits(8.0F / 32, v.v());
            bits(side.stepX(), q.normalX()); bits(side.stepY(), q.normalY()); bits(side.stepZ(), q.normalZ());
        }
        VoxelCube mirror = new VoxelCube(4, 8, 1, 2, 3, 1, true, 64, 32, Set.of(), List.of());
        bits(-1, mirror.quads().get(5).normalX());
        bits(4.0F / 64, mirror.quads().get(0).vertices().get(1).u());
        VoxelCube triangle = new VoxelCube(0, 0, 0, 0, 0, 1, false, 64, 64, Set.of(), List.<Direction[]>of(new Direction[]{Direction.SOUTH, Direction.WEST}));
        VoxelCube.Quad down = triangle.quads().get(0);
        bits(down.vertices().get(2).x(), down.vertices().get(3).x()); bits(down.vertices().get(2).z(), down.vertices().get(3).z());
    }
    private static final MeshPart.Matrices IDENTITY = new MeshPart.Matrices() {
        public float positionX(float x, float y, float z, float w) { return x; }
        public float positionY(float x, float y, float z, float w) { return y; }
        public float positionZ(float x, float y, float z, float w) { return z; }
        public float normalX(float x, float y, float z) { return x; }
        public float normalY(float x, float y, float z) { return y; }
        public float normalZ(float x, float y, float z) { return z; }
    };
    private static final class Stack implements MeshPart.PoseStack {
        int depth;
        final List<String> calls = new ArrayList<>();
        final List<float[]> scales = new ArrayList<>();
        final List<double[]> translations = new ArrayList<>();
        public void push() { depth++; calls.add("push"); }
        public void pop() { depth--; calls.add("pop"); }
        public void translate(double x, double y, double z) { translations.add(new double[]{x,y,z}); calls.add("translate"); }
        public void scale(float x, float y, float z) { scales.add(new float[]{x,y,z}); calls.add("scale"); }
        public void rotateRadians(Direction.Axis axis, float radians) { calls.add(axis.name()); }
        public MeshPart.Matrices last() { calls.add("last"); return IDENTITY; }
    }
    private static void emissionAndTransforms() {
        MeshPart mesh = head(image(43,11,255)); mesh.position(2,3,4); mesh.rotation(0.1F, 0.2F, 0.3F);
        Stack stack = new Stack(); List<MeshPart.RenderVertex> vertices = new ArrayList<>();
        mesh.render(stack, vertices::add, 123, 456);
        eq(List.of("push", "translate", "Z", "Y", "X", "last", "pop"), stack.calls); eq(0, stack.depth); eq(20, vertices.size());
        bits(2 * 0.0625F, (float)stack.translations.get(0)[0]);
        MeshPart.RenderVertex first = vertices.get(0); VoxelCube.Vertex original = mesh.cubes().get(0).quads().get(0).vertices().get(0);
        bits(original.x() * 0.0625F, first.x()); bits(original.y() * 0.0625F, first.y()); bits(original.z() * 0.0625F, first.z());
        eq(456, first.overlay()); eq(123, first.light()); bits(1, first.alpha()); bits(-1, first.normalY());
        Stack failureStack = new Stack(); throwsType(IllegalStateException.class, () -> mesh.render(failureStack, v -> { throw new IllegalStateException("sink"); }, 0, 0)); eq(0, failureStack.depth);
        mesh.visible = false; Stack invisible = new Stack(); mesh.render(invisible, vertices::add, 0, 0); check(invisible.calls.isEmpty(), "invisible no stack mutation");
        MeshPart empty = head(image()); empty.render(invisible, vertices::add, 0, 0); check(invisible.calls.isEmpty(), "empty no stack mutation");
        // Matrix endpoints must be called with scaled coordinates and unit w; normals precede vertices.
        List<String> trace = new ArrayList<>();
        MeshPart.Matrices translated = new MeshPart.Matrices() {
            public float positionX(float x, float y, float z, float w) { bits(1,w); trace.add("px"); return x + 7; }
            public float positionY(float x, float y, float z, float w) { trace.add("py"); return y + 8; }
            public float positionZ(float x, float y, float z, float w) { trace.add("pz"); return z + 9; }
            public float normalX(float x, float y, float z) { trace.add("nx"); return x + 10; }
            public float normalY(float x, float y, float z) { trace.add("ny"); return y + 20; }
            public float normalZ(float x, float y, float z) { trace.add("nz"); return z + 30; }
        };
        vertices.clear(); mesh.emitModern(translated, vertices::add, 1, 2, .1F,.2F,.3F,.4F,.25F);
        eq(List.of("nx","ny","nz","px","py","pz"), trace.subList(0, 6)); bits(original.x()*.25F+7, vertices.get(0).x()); bits(19, vertices.get(0).normalY()); bits(.4F, vertices.get(0).alpha());
    }
    private static final class Batch implements MeshPart.LegacyBatch {}
    private static final class Legacy implements MeshPart.LegacyBackend {
        int depth, compileCount, deletes, draws, setups, clears; boolean shaders, fail;
        List<MeshPart.LegacyVertex> compiledVertices; final List<String> calls = new ArrayList<>();
        final List<Float> angles = new ArrayList<>(); final List<float[]> scales = new ArrayList<>(); final List<double[]> translations = new ArrayList<>();
        public void push(){ depth++; calls.add("push"); } public void pop(){ depth--; calls.add("pop"); }
        public void translate(double x,double y,double z){ calls.add("translate"); translations.add(new double[]{x,y,z}); }
        public void scale(float x,float y,float z){ calls.add("scale"); scales.add(new float[]{x,y,z}); }
        public void rotateDegrees(float a,float x,float y,float z){ calls.add(y==1 ? "Y" : x==1 ? "X" : "Z"); angles.add(a); }
        public boolean shadersEnabled(){ return shaders; }
        public MeshPart.LegacyBatch compile(List<MeshPart.LegacyVertex> vertices,boolean shaders){ compileCount++; compiledVertices=vertices; calls.add("compile"); return new Batch(); }
        public void delete(MeshPart.LegacyBatch batch){ deletes++; calls.add("delete"); }
        public void setupTextureRenderState(String texture, MeshPart.LegacyType type){ eq("lunar_3d_skins", type.name()); eq("QUADS",type.drawMode()); eq("SRC_ALPHA",type.blend().sourceColor()); eq(4096,type.bufferSize()); setups++; calls.add("setup"); }
        public void clearTextureRenderState(String texture, MeshPart.LegacyType type){ clears++; calls.add("clear"); }
        public void draw(MeshPart.LegacyBatch batch){ draws++; calls.add("draw"); if(fail) throw new IllegalStateException("draw"); }
    }
    private static void legacyLifecycle() {
        MeshPart mesh = head(image(43,11,255)); mesh.position(2,3,4); mesh.rotation(.1F,.2F,.3F);
        Legacy backend = new Legacy(); mesh.renderLegacy(backend, .0625F, .998F,.4F,1.15F,1.035F,1.15F,"fixture:skin");
        eq(List.of("push","translate","Y","X","Z","translate","scale","compile","setup","draw","clear","pop"), backend.calls);
        bits(.2F * (float)(180.0/Math.PI), backend.angles.get(0)); eq(0,backend.depth); eq(20,backend.compiledVertices.size());
        bits(.998F*.0625F,(float)backend.translations.get(1)[0]); bits(.4F*.0625F,(float)backend.translations.get(1)[1]);
        mesh.renderLegacy(backend,.0625F,"fixture:skin"); eq(1,backend.compileCount); eq(0,backend.deletes);
        backend.shaders=true; mesh.renderLegacy(backend,.0625F,"fixture:skin"); eq(2,backend.compileCount); eq(1,backend.deletes);
        mesh.renderLegacy(backend,.1F,"fixture:skin"); eq(3,backend.compileCount); eq(2,backend.deletes);
        backend.fail=true; throwsType(IllegalStateException.class, () -> mesh.renderLegacy(backend,.1F,"fixture:skin")); eq(0,backend.depth); eq(backend.setups,backend.clears);
        throwsType(IllegalStateException.class, () -> mesh.renderLegacy(new Legacy(),.1F,"fixture:skin"));
        mesh.close(); eq(3,backend.deletes); mesh.close(); eq(3,backend.deletes);
    }
    private static void cache() {
        AtomicInteger requests = new AtomicInteger(), readbacks = new AtomicInteger(), builds = new AtomicInteger(), errors = new AtomicInteger();
        CompletableFuture<SkinImage> future = new CompletableFuture<>();
        SkinDataCache.DownloadedAccess access = new SkinDataCache.DownloadedAccess() {
            public CompletableFuture<SkinImage> requestContent(){ requests.incrementAndGet(); return future; }
            public CompletableFuture<SkinImage> submitRgba8Readback(int x,int y,int w,int h){ eq(0,x);eq(0,y);eq(64,w);eq(64,h); readbacks.incrementAndGet(); return CompletableFuture.completedFuture(image(43,11,255)); }
        };
        Map<TextureKey,SkinDataCache.Texture> textures = new HashMap<>(); textures.put(SKIN,new SkinDataCache.Downloaded(access));
        SkinDataCache<Integer> cache = new SkinDataCache<>(textures::get,5,e -> errors.incrementAndGet());
        check(cache.player(SKIN,false,false,i -> 1).isEmpty(), "unuploaded cache gate"); check(cache.player(SKIN,true,true,i -> 1).isEmpty(), "default texture cache gate"); eq(0,requests.get());
        check(cache.get(SKIN,i -> builds.incrementAndGet()).isEmpty(), "pending first request"); check(cache.get(SKIN,i -> 99).isEmpty(), "pending reuse"); eq(1,requests.get());
        future.completeExceptionally(new IllegalStateException("download content unavailable"));
        eq(1,cache.get(SKIN,i -> 99).orElseThrow()); eq(1,builds.get()); eq(1,readbacks.get()); eq(0,cache.pendingCount()); eq(1,cache.readyCount());
        TextureKey other=new TextureKey("fixture:other"); textures.put(other,new SkinDataCache.NativeImageTexture(image()));
        check(cache.get(other,i -> 2).isEmpty(), "native image unavailable below 6");
        SkinDataCache<Integer> modern = new SkinDataCache<>(textures::get,6,e -> errors.incrementAndGet());
        eq(2,modern.get(other,i -> 2).orElseThrow()); eq(1,modern.get(SKIN,i -> 1).orElseThrow());
        modern.keepOnly(SKIN); eq(1,modern.readyCount()); eq(1,modern.get(SKIN,i -> 99).orElseThrow());
        modern.remove(SKIN); eq(0,modern.readyCount()); modern.clear(); eq(0,modern.pendingCount());
        // Failed build remains pending and is logged at every poll, matching C_03395.
        SkinDataCache<Integer> bad = new SkinDataCache<>(key -> new SkinDataCache.Downloaded(access),6,e -> errors.incrementAndGet());
        check(bad.get(SKIN,i -> { throw new IllegalArgumentException("build"); }).isEmpty(), "build exception poll");
        eq(1,bad.pendingCount()); check(bad.get(SKIN,i -> 1).isEmpty(), "failure not silently retried"); eq(2,errors.get());
        SkinDataCache<Integer> unavailable=new SkinDataCache<>(k -> new SkinDataCache.Unreadable(),33,e -> {throw new AssertionError(e);});
        check(unavailable.get(SKIN,i -> 1).isEmpty(), "unreadable texture explicit absence");
    }
    private static void gates() {
        ThreeDSkinsModule m=module(image(),6); Player p=player(OTHER);
        ThreeDSkinsModule.LocalPlayer local=new ThreeDSkinsModule.LocalPlayer(SELF,new ThreeDSkinsModule.Vec3(0,0,0));
        check(!m.shouldRender(p,local), "disabled"); m.settings.enabled=true; check(m.shouldRender(p,local), "distance equal LOD allowed");
        m.settings.showOthers=false; check(!m.shouldRender(p,local), "show others false"); check(m.shouldRender(p,null), "no local player does not reject other"); m.settings.showOthers=true;
        check(!m.shouldRender(player(OTHER,true,false,false,false,false,false,true,0,false,false,false,false,false),local), "suit blocks");
        check(!m.shouldRender(player(OTHER,false,false,true,false,false,false,true,0,false,false,false,false,false),local), "upload gate");
        check(!m.shouldRender(player(OTHER,true,false,true,true,false,false,true,0,false,false,false,false,false),local), "invisible gate");
        check(!m.shouldRender(player(OTHER,true,false,true,false,false,true,true,0,false,false,false,false,false),local), "emote gate");
        check(!m.shouldRender(player(OTHER,true,false,true,false,false,false,true,Math.nextUp(196.0),false,false,false,false,false),local), "just outside LOD");
        check(m.shouldRender(player(OTHER,true,false,true,false,true,false,true,1000,false,false,false,false,false),local), "dummy self ignores camera LOD");
        check(m.shouldRender(player(OTHER,true,false,true,false,false,false,false,1000,false,false,false,false,false),local), "missing camera ignores LOD");
        m.settings.enableHat=false; check(!m.shouldRender(p,local), "enableHat also gates body");
        Set<BodyPart> replaced=new HashSet<>(); m.addReplacedBodyParts(p,local,replaced); eq(5,replaced.size()); check(!replaced.contains(BodyPart.HEAD), "replacement handler independent of shouldRender");
        m.settings.showOthers=false; replaced.clear(); m.addReplacedBodyParts(p,local,replaced); check(replaced.isEmpty(), "replacement others gate");
        m.settings.showOthers=true; m.settings.renderDistanceLod(13); m.addReplacedBodyParts(p,local,replaced); check(replaced.isEmpty(), "replacement position LOD");
        m.addReplacedBodyParts(p,null,replaced); eq(5,replaced.size());
        eq(1,m.featurePassCount());check(m.featureUsesPlayerTexture(),"source feature uses player texture");eq("C_00371.f_00730",m.featureRenderTypeSource());
        m.settings.enabled=false;eq(0,m.featurePassCount());
    }
    private static void cacheOwnership() {
        CompletableFuture<SkinImage> pending=new CompletableFuture<>();AtomicInteger builds=new AtomicInteger();
        SkinDataCache.DownloadedAccess content=new SkinDataCache.DownloadedAccess(){
            public CompletableFuture<SkinImage> requestContent(){return pending;}
            public CompletableFuture<SkinImage> submitRgba8Readback(int x,int y,int w,int h){throw new AssertionError("not a download failure");}
        };
        SkinDataCache<Integer> detached=new SkinDataCache<>(k->new SkinDataCache.Downloaded(content),6,e->{throw new AssertionError(e);});
        check(detached.get(SKIN,i->builds.incrementAndGet()).isEmpty(),"initial detached pending");
        detached.clear();check(!pending.isCancelled(),"clear does not cancel borrowed content future");
        pending.complete(image());eq(1,builds.get());eq(0,detached.readyCount());eq(0,detached.pendingCount());
        eq(2,detached.get(SKIN,i->builds.incrementAndGet()).orElseThrow());

        Map<TextureKey,SkinDataCache.Texture> textures=new HashMap<>();textures.put(SKIN,new SkinDataCache.NativeImageTexture(image(43,11,255)));
        ThreeDSkinsModule m=new ThreeDSkinsModule(textures::get,6,e->{throw new AssertionError(e);},e->{throw new AssertionError(e);});Player p=player(SELF);
        check(m.hasHatPixels(p),"separate hat cache populated");MeshPart before=m.head(p).orElseThrow();
        textures.put(SKIN,new SkinDataCache.NativeImageTexture(image()));m.onPlayerRemoved(SKIN);
        check(m.hasHatPixels(p),"player removal leaves static-source hat cache intact");check(m.head(p).orElseThrow()!=before,"head cache removed independently");
        m.onWorldTransition(new TextureKey("fixture:local-other"));check(m.hasHatPixels(p),"world transition also leaves hat cache intact");
        check(m.head(p).orElseThrow().cubes().isEmpty(),"rebuilt head uses replacement image");
    }
    private static ThreeDSkinsModule.NativePart nativePart(MeshPart.PartPose pose) {
        return new ThreeDSkinsModule.NativePart(){
            public boolean visible(){ return true; } public MeshPart.PartPose pose(){ return pose; }
            public void translateAndRotate(MeshPart.PoseStack stack){ stack.translate(pose.x()*.0625F,pose.y()*.0625F,pose.z()*.0625F); }
        };
    }
    private static ThreeDSkinsModule.PlayerModel model(boolean slim) {
        return new ThreeDSkinsModule.PlayerModel(){
            public boolean slim(){return slim;} public ThreeDSkinsModule.NativePart part(BodyPart part){return nativePart(MeshPart.PartPose.ZERO);}
        };
    }
    private static void featuresAndFirstPerson() {
        SkinImage pixels=image(43,11,255,5,55,255,5,39,255,53,55,255,45,39,255,21,39,255);
        ThreeDSkinsModule m=module(pixels,33); m.settings.enabled=true; Player p=player(SELF,true,false,true,false,false,false,true,0,true,true,false,false,false);
        Stack stack=new Stack(); List<MeshPart.RenderVertex> vertices=new ArrayList<>();
        check(m.renderBodyModern(p,null,model(false),stack,vertices::add,123), "modern body"); eq(0,stack.depth); eq(5,stack.scales.size());
        bits(1.15F,stack.scales.get(0)[0]);bits(1.035F,stack.scales.get(0)[1]);bits(1.15F,stack.scales.get(0)[2]); bits(1.05F,stack.scales.get(4)[0]);
        MeshPart[] body=m.body(p,false).orElseThrow(); bits(.998F,body[2].x);bits(-.998F,body[3].x);bits(-.2F,body[0].y);bits(.6F,body[4].y);
        check(vertices.stream().allMatch(v -> v.overlay()==196608), "body red overlay");
        Stack hs=new Stack(); check(m.renderHeadModern(p,null,model(false),hs,vertices::add,10), "modern head");
        eq("scale",hs.calls.get(0)); eq(0,hs.depth); bits(1.18F,hs.scales.get(0)[0]); // outer scale intentionally not undone
        Player skull=player(SELF,true,false,true,false,false,false,true,0,false,false,true,false,false);
        check(!m.renderHeadModern(skull,null,model(false),new Stack(),vertices::add,0), "equipped skull blocks head");
        Player hidden=player(SELF,true,false,true,false,false,false,true,0,false,false,true,true,false);
        check(m.renderHeadModern(hidden,null,model(false),new Stack(),vertices::add,0), "hidden native helmet permits head");
        // Cache key does not include slimness; preserve first request's mesh object.
        check(m.body(p,true).orElseThrow()==body,"first slimness wins");
        ThreeDSkinsModule.NativePart arm=nativePart(new MeshPart.PartPose(.1F,.2F,.3F,4,5,6));
        Stack fp=new Stack(); AtomicInteger buffer=new AtomicInteger(),flush=new AtomicInteger();
        check(m.renderFirstPersonModern(33,arm,false,p,false,true,fp,null,new ThreeDSkinsModule.FirstPersonBuffers(){
            public MeshPart.VertexSink requiredBuffer(){buffer.incrementAndGet();return vertices::add;} public void flush(){flush.incrementAndGet();}
        },7),"first person 33"); eq(1,buffer.get());eq(1,flush.get());eq(0,fp.depth);
        float extra=1.1F-1.0F; float expectedX=4; expectedX-=.4F; expectedX-=.6F; expectedX+=2.0F*extra/.4F;
        float expectedY=5;expectedY+=.4F;expectedY+=.5F*extra/.4F;
        bits(expectedX*.0625F,(float)fp.translations.get(0)[0]);bits(expectedY*.0625F,(float)fp.translations.get(0)[1]);
        bits(0,body[2].x);bits(0,body[2].y);bits(0,body[2].xRot);
        Stack fp6=new Stack(); check(m.renderFirstPersonModern(6,arm,false,p,true,false,fp6,vertices::add,null,7),"first person 6 direct");
        throwsType(IllegalArgumentException.class,()->m.renderFirstPersonModern(5,arm,false,p,false,true,new Stack(),vertices::add,null,0));
        check(!m.renderFirstPersonModern(33,arm,true,p,false,true,new Stack(),null,null,0),"hidden arm bypasses buffer service");
        Stack broken=new Stack();throwsType(NullPointerException.class,()->m.renderFirstPersonModern(33,arm,false,p,false,true,broken,null,null,0)); eq(0,broken.depth);bits(0,body[2].x);
        Legacy legacy=new Legacy(); check(m.renderFirstPersonLegacy(arm,false,p,false,true,legacy,.0625F),"legacy first person"); bits(expectedX,body[2].x);bits(.1F,body[2].xRot);eq(0,legacy.depth);
        ThreeDSkinsModule old=new ThreeDSkinsModule(key -> new SkinDataCache.Downloaded(new SkinDataCache.DownloadedAccess(){
            public CompletableFuture<SkinImage> requestContent(){return CompletableFuture.completedFuture(pixels);}
            public CompletableFuture<SkinImage> submitRgba8Readback(int x,int y,int w,int h){throw new AssertionError();}
        }),5,e->{throw new AssertionError(e);},e->{throw new AssertionError(e);}); old.settings.enabled=true;
        Legacy compat=new Legacy();old.renderLegacyFeatures(p,null,model(false),compat,.0625F,false);eq(0,compat.depth);eq(6,compat.draws);
        check(compat.translations.stream().anyMatch(t -> t[1]==(double).2F),"legacy crouch offset");
        Legacy excludedVersion=new Legacy(); ThreeDSkinsModule old2=new ThreeDSkinsModule(k -> new SkinDataCache.NativeImageTexture(pixels),6,e->{throw new AssertionError(e);},e->{throw new AssertionError(e);}); old2.settings.enabled=true;
        old2.renderHeadLegacy(p,null,model(false),excludedVersion,.0625F,true);check(excludedVersion.translations.stream().noneMatch(t->t[1]==(double).2F),"opaque exact-version predicate preserved");
        m.onPlayerRemoved(SKIN);check(m.body(p,false).orElseThrow()!=body,"player removal invalidates body");m.onWorldTransition(SKIN);
    }
    private static void skulls() {
        ThreeDSkinsModule m=module(image(43,11,255),28);m.settings.enabled=true;
        ThreeDSkinsModule.Profile profile=()->Optional.of(SKIN);
        ThreeDSkinsModule.SkullBlock block=new ThreeDSkinsModule.SkullBlock(){};
        ThreeDSkinsModule.SkullItem item=new ThreeDSkinsModule.SkullItem(){};
        ThreeDSkinsModule.Vec3 zero=new ThreeDSkinsModule.Vec3(0,0,0);
        m.prepareBlockSkull(block,profile,new ThreeDSkinsModule.Vec3(14,0,0),zero);check(!m.skullRenderPending(),"skull strict less-than LOD");
        m.prepareBlockSkull(block,profile,new ThreeDSkinsModule.Vec3(Math.nextDown(14.0),0,0),zero);check(m.skullRenderPending(),"skull inside LOD");eq(profile,m.profile(block));
        List<Boolean> hats=new ArrayList<>();m.prepareSkullModel(profile,nativePart(new MeshPart.PartPose(.1F,.2F,.3F,1,2,3)),new ThreeDSkinsModule.SkullModel(){
            public boolean supportsHatVisibility(){return true;}public void showHat(boolean value){hats.add(value);}
        });eq(List.of(true,false),hats);
        Stack stack=new Stack();check(m.renderSkullModern(profile,stack,v->{},77),"modern skull");eq(0,stack.depth);check(!m.skullRenderPending(),"skull flag consumed");
        eq(List.of("push","scale","X","translate","push","translate","Z","Y","X","last","pop","pop"),stack.calls);
        bits(2-.01F,(float)stack.translations.get(0)[1]);eq(1.0,stack.translations.get(0)[0]);
        check(!m.renderSkullModern(profile,new Stack(),v->{},0),"consume once");
        m.prepareWornSkull(28,false,item,profile,zero,zero);check(!m.skullRenderPending(),"28 requires C_00408 subtype");
        m.prepareWornSkull(27,false,item,profile,zero,zero);check(m.skullRenderPending(),"27 old head item path");eq(profile,m.profile(item));
        m.prepareItemSkull(item,null);check(!m.renderSkullModern(null,new Stack(),v->{},0),"null profile consumes without render");check(!m.skullRenderPending(),"null profile consumed");
        m.prepareItemSkull(item,profile);Legacy legacy=new Legacy();check(m.renderSkullLegacy(profile,legacy),"legacy skull");eq(0,legacy.depth);
        m.settings.enableSkullsItems=false;m.prepareItemSkull(item,profile);check(!m.skullRenderPending(),"disabled skull item option");
        m.settings.enabled=false;m.prepareBlockSkull(block,profile,zero,zero);check(!m.skullRenderPending(),"disabled block hook");
    }
    private static void localEvidence() throws Exception {
        Path source=Path.of("evidence/source/C_03411.java");check(Files.exists(source),"module-relative evidence available");
        check(Files.readString(source).contains("var2.depth - 1 - var0.z") || Files.readString(source).contains("var1.depth - 1 - var0.z"),"saved inverse UV operand");
        String hash=java.util.HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(Files.readAllBytes(source)));
        check(Files.readString(Path.of("evidence/provenance.json")).contains(hash),"local source hash receipt");
        check(Files.readString(Path.of("evidence/bytecode/C_03411.javap.txt")).contains("fadd"),"static bytecode evidence");
    }
}
