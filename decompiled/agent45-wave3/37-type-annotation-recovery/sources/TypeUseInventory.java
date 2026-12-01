import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.jar.*;

/** Task-owned read-only inventory runner for the existing TypeAnnotationAudit parser. */
public final class TypeUseInventory {
    private static byte[] read(JarFile jar, JarEntry entry) throws IOException {
        try (InputStream in = jar.getInputStream(entry)) {
            return in.readAllBytes();
        }
    }

    public static void main(String[] args) throws Exception {
        if (args.length != 2) throw new IllegalArgumentException("<original-jar> <output-json>");
        Path jarPath = Path.of(args[0]);
        Path output = Path.of(args[1]);
        List<Object> rows = new ArrayList<>();
        int classEntries = 0, parsed = 0, withTypeUse = 0, unresolved = 0;
        try (JarFile jar = new JarFile(jarPath.toFile(), false)) {
            List<JarEntry> entries = Collections.list(jar.entries());
            entries.sort(Comparator.comparing(JarEntry::getName));
            for (JarEntry entry : entries) {
                String name = entry.getName();
                if (entry.isDirectory() || !name.endsWith(".class") || name.indexOf("/") < 0) continue;
                classEntries++;
                String owner = name.substring(0, name.length() - 6);
                byte[] bytes = read(jar, entry);
                try {
                    TypeAnnotationAudit.Model model = TypeAnnotationAudit.parse(bytes, owner, "all");
                    parsed++;
                    if (model.annotationCount == 0) continue;
                    withTypeUse++;
                    rows.add(TypeAnnotationAudit.map("entry", name, "owner", owner,
                            "bytes", bytes.length, "sha256", TypeAnnotationAudit.sha(bytes),
                            "selected_attribute_count", model.attributeCount,
                            "selected_annotation_count", model.annotationCount,
                            "selected_inventory", model.scopes));
                } catch (RuntimeException ex) {
                    unresolved++;
                }
            }
        }
        Map<String, Object> result = TypeAnnotationAudit.map(
                "schema", "agent45-task37-type-use-inventory-v1",
                "jar", jarPath.toAbsolutePath().normalize().toString().replace('\\', '/'),
                "class_entries_seen", classEntries,
                "classes_parsed_by_existing_audit", parsed,
                "classes_with_type_annotations", withTypeUse,
                "classes_unresolved_by_existing_audit", unresolved,
                "rows", rows);
        Files.createDirectories(output.toAbsolutePath().getParent());
        Files.writeString(output, TypeAnnotationAudit.json(result) + "\n");
        System.out.println(TypeAnnotationAudit.json(TypeAnnotationAudit.map(
                "output", output.toString().replace('\\', '/'),
                "class_entries_seen", classEntries,
                "classes_parsed_by_existing_audit", parsed,
                "classes_with_type_annotations", withTypeUse,
                "classes_unresolved_by_existing_audit", unresolved)));
    }
}
