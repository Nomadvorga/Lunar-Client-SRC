/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 *  it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;

import com.google.gson.JsonObject;
import com.lunarclient.profiles.profile.member.inventory.typed_data.TypedData;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCICIOHOOIIHHHIRCHORHIIHOHRIR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.RHRIIIOICIOOICOHOIHHIIRORHORIR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HRIOHIIRHHRHHCRORHHIIIICCRRICC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.util.COIRICIRIIORIRCORHOHICHOHHHRHO;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import lombok.Generated;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.event.HoverEvent;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.serializer.gson.GsonComponentSerializer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    private static final Pattern IROHCRCRRHHICRIRHORHHCOHCRHRCH = Pattern.compile("^(?<shard>.+) Shard$");

    @Nullable
    public static com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HCRCOOIIRICOIRIOORHHHHIICHIRCC(@Nullable RHRIIIOICIOOICOHOIHHIIRORHORIR rHRIIIOICIOOICOHOIHHIIRORHORIR) {
        if (rHRIIIOICIOOICOHOIHHIIRORHORIR == null || rHRIIIOICIOOICOHOIHHIIRORHORIR.bridge$isEmpty()) {
            return null;
        }
        com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = rHRIIIOICIOOICOHOIHHIIRORHORIR.bridge$getDataComponent(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IRIRROIHOOOOHIOHRIRIOHCOROOIRC);
        if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO == null) {
            return null;
        }
        return oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.bridge$getData();
    }

    @NotNull
    public static String IHCIOIHHOIIRHHRCCCICOHCCRHOHCI(@Nullable RHRIIIOICIOOICOHOIHHIIRORHORIR rHRIIIOICIOOICOHOIHHIIRORHORIR) {
        com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HCRCOOIIRICOIRIOORHHHHIICHIRCC(rHRIIIOICIOOICOHOIHHIIRORHORIR);
        return oOCOIOIHCHOOHHROIHHRIRHIOCCOHO == null ? "" : oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.bridge$getString("id");
    }

    @NotNull
    public static String CROHOCIHCIORCIRRCHOHHRORIOHRHH(@Nullable RHRIIIOICIOOICOHOIHHIIRORHORIR rHRIIIOICIOOICOHOIHHIIRORHORIR) {
        if (rHRIIIOICIOOICOHOIHHIIRORHORIR == null) {
            return "";
        }
        String string = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.IHCIOIHHOIIRHHRCCCICOHCCRHOHCI(rHRIIIOICIOOICOHOIHHIIRORHORIR);
        com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HCRCOOIIRICOIRIOORHHHHIICHIRCC(rHRIIIOICIOOICOHOIHHIIRORHORIR);
        if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO == null) {
            return string;
        }
        return switch (string) {
            case "PET" -> {
                try {
                    JsonObject var6_5 = COIRICIRIIORIRCORHOHICHOHHHRHO.HHRIOCCICHIOHOHCRRCIOOCCHCOICI.fromJson(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.bridge$getString("petInfo"), JsonObject.class);
                    String var7_13 = var6_5.get("type").getAsString();
                    String var8_17 = var6_5.get("tier").getAsString();
                    String var5_20 = var7_13 + ";" + var8_17;
                    yield var5_20;
                }
                catch (Exception var6_6) {
                    String var5_21 = string;
                    yield var5_21;
                }
            }
            case "ENCHANTED_BOOK" -> {
                com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var6_7 = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.bridge$getCompoundTag("enchantments");
                if (var6_7 == null) {
                    String var5_22 = string;
                    yield var5_22;
                }
                Set<String> var7_14 = var6_7.bridge$getAllKeys();
                if (var7_14.size() != 1) {
                    String var5_23 = string;
                    yield var5_23;
                }
                String var8_18 = var7_14.iterator().next();
                int var9_37 = var6_7.bridge$getInteger(var8_18);
                String var5_24 = "ENCHANTMENT_" + var8_18.toUpperCase() + "_" + var9_37;
                yield var5_24;
            }
            case "RUNE", "UNIQUE_RUNE" -> {
                com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var6_8 = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.bridge$getCompoundTag("runes");
                if (var6_8 == null) {
                    String var5_25 = string;
                    yield var5_25;
                }
                Set<String> var7_15 = var6_8.bridge$getAllKeys();
                if (var7_15.size() != 1) {
                    String var5_26 = string;
                    yield var5_26;
                }
                String var8_19 = var7_15.iterator().next();
                int var9_38 = var6_8.bridge$getInteger(var8_19);
                String var5_27 = string + ";" + var8_19.toUpperCase() + ";" + var9_38;
                yield var5_27;
            }
            case "PARTY_HAT_CRAB", "PARTY_HAT_CRAB_ANIMATED" -> {
                String var6_9 = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.bridge$getString("party_hat_color");
                if (var6_9.isEmpty()) {
                    String var5_28 = string;
                    yield var5_28;
                }
                String var5_29 = string + "_" + var6_9.toUpperCase();
                yield var5_29;
            }
            case "PARTY_HAT_SLOTH" -> {
                String var6_10 = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.bridge$getString("party_hat_emoji");
                if (var6_10.isEmpty()) {
                    String var5_30 = string;
                    yield var5_30;
                }
                String var5_31 = string + "_" + var6_10.toUpperCase();
                yield var5_31;
            }
            case "ATTRIBUTE_SHARD" -> {
                String var6_11 = rHRIIIOICIOOICOHOIHHIIRORHORIR.bridge$getRawDisplayName();
                Matcher var7_16 = IROHCRCRRHHICRIRHORHHCOHCRHRCH.matcher(var6_11);
                if (!var7_16.matches()) {
                    String var5_32 = string;
                    yield var5_32;
                }
                String var5_33 = "SHARD_" + var7_16.group("shard").replaceAll(" ", "_").toUpperCase();
                yield var5_33;
            }
            case "ABICASE" -> {
                String var6_12 = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.bridge$getString("model");
                if (var6_12.isEmpty()) {
                    String var5_34 = string;
                    yield var5_34;
                }
                String var5_35 = string + "_" + var6_12.toUpperCase();
                yield var5_35;
            }
            default -> {
                String var5_36 = string;
                yield var5_36;
            }
        };
    }

    public static Component deserialize(String string) {
        try {
            JsonObject jsonObject = COIRICIRIIORIRCORHOHICHOHHHRHO.HHRIOCCICHIOHOHCRRCIOOCCHCOICI.fromJson(string, JsonObject.class);
            return GsonComponentSerializer.gson().deserializeFromTree(jsonObject);
        }
        catch (Exception exception) {
            return Component.text(string);
        }
    }

    public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IOOIRIRICCIHRCHRIRIROHIRHICROH(RHRIIIOICIOOICOHOIHHIIRORHORIR rHRIIIOICIOOICOHOIHHIIRORHORIR) {
        if (rHRIIIOICIOOICOHOIHHIIRORHORIR == null || rHRIIIOICIOOICOHOIHHIIRORHORIR.bridge$isEmpty()) {
            return null;
        }
        List<OOOIOHCCCRHHIIRHHIORRIOIRORICO> list = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICICICCCCIIOIROIRHRCROICORCHII().RHRIIICRIHOROIHCHHCRHIOIHRIIHO();
        return CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(rHRIIIOICIOOICOHOIHHIIRORHORIR, list);
    }

    public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RCIHRICOHHRRCHICIICHOHCCIROROH(RHRIIIOICIOOICOHOIHHIIRORHORIR rHRIIIOICIOOICOHOIHHIIRORHORIR) {
        if (rHRIIIOICIOOICOHOIHHIIRORHORIR == null || rHRIIIOICIOOICOHOIHHIIRORHORIR.bridge$isEmpty()) {
            return null;
        }
        List<OOOIOHCCCRHHIIRHHIORRIOIRORICO> list = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICICICCCCIIOIROIRHRCROICORCHII().OOCRIOHHROORORHHROHOCRIOOICHRR();
        return CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(rHRIIIOICIOOICOHOIHHIIRORHORIR, list);
    }

    public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RHOIROOICIIRHHIHICCHOCCHIOHROO(RHRIIIOICIOOICOHOIHHIIRORHORIR rHRIIIOICIOOICOHOIHHIIRORHORIR) {
        if (rHRIIIOICIOOICOHOIHHIIRORHORIR == null || rHRIIIOICIOOICOHOIHHIIRORHORIR.bridge$isEmpty()) {
            return null;
        }
        List<OOOIOHCCCRHHIIRHHIORRIOIRORICO> list = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICICICCCCIIOIROIRHRCROICORCHII().IHIORICRCRCCRRIOICHOHCIICOHIOO();
        return CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(rHRIIIOICIOOICOHOIHHIIRORHORIR, list);
    }

    public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RIHCHRHCOIHIIOIRIHOROCOCCCROHH(RHRIIIOICIOOICOHOIHHIIRORHORIR rHRIIIOICIOOICOHOIHHIIRORHORIR) {
        if (rHRIIIOICIOOICOHOIHHIIRORHORIR == null || rHRIIIOICIOOICOHOIHHIIRORHORIR.bridge$isEmpty()) {
            return null;
        }
        List<OOOIOHCCCRHHIIRHHIORRIOIRORICO> list = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICICICCCCIIOIROIRHRCROICORCHII().RIHOOIRHCROHCIROHRORHICRICOOHI();
        return CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(rHRIIIOICIOOICOHOIHHIIRORHORIR, list);
    }

    public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC COCOIIIHIRCIHIRRROHHRIRIHHOOCR(RHRIIIOICIOOICOHOIHHIIRORHORIR rHRIIIOICIOOICOHOIHHIIRORHORIR) {
        if (rHRIIIOICIOOICOHOIHHIIRORHORIR == null || rHRIIIOICIOOICOHOIHHIIRORHORIR.bridge$isEmpty()) {
            return null;
        }
        List<OOOIOHCCCRHHIIRHHIORRIOIRORICO> list = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICICICCCCIIOIROIRHRCROICORCHII().HOORCORCIORCOHHIHHCCROOOIRRIHR();
        return CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(rHRIIIOICIOOICOHOIHHIIRORHORIR, list);
    }

    @Nullable
    private static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RHRIIIOICIOOICOHOIHHIIRORHORIR rHRIIIOICIOOICOHOIHHIIRORHORIR, List<OOOIOHCCCRHHIIRHHIORRIOIRORICO> list) {
        for (int i = 0; i < list.size(); ++i) {
            if (rHRIIIOICIOOICOHOIHHIIRORHORIR.bridge$getItem() != list.get(i)) continue;
            return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.fromIndex(i);
        }
        return null;
    }

    public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, @Nullable HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI, @Nullable HRIOHIIRHHRHHCRORHHIIIICCRRICC hRIOHIIRHHRHHCRORHHIIIICCRRICC) {
        if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == null) {
            return null;
        }
        List<com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> list = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HOCCCHCIRCORHRCCHCCORIICCROIRO().IHIORICRCRCCRRIOICHOHCIICOHIOO();
        for (int i = 0; i < list.size(); ++i) {
            if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC != list.get(i)) continue;
            return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.fromIndex(i);
        }
        return null;
    }

    public static Optional<String> RCOROIRCCIOOIOHIOICHOHIHCRIRRO(RHRIIIOICIOOICOHOIHHIIRORHORIR rHRIIIOICIOOICOHOIHHIIRORHORIR) {
        com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI = rHRIIIOICIOOICOHOIHHIIRORHORIR.bridge$getDataComponent(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CHHRRRCCHHRIHROIRIORCIHHIROHOH);
        if (hRIIORRRCCIIHRRIOHOHHIHROCIOHI == null) {
            return Optional.empty();
        }
        com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = hRIIORRRCCIIHRRIOHOHHIHROCIOHI.bridge$getPropertyMap();
        if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO == null) {
            return Optional.empty();
        }
        List<com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> list = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.bridge$get("textures");
        if (list == null || list.isEmpty()) {
            return Optional.empty();
        }
        return Optional.ofNullable(list.get(0).bridge$getValue());
    }

    public static RHRIIIOICIOOICOHOIHHIIRORHORIR OOOIOHCCCRHHIIRHHIORRIOIRORICO(String string, String string2, String string3) {
        RHRIIIOICIOOICOHOIHHIIRORHORIR rHRIIIOICIOOICOHOIHHIIRORHORIR = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICICICCCCIIOIROIRHRCROICORCHII().RIRRIOCHRCRCRHOIOCOHHOROCOHRRI());
        rHRIIIOICIOOICOHOIHHIIRORHORIR.bridge$setProfile(UUID.fromString(string), string2, string3);
        return rHRIIIOICIOOICOHOIHHIIRORHORIR;
    }

    public static List<String> ROOHICICCOOOCHOHCCRCCIRHCHOHCI(RHRIIIOICIOOICOHOIHHIIRORHORIR rHRIIIOICIOOICOHOIHHIIRORHORIR) {
        ArrayList<String> arrayList = new ArrayList<String>();
        if (rHRIIIOICIOOICOHOIHHIIRORHORIR == null || rHRIIIOICIOOICOHOIHHIIRORHORIR.bridge$isEmpty()) {
            return arrayList;
        }
        com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO = rHRIIIOICIOOICOHOIHHIIRORHORIR.bridge$getDataComponent(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICRIOHICHCCOIOCRCIICRICORRIHCR);
        if (iCOIIRIRRICCHHCCHRIHCHIROCOOHO == null) {
            return arrayList;
        }
        for (com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC : iCOIIRIRRICCHHCCHRIHCHIROCOOHO.bridge$getLines()) {
            Component component = cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.moonBridge$asAdventureComponent();
            arrayList.add(ICOIIRIRRICCHHCCHRIHCHIROCOOHO.asLegacyString(component));
        }
        return arrayList;
    }

    public static List<String> RRIRRIHICRHRRHORRCIRIRRCRHHROR(RHRIIIOICIOOICOHOIHHIIRORHORIR rHRIIIOICIOOICOHOIHHIIRORHORIR) {
        ArrayList<String> arrayList = new ArrayList<String>();
        if (rHRIIIOICIOOICOHOIHHIIRORHORIR == null || rHRIIIOICIOOICOHOIHHIIRORHORIR.bridge$isEmpty()) {
            return arrayList;
        }
        com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO = rHRIIIOICIOOICOHOIHHIIRORHORIR.bridge$getDataComponent(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICRIOHICHCCOIOCRCIICRICORRIHCR);
        for (com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC : iCOIIRIRRICCHHCCHRIHCHIROCOOHO.bridge$getLines()) {
            Component component = cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.moonBridge$asAdventureComponent();
            arrayList.add(ICOIIRIRRICCHHCCHRIHCHIROCOOHO.getTextContent(component));
        }
        return arrayList;
    }

    public static boolean ICOIIRIRRICCHHCCHRIHCHIROCOOHO(RHRIIIOICIOOICOHOIHHIIRORHORIR rHRIIIOICIOOICOHOIHHIIRORHORIR, RHRIIIOICIOOICOHOIHHIIRORHORIR rHRIIIOICIOOICOHOIHHIIRORHORIR2) {
        if (rHRIIIOICIOOICOHOIHHIIRORHORIR == null || rHRIIIOICIOOICOHOIHHIIRORHORIR2 == null) {
            return false;
        }
        com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HCRCOOIIRICOIRIOORHHHHIICHIRCC(rHRIIIOICIOOICOHOIHHIIRORHORIR);
        com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2 = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HCRCOOIIRICOIRIOORHHHHIICHIRCC(rHRIIIOICIOOICOHOIHHIIRORHORIR2);
        if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO == null || oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2 == null) {
            return false;
        }
        String string = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.bridge$getString("uuid");
        String string2 = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2.bridge$getString("uuid");
        return string != null && string.equals(string2);
    }

    public static String HCIOHOHIHCHRRCORCCHRICCRRHICII(RHRIIIOICIOOICOHOIHHIIRORHORIR rHRIIIOICIOOICOHOIHHIIRORHORIR) {
        com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HCRCOOIIRICOIRIOORHHHHIICHIRCC(rHRIIIOICIOOICOHOIHHIIRORHORIR);
        if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO == null) {
            return null;
        }
        return oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.bridge$getString("uuid");
    }

    public static RHRIIIOICIOOICOHOIHHIIRORHORIR CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        List<OOOIOHCCCRHHIIRHHIORRIOIRORICO> list = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICICICCCCIIOIROIRHRCROICORCHII().HOORCORCIORCOHHIHHCCROOOIRRIHR();
        int n = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ordinal();
        if (n >= list.size()) {
            return null;
        }
        OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO = list.get(n);
        return com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(oOOIOHCCCRHHIIRHHIORRIOIRORICO);
    }

    public static boolean OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO == null) {
            return false;
        }
        com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2 = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.bridge$getData();
        if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2 == null) {
            return false;
        }
        return oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2.bridge$getInteger("ethermerge") == 1;
    }

    public static boolean CICCHRIOIIOIOIRCRCOHIHRHIRIOHR(String string) {
        return string.equals("ASPECT_OF_THE_END") || string.equals("ASPECT_OF_THE_VOID") || string.equals("NECRONS_BLADE") || string.equals("HYPERION") || string.equals("ASTRAEA") || string.equals("VALKYRIE") || string.equals("SCYLLA");
    }

    public static CRRRHIIOROHIIOHRHHHRHOHIHCROHC CICROCHOCHICCHRHHCHOHHHROHIRIR(String string) {
        byte[] byArray = Base64.getDecoder().decode(string);
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byArray);
        com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RIHCCORIIOOHOIHHICCHRRHRCHHCIH().CRRRHIIOROHIIOHRHHHRHOHIHCROHC(byteArrayInputStream);
        return oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.bridge$getList("i", 10);
    }

    public static TextComponent CRRRHIIOROHIIOHRHHHRHOHIHCROHC(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        TextComponent textComponent;
        com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2 = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.bridge$getCompoundTag("tag").bridge$getCompoundTag("display");
        if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2.bridge$isEmpty()) {
            return Component.text("None", (TextColor)NamedTextColor.RED);
        }
        TextComponent textComponent2 = textComponent = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.asAdventure(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2.bridge$getString("Name"));
        CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2.bridge$getList("Lore", 8);
        for (int i = 0; i < cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$size(); ++i) {
            String string = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$getString(i);
            textComponent2 = (TextComponent)((TextComponent)textComponent2.appendNewline()).append(ICOIIRIRRICCHHCCHRIHCHIROCOOHO.asAdventure(string));
        }
        return (TextComponent)textComponent.hoverEvent(HoverEvent.showText(textComponent2));
    }

    public static com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(TypedData typedData) {
        if (typedData == null) {
            return null;
        }
        try {
            return com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RIHCCORIIOOHOIHHICCHRRHRCHHCIH().CRRRHIIOROHIIOHRHHHRHOHIHCROHC(new ByteArrayInputStream(Base64.getDecoder().decode(typedData.data())));
        }
        catch (IOException iOException) {
            com.moonsworth.lunar.client.ORROHCOIIRHIHRRRICICIHOOCIOIRO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(iOException, "Failed to parse inventory");
            return null;
        }
    }

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=33)
    @Nullable
    public static RHRIIIOICIOOICOHOIHHIIRORHORIR CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        try {
            Object object;
            Object object2;
            Object object3;
            Object object4;
            int n = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.bridge$getShort("id");
            if (n == 141) {
                n = 391;
            }
            short s2 = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.bridge$contains("Damage", 2) ? oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.bridge$getShort("Damage") : (short)0;
            byte by = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.bridge$getByte("Count");
            com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2 = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.bridge$getCompoundTag("tag");
            com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO3 = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2.bridge$getCompoundTag("display");
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO3.bridge$getList("Lore", 8);
            ArrayList<Component> arrayList = new ArrayList<Component>();
            for (int i = 0; i < cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$size(); ++i) {
                object4 = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.asAdventure(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$getString(i));
                arrayList.add(object4.style(object4.style().decoration(TextDecoration.ITALIC, false)));
            }
            OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICICICCCCIIOIROIRHRCROICORCHII().IHOROIOOICOOHOCCRCOHHRCHICICHC("minecraft:" + com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.idToNewName(n, s2));
            object4 = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(oOOIOHCCCRHHIIRHHIORRIOIRORICO);
            object4.bridge$setItemDamage(s2);
            TextComponent textComponent = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.asAdventure(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO3.bridge$getString("Name"));
            object4.bridge$setStackDisplayName(textComponent.style(textComponent.style().decoration(TextDecoration.ITALIC, false)));
            object4.bridge$setLore(arrayList);
            object4.bridge$setStackSize(by);
            if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2.bridge$contains("ench", 9)) {
                object4.bridge$setEnchantments(Map.of(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RCROIRIHIHHHRCHROCHRCCCICCROHR().HHOCIOCCHHCIICIRHRCIIRIIOCCCIR(), 1));
            }
            if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2.bridge$contains("SkullOwner", 10)) {
                object3 = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2.bridge$getCompoundTag("SkullOwner");
                object2 = object3.bridge$getString("Id");
                com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO4 = object3.bridge$getCompoundTag("Properties");
                object = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO4.bridge$getList("textures", 10);
                com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO5 = object.bridge$getCompoundAt(0);
                String string = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO5.bridge$getString("Value");
                String string2 = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO5.bridge$getString("Signature");
                object4.bridge$setProfile(UUID.fromString((String)object2), string, string2);
            }
            if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO3.bridge$contains("color", 3)) {
                object4.bridge$setArmorColor(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO3.bridge$getInteger("color"));
            }
            if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2.bridge$contains("CustomPotionEffects", 9)) {
                object3 = new ArrayList();
                object2 = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2.bridge$getList("CustomPotionEffects", 10);
                for (int i = 0; i < object2.bridge$size(); ++i) {
                    object = object2.bridge$getCompoundAt(i);
                    byte by2 = object.bridge$getByte("Id");
                    byte by3 = object.bridge$getByte("Amplifier");
                    int n2 = object.bridge$getInteger("Duration");
                    OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO6 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getById(by2);
                    if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO6 == null || oOCOIOIHCHOOHHROIHHRIRHIOCCOHO6.getPotion() == null) continue;
                    object3.add(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IHIRCRCOOHRCORIHRRHHHIICIRRCOI().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO6.getPotion().bridge$getID(), oOCOIOIHCHOOHHROIHHRIRHIOCCOHO6.getId(), by3, n2));
                }
                object4.bridge$setPotionEffects((List<com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO>)object3);
            }
            object4.bridge$setSkyBlockExtraAttributes(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2.bridge$getCompoundTag("ExtraAttributes"));
            object4.bridge$sbHideTooltipComponents();
            return object4;
        }
        catch (Exception exception) {
            return null;
        }
    }

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=33)
    @Nullable
    public static List<RHRIIIOICIOOICOHOIHHIIRORHORIR> OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(@Nullable TypedData typedData) {
        com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(typedData);
        if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO == null) {
            return null;
        }
        ArrayList<RHRIIIOICIOOICOHOIHHIIRORHORIR> arrayList = new ArrayList<RHRIIIOICIOOICOHOIHHIIRORHORIR>();
        CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.bridge$getList("i", 10);
        for (int i = 0; i < cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$size(); ++i) {
            com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2 = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$getCompoundAt(i);
            RHRIIIOICIOOICOHOIHHIIRORHORIR rHRIIIOICIOOICOHOIHHIIRORHORIR = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2);
            if (rHRIIIOICIOOICOHOIHHIIRORHORIR != null) {
                arrayList.add(rHRIIIOICIOOICOHOIHHIIRORHORIR);
                continue;
            }
            arrayList.add(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().OICROHIICHRROOHCOIHROHOROIHCHH());
        }
        return arrayList;
    }

    @NotNull
    public static Object2IntOpenHashMap<String> RRHIROCICOCCHRIIOHHIIIOIHIRRHC(@Nullable RHRIIIOICIOOICOHOIHHIIRORHORIR rHRIIIOICIOOICOHOIHHIIRORHORIR) {
        Object2IntOpenHashMap object2IntOpenHashMap = new Object2IntOpenHashMap();
        com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HCRCOOIIRICOIRIOORHHHHIICHIRCC(rHRIIIOICIOOICOHOIHHIIRORHORIR);
        if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO == null) {
            return object2IntOpenHashMap;
        }
        com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2 = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.bridge$getCompoundTag("enchantments");
        if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2 == null) {
            return object2IntOpenHashMap;
        }
        for (String string : oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2.bridge$getAllKeys()) {
            object2IntOpenHashMap.put((Object)string, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2.bridge$getInteger(string));
        }
        return object2IntOpenHashMap;
    }

    @Generated
    private CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC() {
        super();
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    static {
    }

    public static enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        WHITE,
        ORANGE,
        MAGENTA,
        LIGHT_BLUE,
        YELLOW,
        LIME,
        PINK,
        GRAY,
        LIGHT_GRAY,
        CYAN,
        PURPLE,
        BLUE,
        BROWN,
        GREEN,
        RED,
        BLACK;


        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        }

        public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC fromIndex(int n) {
            return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.values()[n];
        }

        static {
        }
    }
}

