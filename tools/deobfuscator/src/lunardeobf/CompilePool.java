package lunardeobf;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

/** A javac worker process running on one JDK; compiles many single files in parallel. */
final class CompilePool implements AutoCloseable {
    static final class Outcome {
        final boolean ok;
        final int errors;
        /** javac diagnostic code of the first error, for statistics. */
        final String code;
        final String message;
        /** Source lines javac reported errors on; -1 for an error without a position. */
        final List<Long> errorLines = new ArrayList<>();
        /** The first errors in full: {code, start offset, end offset, message}; offsets are -1 when unknown. */
        final List<String[]> diagnostics = new ArrayList<>();

        Outcome(boolean ok, int errors, String code, String message) {
            this.ok = ok;
            this.errors = errors;
            this.code = code;
            this.message = message;
        }
    }

    final Jdk jdk;
    private final Path workerClasses;
    private final String classpath;
    private final int threads;
    private final boolean lax;
    private final Path patchClasses;
    private final Path log;
    private final Map<Long, CompletableFuture<Outcome>> pending = new ConcurrentHashMap<>();
    private final AtomicLong ids = new AtomicLong();
    private Process process;
    private BufferedWriter requests;
    /** When the worker last answered, or was last given work while it had none. */
    private volatile long lastSign = System.nanoTime();
    private static final long STALL_NANOS = TimeUnit.MINUTES.toNanos(3);

    /**
     * @param workerDir the tool's worker directory: CompileWorker.java and the javac patch
     * @param lax compile with checked-exception rules off, for JARs without Exceptions attributes
     */
    CompilePool(Jdk jdk, Path workerDir, Path workDir, List<Path> classpath, int threads, boolean lax) throws IOException {
        this.jdk = jdk;
        this.threads = threads;
        this.lax = lax;
        this.patchClasses = workDir.resolve("worker").resolve("jdk" + jdk.feature + "-patch");
        this.classpath = classpath.stream().map(p -> p.toAbsolutePath().toString())
                .collect(Collectors.joining(File.pathSeparator));
        this.workerClasses = workDir.resolve("worker").resolve("jdk" + jdk.feature);
        this.log = workDir.resolve("logs").resolve("javac-worker-jdk" + jdk.feature + ".log");
        Files.createDirectories(log.getParent());
        buildWorker(workerDir);
    }

    private Path toolsJar() {
        return jdk.home.resolve("lib").resolve("tools.jar");
    }

    private void buildWorker(Path workerDir) throws IOException {
        Path workerSource = workerDir.resolve("CompileWorker.java");
        Path patchRoot = workerDir.resolve("patch");
        Path patchSource = patchRoot.resolve("com/sun/tools/javac/comp/LaxCheck.java");
        Path marker = workerClasses.resolve("CompileWorker.class");
        Path patchMarker = patchClasses.resolve("com/sun/tools/javac/comp/LaxCheck.class");
        if (!upToDate(marker, workerSource)) {
            Files.createDirectories(workerClasses);
            javac(List.of("-nowarn", "-d", workerClasses.toString(), workerSource.toString()));
        }
        if (lax && !upToDate(patchMarker, patchSource)) {
            Files.createDirectories(patchClasses);
            List<String> arguments = new ArrayList<>(List.of("-nowarn", "-d", patchClasses.toString()));
            if (jdk.feature >= 9) {
                arguments.add("--patch-module");
                arguments.add("jdk.compiler=" + patchRoot);
            } else {
                arguments.add("-cp");
                arguments.add(toolsJar().toString());
            }
            arguments.add(patchSource.toString());
            javac(arguments);
        }
    }

    private static boolean upToDate(Path product, Path source) throws IOException {
        return Files.exists(product)
                && Files.getLastModifiedTime(product).compareTo(Files.getLastModifiedTime(source)) >= 0;
    }

    private void javac(List<String> arguments) throws IOException {
        List<String> command = new ArrayList<>();
        command.add(jdk.javac().toString());
        command.addAll(arguments);
        Process javac = new ProcessBuilder(command).redirectErrorStream(true)
                .redirectOutput(ProcessBuilder.Redirect.appendTo(log.toFile())).start();
        try {
            if (!javac.waitFor(5, TimeUnit.MINUTES) || javac.exitValue() != 0) {
                javac.destroyForcibly();
                throw new IOException("Could not build the compile worker with " + jdk + "; see " + log);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IOException(e);
        }
    }

    private synchronized void ensureStarted() throws IOException {
        if (process != null && process.isAlive()) {
            return;
        }
        // Single-file compiles are small; a modest heap keeps several tools from pushing the machine into swap.
        long heapMb = Math.max(768, Math.min(3072, 256L * threads));
        List<String> command = new ArrayList<>(List.of(jdk.java().toString(), "-Xmx" + heapMb + "m", "-Xss8m"));
        String workerPath = workerClasses.toString();
        if (lax && jdk.feature >= 9) {
            command.add("--patch-module");
            command.add("jdk.compiler=" + patchClasses);
            command.add("--add-exports");
            command.add("jdk.compiler/com.sun.tools.javac.comp=ALL-UNNAMED");
        } else if (lax) {
            // On JDK 8 the patch must share a class loader with javac to see its package-private methods.
            workerPath = toolsJar() + File.pathSeparator + workerPath + File.pathSeparator + patchClasses;
        }
        command.addAll(List.of("-cp", workerPath, "CompileWorker", Integer.toString(threads), classpath,
                lax ? "lax" : "strict"));
        Process started = new ProcessBuilder(command)
                .redirectError(ProcessBuilder.Redirect.appendTo(log.toFile())).start();
        BufferedReader replies = new BufferedReader(new InputStreamReader(started.getInputStream(), StandardCharsets.UTF_8));
        String ready = replies.readLine();
        if (ready == null || !ready.startsWith("READY")) {
            started.destroyForcibly();
            throw new IOException("The compile worker for " + jdk + " did not start; see " + log);
        }
        process = started;
        requests = new BufferedWriter(new OutputStreamWriter(started.getOutputStream(), StandardCharsets.UTF_8));
        Thread reader = new Thread(() -> readReplies(replies), "javac-replies-jdk" + jdk.feature);
        reader.setDaemon(true);
        reader.start();
        lastSign = System.nanoTime();
        Thread watch = new Thread(() -> watch(started), "javac-watch-jdk" + jdk.feature);
        watch.setDaemon(true);
        watch.start();
    }

    /**
     * Ends a worker that has work and has answered nothing for minutes, so that a run ends with
     * those sources marked instead of waiting for ever. What every thread was doing goes to the log.
     */
    private void watch(Process worker) {
        try {
            while (worker.isAlive()) {
                Thread.sleep(5000);
                if (pending.isEmpty() || System.nanoTime() - lastSign < STALL_NANOS) {
                    continue;
                }
                StringBuilder report = new StringBuilder("\nNo answer from the worker for 3 minutes with " + pending.size()
                        + " sources waiting; ending it. Threads of the tool:\n");
                for (Map.Entry<Thread, StackTraceElement[]> thread : Thread.getAllStackTraces().entrySet()) {
                    report.append('"').append(thread.getKey().getName()).append("\" ").append(thread.getKey().getState()).append('\n');
                    for (StackTraceElement frame : thread.getValue()) {
                        report.append("    at ").append(frame).append('\n');
                    }
                }
                Files.writeString(log, report, StandardCharsets.UTF_8, java.nio.file.StandardOpenOption.CREATE,
                        java.nio.file.StandardOpenOption.APPEND);
                Path jstack = jdk.home.resolve("bin").resolve(File.separatorChar == '\\' ? "jstack.exe" : "jstack");
                if (Files.isRegularFile(jstack)) {
                    new ProcessBuilder(jstack.toString(), Long.toString(worker.pid())).redirectErrorStream(true)
                            .redirectOutput(ProcessBuilder.Redirect.appendTo(log.toFile())).start().waitFor(30, TimeUnit.SECONDS);
                }
                worker.destroyForcibly();
                return;
            }
        } catch (IOException e) {
            worker.destroyForcibly();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private void readReplies(BufferedReader replies) {
        try {
            String line;
            while ((line = replies.readLine()) != null) {
                lastSign = System.nanoTime();
                String[] parts = line.split("\t", 6);
                if (parts.length < 3) {
                    continue;
                }
                CompletableFuture<Outcome> future;
                try {
                    future = pending.remove(Long.parseLong(parts[0]));
                } catch (NumberFormatException e) {
                    continue;
                }
                if (future == null) {
                    continue;
                }
                boolean ok = parts[1].equals("OK");
                String detail = parts.length > 5 ? parts[5] : "";
                String first = detail.split("\u001f", 2)[0];
                int bar = first.indexOf('|');
                // The worker sends every error it has a place for, so that one round of mending reaches
                // them all; a dozen is enough to read.
                int cut = -1;
                for (int i = 0; i < 12; i++) {
                    cut = detail.indexOf('\u001f', cut + 1);
                    if (cut < 0) {
                        break;
                    }
                }
                String shown = cut < 0 ? detail : detail.substring(0, cut);
                Outcome outcome = new Outcome(ok, Integer.parseInt(parts[2]),
                        ok ? "" : bar < 0 ? "unknown" : first.substring(0, bar),
                        shown.replace('\u001f', '\n'));
                if (parts.length > 3 && !parts[3].isEmpty()) {
                    for (String number : parts[3].split(",")) {
                        outcome.errorLines.add(Long.parseLong(number));
                    }
                }
                if (parts.length > 4 && !parts[4].isEmpty() && !ok) {
                    String[] spans = parts[4].split(",");
                    String[] items = detail.split("\u001f");
                    for (int i = 0; i < Math.min(spans.length, items.length); i++) {
                        int dash = spans[i].indexOf('-', 1);
                        int split = items[i].indexOf('|');
                        if (dash > 0 && split > 0) {
                            String message = items[i].substring(split + 1);
                            outcome.diagnostics.add(new String[] {items[i].substring(0, split), spans[i].substring(0, dash),
                                    spans[i].substring(dash + 1), message.substring(message.indexOf(": ") + 2)});
                        }
                    }
                }
                future.complete(outcome);
            }
        } catch (IOException | RuntimeException ignored) {
            // Falls through to failing whatever is still waiting.
        }
        for (Long id : new ArrayList<>(pending.keySet())) {
            CompletableFuture<Outcome> future = pending.remove(id);
            if (future != null) {
                future.complete(new Outcome(false, 1, "worker.died", "the javac worker process ended; see " + log));
            }
        }
    }

    CompletableFuture<Outcome> submit(int release, Path source, Path outDir) {
        return submit(release, source, outDir, null);
    }

    /** @param ahead a JAR to put in front of the classpath for this one source, or null */
    CompletableFuture<Outcome> submit(int release, Path source, Path outDir, Path ahead) {
        CompletableFuture<Outcome> future = new CompletableFuture<>();
        long id = ids.incrementAndGet();
        try {
            synchronized (this) {
                ensureStarted();
                if (pending.isEmpty()) {
                    lastSign = System.nanoTime();
                }
                pending.put(id, future);
                requests.write(id + "\t" + release + "\t" + source.toAbsolutePath() + "\t" + outDir.toAbsolutePath()
                        + (ahead == null ? "" : "\t" + ahead.toAbsolutePath()) + "\n");
                requests.flush();
            }
        } catch (IOException e) {
            pending.remove(id);
            future.complete(new Outcome(false, 1, "worker.died", String.valueOf(e.getMessage())));
        }
        return future;
    }

    @Override
    public synchronized void close() {
        if (process != null) {
            try {
                requests.close();
                if (!process.waitFor(20, TimeUnit.SECONDS)) {
                    process.destroyForcibly();
                }
            } catch (IOException e) {
                process.destroyForcibly();
            } catch (InterruptedException e) {
                process.destroyForcibly();
                Thread.currentThread().interrupt();
            }
            process = null;
        }
    }
}
