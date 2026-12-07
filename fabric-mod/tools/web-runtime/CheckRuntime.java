import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import javax.tools.ToolProvider;

/** Single offline test command on JDK 21; optionally starts isolated Windows native smoke JVMs. */
public final class CheckRuntime {
    public static void main(String[] args) throws Exception {
        Path project = Path.of("").toAbsolutePath();
        Path tools = project.resolve("tools/web-runtime");
        Path classes = tools.resolve("classes");
        Files.createDirectories(classes);
        List<String> compile = new ArrayList<>(List.of("--release", "21", "-d", classes.toString()));
        try (var sources = Files.list(project.resolve("src/client/java/dev/renderhud/client/web"))) {
            sources.filter(p -> p.toString().endsWith(".java")).sorted().forEach(p -> compile.add(p.toString()));
        }
        compile.add(tools.resolve("BackendChecks.java").toString());
        compile.add(tools.resolve("BackendRegressionChecks.java").toString());
        if (ToolProvider.getSystemJavaCompiler().run(null, System.out, System.err, compile.toArray(String[]::new)) != 0) {
            throw new IllegalStateException("Backend compilation failed");
        }
        run(classes, project, List.of(), false);
        runRegression(classes, project, List.of(), List.of());
        if (args.length > 0) {
            if (args.length > 2) throw new IllegalArgumentException("Usage: java CheckRuntime.java [runtime-root [canonical-ui]]");
            Path runtime = Path.of(args[0]).toRealPath();
            Path scratchParent = Path.of(System.getProperty("java.io.tmpdir"), "omnirush");
            if (!Files.isDirectory(scratchParent)) throw new IllegalStateException("Create a scratch temp/omnirush directory first");
            Path scratch = Files.createTempDirectory(scratchParent, "webosr-smoke-");
            System.out.println("Native JVM working/error directory: " + scratch);
            run(classes, scratch, List.of(runtime.toString()), true);
            if (args.length == 2) run(classes, scratch, List.of(runtime.toString(), Path.of(args[1]).toRealPath().toString()), true);
            List<String> regressionOptions = new ArrayList<>(List.of("-Dwebosr.bridgeJs="
                    + project.resolve("src/main/resources/assets/renderhud/web/bridge.js")));
            if (args.length == 2) regressionOptions.add("-Dwebosr.canonicalUi=" + Path.of(args[1]).toRealPath());
            runRegression(classes, scratch, regressionOptions, List.of(runtime.toString()));
        }
    }

    private static void runRegression(Path classes, Path working, List<String> options, List<String> args) throws Exception {
        String executable = System.getProperty("os.name").startsWith("Windows") ? "java.exe" : "java";
        List<String> command = new ArrayList<>(List.of(Path.of(System.getProperty("java.home"), "bin", executable).toString(),
                "-XX:-CreateCoredumpOnCrash"));
        command.addAll(options);
        command.addAll(List.of("-cp", classes.toString(), "dev.renderhud.client.web.BackendRegressionChecks"));
        command.addAll(args);
        int exit = new ProcessBuilder(command).directory(working.toFile()).inheritIO().start().waitFor();
        if (exit != 0) throw new IllegalStateException("Backend regression JVM failed, exit=" + exit);
    }

    private static void run(Path classes, Path working, List<String> args, boolean nativeSmoke) throws Exception {
        String executable = System.getProperty("os.name").startsWith("Windows") ? "java.exe" : "java";
        List<String> command = new ArrayList<>(List.of(Path.of(System.getProperty("java.home"), "bin", executable).toString()));
        if (nativeSmoke) command.addAll(List.of("-Xcheck:jni", "-XX:-CreateCoredumpOnCrash",
                "-XX:ErrorFile=" + working.resolve("hs_err_pid%p.log")));
        command.addAll(List.of("-cp", classes.toString(), "dev.renderhud.client.web.BackendChecks"));
        command.addAll(args);
        int exit = new ProcessBuilder(command).directory(working.toFile()).inheritIO().start().waitFor();
        if (exit != 0) throw new IllegalStateException("Check JVM failed, exit=" + exit);
    }
}
