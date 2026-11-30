/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;

import java.time.LocalDate;
import java.time.Month;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    public static final boolean RHRHHRRRCIOIIHHRRROOCOICROHICR;
    public static final boolean IIRCHORCHOCCHOCRRORRCOOHIHIHOH;

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super();
    }

    static {
        LocalDate localDate = LocalDate.now();
        RHRHHRRRCIOIIHHRRROOCOICROHICR = localDate.getMonth() == Month.APRIL && localDate.getDayOfMonth() == 1;
        IIRCHORCHOCCHOCRRORRCOOHIHIHOH = localDate.getMonth() == Month.APRIL && localDate.getDayOfMonth() == 6;
    }
}

