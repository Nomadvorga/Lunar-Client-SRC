import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.zip.ZipFile;

// Runs only the unchanged parser API, never defines or invokes fixture/target classes.
public final class ParameterRegression {
    private static String quote(String value) {
        return "\"" + value.replace("\\", "\\\\").replace("\"", "\\\"")
                .replace("\n", "\\n").replace("\r", "\\r").replace("\t", "\\t") + "\"";
    }

    public static void main(String[] args) throws Exception {
        List<String> results = new ArrayList<>();
        int passed = 0, failed = 0;
        for (String line : Files.readAllLines(Path.of(args[0]), StandardCharsets.UTF_8)) {
            if (line.isEmpty()) continue;
            String[] fields = line.split("\t", -1);
            String id = fields[0], status = "passed", detail = "";
            try {
                byte[] bytes;
                if (fields[2].equals("-")) bytes = Files.readAllBytes(Path.of(fields[1]));
                else try (ZipFile zip = new ZipFile(fields[1])) {
                    try (var in = zip.getInputStream(zip.getEntry(fields[2]))) { bytes = in.readAllBytes(); }
                }
                try {
                    MemberAnnotationIndex.Data data = new MemberAnnotationIndex.Parser(bytes,
                            fields[2].equals("-") ? "fixture.class" : fields[2], 0).parse();
                    if (!fields[3].equals("ok")) throw new AssertionError("expected rejection " + fields[3]);
                    List<String> actual = data.annotations.stream()
                            .filter(r -> fields[5].equals("short") ? r.get(5).startsWith("parameter_attribute[")
                                    : r.get(5).startsWith("parameter"))
                            .map(r -> String.join("|", r.subList(3, 9))).sorted().toList();
                    String expected = new String(Base64.getDecoder().decode(fields[4]), StandardCharsets.UTF_8);
                    if (!String.join("\n", actual).equals(expected)) throw new AssertionError("parameter rows differ");
                } catch (MemberAnnotationIndex.Problem problem) {
                    if (!problem.code.equals(fields[3])) throw new AssertionError("unexpected parser diagnostic " + problem.code);
                    detail = "expected rejection: " + problem.code;
                }
                passed++;
            } catch (Throwable error) {
                failed++; status = "failed";
                detail = error.getClass().getSimpleName() + ": " + error.getMessage();
            }
            results.add("{\"id\":" + quote(id) + ",\"status\":" + quote(status) + ",\"detail\":" + quote(detail) + "}");
        }
        String json = "{\n  \"passed\": " + passed + ",\n  \"failed\": " + failed
                + ",\n  \"cases\": [\n    " + String.join(",\n    ", results) + "\n  ]\n}\n";
        Files.writeString(Path.of(args[1]), json, StandardCharsets.UTF_8);
        System.out.println("parameter regression: passed=" + passed + " failed=" + failed);
        if (failed != 0) System.exit(1);
    }
}
