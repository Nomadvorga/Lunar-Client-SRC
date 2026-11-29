/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.COCCOICCHCIOHCHHOHOCIHOHOICIIH;

import com.moonsworth.lunar.client.COIRICIRIIORIRCORHOHICHOHHHRHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.COCCOICCHCIOHCHHOHOCIHOHOICIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.util.Optional;
import lombok.Generated;

public enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC implements CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
{
    FLYING("flying"),
    FLYING_BOOST("flying", "boost", true),
    RIDING("riding"),
    DESCENDING("descending"),
    DISMOUNTING("dismounting"),
    SNEAKING_TOGGLED("sneaking", "toggled"),
    SNEAKING_HELD("sneaking", "held"),
    SPRINTING_TOGGLED("sprinting", "toggled"),
    SPRINTING_HELD("sprinting", "held"),
    SPRINTING_VANILLA("sprinting", "vanilla"),
    HELD("held", null),
    TOGGLED("toggled", null),
    VANILLA("vanilla", null);

    private final String mainText;
    private final String partition;
    private final boolean hasExtraArguments;

    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string2) {
        this(string2, null, false);
    }

    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string2, String string3) {
        this(string2, string3, false);
    }

    @Override
    public String getLanguagePath() {
        return "settings";
    }

    public String getMainText(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        if (!oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HICRCRICHRHOICRIOOIHHHROHHORHH.isEmpty() && "sprinting".equals(this.mainText)) {
            return (String)oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HICRCRICHRHOICRIOOIHHHROHHORHH.get();
        }
        if (!oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRHOIRICOIRHRIIOROOIICIHHRHRCC.isEmpty() && "sneaking".equals(this.mainText)) {
            return (String)oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRHOIRICOIRHRIIOROOIICIHHRHRCC.get();
        }
        if (!oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IHOHHRICROOORIIHICCRCOOCRCHCIC.isEmpty() && "flying".equals(this.mainText)) {
            return (String)oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IHOHHRICROOORIIHICCRCOOCRCHCIC.get();
        }
        return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this.mainText, new Object[0]);
    }

    public Optional<String> getPartition(Object ... objectArray) {
        if (this.partition == null || objectArray == null || this.hasExtraArguments && objectArray.length == 0) {
            return Optional.empty();
        }
        return Optional.of(this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this.partition, objectArray));
    }

    @Generated
    private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string2, String string3, boolean bl) {
        this.mainText = string2;
        this.partition = string3;
        this.hasExtraArguments = bl;
    }

    static {
    }
}

