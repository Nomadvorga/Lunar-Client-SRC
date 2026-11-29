/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.client.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
implements CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    private double doubleValue;
    private String CIHCRIOHCHHRRRICIHIICIRCCHOHIR;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(double d) {
        super();
        this.doubleValue = d;
    }

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string) {
        super();
        this.CIHCRIOHCHHRRRICIHIICIRCCHOHIR = string;
    }

    @Override
    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC IROCHHOICROCCOCCHOICOICOOORRIH() {
        return this;
    }

    @Override
    public boolean isNumber() {
        return this.CIHCRIOHCHHRRRICIHIICIRCCHOHIR == null;
    }

    @Override
    public void set(double d) {
        this.doubleValue = d;
        this.CIHCRIOHCHHRRRICIHIICIRCCHOHIR = null;
    }

    @Override
    public void set(String string) {
        this.doubleValue = 0.0;
        this.CIHCRIOHCHHRRRICIHIICIRCCHOHIR = string;
    }

    @Override
    public double doubleValue() {
        return this.doubleValue;
    }

    @Override
    public boolean HHHOCOOCICHICIHOORCHOHCCICCRRH() {
        if (this.isNumber()) {
            return OOOIOHCCCRHHIIRHHIORRIOIRORICO.isTrue(this.doubleValue);
        }
        return this.CIHCRIOHCHHRRRICIHIICIRCCHOHIR.equalsIgnoreCase("true");
    }

    @Override
    public String stringValue() {
        return this.CIHCRIOHCHHRRRICIHIICIRCCHOHIR;
    }

    public String toString() {
        return this.CIHCRIOHCHHRRRICIHIICIRCCHOHIR == null ? String.valueOf(this.doubleValue) : "\"" + this.CIHCRIOHCHHRRRICIHIICIRCCHOHIR + "\"";
    }
}

