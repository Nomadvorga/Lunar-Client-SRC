package lunardeobf;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.objectweb.asm.ClassReader;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.Opcodes;

/**
 * Member classes their outer class does not know: a JAR put together from two versions of a
 * library holds {@code Outer$Inner} from the one and an {@code Outer} without it from the other.
 * No single source gives both class files, so such a class gets a source of its own: the outer
 * class's source with the member declared in it. Of what that source compiles into only the
 * member is the JAR's class; the outer class is compiled from the source without it.
 */
final class Orphans {
    /** Ledger mark of a unit whose orphan members were compiled from the source that declares them. */
    static final String OWN_SOURCE = "orphan-member-source";

    /** @param flags the access flags the class's own InnerClasses entry gives it */
    record Orphan(String name, String outer, String inner, int flags) {
    }

    private Orphans() {
    }

    private static List<String[]> inners(byte[] bytes) {
        List<String[]> found = new ArrayList<>();
        new ClassReader(bytes).accept(new ClassVisitor(Opcodes.ASM9) {
            @Override public void visitInnerClass(String name, String outer, String inner, int access) {
                found.add(new String[] {name, outer, inner, Integer.toString(access)});
            }
        }, ClassReader.SKIP_CODE | ClassReader.SKIP_DEBUG | ClassReader.SKIP_FRAMES);
        return found;
    }

    /**
     * The classes among the given ones that say they are a member of another of them which has no
     * entry for them.
     */
    static List<Orphan> find(Map<String, byte[]> classes) {
        List<Orphan> orphans = new ArrayList<>();
        if (classes.size() < 2) {
            return orphans;
        }
        Map<String, Set<String>> known = new java.util.HashMap<>();
        Map<String, List<String[]>> entries = new java.util.TreeMap<>();
        for (Map.Entry<String, byte[]> one : classes.entrySet()) {
            List<String[]> inners = inners(one.getValue());
            entries.put(one.getKey(), inners);
            Set<String> names = new HashSet<>();
            for (String[] inner : inners) {
                names.add(inner[0]);
            }
            known.put(one.getKey(), names);
        }
        for (Map.Entry<String, List<String[]>> one : entries.entrySet()) {
            for (String[] inner : one.getValue()) {
                if (inner[0].equals(one.getKey()) && inner[1] != null && inner[2] != null && known.containsKey(inner[1])
                        && !known.get(inner[1]).contains(inner[0])) {
                    orphans.add(new Orphan(inner[0], inner[1], inner[2], Integer.parseInt(inner[3])));
                }
            }
        }
        return orphans;
    }

    private static final Pattern IMPORT = Pattern.compile("(?m)^import\\s+[^;]+;[ \\t]*\\R?");
    private static final Pattern PACKAGE = Pattern.compile("(?m)^package\\s+[^;]+;[ \\t]*\\R?");

    /**
     * The outer class's source with the members declared at the end of its body.
     *
     * @param outer the source of the top-level class
     * @param top the simple name of the top-level class
     * @param members inner name to the member's source, written as a top-level class {@code top$inner}
     * @param flags inner name to the access flags of the member
     * @return null when a member's declaration is not found or the outer class's body is not
     */
    static String declared(String outer, String top, Map<String, String> members, Function<String, Integer> flags) {
        int close = outer.lastIndexOf('}');
        if (close < 0) {
            return null;
        }
        Set<String> imports = new LinkedHashSet<>();
        StringBuilder bodies = new StringBuilder();
        for (Map.Entry<String, String> member : members.entrySet()) {
            String name = top + "$" + member.getKey();
            String text = PACKAGE.matcher(member.getValue()).replaceFirst("");
            Matcher imported = IMPORT.matcher(text);
            while (imported.find()) {
                imports.add(imported.group().strip());
            }
            text = IMPORT.matcher(text).replaceAll("").strip();
            Matcher header = Pattern.compile("(?m)^((?:(?:public|protected|private|static|abstract|final|strictfp)\\s+)*)"
                    + "((?:@interface|class|interface|enum|record)\\s+)" + Pattern.quote(name) + "(?![\\w$])").matcher(text);
            if (!header.find()) {
                return null;
            }
            int access = flags.apply(member.getKey());
            String modifiers = header.group(1).replaceAll("(?:public|protected|private|static)\\s+", "");
            String written = ((access & Opcodes.ACC_PUBLIC) != 0 ? "public " : (access & Opcodes.ACC_PROTECTED) != 0 ? "protected "
                    : (access & Opcodes.ACC_PRIVATE) != 0 ? "private " : "") + ((access & Opcodes.ACC_STATIC) != 0 ? "static " : "");
            text = text.substring(0, header.start()) + written + modifiers + header.group(2) + name + text.substring(header.end());
            // Inside the outer class the member goes by its own name; so do its constructors.
            text = text.replaceAll("(?<![\\w$.])" + Pattern.quote(name) + "(?![\\w$])", Matcher.quoteReplacement(member.getKey()));
            bodies.append('\n').append(text.replaceAll("(?m)^", "   ")).append('\n');
        }
        StringBuilder out = new StringBuilder(outer);
        out.insert(close, bodies);
        StringBuilder added = new StringBuilder();
        for (String line : imports) {
            if (!outer.contains(line)) {
                added.append(line).append('\n');
            }
        }
        Matcher packaged = PACKAGE.matcher(outer);
        out.insert(packaged.find() ? packaged.end() : 0, added);
        return out.toString();
    }
}
