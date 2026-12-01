package lunardeobf;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/**
 * One line per compilation unit (a top-level class with everything nested in it): what was tried
 * last, whether the rebuilt classes equal the original, and why not when they do not.
 */
final class Ledger {
    enum Status {
        /** Recompiled from the kept source; every class of the unit equals the original. */
        VERIFIED,
        /** Every class of the unit equals the class of a published library release. */
        LIBRARY,
        /** Compiles, but at least one class differs. */
        MISMATCH,
        COMPILE_ERROR,
        NO_SOURCE,
        PENDING;

        boolean confirmed() {
            return this == VERIFIED || this == LIBRARY;
        }
    }

    static final class Entry {
        String unit;
        String original;
        int classes;
        int release;
        Status status = Status.PENDING;
        /** Decompiler whose source is kept, or the library coordinates for LIBRARY. */
        String source = "";
        String compiler = "";
        String tolerated = "";
        String reason = "";
        String detail = "";
        /** Decompilers already tried on this unit, so a later run continues instead of repeating. */
        String tried = "";

        boolean tried(String decompiler) {
            return ("," + tried + ",").contains("," + decompiler + ",");
        }

        void markTried(String decompiler) {
            if (!tried(decompiler)) {
                tried = tried.isEmpty() ? decompiler : tried + "," + decompiler;
            }
        }
    }

    private static final String HEADER = "# lunar-deobfuscator ledger v1";

    final Map<String, Entry> entries = new TreeMap<>();
    String fingerprint = "";

    static Ledger load(Path file) throws IOException {
        Ledger ledger = new Ledger();
        if (!Files.isRegularFile(file)) {
            return ledger;
        }
        List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);
        if (lines.isEmpty() || !lines.get(0).startsWith(HEADER)) {
            return ledger;
        }
        ledger.fingerprint = lines.get(0).substring(HEADER.length()).trim();
        for (String line : lines) {
            if (line.startsWith("#") || line.isBlank()) {
                continue;
            }
            String[] f = line.split("\t", -1);
            if (f.length < 10) {
                continue;
            }
            Entry e = new Entry();
            e.unit = f[0];
            e.original = f[1];
            try {
                e.classes = Integer.parseInt(f[2]);
                e.release = Integer.parseInt(f[3]);
                e.status = Status.valueOf(f[4]);
            } catch (IllegalArgumentException bad) {
                continue;
            }
            e.source = f[5];
            e.compiler = f[6];
            e.tolerated = f[7];
            e.reason = f[8];
            e.detail = f[9].replace("\\n", "\n");
            e.tried = f.length > 10 ? f[10] : "";
            ledger.entries.put(e.unit, e);
        }
        return ledger;
    }

    synchronized void save(Path file) throws IOException {
        Files.createDirectories(file.toAbsolutePath().getParent());
        Path temp = file.resolveSibling(file.getFileName() + ".tmp");
        try (BufferedWriter out = Files.newBufferedWriter(temp, StandardCharsets.UTF_8)) {
            out.write(HEADER + " " + fingerprint + "\n");
            out.write("# unit\toriginal\tclasses\trelease\tstatus\tsource\tcompiler\ttolerated\treason\tdetail\ttried\n");
            for (Entry e : entries.values()) {
                out.write(String.join("\t", e.unit, e.original, Integer.toString(e.classes), Integer.toString(e.release),
                        e.status.name(), e.source, e.compiler, e.tolerated, clean(e.reason), clean(e.detail), e.tried));
                out.write('\n');
            }
        }
        Files.move(temp, file, StandardCopyOption.REPLACE_EXISTING);
    }

    private static String clean(String text) {
        return text.replace("\t", " ").replace("\r", "").replace("\n", "\\n");
    }

    int classes(Status status) {
        int total = 0;
        for (Entry e : entries.values()) {
            if (e.status == status) {
                total += e.classes;
            }
        }
        return total;
    }

    int totalClasses() {
        int total = 0;
        for (Entry e : entries.values()) {
            total += e.classes;
        }
        return total;
    }
}
