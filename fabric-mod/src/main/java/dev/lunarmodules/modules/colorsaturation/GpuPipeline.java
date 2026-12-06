package dev.lunarmodules.modules.colorsaturation;

import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HexFormat;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/** GPU primitives only. Pass graphs, bindings, dimensions and lifetime stay here. */
public final class GpuPipeline implements AutoCloseable {
    public enum Profile { LEGACY, CORE, POST_1_21_2, POST_1_21_5, POST_1_21_6, POST_1_21_9 }
    public enum Filter {
        NATIVE_DEFAULT, LINEAR,
        /** Original legacy/core pass flag; exact native consumption is an explicit adapter boundary. */
        NATIVE_USE_LINEAR_FILTER
    }
    public interface Target {}
    public interface Program {}
    public interface SavedState {}
    public interface Assets { byte[] read(String bundledPath) throws IOException; }
    public record Asset(String path, String sha256) {
        public byte[] read(Assets assets) throws IOException {
            byte[] bytes = Objects.requireNonNull(assets.read(path), "Missing " + path);
            try {
                String actual = HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(bytes));
                if (!actual.equals(sha256)) throw new IOException("Shader asset hash mismatch: " + path);
            } catch (NoSuchAlgorithmException impossible) { throw new AssertionError(impossible); }
            return bytes;
        }
    }
    public record ProgramSpec(String identity, String vertexIdentity, Asset fragment,
                              Asset descriptor, Asset chain, String uniformBlock, int passIndex) {}
    public record TargetSpec(String name, int width, int height) {}
    public record Binding(String sampler, String target, Filter filter) {}
    public record Uniform(String name, List<Float> values) {
        public Uniform { values = List.copyOf(values); }
        public static Uniform of(String name, float... values) {
            List<Float> result = new ArrayList<>();
            for (float value : values) result.add(value);
            return new Uniform(name, result);
        }
    }
    public record Pass(ProgramSpec program, String output, List<Binding> inputs, List<Uniform> uniforms) {
        public Pass { inputs = List.copyOf(inputs); uniforms = List.copyOf(uniforms); }
    }
    /** Texture extents can differ from viewport extents; adapters must supply both. */
    public record Frame(Profile profile, long resourceGeneration, int width, int height,
                        int textureWidth, int textureHeight, Target main, Target previous,
                        float partialTicks) {
        public Frame {
            Objects.requireNonNull(profile); Objects.requireNonNull(main);
            if (width <= 0 || height <= 0 || textureWidth <= 0 || textureHeight <= 0)
                throw new IllegalArgumentException("Positive framebuffer and texture extents required");
        }
    }
    public interface Backend {
        SavedState captureState();
        void restoreState(SavedState state);
        /** Native post-chain allocation/initial-clear/format/depth policy; absent in original closure. */
        Target createTarget(TargetSpec spec);
        void deleteTarget(Target target);
        Program createProgram(ProgramSpec spec, byte[] fragment, byte[] descriptor, byte[] chain);
        void deleteProgram(Program program);
        /** Exact version-native full-screen setup, including projection/viewport/raster policy. */
        void prepareFullscreen(Profile profile, int width, int height, float partialTicks);
        void bindTarget(Target target);
        void useProgram(Program program);
        void blendAddOneZero();
        /** null uniform means the external native program descriptor must resolve its primary sampler. */
        void bindSampler(int unit, String uniform, Target input, Filter filter);
        /** Return false for a uniform actually absent/optimized out, as bridge$getShaderUniform does. */
        boolean uniform(Program program, String block, String name, List<Float> values);
        void drawFullscreen(String vertexIdentity, int width, int height);
    }

    private final Backend backend;
    private final Assets assets;
    private final List<Program> programs = new ArrayList<>();
    private Target swap, previous;
    private Frame allocated;
    private List<Pass> graph = List.of();
    private final Map<String, Integer> uniformHandleCounts = new HashMap<>();

    public GpuPipeline(Backend backend, Assets assets) {
        this.backend = Objects.requireNonNull(backend); this.assets = Objects.requireNonNull(assets);
    }
    public boolean ready() { return allocated != null; }
    /** Called by the original load callback, before any full-screen drawing. */
    public void prepare(Frame frame, List<Pass> passes, boolean history) throws IOException {
        if (history && modern(frame.profile()) && frame.previous() == null)
            throw new UnsupportedOperationException("Native minecraft:previous render target is required by this asset");
        SavedState state = backend.captureState(); Throwable failure = null;
        try {
            ensure(frame, passes, history);
            for (int i = 0; i < graph.size(); i++) {
                Pass p = graph.get(i); Program program = programs.get(i);
                for (Uniform u : p.uniforms()) backend.uniform(program, p.program().uniformBlock(), u.name(), u.values());
            }
        } catch (IOException | RuntimeException | Error e) {
            failure = e; try { dispose(); } catch (RuntimeException | Error cleanup) { e.addSuppressed(cleanup); }
            throw e;
        } finally {
            try { backend.restoreState(state); }
            catch (RuntimeException | Error e) { if (failure != null) failure.addSuppressed(e); else throw e; }
        }
    }
    /** Uniform handles are updated at option/timer callback time, preserving history. */
    public int updateUniforms(List<Uniform> values) {
        if (!ready()) return 0;
        SavedState state = backend.captureState(); Throwable failure = null; int count = 0;
        try {
            for (Uniform u : values) uniformHandleCounts.put(u.name(), 0);
            for (int i = 0; i < graph.size(); i++) if (graph.get(i).program().fragment() != null) {
                for (Uniform u : values) if (backend.uniform(programs.get(i), graph.get(i).program().uniformBlock(), u.name(), u.values())) {
                    count++; uniformHandleCounts.merge(u.name(), 1, Integer::sum);
                }
            }
            return count;
        } catch (RuntimeException | Error e) {
            failure = e; try { dispose(); } catch (RuntimeException | Error cleanup) { e.addSuppressed(cleanup); } throw e;
        } finally {
            try { backend.restoreState(state); }
            catch (RuntimeException | Error e) { if (failure != null) failure.addSuppressed(e); else throw e; }
        }
    }
    public int uniformHandleCount(String name) { return uniformHandleCounts.getOrDefault(name, 0); }
    public void render(Frame frame, List<Pass> passes, List<Uniform> effectUniforms, boolean history) throws IOException {
        Objects.requireNonNull(frame); Objects.requireNonNull(passes);
        if (history && modern(frame.profile()) && frame.previous() == null)
            throw new UnsupportedOperationException("Native minecraft:previous render target is required by this asset");
        SavedState state = backend.captureState();
        Throwable failure = null;
        try {
            ensure(frame, passes, history);
            for (int i = 0; i < passes.size(); i++) {
                Pass pass = passes.get(i); Program program = programs.get(i);
                backend.prepareFullscreen(frame.profile(), frame.width(), frame.height(), frame.partialTicks());
                backend.bindTarget(target(pass.output(), frame));
                backend.useProgram(program);
                // menu v1_21_2 omits a blend declaration; its native policy remains authoritative.
                if (pass.program().fragment() != null && !(modern(frame.profile())
                        && pass.program().fragment().path().contains("menu_blur"))) backend.blendAddOneZero();
                for (int unit = 0; unit < pass.inputs().size(); unit++) {
                    Binding input = pass.inputs().get(unit);
                    backend.bindSampler(unit, input.sampler(), target(input.target(), frame), input.filter());
                }
                String block = pass.program().uniformBlock();
                // Modern SamplerInfo is OutSize then InSize in std140; native vertices own ProjMat.
                String sizes = frame.profile().ordinal() >= Profile.POST_1_21_6.ordinal() ? "SamplerInfo" : "";
                backend.uniform(program, sizes, "OutSize", List.of((float) frame.width(), (float) frame.height()));
                boolean mainInput = pass.inputs().get(0).target().equals("minecraft:main");
                backend.uniform(program, sizes, "InSize", mainInput
                        ? List.of((float) frame.textureWidth(), (float) frame.textureHeight())
                        : List.of((float) frame.width(), (float) frame.height()));
                for (Uniform u : pass.uniforms()) backend.uniform(program, block, u.name(), u.values());
                if (pass.program().fragment() != null)
                    for (Uniform u : effectUniforms) backend.uniform(program, block, u.name(), u.values());
                backend.drawFullscreen(pass.program().vertexIdentity(), frame.width(), frame.height());
            }
        } catch (IOException | RuntimeException | Error e) {
            failure = e;
            try { dispose(); } catch (RuntimeException | Error cleanup) { e.addSuppressed(cleanup); }
            throw e;
        } finally {
            try { backend.restoreState(state); }
            catch (RuntimeException | Error restore) { if (failure != null) failure.addSuppressed(restore); else throw restore; }
        }
    }
    private void ensure(Frame frame, List<Pass> passes, boolean history) throws IOException {
        boolean sameResources = allocated != null && allocated.profile() == frame.profile()
                && allocated.resourceGeneration() == frame.resourceGeneration() && graph.equals(passes);
        boolean sameSize = sameResources && allocated.width() == frame.width() && allocated.height() == frame.height()
                && allocated.textureWidth() == frame.textureWidth() && allocated.textureHeight() == frame.textureHeight();
        if (sameSize) return;
        if (!sameResources) dispose(); else deleteTargets();
        try {
            swap = Objects.requireNonNull(backend.createTarget(new TargetSpec("swap", frame.width(), frame.height())));
            if (history && !modern(frame.profile()))
                previous = Objects.requireNonNull(backend.createTarget(new TargetSpec("previous", frame.width(), frame.height())));
            if (!sameResources) for (Pass pass : passes) {
                ProgramSpec s = pass.program();
                programs.add(Objects.requireNonNull(backend.createProgram(s,
                        s.fragment() == null ? null : s.fragment().read(assets),
                        s.descriptor() == null ? null : s.descriptor().read(assets), s.chain().read(assets))));
            }
            allocated = frame; graph = List.copyOf(passes);
        } catch (IOException | RuntimeException | Error e) {
            try { dispose(); } catch (RuntimeException | Error cleanup) { e.addSuppressed(cleanup); }
            throw e;
        }
    }
    private Target target(String name, Frame frame) {
        return switch (name) {
            case "minecraft:main" -> frame.main();
            case "swap" -> swap;
            case "previous" -> previous;
            case "minecraft:previous" -> Objects.requireNonNull(frame.previous(), "Missing external history");
            default -> throw new IllegalArgumentException("Unknown target " + name);
        };
    }
    public static boolean modern(Profile profile) { return profile.ordinal() >= Profile.POST_1_21_2.ordinal(); }
    private void deleteTargets() {
        Target oldSwap = swap, oldPrevious = previous; swap = previous = null;
        RuntimeException failure = null;
        if (oldPrevious != null) try { backend.deleteTarget(oldPrevious); } catch (RuntimeException e) { failure = e; }
        if (oldSwap != null) try { backend.deleteTarget(oldSwap); } catch (RuntimeException e) {
            if (failure == null) failure = e; else failure.addSuppressed(e);
        }
        if (failure != null) throw failure;
    }
    @Override public void close() {
        if (allocated == null && swap == null && previous == null && programs.isEmpty()) return;
        SavedState state = backend.captureState();
        Throwable failure = null;
        try { dispose(); } catch (RuntimeException | Error e) { failure = e; throw e; }
        finally {
            try { backend.restoreState(state); }
            catch (RuntimeException | Error e) { if (failure != null) failure.addSuppressed(e); else throw e; }
        }
    }
    private void dispose() {
        allocated = null; graph = List.of();
        uniformHandleCounts.clear();
        RuntimeException failure = null;
        try { deleteTargets(); } catch (RuntimeException e) { failure = e; }
        for (int i = programs.size() - 1; i >= 0; i--) try { backend.deleteProgram(programs.get(i)); }
        catch (RuntimeException e) { if (failure == null) failure = e; else failure.addSuppressed(e); }
        programs.clear();
        if (failure != null) throw failure;
    }
}
