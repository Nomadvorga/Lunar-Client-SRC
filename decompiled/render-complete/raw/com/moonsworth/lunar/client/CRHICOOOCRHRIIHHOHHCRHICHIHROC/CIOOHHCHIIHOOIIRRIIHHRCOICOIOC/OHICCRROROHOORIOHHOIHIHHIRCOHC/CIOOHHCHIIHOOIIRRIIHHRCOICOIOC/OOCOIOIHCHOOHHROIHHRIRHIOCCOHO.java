/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.math.NumberUtils
 */
package com.moonsworth.lunar.client.CRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.eliotlash.molang.Molang;
import com.eliotlash.molang.ast.Evaluatable;
import com.eliotlash.molang.ast.EvaluatableExpr;
import com.eliotlash.molang.ast.EvaluatableStmt;
import com.eliotlash.molang.ast.Expr;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.CRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.apache.commons.lang3.math.NumberUtils;
import software.bernie.geckolib3.core.easing.EasingType;
import software.bernie.geckolib3.core.keyframe.KeyFrame;
import software.bernie.geckolib3.core.keyframe.VectorKeyFrameList;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super();
    }

    private static VectorKeyFrameList<KeyFrame<Evaluatable>> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(List<Map.Entry<String, JsonElement>> list, boolean bl) {
        Evaluatable evaluatable = null;
        Evaluatable evaluatable2 = null;
        Evaluatable evaluatable3 = null;
        ArrayList<KeyFrame<Evaluatable>> arrayList = new ArrayList<KeyFrame<Evaluatable>>();
        ArrayList<KeyFrame<Evaluatable>> arrayList2 = new ArrayList<KeyFrame<Evaluatable>>();
        ArrayList<KeyFrame<Evaluatable>> arrayList3 = new ArrayList<KeyFrame<Evaluatable>>();
        for (int i = 0; i < list.size(); ++i) {
            KeyFrame<Evaluatable> keyFrame;
            KeyFrame<Evaluatable> keyFrame2;
            KeyFrame<Evaluatable> keyFrame3;
            Evaluatable evaluatable4;
            Map.Entry<String, JsonElement> entry = list.get(i);
            if (entry.getKey().equals("easing") || entry.getKey().equals("easingArgs")) continue;
            Map.Entry<String, JsonElement> entry2 = i == 0 ? null : list.get(i - 1);
            Double d = entry2 == null ? 0.0 : Double.parseDouble(entry2.getKey());
            Double d2 = NumberUtils.isNumber((String)entry.getKey()) ? Double.parseDouble(entry.getKey()) : 0.0;
            Double d3 = d2 - d;
            JsonArray jsonArray = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(entry.getValue());
            Evaluatable evaluatable5 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO(jsonArray.get(0));
            Evaluatable evaluatable6 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO(jsonArray.get(1));
            Evaluatable evaluatable7 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO(jsonArray.get(2));
            Evaluatable evaluatable8 = bl && evaluatable5.isConstant() ? new com.moonsworth.lunar.client.HHIICHROIRHHCIRCIIOCOOHICCRIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Math.toRadians(-evaluatable5.getConstant())) : evaluatable5;
            Evaluatable evaluatable9 = bl && evaluatable6.isConstant() ? new com.moonsworth.lunar.client.HHIICHROIRHHCIRCIIOCOOHICCRIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Math.toRadians(-evaluatable6.getConstant())) : evaluatable6;
            Evaluatable evaluatable10 = evaluatable4 = bl && evaluatable7.isConstant() ? new com.moonsworth.lunar.client.HHIICHROIRHHCIRCIIOCOOHICCRIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Math.toRadians(evaluatable7.getConstant())) : evaluatable7;
            if (entry.getValue().isJsonObject() && OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(entry.getValue())) {
                EasingType easingType = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO(entry.getValue());
                if (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(entry.getValue())) {
                    List<Evaluatable> list2 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(entry.getValue());
                    keyFrame3 = new KeyFrame<Evaluatable>(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IOOIRIRICCIHRCHRIRIROHIRHICROH(d3), i == 0 ? evaluatable8 : evaluatable, evaluatable8, easingType, list2);
                    keyFrame2 = new KeyFrame<Evaluatable>(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IOOIRIRICCIHRCHRIRIROHIRHICROH(d3), i == 0 ? evaluatable9 : evaluatable2, evaluatable9, easingType, list2);
                    keyFrame = new KeyFrame<Evaluatable>(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IOOIRIRICCIHRCHRIRIROHIRHICROH(d3), i == 0 ? evaluatable4 : evaluatable3, evaluatable4, easingType, list2);
                } else {
                    keyFrame3 = new KeyFrame<Evaluatable>(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IOOIRIRICCIHRCHRIRIROHIRHICROH(d3), i == 0 ? evaluatable8 : evaluatable, evaluatable8, easingType);
                    keyFrame2 = new KeyFrame<Evaluatable>(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IOOIRIRICCIHRCHRIRIROHIRHICROH(d3), i == 0 ? evaluatable9 : evaluatable2, evaluatable9, easingType);
                    keyFrame = new KeyFrame<Evaluatable>(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IOOIRIRICCIHRCHRIRIROHIRHICROH(d3), i == 0 ? evaluatable4 : evaluatable3, evaluatable4, easingType);
                }
            } else {
                keyFrame3 = new KeyFrame<Evaluatable>(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IOOIRIRICCIHRCHRIRIROHIRHICROH(d3), i == 0 ? evaluatable8 : evaluatable, evaluatable8);
                keyFrame2 = new KeyFrame<Evaluatable>(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IOOIRIRICCIHRCHRIRIROHIRHICROH(d3), i == 0 ? evaluatable9 : evaluatable2, evaluatable9);
                keyFrame = new KeyFrame<Evaluatable>(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IOOIRIRICCIHRCHRIRIROHIRHICROH(d3), i == 0 ? evaluatable4 : evaluatable3, evaluatable4);
            }
            evaluatable = evaluatable8;
            evaluatable2 = evaluatable9;
            evaluatable3 = evaluatable4;
            arrayList.add(keyFrame3);
            arrayList2.add(keyFrame2);
            arrayList3.add(keyFrame);
        }
        return new VectorKeyFrameList<KeyFrame<Evaluatable>>(arrayList, arrayList2, arrayList3);
    }

    private static JsonArray CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(JsonElement jsonElement) {
        if (jsonElement.isJsonArray()) {
            return jsonElement.getAsJsonArray();
        }
        return jsonElement.getAsJsonObject().get("vector").getAsJsonArray();
    }

    private static boolean ICOIIRIRRICCHHCCHRIHCHIROCOOHO(JsonElement jsonElement) {
        return jsonElement.getAsJsonObject().has("easing");
    }

    private static boolean HRIIORRRCCIIHRRIOHOHHIHROCIOHI(JsonElement jsonElement) {
        return jsonElement.getAsJsonObject().has("easingArgs");
    }

    private static EasingType OOOIOHCCCRHHIIRHHIORRIOIRORICO(JsonElement jsonElement) {
        String string = jsonElement.getAsJsonObject().get("easing").getAsString();
        try {
            String string2 = Character.toUpperCase(string.charAt(0)) + string.substring(1);
            EasingType easingType = EasingType.valueOf(string2);
            return easingType;
        }
        catch (Exception exception) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC((Object)"Unknown easing type: {}", string);
            throw new RuntimeException(exception);
        }
    }

    private static List<Evaluatable> CRIHCRIRROOHHOHCCHOCIICHHIRRHR(JsonElement jsonElement) {
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        JsonElement jsonElement2 = jsonObject.get("easingArgs");
        JsonArray jsonArray = jsonElement2.getAsJsonArray();
        return com.moonsworth.lunar.client.CRHICOOOCRHRIIHHOHHCRHICHIHROC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(jsonArray);
    }

    public static VectorKeyFrameList<KeyFrame<Evaluatable>> RCIROCCCRORRRCOCCOIRIOIROCIICH(List<Map.Entry<String, JsonElement>> list) {
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(list, false);
    }

    public static VectorKeyFrameList<KeyFrame<Evaluatable>> CHRCRHIHIIIHCRIHHOHHCCCHHHICOC(List<Map.Entry<String, JsonElement>> list) {
        VectorKeyFrameList<KeyFrame<Evaluatable>> vectorKeyFrameList = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(list, true);
        return new VectorKeyFrameList<KeyFrame<Evaluatable>>(vectorKeyFrameList.xKeyFrames, vectorKeyFrameList.yKeyFrames, vectorKeyFrameList.zKeyFrames);
    }

    public static Evaluatable RRHICHRIRRRCORIIIOICHIOIROCCRO(JsonElement jsonElement) {
        if (jsonElement.getAsJsonPrimitive().isString()) {
            return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RCCCOOCHHOOOCICCOHRRCRCCIICIOC(jsonElement.getAsString());
        }
        return new com.moonsworth.lunar.client.HHIICHROIRHHCIRCIIOCOOHICCRIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonElement.getAsDouble());
    }

    public static Evaluatable RCCCOOCHHOOOCICCOHRRCRCCIICIOC(String string) {
        if (string.contains("\n") || string.contains(";")) {
            return new EvaluatableStmt(Molang.parse(string));
        }
        Expr expr = Molang.parseExpression(string);
        if (expr instanceof Expr.Constant) {
            Expr.Constant constant = (Expr.Constant)expr;
            return new com.moonsworth.lunar.client.HHIICHROIRHHCIRCIIOCOOHICCRIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(constant.value());
        }
        return new EvaluatableExpr(expr);
    }
}

