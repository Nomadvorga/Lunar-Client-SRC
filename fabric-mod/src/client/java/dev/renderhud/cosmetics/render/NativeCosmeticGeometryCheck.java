package dev.renderhud.cosmetics.render;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.renderhud.cosmetics.catalog.CosmeticCatalog;
import dev.renderhud.cosmetics.cloth.CosmeticRenderPolicy;
import dev.renderhud.cosmetics.cloth.CosmeticRenderSettings;
import dev.renderhud.cosmetics.model.GeckoAnimationRuntime;
import dev.renderhud.cosmetics.model.GeckoStateMachine;
import dev.renderhud.cosmetics.model.MolangExpression;
import net.minecraft.client.util.math.MatrixStack;
import dev.renderhud.cosmetics.rigid.RigidCloak;
import dev.renderhud.cosmetics.rigid.RigidWings;
import dev.renderhud.cosmetics.rigid.RigidTransform;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.VertexConsumer;

/** Selected original assets and native transform math; never initializes a game or GL context. */
public final class NativeCosmeticGeometryCheck {
    private static int assertions;
    private NativeCosmeticGeometryCheck() {}

    public static void main(String[] args) throws Exception {
        var catalog = CosmeticCatalog.load();
        var geometry = new NativeCosmeticGeometry(catalog);
        for (int id : new int[]{7249, 5650, 5596, 5594}) check(geometry.available(payload(id)), "Selected Gecko resource availability " + id);
        check(!geometry.available(payload(5381)) && geometry.supportBoundaries().get(5381).contains("texture animation metadata"),
                "Original Scratch Wings metadata is rejected before target allocation: " + geometry.supportBoundaries().get(5381));
        var wing = catalog.availableEntries().stream().filter(entry -> !entry.geckolibCosmetic()
                && java.util.Set.of("wings", "dragon_wings").contains(entry.category())).findFirst().orElseThrow();
        check(geometry.available(payload(wing.id())), "Original rigid wing resources are available through the portable helper");
        var indexed = catalog.availableEntries().stream().filter(entry -> !entry.geckolibCosmetic()
                && !java.util.Set.of("cloak", "wings", "dragon_wings").contains(entry.category())).findFirst().orElseThrow();
        check(geometry.available(payload(indexed.id())) && geometry.supportBoundaries().get(indexed.id()).contains("SUPPLEMENTAL_SPARSE")
                        && geometry.supportBoundaries().get(indexed.id()).contains("unestablished"),
                "Retained indexed resources use the explicit supplemental sparse profile");
        check(geometry.available(payload(5543)), "Queued Autumn Leaf resources are available through decodeProgram");
        JsonObject cloak = payload(9433);
        check(!CosmeticRenderSettings.DEFAULT.clothCloak() && geometry.available(cloak), "Default 9433 uses the recovered rigid cloak without enabling cloth");
        var metadata = new JsonObject(); metadata.addProperty("clothCloak", true); cloak.add("metadata", metadata);
        check(geometry.available(cloak), "Active cloak metadata selects recovered cloth");
        geometry.settings(new CosmeticRenderPolicy.GlobalSettings(false, true, true), false, "FRIENDS");
        check(geometry.available(cloak) && !geometry.particlesEnabled() && geometry.visibility().equals("FRIENDS"), "Global cloth disable leaves original rigid cloak available");
        check(geometry.available(payload(5596)), "Particle switch preserves original Small Particles Gecko geometry");
        geometry.settings(CosmeticRenderPolicy.GlobalSettings.DEFAULT, true, "SELF_ONLY");
        check(geometry.available(cloak), "Global cloth reactivation retains active metadata");
        var copy = geometry.supportBoundaries();
        boolean immutable = false;
        try { copy.put(1, "changed"); } catch (UnsupportedOperationException expected) { immutable = true; }
        check(immutable, "Support receipt is an immutable snapshot");

        var resources = new CosmeticResources(catalog);
        for (int id : new int[]{7249, 5650, 5596, 5594}) {
            var selected = resources.resolve(id); var program = GeckoStateMachine.decodeProgram(selected.definition().toString());
            var machine = program.machine();
            for (boolean slim : new boolean[]{false, true}) {
                var queries = MolangExpression.Queries.preview(true, slim);
                var model = resources.gecko(machine.modelResource(queries));
                var runtime = new GeckoAnimationRuntime(model, resources.animations(machine.animationResource()), program);
                GeckoAnimationRuntime.Frame frame = null;
                for (double tick : new double[]{0, 1, 8, 10, 20, 40, 80}) {
                    frame = runtime.advance(tick, queries);
                    check(runtime.advance(tick, queries) == frame, "Repeated render pass shares animation sample " + id);
                    for (var bone : model.bones().values()) {
                        var p = frame.transform(bone).position(bone.pivotPixels().multiply(1.0 / 16));
                        check(Double.isFinite(p.x()) && Double.isFinite(p.y()) && Double.isFinite(p.z()), "Finite selected pose " + id);
                    }
                }
                if (id == 5650) check(frame.ignoredAnimationBones().size() == 7, "Original earmuff animation omits seven GEO bones");
                if (id == 5596) check(frame.controllers().getFirst().animation().equals("gui"), "Card context selects original aura GUI clip");
                if (id == 5594) check(machine.modelResource(queries).contains(slim ? "_slim.geo" : "hands.geo"), "Flame Hands selects original skin geometry");
            }
        }

        var aura = resources.resolve(5596); var auraMachine = GeckoStateMachine.decode(aura.definition().toString());
        var wornQueries = MolangExpression.Queries.preview(false, false);
        var playback = new NativeCosmeticGeometry.Playback(new GeckoAnimationRuntime(
                resources.gecko(auraMachine.modelResource(wornQueries)), resources.animations(auraMachine.animationResource()), auraMachine));
        var worn = playback.advance(500, wornQueries);
        check(worn.lifeTick() == 0 && worn.controllers().getFirst().animation().equals("main"), "New worn cosmetic starts its own clock and source main controller");
        check(playback.advance(505.5, wornQueries).lifeTick() == 5.5, "Cosmetic lifetime follows elapsed fractional ticks");
        var repeated = playback.advance(505.5, wornQueries);
        check(playback.advance(505.5, wornQueries) == repeated, "Camera and draw passes share playback state");
        check(playback.advance(10, wornQueries).lifeTick() == 0, "Owner clock rollback resets the cosmetic controller");
        var missingInputs = new NativeCosmeticGeometry.Playback(new GeckoAnimationRuntime(
                resources.gecko(auraMachine.modelResource(wornQueries)), resources.animations(auraMachine.animationResource()), auraMachine));
        boolean missingQueryPreserved = false;
        try { missingInputs.advance(0, MolangExpression.Queries.of(java.util.Map.of())); }
        catch (UnsupportedOperationException expected) { missingQueryPreserved = expected.getMessage().startsWith("Missing Molang query:"); }
        check(missingQueryPreserved, "Native playback preserves missing caller-query errors without substituting zero");

        var settings = CosmeticRenderSettings.fromMetadata(new JsonObject());
        var card = new NativeCosmeticTransforms.Facts(true, false, false, false, false, false, false, false, false, false);
        var player = new NativeCosmeticTransforms.Facts(true, true, true, false, false, true, true, false, false, false);
        JsonObject transforms = JsonParser.parseString("{\"transformations\":[{\"transformType\":\"translate\",\"values\":{\"none\":{\"x\":1,\"y\":0,\"z\":0},\"gui\":{\"x\":2,\"y\":0,\"z\":0},\"player\":{\"x\":8,\"y\":0,\"z\":0}}},{\"transformType\":\"scale\",\"values\":{\"x\":2,\"y\":2,\"z\":2}}]}").getAsJsonObject();
        var matrices = new MatrixStack(); NativeCosmeticTransforms.apply(transforms, settings, card, matrices);
        check(matrices.peek().getPositionMatrix().m30() == 3 && matrices.peek().getPositionMatrix().m00() == 2, "Card GUI/NONE transforms preserve array order");
        matrices = new MatrixStack(); NativeCosmeticTransforms.apply(transforms, settings, player, matrices);
        check(matrices.peek().getPositionMatrix().m30() == 9, "Player preview uses PLAYER transform conditions");
        check(NativeCosmeticTransforms.applies("helmet", settings, player), "Armor metadata gates the transform");
        var disabled = new JsonObject(); disabled.addProperty("showHatsOverHelmet", false);
        check(!NativeCosmeticTransforms.applies("helmet", CosmeticRenderSettings.fromMetadata(disabled), player), "Disabled overlay skips only matching transform");
        var skin = new NativeCosmeticTransforms.Facts(false, false, true, false, false, false, false, false, false, true);
        check(NativeCosmeticTransforms.applies("skin_layer", settings, skin), "Recovered skin-layer eligibility selects SKIN_LAYER with default metadata");
        disabled = new JsonObject(); disabled.addProperty("showHatsOverSkinlayer", false);
        check(!NativeCosmeticTransforms.applies("skin_layer", CosmeticRenderSettings.fromMetadata(disabled), skin), "Metadata disables actual SKIN_LAYER transform");
        check(!NativeCosmeticTransforms.applies("skin_layer", settings, card), "Card preview cannot borrow world skin-layer eligibility");
        NativeCloakElytraTextures.reserve(704, 5440, true, 10);
        check(true, "Actual 9433 converter fits the bounded CPU working set");
        for (int[] dimensions : new int[][]{{0, 1, 1}, {Integer.MAX_VALUE, Integer.MAX_VALUE, 1}, {8192, 8192, 1}, {22, 17, Integer.MAX_VALUE}}) {
            boolean rejected = false;
            try { NativeCloakElytraTextures.reserve(dimensions[0], dimensions[1], true, dimensions[2]); }
            catch (java.io.IOException expected) { rejected = true; }
            check(rejected, "Conversion rejects invalid/oversized source before decode or working-array allocation");
        }
        geometry.settings(new CosmeticRenderPolicy.GlobalSettings(true, false, false), true, "SELF_ONLY");
        check(geometry.elytraTexture(new com.google.gson.JsonArray(), null, null) == null, "Disabled elytra replacement preserves incoming texture without state or allocation");
        check(geometry.replacesCape(equipped(9433)) && !geometry.replacesCape(equipped(5650)), "Only a supported selected cloak replaces the profile cape");
        rigidAdapter();
        indexedAdapter(resources);
        particleAdapters(catalog);
        cleanupFailures();
        geometry.releasePreview("removed"); // Cleanup with no allocated target is safe and touches no GL.
        geometry.close();
        System.out.println("NativeCosmeticGeometryCheck: " + assertions + " assertions passed; no game or GL startup");
    }

    private static JsonObject payload(int id) {
        var result = new JsonObject(); result.addProperty("type", "COSMETIC"); result.addProperty("cosmeticId", id); return result;
    }
    private static com.google.gson.JsonArray equipped(int id) {
        var item = new JsonObject(); item.addProperty("id", id); var result = new com.google.gson.JsonArray(); result.add(item); return result;
    }
    private static void rigidAdapter() {
        for (float[] pose : new float[][]{{0, 0, 0, 0, 0, 0, 1, 1, 1}, {3, -2, 7, .3f, -.7f, 1.2f, 2, 3, .5f},
                {-8, 4, 2, -.4f, 1.5f, -.2f, 1, 1, 1}, {3, -2, 7, .3f, -.7f, 1.2f, -2, 3, .5f}}) {
            var nativePart = new ModelPart(java.util.List.of(), java.util.Map.of());
            nativePart.setPivot(pose[0], pose[1], pose[2]); nativePart.setAngles(pose[3], pose[4], pose[5]);
            nativePart.xScale = pose[6]; nativePart.yScale = pose[7]; nativePart.zScale = pose[8];
            var nativeMatrix = new MatrixStack(); nativePart.rotate(nativeMatrix);
            var adapted = new MatrixStack();
            NativeRigidMesh.transform(RigidCloak.copiedPose(new RigidTransform.ModelPartPose(pose[0], pose[1], pose[2],
                    pose[3], pose[4], pose[5], pose[6], pose[7], pose[8])), adapted);
            check(nativeMatrix.peek().getPositionMatrix().equals(adapted.peek().getPositionMatrix(), 1e-6f), "Rigid operation order matches real ModelPart position transform");
            check(nativeMatrix.peek().getNormalMatrix().equals(adapted.peek().getNormalMatrix(), 1e-6f), "Rigid operation order matches real ModelPart normal transform");
        }
        var positions = new java.util.ArrayList<org.joml.Vector3f>();
        var normals = new java.util.ArrayList<org.joml.Vector3f>();
        var uvs = new java.util.ArrayList<org.joml.Vector2f>();
        VertexConsumer consumer = (VertexConsumer) java.lang.reflect.Proxy.newProxyInstance(VertexConsumer.class.getClassLoader(), new Class<?>[]{VertexConsumer.class}, (proxy, method, args) -> {
            if (method.isDefault()) return java.lang.reflect.InvocationHandler.invokeDefault(proxy, method, args);
            switch (method.getName()) {
                case "vertex" -> positions.add(new org.joml.Vector3f((float) args[0], (float) args[1], (float) args[2]));
                case "normal" -> normals.add(new org.joml.Vector3f((float) args[0], (float) args[1], (float) args[2]));
                case "texture" -> uvs.add(new org.joml.Vector2f((float) args[0], (float) args[1]));
            }
            return proxy;
        });
        var mesh = RigidCloak.mesh(RigidCloak.Layout.COMPACT_22_17);
        var matrices = new MatrixStack(); matrices.translate(1, 2, 3); matrices.scale(2, 3, 4);
        check(NativeRigidMesh.emit(mesh, matrices, consumer, 0) == 24 && positions.size() == 24, "Native rigid cloak emits the six original quads");
        check(positions.stream().mapToDouble(v -> v.x).min().orElseThrow() == .375
                && positions.stream().mapToDouble(v -> v.x).max().orElseThrow() == 1.625
                && positions.stream().mapToDouble(v -> v.y).min().orElseThrow() == 2
                && positions.stream().mapToDouble(v -> v.y).max().orElseThrow() == 5
                && positions.stream().mapToDouble(v -> v.z).min().orElseThrow() == 2.75
                && positions.stream().mapToDouble(v -> v.z).max().orElseThrow() == 3, "Native adapter divides rigid pixel coordinates by 16 exactly once before the caller transform");
        int index = 0;
        for (var quad : mesh.quads()) for (var vertex : quad.vertices())
            check(uvs.get(index++).equals(new org.joml.Vector2f(vertex.u(), vertex.v())), "Native adapter retains cropped-frame UVs");
        for (long time : new long[]{0, 500, 1000, 1999}) {
            int count = 0;
            for (var part : RigidWings.parts(time, RigidWings.WORN_SCALE)) {
                matrices = new MatrixStack(); NativeRigidMesh.transform(part.transform(), matrices);
                count += NativeRigidMesh.emit(part.mesh(), matrices, consumer, 0);
            }
            check(count == 192, "Native wing adapter emits both root/tip meshes and original zero-area faces");
        }
        for (var normal : normals) check(Float.isFinite(normal.x) && Float.isFinite(normal.y) && Float.isFinite(normal.z)
                && Math.abs(normal.length() - 1) < 1e-5f, "Native rigid normal remains finite and normalized");
    }
    private static void check(boolean condition, String message) { assertions++; if (!condition) throw new AssertionError(message); }

    private static void indexedAdapter(CosmeticResources resources) throws Exception {
        var selected = resources.resolve(461);
        var definition = resources.indexedDefinition(selected);
        check(definition.name().equals("bandanna") && selected.indexedMesh().endsWith("redbandanna/redbandanna.obj"),
                "Sparse definition lookup retains the catalog's aliased mesh");
        var bounds = resources.indexedBounds(selected.indexedMesh());
        check(bounds.minX() == (double) (float) bounds.minX() && bounds.maxY() == (double) (float) bounds.maxY(),
                "Original OBJ bounds retain float storage before double fitting");
        var metadata = new JsonObject(); metadata.addProperty("hatHeightOffset", 2);
        var settings = CosmeticRenderSettings.fromMetadata(metadata);
        var card = new NativeIndexedCosmeticPose.Facts(false, false, false, null, null, null, null, null, null);
        var cardPlan = NativeIndexedCosmeticPose.plan(definition, bounds, "bandanna", metadata, settings, card);
        var matrix = new MatrixStack(); NativeIndexedCosmeticPose.apply(cardPlan, null, matrix);
        check(cardPlan.attachment() == dev.renderhud.cosmetics.indexed.IndexedPose.Attachment.NONE
                        && matrix.peek().getPositionMatrix().equals(new org.joml.Matrix4f().rotateY((float) Math.PI).scale(-1, -1, 1), 1e-6f),
                "Sparse card applies only its source rotation and basis flip, with no primary HAT quarter turn or height");

        var facts = new NativeIndexedCosmeticPose.Facts(true, false, true, false, false, false, false, true, null);
        var plan = NativeIndexedCosmeticPose.plan(definition, bounds, "bandanna", metadata, settings, facts);
        var part = new ModelPart(java.util.List.of(), java.util.Map.of());
        part.setPivot(3, -2, 7); part.setAngles(.3f, -.7f, 1.2f); part.xScale = 2; part.yScale = 3; part.zScale = .5f;
        var posed = new MatrixStack(); part.rotate(posed);
        var expected = new org.joml.Matrix4f(posed.peek().getPositionMatrix()).translate(0, -.2f, 0)
                .translate(0, .04f, 0).scale(1.1f).scale(-1, -1, 1);
        matrix = new MatrixStack(); matrix.translate(5, 6, 7);
        var outer = new org.joml.Matrix4f(matrix.peek().getPositionMatrix());
        NativeIndexedCosmeticPose.apply(plan, part, matrix);
        check(matrix.peek().getPositionMatrix().equals(outer.mul(expected), 1e-6f),
                "Modern sparse player applies actual native part once, negative height, skin fit and basis in source order");
        check(matrix.peek().getNormalMatrix().equals(new org.joml.Matrix3f(expected).invert().transpose(), 1e-6f),
                "Indexed normal matrix includes nonuniform native scaling and source basis");
        var positions = new java.util.ArrayList<org.joml.Vector3f>();
        VertexConsumer consumer = (VertexConsumer) java.lang.reflect.Proxy.newProxyInstance(VertexConsumer.class.getClassLoader(), new Class<?>[]{VertexConsumer.class}, (proxy, method, args) -> {
            if (method.isDefault()) return java.lang.reflect.InvocationHandler.invokeDefault(proxy, method, args);
            if (method.getName().equals("vertex")) positions.add(new org.joml.Vector3f((float) args[0], (float) args[1], (float) args[2]));
            return proxy;
        });
        var mesh = resources.indexed(selected.indexedMesh());
        NativeObjMesh.emit(mesh, matrix, consumer, NativeCosmeticMesh.Uv.FULL, 0);
        var point = mesh.polygons().getFirst().vertices().getFirst().position();
        check(positions.getFirst().equals(matrix.peek().getPositionMatrix().transformPosition(
                        new org.joml.Vector3f((float) point.x(), (float) point.y(), (float) point.z())), 1e-6f),
                "Native OBJ emission keeps original model units with no division by 16");
        for (var missing : java.util.List.of(
                new NativeIndexedCosmeticPose.Facts(true, false, false, null, null, false, false, false, null),
                new NativeIndexedCosmeticPose.Facts(true, false, false, false, false, null, false, false, null),
                new NativeIndexedCosmeticPose.Facts(true, false, false, false, false, false, false, null, null))) {
            boolean explicit = false;
            try { NativeIndexedCosmeticPose.plan(definition, bounds, "bandanna", metadata, settings, missing); }
            catch (UnsupportedOperationException error) { explicit = error.getMessage().startsWith("Indexed SUPPLEMENTAL_SPARSE requires native "); }
            check(explicit, "Missing indexed armor/skin/bridge inputs remain explicit instead of defaulting");
        }

        var leaf = resources.resolve(5543);
        var program = GeckoStateMachine.decodeProgram(leaf.definition().toString());
        var queue = program.queues().values().stream().filter(clips -> clips.size() == 2).findFirst().orElseThrow();
        check(queue.getFirst().name().equals("afk_start") && queue.getLast().name().equals("afk")
                        && Boolean.TRUE.equals(queue.getLast().loopOverride()), "Actual Autumn Leaf retains its original two-clip queue");
        var queries = MolangExpression.Queries.preview(true, false);
        boolean externalWrite = false;
        try {
            new GeckoAnimationRuntime(resources.gecko(program.machine().modelResource(queries)),
                    resources.animations(program.machine().animationResource()), program);
        } catch (IllegalArgumentException boundary) {
            externalWrite = boundary.getMessage().startsWith("Assignment to external Molang input")
                    && boundary.getMessage().contains("c.toggle1");
        }
        check(externalWrite, "Autumn Leaf queue adoption preserves its separate external context-write boundary");
    }

    private static void cleanupFailures() {
        var calls = new java.util.ArrayList<Integer>();
        var first = new IllegalStateException("first"); var second = new AssertionError("second");
        try {
            CosmeticCleanup.run(() -> { calls.add(1); throw first; }, () -> calls.add(2),
                    () -> { calls.add(3); throw second; }, () -> calls.add(4));
            throw new AssertionError("Cleanup must retain the original failure");
        } catch (IllegalStateException actual) {
            check(actual == first, "Native/browser cleanup retains first failure identity");
            check(java.util.Arrays.equals(actual.getSuppressed(), new Throwable[]{second}), "Later cleanup failures remain suppressed causes");
        }
        check(calls.equals(java.util.List.of(1, 2, 3, 4)), "Sink failure cannot prevent later independent resources being released");
        var repeated = new AssertionError("repeated");
        try { CosmeticCleanup.run(() -> { throw repeated; }, () -> { throw repeated; }); }
        catch (AssertionError actual) { check(actual == repeated && actual.getSuppressed().length == 0, "Cleanup handles a shared failure without self-suppression"); }
        CosmeticCleanup.run();
    }

    private static void particleAdapters(CosmeticCatalog catalog) throws Exception {
        var resources = new CosmeticParticleResources(catalog);
        for (int id : new int[]{9433, 7249, 5650, 5596, 5594})
            check(resources.resolve(id) == null, "Requested mesh cosmetic has no declared morph attachment " + id);
        int count = 0;
        for (int id : new int[]{2518, 2658, 5856, 5857, 5995, 9870, 9986, 9990, 9992, 9993}) {
            var attachment = resources.resolve(id);
            check(attachment != null && attachment.cycleTicks() == 60, "Actual cosmetic morph declares its 60 tick cycle " + id);
            check(resources.resolve(id) == attachment, "Declared attachments are retained without constructing emitter state");
            for (var effect : attachment.effects()) {
                count++;
                check(effect.resource().equals("lunar:particles/schemes/" + attachment.morph() + ".particle.json"), "Exact morph NBT selects its original scheme");
                check(effect.scheme().texture(true).contains(":"), "Original scheme resolves a declared texture");
                check(effect.bone().equals("body") && effect.active((int) effect.start())
                        && !effect.active((int) (effect.start() + effect.length())), "Morph interval includes start and excludes end");
            }
        }
        check(count == 49, "Ten declared cosmetics resolve exactly 49 source attachments");
        var jetpack = resources.resolve(2518).effects().getFirst();
        check(!jetpack.active(0) && jetpack.active(1) && jetpack.active(59) && !jetpack.active(60), "Jetpack preserves its delayed 1..59 activation interval");
        var body = new ModelPart(java.util.List.of(), java.util.Map.of());
        var attachmentMatrix = CosmeticParticleResources.bodyTransform(jetpack, body, new org.joml.Matrix4f());
        var center = attachmentMatrix.transformPosition(new org.joml.Vector3f());
        check(Math.abs(center.x + .175f) < 1e-6f && Math.abs(center.y - .825f) < 1e-6f
                && Math.abs(center.z - .25f) < 1e-6f, "Native BODY offset and axis reversal precede declared translation");
        body.setPivot(3, -2, 7); body.setAngles(.3f, -.7f, 1.2f);
        var root = new org.joml.Matrix4f().translate(2, 3, 4).rotateY(.8f);
        var posed = CosmeticParticleResources.bodyTransform(jetpack, body, root);
        var expected = new MatrixStack(); expected.peek().getPositionMatrix().set(root); body.rotate(expected);
        expected.translate(0, .375f, 0); expected.scale(-1, -1, 1); expected.translate(.175f, -.45f, .25f);
        expected.multiply(net.minecraft.util.math.RotationAxis.POSITIVE_X.rotation((float) Math.toRadians(180)));
        check(expected.peek().getPositionMatrix().equals(posed, 1e-6f), "Morph transform preserves the supplied native root and posed body exactly once");

        var camera = new dev.renderhud.cosmetics.particle.ParticleMath.Vec3(100_000_000, 20, -30);
        var centerPosition = new dev.renderhud.cosmetics.particle.ParticleMath.Vec3(100_000_001, 22, -27);
        var vertices = java.util.List.of(
                new dev.renderhud.cosmetics.particle.ParticleRuntime.Vertex(new dev.renderhud.cosmetics.particle.ParticleMath.Vec3(1, 0, 0), .1f, .2f),
                new dev.renderhud.cosmetics.particle.ParticleRuntime.Vertex(new dev.renderhud.cosmetics.particle.ParticleMath.Vec3(-1, 0, 0), .9f, .2f),
                new dev.renderhud.cosmetics.particle.ParticleRuntime.Vertex(new dev.renderhud.cosmetics.particle.ParticleMath.Vec3(-1, 1, 0), .9f, .8f),
                new dev.renderhud.cosmetics.particle.ParticleRuntime.Vertex(new dev.renderhud.cosmetics.particle.ParticleMath.Vec3(1, 1, 0), .1f, .8f));
        var color = new dev.renderhud.cosmetics.particle.ParticleRuntime.Color(.25f, .5f, .75f, 1);
        var quad = new dev.renderhud.cosmetics.particle.ParticleRuntime.Quad(7, centerPosition, true, false,
                90, Float.NaN, 0, 2, vertices, color, 0x00a000b0);
        var billboard = NativeParticleMesh.billboard(quad, camera);
        var first = billboard.transformPosition(new org.joml.Vector3f(1, 0, 0));
        check(Math.abs(first.x - 1) < 1e-6f && first.y == 2 && Math.abs(first.z - 1) < 1e-6f,
                "Billboard subtracts camera before float conversion, skips disabled X rotation and scales only corners");
        var positions = new java.util.ArrayList<org.joml.Vector3f>();
        var uvs = new java.util.ArrayList<org.joml.Vector2f>();
        var lights = new java.util.ArrayList<Integer>();
        VertexConsumer consumer = (VertexConsumer) java.lang.reflect.Proxy.newProxyInstance(VertexConsumer.class.getClassLoader(), new Class<?>[]{VertexConsumer.class}, (proxy, method, args) -> {
            if (method.isDefault()) return java.lang.reflect.InvocationHandler.invokeDefault(proxy, method, args);
            switch (method.getName()) {
                case "vertex" -> positions.add(new org.joml.Vector3f((float) args[0], (float) args[1], (float) args[2]));
                case "texture" -> uvs.add(new org.joml.Vector2f((float) args[0], (float) args[1]));
                case "light" -> lights.add((int) args[0] | ((int) args[1] << 16));
            }
            return proxy;
        });
        var view = new org.joml.Matrix4f().translate(7, 8, 9);
        for (var material : dev.renderhud.cosmetics.particle.ParticleScheme.Material.values()) {
            positions.clear(); uvs.clear(); lights.clear();
            var frame = new dev.renderhud.cosmetics.particle.ParticleRuntime.Frame("lunar:particles/textures/heart.webp", material, java.util.List.of(quad));
            check(NativeParticleMesh.emit(frame, camera, view, (texture, selectedMaterial) -> {
                check(texture.equals(frame.texture()) && selectedMaterial == material, "Billboard forwards exact source texture and material"); return consumer;
            }) == 4, "Particle adapter retains the source quad winding and vertex count");
            check(positions.getFirst().equals(new org.joml.Vector3f(8, 10, 10), 1e-6f), "Camera view is applied once after billboard assembly");
            for (int i = 0; i < vertices.size(); i++) {
                check(uvs.get(i).equals(new org.joml.Vector2f(vertices.get(i).u(), vertices.get(i).v())), "Particle UVs preserve source order and normalization");
                check(lights.get(i) == quad.packedLight(), "Particle native packed light passes through unchanged");
            }
        }
        resources.clear();
    }
}
