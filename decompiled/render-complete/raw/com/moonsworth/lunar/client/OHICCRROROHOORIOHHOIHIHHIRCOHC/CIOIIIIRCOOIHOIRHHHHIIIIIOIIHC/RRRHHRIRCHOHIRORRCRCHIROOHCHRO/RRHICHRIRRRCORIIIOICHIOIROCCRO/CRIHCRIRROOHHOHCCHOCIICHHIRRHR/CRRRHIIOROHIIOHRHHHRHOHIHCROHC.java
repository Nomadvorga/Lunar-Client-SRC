/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;

import com.google.gson.JsonObject;
import com.lunarclient.items.ItemsResponse;
import com.lunarclient.items.item.Item;
import com.lunarclient.items.item.skin.Skin;
import com.lunarclient.util.skyblock.SkyBlockItemsUtil;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.RHRIIIOICIOOICOHOIHHIIRORHORIR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.util.COIRICIRIIORIRCORHOHICHOHHHRHO;
import com.moonsworth.lunar.client.util.IOOIRIRICCIHRCHRIRIROHIRHICROH;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.lunar.client.util.RORRORIHIIOIOOIRHIHIIIHROCOHHR;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import lombok.Generated;

public final class CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    private static final Pattern RCIRCHIIHOHHICCRRHCOCORIHIHHHR = Pattern.compile("%%(\\w+)%%");
    public static ItemsResponse IHRHCHCCCOROHHCRIOOIRHHORIHOOO;
    public static Item[] items;
    public static final Map<String, Item> CCRIICROOHOIRRIIROHHRRRRHRRCHO;
    public static final Map<String, String> ORCCIIRCHCROROCIOOCHOCHCROCCCI;
    public static final Map<String, String> CHRRIIHOHRORRIOHOROIRIOIIORHRR;

    public static void onEnable() {
        if (IHRHCHCCCOROHHCRIOOIRHHORIHOOO == null || !IHRHCHCCCOROHHCRIOOIRHHORIHOOO.success()) {
            IOOIRIRICCIHRCHRIRIROHIRHICROH.ORHHHIOORROROCCHCIRHHCIHHHIHRC(() -> {
                String string;
                IHRHCHCCCOROHHCRIOOIRHHORIHOOO = SkyBlockItemsUtil.getItemsSync();
                if (IHRHCHCCCOROHHCRIOOIRHHORIHOOO == null || !IHRHCHCCCOROHHCRIOOIRHHORIHOOO.success()) {
                    return;
                }
                items = IHRHCHCCCOROHHCRIOOIRHHORIHOOO.items();
                for (Item object : items) {
                    CCRIICROOHOIRRIIROHHRRRRHRRCHO.put(object.id(), object);
                    string = RCIRCHIIHOHHICCRRHCOCORIHIHHHR.matcher(object.name()).replaceAll(matchResult -> {
                        try {
                            String string = matchResult.group(1).toUpperCase(Locale.ROOT);
                            return ICOIIRIRRICCHHCCHRIHCHIROCOOHO.valueOf(string).toString();
                        }
                        catch (IllegalArgumentException illegalArgumentException) {
                            return matchResult.group();
                        }
                    });
                    ORCCIIRCHCROROCIOOCHOCHCROCCCI.put(object.id(), string);
                    CHRRIIHOHRORRIOHOROIRIOIIORHRR.put(string, object.id());
                }
                Map<String, String> map = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().ICHCRCHCRHOOCIHOHCHIHCHICCCOOC().CCCCRRICOCOCIIORRCOORCRIRRRCRC().RCICRHRRIHIIROOHOIHRIHHHOORCOR();
                if (map == null) {
                    return;
                }
                for (Map.Entry entry : map.entrySet()) {
                    String string2 = (String)entry.getKey();
                    string = (String)entry.getValue();
                    ORCCIIRCHCROROCIOOCHOCHCROCCCI.put(string2, string);
                    CHRRIIHOHRORRIOHOROIRIOIIORHRR.put(string, string2);
                }
            });
        }
    }

    @Nullable
    public static RHRIIIOICIOOICOHOIHHIIRORHORIR IHICHCCIROIHCCRHCOORHRHOOIRHIR(String string) {
        Item item = CCRIICROOHOIRRIIROHHRRRRHRRCHO.get(string);
        return item != null ? CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(item, string) : null;
    }

    @Nullable
    public static RHRIIIOICIOOICOHOIHHIIRORHORIR CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Item item, String string) {
        Skin skin = item.skin();
        if (skin == null) {
            return null;
        }
        String string2 = skin.value();
        String string3 = new String(Base64.getDecoder().decode(string2), StandardCharsets.UTF_8);
        JsonObject jsonObject = COIRICIRIIORIRCORHOHICHOHHHRHO.HHRIOCCICHIOHOHCRRCIOOCCHCOICI.fromJson(string3, JsonObject.class);
        String string4 = RORRORIHIIOIOOIRHIHIIIHROCOHHR.IORIOHHOCCIROHIRHIORRRCRRCCHIR(jsonObject.get("profileId").getAsString());
        RHRIIIOICIOOICOHOIHHIIRORHORIR rHRIIIOICIOOICOHOIHHIIRORHORIR = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO(string4, string2, skin.signature());
        rHRIIIOICIOOICOHOIHHIIRORHORIR.bridge$setStackDisplayName(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.asAdventure(ORCCIIRCHCROROCIOOCHOCHCROCCCI.get(string)));
        return rHRIIIOICIOOICOHOIHHIIRORHORIR;
    }

    @Nullable
    public static RHRIIIOICIOOICOHOIHHIIRORHORIR CRICHOIIRORRHOOOICROHIIHRHCCRC(String string) {
        Item item = CCRIICROOHOIRRIIROHHRRRRHRRCHO.get(string);
        if (item == null) {
            return null;
        }
        RHRIIIOICIOOICOHOIHHIIRORHORIR rHRIIIOICIOOICOHOIHHIIRORHORIR = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(item, string);
        if (rHRIIIOICIOOICOHOIHHIIRORHORIR != null) {
            return rHRIIIOICIOOICOHOIHHIIRORHORIR;
        }
        OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICICICCCCIIOIROIRHRCROICORCHII().IHOROIOOICOOHOCCRCOHHRCHICICHC(item.material().toLowerCase(Locale.ROOT));
        if (oOOIOHCCCRHHIIRHHIORRIOIRORICO == null) {
            return null;
        }
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(oOOIOHCCCRHHIIRHHIORRIOIRORICO);
    }

    @Generated
    private CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
        super();
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    static {
        items = new Item[0];
        CCRIICROOHOIRRIIROHHRRRRHRRCHO = new HashMap<String, Item>();
        ORCCIIRCHCROROCIOOCHOCHCROCCCI = new HashMap<String, String>();
        CHRRIIHOHRORRIOHOROIRIOIIORHRR = new HashMap<String, String>();
    }
}

