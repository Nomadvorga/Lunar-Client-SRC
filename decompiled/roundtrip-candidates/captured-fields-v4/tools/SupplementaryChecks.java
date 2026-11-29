import java.nio.file.*;
import java.util.*;
import org.objectweb.asm.*;

/** Additional negatives and oracle-sensitivity tests; does not repeat the real trial
 * or any completed fixture, and does not modify the measured transformer. */
public final class SupplementaryChecks {
    static byte[] addReference(byte[] bytes,int opcode,String name,boolean handle) {
        ClassWriter w=new ClassWriter(0);
        new ClassReader(bytes).accept(new ClassVisitor(Opcodes.ASM9,w) {
            @Override public void visitEnd() {
                MethodVisitor m=super.visitMethod(Opcodes.ACC_PUBLIC|Opcodes.ACC_STATIC,"additional","()V",null,null); m.visitCode();
                if(handle) { m.visitLdcInsn(new Handle(opcode,"fixture/Parent",name,"I",false)); m.visitInsn(Opcodes.POP); }
                else { if(opcode==Opcodes.PUTSTATIC)m.visitInsn(Opcodes.ICONST_0); m.visitFieldInsn(opcode,"fixture/Parent",name,"I"); if(opcode==Opcodes.GETSTATIC)m.visitInsn(Opcodes.POP); }
                m.visitInsn(Opcodes.RETURN); m.visitMaxs(1,0); m.visitEnd(); super.visitEnd();
            }
        },0);
        return w.toByteArray();
    }
    static byte[] mutate(byte[] bytes,String mutation) {
        ClassWriter w=new ClassWriter(0);
        new ClassReader(bytes).accept(new ClassVisitor(Opcodes.ASM9,w) {
            @Override public MethodVisitor visitMethod(int a,String n,String d,String s,String[] ex) {
                return new MethodVisitor(Opcodes.ASM9,super.visitMethod(a,n,d,s,ex)) {
                    boolean inserted;
                    @Override public void visitLdcInsn(Object v) { super.visitLdcInsn(mutation.equals("literal")&&Objects.equals(v,"old")?"tampered":v); }
                    @Override public void visitInsn(int opcode) {
                        if(mutation.equals("instruction")&&!inserted) { super.visitInsn(Opcodes.NOP); inserted=true; }
                        super.visitInsn(opcode);
                    }
                };
            }
        },0); return w.toByteArray();
    }
    public static void main(String[] args) throws Exception {
        Path root=Path.of(args[0]); RestoreCapturedFieldNames.check(!Files.exists(root),"supplementary checks already started"); Files.createDirectories(root);
        FixtureSuite.root=root;
        Map<String,byte[]> good=new TreeMap<>(); good.put("fixture/Parent",FixtureSuite.sample("fixture/Parent","java/lang/Object",true,false,false,""));
        var maps=List.of(new FixtureSuite.Mapping("fixture/Parent","old","restored","I",0x1010));
        String spec=FixtureSuite.spec(good,maps);
        for(int opcode:List.of(Opcodes.GETSTATIC,Opcodes.PUTSTATIC,Opcodes.H_GETSTATIC,Opcodes.H_PUTSTATIC)) {
            boolean handle=opcode==Opcodes.H_GETSTATIC||opcode==Opcodes.H_PUTSTATIC;
            Map<String,byte[]> bad=new TreeMap<>(good); bad.put("fixture/Parent",addReference(good.get("fixture/Parent"),opcode,"old",handle));
            FixtureSuite.test("static-mapped-instance-"+opcode,bad,maps,null,false,handle?"static handle":"static instruction");
        }
        Map<String,byte[]> existingRef=new TreeMap<>(good); existingRef.put("fixture/Parent",addReference(good.get("fixture/Parent"),Opcodes.GETSTATIC,"restored",false));
        FixtureSuite.test("preexisting-destination-typed-ref",existingRef,maps,null,false,"pre-existing destination Fieldref collision");
        String pinLine=spec.lines().filter(s->s.startsWith("class\t")).findFirst().orElseThrow();
        FixtureSuite.test("duplicate-class-pin",good,maps,spec+pinLine+"\n",false,"duplicate/excess class pin");
        FixtureSuite.test("extra-selected-pin",good,maps,spec+"class\tfixture/Absent\t"+"0".repeat(64)+"\n",false,"pins must cover");
        FixtureSuite.test("mapping-rule-sha-mismatch",good,maps,spec.replace("\t1010\t"+RestoreCapturedFieldNames.sha(good.get("fixture/Parent")),"\t1010\t"+"0".repeat(64)),false,"rule SHA/owner not covered");
        byte[] candidate=good.get("fixture/Parent");
        byte[] restored=RestoreCapturedFieldNames.patch(new RestoreCapturedFieldNames.Raw(candidate),FixtureSuite.rules(spec));
        List<Object> sensitivity=new ArrayList<>();
        for(String mutation:List.of("literal","instruction")) {
            byte[] tampered=mutate(restored,mutation); boolean rawRejected=false,oracleRejected=false;
            try { RestoreCapturedFieldNames.onlyAuthorized(new RestoreCapturedFieldNames.Raw(candidate),new RestoreCapturedFieldNames.Raw(tampered),FixtureSuite.rules(spec)); }
            catch(IllegalArgumentException e) { rawRejected=true; }
            try { OracleBridge.authorized("fixture/Parent",candidate,tampered,FixtureSuite.rules(spec)); }
            catch(IllegalArgumentException e) { oracleRejected=true; }
            RestoreCapturedFieldNames.check(rawRejected&&oracleRejected,"sensitivity failure: "+mutation);
            sensitivity.add(RestoreCapturedFieldNames.map("mutation",mutation,"rawGateRejected",true,"unchangedOracleRejected",true));
        }
        Files.writeString(root.resolve("summary.json"),RestoreCapturedFieldNames.json(RestoreCapturedFieldNames.map("allPassed",true,"negativeChecks",FixtureSuite.checks.size(),"sensitivityChecks",sensitivity,"checks",FixtureSuite.checks,"realTrialRepeated",false,"transformerChanged",false))+"\n",StandardOpenOption.CREATE_NEW);
        System.out.println("PASS "+FixtureSuite.checks.size()+" additional negative checks and 2 raw/oracle sensitivity checks.");
    }
}
