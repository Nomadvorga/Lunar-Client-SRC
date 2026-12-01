import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import javax.tools.Diagnostic;
import javax.tools.DiagnosticCollector;
import javax.tools.JavaCompiler;
import javax.tools.JavaFileObject;
import javax.tools.StandardJavaFileManager;
import javax.tools.StandardLocation;
import javax.tools.ToolProvider;

/**
 * Compiles single source files with the javac of the JDK this process runs on.
 *
 * <p>This file is Java 8 source on purpose: it is compiled and started once per installed JDK so
 * that each class can be rebuilt by a compiler close to the one that produced it.
 *
 * <p>Arguments: thread count, classpath, and "lax" to switch off checked-exception rules (see
 * LaxCheck) or "strict".
 *
 * <p>Protocol, one tab-separated line each way. Request: id, release, source file, output
 * directory. Reply: id, OK or FAIL, error count, comma-separated error lines, comma-separated
 * "start-end" character offsets of the first errors, then their "code|message" pairs separated by
 * U+001F.
 */
public final class CompileWorker {
    private static final PrintStream OUT = System.out;
    private static int feature;
    private static List<File> classpath;
    private static java.lang.reflect.Method laxInstall;

    private static final ThreadLocal<Map<Integer, StandardJavaFileManager>> MANAGERS =
            new ThreadLocal<Map<Integer, StandardJavaFileManager>>() {
                @Override protected Map<Integer, StandardJavaFileManager> initialValue() {
                    return new HashMap<Integer, StandardJavaFileManager>();
                }
            };

    public static void main(String[] args) throws Exception {
        int threads = Integer.parseInt(args[0]);
        classpath = new ArrayList<File>();
        for (String entry : args[1].split(File.pathSeparator)) {
            if (!entry.isEmpty()) {
                classpath.add(new File(entry));
            }
        }
        String spec = System.getProperty("java.specification.version");
        feature = spec.startsWith("1.") ? Integer.parseInt(spec.substring(2)) : Integer.parseInt(spec);
        if (args.length > 2 && args[2].equals("lax")) {
            laxInstall = Class.forName("com.sun.tools.javac.comp.LaxCheck").getMethod("install", Object.class);
        }
        final JavaCompiler compiler = ToolProvider.getSystemJavaCompiler();
        if (compiler == null) {
            System.err.println("This Java installation has no compiler; a full JDK is required.");
            System.exit(3);
        }
        System.setOut(System.err);
        send("READY\t" + feature);
        ExecutorService pool = Executors.newFixedThreadPool(threads);
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in, "UTF-8"));
        String line;
        while ((line = in.readLine()) != null) {
            final String[] job = line.split("\t");
            if (job.length < 4) {
                continue;
            }
            pool.execute(new Runnable() {
                @Override public void run() {
                    String reply;
                    try {
                        reply = compile(compiler, Integer.parseInt(job[1]), new File(job[2]), new File(job[3]));
                    } catch (Throwable t) {
                        reply = "FAIL\t1\t\t\tworker.crash|" + clean(String.valueOf(t));
                    }
                    send(job[0] + "\t" + reply);
                }
            });
        }
        pool.shutdown();
        pool.awaitTermination(1, TimeUnit.HOURS);
    }

    private static void send(String line) {
        synchronized (OUT) {
            OUT.println(line);
            OUT.flush();
        }
    }

    private static String compile(JavaCompiler compiler, int release, File source, File outDir) throws Exception {
        List<String> options = new ArrayList<String>();
        if (feature >= 9) {
            options.add("--release");
            options.add(Integer.toString(release));
        } else {
            String level = release >= 5 ? Integer.toString(release) : "1." + release;
            options.add("-source");
            options.add(level);
            options.add("-target");
            options.add(level);
            // Without this JDK 8 hides sun.misc and other internal packages behind ct.sym.
            options.add("-XDignore.symbol.file");
        }
        // javac merges identical lambda bodies only when it writes no debug information. The classes
        // to reproduce were built with it, and lost it afterwards.
        // -Xpkginfo:always: a package-info.java without annotations that are kept still gives a class.
        Collections.addAll(options, "-proc:none", "-implicit:none", "-nowarn", "-Xlint:none", "-g:none",
                "-XDdeduplicateLambdas=false", "-Xpkginfo:always", "-encoding", "UTF-8", "-Xmaxerrs", "30", "-XDsuppressNotes");
        Map<Integer, StandardJavaFileManager> managers = MANAGERS.get();
        StandardJavaFileManager manager = managers.get(release);
        if (manager == null) {
            manager = compiler.getStandardFileManager(null, Locale.ROOT, java.nio.charset.Charset.forName("UTF-8"));
            manager.setLocation(StandardLocation.CLASS_PATH, classpath);
            manager.setLocation(StandardLocation.SOURCE_PATH, Collections.<File>emptyList());
            managers.put(release, manager);
        }
        outDir.mkdirs();
        manager.setLocation(StandardLocation.CLASS_OUTPUT, Collections.singletonList(outDir));
        DiagnosticCollector<JavaFileObject> diagnostics = new DiagnosticCollector<JavaFileObject>();
        StringWriter log = new StringWriter();
        boolean ok;
        try {
            JavaCompiler.CompilationTask task = compiler.getTask(log, manager, diagnostics, options, null,
                    manager.getJavaFileObjects(source));
            if (laxInstall != null) {
                laxInstall.invoke(null, task);
            }
            ok = task.call();
        } catch (RuntimeException e) {
            managers.remove(release);
            return "FAIL\t1\t\t\tjavac.crash|" + clean(String.valueOf(e.getCause() == null ? e : e.getCause()));
        }
        if (ok) {
            return "OK\t0\t\t\t";
        }
        int errors = 0;
        StringBuilder text = new StringBuilder();
        StringBuilder lines = new StringBuilder();
        StringBuilder spans = new StringBuilder();
        for (Diagnostic<? extends JavaFileObject> d : diagnostics.getDiagnostics()) {
            if (d.getKind() != Diagnostic.Kind.ERROR) {
                continue;
            }
            if (lines.length() < 600) {
                lines.append(lines.length() == 0 ? "" : ",").append(d.getLineNumber());
            }
            if (errors++ < 12) {
                if (text.length() > 0) {
                    text.append('\u001f');
                    spans.append(',');
                }
                spans.append(d.getStartPosition()).append('-').append(d.getEndPosition());
                text.append(d.getCode()).append('|').append(d.getLineNumber()).append(": ")
                        .append(clean(d.getMessage(Locale.ROOT)));
            }
        }
        if (errors == 0) {
            text.append("javac.failed|").append(clean(log.toString()));
            errors = 1;
        }
        return "FAIL\t" + errors + "\t" + lines + "\t" + spans + "\t" + text;
    }

    private static String clean(String message) {
        String flat = message.replace('\t', ' ').replace('\r', ' ').replace('\n', ' ').replace('\u001f', ' ');
        return flat.length() > 400 ? flat.substring(0, 400) : flat;
    }
}
