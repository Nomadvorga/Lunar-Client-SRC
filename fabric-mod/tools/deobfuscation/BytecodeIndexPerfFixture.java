import java.io.*;
import java.nio.file.*;
import java.security.*;
import java.util.*;
import java.util.jar.*;
import java.util.zip.*;

/** Isolated synthetic workload for BytecodeIndex output differential and timing checks. */
public final class BytecodeIndexPerfFixture {
    private static final int CLASS_COUNT = 96;
    private static final int EXTRA_UTF_ENTRIES = 768;
    private static final int CODE_BYTES = 8192;
    private static final int PARSE_REPEATS = 8;
    private static final String BASELINE_FINGERPRINT = "bdab79fcdef194224085f547b78898b0d9c05b461c234adeaba0d520e6f46334";

    public static void main(String[] args) throws Exception {
        if (args.length < 1 || args.length > 2)
            throw new IllegalArgumentException("usage: BytecodeIndexPerfFixture <scratch-directory> [expected-output-directory]");
        Path scratch = Path.of(args[0]).toAbsolutePath().normalize();
        Path expectedOutput = args.length == 2 ? Path.of(args[1]).toAbsolutePath().normalize() : null;
        Files.createDirectories(scratch);
        Path jar = scratch.resolve("synthetic-bytecode-index.jar");
        byte[] classBytes = makeJar(jar);

        Map<String, String> expected = null;
        long[] samples = new long[5];
        long[] parseSamples = new long[5];
        String fingerprint = null;
        for (int run = 0; run < 7; run++) {
            long parseStart = System.nanoTime();
            long parsedInstructions = 0;
            for (int repeat = 0; repeat < PARSE_REPEATS; repeat++)
                for (int i = 0; i < CLASS_COUNT; i++)
                    parsedInstructions += new BytecodeIndex.Parser(classBytes, "bench/entry" + i + ".class", 0).parse().instructions;
            if (parsedInstructions == 0) throw new AssertionError("synthetic parser did not emit instructions");
            long parseElapsed = System.nanoTime() - parseStart;
            Path output = scratch.resolve("run-" + run);
            long start = System.nanoTime();
            BytecodeIndex.Result result = BytecodeIndex.index(jar, output, new TreeSet<>());
            long elapsed = System.nanoTime() - start;
            if (result.failed != 0 || result.parsed != CLASS_COUNT)
                throw new AssertionError("synthetic fixture was not fully parsed: failed=" + result.failed + " " +
                        Files.readString(output.resolve("failures.csv")));
            Map<String, String> hashes = artifactHashes(output);
            if (expected == null) expected = hashes;
            else if (!expected.equals(hashes)) throw new AssertionError("output changed between identical runs");
            if (expectedOutput != null && run == 2) assertExactOutput(expectedOutput, output);
            String current = fingerprint(hashes);
            if (fingerprint == null) fingerprint = current;
            else if (!fingerprint.equals(current)) throw new AssertionError("artifact fingerprint changed between runs");
            if (run >= 2) {
                samples[run - 2] = elapsed;
                parseSamples[run - 2] = parseElapsed;
            }
        }

        Arrays.sort(samples);
        Arrays.sort(parseSamples);
        long jarBytes = Files.size(jar);
        if (!BASELINE_FINGERPRINT.equals(fingerprint))
            throw new AssertionError("output differs from original BytecodeIndex baseline: " + fingerprint);
        System.out.printf(Locale.ROOT,
                "fixture_classes=%d extra_utf_entries_per_class=%d code_bytes_per_class=%d jar_bytes=%d parse_median_seconds=%.3f index_median_seconds=%.3f fingerprint=%s%n",
                CLASS_COUNT, EXTRA_UTF_ENTRIES, CODE_BYTES, jarBytes, parseSamples[2] / 1_000_000_000.0,
                samples[2] / 1_000_000_000.0, fingerprint);
        for (var entry : expected.entrySet()) System.out.println(entry.getKey() + "=" + entry.getValue());
    }

    private static byte[] makeJar(Path jar) throws Exception {
        byte[] code = new byte[CODE_BYTES];
        code[CODE_BYTES - 1] = (byte) 177; // return
        byte[] classBytes = expandConstantPool(BytecodeIndex.probe(code, true, true).bytes());
        try (ZipOutputStream zip = new ZipOutputStream(Files.newOutputStream(jar))) {
            for (int i = 0; i < CLASS_COUNT; i++) {
                ZipEntry entry = new ZipEntry(String.format(Locale.ROOT, "bench/entry%04d.class", i));
                entry.setTime(0);
                zip.putNextEntry(entry);
                zip.write(classBytes);
                zip.closeEntry();
            }
        }
        return classBytes;
    }

    private static byte[] expandConstantPool(byte[] original) throws Exception {
        BytecodeIndex.Reader in = new BytecodeIndex.Reader(original);
        in.skip(8);
        int count = in.u2();
        for (int i = 1; i < count; i++) {
            switch (in.u1()) {
                case 1 -> in.skip(in.u2());
                case 3, 4 -> in.skip(4);
                case 5, 6 -> { in.skip(8); i++; }
                case 7, 8, 16, 19, 20 -> in.skip(2);
                case 9, 10, 11, 12, 17, 18 -> in.skip(4);
                case 15 -> in.skip(3);
                default -> throw new AssertionError("unexpected fixture constant pool tag");
            }
        }
        int constantPoolEnd = in.p;
        ByteArrayOutputStream bytes = new ByteArrayOutputStream(original.length + EXTRA_UTF_ENTRIES * 48);
        DataOutputStream out = new DataOutputStream(bytes);
        out.write(original, 0, 8);
        out.writeShort(count + EXTRA_UTF_ENTRIES);
        out.write(original, 10, constantPoolEnd - 10);
        for (int i = 0; i < EXTRA_UTF_ENTRIES; i++) {
            out.writeByte(1);
            out.writeUTF("synthetic/unused/name/" + i + "/constant-pool-payload");
        }
        out.write(original, constantPoolEnd, original.length - constantPoolEnd);
        return bytes.toByteArray();
    }

    private static Map<String, String> artifactHashes(Path output) throws Exception {
        Map<String, String> result = new TreeMap<>();
        for (String file : BytecodeIndex.HEADERS.keySet()) result.put(file, BytecodeIndex.sha(output.resolve(file)));
        result.put("report.json", BytecodeIndex.sha(output.resolve("report.json")));
        return result;
    }

    private static void assertExactOutput(Path expected, Path actual) throws IOException {
        for (String file : BytecodeIndex.HEADERS.keySet()) {
            Path left = expected.resolve(file), right = actual.resolve(file);
            if (Files.mismatch(left, right) != -1) throw new AssertionError("differential output mismatch: " + file);
        }
        if (Files.mismatch(expected.resolve("report.json"), actual.resolve("report.json")) != -1)
            throw new AssertionError("differential output mismatch: report.json");
    }

    private static String fingerprint(Map<String, String> hashes) throws Exception {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        for (var entry : hashes.entrySet()) {
            digest.update(entry.getKey().getBytes(java.nio.charset.StandardCharsets.UTF_8));
            digest.update((byte) 0);
            digest.update(entry.getValue().getBytes(java.nio.charset.StandardCharsets.US_ASCII));
            digest.update((byte) '\n');
        }
        return HexFormat.of().formatHex(digest.digest());
    }
}
