/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 */
package com.moonsworth.lunar.client.CRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.eliotlash.molang.ParseException;
import com.eliotlash.molang.ast.Evaluatable;
import com.google.common.collect.ImmutableSet;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.CRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import software.bernie.geckolib3.core.builder.Animation;
import software.bernie.geckolib3.core.keyframe.BoneAnimation;
import software.bernie.geckolib3.core.keyframe.EventKeyFrame;
import software.bernie.geckolib3.core.keyframe.ParticleEventKeyFrame;
import software.bernie.geckolib3.core.keyframe.VectorKeyFrameList;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
    }

    public static Set<Map.Entry<String, JsonElement>> COCICIOHOOIIHHHIRCHORHIIHOHRIR(JsonObject jsonObject) {
        return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COCRHOOHOCCIIRORRHHCRCHOHHCHCI(jsonObject.getAsJsonObject("animations"));
    }

    public static List<Map.Entry<String, JsonElement>> OIHIOOCCCHCCROOIHIRCOIIRRRHRCC(JsonObject jsonObject) {
        JsonObject jsonObject2 = jsonObject.getAsJsonObject("bones");
        return jsonObject2 == null ? new ArrayList<Map.Entry<String, JsonElement>>() : new ArrayList<Map.Entry<String, JsonElement>>(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COCRHOOHOCCIIRORRHHCRCHOHHCHCI(jsonObject2));
    }

    public static Set<Map.Entry<String, JsonElement>> HHHIHHHCCHIORIOORIHOICHOORCOOR(JsonObject jsonObject) {
        if (!jsonObject.has("rotation")) {
            return ImmutableSet.of();
        }
        JsonElement jsonElement = jsonObject.get("rotation");
        if (jsonElement.isJsonArray()) {
            return ImmutableSet.of(new AbstractMap.SimpleEntry<String, JsonArray>("0", jsonElement.getAsJsonArray()));
        }
        if (jsonElement.isJsonPrimitive()) {
            JsonPrimitive jsonPrimitive = jsonElement.getAsJsonPrimitive();
            Gson gson = new Gson();
            JsonElement jsonElement2 = gson.toJsonTree(Arrays.asList(jsonPrimitive, jsonPrimitive, jsonPrimitive));
            return ImmutableSet.of(new AbstractMap.SimpleEntry<String, JsonElement>("0", jsonElement2));
        }
        return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COCRHOOHOCCIIRORRHHCRCHOHHCHCI(jsonElement.getAsJsonObject());
    }

    public static Set<Map.Entry<String, JsonElement>> RCRCIRCCHIIHOCCRRICHICCCRHRHIH(JsonObject jsonObject) {
        if (!jsonObject.has("position")) {
            return ImmutableSet.of();
        }
        JsonElement jsonElement = jsonObject.get("position");
        if (jsonElement.isJsonArray()) {
            return ImmutableSet.of(new AbstractMap.SimpleEntry<String, JsonArray>("0", jsonElement.getAsJsonArray()));
        }
        if (jsonElement.isJsonPrimitive()) {
            JsonPrimitive jsonPrimitive = jsonElement.getAsJsonPrimitive();
            Gson gson = new Gson();
            JsonElement jsonElement2 = gson.toJsonTree(Arrays.asList(jsonPrimitive, jsonPrimitive, jsonPrimitive));
            return ImmutableSet.of(new AbstractMap.SimpleEntry<String, JsonElement>("0", jsonElement2));
        }
        return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COCRHOOHOCCIIRORRHHCRCHOHHCHCI(jsonElement.getAsJsonObject());
    }

    public static Set<Map.Entry<String, JsonElement>> CCHRCIIOCOOCHICHORRHRRORCHOIOH(JsonObject jsonObject) {
        if (!jsonObject.has("scale")) {
            return ImmutableSet.of();
        }
        JsonElement jsonElement = jsonObject.get("scale");
        if (jsonElement.isJsonArray()) {
            return ImmutableSet.of(new AbstractMap.SimpleEntry<String, JsonArray>("0", jsonElement.getAsJsonArray()));
        }
        if (jsonElement.isJsonPrimitive()) {
            JsonPrimitive jsonPrimitive = jsonElement.getAsJsonPrimitive();
            Gson gson = new Gson();
            JsonElement jsonElement2 = gson.toJsonTree(Arrays.asList(jsonPrimitive, jsonPrimitive, jsonPrimitive));
            return ImmutableSet.of(new AbstractMap.SimpleEntry<String, JsonElement>("0", jsonElement2));
        }
        return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COCRHOOHOCCIIRORRHHCRCHOHHCHCI(jsonElement.getAsJsonObject());
    }

    public static ArrayList<Map.Entry<String, JsonElement>> IROOICRHIOHHCHCHOCCRCROCRRCOHR(JsonObject jsonObject) {
        JsonObject jsonObject2 = jsonObject.getAsJsonObject("sound_effects");
        return jsonObject2 == null ? new ArrayList<Map.Entry<String, JsonElement>>() : new ArrayList<Map.Entry<String, JsonElement>>(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COCRHOOHOCCIIRORRHHCRCHOHHCHCI(jsonObject2));
    }

    public static ArrayList<Map.Entry<String, JsonElement>> IHIHROICRRHCROCIIIOOHIIHICORIH(JsonObject jsonObject) {
        JsonObject jsonObject2 = jsonObject.getAsJsonObject("particle_effects");
        return jsonObject2 == null ? new ArrayList<Map.Entry<String, JsonElement>>() : new ArrayList<Map.Entry<String, JsonElement>>(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COCRHOOHOCCIIRORRHHCRCHOHHCHCI(jsonObject2));
    }

    public static ArrayList<Map.Entry<String, JsonElement>> ORHHHIOORROROCCHCIRHHCIHHHIHRC(JsonObject jsonObject) {
        JsonObject jsonObject2 = jsonObject.getAsJsonObject("timeline");
        return jsonObject2 == null ? new ArrayList<Map.Entry<String, JsonElement>>() : new ArrayList<Map.Entry<String, JsonElement>>(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COCRHOOHOCCIIRORRHHCRCHOHHCHCI(jsonObject2));
    }

    private static JsonElement CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Set<Map.Entry<String, JsonElement>> set, String string) {
        return (JsonElement)set.stream().filter(entry -> ((String)entry.getKey()).equals(string)).findFirst().orElseThrow(() -> new JSONException("Could not find key: " + string)).getValue();
    }

    public static Map.Entry<String, JsonElement> RRHICHRIRRRCORIIIOICHIOIROCCRO(JsonObject jsonObject, String string) {
        return new AbstractMap.SimpleEntry<String, JsonElement>(string, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COCICIOHOOIIHHHIRCHORHIIHOHRIR(jsonObject), string));
    }

    public static Set<Map.Entry<String, JsonElement>> COCRHOOHOCCIIRORRHHCRCHOHHCHCI(JsonObject jsonObject) {
        return jsonObject.entrySet();
    }

    public static Animation CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Map.Entry<String, JsonElement> entry, HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR) {
        Object object;
        List<Map.Entry<String, JsonElement>> list;
        Object object2;
        Object object3;
        Object object4;
        Animation animation = new Animation();
        JsonObject jsonObject = entry.getValue().getAsJsonObject();
        animation.animationName = entry.getKey();
        JsonElement jsonElement = jsonObject.get("animation_length");
        animation.animationLength = jsonElement == null ? null : Double.valueOf(com.moonsworth.lunar.client.CRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IOOIRIRICCIHRCHRIRIROHIRHICROH(jsonElement.getAsDouble()));
        animation.boneAnimations = new com.moonsworth.lunar.client.util.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<String, BoneAnimation>();
        JsonElement jsonElement2 = jsonObject.get("loop");
        animation.loop = jsonElement2 != null && jsonElement2.getAsBoolean();
        ArrayList<Map.Entry<String, JsonElement>> arrayList = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IROOICRHIOHHCHCHOCCRCROCRRCOHR(jsonObject);
        if (arrayList != null) {
            object4 = arrayList.iterator();
            while (object4.hasNext()) {
                object3 = (Map.Entry)object4.next();
                animation.soundKeyFrames.add(new EventKeyFrame<String>(Double.parseDouble((String)object3.getKey()) * 20.0, ((JsonElement)object3.getValue()).getAsJsonObject().get("effect").getAsString()));
            }
        }
        if ((object4 = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IHIHROICRRHCROCIIIOOHIIHICORIH(jsonObject)) != null) {
            object3 = ((ArrayList)object4).iterator();
            while (object3.hasNext()) {
                object2 = (Map.Entry)object3.next();
                list = ((JsonElement)object2.getValue()).getAsJsonObject();
                JsonElement jsonElement3 = ((JsonObject)((Object)list)).get("effect");
                JsonElement object5 = ((JsonObject)((Object)list)).get("locator");
                object = ((JsonObject)((Object)list)).get("pre_effect_script");
                animation.particleKeyFrames.add(new ParticleEventKeyFrame(Double.parseDouble((String)object2.getKey()) * 20.0, jsonElement3 == null ? "" : jsonElement3.getAsString(), object5 == null ? "" : object5.getAsString(), object == null ? "" : ((JsonElement)object).getAsString()));
            }
        }
        if ((object3 = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ORHHHIOORROROCCHCIRHHCIHHHIHRC(jsonObject)) != null) {
            object2 = ((ArrayList)object3).iterator();
            while (object2.hasNext()) {
                list = (Map.Entry)object2.next();
                animation.customInstructionKeyframes.add(new EventKeyFrame<Evaluatable>(Double.parseDouble((String)list.getKey()) * 20.0, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO((JsonElement)list.getValue())));
            }
        }
        boolean bl = false;
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().RHRHCIRIICHOHRCOCCCIHRORCCCHHR().COHCROOROHIIHOIHIRCCOCIICIRORR()) {
            bl = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().RHRHCIRIICHOHRCOCCCIHRORCCCHHR().CRHROICHOIHOOROOOOROCROIOICIOH.CRROCOHOCHOCHHCOCRCRHCOROOIIIR();
        }
        list = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OIHIOOCCCHCCROOIHIRCOIIRRRHRCC(jsonObject);
        for (Map.Entry entry2 : list) {
            Set<Map.Entry<String, JsonElement>> exception;
            object = new BoneAnimation();
            ((BoneAnimation)object).boneName = (String)entry2.getKey();
            JsonObject jsonObject2 = ((JsonElement)entry2.getValue()).getAsJsonObject();
            try {
                exception = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CCHRCIIOCOOCHICHORRHRRORCHOIOH(jsonObject2);
                ((BoneAnimation)object).scaleKeyFrames = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RCIROCCCRORRRCOCCOIRIOIROCIICH(new ArrayList<Map.Entry<String, JsonElement>>(exception));
            }
            catch (ParseException parseException) {
                if (bl) {
                    com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC((Object)"Invalid molang in file %s at scale keyframe: %s", hHHIHHHCCHIORIOORIHOICHOORCOOR.toString(), jsonObject2.get("rotation").toString());
                    parseException.printStackTrace();
                }
                ((BoneAnimation)object).scaleKeyFrames = new VectorKeyFrameList();
            }
            catch (Exception exception2) {
                ((BoneAnimation)object).scaleKeyFrames = new VectorKeyFrameList();
            }
            try {
                exception = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RCRCIRCCHIIHOCCRRICHICCCRHRHIH(jsonObject2);
                ((BoneAnimation)object).positionKeyFrames = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RCIROCCCRORRRCOCCOIRIOIROCIICH(new ArrayList<Map.Entry<String, JsonElement>>(exception));
            }
            catch (ParseException parseException) {
                if (bl) {
                    com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC((Object)"Invalid molang in file %s at position keyframe: %s", hHHIHHHCCHIORIOORIHOICHOORCOOR.toString(), jsonObject2.get("rotation").toString());
                    parseException.printStackTrace();
                }
                ((BoneAnimation)object).positionKeyFrames = new VectorKeyFrameList();
            }
            catch (Exception exception3) {
                ((BoneAnimation)object).positionKeyFrames = new VectorKeyFrameList();
            }
            try {
                exception = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HHHIHHHCCHIORIOORIHOICHOORCOOR(jsonObject2);
                ((BoneAnimation)object).rotationKeyFrames = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC(new ArrayList<Map.Entry<String, JsonElement>>(exception));
            }
            catch (ParseException parseException) {
                if (bl) {
                    com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC((Object)"Invalid molang in file %s at rotation keyframe: %s", hHHIHHHCCHIORIOORIHOICHOORCOOR.toString(), jsonObject2.get("rotation").toString());
                    parseException.printStackTrace();
                }
                ((BoneAnimation)object).rotationKeyFrames = new VectorKeyFrameList();
            }
            catch (Exception exception4) {
                ((BoneAnimation)object).rotationKeyFrames = new VectorKeyFrameList();
            }
            animation.boneAnimations.put(((BoneAnimation)object).boneName, (BoneAnimation)object);
        }
        if (animation.animationLength == null) {
            animation.animationLength = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(animation.boneAnimations.values());
        }
        return animation;
    }

    private static double HRIIORRRCCIIHRRIOHOHHIHROCIOHI(Collection<BoneAnimation> collection) {
        double d = 0.0;
        for (BoneAnimation boneAnimation : collection) {
            double d2 = boneAnimation.rotationKeyFrames.getLastKeyframeTime();
            double d3 = boneAnimation.positionKeyFrames.getLastKeyframeTime();
            double d4 = boneAnimation.scaleKeyFrames.getLastKeyframeTime();
            d = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRHICOOOCRHRIIHHOHHCRHICHIHROC(d, d2, d3, d4);
        }
        return d == 0.0 ? Double.MAX_VALUE : d;
    }

    static List<Evaluatable> HRIIORRRCCIIHRRIOHOHHIHROCIOHI(JsonArray jsonArray) {
        return new Gson().fromJson((JsonElement)jsonArray, ArrayList.class);
    }

    public static double CRHICOOOCRHRIIHHOHHCRHICHIHROC(double ... dArray) {
        double d = 0.0;
        for (double d2 : dArray) {
            d = Math.max(d2, d);
        }
        return d;
    }
}

