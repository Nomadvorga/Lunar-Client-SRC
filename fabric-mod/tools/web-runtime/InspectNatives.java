import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/** JDK-only PE import inspection for auditing the exact copied Windows dependency closure. */
public final class InspectNatives {
    public static void main(String[] args) throws Exception {
        try (var files = Files.list(Path.of(args[0]))) {
            for (Path file : files.filter(p -> p.toString().endsWith(".dll")).sorted().toList()) {
                byte[] data = Files.readAllBytes(file);
                ByteBuffer pe = ByteBuffer.wrap(data).order(ByteOrder.LITTLE_ENDIAN);
                int header = pe.getInt(0x3C);
                if (pe.getInt(header) != 0x4550) throw new IllegalArgumentException("Invalid PE: " + file);
                int machine = pe.getShort(header + 4) & 0xFFFF;
                int optional = header + 24;
                int sections = optional + (pe.getShort(header + 20) & 0xFFFF);
                int count = pe.getShort(header + 6) & 0xFFFF;
                if (machine != 0x8664 || (pe.getShort(optional) & 0xFFFF) != 0x20B) {
                    throw new IllegalArgumentException("Not an x86-64 PE32+ DLL: " + file);
                }
                List<String> imports = new ArrayList<>();
                int importRva = pe.getInt(optional + 112 + 8);
                if (importRva != 0) {
                    int table = offset(pe, sections, count, importRva);
                    for (int p = table; pe.getInt(p + 12) != 0; p += 20) {
                        imports.add(string(data, offset(pe, sections, count, pe.getInt(p + 12))));
                    }
                }
                int delayRva = pe.getInt(optional + 112 + 13 * 8);
                if (delayRva != 0) {
                    int table = offset(pe, sections, count, delayRva);
                    for (int p = table; pe.getInt(p + 4) != 0; p += 32) {
                        if ((pe.getInt(p) & 1) == 0) throw new IllegalArgumentException("Unsupported delay-load VA descriptor");
                        imports.add("delay:" + string(data, offset(pe, sections, count, pe.getInt(p + 4))));
                    }
                }
                System.out.println(file.getFileName() + " PE=x86-64 imports=" + imports);
            }
        }
    }

    private static int offset(ByteBuffer pe, int sections, int count, int rva) {
        for (int i = 0; i < count; i++) {
            int section = sections + i * 40;
            int start = pe.getInt(section + 12);
            int size = Math.max(pe.getInt(section + 8), pe.getInt(section + 16));
            if (rva >= start && rva - start < size) return pe.getInt(section + 20) + rva - start;
        }
        throw new IllegalArgumentException("PE RVA outside sections");
    }

    private static String string(byte[] data, int start) {
        int end = start;
        while (data[end] != 0) end++;
        return new String(data, start, end - start, StandardCharsets.US_ASCII);
    }
}
