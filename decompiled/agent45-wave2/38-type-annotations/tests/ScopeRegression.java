import java.nio.file.*;
import java.util.*;

/** Supplemental tests of the existing parser; never loads any fixture/target class. */
public final class ScopeRegression {
    static final String DESC = "(Ljava/lang/Object;)Ljava/lang/Object;";
    static final List<String> SCOPES = List.of("CLASS", "FIELD f Ljava/lang/Object;", "METHOD m " + DESC, "CODE m " + DESC);
    static final List<String> KINDS = List.of("CLASS", "FIELD", "METHOD", "CODE");
    static final List<Object> TESTS = new ArrayList<>();
    static int failures;
    interface Check { void run() throws Exception; }
    static void check(boolean condition, String reason) { if (!condition) throw new AssertionError(reason); }
    static void test(String name, Check action) {
        try { action.run(); TESTS.add(TypeAnnotationAudit.map("name", name, "passed", true)); }
        catch (Throwable e) { failures++; TESTS.add(TypeAnnotationAudit.map("name", name, "passed", false, "error", e.toString())); }
    }
    static byte[] u1(int... v) { return TypeAnnotationAuditTest.u1(v); }
    static byte[] u2(int... v) { return TypeAnnotationAuditTest.u2(v); }
    static byte[] cat(byte[]... v) { return TypeAnnotationAuditTest.cat(v); }

    static byte[] annotation(TypeAnnotationAuditTest.B b, int target, byte[] info, String type) {
        return b.ta(target, info, u1(0), b.annotation(type, Map.of()));
    }
    /** Two annotations per distinct scope; only annotation identity changes per variant. */
    static byte[] fixture(int changedScope, int corruptScope) {
        TypeAnnotationAuditTest.B b = new TypeAnnotationAuditTest.B();
        String[] visible = new String[4];
        for (int i = 0; i < 4; i++) visible[i] = i == changedScope ? "LChanged;" : "LVisible" + i + ";";
        b.classAttrs.add(b.tas(TypeAnnotationAudit.VISIBLE,
                annotation(b, corruptScope == 0 ? 0xff : 0x10, u2(65535), visible[0])));
        b.classAttrs.add(b.tas(TypeAnnotationAudit.INVISIBLE, annotation(b, 0x10, u2(0), "LInvisible0;")));
        b.field(b.tas(TypeAnnotationAudit.VISIBLE, annotation(b, corruptScope == 1 ? 0xff : 0x13, u1(), visible[1])),
                b.tas(TypeAnnotationAudit.INVISIBLE, annotation(b, 0x13, u1(), "LInvisible1;")));
        int stringClass = b.cls("java/lang/String");
        byte[] instructions = cat(u1(43, 192), u2(stringClass), u1(176));
        TypeAnnotationAuditTest.A codeVisible = b.tas(TypeAnnotationAudit.VISIBLE,
                annotation(b, corruptScope == 3 ? 0xff : 0x47, cat(u2(1), u1(0)), visible[3]));
        TypeAnnotationAuditTest.A codeInvisible = b.tas(TypeAnnotationAudit.INVISIBLE,
                annotation(b, 0x40, u2(1, 0, instructions.length, 1), "LInvisible3;"));
        b.method(1, DESC,
                b.tas(TypeAnnotationAudit.VISIBLE, annotation(b, corruptScope == 2 ? 0xff : 0x14, u1(), visible[2])),
                b.tas(TypeAnnotationAudit.INVISIBLE, annotation(b, 0x16, u1(0), "LInvisible2;")),
                b.code(instructions, 2, new int[0][], codeVisible, codeInvisible));
        return b.build();
    }
    static Map<String, Object> compare(byte[] a, byte[] b, String selection) {
        return TypeAnnotationAudit.compare(a, b, "Fixture", selection);
    }
    static void proofFlags(Map<String, Object> result) {
        for (String flag : List.of("strict_match_proven", "runtime", "whole", "target_classes_loaded_or_executed"))
            check(Boolean.FALSE.equals(result.get(flag)), "upgraded proof flag " + flag);
    }
    static void rejected(byte[] data, String selection, String expectedReason) {
        Map<String, Object> result = compare(data, data, selection);
        proofFlags(result);
        check("UNRESOLVED".equals(result.get("status")), TypeAnnotationAudit.json(result));
        check(Boolean.FALSE.equals(result.get("annotation_equal")), "invalid input compared equal");
        check(Boolean.FALSE.equals(result.get("entire_selected_inventory_parsed")), "invalid input claimed parsed");
        check(TypeAnnotationAudit.json(result.get("errors")).contains(expectedReason), TypeAnnotationAudit.json(result));
    }
    static String wrongReason(int target) {
        return switch (target) {
            case 0x15 -> "receiver target on static/non-method context";
            case 0x40, 0x41 -> "local-variable target outside Code";
            case 0x42 -> "exception target outside Code";
            case 0x43, 0x44, 0x45, 0x46, 0x47, 0x48, 0x49, 0x4a, 0x4b -> "offset/type-argument target outside Code";
            default -> "wrong context";
        };
    }
    static Map<String, Object> fixtureCoverage(Path path) throws Exception {
        byte[] data = Files.readAllBytes(path);
        TypeAnnotationAudit.Model m = TypeAnnotationAudit.parse(data, "JavacTargets", "all");
        Set<String> targets = TypeAnnotationAuditTest.targetTypes(m.record());
        Set<Integer> paths = new TreeSet<>(); TypeAnnotationAuditTest.walkPaths(m.record(), paths);
        Set<String> tags = new TreeSet<>(); TypeAnnotationAuditTest.collect(m.record(), "tag", tags);
        Set<String> expectedTargets = new TreeSet<>();
        for (int t : TypeAnnotationAuditTest.TARGETS) expectedTargets.add(String.format(Locale.ROOT, "0x%02x", t));
        check(targets.equals(expectedTargets), "missing target types " + targets);
        check(paths.equals(Set.of(0, 1, 2, 3)), "missing path kinds " + paths);
        check(tags.equals(Set.of("B", "C", "D", "F", "I", "J", "S", "Z", "s", "e", "c", "@", "[")), "missing value tags " + tags);
        Set<String> contextKinds = new TreeSet<>();
        int visible = 0, invisible = 0;
        for (Map.Entry<String, Object> entry : m.scopes.entrySet()) {
            Map<?, ?> scope = (Map<?, ?>)entry.getValue();
            Map<?, ?> attrs = (Map<?, ?>)scope.get("attributes");
            if (!attrs.isEmpty()) contextKinds.add(entry.getKey().split(" ")[0]);
            if (attrs.get(TypeAnnotationAudit.VISIBLE) instanceof List<?> list) visible += list.size();
            if (attrs.get(TypeAnnotationAudit.INVISIBLE) instanceof List<?> list) invisible += list.size();
        }
        check(contextKinds.equals(Set.of("CLASS", "FIELD", "METHOD", "CODE")), "missing scope kinds " + contextKinds);
        check(visible > 0 && invisible > 0, "missing visibility");
        return TypeAnnotationAudit.map("path", path.toString().replace('\\', '/'), "sha256", TypeAnnotationAudit.sha(data),
                "bytes", data.length, "attributes", m.attributeCount, "annotations", m.annotationCount,
                "visible_annotations", visible, "invisible_annotations", invisible, "target_types", targets,
                "type_path_kinds", paths, "element_tags", tags, "annotated_scope_kinds", contextKinds,
                "classes_loaded_or_executed", false);
    }
    public static void main(String[] args) throws Exception {
        check(args.length == 3, "expected fixture21-dir fixture17-dir output-dir");
        Path output = Path.of(args[2]); Files.createDirectories(output);
        byte[] base = fixture(-1, -1);
        Files.write(output.resolve("scope-fixture.class"), base);
        Files.writeString(output.resolve("scope-inventory.json"), TypeAnnotationAudit.json(TypeAnnotationAudit.parse(base, "Fixture", "all").record()) + "\n");
        test("all inventory keeps class/field/method/Code separate with both visibilities", () -> {
            TypeAnnotationAudit.Model m = TypeAnnotationAudit.parse(base, "Fixture", "all");
            check(m.scopes.keySet().equals(new TreeSet<>(SCOPES)), "unexpected scope keys " + m.scopes.keySet());
            check(m.attributeCount == 8 && m.annotationCount == 8, "expected 8 attributes/8 annotations");
            for (String key : SCOPES) {
                Map<?, ?> scope = (Map<?, ?>)m.scopes.get(key);
                Map<?, ?> attrs = (Map<?, ?>)scope.get("attributes");
                check(attrs.keySet().equals(Set.of(TypeAnnotationAudit.VISIBLE, TypeAnnotationAudit.INVISIBLE)), "visibility merged");
                check(scope.containsKey("instruction_context") == key.startsWith("CODE "), "Code context leaked into member scope");
            }
        });
        for (int i = 0; i < SCOPES.size(); i++) {
            final int selected = i;
            test("exact selection returns only " + KINDS.get(i), () -> {
                TypeAnnotationAudit.Model m = TypeAnnotationAudit.parse(base, "Fixture", SCOPES.get(selected));
                check(m.scopes.keySet().equals(Set.of(SCOPES.get(selected))), "selection expanded");
                check(m.attributeCount == 2 && m.annotationCount == 2, "selection counter includes another scope");
            });
            for (int j = 0; j < SCOPES.size(); j++) {
                final int changed = j;
                test("selection " + KINDS.get(i) + " observes change in " + KINDS.get(j) + " iff same scope", () -> {
                    Map<String, Object> r = compare(base, fixture(changed, -1), SCOPES.get(selected)); proofFlags(r);
                    check(Boolean.TRUE.equals(r.get("entire_selected_inventory_parsed")), TypeAnnotationAudit.json(r));
                    check(Boolean.valueOf(changed != selected).equals(r.get("annotation_equal")), TypeAnnotationAudit.json(r));
                    check((changed == selected ? "ANNOTATION_DIFFERENT" : "SUPPLEMENTAL_ANNOTATION_EQUAL").equals(r.get("status")), TypeAnnotationAudit.json(r));
                });
            }
            test("all selection observes " + KINDS.get(i) + " change", () -> {
                Map<String, Object> r = compare(base, fixture(selected, -1), "all"); proofFlags(r);
                check("ANNOTATION_DIFFERENT".equals(r.get("status")), TypeAnnotationAudit.json(r));
            });
            test("malformed unselected " + KINDS.get((i + 1) % 4) + " invalidates " + KINDS.get(i) + " selection", () ->
                    rejected(fixture(-1, (selected + 1) % 4), SCOPES.get(selected), "invalid/reserved target_type"));
        }
        for (int target : TypeAnnotationAuditTest.TARGETS) {
            String legal = TypeAnnotationAuditTest.context(target);
            for (String kind : KINDS) if (!kind.equals(legal))
                test(String.format(Locale.ROOT, "0x%02x illegal in %s (legal %s)", target, kind, legal), () ->
                        rejected(TypeAnnotationAuditTest.withTarget(target, TypeAnnotationAuditTest.info(target), kind, u1(0)), "all", wrongReason(target)));
        }
        for (int target : new int[]{0x02, 0x0f, 0x18, 0x3f, 0x4c, 0xff})
            test("reserved target type " + target, () -> rejected(TypeAnnotationAuditTest.withTarget(target, u1(), "FIELD", u1(0)), "all", "invalid/reserved target_type"));
        test("unknown type_path kind", () -> rejected(TypeAnnotationAuditTest.withTarget(0x13, u1(), "FIELD", u1(1, 4, 0)), "all", "invalid type_path"));
        for (int kind : new int[]{0, 1, 2})
            test("type_path nonzero argument forbidden for kind " + kind, () ->
                    rejected(TypeAnnotationAuditTest.withTarget(0x13, u1(), "FIELD", u1(1, kind, 255)), "all", "invalid type_path"));
        for (byte[] payload : List.of(u1(0x13, 1, 3), u1(0x40, 0), u1(0x47, 0))) {
            String label = Arrays.toString(payload);
            test("truncated path/target payload " + label, () -> {
                TypeAnnotationAuditTest.B b = new TypeAnnotationAuditTest.B();
                TypeAnnotationAuditTest.A attr = b.attr(TypeAnnotationAudit.VISIBLE, cat(u2(1), payload));
                if ((payload[0] & 255) == 0x13) b.field(attr);
                else b.method(1, "()V", b.code(u1(177), 1, new int[0][], attr));
                rejected(b.build(), "all", "truncated");
            });
        }
        test("type_path validity is structural: unresolved generic argument 255 accepted", () -> {
            byte[] data = TypeAnnotationAuditTest.withTarget(0x13, u1(), "FIELD", u1(1, 3, 255));
            Map<String, Object> r = compare(data, data, "all"); proofFlags(r);
            check(Boolean.TRUE.equals(r.get("annotation_equal")), TypeAnnotationAudit.json(r));
        });
        test("missing exact scope is unresolved rather than empty equality", () -> rejected(base, "CODE missing ()V", "exact selection does not exist"));
        test("synthetic inventory serialization deterministic", () ->
                check(TypeAnnotationAudit.json(TypeAnnotationAudit.parse(base, "Fixture", "all").record()).equals(
                        TypeAnnotationAudit.json(TypeAnnotationAudit.parse(base, "Fixture", "all").record())), "non-deterministic inventory"));
        List<Object> compilerFixtures = new ArrayList<>();
        for (int i = 0; i < 2; i++) {
            final int compiler = i;
            test("javac" + (i == 0 ? "21" : "17") + " --release 17 fixture: 22 targets, 4 paths, 13 tags, 4 scopes", () ->
                    compilerFixtures.add(fixtureCoverage(Path.of(args[compiler]).resolve("JavacTargets.class"))));
        }
        Map<String, Object> result = TypeAnnotationAudit.map("schema", "task38-existing-tool-scope-tests-v1", "test_count", TESTS.size(),
                "failures", failures, "tests", TESTS, "compiler_fixtures", compilerFixtures,
                "scope_matrix_tests", 16, "wrong_scope_target_tests", 66,
                "java_runtime", System.getProperty("java.runtime.version"), "strict_match_proven", false,
                "runtime", false, "whole", false, "target_classes_loaded_or_executed", false);
        Files.writeString(output.resolve("scope-tests.json"), TypeAnnotationAudit.json(result) + "\n");
        System.out.println(TypeAnnotationAudit.json(TypeAnnotationAudit.map("test_count", TESTS.size(), "failures", failures,
                "report", output.resolve("scope-tests.json").toString())));
        if (failures != 0) throw new AssertionError(failures + " tests failed");
    }
}
