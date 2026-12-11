package dev.renderhud.cosmetics.model;

import dev.renderhud.cosmetics.model.CosmeticModel.Vec3;

import java.util.List;
import java.util.Map;

/** Focused independent math/timing expectations for the recovered portable runtime. */
public final class MolangRuntimeCheck {
    private static int assertions;
    public static void main(String[] args) {
        expressions(); helpers(); sampling(); controllers(); queues(); boundaries();
        System.out.println("MolangRuntimeCheck passed: " + assertions + " assertions (pure runtime; no original classes executed)");
    }
    private static void expressions() {
        var q = MolangExpression.Queries.of(Map.of("q.life_time", 1.25, "query.is_in_gui", 1));
        close(eval("24+math.cos(90+q.life_time*100)*5", q), 24 + Math.cos(215.0/180*Math.PI)*5);
        close(eval("math.clamp(math.cos(q.life_time*200)*-1,0,1)", q), -Math.cos(250.0/180*Math.PI));
        close(eval("query.life_time + q.life_time", q), 2.5);
        close(eval("1 + 2 * 3 ^ 2", q), 19);
        close(eval("2 ^ 3 ^ 2", q), 64); // Embedded parser is left associative.
        close(eval("-2 ^ 2", q), 4);
        close(eval("5 / 0", q), 5); // Embedded divisor fallback.
        close(eval("1 == 1.000001", q), 1);
        close(eval("1 != 1.01", q), 1);
        close(eval("!q.is_in_gui", q), 0);
        close(eval("0 && q.missing", q), 0);
        close(eval("2 || q.missing", q), 1);
        close(eval("return q.is_in_gui ? 2 : q.missing;", q), 2);
        close(eval("0 ? q.missing", q), 0);
        var compiled = MolangExpression.compile("math.clamp(math.cos(q.life_time*200),0,1)");
        check(compiled.queries().equals(java.util.Set.of("query.life_time")), "query dependency metadata");
        check(compiled.functions().equals(java.util.Set.of("math.cos", "math.clamp")), "function dependency metadata");
        expect(UnsupportedOperationException.class, () -> eval("q.missing", q));
        expect(IllegalArgumentException.class, () -> MolangExpression.compile("lunar.movewave(0,1)"));
        expect(IllegalArgumentException.class, () -> MolangExpression.compile("1 garbage"));
        expect(IllegalArgumentException.class, () -> MolangExpression.compile("q.life_time=0"));
        expect(ArithmeticException.class, () -> eval("0 % 0", q));
        close(eval("t.x=3; temp.y=math.pow(t.x,2); return temp.y+math.abs(-2);", q), 11);
        close(eval("option.missing ?? 5", q), 5);
        close(eval("math.clamp((option.size ?? 5)/5,0,2)", q), 1);
        close(eval("q.is_in_gui ?? q.missing", q), 1);
        close(eval("q.is_in_gui ? { t.x=2; return t.x*3; } : 4", q), 6);
        close(eval("math.asin(2)", q), 0);
        close(eval("math.asin(1)", q), Math.PI/2);
        close(eval("math.atan(1)", q), Math.PI/4);
        close(eval("math.mod(-5,3)", q), -2);
        close(eval("math.max(math.min(3,2),1)", q), 2);
        close(eval("math.floor(-1.2)+math.ceil(1.2)+math.round(-1.5)+math.trunc(-1.2)", q), -2);
        close(eval("math.lerp(2,4,1.5)", q), 5);
        close(eval("math.lerprotate(170,-170,.5)", q), 180);
        close(eval("math.random(2,4,42)", q), new java.util.Random(42).nextDouble()*2+2);
        close(eval("math.random_integer(2,4,42)", q), new java.util.Random(42).nextInt()*2.0+2);
        var session = new MolangExpression.Session(q);
        close(eval("v.x=v.x+1; return v.x;", session), 1);
        close(eval("variable.x=variable.x+1; return variable.x;", session), 2);
        close(eval("t.x=7; return t.x;", session), 7);
        close(eval("temp.x", session), 7);
        session.clear(); close(eval("v.x", session), 0);
        close(eval("v.x ?? 12", session), 12);
        close(eval("v.x=0; return v.x ?? 12;", session), 0);
        expect(UnsupportedOperationException.class, () -> eval("v.x=1;", q));
        close(eval("c.speed+context.speed+o.size+option.size", MolangExpression.Queries.of(Map.of("c.speed", 2, "o.size", 3))), 10);
        var lights = MolangExpression.Queries.of(Map.of(), (first, second) -> (first ? 4 : 0) + (second ? 8 : 0));
        close(eval("lunar.get_light_level(-2,0)", lights), 4);
        close(eval("lunar.get_light_level(0,3)", lights), 8);
        close(eval("lunar.get_light_level(1,1)", new MolangExpression.Session(lights)), 12);
        expect(UnsupportedOperationException.class, () -> eval("lunar.get_light_level(1,0)", q));
        expect(IllegalArgumentException.class, () -> MolangExpression.compile("lunar.get_light_level(1)"));
    }
    private static void helpers() {
        var q = new MolangExpression.Session(MolangExpression.Queries.of(Map.of("q.life_time", 1.25,
                "c.distance_moved", 0, "c.normalized_ground_speed", .5, "c.movement_speed_smoothed", 0,
                "q.is_swimming", 1, "q.y_velocity", 4, "q.ground_speed_smoothed", 2)));
        close(eval("lunar.sigmoid(0,10,2)", q), 0);
        close(eval("lunar.sigmoid(2,10,2)", q), 6);
        close(eval("lunar.sigmoid(-2,10,2)", q), -6);
        close(eval("lunar.sigmoid(2,10,2,q.missing)", q), 6); // Surplus expressions are never evaluated.
        close(eval("lunar.movewave(2,3,0)", q), 30);
        close(eval("lunar.movewave_cos(2,3,0)", q), 1.5);
        close(eval("lunar.movewave_sin(2,3,90)", q), 1.5);
        close(eval("lunar.interval(1,.5)", q), 1);
        q.inputs(MolangExpression.Queries.of(Map.of("q.life_time", 1.5)));
        close(eval("lunar.interval(1,.5)", q), 0);
        close(eval("lunar.smoothmin(0,0,2)", q), -.5);
        close(eval("v.h", q), .5); // Function body uses the caller's persistent variable state.
        close(eval("lunar.smoothclamp(5,0,10,1)", q), 5); // Nested calls restore the outer argument scope.
        close(eval("lunar.smoothmin(lunar.smoothmin(0,0,2),0,2)", q), -.78125);
        close(eval("lunar.highfalloff(4,4,2)", q), 1);
        close(eval("lunar.highfalloff(5,4,2)", q), Math.exp(-2));
        close(eval("lunar.random_integer(3,3)", q), 3);
        close(eval("lunar.easeincirc(0)", q), 0); // Resource's EaseInCirc is intentionally identical to EaseOutCirc.
        close(eval("lunar.easeincirc(.5)", q), Math.sqrt(.75));
        close(eval("lunar.easeinoutbounce(0)", q), .5); // Preserve resource endpoints, even when surprising.
        close(eval("lunar.easeinoutbounce(1)", q), 1.5);
        close(eval("lunar.easeoutbounce(.5)", q), .765625);
        close(eval("lunar.easeinquad(.25)+lunar.easeoutquad(.25)", q), .5);
        close(eval("lunar.easeinoutsine(.5)", q), .5);
        close(eval("lunar.easeoutback(1)", q), 1);
        close(eval("t.overshoot", q), 1.70158);
        close(eval("math.exp(0)+math.sqrt(9)", q), 4);
        expect(UnsupportedOperationException.class, () -> eval("lunar.movewave(1,2,3)", MolangExpression.Queries.of(Map.of())));
        expect(IllegalArgumentException.class, () -> MolangExpression.compile("lunar.set_tick_step_value(1)"));
        expect(IllegalArgumentException.class, () -> MolangExpression.compile("lunar.linear_wave(1,2)"));
        expect(UnsupportedOperationException.class, () -> MolangExpression.compile("a.progress"));
        var compiled = MolangExpression.compile("lunar.speed_vibration(3)+lunar.smoothclamp(1,0,2,1)");
        check(compiled.queries().contains("context.movement_speed_smoothed"), "helper's hidden caller input is exposed");
        check(compiled.queries().stream().noneMatch(n -> n.startsWith("argument.")), "function locals are not caller inputs");
        check(compiled.functions().contains("math.random"), "transitive nondeterminism is exposed");
        for (var entry : MolangFunctions.DEFINITIONS.entrySet()) {
            if (entry.getKey().equals("lunar.set_tick_step_value") || entry.getKey().equals("lunar.linear_wave")) continue;
            String arguments = String.join(",", java.util.Collections.nCopies(entry.getValue().arguments().size(), ".25"));
            var inputs = new MolangExpression.Session(MolangExpression.Queries.of(Map.of("q.life_time", 1,
                    "q.is_swimming", 1, "q.y_velocity", 4, "q.ground_speed_smoothed", 2,
                    "c.distance_moved", 2, "c.normalized_ground_speed", .5, "c.movement_speed_smoothed", 0)));
            check(Double.isFinite(eval(entry.getKey() + "(" + arguments + ")", inputs)), entry.getKey());
        }
    }
    private static void sampling() {
        var clip = GeckoAnimationDecoder.decode("""
                {"animations":{"test":{"bones":{"root":{
                  "rotation":{"0":["q.life_time*90",20,30],"1":["q.life_time*180",40,60]},
                  "position":{"0":[0,0,0],"1":{"vector":[20,0,0],"easing":"easeInOutSine"}}
                }}}}}
                """).get("test");
        var sampler = new GeckoAnimationSampler();
        var q = MolangExpression.Queries.of(Map.of("q.life_time", 2));
        var r = sampler.sample(clip.bones().get("root").rotation(), 10, true, q).orElseThrow();
        vector(r, -1.5 * Math.PI, Math.toRadians(-30), Math.toRadians(45));
        close(sampler.sample(clip.bones().get("root").position(), 5, false, q).orElseThrow().x(),
                (float)(20 * (1 - Math.cos((float)(Math.PI/4))) / 2));
        var target = sampler.transitionTarget(clip.bones().get("root").rotation(), 5, true, q).orElseThrow();
        vector(target, -Math.PI, Math.toRadians(-20), Math.toRadians(30));
        check(sampler.sample(new GeckoAnimationDecoder.Track(List.of()), 0, false, q).isEmpty(), "absent channel remains absent");
        close(GeckoEasing.ease("step", .6, List.of()), .5);
        close(GeckoEasing.ease("step", .5, List.of()), 0); // Embedded last-border lookup uses the preceding bin.
        close(GeckoEasing.ease("step", 1.0 / 3, List.of(3.0)), 1.0 / 3);
        close(GeckoEasing.ease("step", 2.0 / 3, List.of(3.0)), 1.0 / 3);
        close(GeckoEasing.ease("easeInOutSine", .25, List.of()), (1 - Math.cos((float)(Math.PI/4))) / 2);
    }
    private static void queues() {
        var clips = GeckoAnimationDecoder.decode("""
                {"animations":{
                  "start":{"animation_length":1,"bones":{"root":{"position":[50,0,0]}}},
                  "loop":{"animation_length":2,"bones":{"root":{"position":{"0":[0,0,0],"5":[100,0,0]}}}}
                }}
                """);
        var program = GeckoStateMachine.decodeProgram("""
                {"model":"test:model.geo.json","state_machine":{"name":"single","transition_tick_length":8,
                 "anim":[{"name":"start"},{"name":"loop","loop":true}]}}
                """);
        var state = program.machine().controllers().get(0).states().get(0);
        check(program.queue(state).stream().map(GeckoStateMachine.Clip::name).toList().equals(List.of("start","loop")), "full ordered queue retained");
        var runtime = new GeckoAnimationRuntime(model(), clips, program);
        var q = MolangExpression.Queries.of(Map.of());
        runtime.advance(0, q); runtime.advance(1, q);
        close(runtime.advance(20, q).poses().get("root").positionPixels().x(), 50);
        var completion = runtime.advance(21, q);
        check(completion.controllers().get(0).animation().equals("loop"), "completion selects next clip");
        check(completion.controllers().get(0).phase() == GeckoAnimationRuntime.Phase.TRANSITIONING, "completion marks transitioning");
        close(completion.poses().get("root").positionPixels().x(), 20); // Next clip at the old 20-tick clock.
        close(runtime.advance(22, q).poses().get("root").positionPixels().x(), 20);
        close(runtime.advance(24, q).poses().get("root").positionPixels().x(), 15);
        close(runtime.advance(30, q).poses().get("root").positionPixels().x(), 0);
        close(runtime.advance(40, q).poses().get("root").positionPixels().x(), 10);
        close(runtime.advance(70, q).controllers().get(0).animationTick(), 0);
        runtime.reset(); runtime.advance(0, q);
        check(runtime.advance(1, q).controllers().get(0).animation().equals("start"), "reset restores queue start");
        expect(IllegalArgumentException.class, () -> new GeckoAnimationRuntime(model(), Map.of("start", clips.get("start")), program));
    }
    private static void controllers() {
        var model = model();
        var clips = GeckoAnimationDecoder.decode("""
                {"animations":{
                 "a":{"animation_length":2,"bones":{
                   "root":{"rotation":[10,0,0],"position":{"0":[0,0,0],"1":[20,0,0]}},
                   "clock":{"position":["q.life_time","q.anim_time",0]}}},
                 "b":{"bones":{"root":{"rotation":[30,0,0],"position":[40,0,0]}}}
                }}
                """);
        var machine = machine("""
                {"name":"molang","controllers":[{"name":"main","default_transition_ticks":8,"states":[
                  {"anim":"b","plays_when":"q.is_in_gui","transition_easing":"easeInOutSine"},
                  {"anim":"a","plays_when":"1"}]}]}
                """);
        var runtime = new GeckoAnimationRuntime(model, clips, machine);
        var world = MolangExpression.Queries.preview(false, false);
        var gui = MolangExpression.Queries.preview(true, false);
        var initial = runtime.advance(100, world);
        check(initial.controllers().get(0).phase() == GeckoAnimationRuntime.Phase.TRANSITIONING, "first frame transitions");
        close(initial.poses().get("root").rotationRadians().x(), Math.toRadians(-10));
        var running = runtime.advance(100.5, world);
        check(running.controllers().get(0).phase() == GeckoAnimationRuntime.Phase.RUNNING, "initializingModel ends initial transition");
        close(running.controllers().get(0).animationTick(), 0);
        vector(running.poses().get("clock").positionPixels(), 5.025, 0, 0);
        close(runtime.advance(110.5, world).poses().get("root").positionPixels().x(), 10);
        runtime.advance(141, world); // Clip length 40, overshoot .5 must be discarded.
        var loop = runtime.advance(141, world);
        close(loop.controllers().get(0).animationTick(), 0);
        vector(loop.poses().get("clock").positionPixels(), 7.05, 0, 0);
        check(loop == runtime.advance(141, gui), "same-tick guard across render passes");
        runtime.advance(150, gui);
        var quarter = runtime.advance(152, gui);
        double ease = (1 - Math.cos((float)(Math.PI/4))) / 2;
        close(quarter.poses().get("root").positionPixels().x(), (float)(40 * ease));
        close(quarter.poses().get("root").rotationRadians().x(), Math.toRadians(-20 - 20 * ease));
        var complete = runtime.advance(158, gui);
        close(complete.controllers().get(0).animationTick(), 0);
        close(complete.poses().get("root").positionPixels().x(), 40);
        var transformed = complete.transform(model.bones().get("root")).position(Vec3.ZERO);
        vector(transformed, -2.5, 0, 0);
        check(complete.normalTransform(model.bones().get("root")) != null, "animated normals supplied");
        expect(IllegalArgumentException.class, () -> runtime.advance(157, gui));
        runtime.advance(160, world);
        close(runtime.advance(162, world).poses().get("root").positionPixels().x(), 30);
        runtime.advance(163, gui); // Capture the visible in-flight pose, not the old transition's start.
        close(runtime.advance(165, gui).poses().get("root").positionPixels().x(), (float)(30 + 10 * ease));
        runtime.reset(); close(runtime.advance(0, world).lifeTick(), 0);
        check(machine.controllers().get(0).select(MolangExpression.Queries.of(Map.of("q.is_in_gui", 2))).orElseThrow().clip().name().equals("a"),
                "state selection requires exactly 1");
        var nonloop = new GeckoAnimationRuntime(model, clips, machine("""
                {"name":"single","anim":{"name":"a","loop":false}}
                """));
        nonloop.advance(0, world); nonloop.advance(1, world);
        check(nonloop.advance(41, world).controllers().get(0).phase() == GeckoAnimationRuntime.Phase.STOPPED, "explicit nonloop stops at length");
        var stop = new GeckoAnimationRuntime(model, clips, machine("""
                {"name":"molang","controllers":[{"name":"conditional","states":[{"anim":"b","plays_when":"q.is_in_gui"}]}]}
                """));
        stop.advance(0, gui); stop.advance(1, gui);
        var stopped = stop.advance(2, world);
        check(stopped.controllers().get(0).phase() == GeckoAnimationRuntime.Phase.STOPPED, "no matching state returns STOP");
        close(stopped.poses().get("root").positionPixels().x(), 40);
        close(stop.advance(2.5, world).poses().get("root").positionPixels().x(), 20);
        var resetPose = stop.advance(3, world).poses().get("root");
        close(resetPose.positionPixels().x(), 0);
        close(resetPose.rotationRadians().x(), Math.toRadians(-10));
        var resumed = stop.advance(4, gui);
        check(resumed.controllers().get(0).phase() == GeckoAnimationRuntime.Phase.RUNNING, "same builder resumes after predicate STOP");
        close(resumed.poses().get("root").positionPixels().x(), 40);
        var fallback = GeckoStateMachine.decode("""
                {"model":{"first.geo.json":"0","second.geo.json":"2"},"state_machine":{"name":"single","anim":"a"}}
                """);
        check(fallback.modelResource(gui).equals("first.geo.json"), "resource exact-1 selection falls back to first entry");
        var duplicate = machine("""
                {"name":"molang","controllers":[
                  {"name":"same","states":[{"anim":"a","plays_when":"1"}]},
                  {"name":"other","states":[{"anim":"a","plays_when":"1"}]},
                  {"name":"same","states":[{"anim":"b","plays_when":"1"}]}]}
                """);
        check(duplicate.controllers().size() == 2 && duplicate.controllers().get(0).name().equals("same")
                && duplicate.controllers().get(0).states().get(0).clip().name().equals("b"),
                "same-named controller replaces prior registration without changing order");
        var scriptClips = GeckoAnimationDecoder.decode("""
                {"animations":{"a":{"loop":true,"bones":{"root":{"position":[
                  "v.count=(v.count??0)+1; return v.count;", "v.count", 0]}}}}}
                """);
        var scripted = new GeckoAnimationRuntime(model, scriptClips, machine("{\"name\":\"single\",\"anim\":\"a\"}"));
        scripted.advance(0, world);
        double first = scripted.advance(1, world).poses().get("root").positionPixels().x();
        double next = scripted.advance(2, world).poses().get("root").positionPixels().x();
        check(next > first, "runtime retains script variables between observed frames");
        scripted.reset(); scripted.advance(0, world);
        close(scripted.advance(1, world).poses().get("root").positionPixels().x(), first);
        var originalCoercion = GeckoAnimationDecoder.decode("""
                {"animations":{"a":{"animation_length":1,"loop":"hold_on_last_frame","override_previous_animation":true,
                "bones":{"root":{"position":[1,0,0]}}}}}
                """);
        var coercion = new GeckoAnimationRuntime(model, originalCoercion, machine("{\"name\":\"single\",\"anim\":{\"name\":\"a\"}}"));
        check(!coercion.advance(0, world).boundaries().isEmpty(), "original coercion and ignored override are disclosed");
        coercion.advance(1, world);
        check(coercion.advance(21, world).controllers().get(0).phase() == GeckoAnimationRuntime.Phase.STOPPED,
                "original Gson boolean conversion of hold_on_last_frame is false");
        var lightClips = GeckoAnimationDecoder.decode("""
                {"animations":{"a":{"bones":{"root":{"position":["lunar.get_light_level(-1,0)",0,0]}}}}}
                """);
        var lightRuntime = new GeckoAnimationRuntime(model, lightClips, machine("{\"name\":\"single\",\"anim\":\"a\"}"));
        var lightInputs = MolangExpression.Queries.of(Map.of(), (flagA, flagB) -> flagA && !flagB ? 7 : -1);
        lightRuntime.advance(0, lightInputs);
        close(lightRuntime.advance(1, lightInputs).poses().get("root").positionPixels().x(), 7);
    }
    private static void boundaries() {
        expect(UnsupportedOperationException.class, () -> machine("{\"name\":\"other\"}"));
        expect(UnsupportedOperationException.class, () -> machine("{\"name\":\"single\",\"anim\":[{\"name\":\"a\"},{\"name\":\"b\"}]}"));
        var spline = GeckoAnimationDecoder.decode("""
                {"animations":{"a":{"bones":{"root":{"position":{"0":{"pre":{"vector":[0,0,0]},"post":{"vector":[1,0,0]}}}}}}}}
                """);
        expect(UnsupportedOperationException.class, () -> new GeckoAnimationRuntime(model(), spline, machine("{\"name\":\"single\",\"anim\":\"a\"}")));
    }
    private static CosmeticModel model() {
        return GeckoModelDecoder.decode("""
                {"minecraft:geometry":[{"description":{"identifier":"test","texture_width":16,"texture_height":16},
                "bones":[{"name":"root","rotation":[10,0,0]},{"name":"clock"}]}]}
                """);
    }
    private static GeckoStateMachine machine(String value) {
        return GeckoStateMachine.decode("{\"model\":\"test:model.geo.json\",\"state_machine\":" + value + "}");
    }
    private static double eval(String value, MolangExpression.Queries q) { return MolangExpression.compile(value).evaluate(q); }
    private static void vector(Vec3 value, double x, double y, double z) { close(value.x(), x); close(value.y(), y); close(value.z(), z); }
    private static void close(double actual, double expected) { check(Math.abs(actual - expected) < 2e-6, actual + " != " + expected); }
    private static void check(boolean value, String label) { assertions++; if (!value) throw new AssertionError(label); }
    private static void expect(Class<? extends Throwable> type, Runnable action) {
        assertions++; try { action.run(); } catch (Throwable ex) { if (type.isInstance(ex)) return; throw new AssertionError(ex); }
        throw new AssertionError("Expected " + type.getSimpleName());
    }
}
