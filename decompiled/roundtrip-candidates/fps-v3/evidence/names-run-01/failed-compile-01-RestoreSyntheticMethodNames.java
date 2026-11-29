import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.*;
import java.util.*;
import org.objectweb.asm.*;
import org.objectweb.asm.commons.*;
import org.objectweb.asm.tree.*;

/** Offline, bounded, explicit synthetic method-name restoration. No original input.
 * TSV v1: header synthetic-method-names-v1; class<TAB>owner<TAB>sha256 for EVERY
 * emitted class; method<TAB>owner<TAB>old<TAB>new<TAB>descriptor<TAB>accessHex.
 * Access is the exact independently established source/destination access mask.
 * Only names of exact declared owner/name/descriptor tuples and typed references
 * are mapped. No text substitution, hierarchy guessing, class loading, COMPUTE_*,
 * flag changes, or input of original code/frames. All output is candidate-derived.
 */
public final class RestoreSyntheticMethodNames {
    static final int MAX_CLASSES=4096, MAX_RULES=256, MAX_CLASS=8*1024*1024;
    static final long MAX_TOTAL=128L*1024*1024;
    record Key(String owner,String name,String descriptor) {}
    record Rule(Key from,String to,int access) {}
    record Spec(SortedMap<String,String> pins,Map<Key,Rule> rules) {}
    public static void main(String[] args) throws Exception { run(args); }

    public static void run(String[] args) throws Exception {
        check(args.length==4,"usage: candidate-directory mapping.tsv NEW-output-directory NEW-audit.json");
        Path input=Path.of(args[0]).toRealPath(), mapping=Path.of(args[1]).toRealPath();
        Path output=Path.of(args[2]).toAbsolutePath().normalize(), audit=Path.of(args[3]).toAbsolutePath().normalize();
        check(Files.isDirectory(input),"candidate must be directory");
        check(!Files.exists(output,LinkOption.NOFOLLOW_LINKS)&&!Files.exists(audit,LinkOption.NOFOLLOW_LINKS),"output/audit already exists");
        check(!output.startsWith(input)&&!input.startsWith(output)&&!mapping.startsWith(output),"output overlaps input");
        check(!audit.startsWith(output)&&!audit.startsWith(input)&&!audit.equals(mapping),"audit overlaps input/output");
        rejectSymlinkAncestors(output); rejectSymlinkAncestors(audit);
        byte[] specBytes=readBounded(mapping,1024*1024); Spec spec=parse(specBytes);
        SortedMap<String,byte[]> before=new TreeMap<>(); long total=0;
        try(var walk=Files.walk(input,32)) {
            Iterator<Path> paths=walk.iterator();
            while(paths.hasNext()) {
                Path p=paths.next(); check(!Files.isSymbolicLink(p),"symlink in candidate");
                if(Files.isDirectory(p,LinkOption.NOFOLLOW_LINKS))continue;
                check(Files.isRegularFile(p,LinkOption.NOFOLLOW_LINKS)&&p.toString().endsWith(".class"),"candidate contains non-class entry");
                check(before.size()<MAX_CLASSES,"too many classes");
                byte[] bytes=readBounded(p,MAX_CLASS); total+=bytes.length; check(total<=MAX_TOTAL,"candidate exceeds total bound");
                ClassReader reader=new ClassReader(bytes); String owner=reader.getClassName();
                check(input.relativize(p).toString().replace('\\','/').equals(owner+".class"),"entry/owner mismatch");
                check(before.put(owner,bytes)==null,"duplicate owner");
            }
        }
        check(!before.isEmpty()&&before.keySet().equals(spec.pins.keySet()),"pins must cover every emitted class exactly");
        for(var e:before.entrySet())check(sha(e.getValue()).equals(spec.pins.get(e.getKey())),"class hash mismatch: "+e.getKey());
        validate(before,spec.rules);
        Map<Key,Rule> inverse=new LinkedHashMap<>();
        for(Rule r:spec.rules.values()) {
            Key back=new Key(r.from.owner,r.to,r.from.descriptor);
            check(inverse.put(back,new Rule(back,r.from.name,r.access))==null,"non-bijective destination");
        }
        SortedMap<String,byte[]> after=new TreeMap<>(); List<Object> records=new ArrayList<>();
        for(var e:before.entrySet()) {
            Map<String,Integer> visits=new TreeMap<>(); byte[] renamed=remap(e.getValue(),spec.rules,visits);
            byte[] restored=remap(renamed,inverse,new TreeMap<>());
            check(Arrays.equals(normalize(e.getValue()),normalize(restored)),"candidate inverse audit failed: "+e.getKey());
            after.put(e.getKey(),renamed);
            records.add(map("entry",e.getKey()+".class","inputSha256",sha(e.getValue()),"outputSha256",sha(renamed),
                "inputBytes",e.getValue().length,"outputBytes",renamed.length,"nameVisits",visits,
                "candidateInverseSerializationEqual",true,"byteIdentical",Arrays.equals(e.getValue(),renamed)));
        }
        // All classes, hashes, collisions and inverse audits pass before first output write.
        Files.createDirectories(output.getParent()); Files.createDirectory(output);
        for(var e:after.entrySet()) {
            Path p=output.resolve(e.getKey()+".class"); Files.createDirectories(p.getParent());
            Files.write(p,e.getValue(),StandardOpenOption.CREATE_NEW);
        }
        List<Object> rules=new ArrayList<>();
        for(Rule r:spec.rules.values())rules.add(map("owner",r.from.owner,"oldName",r.from.name,"newName",r.to,
            "descriptor",r.from.descriptor,"access",r.access,"synthetic",true));
        Files.createDirectories(audit.getParent());
        Files.writeString(audit,json(map("schema","synthetic-method-name-restoration-v1","candidate",input.toString(),
            "mappingSha256",sha(specBytes),"mappingCount",rules.size(),"rules",rules,"selected",before.size(),"classes",records,
            "originalReadByTransformer",false,"targetClassesLoaded",false,"stringLiteralReplacement",false,
            "codeFrameFlagsGrafted",false,"computeFramesOrMaxs",false,"allEmittedClassesRetained",true))+"\n",StandardCharsets.UTF_8,StandardOpenOption.CREATE_NEW);
        System.out.println("Restored "+rules.size()+" explicit synthetic method names across all "+before.size()+" emitted classes; candidate-only inverse audit passed.");
    }
    static Spec parse(byte[] bytes) {
        String[] lines=new String(bytes,StandardCharsets.UTF_8).split("\\R",-1);
        check(lines.length>1&&lines[0].equals("synthetic-method-names-v1"),"unsupported mapping schema");
        SortedMap<String,String> pins=new TreeMap<>(); Map<Key,Rule> rules=new LinkedHashMap<>(); Set<Key> destinations=new HashSet<>();
        for(int i=1;i<lines.length;i++) {
            String line=lines[i]; if(line.isBlank()||line.startsWith("#"))continue;
            String[] f=line.split("\t",-1);
            if(f[0].equals("class")) {
                check(f.length==3&&owner(f[1])&&f[2].matches("[0-9a-f]{64}"),"invalid class pin line "+(i+1));
                check(pins.size()<MAX_CLASSES&&pins.put(f[1],f[2])==null,"duplicate/excess class pin");
            } else {
                check(f[0].equals("method")&&f.length==6,"invalid method mapping line "+(i+1));
                check(owner(f[1])&&methodName(f[2])&&methodName(f[3])&&!f[2].equals(f[3]),"invalid method name/owner");
                check(descriptor(f[4])&&f[5].matches("[0-9a-fA-F]{4}"),"invalid descriptor/access");
                int access=Integer.parseInt(f[5],16); check((access&Opcodes.ACC_SYNTHETIC)!=0,"mapping access is not synthetic");
                Key key=new Key(f[1],f[2],f[4]); Rule r=new Rule(key,f[3],access);
                check(rules.size()<MAX_RULES&&rules.put(key,r)==null,"duplicate/excess source mapping");
                check(destinations.add(new Key(f[1],f[3],f[4])),"non-bijective destination");
            }
        }
        check(!rules.isEmpty(),"no method rules");
        for(Key key:rules.keySet())check(pins.containsKey(key.owner),"mapped owner is not pinned");
        return new Spec(pins,rules);
    }
    static boolean owner(String s) {
        if(s.isEmpty()||s.startsWith("/")||s.endsWith("/")||s.contains("//"))return false;
        for(String part:s.split("/"))if(!methodName(part)||part.equals(".."))return false;
        return true;
    }
    static boolean methodName(String s) {
        if(s.isEmpty())return false;
        for(char c:s.toCharArray())if(c<=32||".;[/\\<>:".indexOf(c)>=0)return false;
        return true;
    }
    static boolean descriptor(String s) {
        try {
            int p=0; if(s.charAt(p++)!='(')return false;
            while(s.charAt(p)!=')')p=typeEnd(s,p,false);
            p=typeEnd(s,p+1,true); return p==s.length();
        } catch(RuntimeException e) { return false; }
    }
    static int typeEnd(String s,int p,boolean allowVoid) {
        char c=s.charAt(p++);
        if("BCDFIJSZ".indexOf(c)>=0||(c=='V'&&allowVoid))return p;
        if(c=='[') { int start=p; while(s.charAt(p)=='[')p++; check(p-start<255,"array dimensions"); return typeEnd(s,p,false); }
        if(c=='L') { int end=s.indexOf(';',p); check(end>p&&owner(s.substring(p,end)),"invalid object descriptor"); return end+1; }
        throw new IllegalArgumentException("invalid type");
    }
    static void validate(Map<String,byte[]> classes,Map<Key,Rule> rules) {
        Map<String,ClassNode> owners=new HashMap<>();
        for(Rule r:rules.values()) {
            ClassNode node=owners.computeIfAbsent(r.from.owner,k->{ClassNode n=new ClassNode(Opcodes.ASM9); new ClassReader(classes.get(k)).accept(n,ClassReader.SKIP_CODE|ClassReader.SKIP_DEBUG|ClassReader.SKIP_FRAMES); return n;});
            List<MethodNode> src=node.methods.stream().filter(m->m.name.equals(r.from.name)&&m.desc.equals(r.from.descriptor)).toList();
            check(src.size()==1,"source method absent/ambiguous: "+r.from);
            MethodNode m=src.get(0);
            check((m.access&Opcodes.ACC_SYNTHETIC)!=0,"source method is not synthetic");
            check(m.access==r.access,"source/destination access mask mismatch");
            check(node.methods.stream().noneMatch(n->n.name.equals(r.to)&&n.desc.equals(r.from.descriptor)),"destination collision: "+r.to);
        }
    }
    static byte[] remap(byte[] bytes,Map<Key,Rule> rules,Map<String,Integer> visits) {
        ClassWriter writer=new ClassWriter(0);
        Remapper remapper=new Remapper(Opcodes.ASM9) {
            @Override public String mapMethodName(String owner,String name,String descriptor) {
                Rule rule=rules.get(new Key(owner,name,descriptor));
                if(rule==null)return name;
                visits.merge(owner+"."+name+descriptor+" -> "+rule.to,1,Integer::sum); return rule.to;
            }
            @Override public String mapInvokeDynamicMethodName(String name,String descriptor) { return name; }
            // Remapper.mapValue handles typed Handles/ConstantDynamic recursively;
            // String values and field names are deliberately not overridden.
        };
        new ClassReader(bytes).accept(new ClassRemapper(writer,remapper),0);
        return visits.isEmpty()?bytes:writer.toByteArray();
    }
    static byte[] normalize(byte[] bytes) { ClassWriter w=new ClassWriter(0); new ClassReader(bytes).accept(w,0); return w.toByteArray(); }
    static void rejectSymlinkAncestors(Path p) {
        for(Path q=p;q!=null;q=q.getParent())check(!Files.isSymbolicLink(q),"output symlink ancestor");
    }
    static byte[] readBounded(Path p,int max) throws IOException {
        try(InputStream in=Files.newInputStream(p)) { byte[] bytes=in.readNBytes(max+1); check(bytes.length<=max,"file exceeds bound: "+p); return bytes; }
    }
    static void check(boolean ok,String message) { if(!ok)throw new IllegalArgumentException(message); }
    static String sha(byte[] bytes) throws Exception { return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(bytes)); }
    static Map<String,Object> map(Object... entries) { Map<String,Object> m=new LinkedHashMap<>(); for(int i=0;i<entries.length;i+=2)m.put((String)entries[i],entries[i+1]); return m; }
    static String json(Object value) {
        if(value==null)return "null"; if(value instanceof Boolean||value instanceof Number)return value.toString();
        if(value instanceof String s) { StringBuilder b=new StringBuilder("\""); for(char c:s.toCharArray())switch(c) { case '\\'->b.append("\\\\"); case '"'->b.append("\\\""); case '\n'->b.append("\\n"); case '\r'->b.append("\\r"); case '\t'->b.append("\\t"); default->{if(c<32)b.append(String.format("\\u%04x",(int)c));else b.append(c);} } return b.append('"').toString(); }
        List<String> elements=new ArrayList<>();
        if(value instanceof Map<?,?> m) { for(var e:m.entrySet())elements.add(json(e.getKey().toString())+":"+json(e.getValue())); return "{"+String.join(",",elements)+"}"; }
        if(value instanceof Collection<?> c) { for(Object e:c)elements.add(json(e)); return "["+String.join(",",elements)+"]"; }
        throw new IllegalArgumentException("unsupported JSON value");
    }
}
