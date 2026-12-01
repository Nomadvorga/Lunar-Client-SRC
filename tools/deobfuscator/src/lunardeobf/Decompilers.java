package lunardeobf;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.management.ManagementFactory;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/**
 * Runs the bundled decompilers as separate processes over slices of the input. A class that makes
 * a decompiler run out of memory or crash takes its slice down with it (the processes are told to
 * exit on the first OutOfMemoryError; left alone they linger with dead worker threads); the slice is then halved
 * and retried until the culprit stands alone, so one bad class costs one class.
 */
final class Decompilers {
    /**
     * Vineflower with generics left out: every type is its erasure and the casts stand where the
     * bytecode has them. Its classes lack their signatures, so it only lends method bodies.
     */
    static final String RAW = "vineflower-raw";
    static final List<String> KNOWN = List.of("vineflower", "vineflower-plain", "cfr", RAW);

    private static final int HEAVY_CLASS_BYTES = 128 * 1024;

    private Decompilers() {
    }

    /** One process's worth of work: the classes of some source units. */
    private static final class Slice {
        final List<String> units;
        final boolean bigHeap;

        Slice(List<String> units, boolean bigHeap) {
            this.units = units;
            this.bigHeap = bigHeap;
        }
    }

    /**
     * Decompiles every class of {@code input} into a source tree under {@code outDir}.
     *
     * @param libraries context only: classes the input refers to
     */
    static void run(String name, Config config, Path input, List<Path> libraries, Path outDir, Path log)
            throws IOException {
        if (!KNOWN.contains(name)) {
            throw new IOException("Unknown decompiler '" + name + "'. Known: " + KNOWN);
        }
        Files.createDirectories(outDir);
        Files.createDirectories(log.toAbsolutePath().getParent());
        Files.deleteIfExists(log);
        boolean cfr = name.equals("cfr");
        // Unit name (the top-level class) to the entries that belong to it.
        Map<String, List<String>> units = new TreeMap<>();
        Map<String, byte[]> bytes = new TreeMap<>();
        try (ZipFile zip = new ZipFile(input.toFile())) {
            for (Enumeration<? extends ZipEntry> e = zip.entries(); e.hasMoreElements();) {
                ZipEntry entry = e.nextElement();
                String entryName = entry.getName();
                if (!entryName.endsWith(".class")) {
                    continue;
                }
                String className = entryName.substring(0, entryName.length() - 6);
                int dollar = className.indexOf('$', className.lastIndexOf('/') + 1);
                units.computeIfAbsent(dollar < 0 ? className : className.substring(0, dollar), k -> new ArrayList<>()).add(className);
                try (InputStream in = zip.getInputStream(entry)) {
                    bytes.put(className, in.readAllBytes());
                }
            }
        }
        // Vineflower uses every core inside one process; CFR is single-threaded, so it gets several.
        int byMemory = (int) Math.max(1, physicalMb() / 3072);
        int parallel = cfr ? Math.max(1, Math.min(Math.max(1, config.threads / 2), byMemory)) : 1;
        int sliceSize = cfr ? Math.max(20, units.size() / (parallel * 4) + 1) : 2500;
        ConcurrentLinkedQueue<Slice> queue = new ConcurrentLinkedQueue<>();
        List<String> all = new ArrayList<>();
        for (Map.Entry<String, List<String>> unit : units.entrySet()) {
            int largest = 0;
            for (String className : unit.getValue()) {
                largest = Math.max(largest, bytes.get(className).length);
            }
            if (largest >= HEAVY_CLASS_BYTES) {
                // Decompilers need memory far out of proportion for a very large class (Vineflower
                // about 9 GB for an enum of 2,250 constants). Alone, it cannot take a slice with it.
                queue.add(new Slice(List.of(unit.getKey()), true));
            } else {
                all.add(unit.getKey());
            }
        }
        for (int i = 0; i < all.size(); i += sliceSize) {
            queue.add(new Slice(new ArrayList<>(all.subList(i, Math.min(all.size(), i + sliceSize))), false));
        }
        AtomicInteger active = new AtomicInteger();
        AtomicInteger counter = new AtomicInteger();
        IOException[] failure = new IOException[1];
        List<Thread> threads = new ArrayList<>();
        Path temp = config.work.resolve("tmp");
        Files.createDirectories(temp);
        for (int t = 0; t < parallel; t++) {
            Thread thread = new Thread(() -> {
                while (failure[0] == null) {
                    Slice slice;
                    synchronized (active) {
                        slice = queue.poll();
                        if (slice == null) {
                            if (active.get() == 0) {
                                return;
                            }
                        } else {
                            active.incrementAndGet();
                        }
                    }
                    if (slice == null) {
                        try {
                            Thread.sleep(100);
                        } catch (InterruptedException e) {
                            return;
                        }
                        continue;
                    }
                    try {
                        int id = counter.incrementAndGet();
                        Path jar = temp.resolve(name + "-slice-" + id + ".jar");
                        Map<String, byte[]> content = new TreeMap<>();
                        for (String unit : slice.units) {
                            for (String className : units.get(unit)) {
                                content.put(className, bytes.get(className));
                            }
                        }
                        JarRemapper.writeJar(content, jar);
                        List<Path> context = new ArrayList<>();
                        context.add(input);
                        context.addAll(libraries);
                        boolean finished;
                        try {
                            finished = cfr ? cfr(config, jar, context, outDir, log, slice.bigHeap)
                                    : vineflower(config, jar, context, outDir, log, slice.bigHeap, name);
                        } finally {
                            Files.deleteIfExists(jar);
                        }
                        if (!finished) {
                            List<String> missing = new ArrayList<>();
                            for (String unit : slice.units) {
                                if (!Files.isRegularFile(outDir.resolve(unit + ".java"))) {
                                    missing.add(unit);
                                }
                            }
                            if (missing.size() > 1) {
                                int half = missing.size() / 2;
                                queue.add(new Slice(new ArrayList<>(missing.subList(0, half)), false));
                                queue.add(new Slice(new ArrayList<>(missing.subList(half, missing.size())), false));
                            } else if (missing.size() == 1 && !slice.bigHeap) {
                                // Alone and with all the memory there is; if that fails too, the class is skipped.
                                queue.add(new Slice(missing, true));
                            }
                        }
                    } catch (IOException e) {
                        failure[0] = e;
                    } finally {
                        active.decrementAndGet();
                    }
                }
            }, name + "-runner-" + t);
            thread.start();
            threads.add(thread);
        }
        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IOException(name + " was interrupted");
            }
        }
        if (failure[0] != null) {
            throw failure[0];
        }
    }

    private static Path tool(Config config, String prefix) throws IOException {
        Path lib = config.toolDir.resolve("lib");
        if (Files.isDirectory(lib)) {
            try (DirectoryStream<Path> jars = Files.newDirectoryStream(lib, prefix + "*.jar")) {
                for (Path jar : jars) {
                    return jar;
                }
            }
        }
        throw new IOException("Missing " + prefix + "*.jar in " + lib + "; start the tool through deobf.cmd or deobf.sh.");
    }

    private static long physicalMb() {
        long physical = 8L << 30;
        if (ManagementFactory.getOperatingSystemMXBean() instanceof com.sun.management.OperatingSystemMXBean os) {
            physical = os.getTotalMemorySize();
        }
        return physical / (1024 * 1024);
    }

    private static String java() {
        return Jdk.current().java().toString();
    }

    /** True when the process ran to a normal end; false when it crashed, ran out of memory or timed out. */
    private static boolean vineflower(Config config, Path input, List<Path> libraries, Path outDir, Path log,
            boolean bigHeap, String variant) throws IOException {
        // A class on its own may have three quarters of the machine: nothing else runs beside it.
        long heap = Math.max(2048, bigHeap ? Math.min(12288, physicalMb() * 3 / 4) : Math.min(8192, physicalMb() / 2));
        List<String> command = new ArrayList<>(List.of(java(), "-Xmx" + heap + "m", "-Xss16m", "-XX:+ExitOnOutOfMemoryError", "-cp",
                tool(config, "vineflower-").toString(), "org.jetbrains.java.decompiler.main.decompiler.ConsoleDecompiler",
                "--thread-count=" + config.threads, "--skip-extra-files=true", "--log-level=warn", "--kt-enable=false"));
        if (variant.equals(RAW)) {
            command.add("--decompile-generics=false");
        }
        if (variant.equals("vineflower-plain")) {
            // The same decompiler with its restructuring heuristics off, which keeps branches and
            // returns closer to how the bytecode lays them out.
            command.addAll(List.of("--prettify-ifs=false", "--ternary-in-if=false", "--pattern-matching=false",
                    "--decompile-switch-expressions=false", "--incorporate-returns=false"));
        }
        for (Path library : libraries) {
            command.add("-e=" + library.toAbsolutePath());
        }
        command.add("--folder");
        command.add(input.toAbsolutePath().toString());
        command.add(outDir.toAbsolutePath().toString());
        return await(command, log, 60);
    }

    private static boolean cfr(Config config, Path input, List<Path> libraries, Path outDir, Path log, boolean bigHeap)
            throws IOException {
        String classpath = libraries.stream().map(p -> p.toAbsolutePath().toString()).collect(Collectors.joining(File.pathSeparator));
        long heap = bigHeap ? Math.max(2048, Math.min(8192, physicalMb() / 2)) : 1536;
        List<String> command = List.of(java(), "-Xmx" + heap + "m", "-Xss16m", "-XX:+ExitOnOutOfMemoryError", "-jar", tool(config, "cfr-").toString(),
                input.toAbsolutePath().toString(), "--outputdir", outDir.toAbsolutePath().toString(), "--extraclasspath", classpath,
                "--silent", "true", "--comments", "false", "--clobber", "true", "--showversion", "false");
        return await(command, log, 45);
    }

    private static boolean await(List<String> command, Path log, int minutes) throws IOException {
        Process process = new ProcessBuilder(command).redirectErrorStream(true)
                .redirectOutput(ProcessBuilder.Redirect.appendTo(log.toFile())).start();
        try {
            if (!process.waitFor(minutes, TimeUnit.MINUTES)) {
                process.destroyForcibly();
                return false;
            }
            return process.exitValue() == 0;
        } catch (InterruptedException e) {
            process.destroyForcibly();
            Thread.currentThread().interrupt();
            throw new IOException("decompiler interrupted");
        }
    }
}
