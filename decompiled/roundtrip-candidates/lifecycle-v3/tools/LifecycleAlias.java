import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.*;
import java.util.*;
import java.util.jar.*;
import org.objectweb.asm.*;
import org.objectweb.asm.commons.*;

/** Exact, bijective compiler-only type binding; never loads target classes. */
public final class LifecycleAlias {
    static final String ORIGINAL = "com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC";
    static final String ALIAS = "recovery/lifecycle/compileview/CRRRHIIOROHIIOHRHHHRHOHIHCROHC";
    static final int BOUND = 64 * 1024 * 1024;
    static final class Binding extends Remapper {
        final String from, to; long visits;
        Binding(boolean inverse) { super(); from=inverse?ALIAS:ORIGINAL; to=inverse?ORIGINAL:ALIAS; }
        Binding(String from,String to) { super(); this.from=from; this.to=to; }
        @Override public String map(String name) { if(from.equals(name)){visits++;return to;} return name; }
        @Override public Object mapValue(Object value) { return value instanceof String ? value : super.mapValue(value); }
    }
    static byte[] transform(byte[] input, Binding binding) {
        // No COMPUTE_FRAMES, flag changes, method renaming or original constant-pool reuse.
        ClassWriter writer = new ClassWriter(0);
        new ClassReader(input).accept(new ClassRemapper(writer,binding),0);
        return writer.toByteArray();
    }
    static byte[] normalized(byte[] input) { return transform(input,new Binding("\u0000","\u0001")); }
    public static void main(String[] args) throws Exception {
        require(args.length==4,"view|restore input output evidence-directory");
        Path input=Path.of(args[1]).toRealPath(),output=Path.of(args[2]).toAbsolutePath().normalize(),evidence=Path.of(args[3]).toAbsolutePath().normalize();
        if(args[0].equals("audit-restored")){
            require(Files.isDirectory(output)&&!Files.exists(evidence),"audit needs existing restored classes and fresh evidence");
            Files.createDirectories(evidence);auditRestored(input,output,evidence);return;
        }
        require(!Files.exists(output)&&!Files.exists(evidence),"output/evidence already exists");
        require(!output.startsWith(input)&&!input.startsWith(output),"input/output overlap");
        Files.createDirectories(output.getParent());Files.createDirectories(evidence);
        if(args[0].equals("view")) view(input,output,evidence);
        else if(args[0].equals("restore")) restore(input,output,evidence);
        else throw new IllegalArgumentException("unknown mode");
    }
    static void view(Path input,Path output,Path evidence)throws Exception {
        String originalSha=sha(input);long count=0,mapped=0,visits=0;Set<String> entries=new HashSet<>();
        try(JarFile source=new JarFile(input.toFile());JarOutputStream dest=new JarOutputStream(Files.newOutputStream(output,StandardOpenOption.CREATE_NEW));
            BufferedWriter audit=Files.newBufferedWriter(evidence.resolve("view-classes.jsonl"),StandardCharsets.UTF_8)) {
            require(source.getJarEntry(ORIGINAL+".class")!=null&&source.getJarEntry(ALIAS+".class")==null,"binding absent or alias collision");
            for(JarEntry entry:source.stream().sorted(Comparator.comparing(JarEntry::getName)).toList()) {
                if(entry.isDirectory()||!entry.getName().endsWith(".class"))continue;
                byte[] before;try(InputStream stream=source.getInputStream(entry)){before=stream.readNBytes(BOUND+1);}require(before.length<=BOUND,"oversize class");
                String name=new ClassReader(before).getClassName();require(!name.equals(ALIAS),"alias owner already exists");
                require(entry.getName().endsWith(name+".class"),"entry/owner mismatch");
                String prefix=entry.getName().substring(0,entry.getName().length()-name.length()-6);
                require(prefix.isEmpty()||prefix.matches("META-INF/versions/[0-9]+/"),"noncanonical class entry");
                Binding forward=new Binding(false);byte[] after=transform(before,forward),reverse=transform(after,new Binding(true));
                require(Arrays.equals(normalized(before),reverse),"noninvertible view: "+entry.getName());
                String next=prefix+(name.equals(ORIGINAL)?ALIAS:name)+".class";require(entries.add(next),"entry collision");
                JarEntry target=new JarEntry(next);target.setTime(0);dest.putNextEntry(target);dest.write(after);dest.closeEntry();
                audit.write(json(map("originalEntry",entry.getName(),"viewEntry",next,"originalSha256",sha(before),"viewSha256",sha(after),"typeMapVisits",forward.visits,"inverseNormalizedIdentity",true)));audit.newLine();
                count++;if(forward.visits>0)mapped++;visits+=forward.visits;
            }
        }
        require(originalSha.equals(sha(input)),"original modified");
        write(evidence.resolve("summary.json"),map("mode","compiler-view","originalSha256",originalSha,"viewSha256",sha(output),"classEntries",count,"mappedClasses",mapped,"typeMapVisits",visits,"allInverseNormalizedIdentity",true,"flagsChanged",false,"methodsRenamed",false,"literalStringsRewritten",false,"computeFrames",false,"originalCodeOrFramesGrafted",false,"targetClassesLoadedOrExecuted",false));
        System.out.println("view classes="+count+" mapped="+mapped);
    }
    static void restore(Path input,Path output,Path evidence)throws Exception {
        Files.createDirectories(output);List<Map<String,Object>> records=new ArrayList<>();Set<String> entries=new HashSet<>();
        try(var paths=Files.walk(input)) {
            for(Path path:paths.sorted().toList()) {
                require(!Files.isSymbolicLink(path),"symlink input forbidden");
                if(!Files.isRegularFile(path)||!path.toString().endsWith(".class"))continue;
                byte[] raw=Files.readAllBytes(path);String rawEntry=input.relativize(path).toString().replace('\\','/');
                require(rawEntry.equals(new ClassReader(raw).getClassName()+".class"),"generated entry mismatch");
                Binding inverse=new Binding(true);byte[] restored=transform(raw,inverse);
                Binding remaining=new Binding(true);transform(restored,remaining);require(remaining.visits==0,"alias remains");
                require(Arrays.equals(normalized(raw),transform(restored,new Binding(false))),"generated inverse/forward identity failed");
                String name=new ClassReader(restored).getClassName()+".class";require(entries.add(name),"restored collision");
                Path dest=output.resolve(name).normalize();require(dest.startsWith(output),"escaping output");Files.createDirectories(dest.getParent());Files.write(dest,restored,StandardOpenOption.CREATE_NEW);
                records.add(map("rawEntry",rawEntry,"restoredEntry",name,"rawSha256",sha(raw),"restoredSha256",sha(restored),"inverseTypeMapVisits",inverse.visits,"forwardNormalizedIdentity",true));
            }
        }
        require(!records.isEmpty(),"no generated classes");write(evidence.resolve("classes.json"),records);
        write(evidence.resolve("summary.json"),map("mode","inverse-generated-type-binding","classEntries",records.size(),"from",ALIAS,"to",ORIGINAL,"flagsChanged",false,"methodsRenamed",false,"originalCodeOrFramesCopied",false,"computeFrames",false,"targetClassesLoadedOrExecuted",false));
        System.out.println("restored classes="+records.size());
    }
    static void auditRestored(Path rawDirectory,Path restoredDirectory,Path evidence)throws Exception {
        List<Object> records=new ArrayList<>();Set<String> names=new TreeSet<>();
        try(var files=Files.walk(rawDirectory)){
            for(Path file:files.filter(p->Files.isRegularFile(p)&&p.toString().endsWith(".class")).sorted().toList()){
                byte[] raw=Files.readAllBytes(file);byte[] expected=transform(raw,new Binding(true));
                String entry=new ClassReader(expected).getClassName()+".class";names.add(entry);
                byte[] restored=Files.readAllBytes(restoredDirectory.resolve(entry));require(Arrays.equals(expected,restored),"previous restored bytes differ");
                require(Arrays.equals(normalized(raw),transform(restored,new Binding(false))),"inverse then forward differs from no-op serialization");
                Binding remaining=new Binding(true);transform(restored,remaining);require(remaining.visits==0,"restored alias remains");
                records.add(map("entry",entry,"rawSha256",sha(raw),"restoredSha256",sha(restored),"inverseForwardEqualsNoOpSerialization",true));
            }
        }
        Set<String> restoredNames=new TreeSet<>();try(var files=Files.walk(restoredDirectory)){for(Path file:files.filter(p->Files.isRegularFile(p)&&p.toString().endsWith(".class")).toList())restoredNames.add(restoredDirectory.relativize(file).toString().replace('\\','/'));}
        require(names.equals(restoredNames)&&!names.isEmpty(),"restored set differs");
        write(evidence.resolve("summary.json"),map("mode","read-only-strong-inverse-audit","selected",names.size(),"allGeneratedClassfilesCovered",true,"noClassfileWritten",true,"normalization","No-op impossible-name Remapper; not a forward/inverse self-normalization.","results",records));
        System.out.println("strong inverse audit classes="+names.size());
    }
    static String sha(byte[] bytes)throws Exception {return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(bytes));}
    static String sha(Path path)throws Exception {MessageDigest digest=MessageDigest.getInstance("SHA-256");try(InputStream in=Files.newInputStream(path)){byte[] b=new byte[65536];for(int n;(n=in.read(b))!=-1;)digest.update(b,0,n);}return HexFormat.of().formatHex(digest.digest());}
    static Map<String,Object> map(Object...items){Map<String,Object> result=new LinkedHashMap<>();for(int i=0;i<items.length;i+=2)result.put((String)items[i],items[i+1]);return result;}
    static void write(Path path,Object value)throws Exception{Files.writeString(path,json(value)+"\n",StandardCharsets.UTF_8,StandardOpenOption.CREATE_NEW);}
    static String json(Object value){
        if(value==null)return "null";if(value instanceof Boolean||value instanceof Number)return value.toString();
        if(value instanceof String s){StringBuilder b=new StringBuilder("\"");for(char c:s.toCharArray()){switch(c){case '\\'->b.append("\\\\");case '"'->b.append("\\\"");case '\n'->b.append("\\n");case '\r'->b.append("\\r");case '\t'->b.append("\\t");default->{if(c<32)b.append(String.format("\\u%04x",(int)c));else b.append(c);}}}return b.append('"').toString();}
        if(value instanceof Map<?,?> m){List<String> items=new ArrayList<>();for(var e:m.entrySet())items.add(json(e.getKey().toString())+":"+json(e.getValue()));return "{"+String.join(",",items)+"}";}
        if(value instanceof Collection<?> list){List<String> items=new ArrayList<>();for(Object item:list)items.add(json(item));return "["+String.join(",",items)+"]";}
        throw new IllegalArgumentException("non-JSON value");
    }
    static void require(boolean condition,String message){if(!condition)throw new IllegalArgumentException(message);}
}
