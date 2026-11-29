/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHRIIIOICIOOICOHOIHHIIRORHORIR;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHRIIIOICIOOICOHOIHHIIRORHORIR.COOCOOOHIOOOOCHRIRIRORHOHIOCHR;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.FieldPosition;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.GregorianCalendar;

@Deprecated
public class ROHRORIOICHORHHHCRCIIRRHCCCOIR
extends DateFormat {
    private final static long HHCIRHOHCIRIHOCCRHRCICIHOORHOH = 1L;

    public ROHRORIOICHORHHHCRCIIRRHCCCOIR() {
        super();
        this.numberFormat = new DecimalFormat();
        this.calendar = new GregorianCalendar();
    }

    @Override
    public StringBuffer format(Date date, StringBuffer stringBuffer, FieldPosition fieldPosition) {
        stringBuffer.append(COOCOOOHIOOOOCHRIRIRORHOHIOCHR.format(date));
        return stringBuffer;
    }

    @Override
    public Date parse(String string, ParsePosition parsePosition) {
        try {
            return COOCOOOHIOOOOCHRIRIRORHOHIOCHR.parse(string, parsePosition);
        }
        catch (ParseException parseException) {
            return null;
        }
    }

    @Override
    public Date parse(String string) {
        return COOCOOOHIOOOOCHRIRIRORHOHIOCHR.parse(string, new ParsePosition(0));
    }

    @Override
    public Object clone() {
        return this;
    }
}

