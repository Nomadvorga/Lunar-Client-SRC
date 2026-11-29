import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import org.objectweb.asm.*;

/** Fresh bounded structural fixtures for the NEW tool. ASM-generated fixture
 * classes are parsed as bytes only; no generated class is defined or executed. */
public final class TestStaticSyntheticIntArrayFieldNamesV5 {
    static final String O="fixture/Switches",OLD="$SwitchMap$Fixture",NEW="restoredSwitchTable",SECOND="$SwitchMap$Second";
    static final List<Object> results=new ArrayList<>();static Path root;static int failed;
    interface Change { void apply(Case c) throws Exception; }
    static final class Case {
        Map<String,byte[]> data;String spec;Path dir,input,out,audit;boolean preOut,preAudit;
        Case(String name,Map<String,byte[]> data) throws Exception {
            this.data=new TreeMap<>(data);dir=root.resolve(name);input=dir.resolve("input");out=dir.resolve("output");audit=dir.resolve("audit.json");
            spec=spec(data,O,OLD,NEW,"[I","1018");
        }
    }
    static String sha(byte[] b) throws Exception { return RestoreStaticSyntheticIntArrayFieldNamesV5.sha(b); }
    static void need(boolean b,String m) { if(!b)throw new AssertionError(m); }
    static String spec(Map<String,byte[]> data,String owner,String old,String name,String desc,String flags) throws Exception {
        StringBuilder s=new StringBuilder("static-synthetic-int-array-field-names-v5\n");
        for(var e:new TreeMap<>(data).entrySet())s.append("class\t").append(e.getKey()).append('\t').append(sha(e.getValue())).append('\n');
        return s+"field\t"+owner+"\t"+old+"\t"+name+"\t"+desc+"\t"+flags+"\t"+sha(data.getOrDefault(owner,new byte[0]))+"\n";
    }
    static Attribute attribute(String name,boolean code) {
        return new Attribute(name) {
            @Override public boolean isCodeAttribute() { return code; }
            @Override protected ByteVector write(ClassWriter w,byte[] c,int n,int stack,int locals) { return new ByteVector().putByte(42); }
        };
    }
    static byte[] fixture(String owner,String parent,int flags,String desc,String mode) {
        ClassWriter w=new ClassWriter(0);w.visit(mode.equals("version")?Opcodes.V18:Opcodes.V17,Opcodes.ACC_PUBLIC|Opcodes.ACC_SUPER,owner,null,parent,null);
        w.visitSource(OLD,null);AnnotationVisitor av=w.visitAnnotation("Lfixture/Tag;",false);av.visit("value",OLD);av.visitEnd();
        FieldVisitor field=w.visitField(flags,OLD,desc,null,mode.equals("constant")?1:null);
        if(mode.equals("unknown-field"))field.visitAttribute(attribute("UnknownFieldV5",false));field.visitEnd();
        if(mode.equals("collision"))w.visitField(0x1018,NEW,"[I",null,null).visitEnd();
        if(mode.equals("multi"))w.visitField(0x1018,SECOND,"[I",null,null).visitEnd();
        if(mode.equals("overload"))w.visitField(Opcodes.ACC_STATIC,OLD,"I",null,null).visitEnd();
        if(mode.equals("unknown-class"))w.visitAttribute(attribute("UnknownClassV5",false));
        if(mode.equals("record"))w.visitRecordComponent("component","[I",null).visitEnd();
        if(mode.equals("pool-only"))w.newField(owner,OLD,desc);
        MethodVisitor m=w.visitMethod(Opcodes.ACC_PUBLIC|Opcodes.ACC_STATIC,"read","()V",null,null);
        if(mode.equals("unknown-method"))m.visitAttribute(attribute("UnknownMethodV5",false));
        m.visitCode();Label end=new Label();m.visitInsn(Opcodes.ICONST_0);m.visitJumpInsn(Opcodes.IFEQ,end);
        if(!Set.of("unused","pool-only","handles","dynamic").contains(mode)) {
            String refOwner=mode.equals("inherited")?"fixture/Child":owner;
            if(mode.equals("instance"))m.visitInsn(Opcodes.ACONST_NULL);
            m.visitFieldInsn(mode.equals("instance")?Opcodes.GETFIELD:Opcodes.GETSTATIC,refOwner,OLD,desc);m.visitInsn(Opcodes.POP);
            m.visitInsn(desc.equals("I")?Opcodes.ICONST_0:Opcodes.ACONST_NULL);m.visitFieldInsn(Opcodes.PUTSTATIC,owner,OLD,desc);
        }
        if(Set.of("handles","handle-instance","dynamic").contains(mode)) {
            m.visitLdcInsn(new Handle(mode.equals("handle-instance")?Opcodes.H_GETFIELD:Opcodes.H_GETSTATIC,owner,OLD,desc,false));m.visitInsn(Opcodes.POP);
            m.visitLdcInsn(new Handle(Opcodes.H_PUTSTATIC,owner,OLD,desc,false));m.visitInsn(Opcodes.POP);
        }
        if(mode.equals("dynamic")) {
            Handle bootstrap=new Handle(Opcodes.H_INVOKESTATIC,"fixture/Bootstrap","bootstrap","(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;Ljava/lang/Object;)Ljava/lang/Object;",false);
            ConstantDynamic nested=new ConstantDynamic(OLD,"Ljava/lang/Object;",bootstrap,new Handle(Opcodes.H_GETSTATIC,owner,OLD,desc,false));
            m.visitLdcInsn(new ConstantDynamic(OLD,"Ljava/lang/Object;",bootstrap,nested));m.visitInsn(Opcodes.POP);
            m.visitInvokeDynamicInsn(OLD,"()Ljava/lang/Object;",bootstrap,new Handle(Opcodes.H_PUTSTATIC,owner,OLD,desc,false),nested);m.visitInsn(Opcodes.POP);
        }
        if(mode.equals("destination-ref")) { m.visitFieldInsn(Opcodes.GETSTATIC,owner,NEW,"[I");m.visitInsn(Opcodes.POP); }
        if(mode.equals("multi")) { m.visitFieldInsn(Opcodes.GETSTATIC,owner,SECOND,"[I");m.visitInsn(Opcodes.POP); }
        if(mode.equals("overload")) { m.visitFieldInsn(Opcodes.GETSTATIC,owner,OLD,"I");m.visitInsn(Opcodes.POP); }
        m.visitLdcInsn(OLD);m.visitInsn(Opcodes.POP);m.visitLdcInsn(NEW);m.visitInsn(Opcodes.POP);
        m.visitLabel(end);m.visitFrame(Opcodes.F_SAME,0,null,0,null);m.visitInsn(Opcodes.RETURN);
        if(mode.equals("unknown-code"))m.visitAttribute(attribute("UnknownCodeV5",true));m.visitMaxs(2,0);m.visitEnd();
        MethodVisitor unchanged=w.visitMethod(Opcodes.ACC_PUBLIC|Opcodes.ACC_STATIC,OLD,"()V",null,null);unchanged.visitCode();unchanged.visitInsn(Opcodes.RETURN);unchanged.visitMaxs(0,0);unchanged.visitEnd();
        w.visitEnd();return w.toByteArray();
    }
    static Map<String,byte[]> basic() { return Map.of(O,fixture(O,"java/lang/Object",0x1018,"[I","basic")); }
    static Map<String,byte[]> mode(String mode) { return Map.of(O,fixture(O,"java/lang/Object",0x1018,"[I",mode)); }
    static Map<String,String> inputHashes(Case c) throws Exception {
        Map<String,String> hashes=new TreeMap<>();for(var e:c.data.entrySet())hashes.put(e.getKey(),sha(Files.readAllBytes(c.input.resolve(e.getKey()+".class"))));return hashes;
    }
    static void test(String name,boolean reject,String message,Map<String,byte[]> data,Change change) throws Exception {
        Case c=new Case(name,data);Files.createDirectories(c.dir);if(change!=null)change.apply(c);
        for(var e:c.data.entrySet()) { Path p=c.input.resolve(e.getKey()+".class");Files.createDirectories(p.getParent());Files.write(p,e.getValue(),StandardOpenOption.CREATE_NEW); }
        Path mapping=c.dir.resolve("mapping.tsv");Files.writeString(mapping,c.spec,StandardCharsets.UTF_8,StandardOpenOption.CREATE_NEW);
        if(c.preOut)Files.createDirectories(c.out);if(c.preAudit)Files.writeString(c.audit,"existing audit",StandardOpenOption.CREATE_NEW);
        if(name.equals("non-class-entry"))Files.writeString(c.input.resolve("note.txt"),"not a class",StandardOpenOption.CREATE_NEW);
        Map<String,String> before=inputHashes(c);String mappingBefore=sha(Files.readAllBytes(mapping));Throwable error=null;
        try { RestoreStaticSyntheticIntArrayFieldNamesV5.main(new String[]{c.input.toString(),mapping.toString(),c.out.toString(),c.audit.toString()}); } catch(Throwable e) { error=e; }
        boolean passed=true;String detail="";
        try {
            if(reject) {
                need(error instanceof IllegalArgumentException||error instanceof IOException,"expected fail-closed exception, got "+error);
                need(error.toString().contains(message),"wrong rejection: "+error+"; expected "+message);
                need(!Files.exists(c.out)||c.preOut,"rejected fixture wrote output");
                need(!Files.exists(c.audit)||c.preAudit,"rejected fixture wrote audit");
                if(c.preAudit)need(Files.readString(c.audit).equals("existing audit"),"existing audit overwritten");
            } else {
                need(error==null,"positive fixture rejected: "+error);
                String audit=Files.readString(c.audit);need(audit.contains("\"allIdentityGatesPassed\":true"),"missing identity gates");
                var raw=new RestoreStaticSyntheticIntArrayFieldNamesV5.Raw(Files.readAllBytes(c.out.resolve(O+".class")));
                need(raw.fields.stream().anyMatch(f->f.name().equals(NEW)&&f.desc().equals("[I")&&f.flags()==0x1018),"expected renamed shape missing");
                Set<String> strings=new HashSet<>(),methods=new HashSet<>();List<String> typed=new ArrayList<>();
                new ClassReader(raw.bytes).accept(new ClassVisitor(Opcodes.ASM9) {
                    @Override public MethodVisitor visitMethod(int a,String n,String d,String s,String[] e) { methods.add(n);return new MethodVisitor(Opcodes.ASM9) {
                        @Override public void visitLdcInsn(Object v) { if(v instanceof String text)strings.add(text); }
                        @Override public void visitFieldInsn(int op,String o,String n,String d) { typed.add(o+"/"+n+":"+d); }
                    }; }
                },0);
                need(strings.contains(OLD)&&strings.contains(NEW)&&methods.contains(OLD),"literal or method name changed");
                need(!typed.contains(O+"/"+OLD+":[I"),"mapped typed use survived");
                if(name.equals("typed-overload-preserved"))need(typed.contains(O+"/"+OLD+":I"),"other descriptor was renamed");
                for(var e:c.data.entrySet())if(!e.getKey().equals(O))need(Arrays.equals(e.getValue(),Files.readAllBytes(c.out.resolve(e.getKey()+".class"))),"unmapped companion changed");
            }
            need(before.equals(inputHashes(c)),"fixture input changed");need(mappingBefore.equals(sha(Files.readAllBytes(mapping))),"mapping input changed");
        } catch(Throwable e) { passed=false;detail=e.toString();failed++; }
        Object result=RestoreStaticSyntheticIntArrayFieldNamesV5.map("name",name,"expected",reject?"REJECT":"ACCEPT","passed",passed,"rejection",error==null?null:error.toString(),"detail",detail,"inputSha256",before,"mappingSha256",mappingBefore,"noFixtureClassLoadedOrExecuted",true);
        results.add(result);Files.writeString(c.dir.resolve("case.json"),RestoreStaticSyntheticIntArrayFieldNamesV5.json(result)+"\n",StandardOpenOption.CREATE_NEW);
        System.out.println(name+": "+(passed?"PASS":"FAIL "+detail));
    }
    static void negative(String name,String expected,Map<String,byte[]> data,Change change) throws Exception { test(name,true,expected,data,change); }
    static void guard(String name,String expected,ChangeBytes change) throws Exception {
        byte[] input=basic().get(O);var raw=new RestoreStaticSyntheticIntArrayFieldNamesV5.Raw(input);
        var key=new RestoreStaticSyntheticIntArrayFieldNamesV5.Key(O,OLD,"[I");
        var rules=Map.of(key,new RestoreStaticSyntheticIntArrayFieldNamesV5.Rule(key,NEW,0x1018,sha(input)));
        byte[] output=RestoreStaticSyntheticIntArrayFieldNamesV5.patch(raw,rules);output=change.change(output);
        Throwable error=null;try { RestoreStaticSyntheticIntArrayFieldNamesV5.onlyAuthorized(raw,new RestoreStaticSyntheticIntArrayFieldNamesV5.Raw(output),rules); } catch(Throwable e) { error=e; }
        boolean pass=error instanceof IllegalArgumentException&&error.toString().contains(expected);if(!pass)failed++;
        Object r=RestoreStaticSyntheticIntArrayFieldNamesV5.map("name",name,"expected","REJECT_TAMPER","passed",pass,"rejection",error==null?null:error.toString(),"inputSha256",sha(input),"tamperedSha256",sha(output),"noFixtureClassLoadedOrExecuted",true);
        results.add(r);Path dir=root.resolve(name);Files.createDirectories(dir);Files.write(dir.resolve("before.class"),input,StandardOpenOption.CREATE_NEW);Files.write(dir.resolve("tampered.class"),output,StandardOpenOption.CREATE_NEW);Files.writeString(dir.resolve("case.json"),RestoreStaticSyntheticIntArrayFieldNamesV5.json(r)+"\n",StandardOpenOption.CREATE_NEW);System.out.println(name+": "+(pass?"PASS":"FAIL "+error));
    }
    interface ChangeBytes { byte[] change(byte[] b) throws Exception; }
    public static void main(String[] args) throws Exception {
        need(args.length==3,"fixture-root NEW-report tool-source");root=Path.of(args[0]);Path report=Path.of(args[1]);need(!Files.exists(root)&&!Files.exists(report),"fixture run already exists; no replay");Files.createDirectories(root);
        test("direct-static-and-literal-method-isolation",false,"",basic(),null);
        test("static-get-put-handles",false,"",mode("handles"),null);
        test("nested-condy-and-invokedynamic-handles",false,"",mode("dynamic"),null);
        test("typed-overload-preserved",false,"",mode("overload"),null);
        Map<String,byte[]> complete=new TreeMap<>(basic());complete.put("fixture/Unchanged",fixture("fixture/Unchanged","java/lang/Object",0x1018,"[I","basic"));
        test("complete-inventory-unmapped-companion",false,"",complete,null);
        test("two-bijective-mappings",false,"",mode("multi"),c->c.spec+="field\t"+O+"\t"+SECOND+"\trestoredSecond\t[I\t1018\t"+sha(c.data.get(O))+"\n");
        negative("bad-schema","mapping schema",basic(),c->c.spec=c.spec.replace("static-synthetic-int-array-field-names-v5","captured-field-names-v1"));
        negative("missing-class-pin","rule owner/SHA not pinned",basic(),c->c.spec=c.spec.lines().filter(l->!l.startsWith("class\t")).reduce("",(a,b)->a+b+"\n"));
        negative("extra-class-pin","complete candidate inventory",basic(),c->c.spec+="class\tfixture/Missing\t"+"0".repeat(64)+"\n");
        negative("duplicate-class-pin","duplicate/excess class pin",basic(),c->c.spec+="class\t"+O+"\t"+sha(c.data.get(O))+"\n");
        negative("stale-candidate-sha","candidate SHA mismatch",basic(),c->c.spec=c.spec.replace(sha(c.data.get(O)),"0".repeat(64)));
        negative("rule-sha-not-owner-pin","rule owner/SHA not pinned",basic(),c->c.spec=c.spec.substring(0,c.spec.lastIndexOf('\t')+1)+"0".repeat(64)+"\n");
        negative("missing-declaration","missing/ambiguous source declaration",basic(),c->c.spec=c.spec.replace("\t"+OLD+"\t","\tmissingField\t"));
        negative("unused-declaration-only","unused mapping",mode("unused"),null);
        negative("unused-pool-only-reference","unused mapping",mode("pool-only"),null);
        negative("destination-declaration-collision","destination declaration collision",mode("collision"),null);
        negative("destination-reference-collision","destination Fieldref collision",mode("destination-ref"),null);
        negative("non-bijective-destinations","non-bijective destination",mode("multi"),c->c.spec+="field\t"+O+"\t"+SECOND+"\t"+NEW+"\t[I\t1018\t"+sha(c.data.get(O))+"\n");
        negative("conflicting-source-rules","conflicting source rule",basic(),c->c.spec+="field\t"+O+"\t"+OLD+"\totherTarget\t[I\t1018\t"+sha(c.data.get(O))+"\n");
        negative("no-op-mapping","invalid/no-op field identity",basic(),c->c.spec=c.spec.replace("\t"+NEW+"\t","\t"+OLD+"\t"));
        negative("empty-rule-set","no field mappings",basic(),c->c.spec=c.spec.lines().filter(l->!l.startsWith("field\t")).reduce("",(a,b)->a+b+"\n"));
        negative("mapping-wrong-descriptor","only exact static final synthetic",basic(),c->c.spec=c.spec.replace("\t[I\t","\t[J\t"));
        negative("mapping-instance-flags","only exact static final synthetic",basic(),c->c.spec=c.spec.replace("\t1018\t","\t1010\t"));
        negative("mapping-nonsynthetic-flags","only exact static final synthetic",basic(),c->c.spec=c.spec.replace("\t1018\t","\t0018\t"));
        negative("actual-instance-field","shape/flags mismatch",Map.of(O,fixture(O,"java/lang/Object",0x1010,"[I","basic")),null);
        negative("actual-public-field","shape/flags mismatch",Map.of(O,fixture(O,"java/lang/Object",0x1019,"[I","basic")),null);
        negative("actual-wrong-descriptor","missing/ambiguous source declaration",Map.of(O,fixture(O,"java/lang/Object",0x1018,"[J","basic")),null);
        negative("nonstatic-field-instruction","non-static instruction",mode("instance"),null);
        negative("nonstatic-field-handle","non-static handle",mode("handle-instance"),null);
        Map<String,byte[]> inherited=new TreeMap<>(mode("inherited"));inherited.put("fixture/Child",fixture("fixture/Child",O,0x1018,"[I","unused"));
        // Remove Child's shadowing declaration by using a small declaration-free class.
        ClassWriter child=new ClassWriter(0);child.visit(Opcodes.V17,Opcodes.ACC_SUPER,"fixture/Child",null,O,null);child.visitEnd();inherited.put("fixture/Child",child.toByteArray());
        negative("selected-inherited-owner-alias","inherited Fieldref alias",inherited,null);
        for(String context:List.of("class","field","method","code"))negative("unknown-"+context+"-attribute","unknown/unsupported "+context+" attribute",mode("unknown-"+context),null);
        negative("record-form","unknown/unsupported class attribute: Record",mode("record"),null);
        negative("future-class-version","unsupported class version",mode("version"),null);
        negative("array-constantvalue-shape","shape/flags mismatch",mode("constant"),null);
        byte[] truncated=basic().get(O);negative("truncated-class","truncated class",Map.of(O,Arrays.copyOf(truncated,truncated.length-1)),null);
        negative("trailing-class-bytes","trailing/malformed",Map.of(O,Arrays.copyOf(truncated,truncated.length+1)),null);
        negative("non-class-entry","non-class candidate entry",basic(),null);
        negative("entry-owner-mismatch","entry/owner mismatch",Map.of("fixture/WrongEntry",basic().get(O)),c->c.spec="static-synthetic-int-array-field-names-v5\nclass\tfixture/WrongEntry\t"+sha(c.data.get("fixture/WrongEntry"))+"\nfield\tfixture/WrongEntry\t"+OLD+"\t"+NEW+"\t[I\t1018\t"+sha(c.data.get("fixture/WrongEntry"))+"\n");
        negative("existing-output","output/audit already exists",basic(),c->c.preOut=true);
        negative("existing-audit","output/audit already exists",basic(),c->c.preAudit=true);
        negative("output-overlaps-input","output overlaps input/spec",basic(),c->c.out=c.input.resolve("output"));
        negative("audit-overlaps-input","audit overlaps input/output/spec",basic(),c->c.audit=c.input.resolve("audit.json"));
        guard("tampered-code-byte","unauthorized post-pool",b->{var r=new RestoreStaticSyntheticIntArrayFieldNamesV5.Raw(b);b[r.codes.get(0).start()+8]=(byte)Opcodes.ICONST_1;return b;});
        guard("tampered-max-stack","unauthorized post-pool",b->{var r=new RestoreStaticSyntheticIntArrayFieldNamesV5.Raw(b);b[r.codes.get(0).start()+1]^=1;return b;});
        guard("tampered-access-flags","unauthorized post-pool",b->{var r=new RestoreStaticSyntheticIntArrayFieldNamesV5.Raw(b);b[r.bodyOffset+1]^=Opcodes.ACC_FINAL;return b;});
        guard("tampered-string-literal","unauthorized existing CP mutation",b->{var r=new RestoreStaticSyntheticIntArrayFieldNamesV5.Raw(b);for(var p:r.cp)if(p!=null&&p.tag()==1&&OLD.equals(p.text())) { b[p.offset()+3]='X';return b; }throw new AssertionError("literal not found");});
        guard("unexplained-pool-append","unexplained appended CP entry",b->{var r=new RestoreStaticSyntheticIntArrayFieldNamesV5.Raw(b);ByteArrayOutputStream bytes=new ByteArrayOutputStream();bytes.write(b,0,8);DataOutputStream d=new DataOutputStream(bytes);d.writeShort(r.cp.length+1);bytes.write(b,10,r.bodyOffset-10);d.writeByte(1);d.writeUTF("unapproved addition");bytes.write(b,r.bodyOffset,b.length-r.bodyOffset);return bytes.toByteArray();});
        Object out=RestoreStaticSyntheticIntArrayFieldNamesV5.map("schema","new-static-field-v5-fixtures-v1","status",failed==0?"PASS":"FAIL","total",results.size(),"passed",results.size()-failed,"failed",failed,"toolSourceSha256",sha(Files.readAllBytes(Path.of(args[2]))),"newFixturesOnly",true,"historicalFixtureReplay",false,"generatedFixtureClassesLoadedOrExecuted",false,"cases",results);
        Files.createDirectories(report.getParent());Files.writeString(report,RestoreStaticSyntheticIntArrayFieldNamesV5.json(out)+"\n",StandardCharsets.UTF_8,StandardOpenOption.CREATE_NEW);
        need(failed==0,failed+" new fixture cases failed");System.out.println("All "+results.size()+" new fixture cases passed.");
    }
}
