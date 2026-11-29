import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import javax.tools.ForwardingJavaFileManager;
import javax.tools.JavaFileManager;
import javax.tools.JavaFileObject;
import javax.tools.StandardJavaFileManager;
import javax.tools.StandardLocation;
import javax.tools.ToolProvider;

/** Scoped compile experiment: no classfile rewriting and no target class loading. */
public final class CompileHudEditor {
    private static final Set<String> PACKAGE_COLLISIONS = Set.of(
        "com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC",
        "com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO",
        "com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH"
    );

    public static void main(String[] args) throws Exception {
        int split = Arrays.asList(args).indexOf("--sources");
        if (split < 0) throw new IllegalArgumentException("Missing --sources separator");
        List<String> options = Arrays.asList(args).subList(0, split);
        List<String> sources = Arrays.asList(args).subList(split + 1, args.length);
        var compiler = ToolProvider.getSystemJavaCompiler();
        if (compiler == null) throw new IllegalStateException("JDK required");
        Set<String> hidden = new LinkedHashSet<>();
        boolean success;
        try (StandardJavaFileManager standard = compiler.getStandardFileManager(null, null, null)) {
            JavaFileManager filtered = new ForwardingJavaFileManager<StandardJavaFileManager>(standard) {
                @Override public Iterable<JavaFileObject> list(Location location, String packageName,
                        Set<JavaFileObject.Kind> kinds, boolean recurse) throws IOException {
                    List<JavaFileObject> result = new ArrayList<>();
                    for (JavaFileObject file : super.list(location, packageName, kinds, recurse)) {
                        String name = super.inferBinaryName(location, file);
                        if (location == StandardLocation.CLASS_PATH && PACKAGE_COLLISIONS.contains(name)) {
                            hidden.add(name);
                        } else {
                            result.add(file);
                        }
                    }
                    return result;
                }

                @Override public JavaFileObject getJavaFileForInput(Location location, String className,
                        JavaFileObject.Kind kind) throws IOException {
                    if (location == StandardLocation.CLASS_PATH && PACKAGE_COLLISIONS.contains(className)) {
                        hidden.add(className);
                        return null;
                    }
                    return super.getJavaFileForInput(location, className, kind);
                }
            };
            success = compiler.getTask(null, filtered, null, options, null,
                standard.getJavaFileObjectsFromStrings(sources)).call();
        }
        System.out.println("options=" + options);
        System.out.println("sources=" + sources);
        System.out.println("hidden_parent_classes=" + hidden);
        System.out.println("compile_success=" + success);
        System.out.println("classfile_rewriting=false");
        System.out.println("target_classes_loaded_or_executed=false");
        if (!success) System.exit(1);
    }
}
