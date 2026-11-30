/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.lunar.client.util.RHOOCIRCIOICHIOOOCHOIHRRROIIOC;
import java.io.File;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
extends CRRRHIIOROHIIOHRHHHRHOHIHCROHC
implements com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    private final File COHOOHHHRIIRCOOROROHRROCCHIOII = new File(OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getMcDataDir(), "resourcepacks");
    private long CCRCRCHOHRICRHRIROORHOHCIHIIHO = 0L;
    private JsonArray ROHCHCHOIIRCIOCIIRHOHHCRRCROIO = new JsonArray();

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
    }

    @Override
    public JsonElement provide() {
        return this.IRHOORHHHHOHCCCHORHCICHIIHHCII();
    }

    @Override
    public JsonElement IRHOORHHHHOHCCCHORHCICHIIHHCII() {
        if (System.currentTimeMillis() - this.CCRCRCHOHRICRHRIROORHOHCIHIIHO < 2000L) {
            return this.ROHCHCHOIIRCIOCIIRHOHHCRRCROIO;
        }
        this.CCRCRCHOHRICRHRIROORHOHCIHIIHO = System.currentTimeMillis();
        JsonArray jsonArray = new JsonArray();
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.COHOOHHHRIIRCOOROROHRROCCHIOII, jsonArray);
        File file = new File(OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getMcDataDir(), "assets");
        for (File file2 : OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getAllBuiltInPacksFiles()) {
            JsonObject jsonObject = new JsonObject();
            String string = file2.getName();
            String string2 = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getBuiltInPackName(new File(file2.getName()).getName());
            if (string2 != null) {
                string = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().OIHIOICCCIHOCIHIHHIIOIHICIICCI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("rewind", string2, new Object[0]);
            }
            jsonObject.addProperty("name", string);
            jsonObject.addProperty("path", OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(file2.toPath(), file.toPath()).toString().replace("\\", "/"));
            jsonObject.addProperty("type", "pack");
            jsonArray.add(jsonObject);
        }
        this.ROHCHCHOIIRCIOCIIRHOHHCRRCROIO = jsonArray;
        return this.ROHCHCHOIIRCIOCIIRHOHHCRRCROIO;
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(File file, JsonArray jsonArray) {
        File[] fileArray = file.listFiles();
        if (fileArray == null) {
            return;
        }
        for (File file2 : fileArray) {
            if (RHOOCIRCIOICHIOOOCHOIHRRROIIOC.isMacos() && file2.getAbsolutePath().matches(".*[^\\x00-\\x7F].*")) continue;
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("name", file2.getName());
            if (file2.isDirectory() && !new File(file2, "pack.mcmeta").exists()) {
                JsonArray jsonArray2 = new JsonArray();
                jsonObject.addProperty("type", "folder");
                jsonObject.add("packs", jsonArray2);
                jsonArray.add(jsonObject);
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(file2, jsonArray2);
                continue;
            }
            if ((file2.isDirectory() || !file2.getName().endsWith(".zip")) && (!file2.isDirectory() || !new File(file2, "pack.mcmeta").exists())) continue;
            jsonObject.addProperty("path", OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(file2.toPath(), this.COHOOHHHRIIRCOOROROHRROCCHIOII.toPath()).toString().replace("\\", "/"));
            jsonObject.addProperty("type", "pack");
            jsonArray.add(jsonObject);
        }
    }
}

