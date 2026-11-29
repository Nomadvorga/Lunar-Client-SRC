import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.jar.*;
import org.objectweb.asm.*;
import org.objectweb.asm.commons.*;

/** One exact, bijective required-dependency type alias. No member/flag/code changes. */
public final class EventAlias {
    static final String ORIGINAL = "com/moonsworth/lunar/client/IHRRIHORRHOCOIOROOCIHROHHCOIRH/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC";
    static final String ALIAS = "recovery/eventsv3/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC";
    static final class Binding extends Remapper {
        final String from, to; long visits;
        Binding(boolean inverse) { from = inverse ? ALIAS : ORIGINAL; to = inverse ? ORIGINAL : ALIAS; }
        public String map(String name) { if (from.equals(name)) { visits++; return to; } return name; }
        public Object mapValue(Object value) { return value instanceof String ? value : super.mapValue(value); }
    }
    static byte[] transform(byte[] bytes, Binding binding) {
        ClassWriter out = new ClassWriter(0);
        new ClassReader(bytes).accept(new ClassRemapper(out, binding), 0);
        return out.toByteArray();
    }
    static byte[] normalized(byte[] bytes) {
        ClassWriter out = new ClassWriter(0); new ClassReader(bytes).accept(out, 0); return out.toByteArray();
    }
    static void require(boolean ok, String message) { if (!ok) throw new IllegalArgumentException(message); }
    public static void main(String[] args) throws Exception {
        require(args.length == 4, "view|restore input output evidence-directory");
        Path input = Path.of(args[1]).toRealPath(), output = Path.of(args[2]).toAbsolutePath(), evidence = Path.of(args[3]).toAbsolutePath();
        require(!Files.exists(output) && !Files.exists(evidence), "fresh output and evidence required");
        Files.createDirectories(output.getParent()); Files.createDirectories(evidence);
        if (args[0].equals("view")) view(input, output, evidence);
        else if (args[0].equals("restore")) restore(input, output, evidence);
        else throw new IllegalArgumentException("unknown mode");
    }
    static void view(Path input, Path output, Path evidence) throws Exception {
        String inputSha = FullStrictFacts.sha(Files.readAllBytes(input));
        int total = 0, remapped = 0, omitted = 0; long visits = 0;
        Set<String> names = new HashSet<>(); List<Map<String,Object>> audit = new ArrayList<>();
        try (JarFile jar = new JarFile(input.toFile()); JarOutputStream out = new JarOutputStream(Files.newOutputStream(output, StandardOpenOption.CREATE_NEW))) {
            require(jar.getJarEntry(ORIGINAL + ".class") != null && jar.getJarEntry(ALIAS + ".class") == null, "missing source type or preexisting alias");
            for (JarEntry entry : jar.stream().sorted(Comparator.comparing(JarEntry::getName)).toList()) {
                if (entry.isDirectory() || !entry.getName().endsWith(".class")) { omitted++; continue; }
                byte[] before; try (InputStream in = jar.getInputStream(entry)) { before = in.readAllBytes(); }
                String owner = new ClassReader(before).getClassName();
                require(entry.getName().equals(owner + ".class"), "noncanonical class entry");
                Binding forward = new Binding(false); byte[] mapped = transform(before, forward);
                byte[] after = forward.visits == 0 ? before : mapped;
                require(Arrays.equals(normalized(before), transform(after, new Binding(true))), "inverse identity failed: " + owner);
                String next = new ClassReader(after).getClassName() + ".class";
                require(names.add(next), "mapping collision");
                JarEntry dest = new JarEntry(next); dest.setTime(0L); out.putNextEntry(dest); out.write(after); out.closeEntry();
                audit.add(FullStrictFacts.map("originalEntry",entry.getName(),"viewEntry",next,"originalSha256",FullStrictFacts.sha(before),"viewSha256",FullStrictFacts.sha(after),"typeMapVisits",forward.visits,"inverseNormalizedIdentity",true,"flagsChanged",false));
                total++; if (forward.visits > 0) remapped++; visits += forward.visits;
            }
        }
        Files.writeString(evidence.resolve("all-entries.json"), FullStrictFacts.json(audit));
        Files.writeString(evidence.resolve("summary.json"), FullStrictFacts.json(FullStrictFacts.map("originalType",ORIGINAL,"aliasType",ALIAS,"inputSha256",inputSha,"outputSha256",FullStrictFacts.sha(Files.readAllBytes(output)),"classes",total,"remappedClasses",remapped,"typeVisits",visits,"omittedNonClasses",omitted,"literalStringsChanged",false,"methodNamesChanged",false,"flagsChanged",false,"framesComputedOrCopied",false,"allInverseNormalizedIdentity",true)));
        require(inputSha.equals(FullStrictFacts.sha(Files.readAllBytes(input))), "input JAR changed");
        System.out.println("view classes=" + total + " remapped=" + remapped + " visits=" + visits);
    }
    static void restore(Path input, Path output, Path evidence) throws Exception {
        Files.createDirectories(output); List<Map<String,Object>> audit = new ArrayList<>();
        try (var paths = Files.walk(input)) {
            for (Path path : paths.filter(p -> Files.isRegularFile(p) && p.toString().endsWith(".class")).sorted().toList()) {
                byte[] raw = Files.readAllBytes(path); Binding inverse = new Binding(true); byte[] restored = transform(raw, inverse);
                require(Arrays.equals(normalized(raw), transform(restored, new Binding(false))), "generated inverse identity failed");
                Binding remaining = new Binding(true); transform(restored, remaining); require(remaining.visits == 0, "alias remains");
                String entry = new ClassReader(restored).getClassName() + ".class"; Path dest = output.resolve(entry).normalize();
                require(dest.startsWith(output), "escaping path"); Files.createDirectories(dest.getParent()); Files.write(dest, restored, StandardOpenOption.CREATE_NEW);
                audit.add(FullStrictFacts.map("entry",entry,"rawSha256",FullStrictFacts.sha(raw),"restoredSha256",FullStrictFacts.sha(restored),"inverseTypeVisits",inverse.visits,"forwardNormalizedIdentity",true,"flagsChanged",false,"methodsRenamed",false));
            }
        }
        Files.writeString(evidence.resolve("all-generated.json"), FullStrictFacts.json(audit));
        System.out.println("restored classes=" + audit.size());
    }
}
