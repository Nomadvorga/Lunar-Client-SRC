package lunardeobf;

import com.sun.source.tree.BlockTree;
import com.sun.source.tree.IdentifierTree;
import com.sun.source.tree.LiteralTree;
import com.sun.source.tree.MethodTree;
import com.sun.source.tree.PrimitiveTypeTree;
import com.sun.source.tree.StatementTree;
import com.sun.source.tree.VariableTree;
import com.sun.source.util.TreeScanner;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.lang.model.type.TypeKind;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.IntInsnNode;
import org.objectweb.asm.tree.LdcInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;

/**
 * A local's first value that is never read: {@code int n = given; if (a) n = 1; else n = 2;}.
 * The store is in the original's code, but a decompiler that sees no use of it writes
 * {@code int n;}, or writes a first value where the original has none. Likewise a value read once
 * more than a decompiler writes it. All of these work at the one place where the code leaves the
 * original's.
 */
final class DeadStores {
    private DeadStores() {
    }

    /** What the original stores at the instruction where the compiled code leaves it: {store opcode, value as source}, or null. */
    private static Object[] stored(MethodNode method, int index, List<String> parameters) {
        List<AbstractInsnNode> insns = new ArrayList<>();
        for (AbstractInsnNode insn : method.instructions) {
            if (insn.getOpcode() >= 0) {
                insns.add(insn);
            }
        }
        if (index < 0 || index + 1 >= insns.size()) {
            return null;
        }
        AbstractInsnNode value = insns.get(index);
        int store = insns.get(index + 1).getOpcode();
        if (store < Opcodes.ISTORE || store > Opcodes.ASTORE) {
            return null;
        }
        int opcode = value.getOpcode();
        String written = null;
        if (opcode >= Opcodes.ICONST_M1 && opcode <= Opcodes.ICONST_5) {
            written = Integer.toString(opcode - Opcodes.ICONST_0);
        } else if (value instanceof IntInsnNode pushed && (opcode == Opcodes.BIPUSH || opcode == Opcodes.SIPUSH)) {
            written = Integer.toString(pushed.operand);
        } else if (opcode == Opcodes.LCONST_0 || opcode == Opcodes.LCONST_1) {
            written = (opcode - Opcodes.LCONST_0) + "L";
        } else if (opcode >= Opcodes.FCONST_0 && opcode <= Opcodes.FCONST_2) {
            written = (opcode - Opcodes.FCONST_0) + ".0F";
        } else if (opcode == Opcodes.DCONST_0 || opcode == Opcodes.DCONST_1) {
            written = (opcode - Opcodes.DCONST_0) + ".0";
        } else if (opcode == Opcodes.ACONST_NULL) {
            written = "null";
        } else if (value instanceof LdcInsnNode constant) {
            Object loaded = constant.cst;
            written = loaded instanceof Integer ? loaded.toString() : loaded instanceof Long ? loaded + "L"
                    : loaded instanceof Float real && !real.isNaN() && !real.isInfinite() ? loaded + "F"
                    : loaded instanceof Double real && !real.isNaN() && !real.isInfinite() ? loaded.toString() : null;
        } else if (value instanceof VarInsnNode read && opcode >= Opcodes.ILOAD && opcode <= Opcodes.ALOAD) {
            int slot = (method.access & Opcodes.ACC_STATIC) != 0 ? 0 : 1;
            if (read.var == 0 && slot == 1) {
                written = "this";
            }
            Type[] types = Type.getArgumentTypes(method.desc);
            for (int i = 0; i < types.length && i < parameters.size(); i++) {
                if (slot == read.var) {
                    written = parameters.get(i);
                }
                slot += types[i].getSize();
            }
        }
        return written == null ? null : new Object[] {store, written};
    }

    private static boolean fits(VariableTree variable, int store) {
        TypeKind kind = variable.getType() instanceof PrimitiveTypeTree primitive ? primitive.getPrimitiveTypeKind() : null;
        return switch (store) {
            case Opcodes.ISTORE -> kind == TypeKind.INT || kind == TypeKind.SHORT || kind == TypeKind.BYTE || kind == TypeKind.BOOLEAN;
            case Opcodes.LSTORE -> kind == TypeKind.LONG;
            case Opcodes.FSTORE -> kind == TypeKind.FLOAT;
            case Opcodes.DSTORE -> kind == TypeKind.DOUBLE;
            default -> kind == null && variable.getType() != null;
        };
    }

    /**
     * {@code int n;} as {@code int n = given;} in front of the statement where the compiled code
     * leaves the original's, when the original stores a constant or a parameter there.
     */
    static String set(String text, List<int[]> ranges, Map<String, ClassNode> originals, ClassDiff.Result result) {
        SourceForms.Parsed parsed = ranges.isEmpty() || result.partedFrom.isEmpty() ? null : SourceForms.parse(text);
        if (parsed == null) {
            return null;
        }
        for (Map.Entry<List<String>, Integer> parted : result.partedFrom.entrySet()) {
            List<String> method = parted.getKey();
            ClassNode owner = originals.get(method.get(0));
            MethodNode original = null;
            for (MethodNode one : owner == null ? List.<MethodNode>of() : owner.methods) {
                original = one.name.equals(result.originalName(method)) && one.desc.equals(method.get(2)) ? one : original;
            }
            if (original == null) {
                continue;
            }
            MethodNode code = original;
            new TreeScanner<Void, MethodTree>() {
                @Override public Void visitMethod(MethodTree node, MethodTree unused) {
                    return node.getName().contentEquals(method.get(1)) && node.getParameters().size() == Type.getArgumentTypes(code.desc).length && parsed.within(node, ranges)
                            ? super.visitMethod(node, node) : super.visitMethod(node, null);
                }

                @Override public Void visitBlock(BlockTree node, MethodTree inside) {
                    List<? extends StatementTree> statements = node.getStatements();
                    for (int i = 0; inside != null && i + 1 < statements.size(); i++) {
                        if (!(statements.get(i) instanceof VariableTree variable) || variable.getInitializer() != null
                                || statements.get(i + 1) instanceof VariableTree || !begins(ranges, parsed.start(statements.get(i + 1)))) {
                            continue;
                        }
                        Object[] stored = stored(code, parted.getValue(),
                                inside.getParameters().stream().map(parameter -> parameter.getName().toString()).toList());
                        int end = parsed.end(variable);
                        if (stored != null && fits(variable, (int) stored[0]) && end > 0 && text.charAt(end - 1) == ';') {
                            String value = (String) stored[1];
                            if (variable.getType() instanceof PrimitiveTypeTree primitive && primitive.getPrimitiveTypeKind() == TypeKind.BOOLEAN) {
                                value = value.equals("0") ? "false" : value.equals("1") ? "true" : value;
                            }
                            parsed.edits.add(new Object[] {end - 1, end - 1, " = " + value});
                        }
                    }
                    return super.visitBlock(node, inside);
                }
            }.scan(parsed.unit, null);
        }
        return parsed.result();
    }

    private static boolean begins(List<int[]> ranges, int position) {
        for (int[] range : ranges) {
            if (position >= range[0] && position <= range[1]) {
                return true;
            }
        }
        return false;
    }

    /**
     * {@code a.at = this.n++;} as {@code a.at = this.n; this.n++;} at the place where the compiled
     * code leaves the original's: the two statements read the value twice where the one keeps it
     * on the stack.
     */
    static String splitAssigned(String text, List<int[]> ranges) {
        SourceForms.Parsed parsed = ranges.isEmpty() ? null : SourceForms.parse(text);
        if (parsed == null) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitBlock(BlockTree node, Void unused) {
                for (StatementTree statement : node.getStatements()) {
                    if (statement instanceof com.sun.source.tree.ExpressionStatementTree whole
                            && whole.getExpression() instanceof com.sun.source.tree.AssignmentTree assigned
                            && SourceForms.bare(assigned.getExpression()) instanceof com.sun.source.tree.UnaryTree counted
                            && (counted.getKind() == com.sun.source.tree.Tree.Kind.POSTFIX_INCREMENT
                                    || counted.getKind() == com.sun.source.tree.Tree.Kind.POSTFIX_DECREMENT)
                            && parsed.within(statement, ranges)
                            && !parsed.text(assigned.getVariable()).equals(parsed.text(counted.getExpression()))) {
                        parsed.edits.add(new Object[] {parsed.start(statement), parsed.end(statement),
                                parsed.text(assigned.getVariable()) + " = " + parsed.text(counted.getExpression()) + ";\n"
                                        + SourceForms.indent(text, parsed.start(statement)) + parsed.text(counted) + ";"});
                    }
                }
                return super.visitBlock(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    /** {@code int n = 0;} as {@code int n;} at the place where the compiled code leaves the original's; javac rejects it where the value is read. */
    static String unset(String text, List<int[]> ranges) {
        SourceForms.Parsed parsed = ranges.isEmpty() ? null : SourceForms.parse(text);
        if (parsed == null) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitBlock(BlockTree node, Void unused) {
                for (StatementTree statement : node.getStatements()) {
                    if (statement instanceof VariableTree variable && parsed.within(variable, ranges)
                            && (variable.getInitializer() instanceof LiteralTree || variable.getInitializer() instanceof IdentifierTree)) {
                        int from = text.lastIndexOf('=', parsed.start(variable.getInitializer()));
                        while (from > 0 && text.charAt(from - 1) == ' ') {
                            from--;
                        }
                        parsed.edits.add(new Object[] {from, parsed.end(variable.getInitializer()), ""});
                    }
                }
                return super.visitBlock(node, unused);
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }
}
