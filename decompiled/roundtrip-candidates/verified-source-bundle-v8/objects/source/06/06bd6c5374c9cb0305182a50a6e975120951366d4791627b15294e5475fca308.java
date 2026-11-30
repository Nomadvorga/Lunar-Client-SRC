import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.zip.*;

/** Offline original-byte inspection; never defines any target class. */
public final class PayloadOriginalScan {
    public static void main(String[] args) throws Exception {
        List<Object> rows = new ArrayList<>();
        try (ZipFile z = new ZipFile(args[0])) {
            Set<String> seen = new HashSet<>();
            for (ZipEntry e : Collections.list(z.entries())) {
                if (!seen.add(e.getName())) throw new IllegalArgumentException("Duplicate original ZIP entry");
            }
            for (String owner : Files.readAllLines(Path.of(args[1]), StandardCharsets.UTF_8)) {
                if (owner.isBlank()) continue;
                List<Object> classes = new ArrayList<>();
                for (ZipEntry e : Collections.list(z.entries())) {
                    String n = e.getName();
                    if (!(n.equals(owner + ".class") || (n.startsWith(owner + "$") && n.endsWith(".class")))) continue;
                    byte[] bytes = EventEvidence.original(z, n);
                    Object diagnostic = null;
                    int facts = 0;
                    try { facts = EventEvidence.strict(bytes).size(); }
                    catch (Exception ex) {
                        Throwable t=ex; while(t.getCause()!=null)t=t.getCause();
                        diagnostic=t.toString();
                    }
                    classes.add(EventEvidence.obj("entry", n, "sha256", EventEvidence.sha(bytes),
                        "bytes", bytes.length, "parserSupported", diagnostic==null,
                        "parserDiagnostic", diagnostic, "strictFactCount", facts,
                        "originalSnapshot", EventEvidence.snapshot(EventEvidence.node(bytes))));
                }
                if(classes.isEmpty())throw new IllegalArgumentException("Missing original unit " + owner);
                rows.add(EventEvidence.obj("sourceOwner",owner,"allOriginalClasses",classes));
            }
        }
        EventEvidence.write(Path.of(args[2]), EventEvidence.obj("role","ORIGINAL_BYTE_INSPECTION_ONLY",
            "targetClassesLoadedOrExecuted",false,"sourceUnits",rows));
    }
}
