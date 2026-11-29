/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC;
import java.time.LocalDateTime;
import java.time.Month;

public interface COOCOOOHIOOOOCHRIRIRORHOHIOCHR<T extends OHICCRROROHOORIOHHOIHIHHIRCOHC> {
    default public boolean CRRRHIIOROHIIOHRHHHRHOHIHCROHC(LocalDateTime localDateTime, Month month) {
        return true;
    }

    default public boolean OICHOOHHROIHIROIOROCHIRRHICORC() {
        LocalDateTime localDateTime = LocalDateTime.now();
        Month month = localDateTime.getMonth();
        return this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(localDateTime, month);
    }

    public T CIOCRCRIRRHCOHIHOROIRIORIIROHH();
}

