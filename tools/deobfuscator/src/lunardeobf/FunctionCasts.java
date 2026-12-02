package lunardeobf;

import com.sun.source.tree.ClassTree;
import com.sun.source.tree.ExpressionTree;
import com.sun.source.tree.IdentifierTree;
import com.sun.source.tree.LambdaExpressionTree;
import com.sun.source.tree.MemberReferenceTree;
import com.sun.source.tree.MemberSelectTree;
import com.sun.source.tree.MethodInvocationTree;
import com.sun.source.tree.MethodTree;
import com.sun.source.util.TreeScanner;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.InvokeDynamicInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;

/**
 * A lambda or method reference the original made as a narrower interface than the parameter it
 * is passed for, {@code handle(type, (Checked<Event>)this::on)} for a {@code Consumer} parameter:
 * the cast leaves no instruction, only the interface the call site names, so a decompiler drops it.
 */
final class FunctionCasts {
    private FunctionCasts() {
    }

    /**
     * For each differing method, the calls that take a lambda as their last argument are paired
     * in order with the original's, and where the original makes another interface than the
     * parameter's the argument is cast to it, with the types the call site gives its method.
     *
     * @return the mended source, or null when no call site of a differing method is such a one
     */
    static String refine(String text, Map<String, ClassNode> originals, ClassDiff.Result result) {
        SourceForms.Parsed parsed = null;
        for (List<String> method : result.partedAt.keySet()) {
            ClassNode owner = originals.get(method.get(0));
            MethodNode original = null;
            for (MethodNode code : owner == null ? List.<MethodNode>of() : owner.methods) {
                original = code.name.equals(result.originalName(method)) && code.desc.equals(method.get(2)) ? code : original;
            }
            if (original == null || method.get(1).startsWith("lambda$") || !method.get(1).equals(result.originalName(method))) {
                continue;
            }
            // {called name, cast or null} per call that takes a call site's result as its last argument
            List<String[]> made = new ArrayList<>();
            boolean narrowed = false;
            for (AbstractInsnNode insn : original.instructions) {
                if (insn instanceof InvokeDynamicInsnNode site && site.bsm.getOwner().equals("java/lang/invoke/LambdaMetafactory")
                        && next(insn) instanceof MethodInsnNode call) {
                    Type[] parameters = Type.getArgumentTypes(call.desc);
                    Type as = Type.getReturnType(site.desc);
                    String cast = parameters.length > 0 && !parameters[parameters.length - 1].equals(as) ? cast(site, as) : null;
                    narrowed |= cast != null;
                    made.add(new String[] {call.name, cast});
                }
            }
            parsed = !narrowed || parsed != null ? parsed : SourceForms.parse(text);
            if (!narrowed || parsed == null) {
                continue;
            }
            SourceForms.Parsed tree = parsed;
            String simple = method.get(0).substring(Math.max(method.get(0).lastIndexOf('/'), method.get(0).lastIndexOf('$')) + 1);
            new TreeScanner<Void, Void>() {
                @Override public Void visitMethod(MethodTree node, Void unused) {
                    String name = node.getName().contentEquals("<init>") ? "<init>" : node.getName().toString();
                    if (!name.equals(method.get(1)) || node.getParameters().size() != Type.getArgumentTypes(method.get(2)).length
                            || node.getBody() == null) {
                        return null;
                    }
                    List<ExpressionTree> passed = new ArrayList<>();
                    List<String> names = new ArrayList<>();
                    new TreeScanner<Void, Void>() {
                        @Override public Void visitMethodInvocation(MethodInvocationTree call, Void none) {
                            // In the order of the code: what a call is made on and with comes before the call.
                            super.visitMethodInvocation(call, none);
                            ExpressionTree last = call.getArguments().isEmpty() ? null : call.getArguments().get(call.getArguments().size() - 1);
                            ExpressionTree bare = last;
                            while (SourceForms.bare(bare) instanceof com.sun.source.tree.TypeCastTree inner) {
                                bare = inner.getExpression();
                            }
                            bare = SourceForms.bare(bare);
                            if (bare instanceof LambdaExpressionTree || bare instanceof MemberReferenceTree) {
                                ExpressionTree select = call.getMethodSelect();
                                passed.add(last);
                                names.add(select instanceof MemberSelectTree member ? member.getIdentifier().toString()
                                        : select instanceof IdentifierTree plain ? plain.getName().toString() : "");
                            }
                            return null;
                        }

                        @Override public Void visitLambdaExpression(LambdaExpressionTree lambda, Void none) {
                            return null;
                        }

                        @Override public Void visitClass(ClassTree inner, Void none) {
                            return null;
                        }
                    }.scan(node.getBody(), null);
                    if (passed.size() != made.size()) {
                        return null;
                    }
                    for (int i = 0; i < passed.size(); i++) {
                        if (!names.get(i).equals(made.get(i)[0])) {
                            return null;
                        }
                    }
                    for (int i = 0; i < passed.size(); i++) {
                        ExpressionTree argument = passed.get(i);
                        if (made.get(i)[1] != null && (SourceForms.bare(argument) instanceof LambdaExpressionTree
                                || SourceForms.bare(argument) instanceof MemberReferenceTree)) {
                            tree.edits.add(new Object[] {tree.start(argument), tree.end(argument),
                                    "(" + made.get(i)[1] + ")" + (argument instanceof LambdaExpressionTree ? "(" + tree.text(argument) + ")"
                                            : tree.text(argument))});
                        }
                    }
                    return null;
                }

                @Override public Void visitClass(ClassTree node, Void unused) {
                    return node.getSimpleName().contentEquals(simple) || node.getSimpleName().isEmpty() ? super.visitClass(node, unused) : null;
                }
            }.scan(parsed.unit, null);
        }
        return parsed == null ? null : parsed.result();
    }

    private static AbstractInsnNode next(AbstractInsnNode insn) {
        AbstractInsnNode next = insn.getNext();
        while (next != null && next.getOpcode() < 0) {
            next = next.getNext();
        }
        return next;
    }

    /** The interface with, as its type arguments, the types the call site puts where the interface's method has others. */
    private static String cast(InvokeDynamicInsnNode site, Type as) {
        if (site.bsmArgs.length < 3 || !(site.bsmArgs[0] instanceof Type erased) || !(site.bsmArgs[2] instanceof Type actual)) {
            return null;
        }
        Type[] general = erased.getArgumentTypes();
        Type[] given = actual.getArgumentTypes();
        Set<String> arguments = new LinkedHashSet<>();
        for (int i = 0; i < general.length && i < given.length; i++) {
            if (!general[i].equals(given[i]) && given[i].getSort() == Type.OBJECT) {
                arguments.add(given[i].getClassName().replace('$', '.'));
            }
        }
        if (!erased.getReturnType().equals(actual.getReturnType()) && actual.getReturnType().getSort() == Type.OBJECT) {
            arguments.add(actual.getReturnType().getClassName().replace('$', '.'));
        }
        return as.getClassName().replace('$', '.') + (arguments.isEmpty() ? "" : "<" + String.join(", ", arguments) + ">");
    }
}
