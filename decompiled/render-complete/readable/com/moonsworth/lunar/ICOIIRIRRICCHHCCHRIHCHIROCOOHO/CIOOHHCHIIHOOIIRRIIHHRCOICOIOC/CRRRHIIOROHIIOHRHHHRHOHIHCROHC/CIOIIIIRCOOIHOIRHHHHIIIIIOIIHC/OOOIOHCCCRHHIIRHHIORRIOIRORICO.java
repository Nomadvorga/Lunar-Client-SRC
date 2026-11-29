/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

public abstract class OOOIOHCCCRHHIIRHHIORRIOIRORICO
extends HRIIORRRCCIIHRRIOHOHHIHROCIOHI {
    protected final Class<?> IHOIICHCICRRRROHCICIRHCCCOCCIO;
    protected final String RHHCRRICRHHIRORCCHHRHHICOOICRH;
    protected final Collection<Object> HIOICHRIIRCRIICOHOOIROHIOIORHO;
    protected transient String RCOIHHRCIIIRHIHCOIHRRHRIIRHOOO;
    private final static int OIHICCROHRIHHCOHOROORICCCROCOI = 1000;

    protected OOOIOHCCCRHHIIRHHIORRIOIRORICO(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, String string, OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, Class<?> clazz, String string2, Collection<Object> collection) {
        super(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, string, oCOCOCCRHCHOHCCHOROCHRHOIIIIRR);
        this.IHOIICHCICRRRROHCICIRHCCCOCCIO = clazz;
        this.RHHCRRICRHHIRORCCHHRHHICOOICRH = string2;
        this.HIOICHRIIRCRIICOHOOIROHIOIORHO = collection;
    }

    @Deprecated
    protected OOOIOHCCCRHHIIRHHIORRIOIRORICO(String string, OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, Class<?> clazz, String string2, Collection<Object> collection) {
        this(null, string, oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, clazz, string2, collection);
    }

    @Override
    public String HOCRHHRIIOCRHHRRIHCOOHCCCIIRRO() {
        String string = this.RCOIHHRCIIIRHIHCOIHRRHRIIRHOOO;
        if (string == null && this.HIOICHRIIRCRIICOHOOIROHIOIORHO != null) {
            StringBuilder stringBuilder = new StringBuilder(100);
            int n = this.HIOICHRIIRCRIICOHOOIROHIOIORHO.size();
            if (n == 1) {
                stringBuilder.append(" (one known property: \"");
                stringBuilder.append(String.valueOf(this.HIOICHRIIRCRIICOHOOIROHIOIORHO.iterator().next()));
                stringBuilder.append('\"');
            } else {
                stringBuilder.append(" (").append(n).append(" known properties: ");
                Iterator<Object> iterator = this.HIOICHRIIRCRIICOHOOIROHIOIORHO.iterator();
                while (iterator.hasNext()) {
                    stringBuilder.append('\"');
                    stringBuilder.append(String.valueOf(iterator.next()));
                    stringBuilder.append('\"');
                    if (stringBuilder.length() > 1000) {
                        stringBuilder.append(" [truncated]");
                        break;
                    }
                    if (!iterator.hasNext()) continue;
                    stringBuilder.append(", ");
                }
            }
            stringBuilder.append("])");
            this.RCOIHHRCIIIRHIHCOIHRRHRIIRHOOO = string = stringBuilder.toString();
        }
        return string;
    }

    public Class<?> ICRCRCRIRIIHIIRRIOIHCOCICRRCHC() {
        return this.IHOIICHCICRRRROHCICIRHCCCOCCIO;
    }

    public String HHCROCICIOOOIIRHOCHROCOHRORIOI() {
        return this.RHHCRRICRHHIRORCCHHRHHICOOICRH;
    }

    public Collection<Object> COOHHIIRIIRCIHCCIIHCOCOORCRHOI() {
        if (this.HIOICHRIIRCRIICOHOOIROHIOIORHO == null) {
            return null;
        }
        return Collections.unmodifiableCollection(this.HIOICHRIIRCRIICOHOOIROHIOIORHO);
    }
}

