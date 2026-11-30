/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.ichor.util.RRHICHRIRRRCORIIIOICHIOIROCCRO
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.HHIICHROIRHHCIRCIIOCOOHICCRIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.client.HHIICHROIRHHCIRCIIOCOOHICCRIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.client.HHIICHROIRHHCIRCIIOCOOHICCRIOC.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import com.moonsworth.lunar.client.HHIICHROIRHHCIRCIIOCOOHICCRIOC.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import java.util.List;
import lombok.Generated;

public class CCIHRCIHIIRIRCCRORROORHRRRICCC
implements HRIIORRRCCIIHRRIOHOHHIHROCIOHI {
    private final int IHROCRIOIIORHOROOCORCIRHOOCRRO;
    private final List<COCIOCRRHIIRIROIHICIROOIIHCHIR> OOOCIIROICHRHIHHRRIHHOIHHOHRRH;
    private RRHICHRIRRRCORIIIOICHIOIROCCRO RHIIORRHCOICCCRORCCRICIIHCOORC;

    public CCIHRCIHIIRIRCCRORROORHRRRICCC(int n, List<COCIOCRRHIIRIROIHICIROOIIHCHIR> list, RRHICHRIRRRCORIIIOICHIOIROCCRO rRHICHRIRRRCORIIIOICHIOIROCCRO) {
        super();
        this.IHROCRIOIIORHOROOCORCIRHOOCRRO = n;
        this.OOOCIIROICHRHIHHRRIHHOIHHOHRRH = list;
        this.RHIIORRHCOICCCRORCCRICIIHCOORC = rRHICHRIRRRCORIIIOICHIOIROCCRO;
    }

    @Override
    public boolean HRIIHIRIRHRHCRRHOIIRRRRCIRHRHH(int n) {
        return n == this.IHROCRIOIIORHOROOCORCIRHOOCRRO;
    }

    @Override
    public boolean COCIOHCCRRICOHHIOOIRCRHRIIRIRC(int n) {
        return this.IHROCRIOIIORHOROOCORCIRHOOCRRO <= 4;
    }

    @com.moonsworth.lunar.ichor.util.RRHICHRIRRRCORIIIOICHIOIROCCRO
    public double call() {
        return this.RHIIORRHCOICCCRORCCRICIIHCOORC.run();
    }

    @com.moonsworth.lunar.ichor.util.RRHICHRIRRRCORIIIOICHIOIROCCRO
    public double call(double d) {
        this.OOOCIIROICHRHIHHRRIHHOIHHOHRRH.get((int)0).value = d;
        return this.RHIIORRHCOICCCRORCCRICIIHCOORC.run();
    }

    @com.moonsworth.lunar.ichor.util.RRHICHRIRRRCORIIIOICHIOIROCCRO
    public double call(double d, double d2) {
        this.OOOCIIROICHRHIHHRRIHHOIHHOHRRH.get((int)0).value = d;
        this.OOOCIIROICHRHIHHRRIHHOIHHOHRRH.get((int)1).value = d2;
        return this.RHIIORRHCOICCCRORCCRICIIHCOORC.run();
    }

    @com.moonsworth.lunar.ichor.util.RRHICHRIRRRCORIIIOICHIOIROCCRO
    public double call(double d, double d2, double d3) {
        this.OOOCIIROICHRHIHHRRIHHOIHHOHRRH.get((int)0).value = d;
        this.OOOCIIROICHRHIHHRRIHHOIHHOHRRH.get((int)1).value = d2;
        this.OOOCIIROICHRHIHHRRIHHOIHHOHRRH.get((int)2).value = d3;
        return this.RHIIORRHCOICCCRORCCRICIIHCOORC.run();
    }

    @com.moonsworth.lunar.ichor.util.RRHICHRIRRRCORIIIOICHIOIROCCRO
    public double call(double d, double d2, double d3, double d4) {
        this.OOOCIIROICHRHIHHRRIHHOIHHOHRRH.get((int)0).value = d;
        this.OOOCIIROICHRHIHHRRIHHOIHHOHRRH.get((int)1).value = d2;
        this.OOOCIIROICHRHIHHRRIHHOIHHOHRRH.get((int)2).value = d3;
        this.OOOCIIROICHRHIHHRRIHHOIHHOHRRH.get((int)3).value = d4;
        return this.RHIIORRHCOICCCRORCCRICIIHCOORC.run();
    }

    @Override
    public double call(double ... dArray) {
        for (int i = 0; i < this.IHROCRIOIIORHOROOCORCIRHOOCRRO; ++i) {
            this.OOOCIIROICHRHIHHRRIHHOIHHOHRRH.get((int)i).value = dArray[i];
        }
        return this.RHIIORRHCOICCCRORCCRICIIHCOORC.run();
    }

    @Generated
    public List<COCIOCRRHIIRIROIHICIROOIIHCHIR> RHRRCROHRIICCOOOOHHIICHRIHCCHO() {
        return this.OOOCIIROICHRHIHHRRIHHOIHHOHRRH;
    }

    @Generated
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RRHICHRIRRRCORIIIOICHIOIROCCRO rRHICHRIRRRCORIIIOICHIOIROCCRO) {
        this.RHIIORRHCOICCCRORCCRICIIHCOORC = rRHICHRIRRRCORIIIOICHIOIROCCRO;
    }

    @Generated
    public RRHICHRIRRRCORIIIOICHIOIROCCRO OHOIIROROOCOOIOHIRHCIOORRHHROR() {
        return this.RHIIORRHCOICCCRORCCRICIIHCOORC;
    }
}

