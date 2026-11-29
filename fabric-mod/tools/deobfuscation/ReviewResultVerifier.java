/*
 * Verifies a structured result returned for one generated deobfuscation task.
 * This is deliberately conservative: it validates identity/evidence paths and
 * rejects any result that promotes static evidence to runtime proof.
 */
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class ReviewResultVerifier {
    private static final String RESULT_SCHEMA = "deobfuscation-review-result-v1";
    private static final Pattern STRING = Pattern.compile("\\\"([^\\\"]+)\\\"\\s*:\\s*\\\"((?:\\\\.|[^\\\"\\\\])*)\\\"");
    private static final Pattern PATH = Pattern.compile("\\\"(?:path|artifact)\\\"\\s*:\\s*\\\"((?:\\\\.|[^\\\"\\\\])*)\\\"");

    private ReviewResultVerifier() {}

    public static void main(String[] args) {
        try {
            if (args.length == 1 && args[0].equals("--self-test")) {
                selfTest();
                return;
            }
            Options options = Options.parse(args);
            verify(options);
        } catch (Exception e) {
            System.err.println("ReviewResultVerifier failed: " + e.getMessage());
            System.exit(2);
        }
    }

    private static final class Options {
        Path task;
        Path result;
        Path auditRoot;
        Path output;

        static Options parse(String[] args) {
            Options o = new Options();
            for (int i = 0; i < args.length; i += 2) {
                if (i + 1 >= args.length) throw new IllegalArgumentException("option requires a value");
                Path value = Path.of(args[i + 1]);
                switch (args[i]) {
                    case "--task" -> o.task = unique(o.task, value, args[i]);
                    case "--result" -> o.result = unique(o.result, value, args[i]);
                    case "--audit-root" -> o.auditRoot = unique(o.auditRoot, value, args[i]);
                    case "--output" -> o.output = unique(o.output, value, args[i]);
                    default -> throw new IllegalArgumentException("unknown option: " + args[i]);
                }
            }
            if (o.task == null || o.result == null || o.auditRoot == null || o.output == null)
                throw new IllegalArgumentException("--task, --result, --audit-root and --output are required");
            return o;
        }

        private static Path unique(Path old, Path value, String key) {
            if (old != null) throw new IllegalArgumentException("duplicate option: " + key);
            return value;
        }
    }

    private static void verify(Options o) throws IOException {
        Path task = o.task.toRealPath();
        Path result = o.result.toRealPath();
        Path audit = o.auditRoot.toRealPath();
        require(Files.isRegularFile(task), "task is not a file");
        require(Files.isRegularFile(result), "result is not a file");
        require(Files.isDirectory(audit), "audit root is not a directory");
        String taskText = Files.readString(task, StandardCharsets.UTF_8);
        String resultText = Files.readString(result, StandardCharsets.UTF_8);
        Verification v = validate(taskText, resultText, audit);
        Path output = o.output.toAbsolutePath().normalize();
        require(!output.startsWith(task) && !output.startsWith(result) && !output.startsWith(audit),
                "output overlaps an input");
        if (Files.exists(output, LinkOption.NOFOLLOW_LINKS)) require(!Files.isSymbolicLink(output), "output is a symbolic link");
        Files.createDirectories(output);
        Files.writeString(output.resolve("verification.json"), v.json(), StandardCharsets.UTF_8);
        Files.writeString(output.resolve("verification.md"), v.markdown(), StandardCharsets.UTF_8);
        System.out.println("Review result accepted: " + v.moduleId + " / " + v.taskId);
    }

    private static final class Verification {
        String taskId;
        String moduleId;
        final List<String> evidence = new ArrayList<>();
        final List<String> findings = new ArrayList<>();

        String json() {
            return "{\n"
                    + "  \"schema\": \"review-verification-v1\",\n"
                    + "  \"accepted\": true,\n"
                    + "  \"taskId\": \"" + escape(taskId) + "\",\n"
                    + "  \"moduleId\": \"" + escape(moduleId) + "\",\n"
                    + "  \"runtimeProof\": false,\n"
                    + "  \"evidenceCount\": " + evidence.size() + ",\n"
                    + "  \"findings\": " + listJson(findings) + "\n}\n";
        }

        String markdown() {
            StringBuilder out = new StringBuilder("# Review verification\n\n");
            out.append("- Accepted: **yes**\n");
            out.append("- Task: `").append(taskId).append("`\n");
            out.append("- Module: `").append(moduleId).append("`\n");
            out.append("- Runtime proof: **false**\n\n");
            out.append("## Evidence paths\n\n");
            for (String path : evidence) out.append("- `").append(path).append("`\n");
            out.append("\n## Findings\n\n");
            for (String finding : findings) out.append("- ").append(finding).append('\n');
            return out.toString();
        }
    }

    private static Verification validate(String taskText, String resultText, Path auditRoot) throws IOException {
        require(taskText.contains("\"schema\": \"deobfuscation-review-task-v1\"")
                || taskText.contains("\"schema\":\"deobfuscation-review-task-v1\""), "wrong task schema");
        require(resultText.contains("\"schema\": \"" + RESULT_SCHEMA + "\"")
                || resultText.contains("\"schema\":\"" + RESULT_SCHEMA + "\""), "wrong result schema");
        require(!Pattern.compile("\"runtimeProof\"\\s*:\\s*true", Pattern.CASE_INSENSITIVE).matcher(resultText).find(),
                "review result cannot claim runtime proof");
        require(resultText.contains("\"claims\"") || resultText.contains("\"unresolved\""),
                "result must include claims or unresolved findings");
        String taskId = field(taskText, "taskId");
        String resultTask = field(resultText, "taskId");
        String module = field(taskText, "moduleId");
        String resultModule = field(resultText, "moduleId");
        require(taskId != null && taskId.equals(resultTask), "taskId mismatch");
        require(module != null && module.equals(resultModule), "moduleId mismatch");
        Verification verification = new Verification();
        verification.taskId = taskId;
        verification.moduleId = module;
        Matcher paths = PATH.matcher(resultText);
        while (paths.find()) {
            String relative = unescape(paths.group(1));
            Path path = auditRoot.resolve(relative).normalize();
            require(path.startsWith(auditRoot), "evidence path escapes audit root: " + relative);
            require(Files.isRegularFile(path, LinkOption.NOFOLLOW_LINKS), "evidence file does not exist: " + relative);
            verification.evidence.add(relative.replace('\\', '/'));
        }
        if (verification.evidence.isEmpty()) verification.findings.add("No explicit evidence path was supplied; unresolved-only result accepted.");
        else verification.findings.add("All explicit evidence paths resolve inside the audit root.");
        verification.findings.add("Static review result retained runtimeProof=false.");
        return verification;
    }

    private static String field(String json, String key) {
        Matcher matcher = Pattern.compile("\\\"" + Pattern.quote(key) + "\\\"\\s*:\\s*\\\"((?:\\\\.|[^\\\"\\\\])*)\\\"").matcher(json);
        return matcher.find() ? unescape(matcher.group(1)) : null;
    }

    private static String unescape(String value) {
        return value.replace("\\\\", "\\").replace("\\\"", "\"").replace("\\n", "\n");
    }

    private static String listJson(List<String> values) {
        StringBuilder out = new StringBuilder("[");
        for (int i = 0; i < values.size(); i++) {
            if (i > 0) out.append(',');
            out.append('"').append(escape(values.get(i))).append('"');
        }
        return out.append(']').toString();
    }

    private static String escape(String value) {
        return value.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n");
    }

    private static void require(boolean ok, String message) {
        if (!ok) throw new IllegalArgumentException(message);
    }

    private static void selfTest() throws IOException {
        Path root = Files.createTempDirectory("review-result-verifier");
        try {
            Path audit = root.resolve("audit");
            Path evidence = audit.resolve("modules/demo/module.md");
            Files.createDirectories(evidence.getParent());
            Files.writeString(evidence, "evidence", StandardCharsets.UTF_8);
            Path task = root.resolve("task.json");
            Files.writeString(task, "{\"schema\":\"deobfuscation-review-task-v1\",\"taskId\":\"demo-review-001\",\"moduleId\":\"demo\"}", StandardCharsets.UTF_8);
            String resultText = "{\"schema\":\"deobfuscation-review-result-v1\",\"taskId\":\"demo-review-001\",\"moduleId\":\"demo\",\"runtimeProof\":false,\"claims\":[{\"evidence\":[{\"path\":\"modules/demo/module.md\"}]}]}";
            Verification v = validate(Files.readString(task), resultText, audit);
            require(v.evidence.size() == 1, "evidence validation");
            boolean rejected = false;
            try { validate(Files.readString(task), resultText.replace("false", "true"), audit); }
            catch (IllegalArgumentException expected) { rejected = true; }
            require(rejected, "runtime proof rejection");
            System.out.println("ReviewResultVerifier self-test: PASS (2 assertions)");
        } finally {
            delete(root);
        }
    }

    private static void delete(Path root) throws IOException {
        if (!Files.exists(root)) return;
        try (var stream = Files.walk(root)) {
            stream.sorted((a, b) -> b.getNameCount() - a.getNameCount()).forEach(path -> {
                try { Files.deleteIfExists(path); } catch (IOException e) { throw new RuntimeException(e); }
            });
        }
    }
}
