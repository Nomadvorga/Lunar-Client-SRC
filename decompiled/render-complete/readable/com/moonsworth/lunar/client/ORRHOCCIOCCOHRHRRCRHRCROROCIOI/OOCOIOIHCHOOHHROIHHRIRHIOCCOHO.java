/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  lombok.Generated
 *  org.apache.commons.io.FileUtils
 */
package com.moonsworth.lunar.client.ORRHOCCIOCCOHRHRRCRHRCROROCIOI;

import com.google.common.collect.ImmutableList;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RRHICHRIRRRCORIIIOICHIOIROCCRO.CCIHRCIHIIRIRCCRORROORHRRRICCC;
import com.moonsworth.lunar.client.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.util.COIRICIRIIORIRCORHOHICHOHHHRHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.LinkedList;
import java.util.List;
import lombok.Generated;
import org.apache.commons.io.FileUtils;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
implements OOOIOHCCCRHHIIRHHIORRIOIRORICO,
HRIIORRRCCIIHRRIOHOHHIHROCIOHI,
com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOOIOHCCCRHHIIRHHIORRIOIRORICO {
    public final static ImmutableList<String> ICICIIHOROOCCRIICOROIRHHROHRIC = ImmutableList.of((Object)"Arena PvP", (Object)"Hypixel Skyblock", (Object)"UHC");
    final private static ImmutableList<String> OIICHHHORIRHIIOOOIIIHOOCICROHI = ImmutableList.of((Object)"controls.json", (Object)"general.json", (Object)"mods.json", (Object)"performance.json");
    final private List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> HOCCORROHRRIOIRIRHCHIHOIIICOHC = new LinkedList<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>();
    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RCHOROHRCORCOOHHRRCOOCHHHOIORR;
    private long HORHCHIOOROIORHIHCHRORORHCROHR;
    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RRRHIOOHICCIRCCIIRHHORIRHCRRHI;

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super();
        this.handle(CCIHRCIHIIRIRCCRORROORHRRRICCC.class, cCIHRCIHIIRIRCCRORROORHRRRICCC -> {
            if (this.RRRHIOOHICCIRCCIIRHHORIRHCRRHI != null) {
                this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(this.RRRHIOOHICCIRCCIIRHHORIRHCRRHI);
                this.RRRHIOOHICCIRCCIIRHHORIRHCRRHI = null;
            }
        });
    }

    public List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> ROCIHHOOHHHRCIHHHOHCRHCOCOHOIR() {
        LinkedList<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> linkedList = new LinkedList<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>(this.HOCCORROHRRIOIRIRHCHIHOIIICOHC);
        linkedList.sort((cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2) -> cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RICCHOCHIHHIRCCOICRIRHOCIHIIII() ? 1 : (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.RICCHOCHIHHIRCCOICRIRHOCIHIIII() ? -1 : 0));
        return linkedList;
    }

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OHCHRRCIIICHCIIIRCRCRHIIRIIOOR() {
        for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC : this.HOCCORROHRRIOIRIRHCHIHOIIICOHC) {
            if (!cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RICCHOCHIHHIRCCOICRIRHOCIHIIII()) continue;
            return cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
        }
        return null;
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        if (this.RCHOROHRCORCOOHHRRCOOCHHHOIORR.equals(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC)) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((Object)"Profile", "We are attempt to switch to the current loaded profile.");
            return;
        }
        this.HORHCHIOOROIORHIHCHRORORHCROHR = System.currentTimeMillis();
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().RCORCIHOIIRIHOIROIOCCCCHHOCHHC().close();
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().HHRCIRORROORRCRIICRRHCROCOHOOH();
        this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().RCORCIHOIIRIHOIROIOCCCCHHOCHHC().init();
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().IOHICCCIICRHRCRRRHROIHCOCIOICI();
    }

    public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        this.RRRHIOOHICCIRCCIIRHHORIRHCRRHI = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
    }

    public void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        this.HOCCORROHRRIOIRIRHCHIHOIIICOHC.remove(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        try {
            FileUtils.deleteDirectory((File)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getFile());
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
    }

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CIRCRCCOOICHROIROIIHCCICCRIIHH(String string) {
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.CRHRIRRCCCOOOHICIIHCIOIORIICOH(), string, false, false);
        this.HOCCORROHRRIOIRIRHCHIHOIIICOHC.add(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        return cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
    }

    public void ICOIIRIRRICCHHCCHRIHCHIROCOOHO(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        this.RCHOROHRCORCOOHHRRCOOCHHHOIORR.setActive(false);
        cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.setActive(true);
        this.RCHOROHRCORCOOHHRRCOOCHHHOIORR = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
    }

    @Override
    public void close() {
        JsonArray jsonArray = new JsonArray();
        for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC object : this.HOCCORROHRRIOIRIRHCHIHOIIICOHC) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("name", object.getName());
            jsonObject.addProperty("displayName", object.getDisplayName());
            jsonObject.addProperty("default", object.RICCHOCHIHHIRCCOICRIRHOCIHIIII());
            jsonObject.addProperty("active", object.isActive());
            jsonObject.addProperty("iconName", object.COOIOIHHCOHORHRORROROHRHRRCROC());
            jsonObject.addProperty("server", object.getServer());
            jsonArray.add(jsonObject);
        }
        File file = new File(String.valueOf(COIRICIRIIORIRCORHOHICHOHHHRHO.OCRCHRCCOHHRCHHHCHIORHRIHROHHI) + File.separator + "profile_manager.json");
        try {
            if (!file.exists() && !file.createNewFile()) {
                return;
            }
            try (FileWriter exception = new FileWriter(file);){
                COIRICIRIIORIRCORHOHICHOHHHRHO.HHRIOCCICHIOHOHCRRCIOOCCHCOICI.toJson((JsonElement)jsonArray, (Appendable)exception);
            }
        }
        catch (Exception exception) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC((Object)"Couldn't save to file [%s]", exception.getMessage());
        }
    }

    private JsonArray IHOHCCHHRORIHIHRCHCHHHHOCOOCCR() {
        JsonArray jsonArray = new JsonArray();
        for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC : this.HOCCORROHRRIOIRIRHCHIHOIIICOHC) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("name", cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getName());
            jsonObject.addProperty("displayName", cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getDisplayName());
            jsonObject.addProperty("default", cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RICCHOCHIHHIRCCOICRIRHOCIHIIII());
            jsonObject.addProperty("active", cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.isActive());
            jsonObject.addProperty("iconName", cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COOIOIHHCOHORHRORROROHRHRRCROC());
            jsonObject.addProperty("server", cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getServer());
            jsonArray.add(jsonObject);
        }
        return jsonArray;
    }

    @Override
    public void init() {
        File file = new File(String.valueOf(COIRICIRIIORIRCORHOHICHOHHHRHO.OCRCHRCCOHHRCHHHCHIORHRIHROHHI) + File.separator + "profile_manager.json");
        if (!file.exists()) {
            this.RCHOROHRCORCOOHHRRCOOCHHHOIORR = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("Default", true, true);
            this.HOCCORROHRRIOIRIRHCHIHOIIICOHC.add(this.RCHOROHRCORCOOHHRRCOOCHHHOIORR);
            for (String string : ICICIIHOROOCCRIICOROIRHHROHRIC) {
                this.RIIOIRRICIHIIORRIOCRCHRIIRCRHC(string);
            }
            return;
        }
        try {
            JsonParser jsonParser = new JsonParser();
            JsonElement jsonElement = jsonParser.parse(new FileReader(file));
            if (jsonElement.isJsonArray()) {
                for (JsonElement jsonElement2 : jsonElement.getAsJsonArray()) {
                    JsonObject jsonObject = jsonElement2.getAsJsonObject();
                    String string = jsonObject.has("iconName") && !jsonObject.get("iconName").isJsonNull() ? jsonObject.get("iconName").getAsString() : "";
                    String string2 = jsonObject.has("server") && !jsonObject.get("server").isJsonNull() ? jsonObject.get("server").getAsString() : "";
                    CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonObject.get("name").getAsString(), jsonObject.get("displayName").getAsString(), jsonObject.get("default").getAsBoolean(), jsonObject.get("active").getAsBoolean(), string);
                    cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RHOHOHIRCCOIIRIRIHOROIIOCCRHHC(string2);
                    this.HOCCORROHRRIOIRIRHCHIHOIIICOHC.add(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
                    if (!cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.isActive()) continue;
                    this.RCHOROHRCORCOOHHRRCOOCHHHOIORR = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
                }
            }
        }
        catch (Exception exception) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC((Object)("Couldn't load file [" + exception.getMessage() + "]"), new Object[0]);
        }
        if (this.RCHOROHRCORCOOHHRRCOOCHHHOIORR == null) {
            this.RCHOROHRCORCOOHHRRCOOCHHHOIORR = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("Default", true, true);
            this.HOCCORROHRRIOIRIRHCHIHOIIICOHC.add(this.RCHOROHRCORCOOHHRRCOOCHHHOIORR);
        }
    }

    private void RIIOIRRICIHIIORRIOCRCHRIIRCRHC(String string) {
        this.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(string, -1);
    }

    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC COOCOOOHIOOOOCHRIRIRORHOHIOCHR(String string, int n) {
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(string, false, false);
        switch (string) {
            case "Arena PvP": {
                cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HCICORIRRHCCIRIIIRCCIHCHIHORRI("crossed-swords");
                break;
            }
            case "Hypixel Skyblock": {
                cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HCICORIRRHCCIRIIIRCCIHCHIHORRI("hypixel");
                break;
            }
            case "UHC": {
                cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HCICORIRRHCCIRIIIRCCIHCHIHORRI("apple");
            }
        }
        for (String string2 : OIICHHHORIRHIIOOOIIIHOOCICROHI) {
            try {
                InputStream inputStream = this.getClass().getResourceAsStream("/assets/profiles/" + string + "/" + string2);
                byte[] byArray = new byte[inputStream.available()];
                inputStream.read(byArray);
                File file = new File(String.valueOf(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getFile()) + File.separator + string2);
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                ((OutputStream)fileOutputStream).write(byArray);
            }
            catch (IOException iOException) {
                iOException.printStackTrace();
            }
        }
        if (n == -1) {
            this.HOCCORROHRRIOIRIRHCHIHOIIICOHC.add(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        } else {
            this.HOCCORROHRRIOIRIRHCHIHOIIICOHC.add(n, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        }
        return cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
    }

    @Override
    public JsonElement provide() {
        JsonObject jsonObject = new JsonObject();
        if (this.RCHOROHRCORCOOHHRRCOOCHHHOIORR != null) {
            jsonObject.addProperty("activeProfile", this.RCHOROHRCORCOOHHRRCOOCHHHOIORR.getName());
        }
        JsonArray jsonArray = new JsonArray();
        for (String string : ICICIIHOROOCCRIICOROIRHHROHRIC) {
            jsonArray.add(string);
        }
        jsonObject.add("defaultProfiles", jsonArray);
        jsonObject.add("profiles", this.IHOHCCHHRORIHIHRCHCHHHHOCOOCCR());
        return jsonObject;
    }

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HRIIORRRCCIIHRRIOHOHHIHROCIOHI(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        String string = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getName();
        if (!ICICIIHOROOCCRIICOROIRHHROHRIC.contains((Object)string)) {
            return null;
        }
        int n = this.HOCCORROHRRIOIRIRHCHIHOIIICOHC.indexOf(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.isActive()) {
            this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(this.OHCHRRCIIICHCIIIRCRCRHIIRIIOOR());
        }
        this.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        return this.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(string, n);
    }

    @Generated
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CRHRIRRCCCOOOHICIIHCIOIORIICOH() {
        return this.RCHOROHRCORCOOHHRRCOOCHHHOIORR;
    }

    @Generated
    public long IRCIICOOHOIHHCIHHOCHOHOCORHHCR() {
        return this.HORHCHIOOROIORHIHCHRORORHCROHR;
    }

    static {
    }
}

