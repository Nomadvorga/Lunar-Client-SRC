package lunardeobf;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.Type;
import org.objectweb.asm.commons.Remapper;

/**
 * Names for one JAR: every obfuscated class, field and method gets a name that is legal and
 * unambiguous in Java source. Classes and fields are unique; methods share a name exactly when they
 * override each other, so the renamed program links the same way as the original.
 */
final class Mapping {
    /** Optional readable names. A hint is used only when it is legal and does not collide. */
    interface Hints {
        String className(String oldInternalName);

        String fieldName(String oldOwner, String oldName, String desc);

        /** Asked only for methods that neither override nor are overridden. */
        default String methodName(String oldOwner, String oldName, String desc) {
            return null;
        }

        /** Called once the override families are known, before method names are chosen. */
        default void familiesReady(JarIndex index, Names names, Families families) {
        }

        Hints NONE = new Hints() {
            @Override public String className(String oldInternalName) {
                return null;
            }

            @Override public String fieldName(String oldOwner, String oldName, String desc) {
                return null;
            }
        };
    }

    /** Which obfuscated methods are tied together by overriding. */
    interface Families {
        /** True when the method overrides nothing and nothing overrides it. */
        boolean alone(String owner, String name, String desc);
    }

    final JarIndex index;
    final Map<String, String> classes = new HashMap<>();
    final Map<String, String> fields = new HashMap<>();
    final Map<String, String> methods = new HashMap<>();
    /** Classes whose Record attribute is restored: component field names (old) in order. */
    final Map<String, List<String>> records = new TreeMap<>();
    /** The renamed classes that are not part of the JAR. */
    final Map<String, String> externalClasses = new TreeMap<>();

    private final Set<String> mappedFieldNames = new HashSet<>();
    private final Set<String> mappedMethodNames = new HashSet<>();
    private final Map<String, String> fieldCache = new ConcurrentHashMap<>();
    private final Map<String, String> methodCache = new ConcurrentHashMap<>();

    Mapping(JarIndex index) {
        this.index = index;
    }

    static String fieldKey(String owner, String name, String desc) {
        return owner + '.' + name + ':' + desc;
    }

    static String methodKey(String owner, String name, String desc) {
        return owner + '.' + name + desc;
    }

    String mapClass(String oldName) {
        return classes.getOrDefault(oldName, oldName);
    }

    // ---------------------------------------------------------------- build

    static Mapping build(JarIndex index, Names names, Hints hints) {
        return build(index, names, hints, Set.of());
    }

    /**
     * @param externals obfuscated classes the JAR refers to but does not contain. They get new names
     *     too: an obfuscated class may be named like a package, which Java source cannot express.
     */
    static Mapping build(JarIndex index, Names names, Hints hints, Set<String> externals) {
        Mapping mapping = new Mapping(index);
        Builder builder = new Builder(mapping, index, names, hints);
        builder.externals.addAll(externals);
        builder.run();
        mapping.finish();
        return mapping;
    }

    private void finish() {
        mappedFieldNames.clear();
        mappedMethodNames.clear();
        fieldCache.clear();
        methodCache.clear();
        for (String key : fields.keySet()) {
            mappedFieldNames.add(key.substring(key.indexOf('.') + 1, key.lastIndexOf(':')));
        }
        for (String key : methods.keySet()) {
            mappedMethodNames.add(key.substring(key.indexOf('.') + 1, key.indexOf('(')));
        }
    }

    private static final int PACKAGE_INFO_FLAGS = org.objectweb.asm.Opcodes.ACC_INTERFACE
            | org.objectweb.asm.Opcodes.ACC_ABSTRACT | org.objectweb.asm.Opcodes.ACC_SYNTHETIC;

    private static final class Builder {
        final Mapping mapping;
        final JarIndex index;
        final Names names;
        final Hints hints;

        // Method families (union-find over obfuscated methods).
        final List<String[]> methodIds = new ArrayList<>();
        final Map<String, Integer> methodIndex = new HashMap<>();
        int[] parent = new int[1024];
        final Map<String, Map<String, Integer>> visible = new HashMap<>();
        final Map<Integer, String> familyOverride = new HashMap<>();
        /** Families that must take a name the obfuscator kept on the other half of a bridge pair. */
        final List<Object[]> bridgeNames = new ArrayList<>();
        final TreeSet<String> externals = new TreeSet<>();

        Builder(Mapping mapping, JarIndex index, Names names, Hints hints) {
            this.mapping = mapping;
            this.index = index;
            this.names = names;
            this.hints = hints;
        }

        void run() {
            nameClasses();
            buildFamilies();
            for (Object[] pair : bridgeNames) {
                familyOverride.putIfAbsent(find((Integer) pair[0]), (String) pair[1]);
            }
            planRecords();
            planContainers();
            int[] sizes = new int[methodIds.size()];
            for (int id = 0; id < methodIds.size(); id++) {
                sizes[find(id)]++;
            }
            hints.familiesReady(index, names, (owner, name, desc) -> {
                Integer id = methodIndex.get(methodKey(owner, name, desc));
                return id != null && sizes[find(id)] == 1;
            });
            for (int id = 0; id < methodIds.size(); id++) {
                if (sizes[find(id)] == 1) {
                    String[] m = methodIds.get(id);
                    String hint = hints.methodName(m[0], m[1], m[2]);
                    if (hint != null && Names.isIdentifier(hint)) {
                        familyOverride.putIfAbsent(id, hint);
                    }
                }
            }
            for (int attempt = 0; attempt < 8; attempt++) {
                mapping.methods.clear();
                mapping.fields.clear();
                nameMethods();
                nameFields();
                if (!dropClashingOverrides()) {
                    break;
                }
            }
            alignRecordFields();
        }

        // ---- classes

        void nameClasses() {
            TreeSet<String> obfSegments = new TreeSet<>();
            Set<String> usedSimple = new HashSet<>();
            for (String name : externals) {
                for (String segment : Names.packageOf(name).split("/")) {
                    if (names.isObf(segment)) {
                        obfSegments.add(segment);
                    }
                }
            }
            for (String name : index.classes.keySet()) {
                for (String segment : Names.packageOf(name).split("/")) {
                    if (names.isObf(segment)) {
                        obfSegments.add(segment);
                    }
                }
                for (String part : Names.simpleOf(name).split("\\$")) {
                    if (!names.isObf(part)) {
                        usedSimple.add(part);
                    }
                }
            }
            Map<String, String> segmentNames = new HashMap<>();
            int width = Math.max(2, String.valueOf(obfSegments.size()).length());
            int n = 0;
            for (String segment : obfSegments) {
                segmentNames.put(segment, "p_" + pad(++n, width));
            }
            Map<String, String> packageNames = new HashMap<>();
            Set<String> usedNames = new HashSet<>();
            Map<String, Integer> anonymousCounters = new HashMap<>();
            int classWidth = Math.max(5, String.valueOf(index.classes.size()).length());
            int classCounter = 0;
            // Sorted order puts an enclosing class before the classes nested in it.
            for (String name : index.classes.keySet()) {
                JarIndex.Info info = index.get(name);
                String enclosing = index.enclosingOf(name);
                String mapped;
                if (enclosing == null) {
                    String pkg = packageNames.computeIfAbsent(Names.packageOf(name), p -> {
                        if (p.isEmpty()) {
                            return p;
                        }
                        StringBuilder out = new StringBuilder();
                        for (String segment : p.split("/")) {
                            out.append(out.length() == 0 ? "" : "/").append(segmentNames.getOrDefault(segment, segment));
                        }
                        return out.toString();
                    });
                    String simple = Names.simpleOf(name);
                    String newSimple = simple;
                    String packageInfo = pkg.isEmpty() ? "package-info" : pkg + "/package-info";
                    if (anyObf(simple) && (info.access & 0xFFFF) == PACKAGE_INFO_FLAGS && info.fields.isEmpty()
                            && info.methods.isEmpty() && !usedNames.contains(packageInfo) && !index.contains(packageInfo)) {
                        // What is left of a package-info.java: only under that name does a source
                        // compile to a class like this one.
                        newSimple = "package-info";
                    } else if (anyObf(simple)) {
                        newSimple = hinted(hints.className(name), usedSimple);
                        if (newSimple == null) {
                            newSimple = "C_" + pad(++classCounter, classWidth);
                        }
                    }
                    mapped = pkg.isEmpty() ? newSimple : pkg + '/' + newSimple;
                } else {
                    String newOuter = mapping.mapClass(enclosing);
                    String suffix = name.startsWith(enclosing + "$")
                            ? name.substring(enclosing.length() + 1)
                            : name.substring(name.lastIndexOf('$') + 1);
                    if (!anyObf(suffix)) {
                        mapped = newOuter + '$' + suffix;
                    } else if (info.isAnonymous()) {
                        int k = anonymousCounters.getOrDefault(newOuter, 0);
                        do {
                            mapped = newOuter + '$' + (++k);
                        } while (usedNames.contains(mapped) || index.contains(mapped));
                        anonymousCounters.put(newOuter, k);
                    } else {
                        String newSimple = hinted(hints.className(name), usedSimple);
                        if (newSimple == null) {
                            newSimple = "C_" + pad(++classCounter, classWidth);
                        }
                        mapped = newOuter + (info.isLocal() ? "$1" : "$") + newSimple;
                    }
                }
                usedNames.add(mapped);
                if (!mapped.equals(name)) {
                    mapping.classes.put(name, mapped);
                }
            }
            int externalCounter = 0;
            // Sorted order again: an outer class comes before the classes nested in it.
            for (String name : externals) {
                if (index.contains(name)) {
                    continue;
                }
                int dollar = name.lastIndexOf('$');
                String mapped;
                if (dollar > name.lastIndexOf('/') + 1) {
                    String part = name.substring(dollar + 1);
                    mapped = mapping.mapClass(name.substring(0, dollar)) + '$'
                            + (names.isObf(part) ? "X_" + pad(++externalCounter, 5) : part);
                } else {
                    StringBuilder pkg = new StringBuilder();
                    for (String segment : Names.packageOf(name).split("/")) {
                        pkg.append(segmentNames.getOrDefault(segment, segment)).append('/');
                    }
                    String simple = Names.simpleOf(name);
                    mapped = (Names.packageOf(name).isEmpty() ? "" : pkg) + (names.isObf(simple) ? "X_" + pad(++externalCounter, 5) : simple);
                }
                if (!mapped.equals(name)) {
                    mapping.classes.put(name, mapped);
                    mapping.externalClasses.put(name, mapped);
                }
            }
        }

        boolean anyObf(String simple) {
            for (String part : simple.split("\\$")) {
                if (names.isObf(part)) {
                    return true;
                }
            }
            return false;
        }

        static String hinted(String hint, Set<String> used) {
            if (hint == null || !Names.isIdentifier(hint) || hint.indexOf('$') >= 0) {
                return null;
            }
            String candidate = hint;
            for (int i = 2; !used.add(candidate); i++) {
                candidate = hint + i;
            }
            return candidate;
        }

        // ---- methods

        int find(int x) {
            while (parent[x] != x) {
                parent[x] = parent[parent[x]];
                x = parent[x];
            }
            return x;
        }

        void union(int a, int b) {
            int ra = find(a);
            int rb = find(b);
            if (ra != rb) {
                // The smaller id is the earlier declaration in sorted class order: a stable root.
                parent[Math.max(ra, rb)] = Math.min(ra, rb);
            }
        }

        boolean renamable(JarIndex.Member m) {
            return names.isObf(m.name);
        }

        void buildFamilies() {
            for (JarIndex.Info info : index.classes.values()) {
                for (JarIndex.Member m : info.methods) {
                    if (renamable(m)) {
                        int id = methodIds.size();
                        methodIds.add(new String[] {info.name, m.name, m.desc});
                        methodIndex.put(methodKey(info.name, m.name, m.desc), id);
                        if (id >= parent.length) {
                            parent = java.util.Arrays.copyOf(parent, parent.length * 2);
                        }
                        parent[id] = id;
                    }
                }
            }
            for (String name : index.classes.keySet()) {
                visibleMethods(name, new HashSet<>());
            }
            for (JarIndex.Info info : index.classes.values()) {
                for (JarIndex.Member m : info.methods) {
                    if (m.inheritedTargetName != null) {
                        // A bridge to an inherited method has that method's name as well.
                        Integer bridge = methodIndex.get(methodKey(info.name, m.name, m.desc));
                        Integer target = visibleMethods(m.inheritedTargetOwner, new HashSet<>())
                                .get(m.inheritedTargetName + Names.params(m.inheritedTargetDesc));
                        if (bridge != null && target != null) {
                            union(bridge, target);
                        } else if (bridge != null && !names.isObf(m.inheritedTargetName)) {
                            bridgeNames.add(new Object[] {bridge, m.inheritedTargetName});
                        } else if (target != null && !names.isObf(m.name)) {
                            bridgeNames.add(new Object[] {target, m.name});
                        }
                        continue;
                    }
                    if (m.bridgeTargetName == null || info.method(m.bridgeTargetName, m.bridgeTargetDesc) == null) {
                        continue;
                    }
                    // javac gives a bridge the name of its target, so both must end up with one name.
                    Integer bridge = methodIndex.get(methodKey(info.name, m.name, m.desc));
                    Integer target = methodIndex.get(methodKey(info.name, m.bridgeTargetName, m.bridgeTargetDesc));
                    if (bridge != null && target != null) {
                        union(bridge, target);
                    } else if (bridge != null) {
                        bridgeNames.add(new Object[] {bridge, m.bridgeTargetName});
                    } else if (target != null) {
                        bridgeNames.add(new Object[] {target, m.name});
                    }
                }
            }
        }

        /** Inheritable obfuscated methods of a class, keyed by name and parameters. */
        Map<String, Integer> visibleMethods(String className, Set<String> inProgress) {
            Map<String, Integer> known = visible.get(className);
            if (known != null) {
                return known;
            }
            JarIndex.Info info = index.get(className);
            if (info == null || !inProgress.add(className)) {
                return Map.of();
            }
            Map<String, Integer> result = new HashMap<>();
            for (String superName : JarIndex.supers(info)) {
                for (Map.Entry<String, Integer> e : visibleMethods(superName, inProgress).entrySet()) {
                    Integer previous = result.putIfAbsent(e.getKey(), e.getValue());
                    if (previous != null) {
                        union(previous, e.getValue());
                    }
                }
            }
            for (JarIndex.Member m : info.methods) {
                if (!renamable(m)) {
                    continue;
                }
                int id = methodIndex.get(methodKey(info.name, m.name, m.desc));
                if (m.isPrivate()) {
                    continue;
                }
                String key = m.name + Names.params(m.desc);
                Integer inherited = result.get(key);
                if (inherited != null) {
                    union(inherited, id);
                }
                result.put(key, id);
            }
            inProgress.remove(className);
            visible.put(className, result.isEmpty() ? Map.of() : result);
            return result;
        }

        void nameMethods() {
            Map<Integer, String> familyNames = new HashMap<>();
            int width = Math.max(5, String.valueOf(methodIds.size()).length());
            int counter = 0;
            for (int id = 0; id < methodIds.size(); id++) {
                int root = find(id);
                String name = familyNames.get(root);
                if (name == null) {
                    // Number every family even when overridden, so numbering is independent of hints.
                    String plain = "m_" + pad(++counter, width);
                    name = familyOverride.getOrDefault(root, plain);
                    familyNames.put(root, name);
                }
                String[] m = methodIds.get(id);
                mapping.methods.put(methodKey(m[0], m[1], m[2]), name);
            }
        }

        // ---- fields

        void nameFields() {
            int total = 0;
            for (JarIndex.Info info : index.classes.values()) {
                total += info.fields.size();
            }
            int width = Math.max(5, String.valueOf(total).length());
            int counter = 0;
            Map<String, Set<String>> takenByClass = new HashMap<>();
            for (String name : topological()) {
                JarIndex.Info info = index.get(name);
                Set<String> taken = new HashSet<>();
                for (String superName : JarIndex.supers(info)) {
                    taken.addAll(takenByClass.getOrDefault(superName, Set.of()));
                }
                for (JarIndex.Member f : info.fields) {
                    if (!names.isObf(f.name)) {
                        taken.add(f.name);
                    }
                }
                for (JarIndex.Member f : info.fields) {
                    String key = fieldKey(name, f.name, f.desc);
                    if (!names.isObf(f.name)) {
                        continue;
                    }
                    String chosen = "f_" + pad(++counter, width);
                    String hint = hints.fieldName(name, f.name, f.desc);
                    if (hint != null && Names.isIdentifier(hint) && !taken.contains(hint)) {
                        chosen = hint;
                    }
                    taken.add(chosen);
                    mapping.fields.put(key, chosen);
                }
                takenByClass.put(name, taken);
            }
        }

        List<String> topological() {
            List<String> order = new ArrayList<>(index.classes.size());
            Set<String> done = new HashSet<>();
            for (String name : index.classes.keySet()) {
                visit(name, done, order);
            }
            return order;
        }

        void visit(String name, Set<String> done, List<String> order) {
            JarIndex.Info info = index.get(name);
            if (info == null || !done.add(name)) {
                return;
            }
            for (String superName : JarIndex.supers(info)) {
                visit(superName, done, order);
            }
            order.add(name);
        }

        // ---- records

        final Map<String, List<JarIndex.Member>> recordAccessors = new HashMap<>();

        /** Names javac refuses for a record component: a getter of that name is an Object method, not an accessor. */
        private static final Set<String> NOT_COMPONENTS =
                Set.of("clone", "finalize", "getClass", "hashCode", "notify", "notifyAll", "toString", "wait");

        /**
         * The annotation a {@code @Repeatable} names holds the repeated ones in an element that javac
         * wants to be called {@code value}; an obfuscator that renamed it gets that name back.
         */
        void planContainers() {
            for (JarIndex.Info info : index.classes.values()) {
                if (!info.isAnnotation()) {
                    continue;
                }
                org.objectweb.asm.tree.ClassNode node = new org.objectweb.asm.tree.ClassNode();
                new org.objectweb.asm.ClassReader(index.bytes(info.name)).accept(node,
                        org.objectweb.asm.ClassReader.SKIP_CODE | org.objectweb.asm.ClassReader.SKIP_DEBUG | org.objectweb.asm.ClassReader.SKIP_FRAMES);
                for (org.objectweb.asm.tree.AnnotationNode annotation : node.visibleAnnotations == null
                        ? List.<org.objectweb.asm.tree.AnnotationNode>of() : node.visibleAnnotations) {
                    JarIndex.Info container = annotation.desc.equals("Ljava/lang/annotation/Repeatable;") && annotation.values != null
                            && annotation.values.size() == 2 && annotation.values.get(1) instanceof org.objectweb.asm.Type named
                                    ? index.get(named.getInternalName()) : null;
                    if (container == null || !container.isAnnotation() || container.methods.size() != 1) {
                        continue;
                    }
                    JarIndex.Member held = container.methods.get(0);
                    Integer id = methodIndex.get(methodKey(container.name, held.name, held.desc));
                    if (id != null && held.desc.equals("()[L" + info.name + ";")) {
                        familyOverride.putIfAbsent(find(id), "value");
                    }
                }
            }
        }

        void planRecords() {
            for (JarIndex.Info info : index.classes.values()) {
                JarIndex.RecordShape shape = info.record;
                if (shape == null || !shape.hasCanonicalConstructor) {
                    continue;
                }
                List<JarIndex.Member> chosen = new ArrayList<>();
                List<String> componentNames = new ArrayList<>();
                boolean ok = true;
                for (int i = 0; i < shape.fieldNames.size() && ok; i++) {
                    String recipe = shape.recipeNames == null ? null : shape.recipeNames.get(i);
                    if (!Names.isIdentifier(recipe)) {
                        recipe = null;
                    }
                    JarIndex.Member accessor = null;
                    for (JarIndex.Member candidate : shape.accessors.get(i)) {
                        if (NOT_COMPONENTS.contains(candidate.name)) {
                            continue;
                        }
                        boolean plainName = !names.isObf(candidate.name);
                        if (plainName && (recipe == null || recipe.equals(candidate.name))) {
                            accessor = candidate;
                            break;
                        }
                        if (accessor == null && !plainName) {
                            accessor = candidate;
                        }
                    }
                    if (accessor == null) {
                        ok = false;
                        break;
                    }
                    chosen.add(accessor);
                    componentNames.add(names.isObf(accessor.name) ? recipe : accessor.name);
                }
                if (!ok) {
                    continue;
                }
                mapping.records.put(info.name, List.copyOf(shape.fieldNames));
                recordAccessors.put(info.name, chosen);
                for (int i = 0; i < chosen.size(); i++) {
                    String componentName = componentNames.get(i);
                    JarIndex.Member accessor = chosen.get(i);
                    if (componentName != null && names.isObf(accessor.name)) {
                        int root = find(methodIndex.get(methodKey(info.name, accessor.name, accessor.desc)));
                        familyOverride.putIfAbsent(root, componentName);
                    }
                }
            }
        }

        /** A record component, its field and its accessor must share one name. */
        void alignRecordFields() {
            for (Map.Entry<String, List<JarIndex.Member>> e : recordAccessors.entrySet()) {
                JarIndex.Info info = index.get(e.getKey());
                List<String> fieldNames = mapping.records.get(e.getKey());
                Set<String> seen = new HashSet<>();
                boolean ok = true;
                Map<String, String> planned = new LinkedHashMap<>();
                for (int i = 0; i < fieldNames.size(); i++) {
                    JarIndex.Member accessor = e.getValue().get(i);
                    String accessorName = mapping.methods.getOrDefault(
                            methodKey(info.name, accessor.name, accessor.desc), accessor.name);
                    ok &= seen.add(accessorName);
                    planned.put(fieldKey(info.name, fieldNames.get(i), info.record.fieldDescs.get(i)), accessorName);
                }
                for (JarIndex.Member f : info.fields) {
                    if (f.isStatic()) {
                        String staticName = mapping.fields.getOrDefault(fieldKey(info.name, f.name, f.desc), f.name);
                        ok &= !seen.contains(staticName);
                    }
                }
                if (!ok) {
                    mapping.records.remove(e.getKey());
                    continue;
                }
                for (Map.Entry<String, String> p : planned.entrySet()) {
                    String oldName = p.getKey().substring(p.getKey().indexOf('.') + 1, p.getKey().lastIndexOf(':'));
                    if (p.getValue().equals(oldName)) {
                        mapping.fields.remove(p.getKey());
                    } else {
                        mapping.fields.put(p.getKey(), p.getValue());
                    }
                }
            }
        }

        /** A readable family name must not make two methods of one class identical. */
        boolean dropClashingOverrides() {
            if (familyOverride.isEmpty()) {
                return false;
            }
            Set<Integer> bad = new HashSet<>();
            // Per class: name and parameters to the families the method of that name stands in.
            Map<String, Map<String, Set<Integer>>> inherited = new HashMap<>();
            for (String name : topological()) {
                JarIndex.Info info = index.get(name);
                Map<String, Set<Integer>> seen = new HashMap<>();
                for (String superName : JarIndex.supers(info)) {
                    for (Map.Entry<String, Set<Integer>> e : inherited.getOrDefault(superName, Map.of()).entrySet()) {
                        seen.computeIfAbsent(e.getKey(), k -> new HashSet<>()).addAll(e.getValue());
                    }
                }
                // Targets of bridges that differ from them in the return type only, by name and descriptor.
                Map<String, List<JarIndex.Member>> covariant = new HashMap<>();
                for (JarIndex.Member m : info.methods) {
                    if (m.bridgeTargetName != null && Names.params(m.desc).equals(Names.params(m.bridgeTargetDesc))) {
                        covariant.computeIfAbsent(m.bridgeTargetName + m.bridgeTargetDesc, k -> new ArrayList<>()).add(m);
                    }
                }
                Map<String, Set<Integer>> own = new HashMap<>();
                for (JarIndex.Member m : info.methods) {
                    if (m.bridgeTargetName != null) {
                        // A bridge shares its target's name by design and is regenerated by javac.
                        continue;
                    }
                    Integer id = methodIndex.get(methodKey(name, m.name, m.desc));
                    int root = id == null ? -1 : find(id);
                    String newName = id == null ? m.name : mapping.methods.get(methodKey(name, m.name, m.desc));
                    String key = newName + Names.params(m.desc);
                    Set<Integer> roots = new HashSet<>(Set.of(root));
                    for (JarIndex.Member bridge : covariant.getOrDefault(m.name + m.desc, List.of())) {
                        Integer bridgeId = methodIndex.get(methodKey(name, bridge.name, bridge.desc));
                        String bridgeName = bridgeId == null ? bridge.name
                                : mapping.methods.get(methodKey(name, bridge.name, bridge.desc));
                        if (newName != null && newName.equals(bridgeName)) {
                            // In the source this method is the override itself, with a narrower return
                            // type; it also stands where its bridges stand in the inherited families.
                            roots.add(bridgeId == null ? -1 : find(bridgeId));
                        }
                    }
                    Set<Integer> others = new HashSet<>(seen.getOrDefault(key, Set.of()));
                    others.addAll(own.getOrDefault(key, Set.of()));
                    if (!others.isEmpty() && (own.containsKey(key) || Collections.disjoint(others, roots))) {
                        for (int clashing : others) {
                            if (familyOverride.containsKey(clashing)) {
                                bad.add(clashing);
                            }
                        }
                        if (familyOverride.containsKey(root)) {
                            bad.add(root);
                        }
                    }
                    own.computeIfAbsent(key, k -> new HashSet<>()).addAll(roots);
                }
                for (Map.Entry<String, Set<Integer>> e : own.entrySet()) {
                    seen.computeIfAbsent(e.getKey(), k -> new HashSet<>()).addAll(e.getValue());
                }
                inherited.put(name, seen);
            }
            familyOverride.keySet().removeAll(bad);
            return !bad.isEmpty();
        }

        static String pad(int value, int width) {
            String s = Integer.toString(value);
            return "0".repeat(Math.max(0, width - s.length())) + s;
        }
    }

    // ---------------------------------------------------------------- lookup

    String mapField(String owner, String name, String desc) {
        if (!mappedFieldNames.contains(name)) {
            return name;
        }
        String key = fieldKey(owner, name, desc);
        String cached = fieldCache.get(key);
        if (cached == null) {
            String found = resolveField(owner, name, desc, 0);
            cached = found == null ? name : found;
            fieldCache.put(key, cached);
        }
        return cached;
    }

    private String resolveField(String owner, String name, String desc, int depth) {
        JarIndex.Info info = index.get(owner);
        if (info == null || depth > 64) {
            return null;
        }
        if (info.field(name, desc) != null) {
            return fields.getOrDefault(fieldKey(owner, name, desc), name);
        }
        for (String superName : JarIndex.supers(info)) {
            String found = resolveField(superName, name, desc, depth + 1);
            if (found != null) {
                return found;
            }
        }
        return null;
    }

    String mapMethod(String owner, String name, String desc) {
        if (!mappedMethodNames.contains(name)) {
            return name;
        }
        String key = methodKey(owner, name, desc);
        String cached = methodCache.get(key);
        if (cached == null) {
            String found = resolveMethod(owner, name, desc, 0);
            cached = found == null ? name : found;
            methodCache.put(key, cached);
        }
        return cached;
    }

    private String resolveMethod(String owner, String name, String desc, int depth) {
        JarIndex.Info info = index.get(owner);
        if (info == null || depth > 64) {
            return null;
        }
        if (info.method(name, desc) != null) {
            return methods.getOrDefault(methodKey(owner, name, desc), name);
        }
        for (String superName : JarIndex.supers(info)) {
            String found = resolveMethod(superName, name, desc, depth + 1);
            if (found != null) {
                return found;
            }
        }
        return null;
    }

    /** An annotation element is referenced by name only. */
    String mapAnnotationElement(String annotationDesc, String name) {
        if (!mappedMethodNames.contains(name) || !annotationDesc.startsWith("L")) {
            return name;
        }
        String owner = Type.getType(annotationDesc).getInternalName();
        JarIndex.Info info = index.get(owner);
        if (info != null) {
            for (JarIndex.Member m : info.methods) {
                if (m.name.equals(name)) {
                    return methods.getOrDefault(methodKey(owner, name, m.desc), name);
                }
            }
        }
        return name;
    }

    Remapper remapper() {
        return new Remapper(Opcodes.ASM9) {
            @Override public String map(String internalName) {
                return classes.getOrDefault(internalName, internalName);
            }

            @Override public String mapFieldName(String owner, String name, String descriptor) {
                return mapField(owner, name, descriptor);
            }

            @Override public String mapMethodName(String owner, String name, String descriptor) {
                return name.charAt(0) == '<' ? name : mapMethod(owner, name, descriptor);
            }

            @Override public String mapAnnotationAttributeName(String descriptor, String name) {
                return mapAnnotationElement(descriptor, name);
            }

            @Override public String mapRecordComponentName(String owner, String name, String descriptor) {
                return mapField(owner, name, descriptor);
            }
        };
    }

    // ---------------------------------------------------------------- inverse, save

    /** The mapping from the renamed JAR back to the original names. */
    Mapping inverse(JarIndex renamedIndex) {
        Mapping inverse = new Mapping(renamedIndex);
        Remapper forward = remapper();
        for (Map.Entry<String, String> e : classes.entrySet()) {
            inverse.classes.put(e.getValue(), e.getKey());
        }
        for (JarIndex.Info info : index.classes.values()) {
            String newOwner = mapClass(info.name);
            for (JarIndex.Member f : info.fields) {
                String newName = fields.get(fieldKey(info.name, f.name, f.desc));
                if (newName != null) {
                    inverse.fields.put(fieldKey(newOwner, newName, forward.mapDesc(f.desc)), f.name);
                }
            }
            for (JarIndex.Member m : info.methods) {
                String newName = methods.get(methodKey(info.name, m.name, m.desc));
                if (newName != null) {
                    inverse.methods.put(methodKey(newOwner, newName, forward.mapMethodDesc(m.desc)), m.name);
                }
            }
        }
        inverse.finish();
        return inverse;
    }

    /** Tiny v2, readable by Enigma, Recaf and tiny-remapper. Descriptors use the original names. */
    void save(Path file) throws IOException {
        try (BufferedWriter out = Files.newBufferedWriter(file, StandardCharsets.UTF_8)) {
            out.write("tiny\t2\t0\toriginal\tnamed\n");
            for (JarIndex.Info info : index.classes.values()) {
                List<String> lines = new ArrayList<>();
                for (JarIndex.Member f : info.fields) {
                    String newName = fields.get(fieldKey(info.name, f.name, f.desc));
                    if (newName != null) {
                        lines.add("\tf\t" + f.desc + '\t' + f.name + '\t' + newName + '\n');
                    }
                }
                for (JarIndex.Member m : info.methods) {
                    String newName = methods.get(methodKey(info.name, m.name, m.desc));
                    if (newName != null) {
                        lines.add("\tm\t" + m.desc + '\t' + m.name + '\t' + newName + '\n');
                    }
                }
                String newClass = classes.get(info.name);
                if (newClass != null || !lines.isEmpty()) {
                    out.write("c\t" + info.name + '\t' + (newClass == null ? info.name : newClass) + '\n');
                    for (String line : lines) {
                        out.write(line);
                    }
                }
            }
            for (Map.Entry<String, String> external : externalClasses.entrySet()) {
                out.write("c\t" + external.getKey() + '\t' + external.getValue() + '\n');
            }
        }
    }
}
