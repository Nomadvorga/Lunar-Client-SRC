/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.cache.CacheBuilder
 *  com.google.common.cache.CacheLoader
 *  com.google.common.cache.LoadingCache
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;

import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import com.moonsworth.lunar.client.util.COCOIIIHIRCIHIRRROHHRIRIHHOOCR;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Optional;
import java.util.Queue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import lombok.Generated;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.TextComponent;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import org.jetbrains.annotations.Nullable;

public final class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    private static final LoadingCache<String, Double> CHHCORHICHIICOOIHIOIOOIRHIRRRO = CacheBuilder.newBuilder().expireAfterAccess(5L, TimeUnit.MINUTES).softValues().build((CacheLoader)new CacheLoader<String, Double>(){

        public Double IOHCCRORIHHICIICCRRRIIIRHHOICC(String string) {
            return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RRCORHCRIHIHRIHCHOROHRCIIRHCOR(string);
        }

        public /* synthetic */ Object load(Object object) {
            return this.IOHCCRORIHHICIICCRRRIIIRHHOICC((String)object);
        }
    });
    private static final Pattern CHHCIHICIIRCIRIHORCCOHOIRRIROR = Pattern.compile("[ _,]");
    private static final Pattern HHOIOIROCHROOCHHROHHRROORIOCRI = Pattern.compile("[0-9.]");
    private static final Pattern RIRRROCHRICCCHROCOHRORHHRRHOIC = Pattern.compile("[\\(\\)]");
    private static final Pattern RRCRCHCRRHCOIHROOHHHRIRCRCORRR = Pattern.compile("[\\(\\)0-9 _.,kmbtseKMBTSE+\\-*/x^%]");
    private static final HashMap<String, Double> IRCCOIOIRHCOCOOHOHHHORRIOHHHCR = new HashMap();
    private static final DecimalFormat CRCROIIOHCOCCRHCRCHRCHOHOHHOHO = (DecimalFormat)DecimalFormat.getInstance(Locale.ROOT).clone();
    private static final DecimalFormat ICIHCRCCCHORHHIIIHOCRHIIOHOCCI = new DecimalFormat("#,##0.#");

    public static String RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(double d) {
        if (COCOIIIHIRCIHIRRROHHRIRIHHOOCR.CCHRCIIOCOOCHICHORRHRRORCHOIOH(d, 0.0, 1.0E-8) || Math.abs(d) >= 1.0E12) {
            return CRCROIIOHCOCCRHCRCHRCHOHOHHOHO.format(d);
        }
        if (COCOIIIHIRCIHIRRROHHRIRIHHOOCR.CCHRCIIOCOOCHICHORRHRRORCHOIOH(d % 1.0, 0.0, 1.0E-8)) {
            char c = DecimalFormatSymbols.getInstance().getDecimalSeparator();
            return String.format("%,f", d).split("\\" + c)[0];
        }
        return String.format("%,f", d).replaceAll("0+$", "");
    }

    public static double RCCHICCHOORICHIOCICROORIHIOIOC(String string) {
        try {
            return (Double)CHHCORHICHIICOOIHIOIOOIRHIRRRO.get((Object)string);
        }
        catch (ExecutionException executionException) {
            return Double.NaN;
        }
    }

    public static double RRCORHCRIHIHRIHCHOROHRCIIRHCOR(String string) {
        try {
            LinkedList<String> linkedList = new LinkedList<String>();
            for (String string2 : string.toLowerCase(Locale.ROOT).split("")) {
                if (CHHCIHICIIRCIRIHORCCOHOIRRIROR.matcher(string2).matches()) continue;
                linkedList.add(string2);
            }
            Queue<CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC> queue = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(linkedList);
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(queue);
            return cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IHIHIIROHCHOOHCRCCOOIRRORRROCO();
        }
        catch (Exception exception) {
            return Double.NaN;
        }
    }

    public static Optional<Double> IIHOIOHHHHRCHOIHORHCROOICCOORC(String string) {
        String string2 = RRCRCHCRRHCOIHROOHHHRIRCRCORRR.matcher(string).replaceAll("");
        if (!string2.isEmpty()) {
            return Optional.empty();
        }
        double d = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RCCHICCHOORICHIOCICROORIHIOIOC(string);
        if (Double.isNaN(d)) {
            return Optional.empty();
        }
        return Optional.of(d);
    }

    @Nullable
    public static String OHCOCHHHIRCCRCOIHIIROORRIHRRHR(String string) {
        return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(string, false);
    }

    @Nullable
    public static String OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(String string, boolean bl) {
        double d = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RCCHICCHOORICHIOCICROORIHIOIOC(string);
        if (Double.isNaN(d) || Double.isInfinite(d)) {
            return null;
        }
        String string2 = ICIHCRCCCHORHHIIIHOCRHIIOHOCCI.format(BigDecimal.valueOf(d));
        if (string2.length() > 30) {
            return null;
        }
        if (bl && string2.equals(string)) {
            return null;
        }
        return string2;
    }

    public static TextComponent CROHIICRHROROICCHOIROICICHIHHC(String string) {
        Double d;
        boolean bl = (string = string.replaceAll(" ", "")).endsWith("=");
        if (bl) {
            string = string.substring(0, string.length() - 1);
        }
        if ((d = (Double)OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IIHOIOHHHHRCHOIHORHCROOICCOORC(string).orElse(null)) == null) {
            return Component.empty();
        }
        String string2 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(d);
        TextComponent textComponent = Component.text(string2, (TextColor)NamedTextColor.GREEN);
        textComponent = bl ? (TextComponent)Component.space().append(textComponent) : (TextComponent)Component.text(" = ", (TextColor)NamedTextColor.GRAY).append(textComponent);
        return textComponent;
    }

    private static Queue<CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Queue<String> queue) {
        LinkedList<CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC> linkedList = new LinkedList<CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC>();
        CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC = null;
        while (!queue.isEmpty()) {
            Object object;
            Object object2;
            String string = queue.remove();
            char c = string.charAt(0);
            if (IRCCOIOIRHCOCOOHOHHHORRIOHHHCR.containsKey(string)) {
                object2 = linkedList.removeLast();
                object = new ArrayList<Object>();
                ((ArrayList)object).add(object2);
                if (((CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC)object2).HCOOIICHHIOIOOICHICCIHHOOHIIHO() == ICOIIRIRRICCHHCCHRIHCHIROCOOHO.GROUP && ((CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC)object2).getValue().equals(")")) {
                    int n = 1;
                    while (n > 0 && !linkedList.isEmpty()) {
                        CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC2 = linkedList.removeLast();
                        ((ArrayList)object).add(cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC2);
                        if (cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC2.HCOOIICHHIOIOOICHICCIHHOOHIIHO() == ICOIIRIRRICCHHCCHRIHCHIROCOOHO.GROUP && cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC2.getValue().equals(")")) {
                            ++n;
                        }
                        if (cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC2.HCOOIICHHIOIOOICHICCIHHOOHIIHO() != ICOIIRIRRICCHHCCHRIHCHIROCOOHO.GROUP || !cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC2.getValue().equals("(")) continue;
                        --n;
                    }
                }
                Collections.reverse(object);
                if (linkedList.peekLast() != null && linkedList.peekLast().HCOOIICHHIOIOOICHICCIHHOOHIIHO() == ICOIIRIRRICCHHCCHRIHCHIROCOOHO.GROUP && linkedList.peekLast().getValue().equals(")")) {
                    linkedList.add(new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC("*", ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OPERATION));
                }
                linkedList.add(new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC("(", ICOIIRIRRICCHHCCHRIHCHIROCOOHO.GROUP));
                linkedList.addAll((Collection<CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC>)object);
                linkedList.add(new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC("*", ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OPERATION));
                linkedList.add(new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(IRCCOIOIRHCOCOOHOHHHORRIOHHHCR.get(string)));
                cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC = new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(")", ICOIIRIRRICCHHCCHRIHCHIROCOOHO.GROUP);
                linkedList.add(cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC);
                continue;
            }
            if (HHOIOIROCHROOCHHROHHRROORIOCRI.matcher(string).matches()) {
                object2 = new StringBuilder();
                ((StringBuilder)object2).append(c);
                while (!queue.isEmpty() && HHOIOIROCHROOCHHROHHRROORIOCRI.matcher(queue.peek()).matches()) {
                    ((StringBuilder)object2).append(queue.remove());
                }
                object = ((StringBuilder)object2).toString();
                if (cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC != null && cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.getValue().equals(")")) {
                    linkedList.add(new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC("*", ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OPERATION));
                }
                cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC = new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC((String)object, ICOIIRIRRICCHHCCHRIHCHIROCOOHO.NUMBER);
                linkedList.add(cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC);
                continue;
            }
            if (RIRRROCHRICCCHROCOHRORHHRRHOIC.matcher(string).matches()) {
                if (cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC != null && cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.getValue().equals(")") && string.equals("(")) {
                    linkedList.add(new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC("*", ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OPERATION));
                }
                if (cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC != null && cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HCOOIICHHIOIOOICHICCIHHOOHIIHO() == ICOIIRIRRICCHHCCHRIHCHIROCOOHO.NUMBER && string.equals("(")) {
                    linkedList.add(new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC("*", ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OPERATION));
                }
                cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC = new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(string, ICOIIRIRRICCHHCCHRIHCHIROCOOHO.GROUP);
                linkedList.add(cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC);
                continue;
            }
            cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC = new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(string, ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OPERATION);
            linkedList.add(cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC);
        }
        return linkedList;
    }

    private static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Queue<CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC> queue) {
        return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(queue);
    }

    @Generated
    private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super();
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    static {
        IRCCOIOIRHCOCOOHOHHHORRIOHHHCR.put("k", 1000.0);
        IRCCOIOIRHCOCOOHOHHHORRIOHHHCR.put("m", 1000000.0);
        IRCCOIOIRHCOCOOHOHHHORRIOHHHCR.put("b", 1.0E9);
        IRCCOIOIRHCOCOOHOHHHORRIOHHHCR.put("t", 1.0E12);
        IRCCOIOIRHCOCOOHOHHHORRIOHHHCR.put("s", 64.0);
        IRCCOIOIRHCOCOOHOHHHORRIOHHHCR.put("e", 160.0);
        CRCROIIOHCOCCRHCRCHRCHOHOHHOHO.applyPattern("#.#####E0");
    }

    private static abstract class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
            super();
        }

        public static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Queue<CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC> queue) {
            if (queue.isEmpty()) {
                return new CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Double.NaN);
            }
            ArrayList<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> arrayList = new ArrayList<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>();
            while (!queue.isEmpty()) {
                arrayList.add(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(queue));
            }
            boolean bl = true;
            while (arrayList.size() > 1 && bl) {
                int n = -1;
                int n2 = -1;
                for (int i = 0; i < arrayList.size(); ++i) {
                    CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)arrayList.get(i);
                    if (!(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC instanceof OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)) continue;
                    OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
                    int n3 = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getPriority();
                    if (i == 0 || arrayList.get(i - 1) instanceof OOCOIOIHCHOOHHROIHHRIRHIOCCOHO && !((OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)arrayList.get((int)(i - 1))).IOOOIHHRIRCHOCHHCCHHORHIIOHHIC) {
                        n3 = 4;
                    }
                    if (n3 <= n2 || oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IOOOIHHRIRCHOCHHCCHHORHIIOHHIC) continue;
                    n = i;
                    n2 = n3;
                }
                bl = n != -1;
                if (!bl) continue;
                OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)arrayList.get(n);
                if (n <= arrayList.size() - 2) {
                    oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COHRICCORCRCCCHOCRCOCCHOCCHRRO = (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)arrayList.get(n + 1);
                    arrayList.remove(n + 1);
                }
                if (n >= 1) {
                    oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRICRIHIHHCOCOCOORHIORHOCCHOHR = (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)arrayList.get(n - 1);
                    if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRICRIHIHHCOCOCOORHIORHOCCHOHR instanceof OOCOIOIHCHOOHHROIHHRIRHIOCCOHO && !((OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRICRIHIHHCOCOCOORHIORHOCCHOHR).IOOOIHHRIRCHOCHHCCHHORHIIOHHIC) {
                        oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRICRIHIHHCOCOCOORHIORHOCCHOHR = null;
                    } else {
                        arrayList.remove(n - 1);
                    }
                }
                oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IOOOIHHRIRCHOCHHCCHHORHIIOHHIC = true;
            }
            return (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)arrayList.get(0);
        }

        private static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(Queue<CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC> queue) {
            CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC = queue.remove();
            switch (cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HCOOIICHHIOIOOICHICCIHHOOHIIHO()) {
                case OPERATION: {
                    OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO();
                    oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OCRROOIHROIORIIHRIOIORHOCIHRCH = cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
                    return oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
                }
                case NUMBER: {
                    return new CRRRHIIOROHIIOHRHHHRHOHIHCROHC(cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC);
                }
                case GROUP: {
                    LinkedList<CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC> linkedList = new LinkedList<CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC>();
                    int n = 1;
                    while (n > 0) {
                        CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC2 = queue.remove();
                        if (cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC2.getValue().equals(")") && --n == 0) continue;
                        if (cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC2.getValue().equals("(")) {
                            ++n;
                        }
                        linkedList.add(cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC2);
                    }
                    return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(linkedList);
                }
            }
            return new CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Double.NaN);
        }

        public abstract double IHIHIIROHCHOOHCRCCOOIRRORRROCO();
    }

    private static class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
        private String value = "";
        private final ICOIIRIRRICCHHCCHRIHCHIROCOOHO HIHIHCOOHCIHHCORCHIRICIOORICOO;
        private Double CCOHOIIHIOCRORRCHROCHHCIROIHOC = Double.NaN;

        public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(String string, ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO) {
            super();
            this.value = string;
            this.HIHIHCOOHCIHHCORCHIRICIOORICOO = iCOIIRIRRICCHHCCHRIHCHIROCOOHO;
            if (this.HIHIHCOOHCIHHCORCHIRICIOORICOO == ICOIIRIRRICCHHCCHRIHCHIROCOOHO.NUMBER) {
                this.CCOHOIIHIOCRORRCHROCHHCIROIHOC = Double.parseDouble(string);
            }
        }

        public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(double d) {
            super();
            this.HIHIHCOOHCIHHCORCHIRICIOORICOO = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.NUMBER;
            this.CCOHOIIHIOCRORRCHROCHHCIROIHOC = d;
        }

        @Generated
        public String getValue() {
            return this.value;
        }

        @Generated
        public ICOIIRIRRICCHHCCHRIHCHIROCOOHO HCOOIICHHIOIOOICHICCIHHOOHIIHO() {
            return this.HIHIHCOOHCIHHCORCHIRICIOORICOO;
        }

        @Generated
        public Double OIIORHRHCIHCRIOHCIORHHHOCIROIO() {
            return this.CCOHOIIHIOCRORRCHROCHHCIROIHOC;
        }
    }

    private static enum ICOIIRIRRICCHHCCHRIHCHIROCOOHO {
        NUMBER,
        GROUP,
        OPERATION;


        private ICOIIRIRRICCHHCCHRIHCHIROCOOHO() {
        }

        static {
        }
    }

    private static class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
    extends CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        private final CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC IOCRRRRCCOIIICHOHHRHORIHCROCOI;

        public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(double d) {
            super();
            this.IOCRRRRCCOIIICHOHHRHORIHCROCOI = new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(d);
        }

        @Override
        public double IHIHIIROHCHOOHCRCCOOIRRORRROCO() {
            return this.IOCRRRRCCOIIICHOHHRHORIHCROCOI.OIIORHRHCIHCRIOHCIORHHHOCIROIO();
        }

        @Generated
        public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC) {
            super();
            this.IOCRRRRCCOIIICHOHHRHORIHCROCOI = cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
        }
    }

    private static class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
    extends CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CRICRIHIHHCOCOCOORHIORHOCCHOHR = null;
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC COHRICCORCRCCCHOCRCOCCHOCCHRRO = null;
        public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC OCRROOIHROIORIIHRIOIORHOCIHRCH = null;
        public boolean IOOOIHHRIRCHOCHHCCHHORHIIOHHIC = false;

        private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
            super();
        }

        @Override
        public double IHIHIIROHCHOOHCRCCOOIRRORRROCO() {
            String string = this.OCRROOIHROIORIIHRIOIORHOCIHRCH.getValue();
            if (this.CRICRIHIHHCOCOCOORHIORHOCCHOHR == null) {
                if (string.equals("+") || string.equals("-")) {
                    this.CRICRIHIHHCOCOCOORHIORHOCCHOHR = new CRRRHIIOROHIIOHRHHHRHOHIHCROHC(0.0);
                } else {
                    return Double.NaN;
                }
            }
            double d = this.CRICRIHIHHCOCOCOORHIORHOCCHOHR.IHIHIIROHCHOOHCRCCOOIRRORRROCO();
            double d2 = this.COHRICCORCRCCCHOCRCOCCHOCCHRRO.IHIHIIROHCHOOHCRCCOOIRRORRROCO();
            return switch (string) {
                case "+" -> d + d2;
                case "-" -> d - d2;
                case "*", "x" -> d * d2;
                case "/" -> d / d2;
                case "%" -> d % d2;
                case "^" -> Math.pow(d, d2);
                default -> Double.NaN;
            };
        }

        public int getPriority() {
            return switch (this.OCRROOIHROIORIIHRIOIORHOCIHRCH.getValue()) {
                case "+" -> 1;
                case "-" -> 1;
                case "*", "x" -> 2;
                case "/" -> 2;
                case "%" -> 2;
                case "^" -> 3;
                default -> 0;
            };
        }
    }
}

