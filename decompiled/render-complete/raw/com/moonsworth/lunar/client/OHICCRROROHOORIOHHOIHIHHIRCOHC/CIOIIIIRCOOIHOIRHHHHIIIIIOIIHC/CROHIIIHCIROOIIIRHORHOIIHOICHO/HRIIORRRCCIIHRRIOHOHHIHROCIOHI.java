/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CROHIIIHCIROOIIIRHORHOIIHOICHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.kyori.adventure.text.format.Style;

public class HRIIORRRCCIIHRRIOHOHHIHROCIOHI
implements CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    private List<Style> OHIRIRHRCCRICRIOOCORIIRRHCRICO = new ArrayList<Style>();
    private StringBuilder IIIROHCRHHHCOOCROCCIIHIRRHOHIC = new StringBuilder();

    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI(Consumer<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> consumer) {
        super();
        consumer.accept(this);
    }

    public static HRIIORRRCCIIHRRIOHOHHIHROCIOHI IIICCCCHIRHRCIOIHHOOIHOICHCRRI(String string) {
        return new HRIIORRRCCIIHRRIOHOHHIHROCIOHI(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC -> new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC).accept(string));
    }

    @Override
    public boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n, Style style, int n2) {
        this.OHIRIRHRCCRICRIOOCORIIRRHCRICO.add(style);
        this.IIIROHCRHHHCOOCROCCIIHIRRHOHIC.appendCodePoint(n2);
        if (!Character.isBmpCodePoint(n2)) {
            this.OHIRIRHRCCRICRIOOCORIIRRHCRICO.add(style);
        }
        return true;
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Pattern pattern, String string) {
        int n;
        Matcher matcher = pattern.matcher(this.IIIROHCRHHHCOOCROCCIIHIRRHOHIC);
        if (!matcher.find()) {
            return;
        }
        int n2 = string.length();
        int n3 = 0;
        ArrayList<Style> arrayList = new ArrayList<Style>();
        StringBuilder stringBuilder = new StringBuilder();
        do {
            int n4;
            n = matcher.start();
            int n5 = matcher.end();
            for (n4 = n3; n4 < n; ++n4) {
                arrayList.add(this.OHIRIRHRCCRICRIOOCORIIRRHCRICO.get(n4));
                stringBuilder.append(this.IIIROHCRHHHCOOCROCCIIHIRRHOHIC.charAt(n4));
            }
            n4 = n5 - n;
            float f = (float)n4 / (float)n2;
            float f2 = n;
            for (int i = 0; i < n2; ++i) {
                stringBuilder.append(string.charAt(i));
                int n6 = Math.min((int)f2, n5);
                arrayList.add(this.OHIRIRHRCCRICRIOOCORIIRRHCRICO.get(n6));
                f2 += f;
            }
            n3 = n5;
        } while (matcher.find());
        for (n = n3; n < this.OHIRIRHRCCRICRIOOCORIIRRHCRICO.size(); ++n) {
            arrayList.add(this.OHIRIRHRCCRICRIOOCORIIRRHCRICO.get(n));
            stringBuilder.append(this.IIIROHCRHHHCOOCROCCIIHIRRHOHIC.charAt(n));
        }
        if (arrayList.size() != stringBuilder.length()) {
            throw new IllegalStateException("Internal inconsistency while processing " + String.valueOf(pattern) + " -> " + string + " on " + String.valueOf(this.IIIROHCRHHHCOOCROCCIIHIRRHOHIC) + " with styles " + String.valueOf(this.OHIRIRHRCCRICRIOOCORIIRRHCRICO));
        }
        this.OHIRIRHRCCRICRIOOCORIIRRHCRICO = arrayList;
        this.IIIROHCRHHHCOOCROCCIIHIRRHOHIC = stringBuilder;
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        if (this.OHIRIRHRCCRICRIOOCORIIRRHCRICO.size() != this.IIIROHCRHHHCOOCROCCIIHIRRHOHIC.length()) {
            throw new IllegalStateException();
        }
        for (int i = 0; i < this.IIIROHCRHHHCOOCROCCIIHIRRHOHIC.length(); ++i) {
            int n;
            int n2 = n = this.IIIROHCRHHHCOOCROCCIIHIRRHOHIC.charAt(i);
            if (Character.isHighSurrogate((char)n) && i + 1 < this.IIIROHCRHHHCOOCROCCIIHIRRHOHIC.length()) {
                n2 = Character.toCodePoint((char)n, this.IIIROHCRHHHCOOCROCCIIHIRRHOHIC.charAt(++i));
            }
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(i, this.OHIRIRHRCCRICRIOOCORIIRRHCRICO.get(i), n2);
        }
    }

    public String OOCOIOIOHCIOCRHHHCCRRRRICOOCOC() {
        CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = new CRRRHIIOROHIIOHRHHHRHOHIHCROHC();
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cRRRHIIOROHIIOHRHHHRHOHIHCROHC);
        return cRRRHIIOROHIIOHRHHHRHOHIHCROHC.getResult();
    }
}

