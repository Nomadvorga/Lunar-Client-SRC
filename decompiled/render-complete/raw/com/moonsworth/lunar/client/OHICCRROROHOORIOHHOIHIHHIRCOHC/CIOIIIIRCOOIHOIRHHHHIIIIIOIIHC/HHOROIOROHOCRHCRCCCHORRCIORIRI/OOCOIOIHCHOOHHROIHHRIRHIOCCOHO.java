/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HHOROIOROHOCRHCRCCCHORRCIORIRI;

import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import java.text.DecimalFormat;

public enum OOCOIOIHCHOOHHROIHHRIRHIOCCOHO implements COCIOCRRHIIRIROIHICIROOIIHCHIR
{
    NEAREST("nearest", new DecimalFormat("#")),
    DECIMAL_1("1Decimal", new DecimalFormat("#.#")),
    DECIMAL_2("2Decimal", new DecimalFormat("#.##")),
    DECIMAL_3("3Decimal", new DecimalFormat("#.###"));

    private final String id;
    private final DecimalFormat format;

    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String string2, DecimalFormat decimalFormat) {
        this.id = string2;
        this.format = decimalFormat;
    }

    @Override
    public String toString() {
        return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this.id, new Object[0]);
    }

    @Override
    public String id() {
        return this.id;
    }

    public String format(double d) {
        return this.format.format(d);
    }

    static {
    }
}

