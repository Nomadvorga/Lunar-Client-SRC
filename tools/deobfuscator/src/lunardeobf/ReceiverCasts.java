package lunardeobf;

import com.sun.source.tree.ExpressionTree;
import com.sun.source.tree.IdentifierTree;
import com.sun.source.tree.MemberSelectTree;
import com.sun.source.tree.MethodInvocationTree;
import com.sun.source.tree.ParenthesizedTree;
import com.sun.source.util.TreeScanner;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.function.Supplier;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;

/**
 * For a method called on a value the source knows only as an Object,
 * {@code raw.computeIfAbsent(k, f).add(x)}: where every call of that name and number of arguments
 * in the original is made on one class, the value is cast to it, {@code ((List)raw.get(k)).add(x)},
 * which is the check the original makes on a value whose type was a type argument.
 */
final class ReceiverCasts {
    private ReceiverCasts() {
    }

    private static final Pattern UNKNOWN = Pattern.compile(
            "symbol:\\s+method ([\\w$]+)\\(.*\\)\\s+location: (?:class java\\.lang\\.Object|variable [\\w$]+ of type java\\.lang\\.Object)\\s*$");

    /** Rewrites {@code source} in place. False when javac missed no method of an Object. */
    static boolean apply(Path source, CompilePool.Outcome outcome, Supplier<Map<String, ClassNode>> originals) {
        boolean unknown = false;
        for (String[] d : outcome.diagnostics) {
            unknown |= d[0].equals("compiler.err.cant.resolve.location.args") && d.length > 3 && d[3] != null && UNKNOWN.matcher(d[3]).find();
        }
        if (!unknown) {
            return false;
        }
        try {
            String text = Files.readString(source, StandardCharsets.UTF_8);
            String mended = cast(text, outcome, originals.get());
            if (mended == null) {
                return false;
            }
            Files.writeString(source, mended, StandardCharsets.UTF_8);
            return true;
        } catch (IOException | RuntimeException e) {
            return false;
        }
    }

    static String cast(String text, CompilePool.Outcome outcome, Map<String, ClassNode> originals) {
        // {start, end, method name}
        List<Object[]> places = new ArrayList<>();
        for (String[] d : outcome.diagnostics) {
            Matcher m = d[0].equals("compiler.err.cant.resolve.location.args") && d.length > 3 && d[3] != null ? UNKNOWN.matcher(d[3]) : null;
            if (m != null && m.find()) {
                places.add(new Object[] {Integer.parseInt(d[1]), Integer.parseInt(d[2]), m.group(1)});
            }
        }
        SourceForms.Parsed parsed = places.isEmpty() ? null : SourceForms.parse(text);
        if (parsed == null) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitMethodInvocation(MethodInvocationTree node, Void unused) {
                if (node.getMethodSelect() instanceof MemberSelectTree select) {
                    for (Object[] place : places) {
                        if (parsed.start(select) == (Integer) place[0] && select.getIdentifier().contentEquals((String) place[2])
                                && ((Integer) place[1] < 0 || parsed.end(select) == (Integer) place[1])) {
                            Set<String> owners = owners(originals, (String) place[2], node.getArguments().size());
                            ExpressionTree receiver = select.getExpression();
                            if (owners.size() == 1 && !owners.contains("java/lang/Object")) {
                                boolean plain = receiver instanceof IdentifierTree || receiver instanceof MemberSelectTree
                                        || receiver instanceof MethodInvocationTree || receiver instanceof ParenthesizedTree;
                                parsed.edits.add(new Object[] {parsed.start(receiver), parsed.end(receiver),
                                        "((" + owners.iterator().next().replace('/', '.').replace('$', '.') + ")"
                                                + (plain ? parsed.text(receiver) : "(" + parsed.text(receiver) + ")") + ")"});
                            }
                            break;
                        }
                    }
                }
                return super.visitMethodInvocation(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    /** The classes the original calls an instance method of this name and number of arguments on. */
    private static Set<String> owners(Map<String, ClassNode> originals, String name, int arguments) {
        Set<String> owners = new TreeSet<>();
        for (ClassNode owner : originals.values()) {
            for (MethodNode method : owner.methods) {
                for (AbstractInsnNode insn : method.instructions) {
                    if (insn instanceof MethodInsnNode call && call.getOpcode() != Opcodes.INVOKESTATIC && call.name.equals(name)
                            && Type.getArgumentTypes(call.desc).length == arguments && !call.owner.startsWith("[")) {
                        owners.add(call.owner);
                    }
                }
            }
        }
        return owners;
    }
}
