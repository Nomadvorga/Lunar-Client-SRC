package lunardeobf;

import com.sun.source.tree.AssignmentTree;
import com.sun.source.tree.BlockTree;
import com.sun.source.tree.ClassTree;
import com.sun.source.tree.CompilationUnitTree;
import com.sun.source.tree.ExpressionStatementTree;
import com.sun.source.tree.ExpressionTree;
import com.sun.source.tree.IdentifierTree;
import com.sun.source.tree.LiteralTree;
import com.sun.source.tree.MemberSelectTree;
import com.sun.source.tree.MethodInvocationTree;
import com.sun.source.tree.MethodTree;
import com.sun.source.tree.NewArrayTree;
import com.sun.source.tree.StatementTree;
import com.sun.source.tree.Tree;
import com.sun.source.tree.VariableTree;
import com.sun.source.util.JavacTask;
import com.sun.source.util.SourcePositions;
import com.sun.source.util.TreeScanner;
import com.sun.source.util.Trees;
import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import javax.lang.model.element.Modifier;
import javax.tools.DiagnosticCollector;
import javax.tools.JavaFileObject;
import javax.tools.SimpleJavaFileObject;
import javax.tools.ToolProvider;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldInsnNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.JumpInsnNode;
import org.objectweb.asm.tree.LookupSwitchInsnNode;
import org.objectweb.asm.tree.MethodInsnNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TableSwitchInsnNode;
import org.objectweb.asm.tree.VarInsnNode;
import org.objectweb.asm.tree.analysis.Analyzer;
import org.objectweb.asm.tree.analysis.AnalyzerException;
import org.objectweb.asm.tree.analysis.BasicInterpreter;
import org.objectweb.asm.tree.analysis.BasicValue;
import org.objectweb.asm.tree.analysis.Frame;

/**
 * Puts the first value of an instance field where the original has it: at the declaration or in
 * the constructor body. javac runs the declarations' values right behind the {@code super(...)}
 * call, in front of the constructor's own statements, so for most code the two read the same in
 * the class file and a decompiler picks one. In an inner class they differ: a constructor body
 * reaches the enclosing instance through the constructor's hidden parameter, a declaration through
 * the hidden field. From that the statements of the original constructor are told apart, and the
 * source's assignments move to the same side.
 */
final class FieldInit {
    private FieldInit() {
    }

    /**
     * What the original's constructors say about one class.
     *
     * @param order the fields in the order a constructor first sets them
     * @param body fields set by the constructor's own statements
     * @param initial fields set at their declaration
     */
    record Plan(List<String> order, Set<String> body, Set<String> initial) {
    }

    /** For a unit with constructors that differ from the original's; null when there is nothing to move. */
    static String refine(String text, ClassDiff.Result result, Map<String, ClassNode> originals) {
        // By nesting path below the package, such as Outer.Inner.
        Map<String, Plan> plans = new TreeMap<>();
        for (List<String> method : result.differingMethods) {
            String owner = method.get(0);
            String path = owner.substring(owner.lastIndexOf('/') + 1).replace('$', '.');
            ClassNode original = originals.get(owner);
            if (method.get(1).equals("<init>") && original != null && !plans.containsKey(path)) {
                Plan plan = plan(original);
                if (plan != null) {
                    plans.put(path, plan);
                }
            }
        }
        return plans.isEmpty() ? null : place(text, plans);
    }

    static Plan plan(ClassNode original) {
        List<String> order = new ArrayList<>();
        Set<String> body = new HashSet<>();
        Set<String> initial = new HashSet<>();
        for (MethodNode code : original.methods) {
            if (code.name.equals("<init>")) {
                read(original, code, order, body, initial);
            }
        }
        Set<String> both = new HashSet<>(body);
        both.retainAll(initial);
        body.removeAll(both);
        initial.removeAll(both);
        return body.isEmpty() && initial.isEmpty() ? null : new Plan(order, body, initial);
    }

    /** Sorts the fields one constructor sets in the straight run of statements behind its {@code super(...)} call. */
    private static void read(ClassNode owner, MethodNode code, List<String> order, Set<String> body, Set<String> initial) {
        List<AbstractInsnNode> real = new ArrayList<>();
        for (AbstractInsnNode insn : code.instructions) {
            if (insn.getOpcode() >= 0) {
                real.add(insn);
            }
        }
        // The hidden parameter is stored first of all: this.this$0 = <parameter 1>.
        if (real.size() < 4 || !loads(real.get(0), 0) || !loads(real.get(1), 1) || real.get(2).getOpcode() != Opcodes.PUTFIELD) {
            return;
        }
        FieldInsnNode hidden = (FieldInsnNode) real.get(2);
        boolean synthetic = false;
        for (FieldNode field : owner.fields) {
            synthetic |= field.name.equals(hidden.name) && (field.access & Opcodes.ACC_SYNTHETIC) != 0;
        }
        if (!synthetic || !hidden.owner.equals(owner.name)) {
            return;
        }
        int call = -1;
        int created = 0;
        for (int i = 3; i < real.size() && call < 0; i++) {
            if (real.get(i).getOpcode() == Opcodes.NEW) {
                created++;
            } else if (real.get(i) instanceof MethodInsnNode invoked && invoked.getOpcode() == Opcodes.INVOKESPECIAL
                    && invoked.name.equals("<init>")) {
                if (created > 0) {
                    created--;
                } else {
                    call = i;
                }
            }
        }
        // A constructor that goes on to another one of its class runs no declarations.
        if (call < 0 || !((MethodInsnNode) real.get(call)).owner.equals(owner.superName)) {
            return;
        }
        Frame<BasicValue>[] frames;
        try {
            frames = new Analyzer<>(new BasicInterpreter()).analyze(owner.name, code);
        } catch (AnalyzerException | RuntimeException e) {
            return;
        }
        // A statement starts where the stack is empty.
        List<Integer> starts = new ArrayList<>();
        for (int i = call + 1; i < real.size(); i++) {
            Frame<BasicValue> frame = frames[code.instructions.indexOf(real.get(i))];
            if (frame == null) {
                break;
            }
            if (frame.getStackSize() == 0) {
                starts.add(i);
            }
        }
        Map<String, Integer> setAt = new HashMap<>();
        List<String> seen = new ArrayList<>();
        int firstBody = -1;
        int lastInitial = -1;
        for (int k = 0; k < starts.size(); k++) {
            int from = starts.get(k);
            int to = k + 1 < starts.size() ? starts.get(k + 1) : real.size();
            boolean viaParameter = false;
            boolean viaField = false;
            boolean branches = false;
            for (int i = from; i < to; i++) {
                AbstractInsnNode insn = real.get(i);
                viaParameter |= loads(insn, 1);
                viaField |= insn.getOpcode() == Opcodes.GETFIELD && ((FieldInsnNode) insn).name.equals(hidden.name)
                        && ((FieldInsnNode) insn).owner.equals(owner.name) && loads(real.get(i - 1), 0);
                branches |= insn instanceof JumpInsnNode || insn instanceof TableSwitchInsnNode || insn instanceof LookupSwitchInsnNode
                        || insn.getOpcode() == Opcodes.ATHROW || insn.getOpcode() >= Opcodes.IRETURN && insn.getOpcode() <= Opcodes.RETURN;
            }
            String set = loads(real.get(from), 0) && real.get(to - 1).getOpcode() == Opcodes.PUTFIELD
                    && ((FieldInsnNode) real.get(to - 1)).owner.equals(owner.name) ? ((FieldInsnNode) real.get(to - 1)).name : null;
            if (viaParameter && firstBody < 0) {
                firstBody = k;
            }
            if (viaField) {
                lastInitial = k;
            }
            if (set != null && !setAt.containsKey(set)) {
                setAt.put(set, k);
                seen.add(set);
            } else if (set == null && branches) {
                // Behind a branch the order of the code is no longer the order things run in.
                break;
            }
        }
        if (firstBody >= 0 && lastInitial >= firstBody) {
            return;
        }
        for (String field : seen) {
            if (!order.contains(field)) {
                order.add(field);
            }
            if (firstBody >= 0 && setAt.get(field) >= firstBody) {
                body.add(field);
            } else if (setAt.get(field) <= lastInitial) {
                initial.add(field);
            }
        }
    }

    private static boolean loads(AbstractInsnNode insn, int slot) {
        return insn.getOpcode() == Opcodes.ALOAD && ((VarInsnNode) insn).var == slot;
    }

    private record Edit(int start, int end, String replacement) {
    }

    /**
     * @param plans by nesting path below the package, such as Outer.Inner
     * @return the source with the assignments moved, or null when they all stand where the plans want them
     */
    static String place(String text, Map<String, Plan> plans) {
        JavaFileObject file = new SimpleJavaFileObject(URI.create("string:///Unit.java"), JavaFileObject.Kind.SOURCE) {
            @Override public CharSequence getCharContent(boolean ignoreEncodingErrors) {
                return text;
            }
        };
        // A diagnostic listener is what makes javac record end positions.
        DiagnosticCollector<JavaFileObject> diagnostics = new DiagnosticCollector<>();
        List<Edit> edits = new ArrayList<>();
        try {
            JavacTask task = (JavacTask) ToolProvider.getSystemJavaCompiler()
                    .getTask(null, null, diagnostics, List.of("-proc:none"), null, List.of(file));
            SourcePositions positions = Trees.instance(task).getSourcePositions();
            for (CompilationUnitTree unit : task.parse()) {
                for (Tree type : unit.getTypeDecls()) {
                    if (type instanceof ClassTree declared) {
                        walk(text, unit, positions, declared, declared.getSimpleName().toString(), plans, edits);
                    }
                }
            }
        } catch (IOException | RuntimeException e) {
            return null;
        }
        if (edits.isEmpty()) {
            return null;
        }
        // From the end, so that nothing shifts what is still to do; at one place a removal comes before an insertion.
        List<Edit> sorted = new ArrayList<>(edits);
        sorted.sort((a, b) -> a.start() != b.start() ? Integer.compare(b.start(), a.start()) : Integer.compare(b.end(), a.end()));
        StringBuilder out = new StringBuilder(text);
        for (Edit edit : sorted) {
            out.replace(edit.start(), edit.end(), edit.replacement());
        }
        return out.toString();
    }

    /** One top-level statement of a constructor that sets a field of {@code this}. */
    private record Assigned(String field, int start, int end, String value, ExpressionTree tree) {
    }

    private static void walk(String text, CompilationUnitTree unit, SourcePositions positions, ClassTree declared,
            String path, Map<String, Plan> plans, List<Edit> edits) {
        for (Tree member : declared.getMembers()) {
            if (member instanceof ClassTree nested) {
                walk(text, unit, positions, nested, path + "." + nested.getSimpleName(), plans, edits);
            }
        }
        Plan plan = plans.get(path);
        if (plan == null) {
            return;
        }
        // The constructors that run the declarations: all but those that start with this(...).
        List<MethodTree> constructors = new ArrayList<>();
        for (Tree member : declared.getMembers()) {
            if (member instanceof MethodTree method && method.getName().contentEquals("<init>") && method.getBody() != null
                    && !"this".equals(called(method.getBody()))) {
                constructors.add(method);
            }
        }
        if (constructors.isEmpty()) {
            return;
        }
        List<List<Assigned>> assigned = new ArrayList<>();
        for (MethodTree constructor : constructors) {
            List<Assigned> found = new ArrayList<>();
            for (StatementTree statement : constructor.getBody().getStatements()) {
                if (statement instanceof ExpressionStatementTree whole && whole.getExpression() instanceof AssignmentTree assignment) {
                    String field = assignment.getVariable() instanceof MemberSelectTree select
                            && select.getExpression() instanceof IdentifierTree self && self.getName().contentEquals("this")
                                    ? select.getIdentifier().toString()
                                    : assignment.getVariable() instanceof IdentifierTree plain ? plain.getName().toString() : null;
                    int start = (int) positions.getStartPosition(unit, statement);
                    int end = (int) positions.getEndPosition(unit, statement);
                    int valueStart = (int) positions.getStartPosition(unit, assignment.getExpression());
                    int valueEnd = (int) positions.getEndPosition(unit, assignment.getExpression());
                    if (field != null && start >= 0 && start < valueStart && valueStart < valueEnd && valueEnd < end
                            && text.substring(valueEnd, end).trim().equals(";")) {
                        found.add(new Assigned(field, start, end, text.substring(valueStart, valueEnd), assignment.getExpression()));
                    }
                }
            }
            assigned.add(found);
        }
        List<Edit> mine = new ArrayList<>();
        Set<String> leaving = new HashSet<>();
        // Per constructor, what goes into its body: {place in the original's order, place in the text, statement}.
        List<List<Object[]>> entering = new ArrayList<>();
        for (int i = 0; i < constructors.size(); i++) {
            entering.add(new ArrayList<>());
        }
        for (Tree member : declared.getMembers()) {
            if (!(member instanceof VariableTree field) || field.getModifiers().getFlags().contains(Modifier.STATIC)) {
                continue;
            }
            String name = field.getName().toString();
            int fieldStart = (int) positions.getStartPosition(unit, field);
            int fieldEnd = (int) positions.getEndPosition(unit, field);
            ExpressionTree initializer = field.getInitializer();
            if (fieldStart < 0 || fieldEnd <= fieldStart || text.charAt(fieldEnd - 1) != ';') {
                continue;
            }
            if (plan.body().contains(name) && initializer != null) {
                // `{1, 2}` is only legal at a declaration, and a constant must stay one.
                if (initializer instanceof NewArrayTree array && array.getType() == null
                        || field.getModifiers().getFlags().contains(Modifier.FINAL) && initializer instanceof LiteralTree) {
                    continue;
                }
                int valueStart = (int) positions.getStartPosition(unit, initializer);
                int valueEnd = (int) positions.getEndPosition(unit, initializer);
                if (valueStart <= fieldStart || valueEnd <= valueStart || !text.substring(valueEnd, fieldEnd).trim().equals(";")) {
                    continue;
                }
                int equals = valueStart - 1;
                while (equals > fieldStart && Character.isWhitespace(text.charAt(equals))) {
                    equals--;
                }
                if (text.charAt(equals) != '=') {
                    continue;
                }
                int declarationEnd = equals;
                while (declarationEnd > fieldStart && Character.isWhitespace(text.charAt(declarationEnd - 1))) {
                    declarationEnd--;
                }
                mine.add(new Edit(declarationEnd, fieldEnd, ";"));
                for (int i = 0; i < constructors.size(); i++) {
                    entering.get(i).add(new Object[] {plan.order().indexOf(name), 0, "this." + name + " = " + text.substring(valueStart, valueEnd) + ";"});
                }
            } else if (plan.initial().contains(name) && initializer == null) {
                String value = null;
                List<Edit> removals = new ArrayList<>();
                for (int i = 0; i < constructors.size(); i++) {
                    Assigned first = null;
                    for (Assigned candidate : assigned.get(i)) {
                        if (candidate.field().equals(name)) {
                            first = candidate;
                            break;
                        }
                    }
                    if (first == null || value != null && !value.equals(first.value()) || usesLocals(constructors.get(i), first.tree())) {
                        removals = null;
                        break;
                    }
                    value = first.value();
                    int lineStart = text.lastIndexOf('\n', first.start() - 1) + 1;
                    boolean ownLine = text.substring(lineStart, first.start()).isBlank() && first.end() < text.length() && text.charAt(first.end()) == '\n';
                    removals.add(new Edit(ownLine ? lineStart : first.start(), ownLine ? first.end() + 1 : first.end(), ""));
                }
                if (removals != null && value != null) {
                    mine.addAll(removals);
                    leaving.add(name);
                    mine.add(new Edit(fieldEnd - 1, fieldEnd, " = " + value + ";"));
                }
            }
        }
        for (int i = 0; i < constructors.size(); i++) {
            if (entering.get(i).isEmpty()) {
                continue;
            }
            BlockTree body = constructors.get(i).getBody();
            List<? extends StatementTree> statements = body.getStatements();
            int open = (int) positions.getStartPosition(unit, body);
            if (open < 0 || text.charAt(open) != '{') {
                return;
            }
            int lineStart = text.lastIndexOf('\n', open - 1) + 1;
            int indentEnd = lineStart;
            while (indentEnd < open && Character.isWhitespace(text.charAt(indentEnd))) {
                indentEnd++;
            }
            String indent = "\n" + text.substring(lineStart, indentEnd) + "   ";
            // Behind the super(...) call when there is one, else behind the brace.
            int top = called(body) != null ? (int) positions.getEndPosition(unit, statements.get(0)) : open + 1;
            if (top <= open) {
                return;
            }
            for (Object[] entry : entering.get(i)) {
                int at = top;
                int rank = (int) entry[0];
                // In front of the first statement that sets a field the original sets later, else behind the last that sets an earlier one.
                Assigned later = null;
                Assigned earlier = null;
                for (Assigned candidate : assigned.get(i)) {
                    int other = leaving.contains(candidate.field()) ? -1 : plan.order().indexOf(candidate.field());
                    if (rank >= 0 && other > rank && later == null) {
                        later = candidate;
                    } else if (rank >= 0 && other >= 0 && other < rank) {
                        earlier = candidate;
                    }
                }
                if (later == null && earlier != null) {
                    at = earlier.end();
                } else if (later != null) {
                    int before = text.lastIndexOf('\n', later.start() - 1);
                    at = before >= top && text.substring(before + 1, later.start()).isBlank() ? before : top;
                }
                entry[1] = at;
            }
            // Several at one place go in the original's order.
            List<Object[]> ordered = new ArrayList<>(entering.get(i));
            ordered.sort((a, b) -> (int) a[1] != (int) b[1] ? Integer.compare((int) a[1], (int) b[1]) : Integer.compare((int) a[0], (int) b[0]));
            Map<Integer, StringBuilder> joined = new TreeMap<>();
            for (Object[] entry : ordered) {
                joined.computeIfAbsent((int) entry[1], at -> new StringBuilder()).append(indent).append(entry[2]);
            }
            for (Map.Entry<Integer, StringBuilder> entry : joined.entrySet()) {
                mine.add(new Edit(entry.getKey(), entry.getKey(), entry.getValue().toString()));
            }
        }
        edits.addAll(mine);
    }

    /** "this" or "super" when the block starts by calling another constructor, else null. */
    private static String called(BlockTree body) {
        if (body.getStatements().isEmpty() || !(body.getStatements().get(0) instanceof ExpressionStatementTree first)
                || !(first.getExpression() instanceof MethodInvocationTree call)) {
            return null;
        }
        String name = call.getMethodSelect() instanceof IdentifierTree plain ? plain.getName().toString()
                : call.getMethodSelect() instanceof MemberSelectTree select ? select.getIdentifier().toString() : "";
        return name.equals("this") || name.equals("super") ? name : null;
    }

    /** Whether the value names a parameter of the constructor or a variable declared in it, which a declaration cannot see. */
    private static boolean usesLocals(MethodTree constructor, ExpressionTree value) {
        Set<String> locals = new HashSet<>();
        for (VariableTree parameter : constructor.getParameters()) {
            locals.add(parameter.getName().toString());
        }
        new TreeScanner<Void, Void>() {
            @Override public Void visitVariable(VariableTree node, Void unused) {
                locals.add(node.getName().toString());
                return super.visitVariable(node, unused);
            }
        }.scan(constructor.getBody(), null);
        boolean[] used = new boolean[1];
        new TreeScanner<Void, Void>() {
            @Override public Void visitIdentifier(IdentifierTree node, Void unused) {
                used[0] |= locals.contains(node.getName().toString());
                return null;
            }
        }.scan(value, null);
        return used[0];
    }
}
