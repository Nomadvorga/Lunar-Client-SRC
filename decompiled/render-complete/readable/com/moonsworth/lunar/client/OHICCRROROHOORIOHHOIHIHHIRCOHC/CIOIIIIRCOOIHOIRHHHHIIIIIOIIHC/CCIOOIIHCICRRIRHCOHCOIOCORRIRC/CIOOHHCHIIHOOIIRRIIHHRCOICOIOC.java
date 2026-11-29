/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CCIOOIIHCICRRIRHCOHCOIOCORRIRC;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.moonsworth.lunar.client.util.COIRICIRIIORIRCORHOHICHOHHHRHO;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import lombok.Generated;

class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    private boolean loaded = false;
    private List<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> HIHHRIROHOIHCOCCRCIIORHCORIORR;
    private List<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> RHHCRHROCIHRIIIIOHHICOHCIHHHOH;

    CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
    }

    public void load() {
        this.HIHHRIROHOIHCOCCRCIIORHCORIORR = new ArrayList<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>();
        this.RHHCRHROCIHRIIIIOHHICOHCIHHHOH = new ArrayList<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>();
        this.loaded = true;
        String string = "hypixel/teamview.json";
        Path path = COIRICIRIIORIRCORHOHICHOHHHRHO.OCCOCIOCCCCROROCRHCORRICHHCORR.resolve(string);
        if (!path.toFile().exists()) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((Object)"Unable to load %s, file doesn't exist", string);
            return;
        }
        String string2 = Files.readString(path);
        JsonElement jsonElement = JsonParser.parseString(string2);
        if (!jsonElement.isJsonObject()) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((Object)"Unable to load %s, not a json object", string);
            return;
        }
        JsonObject jsonObject = jsonElement.getAsJsonObject();
        if (jsonObject.has("partySupport")) {
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject.getAsJsonArray("partySupport"), this.HIHHRIROHOIHCOCCRCIIORHCORIORR);
        }
        if (jsonObject.has("blacklist")) {
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject.getAsJsonArray("blacklist"), this.RHHCRHROCIHRIIIIOHHICOHCIHHHOH);
        }
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonArray jsonArray, List<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> list) {
        for (JsonElement jsonElement : jsonArray) {
            if (!(jsonElement instanceof JsonObject)) continue;
            JsonObject jsonObject = (JsonObject)jsonElement;
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = null;
            if (jsonObject.has("gametype")) {
                cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(new String[]{jsonObject.get("gametype").getAsString()}, false);
            } else if (jsonObject.has("gametypeRegex")) {
                cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(new String[]{jsonObject.get("gametypeRegex").getAsString()}, true);
            } else if (jsonObject.has("gametypes")) {
                cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(jsonObject.get("gametypes")), false);
            }
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2 = null;
            if (jsonObject.has("mode")) {
                cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2 = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(new String[]{jsonObject.get("mode").getAsString()}, false);
            } else if (jsonObject.has("modeRegex")) {
                cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2 = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(new String[]{jsonObject.get("modeRegex").getAsString()}, true);
            } else if (jsonObject.has("modes")) {
                cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2 = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(jsonObject.get("modes")), false);
            }
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC3 = null;
            if (jsonObject.has("map")) {
                cIOOHHCHIIHOOIIRRIIHHRCOICOIOC3 = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(new String[]{jsonObject.get("map").getAsString()}, false);
            } else if (jsonObject.has("mapRegex")) {
                cIOOHHCHIIHOOIIRRIIHHRCOICOIOC3 = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(new String[]{jsonObject.get("mapRegex").getAsString()}, true);
            } else if (jsonObject.has("maps")) {
                cIOOHHCHIIHOOIIRRIIHHRCOICOIOC3 = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(jsonObject.get("maps")), false);
            }
            list.add(new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC3));
        }
    }

    private String[] OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(JsonElement jsonElement) {
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = (JsonArray)jsonElement;
            String[] stringArray = new String[jsonArray.size()];
            for (int i = 0; i < jsonArray.size(); ++i) {
                JsonElement jsonElement2 = jsonArray.get(i);
                if (!jsonElement2.isJsonPrimitive()) continue;
                stringArray[i] = jsonElement2.getAsString();
            }
            return stringArray;
        }
        return new String[0];
    }

    public boolean OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(com.moonsworth.lunar.client.IHRRIHORRHOCOIOROOCIHROHHCOIRH.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IICHRCOIHRHIIOORROHOIHCOCCCHHC() || cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ROHCHICCICHRIIOOOCHHRHRCCCCRCO == null) {
            return true;
        }
        for (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO : this.HIHHRIROHOIHCOCCRCIIORHCORIORR) {
            if (!oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC)) continue;
            return true;
        }
        return false;
    }

    public boolean CRRRHIIOROHIIOHRHHHRHOHIHCROHC(com.moonsworth.lunar.client.IHRRIHORRHOCOIOROOCIHROHHCOIRH.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IICHRCOIHRHIIOORROHOIHCOCCCHHC()) {
            return false;
        }
        for (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO : this.RHHCRHROCIHRIIIIOHHICOHCIHHHOH) {
            if (!oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC)) continue;
            return true;
        }
        return false;
    }

    @Generated
    public boolean isLoaded() {
        return this.loaded;
    }

    private static final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends Record {
        final private String[] RIRROCIRRRIOICOOCOHCIRIRCRROHO;
        final private boolean CHORHRORROOORHHRCCHHOHCOHICHCH;

        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String[] stringArray, boolean bl) {
            super();
            this.RIRROCIRRRIOICOOCOHCIRIRCRROHO = stringArray;
            this.CHORHRORROOORHHRCCHHOHCOHICHCH = bl;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "keys;regex", "RIRROCIRRRIOICOOCOHCIRIRCRROHO", "CHORHRORROOORHHRCCHHOHCOHICHCH"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "keys;regex", "RIRROCIRRRIOICOOCOHCIRIRCRROHO", "CHORHRORROOORHHRCCHHOHCOHICHCH"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "keys;regex", "RIRROCIRRRIOICOOCOHCIRIRCRROHO", "CHORHRORROOORHHRCCHHOHCOHICHCH"}, this, object);
        }

        public String[] OHCORIRCOORICIRCHHOCRRRRCOOCOI() {
            return this.RIRROCIRRRIOICOOCOHCIRIRCRROHO;
        }

        public boolean CCHRCIIOCOOCHICHORRHRRORCHOIOH() {
            return this.CHORHRORROOORHHRCCHHOHCOHICHCH;
        }
    }

    private static final class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
    extends Record {
        @Nullable
        final private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HHRHORIRRRHCIICCOROCCCIRCRRCCC;
        @Nullable
        final private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RHRHOROROOOOCHCCORHRHIORRIOHII;
        @Nullable
        final private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IOIIHCOICCORHOOIOICHCCOCCIOHCC;

        private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(@Nullable CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, @Nullable CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2, @Nullable CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC3) {
            super();
            this.HHRHORIRRRHCIICCOROCCCIRCRRCCC = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
            this.RHRHOROROOOOCHCCORHRHIORRIOHII = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2;
            this.IOIIHCOICCORHOOIOICHCCOCCIOHCC = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC3;
        }

        public boolean CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(com.moonsworth.lunar.client.IHRRIHORRHOCOIOROOCIHROHHCOIRH.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
            return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.HHRHORIRRRHCIICCOROCCCIRCRRCCC, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CHCRHHCRORRCHOOIRIHOHOIRCIRIRR) && this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.RHRHOROROOOOCHCCORHRHIORRIOHII, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ROHCHICCICHRIIOOOCHHRHRCCCCRCO) && this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.IOIIHCOICCORHOOIOICHCCOCCIOHCC, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRIOCHIOHICHCORROOCCHROORIOROR);
        }

        private boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, String string) {
            if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == null || cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RIRROCIRRRIOICOOCOHCIRIRCRROHO.length == 0) {
                return true;
            }
            if (string == null) {
                return false;
            }
            for (String string2 : cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RIRROCIRRRIOICOOCOHCIRIRCRROHO) {
                if (!(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CHORHRORROOORHHRCCHHOHCOHICHCH ? string.matches(string2) : string.equals(string2))) continue;
                return true;
            }
            return false;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "gametype;mode;map", "HHRHORIRRRHCIICCOROCCCIRCRRCCC", "RHRHOROROOOOCHCCORHRHIORRIOHII", "IOIIHCOICCORHOOIOICHCCOCCIOHCC"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "gametype;mode;map", "HHRHORIRRRHCIICCOROCCCIRCRRCCC", "RHRHOROROOOOCHCCORHRHIORRIOHII", "IOIIHCOICCORHOOIOICHCCOCCIOHCC"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.class, "gametype;mode;map", "HHRHORIRRRHCIICCOROCCCIRCRRCCC", "RHRHOROROOOOCHCCORHRHIORRIOHII", "IOIIHCOICCORHOOIOICHCCOCCIOHCC"}, this, object);
        }

        @Nullable
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RICOICICHHCHCRCICOCCRIOCRICIII() {
            return this.HHRHORIRRRHCIICCOROCCCIRCRRCCC;
        }

        @Nullable
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HIHORRRIOCCOOIHOIHHCOCIICRHHHC() {
            return this.RHRHOROROOOOCHCCORHRHIORRIOHII;
        }

        @Nullable
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IHHCHHCOIHIRHRIHIHHICCIRHIHRRH() {
            return this.IOIIHCOICCORHOOIOICHCCOCCIOHCC;
        }
    }
}

