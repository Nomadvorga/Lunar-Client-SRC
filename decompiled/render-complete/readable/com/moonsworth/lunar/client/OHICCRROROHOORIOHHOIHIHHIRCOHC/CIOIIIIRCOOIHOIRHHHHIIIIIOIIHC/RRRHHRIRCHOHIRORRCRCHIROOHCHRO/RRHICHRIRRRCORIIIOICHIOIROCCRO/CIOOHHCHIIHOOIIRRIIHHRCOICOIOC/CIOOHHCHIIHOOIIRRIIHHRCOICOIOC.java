/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CCIHRCIHIIRIRCCRORROORHRRRICCC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RHRIIIOICIOOICOHOIHHIIRORHORIR;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import lombok.Generated;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;

public final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    static final private TextComponent OCHOOHHCIHIHCOROOOHIHHOORCICRI = (TextComponent)((TextComponent)Component.text("[", (TextColor)NamedTextColor.WHITE).append(Component.text("LC", (TextColor)NamedTextColor.AQUA))).append(Component.text("] ", (TextColor)NamedTextColor.WHITE));

    public static void COORCROIOIIHIRRCOHOOOHHICRRCII(String string) {
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.sendMessage(Component.text(string, (TextColor)NamedTextColor.GOLD));
    }

    public static Component CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Component component, String string) {
        return component.append(Component.text(" ")).append(OCHOOHHCIHIHCOROOOHIHHOORCICRI).append(Component.text(string, (TextColor)NamedTextColor.GOLD));
    }

    public static void sendMessage(Component component) {
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OICHIRCRICRRCCOCCIRIIOCOOHOHCR(OCHOOHHCIHIHCOROOOHIHHOORCICRI.append(component));
    }

    public static void OICHIRCRICRRCCOCCIRIIOCOOHOHCR(Component component) {
        RHRIIIOICIOOICOHOIHHIIRORHORIR rHRIIIOICIOOICOHOIHHIIRORHORIR = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getGuiIngame();
        if (rHRIIIOICIOOICOHOIHHIIRORHORIR == null) {
            return;
        }
        CCIHRCIHIIRIRCCRORROORHRRRICCC cCIHRCIHIIRIRCCRORROORHRRRICCC = rHRIIIOICIOOICOHOIHHIIRORHORIR.bridge$getChatGUI();
        if (cCIHRCIHIIRIRCCRORROORHRRRICCC == null) {
            return;
        }
        cCIHRCIHIIRIRCCRORROORHRRRICCC.bridge$addMessage(ICOIIRIRRICCHHCCHRIHCHIROCOOHO.asBridge(component));
    }

    public static void OHICCRROROHOORIOHHOIHIHHIRCOHC(String string, boolean bl) {
        if (bl) {
            OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CHHCCRHIOIIHOHIOHRHIIHHRIRICOI().RCOOHCHOIROIOIOHIOHIHIOOIRHOOR("SkyBlock Mod", "Feature " + string + " has been toggled [ON]");
        } else {
            OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CHHCCRHIOIIHOHIOHRHIIHHRIRICOI().RCOOHCHOIROIOIOHIOHIHIOOIRHOOR("SkyBlock Mod", "Feature " + string + " has been toggled [OFF]");
        }
    }

    @Generated
    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    static {
    }
}

