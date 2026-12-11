package dev.renderhud.cosmetics.rigid;

import com.google.gson.GsonBuilder;
import java.lang.reflect.Constructor;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.jar.JarFile;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.objectweb.asm.*;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.commons.SimpleRemapper;
import org.objectweb.asm.tree.*;
import static dev.renderhud.cosmetics.rigid.RigidCheck.*;
import static org.objectweb.asm.Opcodes.*;

/** Executes isolated source bytecode only: no client bootstrap, mixins, GL, clock, or worker initialization. */
public final class OriginalRigidOracle {
    private static final String SELF = Type.getInternalName(OriginalRigidOracle.class);
    private static final String GENERATED = "dev/renderhud/cosmetics/rigid/oracle/";
    private static final String WING = "com/moonsworth/lunar/IHIRRHORRRRHICCOHOHORCHIHHHIOO/ICCRRCCIOOIRICIHHCIOROHHROOHHR/ICCRRCCIOOIRICIHHCIOROHHROOHHR";
    private static final String TRIG = "com/moonsworth/lunar/client/util/CCIIROCRRHHROIRHRRIHOCRHIHIOHO";
    private static final String PART = "net/minecraft/client/model/ModelPart";
    private static final String MC_WING_PART = "net/minecraft/client/model/geom/ModelPart";
    private static final String POSITIVE = "OORIHCROHHOCRCROHHRRCCHCIIHRRC";
    private static final String NEGATIVE = "COCOCRRCHIRHRHIHHCHRIOHHOIROCI";
    private final Map<String, Object> evidence = new LinkedHashMap<>();
    private final Loader loader = new Loader();
    private Constructor<?> cuboid;

    public enum Direction {
        DOWN(0,-1,0), UP(0,1,0), NORTH(0,0,-1), SOUTH(0,0,1), WEST(-1,0,0), EAST(1,0,0);
        final float x,y,z;
        Direction(float x, float y, float z) { this.x=x; this.y=y; this.z=z; }
        public Vector3f getUnitVector() { return new Vector3f(x,y,z); }
    }
    public static final class Stack {
        public final Matrix4f matrix = new Matrix4f();
        public void translate(float x,float y,float z) { matrix.translate(x,y,z); }
        public void multiply(Quaternionf q) { matrix.rotate(q); }
        public void scale(float x,float y,float z) { matrix.scale(x,y,z); }
    }
    public static final class WingPart {
        public float xRot, yRot, zRot;
        public float x,y,z;
        public final List<Box> cubes;
        public final Map<String,WingPart> children;
        public WingPart(List<Box> cubes, Map<String,WingPart> children) { this.cubes=cubes; this.children=children; }
        public void setPos(float x,float y,float z) { this.x=x; this.y=y; this.z=z; }
    }
    public static WingPart child(WingPart part, int index, String name) { return part.children.get(name); }
    public record WingPair(WingPart positive,WingPart negative) {
        public static WingPair of(Object positive,Object negative) { return new WingPair((WingPart)positive,(WingPart)negative); }
    }
    public static final class Deformation { public static final Deformation NONE = new Deformation(); }
    public record Box(int u,int v,float x,float y,float z,int dx,int dy,int dz,boolean mirror,int width,int height) {}
    public record Definition(int u,int v,float x,float y,float z,int dx,int dy,int dz,boolean mirror) {
        public Box bake(int width,int height) { return new Box(u,v,x,y,z,dx,dy,dz,mirror,width,height); }
    }
    public static final class Builder {
        private boolean mirror;
        private final List<Definition> cubes = new ArrayList<>();
        public static Builder create() { return new Builder(); }
        public Builder mirror(boolean value) { mirror=value; return this; }
        public Builder addBox(String name,float x,float y,float z,int dx,int dy,int dz,Deformation deformation,int u,int v) {
            cubes.add(new Definition(u,v,x,y,z,dx,dy,dz,mirror)); return this;
        }
        public List<Definition> getCubes() { return cubes; }
    }
    public static final class MotionPlayer {
        public double prevCapeX,capeX,prevCapeY,capeY,prevCapeZ,capeZ,prevX,prevY,prevZ,x,y,z;
        public float prevBodyYaw,bodyYaw,prevStrideDistance,strideDistance,lastDistanceMoved,distanceMoved;
        public double getX() { return x; }
        public double getY() { return y; }
        public double getZ() { return z; }
    }
    public static final class MotionState {
        public float field_53536,field_53537,field_53538,gliding;
        public float getGlidingProgress() { return gliding; }
    }
    public static final class CapePart {
        public Quaternionf rotation;
        public void rotate(Quaternionf rotation) { this.rotation = rotation; }
    }
    public static class BipedStub { public void setAngles(MotionState state) {} }

    private static final class Loader extends ClassLoader {
        Loader() { super(OriginalRigidOracle.class.getClassLoader()); }
        Class<?> define(String name, byte[] bytes) { return defineClass(name.replace('/','.'),bytes,0,bytes.length); }
    }
    private byte[] source(Path jarPath, String name) throws Exception {
        try (var jar = new JarFile(jarPath.toFile())) {
            var entry = jar.getJarEntry(name + ".class");
            if (entry == null) throw new IllegalArgumentException("Missing " + name + " in " + jarPath);
            byte[] bytes;
            try (var input = jar.getInputStream(entry)) { bytes=input.readAllBytes(); }
            evidence.put(jarPath.getFileName()+"!"+name, hex(bytes));
            return bytes;
        }
    }
    private static String hex(byte[] bytes) throws Exception {
        return java.util.HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(bytes));
    }
    private static String fileHash(Path path) throws Exception {
        var digest=MessageDigest.getInstance("SHA-256");
        try (var in=Files.newInputStream(path)) { byte[] bytes=new byte[65536]; int n; while ((n=in.read(bytes))>=0) digest.update(bytes,0,n); }
        return java.util.HexFormat.of().formatHex(digest.digest());
    }
    private static ClassNode node(byte[] bytes) {
        var node=new ClassNode(); new ClassReader(bytes).accept(node,ClassReader.SKIP_DEBUG|ClassReader.SKIP_FRAMES); return node;
    }
    private Class<?> define(ClassNode node, Map<String,String> mappings) {
        node.nestHostClass=null; node.nestMembers=null; node.innerClasses.clear(); node.outerClass=null;
        node.signature=null; node.visibleAnnotations=null; node.invisibleAnnotations=null;
        for (var field:node.fields) { field.signature=null; field.access=(field.access & ~(ACC_PRIVATE|ACC_PROTECTED))|ACC_PUBLIC; }
        for (var method:node.methods) { method.signature=null; method.access=(method.access & ~(ACC_PRIVATE|ACC_PROTECTED))|ACC_PUBLIC; }
        var writer=new ClassWriter(ClassWriter.COMPUTE_MAXS|ClassWriter.COMPUTE_FRAMES) {
            @Override protected String getCommonSuperClass(String a,String b) { return "java/lang/Object"; }
        };
        node.accept(new ClassRemapper(writer,new SimpleRemapper(mappings)));
        return loader.define(mappings.getOrDefault(node.name,node.name),writer.toByteArray());
    }
    private static ClassNode empty(String name) {
        var node=new ClassNode(); node.version=V21; node.access=ACC_PUBLIC; node.name=name; node.superName="java/lang/Object"; return node;
    }
    private static void constructor(ClassNode node) {
        var method=new MethodNode(ACC_PUBLIC,"<init>","()V",null,null);
        method.instructions.add(new VarInsnNode(ALOAD,0));
        method.instructions.add(new MethodInsnNode(INVOKESPECIAL,node.superName,"<init>","()V",false));
        method.instructions.add(new InsnNode(RETURN)); node.methods.add(method);
    }
    private void geometry(Path mc) throws Exception {
        var names=List.of(PART+"$Vertex",PART+"$Quad",PART+"$Cuboid");
        var mappings=new HashMap<String,String>();
        for (var name:names) mappings.put(name,GENERATED+name.substring(name.indexOf('$')+1));
        mappings.put("net/minecraft/util/math/Direction",SELF+"$Direction");
        Class<?> boxClass=null;
        for (var name:names) {
            var n=node(source(mc,name));
            n.methods.removeIf(m -> !(m.name.equals("<init>") || m.name.equals("remap")));
            boxClass=define(n,mappings);
        }
        cuboid=boxClass.getConstructors()[0];
        for (var layout:RigidCloak.Layout.values()) compareBox(RigidCloak.mesh(layout),
                new Box(0,0,-5,0,-1,10,16,1,false,layout.width(),layout.height()));
    }
    private Object field(Object owner,String name) throws Exception {
        var f=owner.getClass().getDeclaredField(name); f.setAccessible(true); return f.get(owner);
    }
    private void compareBox(RigidMesh mesh,Box box) throws Exception {
        var original=cuboid.newInstance(box.u,box.v,box.x,box.y,box.z,(float)box.dx,(float)box.dy,(float)box.dz,
                0f,0f,0f,box.mirror,(float)box.width,(float)box.height,EnumSet.allOf(Direction.class));
        Object[] faces=(Object[])field(original,"sides");
        check(mesh.quads().size()==faces.length,"Bytecode face count");
        for (int q=0;q<faces.length;q++) {
            Object[] vertices=(Object[])field(faces[q],"vertices");
            Vector3f normal=(Vector3f)field(faces[q],"direction");
            for (int v=0;v<4;v++) {
                var vertex=mesh.quads().get(q).vertices().get(v);
                Vector3f position=(Vector3f)field(vertices[v],"pos");
                bits(vertex.position().x(),position.x,"Cuboid x"); bits(vertex.position().y(),position.y,"Cuboid y"); bits(vertex.position().z(),position.z,"Cuboid z");
                bits(vertex.u(),(float)field(vertices[v],"u"),"Cuboid U"); bits(vertex.v(),(float)field(vertices[v],"v"),"Cuboid V");
                bits(vertex.normal().x(),normal.x,"Face nx"); bits(vertex.normal().y(),normal.y,"Face ny"); bits(vertex.normal().z(),normal.z,"Face nz");
            }
        }
    }
    private void wings(Path bridge,Path lunar) throws Exception {
        var trig=node(source(lunar,TRIG)); trig.methods.removeIf(m -> !(m.name.equals("<clinit>")||m.name.equals("sin")||m.name.equals("CCHHOICHIIRIHCCRIRHHOIHOIOHCOH")));
        define(trig,Map.of(TRIG,GENERATED+"Trig"));
        var original=node(source(bridge,WING));
        var n=empty(WING);
        n.fields.add(new FieldNode(ACC_PUBLIC,POSITIVE,"L"+MC_WING_PART+";",null,null));
        n.fields.add(new FieldNode(ACC_PUBLIC,NEGATIVE,"L"+MC_WING_PART+";",null,null));
        constructor(n);
        for (var method:original.methods) {
            if (method.desc.startsWith("(FZ)") || method.desc.startsWith("(FZL") || method.desc.contains("(Lnet/minecraft/client/model/geom/builders/CubeDefinition;)")) n.methods.add(method);
        }
        // The modern factory's first straight-line block, ending before version-specific model registration.
        var factorySource=original.methods.stream().filter(m->m.name.equals("ORCHCORRCOHOIRICOCOHIRICORORIR")).findFirst().orElseThrow();
        var factory=new MethodNode(ACC_PUBLIC|ACC_STATIC,"factory","()L"+SELF+"$WingPair;",null,null);
        boolean copying=false;
        for (var insn:factorySource.instructions.toArray()) {
            if (insn instanceof LdcInsnNode ldc && Float.valueOf(-56f).equals(ldc.cst)) copying=true;
            if (copying && insn instanceof FieldInsnNode f && f.getOpcode()==GETSTATIC) break;
            if (copying && !(insn instanceof LabelNode)) factory.instructions.add(insn.clone(new HashMap<>()));
        }
        factory.instructions.add(new VarInsnNode(ALOAD,2)); factory.instructions.add(new VarInsnNode(ALOAD,1));
        factory.instructions.add(new MethodInsnNode(INVOKESTATIC,SELF+"$WingPair","of","(Ljava/lang/Object;Ljava/lang/Object;)L"+SELF+"$WingPair;",false));
        factory.instructions.add(new InsnNode(ARETURN)); n.methods.add(factory);
        var render=original.methods.stream().filter(m->m.desc.endsWith("VertexConsumer;FI)V")).findFirst().orElseThrow();
        var sample=new MethodNode(ACC_PUBLIC,"sample","(J)V",null,null);
        sample.instructions.add(new VarInsnNode(LLOAD,1)); sample.instructions.add(new VarInsnNode(LSTORE,5));
        var instructions=render.instructions.toArray();
        int start=-1,end=-1;
        for (int i=0;i<instructions.length;i++) {
            if (instructions[i] instanceof LdcInsnNode ldc && Long.valueOf(2000).equals(ldc.cst)) start=i-1;
            if (start>=0 && instructions[i] instanceof FieldInsnNode f && f.getOpcode()==PUTFIELD && f.name.equals("zRot")) end=i+1;
        }
        check(start>=0&&end>start,"Animation bytecode slice identified");
        var labels=new HashMap<LabelNode,LabelNode>();
        for (var insn:instructions) if (insn instanceof LabelNode label) labels.put(label,new LabelNode());
        for (int i=start;i<end;i++) {
            var insn=instructions[i].clone(labels);
            if (insn instanceof MethodInsnNode call && call.owner.equals(WING)) {
                call.owner=SELF; call.name="child"; call.desc="(L"+SELF+"$WingPart;ILjava/lang/String;)L"+SELF+"$WingPart;";
            }
            sample.instructions.add(insn);
        }
        sample.instructions.add(new InsnNode(RETURN)); n.methods.add(sample);
        var mappings=new HashMap<String,String>();
        mappings.put(WING,GENERATED+"Wings"); mappings.put(TRIG,GENERATED+"Trig"); mappings.put(MC_WING_PART,SELF+"$WingPart");
        mappings.put(MC_WING_PART+"$Cube",SELF+"$Box");
        mappings.put("net/minecraft/client/model/geom/builders/CubeDefinition",SELF+"$Definition");
        mappings.put("net/minecraft/client/model/geom/builders/CubeListBuilder",SELF+"$Builder");
        mappings.put("net/minecraft/client/model/geom/builders/CubeDeformation",SELF+"$Deformation");
        var generated=define(n,mappings);
        var pair=(WingPair)generated.getMethod("factory").invoke(null);
        var positive=pair.positive; var negative=pair.negative;
        var positiveTip=positive.children.get("wingtip"); var negativeTip=negative.children.get("wingtip");
        bits(positive.x,12,"Original positive pivot x"); bits(positive.y,5,"Original positive pivot y"); bits(positive.z,2,"Original positive pivot z");
        bits(negative.x,-12,"Original negative pivot x"); bits(negative.y,5,"Original negative pivot y"); bits(negative.z,2,"Original negative pivot z");
        bits(positiveTip.x,56,"Original positive tip pivot"); bits(negativeTip.x,-56,"Original negative tip pivot");
        var parts=RigidWings.parts(0,0.13f);
        var models=List.of(positive,positiveTip,negative,negativeTip);
        for (int i=0;i<4;i++) for (int b=0;b<2;b++) compareBox(new RigidMesh(parts.get(i).mesh().quads().subList(b*6,b*6+6)),models.get(i).cubes.get(b));
        Object instance=generated.getConstructor().newInstance();
        generated.getField(POSITIVE).set(instance,positive); generated.getField(NEGATIVE).set(instance,negative);
        var evaluate=generated.getMethod("sample",long.class);
        for (long time=-4001;time<=6001;time++) {
            evaluate.invoke(instance,time);
            var a=RigidWings.animation(time);
            bits(a.positive().rootX(),positive.xRot,"Original wing xRot"); bits(a.positive().rootY(),positive.yRot,"Original wing yRot");
            bits(a.positive().rootZ(),positive.zRot,"Original wing zRot"); bits(a.positive().tipZ(),positiveTip.zRot,"Original wingtip zRot");
            bits(a.negative().rootX(),negative.xRot,"Original other xRot"); bits(a.negative().rootY(),negative.yRot,"Original other yRot");
            bits(a.negative().rootZ(),negative.zRot,"Original other zRot"); bits(a.negative().tipZ(),negativeTip.zRot,"Original other wingtip zRot");
        }
    }
    private void pose(Path mc) throws Exception {
        var original=node(source(mc,PART));
        original.interfaces.clear(); original.methods.removeIf(m->!(m.name.equals("rotate")&&m.desc.equals("(Lnet/minecraft/client/util/math/MatrixStack;)V")));
        original.fields.removeIf(f->!Set.of("pivotX","pivotY","pivotZ","pitch","yaw","roll","xScale","yScale","zScale").contains(f.name));
        constructor(original);
        var generated=define(original,Map.of(PART,GENERATED+"Pose","net/minecraft/client/util/math/MatrixStack",SELF+"$Stack"));
        var rotate=generated.getMethod("rotate",Stack.class);
        var random=new Random(9433);
        for (int i=0;i<300;i++) {
            float[] values=new float[9]; for (int j=0;j<9;j++) values[j]=random.nextFloat()*4-2;
            var pose=new RigidTransform.ModelPartPose(values[0],values[1],values[2],values[3],values[4],values[5],values[6],values[7],values[8]);
            var instance=generated.getConstructor().newInstance();
            var fields=List.of("pivotX","pivotY","pivotZ","pitch","yaw","roll","xScale","yScale","zScale");
            for (int j=0;j<9;j++) generated.getField(fields.get(j)).setFloat(instance,values[j]);
            var stack=new Stack(); rotate.invoke(instance,stack);
            compareMatrix(matrix(pose.transform()),stack.matrix,0,"Copied model part pose");
        }
    }
    static Matrix4f matrix(RigidTransform transform) {
        var result=new Matrix4f();
        for (var operation:transform.operations()) {
            if (operation instanceof RigidTransform.Translate t) result.translate((float)t.x(),(float)t.y(),(float)t.z());
            else if (operation instanceof RigidTransform.Scale s) result.scale(s.x(),s.y(),s.z());
            else if (operation instanceof RigidTransform.ModelPartRotation r) result.rotate(new Quaternionf().rotationZYX(r.roll(),r.yaw(),r.pitch()));
            else if (operation instanceof RigidTransform.Rotate r) {
                float angle=r.unit()==RigidTransform.Unit.DEGREES ? r.angle()*((float)Math.PI/180f) : r.angle();
                var q=new Quaternionf();
                switch(r.axis()) { case X->q.rotationX(angle); case Y->q.rotationY(angle); case Z->q.rotationZ(angle); }
                result.rotate(q);
            }
        }
        return result;
    }
    private static void compareMatrix(Matrix4f a,Matrix4f b,float tolerance,String message) {
        float[] aa=a.get(new float[16]),bb=b.get(new float[16]);
        for (int i=0;i<16;i++) {
            if (tolerance==0) bits(aa[i],bb[i],message);
            else check(Math.abs(aa[i]-bb[i])<=tolerance,message+": "+aa[i]+" != "+bb[i]);
        }
    }
    private void motion(Path mc,Path common) throws Exception {
        String math="net/minecraft/util/math/MathHelper";
        var originalMath=node(source(common,math));
        originalMath.fields.removeIf(f->!f.name.equals("SINE_TABLE"));
        originalMath.methods.removeIf(m-> !(Set.of("sin","cos","clamp","lerp","lerpAngleDegrees","wrapDegrees","method_15376").contains(m.name)
                && Set.of("(F)F","(FFF)F","(DDD)D","([F)V").contains(m.desc)));
        var init=new MethodNode(ACC_STATIC,"<clinit>","()V",null,null);
        init.instructions.add(new LdcInsnNode(65536)); init.instructions.add(new IntInsnNode(NEWARRAY,T_FLOAT));
        init.instructions.add(new InsnNode(DUP)); init.instructions.add(new MethodInsnNode(INVOKESTATIC,math,"method_15376","([F)V",false));
        init.instructions.add(new FieldInsnNode(PUTSTATIC,math,"SINE_TABLE","[F")); init.instructions.add(new InsnNode(RETURN)); originalMath.methods.add(init);
        var safeMath=define(originalMath,Map.of(math,GENERATED+"Math"));
        var renderer=node(source(mc,"net/minecraft/client/render/entity/PlayerEntityRenderer"));
        renderer.fields.clear(); renderer.interfaces.clear(); renderer.superName="java/lang/Object";
        renderer.methods.removeIf(m->!m.name.equals("updateCape"));
        var mappings=Map.of(renderer.name,GENERATED+"Motion",math,GENERATED+"Math",
                "net/minecraft/client/network/AbstractClientPlayerEntity",SELF+"$MotionPlayer",
                "net/minecraft/client/render/entity/state/PlayerEntityRenderState",SELF+"$MotionState");
        var generated=define(renderer,mappings);
        var update=generated.getMethod("updateCape",MotionPlayer.class,MotionState.class,float.class);
        var lerpD=safeMath.getMethod("lerp",double.class,double.class,double.class);
        var lerpF=safeMath.getMethod("lerp",float.class,float.class,float.class);
        var yaw=safeMath.getMethod("lerpAngleDegrees",float.class,float.class,float.class);
        var random=new Random(22_17);
        for (int i=0;i<2000;i++) {
            var p=new MotionPlayer();
            for (var f:MotionPlayer.class.getFields()) {
                if (f.getType()==double.class) f.setDouble(p,random.nextDouble()*20-10);
                else f.setFloat(p,random.nextFloat()*720-360);
            }
            var state=new MotionState(); state.gliding=random.nextFloat(); float partial=random.nextFloat();
            update.invoke(null,p,state,partial);
            double dx=(double)lerpD.invoke(null,(double)partial,p.prevCapeX,p.capeX)-(double)lerpD.invoke(null,(double)partial,p.prevX,p.x);
            double dy=(double)lerpD.invoke(null,(double)partial,p.prevCapeY,p.capeY)-(double)lerpD.invoke(null,(double)partial,p.prevY,p.y);
            double dz=(double)lerpD.invoke(null,(double)partial,p.prevCapeZ,p.capeZ)-(double)lerpD.invoke(null,(double)partial,p.prevZ,p.z);
            var actual=RigidCloak.motion(dx,dy,dz,(float)yaw.invoke(null,partial,p.prevBodyYaw,p.bodyYaw),
                    (float)lerpF.invoke(null,partial,p.prevStrideDistance,p.strideDistance),
                    (float)lerpF.invoke(null,partial,p.lastDistanceMoved,p.distanceMoved),state.gliding);
            bits(actual.vertical(),state.field_53536,"Delegated cape vertical");
            bits(actual.forward(),state.field_53537,"Delegated cape forward");
            bits(actual.sideways(),state.field_53538,"Delegated cape sideways");
        }
    }
    private void capeAttachment(Path mc) throws Exception {
        var n=node(source(mc,"net/minecraft/client/render/entity/model/PlayerCapeModel"));
        n.methods.removeIf(m->!m.name.equals("setAngles")||!m.desc.equals("(Lnet/minecraft/client/render/entity/state/PlayerEntityRenderState;)V"));
        n.interfaces.clear(); constructor(n);
        var generated=define(n,Map.of(n.name,GENERATED+"Cape",PART,SELF+"$CapePart",
                "net/minecraft/client/render/entity/model/BipedEntityModel",SELF+"$BipedStub",
                "net/minecraft/client/render/entity/state/PlayerEntityRenderState",SELF+"$MotionState",
                "net/minecraft/client/render/entity/state/BipedEntityRenderState",SELF+"$MotionState"));
        var instance=generated.getConstructor().newInstance(); var cape=new CapePart();
        var capeField=generated.getField("cape"); capeField.setAccessible(true); capeField.set(instance,cape);
        var set=generated.getMethod("setAngles",MotionState.class);
        var random=new Random(64_32); float maxError=0;
        for (int i=0;i<1000;i++) {
            var state=new MotionState(); state.field_53536=random.nextFloat()*60-15; state.field_53537=random.nextFloat()*150; state.field_53538=random.nextFloat()*40-20;
            set.invoke(instance,state);
            var expected=new Matrix4f().translate(0,0,2f/16f).rotateY((float)Math.PI).rotate(cape.rotation);
            var actual=matrix(RigidCloak.modernAttachment(new RigidCloak.Motion(state.field_53536,state.field_53537,state.field_53538)));
            var a=actual.get(new float[16]); var b=expected.get(new float[16]);
            for (int j=0;j<16;j++) maxError=Math.max(maxError,Math.abs(a[j]-b[j]));
            compareMatrix(actual,expected,0.000002f,"Delegated cape rotation product");
        }
        evidence.put("capeRotationProductMaximumMatrixError",maxError);
    }
    public static void main(String[] args) throws Exception {
        Path root=Path.of(args[0]),bridges=Path.of(args[1]);
        Path base=root.resolve("fabric-mod/.gradle/loom-cache/minecraftMaven/net/minecraft");
        Path mc,common;
        try (var paths=Files.walk(base)) { mc=paths.filter(p->p.toString().contains("minecraft-clientOnly")&&p.toString().endsWith(".jar")&&p.toString().contains("build.8")).findFirst().orElseThrow(); }
        try (var paths=Files.walk(base)) { common=paths.filter(p->p.toString().contains("minecraft-common")&&p.toString().endsWith(".jar")&&p.toString().contains("build.8")).findFirst().orElseThrow(); }
        Path bridge=bridges.resolve("1.21.4/modern-0.1.0-SNAPSHOT-all-nomappings.jar"),lunar=bridges.resolve("1.21.4/lunar.jar");
        var oracle=new OriginalRigidOracle();
        for (var jar:List.of(root.resolve("lunar-original.jar"),mc,common,bridge,lunar,bridges.resolve("modern-0.1.0-SNAPSHOT-all-nomappings.jar")))
            oracle.evidence.put(jar.toString(),fileHash(jar));
        oracle.geometry(mc); oracle.wings(bridge,lunar); oracle.pose(mc); oracle.motion(mc,common); oracle.capeAttachment(mc);
        oracle.source(bridges.resolve("modern-0.1.0-SNAPSHOT-all-nomappings.jar"),"com/moonsworth/lunar/gvvzshxylkgckr/rxgilqkqhplapa/dpndaqsekumsnj/dtudxzdrdcvkve/qfqxqmcfezcjsq");
        for (var primary:List.of(
                "com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC",
                "com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO/RRHICHRIRRRCORIIIOICHIOIROCCRO",
                "com/moonsworth/lunar/client/CCIHRCIHIIRIRCCRORROORHRRRICCC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/HRIIORRRCCIIHRRIOHOHHIHROCIOHI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC",
                "com/moonsworth/lunar/client/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC"))
            oracle.source(root.resolve("lunar-original.jar"),primary);
        oracle.source(mc,"net/minecraft/client/render/entity/feature/CapeFeatureRenderer");
        oracle.source(bridge,"com/moonsworth/lunar/IHIRRHORRRRHICCOHOHORCHIHHHIOO/ORCOIHCCICICIHRCCCCHHHRICHHICI/CICOHIIRRHHIIHRROHOICOCRHHHHOO/ROHIOOCICRORHRCIHHHHHHRICCCRRC/ROHIOOCICRORHRCIHHHHHHRICCCRRC");
        oracle.evidence.put("assertions",assertions);
        oracle.evidence.put("scope","Supplemental bridge and delegated Minecraft 1.21.4 bytecode; parity to absent main-JAR implementations is unestablished");
        var output=root.resolve("fabric-mod/build/rigid-check/original-bytecode-evidence.json"); Files.createDirectories(output.getParent());
        Files.writeString(output,new GsonBuilder().setPrettyPrinting().create().toJson(oracle.evidence)+"\n");
        System.out.println("Rigid bytecode checks passed: "+assertions+" assertions; evidence: "+output);
    }
}
