/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.ROHRORIOICHORHHHCRCIIRRHCCCOIR;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import java.math.BigDecimal;
import java.math.BigInteger;

public abstract class OICHIRCRICRRCCOCCIRIIOCOOHOHCR
extends HRRIHIOIRHRCOCIHRHIRIHRROCOOHI {
    private static final long CIOHCHCIOCCOORRCORHOOHIOHCICII = 1L;

    protected OICHIRCRICRRCCOCCIRIIOCOOHOHCR() {
        super();
    }

    @Override
    public final ROHRORIOICHORHHHCRCIIRRHCCCOIR HCRHIORICOHOIIIIHCIOHCRHCRRRCI() {
        return ROHRORIOICHORHHHCRCIIRRHCCCOIR.NUMBER;
    }

    @Override
    public abstract HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO RROOCHRIROORRHRIIHRHOHRROOOORC();

    @Override
    public abstract Number HCIORIIOIHOHRIIHROIOHHIORHRRRH();

    @Override
    public abstract int intValue();

    @Override
    public abstract long longValue();

    @Override
    public abstract double doubleValue();

    @Override
    public abstract BigDecimal HOROROIIRIROIRRIRROIHOCHIHOHIO();

    @Override
    public abstract BigInteger bigIntegerValue();

    @Override
    public abstract boolean HCRCIOHRHROORIOROIIRICHHRHOCHO();

    @Override
    public abstract boolean ICIOIIRIOHICIHHOIROIIHIHRHIOCC();

    @Override
    public abstract String CIIHIRIRCHCOOOROHCHCOOOHCHIHII();

    @Override
    public final int asInt() {
        return this.intValue();
    }

    @Override
    public final int asInt(int n) {
        return this.intValue();
    }

    @Override
    public final long asLong() {
        return this.longValue();
    }

    @Override
    public final long asLong(long l) {
        return this.longValue();
    }

    @Override
    public final double RHORHOHORRIICCOORRRICCICOIOIIC() {
        return this.doubleValue();
    }

    @Override
    public final double asDouble(double d) {
        return this.doubleValue();
    }

    public boolean CRHOIRICOIRHRIIOROOIICIHHRHRCC() {
        return false;
    }
}

