package dev.renderhud.cosmetics.indexed;

import com.google.gson.JsonObject;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/** Source profiles are explicit: retained sparse indexes use supplemental installed-client code. */
public final class IndexedDefinitions {
    private IndexedDefinitions() {}

    public enum Evidence { MAIN_JAR_EXPANDED, SUPPLEMENTAL_SPARSE }
    public enum Family { HATS, BODYWEAR }
    public enum ArmorSlot { HEAD, CHEST, LEGS }
    public enum BodyPart {
        HEAD(ArmorSlot.HEAD, "head"), BODY(ArmorSlot.CHEST, "low_body"),
        RIGHT_ARM(null, "right_arm"), LEFT_ARM(null, "left_arm"),
        RIGHT_LEG(ArmorSlot.LEGS, "right_leg"), LEFT_LEG(ArmorSlot.LEGS, "left_leg");
        private final ArmorSlot armorSlot;
        private final String emoteBone;
        BodyPart(ArmorSlot armorSlot, String emoteBone) { this.armorSlot=armorSlot; this.emoteBone=emoteBone; }
        public boolean hasArmorSlot() { return armorSlot != null; }
        public ArmorSlot getArmorSlot() { return armorSlot; }
        public String emoteBone() { return emoteBone; }
    }
    public record SkinLayerFit(float translateY, float scale) {}
    /** Original Range.open: endpoints are excluded; this is UI eligibility, not a render-time clamp. */
    public record OpenRange(float lower, float upper) {
        public OpenRange { if (!(lower < upper)) throw new IllegalArgumentException("Invalid open height range"); }
        public boolean contains(float value) { return value > lower && value < upper; }
    }
    public record Definition(String name, Family family, BodyPart bodyPart, boolean showWithArmor,
                             String compatibilityPreset, Boolean scaleWithHelmet, SkinLayerFit skinLayerFit,
                             OpenRange heightOffsetRange, List<String> unconsumedKeys) {
        public Definition {
            Objects.requireNonNull(name); Objects.requireNonNull(family); Objects.requireNonNull(bodyPart);
            unconsumedKeys=List.copyOf(unconsumedKeys);
        }
        public Evidence evidence() { return Evidence.SUPPLEMENTAL_SPARSE; }
        public String defaultTexture() { return asset("webp"); }
        public String defaultMesh() { return asset("obj"); }
        private String asset(String extension) {
            return "lunar-jit:cosmetics/models/"+family.name().toLowerCase(Locale.ROOT)+"/"+name+"/"+name+"."+extension;
        }
        /** Metadata's nullable scaleWithHelmet takes precedence over the index's nullable value. */
        public Boolean scaleWithHelmet(Boolean metadataOverride) { return metadataOverride != null ? metadataOverride : scaleWithHelmet; }
    }

    /** Matches installed sparse constructors, including the HATS subclass's forced HEAD getter. */
    public static Definition expandRetained(Family family, String key, JsonObject overrides) {
        Objects.requireNonNull(family); Objects.requireNonNull(overrides);
        String name=Objects.requireNonNull(key).toLowerCase(Locale.ROOT);
        // Parse even for HATS: the original load rejects an invalid enum before its getter forces HEAD.
        BodyPart loaded=overrides.has("bodyPart") ? BodyPart.valueOf(overrides.get("bodyPart").getAsString())
                : family==Family.HATS ? BodyPart.HEAD : BodyPart.BODY;
        BodyPart attachment=family==Family.HATS ? BodyPart.HEAD : loaded;
        boolean show=!overrides.has("showWithArmor") || overrides.get("showWithArmor").getAsBoolean();
        String compat=overrides.has("compat") ? overrides.get("compat").getAsString() : null;
        Boolean helmet=overrides.has("scaleWithHelmet") ? overrides.get("scaleWithHelmet").getAsBoolean() : null;
        SkinLayerFit fit=null;
        if (overrides.has("skinLayerFit")) {
            var value=overrides.getAsJsonObject("skinLayerFit");
            fit=new SkinLayerFit(value.get("translateY").getAsFloat(),value.get("scale").getAsFloat());
        }
        OpenRange range=null;
        if (family==Family.HATS && overrides.has("heightOffsetRange") && overrides.get("heightOffsetRange").isJsonArray()) {
            var value=overrides.getAsJsonArray("heightOffsetRange");
            if (value.size()==2) range=new OpenRange(value.get(0).getAsFloat(),value.get(1).getAsFloat());
        }
        var consumed=family==Family.HATS
                ? List.of("bodyPart","showWithArmor","compat","scaleWithHelmet","skinLayerFit","heightOffsetRange")
                : List.of("bodyPart","showWithArmor","compat","scaleWithHelmet","skinLayerFit");
        var unconsumed=overrides.keySet().stream().filter(k->!consumed.contains(k)).toList();
        return new Definition(name,family,attachment,show,compat,helmet,fit,range,unconsumed);
    }

    /** Copies both flat keyed indexes. Missing names stay missing; there is no guessed fallback. */
    public static Index readRetained(JsonObject hats, JsonObject bodywear) {
        return new Index(expand(Family.HATS,hats),expand(Family.BODYWEAR,bodywear));
    }
    private static Map<String,Definition> expand(Family family, JsonObject json) {
        var result=new LinkedHashMap<String,Definition>();
        for (var entry:json.entrySet()) {
            var definition=expandRetained(family,entry.getKey(),entry.getValue().getAsJsonObject());
            result.put(definition.name(),definition);
        }
        return result;
    }
    public record Index(Map<String,Definition> hats, Map<String,Definition> bodywear) {
        public Index {
            hats=Collections.unmodifiableMap(new LinkedHashMap<>(hats));
            bodywear=Collections.unmodifiableMap(new LinkedHashMap<>(bodywear));
        }
        /** Original manager lookup: hats first, then bodywear, by catalog metadata indexType. */
        public Optional<Definition> find(String indexType) {
            String key=Objects.requireNonNull(indexType).toLowerCase(Locale.ROOT);
            Definition value=hats.get(key);
            return Optional.ofNullable(value!=null ? value : bodywear.get(key));
        }
    }
}
