package dev.renderhud.cosmetics.render;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.renderhud.cosmetics.catalog.CosmeticCatalog;
import dev.renderhud.cosmetics.cloth.ClothCloakMesh;
import dev.renderhud.cosmetics.cloth.ClothCloakSimulation;
import dev.renderhud.cosmetics.cloth.CosmeticRenderPolicy;
import dev.renderhud.cosmetics.cloth.CosmeticRenderSettings;
import dev.renderhud.cosmetics.elytra.CloakElytraPolicy;
import dev.renderhud.cosmetics.model.CosmeticModel;
import dev.renderhud.cosmetics.model.GeckoAnimationRuntime;
import dev.renderhud.cosmetics.model.GeckoStateMachine;
import dev.renderhud.cosmetics.model.ModelTransform;
import dev.renderhud.cosmetics.rigid.RigidCloak;
import dev.renderhud.cosmetics.rigid.RigidWings;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.entity.equipment.EquipmentModel;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.Identifier;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

/** Real selected-asset renderer. Construction performs no texture upload or framebuffer allocation. */
public final class NativeCosmeticGeometry implements CosmeticRenderRuntime.Geometry {
    private record Key(String owner, int cosmetic, String model) {}
    static final class Playback {
        final GeckoAnimationRuntime runtime;
        double tick = Double.NaN, origin;
        long sampled = System.nanoTime();
        Playback(GeckoAnimationRuntime runtime) { this.runtime = runtime; }
        GeckoAnimationRuntime.Frame advance(double next, dev.renderhud.cosmetics.model.MolangExpression.Queries queries) {
            long now = System.nanoTime();
            if (Double.isNaN(tick)) origin = next;
            else if (next < tick) { runtime.reset(); origin = next; sampled = now; }
            // Original partial_ticks is seconds since the preceding animation evaluation.
            double deltaSeconds = (now - sampled) / 1_000_000_000.0;
            if (next != tick) sampled = now;
            tick = next;
            return runtime.advance(next - origin, name -> name.equals("query.partial_ticks") ? deltaSeconds : queries.get(name));
        }
    }
    private record Prepared(CosmeticModel model, GeckoAnimationRuntime.Frame frame) {}
    private final CosmeticResources resources;
    private final CosmeticCatalog catalog;
    private final NativeCosmeticTextures textures;
    private final NativeCloakElytraTextures elytraTextures;
    private final CosmeticParticleResources particleResources;
    private JsonObject shaderCloaks;
    private final Map<Integer, GeckoStateMachine.Program> programs = bounded(128);
    private final Map<Key, Playback> playbacks = bounded(512);
    private final Map<Key, ClothCloakSimulation> cloth = bounded(256);
    private final Map<Integer, String> boundaries = bounded(128);
    private CosmeticRenderPolicy.GlobalSettings global = CosmeticRenderPolicy.GlobalSettings.DEFAULT;
    private boolean renderParticles = true;
    private String visibility = "EVERYONE";
    private long lastPrune;

    public NativeCosmeticGeometry(CosmeticCatalog catalog) {
        this.catalog = java.util.Objects.requireNonNull(catalog);
        resources = new CosmeticResources(catalog); textures = new NativeCosmeticTextures(catalog);
        elytraTextures = new NativeCloakElytraTextures(catalog);
        particleResources = new CosmeticParticleResources(catalog);
        boundary(-1, "Separate cosmetic morph-particle emitter is unavailable; renderCosmeticParticles does not gate Gecko meshes");
    }
    /** Apply the host's actual global settings; defaults match the recovered client. */
    @Override public void globalSettings(CosmeticRenderPolicy.GlobalSettings settings) { global = java.util.Objects.requireNonNull(settings); }
    @Override public void settings(CosmeticRenderPolicy.GlobalSettings settings, boolean particles, String mode) {
        globalSettings(settings); renderParticles = particles; visibility = java.util.Objects.requireNonNull(mode);
    }
    /** Original switch gates the separate morph emitter, not Gecko meshes named 'Particles'. */
    public boolean particlesEnabled() { return renderParticles; }
    public String visibility() { return visibility; }
    @Override public Map<Integer, String> supportBoundaries() { return Map.copyOf(boundaries); }

    @Override public boolean replacesCape(JsonArray cosmetics) {
        for (JsonElement reference : cosmetics) if (reference.isJsonObject()) {
            int id = id(reference.getAsJsonObject(), "id");
            var entry = catalog.entry(id).orElse(null);
            if (entry == null || !entry.category().equals("cloak")) continue;
            var payload = new JsonObject(); payload.addProperty("cosmeticId", id);
            return available(payload);
        }
        return false;
    }

    @Override public Identifier elytraTexture(JsonArray cosmetics, PlayerEntityRenderState state, Identifier incoming) {
        if (!global.showCloakOnElytra()) return incoming;
        for (JsonElement reference : cosmetics) {
            if (!reference.isJsonObject()) continue;
            int id = id(reference.getAsJsonObject(), "id");
            var entry = catalog.entry(id).orElse(null);
            if (entry == null || !entry.category().equals("cloak")) continue;
            try {
                var inputs = new CloakElytraPolicy.Inputs(global.showCloakOnElytra(), true, true,
                        !state.invisible && !state.spectator && !state.invisibleToPlayer,
                        catalog.asset(entry.resource()) != null, shaderCloak(entry.resource()));
                if (CloakElytraPolicy.eligibility(inputs) != CloakElytraPolicy.Eligibility.ELIGIBLE) return incoming;
                var texture = elytraTextures.resolve(resources.resolve(id), textures);
                textures.prune();
                return texture == null ? incoming : texture.id();
            } catch (IOException | IllegalArgumentException | UnsupportedOperationException failure) { boundary(id, failure.getMessage()); }
            return incoming; // Original factory selects the first exact CLOAK category, slot zero.
        }
        return incoming;
    }

    private boolean shaderCloak(String resource) throws IOException {
        if (shaderCloaks == null) shaderCloaks = com.google.gson.JsonParser.parseString(new String(
                catalog.readAsset("lunar:cosmetics/indexes/shader_textures.json"), java.nio.charset.StandardCharsets.UTF_8)).getAsJsonObject();
        return shaderCloaks.has(resource.substring(resource.indexOf(':') + 1));
    }

    @Override public boolean available(JsonObject payload) {
        if (text(payload, "type", "").equals("PLAYER")) return true;
        try {
            var selected = resources.resolve(id(payload, "cosmeticId"));
            particleBoundary(selected.entry().id());
            if (selected.format() == CosmeticResources.Format.GECKO) {
                var machine = machine(selected);
                for (var choice : machine.models()) resources.gecko(choice.resource());
                resources.animations(machine.animationResource());
                resources.textureFrames(selected.texture()); return true;
            }
            if (selected.format() == CosmeticResources.Format.CLOAK) {
                if (shaderCloak(selected.texture())) { boundary(selected.entry().id(), "Original shader cloak program is not implemented by native geometry"); return false; }
                var frames = resources.textureFrames(selected.texture());
                RigidCloak.layoutForFrame(frames.width(), frames.height()); return true;
            }
            if (selected.format() == CosmeticResources.Format.WINGS) { resources.textureFrames(selected.texture()); return true; }
            if (selected.format() == CosmeticResources.Format.INDEXED) {
                resources.indexedDefinition(selected); resources.indexedBounds(selected.indexedMesh());
                resources.indexed(selected.indexedMesh()); resources.textureFrames(selected.texture());
                boundary(selected.entry().id(), NativeIndexedCosmeticPose.EVIDENCE); return true;
            }
        } catch (IOException | IllegalArgumentException | UnsupportedOperationException error) {
            boundary(id(payload, "cosmeticId"), error.getMessage());
        }
        return false;
    }

    @Override public void wear(JsonArray cosmetics, PlayerEntityModel player, PlayerEntityRenderState state,
                               MatrixStack matrices, VertexConsumerProvider buffers, int light) {
        var context = new NativeCosmeticContext(false, false, player, state);
        String owner = "worn:" + (context.entity == null ? state.id : context.entity.getUuidAsString());
        drawAll(cosmetics, owner, context, matrices, buffers, light);
    }

    @Override public boolean preview(JsonObject payload, PlayerEntityModel player, PlayerEntityRenderState state,
                                     MatrixStack matrices, VertexConsumerProvider buffers, int light) {
        String owner = "preview:" + text(payload, "id", "");
        var context = new NativeCosmeticContext(true, player != null, player, state);
        if (player != null) {
            drawAll(payload.has("cosmetics") && payload.get("cosmetics").isJsonArray()
                    ? payload.getAsJsonArray("cosmetics") : new JsonArray(), owner, context, matrices, buffers, light);
            return true;
        }
        int selectedId = id(payload, "cosmeticId");
        retainOwnerSelection(owner, java.util.Set.of(selectedId));
        return draw(selectedId, metadata(payload), owner, context, matrices, buffers, light);
    }

    @Override public void cardCamera(JsonObject payload, PlayerEntityRenderState state,
                                     MatrixStack matrices, CosmeticPreviewCamera.View view) {
        try {
            var selected = resources.resolve(id(payload, "cosmeticId"));
            switch (selected.format()) {
                case GECKO -> {
                    var prepared = prepare(selected, metadata(payload), "preview:" + text(payload, "id", ""),
                            new NativeCosmeticContext(true, false, null, state));
                    double[] bounds = bounds(prepared);
                    CosmeticPreviewCamera.gecko(matrices, view, bounds[0], bounds[1], bounds[2], bounds[3], bounds[4], bounds[5],
                            selected.entry().category().equals("shield"));
                }
                case CLOAK -> CosmeticPreviewCamera.cloak(matrices, view);
                case WINGS -> CosmeticPreviewCamera.wings(matrices, view);
                case INDEXED -> CosmeticPreviewCamera.indexed(matrices, view);
            }
        } catch (IOException | IllegalArgumentException | UnsupportedOperationException error) {
            boundary(id(payload, "cosmeticId"), error.getMessage());
        }
    }

    private void drawAll(JsonArray cosmetics, String owner, NativeCosmeticContext context,
                         MatrixStack matrices, VertexConsumerProvider buffers, int light) {
        var activeIds = new java.util.HashSet<Integer>();
        for (JsonElement reference : cosmetics) if (reference.isJsonObject()) activeIds.add(id(reference.getAsJsonObject(), "id"));
        retainOwnerSelection(owner, activeIds);
        for (JsonElement reference : cosmetics) if (reference.isJsonObject()) {
            var item = reference.getAsJsonObject(); draw(id(item, "id"), metadata(item), owner, context, matrices, buffers, light);
        }
    }

    private void retainOwnerSelection(String owner, java.util.Set<Integer> activeIds) {
        playbacks.keySet().removeIf(key -> key.owner().equals(owner) && !activeIds.contains(key.cosmetic()));
        cloth.keySet().removeIf(key -> key.owner().equals(owner) && !activeIds.contains(key.cosmetic()));
    }

    private boolean draw(int id, JsonObject metadata, String owner, NativeCosmeticContext context,
                         MatrixStack matrices, VertexConsumerProvider buffers, int light) {
        matrices.push();
        try {
            var selected = resources.resolve(id);
            particleBoundary(id);
            var settings = CosmeticRenderSettings.fromMetadata(metadata);
            if (selected.format() == CosmeticResources.Format.GECKO) {
                var prepared = prepare(selected, metadata, owner, context);
                var machine = machine(selected);
                if (context.player != null) NativePlayerCosmeticPose.attach(matrices, context.player, machine.attachedBone());
                transforms(selected.definition(), settings, context, matrices);
                if (context.player != null && settings.flipShoulder() && text(selected.definition(), "type", "").equals("pet"))
                    matrices.scale(-1, 1, 1);
                var texture = textures.resolve(selected.texture(), context.state.age, machine.animatedTexture());
                return NativeCosmeticMesh.draw(prepared.model(), matrices, buffers, texture.id(), light, bone -> {
                    var armor = context.player == null || !machine.attachedBone().equals("NONE")
                            ? null : NativePlayerCosmeticPose.armor(bone, context.player);
                    return armor != null ? armor : new NativeCosmeticMesh.Pose(prepared.frame().transform(bone),
                            prepared.frame().normalTransform(bone), false);
                }) > 0;
            }
            if (selected.format() == CosmeticResources.Format.CLOAK) {
                if (shaderCloak(selected.texture())) { boundary(id, "Original shader cloak program is not implemented by native geometry"); return false; }
                boolean elytra = context.chestLayer(EquipmentModel.LayerType.WINGS);
                if (!CosmeticRenderPolicy.usesCloth(settings, global)) {
                    if (context.state.invisible || context.state.spectator || context.state.invisibleToPlayer || elytra) return false;
                    var texture = textures.resolve(selected.texture(), context.state.age, selected.entry().animated());
                    if (context.player != null) {
                        NativeRigidMesh.transform(RigidCloak.equipmentOffset(context.chestLayer(EquipmentModel.LayerType.HUMANOID)), matrices);
                        context.player.body.rotate(matrices);
                        NativeRigidMesh.transform(RigidCloak.modernAttachment(new RigidCloak.Motion(
                                context.state.field_53536, context.state.field_53537, context.state.field_53538)), matrices);
                    }
                    return NativeRigidMesh.draw(RigidCloak.mesh(RigidCloak.layoutForFrame(texture.width(), texture.height())),
                            matrices, buffers, texture.id(), light) > 0;
                }
                if (!CosmeticRenderPolicy.clothVisible(settings, global, new CosmeticRenderPolicy.CloakState(
                        context.state.invisible, context.state.spectator, context.state.invisibleToPlayer, elytra, true))) {
                    return false;
                }
                long now = System.nanoTime() / 1_000_000;
                var solver = cloth.computeIfAbsent(new Key(owner, id, "cloth"), ignored -> new ClothCloakSimulation(now));
                solver.setMotion(now, context.motion()); solver.update(now);
                var texture = textures.resolve(selected.texture(), context.state.age, selected.entry().animated());
                if (context.player != null) {
                    // Modern native biped coordinates already have downward Y; no legacy axis reversal is needed.
                    matrices.translate(0, -.03, 0);
                    if (NativeCosmeticContext.present(context.state.equippedChestStack)) matrices.translate(0, 0, .08);
                }
                matrices.translate(.08, .635, .14);
                matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(2.76f));
                if (context.state.isInSneakingPose) {
                    matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(30)); matrices.translate(0, .19, .21);
                }
                matrices.scale(1.5f, 1.5f, 1.5f);
                var layout = (long) texture.width() * 17 == (long) texture.height() * 22
                        ? ClothCloakMesh.Layout.COMPACT_22_17 : ClothCloakMesh.Layout.VANILLA_64_32;
                return NativeClothMesh.draw(solver.snapshot(), layout, matrices, buffers, texture.id(), light) > 0;
            }
            if (selected.format() == CosmeticResources.Format.WINGS) {
                if (context.state.invisible) return false;
                var texture = textures.resolve(selected.texture(), context.state.age, selected.entry().animated());
                NativeRigidMesh.transform(RigidWings.attachment(false, context.player != null && context.state.isInSneakingPose), matrices);
                int vertices = 0;
                for (var part : RigidWings.parts(System.currentTimeMillis(), RigidWings.WORN_SCALE)) {
                    matrices.push();
                    try { NativeRigidMesh.transform(part.transform(), matrices); vertices += NativeRigidMesh.draw(part.mesh(), matrices, buffers, texture.id(), light); }
                    finally { matrices.pop(); }
                }
                return vertices > 0;
            }
            if (selected.format() == CosmeticResources.Format.INDEXED) {
                boundary(id, NativeIndexedCosmeticPose.EVIDENCE);
                var definition = resources.indexedDefinition(selected);
                var plan = NativeIndexedCosmeticPose.plan(definition, resources.indexedBounds(selected.indexedMesh()),
                        selected.entry().category(), metadata, settings, NativeIndexedCosmeticPose.facts(definition, context));
                if (!plan.eligible()) return false;
                var part = plan.attachment() == dev.renderhud.cosmetics.indexed.IndexedPose.Attachment.NATIVE_PART
                        ? NativePlayerCosmeticPose.part(context.player, plan.bodyPart().name()) : null;
                NativeIndexedCosmeticPose.apply(plan, part, matrices);
                var texture = textures.resolve(selected.texture(), context.state.age, selected.entry().animated());
                return NativeObjMesh.draw(resources.indexed(selected.indexedMesh()), matrices, buffers, texture.id(), NativeCosmeticMesh.Uv.FULL, light) > 0;
            }
        } catch (IOException | IllegalArgumentException | UnsupportedOperationException error) { boundary(id, error.getMessage()); }
        finally {
            matrices.pop();
            long now = System.nanoTime();
            if (now - lastPrune > 1_000_000_000L) { textures.prune(); lastPrune = now; }
        }
        return false;
    }

    private GeckoStateMachine machine(CosmeticResources.Resolved selected) {
        return program(selected).machine();
    }
    private GeckoStateMachine.Program program(CosmeticResources.Resolved selected) {
        return programs.computeIfAbsent(selected.entry().id(), ignored -> GeckoStateMachine.decodeProgram(selected.definition().toString()));
    }
    private void particleBoundary(int id) {
        try {
            var attachment = particleResources.resolve(id);
            if (attachment != null) boundary(id, "Declared morph " + attachment.morph() + " (" + attachment.effects().size()
                    + " emitters, " + attachment.cycleTicks() + " tick cycle) requires native first-attachment relocation and phase scheduling; mesh rendering remains independent");
        } catch (IOException | IllegalArgumentException | UnsupportedOperationException failure) {
            boundary(id, "Cosmetic morph declaration: " + failure.getMessage());
        }
    }
    private Prepared prepare(CosmeticResources.Resolved selected, JsonObject metadata, String owner,
                             NativeCosmeticContext context) throws IOException {
        var program = program(selected); var machine = program.machine();
        var queries = context.queries(metadata); String resource = machine.modelResource(queries);
        var model = resources.gecko(resource); var key = new Key(owner, selected.entry().id(), resource);
        var playback = playbacks.get(key);
        if (playback == null) {
            playback = new Playback(new GeckoAnimationRuntime(model, resources.animations(machine.animationResource()), program));
            playbacks.put(key, playback);
        }
        var frame = playback.advance(Math.max(0, context.state.age), queries);
        if (!frame.ignoredAnimationBones().isEmpty()) boundary(selected.entry().id(),
                "Animation channels absent from original GEO were skipped: " + frame.ignoredAnimationBones());
        for (String message : frame.boundaries()) boundary(selected.entry().id(), message);
        return new Prepared(model, frame);
    }
    private static double[] bounds(Prepared prepared) {
        double[] result = {Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY, Double.POSITIVE_INFINITY,
                Double.NEGATIVE_INFINITY, Double.NEGATIVE_INFINITY, Double.NEGATIVE_INFINITY};
        for (var bone : prepared.model().roots()) bounds(bone, ModelTransform.identity(), prepared.frame(), result);
        if (!Double.isFinite(result[0])) throw new IllegalArgumentException("Original model has no renderable bounds");
        return result;
    }
    private static void bounds(CosmeticModel.Bone bone, ModelTransform parent, GeckoAnimationRuntime.Frame frame, double[] result) {
        var pose = parent.multiply(frame.transform(bone));
        if (!bone.declaredNeverRender()) for (var cube : bone.cubes()) {
            var transform = pose.multiply(ModelTransform.cube(cube));
            for (var face : cube.quads()) for (var vertex : face.vertices()) {
                var p = transform.position(vertex.position()); double[] axes = {p.x(), p.y(), p.z()};
                for (int i = 0; i < 3; i++) { result[i] = Math.min(result[i], axes[i]); result[i + 3] = Math.max(result[i + 3], axes[i]); }
            }
        }
        for (var child : bone.children()) bounds(child, pose, frame, result);
    }
    private static void transforms(JsonObject definition, CosmeticRenderSettings settings, NativeCosmeticContext context, MatrixStack matrices) {
        NativeCosmeticTransforms.apply(definition, settings, context, matrices);
    }
    private void boundary(int id, String message) {
        String value = message == null ? "Unsupported original resource" : message;
        String prior = boundaries.get(id);
        if (prior == null) boundaries.put(id, value);
        else if (!prior.contains(value) && prior.length() + value.length() < 8192) boundaries.put(id, prior + "; " + value);
    }
    private static int id(JsonObject object, String field) {
        try { return object.has(field) ? object.get(field).getAsInt() : -1; } catch (RuntimeException invalid) { return -1; }
    }
    private static String text(JsonObject object, String field, String fallback) {
        return object.has(field) && object.get(field).isJsonPrimitive() ? object.get(field).getAsString() : fallback;
    }
    private static JsonObject metadata(JsonObject object) {
        return object.has("metadata") && object.get("metadata").isJsonObject() ? object.getAsJsonObject("metadata") : new JsonObject();
    }
    @Override public void releasePreview(String id) {
        String owner = "preview:" + id; playbacks.keySet().removeIf(key -> key.owner().equals(owner));
        cloth.keySet().removeIf(key -> key.owner().equals(owner));
    }
    @Override public void close() {
        CosmeticCleanup.run(elytraTextures::close, textures::close, () -> {
            resources.clear(); particleResources.clear(); programs.clear(); playbacks.clear(); cloth.clear(); boundaries.clear(); shaderCloaks = null;
        });
    }
    private static <K, V> Map<K, V> bounded(int limit) {
        return new LinkedHashMap<>(16, .75f, true) {
            @Override protected boolean removeEldestEntry(Map.Entry<K, V> eldest) { return size() > limit; }
        };
    }
}
