package dev.renderhud.cosmetics.model;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.renderhud.cosmetics.catalog.CosmeticCatalog;
import dev.renderhud.cosmetics.model.CosmeticModel.Vec3;
import dev.renderhud.cosmetics.model.GeckoAnimationDecoder.Animation;
import dev.renderhud.cosmetics.model.GeckoAnimationDecoder.Track;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

/** Exhaustive inventory and honest execution audit; unsupported products are report data, not skipped successes. */
public final class RuntimeCorpusCoverage {
    private static final double[] TIMES = {0, .05, .5, 1, 5, 20};
    private static final Pattern SYMBOL = Pattern.compile("\\b(?:q|query|c|context|t|temp|v|variable|o|option|l|lunar)\\.[a-z_][a-z_0-9]*", Pattern.CASE_INSENSITIVE);
    private static final Pattern CALL = Pattern.compile("\\b([a-z_][a-z_0-9.]+)\\s*\\(", Pattern.CASE_INSENSITIVE);
    private static final Set<String> EXPRESSION_FIELDS = Set.of("plays_when", "transition_ticks", "default_transition_ticks",
            "transition_tick_length", "condition", "should_continue", "speed", "yaw_speed", "weight", "animation_speed");
    private static final Set<String> NATIVE_FIELDS = Set.of("transformations", "animated_texture", "attached_bone", "compat",
            "special_cosmetic_type", "item_transformation", "render_first_person", "item_render_type", "cosmetic_options",
            "emissive_texture", "offset_with_chestplate", "hide_left_arm", "hide_body", "hide_right_arm", "hide_right_leg",
            "hide_left_leg", "hide_head", "item_render_material", "is_translucent", "show_during_emote");
    private final CosmeticCatalog catalog = CosmeticCatalog.load();
    private final Map<String, Expression> expressions = new LinkedHashMap<>();
    private final Map<String, Expression> expressionsById = new LinkedHashMap<>();
    private final Map<String, Set<String>> resourceExpressions = new LinkedHashMap<>();
    private final Map<String, JsonObject> definitions = new LinkedHashMap<>();
    private final Map<String, Set<Integer>> assetProducts = new LinkedHashMap<>();
    private final List<Map<String, Object>> assets = new ArrayList<>(), products = new ArrayList<>();
    private final Map<String, Object> summary = new LinkedHashMap<>();
    private final List<Map<String, Object>> helperDefinitions = new ArrayList<>();
    private final Map<String, List<Map<String, Object>>> primaryDiscards = new LinkedHashMap<>();
    private String runTag;
    private final Map<String, Integer> definitionFields = new LinkedHashMap<>(), controllerFields = new LinkedHashMap<>(),
            stateFields = new LinkedHashMap<>(), clipFields = new LinkedHashMap<>(), machineTypes = new LinkedHashMap<>(),
            productDefinitionFields = new LinkedHashMap<>(), taskTypes = new LinkedHashMap<>(), loopModes = new LinkedHashMap<>();
    private final Set<String> inputNames = new LinkedHashSet<>();
    private final Map<String, MolangExpression.Queries> genericInputs = new LinkedHashMap<>(), definitionInputs = new LinkedHashMap<>();
    private JsonObject currentDefinition;
    private final List<Fixture> fixtures = List.of(
            new Fixture("gui-wide", Map.of("query.is_in_gui", 1.0)),
            new Fixture("gui-slim", Map.of("query.is_in_gui", 1.0, "query.is_slim_model", 1.0)),
            new Fixture("preview-wide", Map.of("query.is_in_preview_model", 1.0)),
            new Fixture("preview-slim", Map.of("query.is_in_preview_model", 1.0, "query.is_slim_model", 1.0)),
            new Fixture("world-idle-wide", Map.of()), new Fixture("world-idle-slim", Map.of("query.is_slim_model", 1.0)),
            new Fixture("world-moving", Map.of("query.is_moving", 1.0, "query.ground_speed", 2.0, "context.normalized_ground_speed", .5,
                    "context.local_z_velocity_smoothed", 2.0, "context.is_moving_smoothed", 1.0, "context.distance_moved", 3.0)),
            new Fixture("world-crouch", Map.of("query.is_crouching", 1.0, "context.is_crouching_smoothed", 1.0)),
            new Fixture("world-flight", Map.of("query.is_flying", 1.0, "context.is_flying_smoothed", 1.0)),
            new Fixture("world-elytra", Map.of("query.is_elytra_flying", 1.0, "query.is_gliding", 1.0, "query.is_elytra", 1.0)),
            new Fixture("world-swim", Map.of("query.is_swimming", 1.0, "query.is_in_water", 1.0, "query.distance_from_surface", 2.0)),
            new Fixture("world-afk", Map.of("context.afk_timer", 25.0)),
            new Fixture("world-rain", Map.of("query.is_raining", 1.0)),
            new Fixture("world-equipped", Map.of("query.head_slot_equipped", 1.0, "query.body_slot_equipped", 1.0)),
            new Fixture("world-damaged", Map.of("query.last_damaged", .1, "query.is_on_fire", 1.0)),
            new Fixture("gui-world-sequence", Map.of()), new Fixture("world-activity-sequence", Map.of()));
    private long evaluatedExpressions, passedExpressionSamples, failedExpressionSamples, frameSamples, failedFrames, checkedPoses, initializationBlockedFrames;
    private int decodedGeo, decodedAnimations, decodedDefinitions, trackSamples, failedTrackSamples;
    private int isolatedStates, isolatedStatesPassed, isolatedStatesBlocked, declaredCompanionStates;

    private record Fixture(String name, Map<String, Double> overrides) {}
    private static final class Expression {
        final String id, source;
        final Set<String> resources = new LinkedHashSet<>(), roles = new LinkedHashSet<>(), symbols = new LinkedHashSet<>(), functions = new LinkedHashSet<>(), directFunctions = new LinkedHashSet<>();
        final List<String> locationExamples = new ArrayList<>();
        final Set<String> evaluationErrors = new LinkedHashSet<>();
        int occurrences, successfulSamples, failedSamples;
        String compileError;
        boolean nondeterministic;
        transient MolangExpression compiled;
        Expression(String id, String source) { this.id = id; this.source = source; }
    }

    public static void main(String[] args) throws Exception {
        if (args.length != 2) throw new IllegalArgumentException("Pass coverage output path and run tag");
        var audit = new RuntimeCorpusCoverage(); audit.runTag = args[1]; audit.run(Path.of(args[0]));
    }

    private void run(Path output) throws Exception {
        inventory();
        System.out.println("Inventoried " + decodedDefinitions + " definitions, " + decodedGeo + " GEO, " + decodedAnimations
                + " animation JSON; " + expressions.size() + " distinct expression strings.");
        evaluateExpressions();
        int entries = 0;
        for (var entry : catalog.entries()) if (entry.geckolibCosmetic() || entry.resource().endsWith(".gek.json")) {
            product(entry);
            if (++entries % 100 == 0) System.out.println("Runtime corpus: " + entries + " products audited.");
        }
        auditAllTracks();
        for (var asset : assets) {
            String resource = (String)asset.get("resource");
            asset.put("productIds", assetProducts.getOrDefault(resource, Set.of()));
            if (resource.endsWith(".gek.json")) asset.put("expressionIds", resourceExpressions.getOrDefault(resource, Set.of()));
        }
        summary.put("catalogProducts", catalog.entries().size()); summary.put("geckoProducts", entries);
        summary.put("distinctDefinitionAssets", decodedDefinitions); summary.put("distinctGeometryAssets", decodedGeo);
        summary.put("distinctAnimationAssets", decodedAnimations); summary.put("machineTypesByProduct", machineTypes);
        summary.put("referencedDefinitionAssets", products.stream().map(p -> p.get("definition")).distinct().count());
        summary.put("assetDecodeFailures", assets.stream().filter(a -> a.containsKey("decodeError")).count());
        summary.put("distinctExpressionStrings", expressions.size());
        summary.put("expressionsCompiled", expressions.values().stream().filter(e -> e.compileError == null).count());
        summary.put("expressionsCompileBlocked", expressions.values().stream().filter(e -> e.compileError != null).count());
        summary.put("expressionsWithEvaluationErrors", expressions.values().stream().filter(e -> !e.evaluationErrors.isEmpty()).count());
        summary.put("expressionSamplesAttempted", evaluatedExpressions); summary.put("expressionSamplesPassed", passedExpressionSamples);
        summary.put("expressionSamplesFailed", failedExpressionSamples);
        summary.put("runtimeFramesPassed", frameSamples); summary.put("runtimeFramesFailed", failedFrames);
        summary.put("runtimeFramesBlockedAtInitialization", initializationBlockedFrames);
        summary.put("finitePosesChecked", checkedPoses); summary.put("trackSamplesPassed", trackSamples); summary.put("trackSamplesFailed", failedTrackSamples);
        summary.put("declaredPortableStatesProbed", isolatedStates); summary.put("declaredPortableStatesPassed", isolatedStatesPassed);
        summary.put("declaredPortableStatesBlocked", isolatedStatesBlocked); summary.put("declaredCompanionStatesBlocked", declaredCompanionStates);
        summary.put("minimalPreviewProductsPassed", products.stream().filter(p -> "passed".equals(p.get("minimalPreviewInputs"))).count());
        summary.put("productsWithAllDeclaredStateProbesPassed", products.stream().filter(p -> Boolean.TRUE.equals(p.get("allDeclaredStateProbesPassed"))).count());
        summary.put("fullyExercisedPortableProducts", products.stream().filter(p -> "executed-with-synthetic-inputs".equals(p.get("runtimeStatus"))
                && Boolean.TRUE.equals(p.get("allDeclaredStateProbesPassed"))).count());
        Map<String, Long> outcomes = new LinkedHashMap<>();
        for (var p : products) outcomes.merge((String)p.get("runtimeStatus"), 1L, Long::sum);
        summary.put("productRuntimeOutcomes", outcomes);
        Map<String, Integer> compileFailures = new LinkedHashMap<>();
        for (Expression e : expressions.values()) if (e.compileError != null) compileFailures.merge(e.compileError, 1, Integer::sum);
        Map<String, Object> report = new LinkedHashMap<>();
        report.put("schemaVersion", 3); report.put("runTag", runTag);
        report.put("scope", "all catalog Gecko definitions plus every local GEO and animation JSON asset");
        report.put("baseline", row("path", "docs/cosmetics/baselines/before-helper-resource-recovery/RUNTIME-CORPUS-COVERAGE.json",
                "sha256", "6bf1a960cec5acf59b6985e2df39381554ef81d76ee093ea8e78f32a7363947b"));
        report.put("helperResource", row("resource", "lunar:cosmetics/functions.molang", "sha256",
                java.util.HexFormat.of().formatHex(java.security.MessageDigest.getInstance("SHA-256").digest(catalog.readAsset("lunar:cosmetics/functions.molang"))),
                "definitions", helperDefinitions, "portableBodiesCompiled", helperDefinitions.stream().filter(h -> Boolean.TRUE.equals(h.get("implemented"))).count()));
        report.put("sampleTimesSeconds", TIMES); report.put("contexts", fixtures);
        report.put("fixtureBaseInputs", inputs(fixtures.get(4), 0, null));
        report.put("syntheticLightLevelCallback", row("defaultValue", 15, "world-rainValue", 4,
                "policy", "explicit synthetic result for all flag combinations; no world light calculation is simulated"));
        report.put("sequenceSteps", List.of(row("context", "gui-world-sequence", "steps", List.of("world-idle-wide", "gui-wide", "gui-wide", "world-idle-wide", "world-idle-wide", "gui-wide")),
                row("context", "world-activity-sequence", "steps", List.of("world-idle-wide", "world-moving", "world-crouch", "world-flight", "world-swim", "world-afk"))));
        report.put("method", List.of("Every input is catalog.readAsset length/SHA-256 verified; texture pixels are outside this audit.",
                "Expression strings include lexical numeric strings; numeric JSON primitives are constants, not expression strings.",
                "All collected external query/context/option/lunar variables have explicit synthetic fixture values; these are not native providers.",
                "Natural probes use the complete decoded state machine in declaration order with a persistent runtime across the six times.",
                "State isolation probes replace one state's plays_when with 1; these exercise tracks and do not establish natural reachability.",
                "Every declared portable state is decoded separately with plays_when=1 and probed against every model in GUI/world; sibling failures do not skip a state.",
                "Same-named controllers replace earlier registrations in natural runs; isolated probes still cover the replaced declarations.",
                "Companion states are recorded as blocked task simulation, with their expressions and clips audited independently.",
                "Every animation resource, including unreferenced clips, is sampled separately in preview/world contexts.",
                "decodeProgram and the Program runtime constructor retain complete animation queues; legacy decoding is not used for corpus controllers.",
                "Primary loader channel discards are source-supported annotations only; the frozen portable runtime still blocks those channels explicitly.",
                "Easing diagnostics name the actual rejected asset easing; raw runtime diagnostics are retained where enriched.",
                "Independent expression samples check finite execution; only focused fixtures provide independent numeric expected values.",
                "Random draws are not replay-equivalence checks. Companion AI tasks, native effects, rendering and screenshots are outside portable execution."));
        report.put("gameLaunched", false); report.put("originalClassesExecuted", false); report.put("nativeRenderingValidated", false);
        report.put("summary", summary); report.put("definitionFields", definitionFields); report.put("controllerFields", controllerFields);
        report.put("productDefinitionFields", productDefinitionFields); report.put("companionTaskTypesByDefinitionAsset", taskTypes);
        report.put("animationLoopModes", loopModes);
        report.put("requiredCallerFunctions", List.of("lunar.get_light_level"));
        report.put("expressionCompileFailureCounts", compileFailures); report.put("functionInventory", functionInventory());
        report.put("stateFields", stateFields); report.put("animationFields", clipFields); report.put("requiredExternalInputNames", inputNames);
        report.put("assets", assets); report.put("products", products); report.put("expressions", expressions.values());
        Files.createDirectories(output.toAbsolutePath().getParent());
        // Detailed frame/expression evidence is large; the companion Markdown carries the readable summary.
        Files.writeString(output, new GsonBuilder().disableHtmlEscaping().create().toJson(report) + "\n");
        System.out.println(new GsonBuilder().create().toJson(summary));
    }

    private void inventory() throws Exception {
        for (var helper : MolangFunctions.DEFINITIONS.entrySet()) {
            String args = String.join(",", java.util.Collections.nCopies(helper.getValue().arguments().size(), ".25"));
            var result = row("name", helper.getKey(), "arguments", helper.getValue().arguments(), "body", helper.getValue().body());
            try {
                var compiled = MolangExpression.compile(helper.getKey() + "(" + args + ")");
                result.put("implemented", true); result.put("queries", compiled.queries()); result.put("functions", compiled.functions());
            } catch (RuntimeException error) { result.put("implemented", false); result.put("compileError", error(error)); }
            helperDefinitions.add(result);
        }
        for (var asset : catalog.assets()) {
            String resource = asset.id();
            if (!resource.endsWith(".gek.json") && !resource.endsWith(".geo.json") && !resource.endsWith(".anim.json")) continue;
            var row = row("resource", resource, "sha256", asset.sha256(), "bytes", asset.bytes()); assets.add(row);
            String text = new String(catalog.readAsset(resource), StandardCharsets.UTF_8);
            try {
                JsonObject json = JsonParser.parseString(text).getAsJsonObject();
                if (resource.endsWith(".gek.json")) {
                    definitions.put(resource, json); decodedDefinitions++;
                    json.keySet().forEach(k -> definitionFields.merge(k, 1, Integer::sum));
                    collectDefinition(json, resource, "");
                    if (json.has("states")) for (var s : json.getAsJsonArray("states"))
                        if (s.getAsJsonObject().has("tasks")) for (var task : s.getAsJsonObject().getAsJsonArray("tasks"))
                            taskTypes.merge(task.getAsJsonObject().get("type").getAsString(), 1, Integer::sum);
                    JsonObject machine = json.has("state_machine") ? json.getAsJsonObject("state_machine") : null;
                    if (machine != null && machine.has("controllers")) for (JsonElement c : machine.getAsJsonArray("controllers")) {
                        c.getAsJsonObject().keySet().forEach(k -> controllerFields.merge(k, 1, Integer::sum));
                        for (JsonElement s : c.getAsJsonObject().getAsJsonArray("states"))
                            s.getAsJsonObject().keySet().forEach(k -> stateFields.merge(k, 1, Integer::sum));
                    }
                } else if (resource.endsWith(".geo.json")) {
                    var model = GeckoModelDecoder.decode(text); decodedGeo++;
                    row.put("bones", model.bones().size());
                } else {
                    var animations = GeckoAnimationDecoder.decode(json); decodedAnimations++;
                    row.put("clips", animations.size());
                     for (var clip : json.getAsJsonObject("animations").entrySet()) {
                         var value = clip.getValue().getAsJsonObject();
                         var discards = primaryLoaderDiscards(value);
                         primaryDiscards.put(resource + "#" + clip.getKey(), discards);
                        loopModes.merge(value.has("loop") ? value.get("loop").toString() : "absent", 1, Integer::sum);
                        value.keySet().forEach(k -> clipFields.merge(k, 1, Integer::sum));
                        if (value.has("bones")) for (var bone : value.getAsJsonObject("bones").entrySet())
                            for (String channel : List.of("rotation", "position", "scale")) if (bone.getValue().getAsJsonObject().has(channel))
                                collectValues(bone.getValue().getAsJsonObject().get(channel), resource,
                                        "/animations/" + clip.getKey() + "/bones/" + bone.getKey() + "/" + channel, "track");
                        for (String k : List.of("animation_length", "anim_time_update", "blend_weight", "start_delay", "loop_delay"))
                            add(value.get(k), resource, "/animations/" + clip.getKey() + "/" + k, "clip." + k);
                        if (value.has("timeline")) collectValues(value.get("timeline"), resource, "/animations/" + clip.getKey() + "/timeline", "timeline-not-dispatched");
                    }
                }
                row.put("decodeStatus", resource.endsWith(".gek.json") ? "definition-json-inventoried" : "passed");
            } catch (RuntimeException error) { row.put("decodeError", error(error)); }
        }
        for (Expression expression : expressions.values()) {
            var symbol = SYMBOL.matcher(expression.source);
            while (symbol.find()) {
                int at = symbol.end(); while (at < expression.source.length() && Character.isWhitespace(expression.source.charAt(at))) at++;
                if (at < expression.source.length() && expression.source.charAt(at) == '(') continue;
                String name = MolangExpression.canonicalQuery(symbol.group()); expression.symbols.add(name);
                if (!name.startsWith("variable.") && !name.startsWith("temp.")) inputNames.add(name);
            }
            var call = CALL.matcher(expression.source);
            while (call.find()) if (!call.group(1).equalsIgnoreCase("return")) expression.directFunctions.add(call.group(1).toLowerCase(java.util.Locale.ROOT));
            expression.functions.addAll(expression.directFunctions);
            expression.nondeterministic = expression.functions.stream().anyMatch(f -> f.contains("random"));
            try { expression.compiled = MolangExpression.compile(expression.source); }
            catch (RuntimeException e) { expression.compileError = error(e); }
            if (expression.compiled != null) {
                expression.symbols.addAll(expression.compiled.queries());
                expression.functions.addAll(expression.compiled.functions());
                expression.nondeterministic = expression.functions.stream().anyMatch(f -> f.contains("random"));
                expression.symbols.stream().filter(n -> !n.startsWith("variable.") && !n.startsWith("temp.")).forEach(inputNames::add);
            }
        }
    }

    private void collectDefinition(JsonElement raw, String resource, String path) {
        if (raw.isJsonArray()) {
            int i = 0; for (var child : raw.getAsJsonArray()) collectDefinition(child, resource, path + "/" + i++);
        } else if (raw.isJsonObject()) for (var property : raw.getAsJsonObject().entrySet()) {
            String key = property.getKey(), location = path + "/" + key;
            JsonElement value = property.getValue();
            if (EXPRESSION_FIELDS.contains(key)) add(value, resource, location, "definition." + key);
            if (Set.of("model", "texture", "default_anim", "animation", "item_transformation").contains(key) && value.isJsonObject())
                for (var choice : value.getAsJsonObject().entrySet()) add(choice.getValue(), resource, location + "/" + choice.getKey(), key + "-condition");
            if (key.equals("values") && path.contains("/transformations/")) collectValues(value, resource, location, "native-transform");
            collectDefinition(value, resource, location);
        }
    }

    private void collectValues(JsonElement value, String resource, String path, String role) {
        if (value == null || value.isJsonNull()) return;
        if (value.isJsonPrimitive()) { add(value, resource, path, role); return; }
        if (value.isJsonArray()) {
            int i = 0; for (var child : value.getAsJsonArray()) collectValues(child, resource, path + "/" + i++, role);
        } else for (var entry : value.getAsJsonObject().entrySet())
            if (!Set.of("easing", "lerp_mode").contains(entry.getKey())) collectValues(entry.getValue(), resource, path + "/" + entry.getKey(), role);
    }

    private void add(JsonElement value, String resource, String location, String role) {
        if (value == null || !value.isJsonPrimitive() || !value.getAsJsonPrimitive().isString()) return;
        String source = value.getAsString();
        Expression expression = expressions.computeIfAbsent(source, s -> new Expression("e" + (expressions.size() + 1), s));
        expressionsById.put(expression.id, expression);
        expression.resources.add(resource); expression.roles.add(role); expression.occurrences++;
        if (expression.locationExamples.size() < 8) expression.locationExamples.add(resource + "#" + location);
        resourceExpressions.computeIfAbsent(resource, r -> new LinkedHashSet<>()).add(expression.id);
    }

    private Map<String, Double> inputs(Fixture fixture, double time, JsonObject definition) {
        if (fixture.name.endsWith("-sequence")) {
            int index = 0; while (index < TIMES.length - 1 && TIMES[index] < time) index++;
            int[] steps = fixture.name.equals("gui-world-sequence") ? new int[]{4, 0, 0, 4, 4, 0} : new int[]{4, 6, 7, 8, 10, 11};
            return inputs(fixtures.get(steps[index]), time, definition);
        }
        Map<String, Double> values = new LinkedHashMap<>(); inputNames.forEach(name -> values.put(name, 0.0));
        values.put("query.life_time", time); values.put("query.anim_time", time); values.put("query.is_on_ground", 1.0);
        values.put("query.last_damaged", 100.0); values.put("query.owner_distance", 3.0);
        values.put("context.delta", .05); values.put("context.tick_delta", .05);
        values.put("context.second_delta", .05); values.put("context.tick_random", .5); values.put("context.tick_random_int", 1.0);
        if (definition != null && definition.has("cosmetic_options")) for (JsonElement option : definition.getAsJsonArray("cosmetic_options")) {
            JsonObject item = option.getAsJsonObject();
            if (item.has("molang_query") && item.has("default") && item.get("default").isJsonPrimitive()) {
                var d = item.get("default").getAsJsonPrimitive();
                values.put(MolangExpression.canonicalQuery(item.get("molang_query").getAsString()), d.isBoolean() ? d.getAsBoolean() ? 1.0 : 0.0 : d.getAsDouble());
            }
        }
        values.putAll(fixture.overrides); return values;
    }

    private MolangExpression.Queries queries(Fixture fixture, double time, JsonObject definition) {
        if (definition != null && currentDefinition != definition) { currentDefinition = definition; definitionInputs.clear(); }
        Map<String, MolangExpression.Queries> cache = definition == null ? genericInputs : definitionInputs;
        return cache.computeIfAbsent(fixture.name + "/" + time, k -> MolangExpression.Queries.of(inputs(fixture, time, definition),
                (first, second) -> fixture.name.equals("world-rain") ? 4 : 15));
    }

    private void evaluateExpressions() {
        for (Expression expression : expressions.values()) if (expression.compiled != null) for (Fixture fixture : fixtures) {
            var session = new MolangExpression.Session(queries(fixture, 0, null));
            for (double time : TIMES) {
                session.inputs(queries(fixture, time, null)); evaluatedExpressions++;
                try { expression.compiled.evaluate(session); expression.successfulSamples++; passedExpressionSamples++; }
                catch (RuntimeException e) { expression.failedSamples++; failedExpressionSamples++; expression.evaluationErrors.add(error(e)); }
            }
        }
    }

    private void product(CosmeticCatalog.Entry entry) throws Exception {
        var result = row("id", entry.id(), "name", entry.name(), "definition", entry.resource()); products.add(result);
        for (String resource : entry.availability().assets()) {
            var dependency = catalog.asset(resource);
            if (dependency != null) assetProducts.computeIfAbsent(dependency.id(), k -> new LinkedHashSet<>()).add(entry.id());
        }
        var asset = catalog.asset(entry.resource());
        if (asset == null || !definitions.containsKey(asset.id())) { result.put("runtimeStatus", "missing-definition"); return; }
        JsonObject definition = definitions.get(asset.id());
        definition.keySet().forEach(k -> productDefinitionFields.merge(k, 1, Integer::sum));
        String type = definition.has("state_machine") ? definition.getAsJsonObject("state_machine").get("name").getAsString()
                : definition.has("states") ? "companion-task-states" : "missing";
        machineTypes.merge(type, 1, Integer::sum); result.put("machineType", type);
        result.put("nativeDefinitionFields", definition.keySet().stream().filter(NATIVE_FIELDS::contains).toList());
        Set<String> expressionsUsed = new LinkedHashSet<>(resourceExpressions.getOrDefault(asset.id(), Set.of()));
        String animationResource = definition.has("animation") && definition.get("animation").isJsonPrimitive() ? definition.get("animation").getAsString() : "";
        var animationAsset = catalog.asset(animationResource);
        if (animationAsset != null) expressionsUsed.addAll(resourceExpressions.getOrDefault(animationAsset.id(), Set.of()));
        if (animationAsset != null) {
            List<Map<String, Object>> discards = new ArrayList<>();
            String prefix = animationAsset.id() + "#";
            primaryDiscards.forEach((key, channels) -> {
                if (key.startsWith(prefix) && !channels.isEmpty()) discards.add(row("clip", key.substring(prefix.length()), "channels", channels));
            });
            if (!discards.isEmpty()) result.put("referencedAnimationPrimaryLoaderDiscards", discards);
        }
        result.put("expressionIds", expressionsUsed);
        Set<String> required = new LinkedHashSet<>(), blockedExpressions = new LinkedHashSet<>(), requiredFunctions = new LinkedHashSet<>();
        for (String id : expressionsUsed) {
            Expression e = expressionsById.get(id);
            e.symbols.stream().filter(s -> !s.startsWith("temp.") && !s.startsWith("variable.")
                    && !s.equals("query.life_time") && !s.equals("query.anim_time")).forEach(required::add);
            if (e.compileError != null || !e.evaluationErrors.isEmpty()) blockedExpressions.add(id);
            if (e.functions.contains("lunar.get_light_level")) requiredFunctions.add("lunar.get_light_level");
        }
        result.put("requiredCallerInputNames", required); result.put("blockedExpressionIds", blockedExpressions);
        result.put("requiredCallerFunctions", requiredFunctions);
        if (type.equals("companion-task-states")) {
            result.put("runtimeStatus", "unsupported-companion-task-state-machine");
            result.put("declaredStates", definition.getAsJsonArray("states"));
            List<Map<String, Object>> probes = new ArrayList<>(); result.put("declaredStateTaskProbes", probes);
            for (var state : definition.getAsJsonArray("states")) {
                declaredCompanionStates++;
                probes.add(row("id", state.getAsJsonObject().get("id").getAsString(), "status", "blocked-companion-task-simulation",
                        "blockedTimes", TIMES, "expressionEvaluation", "see expressionIds", "trackEvaluation", "see animation asset clipRuntime"));
            }
            return;
        }
        GeckoStateMachine.Program program = null;
        Map<String, Animation> clips;
        try { program = GeckoStateMachine.decodeProgram(definition.toString()); }
        catch (RuntimeException e) { result.put("runtimeStatus", "definition-blocked"); result.put("error", error(e)); result.put("blockedNaturalTimes", TIMES); }
        GeckoStateMachine machine = program == null ? null : program.machine();
        try { clips = GeckoAnimationDecoder.decode(text(animationResource)); }
        catch (Exception e) { result.put("runtimeStatus", "animation-blocked"); result.put("error", error(e)); return; }
        // Decode model choices independently of failing controller predicates/builders.
        JsonObject modelDefinition = definition.deepCopy();
        JsonObject emptyMachine = new JsonObject(); emptyMachine.addProperty("name", "single"); modelDefinition.add("state_machine", emptyMachine);
        GeckoStateMachine resources = GeckoStateMachine.decode(modelDefinition.toString());
        Map<String, CosmeticModel> modelVariants = new LinkedHashMap<>();
        try { for (var choice : resources.models()) modelVariants.put(choice.resource(), GeckoModelDecoder.decode(text(choice.resource()))); }
        catch (Exception e) { result.put("runtimeStatus", "geometry-blocked"); result.put("error", error(e)); return; }
        List<Map<String, Object>> fieldNotes = new ArrayList<>(); result.put("definitionPolicyNotes", fieldNotes);
        JsonObject rawMachine = definition.getAsJsonObject("state_machine");
        List<StateDeclaration> declarations = new ArrayList<>();
        if (type.equals("single")) declarations.add(new StateDeclaration(0, "controller", 0, rawMachine, null));
        else if (type.equals("molang")) {
            int ci = 0;
            Set<String> registeredNames = new LinkedHashSet<>();
            for (var rawController : rawMachine.getAsJsonArray("controllers")) {
                JsonObject controller = rawController.getAsJsonObject();
                String name = controller.has("name") ? controller.get("name").getAsString() : "controller";
                if (!registeredNames.add(name)) fieldNotes.add(row("controllerIndex", ci, "name", name, "policy", "replaces previous same-named controller in original AnimationData"));
                if (controller.has("transition_ticks")) fieldNotes.add(row("controllerIndex", ci, "field", "transition_ticks", "policy", "not a field of original controller DTO; default_transition_ticks applies"));
                int si = 0;
                for (var rawState : controller.getAsJsonArray("states")) {
                    JsonObject state = rawState.getAsJsonObject();
                    for (String ignored : List.of("weight", "default_transition_ticks")) if (state.has(ignored))
                        fieldNotes.add(row("controllerIndex", ci, "stateIndex", si, "field", ignored, "value", state.get(ignored), "policy", "not a field of original state DTO; ignored"));
                    declarations.add(new StateDeclaration(ci, name, si++, controller, state));
                }
                ci++;
            }
            result.put("declaredControllers", ci);
        }
        if (type.equals("single")) result.put("declaredControllers", 1);
        result.put("declaredStates", declarations.size());
        List<Map<String, Object>> runs = new ArrayList<>(); result.put("naturalContextRuns", runs);
        boolean ok = true;
        if (machine != null) for (Fixture fixture : fixtures) {
            var q = queries(fixture, 0, definition);
            try {
                String modelResource = machine.modelResource(q);
                CosmeticModel model = modelVariants.get(modelResource);
                var probe = probe(model, clips, program, fixture, definition); probe.put("model", modelResource); runs.add(probe);
                if (!(boolean)probe.get("passed")) ok = false;
            } catch (Exception e) { ok = false; runs.add(row("context", fixture.name, "passed", false, "error", error(e))); }
        }
        if (machine != null) {
            result.put("effectiveControllers", machine.controllers().size());
            result.put("runtimeStatus", ok ? "executed-with-synthetic-inputs" : "runtime-blocked");
            try {
            var q = MolangExpression.Queries.preview(true, false);
            var runtime = new GeckoAnimationRuntime(modelVariants.get(machine.modelResource(q)), clips, program);
            for (double time : TIMES) runtime.advance(time * 20, q);
            result.put("minimalPreviewInputs", "passed");
            } catch (Exception e) { result.put("minimalPreviewInputs", error(e)); }
        } else result.put("minimalPreviewInputs", "definition-blocked");
        List<Map<String, Object>> stateRuns = new ArrayList<>(); result.put("isolatedStateRuns", stateRuns);
        boolean allStatesPassed = true;
        for (StateDeclaration declaration : declarations) {
            isolatedStates++;
            boolean statePassed = true;
            JsonObject isolatedDefinition = definition.deepCopy();
            if (declaration.state != null) {
                JsonObject controller = declaration.controller.deepCopy(), state = declaration.state.deepCopy();
                state.addProperty("plays_when", "1");
                JsonArray states = new JsonArray(); states.add(state); controller.add("states", states);
                JsonArray controllers = new JsonArray(); controllers.add(controller);
                isolatedDefinition.getAsJsonObject("state_machine").add("controllers", controllers);
            }
            GeckoStateMachine.Program isolatedProgram = null; String decodeError = null;
            try { isolatedProgram = GeckoStateMachine.decodeProgram(isolatedDefinition.toString()); }
            catch (RuntimeException e) { decodeError = error(e); }
            for (var choice : resources.models()) for (Fixture fixture : List.of(fixtures.get(0), fixtures.get(4))) {
                var row = row("controllerIndex", declaration.controllerIndex, "controller", declaration.name, "stateIndex", declaration.stateIndex,
                        "model", choice.resource(), "context", fixture.name);
                stateRuns.add(row);
                if (isolatedProgram == null) { row.put("passed", false); row.put("decodeError", decodeError); row.put("blockedTimes", TIMES); }
                else {
                    var state = isolatedProgram.machine().controllers().get(0).states().get(0);
                    row.put("clip", state.clip() == null ? null : state.clip().name());
                    row.put("queue", isolatedProgram.queue(state));
                    row.putAll(probe(modelVariants.get(choice.resource()), clips, isolatedProgram, fixture, definition));
                }
                if (!Boolean.TRUE.equals(row.get("passed"))) statePassed = false;
            }
            if (statePassed) isolatedStatesPassed++; else { isolatedStatesBlocked++; allStatesPassed = false; }
        }
        result.put("allDeclaredStateProbesPassed", allStatesPassed);
    }

    private record StateDeclaration(int controllerIndex, String name, int stateIndex, JsonObject controller, JsonObject state) {}

    private Map<String, Object> probe(CosmeticModel model, Map<String, Animation> clips, GeckoStateMachine.Program program,
                                      Fixture fixture, JsonObject definition) {
        Map<String, Object> result = row("context", fixture.name);
        GeckoAnimationRuntime runtime;
        try { runtime = new GeckoAnimationRuntime(model, clips, program); }
        catch (RuntimeException e) {
            initializationBlockedFrames += TIMES.length; result.put("passed", false);
            String raw = error(e), diagnostic = animationError(e, clips.values());
            result.put("initializationError", diagnostic);
            if (!raw.equals(diagnostic)) result.put("rawInitializationError", raw);
            result.put("blockedTimes", TIMES); return result;
        }
        List<Double> successes = new ArrayList<>(); List<Map<String, Object>> errors = new ArrayList<>();
        List<Map<String, Object>> frames = new ArrayList<>(); result.put("frames", frames);
        Set<String> boundaries = new LinkedHashSet<>(), ignored = new LinkedHashSet<>();
        for (double time : TIMES) {
            try {
                var frame = runtime.advance(time * 20, queries(fixture, time, definition));
                for (var pose : frame.poses().values()) {
                    for (var vector : List.of(pose.positionPixels(), pose.rotationRadians(), pose.scale())) finite(vector);
                    checkedPoses++;
                }
                successes.add(time); frameSamples++; boundaries.addAll(frame.boundaries()); ignored.addAll(frame.ignoredAnimationBones());
                frames.add(row("time", time, "controllers", frame.controllers()));
            } catch (RuntimeException e) { failedFrames++; errors.add(row("time", time, "error", error(e))); }
        }
        result.put("passed", errors.isEmpty()); result.put("successfulTimes", successes);
        if (!errors.isEmpty()) result.put("errors", errors);
        if (!boundaries.isEmpty()) result.put("boundaries", boundaries);
        if (!ignored.isEmpty()) result.put("ignoredAnimationBones", ignored);
        return result;
    }

    private void auditAllTracks() throws Exception {
        int processed = 0;
        for (var asset : assets) if (((String)asset.get("resource")).endsWith(".anim.json") && asset.containsKey("decodeStatus")) {
            Map<String, Animation> animations = GeckoAnimationDecoder.decode(text((String)asset.get("resource")));
            List<Map<String, Object>> results = new ArrayList<>(); asset.put("clipRuntime", results);
            for (var clip : animations.values()) {
                var result = row("name", clip.name(), "decoderDiagnostics", clip.unsupportedFeatures().stream().filter(x -> !x.contains("Molang evaluator required")).toList());
                result.put("primaryLoaderChannelDiscards", primaryDiscards.getOrDefault(asset.get("resource") + "#" + clip.name(), List.of()));
                results.add(result); var sampler = new GeckoAnimationSampler();
                Set<String> errors = new LinkedHashSet<>(); int passed = 0, failed = 0;
                for (Fixture fixture : List.of(fixtures.get(0), fixtures.get(4))) {
                    var session = new MolangExpression.Session(queries(fixture, 0, null));
                    for (double time : TIMES) {
                        session.inputs(queries(fixture, time, null));
                        for (var bone : clip.bones().entrySet()) {
                            Track[] tracks = {bone.getValue().rotation(), bone.getValue().position(), bone.getValue().scale()};
                            for (int channel = 0; channel < 3; channel++) if (!tracks[channel].keyframes().isEmpty()) {
                                try {
                                    sampler.validate(tracks[channel]); finite(sampler.sample(tracks[channel], time * 20, channel == 0, session).orElseThrow());
                                    passed++; trackSamples++;
                                } catch (RuntimeException e) {
                                    errors.add(animationError(e, List.of(clip))); failed++; failedTrackSamples++;
                                }
                            }
                        }
                    }
                }
                result.put("trackSamplesPassed", passed); result.put("trackSamplesFailed", failed); result.put("errors", errors);
            }
            if (++processed % 200 == 0) System.out.println("Track corpus: " + processed + " animation resources sampled.");
        }
    }

    private List<Map<String, Object>> functionInventory() {
        Set<String> names = new LinkedHashSet<>(); expressions.values().forEach(e -> names.addAll(e.functions));
        List<Map<String, Object>> result = new ArrayList<>();
        for (String name : names) {
            Set<String> ids = new LinkedHashSet<>(), resources = new LinkedHashSet<>(); Set<Integer> productIds = new LinkedHashSet<>();
            for (Expression e : expressions.values()) if (e.functions.contains(name)) { ids.add(e.id); resources.addAll(e.resources); }
            for (String resource : resources) productIds.addAll(assetProducts.getOrDefault(resource, Set.of()));
            boolean supported = true; String compileError = null;
            var helper = MolangFunctions.DEFINITIONS.get(name);
            String args = helper == null ? "" : String.join(",", java.util.Collections.nCopies(helper.arguments().size(), ".25"));
            try { MolangExpression.compile(name + "(" + args + ")"); }
            catch (UnsupportedOperationException e) { supported = false; }
            catch (IllegalArgumentException e) {
                if (helper != null) { supported = false; compileError = error(e); }
                // Known standard functions reject the empty argument list above.
            }
            long direct = expressions.values().stream().filter(e -> e.directFunctions.contains(name)).count();
            var record = row("name", name, "implemented", supported, "expressionCount", ids.size(), "directExpressionCount", direct,
                    "expressionIds", ids, "resources", resources, "productIds", productIds);
            if (compileError != null) record.put("compileError", compileError);
            result.add(record);
        }
        return result;
    }

    private static List<Map<String, Object>> primaryLoaderDiscards(JsonObject animation) {
        List<Map<String, Object>> result = new ArrayList<>();
        if (!animation.has("bones")) return result;
        for (var bone : animation.getAsJsonObject("bones").entrySet()) for (String channel : List.of("rotation", "position", "scale")) {
            JsonElement raw = bone.getValue().getAsJsonObject().get(channel);
            if (raw == null || !raw.isJsonObject()) continue;
            List<Map<String, Object>> causes = new ArrayList<>();
            for (var entry : raw.getAsJsonObject().entrySet()) {
                if (!entry.getValue().isJsonObject()) continue;
                JsonObject frame = entry.getValue().getAsJsonObject();
                if ((frame.has("pre") || frame.has("post") || frame.has("lerp_mode")) && !frame.has("vector"))
                    causes.add(row("time", entry.getKey(), "reason", "missing top-level vector; original loader does not interpret pre/post or lerp_mode"));
                if (frame.has("easing") && frame.get("easing").getAsString().equals("catmullrom"))
                    causes.add(row("time", entry.getKey(), "reason", "Catmullrom is absent from original EasingType", "easing", "catmullrom"));
            }
            if (!causes.isEmpty()) result.add(row("bone", bone.getKey(), "channel", channel, "causes", causes,
                    "primaryPolicy", "discard entire affected channel on loader exception", "portablePolicy", "explicit runtime block; no silent channel discard",
                    "evidenceRoles", List.of("lunar-keyframe-rejection", "lunar-corpus-animation-loader", "gecko-math-easing")));
        }
        return result;
    }

    private static String animationError(Throwable failure, java.util.Collection<Animation> animations) {
        String raw = error(failure);
        if (!String.valueOf(failure.getMessage()).equals("Unsupported Gecko easing: ")) return raw;
        Set<String> names = new LinkedHashSet<>();
        for (Animation clip : animations) for (var bone : clip.bones().values())
            for (Track track : List.of(bone.rotation(), bone.position(), bone.scale())) for (var frame : track.keyframes()) {
                if (frame.unsupportedJson() != null) continue;
                try { GeckoEasing.validate(frame.easing()); }
                catch (UnsupportedOperationException ignored) { names.add(frame.easing()); }
            }
        return names.isEmpty() ? raw : "UnsupportedOperationException: Unsupported Gecko easing: " + String.join(", ", names)
                + " (asset names; raw runtime diagnostic omitted the name)";
    }

    private String text(String resource) throws java.io.IOException { return new String(catalog.readAsset(resource), StandardCharsets.UTF_8); }
    private static void finite(Vec3 vector) {
        if (!Double.isFinite(vector.x()) || !Double.isFinite(vector.y()) || !Double.isFinite(vector.z())) throw new ArithmeticException("Non-finite pose/sample");
    }
    private static String error(Throwable error) {
        String message = String.valueOf(error.getMessage());
        int source = message.indexOf(" in Molang:"); if (source >= 0) message = message.substring(0, source);
        if (message.length() > 300) message = message.substring(0, 300);
        return error.getClass().getSimpleName() + ": " + message;
    }
    private static Map<String, Object> row(Object... fields) {
        Map<String, Object> row = new LinkedHashMap<>();
        for (int i = 0; i < fields.length; i += 2) row.put((String)fields[i], fields[i + 1]);
        return row;
    }
}
