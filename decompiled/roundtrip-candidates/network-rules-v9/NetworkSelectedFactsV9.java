/* Inert, scope-limited export of the unchanged oracle's complete canonical facts. */
import java.nio.file.*;
import java.util.*;
import java.util.zip.*;
import java.lang.reflect.*;
import java.security.*;

public final class NetworkSelectedFactsV9 {
    static Constructor<?> parser;
    static Method parse, facts, name, json;
    static String sha(byte[] bytes) throws Exception {
        return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(bytes));
    }
    static void need(boolean ok, String message) {
        if (!ok) throw new IllegalArgumentException(message);
    }
    static void safe(String entry) {
        need(entry.endsWith(".class") && !entry.startsWith("/") && !entry.contains("\\")
            && !entry.contains(":") && !entry.contains("..") && !entry.startsWith("META-INF/"),
            "unsafe class entry");
    }
    static SortedMap<String,String> extract(String entry, byte[] bytes) throws Exception {
        safe(entry);
        Object reader = parser.newInstance((Object) bytes);
        Object snapshot = parse.invoke(reader);
        need(entry.substring(0, entry.length()-6).equals(name.invoke(snapshot)), "path/internal-owner mismatch");
        @SuppressWarnings("unchecked")
        SortedMap<String,String> result = (SortedMap<String,String>) facts.invoke(snapshot);
        return result;
    }
    static Map<String,byte[]> archive(Path path, String expected, boolean original, Set<String> selected) throws Exception {
        need(sha(Files.readAllBytes(path)).equals(expected), "archive hash mismatch");
        Map<String,byte[]> result = new TreeMap<>();
        Set<String> seen = new HashSet<>();
        try (ZipFile zip = new ZipFile(path.toFile())) {
            var entries = zip.entries();
            while (entries.hasMoreElements()) {
                ZipEntry entry = entries.nextElement();
                String n = entry.getName();
                need(seen.add(n), "duplicate archive entry");
                if (!n.endsWith(".class")) continue;
                for (String s : selected)
                    need(!(n.startsWith("META-INF/versions/") && n.endsWith("/"+s)), "ambiguous multi-release owner");
                if (original && !selected.contains(n)) continue;
                safe(n);
                need(selected.contains(n), "unexpected candidate owner");
                byte[] bytes = zip.getInputStream(entry).readAllBytes();
                need(bytes.length <= 64*1024*1024, "oversize class");
                result.put(n, bytes);
            }
        }
        need(result.keySet().equals(selected), "incomplete selected closure");
        return result;
    }
    public static void main(String[] args) throws Exception {
        need(args.length == 3, "expected archive-manifest selected-entry-list new-output");
        Class<?> p = Class.forName("RecoveredClassVerifier$Parser");
        Class<?> s = Class.forName("RecoveredClassVerifier$Snapshot");
        parser = p.getDeclaredConstructor(byte[].class); parser.setAccessible(true);
        parse = p.getDeclaredMethod("parse"); parse.setAccessible(true);
        facts = s.getDeclaredMethod("facts"); facts.setAccessible(true);
        name = s.getDeclaredMethod("name"); name.setAccessible(true);
        json = Class.forName("RecoveredClassVerifier").getDeclaredMethod("json", Object.class); json.setAccessible(true);
        Set<String> selected = new TreeSet<>();
        for (String n : Files.readAllLines(Path.of(args[1]))) {
            safe(n); need(selected.add(n), "duplicate selection");
        }
        need(selected.size() == 2, "exact two novel network owners required");
        List<String> controls = new ArrayList<>();
        for (String bad : List.of("../x.class", "/x.class", "x\\y.class", "x:foo.class", "META-INF/versions/17/x.class")) {
            try { safe(bad); throw new AssertionError("accepted unsafe entry"); }
            catch (IllegalArgumentException expected) { controls.add(bad); }
        }
        List<Map<String,Object>> stages = new ArrayList<>();
        Map<String,byte[]> originals = null;
        for (String line : Files.readAllLines(Path.of(args[0]))) {
            String[] row = line.split("\t", -1);
            need(row.length == 3, "archive row shape");
            boolean original = row[0].equals("original");
            Map<String,byte[]> bytes = archive(Path.of(row[1]), row[2], original, selected);
            if (original) {
                need(originals == null, "original repeated"); originals = bytes;
            } else need(originals != null, "original row must precede candidates");
            List<Map<String,Object>> classes = new ArrayList<>();
            for (var entry : bytes.entrySet()) {
                SortedMap<String,String> fs = extract(entry.getKey(), entry.getValue());
                List<Map<String,String>> differences = new ArrayList<>();
                if (!original) {
                    SortedMap<String,String> os = extract(entry.getKey(), originals.get(entry.getKey()));
                    Set<String> keys = new TreeSet<>(os.keySet()); keys.addAll(fs.keySet());
                    for (String key : keys) if (!Objects.equals(os.get(key), fs.get(key)))
                        differences.add(Map.of("fact",key,"original",os.getOrDefault(key,"<absent>"),
                                               "recompiled",fs.getOrDefault(key,"<absent>")));
                }
                classes.add(Map.of("entry",entry.getKey(),"sha256",sha(entry.getValue()),"facts",fs,
                                   "all_differences_unclipped",differences));
            }
            stages.add(Map.of("stage",row[0],"archive",row[1],"archive_sha256",row[2],"classes",classes));
        }
        Path out = Path.of(args[2]); need(!Files.exists(out), "fresh output required");
        Files.writeString(out, (String) json.invoke(null, Map.of("schema","network-selected-full-facts-v9",
            "oracle_parser_source_unchanged",true,"all_selected_failures_retained",true,
            "target_classes_loaded_or_executed",false,"new_path_rejection_controls",controls,"stages",stages))+"\n",
            StandardOpenOption.CREATE_NEW);
        System.out.println("Full untruncated facts exported; stages="+stages.size()+"; sha256="+sha(Files.readAllBytes(out)));
    }
}
