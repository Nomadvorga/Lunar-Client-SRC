package lunardeobf;

import com.sun.source.tree.BlockTree;
import com.sun.source.tree.CaseTree;
import com.sun.source.tree.EnhancedForLoopTree;
import com.sun.source.tree.ExpressionTree;
import com.sun.source.tree.LabeledStatementTree;
import com.sun.source.tree.ParameterizedTypeTree;
import com.sun.source.tree.ParenthesizedTree;
import com.sun.source.tree.StatementTree;
import com.sun.source.tree.TypeCastTree;
import com.sun.source.util.TreeScanner;
import java.util.List;

/**
 * Spellings of newer Java written the way a source before Java 5 had to write them, for classes
 * built from such a source: a javac that is given the old source level compiles them as the
 * original was, but takes none of what a decompiler writes for the same instructions.
 */
final class OldSource {
    private OldSource() {
    }

    private static ExpressionTree bare(ExpressionTree tree) {
        while (tree instanceof ParenthesizedTree inside) {
            tree = inside.getExpression();
        }
        return tree;
    }

    /**
     * {@code for (T x : all) { use(x); }} as
     * {@code Iterator it = all.iterator(); while (it.hasNext()) { T x = (T)it.next(); use(x); }}.
     * Only loops that are statements of a block: the iterator needs a declaration in front of the loop.
     */
    static String withoutForEach(String text) {
        SourceForms.Parsed parsed = SourceForms.parse(text);
        if (parsed == null) {
            return null;
        }
        int[] count = {0};
        new TreeScanner<Void, Void>() {
            @Override public Void visitBlock(BlockTree node, Void unused) {
                lower(node.getStatements());
                return super.visitBlock(node, unused);
            }

            @Override public Void visitCase(CaseTree node, Void unused) {
                if (node.getStatements() != null) {
                    lower(node.getStatements());
                }
                return super.visitCase(node, unused);
            }

            private void lower(List<? extends StatementTree> statements) {
                for (StatementTree statement : statements) {
                    StatementTree inner = statement;
                    while (inner instanceof LabeledStatementTree labeled) {
                        inner = labeled.getStatement();
                    }
                    if (!(inner instanceof EnhancedForLoopTree loop)) {
                        continue;
                    }
                    String name;
                    do {
                        name = "iterator" + ++count[0];
                    } while (text.contains(name));
                    String type = parsed.text(loop.getVariable().getType());
                    String element = type + " " + loop.getVariable().getName() + " = "
                            + (type.equals("Object") || type.equals("java.lang.Object") ? "" : "(" + type + ")") + name + ".next();";
                    boolean braced = loop.getStatement() instanceof BlockTree;
                    String indent = SourceForms.indent(text, parsed.start(statement));
                    // The cast a for-each over a raw collection was mended with names a type with arguments.
                    ExpressionTree all = bare(loop.getExpression());
                    while (all instanceof TypeCastTree cast && parsed.text(cast.getType()).matches("(java\\.lang\\.)?Iterable(<.*>)?")) {
                        all = bare(cast.getExpression());
                    }
                    parsed.edits.add(new Object[] {parsed.start(statement), parsed.start(loop.getStatement()) + (braced ? 1 : 0),
                            "java.util.Iterator " + name + " = (" + parsed.text(all) + ").iterator();\n" + indent
                                    + text.substring(parsed.start(statement), parsed.start(loop))
                                    + "while (" + name + ".hasNext()) {\n" + indent + "   " + element + (braced ? "" : "\n" + indent + "   ")});
                    if (!braced) {
                        parsed.edits.add(new Object[] {parsed.end(loop), parsed.end(loop), "\n" + indent + "}"});
                    }
                }
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }

    /** {@code new WeakReference<Object>(x)} and {@code (Class<?>[])null} as the raw {@code new WeakReference(x)} and {@code (Class[])null}. */
    static String withoutTypeArguments(String text) {
        SourceForms.Parsed parsed = SourceForms.parse(text);
        if (parsed == null) {
            return null;
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitParameterizedType(ParameterizedTypeTree node, Void unused) {
                parsed.edits.add(new Object[] {parsed.start(node), parsed.end(node), parsed.text(node.getType())});
                return null;
            }
        }.scan(parsed.unit, null);
        return parsed.result();
    }
}
