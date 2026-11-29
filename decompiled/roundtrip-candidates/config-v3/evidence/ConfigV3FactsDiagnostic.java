/* Supplemental read-only evidence; strict verifier policy and results are unchanged.
 * Reflects the coordinator's unchanged parser on bytes; never defines a target class.
 * Derived from config-v2/evidence/UncappedFactsDiagnostic.java, retained in provenance.
 */
import java.lang.reflect.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;
import java.util.jar.*;

public final class ConfigV3FactsDiagnostic {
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
    private static Map<String, Object> comparison(byte[] original, byte[] candidate,
            SortedMap<String,String> a, SortedMap<String,String> b) throws Exception {
        List<Map<String,String>> diff = differences(a,b);
        Map<String,Object> result = new LinkedHashMap<>();
        result.put("originalSha256",hash(original));
        result.put("candidateSha256",hash(candidate));
        result.put("originalFactCount",a.size());
        result.put("candidateFactCount",b.size());
        result.put("differenceCount",diff.size());
        result.put("differences",diff);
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
        SortedMap<String,String> a=facts(original), b=facts(baseline), c=facts(candidate);
        Map<String,Object> report=new LinkedHashMap<>();
        report.put("schema","config-v3-uncapped-canonical-diagnostic-v1");
        report.put("status","SUPPLEMENTAL_READ_ONLY_NOT_ORACLE_RESULT");
        report.put("targetClassesLoadedOrExecuted",false);
        report.put("parser","Unmodified RecoveredClassVerifier$Parser from coordinator verifier-classes");
        report.put("matchingPolicy","Every exact original fact key/value; no helper alignment, filtering, normalization, clipping, frame or class writes");
        report.put("baseline",comparison(original,baseline,a,b));
        report.put("final",comparison(original,candidate,a,c));
        report.put("baselineToFinal",differences(b,c));
        report.put("originalFacts",a);
        report.put("baselineFacts",b);
        report.put("candidateFacts",c);
        Method json=Class.forName("RecoveredClassVerifier").getDeclaredMethod("json",Object.class);
        json.setAccessible(true);
        Files.writeString(Path.of(args[4]),(String)json.invoke(null,report)+"\n",StandardCharsets.UTF_8);
        System.out.println("Read-only full exact facts: baseline="+differences(a,b).size()+", final="+differences(a,c).size());
    }
}
