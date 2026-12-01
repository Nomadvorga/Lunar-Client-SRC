package lunardeobf;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/** The numbered menu shown when the tool starts without a command. */
final class Menu {
    private Menu() {
    }

    static void run(Config config) throws IOException {
        BufferedReader in = Main.console();
        try (Pipeline pipeline = new Pipeline(config, System.out::println)) {
            pipeline.prepare(false);
            while (true) {
                Ledger ledger = pipeline.ledger;
                int total = ledger.totalClasses();
                int confirmed = ledger.classes(Ledger.Status.VERIFIED) + ledger.classes(Ledger.Status.LIBRARY);
                System.out.println();
                System.out.println("=== Lunar deobfuscator ===");
                System.out.printf("%,d of %,d classes confirmed (%.1f%%), %,d not tried yet%n", confirmed, total,
                        Report.percent(confirmed, total), ledger.classes(Ledger.Status.PENDING));
                System.out.println(" 1  Run the automatic loop (continues where it stopped)");
                System.out.println(" 2  Status");
                System.out.println(" 3  Progress by package");
                System.out.println(" 4  Why classes are not confirmed");
                System.out.println(" 5  Find a class and show its details");
                System.out.println(" 6  List classes by status or reason");
                System.out.println(" 7  Retry selected classes with every decompiler");
                System.out.println(" 8  Confirm bundled libraries against published releases (network)");
                System.out.println(" 9  Export confirmed sources");
                System.out.println("10  Search again for missing libraries");
                System.out.println("11  Self-check: renaming is exactly reversible");
                System.out.println(" 0  Exit");
                String choice = Main.ask(in, "> ");
                if (choice == null || choice.equals("0") || choice.equalsIgnoreCase("q") || choice.equalsIgnoreCase("exit")) {
                    return;
                }
                System.out.println();
                try {
                    switch (choice) {
                        case "1" -> {
                            pipeline.run(null, false);
                            System.out.println();
                            Main.print(Report.summary(pipeline));
                        }
                        case "2" -> Main.print(Report.summary(pipeline));
                        case "3" -> Main.print(Report.packages(pipeline, 40));
                        case "4" -> Main.print(Report.reasons(pipeline));
                        case "5" -> find(pipeline, in);
                        case "6" -> {
                            String what = Main.ask(in, "Status (verified, library, mismatch, compile_error, no_source), a reason, or part of a name: ");
                            if (what != null && !what.isEmpty()) {
                                Main.print(Report.list(pipeline, what, 60));
                            }
                        }
                        case "7" -> {
                            String pattern = Main.ask(in, "Part of a class name, or a pattern with * : ");
                            if (pattern != null && !pattern.isEmpty()) {
                                Set<String> selection = pipeline.select(pattern);
                                if (selection.isEmpty()) {
                                    System.out.println("Nothing matches.");
                                } else {
                                    System.out.printf("%,d units selected.%n", selection.size());
                                    pipeline.run(selection, true);
                                }
                            }
                        }
                        case "8" -> Libraries.match(pipeline);
                        case "9" -> {
                            String dir = Main.ask(in, "Folder [" + config.work.resolve("export") + "]: ");
                            Path target = dir == null || dir.isEmpty() ? config.work.resolve("export") : Path.of(dir).toAbsolutePath();
                            int copied = pipeline.export(target, false);
                            System.out.printf("Exported %,d source files, mapping.tiny and ledger.tsv to %s%n", copied, target);
                        }
                        case "10" -> {
                            try (Pipeline fresh = new Pipeline(config, System.out::println)) {
                                fresh.prepare(true);
                            }
                            System.out.println("Restart the tool to compile against the updated classpath.");
                            return;
                        }
                        case "11" -> {
                            int failures = pipeline.selfCheck();
                            System.out.println(failures == 0
                                    ? String.format("Renaming and renaming back reproduces all %,d classes exactly.", pipeline.index.classes.size())
                                    : failures + " classes do not survive the round trip.");
                        }
                        default -> System.out.println("Type a number from the list.");
                    }
                } catch (IOException | RuntimeException e) {
                    System.out.println("Error: " + (e.getMessage() == null ? e.toString() : e.getMessage()));
                }
            }
        }
    }

    private static void find(Pipeline pipeline, BufferedReader in) throws IOException {
        String pattern = Main.ask(in, "Part of a class name (renamed or original): ");
        if (pattern == null || pattern.isEmpty()) {
            return;
        }
        List<String> hits = new ArrayList<>(pipeline.select(pattern));
        if (hits.isEmpty()) {
            System.out.println("Nothing matches.");
            return;
        }
        String unit = hits.get(0);
        if (hits.size() > 1) {
            for (int i = 0; i < Math.min(hits.size(), 25); i++) {
                Ledger.Entry e = pipeline.ledger.entries.get(hits.get(i));
                System.out.printf("%3d  %-13s %s%n", i + 1, e.status, e.unit.replace('/', '.'));
            }
            if (hits.size() > 25) {
                System.out.printf("     ... %,d more%n", hits.size() - 25);
            }
            String pick = Main.ask(in, "Number to show: ");
            try {
                unit = hits.get(Integer.parseInt(pick == null ? "" : pick) - 1);
            } catch (RuntimeException e) {
                return;
            }
        }
        System.out.println();
        Main.print(Report.show(pipeline, unit));
        Ledger.Entry entry = pipeline.ledger.entries.get(unit);
        if (!entry.status.confirmed()) {
            String retry = Main.ask(in, "Retry this class with every decompiler? [y/N] ");
            if (retry != null && retry.equalsIgnoreCase("y")) {
                pipeline.run(Set.of(unit), true);
                System.out.println();
                Main.print(Report.show(pipeline, unit));
            }
        }
    }
}
