package dev.renderhud.cosmetics.cloth;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.renderhud.cosmetics.cloth.ClothCloakSimulation.Motion;
import dev.renderhud.cosmetics.cloth.ClothCloakSimulation.Vec3;
import dev.renderhud.cosmetics.cloth.CosmeticRenderPolicy.ArmorSlot;
import dev.renderhud.cosmetics.cloth.CosmeticRenderPolicy.CloakState;
import dev.renderhud.cosmetics.cloth.CosmeticRenderPolicy.GlobalSettings;
import dev.renderhud.cosmetics.cloth.CosmeticRenderPolicy.OptionFacts;
import java.nio.ByteBuffer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/** Dependency-isolated checks; no Gradle, Minecraft, native textures, or game launch. */
public final class ClothCloakCheck {
    private static int assertions;

    public static void main(String[] args) throws Exception {
        simulation();
        settingsAndPolicies();
        atlas9433(Path.of(args[0]));
        System.out.println("ClothCloakCheck passed " + assertions + " assertions");
    }

    private static void simulation() {
        var simulation = new ClothCloakSimulation(0);
        var initial = simulation.snapshot();
        require(initial.particles().size() == 40 && simulation.constraintCount() == 123, "original topology");
        require(initial.particles().stream().filter(ClothCloakSimulation.Particle::locked).count() == 2, "two anchors");
        require(!simulation.update(9) && simulation.update(10), "10 ms interval");
        require(initial.lastUpdateMillis() == 0 && initial.particle(0, 7).equals(new ClothCloakSimulation(0).snapshot().particle(0, 7)), "snapshot is independent");
        expect(UnsupportedOperationException.class, () -> initial.particles().clear());
        expect(IndexOutOfBoundsException.class, () -> initial.particle(-1, 0));
        expect(IllegalArgumentException.class, () -> new Motion(Float.NaN, 0, 0, false));
        Motion yaw = Motion.fromTickDisplacement(0, 0, 0.1, 90, true);
        close(0.12, yaw.x(), 1e-7); close(0, yaw.y(), 0); close(0, yaw.z(), 1e-7);
        require(yaw.crouching(), "visible crouch forwarded");
        for (int step = 2; step <= 2_000; step++) {
            long now = step * 10L;
            simulation.setMotion(now, Motion.fromWorldVelocity(Math.sin(step * 0.02) * 4,
                    Math.cos(step * 0.03), 2, step % 360, step % 200 < 100));
            require(simulation.update(now), "active step");
            var state = simulation.snapshot();
            require(state.particle(0, 0).position().equals(initial.particle(0, 0).position())
                    && state.particle(4, 0).position().equals(initial.particle(4, 0).position()), "anchors remain fixed");
            for (var point : state.particles()) {
                finite(point.position()); finite(point.normal());
                close(1, squared(point.normal()), 2e-6);
            }
        }
        var state = simulation.snapshot();
        require(!simulation.update(25_001) && simulation.snapshot().equals(state), "idle does not mutate");
        for (var layout : ClothCloakMesh.Layout.values()) {
            var strips = ClothCloakMesh.build(state, layout);
            require(strips.size() == 18 && strips.stream().mapToInt(s -> s.vertices().size()).sum() == 192, "six mesh faces");
            for (var strip : strips) for (var vertex : strip.vertices()) {
                finite(vertex.position()); finite(vertex.normal());
                require(vertex.u() >= 0 && vertex.u() <= 1 && vertex.v() >= 0 && vertex.v() <= 1, "frame UV bounds");
                close(1, squared(vertex.normal()), 2e-6);
            }
        }
        var front = ClothCloakMesh.build(initial, ClothCloakMesh.Layout.COMPACT_22_17).get(0).vertices().get(1);
        var p = initial.particle(4, 0).position();
        close(ClothCloakMesh.THICKNESS, front.position().z() - p.z(), 1e-8);
    }

    private static void settingsAndPolicies() {
        var defaults = CosmeticRenderSettings.fromMetadata(new JsonObject());
        require(defaults.equals(CosmeticRenderSettings.DEFAULT), "metadata defaults");
        var settings = new CosmeticRenderSettings(true, false, true, false, true, true, false, 2.5f);
        var global = GlobalSettings.DEFAULT;
        for (int bits = 0; bits < 32; bits++) {
            CloakState state = new CloakState((bits & 1) != 0, (bits & 2) != 0, (bits & 4) != 0,
                    (bits & 8) != 0, (bits & 16) != 0);
            require(CosmeticRenderPolicy.clothVisible(settings, global, state) == (bits == 16), "cloth visibility gates");
            require(!CosmeticRenderPolicy.clothVisible(defaults, global, state), "cloth is opt-in");
        }
        require(!CosmeticRenderPolicy.usesCloth(settings, new GlobalSettings(false, true, true)), "global cloth switch");
        require(!CosmeticRenderPolicy.armorTransform(settings, ArmorSlot.HEAD, true, false, true), "helmet opt-out");
        require(CosmeticRenderPolicy.armorTransform(settings, ArmorSlot.CHEST, true, false, true), "chest transform");
        require(!CosmeticRenderPolicy.armorTransform(settings, ArmorSlot.CHEST, true, false, false), "armor required");
        require(!CosmeticRenderPolicy.armorTransform(settings, ArmorSlot.CHEST, true, true, true), "suppressed transform");
        require(!CosmeticRenderPolicy.armorTransform(settings, ArmorSlot.FEET, false, false, true), "player required");
        require(CosmeticRenderPolicy.skinLayerTransform(settings, true, false, true, true), "skin layer allowed when helmet transform disabled");
        require(!CosmeticRenderPolicy.skinLayerTransform(defaults, true, false, true, true), "helmet transform supersedes skin layer");
        require(!CosmeticRenderPolicy.skinLayerTransform(defaults, true, false, false, false), "skin layer eligibility required");
        close(-0.25, CosmeticRenderPolicy.hatHeightTranslation(settings, true, true, true), 0);
        close(0.25, CosmeticRenderPolicy.hatHeightTranslation(settings, true, true, false), 0);
        close(0, CosmeticRenderPolicy.hatHeightTranslation(settings, false, true, false), 0);
        require(CosmeticRenderPolicy.cloakTextureOnElytra(global, true, true, true, false), "elytra texture allowed");
        require(!CosmeticRenderPolicy.cloakTextureOnElytra(new GlobalSettings(true, false, true), true, true, true, false), "elytra texture switch");
        require(!CosmeticRenderPolicy.cloakTextureOnElytra(global, true, true, true, true), "excluded animation gate");
        require(CosmeticRenderPolicy.offeredOptions(new OptionFacts(true, false, false, false, null))
                .equals(List.of("showClothCloaksForOthers")), "cloak options");
        require(CosmeticRenderPolicy.offeredOptions(new OptionFacts(false, true, true, true, ArmorSlot.HEAD))
                .equals(List.of("showHatAboveHelmet", "flipArm", "cosmeticHeight")), "source option order");
        require(CosmeticRenderSettings.metadataKeyForOption("showHatAboveHelmet").equals("showHatsOverHelmet"), "helmet key");
        require(CosmeticRenderSettings.metadataKeyForOption("cosmeticHeight").equals("hatHeightOffset"), "height key");
        require(CosmeticRenderSettings.metadataKeyForOption("flipArm").equals("flipShoulder"), "shoulder key");
        expect(IllegalArgumentException.class, () -> CosmeticRenderSettings.metadataKeyForOption("flipCloak"));
        JsonObject input = JsonParser.parseString("{\"clothCloak\":true,\"showOverChestplate\":false,\"hatHeightOffset\":1.5,\"other\":42}").getAsJsonObject();
        String before = input.toString();
        var parsed = CosmeticRenderSettings.fromMetadata(input);
        require(parsed.clothCloak() && !parsed.showOverChestplate() && parsed.hatHeightOffset() == 1.5f, "explicit settings");
        require(before.equals(input.toString()), "read preserves metadata");
    }

    private static void atlas9433(Path root) throws Exception {
        Path assets = root.resolve("fabric-mod/src/main/resources/assets/renderhud/cosmetics");
        JsonObject metadata = JsonParser.parseString(Files.readString(assets.resolve(
                "original/assets/lunar/cosmetics/cloaks/lunarpurp.webp.mcmeta"))).getAsJsonObject();
        // Read PNG IHDR without decoding the full atlas or depending on desktop image libraries.
        byte[] header;
        try (var input = Files.newInputStream(assets.resolve("decoded/assets/lunar/cosmetics/cloaks/lunarpurp.png"))) {
            header = input.readNBytes(24);
        }
        int width = ByteBuffer.wrap(header, 16, 4).getInt(), height = ByteBuffer.wrap(header, 20, 4).getInt();
        var atlas = UniformCloakAtlas.fromExplicitMetadata(width, height, metadata);
        require(width == 704 && height == 5440 && atlas.frameWidth() == 704 && atlas.frameHeight() == 544
                && atlas.frameTicks() == 4 && atlas.frameCount() == 10, "9433 actual atlas");
        require(atlas.frameAtTick(0).index() == 0 && atlas.frameAtTick(3).index() == 0
                && atlas.frameAtTick(4).index() == 1 && atlas.frameAtTick(39).index() == 9
                && atlas.frameAtTick(40).index() == 0, "9433 timing and wrap");
        for (int frame = 0; frame < 10; frame++) {
            var rectangle = atlas.frame(frame);
            close(frame / 10.0, rectangle.v(0), 1e-7);
            close((frame + 1) / 10.0, rectangle.v(1), 1e-7);
            close(1 / 22.0, rectangle.u(1f / 22), 1e-7);
        }
        var grid = new UniformCloakAtlas(128, 64, 32, 32, 2).frame(5);
        require(grid.x() == 32 && grid.y() == 32, "row-major grid cells");
        expect(IllegalArgumentException.class, () -> new UniformCloakAtlas(80, 160, 64, 64, 5));
        expect(IllegalArgumentException.class, () -> new UniformCloakAtlas(704, 5440, 704, 544, 0));
        JsonObject unsupported = metadata.deepCopy();
        unsupported.getAsJsonObject("animation").addProperty("interpolate", true);
        expect(IllegalArgumentException.class, () -> UniformCloakAtlas.fromExplicitMetadata(704, 5440, unsupported));
        unsupported.getAsJsonObject("animation").remove("interpolate");
        unsupported.getAsJsonObject("animation").addProperty("width", 704.5);
        expect(IllegalArgumentException.class, () -> UniformCloakAtlas.fromExplicitMetadata(704, 5440, unsupported));
    }

    private static double squared(Vec3 p) { return p.x() * p.x() + p.y() * p.y() + p.z() * p.z(); }
    private static void finite(Vec3 p) { require(Float.isFinite(p.x()) && Float.isFinite(p.y()) && Float.isFinite(p.z()), "finite vector"); }
    private static void close(double a, double b, double tolerance) { require(Math.abs(a - b) <= tolerance, a + " != " + b); }
    private static void expect(Class<? extends Throwable> expected, Runnable action) {
        try { action.run(); } catch (Throwable e) { require(expected.isInstance(e), "unexpected exception " + e); return; }
        throw new AssertionError("Expected " + expected.getName());
    }
    private static void require(boolean condition, String message) {
        assertions++;
        if (!condition) throw new AssertionError(message);
    }
}
