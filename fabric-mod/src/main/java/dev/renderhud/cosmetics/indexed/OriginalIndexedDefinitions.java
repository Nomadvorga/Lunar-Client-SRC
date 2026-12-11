package dev.renderhud.cosmetics.indexed;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Predicate;
import static dev.renderhud.cosmetics.indexed.IndexedDefinitions.*;
import static dev.renderhud.cosmetics.indexed.IndexedTransform.*;

/** Main-JAR expanded schema. It supplies no missing per-model transformation arrays. */
public final class OriginalIndexedDefinitions {
    private OriginalIndexedDefinitions() {}
    /** Declaration order is the original parser's conditional expansion order. */
    public enum Condition { WORLD,GUI,PLAYER,FIRST_PERSON,THIRD_PERSON,HELMET,CHESTPLATE,LEGGINGS,BOOTS,SKIN_LAYER,NONE }
    public record Conditional(Condition condition,IndexedTransform transform) {}
    public record Definition(String name,Family family,BodyPart bodyPart,boolean animated,boolean dynamic,
                             boolean showWithArmor,float scale,OpenRange heightOffsetRange,List<Conditional> transformations,
                             Map<String,Boolean> compatibility) {
        public Definition {
            transformations=List.copyOf(transformations);
            compatibility=Collections.unmodifiableMap(new LinkedHashMap<>(compatibility));
        }
        public Evidence evidence() { return Evidence.MAIN_JAR_EXPANDED; }
        public IndexedTransform transformations(Predicate<Condition> applies) {
            var operations=new ArrayList<Operation>();
            for (var value:transformations) if (value.condition()==Condition.NONE || applies.test(value.condition()))
                operations.addAll(value.transform().operations());
            return new IndexedTransform(operations);
        }
        /** Mirrors the source's compatibility map, including containsKey("any") semantics. */
        public boolean compatibleWith(String otherName,boolean sameCategory,boolean bothCategoryHat) {
            if (sameCategory && !bothCategoryHat) return false;
            return compatibility.containsKey(otherName) ? compatibility.get(otherName) : compatibility.containsKey("any");
        }
    }
    /** Original string constructors: the caller must supply every transformation; scale starts at 1. */
    public static Definition constructed(String name,Family family,boolean animated,List<Conditional> transformations) {
        return new Definition(name,family,family==Family.HATS ? BodyPart.HEAD : BodyPart.BODY,
                animated,false,false,1f,null,transformations,Map.of());
    }
    public static Definition decodeExpanded(JsonObject value) {
        // Deliberately uses cosmeticType: save() writes indexType, but load() reads cosmeticType.
        Family family=Family.valueOf(value.get("cosmeticType").getAsString());
        BodyPart loaded=BodyPart.valueOf(value.get("bodyPart").getAsString());
        var transforms=new ArrayList<Conditional>();
        for (var item:value.getAsJsonArray("transformations")) if (!item.isJsonNull()) transforms.addAll(parseTransformation(item.getAsJsonObject()));
        var compatibility=new LinkedHashMap<String,Boolean>();
        if (value.has("exclude")) for (var item:value.getAsJsonArray("exclude")) if (item.isJsonPrimitive()) compatibility.put(item.getAsString(),false);
        if (value.has("compatible")) for (var item:value.getAsJsonArray("compatible")) if (item.isJsonPrimitive()) compatibility.put(item.getAsString(),true);
        OpenRange range=null;
        if(family==Family.HATS && value.has("heightOffsetRange") && value.get("heightOffsetRange").isJsonArray()) {
            var bounds=value.getAsJsonArray("heightOffsetRange");
            if(bounds.size()==2) range=new OpenRange(bounds.get(0).getAsFloat(),bounds.get(1).getAsFloat());
        }
        return new Definition(value.get("name").getAsString(),family,family==Family.HATS ? BodyPart.HEAD : loaded,
                value.get("animated").getAsBoolean(),flag(value,"dynamic"),flag(value,"showWithArmor"),1f,range,transforms,compatibility);
    }
    private static boolean flag(JsonObject value,String key) { return value.has(key) && value.get(key).getAsBoolean(); }
    /** Matches manager parsing; a top-level condition property is not consumed by that parser. */
    public static List<Conditional> parseTransformation(JsonObject value) {
        if (!value.has("transformType")) return List.of();
        String type=value.get("transformType").getAsString().toUpperCase(Locale.ROOT);
        if (!List.of("SCALE","ROTATE","TRANSLATE","MIXED").contains(type)) throw new IllegalArgumentException("Unknown transform type: "+type);
        JsonObject values=value.getAsJsonObject("values");
        var result=new ArrayList<Conditional>(); boolean conditional=false;
        for (var condition:Condition.values()) {
            String key=condition.name().toLowerCase(Locale.ROOT);
            if (!values.has(key)) continue;
            conditional=true;
            JsonObject vector=values.getAsJsonObject(key);
            // Original reads x/y/z even for MIXED, then adds no conditional mixed operation.
            float x=vector.get("x").getAsFloat(),y=vector.get("y").getAsFloat(),z=vector.get("z").getAsFloat();
            if (!type.equals("MIXED")) result.add(new Conditional(condition,operation(type,vector,x,y,z)));
        }
        if (conditional) return List.copyOf(result);
        if (values.has("x") && values.has("y") && values.has("z")) {
            if (type.equals("MIXED")) {
                // Source combine() applies children directly, without filtering child conditions again.
                var operations=new ArrayList<Operation>();
                for (JsonElement item:value.getAsJsonArray("transformations"))
                    for (var child:parseTransformation(item.getAsJsonObject())) operations.addAll(child.transform().operations());
                result.add(new Conditional(Condition.NONE,new IndexedTransform(operations)));
            } else result.add(new Conditional(Condition.NONE,operation(type,values,values.get("x").getAsFloat(),values.get("y").getAsFloat(),values.get("z").getAsFloat())));
        }
        return List.copyOf(result);
    }
    private static IndexedTransform operation(String type,JsonObject values,float x,float y,float z) {
        return switch(type) {
            case "TRANSLATE" -> new IndexedTransform(List.of(new Translate(x,y,z)));
            case "SCALE" -> new IndexedTransform(List.of(new Scale(x,y,z)));
            case "ROTATE" -> {
                float radians=(float)Math.toRadians(values.get("angle").getAsFloat());
                yield new IndexedTransform(List.of(new Rotate(Axis.X,x*radians,RotationForm.AXIS_QUATERNION),
                        new Rotate(Axis.Y,y*radians,RotationForm.AXIS_QUATERNION),new Rotate(Axis.Z,z*radians,RotationForm.AXIS_QUATERNION)));
            }
            default -> throw new IllegalArgumentException(type);
        };
    }
}
