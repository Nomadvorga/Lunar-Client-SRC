package dev.renderhud.cosmetics.indexed;

import java.nio.charset.StandardCharsets;
import java.util.jar.JarFile;

/** Read-only constant-pool locator. Never loads client classes. */
public final class IndexedSourceScan {
    public static void main(String[] args) throws Exception {
        try (var jar = new JarFile(args[0])) {
            for (var entry : jar.stream().filter(e -> e.getName().endsWith(".class")).toList()) {
                byte[] bytes;
                try (var in = jar.getInputStream(entry)) { bytes = in.readAllBytes(); }
                String text = new String(bytes, StandardCharsets.ISO_8859_1);
                for (int i = 1; i < args.length; i++) if (text.contains(args[i])) {
                    System.out.println(entry.getName()); break;
                }
            }
        }
    }
}
