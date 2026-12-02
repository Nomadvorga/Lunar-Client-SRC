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
 * directory, and optionally a JAR to put in front of the classpath. Reply: id, OK or FAIL, error count, comma-separated error lines, comma-separated
 * "start-end" character offsets of the first errors, then their "code|message" pairs separated by
 * U+001F.
 */
public final class CompileWorker {
    private static final PrintStream OUT = System.out;
    private static int feature;
    private static List<File> classpath;
    private static java.lang.reflect.Method laxInstall;

    private static final ThreadLocal<Map<String, StandardJavaFileManager>> MANAGERS =
            new ThreadLocal<Map<String, StandardJavaFileManager>>() {
                @Override protected Map<String, StandardJavaFileManager> initialValue() {
                    return new HashMap<String, StandardJavaFileManager>();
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
                        reply = compile(compiler, Integer.parseInt(job[1]), new File(job[2]), new File(job[3]),
                                job.length > 4 && !job[4].isEmpty() ? new File(job[4]) : null);
                    } catch (Throwable t) {
                        // Out of memory: what the thread keeps for later compilations goes first, and
                        // the answer must not need memory, or the caller waits for ever.
                        MANAGERS.get().clear();
                        String what = "out of memory";
                        try {
                            what = clean(String.valueOf(t));
                        } catch (Throwable again) {
                            // The fixed text stands.
                        }
                        reply = "FAIL\t1\t\t\tworker.crash|" + what;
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

    private static String compile(JavaCompiler compiler, int release, File source, File outDir, File ahead) throws Exception {
        List<String> options = new ArrayList<String>();
        if (feature >= 9 && release > 0) {
            options.add("--release");
            options.add(Integer.toString(release));
        } else if (feature >= 9) {
            // A negative release: its language and class file level, with this JDK's own platform classes.
            options.add("-source");
            options.add(Integer.toString(-release));
            options.add("-target");
            options.add(Integer.toString(-release));
        } else {
            String level = release >= 5 ? Integer.toString(release) : "1." + release;
            options.add("-source");
            options.add(level);
            options.add("-target");
            options.add(level);
            // Without this JDK 8 hides sun.misc and other internal packages behind ct.sym.
            options.add("-XDignore.symbol.file");
            // javac 8 never takes a name table back from its free list, so every compilation leaves a
            // quarter of a megabyte behind a soft reference: thousands of them fill the heap.
            options.add("-XDuseUnsharedTable");
        }
        // javac merges identical lambda bodies only when it writes no debug information. The classes
        // to reproduce were built with it, and lost it afterwards.
        // -g:lines: the line of an instruction tells where in the source the code leaves the original's.
        // -Xpkginfo:always: a package-info.java without annotations that are kept still gives a class.
        Collections.addAll(options, "-proc:none", "-implicit:none", "-nowarn", "-Xlint:none", "-g:lines",
                "-XDdeduplicateLambdas=false", "-Xpkginfo:always", "-encoding", "UTF-8", "-Xmaxerrs", "200", "-XDsuppressNotes");
        Map<String, StandardJavaFileManager> managers = MANAGERS.get();
        String key = release + (ahead == null ? "" : " " + ahead);
        StandardJavaFileManager manager = managers.get(key);
        if (manager == null) {
            manager = compiler.getStandardFileManager(null, Locale.ROOT, java.nio.charset.Charset.forName("UTF-8"));
            List<File> path = classpath;
            if (ahead != null) {
                path = new ArrayList<File>();
                path.add(ahead);
                path.addAll(classpath);
            }
            manager.setLocation(StandardLocation.CLASS_PATH, path);
            manager.setLocation(StandardLocation.SOURCE_PATH, Collections.<File>emptyList());
            managers.put(key, manager);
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
            managers.remove(key);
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
            if (errors++ < 80) {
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
