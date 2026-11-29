/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Vector3d
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.io.IOException;
import java.lang.invoke.LambdaMetafactory;
import java.util.Arrays;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.event.HoverEvent;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import org.joml.Vector3d;

public class HCOOHOOCIIIHOICIOCHCOCCOIIIIIH
implements CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    public HCOOHOOCIIIHOICIOCHCOCCOIIIIIH() {
        super();
    }

    /*
     * Recovered potentially malformed switches.  Disable with '--allowmalformedswitch false'
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void OCOIRIOIHHHOOIRICRIOCRORIIOROI(String[] var1_1) {
        var2_2 = CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CHCCOORCOIOOOHORHIOROOCIICROOC().RIRIIRRCHOCCCIOIOCHIHHCHRIIHIO();
        var3_3 = var2_2.RCHIIHORRRHIRROHHIOOORCOHIHRCH().orElse(null);
        var4_4 = var2_2.OICIHORHOHHICIHIRRRCOIHIIOHOIR().orElse(null);
        if (var3_3 == null || var4_4 == null) {
            var5_5 = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.asAdventure(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("currentRoomIdUnknown", new Object[]{ICOIIRIRRICCHHCCHRIHCHIROCOOHO.AQUA, ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RED}));
            OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH().CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var5_5);
            return;
        }
        var5_6 = var2_2.IHHIHOORCCIIIHHOOIICCHHCRRRCOH();
        if (var5_6.isEmpty()) {
            var6_7 = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.asAdventure(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("failedNoRouteActive", new Object[]{ICOIIRIRRICCHHCCHRIHCHIROCOOHO.AQUA, ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RED, ICOIIRIRRICCHHCCHRIHCHIROCOOHO.YELLOW}));
            OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH().CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var6_7);
            return;
        }
        if (var1_1.length >= 2) {
            var6_8 = var2_2.OIIHHIHHHCCHRCICRROCRHIIIOCIHO().anyMatch(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC -> HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var5_6, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC));
            if (!var6_8) {
                var7_10 = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.asAdventure(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("failedToMetaRouteIsDefault", new Object[]{ICOIIRIRRICCHHCCHRIHCHIROCOOHO.AQUA, ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RED, ICOIIRIRRICCHHCCHRIHCHIROCOOHO.YELLOW}));
                OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH().CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var7_10);
                return;
            }
            var7_11 = var1_1[1];
            var8_12 = var7_11;
            var9_13 = -1;
            switch (var8_12.hashCode()) {
                case -1660490692: {
                    if (!var8_12.equals("swaponlocked")) break;
                    var9_13 = 0;
                    break;
                }
                case -505017823: {
                    if (!var8_12.equals("hologram")) break;
                    var9_13 = 1;
                    break;
                }
            }
            block8 : switch (var9_13) {
                case 0: {
                    if (var1_1.length == 2) {
                        var10_14 = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.asAdventure(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("failedToRunUsageSectionmetaSwaponlocked", new Object[]{ICOIIRIRRICCHHCCHRIHCHIROCOOHO.AQUA, ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RED, ICOIIRIRRICCHHCCHRIHCHIROCOOHO.YELLOW}));
                        OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH().CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var10_14);
                        return;
                    }
                    var10_15 /* !! */  = var1_1[2];
                    var10_15 /* !! */  = var10_15 /* !! */ .equals("null") != false ? null : OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRCHRHORORHHROHICCOCHCOROHHIC(var10_15 /* !! */ );
                    try {
                        var5_6.get().RROCOCRCOHCHRHROICOIOOIROOHRHH().swapOnLocked = var10_15 /* !! */ ;
                        var2_2.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var3_3.getBlcID(), var5_6.get().CIHCOCIORCHRHORICHRCICICCRIOOR());
                        var2_2.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var5_6.get().CIHCOCIORCHRHORICHRCICICCRIOOR(), var3_3.getBlcID(), var5_6.get().CIHCOCIORCHRHORICHRCICICCRIOOR().ICHHHRROOHHHOOOHRICIOHHORRIHRI());
                        var2_2.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(var5_6.get());
                        var11_18 = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.asAdventure(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("setRouteSectionmetaSwaponlocked", new Object[]{ICOIIRIRRICCHHCCHRIHCHIROCOOHO.AQUA, ICOIIRIRRICCHHCCHRIHCHIROCOOHO.GREEN})).append(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var10_15 /* !! */ , var3_3));
                        OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH().CRRRHIIOROHIIOHRHHHRHOHIHCROHC((Component)var11_18);
                        break;
                    }
                    catch (IOException var11_19) {
                        var12_20 = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.asAdventure(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("failedToUpdateRoute", new Object[]{ICOIIRIRRICCHHCCHRIHCHIROCOOHO.AQUA, ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RED, var11_19.getMessage()}));
                        OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH().CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var12_20);
                        return;
                    }
                }
                case 1: {
                    if (var1_1.length == 2) {
                        var10_16 = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.asAdventure(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("failedToRunUsageSectionmetaHologram", new Object[]{ICOIIRIRRICCHHCCHRIHCHIROCOOHO.AQUA, ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RED, ICOIIRIRRICCHHCCHRIHCHIROCOOHO.YELLOW}));
                        OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH().CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var10_16);
                        return;
                    }
                    var10_15 /* !! */  = var1_1[2];
                    var11_18 = var10_15 /* !! */ ;
                    var12_21 = -1;
                    switch (var11_18.hashCode()) {
                        case 96417: {
                            if (!var11_18.equals("add")) break;
                            var12_21 = 0;
                            break;
                        }
                        case -934610812: {
                            if (!var11_18.equals("remove")) break;
                            var12_21 = 1;
                            break;
                        }
                    }
                    switch (var12_21) {
                        case 0: {
                            if (var1_1.length == 3) {
                                var13_22 = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.asAdventure(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("failedToRunUsageSectionmetaHologramAdd", new Object[]{ICOIIRIRRICCHHCCHRIHCHIROCOOHO.AQUA, ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RED, ICOIIRIRRICCHHCCHRIHCHIROCOOHO.YELLOW}));
                                OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH().CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var13_22);
                                return;
                            }
                            var13_23 = OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH();
                            var14_26 = Arrays.stream(var1_1).skip(3L).collect(Collectors.joining(" "));
                            var15_29 = (int)Math.floor(var13_23.bridge$getPosX());
                            var16_32 = (int)Math.floor(var13_23.bridge$getPosY());
                            var17_35 = (int)Math.floor(var13_23.bridge$getPosZ());
                            var18_37 = var5_6.get().RROCOCRCOHCHRHROICOIOOIROOHRHH().getTextHolograms();
                            var19_38 = var4_4.COIRICIRIIORIRCORHOHICHOHHHRHO(var15_29, var16_32, var17_35);
                            var18_37.add(new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ICOIIRIRRICCHHCCHRIHCHIROCOOHO.getTextWithFormattingCodesFromAmpersand(var14_26), new Vector3d((double)var19_38[0], (double)var19_38[1], (double)var19_38[2])));
                            try {
                                var2_2.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var3_3.getBlcID(), var5_6.get().CIHCOCIORCHRHORICHRCICICCRIOOR());
                                var2_2.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var5_6.get().CIHCOCIORCHRHORICHRCICICCRIOOR(), var3_3.getBlcID(), var5_6.get().CIHCOCIORCHRHORICHRCICICCRIOOR().ICHHHRROOHHHOOOHRICIOHHORRIHRI());
                                var2_2.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(var5_6.get());
                                var20_39 /* !! */  = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.asAdventure(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("addedNewHologram", new Object[]{ICOIIRIRRICCHHCCHRIHCHIROCOOHO.AQUA, ICOIIRIRRICCHHCCHRIHCHIROCOOHO.GREEN}));
                                var20_39 /* !! */  = var20_39 /* !! */ .append(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var18_37.get(var18_37.size() - 1)));
                                OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH().CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var20_39 /* !! */ );
                                break block8;
                            }
                            catch (IOException var20_40) {
                                var21_41 = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.asAdventure(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("failedToUpdateRoute", new Object[]{ICOIIRIRRICCHHCCHRIHCHIROCOOHO.AQUA, ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RED, var20_40.getMessage()}));
                                OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH().CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var21_41);
                                return;
                            }
                        }
                        case 1: {
                            if (var1_1.length == 3) {
                                var13_24 = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.asAdventure(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("failedToRunCommandUsageSectionmetaHologramRemove", new Object[]{ICOIIRIRRICCHHCCHRIHCHIROCOOHO.AQUA, ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RED, ICOIIRIRRICCHHCCHRIHCHIROCOOHO.YELLOW}));
                                OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH().CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var13_24);
                                return;
                            }
                            var13_23 = var1_1[3];
                            try {
                                var14_27 = Integer.parseInt((String)var13_23);
                                var15_30 = var5_6.get().RROCOCRCOHCHRHROICOIOOIROOHRHH().getTextHolograms().remove(var14_27);
                                try {
                                    var2_2.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var3_3.getBlcID(), var5_6.get().CIHCOCIORCHRHORICHRCICICCRIOOR());
                                    var2_2.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var5_6.get().CIHCOCIORCHRHORICHRCICICCRIOOR(), var3_3.getBlcID(), var5_6.get().CIHCOCIORCHRHORICHRCICICCRIOOR().ICHHHRROOHHHOOOHRICIOHHORRIHRI());
                                    var2_2.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(var5_6.get());
                                    var16_33 = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.asAdventure(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("removedHologram", new Object[]{ICOIIRIRRICCHHCCHRIHCHIROCOOHO.AQUA, ICOIIRIRRICCHHCCHRIHCHIROCOOHO.GREEN})).append(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var15_30));
                                    OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH().CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var16_33);
                                    break block8;
                                }
                                catch (IOException var16_34) {
                                    var17_36 = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.asAdventure(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("failedToUpdateRoute", new Object[]{ICOIIRIRRICCHHCCHRIHCHIROCOOHO.AQUA, ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RED, var16_34.getMessage()}));
                                    OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH().CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var17_36);
                                    return;
                                }
                            }
                            catch (NumberFormatException var14_28) {
                                var15_31 = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.asAdventure(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("failedToRunCommandIdMustBeNumber", new Object[]{ICOIIRIRRICCHHCCHRIHCHIROCOOHO.AQUA, ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RED}));
                                OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH().CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var15_31);
                                return;
                            }
                        }
                    }
                    var13_25 = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.asAdventure(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("failedToRunUsageSectionmetaHologram", new Object[]{ICOIIRIRRICCHHCCHRIHCHIROCOOHO.AQUA, ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RED, ICOIIRIRRICCHHCCHRIHCHIROCOOHO.YELLOW}));
                    OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH().CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var13_25);
                    return;
                }
                default: {
                    var10_17 = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.asAdventure(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("failedUnknownMetaValue", new Object[]{ICOIIRIRRICCHHCCHRIHCHIROCOOHO.AQUA, ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RED, ICOIIRIRRICCHHCCHRIHCHIROCOOHO.YELLOW, var7_11}));
                    OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH().CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var10_17);
                    return;
                }
            }
        }
        var6_9 = ((TextComponent)((TextComponent)((TextComponent)com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.asAdventure(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("metaForCurrentSection", new Object[]{ICOIIRIRRICCHHCCHRIHCHIROCOOHO.AQUA, ICOIIRIRRICCHHCCHRIHCHIROCOOHO.GREEN})).append(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var5_6.get().CIHCOCIORCHRHORICHRCICICCRIOOR(), var3_3.getBlcID(), NamedTextColor.WHITE))).append(Component.text(":", (TextColor)NamedTextColor.GRAY))).append(Component.text(var5_6.get().getIndex(), (TextColor)NamedTextColor.WHITE))).append(Component.text(")", (TextColor)NamedTextColor.GREEN));
        var7_11 = var5_6.get().RROCOCRCOHCHRHROICOIOOIROOHRHH().swapOnLocked;
        var6_9 = var6_9.append(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.asAdventure(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("swapOnLocked", new Object[]{ICOIIRIRRICCHHCCHRIHCHIROCOOHO.GRAY, ICOIIRIRRICCHHCCHRIHCHIROCOOHO.YELLOW}))).append(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var7_11, var3_3)).appendSpace().append(((TextComponent)Component.text(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("edit", new Object[0]), (TextColor)NamedTextColor.GRAY).hoverEvent(HoverEvent.showText(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.asAdventure(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("clickToModify", new Object[0]))))).clickEvent(ClickEvent.suggestCommand("/route sectionmeta swaponlocked ")));
        if (var7_11 != null) {
            var6_9 = var6_9.appendSpace().append(((TextComponent)Component.text(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("remove", new Object[0]), (TextColor)NamedTextColor.GRAY).hoverEvent(HoverEvent.showText(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.asAdventure(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("clickToRemove", new Object[0]))))).clickEvent(ClickEvent.runCommand("/route sectionmeta swaponlocked null")));
        }
        var8_12 = var5_6.get().RROCOCRCOHCHRHROICOIOOIROOHRHH().getTextHolograms();
        var6_9 = var6_9.append(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.asAdventure(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("holograms", new Object[]{ICOIIRIRRICCHHCCHRIHCHIROCOOHO.GRAY, ICOIIRIRRICCHHCCHRIHCHIROCOOHO.YELLOW}))).append(((TextComponent)Component.text(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("add", new Object[0]), (TextColor)NamedTextColor.GRAY).hoverEvent(HoverEvent.showText(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.asAdventure(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("clickToAdd", new Object[0]))))).clickEvent(ClickEvent.suggestCommand("/route sectionmeta hologram add ")));
        var9_13 = 0;
        while (true) {
            if (var9_13 >= var8_12.size()) {
                OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH().CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var6_9);
                return;
            }
            var6_9 = var6_9.append(Component.text(String.format("\n    %d: ", new Object[]{var9_13}), (TextColor)NamedTextColor.GRAY)).append(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)var8_12.get(var9_13))).appendSpace().append(((TextComponent)Component.text(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("remove", new Object[0]), (TextColor)NamedTextColor.GRAY).hoverEvent(HoverEvent.showText(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.asAdventure(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC("clickToRemove", new Object[0]))))).clickEvent(ClickEvent.runCommand("/route sectionmeta hologram remove " + var9_13)));
            ++var9_13;
        }
    }

    @Override
    public Stream<String> CCIHRCIHIIRIRCCRORROORHRRRICCC(String[] stringArray) {
        if (stringArray.length == 2) {
            return Stream.of("swaponlocked", "hologram");
        }
        if (stringArray.length == 3 && stringArray[1].equalsIgnoreCase("swaponlocked")) {
            return Stream.of("null");
        }
        if (stringArray.length == 3 && stringArray[1].equalsIgnoreCase("hologram")) {
            return Stream.of("add", "remove");
        }
        return Stream.empty();
    }

    private static boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Optional optional, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        return cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == ((OOOIOHCCCRHHIIRHHIORRIOIRORICO)optional.get()).CIHCOCIORCHRHORICHRCICICCRIOOR();
    }
}
