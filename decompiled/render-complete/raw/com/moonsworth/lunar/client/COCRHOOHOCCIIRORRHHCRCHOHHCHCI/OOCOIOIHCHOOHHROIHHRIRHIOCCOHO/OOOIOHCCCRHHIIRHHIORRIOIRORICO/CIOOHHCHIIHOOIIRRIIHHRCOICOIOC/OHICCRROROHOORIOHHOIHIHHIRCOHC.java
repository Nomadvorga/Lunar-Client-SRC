/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import org.jetbrains.annotations.Nullable;

public class OHICCRROROHOORIOHHOIHIHHIRCOHC
implements com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public OHICCRROROHOORIOHHOIHIHHIRCOHC() {
        super();
    }

    @Override
    public JsonElement provide() {
        return this.RHCHCORICOOOHCCRORIIOHCICRCRHH();
    }

    @Override
    @Nullable
    public JsonElement IRHOORHHHHOHCCCHORHCICHIIHHCII() {
        return this.provide();
    }

    private JsonElement RHCHCORICOOOHCCRORIIOHCICRCRHH() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("branch", com.moonsworth.lunar.client.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HCOCCHHCIHIHCRIIIHHCOIRRHCHORC);
        jsonObject.addProperty("fullGitHash", com.moonsworth.lunar.client.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RIOHHCOCIHRROHCHIIIHROHORICROO);
        jsonObject.addProperty("production", com.moonsworth.lunar.client.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RIOHICOHHCOICORRHIRICCOOCIICHC);
        jsonObject.addProperty("minecraftVersionStr", com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getMinecraftVersion().HRCIRHOCOCHHOHOCCIHICCHOOOHIHC());
        jsonObject.addProperty("minecraftVersion", OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION);
        jsonObject.addProperty("version", CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CHICICIIIHIRCRIIIIHHROHHOIOORR());
        jsonObject.addProperty("scale", OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHIOHHCROCIOHRCHIORHCOHIHICCIO(true));
        jsonObject.addProperty("uiBranch", com.moonsworth.lunar.client.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HICCCCHROHRROHOHIIHCCICOIRRIRO);
        jsonObject.addProperty("uiGitHash", com.moonsworth.lunar.client.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IOHHCHRCCRRCCROOCIOICORIRRHHCC);
        jsonObject.addProperty("modern", com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getMinecraftVersion().OICOHIHIOROHRIRIIHCHOCOHHCCHOH());
        jsonObject.addProperty("legacy", com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getMinecraftVersion().OIHOHIIHIRICCOIIHICHCHRRHRCIRR());
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.add("lunarInfo", jsonObject);
        return jsonObject2;
    }
}

