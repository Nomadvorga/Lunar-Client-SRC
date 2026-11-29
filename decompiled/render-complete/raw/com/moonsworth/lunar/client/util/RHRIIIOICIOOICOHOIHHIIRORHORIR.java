/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 *  it.unimi.dsi.fastutil.ints.IntArrayList
 */
package com.moonsworth.lunar.client.util;

import com.moonsworth.lunar.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import java.util.Arrays;
import org.jetbrains.annotations.Contract;

public interface RHRIIIOICIOOICOHOIHHIIRORHORIR<Builder> {
    @Contract(value="_ -> this")
    default public Builder ICOIIRIRRICCHHCCHRIHCHIROCOOHO(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HICHOCORRIOIOHCROCCIOIHOHIHICR, false);
    }

    @Contract(value="_ -> this")
    default public Builder HRIIORRRCCIIHRRIOHOHHIHROCIOHI(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IOOHHIHIRCOIRRCRROCHIOHIHHRCCH, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, false);
    }

    @Contract(value="_,_ -> this")
    default public Builder CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2) {
        return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2, false);
    }

    @Contract(value="_,_,_ -> this")
    default public Builder CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2, boolean bl) {
        return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2, (boolean)bl).toArray(new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO[0]));
    }

    @Contract(value="_ -> this")
    default public Builder CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO ... oOCOIOIHCHOOHHROIHHRIRHIOCCOHOArray) {
        int[] nArray = new int[oOCOIOIHCHOOHHROIHHRIRHIOCCOHOArray.length];
        for (int i = 0; i < oOCOIOIHCHOOHHROIHHRIRHIOCCOHOArray.length; ++i) {
            nArray[i] = oOCOIOIHCHOOHHROIHHRIRHIOCCOHOArray[i].getOrdinal();
        }
        return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(nArray);
    }

    @Contract(value="_ -> this")
    default public Builder OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO ... oOCOIOIHCHOOHHROIHHRIRHIOCCOHOArray) {
        int[] nArray = new int[oOCOIOIHCHOOHHROIHHRIRHIOCCOHOArray.length];
        for (int i = 0; i < oOCOIOIHCHOOHHROIHHRIRHIOCCOHOArray.length; ++i) {
            nArray[i] = oOCOIOIHCHOOHHROIHHRIRHIOCCOHOArray[i].getOrdinal();
        }
        return this.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(nArray);
    }

    @Contract(value="_ -> this")
    default public Builder OCHOHCIHCCICROHHRRHCCOCIIRHRHI(int n) {
        return this.OHICCRROROHOORIOHHOIHIHHIRCOHC(n, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HICHOCORRIOIOHCROCCIOIHOHIHICR.getOrdinal(), false);
    }

    @Contract(value="_ -> this")
    default public Builder RIRCHOHHRCORHIRHHCORCRHHHIHROR(int n) {
        return this.OHICCRROROHOORIOHHOIHIHHIRCOHC(0, n, false);
    }

    @Contract(value="_,_ -> this")
    default public Builder ICIRHCORRIORIIHIHICIIIHIOROHRC(int n, int n2) {
        return this.OHICCRROROHOORIOHHOIHIHHIRCOHC(n, n2, false);
    }

    @Contract(value="_,_,_ -> this")
    default public Builder OHICCRROROHOORIOHHOIHIHHIRCOHC(int n, int n2, boolean bl) {
        int[] nArray = new int[n2 - n + 1];
        for (int i = n; i <= n2; ++i) {
            nArray[i - n] = i;
        }
        return bl ? this.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(nArray) : this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(nArray);
    }

    @Contract(value="_ -> this")
    public Builder ICOIIRIRRICCHHCCHRIHCHIROCOOHO(int ... var1);

    @Contract(value="_ -> this")
    public Builder CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(int ... var1);

    @Contract(value="-> this")
    default public Builder COHOIOIIHHCHORIHIHHIORIHRHHIIR() {
        return this.OCHOHCIHCCICROHHRRHCCOCIIRHRHI(6);
    }

    @Contract(value="-> this")
    default public Builder OCCOHCRHRCIIHHRORHHCHCHOHCIRIR() {
        return this.RIRCHOHHRCORHIRHHCORCRHHHIHROR(5);
    }

    @Contract(value="-> this")
    default public Builder IHRICOCCHRCCCOHHICOIICOOCRIRIO() {
        return this.OCHOHCIHCCICROHHRRHCCOCIIRHRHI(9);
    }

    @Contract(value="-> this")
    default public Builder CCCCCRRICHIIIROHIOOHOIHHHIRIRH() {
        IntArrayList intArrayList = new IntArrayList();
        intArrayList.add(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IHRHCIIRRORCHOCRIHHHCRIRRIOHOO.getOrdinal());
        for (int i = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ROCHIICCOICOOCROHRIOOHIHHIHRRR.getOrdinal(); i <= OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HICHOCORRIOIOHCROCCIOIHOHIHICR.getOrdinal(); ++i) {
            intArrayList.add(i);
        }
        return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(Arrays.copyOf(intArrayList.elements(), intArrayList.size()));
    }

    @Contract(value="_ -> this")
    public Builder ROHRORIOICHORHHHCRCIIRRHCCCOIR(String ... var1);

    @Contract(value="_ -> this")
    public Builder HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(String ... var1);
}

