import java.io.*;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.security.*;
import java.util.*;
import java.util.zip.*;
import org.objectweb.asm.*;
import org.objectweb.asm.commons.*;
import org.objectweb.asm.tree.*;

/** Offline, class-only compiler adaptation. Never defines or executes target classes. */
public final class CompilationNamespaceView {
    static final int API = Opcodes.ASM9;
    static final int CLASS_BOUND = 64 * 1024 * 1024;
    static final long TOTAL_BOUND = 2L * 1024 * 1024 * 1024;
    static final LinkOption[] NOFOLLOW = {LinkOption.NOFOLLOW_LINKS};
    record Alias(String original, String temporary, String originalClassSha256) {}
    record Visibility(String owner, String name, String descriptor, String expectedOriginalClassSha256) {
        String key() { return owner + "." + name + descriptor; }
    }
    record Config(String originalJarSha256, List<Alias> aliases, List<Visibility> visibility,
                  SortedSet<String> classEntries) {
        Map<String,String> mapping(boolean inverse) {
            Map<String,String> m = new LinkedHashMap<>();
            for (Alias a : aliases) m.put(inverse ? a.temporary : a.original, inverse ? a.original : a.temporary);
            return m;
        }
    }
    static final class Types extends Remapper {
        final Map<String,String> types;
        long visits;
        Types(Map<String,String> types) { super(); this.types = types; }
        @Override public String map(String type) {
            String mapped = types.get(type);
            if (mapped != null) { visits++; return mapped; }
            return type;
        }
        @Override public Object mapValue(Object value) {
            // Strings in LDC, annotations and bootstrap arguments remain literal strings.
            return value instanceof String ? value : super.mapValue(value);
        }
    }
    public static void main(String[] args) {
        try { run(args); }
        catch (Exception e) { System.err.println("REJECTED: " + e.getMessage()); System.exit(2); }
    }
    static void run(String[] args) throws Exception {
        require(args.length == 9, "usage: build-view|restore --config FILE --input JAR|DIR --output NEWDIR --tool-source FILE");
        String mode = args[0];
        require(mode.equals("build-view") || mode.equals("restore"), "unknown mode");
        Map<String,Path> options = new LinkedHashMap<>();
        for (int i=1; i<args.length; i+=2) {
            require(Set.of("--config","--input","--output","--tool-source").contains(args[i]), "unknown option: " + args[i]);
            require(options.put(args[i], safePath(args[i+1])) == null, "duplicate option: " + args[i]);
        }
        for (String k : List.of("--config","--input","--output","--tool-source")) require(options.containsKey(k), "missing " + k);
        Path configPath = existing(options.get("--config"), false);
        Path input = existing(options.get("--input"), mode.equals("restore"));
        Path source = existing(options.get("--tool-source"), false);
        require(source.getFileName().toString().equals("CompilationNamespaceView.java"), "wrong tool-source filename");
        Config config = config(configPath);
        Path output = options.get("--output");
        existing(output.getParent(), true);
        require(!Files.exists(output, NOFOLLOW), "stale output already exists");
        List<Map<String,Object>> tool = toolFiles();
        List<Path> protectedPaths = new ArrayList<>(List.of(input, configPath, source));
        for (Map<String,Object> f : tool) protectedPaths.add(Path.of((String)f.get("path")));
        for (Path p : protectedPaths) require(!overlap(output,p), "output/input or tool overlap: " + p);
        Map<String,Object> provenance = map("mode",mode,"config",file(configPath),"toolSource",file(source),
            "toolAndDependencies",tool,"javaVersion",System.getProperty("java.version"),
            "javaVendor",System.getProperty("java.vendor"),"arguments",List.of(args),
            "sourceToBinaryAttestation","Source hash and actual loaded tool/dependency hashes recorded separately; reproduction script compiles this source.");
        String configHash = sha(configPath), sourceHash = sha(source);
        Path staging = Files.createTempDirectory(output.getParent(), ".namespace-view-stage-");
        boolean published = false;
        try {
            if (mode.equals("build-view")) buildView(config,input,staging,provenance);
            else restore(config,input,staging,provenance);
            require(configHash.equals(sha(configPath)) && sourceHash.equals(sha(source)), "config/source changed during run");
            for (Map<String,Object> f : tool) require(f.get("sha256").equals(sha(Path.of((String)f.get("path")))), "tool/dependency changed during run");
            List<Object> artifacts = new ArrayList<>();
            try (var paths = Files.walk(staging)) {
                for (Path p : paths.filter(Files::isRegularFile).sorted().toList())
                    artifacts.add(map("entry",relative(staging,p),"sha256",sha(p),"bytes",Files.size(p)));
            }
            write(staging.resolve("artifacts.json"),map("selfExcluded",true,"files",artifacts));
            require(!Files.exists(output, NOFOLLOW), "output appeared during run");
            // No fallback to a non-atomic move and no REPLACE_EXISTING.
            Files.move(staging,output,StandardCopyOption.ATOMIC_MOVE);
            published = true;
            System.out.println(json(map("status",mode.equals("build-view") ? "VIEW_BUILT" : "TYPE_NAMES_RESTORED",
                "output",output.toString(),"summarySha256",sha(output.resolve("summary.json")),
                "artifactInventorySha256",sha(output.resolve("artifacts.json")))));
        } finally { if (!published) deleteStaging(staging); }
    }
    static Config config(Path path) throws Exception {
        require(Files.size(path) <= 1024*1024, "config too large");
        Map<String,Object> root = object(new Json(Files.readString(path,StandardCharsets.UTF_8)).parse());
        keys(root,Set.of("schemaVersion","originalJarSha256","aliases","visibility","classEntries"),
            Set.of("schemaVersion","originalJarSha256","aliases"));
        require(Long.valueOf(1).equals(root.get("schemaVersion")), "unsupported schemaVersion");
        String jarSha = hashValue(root.get("originalJarSha256"));
        List<Alias> aliases = new ArrayList<>();
        Set<String> originals = new HashSet<>(), temporaries = new HashSet<>();
        for (Object v : array(root.get("aliases"))) {
            Map<String,Object> a = object(v);
            keys(a,Set.of("original","temporary","originalClassSha256"),Set.of("original","temporary","originalClassSha256"));
            String original = internal(string(a.get("original"))), temporary = internal(string(a.get("temporary")));
            require(originals.add(original), "duplicate original alias");
            require(temporaries.add(temporary), "duplicate temporary alias / mapping collision");
            require(!original.equals("module-info") && !temporary.equals("module-info"), "module-info cannot be an alias");
            aliases.add(new Alias(original,temporary,hashValue(a.get("originalClassSha256"))));
        }
        require(!aliases.isEmpty(), "aliases must not be empty");
        require(Collections.disjoint(originals,temporaries), "overlapping aliases / cycle / identity mapping");
        List<Visibility> visibility = new ArrayList<>(); Set<String> seenVisibility = new HashSet<>();
        if (root.containsKey("visibility")) for (Object v : array(root.get("visibility"))) {
            Map<String,Object> a = object(v);
            keys(a,Set.of("owner","name","descriptor","expectedOriginalClassSha256"),Set.of("owner","name","descriptor","expectedOriginalClassSha256"));
            String name = string(a.get("name"));
            require(!name.isEmpty() && name.chars().noneMatch(c -> ".;/[<>\\".indexOf(c)>=0 || c<32), "invalid visibility method name");
            String descriptor = string(a.get("descriptor")); methodDescriptor(descriptor);
            Visibility f = new Visibility(internal(string(a.get("owner"))),name,descriptor,hashValue(a.get("expectedOriginalClassSha256")));
            require(seenVisibility.add(f.key()), "duplicate visibility entry"); visibility.add(f);
        }
        SortedSet<String> selected = null;
        if (root.containsKey("classEntries")) {
            selected = new TreeSet<>();
            for (Object v : array(root.get("classEntries"))) {
                String s = string(v); zipPath(s,false); require(s.endsWith(".class"),"selected entry is not a class");
                require(selected.add(s),"duplicate selected class entry");
            }
            require(!selected.isEmpty(),"classEntries must not be empty");
            for (Alias a : aliases) require(selected.contains(a.original+".class"),"selected scope omits alias definition");
            for (Visibility f : visibility) require(selected.contains(f.owner+".class"),"selected scope omits visibility owner");
        }
        return new Config(jarSha,List.copyOf(aliases),List.copyOf(visibility),selected);
    }
    static void buildView(Config config,Path input,Path staging,Map<String,Object> provenance) throws Exception {
        String jarSha = sha(input); require(config.originalJarSha256.equals(jarSha),"original JAR SHA-256 mismatch");
        validateZipMetadata(input);
        Set<String> zipNames = new HashSet<>(), folded = new HashSet<>(), outputNames = new HashSet<>();
        Set<String> selectedSeen = new HashSet<>(), aliasesSeen = new HashSet<>(), flagsSeen = new HashSet<>();
        long classes=0, omittedClasses=0, omittedResources=0, bytes=0, changed=0, visits=0, flagCount=0;
        try (ZipFile zip = new ZipFile(input.toFile());
             ZipOutputStream out = new ZipOutputStream(Files.newOutputStream(staging.resolve("view.jar"),StandardOpenOption.CREATE_NEW));
             BufferedWriter audit = Files.newBufferedWriter(staging.resolve("audit.jsonl"),StandardCharsets.UTF_8,StandardOpenOption.CREATE_NEW)) {
            List<? extends ZipEntry> entries = Collections.list(zip.entries()).stream().sorted(Comparator.comparing(ZipEntry::getName)).toList();
            require(entries.size() <= 100000,"too many ZIP entries");
            // Inventory every physical entry before producing any view, including omitted resources.
            for (ZipEntry entry : entries) {
                String name = entry.getName(); zipPath(name,entry.isDirectory());
                require(zipNames.add(name),"duplicate ZIP entry: " + name);
                if(!entry.isDirectory() && name.endsWith(".class"))
                    require(folded.add(name.toLowerCase(Locale.ROOT)),"case-folding class ZIP collision: " + name);
            }
            for (Alias a : config.aliases) require(zipNames.contains(a.original+".class"),"missing original alias class: " + a.original);
            if(config.classEntries != null) for(String s : config.classEntries) require(zipNames.contains(s),"missing selected class entry: " + s);
            for (ZipEntry entry : entries) {
                String name = entry.getName();
                byte[] before;
                try(InputStream in=zip.getInputStream(entry)) { before=bounded(in,CLASS_BOUND); }
                bytes += before.length; require(bytes<=TOTAL_BOUND,"ZIP inflated byte bound exceeded");
                String beforeSha=sha(before);
                if(entry.isDirectory() || !name.endsWith(".class")) {
                    omittedResources++;
                    line(audit,map("inputEntry",name,"inputSha256",beforeSha,"inputBytes",before.length,"status","OMITTED_RESOURCE_OR_DIRECTORY"));
                    continue;
                }
                String owner=new ClassReader(before).getClassName(); String prefix=entryPrefix(name,owner);
                for(Alias a:config.aliases) {
                    require(!owner.equals(a.temporary),"temporary type already exists in original JAR: " + owner);
                    if(owner.equals(a.original)) {
                        require(a.originalClassSha256.equals(beforeSha),"original alias class SHA-256 mismatch: " + name);
                        aliasesSeen.add(a.original);
                    }
                }
                if(config.classEntries != null && !config.classEntries.contains(name)) {
                    omittedClasses++;
                    line(audit,map("inputEntry",name,"owner",owner,"inputSha256",beforeSha,"inputBytes",before.length,"status","OMITTED_OUTSIDE_EXPLICIT_CLASS_SCOPE"));
                    continue;
                }
                selectedSeen.add(name); ClassNode original=node(before); validateClass(original);
                List<Visibility> flags=new ArrayList<>();
                for(Visibility f:config.visibility) if(original.name.equals(f.owner)) {
                    require(f.expectedOriginalClassSha256.equals(beforeSha),"visibility owner SHA-256 mismatch");
                    validateVisibility(original,f); require(flagsSeen.add(f.key()),"visibility owner occurs more than once"); flags.add(f);
                }
                Types forward=new Types(config.mapping(false));
                byte[] after=transform(before,forward,flags,-1);
                ClassNode viewed=node(after); validateClass(viewed);
                String outputEntry=prefix+viewed.name+".class";
                require(outputNames.add(outputEntry.toLowerCase(Locale.ROOT)),"mapped output entry collision");
                // Rebuild with no pool reuse. Both sides are canonically serialized twice and must be stable.
                byte[] inverse=transform(after,new Types(config.mapping(true)),List.of(),0);
                byte[] undone=transform(inverse,new Types(Map.of()),flags,+1);
                byte[] canonicalOriginal=canonical(before), canonicalInverse=canonical(undone);
                require(Arrays.equals(canonicalOriginal,canonicalInverse),"forward/inverse canonical identity failed: " + name);
                List<Object> deltas=flagDeltas(original,viewed,config.mapping(true),flags);
                require(deltas.size()==flags.size(),"declared visibility flag delta missing");
                ZipEntry target=new ZipEntry(outputEntry); target.setTime(0L); out.putNextEntry(target); out.write(after); out.closeEntry();
                line(audit,map("inputEntry",name,"outputEntry",outputEntry,"inputSha256",beforeSha,"outputSha256",sha(after),
                    "inputBytes",before.length,"outputBytes",after.length,"canonicalInputSha256",sha(canonicalOriginal),
                    "canonicalInverseSha256",sha(canonicalInverse),"forwardInverseCanonicalIdentity",true,
                    "typeMapVisits",forward.visits,"flagChanges",deltas,"status","TRANSFORMED"));
                classes++; visits+=forward.visits; flagCount+=deltas.size(); if(!Arrays.equals(before,after))changed++;
            }
        }
        require(aliasesSeen.size()==config.aliases.size(),"missing alias definition");
        require(flagsSeen.size()==config.visibility.size(),"missing visibility method/owner");
        require(classes>0,"empty class view");
        require(config.classEntries==null || selectedSeen.equals(config.classEntries),"selected scope not fully transformed");
        require(jarSha.equals(sha(input)),"original JAR changed during run");
        write(staging.resolve("summary.json"),map("schema","compiler-namespace-view-report-v1","status","VIEW_BUILT",
            "provenance",provenance,"originalJar",file(input),"viewJarSha256",sha(staging.resolve("view.jar")),
            "auditSha256",sha(staging.resolve("audit.jsonl")),"scope",config.classEntries==null?"ALL_CLASS_ENTRIES":"EXPLICIT_CLASS_ENTRIES",
            "classEntries",classes,"omittedClassEntries",omittedClasses,"omittedResourcesAndDirectories",omittedResources,
            "allInputEntriesAudited",true,"byteChangedClasses",changed,"typeMapVisits",visits,"singleBitFlagChanges",flagCount,
            "allForwardInverseCanonicalIdentity",true,"classOnly",true,"resourcesOmitted",true,"otherClasspathJarsTouched",false,
            "byteNormalization","ClassReader -> ClassRemapper -> new ClassWriter(0), no original pool reuse; canonical identity uses stable deterministic ASM reserialization, not raw-byte equality.",
            "literalStringsChanged",false,"methodNamesChanged",false,"computeFrames",false,"targetClassesLoadedOrExecuted",false,
            "runtimeArtifact",false,"ordinarySourceOnlyMatchClaim",false));
    }
    static void restore(Config config,Path input,Path staging,Map<String,Object> provenance) throws Exception {
        List<Path> files=new ArrayList<>();
        try(var paths=Files.walk(input)) {
            for(Path p:paths.sorted().toList()) {
                noLinks(p); BasicFileAttributes a=Files.readAttributes(p,BasicFileAttributes.class,NOFOLLOW);
                require(a.isDirectory() || a.isRegularFile(),"nonregular generated input");
                if(a.isRegularFile()) { require(p.getFileName().toString().endsWith(".class"),"non-class generated input"); files.add(p); }
                require(files.size()<=100000,"too many generated classes");
            }
        }
        require(!files.isEmpty(),"no generated classes");
        Path classes=Files.createDirectory(staging.resolve("classes"));
        Set<String> entries=new HashSet<>(), inputs=new HashSet<>(); List<Map<String,Object>> inputFiles=new ArrayList<>();
        long bytes=0,visits=0,changed=0;
        try(BufferedWriter audit=Files.newBufferedWriter(staging.resolve("audit.jsonl"),StandardCharsets.UTF_8,StandardOpenOption.CREATE_NEW)) {
            for(Path p:files) {
                noLinks(p); byte[] raw=readClass(p); bytes+=raw.length; require(bytes<=TOTAL_BOUND,"generated byte bound exceeded");
                String inputEntry=relative(input,p); zipPath(inputEntry,false);
                ClassNode rawNode=node(raw); validateClass(rawNode);
                require(inputEntry.equals(rawNode.name+".class"),"generated path/internal-name mismatch");
                require(inputs.add(inputEntry.toLowerCase(Locale.ROOT)),"generated input case collision");
                Types inverse=new Types(config.mapping(true)); byte[] restored=transform(raw,inverse,List.of(),0);
                ClassNode restoredNode=node(restored); validateClass(restoredNode);
                Types remaining=new Types(config.mapping(true)); transform(restored,remaining,List.of(),0);
                require(remaining.visits==0,"temporary typed reference remains");
                byte[] again=transform(restored,new Types(config.mapping(false)),List.of(),0);
                byte[] canonicalRaw=canonical(raw), canonicalAgain=canonical(again);
                require(Arrays.equals(canonicalRaw,canonicalAgain),"inverse/forward generated canonical identity failed");
                require(flagDeltas(rawNode,restoredNode,config.mapping(false),List.of()).isEmpty(),"generated flags changed");
                String entry=restoredNode.name+".class"; zipPath(entry,false);
                require(entries.add(entry.toLowerCase(Locale.ROOT)),"restored entry collision");
                Path dest=classes.resolve(entry).normalize(); require(dest.startsWith(classes),"escaping generated output");
                Files.createDirectories(dest.getParent()); Files.write(dest,restored,StandardOpenOption.CREATE_NEW);
                String rawHash=sha(raw); inputFiles.add(map("path",p.toString(),"sha256",rawHash));
                line(audit,map("inputEntry",inputEntry,"outputEntry",entry,"inputSha256",rawHash,"outputSha256",sha(restored),
                    "inputBytes",raw.length,"outputBytes",restored.length,"inverseTypeMapVisits",inverse.visits,
                    "canonicalInputSha256",sha(canonicalRaw),"canonicalForwardSha256",sha(canonicalAgain),
                    "inverseForwardCanonicalIdentity",true,"flagChanges",List.of()));
                visits+=inverse.visits; if(!Arrays.equals(raw,restored))changed++;
            }
        }
        List<Path> afterFiles=new ArrayList<>();
        try(var paths=Files.walk(input)) { for(Path p:paths.sorted().toList()) { noLinks(p); if(Files.isRegularFile(p,NOFOLLOW))afterFiles.add(p); } }
        require(files.equals(afterFiles),"generated input inventory changed during run");
        for(Map<String,Object> f:inputFiles) require(f.get("sha256").equals(sha(Path.of((String)f.get("path")))),"generated input changed during run");
        write(staging.resolve("summary.json"),map("schema","compiler-namespace-view-report-v1","status","TYPE_NAMES_RESTORED",
            "provenance",provenance,"inputDirectory",input.toString(),"classEntries",files.size(),"inputFiles",inputFiles,
            "auditSha256",sha(staging.resolve("audit.jsonl")),"inverseTypeMapVisits",visits,"byteChangedClasses",changed,
            "allInverseForwardCanonicalIdentity",true,"originalJarRead",false,"originalClassBytesRead",false,
            "visibilityConfigApplied",false,"classSelectionConfigApplied",false,"methodNamesChanged",false,
            "flagsChanged",false,"codeOrFramesGrafted",false,"computeFrames",false,"literalStringsChanged",false,
            "targetClassesLoadedOrExecuted",false,"runtimeArtifact",false,"ordinarySourceOnlyMatchClaim",false,
            "byteNormalization","Deterministic ASM reserialization; only inverse type identity mapping is applied to generated input."));
    }
    static byte[] transform(byte[] input,Types mapping,List<Visibility> flags,int direction) {
        ClassWriter writer=new ClassWriter(0);
        ClassVisitor remap=new ClassRemapper(writer,mapping);
        ClassVisitor visitor=new ClassVisitor(API,remap) {
            String owner;
            @Override public void visit(int v,int a,String n,String s,String p,String[] i) { owner=n; super.visit(v,a,n,s,p,i); }
            @Override public MethodVisitor visitMethod(int a,String n,String d,String s,String[] e) {
                for(Visibility f:flags) if(owner.equals(f.owner) && n.equals(f.name) && d.equals(f.descriptor)) {
                    require(direction!=0,"invalid flag direction");
                    if(direction<0) { require((a&Opcodes.ACC_SYNTHETIC)!=0,"missing original synthetic bit"); a &= ~Opcodes.ACC_SYNTHETIC; }
                    else { require((a&Opcodes.ACC_SYNTHETIC)==0,"already synthetic inverse flag"); a |= Opcodes.ACC_SYNTHETIC; }
                }
                return super.visitMethod(a,n,d,s,e);
            }
        };
        new ClassReader(input).accept(visitor,0); return writer.toByteArray();
    }
    static byte[] canonical(byte[] bytes) {
        byte[] once=transform(bytes,new Types(Map.of()),List.of(),0);
        byte[] twice=transform(once,new Types(Map.of()),List.of(),0);
        require(Arrays.equals(once,twice),"non-stable ASM canonical serialization"); return once;
    }
    static ClassNode node(byte[] bytes) { ClassNode n=new ClassNode(API); new ClassReader(bytes).accept(n,0); return n; }
    static void validateVisibility(ClassNode n,Visibility f) {
        require((n.access&(Opcodes.ACC_INTERFACE|Opcodes.ACC_ANNOTATION))==0,"visibility owner must be a class");
        List<MethodNode> found=n.methods.stream().filter(m->m.name.equals(f.name)&&m.desc.equals(f.descriptor)).toList();
        require(found.size()==1,"visibility method missing or ambiguous"); MethodNode m=found.get(0);
        require((m.access&(Opcodes.ACC_PUBLIC|Opcodes.ACC_SYNTHETIC))==(Opcodes.ACC_PUBLIC|Opcodes.ACC_SYNTHETIC),"visibility method must be public synthetic");
        require((m.access&(Opcodes.ACC_BRIDGE|Opcodes.ACC_ABSTRACT|Opcodes.ACC_NATIVE|Opcodes.ACC_PRIVATE|Opcodes.ACC_PROTECTED))==0,"visibility bridge/abstract/native/nonpublic method forbidden");
        require(m.instructions!=null && m.instructions.size()>0,"visibility requires a real method body");
    }
    static void validateClass(ClassNode n) {
        internal(n.name); unknown(n.attrs);
        Set<String> fields=new HashSet<>(),methods=new HashSet<>();
        for(FieldNode f:n.fields) { descriptor(f.desc,false); require(fields.add(f.name+":"+f.desc),"field mapping collision / duplicate field"); unknown(f.attrs); }
        for(MethodNode m:n.methods) { methodDescriptor(m.desc); require(methods.add(m.name+m.desc),"method mapping collision / duplicate method"); unknown(m.attrs); }
        if(n.recordComponents!=null) for(RecordComponentNode r:n.recordComponents) { descriptor(r.descriptor,false); unknown(r.attrs); }
    }
    static void unknown(List<Attribute> attrs) { require(attrs==null || attrs.isEmpty(),"unknown class attribute cannot be safely type-remapped"); }
    static SortedMap<String,Integer> flagInventory(ClassNode n,Map<String,String> map) {
        Types t=new Types(map); SortedMap<String,Integer> flags=new TreeMap<>(); flags.put("class",n.access);
        for(FieldNode f:n.fields) flags.put("field:"+f.name+":"+t.mapDesc(f.desc),f.access);
        for(MethodNode m:n.methods) {
            String k="method:"+m.name+t.mapMethodDesc(m.desc); flags.put(k,m.access);
            if(m.parameters!=null) for(int i=0;i<m.parameters.size();i++) flags.put(k+":parameter:"+i,m.parameters.get(i).access);
        }
        for(InnerClassNode i:n.innerClasses) flags.put("inner:"+t.mapType(i.name),i.access);
        if(n.module!=null) {
            flags.put("module:"+n.module.name,n.module.access);
            if(n.module.requires!=null) n.module.requires.forEach(r->flags.put("requires:"+r.module,r.access));
            if(n.module.exports!=null) n.module.exports.forEach(e->flags.put("exports:"+e.packaze,e.access));
            if(n.module.opens!=null) n.module.opens.forEach(o->flags.put("opens:"+o.packaze,o.access));
        }
        return flags;
    }
    static List<Object> flagDeltas(ClassNode before,ClassNode after,Map<String,String> inverse,List<Visibility> allowed) {
        SortedMap<String,Integer> a=flagInventory(before,Map.of()),b=flagInventory(after,inverse);
        require(a.keySet().equals(b.keySet()),"member/flag inventory changed"); List<Object> changes=new ArrayList<>();
        for(String key:a.keySet()) if(!a.get(key).equals(b.get(key))) {
            boolean declared=allowed.stream().anyMatch(f->f.owner.equals(before.name)&&key.equals("method:"+f.name+f.descriptor));
            require(declared && (a.get(key)^b.get(key))==Opcodes.ACC_SYNTHETIC && (a.get(key)&Opcodes.ACC_SYNTHETIC)!=0,"undeclared flag change");
            changes.add(map("owner",before.name,"member",key,"before",a.get(key),"after",b.get(key),"xor",Opcodes.ACC_SYNTHETIC));
        }
        return changes;
    }
    static void methodDescriptor(String d) {
        require(d.startsWith("("),"invalid method descriptor"); int[] at={1}; int slots=0;
        while(at[0]<d.length() && d.charAt(at[0])!=')') {
            char kind=d.charAt(at[0]); parseType(d,at,false); slots+=kind=='J'||kind=='D'?2:1;
            require(slots<=255,"too many method parameter slots");
        }
        require(at[0]<d.length() && d.charAt(at[0]++)==')',"invalid method descriptor");
        parseType(d,at,true); require(at[0]==d.length(),"trailing method descriptor bytes");
    }
    static void descriptor(String d,boolean allowVoid) { int[] p={0}; parseType(d,p,allowVoid); require(p[0]==d.length(),"trailing descriptor bytes"); }
    static void parseType(String d,int[] p,boolean allowVoid) {
        require(p[0]<d.length(),"truncated descriptor"); char c=d.charAt(p[0]++);
        if("ZBCSIJFD".indexOf(c)>=0 || c=='V'&&allowVoid) return;
        if(c=='[') { int dims=1; while(p[0]<d.length()&&d.charAt(p[0])=='[') { p[0]++; dims++; } require(dims<=255,"too many array dimensions"); parseType(d,p,false); return; }
        require(c=='L',"invalid descriptor type"); int end=d.indexOf(';',p[0]); require(end>=0,"unterminated object descriptor");
        internal(d.substring(p[0],end)); p[0]=end+1;
    }
    static String internal(String s) {
        require(!s.isEmpty() && !s.startsWith("/") && !s.endsWith("/") && !s.contains("//"),"invalid internal type name");
        require(s.chars().noneMatch(c->".;[\\:".indexOf(c)>=0 || c<32 || c==127),"invalid internal type name");
        zipPath(s+".class",false); return s;
    }
    static String entryPrefix(String entry,String owner) {
        internal(owner); String suffix=owner+".class"; require(entry.endsWith(suffix),"class entry/internal-name mismatch");
        String prefix=entry.substring(0,entry.length()-suffix.length());
        require(prefix.isEmpty() || prefix.matches("META-INF/versions/[1-9][0-9]*/"),"noncanonical class entry path"); return prefix;
    }
    static void zipPath(String s,boolean directory) {
        require(!s.isEmpty() && !s.startsWith("/") && !s.contains("\\") && !s.contains(":"),"unsafe ZIP/class path");
        String body=directory&&s.endsWith("/")?s.substring(0,s.length()-1):s;
        for(String part:body.split("/",-1)) {
            require(!part.isEmpty() && !part.equals(".") && !part.equals("..") && !part.endsWith(".") && !part.endsWith(" "),"unsafe path component");
            require(part.chars().noneMatch(c->c<32 || "<>\"|?*".indexOf(c)>=0),"unsafe path character");
            String base=part.split("\\.",2)[0].toUpperCase(Locale.ROOT);
            require(!base.matches("CON|PRN|AUX|NUL|COM[1-9]|LPT[1-9]"),"reserved Windows path component");
        }
    }
    static Path safePath(String value) throws Exception {
        Path raw=Path.of(value); for(Path part:raw) require(!part.toString().equals(".."),"parent traversal in CLI path");
        Path p=raw.toAbsolutePath().normalize(); noLinks(p); return p;
    }
    static void noLinks(Path p) throws Exception {
        Path absolute=p.toAbsolutePath().normalize();
        for(Path a=absolute;a!=null;a=a.getParent()) if(Files.exists(a,NOFOLLOW)) {
            require(!Files.isSymbolicLink(a),"symlink path forbidden: "+a);
            require(a.toRealPath().equals(a),"redirected/junction path forbidden: "+a);
        }
    }
    static Path existing(Path p,boolean directory) throws Exception {
        require(p!=null,"missing path"); noLinks(p);
        require(directory?Files.isDirectory(p,NOFOLLOW):Files.isRegularFile(p,NOFOLLOW),"missing/wrong input path type: "+p); return p;
    }
    static boolean overlap(Path a,Path b) { return a.startsWith(b)||b.startsWith(a); }
    static String relative(Path root,Path p) { return root.relativize(p).toString().replace('\\','/'); }
    static byte[] bounded(InputStream in,int bound) throws IOException { byte[] b=in.readNBytes(bound+1); require(b.length<=bound,"entry byte bound exceeded"); return b; }
    static byte[] readClass(Path p) throws Exception { require(Files.size(p)<=CLASS_BOUND,"generated class too large"); try(InputStream in=Files.newInputStream(p)){return bounded(in,CLASS_BOUND);} }
    /** ZipFile hides Unix file modes. Inspect central metadata to reject archive symlink entries. */
    static void validateZipMetadata(Path p) throws Exception {
        try(RandomAccessFile f=new RandomAccessFile(p.toFile(),"r")) {
            long length=f.length(); require(length>=22,"truncated ZIP");
            int tailSize=(int)Math.min(length,65557); byte[] tail=new byte[tailSize];f.seek(length-tailSize);f.readFully(tail);
            int eocd=-1;
            for(int i=tail.length-22;i>=0;i--) if(u32(tail,i)==0x06054b50L && i+22+u16(tail,i+20)==tail.length) {eocd=i;break;}
            require(eocd>=0,"missing ZIP end record or trailing data");
            require(u16(tail,eocd+4)==0 && u16(tail,eocd+6)==0,"multi-disk ZIP not supported");
            int count=u16(tail,eocd+10); long centralSize=u32(tail,eocd+12),offset=u32(tail,eocd+16);
            require(count!=65535 && centralSize!=0xffffffffL && offset!=0xffffffffL,"ZIP64 not supported");
            require(u16(tail,eocd+8)==count,"inconsistent ZIP entry count");
            require(offset+centralSize==length-tailSize+eocd,"noncanonical ZIP central directory bounds");
            f.seek(offset);
            for(int i=0;i<count;i++) {
                byte[] h=new byte[46];f.readFully(h);require(u32(h,0)==0x02014b50L,"invalid ZIP central record");
                require((u16(h,8)&1)==0,"encrypted ZIP entry forbidden");
                int unixMode=(int)(u32(h,38)>>>16);
                require((unixMode&0170000)!=0120000,"symlink ZIP entry forbidden");
                long next=f.getFilePointer()+u16(h,28)+u16(h,30)+u16(h,32);
                require(next<=offset+centralSize,"ZIP metadata bounds exceeded");f.seek(next);
            }
            require(f.getFilePointer()==offset+centralSize,"ZIP central count/size mismatch");
        }
    }
    static int u16(byte[] b,int p) { return (b[p]&255)|((b[p+1]&255)<<8); }
    static long u32(byte[] b,int p) { return (u16(b,p)&65535L)|((long)u16(b,p+2)<<16); }
    static void deleteStaging(Path root) throws IOException {
        if(!Files.exists(root,NOFOLLOW))return;
        Files.walkFileTree(root,new SimpleFileVisitor<>() {
            @Override public FileVisitResult visitFile(Path p,BasicFileAttributes a) throws IOException { Files.delete(p); return FileVisitResult.CONTINUE; }
            @Override public FileVisitResult postVisitDirectory(Path p,IOException e) throws IOException { if(e!=null)throw e; Files.delete(p); return FileVisitResult.CONTINUE; }
        });
    }
    static List<Map<String,Object>> toolFiles() throws Exception {
        List<Map<String,Object>> files=new ArrayList<>(); Set<Path> seen=new HashSet<>();
        for(Class<?> c:List.of(CompilationNamespaceView.class,ClassReader.class,ClassRemapper.class,ClassNode.class)) {
            URI uri=c.getProtectionDomain().getCodeSource().getLocation().toURI(); Path p=Path.of(uri).toAbsolutePath().normalize(); noLinks(p);
            if(Files.isDirectory(p)) {
                require(c==CompilationNamespaceView.class,"ASM dependencies must be JAR files");
                try(var children=Files.list(p)) {
                    for(Path f:children.filter(f->f.getFileName().toString().matches("CompilationNamespaceView(?:\\$.*)?\\.class")).sorted().toList()) {
                        existing(f,false); if(seen.add(f))files.add(file(f));
                    }
                }
            } else { existing(p,false); if(seen.add(p))files.add(file(p)); }
        }
        require(!files.isEmpty(),"tool provenance missing"); return files;
    }
    static Map<String,Object> file(Path p) throws Exception { return map("path",p.toString(),"sha256",sha(p),"bytes",Files.size(p)); }
    static String sha(Path p) throws Exception {
        MessageDigest md=MessageDigest.getInstance("SHA-256"); try(InputStream in=Files.newInputStream(p)) {
            byte[] b=new byte[65536]; int n; while((n=in.read(b))!=-1)md.update(b,0,n);
        } return HexFormat.of().formatHex(md.digest());
    }
    static String sha(byte[] b) throws Exception { return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(b)); }
    static String hashValue(Object v) { String s=string(v); require(s.matches("[0-9a-f]{64}"),"SHA-256 must be 64 lowercase hex characters"); return s; }
    static String string(Object v) { require(v instanceof String,"expected JSON string"); return (String)v; }
    @SuppressWarnings("unchecked") static Map<String,Object> object(Object v) { require(v instanceof Map,"expected JSON object"); return (Map<String,Object>)v; }
    @SuppressWarnings("unchecked") static List<Object> array(Object v) { require(v instanceof List,"expected JSON array"); return (List<Object>)v; }
    static void keys(Map<String,Object> m,Set<String> allowed,Set<String> required) { require(allowed.containsAll(m.keySet())&&m.keySet().containsAll(required),"unknown or missing config keys"); }
    static void require(boolean ok,String message) { if(!ok)throw new IllegalArgumentException(message); }
    static Map<String,Object> map(Object... fields) {
        Map<String,Object> result=new LinkedHashMap<>(); for(int i=0;i<fields.length;i+=2) {
            String key=(String)fields[i]; require(!result.containsKey(key),"duplicate report key"); result.put(key,fields[i+1]);
        } return result;
    }
    static void write(Path p,Object o) throws IOException { Files.writeString(p,json(o)+"\n",StandardCharsets.UTF_8,StandardOpenOption.CREATE_NEW); }
    static void line(Writer w,Object o) throws IOException { w.write(json(o)); w.write('\n'); }
    static String json(Object o) {
        if(o==null)return "null"; if(o instanceof Number||o instanceof Boolean)return o.toString();
        if(o instanceof String s) {
            StringBuilder b=new StringBuilder("\""); for(char c:s.toCharArray()) switch(c) {
                case '\\'->b.append("\\\\"); case '"'->b.append("\\\""); case '\n'->b.append("\\n"); case '\r'->b.append("\\r"); case '\t'->b.append("\\t");
                default->{if(c<32)b.append(String.format("\\u%04x",(int)c));else b.append(c);}
            } return b.append('"').toString();
        }
        if(o instanceof Map<?,?> m) { List<String> a=new ArrayList<>(); m.forEach((k,v)->a.add(json(k.toString())+":"+json(v))); return "{"+String.join(",",a)+"}"; }
        if(o instanceof Collection<?> c) { List<String> a=new ArrayList<>(); c.forEach(v->a.add(json(v))); return "["+String.join(",",a)+"]"; }
        throw new IllegalArgumentException("unsupported report value");
    }
    /** Small strict JSON parser: duplicate keys, trailing bytes and non-integer numbers fail closed. */
    static final class Json {
        final String text; int p,depth;
        Json(String text) { this.text=text; }
        Object parse() { Object v=value(); ws(); require(p==text.length(),"trailing JSON bytes"); return v; }
        void ws() { while(p<text.length()&&" \t\r\n".indexOf(text.charAt(p))>=0)p++; }
        char take() { require(p<text.length(),"truncated JSON"); return text.charAt(p++); }
        Object value() {
            ws(); require(++depth<=64,"JSON nesting bound"); char c=take(); Object v;
            if(c=='{') {
                Map<String,Object> m=new LinkedHashMap<>(); ws();
                if(p<text.length()&&text.charAt(p)=='}')p++;
                else while(true) {
                    ws(); require(take()=='"',"JSON object key expected"); String k=str(); ws(); require(take()==':',"JSON colon expected");
                    require(!m.containsKey(k),"duplicate JSON key: "+k); m.put(k,value()); ws(); char next=take(); if(next=='}')break; require(next==',',"JSON comma expected");
                } v=m;
            } else if(c=='[') {
                List<Object> a=new ArrayList<>(); ws(); if(p<text.length()&&text.charAt(p)==']')p++;
                else while(true) { a.add(value()); ws(); char next=take(); if(next==']')break; require(next==',',"JSON comma expected"); } v=a;
            } else if(c=='"') v=str();
            else if(c=='t') { literal("rue"); v=true; } else if(c=='f') { literal("alse"); v=false; } else if(c=='n') { literal("ull"); v=null; }
            else {
                int start=p-1; require(c=='-' || c>='0'&&c<='9',"invalid JSON value");
                while(p<text.length()&&Character.isDigit(text.charAt(p)))p++;
                String n=text.substring(start,p); require(n.matches("-?(0|[1-9][0-9]*)"),"invalid JSON integer"); v=Long.parseLong(n);
            }
            depth--; return v;
        }
        void literal(String suffix) { require(text.startsWith(suffix,p),"invalid JSON literal"); p+=suffix.length(); }
        String str() {
            StringBuilder b=new StringBuilder();
            while(true) { char c=take(); if(c=='"')return b.toString(); require(c>=32,"unescaped JSON control character");
                if(c!='\\')b.append(c);
                else { char e=take(); switch(e) {
                    case '"','\\','/'->b.append(e); case 'b'->b.append('\b'); case 'f'->b.append('\f'); case 'n'->b.append('\n'); case 'r'->b.append('\r'); case 't'->b.append('\t');
                    case 'u'->{require(p+4<=text.length(),"truncated Unicode escape"); String h=text.substring(p,p+4); require(h.matches("[0-9a-fA-F]{4}"),"invalid Unicode escape"); b.append((char)Integer.parseInt(h,16));p+=4;}
                    default->throw new IllegalArgumentException("invalid JSON escape");
                }}
            }
        }
    }
}
