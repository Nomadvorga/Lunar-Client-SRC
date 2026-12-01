import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.zip.*;

/** Isolated duplicate-name archive probe; all generated files stay in the review directory. */
public final class DuplicateArchiveProbe {
    private record Entry(String name, byte[] bytes) {}

    public static void main(String[] args) throws Exception {
        Path root = Path.of(args[0]).toAbsolutePath().normalize();
        byte[] first = BytecodeIndex.probe(null, false, false).bytes();
        byte[] second = first.clone();
        byte[] from = "Probe".getBytes(java.nio.charset.StandardCharsets.US_ASCII);
        byte[] to = "Other".getBytes(java.nio.charset.StandardCharsets.US_ASCII);
        int replacements = 0;
        for (int i = 0; i <= second.length - from.length; i++) {
            boolean match = true;
            for (int j = 0; j < from.length; j++) if (second[i + j] != from[j]) { match = false; break; }
            if (match) { System.arraycopy(to, 0, second, i, to.length); replacements++; i += from.length - 1; }
        }
        if (replacements == 0) throw new AssertionError("fixture name was not found");
        Path forward = root.resolve("duplicate-forward.jar");
        Path reverse = root.resolve("duplicate-reverse.jar");
        write(forward, List.of(new Entry("same.class", first), new Entry("same.class", second)));
        write(reverse, List.of(new Entry("same.class", second), new Entry("same.class", first)));
        var a = BytecodeIndex.index(forward, root.resolve("duplicate-forward"), new TreeSet<>());
        var b = BytecodeIndex.index(reverse, root.resolve("duplicate-reverse"), new TreeSet<>());
        System.out.printf(Locale.ROOT, "forward parsed=%d failed=%d owner=%s reverse parsed=%d failed=%d owner=%s csv_equal=%s%n",
                a.parsed, a.failed, owner(root.resolve("duplicate-forward/classes.csv")),
                b.parsed, b.failed, owner(root.resolve("duplicate-reverse/classes.csv")),
                hashes(root.resolve("duplicate-forward")).equals(hashes(root.resolve("duplicate-reverse"))));
    }

    private static String owner(Path classes) throws IOException {
        return Files.readAllLines(classes).stream().skip(1).findFirst().orElse("");
    }

    private static Map<String, String> hashes(Path dir) throws Exception {
        Map<String, String> result = new TreeMap<>();
        for (String file : BytecodeIndex.HEADERS.keySet()) result.put(file, BytecodeIndex.sha(dir.resolve(file)));
        return result;
    }

    private static void write(Path path, List<Entry> entries) throws IOException {
        ByteArrayOutputStream local = new ByteArrayOutputStream();
        ByteArrayOutputStream central = new ByteArrayOutputStream();
        OutputStream l = local, c = central;
        for (Entry entry : entries) {
            byte[] name = entry.name.getBytes(java.nio.charset.StandardCharsets.UTF_8);
            CRC32 crc = new CRC32(); crc.update(entry.bytes);
            int offset = local.size();
            leInt(l, 0x04034b50); leShort(l, 20); leShort(l, 0); leShort(l, 0);
            leShort(l, 0); leShort(l, 0); leInt(l, (int)crc.getValue());
            leInt(l, entry.bytes.length); leInt(l, entry.bytes.length); leShort(l, name.length); leShort(l, 0);
            l.write(name); l.write(entry.bytes);
            leInt(c, 0x02014b50); leShort(c, 20); leShort(c, 20); leShort(c, 0); leShort(c, 0);
            leShort(c, 0); leShort(c, 0); leInt(c, (int)crc.getValue());
            leInt(c, entry.bytes.length); leInt(c, entry.bytes.length); leShort(c, name.length);
            leShort(c, 0); leShort(c, 0); leShort(c, 0); leShort(c, 0); leInt(c, 0); leInt(c, offset);
            c.write(name);
        }
        try (OutputStream out = Files.newOutputStream(path)) {
            local.writeTo(out); central.writeTo(out);
            leInt(out, 0x06054b50); leShort(out, 0); leShort(out, 0); leShort(out, entries.size());
            leShort(out, entries.size()); leInt(out, central.size()); leInt(out, local.size()); leShort(out, 0);
        }
    }

    private static void leShort(OutputStream out, int value) throws IOException {
        out.write(value & 255); out.write((value >>> 8) & 255);
    }
    private static void leInt(OutputStream out, int value) throws IOException {
        leShort(out, value); leShort(out, value >>> 16);
    }
}
