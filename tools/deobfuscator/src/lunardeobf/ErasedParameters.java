package lunardeobf;

import com.sun.source.tree.MethodTree;
import com.sun.source.tree.Tree;
import com.sun.source.util.TreeScanner;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.function.ToIntFunction;

/**
 * A method written with a parameter of another type than the method it overrides has there,
 * {@code encode(Object value, ..)} for {@code encode(R value, ..)}: a decompiler that lost the
 * type variable writes its erasure, and javac then sees two methods of the same erasure of which
 * neither overrides the other. The parameter gets the type javac names for the overridden method
 * where it then finds fewer errors; the erasure is the same, so the instructions are too.
 */
final class ErasedParameters {
    private static final String CLASH = "compiler.err.name.clash.same.erasure.no.override";

    private ErasedParameters() {
    }

    /** Rewrites {@code source} in place. False when javac names no such method. */
    static boolean apply(Path source, CompilePool.Outcome outcome, ToIntFunction<String> errors) {
        try {
            String text = Files.readString(source, StandardCharsets.UTF_8);
            String mended = errors == null ? null : retyped(text, outcome, errors);
            if (mended == null) {
                return false;
            }
            Files.writeString(source, mended, StandardCharsets.UTF_8);
            return true;
        } catch (IOException | RuntimeException e) {
            return false;
        }
    }

    /** The text with the overridden methods' parameter types on the methods javac names; null when javac is no better off. */
    static String retyped(String text, CompilePool.Outcome outcome, ToIntFunction<String> errors) {
        // {place, name, written parameter types, overridden parameter types}
        List<Object[]> clashes = new ArrayList<>();
        for (String[] d : outcome.diagnostics) {
            int place = Integer.parseInt(d[1]);
            if (!d[0].equals(CLASH) || d.length < 4 || d[3] == null || place < 0 || place > text.length()) {
                continue;
            }
            int first = d[3].indexOf('(');
            int firstEnd = first < 0 ? -1 : d[3].indexOf(')', first);
            int second = firstEnd < 0 ? -1 : d[3].indexOf('(', firstEnd);
            int secondEnd = second < 0 ? -1 : d[3].indexOf(')', second);
            if (secondEnd < 0) {
                continue;
            }
            String name = d[3].substring(0, first);
            name = name.substring(name.lastIndexOf(' ') + 1);
            clashes.add(new Object[] {place, name, types(d[3].substring(first + 1, firstEnd)), types(d[3].substring(second + 1, secondEnd))});
        }
        SourceForms.Parsed parsed = clashes.isEmpty() ? null : SourceForms.parse(text);
        if (parsed == null) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitMethod(MethodTree node, Void unused) {
                for (Object[] clash : clashes) {
                    @SuppressWarnings("unchecked") List<String> written = (List<String>) clash[2];
                    @SuppressWarnings("unchecked") List<String> overridden = (List<String>) clash[3];
                    int place = (int) clash[0];
                    int body = node.getBody() == null ? parsed.end(node) : parsed.start(node.getBody());
                    if (place < parsed.start(node) || place > body || !node.getName().contentEquals((String) clash[1])
                            || node.getParameters().size() != written.size() || written.size() != overridden.size()) {
                        continue;
                    }
                    for (int i = 0; i < written.size(); i++) {
                        Tree type = node.getParameters().get(i).getType();
                        String wanted = overridden.get(i);
                        if (!written.get(i).equals(wanted) && !wanted.contains("#") && !wanted.contains("capture") && !wanted.contains("?")
                                && parsed.start(type) >= 0 && parsed.end(type) > parsed.start(type)) {
                            parsed.edits.add(new Object[] {parsed.start(type), parsed.end(type), wanted});
                        }
                    }
                }
                return super.visitMethod(node, unused);
            }
        }.scan(parsed.unit, null);
        String all = parsed.result();
        int before = all == null ? -1 : errors.applyAsInt(text);
        int after = before < 0 ? -1 : errors.applyAsInt(all);
        return after >= 0 && after < before ? all : null;
    }

    /** The types of a parameter list as javac prints it, {@code a.B<C,D>,E}. */
    private static List<String> types(String list) {
        List<String> types = new ArrayList<>();
        int depth = 0;
        int from = 0;
        for (int at = 0; at <= list.length(); at++) {
            char c = at < list.length() ? list.charAt(at) : ',';
            depth += c == '<' ? 1 : c == '>' ? -1 : 0;
            if (c == ',' && depth == 0) {
                if (at > from) {
                    types.add(list.substring(from, at).trim());
                }
                from = at + 1;
            }
        }
        return types;
    }
}
