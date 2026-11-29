/* Read-only classfile inventory. Never defines, loads or rewrites target classes. */
import java.io.*;
import java.nio.file.*;
import java.security.*;
import java.util.*;

public final class InspectMetadata {
    private static final class Reader {
        final DataInputStream in;
        final Object[] cp;
        Reader(byte[] bytes) throws IOException {
            in = new DataInputStream(new ByteArrayInputStream(bytes));
            if (in.readInt() != 0xcafebabe) throw new IOException("not a classfile");
            minor = in.readUnsignedShort();
            major = in.readUnsignedShort();
            cp = new Object[in.readUnsignedShort()];
            for (int i = 1; i < cp.length; i++) {
                int tag = in.readUnsignedByte();
                switch (tag) {
                    case 1 -> cp[i] = in.readUTF();
                    case 3, 4 -> in.skipNBytes(4);
                    case 5, 6 -> { in.skipNBytes(8); i++; }
                    case 7 -> cp[i] = in.readUnsignedShort();
                    case 8, 16, 19, 20 -> in.skipNBytes(2);
                    case 9, 10, 11, 12, 17, 18 -> in.skipNBytes(4);
                    case 15 -> in.skipNBytes(3);
                    default -> throw new IOException("unknown constant pool tag " + tag);
                }
            }
        }
        int major, minor;
        String utf(int index) { return (String) cp[index]; }
        String type(int index) { return index == 0 ? null : utf((Integer)cp[index]); }
        List<Map<String,Object>> attributes() throws IOException {
            int count = in.readUnsignedShort();
            List<Map<String,Object>> result = new ArrayList<>();
            for (int i = 0; i < count; i++) {
                String name = utf(in.readUnsignedShort());
                long length = Integer.toUnsignedLong(in.readInt());
                Map<String,Object> item = new LinkedHashMap<>();
                item.put("name", name); item.put("length", length);
                if (name.equals("Signature") && length == 2) item.put("signature", utf(in.readUnsignedShort()));
                else in.skipNBytes(length);
                result.add(item);
            }
            return result;
        }
        List<Map<String,Object>> members() throws IOException {
            int count = in.readUnsignedShort();
            List<Map<String,Object>> result = new ArrayList<>();
            for (int i = 0; i < count; i++) {
                int access = in.readUnsignedShort();
                Map<String,Object> item = new LinkedHashMap<>();
                item.put("access", String.format("0x%04x", access));
                item.put("synthetic", (access & 0x1000) != 0);
                item.put("name", utf(in.readUnsignedShort()));
                item.put("descriptor", utf(in.readUnsignedShort()));
                item.put("attributes", attributes());
                result.add(item);
            }
            return result;
        }
        Map<String,Object> read(Path path, byte[] bytes) throws Exception {
            Map<String,Object> result = new LinkedHashMap<>();
            result.put("path", path.toString().replace('\\','/'));
            result.put("sha256", HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(bytes)));
            result.put("major", major); result.put("minor", minor);
            result.put("access", String.format("0x%04x", in.readUnsignedShort()));
            result.put("name", type(in.readUnsignedShort()));
            result.put("superclass", type(in.readUnsignedShort()));
            int count = in.readUnsignedShort();
            List<String> interfaces = new ArrayList<>();
            for (int i = 0; i < count; i++) interfaces.add(type(in.readUnsignedShort()));
            result.put("interfaces", interfaces);
            result.put("fields", members()); result.put("methods", members());
            List<Map<String,Object>> attributes = attributes();
            result.put("attributes", attributes);
            result.put("has_Record_attribute", attributes.stream().anyMatch(a -> a.get("name").equals("Record")));
            if (in.read() != -1) throw new IOException("trailing bytes");
            return result;
        }
    }
    private static String json(Object value) {
        if (value == null) return "null";
        if (value instanceof Map<?,?> map) {
            List<String> items = new ArrayList<>();
            map.forEach((k,v) -> items.add(json(k.toString()) + ":" + json(v)));
            return "{" + String.join(",", items) + "}";
        }
        if (value instanceof Collection<?> collection) return "[" + String.join(",", collection.stream().map(InspectMetadata::json).toList()) + "]";
        if (value instanceof Number || value instanceof Boolean) return value.toString();
        String s = value.toString();
        StringBuilder out = new StringBuilder("\"");
        for (char c : s.toCharArray()) {
            switch (c) {
                case '"' -> out.append("\\\"");
                case '\\' -> out.append("\\\\");
                case '\n' -> out.append("\\n");
                case '\r' -> out.append("\\r");
                case '\t' -> out.append("\\t");
                default -> { if (c < 32) out.append(String.format("\\u%04x", (int)c)); else out.append(c); }
            }
        }
        return out.append('"').toString();
    }
    public static void main(String[] args) throws Exception {
        List<Map<String,Object>> result = new ArrayList<>();
        for (String arg : args) {
            Path root = Path.of(arg);
            try (var paths = Files.walk(root)) {
                for (Path path : paths.filter(p -> Files.isRegularFile(p) && p.toString().endsWith(".class")).sorted().toList()) {
                    byte[] bytes = Files.readAllBytes(path);
                    result.add(new Reader(bytes).read(path, bytes));
                }
            }
        }
        System.out.println(json(result));
    }
}
