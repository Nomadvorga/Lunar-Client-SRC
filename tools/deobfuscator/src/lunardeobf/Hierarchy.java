package lunardeobf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.objectweb.asm.ClassReader;

/** Who extends and implements whom, across the renamed JAR, the libraries and the JDK. */
final class Hierarchy implements AutoCloseable {
    private static final String[] UNKNOWN = new String[0];

    private final Function<String, String[]> ownClasses;
    private final List<Path> libraries;
    private List<ZipFile> open;
    private final Map<String, String[]> direct = new ConcurrentHashMap<>();
    private final Map<String, Set<String>> all = new ConcurrentHashMap<>();

    /**
     * @param ownClasses direct supertypes of a class of the JAR under its new name, or null for a
     *     class that is not part of the JAR
     */
    Hierarchy(Function<String, String[]> ownClasses, List<Path> libraries) {
        this.ownClasses = ownClasses;
        this.libraries = libraries;
    }

    /** True when {@code sub} extends or implements {@code sup}, directly or not. Unknown classes have no supertypes. */
    boolean isSubtype(String sub, String sup) {
        return !sub.equals(sup) && supertypes(sub).contains(sup);
    }

    private Set<String> supertypes(String name) {
        Set<String> known = all.get(name);
        if (known != null) {
            return known;
        }
        Set<String> found = new HashSet<>();
        List<String> todo = new ArrayList<>(List.of(name));
        while (!todo.isEmpty()) {
            for (String parent : direct(todo.remove(todo.size() - 1))) {
                if (found.add(parent)) {
                    todo.add(parent);
                }
            }
        }
        all.put(name, found);
        return found;
    }

    private String[] direct(String name) {
        String[] known = direct.get(name);
        if (known == null) {
            known = ownClasses.apply(name);
            if (known == null) {
                known = read(name);
            }
            direct.put(name, known);
        }
        return known;
    }

    private String[] read(String name) {
        try {
            byte[] bytes = libraryClass(name);
            return bytes == null ? UNKNOWN : parents(bytes);
        } catch (RuntimeException e) {
            return UNKNOWN;
        }
    }

    /** The class file of a library or JDK class, or null. */
    byte[] libraryClass(String name) {
        String entry = name + ".class";
        try {
            for (ZipFile zip : zips()) {
                ZipEntry found = zip.getEntry(entry);
                if (found != null) {
                    try (InputStream in = zip.getInputStream(found)) {
                        return in.readAllBytes();
                    }
                }
            }
            try (InputStream in = ClassLoader.getSystemResourceAsStream(entry)) {
                return in == null ? null : in.readAllBytes();
            }
        } catch (IOException | RuntimeException e) {
            return null;
        }
    }

    private static String[] parents(byte[] classBytes) {
        ClassReader reader = new ClassReader(classBytes);
        List<String> out = new ArrayList<>(List.of(reader.getInterfaces()));
        if (reader.getSuperName() != null) {
            out.add(reader.getSuperName());
        }
        return out.toArray(new String[0]);
    }

    private synchronized List<ZipFile> zips() {
        if (open == null) {
            open = new ArrayList<>();
            for (Path library : libraries) {
                try {
                    open.add(new ZipFile(library.toFile()));
                } catch (IOException e) {
                    // A library that cannot be read only means fewer known supertypes.
                }
            }
        }
        return open;
    }

    @Override public synchronized void close() {
        if (open != null) {
            for (ZipFile zip : open) {
                try {
                    zip.close();
                } catch (IOException ignored) {
                    // Nothing left to do with a read-only file.
                }
            }
            open = null;
        }
    }
}
