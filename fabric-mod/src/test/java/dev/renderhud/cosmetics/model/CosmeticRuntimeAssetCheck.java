package dev.renderhud.cosmetics.model;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import dev.renderhud.cosmetics.catalog.CosmeticCatalog;
import dev.renderhud.cosmetics.model.CosmeticModel.Vec3;
import dev.renderhud.cosmetics.model.GeckoAnimationDecoder.Animation;
import dev.renderhud.cosmetics.model.GeckoAnimationDecoder.Value;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.function.DoubleUnaryOperator;

/** Exact catalog bytes, complete target expression coverage and independent pose/timing expectations. */
public final class CosmeticRuntimeAssetCheck {
    private static int assertions;
    private static final double[] TIMES = {0, .25, .75, 1.25, 3.6, 42.125, 1234.567};
    private record Fixture(CosmeticCatalog.Entry entry, GeckoStateMachine machine, Map<String, Animation> clips,
                           Map<String, CosmeticModel> models, JsonObject report) {}

    public static void main(String[] args) throws Exception {
        CosmeticCatalog catalog = CosmeticCatalog.load();
        JsonArray results = new JsonArray();
        Fixture earmuffs = load(catalog, 5650), particles = load(catalog, 5596), flames = load(catalog, 5594);
        expressions(earmuffs, earmuffReferences(), 14);
        expressions(particles, particleReferences(), 69);
        expressions(flames, Map.of(), 0);
        earmuffs(earmuffs); particles(particles); flames(flames);
        for (Fixture fixture : new Fixture[]{earmuffs, particles, flames}) results.add(fixture.report());
        JsonObject report = new JsonObject();
        report.addProperty("scope", "actual Earmuffs5650, SmallParticles5596, FlameHands5594 portable runtime");
        report.addProperty("gameLaunched", false);
        report.addProperty("originalClassesExecuted", false);
        report.addProperty("renderedFidelityValidated", false);
        report.addProperty("assertions", assertions);
        report.addProperty("uniqueAnimationExpressions", 83);
        report.add("assets", results);
        if (args.length > 0) Files.writeString(Path.of(args[0]), new GsonBuilder().setPrettyPrinting().create().toJson(report) + "\n");
        System.out.println("CosmeticRuntimeAssetCheck passed: " + assertions + " assertions, 3 actual cosmetics, 4 geometries, 83 unique expressions");
    }

    private static Fixture load(CosmeticCatalog catalog, int id) throws Exception {
        var entry = catalog.entry(id).orElseThrow();
        check(entry.availability().complete(), "complete original dependency closure " + id);
        var machine = GeckoStateMachine.decode(text(catalog, entry.resource()));
        var clips = GeckoAnimationDecoder.decode(text(catalog, machine.animationResource()));
        Map<String, CosmeticModel> models = new LinkedHashMap<>();
        for (var choice : machine.models()) models.put(choice.resource(), GeckoModelDecoder.decode(text(catalog, choice.resource())));
        JsonObject report = new JsonObject();
        report.addProperty("id", id); report.addProperty("definition", entry.resource());
        JsonArray dependencies = new JsonArray();
        for (String resource : entry.availability().assets()) {
            byte[] bytes = catalog.readAsset(resource); // Verify all dependency bytes, including original texture/mcmeta.
            var asset = catalog.asset(resource);
            JsonObject dependency = new JsonObject();
            dependency.addProperty("resource", resource); dependency.addProperty("sha256", asset.sha256());
            dependency.addProperty("bytes", bytes.length); dependencies.add(dependency);
        }
        report.add("verifiedDependencies", dependencies);
        JsonObject decoded = new JsonObject();
        models.forEach((resource, model) -> decoded.addProperty(resource, model.bones().size()));
        report.add("geometryBoneCounts", decoded);
        JsonObject animations = new JsonObject();
        clips.forEach((name, clip) -> animations.addProperty(name, clip.bones().size()));
        report.add("animationBoneCounts", animations);
        return new Fixture(entry, machine, clips, models, report);
    }

    private static void expressions(Fixture fixture, Map<String, DoubleUnaryOperator> expected, int count) {
        Set<String> corpus = new LinkedHashSet<>();
        for (Animation clip : fixture.clips().values()) for (var bone : clip.bones().values())
            for (var track : new GeckoAnimationDecoder.Track[]{bone.rotation(), bone.position(), bone.scale()})
                for (var frame : track.keyframes()) for (Value value : new Value[]{frame.value().x(), frame.value().y(), frame.value().z()})
                    if (value.expression() != null) corpus.add(value.expression());
        check(corpus.size() == count, "exact expression count " + fixture.entry().id());
        check(corpus.stream().map(CosmeticRuntimeAssetCheck::key).collect(java.util.stream.Collectors.toSet()).equals(expected.keySet()),
                "reference expectations cover complete actual expression corpus " + fixture.entry().id());
        JsonArray expressions = new JsonArray();
        for (String source : corpus) {
            var compiled = MolangExpression.compile(source);
            JsonObject item = new JsonObject(); item.addProperty("source", source);
            JsonArray samples = new JsonArray();
            for (double life : TIMES) {
                double reference = expected.get(key(source)).applyAsDouble(life);
                double actual = compiled.evaluate(MolangExpression.Queries.of(Map.of("q.life_time", life)));
                close(actual, reference);
                JsonObject sample = new JsonObject(); sample.addProperty("lifeSeconds", life);
                sample.addProperty("expected", reference); sample.addProperty("actual", actual); samples.add(sample);
            }
            item.add("samples", samples); expressions.add(item);
        }
        fixture.report().add("animationExpressions", expressions);
    }

    private static void earmuffs(Fixture fixture) {
        CosmeticModel model = fixture.models().values().iterator().next();
        check(model.bones().size() == 15, "actual Earmuffs geometry");
        var runtime = new GeckoAnimationRuntime(model, fixture.clips(), fixture.machine());
        Set<String> missing = Set.of("flower", "palm", "middle", "pinky", "index", "ring", "thumb");
        for (double tick : new double[]{0, 1, 30.25, 200}) {
            var frame = runtime.advance(tick, MolangExpression.Queries.preview(true, false));
            check(frame.ignoredAnimationBones().equals(missing), "actual missing Earmuffs bones skipped");
            for (var bone : model.bones().values()) {
                var pose = frame.pose(bone);
                vector(pose.positionPixels(), 0, 0, 0);
                vector(pose.rotationRadians(), bone.rotationRadians().x(), bone.rotationRadians().y(), bone.rotationRadians().z());
                vector(pose.scale(), 1, 1, 1);
            }
        }
        var sampled = new GeckoAnimationSampler().sample(fixture.clips().get("idle").bones().get("flower").rotation(), 0,
                true, MolangExpression.Queries.of(Map.of("q.life_time", 1.25))).orElseThrow();
        vector(sampled, Math.toRadians(-(24 + cos(215) * 5)), Math.toRadians(-3), Math.toRadians(-28 + cos(150) * 3));
        fixture.report().add("ignoredAnimationBones", new com.google.gson.Gson().toJsonTree(missing.stream().sorted().toList()));
        fixture.report().addProperty("poseExpectation", "actual missing bones skipped; all geometry remains at its initial pose");
    }

    private static void particles(Fixture fixture) {
        CosmeticModel model = fixture.models().values().iterator().next();
        check(model.bones().size() == 298, "actual Small Particles geometry");
        check(fixture.clips().get("main").bones().size() == 291 && fixture.clips().get("gui").bones().size() == 292,
                "actual main/gui bone counts");
        var world = MolangExpression.Queries.preview(false, false);
        var gui = MolangExpression.Queries.preview(true, false);
        var runtime = new GeckoAnimationRuntime(model, fixture.clips(), fixture.machine());
        runtime.advance(0, world);
        var running = runtime.advance(1, world);
        check(running.controllers().get(0).animation().equals("main"), "main chosen outside GUI");
        running = runtime.advance(15, world);
        check(running.ignoredAnimationBones().isEmpty(), "all actual particle animation bones exist");
        particle18(running, .75);
        var root = running.poses().get("particles");
        vector(root.positionPixels(), 0, 0, 0); vector(root.scale(), 1, 1, 1);
        var switched = runtime.advance(20, gui);
        check(switched.controllers().get(0).animation().equals("gui"), "GUI selects original clip");
        close(switched.controllers().get(0).transitionLengthTicks(), 8);
        var quarter = runtime.advance(22, gui);
        double eased = (1 - Math.cos((float)(Math.PI / 4))) / 2;
        vector(quarter.poses().get("particles").positionPixels(), (float)(-5 * eased), (float)(21 * eased), 0);
        vector(quarter.poses().get("particles").scale(), (float)(1 - .5 * eased), (float)(1 - .5 * eased), (float)(1 - .5 * eased));
        // Rotation start is the snapshot at t=15; expression destination uses CURRENT life_time at t=22.
        double startRotation = (float)Math.toRadians(-.75 * 200);
        close(quarter.poses().get("particle18").rotationRadians().x(), (float)(startRotation + eased * (Math.toRadians(-1.1 * 200) - startRotation)));
        var completed = runtime.advance(28, gui);
        check(completed.controllers().get(0).phase() == GeckoAnimationRuntime.Phase.RUNNING, "GUI transition completes");
        close(completed.controllers().get(0).animationTick(), 0);
        vector(completed.poses().get("particles").positionPixels(), -5, 21, 0);
        vector(completed.poses().get("particles").scale(), .5, .5, .5);
        particle18(completed, 1.4); // Life time did not reset with the GUI clip.
        runtime.advance(40, world);
        var resetStart = runtime.advance(41, world); // old clip fallback is present only on switch frame.
        vector(resetStart.poses().get("particles").positionPixels(), -5, 21, 0);
        var halfway = runtime.advance(41.5, world);
        vector(halfway.poses().get("particles").positionPixels(), -2.5, 10.5, 0);
        vector(halfway.poses().get("particles").scale(), .75, .75, .75);
        var reset = runtime.advance(42, world);
        vector(reset.poses().get("particles").positionPixels(), 0, 0, 0);
        vector(reset.poses().get("particles").scale(), 1, 1, 1);
        fixture.report().addProperty("poseExpectation", "actual particle18 formulas; GUI root offset/scale with sine blend; continued life_time; one-tick absent-channel reset");
    }

    private static void particle18(GeckoAnimationRuntime.Frame frame, double seconds) {
        var pose = frame.poses().get("particle18");
        vector(pose.rotationRadians(), Math.toRadians(-seconds * 200), Math.toRadians(-seconds * 400), Math.toRadians(seconds * 300));
        vector(pose.positionPixels(), 0, cos(90 + seconds * 200) * 10, 0);
        double scale = Math.min(1, Math.max(0, -cos(seconds * 200)));
        vector(pose.scale(), scale, scale, scale);
    }

    private static void flames(Fixture fixture) {
        var wide = MolangExpression.Queries.preview(true, false);
        var slim = MolangExpression.Queries.preview(true, true);
        check(fixture.machine().modelResource(wide).endsWith("/flame_hands.geo.json"), "actual wide predicate");
        check(fixture.machine().modelResource(slim).endsWith("/flame_hands_slim.geo.json"), "actual slim predicate");
        check(fixture.machine().animatedTexture() && fixture.machine().attachedBone().equals("NONE"), "original Flame Hands render policy");
        check(fixture.clips().get("animation").bones().isEmpty(), "no invented Flame Hands bone animation");
        for (CosmeticModel model : fixture.models().values()) {
            var runtime = new GeckoAnimationRuntime(model, fixture.clips(), fixture.machine());
            runtime.advance(0, wide);
            var frame = runtime.advance(99.25, wide);
            for (var bone : model.bones().values()) {
                vector(frame.pose(bone).positionPixels(), 0, 0, 0);
                vector(frame.pose(bone).rotationRadians(), bone.rotationRadians().x(), bone.rotationRadians().y(), bone.rotationRadians().z());
                vector(frame.pose(bone).scale(), 1, 1, 1);
                check(frame.transform(bone) != null && frame.normalTransform(bone) != null, "native transform callbacks " + bone.name());
            }
        }
        fixture.report().addProperty("poseExpectation", "both actual wide/slim meshes selected by original predicates; clip has no channels; native biped/texture playback required");
    }

    private static Map<String, DoubleUnaryOperator> earmuffReferences() {
        Map<String, DoubleUnaryOperator> expected = new LinkedHashMap<>();
        expected.put("24+math.cos(90+q.life_time*100)*5", t -> 24 + cos(90 + t * 100) * 5);
        expected.put("-28+math.cos(q.life_time*120)*3", t -> -28 + cos(t * 120) * 3);
        expected.put("-9.114+math.cos(90+q.life_time*180)*2", t -> -9.114 + cos(90 + t * 180) * 2);
        expected.put("4.4469+math.cos(q.life_time*180)*2", t -> 4.4469 + cos(t * 180) * 2);
        expected.put("-20+math.cos(110+q.life_time*180)*6", t -> -20 + cos(110 + t * 180) * 6);
        expected.put("-3.5+math.cos(q.life_time*180)*2", t -> -3.5 + cos(t * 180) * 2);
        expected.put("26.5+math.cos(90+q.life_time*180)*7", t -> 26.5 + cos(90 + t * 180) * 7);
        expected.put("12.3+math.cos(q.life_time*180)*2", t -> 12.3 + cos(t * 180) * 2);
        expected.put("-17.9+math.cos(90+q.life_time*180)*5", t -> -17.9 + cos(90 + t * 180) * 5);
        expected.put("-7.5659+math.cos(q.life_time*180)*2", t -> -7.5659 + cos(t * 180) * 2);
        expected.put("4.9+math.cos(90+q.life_time*180)*7", t -> 4.9 + cos(90 + t * 180) * 7);
        expected.put("-1.7+math.cos(q.life_time*180)*2", t -> -1.7 + cos(t * 180) * 2);
        expected.put("1.8326+math.cos(90+q.life_time*180)*3", t -> 1.8326 + cos(90 + t * 180) * 3);
        expected.put("-17.7568+math.cos(q.life_time*180)*2", t -> -17.7568 + cos(t * 180) * 2);
        return expected;
    }
    private static Map<String, DoubleUnaryOperator> particleReferences() {
        Map<String, DoubleUnaryOperator> expected = new LinkedHashMap<>();
        for (int speed : new int[]{200, 400, 300, 50, -50}) expected.put("q.life_time*" + speed, t -> t * speed);
        for (int sign : new int[]{1, -1}) {
            for (int phase : new int[]{0, 10, 20, 30, 40, 50, 70, 80, 90, 100, 110, 120, 130, 140, 150, 160})
                expected.put("math.cos(" + (phase == 0 ? "" : phase + "+") + "90+q.life_time*200)*" + (sign * 10),
                        t -> cos(phase + 90 + t * 200) * sign * 10);
            for (int phase : new int[]{0, 10, 20, 30, 40, 50, 60, 80, 90, 100, 110, 120, 130, 140, 150, 160})
                expected.put("math.clamp(math.cos(" + (phase == 0 ? "" : phase + "+") + "q.life_time*200)*" + sign + ",0,1)",
                        t -> Math.min(1, Math.max(0, cos(phase + t * 200) * sign)));
        }
        return expected;
    }
    private static String text(CosmeticCatalog catalog, String resource) throws Exception { return new String(catalog.readAsset(resource), StandardCharsets.UTF_8); }
    private static String key(String source) { return source.replaceAll("\\s", ""); }
    private static double cos(double degrees) { return Math.cos(degrees / 180 * Math.PI); }
    private static void vector(Vec3 value, double x, double y, double z) { close(value.x(), x); close(value.y(), y); close(value.z(), z); }
    private static void close(double actual, double expected) { check(Math.abs(actual - expected) <= 2e-6 * Math.max(1, Math.abs(expected)), actual + " != " + expected); }
    private static void check(boolean value, String message) { assertions++; if (!value) throw new AssertionError(message); }
}
