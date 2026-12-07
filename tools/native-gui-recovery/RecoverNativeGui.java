import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.MessageDigest;
import java.util.*;
import java.util.jar.*;
import jdk.internal.org.objectweb.asm.*;
import jdk.internal.org.objectweb.asm.commons.*;

/** Evidence exporter only. Never loads or executes an input client class. */
public class RecoverNativeGui {
    static final String P = "com/moonsworth/lunar/client/";
    static final String N = P + "COCIOCRRHIIRIROIHICIROOIIHCHIR/HCOOHOOCIIIHOICIOCHCOCCOIIIIIH/";
    static final String B = N + "CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/";
    static final String C = P + "COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/";
    static final String U = C + "OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/";
    static final String M = P + "IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/";
    static final String F = P + "OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO/";
    static final String W = P + "COCRHOOHOCCIIRORRHHCRCHOHHCHCI/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/";
    static final String J = W + "OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/";
    static final String Y = P + "OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/CHRCRHIHIIIHCRIHHOHHCCCHHHICOC/";
    static final String A = "com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/";
    static final Map<String,String> PREFIXES = Map.ofEntries(Map.entry("P",P),Map.entry("N",N),Map.entry("B",B),Map.entry("C",C),Map.entry("U",U),Map.entry("M",M),Map.entry("F",F),Map.entry("W",W),Map.entry("J",J),Map.entry("Y",Y),Map.entry("A",A));
    static final Map<String,String> classes = new TreeMap<>();
    static final Map<String,String> methods = new HashMap<>(), fields = new HashMap<>();
    static final Map<String,Info> infos = new HashMap<>();
    static final List<List<String>> members = new ArrayList<>();
    static final List<List<String>> edges = new ArrayList<>();
    record Info(String parent, String[] interfaces) {}

    static String expand(String value) {
        for (var e : PREFIXES.entrySet()) value = value.replace("$" + e.getKey() + "/", e.getValue());
        int slash = value.indexOf('/');
        if (slash > 0 && PREFIXES.containsKey(value.substring(0,slash))) return PREFIXES.get(value.substring(0,slash)) + value.substring(slash+1);
        return value;
    }
    static String hash(byte[] bytes) throws Exception { return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(bytes)); }
    static String key(String owner, String name, String desc) { return owner + "#" + name + desc; }
    static String lookup(Map<String,String> map, String owner, String name, String desc, Set<String> seen) {
        if (!seen.add(owner)) return name;
        String found = map.get(key(owner,name,desc));
        if (found != null) return found;
        Info info = infos.get(owner);
        if (info != null) {
            if (info.parent != null) { String parent = lookup(map,info.parent,name,desc,seen); if (!parent.equals(name)) return parent; }
            for (String itf : info.interfaces) { String parent = lookup(map,itf,name,desc,seen); if (!parent.equals(name)) return parent; }
        }
        return name;
    }
    static final Remapper remapper = new Remapper() {
        @Override public String map(String name) {
            String exact = classes.get(name);
            if (exact != null) return exact;
            int dollar = name.lastIndexOf('$');
            if (dollar >= 0) { String outer = name.substring(0,dollar); String renamed = map(outer); if (!outer.equals(renamed)) return renamed + name.substring(dollar); }
            return name;
        }
        @Override public String mapMethodName(String owner,String name,String desc) { return lookup(methods,owner,name,desc,new HashSet<>()); }
        @Override public String mapFieldName(String owner,String name,String desc) { return lookup(fields,owner,name,desc,new HashSet<>()); }
    };

    static List<String[]> rows(Path file) throws Exception {
        return Files.readAllLines(file,StandardCharsets.UTF_8).stream().filter(s -> !s.isBlank() && !s.startsWith("#")).map(s -> s.split("\t",-1)).toList();
    }
    static void tsv(Path file,String header,List<List<String>> rows) throws Exception {
        StringBuilder out = new StringBuilder(header).append('\n');
        for (var row : rows) out.append(String.join("\t",row.stream().map(s -> s.replace("\t"," ").replace("\n"," ").replace("\r","")).toList())).append('\n');
        Files.writeString(file,out,StandardCharsets.UTF_8);
    }
    static void entry(JarOutputStream out,String name,byte[] bytes) throws Exception {
        JarEntry entry = new JarEntry(name); entry.setTime(0); out.putNextEntry(entry); out.write(bytes); out.closeEntry();
    }
    static boolean selected(String name) {
        return classes.containsKey(name) || classes.keySet().stream().anyMatch(k -> name.startsWith(k + "$"))
            || name.startsWith(N) || name.startsWith(C) || name.startsWith(M) || name.startsWith(Y) || name.startsWith(J)
            || name.startsWith(F + "HRIIORRRCCIIHRRIOHOHHIHROCIOHI/")
            || name.startsWith(W + "CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/");
    }

    /** ASM instruction trace: includes operands, literal values, call owners/descriptors,
     * bootstrap handles, labels, switches, try/catch and local-variable instructions.
     * Debug metadata and frames are excluded, as they do not define method operations. */
    static Map<String,String> traces(byte[] bytes, boolean rename) throws Exception {
        Map<String,String> result = new TreeMap<>();
        ClassVisitor sink = new ClassVisitor(Opcodes.ASM8) {
            @Override public MethodVisitor visitMethod(int access,String name,String descriptor,String signature,String[] exceptions) {
                StringBuilder text = new StringBuilder().append(access).append('|').append(descriptor).append('|').append(Arrays.toString(exceptions)).append('\n');
                return new MethodVisitor(Opcodes.ASM8) {
                    final Map<Label,Integer> labels = new IdentityHashMap<>();
                    int label(Label l) { return labels.computeIfAbsent(l,k -> labels.size()); }
                    void add(Object... values) { for(Object v:values) text.append(v).append('|'); text.append('\n'); }
                    @Override public void visitInsn(int op) { add("insn",op); }
                    @Override public void visitIntInsn(int op,int value) { add("int",op,value); }
                    @Override public void visitVarInsn(int op,int value) { add("var",op,value); }
                    @Override public void visitTypeInsn(int op,String type) { add("type",op,type); }
                    @Override public void visitFieldInsn(int op,String owner,String n,String d) { add("field",op,owner,n,d); }
                    @Override public void visitMethodInsn(int op,String owner,String n,String d,boolean itf) { add("call",op,owner,n,d,itf); }
                    @Override public void visitInvokeDynamicInsn(String n,String d,Handle h,Object... args) { add("dynamic",n,d,h,Arrays.deepToString(args)); }
                    @Override public void visitJumpInsn(int op,Label l) { add("jump",op,label(l)); }
                    @Override public void visitLabel(Label l) { add("label",label(l)); }
                    @Override public void visitLdcInsn(Object value) { add("ldc",value == null ? "null" : value.getClass().getName(),value); }
                    @Override public void visitIincInsn(int var,int inc) { add("iinc",var,inc); }
                    @Override public void visitTableSwitchInsn(int min,int max,Label d,Label... ls) { add("tableswitch",min,max,label(d),Arrays.toString(Arrays.stream(ls).mapToInt(this::label).toArray())); }
                    @Override public void visitLookupSwitchInsn(Label d,int[] keys,Label[] ls) { add("lookupswitch",label(d),Arrays.toString(keys),Arrays.toString(Arrays.stream(ls).mapToInt(this::label).toArray())); }
                    @Override public void visitMultiANewArrayInsn(String desc,int dims) { add("multiarray",desc,dims); }
                    @Override public void visitTryCatchBlock(Label start,Label end,Label handler,String type) { add("try",label(start),label(end),handler == null ? -1 : label(handler),type); }
                    @Override public void visitMaxs(int stack,int locals) { add("max",stack,locals); }
                    @Override public void visitEnd() { try { result.put(name+descriptor,hash(text.toString().getBytes(StandardCharsets.UTF_8))); } catch(Exception e) { throw new RuntimeException(e); } }
                };
            }
        };
        new ClassReader(bytes).accept(rename ? new ClassRemapper(sink,remapper) : sink,ClassReader.SKIP_DEBUG | ClassReader.SKIP_FRAMES);
        return result;
    }

    public static void main(String[] args) throws Exception {
        Path root = Path.of(args[0]).toAbsolutePath().normalize();
        Path work = root.resolve("tools/native-gui-recovery"), docs = root.resolve("fabric-mod/docs/deobfuscated-modules/native-gui");
        Path output = work.resolve("generated"); Files.createDirectories(output); Files.createDirectories(docs);
        for (String[] row : rows(work.resolve("classes.tsv"))) {
            if (row.length != 2) throw new IllegalArgumentException("Bad class row: " + Arrays.toString(row));
            classes.put(expand(row[0]),"recovered/nativegui/" + row[1].replace('.','/'));
        }
        for (String[] row : rows(work.resolve("members.tsv"))) {
            if (row.length != 5) throw new IllegalArgumentException("Bad member row: " + Arrays.toString(row));
            (row[0].equals("method") ? methods : fields).put(key(expand(row[1]),row[2],expand(row[3])),row[4]);
        }
        Map<String,byte[]> input = new TreeMap<>();
        Path originalJar = root.resolve("lunar-original.jar");
        try (JarFile jar = new JarFile(originalJar.toFile())) {
            for (JarEntry e : Collections.list(jar.entries())) {
                if (!e.getName().endsWith(".class")) continue;
                String name = e.getName().substring(0,e.getName().length()-6);
                if (!selected(name)) continue;
                byte[] bytes = jar.getInputStream(e).readAllBytes();
                ClassReader reader = new ClassReader(bytes);
                if (!reader.getClassName().equals(name)) throw new IllegalStateException("Entry identity mismatch " + name);
                infos.put(name,new Info(reader.getSuperName(),reader.getInterfaces())); input.put(name,bytes);
            }
        }
        for (String name : classes.keySet()) if (!input.containsKey(name)) throw new IllegalArgumentException("Mapped class absent from original JAR: " + name);
        List<List<String>> manifest = new ArrayList<>(), traceRows = new ArrayList<>(), mappingRows = new ArrayList<>();
        for (var e : classes.entrySet()) mappingRows.add(List.of(e.getKey(),e.getValue()));
        int methodCount = 0;
        try (JarOutputStream raw = new JarOutputStream(Files.newOutputStream(output.resolve("original-selected.jar")));
             JarOutputStream mapped = new JarOutputStream(Files.newOutputStream(output.resolve("mapped-selected.jar")))) {
            for (var e : input.entrySet()) {
                String owner = e.getKey(); byte[] bytes = e.getValue();
                ClassWriter writer = new ClassWriter(0);
                new ClassReader(bytes).accept(new ClassRemapper(writer,remapper),0);
                byte[] mappedBytes = writer.toByteArray();
                String mappedOwner = remapper.mapType(owner);
                Map<String,String> before = traces(bytes,true), after = traces(mappedBytes,false);
                if (!before.equals(after)) throw new IllegalStateException("Instruction trace changed: " + owner);
                for (var trace : before.entrySet()) traceRows.add(List.of(owner,mappedOwner,trace.getKey(),trace.getValue(),"MATCH"));
                methodCount += before.size();
                manifest.add(List.of(owner+".class",hash(bytes),Integer.toString(bytes.length),mappedOwner+".class",hash(mappedBytes),Boolean.toString(classes.containsKey(owner))));
                new ClassReader(bytes).accept(new ClassVisitor(Opcodes.ASM8) {
                    @Override public void visit(int version,int access,String name,String signature,String parent,String[] interfaces) {
                        if (parent != null) edges.add(List.of(owner,"<class>","","extends",parent,"",""));
                        for (String itf: interfaces) edges.add(List.of(owner,"<class>","","implements",itf,"",""));
                    }
                    @Override public FieldVisitor visitField(int access,String name,String desc,String signature,Object value) {
                        members.add(List.of(owner,"field",name,desc,remapper.mapFieldName(owner,name,desc),Integer.toString(access))); return null;
                    }
                    @Override public MethodVisitor visitMethod(int access,String name,String desc,String signature,String[] exceptions) {
                        members.add(List.of(owner,"method",name,desc,remapper.mapMethodName(owner,name,desc),Integer.toString(access)));
                        return new MethodVisitor(Opcodes.ASM8) {
                            @Override public void visitMethodInsn(int op,String to,String n,String d,boolean itf) { edges.add(List.of(owner,name,desc,"invoke:"+op,to,n,d)); }
                            @Override public void visitFieldInsn(int op,String to,String n,String d) { edges.add(List.of(owner,name,desc,"field:"+op,to,n,d)); }
                            @Override public void visitTypeInsn(int op,String to) { edges.add(List.of(owner,name,desc,"type:"+op,to,"","")); }
                            @Override public void visitInvokeDynamicInsn(String n,String d,Handle h,Object... args) {
                                edges.add(List.of(owner,name,desc,"bootstrap",h.getOwner(),h.getName(),h.getDesc()));
                                for(Object arg:args) if(arg instanceof Handle handle) edges.add(List.of(owner,name,desc,"lambda-handle",handle.getOwner(),handle.getName(),handle.getDesc()));
                            }
                        };
                    }
                },ClassReader.SKIP_DEBUG | ClassReader.SKIP_FRAMES);
                entry(raw,owner+".class",bytes); entry(mapped,mappedOwner+".class",mappedBytes);
            }
        }
        // Every requested alias must resolve to a real declaration with its exact descriptor.
        for (String[] row : rows(work.resolve("members.tsv"))) {
            String owner = expand(row[1]), desc = expand(row[3]);
            if (members.stream().noneMatch(m -> m.get(0).equals(owner) && m.get(1).equals(row[0]) && m.get(2).equals(row[2]) && m.get(3).equals(desc)))
                throw new IllegalArgumentException("Member alias absent from class: " + Arrays.toString(row));
        }
        tsv(docs.resolve("CLASS-MANIFEST.tsv"),"original_entry\tsha256\tbytes\tmapped_entry\tmapped_sha256\texplicit_alias",manifest);
        tsv(docs.resolve("CLASS-MAPPING.tsv"),"original_internal_name\treadable_internal_name",mappingRows);
        tsv(docs.resolve("MEMBER-INVENTORY.tsv"),"original_owner\tkind\toriginal_name\tdescriptor\treadable_name\taccess_flags",members);
        tsv(docs.resolve("DEPENDENCY-EDGES.tsv"),"from_owner\tfrom_method\tfrom_descriptor\tkind\tto_owner\tto_name\tto_descriptor",edges);
        tsv(docs.resolve("INSTRUCTION-TRACES.tsv"),"original_owner\tmapped_owner\tmapped_method_descriptor\tcanonical_instruction_sha256\tcomparison",traceRows);
        String provenance = "original_jar\t"+originalJar+"\noriginal_jar_sha256\t"+hash(Files.readAllBytes(originalJar))+"\nselected_classes\t"+input.size()+"\nexplicit_class_aliases\t"+classes.size()+"\ncompared_methods\t"+methodCount+"\ninstruction_mismatches\t0\njava_version\t"+System.getProperty("java.version")+"\n";
        Files.writeString(docs.resolve("PROVENANCE.tsv"),provenance,StandardCharsets.UTF_8);
        System.out.println("Recovered " + input.size()+" classes, "+classes.size()+" named owners; "+methodCount+" method instruction traces MATCH. Outputs: "+output);
    }
}
