import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.zip.*;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;

/** Offline assertions over class bytes; never loads any fixture or original class. */
public final class NamespaceViewTest {
    static Path root, source, fixtures, jar, config;
    static int passed;
    static final List<Object> tests=new ArrayList<>();
    static final String A="fixture/Alpha", B="fixture/Beta", M="fixture/Mark";
    static final String TA="compiler/view/RenamedAlpha", TB="compiler/view/RenamedBeta", TM="compiler/view/RenamedMark";
    static Map<String,byte[]> originals;
    public static void main(String[] args) throws Exception {
        root=Path.of(args[0]); source=Path.of(args[1]); fixtures=Path.of(args[2]); Files.createDirectory(root);
        originals=new TreeMap<>();
        try(var paths=Files.walk(fixtures)) { for(Path p:paths.filter(Files::isRegularFile).toList()) originals.put(fixtures.relativize(p).toString().replace('\\','/'),Files.readAllBytes(p)); }
        ClassNode alpha=CompilationNamespaceView.node(originals.get(A+".class"));
        alpha.methods.stream().filter(m->m.name.equals("exposed")).forEach(m->m.access|=Opcodes.ACC_SYNTHETIC);
        // Exercise CONSTANT_Dynamic, bootstrap Type and Handle arguments in addition to javac's lambda handles.
        MethodNode condy=new MethodNode(Opcodes.ACC_PUBLIC|Opcodes.ACC_STATIC,"condy","()Ljava/lang/Class;",null,null);
        condy.visitCode();
        condy.visitLdcInsn(new ConstantDynamic("type","Ljava/lang/Class;",
            new Handle(Opcodes.H_INVOKESTATIC,A,"bootstrap",
                "(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Class;Ljava/lang/invoke/MethodHandle;Ljava/lang/String;)Ljava/lang/Object;",false),
            Type.getObjectType(A),new Handle(Opcodes.H_INVOKESTATIC,A,"factory","(L"+B+";)L"+A+";",false),"fixture/Alpha"));
        condy.visitInsn(Opcodes.ARETURN); condy.visitMaxs(1,0); condy.visitEnd(); alpha.methods.add(condy);
        ClassWriter aw=new ClassWriter(0); alpha.accept(aw); originals.put(A+".class",aw.toByteArray());
        // Unrelated original string-only data are deliberately included in the ZIP audit.
        originals.put("assets/fixture.txt","fixture/Alpha\n".getBytes(StandardCharsets.UTF_8));
        originals.put("assets/LICENSE.txt",new byte[]{1});originals.put("assets/license.txt",new byte[]{2});
        jar=root.resolve("fixture.jar"); zip(jar,originals);
        Map<String,Object> spec=base(); config=saveConfig("valid",spec);
        Path view=root.resolve("view"); invoke("build-view",config,jar,view);
        check("multi-alias-view-and-every-entry-audit",Files.readAllLines(view.resolve("audit.jsonl")).size()==originals.size());
        Map<String,byte[]> viewed=unzip(view.resolve("view.jar"));
        check("class-only-resources-omitted",viewed.size()==originals.size()-3 && !viewed.containsKey("assets/fixture.txt"));
        check("case-variant-resources-audited-and-omitted",summary(view).get("omittedResourcesAndDirectories").equals(3L));
        ClassNode n=CompilationNamespaceView.node(viewed.get(TA+".class"));
        check("multiple-definition-identities",n.name.equals(TA)&&viewed.containsKey(TB+".class")&&viewed.containsKey(TM+".class"));
        check("arrays-and-generic-signatures",n.fields.stream().anyMatch(f->f.desc.equals("[[L"+TB+";"))&&n.signature.contains(TB)&&n.fields.stream().anyMatch(f->f.signature!=null&&f.signature.contains(TB)));
        check("overloaded-methods-unchanged",n.methods.stream().filter(m->m.name.equals("overload")).count()==3 && n.methods.stream().anyMatch(m->m.name.equals("overload")&&m.desc.equals("(L"+TB+";)L"+TA+";")));
        check("string-constant-values-unchanged",n.fields.stream().anyMatch(f->"fixture/Alpha".equals(f.value))&&n.fields.stream().anyMatch(f->"Lfixture/Beta;".equals(f.value)));
        AnnotationNode annotation=n.visibleAnnotations.get(0);
        check("annotation-type-values-and-literal",annotation.desc.equals("L"+TM+";")&&annotation.values.contains("fixture/Alpha")&&annotation.values.contains(Type.getObjectType(TB)));
        List<Type> annotationTypes=(List<Type>)annotation.values.get(annotation.values.indexOf("types")+1);
        check("annotation-array-types",annotationTypes.equals(List.of(Type.getObjectType(TA),Type.getType("[L"+TB+";"))));
        boolean lambda=false,constantDynamic=false;
        for(MethodNode method:n.methods) for(AbstractInsnNode ins:method.instructions) {
            if(ins instanceof InvokeDynamicInsnNode d) for(Object v:d.bsmArgs) if(v instanceof Handle h&&h.getOwner().equals(TA)&&h.getDesc().equals("(L"+TB+";)L"+TA+";"))lambda=true;
            if(ins instanceof LdcInsnNode l&&l.cst instanceof ConstantDynamic d) constantDynamic=
                d.getBootstrapMethodArgument(0).equals(Type.getObjectType(TA))&&
                ((Handle)d.getBootstrapMethodArgument(1)).getOwner().equals(TA)&&d.getBootstrapMethodArgument(2).equals("fixture/Alpha");
        }
        check("lambda-bootstrap-handles",lambda); check("constant-dynamic-handles-types-strings",constantDynamic);
        MethodNode exposed=n.methods.stream().filter(m->m.name.equals("exposed")).findFirst().orElseThrow();
        check("only-declared-synthetic-bit-cleared",exposed.access==Opcodes.ACC_PUBLIC && summary(view).get("singleBitFlagChanges").equals(1L));
        Path raw=root.resolve("generated"); Files.createDirectory(raw);
        // This independent inverse test has its own generated class flags, including SYNTHETIC.
        for(var e:viewed.entrySet()) { ClassNode v=CompilationNamespaceView.node(e.getValue()); if(v.name.equals(TA))v.methods.stream().filter(m->m.name.equals("exposed")).forEach(m->m.access|=Opcodes.ACC_SYNTHETIC); ClassWriter w=new ClassWriter(0);v.accept(w); Path p=raw.resolve(e.getKey()); Files.createDirectories(p.getParent());Files.write(p,w.toByteArray()); }
        Path restored=root.resolve("restored"); invoke("restore",config,raw,restored);
        check("restore-all-generated-classes",((Long)summary(restored).get("classEntries")).intValue()==viewed.size());
        ClassNode r=CompilationNamespaceView.node(Files.readAllBytes(restored.resolve("classes/"+A+".class")));
        check("restore-preserves-generated-synthetic-flag",r.methods.stream().filter(m->m.name.equals("exposed")).findFirst().orElseThrow().access==(Opcodes.ACC_PUBLIC|Opcodes.ACC_SYNTHETIC));
        check("restore-no-original-or-visibility-data",Boolean.FALSE.equals(summary(restored).get("originalJarRead"))&&Boolean.FALSE.equals(summary(restored).get("visibilityConfigApplied")));
        // Original JAR is made unavailable: restoration must still succeed using the explicit map alone.
        Path hidden=jar.resolveSibling("fixture-unavailable.jar"); Files.move(jar,hidden);
        try { invoke("restore",config,raw,root.resolve("restore-without-original")); check("restore-original-unavailable",true); }
        finally { Files.move(hidden,jar); }
        Map<String,Object> noFlags=base(); noFlags.remove("visibility");
        Path noFlagView=root.resolve("no-visibility"); invoke("build-view",saveConfig("no-visibility",noFlags),jar,noFlagView);
        check("visibility-optional",summary(noFlagView).get("singleBitFlagChanges").equals(0L));
        Map<String,Object> subset=base();subset.put("classEntries",List.of(A+".class",B+".class",M+".class"));
        Path subsetOut=root.resolve("subset");invoke("build-view",saveConfig("subset",subset),jar,subsetOut);
        check("bounded-view-explicit-omissions",summary(subsetOut).get("scope").equals("EXPLICIT_CLASS_ENTRIES")&&summary(subsetOut).get("omittedClassEntries").equals(1L));
        negativeConfig("duplicate-original",s->{aliases(s).add(aliases(s).get(0));},"duplicate original");
        negativeConfig("duplicate-temporary",s->{alias(s,1).put("temporary",TA);},"duplicate temporary");
        negativeConfig("overlap-cycle",s->{alias(s,0).put("temporary",B);alias(s,1).put("temporary",A);},"overlapping aliases");
        negativeConfig("identity-alias",s->{alias(s,0).put("temporary",A);},"overlapping aliases");
        negativeConfig("temporary-existing-class",s->{alias(s,0).put("temporary",A+"$Nested");},"temporary type already exists");
        negativeConfig("missing-original",s->{alias(s,0).put("original","missing/Type");},"missing original alias");
        negativeConfig("bad-jar-hash",s->{s.put("originalJarSha256","0".repeat(64));},"original JAR SHA");
        negativeConfig("bad-class-hash",s->{alias(s,0).put("originalClassSha256","0".repeat(64));},"original alias class SHA");
        negativeConfig("bad-visibility-hash",s->{visibility(s).put("expectedOriginalClassSha256","0".repeat(64));},"visibility owner SHA");
        negativeConfig("duplicate-visibility",s->{((List<Object>)s.get("visibility")).add(visibility(s));},"duplicate visibility");
        negativeConfig("invalid-descriptor-void-parameter",s->{visibility(s).put("descriptor","(V)V");},"invalid descriptor type");
        negativeConfig("invalid-descriptor-trailing",s->{visibility(s).put("descriptor","()Vjunk");},"trailing method descriptor");
        negativeConfig("invalid-descriptor-array-void",s->{visibility(s).put("descriptor","([V)V");},"invalid descriptor type");
        negativeConfig("invalid-descriptor-truncated",s->{visibility(s).put("descriptor","(Lfixture/Alpha)V");},"unterminated object");
        negativeConfig("invalid-descriptor-slot-limit",s->{visibility(s).put("descriptor","("+"J".repeat(128)+")V");},"parameter slots");
        negativeConfig("visibility-missing-method",s->{visibility(s).put("name","absent");},"visibility method missing");
        negativeConfig("visibility-non-synthetic-overload",s->{visibility(s).put("name","overload");},"public synthetic");
        negativeConfig("unknown-root-key",s->{s.put("renameMethods",true);},"unknown or missing config keys");
        negativeConfig("unknown-alias-key",s->{alias(s,0).put("packagePrefix",true);},"unknown or missing config keys");
        negativeConfig("empty-aliases",s->{s.put("aliases",List.of());},"aliases must not be empty");
        negativeConfig("unsafe-type",s->{alias(s,0).put("temporary","../outside");},"invalid internal type");
        negativeConfig("selected-missing-definition",s->{s.put("classEntries",List.of(B+".class"));},"scope omits alias");
        negativeConfig("selected-duplicate",s->{s.put("classEntries",List.of(A+".class",A+".class"));},"duplicate selected");
        String valid=Files.readString(config);
        reject("duplicate-json-key",writeText("duplicate-key.json",valid.replace("\"schemaVersion\":1","\"schemaVersion\":1,\"schemaVersion\":1")),jar,"duplicate JSON key");
        reject("trailing-json",writeText("trailing.json",valid+" true"),jar,"trailing JSON bytes");
        reject("stale-existing-output",config,jar,view,"stale output");
        reject("input-output-overlap",config,raw,raw.resolve("output"),"overlap");
        reject("parent-traversal-output",config,jar,root.resolve("other/../escape"),"parent traversal");
        cli("unknown-mode",new String[]{"unknown","--config",config.toString(),"--input",jar.toString(),"--output",root.resolve("cli-unknown").toString(),"--tool-source",source.toString()},"unknown mode");
        cli("unknown-option",new String[]{"build-view","--bogus",config.toString(),"--input",jar.toString(),"--output",root.resolve("cli-option").toString(),"--tool-source",source.toString()},"unknown option");
        cli("duplicate-option",new String[]{"build-view","--config",config.toString(),"--config",jar.toString(),"--output",root.resolve("cli-duplicate").toString(),"--tool-source",source.toString()},"duplicate option");
        cli("missing-cli-arguments",new String[]{"restore"},"usage:");
        mutatedVisibility("bridge",Opcodes.ACC_PUBLIC|Opcodes.ACC_SYNTHETIC|Opcodes.ACC_BRIDGE,false,"bridge/abstract/native");
        mutatedVisibility("private",Opcodes.ACC_PRIVATE|Opcodes.ACC_SYNTHETIC,false,"public synthetic");
        mutatedVisibility("abstract",Opcodes.ACC_PUBLIC|Opcodes.ACC_SYNTHETIC|Opcodes.ACC_ABSTRACT,false,"bridge/abstract/native");
        mutatedVisibility("native",Opcodes.ACC_PUBLIC|Opcodes.ACC_SYNTHETIC|Opcodes.ACC_NATIVE,false,"bridge/abstract/native");
        mutatedVisibility("interface",Opcodes.ACC_PUBLIC|Opcodes.ACC_SYNTHETIC,true,"owner must be a class");
        // A dangling temporary reference would destroy bijection even though no such class definition exists.
        Map<String,byte[]> collision=new TreeMap<>(originals); ClassNode c=CompilationNamespaceView.node(collision.get(B+".class"));
        c.fields.add(new FieldNode(Opcodes.ACC_PUBLIC,"conflict","L"+TA+";",null,null)); ClassWriter cw=new ClassWriter(0);c.accept(cw);collision.put(B+".class",cw.toByteArray());
        Path collisionJar=root.resolve("reference-collision.jar");zip(collisionJar,collision); Map<String,Object> cs=baseFor(collisionJar,collision);reject("typed-reference-collision",saveConfig("reference-collision",cs),collisionJar,"canonical identity failed");
        Map<String,byte[]> memberCollision=new TreeMap<>(originals); ClassNode mc=CompilationNamespaceView.node(memberCollision.get(B+".class"));
        mc.fields.add(new FieldNode(Opcodes.ACC_PUBLIC,"same","L"+A+";",null,null));mc.fields.add(new FieldNode(Opcodes.ACC_PUBLIC,"same","L"+TA+";",null,null));ClassWriter mw=new ClassWriter(0);mc.accept(mw);memberCollision.put(B+".class",mw.toByteArray());
        Path memberJar=root.resolve("member-collision.jar");zip(memberJar,memberCollision);reject("mapped-member-collision",saveConfig("member-collision",baseFor(memberJar,memberCollision)),memberJar,"field mapping collision");
        Path malformed=root.resolve("malformed");Files.createDirectory(malformed);Files.write(malformed.resolve("bad.class"),new byte[]{1,2,3});rejectRestore("malformed-generated",config,malformed,null);
        Path nonclass=root.resolve("nonclass");Files.createDirectory(nonclass);Files.writeString(nonclass.resolve("readme.txt"),"x");rejectRestore("nonclass-generated",config,nonclass,"non-class generated");
        Path wrongPath=root.resolve("wrong-path");Files.createDirectory(wrongPath);Files.write(wrongPath.resolve("Wrong.class"),originals.get(A+".class"));rejectRestore("wrong-generated-path",config,wrongPath,"path/internal-name mismatch");
        Path ambiguous=root.resolve("ambiguous-generated");Files.createDirectory(ambiguous);ClassNode ar=CompilationNamespaceView.node(viewed.get(TB+".class"));ar.fields.add(new FieldNode(Opcodes.ACC_PUBLIC,"unmappedOriginal","L"+A+";",null,null));ClassWriter arw=new ClassWriter(0);ar.accept(arw);Path ap=ambiguous.resolve(TB+".class");Files.createDirectories(ap.getParent());Files.write(ap,arw.toByteArray());rejectRestore("generated-inverse-collision",config,ambiguous,"canonical identity failed");
        // Windows junction creation needs no symlink privilege. Unix uses symbolic links.
        Path link=root.resolve("input-link");String platform=System.getProperty("os.name").toLowerCase(Locale.ROOT);
        if(platform.contains("win")) {
            Process process=new ProcessBuilder("cmd.exe","/c","mklink","/J",link.toString(),raw.toString()).redirectErrorStream(true).start();String log=new String(process.getInputStream().readAllBytes(),StandardCharsets.UTF_8);int exit=process.waitFor();
            if(exit!=0)throw new AssertionError("junction test unavailable: "+log);
        } else Files.createSymbolicLink(link,raw);
        try { rejectRestore("junction-or-symlink-input",config,link,"path forbidden"); } finally { Files.delete(link); }
        Path outputLink=root.resolve("output-link");if(platform.contains("win")) { Process p=new ProcessBuilder("cmd.exe","/c","mklink","/J",outputLink.toString(),root.toString()).redirectErrorStream(true).start();p.getInputStream().readAllBytes();if(p.waitFor()!=0)throw new AssertionError("output junction creation failed"); } else Files.createSymbolicLink(outputLink,root);
        try { reject("junction-or-symlink-output-parent",config,jar,outputLink.resolve("escaped"),"path forbidden"); } finally { Files.delete(outputLink); }
        Map<String,byte[]> unsafeEntries=new TreeMap<>(originals);unsafeEntries.put("../escape.txt",new byte[]{0});
        Path unsafeJar=root.resolve("unsafe.zip");zip(unsafeJar,unsafeEntries);reject("zip-traversal",saveConfig("zip-traversal",baseFor(unsafeJar,unsafeEntries)),unsafeJar,"unsafe path component");
        Map<String,byte[]> duplicateEntries=new TreeMap<>(originals);duplicateEntries.put("assets/one.txt",new byte[]{0});duplicateEntries.put("assets/two.txt",new byte[]{1});
        Path duplicateJar=root.resolve("duplicate.zip");zip(duplicateJar,duplicateEntries);byte[] duplicateBytes=Files.readAllBytes(duplicateJar);
        byte[] from="assets/two.txt".getBytes(StandardCharsets.UTF_8),to="assets/one.txt".getBytes(StandardCharsets.UTF_8);
        for(int i=0;i<=duplicateBytes.length-from.length;i++) {boolean same=true;for(int j=0;j<from.length;j++)if(duplicateBytes[i+j]!=from[j])same=false;if(same)System.arraycopy(to,0,duplicateBytes,i,to.length);}
        Files.write(duplicateJar,duplicateBytes);reject("duplicate-zip-entry",saveConfig("duplicate-zip",baseFor(duplicateJar,duplicateEntries)),duplicateJar,"duplicate ZIP entry");
        // Mark the resource's central-directory Unix mode as symlink without extracting it.
        Path symlinkZip=root.resolve("symlink.zip");zip(symlinkZip,originals);byte[] symlinkBytes=Files.readAllBytes(symlinkZip);
        byte[] resource="assets/fixture.txt".getBytes(StandardCharsets.UTF_8);boolean marked=false;
        for(int i=0;i+46+resource.length<=symlinkBytes.length;i++) if(CompilationNamespaceView.u32(symlinkBytes,i)==0x02014b50L&&CompilationNamespaceView.u16(symlinkBytes,i+28)==resource.length) {
            boolean same=true;for(int j=0;j<resource.length;j++)if(symlinkBytes[i+46+j]!=resource[j])same=false;
            if(same){symlinkBytes[i+5]=3;int mode=0120777;symlinkBytes[i+40]=(byte)mode;symlinkBytes[i+41]=(byte)(mode>>>8);marked=true;}
        }
        if(!marked)throw new AssertionError("symlink ZIP fixture construction failed");Files.write(symlinkZip,symlinkBytes);
        reject("zip-symlink-entry",saveConfig("zip-symlink",baseFor(symlinkZip,originals)),symlinkZip,"symlink ZIP entry");
        Map<String,byte[]> caseClasses=new TreeMap<>(originals);caseClasses.put("fixture/alpha.class",originals.get(A+".class"));Path caseJar=root.resolve("case-class.zip");zip(caseJar,caseClasses);
        reject("class-case-collision",saveConfig("class-case-collision",baseFor(caseJar,caseClasses)),caseJar,"case-folding class ZIP collision");
        try(var paths=Files.list(root)) { check("no-failed-final-or-staging-output",paths.noneMatch(p->p.getFileName().toString().startsWith(".namespace-view-stage-"))); }
        CompilationNamespaceView.write(root.resolve("test-results.json"),CompilationNamespaceView.map("status","PASS","passed",passed,"skipped",0,"targetClassesLoadedOrExecuted",false,"tests",tests));
        System.out.println("PASS "+passed+" assertions; target classes loaded/executed=false");
    }
    static void check(String name,boolean condition) { if(!condition)throw new AssertionError(name);passed++;tests.add(CompilationNamespaceView.map("name",name,"status","PASS")); }
    static void invoke(String mode,Path cfg,Path input,Path out) throws Exception { CompilationNamespaceView.run(new String[]{mode,"--config",cfg.toString(),"--input",input.toString(),"--output",out.toString(),"--tool-source",source.toString()}); }
    static void reject(String name,Path cfg,Path input,String expected) throws Exception { reject(name,cfg,input,root.resolve("rejected-"+name),expected); }
    static void reject(String name,Path cfg,Path input,Path out,String expected) throws Exception {
        boolean exists=Files.exists(out);try { invoke(input.equals(root.resolve("generated"))?"restore":"build-view",cfg,input,out);throw new AssertionError("accepted "+name); }
        catch(IllegalArgumentException|IOException e) { if(expected!=null&&!String.valueOf(e.getMessage()).contains(expected))throw new AssertionError(name+": "+e,e);check(name,true); }
        check(name+"-no-new-output",exists||!Files.exists(out));
    }
    static void rejectRestore(String name,Path cfg,Path in,String expected) throws Exception {
        Path out=root.resolve("rejected-"+name);try {invoke("restore",cfg,in,out);throw new AssertionError("accepted "+name);}
        catch(Exception e) {if(expected!=null&&!String.valueOf(e.getMessage()).contains(expected))throw new AssertionError(name+": "+e,e);check(name,true);}
        check(name+"-no-new-output",!Files.exists(out));
    }
    static void cli(String name,String[] args,String message) throws Exception {
        List<String> cmd=new ArrayList<>(List.of(Path.of(System.getProperty("java.home"),"bin","java").toString(),"-Xmx256m","-cp",System.getProperty("java.class.path"),"CompilationNamespaceView"));cmd.addAll(List.of(args));
        Process p=new ProcessBuilder(cmd).redirectErrorStream(true).start();String text=new String(p.getInputStream().readAllBytes(),StandardCharsets.UTF_8);int exit=p.waitFor();
        check("cli-"+name,exit==2&&text.contains(message));
    }
    static Map<String,Object> base() throws Exception {return baseFor(jar,originals);}
    static Map<String,Object> baseFor(Path jar,Map<String,byte[]> entries) throws Exception {
        return CompilationNamespaceView.map("schemaVersion",1L,"originalJarSha256",CompilationNamespaceView.sha(jar),"aliases",new ArrayList<>(List.of(
            CompilationNamespaceView.map("original",A,"temporary",TA,"originalClassSha256",CompilationNamespaceView.sha(entries.get(A+".class"))),
            CompilationNamespaceView.map("original",B,"temporary",TB,"originalClassSha256",CompilationNamespaceView.sha(entries.get(B+".class"))),
            CompilationNamespaceView.map("original",M,"temporary",TM,"originalClassSha256",CompilationNamespaceView.sha(entries.get(M+".class"))))),
            "visibility",new ArrayList<>(List.of(CompilationNamespaceView.map("owner",A,"name","exposed","descriptor","(L"+A+";)L"+B+";","expectedOriginalClassSha256",CompilationNamespaceView.sha(entries.get(A+".class"))))));
    }
    static List<Object> aliases(Map<String,Object> s){return (List<Object>)s.get("aliases");}
    static Map<String,Object> alias(Map<String,Object> s,int n){return (Map<String,Object>)aliases(s).get(n);}
    static Map<String,Object> visibility(Map<String,Object> s){return (Map<String,Object>)((List<?>)s.get("visibility")).get(0);}
    interface Mutate {void apply(Map<String,Object> s) throws Exception;}
    static void negativeConfig(String name,Mutate mutate,String expected) throws Exception {Map<String,Object>s=base();mutate.apply(s);reject(name,saveConfig(name,s),jar,expected);}
    static Path saveConfig(String name,Map<String,Object> s) throws Exception {Path p=root.resolve(name+".json");CompilationNamespaceView.write(p,s);return p;}
    static Path writeText(String name,String text) throws Exception {Path p=root.resolve(name);Files.writeString(p,text);return p;}
    static Map<String,Object> summary(Path output) throws Exception {return CompilationNamespaceView.object(new CompilationNamespaceView.Json(Files.readString(output.resolve("summary.json"))).parse());}
    static void zip(Path output,Map<String,byte[]> entries) throws Exception {try(ZipOutputStream z=new ZipOutputStream(Files.newOutputStream(output))) {for(var e:entries.entrySet()){ZipEntry ze=new ZipEntry(e.getKey());ze.setTime(0L);z.putNextEntry(ze);z.write(e.getValue());z.closeEntry();}}}
    static Map<String,byte[]> unzip(Path p) throws Exception {Map<String,byte[]>m=new TreeMap<>();try(ZipFile z=new ZipFile(p.toFile())){for(ZipEntry e:Collections.list(z.entries()))try(InputStream i=z.getInputStream(e)){m.put(e.getName(),i.readAllBytes());}}return m;}
    static void mutatedVisibility(String label,int flags,boolean isInterface,String expected) throws Exception {
        Map<String,byte[]> entries=new TreeMap<>(originals);ClassNode n=CompilationNamespaceView.node(entries.get(A+".class"));
        n.methods.stream().filter(m->m.name.equals("exposed")).forEach(m->m.access=flags);if(isInterface)n.access|=Opcodes.ACC_INTERFACE|Opcodes.ACC_ABSTRACT;
        ClassWriter w=new ClassWriter(0);n.accept(w);entries.put(A+".class",w.toByteArray());Path p=root.resolve(label+".jar");zip(p,entries);reject("visibility-"+label,saveConfig(label,baseFor(p,entries)),p,expected);
    }
}
