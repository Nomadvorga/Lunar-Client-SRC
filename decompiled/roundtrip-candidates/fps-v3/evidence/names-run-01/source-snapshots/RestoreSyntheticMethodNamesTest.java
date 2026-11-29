import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;

/** Synthetic byte-array fixtures only: never loads or invokes a fixture class. */
public final class RestoreSyntheticMethodNamesTest implements Opcodes {
    static final String BSM="(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;";
    static final String CBS="(Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;";
    static final List<Object> tests=new ArrayList<>();
    public static void main(String[] args) throws Exception {
        Path root=Path.of(args[0]).toAbsolutePath(); RestoreSyntheticMethodNames.check(!Files.exists(root),"fixture root exists"); Files.createDirectories(root);
        Path input=root.resolve("input"); Files.createDirectories(input);
        byte[] a=owner(false),b=references(),c=untouched();
        Files.write(input.resolve("A.class"),a); Files.write(input.resolve("B.class"),b); Files.write(input.resolve("C.class"),c);
        String pins=pins(a,b,c),rules=rule("f","restored","(I)I","1009")+rule("f","restored","(J)J","1009")
            +rule("bsm","originalBootstrap",BSM,"1009")+rule("cbs","originalConstantBootstrap",CBS,"1009");
        Path mapping=root.resolve("good.tsv"); Files.writeString(mapping,pins+rules,StandardCharsets.UTF_8);
        Path out=root.resolve("output"); RestoreSyntheticMethodNames.run(new String[]{input.toString(),mapping.toString(),out.toString(),root.resolve("audit.json").toString()});
        ClassNode an=node(Files.readAllBytes(out.resolve("A.class"))),bn=node(Files.readAllBytes(out.resolve("B.class")));
        ok(an.methods.stream().anyMatch(m->m.name.equals("restored")&&m.desc.equals("(I)I")),"int overload restored");
        ok(an.methods.stream().anyMatch(m->m.name.equals("restored")&&m.desc.equals("(J)J")),"long overload restored independently");
        ok(an.methods.stream().anyMatch(m->m.name.equals("f")&&m.desc.equals("(Ljava/lang/String;)Ljava/lang/String;")),"unmapped overload retained");
        ok(an.fields.stream().anyMatch(f->f.name.equals("f")&&f.value.equals("f")),"field name and constant string retained");
        ok(Arrays.equals(c,Files.readAllBytes(out.resolve("C.class"))),"unaffected emitted class byte-identical and retained");
        MethodNode method=bn.methods.get(0); List<String> literals=new ArrayList<>(); int own=0,external=0,handle=0,indy=0,condy=0;
        for(AbstractInsnNode ins:method.instructions) {
            if(ins instanceof MethodInsnNode m) {
                if(m.owner.equals("A")){ok(m.name.equals("restored"),"typed cross-class invoke restored");own++;}
                if(m.owner.equals("External")){ok(m.name.equals("f"),"external owner not remapped");external++;}
            }
            if(ins instanceof LdcInsnNode l) {
                if(l.cst instanceof String s)literals.add(s);
                if(l.cst instanceof Handle h){ok(h.getOwner().equals("A")&&h.getName().equals("restored")&&h.getDesc().equals("(J)J"),"LDC method handle restored");handle++;}
                if(l.cst instanceof ConstantDynamic d) {
                    Handle h=(Handle)d.getBootstrapMethodArgument(0);
                    ok(d.getName().equals("f")&&d.getBootstrapMethod().getName().equals("originalConstantBootstrap")&&h.getName().equals("restored")&&d.getBootstrapMethodArgument(1).equals("f"),"constant dynamic typed handles restored; names/literals retained");condy++;
                }
            }
            if(ins instanceof InvokeDynamicInsnNode d) {
                Handle h=(Handle)d.bsmArgs[0];
                ok(d.name.equals("f")&&d.bsm.getName().equals("originalBootstrap")&&h.getName().equals("restored")&&d.bsmArgs[1].equals("f"),"bootstrap handle and implementation handle restored; indy name/string retained");indy++;
            }
        }
        ok(own==2&&external==1&&handle==1&&indy==1&&condy==1,"all typed reference fixture sites visited");
        ok(literals.equals(List.of("f","bsm","A.f(I)I")),"all matching text literals unchanged");
        // The independent strict oracle proves every non-name fact agrees with a
        // fixture authored with destination names, including debug/frame/flags.
        Path expected=root.resolve("expected"); Files.createDirectories(expected);
        Map<RestoreSyntheticMethodNames.Key,RestoreSyntheticMethodNames.Rule> inverse=RestoreSyntheticMethodNames.parse((pins+rules).getBytes(StandardCharsets.UTF_8)).rules();
        for(String name:List.of("A","B","C")) {
            byte[] bytes=Files.readAllBytes(input.resolve(name+".class"));
            // Separate ASM tree expectation: declarations/invokes/typed constants.
            ClassNode n=node(bytes);
            for(MethodNode m:n.methods) {
                var r=inverse.get(new RestoreSyntheticMethodNames.Key(n.name,m.name,m.desc));if(r!=null)m.name=r.to();
                for(AbstractInsnNode ins:m.instructions) {
                    if(ins instanceof MethodInsnNode x){var v=inverse.get(new RestoreSyntheticMethodNames.Key(x.owner,x.name,x.desc));if(v!=null)x.name=v.to();}
                    if(ins instanceof LdcInsnNode x)x.cst=expectedValue(x.cst,inverse);
                    if(ins instanceof InvokeDynamicInsnNode x){x.bsm=(Handle)expectedValue(x.bsm,inverse);for(int i=0;i<x.bsmArgs.length;i++)x.bsmArgs[i]=expectedValue(x.bsmArgs[i],inverse);}
                }
            }
            ClassWriter w=new ClassWriter(0);n.accept(w);Files.write(expected.resolve(name+".class"),w.toByteArray());
        }
        negative(root,input,"hash-mismatch",pins.replace(RestoreSyntheticMethodNames.sha(a),"0".repeat(64))+rules,"class hash mismatch");
        negative(root,input,"absent-descriptor",pins+rule("f","restored","(D)D","1009"),"source method absent");
        negative(root,input,"access-mismatch",pins+rule("f","restored","(I)I","100a"),"access mask mismatch");
        negative(root,input,"nonsynthetic-source",pins+rule("plain","restored","()V","1009"),"source method is not synthetic");
        negative(root,input,"duplicate-source",pins+rules+rule("f","second","(I)I","1009"),"duplicate/excess source");
        negative(root,input,"duplicate-destination",pins+rule("f","restored","(I)I","1009")+rule("g","restored","(I)I","1009"),"non-bijective destination");
        negative(root,input,"missing-class-pin",pins.replace("class\tC\t"+RestoreSyntheticMethodNames.sha(c)+"\n","")+rules,"pins must cover");
        negative(root,input,"invalid-descriptor",pins+rule("f","restored","(I)Itrailing","1009"),"invalid descriptor");
        negative(root,input,"initializer-name",pins+rule("f","<init>","(I)I","1009"),"invalid method name");
        Path collision=root.resolve("collision-input");Files.createDirectories(collision);byte[] ca=owner(true);
        Files.write(collision.resolve("A.class"),ca); Files.write(collision.resolve("B.class"),b);Files.write(collision.resolve("C.class"),c);
        negative(root,collision,"existing-destination",pins(ca,b,c)+rules,"destination collision");
        String report=RestoreSyntheticMethodNames.json(RestoreSyntheticMethodNames.map("schema","synthetic-name-fixtures-v1","targetClassesLoaded",false,"passed",tests.size(),"tests",tests));
        Files.writeString(root.resolve("fixtures.json"),report+"\n"); System.out.println("PASS "+tests.size()+" fixture assertions/cases");
    }
    static Object expectedValue(Object value,Map<RestoreSyntheticMethodNames.Key,RestoreSyntheticMethodNames.Rule> rules) {
        if(value instanceof Handle h) {var r=rules.get(new RestoreSyntheticMethodNames.Key(h.getOwner(),h.getName(),h.getDesc()));return r==null?h:new Handle(h.getTag(),h.getOwner(),r.to(),h.getDesc(),h.isInterface());}
        if(value instanceof ConstantDynamic d) {Object[] a=new Object[d.getBootstrapMethodArgumentCount()];for(int i=0;i<a.length;i++)a[i]=expectedValue(d.getBootstrapMethodArgument(i),rules);return new ConstantDynamic(d.getName(),d.getDescriptor(),(Handle)expectedValue(d.getBootstrapMethod(),rules),a);}
        return value;
    }
    static String pins(byte[] a,byte[] b,byte[] c)throws Exception {return "synthetic-method-names-v1\nclass\tA\t"+RestoreSyntheticMethodNames.sha(a)+"\nclass\tB\t"+RestoreSyntheticMethodNames.sha(b)+"\nclass\tC\t"+RestoreSyntheticMethodNames.sha(c)+"\n";}
    static String rule(String from,String to,String descriptor,String access){return "method\tA\t"+from+"\t"+to+"\t"+descriptor+"\t"+access+"\n";}
    static void ok(boolean b,String test){RestoreSyntheticMethodNames.check(b,test);tests.add(RestoreSyntheticMethodNames.map("test",test,"status","PASS"));}
    static void negative(Path root,Path input,String label,String text,String diagnostic)throws Exception {
        Path map=root.resolve(label+".tsv"),out=root.resolve(label+"-output"),audit=root.resolve(label+"-audit.json");Files.writeString(map,text);
        try {RestoreSyntheticMethodNames.run(new String[]{input.toString(),map.toString(),out.toString(),audit.toString()});throw new AssertionError("accepted "+label);}
        catch(IllegalArgumentException e){ok(e.getMessage().contains(diagnostic)&&!Files.exists(out)&&!Files.exists(audit),label+": rejected before any output ("+e.getMessage()+")");}
    }
    static ClassNode node(byte[] b){ClassNode n=new ClassNode(ASM9);new ClassReader(b).accept(n,0);return n;}
    static byte[] owner(boolean collision) {
        ClassWriter w=new ClassWriter(0);w.visit(V17,ACC_PUBLIC,"A",null,"java/lang/Object",null);
        w.visitField(ACC_PUBLIC|ACC_STATIC|ACC_FINAL,"f","Ljava/lang/String;",null,"f").visitEnd();
        for(String name:List.of("f","g")){MethodVisitor m=w.visitMethod(ACC_PUBLIC|ACC_STATIC|ACC_SYNTHETIC,name,"(I)I",null,null);m.visitCode();m.visitVarInsn(ILOAD,0);m.visitInsn(IRETURN);m.visitMaxs(1,1);m.visitEnd();}
        MethodVisitor m=w.visitMethod(ACC_PUBLIC|ACC_STATIC|ACC_SYNTHETIC,"f","(J)J",null,null);m.visitCode();m.visitVarInsn(LLOAD,0);m.visitInsn(LRETURN);m.visitMaxs(2,2);m.visitEnd();
        m=w.visitMethod(ACC_PUBLIC|ACC_STATIC,"f","(Ljava/lang/String;)Ljava/lang/String;",null,null);m.visitCode();m.visitVarInsn(ALOAD,0);m.visitInsn(ARETURN);m.visitMaxs(1,1);m.visitEnd();
        m=w.visitMethod(ACC_PUBLIC|ACC_STATIC,"plain","()V",null,null);m.visitCode();m.visitInsn(RETURN);m.visitMaxs(0,0);m.visitEnd();
        for(String name:List.of("bsm","cbs")){m=w.visitMethod(ACC_PUBLIC|ACC_STATIC|ACC_SYNTHETIC,name,name.equals("bsm")?BSM:CBS,null,null);m.visitCode();m.visitInsn(ACONST_NULL);m.visitInsn(ARETURN);m.visitMaxs(1,3);m.visitEnd();}
        if(collision){m=w.visitMethod(ACC_PUBLIC|ACC_STATIC|ACC_SYNTHETIC,"restored","(I)I",null,null);m.visitCode();m.visitVarInsn(ILOAD,0);m.visitInsn(IRETURN);m.visitMaxs(1,1);m.visitEnd();}
        w.visitEnd();return w.toByteArray();
    }
    static byte[] references() {
        ClassWriter w=new ClassWriter(0);w.visit(V17,ACC_PUBLIC,"B",null,"java/lang/Object",null);
        MethodVisitor m=w.visitMethod(ACC_PUBLIC|ACC_STATIC,"use","()V",null,null);m.visitCode();
        for(String s:List.of("f","bsm","A.f(I)I")){m.visitLdcInsn(s);m.visitInsn(POP);}
        m.visitInsn(ICONST_0);m.visitMethodInsn(INVOKESTATIC,"A","f","(I)I",false);m.visitInsn(POP);
        m.visitInsn(LCONST_0);m.visitMethodInsn(INVOKESTATIC,"A","f","(J)J",false);m.visitInsn(POP2);
        m.visitInsn(ICONST_0);m.visitMethodInsn(INVOKESTATIC,"External","f","(I)I",false);m.visitInsn(POP);
        m.visitLdcInsn(new Handle(H_INVOKESTATIC,"A","f","(J)J",false));m.visitInsn(POP);
        m.visitInvokeDynamicInsn("f","()Ljava/lang/Object;",new Handle(H_INVOKESTATIC,"A","bsm",BSM,false),new Handle(H_INVOKESTATIC,"A","f","(I)I",false),"f");m.visitInsn(POP);
        m.visitLdcInsn(new ConstantDynamic("f","Ljava/lang/Object;",new Handle(H_INVOKESTATIC,"A","cbs",CBS,false),new Handle(H_INVOKESTATIC,"A","f","(J)J",false),"f"));m.visitInsn(POP);
        m.visitInsn(RETURN);m.visitMaxs(2,0);m.visitEnd();w.visitEnd();return w.toByteArray();
    }
    static byte[] untouched(){ClassWriter w=new ClassWriter(0);w.visit(V17,ACC_PUBLIC,"C",null,"java/lang/Object",null);w.visitEnd();return w.toByteArray();}
}
