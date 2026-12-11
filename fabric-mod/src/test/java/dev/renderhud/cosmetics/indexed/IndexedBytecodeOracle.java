package dev.renderhud.cosmetics.indexed;

import com.google.common.collect.Range;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.function.Predicate;
import java.util.jar.JarFile;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.objectweb.asm.*;
import org.objectweb.asm.commons.ClassRemapper;
import org.objectweb.asm.commons.SimpleRemapper;
import org.objectweb.asm.tree.*;
import static org.objectweb.asm.Opcodes.*;
import static dev.renderhud.cosmetics.indexed.IndexedDefinitions.*;
import static dev.renderhud.cosmetics.indexed.IndexedPose.*;
import static dev.renderhud.cosmetics.indexed.IndexedTransform.*;
import static dev.renderhud.cosmetics.indexed.IndexedCheck.*;

/** Executes selected source bytecode in an isolated loader. Global state is supplied by fixtures. */
public final class IndexedBytecodeOracle {
    private static final String SELF=Type.getInternalName(IndexedBytecodeOracle.class), GEN="dev/renderhud/cosmetics/indexed/oracle/";
    private static final String PREFIX="com/moonsworth/lunar/client/zbyormkebtwscz/";
    private static final String BASE=PREFIX+"bqbbetggbvfrnq", FIT=BASE+"$inikuoofldslyl", PART=PREFIX+"qxritajggojblc", FAMILY=PREFIX+"dzbageclrjdskb";
    private static final String HELP=PREFIX+"axrnkbodlkzecz/ncnmzdlhdtqtjv/nxslkkrddnmfwi", RENDER=PREFIX+"axrnkbodlkzecz/ncnmzdlhdtqtjv/fzlcjuqppsdfjn";
    private static final String HAT="com/moonsworth/lunar/client/ssmpdelqclmntm/ygkraympifupqu/ihqepwskouehfl/zateqjmzjxlitn";
    private static final String BODY=PREFIX+"mdcyvwqomfcuzw/ggrigqrogwelag/vxitvtryyahjgb";
    private static final String BOUNDS="com/moonsworth/lunar/dqzijtbjmcqnnv/ghqtkprcdbowtf/unhffogbbtxhdr";
    private static final String RESOURCE="com/moonsworth/lunar/dqzijtbjmcqnnv/ghqtkprcdbowtf/fqdfmzespimhyp";
    private static final String CONDITION="com/moonsworth/lunar/client/util/ldemwaqywjwptg$urtvzhahzafzio";
    private static final String REF="com/moonsworth/lunar/client/util/Ref";
    private static final String STATE=PREFIX+"axrnkbodlkzecz/rwwvdngdxrhgqm", HAT_STATE=PREFIX+"axrnkbodlkzecz/awzamgqspabtjb/zvnjgueqgekgsw";
    private static final String PLAYER="com/moonsworth/lunar/dqzijtbjmcqnnv/kqsgbmqrcnszsl/tlvrtqfpxbycdb/aqcpomurybsblm/upqgnflyzdcxvp/hntxjibqojzetv";
    private static final String MODEL="com/moonsworth/lunar/dqzijtbjmcqnnv/kqsgbmqrcnszsl/xumrekskailtal/gajihljuhutnjb";
    private static final String MODEL_PART="com/moonsworth/lunar/dqzijtbjmcqnnv/kqsgbmqrcnszsl/xumrekskailtal/yoppwxfbekiprb";
    private static final String CONTROLLER="com/moonsworth/lunar/client/muklklrfetawuw/mcgaomixyceohd/spuyblqbnfqkja/vgsyyaixoybyzm/hqytsianpbduen/ccmqkpeqcujott";
    private static final String BONE="com/moonsworth/lunar/client/muklklrfetawuw/mcgaomixyceohd/spuyblqbnfqkja/oapmkhdjhgwffe/avmlbhbuaxfhzg/tixtkdomyolljz/xsmeghtssdlwoj";
    private static final String MESH="com/moonsworth/lunar/client/util/dfwaevpkppqsrt/wzpjjkmxbgrsuf";
    final Map<String,Object> evidence=new LinkedHashMap<>();
    final Map<String,String> mappings=new HashMap<>();
    private final Loader loader=new Loader();
    private Class<?> base,fit,hat,body,helper,render;
    public static boolean globalHelmetScale;
    public static int MC_VERSION;
    public static boolean renderAsHat;
    public static Mesh mesh;
    public static Bone bone;
    public static boolean visibleArmor,showOverArmor,fastRender,emoteAllows;

    public record Resource(String namespace,String path) {
        public static Resource kdsbczjknknprn(String namespace,String path) { return new Resource(namespace,path); }
        public static Resource create(String namespace,String path) { return new Resource(namespace,path); }
        @Override public String toString() { return namespace+":"+path; }
    }
    public interface BoundView {
        double bridge$getMinX(); double bridge$getMinY(); double bridge$getMinZ();
        double bridge$getMaxX(); double bridge$getMaxY(); double bridge$getMaxZ();
    }
    public record Box(Bounds b) implements BoundView {
        public double bridge$getMinX(){return b.minX();} public double bridge$getMinY(){return b.minY();} public double bridge$getMinZ(){return b.minZ();}
        public double bridge$getMaxX(){return b.maxX();} public double bridge$getMaxY(){return b.maxY();} public double bridge$getMaxZ(){return b.maxZ();}
    }
    public enum SourceCondition { HELMET,CHESTPLATE,SKIN_LAYER }
    public static final class Mesh {
        public BoundView bounds;
        public BoundView fppugkchjrjelu() { return bounds; }
    }
    public static final class State {
        public float height; public Boolean helmet; public Set<SourceCondition> conditions=Set.of();
        public State zbghdggzqesmpo() { return this; }
        public Boolean xyjbjglipixhbe() { return helmet; }
        public float getHeightOffset() { return height; }
        public State wmgrzflvznrppo(){return this;}
        public State fcsdkvfdxalnsj(){return this;}
        public State lsdichcwpbgdvl(){return this;}
        public RenderAs getRenderAs(){return renderAsHat?RenderAs.HAT:RenderAs.BODY;}
        public boolean tonhbjkmfriqoy(ArmorSlot slot){return showOverArmor;}
    }
    public enum RenderAs { HAT,BODY }
    public interface Player {
        boolean bridge$isVisiblyCrouching();
        default boolean bridge$isEmoting(){return false;}
        default boolean bridge$isInvisible(){return false;}
        default Object bridge$getEmoteController(){return new Bone();}
    }
    public record TestPlayer(boolean crouch,boolean emoting,boolean invisible) implements Player {
        public boolean bridge$isVisiblyCrouching(){return crouch;}
        public boolean bridge$isEmoting(){return emoting;}
        public boolean bridge$isInvisible(){return invisible;}
    }
    public interface NativePart { void aepgzhdkuyjxql(Matrix4f matrix); }
    public static final class Bone { public EmoteDefinition qbpjpfglszhvxd=new EmoteDefinition(); }
    public static final class EmoteDefinition { public boolean xqmhdrzaxwiqej(){return emoteAllows;} }
    public static final class FastPlugin { public FastConfig getConfig(){return new FastConfig();} }
    public static final class FastConfig { public boolean hasFastRender(){return fastRender;} }
    public static java.util.Optional<FastPlugin> fastPlugin(){return java.util.Optional.of(new FastPlugin());}
    public static boolean sourceArmor(Player player,ArmorSlot slot){return visibleArmor;}
    public static Bone sourceBone(Object ignored,Bone supplied) { return supplied; }
    public static NativePart sourcePart(Object ignored,NativePart supplied) { return supplied; }
    public static Predicate<SourceCondition> predicate(Player ignored,State state) { return state.conditions::contains; }

    private static final class Loader extends ClassLoader {
        Loader(){super(IndexedBytecodeOracle.class.getClassLoader());}
        Class<?> define(String name,byte[] bytes){return defineClass(name.replace('/','.'),bytes,0,bytes.length);}
    }
    ClassNode source(Path jarPath,String name) throws Exception {
        byte[] bytes;
        try(var jar=new JarFile(jarPath.toFile());var input=jar.getInputStream(jar.getJarEntry(name+".class"))) {bytes=input.readAllBytes();}
        evidence.put(jarPath.getFileName()+"!"+name,java.util.HexFormat.of().formatHex(java.security.MessageDigest.getInstance("SHA-256").digest(bytes)));
        var node=new ClassNode();new ClassReader(bytes).accept(node,ClassReader.SKIP_FRAMES|ClassReader.SKIP_DEBUG);return node;
    }
    Class<?> define(ClassNode node) {
        node.nestHostClass=null;node.nestMembers=null;node.innerClasses.clear();node.outerClass=null;node.signature=null;
        node.visibleAnnotations=null;node.invisibleAnnotations=null;
        for(var field:node.fields){field.signature=null;field.access=(field.access&~(ACC_PRIVATE|ACC_PROTECTED))|ACC_PUBLIC;}
        for(var method:node.methods){
            method.signature=null;method.access=(method.access&~(ACC_PRIVATE|ACC_PROTECTED))|ACC_PUBLIC;
            for(var insn:method.instructions) if(insn instanceof MethodInsnNode call
                    && Type.getInternalName(Resource.class).equals(mappings.get(call.owner))) call.itf=false;
        }
        var writer=new ClassWriter(ClassWriter.COMPUTE_MAXS|ClassWriter.COMPUTE_FRAMES){
            @Override protected String getCommonSuperClass(String a,String b){return "java/lang/Object";}
        };
        node.accept(new ClassRemapper(writer,new SimpleRemapper(mappings)));
        return loader.define(mappings.getOrDefault(node.name,node.name),writer.toByteArray());
    }
    void map(String source,Class<?> fixture){mappings.put(source,Type.getInternalName(fixture));}
    static MethodNode method(ClassNode node,String name){return node.methods.stream().filter(m->m.name.equals(name)).findFirst().orElseThrow();}
    static Object invoke(Object target,String name,Object... args) throws Exception {
        for(var method:target.getClass().getMethods()) if(method.getName().equals(name) && method.getParameterCount()==args.length) return method.invoke(target,args);
        throw new NoSuchMethodException(name);
    }
    void supplemental(Path jar) throws Exception {
        map(PART,BodyPart.class);map(FAMILY,Family.class);map(BOUNDS,BoundView.class);map(RESOURCE,Resource.class);map(CONDITION,SourceCondition.class);
        map(HELP+"$lpokhjjcczsubh",Region.class);map(REF,IndexedBytecodeOracle.class);
        for(var name:List.of(BASE,FIT,HAT,BODY,HELP,RENDER)) mappings.put(name,GEN+name.substring(name.lastIndexOf('/')+1));
        var n=source(jar,FIT);n.methods.removeIf(m->!Set.of("<init>","glrivtnnryhmff","lzpgrvbnwqwyhd","scale").contains(m.name));fit=define(n);
        n=source(jar,BASE);n.interfaces.clear();n.methods.removeIf(m->m.name.equals("save"));base=define(n);
        hat=define(source(jar,HAT));body=define(source(jar,BODY));
        n=source(jar,HELP);n.methods.removeIf(m->m.name.equals("<init>"));
        var armor=method(n,"bovrurkslqnkgo");boolean replacing=false;int replacements=0;
        for(var insn:armor.instructions.toArray()) {
            if(insn instanceof MethodInsnNode call && call.owner.equals(REF) && call.name.equals("client")) {replacing=true;armor.instructions.insertBefore(insn,new FieldInsnNode(GETSTATIC,SELF,"globalHelmetScale","Z"));replacements++;}
            if(replacing) {armor.instructions.remove(insn);if(insn instanceof MethodInsnNode call && call.owner.equals("java/lang/Boolean")&&call.name.equals("booleanValue")) replacing=false;}
        }
        check(replacements==1 && !replacing,"Exactly one global setting query replaced");
        // javac's enum switch table is supplied without loading the enclosing client namespace.
        for(var m:n.methods) for(var insn:m.instructions.toArray()) if(insn instanceof FieldInsnNode f && f.desc.equals("[I") && f.owner.startsWith(HELP+"$")) {
            m.instructions.set(f,new MethodInsnNode(INVOKESTATIC,SELF,"regionSwitch","()[I",false));
        }
        helper=define(n);
        source(jar,PART);source(jar,FAMILY);source(jar,CONDITION);
        renderSlice(jar);
    }
    public static int[] regionSwitch(){return new int[]{0,1,2,3};}
    private void renderSlice(Path jar) throws Exception {
        map(STATE,State.class);map(HAT_STATE,State.class);map(PLAYER,Player.class);map(MODEL,NativePart.class);map(MODEL_PART,NativePart.class);
        map(CONTROLLER,Bone.class);map(BONE,Bone.class);map(MESH,Mesh.class);map(PREFIX+"qhzjyhgujtvgxf",State.class);
        map("com/moonsworth/lunar/client/ssmpdelqclmntm/ygkraympifupqu/ualxlqyeaowwql",State.class);
        var original=source(jar,RENDER);var n=new ClassNode();n.version=V21;n.access=ACC_PUBLIC;n.name=RENDER;n.superName="java/lang/Object";
        n.fields.add(original.fields.stream().filter(f->f.name.equals("uajuplzzovlqfa")).findFirst().orElseThrow());
        n.methods.add(method(original,"<init>"));n.methods.add(method(original,"jwqsxcptouqwsd"));
        var sample=new MethodNode(ACC_PUBLIC,"sample","(L"+STATE+";L"+PLAYER+";L"+MODEL+";F)Lorg/joml/Matrix4f;",null,null);
        sample.instructions.add(new VarInsnNode(ALOAD,1));sample.instructions.add(new VarInsnNode(ASTORE,5));
        sample.instructions.add(new FieldInsnNode(GETSTATIC,SELF,"renderAsHat","Z"));sample.instructions.add(new VarInsnNode(ISTORE,6));
        sample.instructions.add(new FieldInsnNode(GETSTATIC,SELF,"bone","L"+SELF+"$Bone;"));sample.instructions.add(new VarInsnNode(ASTORE,8));
        sample.instructions.add(new FieldInsnNode(GETSTATIC,SELF,"mesh","L"+SELF+"$Mesh;"));sample.instructions.add(new VarInsnNode(ASTORE,9));
        var source=method(original,"hnvtxbddvyusgl");var labels=new HashMap<LabelNode,LabelNode>();
        for(var insn:source.instructions) if(insn instanceof LabelNode l) labels.put(l,new LabelNode());
        boolean copying=false;int starts=0,ends=0;
        for(var insn:source.instructions.toArray()) {
            if(insn instanceof TypeInsnNode t && t.getOpcode()==NEW && t.desc.equals("org/joml/Matrix4f")){copying=true;starts++;}
            if(!copying) continue;
            AbstractInsnNode copy=insn.clone(labels);
            if(copy instanceof MethodInsnNode call && call.owner.equals(RENDER) && call.name.equals("ugvysasfrqhwji"))
                copy=new MethodInsnNode(INVOKESTATIC,SELF,"sourceBone","(Ljava/lang/Object;L"+SELF+"$Bone;)L"+SELF+"$Bone;",false);
            if(copy instanceof MethodInsnNode call && call.owner.equals(RENDER) && call.name.equals("zzypgkpgvdtnrf"))
                copy=new MethodInsnNode(INVOKESTATIC,SELF,"sourcePart","(Ljava/lang/Object;L"+SELF+"$NativePart;)L"+SELF+"$NativePart;",false);
            if(copy instanceof InvokeDynamicInsnNode indy) {
                check(indy.name.equals("test"),"Only evaluated condition predicates replaced");
                copy=new MethodInsnNode(INVOKESTATIC,SELF,"predicate","(L"+SELF+"$Player;L"+SELF+"$State;)Ljava/util/function/Predicate;",false);
            }
            sample.instructions.add(copy);
            if(insn instanceof MethodInsnNode call && call.owner.equals(HELP) && call.name.equals("euspvesrzdhaeh")){ends++;break;}
        }
        check(starts==1 && ends==1,"Render slice begins at matrix creation and ends after basis flip");
        sample.instructions.add(new VarInsnNode(ALOAD,11));sample.instructions.add(new InsnNode(ARETURN));n.methods.add(sample);
        eligibilitySlice(original,n);
        render=define(n);
        evidence.put("renderSliceBoundary","Original hnvtxbddvyusgl matrix creation through euspvesrzdhaeh; caller supplies evaluated predicates, nullable bone, resource bounds, selected native part, and state");
    }
    private void eligibilitySlice(ClassNode original,ClassNode isolated) {
        map("com/moonsworth/lunar/dqzijtbjmcqnnv/ghqtkprcdbowtf/aokpawteptjxms",ArmorSlot.class);
        map("com/moonsworth/lunar/client/ssmpdelqclmntm/ygkraympifupqu/wybdbbojwkneor",State.class);
        map("com/moonsworth/lunar/client/ssmpdelqclmntm/ygkraympifupqu/pculonbxhqvryb",State.class);
        map("com/moonsworth/lunar/client/ssmpdelqclmntm/ygkraympifupqu/rdiyotmqvscfkd",RenderAs.class);
        var preamble=method(original,"hnvtxbddvyusgl");
        for(var insn:preamble.instructions) if(insn instanceof FieldInsnNode f && f.owner.equals(CONTROLLER)&&f.name.equals("qbpjpfglszhvxd"))map(Type.getType(f.desc).getInternalName(),EmoteDefinition.class);
        var armor=method(original,"vlvgcdhjvrxmiz");
        for(var insn:armor.instructions.toArray())if(insn instanceof MethodInsnNode call) {
            if(call.name.equals("jgdgjmqghkebhw")){call.owner=SELF;call.name="fastPlugin";call.desc="()Ljava/util/Optional;";call.itf=false;}
            else if(call.name.equals("getConfig")){map(call.owner,FastPlugin.class);map(Type.getReturnType(call.desc).getInternalName(),FastConfig.class);call.itf=false;call.setOpcode(INVOKEVIRTUAL);}
            else if(call.name.equals("hasFastRender")){call.itf=false;call.setOpcode(INVOKEVIRTUAL);}
            else if(call.name.equals("fifpomlkkczciw")){call.owner=SELF;call.name="sourceArmor";call.desc="(L"+PLAYER+";Lcom/moonsworth/lunar/dqzijtbjmcqnnv/ghqtkprcdbowtf/aokpawteptjxms;)Z";call.itf=false;}
        }
        isolated.methods.add(armor);
        var eligible=new MethodNode(ACC_PUBLIC,"sampleEligible","(L"+STATE+";L"+PLAYER+";L"+MODEL+";F)Z",null,null);
        var labels=new HashMap<LabelNode,LabelNode>();for(var insn:preamble.instructions)if(insn instanceof LabelNode l)labels.put(l,new LabelNode());
        // Stop at the second ALOAD 0 after the armor rejection, before resource readiness is queried.
        for(var insn:preamble.instructions.toArray()) {
            if(insn instanceof MethodInsnNode call && call.owner.equals(RENDER)&&call.name.equals("vwhxwqhfwybkqf")) {
                eligible.instructions.remove(eligible.instructions.getLast());eligible.instructions.add(new InsnNode(ICONST_1));eligible.instructions.add(new InsnNode(IRETURN));break;
            }
            if(insn.getOpcode()==ACONST_NULL && insn.getNext().getOpcode()==ARETURN)eligible.instructions.add(new InsnNode(ICONST_0));
            else if(insn.getOpcode()==ARETURN)eligible.instructions.add(new InsnNode(IRETURN));
            else eligible.instructions.add(insn.clone(labels));
        }
        isolated.methods.add(eligible);
    }
    private Object instance(Family family,String key,JsonObject value) throws Exception {
        return (family==Family.HATS ? hat : body).getConstructor(String.class,JsonObject.class).newInstance(key,value);
    }
    private void defaults(Path root) throws Exception {
        Path dir=assets(root).resolve("original/assets/lunar/cosmetics/indexes");int definitions=0;
        for(var family:Family.values()) for(var entry:json(dir.resolve(family.name().toLowerCase()+".json")).entrySet()) {
            String key=entry.getKey().toLowerCase(java.util.Locale.ROOT);var value=entry.getValue().getAsJsonObject();
            var api=expandRetained(family,key,value);var source=instance(family,key,value);definitions++;
            check(api.name().equals(invoke(source,"getName")),"Source definition name");check(api.bodyPart()==invoke(source,"wozggudrpgurdz"),"Source attachment");
            check(api.showWithArmor()==(boolean)invoke(source,"bxbnmkypbcxuhv"),"Source armor default");
            check(java.util.Objects.equals(api.compatibilityPreset(),invoke(source,"vssisbppufgrqr")),"Source compat metadata");
            check(api.defaultMesh().equals(invoke(source,"hdrebmuttzaltt").toString()),"Source mesh constructor");
            check(api.defaultTexture().equals(invoke(source,"viyzzdikyawvnh").toString()),"Source texture constructor");
            for(Boolean override:new Boolean[]{null,false,true})check(java.util.Objects.equals(api.scaleWithHelmet(override),invoke(source,"bhyyggroiqrbdw",override)),"Helmet metadata precedence");
            var sourceFit=invoke(source,"mlozcjvdftfsns");check((sourceFit==null)==(api.skinLayerFit()==null),"Nullable skin fit");
            if(sourceFit!=null){bits(api.skinLayerFit().translateY(),(float)invoke(sourceFit,"lzpgrvbnwqwyhd"),"Source skin Y");bits(api.skinLayerFit().scale(),(float)invoke(sourceFit,"scale"),"Source skin scale");}
            if(family==Family.HATS) {
                var range=(java.util.Optional<?>)invoke(source,"lvsrijmfrmyeur");check(range.isPresent()==(api.heightOffsetRange()!=null),"Source optional hat UI range");
                if(range.isPresent()){var r=(Range<?>)range.get();bits(api.heightOffsetRange().lower(),(Float)r.lowerEndpoint(),"Source lower range");bits(api.heightOffsetRange().upper(),(Float)r.upperEndpoint(),"Source upper range");}
            }
        }
        evidence.put("sparseConstructorsCompared",definitions);
    }
    static Matrix4f apply(Matrix4f result,IndexedTransform transform) {
        for(var operation:transform.operations()) {
            if(operation instanceof Translate t)result.translate(t.x(),t.y(),t.z());
            else if(operation instanceof Scale s)result.scale(s.x(),s.y(),s.z());
            else if(operation instanceof Rotate r) {
                if(r.form()==RotationForm.AXIS_QUATERNION) {
                    var q=new Quaternionf();switch(r.axis()){case X->q.rotationX(r.radians());case Y->q.rotationY(r.radians());case Z->q.rotationZ(r.radians());}result.rotate(q);
                } else switch(r.axis()){case X->result.rotateX(r.radians());case Y->result.rotateY(r.radians());case Z->result.rotateZ(r.radians());}
            }
        }return result;
    }
    static void compare(Matrix4f a,Matrix4f b,float tolerance,String label) {
        float[] aa=a.get(new float[16]),bb=b.get(new float[16]);
        for(int i=0;i<16;i++)check(Math.abs(aa[i]-bb[i])<=tolerance,label+" ["+i+"]: "+aa[i]+" != "+bb[i]);
    }
    private void transforms(Path root) throws Exception {
        var classify=helper.getMethod("izycuncrsysgdc",BodyPart.class,BoundView.class);
        var scale=helper.getMethod("tlwdgyzamnyfrv",Boolean.class,BoundView.class);
        var armor=helper.getMethod("bovrurkslqnkgo",Matrix4f.class,BodyPart.class,BoundView.class,Boolean.class,Predicate.class);
        var skin=helper.getMethod("zjxogccyglhfge",Matrix4f.class,fit,Predicate.class);
        var sample=render.getMethod("sample",State.class,Player.class,NativePart.class,float.class);
        var random=new Random(0x1379);int samples=0;
        var boxes=new ArrayList<Bounds>();boxes.add(null);
        var corpusMeshes=new java.util.HashSet<String>();
        for(var row:json(root.resolve("fabric-mod/build/indexed-check/coverage.json")).getAsJsonArray("entries")) {
            var entry=row.getAsJsonObject();if(!corpusMeshes.add(entry.get("mesh").getAsString()))continue;
            var b=entry.getAsJsonObject("bounds");boxes.add(new Bounds(b.get("minX").getAsDouble(),b.get("minY").getAsDouble(),b.get("minZ").getAsDouble(),b.get("maxX").getAsDouble(),b.get("maxY").getAsDouble(),b.get("maxZ").getAsDouble()));
        }
        check(corpusMeshes.size()==270,"All retained mesh bounds included in bytecode oracle");
        for(double y:new double[]{.468749,.46875,.53125,.531251}) for(double extent:new double[]{.125,.218749,.21875,.3})
            boxes.add(new Bounds(-extent,y,-extent,extent,y+.1,extent));
        for(int i=0;i<300;i++){double x=random.nextDouble()-.6,y=random.nextDouble()-.6,z=random.nextDouble()-.6;
            boxes.add(new Bounds(x,y,z,x+random.nextDouble(),y+random.nextDouble(),z+random.nextDouble()));}
        for(var bounds:boxes)for(var part:BodyPart.values())for(Boolean override:new Boolean[]{null,false,true}) {
            BoundView box=bounds==null?null:new Box(bounds);
            check(classify.invoke(null,part,box)==region(part,bounds),"Source region thresholds");
            check((boolean)scale.invoke(null,override,box)==scaleWithHelmet(override,bounds),"Source helmet extent thresholds");
            var value=new JsonObject();value.addProperty("bodyPart",part.name());value.addProperty("scaleWithHelmet",override);
            if(override==null)value.remove("scaleWithHelmet");
            var sf=new JsonObject();sf.addProperty("translateY",.04f);sf.addProperty("scale",1.1f);value.add("skinLayerFit",sf);
            var definition=expandRetained(Family.BODYWEAR,"oracle",value);var original=instance(Family.BODYWEAR,"oracle",value);
            globalHelmetScale=random.nextBoolean();var enabled=random.nextBoolean()?Set.of(SourceCondition.HELMET,SourceCondition.CHESTPLATE,SourceCondition.SKIN_LAYER):Set.<SourceCondition>of();
            var actual=new Matrix4f();armor.invoke(null,actual,part,box,override,(Predicate<SourceCondition>)enabled::contains);
            compare(apply(new Matrix4f(),armorFit(definition,bounds,null,globalHelmetScale,enabled.contains(SourceCondition.HELMET),enabled.contains(SourceCondition.CHESTPLATE))),actual,0,"Source armor fit");
            skin.invoke(null,actual,invoke(original,"mlozcjvdftfsns"),(Predicate<SourceCondition>)enabled::contains);
            var expected=apply(new Matrix4f(),armorFit(definition,bounds,null,globalHelmetScale,enabled.contains(SourceCondition.HELMET),enabled.contains(SourceCondition.CHESTPLATE)));
            apply(expected,skinLayerFit(definition,enabled.contains(SourceCondition.SKIN_LAYER)));compare(expected,actual,0,"Source skin after armor");
            MC_VERSION=samples%11;renderAsHat=random.nextBoolean();boolean player=random.nextBoolean(),emoting=random.nextBoolean(),crouching=random.nextBoolean(),nativePart=random.nextBoolean();
            bone=player&&emoting&&random.nextBoolean()?new Bone():null;mesh=new Mesh();mesh.bounds=box;
            var state=new State();state.height=random.nextFloat()*4-2;state.helmet=override;state.conditions=enabled;
            var nativeMatrix=new Matrix4f().translation(.1f,.2f,-.3f).rotateY(.35f).scale(.97f,1.03f,1.1f);
            NativePart attachment=m->m.mul(nativeMatrix);
            var sourceRenderer=render.getConstructor(base).newInstance(original);
            var sourceMatrix=(Matrix4f)sample.invoke(sourceRenderer,state,player?new TestPlayer(crouching,emoting,false):null,nativePart?attachment:null,0f);
            var context=new Context(MC_VERSION,renderAsHat,new Eligibility(player,false,emoting,true,false,true,false),bone!=null,nativePart,crouching,state.height,override,globalHelmetScale,
                    enabled.contains(SourceCondition.HELMET),enabled.contains(SourceCondition.CHESTPLATE),enabled.contains(SourceCondition.SKIN_LAYER));
            var plan=plan(definition,bounds,context);var result=apply(new Matrix4f(),plan.beforeAttachment());
            if(plan.attachment()==Attachment.NATIVE_PART)result.mul(nativeMatrix);
            apply(result,plan.local());compare(result,sourceMatrix,0,"Original render matrix sequence");samples++;
        }
        evidence.put("proceduralTransformSamples",samples);
    }
    private void eligibilityChecks() throws Exception {
        var eligible=render.getMethod("sampleEligible",State.class,Player.class,NativePart.class,float.class);int samples=0;
        for(var part:BodyPart.values())for(int version:new int[]{0,5,6,7,8})for(int mask=0;mask<256;mask++) {
            MC_VERSION=version;boolean present=(mask&1)!=0,invisible=(mask&2)!=0,emoting=(mask&4)!=0;
            emoteAllows=(mask&8)!=0;visibleArmor=(mask&16)!=0;showOverArmor=(mask&32)!=0;fastRender=(mask&64)!=0;renderAsHat=(mask&128)!=0;
            var value=new JsonObject();value.addProperty("bodyPart",part.name());value.addProperty("showWithArmor",mask%3!=0);
            var api=expandRetained(Family.BODYWEAR,"oracle",value);var original=instance(Family.BODYWEAR,"oracle",value);var sourceRenderer=render.getConstructor(base).newInstance(original);
            boolean source=(boolean)eligible.invoke(sourceRenderer,new State(),present?new TestPlayer(false,emoting,invisible):null,null,0);
            var state=new Eligibility(present,invisible,emoting,emoteAllows,visibleArmor,showOverArmor,fastRender);
            check(source==(eligibility(api,renderAsHat,version,state)==Rejection.NONE),"Source invisibility/emote/armor/fast-render eligibility");samples++;
        }
        evidence.put("eligibilitySamples",samples);
    }
    public static void main(String[] args) throws Exception {
        Path root=Path.of(args[0]),supplemental=Path.of(args[1]);var oracle=new IndexedBytecodeOracle();
        oracle.evidence.put("mainJarSha256",hash(root.resolve("lunar-original.jar")));oracle.evidence.put("supplementalJarSha256",hash(supplemental));
        oracle.supplemental(supplemental);oracle.defaults(root);oracle.transforms(root);oracle.eligibilityChecks();
        new IndexedPrimaryOracle(oracle).run(root.resolve("lunar-original.jar"));
        oracle.evidence.put("assertions",assertions);oracle.evidence.put("scope","Main-JAR expanded constructors/parser/matrix operations; supplemental retained sparse constructors/fit helpers/render matrix slice and eligibility preamble. Caller-owned runtime queries use fixtures.");
        Path output=root.resolve("fabric-mod/build/indexed-check/bytecode-evidence.json");Files.writeString(output,new GsonBuilder().setPrettyPrinting().create().toJson(oracle.evidence)+"\n");
        System.out.println("Indexed bytecode checks passed: "+assertions+" assertions; evidence: "+output);
    }
}
