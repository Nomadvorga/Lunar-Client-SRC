/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.OHICCRROROHOORIOHHOIHIHHIRCOHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super("sendcoords");
    }

    @Override
    public void OOOIOHCCCRHHIIRHHIORRIOIRORICO(String[] stringArray) {
        this.HHICROOCIRCHRCCOOOICIRRHCHOIRC(stringArray.length > 1 ? stringArray[1] : null);
    }

    @Override
    @NotNull
    public List<String> CRIHCRIRROOHHOHCCHOCIICHHIRRHR(String[] stringArray) {
        return List.of("all", "party", "guild", "officer", "coop");
    }

    @Override
    public boolean isEnabled() {
        return OHICCRROROHOORIOHHOIHIHHIRCOHC.IICIHCHRHHOICHCHOHHRCOOOHCHRCO();
    }

    private void HHICROOCIRCHRCCOOOICIRRHCHOIRC(@Nullable String string) {
        String string2;
        if (string == null) {
            string2 = "";
        } else {
            switch (string) {
                case "all": {
                    string2 = "/ac ";
                    break;
                }
                case "party": {
                    string2 = "/pc ";
                    break;
                }
                case "guild": {
                    string2 = "/gc ";
                    break;
                }
                case "officer": {
                    string2 = "/oc ";
                    break;
                }
                case "coop": {
                    string2 = "/cc ";
                    break;
                }
                default: {
                    string2 = "";
                }
            }
        }
        String string3 = string2;
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH().bridge$sendChatMessage(string3 + "x: " + OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH().bridge$getBlockX() + ", y: " + OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH().bridge$getBlockY() + ", z: " + OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH().bridge$getBlockZ());
    }
}

