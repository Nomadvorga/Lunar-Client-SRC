package dev.renderhud.cosmetics.rigid;

import java.nio.charset.StandardCharsets;
import java.util.jar.JarFile;

/** Read-only original-class locator; does not load or initialize any client class. */
public final class OriginalRigidScan {
    public static void main(String[] args) throws Exception {
        try (var jar = new JarFile(args[0])) {
            for (var entry : jar.stream().filter(e -> e.getName().endsWith(".class")).toList()) {
                byte[] bytes;
                try (var input = jar.getInputStream(entry)) { bytes = input.readAllBytes(); }
                String text = new String(bytes, StandardCharsets.ISO_8859_1);
                for (int i = 1; i < args.length; i++) if (text.contains(args[i])) {
                    System.out.println(entry.getName()); break;
                }
            }
        }
    }
}
