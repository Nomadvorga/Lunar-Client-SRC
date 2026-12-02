package lunardeobf;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.objectweb.asm.AnnotationVisitor;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.FieldVisitor;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.TypePath;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.commons.Remapper;
import org.objectweb.asm.tree.AnnotationNode;
import org.objectweb.asm.tree.ClassNode;

/**
 * Finds the libraries the JAR was compiled against but does not contain. Sources cannot be
 * recompiled without them. Real JARs only: local caches first, then Maven for known packages.
 */
final class Deps {
    static final class Scan {
        /** Classes referenced by the JAR that neither it nor the JDK provides. */
        final Set<String> missing = new TreeSet<>();
        /**
         * Annotations the JAR bundles in a version older than the code was compiled against: they are
         * used as type annotations but their bundled class does not allow that.
         */
        final Set<String> staleAnnotations = new TreeSet<>();
    }

    static final class Resolved {
        /** Go before the JAR on the classpath, to replace its stale annotation classes. */
        final List<Path> first = new ArrayList<>();
        final List<Path> jars = new ArrayList<>();
        final Set<String> unresolved = new TreeSet<>();

        Resolved(Scan scan) {
            unresolved.addAll(scan.missing);
        }
    }

    private Deps() {
    }

    /** Every class name any class of the JAR mentions. */
    static Set<String> referenced(JarIndex index) {
        Set<String> referenced = ConcurrentHashMap.newKeySet();
        index.classes.keySet().parallelStream().forEach(name -> {
            Set<String> local = new HashSet<>();
            // A writer as the receiver: without one the remapper skips method bodies and annotation values.
            new ClassReader(index.bytes(name)).accept(new ClassRemapper(new ClassWriter(0), new Remapper(Opcodes.ASM9) {
                @Override public String map(String internalName) {
                    local.add(internalName);
                    return internalName;
                }
            }), ClassReader.SKIP_FRAMES | ClassReader.SKIP_DEBUG);
            referenced.addAll(local);
        });
        return referenced;
    }

    /**
     * The classes the JAR names only as values of annotations, as in {@code @Repeatable(Tags.class)},
     * that neither it, the JDK nor one of the libraries provides. A source that carries such an
     * annotation needs a class of that name; no library is looked for on their account.
     */
    static Set<String> literals(JarIndex index, java.util.Collection<Path> jars) {
        Set<String> named = ConcurrentHashMap.newKeySet();
        index.classes.keySet().parallelStream().forEach(name -> {
            ClassNode node = new ClassNode();
            new ClassReader(index.bytes(name)).accept(node, ClassReader.SKIP_CODE | ClassReader.SKIP_DEBUG | ClassReader.SKIP_FRAMES);
            Stubs.literals(node, (annotation, element, className) -> named.add(className));
        });
        ClassLoader platform = ClassLoader.getPlatformClassLoader();
        Set<String> missing = new TreeSet<>();
        for (String name : named) {
            if (index.contains(name)) {
                continue;
            }
            try {
                Class.forName(name.replace('/', '.'), false, platform);
            } catch (ClassNotFoundException | LinkageError e) {
                missing.add(name);
            }
        }
        for (Path jar : jars) {
            if (missing.isEmpty()) {
                break;
            }
            try (ZipFile zip = new ZipFile(jar.toFile())) {
                missing.removeIf(name -> zip.getEntry(name + ".class") != null);
            } catch (IOException | RuntimeException e) {
                // A library that cannot be read provides nothing.
            }
        }
        return missing;
    }

    static Scan scan(JarIndex index) {
        Scan scan = new Scan();
        Set<String> referenced = ConcurrentHashMap.newKeySet();
        Set<String> typeAnnotations = ConcurrentHashMap.newKeySet();
        index.classes.keySet().parallelStream().forEach(name -> {
            Set<String> local = new HashSet<>();
            ClassVisitor collector = new ClassVisitor(Opcodes.ASM9) {
                @Override public AnnotationVisitor visitTypeAnnotation(int ref, TypePath path, String desc, boolean visible) {
                    typeAnnotations.add(desc);
                    return null;
                }

                @Override public FieldVisitor visitField(int access, String n, String d, String s, Object v) {
                    return new FieldVisitor(Opcodes.ASM9) {
                        @Override public AnnotationVisitor visitTypeAnnotation(int ref, TypePath path, String desc, boolean visible) {
                            typeAnnotations.add(desc);
                            return null;
                        }
                    };
                }

                @Override public MethodVisitor visitMethod(int access, String n, String d, String s, String[] e) {
                    return new MethodVisitor(Opcodes.ASM9) {
                        @Override public AnnotationVisitor visitTypeAnnotation(int ref, TypePath path, String desc, boolean visible) {
                            typeAnnotations.add(desc);
                            return null;
                        }
                    };
                }
            };
            new ClassReader(index.bytes(name)).accept(new ClassRemapper(collector, new Remapper(Opcodes.ASM9) {
                @Override public String map(String internalName) {
                    local.add(internalName);
                    return internalName;
                }
            }), ClassReader.SKIP_FRAMES | ClassReader.SKIP_DEBUG);
            referenced.addAll(local);
        });
        ClassLoader platform = ClassLoader.getPlatformClassLoader();
        for (String name : referenced) {
            if (index.contains(name) || name.startsWith("[")) {
                continue;
            }
            try {
                Class.forName(name.replace('/', '.'), false, platform);
            } catch (ClassNotFoundException | LinkageError e) {
                scan.missing.add(name);
            }
        }
        for (String desc : typeAnnotations) {
            if (!desc.startsWith("L")) {
                continue;
            }
            String name = desc.substring(1, desc.length() - 1);
            byte[] bytes = index.bytes(name);
            if (bytes != null && !allowsTypeUse(bytes)) {
                scan.staleAnnotations.add(name);
            }
        }
        return scan;
    }

    private static boolean allowsTypeUse(byte[] annotationClass) {
        ClassNode node = new ClassNode();
        new ClassReader(annotationClass).accept(node, ClassReader.SKIP_CODE);
        List<AnnotationNode> annotations = new ArrayList<>();
        if (node.visibleAnnotations != null) {
            annotations.addAll(node.visibleAnnotations);
        }
        for (AnnotationNode a : annotations) {
            if (a.desc.equals("Ljava/lang/annotation/Target;") && a.values != null) {
                return String.valueOf(flatten(a.values)).contains("TYPE_USE");
            }
        }
        return false;
    }

    private static String flatten(Object value) {
        if (value instanceof List<?> list) {
            StringBuilder out = new StringBuilder();
            for (Object item : list) {
                out.append(flatten(item)).append(' ');
            }
            return out.toString();
        }
        if (value instanceof String[] parts) {
            return String.join(".", parts);
        }
        return String.valueOf(value);
    }

    static List<Path> defaultRoots(Config config) {
        String home = System.getProperty("user.home", "");
        List<Path> roots = new ArrayList<>(config.depDirs);
        roots.add(config.toolDir.resolve("deps"));
        Path repo = config.toolDir.resolve("../..").normalize();
        if (Files.exists(repo.resolve(".git"))) {
            roots.add(repo);
        }
        roots.add(Path.of(home, ".gradle", "caches", "modules-2", "files-2.1"));
        roots.add(Path.of(home, ".m2", "repository"));
        roots.add(Path.of(home, ".lunarclient", "offline"));
        String appData = System.getenv("APPDATA");
        if (appData != null) {
            roots.add(Path.of(appData, ".minecraft", "libraries"));
        }
        roots.add(Path.of(home, "Library", "Application Support", "minecraft", "libraries"));
        roots.add(Path.of(home, ".minecraft", "libraries"));
        return roots;
    }

    /** Every JAR under the local cache directories, except this tool's own outputs. */
    static Set<Path> localJars(Config config, Consumer<String> log) {
        Set<Path> jars = new LinkedHashSet<>();
        Path workReal = config.work.toAbsolutePath().normalize();
        for (Path root : defaultRoots(config)) {
            if (!Files.isDirectory(root)) {
                continue;
            }
            try {
                Files.walkFileTree(root, Set.of(), 12, new java.nio.file.SimpleFileVisitor<Path>() {
                    @Override
                    public java.nio.file.FileVisitResult preVisitDirectory(Path dir, java.nio.file.attribute.BasicFileAttributes attrs) {
                        String name = dir.getFileName() == null ? "" : dir.getFileName().toString();
                        // A Java installation is no library: its rt.jar ahead of the running JDK's classes
                        // would show a decompiler the Java 8 API in place of the one the code was built for.
                        boolean skip = name.equals("node_modules") || dir.toAbsolutePath().normalize().startsWith(workReal)
                                || Files.exists(dir.resolve("bin").resolve("java")) || Files.exists(dir.resolve("bin").resolve("java.exe"));
                        return skip ? java.nio.file.FileVisitResult.SKIP_SUBTREE : java.nio.file.FileVisitResult.CONTINUE;
                    }

                    @Override
                    public java.nio.file.FileVisitResult visitFile(Path file, java.nio.file.attribute.BasicFileAttributes attrs) {
                        String name = file.getFileName() == null ? "" : file.getFileName().toString();
                        if (name.endsWith(".jar") && !name.endsWith("-sources.jar") && !name.endsWith("-javadoc.jar")
                                && !file.toAbsolutePath().normalize().equals(config.jar.toAbsolutePath().normalize())) {
                            jars.add(file);
                        }
                        return java.nio.file.FileVisitResult.CONTINUE;
                    }

                    @Override
                    public java.nio.file.FileVisitResult visitFileFailed(Path file, IOException e) {
                        return java.nio.file.FileVisitResult.CONTINUE;
                    }
                });
            } catch (IOException | RuntimeException e) {
                log.accept("  could not read " + root + ": " + e.getMessage());
            }
        }
        return jars;
    }

    /**
     * Picks, from the given JARs, the fewest that provide the classes still missing, and one that
     * carries current versions of the stale annotations. Adds to {@code resolved}.
     */
    static void cover(Scan scan, java.util.Collection<Path> jars, Resolved resolved) {
        Set<String> missing = new TreeSet<>(resolved.unresolved);
        Map<Path, Set<String>> provides = new ConcurrentHashMap<>();
        Map<Path, Boolean> fresh = new ConcurrentHashMap<>();
        jars.parallelStream().forEach(jar -> {
            Set<String> hits = new HashSet<>();
            boolean freshAnnotations = false;
            try (ZipFile zip = new ZipFile(jar.toFile())) {
                for (Enumeration<? extends ZipEntry> e = zip.entries(); e.hasMoreElements();) {
                    ZipEntry entry = e.nextElement();
                    String name = entry.getName();
                    if (!name.endsWith(".class")) {
                        continue;
                    }
                    String className = name.substring(0, name.length() - 6);
                    if (missing.contains(className)) {
                        hits.add(className);
                    } else if (!freshAnnotations && scan.staleAnnotations.contains(className)) {
                        try (InputStream in = zip.getInputStream(entry)) {
                            freshAnnotations = allowsTypeUse(in.readAllBytes());
                        }
                    }
                }
            } catch (IOException | RuntimeException e) {
                return;
            }
            if (!hits.isEmpty()) {
                provides.put(jar, hits);
            }
            if (freshAnnotations) {
                fresh.put(jar, true);
            }
        });
        Set<String> remaining = new TreeSet<>(missing);
        while (!remaining.isEmpty()) {
            Path best = null;
            int bestCount = 0;
            for (Map.Entry<Path, Set<String>> e : provides.entrySet()) {
                int count = 0;
                for (String name : e.getValue()) {
                    if (remaining.contains(name)) {
                        count++;
                    }
                }
                // Ties go to the later file name, which is usually the newer version.
                if (count > bestCount || count == bestCount && count > 0
                        && e.getKey().getFileName().toString().compareTo(best.getFileName().toString()) > 0) {
                    best = e.getKey();
                    bestCount = count;
                }
            }
            if (best == null) {
                break;
            }
            resolved.jars.add(best);
            remaining.removeAll(provides.get(best));
        }
        if (resolved.first.isEmpty() && !scan.staleAnnotations.isEmpty() && !fresh.isEmpty()) {
            List<Path> candidates = new ArrayList<>(fresh.keySet());
            candidates.sort((x, y) -> y.getFileName().toString().compareTo(x.getFileName().toString()));
            resolved.first.add(candidates.get(0));
        }
        resolved.unresolved.clear();
        resolved.unresolved.addAll(remaining);
    }

    /**
     * Downloads libraries for packages still missing, from the table in deps-maven.txt:
     * a package prefix, Maven coordinates and optionally a repository URL per line.
     */
    static List<Path> download(Set<String> unresolved, boolean needAnnotations, Config config, Consumer<String> log) {
        Path table = config.toolDir.resolve("deps-maven.txt");
        List<Path> downloaded = new ArrayList<>();
        if (!Files.isRegularFile(table)) {
            return downloaded;
        }
        List<String> lines;
        try {
            lines = Files.readAllLines(table, StandardCharsets.UTF_8);
        } catch (IOException e) {
            return downloaded;
        }
        Path dir = config.work.resolve("deps");
        Set<String> wanted = new LinkedHashSet<>();
        for (String line : lines) {
            String[] parts = line.trim().split("\\s+");
            if (line.isBlank() || line.startsWith("#") || parts.length < 2) {
                continue;
            }
            boolean needed = parts[0].equals("@type-annotations") ? needAnnotations
                    : unresolved.stream().anyMatch(name -> name.startsWith(parts[0]));
            if (needed) {
                wanted.add(parts[1] + " " + (parts.length > 2 ? parts[2] : "https://repo1.maven.org/maven2"));
            }
        }
        if (wanted.isEmpty()) {
            return downloaded;
        }
        HttpClient client = HttpClient.newBuilder().followRedirects(HttpClient.Redirect.NORMAL)
                .connectTimeout(Duration.ofSeconds(15)).build();
        for (String entry : wanted) {
            String[] parts = entry.split(" ");
            String[] gav = parts[0].split(":");
            if (gav.length != 3) {
                continue;
            }
            String fileName = gav[1] + "-" + gav[2] + ".jar";
            Path target = dir.resolve(fileName);
            if (Files.isRegularFile(target)) {
                downloaded.add(target);
                continue;
            }
            String url = parts[1] + "/" + gav[0].replace('.', '/') + "/" + gav[1] + "/" + gav[2] + "/" + fileName;
            try {
                fetch(client, url, target);
                downloaded.add(target);
                log.accept("  downloaded " + parts[0]);
            } catch (IOException | InterruptedException e) {
                log.accept("  could not download " + parts[0] + ": " + e.getMessage());
                if (e instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }
        return downloaded;
    }

    static void fetch(HttpClient client, String url, Path target) throws IOException, InterruptedException {
        fetch(client, url, target, Duration.ofMinutes(3));
    }

    static void fetch(HttpClient client, String url, Path target, Duration timeout) throws IOException, InterruptedException {
        Files.createDirectories(target.toAbsolutePath().getParent());
        Path temp = target.resolveSibling(target.getFileName() + ".part");
        HttpResponse<Path> response = client.send(
                HttpRequest.newBuilder(URI.create(url)).timeout(timeout).build(),
                HttpResponse.BodyHandlers.ofFile(temp));
        if (response.statusCode() != 200) {
            Files.deleteIfExists(temp);
            throw new IOException("HTTP " + response.statusCode() + " for " + url);
        }
        Files.move(temp, target, StandardCopyOption.REPLACE_EXISTING);
    }

    static List<String> summarise(Set<String> classes) {
        Map<String, Integer> byPackage = new java.util.TreeMap<>();
        for (String name : classes) {
            String[] parts = name.split("/");
            String pkg = String.join("/", java.util.Arrays.copyOf(parts, Math.min(3, Math.max(1, parts.length - 1))));
            byPackage.merge(pkg, 1, Integer::sum);
        }
        List<String> out = new ArrayList<>();
        byPackage.forEach((pkg, count) -> out.add(pkg.replace('/', '.') + " (" + count + ")"));
        Collections.sort(out);
        return out;
    }
}
