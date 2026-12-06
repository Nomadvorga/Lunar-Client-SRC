package dev.lunarmodules.modules.colorsaturation;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import static dev.lunarmodules.modules.colorsaturation.GpuPipeline.*;

/** A strict GPU command recorder, never an original/native implementation. */
final class RecordingGpu implements Backend {
    record Texture(String name) implements Target {}
    record Shader(int index) implements Program {}
    record State(int serial) implements SavedState {}
    final List<String> commands = new ArrayList<>();
    final List<ProgramSpec> specs = new ArrayList<>();
    final List<TargetSpec> allocations = new ArrayList<>();
    final Map<Integer, Map<String, List<Float>>> uniforms = new HashMap<>();
    final Map<String, String> state = new LinkedHashMap<>(Map.of("target", "game-target", "program", "game-program",
            "filter", "game-filter", "viewport", "game-viewport", "blend", "game-blend"));
    private final Map<Integer, Map<String, String>> snapshots = new HashMap<>();
    int nextProgram, nextState, createdTargets, deletedTargets, createdPrograms, deletedPrograms, draws;
    int failCreateTarget = -1, failCreateProgram = -1, failDraw = -1;
    boolean failRestore, absentUniforms;
    public SavedState captureState() { commands.add("capture"); snapshots.put(++nextState, Map.copyOf(state)); return new State(nextState); }
    public void restoreState(SavedState token) {
        commands.add("restore"); state.clear(); state.putAll(snapshots.remove(((State) token).serial()));
        if (failRestore) throw new IllegalStateException("restore failed");
    }
    public Target createTarget(TargetSpec spec) {
        commands.add("create:" + spec.name());
        if (++createdTargets == failCreateTarget) throw new IllegalStateException("target failed");
        allocations.add(spec); return new Texture(spec.name() + "#" + createdTargets);
    }
    public void deleteTarget(Target target) { commands.add("delete:" + ((Texture) target).name()); deletedTargets++; }
    public Program createProgram(ProgramSpec spec, byte[] fragment, byte[] descriptor, byte[] chain) {
        commands.add("compile:" + spec.passIndex());
        if (++createdPrograms == failCreateProgram) throw new IllegalStateException("program failed");
        if (chain.length == 0 || spec.fragment() != null && fragment.length == 0) throw new AssertionError("empty shader");
        specs.add(spec); return new Shader(nextProgram++);
    }
    public void deleteProgram(Program program) { commands.add("deleteProgram:" + ((Shader) program).index()); deletedPrograms++; }
    public void prepareFullscreen(Profile profile, int width, int height, float ticks) {
        commands.add("prepare:" + profile + ":" + width + "x" + height + ":" + ticks); state.put("viewport", width + "x" + height);
    }
    public void bindTarget(Target target) { String name = ((Texture) target).name(); commands.add("target:" + name); state.put("target", name); }
    public void useProgram(Program program) { commands.add("program:" + ((Shader) program).index()); state.put("program", program.toString()); }
    public void blendAddOneZero() { commands.add("blend:ADD:ONE:ZERO"); state.put("blend", "overwrite"); }
    public void bindSampler(int unit, String name, Target target, Filter filter) {
        commands.add("sampler:" + unit + ":" + name + ":" + ((Texture) target).name() + ":" + filter); state.put("filter", filter.toString());
    }
    public boolean uniform(Program program, String block, String name, List<Float> values) {
        commands.add("uniform:" + ((Shader) program).index() + ":" + block + ":" + name + ":" + values);
        if (absentUniforms) return false;
        uniforms.computeIfAbsent(((Shader) program).index(), ignored -> new HashMap<>()).put(block + ":" + name, List.copyOf(values));
        return true;
    }
    public void drawFullscreen(String vertex, int width, int height) {
        commands.add("draw:" + vertex); if (++draws == failDraw) throw new IllegalStateException("draw failed");
    }
    static Assets assets() {
        // The durable module evidence is intentionally sufficient in a source-only archive.
        Path local = Path.of("evidence", "resources");
        if (!Files.isDirectory(local)) throw new AssertionError("Run tests from this module directory");
        return path -> Files.readAllBytes(local.resolve(path));
    }
    static Frame frame(Profile profile, int width, int height, long generation) {
        return new Frame(profile, generation, width, height, width, height,
                new Texture("main"), new Texture("nativePrevious"), .375f);
    }
    static void check(boolean condition, String reason) { if (!condition) throw new AssertionError(reason); }
    static void near(float actual, float expected) { check(Math.abs(actual - expected) < 0.000002f, "expected " + expected + ", got " + actual); }
    static void failure(Throwing action, Class<? extends Throwable> type) {
        try { action.run(); } catch (Throwable e) { if (type.isInstance(e)) return; throw new AssertionError(e); }
        throw new AssertionError("Expected " + type.getSimpleName());
    }
    interface Throwing { void run() throws Exception; }
    static void verifyAssets(List<Pass> passes) throws IOException {
        for (Pass p : passes) {
            p.program().chain().read(assets());
            if (p.program().fragment() != null) p.program().fragment().read(assets());
            if (p.program().descriptor() != null) p.program().descriptor().read(assets());
        }
        String graph = new String(passes.get(0).program().chain().read(assets()), java.nio.charset.StandardCharsets.UTF_8);
        var outputs = Pattern.compile("\"(?:outtarget|output)\"\\s*:\\s*\"([^\"]+)\"").matcher(graph);
        int passIndex = 0;
        while (outputs.find()) {
            check(passIndex < passes.size() && outputs.group(1).equals(passes.get(passIndex).output()), "original asset output order at pass " + passIndex);
            passIndex++;
        }
        check(passIndex == passes.size(), "original asset pass count");
    }
    static void verifyPipeline(List<Pass> passes, Profile profile, boolean history) throws Exception {
        verifyAssets(passes);
        RecordingGpu gpu = new RecordingGpu(); Map<String, String> before = Map.copyOf(gpu.state);
        GpuPipeline pipeline = new GpuPipeline(gpu, assets());
        pipeline.render(frame(profile, 853, 481, 0), passes, List.of(), history);
        check(gpu.draws == passes.size(), "every source pass drawn");
        check(gpu.state.equals(before), "render state restored");
        check(gpu.commands.get(0).equals("capture") && gpu.commands.get(gpu.commands.size() - 1).equals("restore"), "capture brackets all commands");
        check(gpu.allocations.stream().allMatch(t -> t.width() == 853 && t.height() == 481), "full odd viewport, no downsampling");
        List<String> actualTargets = gpu.commands.stream().filter(c -> c.startsWith("target:")).toList();
        for (int i = 0; i < passes.size(); i++) {
            String expected = switch (passes.get(i).output()) { case "minecraft:main" -> "main"; case "minecraft:previous" -> "nativePrevious"; default -> passes.get(i).output() + "#"; };
            check(actualTargets.get(i).substring(7).startsWith(expected), "pass output order " + i);
        }
        int creates = gpu.createdTargets, programs = gpu.createdPrograms;
        pipeline.render(frame(profile, 853, 481, 0), passes, List.of(), history);
        check(gpu.createdTargets == creates && gpu.createdPrograms == programs, "reuse stable resources/history");
        pipeline.render(frame(profile, 1279, 719, 0), passes, List.of(), history);
        check(gpu.deletedTargets == creates && gpu.createdPrograms == programs, "resize targets only");
        pipeline.render(frame(profile, 1279, 719, 1), passes, List.of(), history);
        check(gpu.createdPrograms == programs * 2, "resource generation recompiles");
        pipeline.close(); int deletions = gpu.deletedTargets + gpu.deletedPrograms;
        pipeline.close(); check(deletions == gpu.deletedTargets + gpu.deletedPrograms, "idempotent cleanup");
        check(gpu.createdTargets == gpu.deletedTargets && gpu.createdPrograms == gpu.deletedPrograms, "all owned objects disposed");
        check(gpu.commands.stream().noneMatch(c -> c.startsWith("delete:nativePrevious") || c.equals("delete:main")), "external targets never deleted");
        check(gpu.state.equals(before), "resize/reload/disposal restored state");
        RecordingGpu doubleFailure = new RecordingGpu(); doubleFailure.failDraw = 1; doubleFailure.failRestore = true;
        GpuPipeline doublyBroken = new GpuPipeline(doubleFailure, assets());
        try {
            doublyBroken.render(frame(profile, 20, 10, 0), passes, List.of(), history);
            throw new AssertionError("expected draw+restore failure");
        } catch (IllegalStateException expected) {
            check(expected.getMessage().equals("draw failed") && expected.getSuppressed().length == 1
                    && expected.getSuppressed()[0].getMessage().equals("restore failed"), "restoration failure does not hide draw failure");
        }
        for (int fault = 0; fault < 3; fault++) {
            RecordingGpu broken = new RecordingGpu();
            if (fault == 0) broken.failCreateTarget = 1;
            if (fault == 1) broken.failCreateProgram = 2;
            if (fault == 2) broken.failDraw = 1;
            GpuPipeline failing = new GpuPipeline(broken, assets());
            failure(() -> failing.render(frame(profile, 853, 481, 0), passes, List.of(), history), IllegalStateException.class);
            check(!failing.ready() && broken.state.equals(before), "failed render invalidates and restores " + fault);
            check(broken.deletedTargets == broken.allocations.size(), "failed target cleanup " + fault);
            check(broken.deletedPrograms == broken.specs.size(), "failed program cleanup " + fault);
            broken.failCreateTarget = broken.failCreateProgram = broken.failDraw = -1;
            failing.render(frame(profile, 853, 481, 0), passes, List.of(), history);
            check(failing.ready() && broken.state.equals(before), "explicit retry after failure " + fault);
            failing.close(); check(broken.deletedTargets == broken.allocations.size()
                    && broken.deletedPrograms == broken.specs.size(), "retry objects also disposed " + fault);
        }
        RecordingGpu broken = new RecordingGpu(); GpuPipeline corrupt = new GpuPipeline(broken, ignored -> new byte[]{0});
        failure(() -> corrupt.render(frame(profile, 20, 10, 0), passes, List.of(), history), IOException.class);
        check(!corrupt.ready() && broken.createdPrograms == 0 && broken.createdTargets == broken.deletedTargets, "wrong assets fail closed before compilation");
        broken = new RecordingGpu(); broken.absentUniforms = true;
        GpuPipeline absent = new GpuPipeline(broken, assets()); absent.render(frame(profile, 20, 10, 0), passes, List.of(), history); absent.close();
        check(broken.uniforms.isEmpty(), "optimized-out uniforms tolerated");
        if (history && GpuPipeline.modern(profile)) {
            RecordingGpu missing = new RecordingGpu(); GpuPipeline unsupported = new GpuPipeline(missing, assets());
            Frame f = new Frame(profile, 0, 20, 10, 20, 10, new Texture("main"), null, 0);
            failure(() -> unsupported.render(f, passes, List.of(), true), UnsupportedOperationException.class);
            check(missing.commands.isEmpty(), "missing native history fails before mutation");
        }
    }
    static void verifyVersionSwitch(List<Pass> legacy, List<Pass> modern, boolean history) throws Exception {
        RecordingGpu gpu = new RecordingGpu(); GpuPipeline p = new GpuPipeline(gpu, assets());
        p.prepare(frame(Profile.LEGACY, 101, 57, 0), legacy, history);
        check(gpu.draws == 0 && gpu.createdPrograms == legacy.size(), "load creates before drawing");
        p.render(frame(Profile.POST_1_21_6, 101, 57, 0), modern, List.of(Uniform.of("Probe", .25f)), history);
        check(gpu.deletedPrograms == legacy.size() && gpu.createdPrograms == legacy.size() + modern.size(), "profile change invalidates old programs");
        check(gpu.specs.get(legacy.size()).uniformBlock().equals("LunarFragmentUniforms"), "native std140 uniform identity");
        check(gpu.uniforms.get(legacy.size()).get("LunarFragmentUniforms:Probe").equals(List.of(.25f)), "typed effect uniform uses correct block");
        p.close();
        RecordingGpu extents = new RecordingGpu(); GpuPipeline sized = new GpuPipeline(extents, assets());
        sized.render(new Frame(Profile.LEGACY, 0, 101, 57, 128, 64, new Texture("main"), null, .25f),legacy,List.of(),history);
        check(extents.uniforms.get(0).get(":InSize").equals(List.of(128f,64f)), "main native texture extent retained");
        check(extents.uniforms.get(1).get(":InSize").equals(List.of(101f,57f)), "swap uses its own full-sized texture extent");
        check(extents.commands.stream().anyMatch(c -> c.equals("prepare:LEGACY:101x57:0.25")), "partial ticks and odd viewport reach native setup unchanged");
        sized.close();
    }
}
