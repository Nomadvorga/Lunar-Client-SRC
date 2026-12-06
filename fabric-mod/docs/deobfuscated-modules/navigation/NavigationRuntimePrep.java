package dev.renderhud.deobfuscated.navigation;

import net.fabricmc.loader.impl.transformer.PackageAccessFixer;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.Opcodes;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;

/** Test runtime only: applies Fabric Loader's normal named-game package access fix. */
public final class NavigationRuntimePrep {
    public static void main(String[] args) throws Exception {
        Path directory = Path.of(args[0]); Files.createDirectories(directory);
        for (int i = 1; i < args.length; i++) {
            Path source = Path.of(args[i]), output = directory.resolve(source.getFileName());
            try (var in = new ZipInputStream(Files.newInputStream(source)); var out = new ZipOutputStream(Files.newOutputStream(output))) {
                for (ZipEntry entry; (entry = in.getNextEntry()) != null;) {
                    byte[] bytes = in.readAllBytes();
                    if (entry.getName().endsWith(".class")) {
                        var writer = new ClassWriter(0);
                        new ClassReader(bytes).accept(new PackageAccessFixer(Opcodes.ASM9, writer), 0);
                        bytes = writer.toByteArray();
                    }
                    out.putNextEntry(new ZipEntry(entry.getName())); out.write(bytes); out.closeEntry();
                }
            }
        }
        System.out.println("Prepared temporary named Minecraft jars with Fabric PackageAccessFixer; production jars are unchanged.");
    }
}
