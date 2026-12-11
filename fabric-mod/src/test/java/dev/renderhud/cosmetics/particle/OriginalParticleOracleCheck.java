package dev.renderhud.cosmetics.particle;

import com.google.gson.*;
import java.io.*;
import java.lang.reflect.*;
import java.nio.file.*;
import java.util.*;
import java.util.jar.*;
import javax.vecmath.*;
import org.objectweb.asm.*;
import dev.renderhud.cosmetics.particle.ParticleMath.Vec3;

/** Executes original particle bytecode. Only game linkage/static renderer setup and RNG plumbing
 * are isolated; component callbacks, parser, phase ordering and arithmetic remain original bytecode. */
public final class OriginalParticleOracleCheck {
    private static final String SELF=OriginalParticleOracleCheck.class.getName().replace('.','/');
    private static final String PREFIX="com/moonsworth/lunar/client/HRRIHIOIRHRCOCIHRHIRIHRROCOOHI/";
    private static final String RANDOM="java/util/concurrent/ThreadLocalRandom";
    private static final String BRIDGE=CollisionOracleBridge.class.getName().replace('.','/');
    private static final String NATIVE="com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/";
    private static final Map<String,String> BRIDGES=Map.of(
        NATIVE+"OOCOIOIHCHOOHHROIHHRIRHIOCCOHO",BRIDGE,
        NATIVE+"CIOOHHCHIIHOOIIRRIIHHRCOICOIOC",BRIDGE+"$Factory",
        NATIVE+"ORRHOCCIOCCOHRHRRCRHRCROROCIOI/HRIOHIIRHHRHHCRORHHIIIICCRRICC$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC",BRIDGE+"$Pos",
        NATIVE+"ORRHOCCIOCCOHRHRRCRHRCROROCIOI/HRIOHIIRHHRHHCRORHHIIIICCRRICC",BRIDGE+"$Pos",
        NATIVE+"ORRHOCCIOCCOHRHRRCRHRCROROCIOI/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC",BRIDGE+"$Box",
        NATIVE+"COCICIOHOOIIHHHIRCHORHIIHOHRIR/HRIIORRRCCIIHRRIOHOHHIHROCIOHI",BRIDGE+"$World",
        NATIVE+"RRHICHRIRRRCORIIIOICHIOIROCCRO/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC",BRIDGE+"$Entity",
        "com/moonsworth/lunar/client/COCRHOOHOCCIIRORRHHCRCHOHHCHCI/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/HRIIORRRCCIIHRRIOHOHHIHROCIOHI/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/CRRRHIIOROHIIOHRHHHRHOHIHCROHC",BRIDGE,
        NATIVE+"ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC",BRIDGE+"$Client");
    private static Random draws;
    public static Random random() { return draws; }
    public static double randomDouble() { return draws.nextDouble(); }
    private static Map<String,String> names;
    private static Loader loader;
    private static int assertions,expressions,scenarios,collisionScenarios,worldScenarios,boundsAssertions;
    private static final JsonObject collisionEvidence=new JsonObject();
    private static int angularMathCases,contextScenarios,contextCorpusScenarios;
    static void require(boolean value,String message) { assertions++;if(!value)throw new AssertionError(message); }
    static void exact(double a,double b,String label) { require(Double.doubleToLongBits(a)==Double.doubleToLongBits(b),label+": "+a+" != "+b); }
    static Class<?> type(String alias)throws Exception { return loader.loadClass(names.get(alias).replace('/','.')); }
    static Object fresh(String alias)throws Exception { return type(alias).getConstructor().newInstance(); }
    static Object field(Object o,String name)throws Exception { Field f=o.getClass().getField(name);return f.get(o); }
    static void put(Object o,String name,Object v)throws Exception { o.getClass().getField(name).set(o,v); }
    static Method method(Class<?> type,Class<?> result,Class<?>... args) {
        return Arrays.stream(type.getMethods()).filter(m->m.getReturnType()==result&&Arrays.equals(m.getParameterTypes(),args)).findFirst().orElseThrow(()->new AssertionError("method "+type+" "+Arrays.toString(args)));
    }
    @SuppressWarnings("unchecked") static Map<String,Object> variables(Object parser)throws Exception { return (Map<String,Object>)field(parser,"IICRIIOHRCCIRHCCRCOCHCOIRORROO"); }
    static void setVariable(Object variable,double value)throws Exception { variable.getClass().getMethod("set",double.class).invoke(variable,value); }
    static void componentDecode(Object component,JsonElement json,Object parser)throws Exception { method(component.getClass(),type("Source59"),JsonElement.class,type("Source103")).invoke(component,json,parser); }
    public static void main(String[] args)throws Exception {
        Path root=Path.of(args[0]);names=new HashMap<>();
        JsonObject map=JsonParser.parseString(Files.readString(root.resolve("fabric-mod/build/particle-source/map.json"))).getAsJsonObject();
        for(var e:map.entrySet())names.put(e.getKey(),e.getValue().getAsString().replace('.','/'));
        try(JarFile jar=new JarFile(root.resolve("lunar-original.jar").toFile())) {
            loader=new Loader(jar);
            loadOriginalBounds(Path.of(args[1]));
            loadOriginalPosition(jar);
            JsonArray corpus=JsonParser.parseString(Files.readString(root.resolve("fabric-mod/build/particle-source/corpus.json"))).getAsJsonArray();
            if(args.length<3||!args[2].equals("contexts")) {
                expressionChecks(corpus);runtimeChecks(corpus);curveChecks(corpus);tintChecks(corpus);uvChecks(corpus);
                collisionChecks();worldChecks(corpus);
            }
            angularMathChecks();contextChecks(corpus);
        }
        JsonObject report=new JsonObject();report.addProperty("assertions",assertions);report.addProperty("expressions",expressions);report.addProperty("runtimeScenarios",scenarios);
        report.addProperty("collisionScenarios",collisionScenarios);report.addProperty("worldCorpusScenarios",worldScenarios);report.addProperty("boundsAssertions",boundsAssertions);
        report.add("collisionEvidence",collisionEvidence);
        report.addProperty("angularMathCases",angularMathCases);report.addProperty("contextScenarios",contextScenarios);report.addProperty("contextCorpusScenarios",contextCorpusScenarios);
        report.addProperty("nativeWorldExecuted",false);
        report.addProperty("authority","lunar-original.jar original bytecode; isolated game linkage and controlled random draws");
        Files.writeString(root.resolve("fabric-mod/build/particle-check/"+(args.length>2?"contexts-oracle.json":"oracle.json")),new GsonBuilder().setPrettyPrinting().create().toJson(report));
        System.out.println("Particle original-bytecode oracle: "+assertions+" assertions; "+expressions+" expressions; "+scenarios+" runtime scenarios; "+collisionScenarios+" collision cases; "+worldScenarios+" world corpus scenarios; "+angularMathCases+" angular math cases; "+contextScenarios+" context scenarios; "+contextCorpusScenarios+" context corpus scenarios");
    }
    static JsonObject wrap(JsonObject effect) { JsonObject o=new JsonObject();o.add("particle_effect",effect);return o; }
    static void expressionChecks(JsonArray corpus)throws Exception {
        List<ParticleExpression> all=new ArrayList<>();
        for(var e:corpus) { ParticleScheme s=ParticleScheme.decode(wrap(e.getAsJsonObject()));for(var c:s.components())all.addAll(c.expressions().values());for(var c:s.curves()) { all.add(c.input());all.add(c.range());all.addAll(c.nodes()); } }
        for(String text:List.of("2+3>4","10-3-2","2^3^2","0.000001?2:3","!0.000001","return 2; 5","math.random(2,7,32)","math.lerprotate(170,-170,0.25)","math.clamp(3,4,2)","0 && math.random()"))all.add(ParticleExpression.compile(text));
        Method parse=type("Source103").getMethod("RCOHRHHHOCIIHIHROHIRCICORCCCIC",String.class),get=type("Source102").getMethod("get");
        for(ParticleExpression expression:all) {
            Object parser=fresh("Source103"),original=parse.invoke(parser,expression.source());Map<String,Object> vars=variables(parser);
            for(int n=0;n<7;n++) {
                Map<String,Double> values=new LinkedHashMap<>();int i=0;
                for(String name:new TreeSet<>(vars.keySet())) { double v=(n-2)*.133+(++i)*.077;setVariable(vars.get(name),v);values.put(name,v); }
                draws=new Random(n+19);double a=(double)get.invoke(original);
                double b=expression.evaluate(new ParticleExpression.Context(values,new ParticleCheck.Draws(n+19)));
                exact(a,b,"expression "+expression.source());
                for(var e:vars.entrySet())exact((double)e.getValue().getClass().getMethod("doubleValue").invoke(e.getValue()),values.getOrDefault(e.getKey(),0d),"assignment "+expression.source());
            }
            expressions++;
        }
    }
    record Original(Object emitter,Object scheme,Object parser) { }
    @SuppressWarnings("unchecked") static Original original(JsonObject effect,long seed)throws Exception {
        draws=new Random(seed);Object scheme=fresh("Source94"),parser=field(scheme,"RRRCCIRRHHCORHCHICOIOROORORRHH");
        if(effect.has("curves"))for(var e:effect.getAsJsonObject("curves").entrySet()) {
            Object curve=fresh("Source55");method(type("Source55"),void.class,JsonObject.class,type("Source103")).invoke(curve,e.getValue(),parser);
            ((Map<String,Object>)field(scheme,"OCIHCIHIRRRCHOOOIIRROHROOHCIOH")).put(e.getKey(),curve);
        }
        List<Object> components=(List<Object>)field(scheme,"CCCICCRHORIRCCORRRCIHCIOIICOII");
        for(var e:effect.getAsJsonObject("components").entrySet()) {
            String alias=e.getKey().replace(':','_');
            if(alias.startsWith("blockbuster_"))continue;
            if(alias.equals("minecraft_particle_appearance_billboard"))alias="Source61";
            if(alias.equals("minecraft_particle_appearance_tinting"))alias="Source62";
            if(!names.containsKey(alias))continue;
            Object component=fresh(alias);componentDecode(component,e.getValue(),parser);components.add(component);
        }
        type("Source94").getMethod("setup").invoke(scheme);Object emitter=fresh("Source96");method(type("Source96"),void.class,type("Source94")).invoke(emitter,scheme);
        return new Original(emitter,scheme,parser);
    }
    @SuppressWarnings("unchecked") static List<Object> particles(Original o)throws Exception { return (List<Object>)field(o.emitter,"ICHHHOOCOOHOIRCOHCCRIRIHRICCHI"); }
    static void runtimeChecks(JsonArray corpus)throws Exception {
        List<JsonObject> effects=new ArrayList<>();for(var e:corpus)effects.add(e.getAsJsonObject());
        effects.add(wrap(ParticleCheck.scheme("{\"minecraft:emitter_rate_instant\":{\"num_particles\":2},\"minecraft:emitter_lifetime_once\":{\"active_time\":0.1},\"minecraft:particle_lifetime_expression\":{\"max_lifetime\":5},\"minecraft:particle_initial_speed\":[2,3,9],\"minecraft:particle_motion_dynamic\":{\"linear_acceleration\":[1,2,3],\"linear_drag_coefficient\":0.2}}").source().getAsJsonObject("particle_effect")).getAsJsonObject("particle_effect"));
        for(String shape:List.of("point","disc","sphere","box"))for(boolean surface:List.of(false,true)) {
            JsonObject effect=ParticleCheck.scheme("{\"minecraft:emitter_rate_instant\":{\"num_particles\":3},\"minecraft:particle_lifetime_expression\":{\"max_lifetime\":1},\"minecraft:emitter_shape_"+shape+"\":{\"offset\":[1.1,2.3,-0.7],\"radius\":2.3,\"half_dimensions\":[1.2,2.1,3.4],\"plane_normal\":[1.2,-3.4,0.7],\"surface_only\":"+surface+",\"direction\":\"inwards\"}}").source().getAsJsonObject("particle_effect");effects.add(effect);
        }
        for(JsonObject effect:effects)for(int transform=0;transform<2;transform++) {
            long seed=489;Original o=original(effect,seed);ParticleRuntime port=new ParticleRuntime(ParticleScheme.decode(wrap(effect)),new ParticleCheck.Draws(seed),ParticleCheck.owner());
            for(int tick=0;tick<70;tick++) {
                if(transform==1) {
                    float angle=tick*.031f;Matrix3f matrix=new Matrix3f();matrix.rotY(angle);
                    Vector3d current=new Vector3d(tick*.02,.3,-tick*.03),previous=new Vector3d((tick-1)*.02,.3,-(tick-1)*.03);
                    ((Vector3d)field(o.emitter,"OCHCCIOOOROCOIOIOCCRCIHCOORHCR")).set(current);((Vector3d)field(o.emitter,"ORHICCRRHICRHCCHICCIRIOOCRHCIC")).set(previous);
                    ((Matrix3f)field(o.emitter,"HHIHHRRRIICOCCRICRCRHOCICRORCO")).set(matrix);
                    port.owner(new ParticleRuntime.Owner(new Vec3(current.x,current.y,current.z),new Vec3(previous.x,previous.y,previous.z),new ParticleMath.Matrix(matrix.m00,matrix.m01,matrix.m02,matrix.m10,matrix.m11,matrix.m12,matrix.m20,matrix.m21,matrix.m22),1,Map.of(),ParticleRuntime.Environment.NO_WORLD));
                }
                type("Source96").getMethod("update").invoke(o.emitter);port.tick();compare(o,port,effect.get("id")==null?"synthetic":effect.get("id").getAsString());
                // Both original and portable steady callbacks see the same deliberately unrefreshed expression context.
                Object rate=component(o,"minecraft_emitter_rate_steady");if(rate!=null)type("minecraft_emitter_rate_steady").getMethod("OOCOIOIHCHOOHHROIHHRIRHIOCCOHO",type("Source96"),float.class).invoke(rate,o.emitter,.25f);
                port.postPhase(.25f);compare(o,port,"post phase");
            }
            scenarios++;
        }
    }
    @SuppressWarnings("unchecked") static Object component(Original o,String alias)throws Exception { for(Object c:(List<Object>)field(o.scheme,"CCCICCRHORIRCCORRRCIHCIOIICOII"))if(type(alias).isInstance(c))return c;return null; }
    static void compare(Original o,ParticleRuntime port,String label)throws Exception {
        require((int)field(o.emitter,"CRIORHCCRRCCOOIRICOIHHRRRRHHRH")==port.ageTicks(),"age "+label);
        require((boolean)field(o.emitter,"playing")==port.playing(),"playing "+label);exact((double)field(o.emitter,"RCCHCHOHROHOOCHRRHOHOIOICHORHO"),port.requestedSpawns(),"spawns "+label);
        List<Object> original=particles(o);List<ParticleRuntime.State> state=port.states();require(original.size()==state.size(),"count "+label+" "+original.size()+" != "+state.size());
        for(int i=0;i<state.size();i++) {
            Object a=original.get(i);var b=state.get(i);vector((Vector3d)field(a,"CIRRIORIRRIRHORIHCHCRHIRHIRHRC"),b.position(),label);vector((Vector3d)field(a,"CICOCHHIOIOCCOIIRRCCICHRRIHRHR"),b.previousPosition(),label);
            vector((Vector3f)field(a,"RIHRCCOHIOHCIOCRHRICCHRIROCRIO"),b.velocity(),label);vector((Vector3f)field(a,"IOIHRIRCIRCCCOOOIRHOCOIOIRRRRC"),b.acceleration(),label);exact((float)field(a,"rotation"),b.rotation(),"rotation "+label);
            require((int)field(a,"lifetime")==b.lifetimeTicks(),"lifetime "+label);require((int)field(a,"CRIORHCCRRCCOOIRICOIHHRRRRHHRH")==b.ageTicks(),"particle age "+label);
        }
    }
    static void vector(Vector3d a,Vec3 b,String label) { exact(a.x,b.x(),label+" x");exact(a.y,b.y(),label+" y");exact(a.z,b.z(),label+" z"); }
    static void vector(Vector3f a,Vec3 b,String label) { exact(a.x,b.x(),label+" vx");exact(a.y,b.y(),label+" vy");exact(a.z,b.z(),label+" vz"); }
    static void curveChecks(JsonArray corpus)throws Exception {
        Method decode=method(type("Source55"),void.class,JsonObject.class,type("Source103")),sample=type("Source55").getMethod("IRRCCOORHCOHRCOICHIIIHIHCOOCCC");
        for(var e:corpus) { JsonObject effect=e.getAsJsonObject();if(!effect.has("curves"))continue;ParticleScheme port=ParticleScheme.decode(wrap(effect));
            for(var curve:port.curves()) { Object original=fresh("Source55"),parser=fresh("Source103");decode.invoke(original,effect.getAsJsonObject("curves").get(curve.name()),parser);
                for(int i=0;i<80;i++) { Map<String,Double> values=new HashMap<>();for(var v:variables(parser).entrySet()) { double n=(i-25)/13d;setVariable(v.getValue(),n);values.put(v.getKey(),n); }exact((double)sample.invoke(original),curve.sample(new ParticleExpression.Context(values,new ParticleCheck.Draws(0))),"curve "+curve.name()); }
            }
        }
    }
    static void tintChecks(JsonArray corpus)throws Exception {
        for(var e:corpus) { ParticleScheme scheme=ParticleScheme.decode(wrap(e.getAsJsonObject()));var c=scheme.component("minecraft:particle_appearance_tinting");if(c==null)continue;
            Object base=fresh("Source62"),parser=fresh("Source103");componentDecode(base,c.source(),parser);Object color=field(base,"OIIRCIOOCORICIORHHHCICOICIHHOH");
            for(int i=0;i<20;i++) { Map<String,Double> values=new HashMap<>();for(var v:variables(parser).entrySet()) { double n=(i-4)/9d;setVariable(v.getValue(),n);values.put(v.getKey(),n); }
                draws=new Random(0);Object particle=fresh("Source97");method(type("Source63"),void.class,type("Source97")).invoke(color,particle);
                var p=ParticleTint.sample(c,"color",new ParticleExpression.Context(values,new ParticleCheck.Draws(0)));
                exact((float)field(particle,"RRIOIIOHCHIIRCHIIHOORCOCHHCHHO"),p.red(),"red");exact((float)field(particle,"IIHCIIRRHOOIHIROOCHOHROHIOCRIH"),p.green(),"green");exact((float)field(particle,"ROCIRHRCCIRCOIIIHOOOICCCRCCIHI"),p.blue(),"blue");exact((float)field(particle,"OHHICHHOHHROCCHHCOROORCOHIRIOI"),p.alpha(),"alpha");
            }
        }
    }
    @SuppressWarnings("unchecked") static void uvChecks(JsonArray corpus)throws Exception {
        // UV/size method is kept verbatim from the original base billboard; native matrix assembly is not exercised here.
        Method sample=method(type("Source61"),void.class,type("Source97"),float.class);
        Method quad=ParticleRuntime.class.getDeclaredMethod("quad",ParticleScheme.Component.class,ParticleRuntime.Particle.class,ParticleRuntime.View.class);quad.setAccessible(true);
        Field variables=ParticleRuntime.class.getDeclaredField("variables");variables.setAccessible(true);
        for(var e:corpus) { ParticleScheme scheme=ParticleScheme.decode(wrap(e.getAsJsonObject()));Object parser=fresh("Source103"),billboard=fresh("Source61");componentDecode(billboard,scheme.component("minecraft:particle_appearance_billboard").source(),parser);
            draws=new Random(8);Object p=fresh("Source97");put(p,"lifetime",41);put(p,"CRIORHCCRRCCOOIRICOIHHRRRRHHRH",13);
            ParticleCheck.Draws rng=new ParticleCheck.Draws(8);ParticleRuntime runtime=new ParticleRuntime(scheme,rng,ParticleCheck.owner());
            ParticleRuntime.Particle portParticle=new ParticleRuntime.Particle();portParticle.age=13;portParticle.lifetime=41;
            for(var v:variables(parser).values())setVariable(v,.75);Map<String,Double> portVars=(Map<String,Double>)variables.get(runtime);for(String name:variables(parser).keySet())portVars.put(name,.75);
            draws=new Random(9);rng.source.setSeed(9);sample.invoke(billboard,p,.5f);
            var q=(ParticleRuntime.Quad)quad.invoke(runtime,scheme.component("minecraft:particle_appearance_billboard"),portParticle,ParticleCheck.view(.5f));
            float[] source=new float[6];int i=0;
            for(String name:List.of("w","h","ROOICIHCOCCRIIIOCOORCHOOHOORCH","IIOOORHRIICIICIRORCCRIHRIRRCRH","IRIIRCRHIRHRHHCOCCIIOCRIRIHCII","IRHHOOOHHHHHHOHHOHOCICHOOHIIHC")) { Field f=type("Source61").getDeclaredField(name);f.setAccessible(true);source[i++]=f.getFloat(billboard); }
            String mode=scheme.component("minecraft:particle_appearance_billboard").text("facing_camera_mode","lookat_xyz");boolean look=mode.equals("lookat_xyz")||mode.equals("lookat_y");
            exact((look?-source[0]:source[0])*.5f,q.vertices().get(0).corner().x(),"billboard width");exact(-source[1]*.5f,q.vertices().get(0).corner().y(),"billboard height");
            float tw=(int)field(billboard,"OOIORCOHOIOHRCIHRCOOCRIORCRCHH"),th=(int)field(billboard,"CIIROCHRRCCHHIIIRRRHCOROORHHIO");
            exact(source[2]/tw,q.vertices().get(0).u(),"U1");exact(source[3]/th,q.vertices().get(0).v(),"V1");exact(source[4]/tw,q.vertices().get(2).u(),"U2");exact(source[5]/th,q.vertices().get(2).v(),"V2");
        }
    }
    static void loadOriginalBounds(Path jarPath)throws Exception {
        byte[] selected=null;String[] parameter={null};
        try(JarFile modern=new JarFile(jarPath.toFile())) {
            for(var entry:Collections.list(modern.entries())) {
                if(!entry.getName().endsWith(".class"))continue;byte[] bytes;try(var in=modern.getInputStream(entry)) { bytes=in.readAllBytes(); }
                if(!new String(bytes,java.nio.charset.StandardCharsets.ISO_8859_1).contains("bridge$calculateYOffset"))continue;
                new ClassReader(bytes).accept(new ClassVisitor(Opcodes.ASM9) {
                    @Override public MethodVisitor visitMethod(int access,String n,String desc,String sig,String[] exceptions) {
                        if(n.equals("bridge$calculateYOffset")&&(access&Opcodes.ACC_ABSTRACT)==0)parameter[0]=org.objectweb.asm.Type.getArgumentTypes(desc)[0].getInternalName();return null;
                    }
                },ClassReader.SKIP_CODE);
                if(parameter[0]!=null) { selected=bytes;break; }
            }
        }
        require(selected!=null,"original modern bridge concrete axis clipping bytecode found");
        ClassReader selectedReader=new ClassReader(selected);String original=selectedReader.getClassName(),contract=parameter[0];
        collisionEvidence.addProperty("axisClipBytecodeClass",original);collisionEvidence.addProperty("axisClipJar",jarPath.toString());
        collisionEvidence.addProperty("axisClipBytecodeSha256",HexFormat.of().formatHex(java.security.MessageDigest.getInstance("SHA-256").digest(selected)));
        String generated=BRIDGE+"$OriginalBounds",base=BRIDGE+"$Box";
        ClassWriter out=new ClassWriter(ClassWriter.COMPUTE_MAXS);
        out.visit(Opcodes.V17,Opcodes.ACC_PUBLIC,generated,null,base,null);
        MethodVisitor ctor=out.visitMethod(Opcodes.ACC_PUBLIC,"<init>","(DDDDDD)V",null,null);ctor.visitCode();ctor.visitVarInsn(Opcodes.ALOAD,0);
        for(int i=1;i<=11;i+=2)ctor.visitVarInsn(Opcodes.DLOAD,i);
        ctor.visitMethodInsn(Opcodes.INVOKESPECIAL,base,"<init>","(DDDDDD)V",false);ctor.visitInsn(Opcodes.RETURN);ctor.visitMaxs(0,0);ctor.visitEnd();
        {
            selectedReader.accept(new ClassVisitor(Opcodes.ASM9) {
                @Override public MethodVisitor visitMethod(int access,String n,String desc,String sig,String[] exceptions) {
                    if(!n.matches("bridge\\$calculate[XYZ]Offset"))return null;
                    MethodVisitor target=out.visitMethod(Opcodes.ACC_PUBLIC,n,desc.replace(contract,base),null,null);
                    return new MethodVisitor(Opcodes.ASM9,target) {
                        @Override public void visitMethodInsn(int op,String owner,String method,String d,boolean itf) {
                            super.visitMethodInsn(op==Opcodes.INVOKEINTERFACE?Opcodes.INVOKEVIRTUAL:op,owner.equals(original)||owner.equals(contract)?base:owner,method,d.replace(contract,base),false);
                        }
                        @Override public void visitFrame(int type,int count,Object[] local,int size,Object[] stack) { super.visitFrame(type,count,map(local),size,map(stack)); }
                        Object[] map(Object[] input) { if(input==null)return null;Object[] a=input.clone();for(int i=0;i<a.length;i++)if(a[i] instanceof String s)a[i]=s.equals(original)||s.equals(contract)?base:s;return a; }
                    };
                }
            },ClassReader.SKIP_DEBUG);
        }
        out.visitEnd();Class<?> bounds=loader.define(generated.replace('/','.'),out.toByteArray());
        CollisionOracleBridge.boxConstructor=bounds.getConstructor(double.class,double.class,double.class,double.class,double.class,double.class);
        Random r=new Random(723);
        for(int i=0;i<12000;i++) {
            double[] p=new double[12];for(int j=0;j<p.length;j++)p[j]=(r.nextInt(33)-16)*.125;
            Aabb a=new Aabb(p[0],p[1],p[2],p[3],p[4],p[5]),b=new Aabb(p[6],p[7],p[8],p[9],p[10],p[11]);
            var originalBox=CollisionOracleBridge.box(p[0],p[1],p[2],p[3],p[4],p[5]);var moving=CollisionOracleBridge.box(p[6],p[7],p[8],p[9],p[10],p[11]);
            for(double amount:new double[]{0,-0d,-10,-.2,.2,10}) {
                exact(originalBox.bridge$calculateXOffset(moving,amount),a.calculateXOffset(b,amount),"original bridge X");
                exact(originalBox.bridge$calculateYOffset(moving,amount),a.calculateYOffset(b,amount),"original bridge Y");
                exact(originalBox.bridge$calculateZOffset(moving,amount),a.calculateZOffset(b,amount),"original bridge Z");boundsAssertions+=3;
            }
        }
    }
    static void loadOriginalPosition(JarFile jar)throws Exception {
        String original=NATIVE+"ORRHOCCIOCCOHRHRRCRHRCROROCIOI/HRIOHIIRHHRHHCRORHHIIIICCRRICC$CIOOHHCHIIHOOIIRRIIHHRCOICOIOC",base=BRIDGE+"$Pos",generated=BRIDGE+"$OriginalPosition";
        ClassWriter out=new ClassWriter(ClassWriter.COMPUTE_MAXS);out.visit(Opcodes.V17,Opcodes.ACC_PUBLIC,generated,null,base,null);
        MethodVisitor ctor=out.visitMethod(Opcodes.ACC_PUBLIC,"<init>","(III)V",null,null);ctor.visitCode();ctor.visitVarInsn(Opcodes.ALOAD,0);
        for(int i=1;i<=3;i++)ctor.visitVarInsn(Opcodes.ILOAD,i);ctor.visitMethodInsn(Opcodes.INVOKESPECIAL,base,"<init>","(III)V",false);ctor.visitInsn(Opcodes.RETURN);ctor.visitMaxs(0,0);ctor.visitEnd();
        try(var in=jar.getInputStream(jar.getJarEntry(original+".class"))) {
            new ClassReader(in).accept(new ClassVisitor(Opcodes.ASM9) {
                @Override public MethodVisitor visitMethod(int access,String n,String desc,String sig,String[] exceptions) {
                    if(!n.equals("OCOIRIOIHHHOOIRICRIOCRORIIOROI"))return null;
                    return new MethodVisitor(Opcodes.ASM9,out.visitMethod(Opcodes.ACC_PUBLIC,n,desc,null,null)) {
                        @Override public void visitMethodInsn(int op,String owner,String method,String d,boolean itf) { super.visitMethodInsn(owner.equals(original)?Opcodes.INVOKEVIRTUAL:op,owner.equals(original)?base:owner,method,d,owner.equals(original)?false:itf); }
                    };
                }
            },ClassReader.SKIP_DEBUG);
        }
        out.visitEnd();CollisionOracleBridge.posConstructor=loader.define(generated.replace('/','.'),out.toByteArray()).getConstructor(int.class,int.class,int.class);
        for(double p:new double[]{-32.001,-32,-16.001,-16,-1.001,-1,-.001,-0d,0,.001,.999,16.001,Integer.MAX_VALUE,((double)Integer.MIN_VALUE)-1}) {
            var pos=CollisionOracleBridge.HIROCRRRRIOROOOCOHRIHICHCIRRIC().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(0,0,0);pos.OCOIRIOIHHHOOIRICRIOCRORIIOROI(p,p,p);
            require(new WorldQuery.BlockPos(pos.x,pos.y,pos.z).equals(WorldQuery.BlockPos.floor(new Vec3(p,p,p))),"original destination floor "+p);
        }
        collisionEvidence.addProperty("destinationFloorBytecodeClass",original);
    }
    /** Controlled native answers, never used in production. Same source bridge build-height/chunk gates. */
    static final class Query implements WorldQuery {
        final Object identity=new Object();Object current=new Object();boolean loaded=true;
        boolean missingNegativeChunk;
        List<Aabb> boxes=List.of(new Aabb(-32,-1,-32,32,0,32),new Aabb(1,-32,-32,2,32,32),new Aabb(-32,-32,1,32,32,2));
        final List<Object> calls=new ArrayList<>();int boxCalls,loadedCalls;
        public Object worldIdentity() { return identity; }
        public Object currentWorldIdentity() { calls.add("identity");return current; }
        public boolean isBlockLoaded(WorldQuery.BlockPos p) { calls.add(p);loadedCalls++;return loaded&&p.y()>=-64&&p.y()<320&&(!missingNegativeChunk||(p.x()>>4)!=-1&&(p.z()>>4)!=-1); }
        public List<Aabb> collisionBoxes(Aabb bounds) { calls.add(bounds);boxCalls++;return boxes; }
    }
    static ParticleRuntime.Owner worldOwner(Query q) { return new ParticleRuntime.Owner(Vec3.ZERO,Vec3.ZERO,ParticleMath.Matrix.IDENTITY,1,Map.of(),ParticleRuntime.Environment.WORLD,q); }
    static CollisionOracleBridge.World bind(Original o,Query query)throws Exception {
        var world=new CollisionOracleBridge.World(query);put(o.emitter,"IRRHIRHROIICOICCIOHORHOHRORCHH",world);
        CollisionOracleBridge.currentQuery=query;
        CollisionOracleBridge.current=query.current==query.identity?world:query.current==null?null:new CollisionOracleBridge.World(query);return world;
    }
    static void calls(Query original,Query port,String label) {
        require(original.calls.equals(port.calls),"native calls "+label+": "+original.calls+" != "+port.calls);original.calls.clear();port.calls.clear();
    }
    static void collisionChecks()throws Exception {
        Method callback=type("minecraft_particle_motion_collision").getMethod("OOCOIOIHCHOOHHROIHHRIRHIOCCOHO",type("Source96"),type("Source97"));
        Method portCallback=ParticleRuntime.class.getDeclaredMethod("collision",ParticleScheme.Component.class,ParticleRuntime.Particle.class);portCallback.setAccessible(true);
        Random r=new Random(359);
        int contacts=0,expirations=0,zeroQueries=0,farSkips=0,identitySkips=0,unloadedSkips=0;
        for(int i=0;i<1400;i++) {
            boolean expire=i%7==0,manual=i%23==0,local=i%3==0,rotate=i%5==0;
            float radius=new float[]{0,.01f,.2f,.5f,-.2f}[i%5],restitution=new float[]{0,.3f,1,1.7f,-1}[i/5%5];
            String enabled=i%9==0?",\"enabled\":\"variable.probe=variable.probe+1; return "+new String[]{"0","0.000001","1","-1"}[i/9%4]+"\"":"";
            ParticleScheme scheme=ParticleCheck.scheme("{\"minecraft:particle_motion_collision\":{\"collision_radius\":"+radius+",\"coefficient_of_restitution\":"+restitution+",\"collision_drag\":0.37,\"expire_on_contact\":"+expire+enabled+"}}");
            Original o=original(scheme.source().getAsJsonObject("particle_effect"),87);
            Query oq=new Query(),pq=new Query();
            if(i%19==0) { oq.current=oq.identity;pq.current=pq.identity; }
            if(i%13==0) { oq.loaded=false;pq.loaded=false; }
            if(i%29==0) { oq.current=null;pq.current=null; }
            bind(o,oq);ParticleRuntime port=new ParticleRuntime(scheme,new ParticleCheck.Draws(87),worldOwner(pq));
            if(i%2==0) {
                Matrix3f m=new Matrix3f();m.rotY(.37f);((Matrix3f)field(o.emitter,"HHIHHRRRIICOCCRICRCRHOCICRORCO")).set(m);
                Vec3 translation=new Vec3(-1.3,.7,-2.1);((Vector3d)field(o.emitter,"OCHCCIOOOROCOIOIOCCRCIHCOORHCR")).set(translation.x(),translation.y(),translation.z());
                port.owner(new ParticleRuntime.Owner(translation,translation,new ParticleMath.Matrix(m.m00,m.m01,m.m02,m.m10,m.m11,m.m12,m.m20,m.m21,m.m22),1,Map.of(),ParticleRuntime.Environment.WORLD,pq));
            }
            draws=new Random(3);Object a=fresh("Source97");var b=new ParticleRuntime.Particle();
            Vec3 before=new Vec3((r.nextInt(17)-8)*.25,(r.nextInt(17)-8)*.25,(r.nextInt(17)-8)*.25);
            Vec3 delta=switch(i%11) { case 0->Vec3.ZERO;case 1->new Vec3(10,0,0);case 2->new Vec3(-10.00001,0,0);case 3->new Vec3(0,0,10.00001);default->new Vec3(r.nextDouble()*4-2,r.nextDouble()*4-2,r.nextDouble()*4-2); };
            if(i%17==0)before=new Vec3(-16.001,-64.001,-32.001);
            if(i%31==0)before=new Vec3(16.001,320.001,32.001);
            if(i==1399) {
                before=new Vec3(.5,.5,.5);delta=new Vec3(1,-1,1);
                List<Aabb> many=new ArrayList<>(Collections.nCopies(5000,new Aabb(40,40,40,41,41,41)));many.addAll(pq.boxes);oq.boxes=pq.boxes=List.copyOf(many);
                collisionEvidence.addProperty("largestOrderedList",many.size());
            }
            b.previous=before;b.position=before.add(delta);b.localPosition=local;b.localRotation=rotate;b.manual=manual;b.collisionDrag=.1f;
            ((Vector3d)field(a,"CICOCHHIOIOCCOIIRRCCICHRRIHRHR")).set(before.x(),before.y(),before.z());((Vector3d)field(a,"CIRRIORIRRIRHORIHCHCRHIRHIRHRC")).set(b.position.x(),b.position.y(),b.position.z());
            put(a,"OICOHRCIORCORICCRRCCRORIHRHRCR",local);put(a,"CROHCOOIOOOIICOORCROHIRCRIOICH",rotate);put(a,"CCHCRIIORIIRIIOCIRIRICIIRCICRR",manual);put(a,"IHOIRHORCCRHHHOCCHOCIHHCCIHOOC",.1f);
            callback.invoke(component(o,"minecraft_particle_motion_collision"),o.emitter,a);portCallback.invoke(port,scheme.component("minecraft:particle_motion_collision"),b);
            compareCollision(a,b,"case "+i);calls(oq,pq,"case "+i);
            if(!enabled.isEmpty())exact((double)variables(o.parser).get("variable.probe").getClass().getMethod("doubleValue").invoke(variables(o.parser).get("variable.probe")),port.variables().get("variable.probe"),"enabled side effects "+i);
            if(i==1399)require(pq.boxCalls==1&&b.collisionDrag!=.1f,"complete 5003-box list reaches last colliders");
            if(b.collisionDrag!=.1f)contacts++;if(b.dead)expirations++;collisionScenarios++;
            if(delta.equals(Vec3.ZERO)&&pq.boxCalls>0)zeroQueries++;
            if((Math.abs(delta.x())>10||Math.abs(delta.y())>10||Math.abs(delta.z())>10)&&pq.loadedCalls==0)farSkips++;
            if(pq.current==pq.identity&&pq.loadedCalls==0)identitySkips++;
            if(pq.loadedCalls>0&&pq.boxCalls==0)unloadedSkips++;
        }
        require(contacts>100&&expirations>10,"actual contact/bounce/expiry cases "+contacts+"/"+expirations);
        require(zeroQueries>0&&farSkips>0&&identitySkips>0&&unloadedSkips>0,"all collision query gates exercised");
        collisionEvidence.addProperty("bounceContacts",contacts);collisionEvidence.addProperty("contactExpirations",expirations);
        collisionEvidence.addProperty("zeroMovementQueries",zeroQueries);collisionEvidence.addProperty("largeMovementEarlyReturns",farSkips);collisionEvidence.addProperty("sameWorldEarlyReturns",identitySkips);collisionEvidence.addProperty("unloadedEarlyReturns",unloadedSkips);
        collisionEvidence.addProperty("componentBytecode",names.get("minecraft_particle_motion_collision"));
        collisionEvidence.addProperty("nativePlumbing","Explicit identity/loading/box fixtures; test AABB constructor/expand/offset; original clipping and floor bytecode");
    }
    static void compareCollision(Object a,ParticleRuntime.Particle b,String label)throws Exception {
        vector((Vector3d)field(a,"CIRRIORIRRIRHORIHCHCRHIRHIRHRC"),b.position,label);vector((Vector3d)field(a,"CICOCHHIOIOCCOIIRRCCICHRRIHRHR"),b.previous,label);
        vector((Vector3f)field(a,"IHIOOOCICOCRIICHOROOOOIIHRRHIO"),new Vec3(b.bounceX,b.bounceY,b.bounceZ),label+" bounce factors");
        exact((float)field(a,"IHOIRHORCCRHHHOCCHOCIHHCCIHOOC"),b.collisionDrag,label+" contact drag");
        require((boolean)field(a,"OICOHRCIORCORICCRRCCRORIHRHRCR")==b.localPosition,label+" local detach");require((boolean)field(a,"RHRRORORCRICCRHROICICHOIRHOOCO")==b.dead,label+" expiry");
    }
    @SuppressWarnings("unchecked") static void worldChecks(JsonArray corpus)throws Exception {
        Field portParticles=ParticleRuntime.class.getDeclaredField("particles");portParticles.setAccessible(true);
        List<JsonObject> effects=new ArrayList<>();for(var e:corpus)effects.add(e.getAsJsonObject());
        for(boolean expire:List.of(false,true))effects.add(ParticleCheck.scheme("{\"minecraft:emitter_rate_instant\":{\"num_particles\":20},\"minecraft:particle_lifetime_expression\":{\"max_lifetime\":4},\"minecraft:emitter_shape_point\":{\"offset\":[0,0.3,0]},\"minecraft:particle_initial_speed\":12,\"minecraft:particle_motion_dynamic\":{\"linear_acceleration\":[0,-10,0]},\"minecraft:particle_motion_collision\":{\"collision_radius\":0.1,\"collision_drag\":0.3,\"coefficient_of_restitution\":0.5,\"expire_on_contact\":"+expire+"}}").source().getAsJsonObject("particle_effect"));
        for(JsonObject effect:effects)for(int mode=0;mode<5;mode++) {
            Original o=original(effect,489);Query oq=new Query(),pq=new Query();bind(o,oq);
            ParticleRuntime port=new ParticleRuntime(ParticleScheme.decode(wrap(effect)),new ParticleCheck.Draws(489),worldOwner(pq));
            for(int tick=0;tick<70;tick++) {
                oq.loaded=pq.loaded=mode!=1;
                oq.missingNegativeChunk=pq.missingNegativeChunk=mode==4;
                oq.current=mode==2||mode==3&&tick<35?oq.identity:null;pq.current=mode==2||mode==3&&tick<35?pq.identity:null;bind(o,oq);
                if(mode==0) {
                    Matrix3f m=new Matrix3f();m.rotY(tick*.031f);Vec3 position=new Vec3(tick*.02,.3,-tick*.03),previous=new Vec3((tick-1)*.02,.3,-(tick-1)*.03);
                    ((Matrix3f)field(o.emitter,"HHIHHRRRIICOCCRICRCRHOCICRORCO")).set(m);((Vector3d)field(o.emitter,"OCHCCIOOOROCOIOIOCCRCIHCOORHCR")).set(position.x(),position.y(),position.z());((Vector3d)field(o.emitter,"ORHICCRRHICRHCCHICCIRIOOCRHCIC")).set(previous.x(),previous.y(),previous.z());
                    port.owner(new ParticleRuntime.Owner(position,previous,new ParticleMath.Matrix(m.m00,m.m01,m.m02,m.m10,m.m11,m.m12,m.m20,m.m21,m.m22),1,Map.of(),ParticleRuntime.Environment.WORLD,pq));
                }
                type("Source96").getMethod("update").invoke(o.emitter);port.tick();compare(o,port,"world "+mode);
                List<ParticleRuntime.Particle> ps=(List<ParticleRuntime.Particle>)portParticles.get(port);List<Object> original=particles(o);
                for(int i=0;i<ps.size();i++)compareCollision(original.get(i),ps.get(i),"world "+mode);
                Object rate=component(o,"minecraft_emitter_rate_steady");if(rate!=null)type("minecraft_emitter_rate_steady").getMethod("OOCOIOIHCHOOHHROIHHRIRHIOCCOHO",type("Source96"),float.class).invoke(rate,o.emitter,.25f);
                port.postPhase(.25f);compare(o,port,"world post");calls(oq,pq,"world phase");
            }
            worldScenarios++;
        }
    }
    static ParticleMath.Matrix matrix(Matrix3f m) { return new ParticleMath.Matrix(m.m00,m.m01,m.m02,m.m10,m.m11,m.m12,m.m20,m.m21,m.m22); }
    static Matrix3f rotation(float angle) {
        Matrix3f x=new Matrix3f(),y=new Matrix3f(),z=new Matrix3f();x.rotX(angle*.31f);y.rotY(angle);z.rotZ(-angle*.7f);x.mul(y);x.mul(z);return x;
    }
    static void angularMathChecks()throws Exception {
        Method axis=type("Source3").getMethod("CIOOHHCHIIHOOIIRRIIHHRCOICOIOC",Matrix3f.class);Random r=new Random(793);
        for(int i=0;i<6000;i++) {
            float[] values=new float[9];for(int j=0;j<9;j++)values[j]=(r.nextFloat()-.5f)*6;
            Matrix3f a=i%3==0?rotation(i*.001f):new Matrix3f(values),previous=rotation(i*-.002f);
            if(i%17==0)previous.setZero();
            if(i%23==0)a.set(new float[]{1,0,0,0,-1,0,0,0,-1});
            if(i%31==0)a.setIdentity();
            if(i%37==0) { previous.m10=previous.m00;previous.m11=previous.m01;previous.m12=previous.m02; }
            Matrix3f inverse=new Matrix3f(a);float[] portInverse=ParticleMatrices.invert(ParticleMatrices.values(matrix(a)));boolean singular=false;
            try { inverse.invert(); }catch(SingularMatrixException expected) { singular=true; }
            require(singular==(portInverse==null),"Matrix3f inverse singular "+i);
            if(!singular)for(int j=0;j<9;j++)exact(ParticleMatrices.values(matrix(inverse))[j],portInverse[j],"Matrix3f inverse "+i+" / "+j);
            Vec3 portAxis=ParticleMatrices.inheritedAxis(matrix(a),matrix(previous));Vector3f originalAxis=null;
            try { Matrix3f p=new Matrix3f(previous);p.invert();Matrix3f delta=new Matrix3f(a);delta.mul(p);originalAxis=(Vector3f)axis.invoke(null,delta); }
            catch(SingularMatrixException expected) { }
            catch(InvocationTargetException e) { if(!(e.getCause() instanceof SingularMatrixException))throw e; }
            require((originalAxis==null)==(portAxis==null),"angular singular catch "+i);if(originalAxis!=null)vector(originalAxis,portAxis,"original inherited axis "+i);
            angularMathCases++;
        }
    }
    static void setContext(Original o,ParticleRuntime runtime,int tick,int mode,boolean absentEntity,Query query)throws Exception {
        Vec3 position=new Vec3(-2.3+tick*.013,.7+tick*.017,-.3-tick*.011),previousPosition=new Vec3(-2.3+(tick-1)*.013,.7+(tick-1)*.017,-.3-(tick-1)*.011);
        Matrix3f rotation=rotation(tick*.071f),previous=rotation((tick-1)*.071f);
        if(mode==1)previous.setZero(); // Exact original singular-inverse early catch.
        if(mode==2) { previous.setIdentity();rotation.set(new float[]{1,0,0,0,-1,0,0,0,-1}); } // delta + I singular.
        Vec3 offset=new Vec3(.123456789123+tick*.001,-.078123456789,.318765432189);
        float width=mode==3?0:.6f+tick*.013f,height=mode==3?0:1.62f+tick*.007f;
        ((Vector3d)field(o.emitter,"OCHCCIOOOROCOIOIOCCRCIHCOORHCR")).set(position.x(),position.y(),position.z());((Vector3d)field(o.emitter,"ORHICCRRHICRHCCHICCIRIOOCRHCIC")).set(previousPosition.x(),previousPosition.y(),previousPosition.z());
        ((Matrix3f)field(o.emitter,"HHIHHRRRIICOCCRICRCRHOCICRORCO")).set(rotation);((Matrix3f)field(o.emitter,"IOHHIRIHRROROHIHRCIICICCOIRIOH")).set(previous);
        ((Vector3d)field(o.emitter,"ROIIIOOCRRRORCCRRCRIOOIOCOOCHR")).set(offset.x(),offset.y(),offset.z());
        put(o.emitter,"RICIOCCIHHCOCCHHIOIHICHOIORIOC",absentEntity?null:new CollisionOracleBridge.Entity(width,height));
        runtime.owner(new ParticleRuntime.Owner(position,previousPosition,matrix(rotation),1,Map.of(),query==null?ParticleRuntime.Environment.NO_WORLD:ParticleRuntime.Environment.WORLD,query,
                absentEntity?ParticleRuntime.ShapeContext.NO_ENTITY:new ParticleRuntime.ShapeContext(width,height),new ParticleRuntime.AngularContext(matrix(previous),offset)));
    }
    static ParticleRuntime contextRuntime(ParticleScheme scheme,Query query,long seed) {
        return new ParticleRuntime(scheme,new ParticleCheck.Draws(seed),new ParticleRuntime.Owner(Vec3.ZERO,Vec3.ZERO,ParticleMath.Matrix.IDENTITY,1,Map.of(),query==null?ParticleRuntime.Environment.NO_WORLD:ParticleRuntime.Environment.WORLD,query,
                ParticleRuntime.ShapeContext.NO_ENTITY,new ParticleRuntime.AngularContext(ParticleMath.Matrix.IDENTITY,Vec3.ZERO)));
    }
    static void contextChecks(JsonArray corpus)throws Exception {
        Field portParticles=ParticleRuntime.class.getDeclaredField("particles");portParticles.setAccessible(true);
        for(boolean surface:List.of(false,true))for(String direction:List.of("\"outwards\"","\"inwards\"","[1.3,-2.1,0.7]"))for(int local=0;local<4;local++)for(int mode=0;mode<5;mode++) {
            String components="{\"minecraft:emitter_rate_steady\":{\"spawn_rate\":40,\"max_particles\":50},\"minecraft:particle_lifetime_expression\":{\"max_lifetime\":0.5},\"minecraft:emitter_shape_entity_aabb\":{\"offset\":[1.123,-0.731,2.321],\"surface_only\":"+surface+",\"direction\":"+direction+"},\"minecraft:emitter_local_space\":{\"position\":"+((local&1)!=0)+",\"rotation\":"+((local&2)!=0)+",\"direction\":true,\"linear_velocity\":0.37,\"angular_velocity\":-1.73},\"minecraft:particle_motion_dynamic\":{\"linear_acceleration\":[0.13,-0.37,0.29],\"linear_drag_coefficient\":0.13}}";
            ParticleScheme scheme=ParticleCheck.scheme(components);Original o=original(scheme.source().getAsJsonObject("particle_effect"),719);ParticleRuntime port=contextRuntime(scheme,null,719);
            for(int tick=0;tick<18;tick++) {
                setContext(o,port,tick,mode,mode==4,null);
                type("Source96").getMethod("update").invoke(o.emitter);port.tick();compare(o,port,"entity/angular "+mode);
                Object rate=component(o,"minecraft_emitter_rate_steady");type("minecraft_emitter_rate_steady").getMethod("OOCOIOIHCHOOHHROIHHRIRHIOCCOHO",type("Source96"),float.class).invoke(rate,o.emitter,.25f);port.postPhase(.25f);compare(o,port,"entity spawn "+mode);
                exact(draws.nextDouble(),portRandom(port).nextDouble(),"shape draw order");
            }
            contextScenarios++;
        }
        for(var e:corpus)for(int mode:new int[]{0,3}) {
            ParticleScheme scheme=ParticleScheme.decode(wrap(e.getAsJsonObject()));Original o=original(e.getAsJsonObject(),619);Query oq=new Query(),pq=new Query();bind(o,oq);ParticleRuntime port=contextRuntime(scheme,pq,619);
            for(int tick=0;tick<40;tick++) {
                setContext(o,port,tick,mode,false,pq);type("Source96").getMethod("update").invoke(o.emitter);port.tick();compare(o,port,"context corpus");
                List<ParticleRuntime.Particle> ps=(List<ParticleRuntime.Particle>)portParticles.get(port);List<Object> original=particles(o);for(int i=0;i<ps.size();i++)compareCollision(original.get(i),ps.get(i),"context corpus");
                Object rate=component(o,"minecraft_emitter_rate_steady");if(rate!=null)type("minecraft_emitter_rate_steady").getMethod("OOCOIOIHCHOOHHROIHHRIRHIOCCOHO",type("Source96"),float.class).invoke(rate,o.emitter,.25f);port.postPhase(.25f);compare(o,port,"context corpus spawn");calls(oq,pq,"context corpus");
            }
            contextCorpusScenarios++;
        }
    }
    static ParticleRandom portRandom(ParticleRuntime port)throws Exception { Field random=ParticleRuntime.class.getDeclaredField("random");random.setAccessible(true);return (ParticleRandom)random.get(port); }
    private static final class Loader extends ClassLoader {
        private final JarFile jar;
        Loader(JarFile jar) { super(OriginalParticleOracleCheck.class.getClassLoader());this.jar=jar; }
        Class<?> define(String name,byte[] bytes) { return defineClass(name,bytes,0,bytes.length); }
        private String remap(String text) { if(text==null)return null;String result=text.replace(RANDOM,"java/util/Random");for(var e:BRIDGES.entrySet().stream().sorted((a,b)->Integer.compare(b.getKey().length(),a.getKey().length())).toList())result=result.replace(e.getKey(),e.getValue());return result; }
        private boolean external(String descriptor) { var matcher=java.util.regex.Pattern.compile("Lcom/moonsworth/[^;]+;").matcher(remap(descriptor));while(matcher.find())if(!matcher.group().startsWith("L"+PREFIX))return true;return false; }
        private String fieldDescriptor(String descriptor) { return external(descriptor)?"Ljava/lang/Object;":remap(descriptor); }
        @Override protected Class<?> findClass(String binary)throws ClassNotFoundException {
            String name=binary.replace('.','/');if(!name.startsWith(PREFIX))throw new ClassNotFoundException(binary);
            try {
                byte[] source;try(var in=jar.getInputStream(jar.getJarEntry(name+".class"))) { source=in.readAllBytes(); }
                ClassWriter out=new ClassWriter(ClassWriter.COMPUTE_MAXS);
                new ClassReader(source).accept(new ClassVisitor(Opcodes.ASM9,out) {
                    @Override public void visit(int version,int access,String n,String sig,String parent,String[] interfaces) { super.visit(version,Set.of(names.get("Source96"),names.get("Source61"),names.get("Source62")).contains(n)?access&~Opcodes.ACC_ABSTRACT:access,n,sig,parent,interfaces); }
                    @Override public FieldVisitor visitField(int access,String n,String desc,String sig,Object value) {
                        return super.visitField(access,n,fieldDescriptor(desc),external(desc)?null:remap(sig),value);
                    }
                    @Override public MethodVisitor visitMethod(int access,String n,String desc,String sig,String[] exceptions) {
                        if((name.equals(names.get("Source94"))&&(access&Opcodes.ACC_STATIC)!=0)||external(desc))return null;
                        if((access&Opcodes.ACC_ABSTRACT)!=0)return super.visitMethod(access,n,remap(desc),remap(sig),exceptions);
                        MethodVisitor target=super.visitMethod(access,n,remap(desc),remap(sig),exceptions);
                        return new MethodVisitor(Opcodes.ASM9,target) {
                            @Override public void visitFieldInsn(int op,String owner,String field,String d) { super.visitFieldInsn(op,remap(owner),field,fieldDescriptor(d)); }
                            @Override public void visitMethodInsn(int op,String owner,String method,String d,boolean itf) {
                                if(owner.equals(RANDOM)&&method.equals("current"))super.visitMethodInsn(Opcodes.INVOKESTATIC,SELF,"random","()Ljava/util/Random;",false);
                                else if(owner.equals("java/lang/Math")&&method.equals("random"))super.visitMethodInsn(Opcodes.INVOKESTATIC,SELF,"randomDouble","()D",false);
                                else super.visitMethodInsn(BRIDGES.containsKey(owner)&&op==Opcodes.INVOKEINTERFACE?Opcodes.INVOKEVIRTUAL:op,remap(owner),method,remap(d),BRIDGES.containsKey(owner)?false:itf);
                            }
                            @Override public void visitTypeInsn(int op,String name) { super.visitTypeInsn(op,remap(name)); }
                            @Override public void visitFrame(int type,int count,Object[] local,int size,Object[] stack) { super.visitFrame(type,count,mapped(local),size,mapped(stack)); }
                            private Object[] mapped(Object[] items) { if(items==null)return null;Object[] result=items.clone();for(int i=0;i<result.length;i++)if(result[i] instanceof String s)result[i]=remap(s);return result; }
                        };
                    }
                },0);
                byte[] bytes=out.toByteArray();return defineClass(binary,bytes,0,bytes.length);
            }catch(Exception e) { throw new ClassNotFoundException(binary,e); }
        }
    }
}
