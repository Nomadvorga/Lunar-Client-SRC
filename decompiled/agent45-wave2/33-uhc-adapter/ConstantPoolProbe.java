import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;
import java.util.zip.*;

/** Static classfile reading only. Does not define or initialize supplied classes. */
public class ConstantPoolProbe {
    static String csv(String value) { return "\"" + value.replace("\"", "\"\"") + "\""; }
    static String hash(byte[] bytes) throws Exception {
        return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(bytes));
    }
    public static void main(String[] args) throws Exception {
        Path jar = Path.of(args[0]), output = Path.of(args[1]);
        Set<String> exact = Set.of("uhc-overlay", "UHC_OVERLAY", "UhcOverlay",
            "gold-ingot-scale", "gold-nugget-scale", "gold-ore-scale", "gold-apple-scale", "skull-scale");
        String apolloOwner = "com/lunarclient/apollo/mods/impl/ModUhcOverlay";
        int classes = 0, failures = 0, rows = 0;
        try (ZipFile zip = new ZipFile(jar.toFile());
             BufferedWriter writer = Files.newBufferedWriter(output, StandardCharsets.UTF_8)) {
            writer.write("class_entry,class_sha256,cp_index,match_kind,value\n");
            List<? extends ZipEntry> entries = Collections.list(zip.entries()).stream()
                .filter(e -> e.getName().endsWith(".class")).sorted(Comparator.comparing(ZipEntry::getName)).toList();
            for (ZipEntry entry : entries) {
                classes++;
                byte[] bytes = zip.getInputStream(entry).readAllBytes();
                try (DataInputStream input = new DataInputStream(new ByteArrayInputStream(bytes))) {
                    if (input.readInt() != 0xCAFEBABE) throw new IOException("Bad class magic");
                    input.readUnsignedShort(); input.readUnsignedShort();
                    int count = input.readUnsignedShort();
                    for (int i = 1; i < count; i++) {
                        int tag = input.readUnsignedByte();
                        switch (tag) {
                            case 1 -> {
                                String value = input.readUTF();
                                String kind = exact.contains(value) ? "exact_utf8" :
                                    value.contains(apolloOwner) ? "apollo_owner_utf8" : null;
                                if (kind != null) {
                                    writer.write(csv(entry.getName()) + "," + csv(hash(bytes)) + "," + i + "," + csv(kind) + "," + csv(value) + "\n");
                                    rows++;
                                }
                            }
                            case 3, 4 -> input.skipNBytes(4);
                            case 5, 6 -> { input.skipNBytes(8); i++; }
                            case 7, 8, 16, 19, 20 -> input.skipNBytes(2);
                            case 9, 10, 11, 12, 17, 18 -> input.skipNBytes(4);
                            case 15 -> input.skipNBytes(3);
                            default -> throw new IOException("Unsupported cp tag " + tag);
                        }
                    }
                } catch (Exception e) {
                    failures++;
                    System.err.println(entry.getName() + ": " + e);
                }
            }
        }
        System.out.println("classes=" + classes + " failures=" + failures + " matching_cp_rows=" + rows);
        if (failures != 0) throw new IOException("Incomplete constant-pool scan");
    }
}
