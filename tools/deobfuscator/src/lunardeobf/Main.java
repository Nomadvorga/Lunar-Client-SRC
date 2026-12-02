package lunardeobf;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** Command line and interactive menu. */
public final class Main {
    private Main() {
    }

    private static final String USAGE = String.join("\n",
            "Usage: deobf [options] [command]",
            "",
            "Without a command the interactive menu opens.",
            "",
            "Commands:",
            "  run [pattern] [--again]  rename, decompile, recompile and compare; continues where it stopped",
            "                           (pattern: part of a name, a glob with *, reason:<reason> or status:<status>)",
            "  status                   totals",
            "  packages [n]             confirmed classes per package",
            "  reasons                  why the rest is not confirmed, and which allowances were used",
            "  list <what> [n]          units by status (verified, mismatch, compile_error), reason or name",
            "  show <class>             everything known about one class, with each attempt",
            "  libs                     confirm bundled libraries against their published releases (network)",
            "  export [dir] [--all]     copy confirmed sources, the name mapping and the ledger",
            "  deps                     search again for the libraries the JAR needs",
            "  selfcheck                prove that renaming is exactly reversible for every class",
            "  selftest                 run the tool's own tests",
            "  clean                    delete the work directory",
            "",
            "Options (also settable in deobf.properties):",
            "  --jar <file>           input JAR; default ../../lunar-original.jar",
            "  --work <dir>           scratch and results; default ./work",
            "  --threads <n>",
            "  --jdks <home;home>     extra JDKs to compile with; installed ones are found automatically",
            "  --jdkDownload <auto|off>  fetch Temurin 17, Temurin 11 and Zulu 8 into ./jdks when classes need one and none is installed; default auto",
            "  --deps <dir;dir>       extra folders to search for libraries",
            "  --classpath <jar;jar>  libraries to use as given",
            "  --decompilers <a,b>    order to try; default vineflower,cfr (also: vineflower-plain)",
            "  --names <readable|plain>");

    public static void main(String[] args) {
        Map<String, String> options = new HashMap<>();
        List<String> rest = new ArrayList<>();
        for (int i = 0; i < args.length; i++) {
            String arg = args[i];
            if (arg.equals("--help") || arg.equals("-h") || arg.equals("help")) {
                System.out.println(USAGE);
                return;
            }
            if (arg.startsWith("--") && !arg.equals("--again") && !arg.equals("--all")) {
                if (i + 1 >= args.length) {
                    System.err.println("Option " + arg + " needs a value.");
                    System.exit(2);
                }
                options.put(arg.substring(2), args[++i]);
            } else {
                rest.add(arg);
            }
        }
        Path toolDir = Path.of(System.getProperty("deobf.home", ".")).toAbsolutePath().normalize();
        int exit = 0;
        try {
            Config config = Config.load(toolDir, options);
            if (rest.isEmpty()) {
                Menu.run(config);
            } else {
                exit = command(config, rest);
            }
        } catch (IOException | RuntimeException e) {
            System.err.println();
            System.err.println("Error: " + (e.getMessage() == null ? e.toString() : e.getMessage()));
            if (System.getenv("DEOBF_DEBUG") != null) {
                e.printStackTrace();
            }
            exit = 1;
        }
        System.exit(exit);
    }

    static int command(Config config, List<String> words) throws IOException {
        String name = words.get(0);
        boolean again = words.remove("--again");
        boolean all = words.remove("--all");
        if (name.equals("selftest")) {
            return SelfTest.run(config) ? 0 : 1;
        }
        if (name.equals("clean")) {
            Pipeline.deleteTree(config.work);
            System.out.println("Deleted " + config.work);
            return 0;
        }
        try (Pipeline pipeline = new Pipeline(config, System.out::println)) {
            pipeline.prepare(name.equals("deps"));
            switch (name) {
                case "run", "retry" -> {
                    Set<String> selection = null;
                    if (words.size() > 1) {
                        selection = pipeline.select(words.get(1));
                        if (selection.isEmpty()) {
                            System.out.println("Nothing matches '" + words.get(1) + "'.");
                            return 1;
                        }
                        System.out.printf("%,d units selected.%n", selection.size());
                    }
                    pipeline.run(selection, again || name.equals("retry"));
                    System.out.println();
                    print(Report.summary(pipeline));
                }
                case "status" -> print(Report.summary(pipeline));
                case "packages" -> print(Report.packages(pipeline, words.size() > 1 ? Integer.parseInt(words.get(1)) : 40));
                case "reasons" -> print(Report.reasons(pipeline));
                case "list" -> {
                    if (words.size() < 2) {
                        System.out.println("list needs a status, a reason or part of a name.");
                        return 2;
                    }
                    print(Report.list(pipeline, words.get(1), words.size() > 2 ? Integer.parseInt(words.get(2)) : 50));
                }
                case "show" -> {
                    if (words.size() < 2) {
                        System.out.println("show needs a class name.");
                        return 2;
                    }
                    Set<String> hits = pipeline.select(words.get(1));
                    if (hits.size() != 1) {
                        print(Report.list(pipeline, words.get(1), 30));
                        return hits.isEmpty() ? 1 : 0;
                    }
                    print(Report.show(pipeline, hits.iterator().next()));
                }
                case "libs" -> {
                    Libraries.match(pipeline);
                    System.out.println();
                    print(Report.summary(pipeline));
                }
                case "export" -> {
                    Path target = words.size() > 1 ? Path.of(words.get(1)).toAbsolutePath() : config.work.resolve("export");
                    int copied = pipeline.export(target, all);
                    System.out.printf("Exported %,d source files, mapping.tiny and ledger.tsv to %s%n", copied, target);
                }
                case "deps" -> {
                    System.out.println("Classpath:");
                    pipeline.compileClasspath().forEach(p -> System.out.println("  " + p));
                    if (!pipeline.unresolvedDeps.isEmpty()) {
                        System.out.println("Classes no library provides (" + pipeline.unresolvedDeps.size() + "):");
                        Deps.summarise(pipeline.unresolvedDeps).forEach(s -> System.out.println("  " + s));
                        System.out.println("Put JARs that contain them into " + config.toolDir.resolve("deps") + " and run `deps` again.");
                    }
                }
                case "selfcheck" -> {
                    int failures = pipeline.selfCheck();
                    System.out.println(failures == 0
                            ? String.format("Renaming and renaming back reproduces all %,d classes exactly.", pipeline.index.classes.size())
                            : failures + " classes do not survive the round trip; results for them cannot be trusted.");
                    return failures == 0 ? 0 : 1;
                }
                default -> {
                    System.out.println("Unknown command '" + name + "'.\n");
                    System.out.println(USAGE);
                    return 2;
                }
            }
        }
        return 0;
    }

    static void print(List<String> lines) {
        lines.forEach(System.out::println);
    }

    static String ask(BufferedReader in, String prompt) throws IOException {
        System.out.print(prompt);
        System.out.flush();
        String line = in.readLine();
        return line == null ? null : line.trim();
    }

    static BufferedReader console() {
        return new BufferedReader(new InputStreamReader(System.in));
    }

}
