/* JDK 8+ compiler worker. Lookup-only exclusions; never rewrites class bytes. */
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;
import javax.tools.*;

public final class OriginalSourceCompiler {
    public static void main(String[] args) throws Exception {
        if (args.length != 6 || !args[0].equals("--arguments") || !args[2].equals("--source-count") || !args[4].equals("--hidden-classes"))
            throw new IllegalArgumentException("--arguments <nul-delimited-file> --source-count <n> --hidden-classes <comma-separated-binary-names>");
        List<String> arguments = Arrays.asList(new String(Files.readAllBytes(Paths.get(args[1])), StandardCharsets.UTF_8).split("\\x00", -1));
        int count = Integer.parseInt(args[3]);
        if (count < 1 || count > 512 || count >= arguments.size()) throw new IllegalArgumentException("invalid source count");
        List<String> options = arguments.subList(0, arguments.size() - count);
        List<String> sources = arguments.subList(arguments.size() - count, arguments.size());
        validateOptions(options);
        final Set<String> hidden = new LinkedHashSet<String>(Arrays.asList(args[5].split(",", -1)));
        if (hidden.size() > 128) throw new IllegalArgumentException("too many exclusions");
        for (String name : hidden) if (!name.matches("[A-Za-z_$][A-Za-z0-9_$]*(\\.[A-Za-z_$][A-Za-z0-9_$]*)*"))
            throw new IllegalArgumentException("invalid excluded binary name: " + name);
        final Set<String> observed = new TreeSet<String>();
        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        if (compiler == null) throw new IllegalStateException("full JDK required");
        boolean success;
        try (StandardJavaFileManager standard = compiler.getStandardFileManager(null, Locale.ROOT, StandardCharsets.UTF_8)) {
            JavaFileManager manager = new ForwardingJavaFileManager<StandardJavaFileManager>(standard) {
                @Override public Iterable<JavaFileObject> list(Location location, String packageName,
                        Set<JavaFileObject.Kind> kinds, boolean recurse) throws IOException {
                    List<JavaFileObject> result = new ArrayList<JavaFileObject>();
                    for (JavaFileObject file : super.list(location, packageName, kinds, recurse)) {
                        String name = location == StandardLocation.CLASS_PATH ? super.inferBinaryName(location, file) : null;
                        if (location == StandardLocation.CLASS_PATH && file.getKind() == JavaFileObject.Kind.CLASS && hidden.contains(name)) observed.add(name);
                        else result.add(file);
                    }
                    return result;
                }
                @Override public JavaFileObject getJavaFileForInput(Location location, String className,
                        JavaFileObject.Kind kind) throws IOException {
                    if (location == StandardLocation.CLASS_PATH && kind == JavaFileObject.Kind.CLASS && hidden.contains(className)) {
                        observed.add(className); return null;
                    }
                    return super.getJavaFileForInput(location, className, kind);
                }
                @Override public FileObject getFileForInput(Location location, String packageName,
                        String relativeName) throws IOException {
                    String name = packageName.isEmpty() ? relativeName : packageName + "." + relativeName;
                    if (location == StandardLocation.CLASS_PATH && name.endsWith(".class")) {
                        name = name.substring(0, name.length() - 6).replace('/', '.').replace('\\', '.');
                        if (hidden.contains(name)) { observed.add(name); return null; }
                    }
                    return super.getFileForInput(location, packageName, relativeName);
                }
            };
            success = compiler.getTask(null, manager, null, options, null, standard.getJavaFileObjectsFromStrings(sources)).call();
        }
        System.out.println("hidden_classpath_classes_requested=" + hidden);
        System.out.println("hidden_classpath_classes_observed=" + observed);
        System.out.println("classfile_rewriting=false");
        System.out.println("target_classes_loaded_or_executed=false");
        System.exit(success ? 0 : 1);
    }

    private static void validateOptions(List<String> options) {
        if (!options.contains("-proc:none") || !options.contains("-implicit:none"))
            throw new IllegalArgumentException("annotation processing and implicit compilation must be disabled");
        Set<String> flags = new HashSet<String>(Arrays.asList("-proc:none", "-implicit:none", "-g:none"));
        Set<String> pairs = new HashSet<String>(Arrays.asList("-encoding", "--release", "-source", "-target", "-sourcepath", "-classpath", "-d"));
        for (int i = 0; i < options.size(); i++) {
            String option = options.get(i);
            if (flags.contains(option)) continue;
            if (!pairs.contains(option) || ++i >= options.size()) throw new IllegalArgumentException("unsupported compiler option: " + option);
        }
    }
}
