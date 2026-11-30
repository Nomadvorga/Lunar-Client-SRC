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
        List<String> arguments = readArguments(Paths.get(args[1]));
        int count = Integer.parseInt(args[3]);
        if (count < 1 || count > 512 || count >= arguments.size()) throw new IllegalArgumentException("invalid source count");
        List<String> options = arguments.subList(0, arguments.size() - count);
        List<String> sources = arguments.subList(arguments.size() - count, arguments.size());
        validateOptions(options);
        final Set<String> hidden = new LinkedHashSet<String>(Arrays.asList(args[5].split(",", -1)));
        if (hidden.size() > 128) throw new IllegalArgumentException("too many exclusions");
        for (String name : hidden) {
            if (!name.matches("[A-Za-z_$][A-Za-z0-9_$]*(\\.[A-Za-z_$][A-Za-z0-9_$]*)*"))
                throw new IllegalArgumentException("invalid excluded binary name: " + name);
        }
        final Set<String> observed = new TreeSet<String>();
        boolean success = compileSources(options, sources, hidden, observed);
        System.out.println("hidden_classpath_classes_requested=" + hidden);
        System.out.println("hidden_classpath_classes_observed=" + observed);
        System.out.println("classfile_rewriting=false");
        System.out.println("target_classes_loaded_or_executed=false");
        System.exit(success ? 0 : 1);
    }

    static boolean compileSources(List<String> options, List<String> sources, final Set<String> hidden,
            final Set<String> observed) throws IOException {
        // Keep the manager's lookup surface unchanged, but avoid inferring every
        // classpath binary name when the requested package cannot contain a hidden class.
        final Set<String> hiddenPackages = new HashSet<String>();
        final Set<String> hiddenPackagePrefixes = new HashSet<String>();
        for (String name : hidden) {
            int separator = name.lastIndexOf('.');
            String packageName = separator < 0 ? "" : name.substring(0, separator);
            hiddenPackages.add(packageName);
            while (true) {
                hiddenPackagePrefixes.add(packageName);
                separator = packageName.lastIndexOf('.');
                if (separator < 0) break;
                packageName = packageName.substring(0, separator);
            }
        }
        JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        if (compiler == null) throw new IllegalStateException("full JDK required");
        boolean success;
        try (StandardJavaFileManager standard = compiler.getStandardFileManager(null, Locale.ROOT, StandardCharsets.UTF_8)) {
            JavaFileManager manager = new ForwardingJavaFileManager<StandardJavaFileManager>(standard) {
                @Override public Iterable<JavaFileObject> list(Location location, String packageName,
                        Set<JavaFileObject.Kind> kinds, boolean recurse) throws IOException {
                    if (location != StandardLocation.CLASS_PATH
                            || (kinds != null && !kinds.contains(JavaFileObject.Kind.CLASS))
                            || !mayContainHiddenClass(hiddenPackages, hiddenPackagePrefixes, packageName, recurse))
                        return super.list(location, packageName, kinds, recurse);
                    Iterable<JavaFileObject> files = super.list(location, packageName, kinds, recurse);
                    List<JavaFileObject> result = new ArrayList<JavaFileObject>();
                    for (JavaFileObject file : files) {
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
        return success;
    }

    static List<String> readArguments(java.nio.file.Path path) throws IOException {
        String text = new String(Files.readAllBytes(path), StandardCharsets.UTF_8);
        // The file is a literal NUL-delimited argv. A direct scan avoids regex setup
        // while retaining split(..., -1)'s empty and trailing-field behavior.
        List<String> arguments = new ArrayList<String>();
        int start = 0;
        int separator;
        while ((separator = text.indexOf('\0', start)) >= 0) {
            arguments.add(text.substring(start, separator));
            start = separator + 1;
        }
        arguments.add(text.substring(start));
        return arguments;
    }

    static boolean mayContainHiddenClass(Set<String> packages, Set<String> packagePrefixes,
            String packageName, boolean recurse) {
        if (packageName == null) return true;
        if (packages.contains(packageName)) return true;
        return recurse && packagePrefixes.contains(packageName);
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
