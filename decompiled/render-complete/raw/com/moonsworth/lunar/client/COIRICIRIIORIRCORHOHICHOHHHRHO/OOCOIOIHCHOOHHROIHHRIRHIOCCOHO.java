/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.COIRICIRIIORIRCORHOHICHOHHHRHO;

import lombok.Generated;

public enum OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    DUTCH("nl_NL", "nl"),
    FRENCH("fr_FR", "fr"),
    GERMAN("de_DE", "de"),
    ENGLISH("en_US", "en"),
    ITALIAN("it_IT", "it"),
    POLISH("pl_PL", "pl"),
    SPANISH("es_ES", "es"),
    SWEDISH("sv_SE", "sv"),
    LITHUANIAN("lt_LT", "lt"),
    PORTUGUESE("pt_PT", "pt"),
    PORTUGUESE_BR("pt_BR", "pt"),
    TURKISH("tr_TR", "tr");

    final String fileName;
    final String base;

    public static boolean isSupported(String string) {
        for (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO : OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.values()) {
            if (!oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.fileName.equals(string)) continue;
            return true;
        }
        return false;
    }

    @Generated
    public String getFileName() {
        return this.fileName;
    }

    @Generated
    public String getBase() {
        return this.base;
    }

    @Generated
    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string2, String string3) {
        this.fileName = string2;
        this.base = string3;
    }

    static {
    }
}

