import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;
import java.util.regex.Pattern;
import java.util.zip.*;

/** Inert ZIP/classfile reader. Never defines, links, initializes or invokes target classes. */
public final class SbaStaticProbe {
    static final String BASE = "com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC";
    static final String SCHEMA = "com/lunarclient/apollo/mods/impl/ModSba";
    static final Pattern SBA = Pattern.compile("(?i)(^|[^a-z])sba([^a-z]|$)|skyblock.?addons|biscuit");
    record Method(String name, String descriptor, int access, byte[] code) {}
    record Klass(String entry, String name, String parent, List<String> interfaces, String sha, Object[] cp, int[] tags, List<Method> methods) {}
    static String csv(Object v) { return "\"" + String.valueOf(v).replace("\"", "\"\"") + "\""; }
    static String hash(byte[] b) throws Exception { return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(b)); }
    static String utf(Object[] cp, int i) { return (String)cp[i]; }
    static String owner(Object[] cp, int i) { return i == 0 ? "" : utf(cp, (Integer)cp[i]); }
    static void attributes(DataInputStream in) throws IOException {
        int n = in.readUnsignedShort();
        for (int i = 0; i < n; i++) { in.readUnsignedShort(); in.skipNBytes(Integer.toUnsignedLong(in.readInt())); }
    }
    static Klass parse(String entry, byte[] bytes) throws Exception {
        try (DataInputStream in = new DataInputStream(new ByteArrayInputStream(bytes))) {
            if (in.readInt() != 0xCAFEBABE) throw new IOException("Bad magic");
            in.readUnsignedShort(); in.readUnsignedShort();
            int n = in.readUnsignedShort(); Object[] cp = new Object[n]; int[] tags = new int[n];
            for (int i = 1; i < n; i++) {
                tags[i] = in.readUnsignedByte();
                switch (tags[i]) {
                    case 1 -> cp[i] = in.readUTF();
                    case 3, 4 -> in.skipNBytes(4);
                    case 5, 6 -> { in.skipNBytes(8); i++; }
                    case 7, 8, 16, 19, 20 -> cp[i] = in.readUnsignedShort();
                    case 9, 10, 11, 12, 17, 18 -> in.skipNBytes(4);
                    case 15 -> in.skipNBytes(3);
                    default -> throw new IOException("Unknown tag " + tags[i]);
                }
            }
            in.readUnsignedShort(); String name = owner(cp, in.readUnsignedShort()), parent = owner(cp, in.readUnsignedShort());
            int interfaceCount = in.readUnsignedShort(); List<String> interfaces = new ArrayList<>();
            for (int i = 0; i < interfaceCount; i++) interfaces.add(owner(cp, in.readUnsignedShort()));
            int fields = in.readUnsignedShort();
            for (int i = 0; i < fields; i++) { in.skipNBytes(6); attributes(in); }
            List<Method> methods = new ArrayList<>(); int methodCount = in.readUnsignedShort();
            for (int i = 0; i < methodCount; i++) {
                int access = in.readUnsignedShort(); String m = utf(cp, in.readUnsignedShort()), d = utf(cp, in.readUnsignedShort());
                byte[] code = null; int count = in.readUnsignedShort();
                for (int j = 0; j < count; j++) {
                    String attr = utf(cp, in.readUnsignedShort()); int len = in.readInt(); byte[] raw = in.readNBytes(len);
                    if (raw.length != len) throw new EOFException();
                    if (attr.equals("Code") && m.equals("getId") && d.equals("()Ljava/lang/String;")) {
                        try (DataInputStream c = new DataInputStream(new ByteArrayInputStream(raw))) {
                            c.readUnsignedShort(); c.readUnsignedShort(); code = c.readNBytes(c.readInt());
                        }
                    }
                }
                if (m.equals("getId") && d.equals("()Ljava/lang/String;")) methods.add(new Method(m, d, access, code));
            }
            attributes(in);
            if (in.available() != 0) throw new IOException("Trailing bytes");
            return new Klass(entry, name, parent, interfaces, hash(bytes), cp, tags, methods);
        }
    }
    static boolean nativeType(Klass k, Map<String,Klass> all) {
        Set<String> seen = new HashSet<>(); Deque<String> pending = new ArrayDeque<>(); pending.add(k.name);
        while (!pending.isEmpty()) {
            String name = pending.removeFirst(); if (name.isEmpty() || !seen.add(name)) continue;
            if (name.equals(BASE)) return true;
            Klass step = all.get(name); if (step == null) continue;
            pending.add(step.parent); pending.addAll(step.interfaces);
        }
        return false;
    }
    static String literal(Klass k, Method m) {
        byte[] b = m.code; if (b == null) return null;
        int index;
        if (b.length == 3 && (b[0] & 255) == 18 && (b[2] & 255) == 176) index = b[1] & 255;
        else if (b.length == 4 && (b[0] & 255) == 19 && (b[3] & 255) == 176) index = (b[1] & 255) * 256 + (b[2] & 255);
        else return null;
        return k.tags[index] == 8 ? utf(k.cp, (Integer)k.cp[index]) : null;
    }
    public static void main(String[] args) throws Exception {
        Path out = Path.of(args[1]); Files.createDirectories(out);
        Map<String,Klass> all = new TreeMap<>(); int failures = 0;
        try (ZipFile zip = new ZipFile(args[0])) {
            for (ZipEntry e : Collections.list(zip.entries()).stream().filter(e -> e.getName().endsWith(".class")).sorted(Comparator.comparing(ZipEntry::getName)).toList()) {
                try (InputStream stream = zip.getInputStream(e)) {
                    Klass k = parse(e.getName(), stream.readAllBytes());
                    if (all.put(k.name, k) != null) throw new IOException("Duplicate class identity " + k.name);
                } catch (Exception e1) { failures++; System.err.println(e.getName() + ": " + e1); }
            }
        }
        Klass schema = Objects.requireNonNull(all.get(SCHEMA), "Missing schema");
        Set<String> keys = new TreeSet<>();
        // Identifier-shaped, multiword SBA schema string constants only; no arbitrary string dump.
        for (int i = 1; i < schema.cp.length; i++) if (schema.tags[i] == 8) {
            String s = utf(schema.cp, (Integer)schema.cp[i]);
            if (s.matches("[a-z][a-z0-9]*(?:-[a-z0-9]+)+")) keys.add(s);
        }
        Set<String> variants = new TreeSet<>(keys);
        for (String s : keys) {
            variants.add(s.replace('-', '_').toUpperCase(Locale.ROOT));
            StringBuilder camel = new StringBuilder(); boolean upper = false;
            for (char c : s.toCharArray()) { if (c == '-') upper = true; else { camel.append(upper ? Character.toUpperCase(c) : c); upper = false; } }
            variants.add(camel.toString());
        }
        int sbaRows = 0, keyRows = 0, nativeCount = 0, getters = 0, literals = 0, nonliteral = 0, nativeSba = 0, ichor = 0;
        try (BufferedWriter exact = Files.newBufferedWriter(out.resolve("sba-constant-pool.csv"), StandardCharsets.UTF_8);
             BufferedWriter key = Files.newBufferedWriter(out.resolve("sba-option-key-overlap.csv"), StandardCharsets.UTF_8);
             BufferedWriter ids = Files.newBufferedWriter(out.resolve("native-id-getters.csv"), StandardCharsets.UTF_8);
             BufferedWriter types = Files.newBufferedWriter(out.resolve("native-types.csv"), StandardCharsets.UTF_8)) {
            exact.write("class_entry,class_sha256,cp_index,kind,value\n"); key.write("class_entry,class_sha256,cp_index,value\n");
            ids.write("owner,class_sha256,descriptor,access,code_hex,status,literal_id,normalized_literal\n");
            types.write("owner,parent,interfaces,class_sha256\n");
            for (Klass k : all.values()) {
                if (k.name.startsWith("com/moonsworth/lunar/ichor/")) ichor++;
                for (int i = 1; i < k.cp.length; i++) if (k.tags[i] == 1) {
                    String value = utf(k.cp, i);
                    String kind = value.contains(SCHEMA) ? "schema_owner" : SBA.matcher(value).find() ? "sba_name_or_token" : null;
                    if (kind != null) { exact.write(csv(k.entry)+","+csv(k.sha)+","+i+","+csv(kind)+","+csv(value)+"\n"); sbaRows++; }
                    if (variants.contains(value)) { key.write(csv(k.entry)+","+csv(k.sha)+","+i+","+csv(value)+"\n"); keyRows++; }
                }
                if (!nativeType(k, all)) continue;
                nativeCount++; types.write(csv(k.name)+","+csv(k.parent)+","+csv(String.join(";",k.interfaces))+","+csv(k.sha)+"\n");
                for (Method m : k.methods) {
                    getters++; String value = literal(k, m), normalized = value == null ? "" : value.replace('_', '-').toLowerCase(Locale.ROOT);
                    if (value == null) nonliteral++; else { literals++; if (normalized.equals("sba")) nativeSba++; }
                    ids.write(csv(k.name)+","+csv(k.sha)+","+csv(m.descriptor)+","+m.access+","+csv(m.code == null ? "" : HexFormat.of().formatHex(m.code))+","+csv(value == null ? "NON_LITERAL_OR_NO_CODE" : "EXACT_LDC_ARETURN")+","+csv(value == null ? "" : value)+","+csv(normalized)+"\n");
                }
            }
        }
        String summary = "{\n  \"parsed_classes\": "+all.size()+",\n  \"failures\": "+failures+",\n  \"sba_cp_rows\": "+sbaRows+",\n  \"schema_multiword_keys\": "+keys.size()+",\n  \"key_overlap_rows\": "+keyRows+",\n  \"native_types_including_base\": "+nativeCount+",\n  \"native_getId_declarations\": "+getters+",\n  \"literal_getId_declarations\": "+literals+",\n  \"nonliteral_or_abstract_getId\": "+nonliteral+",\n  \"literal_normalized_sba\": "+nativeSba+",\n  \"ichor_implementation_classes\": "+ichor+"\n}\n";
        Files.writeString(out.resolve("probe-summary.json"), summary, StandardCharsets.UTF_8); System.out.print(summary);
        if (failures != 0) throw new IOException("Incomplete scan");
    }
}
