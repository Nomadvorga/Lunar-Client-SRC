/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.ORROHCOIIRHIHRRRICICIHOOCIOIRO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.util.COIRICIRIIORIRCORHOHICHOHHHRHO;
import com.moonsworth.lunar.client.util.IIOHIHHOIRROOCCRCRIRCRCRCCCRRI;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.Style;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    static final private File IIOIHRHHHORCIRRHOICCOOCRIOCRIO = new File(String.valueOf(COIRICIRIIORIRCORHOHICHOHHHRHO.OCRCHRCCOHHRCHHHCHIORHRIHROHHI) + File.separator + "skyblock_rabbit_collection.json");
    static final public HHHIHHHCCHIORIOORIHOICHOORCOOR RICRCHHOCRCIIHHOCCRHOHIOOHRIRR = HHHIHHHCCHIORIOORIHOICHOORCOOR.create("entity.experience_orb.pickup");
    final private com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC RIIIOCHCHOCICRRCCOIRROHHOOORCR;
    private long IRCOHIIHIOCIOIICIOICCORCCORIIH;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        super();
        this.RIIIOCHCHOCICRRCCOIRROHHOOORCR = cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        this.RIIIOCHCHOCICRRCCOIRROHHOOORCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC());
        if (!IIOIHRHHHORCIRRHOICCOOCRIOCRIO.exists()) {
            return;
        }
        try {
            String string;
            String string2 = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCHCOOCIHIIHHOCCOOHHIIOCOIIROC();
            JsonElement jsonElement = JsonParser.parseReader(new FileReader(IIOIHRHHHORCIRRHOICCOOCRIOCRIO));
            if (!jsonElement.isJsonObject()) {
                return;
            }
            JsonObject jsonObject = jsonElement.getAsJsonObject();
            if (!jsonObject.has(string = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getSession().bridge$getProfile().getId().toString())) {
                return;
            }
            JsonObject jsonObject2 = jsonObject.getAsJsonObject(string);
            if (!jsonObject2.has(string2)) {
                return;
            }
            this.RIIIOCHCHOCICRRCCOIRROHHOOORCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(COIRICIRIIORIRCORHOHICHOHHHRHO.HHRIOCCICHIOHOHCRRCIOOCCHCOICI.fromJson((JsonElement)jsonObject2.getAsJsonObject(string2), CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.class));
        }
        catch (IOException iOException) {
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(iOException, "Loading SkyBlock Hoppity Rabbit Collection");
        }
    }

    public void CRIICHIRRCHHICHIOHIOIOHHIRIIRI(String string) {
        if (string == null) {
            return;
        }
        try {
            JsonElement jsonElement;
            if (IIOIHRHHHORCIRRHOICCOOCRIOCRIO.exists()) {
                try {
                    jsonElement = JsonParser.parseReader(new FileReader(IIOIHRHHHORCIRRHOICCOOCRIOCRIO));
                }
                catch (JsonParseException jsonParseException) {
                    jsonElement = new JsonObject();
                }
            } else {
                jsonElement = new JsonObject();
            }
            if (!jsonElement.isJsonObject()) {
                return;
            }
            String string2 = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getSession().bridge$getProfile().getId().toString();
            JsonObject jsonObject = jsonElement.getAsJsonObject();
            JsonObject jsonObject2 = jsonObject.getAsJsonObject(string2);
            if (jsonObject2 == null) {
                jsonObject2 = new JsonObject();
            }
            JsonObject jsonObject3 = COIRICIRIIORIRCORHOHICHOHHHRHO.HHRIOCCICHIOHOHCRRCIOOCCHCOICI.toJsonTree(this.RIIIOCHCHOCICRRCCOIRROHHOOORCR.HRRCHHOHOHRIRIIHIOHCRHRORCHIOC()).getAsJsonObject();
            jsonObject2.add(string, jsonObject3);
            jsonObject.add(string2, jsonObject2);
            try (FileWriter fileWriter = new FileWriter(IIOIHRHHHORCIRRHOICCOOCRIOCRIO);){
                COIRICIRIIORIRCORHOHICHOHHHRHO.HHRIOCCICHIOHOHCRRCIOOCCHCOICI.toJson((JsonElement)jsonObject, (Appendable)fileWriter);
            }
        }
        catch (IOException iOException) {
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(iOException, "Saving SkyBlock Hoppity Rabbit Collection");
        }
        this.RIIIOCHCHOCICRRCCOIRROHHOOORCR.HRRCHHOHOHRIRIIHIOHCRHRORCHIOC().RORCHHORCIHICIIHOIIROIHROICHRI(false);
    }

    public TextComponent CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(long l, long l2) {
        if (this.RIIIOCHCHOCICRRCCOIRROHHOOORCR.OOOHCRHCCOICOIHRIRICHROCIRIRHH() <= 0.0) {
            return (TextComponent)Component.text("Never").style(Style.style(NamedTextColor.RED));
        }
        Style style = this.RIIIOCHCHOCICRRCCOIRROHHOOORCR.CICORCRHRRHHCCHOHOCOIOCRORIICC().HHCRHCCIRCHIROHHOOIIHOCCRICIIC();
        if (l2 >= l) {
            return (TextComponent)Component.text("Now").style(style);
        }
        long l3 = (long)((double)(l - l2) / this.RIIIOCHCHOCICRRCCOIRROHHOOORCR.OOOHCRHCCOICOIHRIRICHROCIRIRHH()) * 1000L;
        return (TextComponent)Component.text(IIOHIHHOIRROOCCRCRIRCRCRCCCRRI.HIICRROROOHOHROORCHHCIIRRCIORC(l3)).style(style);
    }

    public TextComponent IRIRRICCOHORHCCCIIOHOOCOIIROHI(long l) {
        long l2 = this.RIIIOCHCHOCICRRCCOIRROHHOOORCR.RHHICICOOIHRORCIRRHHOOICRICCHC() + this.RIIIOCHCHOCICRRCCOIRROHHOOORCR.HCIIHHCIOHIROIOOORRCHOCRCHRCRC();
        return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(l, l2);
    }

    public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR, int n) {
        long l = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getSystemTime();
        if (l - this.IRCOHIIHIOCIOIICIOICCORCCORIIH <= (long)n) {
            return;
        }
        this.IRCOHIIHIOCIOIICIOICCORCCORIIH = l;
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getSoundHandler().bridge$playSound(hHHIHHHCCHIORIOORIHOICHOORCOOR);
    }

    static {
    }
}

