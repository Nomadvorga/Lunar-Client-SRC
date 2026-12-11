package dev.renderhud.cosmetics.indexed;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import org.joml.Matrix4f;
import org.objectweb.asm.Type;
import org.objectweb.asm.tree.*;
import static org.objectweb.asm.Opcodes.*;
import static dev.renderhud.cosmetics.indexed.IndexedDefinitions.*;
import static dev.renderhud.cosmetics.indexed.OriginalIndexedDefinitions.Condition;
import static dev.renderhud.cosmetics.indexed.IndexedCheck.*;

/** Executes the main-JAR JSON parser and concrete Matrix4f transforms with client dependencies removed. */
public final class IndexedPrimaryOracle {
    private static final String SELF=Type.getInternalName(IndexedPrimaryOracle.class),GEN="dev/renderhud/cosmetics/indexed/oracle/primary/";
    private static final String TRANSFORM="com/moonsworth/lunar/client/util/RIHOOHIRHCIOROHICIIRRRHOICHOCC";
    private static final String MANAGER="com/moonsworth/lunar/client/OCOIRIOIHHHOOIRICRIOCRORIIOROI/OOOIOHCCCRHHIIRHHIORRIOIRORICO/RRHICHRIRRRCORIIIOICHIOIROCCRO";
    private static final String BASE="com/moonsworth/lunar/client/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC";
    private static final String PART="com/moonsworth/lunar/client/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO";
    private static final String FAMILY="com/moonsworth/lunar/client/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO";
    private static final String PLAYER="com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRIHCRIRROOHHOHCCHOCIICHHIRRHR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/OOOIOHCCCRHHIIRHHIORRIOIRORICO";
    private static final String RESOURCE="com/moonsworth/lunar/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/ORRHOCCIOCCOHRHRRCRHRCROROCIOI/HHHIHHHCCHIORIOORIHOICHOORCOOR";
    private static final Map<String,int[]> SWITCHES=new HashMap<>();
    private final IndexedBytecodeOracle oracle;
    IndexedPrimaryOracle(IndexedBytecodeOracle oracle){this.oracle=oracle;}
    public interface SourceTransform {
        default Condition getCondition(){return Condition.NONE;}
        void transform(Matrix4f matrix,Object player,float partialTick);
        default TransformType transformType(){return TransformType.MIXED;}
        default void load(JsonObject json){}
    }
    public enum TransformType { SCALE,ROTATE,TRANSLATE,MIXED }
    public static int[] table(String key){return SWITCHES.get(key);}
    public static void log(Object message,Object[] arguments){}
    public void run(Path jar) throws Exception {
        oracle.map(TRANSFORM,SourceTransform.class);oracle.map(TRANSFORM+"$CRRRHIIOROHIIOHRHHHRHOHIHCROHC",Condition.class);
        oracle.map(TRANSFORM+"$OOOIOHCCCRHHIIRHHIORRIOIRORICO",TransformType.class);oracle.map(PLAYER,Object.class);
        oracle.map(PART,BodyPart.class);oracle.map(FAMILY,Family.class);oracle.map(RESOURCE,IndexedBytecodeOracle.Resource.class);
        oracle.mappings.put(MANAGER,GEN+"Parser");oracle.mappings.put(BASE,GEN+"Base");
        var children=List.of("CIOOHHCHIIHOOIIRRIIHHRCOICOIOC","CRIHCRIRROOHHOHCCHOCIICHHIRRHR","HRIIORRRCCIIHRRIOHOHHIHROCIOHI","ICOIIRIRRICCHHCCHRIHCHIROCOOHO","OOCOIOIHCHOOHHROIHHRIRHIOCCOHO");
        for(String child:children)oracle.mappings.put(TRANSFORM+"$"+child,GEN+child);
        for(String child:children) {
            var n=oracle.source(jar,TRANSFORM+"$"+child);
            n.methods.removeIf(m->!(Set.of("<init>","load","getCondition","transformType").contains(m.name)
                    ||m.name.equals("transform")&&m.desc.startsWith("(Lorg/joml/Matrix4f;")));
            oracle.define(n);
        }
        var sourceParser=oracle.source(jar,MANAGER);sourceParser.fields.clear();sourceParser.interfaces.clear();sourceParser.superName="java/lang/Object";
        sourceParser.methods.removeIf(m->!Set.of("HHOROIOROHOCRHCRCCCHORRCIORIRI","HIHIOORROORIICRIHCRIIHRRHIRHOR").contains(m.name));
        for(var m:sourceParser.methods) for(var insn:m.instructions.toArray()) {
            if(insn instanceof FieldInsnNode f && f.getOpcode()==GETSTATIC && f.owner.startsWith(MANAGER+"$")) {
                String key=f.owner+"!"+f.name;
                if(!SWITCHES.containsKey(key)) {
                    var switchClass=oracle.source(jar,f.owner);var init=IndexedBytecodeOracle.method(switchClass,"<clinit>");var values=new int[4];
                    for(var candidate:init.instructions.toArray()) if(candidate instanceof FieldInsnNode e && e.getOpcode()==GETSTATIC && e.owner.equals(TRANSFORM+"$OOOIOHCCCRHHIIRHHIORRIOIRORICO")) {
                        AbstractInsnNode next=e.getNext();while(next.getOpcode()<0)next=next.getNext();next=next.getNext();while(next.getOpcode()<0)next=next.getNext();
                        int number=next.getOpcode()>=ICONST_0&&next.getOpcode()<=ICONST_5?next.getOpcode()-ICONST_0:((IntInsnNode)next).operand;
                        values[TransformType.valueOf(e.name).ordinal()]=number;
                    } SWITCHES.put(key,values);
                }
                m.instructions.insertBefore(f,new LdcInsnNode(key));m.instructions.set(f,new MethodInsnNode(INVOKESTATIC,SELF,"table","(Ljava/lang/String;)[I",false));
            }
            if(insn instanceof MethodInsnNode call && call.owner.startsWith("com/moonsworth/lunar/client/OICHIRCRICRRCCOCCIRIIOCOOHOHCR/")) {
                call.owner=SELF;call.name="log";call.desc="(Ljava/lang/Object;[Ljava/lang/Object;)V";call.itf=false;
            }
        }
        var parserClass=oracle.define(sourceParser);var parse=parserClass.getMethod("HHOROIOROHOCRHCRCCCHORRCIORIRI",JsonObject.class);
        var random=new Random(1379);int parsed=0;
        for(var type:TransformType.values())for(int conditional=0;conditional<2;conditional++)for(int sample=0;sample<80;sample++) {
            var json=new JsonObject();json.addProperty("transformType",type.name().toLowerCase());var values=new JsonObject();
            if(conditional==0){vector(values,random);json.add("values",values);}
            else{ // Reverse JSON insertion order verifies enum-order expansion.
                var conditions=Condition.values();for(int i=conditions.length-1;i>=0;i--)if(random.nextBoolean()){var vector=new JsonObject();vector(vector,random);values.add(conditions[i].name().toLowerCase(),vector);}json.add("values",values);
            }
            if(type==TransformType.MIXED)json.add("transformations",JsonParser.parseString("[{\"transformType\":\"translate\",\"values\":{\"helmet\":{\"x\":1,\"y\":2,\"z\":3},\"gui\":{\"x\":4,\"y\":5,\"z\":6}}},{\"transformType\":\"rotate\",\"values\":{\"angle\":32,\"x\":.4,\"y\":.6,\"z\":.2}}]"));
            @SuppressWarnings("unchecked")var originals=(List<SourceTransform>)parse.invoke(null,json);var actual=OriginalIndexedDefinitions.parseTransformation(json);
            check(actual.size()==originals.size(),"Main parser operation count");
            for(int i=0;i<actual.size();i++) {
                check(actual.get(i).condition()==originals.get(i).getCondition(),"Main parser condition order");
                var expected=new Matrix4f();originals.get(i).transform(expected,null,0);
                var result=IndexedBytecodeOracle.apply(new Matrix4f(),actual.get(i).transform());
                IndexedBytecodeOracle.compare(result,expected,0,"Main-JAR parser/matrix parity");
            }parsed++;
        }
        var n=oracle.source(jar,BASE);n.interfaces.clear();n.access&=~ACC_ABSTRACT;
        n.methods.removeIf(m->!Set.of("<init>","load","getName","isDynamic","RHIRHICCROROHOIOIIORORCCRRCHIH","ORRIHCHCIIRIRIIRCCOROORIHOIICR","HOOHCRCOOCOHHHHHCIHCIRICICRCCI","getScale","HCHHOOOIRIRICCIIHIHHCCRROHRIOI").contains(m.name));
        var original=oracle.define(n);
        for(var family:Family.values()) {
            var constructed=original.getConstructor(String.class,BodyPart.class,Family.class,boolean.class,SourceTransform[].class)
                    .newInstance("oracle",family==Family.HATS?BodyPart.HEAD:BodyPart.BODY,family,false,new SourceTransform[0]);
            bits((float)IndexedBytecodeOracle.invoke(constructed,"getScale"),1,"Main string constructor scale");
            check(!(boolean)IndexedBytecodeOracle.invoke(constructed,"ORRIHCHCIIRIRIIRCCOROORIHOIICR"),"Main string constructor armor default false");
            var json=JsonParser.parseString("{\"name\":\"oracle\",\"cosmeticType\":\""+family+"\",\"bodyPart\":\"BODY\",\"animated\":false,\"transformations\":[]}").getAsJsonObject();
            var loaded=original.getConstructor(JsonObject.class).newInstance(json);var decoded=OriginalIndexedDefinitions.decodeExpanded(json);
            bits((float)IndexedBytecodeOracle.invoke(loaded,"getScale"),decoded.scale(),"Main JSON scale");
            check((boolean)IndexedBytecodeOracle.invoke(loaded,"ORRIHCHCIIRIRIIRCCOROORIHOIICR")==decoded.showWithArmor(),"Main JSON armor default");
        }
        var enumSource=oracle.source(jar,TRANSFORM+"$CRRRHIIOROHIIOHRHHHRHOHIHCROHC");
        check(enumSource.fields.stream().filter(f->(f.access&ACC_ENUM)!=0).map(f->f.name).toList().equals(java.util.Arrays.stream(Condition.values()).map(Enum::name).toList()),"Main condition declaration order");
        oracle.evidence.put("mainJarParserSamples",parsed);
    }
    private static void vector(JsonObject json,Random random){json.addProperty("x",random.nextFloat()*3-1.5f);json.addProperty("y",random.nextFloat()*3-1.5f);json.addProperty("z",random.nextFloat()*3-1.5f);json.addProperty("angle",random.nextFloat()*720-360);}
}
