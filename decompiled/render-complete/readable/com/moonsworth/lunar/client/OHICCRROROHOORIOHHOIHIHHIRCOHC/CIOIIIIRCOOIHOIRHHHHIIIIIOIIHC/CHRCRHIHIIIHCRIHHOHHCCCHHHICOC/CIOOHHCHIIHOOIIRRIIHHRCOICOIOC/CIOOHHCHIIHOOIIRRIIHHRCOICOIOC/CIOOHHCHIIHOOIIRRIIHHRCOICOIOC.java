/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO
 *  org.apache.commons.lang3.text.WordUtils
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import com.moonsworth.lunar.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.COCRHOOHOCCIIRORRHHCRCHOHHCHCI;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.zip.DataFormatException;
import java.util.zip.ZipFile;
import javax.annotation.Nullable;
import org.apache.commons.lang3.text.WordUtils;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
extends com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    static final public int IRHRCIHCOCOCIIIOROCROOHIHOICRO = 0;
    final private File RHICRCIROCHRRHOROOIOIICIORCCRC = new File(OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getMcDataDir(), "BLClient-Mod-Profiles");
    private DataInputStream RRCRHCRIRRICCCRIIOOHCHIHCORHCO;
    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO ICCOOCHHHOICCCOICIOROHOOIIORIC;
    private CRRRHIIOROHIIOHRHHHRHOHIHCROHC RICOHICIHHOIOCHROOOICHHHCCIIRH;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, String string2) {
        super(string, string2);
    }

    @Override
    public List<ICOIIRIRRICCHHCCHRIHCHIROCOOHO<String, String>> HOOCIRHCIHOHCIRCCOIIHORHRICIHR() {
        if (this.RHICRCIROCHRRHOROOIOIICIORCCRC == null || !this.RHICRCIROCHRRHOROOIOIICIORCCRC.exists() || !this.RHICRCIROCHRRHOROOIOIICIORCCRC.isDirectory()) {
            return Collections.emptyList();
        }
        File[] fileArray = this.RHICRCIROCHRRHOROOIOIICIORCCRC.listFiles();
        if (fileArray == null) {
            return Collections.emptyList();
        }
        ArrayList<ICOIIRIRRICCHHCCHRIHCHIROCOOHO<String, String>> arrayList = new ArrayList<ICOIIRIRRICCHHCCHRIHCHIROCOOHO<String, String>>();
        for (File file : fileArray) {
            String string;
            if (!this.COIRICIRIIORIRCORHOHICHOHHHRHO(file) || (string = this.CRHICOOOCRHRIIHHOHHCRHICHIHROC(file)) == null) continue;
            arrayList.add((ICOIIRIRRICCHHCCHRIHCHIROCOOHO<String, String>)ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RHOIROOICIIRHHIHICCHOCCHIOHROO((Object)file.getName(), (Object)string));
        }
        return arrayList;
    }

    private boolean COIRICIRIIORIRCORHOHICHOHHHRHO(File file) {
        boolean bl;
        if (!file.isFile()) {
            return false;
        }
        ZipFile zipFile = new ZipFile(file);
        try {
            bl = true;
        }
        catch (Throwable throwable) {
            try {
                try {
                    zipFile.close();
                }
                catch (Throwable throwable2) {
                    throwable.addSuppressed(throwable2);
                }
                throw throwable;
            }
            catch (IOException iOException) {
                return false;
            }
        }
        zipFile.close();
        return bl;
    }

    /*
     * Exception decompiling
     */
    private String CRHICOOOCRHRIIHHOHHCRHICHIHROC(File var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 3 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    @Override
    public Collection<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> HIHIOORROORIICRIHCRIIHRRHIRHOR(@Nullable String string, String string2) {
        if (string2.startsWith("BLCWP:") && string2.endsWith(";")) {
            return this.HIRCHHICCHIROCORICROROCCOIRCHR(string2);
        }
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Waypoints", (Object)("Importing waypoints from Badlion: " + string), new Object[0]);
        try {
            JsonObject jsonObject = JsonParser.parseString(string2).getAsJsonObject();
            return this.CICIOCIOOCROCIORCRHOHHRRIOOHHI(jsonObject);
        }
        catch (JsonParseException jsonParseException) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC("Waypoints", (Object)("Failed to parse BLC JSON data: " + jsonParseException.getMessage()), jsonParseException);
            return Collections.emptyList();
        }
    }

    private Collection<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> CICIOCIOOCROCIORCRHOHHRRIOOHHI(JsonObject jsonObject) {
        if (!jsonObject.has("waypoints")) {
            return Collections.emptyList();
        }
        JsonObject jsonObject2 = jsonObject.getAsJsonObject("waypoints");
        if (!jsonObject2.has("newWaypoints")) {
            return Collections.emptyList();
        }
        JsonArray jsonArray = jsonObject2.getAsJsonArray("newWaypoints");
        ArrayList<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> arrayList = new ArrayList<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>();
        for (JsonElement jsonElement : jsonArray) {
            JsonObject jsonObject3 = jsonElement.getAsJsonObject();
            if (!jsonObject3.has("waypoints")) continue;
            JsonArray jsonArray2 = jsonObject3.getAsJsonArray("waypoints");
            for (JsonElement jsonElement2 : jsonArray2) {
                JsonObject jsonObject4 = jsonElement2.getAsJsonObject();
                com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(jsonObject4, jsonObject3);
                if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == null) continue;
                arrayList.add(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
            }
        }
        return arrayList;
    }

    private com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(JsonObject jsonObject, JsonObject jsonObject2) {
        try {
            JsonObject jsonObject3 = this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(jsonObject, jsonObject2);
            String string = jsonObject3.get("TYPE").getAsString();
            String string2 = this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(string, jsonObject3);
            String string3 = this.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(string, jsonObject3);
            return com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HCICOORORIORHIOHRRHCCOOOICIOCR().RHOCRHCCCHRHRCCHIRRROOHHIICHHO(jsonObject.get("name").getAsString()).HRRIOCCRRHOHIRHCIHIRHHHRIORRCR(jsonObject.getAsJsonObject("enabled").getAsJsonPrimitive("value").getAsBoolean()).HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(COCRHOOHOCCIIRORRHHCRCHOHHCHCI.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(jsonObject.get("x").getAsDouble(), jsonObject.get("y").getAsDouble(), jsonObject.get("z").getAsDouble())).OOCICCRCRHCIHCCOHCOCHOIIHRICOH(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(string, jsonObject3)).HCHOROIRRCCORHROCICIRIIROCHCHR(this.HIOORHCOIHOOOICOCRHROCHOCIICHR(string3)).OHIHHCRIHHOROCHIIICHCRIRROORII(string2).IICRCIROHRRHRCCHOOOCCRHCRRRCRH(false).CIOOORRIHCCCOHOROICOCHHRRCHHOO();
        }
        catch (Exception exception) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC("Waypoints", (Object)("Failed to create waypoint from JSON: " + exception.getMessage()), exception);
            return null;
        }
    }

    private String HRIIORRRCCIIHRRIOHOHHIHROCIOHI(String string, JsonObject jsonObject) {
        if (string.equals("Singleplayer")) {
            return "sp:" + jsonObject.get("WORLD").getAsString();
        }
        return "mp:" + jsonObject.get("SERVER").getAsString();
    }

    private String OOOIOHCCCRHHIIRHHIORRIOIRORICO(String string, JsonObject jsonObject) {
        if (string.equals("Singleplayer")) {
            return WordUtils.capitalize((String)jsonObject.get("WORLD").getAsString());
        }
        return WordUtils.capitalize((String)jsonObject.get("SERVER").getAsString());
    }

    private String CRIHCRIRROOHHOHCCHOCIICHHIRRHR(String string, JsonObject jsonObject) {
        if (string.equals("Singleplayer")) {
            return WordUtils.capitalize((String)jsonObject.get("WORLD_DIMENSION").getAsString());
        }
        return WordUtils.capitalize((String)jsonObject.get("SERVER_DIMENSION").getAsString());
    }

    private int HIOORHCOIHOOOICOCRHROCHOCIICHR(String string) {
        String string2 = string.toLowerCase();
        if (string2.contains("nether")) {
            return -1;
        }
        if (string2.contains("end")) {
            return 1;
        }
        return 0;
    }

    private JsonObject CRRRHIIOROHIIOHRHHHRHOHIHCROHC(JsonObject jsonObject, JsonObject jsonObject2) {
        if (jsonObject.has("renderConditions")) {
            return jsonObject.getAsJsonObject("renderConditions").getAsJsonObject("values");
        }
        return jsonObject2.getAsJsonObject("renderConditions").getAsJsonObject("values");
    }

    public Collection<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> HIRCHHICCHIROCORICROROCCOIRCHR(String string) {
        byte[] byArray = Base64.getDecoder().decode(string.substring(6, string.length() - 1));
        this.RRCRHCRIRRICCCRIIOOHCHIHCORHCO = new DataInputStream(new ByteArrayInputStream(byArray));
        int n = this.readUnsignedByte();
        if (n > 0) {
            throw new IOException("Unsupported data version: " + n);
        }
        this.ICCOOCHHHOICCCOICIOROHOOIIORIC = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(this);
        try {
            this.RICOHICIHHOIOCHROOOICHHHCCIIRH = new CRRRHIIOROHIIOHRHHHRHOHIHCROHC(this);
        }
        catch (DataFormatException dataFormatException) {
            throw new IOException("Failed to initialize string decoder", dataFormatException);
        }
        com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("Waypoints", (Object)"Compressed BLC waypoint format not fully implemented", new Object[0]);
        return Collections.emptyList();
    }

    public String readString() {
        return this.RICOHICIHHOIOCHROOOICHHHCCIIRH.readString();
    }

    public boolean readBool() {
        return this.ICCOOCHHHOICCCOICIOROHOOIIORIC.HCHOCROCHRHRORICCRRRICIIHOCORC();
    }

    public int readInt() {
        return this.RRCRHCRIRRICCCRIIOOHCHIHCORHCO.readInt();
    }

    public long HRRHCOCRHRHHOCOOIOCCROOHIHIRCO() {
        boolean bl = this.readBool();
        if (!bl) {
            return this.readUnsignedByte();
        }
        boolean bl2 = this.readBool();
        if (!bl2) {
            return this.readUnsignedShort();
        }
        return this.readUnsignedInt();
    }

    private int readUnsignedShort() {
        return this.RRCRHCRIRRICCCRIIOOHCHIHCORHCO.readShort() - Short.MIN_VALUE;
    }

    public long readUnsignedInt() {
        return this.RRCRHCRIRRICCCRIIOOHCHIHCORHCO.readInt() - Integer.MIN_VALUE;
    }

    public int readUnsignedByte() {
        return this.RRCRHCRIRRICCCRIIOOHCHIHCORHCO.readByte() - -128;
    }

    public byte[] RHCOROCOCRHCCOHCOHOROIIIRIHCII(int n) {
        byte[] byArray = new byte[n];
        this.RRCRHCRIRRICCCRIIOOHCHIHCORHCO.read(byArray);
        return byArray;
    }
}

