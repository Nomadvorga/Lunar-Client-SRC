import java.nio.file.*;
import java.util.*;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;
import org.objectweb.asm.tree.analysis.*;

/** Candidate-only definite-null refinement of existing local frame entries.
 * No original, hierarchy resolution, reflection, ClassWriter target rewrite,
 * constant-pool insertion, code alteration, or operand-stack alteration.
 * The unchanged pruner provides bounded parsing/encoding and category guards.
 */
public final class RefineDefinitelyNullLocals implements Opcodes {
    static final BasicValue DEFINITELY_NULL = new BasicValue(Type.getObjectType("offline/DefinitelyNullMarker"));
    static final class NullInterpreter extends BasicInterpreter {
        NullInterpreter() { super(ASM9); }
        @Override public BasicValue newOperation(AbstractInsnNode n) throws AnalyzerException {
            return n.getOpcode() == ACONST_NULL ? DEFINITELY_NULL : super.newOperation(n);
        }
        @Override public BasicValue merge(BasicValue a, BasicValue b) {
            if (a.equals(b)) return a;
            // A null/reference merge is reference, never definitely null.
            return super.merge(a, b);
        }
    }
    static void need(boolean v, String s) { PruneDeadFrameLocals.need(v,s); }
    record Result(byte[] bytes, Map<String,Object> report) { }
    static Result transform(byte[] bytes, String entry) throws Exception {
        var raw = new PruneDeadFrameLocals.Raw(bytes);
        need(entry.equals(raw.owner + ".class"),"entry/class mismatch");
        ClassNode c = new ClassNode(ASM9);
        new ClassReader(bytes).accept(c,ClassReader.EXPAND_FRAMES);
        List<PruneDeadFrameLocals.Patch> patches = new ArrayList<>();
        List<Object> reports = new ArrayList<>();
        int total = 0;
        for (MethodNode m : c.methods) {
            var rm = raw.methods.get(m.name+m.desc);
            need(rm != null,"raw/ASM method mismatch");
            if ((m.access & (ACC_ABSTRACT|ACC_NATIVE)) != 0) continue;
            var live = new PruneDeadFrameLocals.Live(c.name,m);
            PruneDeadFrameLocals.frameMetadata(m,live);
            List<FrameNode> nodes = PruneDeadFrameLocals.frameNodes(m);
            need(nodes.size()==rm.frames.size(),"frame count mismatch");
            Frame<BasicValue>[] inferred = new Analyzer<BasicValue>(new NullInterpreter()).analyze(c.name,m);
            List<PruneDeadFrameLocals.RF> after = new ArrayList<>();
            List<Object> changes = new ArrayList<>();
            for (int i=0;i<nodes.size();i++) {
                FrameNode node=nodes.get(i); var before=rm.frames.get(i);
                PruneDeadFrameLocals.matchFrame(before.locals,node.local,live,rm);
                PruneDeadFrameLocals.matchFrame(before.stack,node.stack,live,rm);
                PruneDeadFrameLocals.declaredCategories(before,node,live);
                var f=inferred[live.at(node)];
                List<PruneDeadFrameLocals.V> locals = new ArrayList<>();
                int slot=0;
                for (var v:before.locals) {
                    // Constructors are excluded from all refinements: allocation tokens
                    // and uninitializedThis must remain exactly as supplied.
                    if (!m.name.equals("<init>") && v.tag==7 && f!=null && DEFINITELY_NULL.equals(f.getLocal(slot))) {
                        locals.add(PruneDeadFrameLocals.simple(5));
                        changes.add(PruneDeadFrameLocals.obj("pc",before.pc,"slot",slot,"from",v.toString(),"to","NULL","basis","all-predecessor candidate instruction analysis; includes exceptional edges"));
                        total++;
                    } else locals.add(v);
                    slot+=v.wide()?2:1;
                }
                after.add(new PruneDeadFrameLocals.RF(before.pc,locals,before.stack));
            }
            if(rm.tableStart>=0) {
                byte[] encoded=PruneDeadFrameLocals.encode(after,rm.initial);
                int old=rm.tableEnd-rm.tableStart;
                patches.add(new PruneDeadFrameLocals.Patch(rm.tableStart,rm.tableEnd,encoded));
                patches.add(new PruneDeadFrameLocals.Patch(rm.tableLenPos,rm.tableLenPos+4,PruneDeadFrameLocals.u4(encoded.length)));
                patches.add(new PruneDeadFrameLocals.Patch(rm.codeLenPos,rm.codeLenPos+4,PruneDeadFrameLocals.u4(PruneDeadFrameLocals.getU4(bytes,rm.codeLenPos)+encoded.length-old)));
            }
            reports.add(PruneDeadFrameLocals.obj("method",rm.key,"frames",nodes.size(),"exception_edges",live.exceptionEdges,"changes",changes));
        }
        byte[] out=PruneDeadFrameLocals.patches(bytes,patches);
        var parsed=new PruneDeadFrameLocals.Raw(out);
        byte[] pre=PruneDeadFrameLocals.withoutTables(bytes,raw),post=PruneDeadFrameLocals.withoutTables(out,parsed);
        need(Arrays.equals(pre,post),"non-frame bytes changed");
        return new Result(out,PruneDeadFrameLocals.obj("entry",entry,"input_sha256",PruneDeadFrameLocals.sha(bytes),"output_sha256",PruneDeadFrameLocals.sha(out),"non_frame_sha256",PruneDeadFrameLocals.sha(pre),"null_refinements",total,"methods",reports,"original_input",false,"class_loading",false,"constant_pool_insertion",false));
    }
    // Synthetic class bytes are generated only for bounded offline controls.
    static byte[] fixture(int kind) {
        ClassWriter cw=new ClassWriter(0);
        cw.visit(V1_8,ACC_PUBLIC,"fixture/NullControl"+kind,null,"java/lang/Object",null);
        String desc=kind==0?"(Z)Ljava/lang/Object;":"(Ljava/lang/Object;Z)Ljava/lang/Object;";
        MethodVisitor m=cw.visitMethod(ACC_PUBLIC|ACC_STATIC,"value",desc,null,null); m.visitCode();
        Label join=new Label();
        if(kind==0) {
            m.visitInsn(ACONST_NULL);m.visitVarInsn(ASTORE,1);m.visitVarInsn(ILOAD,0);m.visitJumpInsn(IFEQ,join);m.visitInsn(NOP);
            m.visitLabel(join);m.visitFrame(F_FULL,2,new Object[]{INTEGER,"java/lang/Object"},0,new Object[]{});m.visitVarInsn(ALOAD,1);m.visitInsn(ARETURN);m.visitMaxs(1,2);
        } else if(kind==1) {
            m.visitVarInsn(ILOAD,1);m.visitJumpInsn(IFEQ,join);m.visitInsn(NOP);
            m.visitLabel(join);m.visitFrame(F_FULL,2,new Object[]{"java/lang/Object",INTEGER},0,new Object[]{});m.visitVarInsn(ALOAD,0);m.visitInsn(ARETURN);m.visitMaxs(1,2);
        } else if(kind==2) {
            m.visitInsn(ACONST_NULL);m.visitVarInsn(ASTORE,2);m.visitVarInsn(ILOAD,1);m.visitJumpInsn(IFEQ,join);m.visitVarInsn(ALOAD,0);m.visitVarInsn(ASTORE,2);
            m.visitLabel(join);m.visitFrame(F_FULL,3,new Object[]{"java/lang/Object",INTEGER,"java/lang/Object"},0,new Object[]{});m.visitVarInsn(ALOAD,2);m.visitInsn(ARETURN);m.visitMaxs(1,3);
        } else {
            Label start=new Label(),end=new Label(),handler=new Label();
            m.visitInsn(ACONST_NULL);m.visitVarInsn(ASTORE,2);m.visitLabel(start);m.visitVarInsn(ILOAD,1);m.visitJumpInsn(IFEQ,join);m.visitVarInsn(ALOAD,0);m.visitVarInsn(ASTORE,2);
            m.visitLabel(join);m.visitFrame(F_FULL,3,new Object[]{"java/lang/Object",INTEGER,"java/lang/Object"},0,new Object[]{});m.visitInsn(ACONST_NULL);m.visitInsn(ATHROW);m.visitLabel(end);
            m.visitLabel(handler);m.visitFrame(F_FULL,3,new Object[]{"java/lang/Object",INTEGER,"java/lang/Object"},1,new Object[]{"java/lang/Throwable"});m.visitInsn(POP);m.visitVarInsn(ALOAD,2);m.visitInsn(ARETURN);
            m.visitTryCatchBlock(start,end,handler,"java/lang/Throwable");m.visitMaxs(1,3);
        }
        m.visitEnd();cw.visitEnd();return cw.toByteArray();
    }
    static void selfTest(Path output,Path report) throws Exception {
        need(!Files.exists(output)&&!Files.exists(report),"stale fixture destination");
        Files.createDirectories(output);List<Object> tests=new ArrayList<>();
        for(int kind=0;kind<4;kind++) {
            byte[] b=fixture(kind);String name="fixture/NullControl"+kind+".class";
            Result r=transform(b,name);int count=(Integer)r.report.get("null_refinements");
            need(kind==0?count==1:count==0,"synthetic null count "+kind);
            need(Arrays.equals(r.bytes,transform(r.bytes,name).bytes),"fixture idempotence");
            Files.write(output.resolve("input-"+kind+".class"),b);Files.write(output.resolve("output-"+kind+".class"),r.bytes);
            tests.add(PruneDeadFrameLocals.obj("control",kind,"status","PASS","refinements",count,"kind",List.of("positive definite null","negative reference argument","negative null/reference merge","negative exceptional-edge merge").get(kind),"result",r.report));
        }
        boolean rejected=false;try{transform(Arrays.copyOf(fixture(0),25),"fixture/NullControl0.class");}catch(Exception e){rejected=true;}need(rejected,"truncation accepted");tests.add(PruneDeadFrameLocals.obj("control","truncated bytes","status","PASS","rejected",true));
        rejected=false;try{transform(fixture(0),"fixture/Wrong.class");}catch(Exception e){rejected=true;}need(rejected,"wrong owner accepted");tests.add(PruneDeadFrameLocals.obj("control","entry owner mismatch","status","PASS","rejected",true));
        Files.writeString(report,PruneDeadFrameLocals.json(PruneDeadFrameLocals.obj("status","SELF_TEST_PASSED","passed",tests.size(),"target_execution",false,"tests",tests))+"\n",StandardOpenOption.CREATE_NEW);
    }
    public static void main(String[] args) throws Exception {
        if(args.length==3 && args[0].equals("--self-test")) {selfTest(Path.of(args[1]),Path.of(args[2]));return;}
        need(args.length==5,"input directory, expected TSV, output directory, report, source arguments required");
        Path input=Path.of(args[0]).toRealPath(),expected=Path.of(args[1]).toRealPath(),output=PruneDeadFrameLocals.fresh(Path.of(args[2])),report=PruneDeadFrameLocals.fresh(Path.of(args[3])),source=Path.of(args[4]).toRealPath();
        Path build=Path.of("fabric-mod/build").toRealPath();need(output.startsWith(build)&&report.startsWith(build),"destinations below build only");PruneDeadFrameLocals.disjoint(input,output);PruneDeadFrameLocals.disjoint(input,report);
        var files=PruneDeadFrameLocals.inputs(input);need(files.size()<=8,"bounded maximum eight classes");
        PruneDeadFrameLocals.checkSnapshot(PruneDeadFrameLocals.manifest(expected),PruneDeadFrameLocals.hashes(files));
        // Compute and verify every result before publishing any target output.
        Map<String,Result> results=new TreeMap<>();
        for(var e:files.entrySet()) {byte[] b=Files.readAllBytes(e.getValue());Result r=transform(b,e.getKey());need(Arrays.equals(r.bytes,transform(r.bytes,e.getKey()).bytes),"candidate idempotence");results.put(e.getKey(),r);}
        Files.createDirectories(output);for(var e:results.entrySet()){Path p=output.resolve(e.getKey());Files.createDirectories(p.getParent());Files.write(p,e.getValue().bytes,StandardOpenOption.CREATE_NEW);}
        Files.writeString(report,PruneDeadFrameLocals.json(PruneDeadFrameLocals.obj("status","WHOLE_STAGE_SUCCESS","source_sha256",PruneDeadFrameLocals.sha(source),"expected_input_sha256",PruneDeadFrameLocals.sha(expected),"original_supplied",false,"targets_loaded",false,"classes",results.values().stream().map(Result::report).toList()))+"\n",StandardOpenOption.CREATE_NEW);
    }
}
