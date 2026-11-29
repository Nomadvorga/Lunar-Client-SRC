/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.moonsworth.lunar.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

public class COIRICIRIIORIRCORHOHICHOHHHRHO
implements Serializable {
    private static final long HICOHOOHHOCICHIRROIROIROOICRRC = 1L;
    public static final String OIHRCRHROHCOHOHHRIOIHOCIOOCRIC = "duration_ms";
    @SerializedName(value="duration_ms")
    private BigDecimal RHOIOHIHROOCRCOOHRHHRHHIOOOOOR;
    public static final String HRRORRIIRCICIIIHHCHRHRCHOCHOIH = "properties";
    @SerializedName(value="properties")
    private List<String> IRHCOICIHOCOOHIIRCOHHCIHOCHIHC = new ArrayList<String>();
    public static HashSet<String> ICIRCOCOCIOCCCOHHIHHOIRHICRCHC = new HashSet();
    public static HashSet<String> RHCOROCOCRHCCOHCOHOROIIIRIHCII;

    public COIRICIRIIORIRCORHOHICHOHHHRHO() {
        super();
    }

    public COIRICIRIIORIRCORHOHICHOHHHRHO OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(BigDecimal bigDecimal) {
        this.RHOIOHIHROOCRCOOHRHHRHHIOOOOOR = bigDecimal;
        return this;
    }

    @Nonnull
    public BigDecimal RCROOCHOCIRIRHCOHOCORRHCRCHIOI() {
        return this.RHOIOHIHROOCRCOOHRHHRHHIOOOOOR;
    }

    public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(BigDecimal bigDecimal) {
        this.RHOIOHIHROOCRCOOHRHHRHHIOOOOOR = bigDecimal;
    }

    public COIRICIRIIORIRCORHOHICHOHHHRHO COCIOCRRHIIRIROIHICIROOIIHCHIR(List<String> list) {
        this.IRHCOICIHOCOOHIIRCOHHCIHOCHIHC = list;
        return this;
    }

    public COIRICIRIIORIRCORHOHICHOHHHRHO OORHCRIROIRCRHHOHIORRHIIHHOIRH(String string) {
        if (this.IRHCOICIHOCOOHIIRCOHHCIHOCHIHC == null) {
            this.IRHCOICIHOCOOHIIRCOHHCIHOCHIHC = new ArrayList<String>();
        }
        this.IRHCOICIHOCOOHIIRCOHHCIHOCHIHC.add(string);
        return this;
    }

    @Nullable
    public List<String> RRHOROCHIOOIOIIICCOHHHCHOCOCRH() {
        return this.IRHCOICIHOCOOHIIRCOHHCIHOCHIHC;
    }

    public void HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(List<String> list) {
        this.IRHCOICIHOCOOHIIRCOHHCIHOCHIHC = list;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        COIRICIRIIORIRCORHOHICHOHHHRHO cOIRICIRIIORIRCORHOHICHOHHHRHO = (COIRICIRIIORIRCORHOHICHOHHHRHO)object;
        return Objects.equals(this.RHOIOHIHROOCRCOOHRHHRHHIOOOOOR, cOIRICIRIIORIRCORHOHICHOHHHRHO.RHOIOHIHROOCRCOOHRHHRHHIOOOOOR) && Objects.equals(this.IRHCOICIHOCOOHIIRCOHHCIHOCHIHC, cOIRICIRIIORIRCORHOHICHOHHHRHO.IRHCOICIHOCOOHIIRCOHHCIHOCHIHC);
    }

    public int hashCode() {
        return Objects.hash(this.RHOIOHIHROOCRCOOHRHHRHHIOOOOOR, this.IRHCOICIHOCOOHIIRCOHHCIHOCHIHC);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("class GameRewindBaseLayer {\n");
        stringBuilder.append("    durationMs: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.RHOIOHIHROOCRCOOHRHHRHHIOOOOOR)).append("\n");
        stringBuilder.append("    properties: ").append(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(this.IRHCOICIHOCOOHIIRCOHHCIHOCHIHC)).append("\n");
        stringBuilder.append("}");
        return stringBuilder.toString();
    }

    private String HRIIORRRCCIIHRRIOHOHHIHROCIOHI(Object object) {
        if (object == null) {
            return "null";
        }
        return object.toString().replace("\n", "\n    ");
    }

    public static void validateJsonElement(JsonElement jsonElement) {
        if (jsonElement == null && !RHCOROCOCRHCCOHCOHOROIIIRIHCII.isEmpty()) {
            throw new IllegalArgumentException(String.format("The required field(s) %s in GameRewindBaseLayer is not found in the empty JSON string", RHCOROCOCRHCCOHCOHOROIIIRIHCII.toString()));
        }
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        if (jsonObject.get("properties") != null && !jsonObject.get("properties").isJsonNull() && !jsonObject.get("properties").isJsonArray()) {
            throw new IllegalArgumentException(String.format("Expected the field `properties` to be an array in the JSON string but got `%s`", jsonObject.get("properties").toString()));
        }
    }

    public static COIRICIRIIORIRCORHOHICHOHHHRHO RHOCOOHORRIHICOCICCCCIROOOOCOR(String string) {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.RRHIROCICOCCHRIIOHHIIIOIHIRRHC().fromJson(string, COIRICIRIIORIRCORHOHICHOHHHRHO.class);
    }

    public String IIOHIHHOIRROOCCRCRIRCRCRCCCRRI() {
        return OOOIOHCCCRHHIIRHHIORRIOIRORICO.RRHIROCICOCCHRIIOHHIIIOIHIRRHC().toJson(this);
    }

    static {
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("duration_ms");
        ICIRCOCOCIOCCCOHHIHHOIRHICRCHC.add("properties");
        RHCOROCOCRHCCOHCOHOROIIIRIHCII = new HashSet();
        RHCOROCOCRHCCOHCOHOROIIIRIHCII.add("duration_ms");
    }
}

