import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.security.*;
import java.util.*;
import java.util.jar.*;
import org.objectweb.asm.*;
import org.objectweb.asm.commons.*;
import org.objectweb.asm.tree.*;

/** Offline compiler adaptation. Never defines, loads, or executes a target class. */
public final class CompilationAlias {
    static final String OPTION = "com/moonsworth/lunar/client/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO";
    static final String ALIAS = "recovery/compileview/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO";
    static final String BASE = "com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC";
    static final String NAME = "RRHOIIORCCIIIOHRICCCOIRCCORIII";
    static final String DESC = "()Lcom/moonsworth/lunar/client/ORHHHIOORROROCCHCIRHHCIHHHIHRC/HRIIORRRCCIIHRRIOHOHHIHROCIOHI;";
    static final String FPS = "com/moonsworth/lunar/client/OHICCRROROHOORIOHHOIHIHHIRCOHC/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC/OCOIRIOIHHHOOIRICRIOCRORIIOROI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC";
    static final int ORIGINAL_FLAGS = Opcodes.ACC_PUBLIC | Opcodes.ACC_SYNTHETIC;
    static final int VIEW_FLAGS = Opcodes.ACC_PUBLIC;
    static final int BOUND = 64 * 1024 * 1024;

    public static void main(String[] args) throws Exception {
        require(args.length == 9, "mode --spec file --input path --output path --evidence directory");
        Map<String, Path> options = new HashMap<>();
        for (int i=1; i<args.length; i+=2) {
            require(Set.of("--spec","--input","--output","--evidence").contains(args[i]), "unknown option");
            require(options.put(args[i],Path.of(args[i+1]).toAbsolutePath().normalize())==null,"duplicate option");
        }
        validateSpec(options.get("--spec"));
        Path input=options.get("--input").toRealPath(), output=options.get("--output"), evidence=options.get("--evidence");
        require(!Files.exists(output),"output already exists");
        require(!output.startsWith(input) && !input.startsWith(output),"input/output overlap");
        require(!Files.exists(evidence),"evidence directory already exists");
        Files.createDirectories(evidence);
        if(args[0].equals("build-view")) buildView(input,output,evidence,options.get("--spec"));
        else if(args[0].equals("restore")) restore(input,output,evidence,options.get("--spec"));
        else throw new IllegalArgumentException("unknown mode");
    }
    static void validateSpec(Path path) throws Exception {
        Properties p=new Properties();
        try(Reader r=Files.newBufferedReader(path,StandardCharsets.UTF_8)){p.load(r);}
        Map<String,String> expected=Map.of("mapping.original",OPTION,"mapping.alias",ALIAS,"synthetic.owner",BASE,
            "synthetic.name",NAME,"synthetic.descriptor",DESC,"synthetic.originalFlags",Integer.toString(ORIGINAL_FLAGS),"synthetic.viewFlags",Integer.toString(VIEW_FLAGS));
        require(p.size()==expected.size(),"spec requires only seven authorized exact values");
        for(var e:expected.entrySet())require(e.getValue().equals(p.getProperty(e.getKey())),"unauthorized spec value: "+e.getKey());
        require(!OPTION.equals(ALIAS) && OPTION.substring(OPTION.lastIndexOf('/')+1).equals(ALIAS.substring(ALIAS.lastIndexOf('/')+1)),"mapping must be bijective and retain simple name");
    }
    static final class TypeBinding extends Remapper {
        final String from,to; long visits;
        TypeBinding(String from,String to){super();this.from=from;this.to=to;}
        @Override public String map(String name){if(from.equals(name)){visits++;return to;}return name;}
        @Override public Object mapValue(Object value){
            // Literal strings, including annotation strings, are never type names.
            if(value instanceof String)return value;
            return super.mapValue(value);
        }
    }
    static byte[] transform(byte[] input,TypeBinding mapping,int flagDirection){
        // No COMPUTE_FRAMES, original constant-pool reuse, or code/frame grafting.
        ClassWriter writer=new ClassWriter(0);
        ClassVisitor flagFilter=new ClassVisitor(Opcodes.ASM9,writer){
            String owner;
            @Override public void visit(int version,int access,String name,String signature,String superName,String[] interfaces){
                owner=name;super.visit(version,access,name,signature,superName,interfaces);
            }
            @Override public MethodVisitor visitMethod(int access,String name,String descriptor,String signature,String[] exceptions){
                if(flagDirection!=0 && owner.equals(BASE) && name.equals(NAME) && descriptor.equals(DESC)){
                    require(access==(flagDirection<0?ORIGINAL_FLAGS:VIEW_FLAGS),"unexpected authorized method flags");
                    access=flagDirection<0?VIEW_FLAGS:ORIGINAL_FLAGS;
                }
                return super.visitMethod(access,name,descriptor,signature,exceptions);
            }
        };
        new ClassReader(input).accept(new ClassRemapper(flagFilter,mapping),0);
        return writer.toByteArray();
    }
    static byte[] normalized(byte[] b){return transform(b,new TypeBinding("\u0000","\u0001"),0);}
    static ClassNode node(byte[] bytes){ClassNode n=new ClassNode(Opcodes.ASM9);new ClassReader(bytes).accept(n,0);return n;}
    static SortedMap<String,Integer> flags(ClassNode n,Remapper reverse){
        SortedMap<String,Integer> out=new TreeMap<>();out.put("class",n.access);
        for(FieldNode f:n.fields)out.put("field:"+f.name+":"+reverse.mapDesc(f.desc),f.access);
        for(MethodNode m:n.methods){String k="method:"+m.name+reverse.mapMethodDesc(m.desc);out.put(k,m.access);
            if(m.parameters!=null)for(int i=0;i<m.parameters.size();i++)out.put(k+":parameter:"+i,m.parameters.get(i).access);}
        for(InnerClassNode i:n.innerClasses)out.put("innerClass:"+reverse.mapType(i.name),i.access);
        if(n.module!=null){out.put("module:"+n.module.name,n.module.access);
            if(n.module.requires!=null)n.module.requires.forEach(r->out.put("moduleRequires:"+r.module,r.access));
            if(n.module.exports!=null)n.module.exports.forEach(e->out.put("moduleExports:"+e.packaze,e.access));
            if(n.module.opens!=null)n.module.opens.forEach(o->out.put("moduleOpens:"+o.packaze,o.access));}
        return out;
    }
    static List<Map<String,Object>> flagChanges(byte[] a,byte[] b){
        var x=flags(node(a),new TypeBinding("\u0000","\u0001"));var y=flags(node(b),new TypeBinding(ALIAS,OPTION));
        require(x.keySet().equals(y.keySet()),"member/flag inventory changed");List<Map<String,Object>> out=new ArrayList<>();
        for(String k:x.keySet())if(!x.get(k).equals(y.get(k)))out.add(map("fact",k,"before",x.get(k),"after",y.get(k)));
        return out;
    }
    static Map<String,Object> metadata(byte[] b){
        ClassNode n=node(b);List<Map<String,Object>> fields=new ArrayList<>(),methods=new ArrayList<>();
        for(FieldNode f:n.fields)fields.add(map("name",f.name,"descriptor",f.desc,"access",f.access));
        for(MethodNode m:n.methods)methods.add(map("owner",n.name,"name",m.name,"descriptor",m.desc,"access",m.access));
        return map("owner",n.name,"access",n.access,"superName",n.superName,"interfaces",n.interfaces,"fields",fields,"methods",methods);
    }
    static void buildView(Path original,Path output,Path evidence,Path spec)throws Exception{
        require(Files.isRegularFile(original),"original must be a JAR");String originalSha=sha(original);Files.createDirectories(output.getParent());
        long count=0,bytesChanged=0,mappedClasses=0,mappedVisits=0,flagsChanged=0,excludedResources=0;
        List<Map<String,Object>> changes=new ArrayList<>();Set<String> entries=new HashSet<>();
        try(JarFile input=new JarFile(original.toFile());JarOutputStream jar=new JarOutputStream(Files.newOutputStream(output,StandardOpenOption.CREATE_NEW));
            BufferedWriter inventory=Files.newBufferedWriter(evidence.resolve("view-classes.jsonl"),StandardCharsets.UTF_8)){
            require(input.getJarEntry(OPTION+".class")!=null,"original Option missing");require(input.getJarEntry(ALIAS+".class")==null,"alias collision");
            List<JarEntry> ordered=input.stream().sorted(Comparator.comparing(JarEntry::getName)).toList();
            for(JarEntry entry:ordered){
                if(entry.isDirectory() || !entry.getName().endsWith(".class")){excludedResources++;continue;}
                require(entry.getSize()<=BOUND,"oversized original class");byte[] before;
                try(InputStream in=input.getInputStream(entry)){before=in.readNBytes(BOUND+1);}require(before.length<=BOUND,"oversized original class");
                String name=new ClassReader(before).getClassName();require(!name.equals(ALIAS),"existing alias owner");
                require(entry.getName().endsWith(name+".class"),"entry/name mismatch");
                String prefix=entry.getName().substring(0,entry.getName().length()-name.length()-6);
                require(prefix.isEmpty() || prefix.matches("META-INF/versions/[0-9]+/"),"noncanonical class entry");
                TypeBinding forward=new TypeBinding(OPTION,ALIAS);byte[] after=transform(before,forward,-1);
                String next=prefix+(name.equals(OPTION)?ALIAS:name)+".class";require(entries.add(next),"view entry collision");
                byte[] reversed=transform(after,new TypeBinding(ALIAS,OPTION),1);
                require(Arrays.equals(normalized(before),reversed),"noninvertible class structure: "+entry.getName());
                List<Map<String,Object>> delta=flagChanges(before,after);
                for(var d:delta){require(name.equals(BASE) && d.get("fact").equals("method:"+NAME+DESC) && d.get("before").equals(ORIGINAL_FLAGS) && d.get("after").equals(VIEW_FLAGS),"unauthorized flag change");
                    changes.add(map("owner",name,"name",NAME,"descriptor",DESC,"before",ORIGINAL_FLAGS,"after",VIEW_FLAGS,"originalClassSha256",sha(before),"viewClassSha256",sha(after)));flagsChanged++;}
                String beforeSha=sha(before),afterSha=sha(after);if(!beforeSha.equals(afterSha))bytesChanged++;
                if(forward.visits>0)mappedClasses++;mappedVisits+=forward.visits;
                JarEntry out=new JarEntry(next);out.setTime(0L);jar.putNextEntry(out);jar.write(after);jar.closeEntry();
                inventory.write(json(map("originalEntry",entry.getName(),"viewEntry",next,"originalSha256",beforeSha,"viewSha256",afterSha,
                    "originalBytes",before.length,"viewBytes",after.length,"typeMapVisits",forward.visits,"flagChanges",delta,"inverseNormalizedIdentity",true)));inventory.newLine();
                if(name.equals(FPS))write(evidence.resolve("original-fps-metadata.json"),metadata(before));count++;
            }
        }
        require(flagsChanged==1,"view must clear exactly one proven synthetic flag");require(originalSha.equals(sha(original)),"original JAR changed");
        write(evidence.resolve("flag-changes.json"),changes);
        write(evidence.resolve("view-summary.json"),map("status","VIEW_BUILT","originalJarSha256",originalSha,"viewJarSha256",sha(output),"specSha256",sha(spec),
            "classEntries",count,"byteChangedClasses",bytesChanged,"typeRemappedClasses",mappedClasses,"typeMapVisits",mappedVisits,"flagChanges",flagsChanged,
            "omittedNonClassEntries",excludedResources,"allInverseNormalizedIdentity",true,"classOnly",true,"literalStringsRewritten",false,"computeFrames",false,"targetClassesLoadedOrExecuted",false,
            "audit","Every original -> view -> inverse map plus restoration of the sole authorized flag equals original ASM serialization. No opcode/frame grafting or original constant-pool reuse."));
        System.out.println("compile view: classes="+count+" remapped="+mappedClasses+" flag_changes="+flagsChanged);
    }
    static void restore(Path input,Path output,Path evidence,Path spec)throws Exception{
        require(Files.isDirectory(input),"raw input must be a directory");List<Path> paths;
        try(var stream=Files.walk(input)){paths=stream.sorted().toList();}for(Path p:paths)require(!Files.isSymbolicLink(p),"raw symlink forbidden");
        Files.createDirectories(output);List<Map<String,Object>> inventory=new ArrayList<>();Set<String> entries=new HashSet<>();
        for(Path path:paths){
            if(!Files.isRegularFile(path) || !path.toString().endsWith(".class"))continue;
            byte[] raw=Files.readAllBytes(path);String rawEntry=input.relativize(path).toString().replace('\\','/');String name=new ClassReader(raw).getClassName();
            require(rawEntry.equals(name+".class"),"raw entry/name mismatch");TypeBinding inverse=new TypeBinding(ALIAS,OPTION);
            byte[] restored=transform(raw,inverse,0); // No generated method/flag adaptation.
            TypeBinding remaining=new TypeBinding(ALIAS,OPTION);transform(restored,remaining,0);require(remaining.visits==0,"restored type retains alias");
            byte[] forwardAgain=transform(restored,new TypeBinding(OPTION,ALIAS),0);
            require(Arrays.equals(normalized(raw),forwardAgain),"generated inverse/forward identity failed");
            String restoredEntry=new ClassReader(restored).getClassName()+".class";require(entries.add(restoredEntry),"restored entry collision");
            Path dest=output.resolve(restoredEntry).normalize();require(dest.startsWith(output),"escaping output");Files.createDirectories(dest.getParent());Files.write(dest,restored,StandardOpenOption.CREATE_NEW);
            require(flags(node(raw),new TypeBinding(ALIAS,OPTION)).equals(flags(node(restored),new TypeBinding("\u0000","\u0001"))),"generated flags changed");
            inventory.add(map("rawEntry",rawEntry,"restoredEntry",restoredEntry,"rawSha256",sha(raw),"restoredSha256",sha(restored),"rawBytes",raw.length,"restoredBytes",restored.length,
                "inverseTypeMapVisits",inverse.visits,"forwardNormalizedIdentity",true,"changedFlags",List.of(),"rawMetadata",metadata(raw),"restoredMetadata",metadata(restored)));
        }
        require(!inventory.isEmpty(),"no emitted classes to restore");write(evidence.resolve("restored-classes.json"),inventory);
        write(evidence.resolve("restore-summary.json"),map("status","TYPE_NAMES_RESTORED","classEntries",inventory.size(),"specSha256",sha(spec),"bijection",map("from",OPTION,"to",ALIAS),
            "methodsRenamed",false,"flagsChanged",false,"originalCodeOrFramesCopied",false,"computeFrames",false,"targetClassesLoadedOrExecuted",false));
        System.out.println("restored generated classes="+inventory.size());
    }
    static Map<String,Object> map(Object... fields){Map<String,Object> out=new LinkedHashMap<>();for(int i=0;i<fields.length;i+=2)require(out.put((String)fields[i],fields[i+1])==null,"duplicate report key");return out;}
    static String sha(byte[] b)throws Exception{return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(b));}
    static String sha(Path path)throws Exception{MessageDigest md=MessageDigest.getInstance("SHA-256");try(InputStream in=Files.newInputStream(path)){byte[] b=new byte[65536];int n;while((n=in.read(b))!=-1)md.update(b,0,n);}return HexFormat.of().formatHex(md.digest());}
    static void write(Path path,Object value)throws Exception{Files.writeString(path,json(value)+"\n",StandardCharsets.UTF_8,StandardOpenOption.CREATE_NEW);}
    static String json(Object o){
        if(o==null)return "null";if(o instanceof Number || o instanceof Boolean)return o.toString();
        if(o instanceof String s){StringBuilder b=new StringBuilder("\"");for(char c:s.toCharArray()){switch(c){case '\\'->b.append("\\\\");case '"'->b.append("\\\"");case '\n'->b.append("\\n");case '\r'->b.append("\\r");case '\t'->b.append("\\t");default->{if(c<32)b.append(String.format("\\u%04x",(int)c));else b.append(c);}}}return b.append('"').toString();}
        if(o instanceof Map<?,?> m){List<String>a=new ArrayList<>();for(var e:m.entrySet())a.add(json(e.getKey().toString())+":"+json(e.getValue()));return "{"+String.join(",",a)+"}";}
        if(o instanceof Collection<?> c){List<String>a=new ArrayList<>();for(Object v:c)a.add(json(v));return "["+String.join(",",a)+"]";}
        throw new IllegalArgumentException("unsupported report value");
    }
    static void require(boolean ok,String message){if(!ok)throw new IllegalArgumentException(message);}
}
