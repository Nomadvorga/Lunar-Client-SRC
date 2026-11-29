/* Read-only supplemental diagnostic. Does not replace or modify the strict oracle.
 * Uses the unchanged verifier parser on byte arrays; never loads a target class.
 * Retains every exact-name differing fact without the CLI's 40-fact/value caps.
 */
import java.lang.reflect.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;
import java.util.jar.*;

public final class UncappedFactsDiagnostic {
    private static final String WRITER = "method/[\"CRRRHIIOROHIIOHRHHHRHOHIHCROHC\",\"(Lcom/google/gson/JsonObject;)V\"]";
    @SuppressWarnings("unchecked")
    private static SortedMap<String, String> facts(byte[] bytes) throws Exception {
        Class<?> parser = Class.forName("RecoveredClassVerifier$Parser");
        Constructor<?> constructor = parser.getDeclaredConstructor(byte[].class);
        constructor.setAccessible(true);
        Object instance = constructor.newInstance((Object) bytes);
        Method parse = parser.getDeclaredMethod("parse");
        parse.setAccessible(true);
        Object snapshot = parse.invoke(instance);
        Method facts = snapshot.getClass().getDeclaredMethod("facts");
        facts.setAccessible(true);
        return (SortedMap<String, String>) facts.invoke(snapshot);
    }
    private static List<Map<String, String>> differences(Map<String, String> a, Map<String, String> b) {
        SortedSet<String> keys = new TreeSet<>(a.keySet());
        keys.addAll(b.keySet());
        List<Map<String, String>> result = new ArrayList<>();
        for (String key : keys) {
            String left = a.get(key), right = b.get(key);
            if (!Objects.equals(left, right)) result.add(Map.of("fact", key,
                "original", left == null ? "<absent>" : left,
                "recompiled", right == null ? "<absent>" : right));
        }
        return result;
    }
    private static String hash(byte[] bytes) throws Exception {
        return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(bytes));
    }
    private static Map<String, Object> compare(byte[] original, byte[] candidate) throws Exception {
        SortedMap<String, String> a = facts(original), b = facts(candidate);
        List<Map<String, String>> diff = differences(a, b);
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("originalSha256", hash(original));
        result.put("candidateSha256", hash(candidate));
        result.put("originalFactCount", a.size());
        result.put("candidateFactCount", b.size());
        result.put("differenceCount", diff.size());
        result.put("differences", diff);
        result.put("writerDifferences", diff.stream().filter(d -> d.get("fact").startsWith(WRITER + "/")).toList());
        result.put("writerOriginalFacts", a.entrySet().stream().filter(e -> e.getKey().startsWith(WRITER + "/")).collect(
            java.util.stream.Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (x,y) -> x, TreeMap::new)));
        result.put("writerCandidateFacts", b.entrySet().stream().filter(e -> e.getKey().startsWith(WRITER + "/")).collect(
            java.util.stream.Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue, (x,y) -> x, TreeMap::new)));
        return result;
    }
    public static void main(String[] args) throws Exception {
        if (args.length != 5) throw new IllegalArgumentException("original.jar entry baseline.class final.class output.json");
        byte[] original;
        try (JarFile jar = new JarFile(args[0])) {
            JarEntry entry = jar.getJarEntry(args[1]);
            if (entry == null) throw new IllegalArgumentException("Original entry missing");
            try (var in = jar.getInputStream(entry)) { original = in.readAllBytes(); }
        }
        byte[] baseline = Files.readAllBytes(Path.of(args[2]));
        byte[] candidate = Files.readAllBytes(Path.of(args[3]));
        Map<String, Object> report = new LinkedHashMap<>();
        report.put("schema", "config-v2-uncapped-canonical-diagnostic-v1");
        report.put("status", "SUPPLEMENTAL_DIAGNOSTIC_NOT_ORACLE_RESULT");
        report.put("targetClassesLoadedOrExecuted", false);
        report.put("parser", "Unmodified RecoveredClassVerifier$Parser from coordinator verifier-classes");
        report.put("matchingPolicy", "Exact fact keys and values; no synthetic helper alignment, normalization, clipping, bytecode writes or verifier modifications");
        report.put("baseline", compare(original, baseline));
        report.put("final", compare(original, candidate));
        report.put("baselineToFinal", differences(facts(baseline), facts(candidate)));
        Method json = Class.forName("RecoveredClassVerifier").getDeclaredMethod("json", Object.class);
        json.setAccessible(true);
        Files.writeString(Path.of(args[4]), (String) json.invoke(null, report) + "\n", StandardCharsets.UTF_8);
        System.out.println("Wrote complete exact-name canonical diagnostic to " + args[4]);
    }
}
