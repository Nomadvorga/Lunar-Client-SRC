/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 *  org.joml.Quaternionf
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI;

import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.lang.reflect.Type;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public class OCOIRIOIHHHOOIRICRIOCRORIIOROI {
    public static OCOIRIOIHHHOOIRICRIOCRORIIOROI RHOIRIROIIHCRCHCCRHRCIORCCHORO = new OCOIRIOIHHHOOIRICRIOCRORIIOROI(new Vector3f(), new Vector3f(), new Vector3f(1.0f, 1.0f, 1.0f));
    public Vector3f OROIOICCOOOIICOOCIHIIIIRCRCHRH;
    public Vector3f HORHRRORCICCORHRHCIHIIHRHHOOHH;
    public Vector3f CHHIHCOHHOCROIIHCHRICIRICCHHHO;

    public OCOIRIOIHHHOOIRICRIOCRORIIOROI(Vector3f vector3f, Vector3f vector3f2, Vector3f vector3f3) {
        super();
        this.OROIOICCOOOIICOOCIHIIIIRCRCHRH = new Vector3f((Vector3fc)vector3f);
        this.HORHRRORCICCORHRHCIHIIHRHHOOHH = new Vector3f((Vector3fc)vector3f2);
        this.CHHIHCOHHOCROIIHCHRICIRICCHHHO = new Vector3f((Vector3fc)vector3f3);
    }

    @OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=6)
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(boolean bl, ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO) {
        if (this != RHOIRIROIIHCRCHCCRHRCIORCCHORO) {
            float f = this.OROIOICCOOOIICOOCIHIIIIRCRCHRH.x();
            float f2 = this.OROIOICCOOOIICOOCIHIIIIRCRCHRH.y();
            float f3 = this.OROIOICCOOOIICOOCIHIIIIRCRCHRH.z();
            if (bl) {
                f2 = -f2;
                f3 = -f3;
            }
            int n = bl ? -1 : 1;
            iCOIIRIRRICCHHCCHRIHCHIROCOOHO.bridge$translate((float)n * this.HORHRRORCICCORHRHCIHIIHRHHOOHH.x(), this.HORHRRORCICCORHRHCIHIIHRHHOOHH.y(), this.HORHRRORCICCORHRHCIHIIHRHHOOHH.z());
            iCOIIRIRRICCHHCCHRIHCHIROCOOHO.bridge$mulPose(OCOIRIOIHHHOOIRICRIOCRORIIOROI.ROHRORIOICHORHHHCRCIIRRHCCCOIR(Math.toRadians(f), Math.toRadians(f2), Math.toRadians(f3)));
            iCOIIRIRRICCHHCCHRIHCHIROCOOHO.bridge$scale(this.CHHIHCOHHOCROIIHCHRICIRICCHHHO.x(), this.CHHIHCOHHOCROIIHCHRICIRICCHHHO.y(), this.CHHIHCOHHOCROIIHCHRICIRICCHHHO.z());
        }
    }

    @OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(max=5)
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(boolean bl, COCIOCRRHIIRIROIHICIROOIIHCHIR cOCIOCRRHIIRIROIHICIROOIIHCHIR) {
        if (this != RHOIRIROIIHCRCHCCRHRCIORCCHORO) {
            float f = this.OROIOICCOOOIICOOCIHIIIIRCRCHRH.x();
            float f2 = this.OROIOICCOOOIICOOCIHIIIIRCRCHRH.y();
            float f3 = this.OROIOICCOOOIICOOCIHIIIIRCRCHRH.z();
            if (bl) {
                f2 = -f2;
                f3 = -f3;
            }
            int n = bl ? -1 : 1;
            cOCIOCRRHIIRIROIHICIROOIIHCHIR.translate((float)n * this.HORHRRORCICCORHRHCIHIIHRHHOOHH.x(), this.HORHRRORCICCORHRHCIHIIHRHHOOHH.y(), this.HORHRRORCICCORHRHCIHIIHRHHOOHH.z());
            cOCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OCOIRIOIHHHOOIRICRIOCRORIIOROI.ROHRORIOICHORHHHCRCIIRRHCCCOIR(Math.toRadians(f), Math.toRadians(f2), Math.toRadians(f3)));
            cOCIOCRRHIIRIROIHICIROOIIHCHIR.scale(this.CHHIHCOHHOCROIIHCHRICIRICCHHHO.x(), this.CHHIHCOHHOCROIIHCHRICIRICCHHHO.y(), this.CHHIHCOHHOCROIIHCHRICIRICCHHHO.z());
        }
    }

    public static Quaternionf ROHRORIOICHORHHHCRCIIRRHCCCOIR(double d, double d2, double d3) {
        float f = (float)Math.sin(0.5 * d);
        float f2 = (float)Math.cos(0.5 * d);
        float f3 = (float)Math.sin(0.5 * d2);
        float f4 = (float)Math.cos(0.5 * d2);
        float f5 = (float)Math.sin(0.5 * d3);
        float f6 = (float)Math.cos(0.5 * d3);
        float f7 = f * f4 * f6 + f2 * f3 * f5;
        float f8 = f2 * f3 * f6 - f * f4 * f5;
        float f9 = f * f3 * f6 + f2 * f4 * f5;
        float f10 = f2 * f4 * f6 - f * f3 * f5;
        return new Quaternionf(f7, f8, f9, f10);
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (this.getClass() != object.getClass()) {
            return false;
        }
        OCOIRIOIHHHOOIRICRIOCRORIIOROI oCOIRIOIHHHOOIRICRIOCRORIIOROI = (OCOIRIOIHHHOOIRICRIOCRORIIOROI)object;
        return this.OROIOICCOOOIICOOCIHIIIIRCRCHRH.equals((Object)oCOIRIOIHHHOOIRICRIOCRORIIOROI.OROIOICCOOOIICOOCIHIIIIRCRCHRH) && this.CHHIHCOHHOCROIIHCHRICIRICCHHHO.equals((Object)oCOIRIOIHHHOOIRICRIOCRORIIOROI.CHHIHCOHHOCROIIHCHRICIRICCHHHO) && this.HORHRRORCICCORHRHCIHIIHRHHOOHH.equals((Object)oCOIRIOIHHHOOIRICRIOCRORIIOROI.HORHRRORCICCORHRHCIHIIHRHHOOHH);
    }

    public int hashCode() {
        int n = this.OROIOICCOOOIICOOCIHIIIIRCRCHRH.hashCode();
        n = 31 * n + this.HORHRRORCICCORHRHCIHIIHRHHOOHH.hashCode();
        n = 31 * n + this.CHHIHCOHHOCROIIHCHRICIRICCHHHO.hashCode();
        return n;
    }

    public static JsonArray CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonObject jsonObject, String string) {
        if (jsonObject.has(string)) {
            return OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(jsonObject.get(string), string);
        }
        throw new JsonSyntaxException("Missing " + string + ", expected to find a JsonArray");
    }

    public static JsonArray OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(JsonElement jsonElement, String string) {
        if (jsonElement.isJsonArray()) {
            return jsonElement.getAsJsonArray();
        }
        throw new JsonSyntaxException("Expected " + string + " to be a JsonArray");
    }

    public static float CRRRHIIOROHIIOHRHHHRHOHIHCROHC(JsonElement jsonElement, String string) {
        if (jsonElement.isJsonPrimitive() && jsonElement.getAsJsonPrimitive().isNumber()) {
            return jsonElement.getAsFloat();
        }
        throw new JsonSyntaxException("Expected " + string + " to be a Float");
    }

    static {
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    implements JsonDeserializer<OCOIRIOIHHHOOIRICRIOCRORIIOROI> {
        public static Vector3f CCHHHORRRRROIIIOHOOHHROHROCOCO = new Vector3f(0.0f, 0.0f, 0.0f);
        public static Vector3f RRHHOOIOHICCCHHRIHCRRHRHHHIHOC = new Vector3f(0.0f, 0.0f, 0.0f);
        public static Vector3f RHIHHCCCOOOIIRCHOHHOHIHCOHCRRC = new Vector3f(1.0f, 1.0f, 1.0f);
        public static float CCIOHICRRROIHRRIIRCIHCRCHCOIRI;
        public static float CHHCIHOIHCIIRORIIRRRRRCIIRIHOI;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
            super();
        }

        public OCOIRIOIHHHOOIRICRIOCRORIIOROI CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
            JsonObject jsonObject = jsonElement.getAsJsonObject();
            Vector3f vector3f = this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, "rotation", CCHHHORRRRROIIIOHOOHHROHROCOCO);
            Vector3f vector3f2 = this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, "translation", RRHHOOIOHICCCHHRIHCRRHRHHHIHOC);
            vector3f2.mul(0.0625f);
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(vector3f2, -5.0f, 5.0f);
            Vector3f vector3f3 = this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, "scale", RHIHHCCCOOOIIRCHOHHOHIHCOHCRRC);
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(vector3f3, -4.0f, 4.0f);
            return new OCOIRIOIHHHOOIRICRIOCRORIIOROI(vector3f, vector3f2, vector3f3);
        }

        private static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Vector3f vector3f, float f, float f2) {
            vector3f.set(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.clamp(vector3f.x, f, f2), CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.clamp(vector3f.y, f, f2), CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.clamp(vector3f.z, f, f2));
        }

        public static float clamp(float f, float f2, float f3) {
            return Math.min(f3, Math.max(f, f2));
        }

        public Vector3f CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonObject jsonObject, String string, Vector3f vector3f) {
            if (!jsonObject.has(string)) {
                return vector3f;
            }
            JsonArray jsonArray = OCOIRIOIHHHOOIRICRIOCRORIIOROI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject, string);
            if (jsonArray.size() != 3) {
                throw new JsonParseException("Expected 3 " + string + " values, found: " + jsonArray.size());
            }
            float[] fArray = new float[3];
            for (int i = 0; i < fArray.length; ++i) {
                fArray[i] = OCOIRIOIHHHOOIRICRIOCRORIIOROI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(jsonArray.get(i), string + "[" + i + "]");
            }
            return new Vector3f(fArray[0], fArray[1], fArray[2]);
        }

        @Override
        public /* synthetic */ Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
            return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonElement, type, jsonDeserializationContext);
        }

        static {
        }
    }
}

