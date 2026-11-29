/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import java.util.List;

public class COCIOCRRHIIRIROIHICIROOIIHCHIR
extends CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public COCIOCRRHIIRIROIHICIROOIIHCHIR() {
        super();
    }

    @Override
    public String getCommand() {
        return "queueinstance";
    }

    @Override
    public List<String> getAliases() {
        return List.of("f1", "f2", "f3", "f4", "f5", "f6", "f7", "m1", "m2", "m3", "m4", "m5", "m6", "m7", "t1", "t2", "t3", "t4", "t5");
    }

    @Override
    public List<String> HCRORRRHCHHOCOIIIICIHHHRICRRII() {
        return List.of(this.getCommand(), "f1-f7", "m1-m7", "t1-t5");
    }

    @Override
    public boolean OHOHICIRCRCOICCIRORHIHIHRHIIRO() {
        return true;
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, String string2, String[] stringArray, com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        String string3;
        String string4;
        switch (string4 = string.equals(this.getCommand()) && stringArray.length >= 1 ? stringArray[0] : string) {
            case "f1": {
                String string5 = "CATACOMBS_FLOOR_ONE";
                break;
            }
            case "f2": {
                String string5 = "CATACOMBS_FLOOR_TWO";
                break;
            }
            case "f3": {
                String string5 = "CATACOMBS_FLOOR_THREE";
                break;
            }
            case "f4": {
                String string5 = "CATACOMBS_FLOOR_FOUR";
                break;
            }
            case "f5": {
                String string5 = "CATACOMBS_FLOOR_FIVE";
                break;
            }
            case "f6": {
                String string5 = "CATACOMBS_FLOOR_SIX";
                break;
            }
            case "f7": {
                String string5 = "CATACOMBS_FLOOR_SEVEN";
                break;
            }
            case "m1": {
                String string5 = "MASTER_CATACOMBS_FLOOR_ONE";
                break;
            }
            case "m2": {
                String string5 = "MASTER_CATACOMBS_FLOOR_TWO";
                break;
            }
            case "m3": {
                String string5 = "MASTER_CATACOMBS_FLOOR_THREE";
                break;
            }
            case "m4": {
                String string5 = "MASTER_CATACOMBS_FLOOR_FOUR";
                break;
            }
            case "m5": {
                String string5 = "MASTER_CATACOMBS_FLOOR_FIVE";
                break;
            }
            case "m6": {
                String string5 = "MASTER_CATACOMBS_FLOOR_SIX";
                break;
            }
            case "m7": {
                String string5 = "MASTER_CATACOMBS_FLOOR_SEVEN";
                break;
            }
            case "t1": {
                String string5 = "KUUDRA_NORMAL";
                break;
            }
            case "t2": {
                String string5 = "KUUDRA_HOT";
                break;
            }
            case "t3": {
                String string5 = "KUUDRA_BURNING";
                break;
            }
            case "t4": {
                String string5 = "KUUDRA_FIERY";
                break;
            }
            case "t5": {
                String string5 = "KUUDRA_INFERNAL";
                break;
            }
            default: {
                String string5 = string3 = null;
            }
        }
        if (string3 == null) {
            return;
        }
        this.RHOIIIRRIRCHCHOHORICOCCRHHIROO("/joininstance " + string3);
    }
}

