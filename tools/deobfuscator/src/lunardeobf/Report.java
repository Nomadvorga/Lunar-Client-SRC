package lunardeobf;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/** Text views over the ledger. */
final class Report {
    private Report() {
    }

    private static final Map<String, String> EXPLANATIONS = Map.ofEntries(
            Map.entry("doesnt.exist", "a library the code uses is not on the classpath (run `deps`)"),
            Map.entry("cant.access", "a class it depends on is not on the classpath (run `deps`)"),
            Map.entry("code", "same instruction count, but the decompiler arranged the code differently"),
            Map.entry("code-length", "the decompiler restructured a method (branches, returns, temporaries)"),
            Map.entry("prob.found.req", "the decompiler lost a generic type and javac rejects the assignment"),
            Map.entry("cant.resolve.location.args", "the decompiler lost a type, so a method cannot be found"),
            Map.entry("cant.resolve.location", "the decompiler lost a type, so a member cannot be found"),
            Map.entry("cant.apply.symbol", "argument types do not fit after decompilation"),
            Map.entry("cant.apply.symbols", "argument types do not fit after decompilation"),
            Map.entry("does.not.override.abstract", "a bridge method and its target could not be tied together"),
            Map.entry("annotations", "annotations differ, usually a library version on the classpath"),
            Map.entry("inner-classes", "InnerClasses attribute differs, usually the compiler version"),
            Map.entry("method-set", "a method is missing or extra, often a compiler-generated one"),
            Map.entry("field-set", "a field is missing or extra, often a compiler-generated one"),
            Map.entry("class-set", "a nested or anonymous class is missing or extra"),
            Map.entry("header", "class flags, superclass or interfaces differ"),
            Map.entry("version", "no installed JDK produces this class file version"),
            Map.entry("no-source", "the decompiler produced no file for this class"),
            Map.entry("no-compiler", "no installed JDK can target this Java release"),
            Map.entry("diamond.not.supported.in.source", "source uses syntax newer than the class's Java release"),
            Map.entry("annotation.type.not.applicable.to.type", "a bundled annotation is older than the code expects"),
            Map.entry("ref.ambiguous", "overloads became ambiguous after decompilation"));

    static boolean obfuscated(Ledger.Entry entry) {
        return !entry.unit.equals(entry.original);
    }

    static List<String> summary(Pipeline p) {
        Ledger ledger = p.ledger;
        int total = ledger.totalClasses();
        int exact = 0;
        int allowances = 0;
        int[][] groups = new int[2][2];
        for (Ledger.Entry e : ledger.entries.values()) {
            int g = obfuscated(e) ? 0 : 1;
            groups[g][1] += e.classes;
            if (e.status.confirmed()) {
                groups[g][0] += e.classes;
            }
            if (e.status == Ledger.Status.VERIFIED) {
                if (e.tolerated.isEmpty()) {
                    exact += e.classes;
                } else {
                    allowances += e.classes;
                }
            }
        }
        int library = ledger.classes(Ledger.Status.LIBRARY);
        int confirmed = exact + allowances + library;
        List<String> out = new ArrayList<>();
        out.add(String.format("JAR: %s", p.config.jar));
        out.add(String.format("%,d classes in %,d source units", total, ledger.entries.size()));
        out.add("");
        out.add(String.format("Confirmed            %,7d  %5.1f%%  %s", confirmed, percent(confirmed, total), bar(confirmed, total)));
        out.add(String.format("  rebuilt, identical   %,7d", exact));
        out.add(String.format("  rebuilt, allowances  %,7d   (see `reasons` for which)", allowances));
        out.add(String.format("  same as library      %,7d", library));
        out.add(String.format("Compiles, differs    %,7d", ledger.classes(Ledger.Status.MISMATCH)));
        out.add(String.format("Does not compile     %,7d", ledger.classes(Ledger.Status.COMPILE_ERROR)));
        out.add(String.format("No source            %,7d", ledger.classes(Ledger.Status.NO_SOURCE)));
        out.add(String.format("Not tried yet        %,7d", ledger.classes(Ledger.Status.PENDING)));
        out.add("");
        out.add(String.format("Obfuscated client code   %,6d of %,6d  %5.1f%%", groups[0][0], groups[0][1], percent(groups[0][0], groups[0][1])));
        out.add(String.format("Libraries and generated  %,6d of %,6d  %5.1f%%", groups[1][0], groups[1][1], percent(groups[1][0], groups[1][1])));
        if (!p.unresolvedDeps.isEmpty()) {
            out.add("");
            out.add("Libraries still missing: " + String.join(", ", Deps.summarise(p.unresolvedDeps)));
        }
        return out;
    }

    static double percent(int part, int whole) {
        return whole == 0 ? 0 : 100.0 * part / whole;
    }

    private static String bar(int part, int whole) {
        int width = 30;
        int filled = whole == 0 ? 0 : (int) Math.round((double) width * part / whole);
        return "[" + "#".repeat(filled) + ".".repeat(width - filled) + "]";
    }

    static List<String> packages(Pipeline p, int limit) {
        Map<String, int[]> byPackage = new TreeMap<>();
        for (Ledger.Entry e : p.ledger.entries.values()) {
            String[] parts = e.unit.split("/");
            int depth = obfuscated(e) ? 5 : 3;
            String pkg = String.join(".", java.util.Arrays.copyOf(parts, Math.min(depth, parts.length - 1)));
            int[] counts = byPackage.computeIfAbsent(pkg, k -> new int[2]);
            counts[1] += e.classes;
            if (e.status.confirmed()) {
                counts[0] += e.classes;
            }
        }
        List<Map.Entry<String, int[]>> rows = new ArrayList<>(byPackage.entrySet());
        rows.sort((a, b) -> b.getValue()[1] - a.getValue()[1]);
        List<String> out = new ArrayList<>();
        out.add(String.format("%-52s %9s %7s  %6s", "package", "confirmed", "classes", ""));
        for (Map.Entry<String, int[]> row : rows.subList(0, Math.min(limit, rows.size()))) {
            int[] c = row.getValue();
            out.add(String.format("%-52s %,9d %,7d  %5.1f%%", shorten(row.getKey(), 52), c[0], c[1], percent(c[0], c[1])));
        }
        if (rows.size() > limit) {
            out.add(String.format("... and %,d more packages", rows.size() - limit));
        }
        return out;
    }

    static List<String> reasons(Pipeline p) {
        Map<String, int[]> byReason = new TreeMap<>();
        Map<String, String> example = new TreeMap<>();
        Map<String, int[]> allowances = new TreeMap<>();
        for (Ledger.Entry e : p.ledger.entries.values()) {
            if (e.status == Ledger.Status.VERIFIED) {
                for (String kind : e.tolerated.split(",")) {
                    if (!kind.isEmpty()) {
                        allowances.computeIfAbsent(kind, k -> new int[1])[0] += e.classes;
                    }
                }
                continue;
            }
            if (e.status.confirmed() || e.status == Ledger.Status.PENDING) {
                continue;
            }
            String key = (e.status == Ledger.Status.MISMATCH ? "differs       " : "won't compile ") + e.reason;
            int[] counts = byReason.computeIfAbsent(key, k -> new int[2]);
            counts[0]++;
            counts[1] += e.classes;
            example.putIfAbsent(key, e.unit);
        }
        List<Map.Entry<String, int[]>> rows = new ArrayList<>(byReason.entrySet());
        rows.sort((a, b) -> b.getValue()[1] - a.getValue()[1]);
        List<String> out = new ArrayList<>();
        out.add(String.format("%7s %7s  %s", "classes", "units", "why not confirmed"));
        for (Map.Entry<String, int[]> row : rows.subList(0, Math.min(30, rows.size()))) {
            String reason = row.getKey().substring(14);
            String explanation = EXPLANATIONS.get(reason);
            out.add(String.format("%,7d %,7d  %s%s", row.getValue()[1], row.getValue()[0], row.getKey(),
                    explanation == null ? "" : "  - " + explanation));
            out.add(String.format("%17s e.g. %s", "", example.get(row.getKey()).replace('/', '.')));
        }
        if (!allowances.isEmpty()) {
            out.add("");
            out.add("Allowances used by confirmed classes (classes each):");
            allowances.forEach((kind, count) -> out.add(String.format("%,7d  %s", count[0], kind)));
        }
        return out;
    }

    /** Units by status name, failure reason or name fragment. */
    static List<String> list(Pipeline p, String what, int limit) {
        String needle = what.replace('.', '/');
        List<String> out = new ArrayList<>();
        int matches = 0;
        for (Ledger.Entry e : p.ledger.entries.values()) {
            boolean hit = e.status.name().equalsIgnoreCase(what) || e.reason.equals(what)
                    || e.unit.contains(needle) || e.original.contains(needle);
            if (!hit) {
                continue;
            }
            if (matches++ < limit) {
                out.add(String.format("%-13s %-22s %s", e.status, shorten(e.status.confirmed() ? e.source : e.reason, 22),
                        e.unit.replace('/', '.')));
            }
        }
        if (matches > limit) {
            out.add(String.format("... %,d more; narrow the search or raise the limit", matches - limit));
        }
        if (matches == 0) {
            out.add("Nothing matches '" + what + "'.");
        }
        return out;
    }

    static List<String> show(Pipeline p, String unit) throws IOException {
        Ledger.Entry e = p.ledger.entries.get(unit);
        List<String> out = new ArrayList<>();
        if (e == null) {
            out.add("No such unit: " + unit);
            return out;
        }
        out.add("Class      " + e.unit.replace('/', '.'));
        out.add("Original   " + e.original.replace('/', '.'));
        out.add("Classes    " + e.classes + " (with nested), Java " + e.release);
        out.add("Status     " + e.status + (e.status.confirmed() ? "" : ": " + e.reason));
        if (!e.source.isEmpty()) {
            out.add("Source     " + (e.status == Ledger.Status.LIBRARY ? e.source : p.sourceFile(e.source, e.unit)));
        }
        if (!e.compiler.isEmpty()) {
            out.add("Compiler   " + e.compiler);
        }
        if (!e.tolerated.isEmpty()) {
            out.add("Allowances " + e.tolerated);
        }
        if (!e.detail.isEmpty()) {
            out.add("");
            for (String line : e.detail.split("\n")) {
                out.add("  " + shorten(line, 400));
            }
        }
        Path attempts = p.config.work.resolve("attempts.tsv");
        if (Files.isRegularFile(attempts)) {
            List<String> tried = new ArrayList<>();
            for (String line : Files.readAllLines(attempts, StandardCharsets.UTF_8)) {
                if (line.startsWith(unit + "\t")) {
                    String[] f = line.split("\t", -1);
                    if (f.length >= 6) {
                        String first = f[5].split("\\\\n")[0];
                        tried.add(String.format("  %-17s %-6s %-13s %s%s", f[1], f[2], f[3], f[4],
                                first.isEmpty() || f[3].equals("VERIFIED") ? "" : " - " + shorten(first, 200)));
                    }
                }
            }
            if (!tried.isEmpty()) {
                out.add("");
                out.add("Attempts in the last run:");
                out.addAll(tried);
            }
        }
        return out;
    }

    private static String shorten(String text, int width) {
        return text.length() <= width ? text : text.substring(0, width - 3) + "...";
    }
}
