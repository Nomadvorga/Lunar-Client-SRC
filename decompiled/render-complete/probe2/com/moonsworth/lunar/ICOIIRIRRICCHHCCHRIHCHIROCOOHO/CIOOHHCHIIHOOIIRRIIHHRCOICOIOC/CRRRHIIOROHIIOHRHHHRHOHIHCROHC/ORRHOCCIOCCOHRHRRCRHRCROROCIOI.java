/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CORCRIRHROCICICHRHCIRCIHRHCIIO;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.ROHRORIOICHORHHHCRCIIRRHCCCOIR;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRHICOOOCRHRIIHHOHHCRHICHIHROC;
import java.io.Serializable;

public abstract class ORRHOCCIOCCOHRHRRCRHRCROROCIOI
implements Serializable {
    private static final long HHOOOIHCCHIRRROOIRHOHROIHRCCCH = 2L;
    public static final CORCRIRHROCICICHRHCIRCIHRHCIIO HRIIRIHOHCIRIIHHROHRRIRRCRCHCC = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COHIHRCHCICCROICOHHCCICCORICOI;
    public static final CORCRIRHROCICICHRHCIRCIHRHCIIO RCCHRORCOCHOHRHHRIHIOOIIHRRIIC = OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRHIOOCRHIRHCRRIHRIOIOIOCHCOHC;
    public static final CORCRIRHROCICICHRHCIRCIHRHCIIO IRCCRROIIOROORIICCIHCIOIHCORIO = HRIIORRRCCIIHRRIOHOHHIHROCIOHI.IHRIHRRHCCRIHHCIIICCRORCHRCCRH;
    public static final CORCRIRHROCICICHRHCIRCIHRHCIIO HHRCCICCRCRIHIHRICHORHRCOOCCCO = CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOIRHRICRRIHIHICRRCROIHRCOOIIH;
    public static final CORCRIRHROCICICHRHCIRCIHRHCIIO IOHOHCHHROCOHRHIHOCIRIHOIOIORI = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HIHOROHCRIRCIRHHIIIHRCRCCOIICH;
    public static final CORCRIRHROCICICHRHCIRCIHRHCIIO OCOIOIROCRCIOHHIIRHCRRHIHCOIOO = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OCHIRCCHCHROHHHRICRIHCHHICOCHC;
    public static final CORCRIRHROCICICHRHCIRCIHRHCIIO HIHHIICRCRCHHOOIHCCIICHHCHRIRH = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RIHOICRRHCROIOHIOROCOORHHORHIO;

    public ORRHOCCIOCCOHRHRRCRHRCROROCIOI() {
        super();
    }

    static {
    }

    public static class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
    extends ICOIIRIRRICCHHCCHRIHCHIROCOOHO {
        private static final long IIROHHOHIHIOROIHRRHCCHIRIORHIC = 2L;
        public static final CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC RIHOICRRHCROIOHIOROCOORHHORHIO = new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC();

        public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC() {
            super();
        }

        @Override
        public String ORRCCRORCHRCHICCIIHRHHIHIOIIRR(String string) {
            return this.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(string, '.');
        }

        static {
        }
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends ICOIIRIRRICCHHCCHRIHCHIROCOOHO {
        private static final long OHOHCORRHRHIRIHICCRRHRHOOIRHIO = 2L;
        public static final CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OCHIRCCHCHROHHHRICRIHCHHICOCHC = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC();

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
            super();
        }

        @Override
        public String ORRCCRORCHRCHICCIIHRHHIHIOIIRR(String string) {
            return this.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(string, '-');
        }

        static {
        }
    }

    public static class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
    extends ICOIIRIRRICCHHCCHRIHCHIROCOOHO {
        private static final long HRCCIRCOCCOIOHHHCOHIRCCHOOHCCI = 2L;
        public static final CRRRHIIOROHIIOHRHHHRHOHIHCROHC HIHOROHCRIRCIRHHIIIHRCRCCOIICH = new CRRRHIIOROHIIOHRHHHRHOHIHCROHC();

        public CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
            super();
        }

        @Override
        public String ORRCCRORCHRCHICCIIHRHHIHIOIIRR(String string) {
            if (string == null || string.isEmpty()) {
                return string;
            }
            return string.toLowerCase();
        }

        static {
        }
    }

    public static class OOOIOHCCCRHHIIRHHIORRIOIRORICO
    extends ICOIIRIRRICCHHCCHRIHCHIROCOOHO {
        private static final long HHRRCCIIICOHOIICCHIROOCIROHCCR = 2L;
        public static final OOOIOHCCCRHHIIRHHIORRIOIRORICO CRHIOOCRHIRHCRRIHRIOIOIOCHCOHC = new OOOIOHCCCRHHIIRHHIORRIOIRORICO();

        public OOOIOHCCCRHHIIRHHIORRIOIRORICO() {
            super();
        }

        @Override
        public String ORRCCRORCHRCHICCIIHRHHIHIOIIRR(String string) {
            char c;
            if (string == null || string.isEmpty()) {
                return string;
            }
            char c2 = string.charAt(0);
            if (c2 == (c = Character.toUpperCase(c2))) {
                return string;
            }
            StringBuilder stringBuilder = new StringBuilder(string);
            stringBuilder.setCharAt(0, c);
            return stringBuilder.toString();
        }

        static {
        }
    }

    public static class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
    extends ICOIIRIRRICCHHCCHRIHCHIROCOOHO {
        private static final long HHHIHCOHHOCHIIRCHORORIOCOOHCRR = 2L;
        public static final OOCOIOIHCHOOHHROIHHRIRHIOCCOHO COHIHRCHCICCROICOHHCCICCORICOI = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO();

        public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
            super();
        }

        @Override
        public String ORRCCRORCHRCHICCIIHRHHIHIOIIRR(String string) {
            return string;
        }

        static {
        }
    }

    public static class CRIHCRIRROOHHOHCCHOCIICHHIRRHR
    extends HRIIORRRCCIIHRRIOHOHHIHROCIOHI {
        private static final long HHRHCROROHIOIHOHOHIORICICCHIRC = 2L;
        public static final CRIHCRIRROOHHOHCCHOCIICHHIRRHR OOIRHRICRRIHIHICRRCROIHRCOOIIH = new CRIHCRIRROOHHOHCCHOCIICHHIRRHR();

        public CRIHCRIRROOHHOHCCHOCIICHHIRRHR() {
            super();
        }

        @Override
        public String ORRCCRORCHRCHICCIIHRHHIHIOIIRR(String string) {
            String string2 = super.ORRCCRORCHRCHICCIIHRHHIHIOIIRR(string);
            if (string2 == null) {
                return null;
            }
            return string2.toUpperCase();
        }

        static {
        }
    }

    public static class HRIIORRRCCIIHRRIOHOHHIHROCIOHI
    extends ICOIIRIRRICCHHCCHRIHCHIROCOOHO {
        private static final long HHHRIHOHIRIOROROCIICCHCRIORCOI = 2L;
        public static final HRIIORRRCCIIHRRIOHOHHIHROCIOHI IHRIHRRHCCRIHHCIIICCRORCHRCCRH = new HRIIORRRCCIIHRRIOHOHHIHROCIOHI();

        public HRIIORRRCCIIHRRIOHOHHIHROCIOHI() {
            super();
        }

        @Override
        public String ORRCCRORCHRCHICCIIHRHHIHIOIIRR(String string) {
            if (string == null) {
                return string;
            }
            int n = string.length();
            StringBuilder stringBuilder = new StringBuilder(n * 2);
            int n2 = 0;
            boolean bl = false;
            for (int i = 0; i < n; ++i) {
                char c = string.charAt(i);
                if (i <= 0 && c == '_') continue;
                if (Character.isUpperCase(c)) {
                    if (!bl && n2 > 0 && stringBuilder.charAt(n2 - 1) != '_') {
                        stringBuilder.append('_');
                        ++n2;
                    }
                    c = Character.toLowerCase(c);
                    bl = true;
                } else {
                    bl = false;
                }
                stringBuilder.append(c);
                ++n2;
            }
            return n2 > 0 ? stringBuilder.toString() : string;
        }

        static {
        }
    }

    public static abstract class ICOIIRIRRICCHHCCHRIHCHIROCOOHO
    extends CORCRIRHROCICICHRHCIRCIHRHCIIO {
        private static final long ROROOCCHCHHIRIIOOIIRRCOCCIOOII = 2L;

        public ICOIIRIRRICCHHCCHRIHCHIROCOOHO() {
            super();
        }

        @Override
        public String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CRHICOOOCRHRIIHHOHHCRHICHIHROC<?> cRHICOOOCRHRIIHHOHHCRHICHIHROC, com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR, String string) {
            return this.ORRCCRORCHRCHICCIIHRHHIHIOIIRR(string);
        }

        @Override
        public String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CRHICOOOCRHRIIHHOHHCRHICHIHROC<?> cRHICOOOCRHRIIHHOHHCRHICHIHROC, OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, String string) {
            return this.ORRCCRORCHRCHICCIIHRHHIHIOIIRR(string);
        }

        @Override
        public String OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(CRHICOOOCRHRIIHHOHHCRHICHIHROC<?> cRHICOOOCRHRIIHHOHHCRHICHIHROC, OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, String string) {
            return this.ORRCCRORCHRCHICCIIHRHHIHIOIIRR(string);
        }

        @Override
        public String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CRHICOOOCRHRIIHHOHHCRHICHIHROC<?> cRHICOOOCRHRIIHHOHHCRHICHIHROC, ROHRORIOICHORHHHCRCIIRRHCCCOIR rOHRORIOICHORHHHCRCIIRRHCCCOIR, String string) {
            return this.ORRCCRORCHRCHICCIIHRHHIHIOIIRR(string);
        }

        public abstract String ORRCCRORCHRCHICCIIHRHHIHIOIIRR(String var1);

        protected String CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(String string, char c) {
            if (string == null || string.isEmpty()) {
                return string;
            }
            int n = string.length();
            StringBuilder stringBuilder = new StringBuilder(n + (n >> 1));
            int n2 = 0;
            for (int i = 0; i < n; ++i) {
                char c2 = string.charAt(i);
                char c3 = Character.toLowerCase(c2);
                if (c3 == c2) {
                    if (n2 > 1) {
                        stringBuilder.insert(stringBuilder.length() - 1, c);
                    }
                    n2 = 0;
                } else {
                    if (n2 == 0 && i > 0) {
                        stringBuilder.append(c);
                    }
                    ++n2;
                }
                stringBuilder.append(c3);
            }
            return stringBuilder.toString();
        }
    }
}

