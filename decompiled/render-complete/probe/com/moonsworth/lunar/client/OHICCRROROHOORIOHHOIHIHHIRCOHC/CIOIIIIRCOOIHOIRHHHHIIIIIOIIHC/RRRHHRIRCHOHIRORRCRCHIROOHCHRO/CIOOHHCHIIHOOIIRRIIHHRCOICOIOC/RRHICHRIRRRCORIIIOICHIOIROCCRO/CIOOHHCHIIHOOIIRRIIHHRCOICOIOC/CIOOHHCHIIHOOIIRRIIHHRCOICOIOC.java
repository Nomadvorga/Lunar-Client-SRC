/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import java.util.HashSet;
import lombok.Generated;

public enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    WATER_HYDRA("Water Hydra"),
    ALLIGATOR("Alligator"),
    SEA_EMPEROR("The Loch Emperor"),
    PHANTOM_FISHER("Phantom Fisher"),
    ABYSSAL_MINER("Abyssal Miner"),
    GREAT_WHITE_SHARK("Great White Shark"),
    YETI("Yeti"),
    GRIM_REAPER("Grim Reaper"),
    TITANOBOA("Titanoboa"),
    BLUE_RINGED_OCTOPUS("Blue Ringed Octopus"),
    REINDRAKE("Reindrake"),
    PLHLEGBLAST("Plhlegblast"),
    THUNDER("Thunder"),
    FIERY_SCUTTLER("Fiery Scuttler"),
    WIKI_TIKI("Wiki Tiki"),
    LORD_JAWBUS("Lord Jawbus"),
    RAGNAROK("Ragnarok"),
    NESSIE("Nessie"),
    PUDDLE_JUMPER("Puddle Jumper"),
    FROG_PRINCE("Frog Prince");

    private final String name;

    public static HashSet<String> names() {
        HashSet<String> hashSet = new HashSet<String>();
        for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC : CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.values()) {
            hashSet.add(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getName());
        }
        return hashSet;
    }

    @Generated
    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string2) {
        this.name = string2;
    }

    @Generated
    public String getName() {
        return this.name;
    }

    static {
    }
}

