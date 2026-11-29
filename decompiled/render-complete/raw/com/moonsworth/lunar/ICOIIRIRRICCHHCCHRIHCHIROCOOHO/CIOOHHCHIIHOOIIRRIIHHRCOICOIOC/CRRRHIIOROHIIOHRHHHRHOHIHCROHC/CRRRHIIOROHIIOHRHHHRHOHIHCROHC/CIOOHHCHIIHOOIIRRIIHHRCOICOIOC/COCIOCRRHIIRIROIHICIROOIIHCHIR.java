/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.RHRIIIOICIOOICOHOIHHIIRORHORIR;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRHHIHCRCCIORIOOIIHROOIIRHIOHH;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHRIIIOICIOOICOHOIHHIIRORHORIR.OHICCRROROHOORIOHHOIHIHHIRCOHC;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ROHRORIOICHORHHHCRCIIRRHCCCOIR;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

public abstract class COCIOCRRHIIRIROIHICIROOIIHCHIR {
    private static final int COHHIICCRHHOHOOHOIICIOORHIIHIC = 1;
    private static final int IRIRHIRCRIORHCOROIHORRRHOICRCC = 2;
    private static final int ICHCRICICIIRROOCHOHOHCCOOHIOII = 3;
    private static final int CIRIRHCOOICOHORHOHICRHCRIOHHII = 4;
    private static final int ROROIICHRIRHHOHOHCCCCCOIHICCOH = 5;
    private static final int RIROIIOOHRCRHOHCHORHCIOROIIOIR = 6;
    private static final int HHHCCCOCOCOROCCIHIORRIOHIHOHCC = 7;
    private static final int IOORHHCCICRHRIRRCHHCOOROHHRICO = 8;
    private static final int HICHHIHOHOIHCRICORIRCHOHIOCHOH = 9;
    private static final int OIORCOCCRCRRICRHICCOIHIRHIIOIO = 10;
    public static final int HOCRRHICOCHHCICRCOROIOOIRRCCHC = 11;
    private static final String ORIIOIHCHHIOIORIHRIHOOOCOIIORI = "java.util.Collections$";
    private static final String HHOIOCRHOCOHORCIIOCIHIHRHRCHOC = "java.util.Arrays$";
    private static final String ORIHHCCIHORCOCCOHORRHOCHRRORCO = "java.util.ImmutableCollections$";

    public COCIOCRRHIIRIROIHICIROOIIHCHIR() {
        super();
    }

    public static ROHRORIOICHORHHHCRCIIRRHCCCOIR<?> HRIIORRRCCIIHRRIOHOHHIHROCIOHI(CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR, HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH) {
        String string = hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.ICROHCCRRIOROOIIRIICRRIOOHOHOR().getName();
        if (!string.startsWith("java.util.")) {
            return null;
        }
        String string2 = COCIOCRRHIIRIROIHICIROOIIHCHIR.HOHRIHCCHICIHHHIIHOIHOHHIHRRRH(string);
        if (string2 != null) {
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = null;
            String string3 = COCIOCRRHIIRIROIHICIROOIIHCHIR.RIOHOIRRRCCHRIOOHOOCORHIHCHRCC(string2);
            if (string3 != null) {
                if (string3.endsWith("Set")) {
                    cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(4, hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, Set.class);
                } else if (string3.endsWith("List")) {
                    cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(5, hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, List.class);
                }
            } else {
                string3 = COCIOCRRHIIRIROIHICIROOIIHCHIR.OHROHHCOOOHRHHOHIRIRCHHHHHHHHH(string2);
                if (string3 != null) {
                    if (string3.endsWith("Set")) {
                        cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(1, hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, Set.class);
                    } else if (string3.endsWith("List")) {
                        cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(2, hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, List.class);
                    }
                } else {
                    string3 = COCIOCRRHIIRIROIHICIROOIIHCHIR.CROOOHHHOOHCIROIICHIHHORRICIOC(string2);
                    if (string3 != null) {
                        if (string3.endsWith("Set")) {
                            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(7, hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, Set.class);
                        } else if (string3.endsWith("List")) {
                            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(9, hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, List.class);
                        } else if (string3.endsWith("Collection")) {
                            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(8, hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, Collection.class);
                        }
                    }
                }
            }
            return cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == null ? null : new HRHHIHCRCCIORIOOIIHROOIIRHIOHH<Object>(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        }
        string2 = COCIOCRRHIIRIROIHICIROOIIHCHIR.IOIIOOORHIIOIRCRIHRRRCCORCOCHR(string);
        if (string2 != null) {
            if (string2.contains("List")) {
                return new HRHHIHCRCCIORIOOIIHROOIIRHIOHH<Object>(COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(11, hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, List.class));
            }
            return null;
        }
        string2 = COCIOCRRHIIRIROIHICIROOIIHCHIR.IHCHICCOIOOCRIHIHCCHIICCRCORCI(string);
        if (string2 != null) {
            if (string2.contains("List")) {
                return new HRHHIHCRCCIORIOOIIHROOIIRHIOHH<Object>(COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(11, hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, List.class));
            }
            if (string2.contains("Set")) {
                return new HRHHIHCRCCIORIOOIIHROOIIRHIOHH<Object>(COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(4, hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, Set.class));
            }
            return null;
        }
        return null;
    }

    public static ROHRORIOICHORHHHCRCIIRRHCCCOIR<?> OOOIOHCCCRHHIIRHHIORRIOIRORICO(CRIHCRIRROOHHOHCCHOCIICHHIRRHR cRIHCRIRROOHHOHCCHOCIICHHIRRHR, HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH) {
        String string = hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.ICROHCCRRIOROOIIRIICRRIOOHOHOR().getName();
        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = null;
        String string2 = COCIOCRRHIIRIROIHICIROOIIHCHIR.HOHRIHCCHICIHHHIIHOIHOHHIHRRRH(string);
        if (string2 != null) {
            String string3 = COCIOCRRHIIRIROIHICIROOIIHCHIR.RIOHOIRRRCCHRIOOHOOCORHIHCHRCC(string2);
            if (string3 != null) {
                if (string3.contains("Map")) {
                    cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(6, hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, Map.class);
                }
            } else {
                string3 = COCIOCRRHIIRIROIHICIROOIIHCHIR.OHROHHCOOOHRHHOHIRIRCHHHHHHHHH(string2);
                if (string3 != null) {
                    if (string3.contains("Map")) {
                        cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(3, hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, Map.class);
                    }
                } else {
                    string3 = COCIOCRRHIIRIROIHICIROOIIHCHIR.CROOOHHHOOHCIROIICHIHHORRICIOC(string2);
                    if (string3 != null && string3.contains("Map")) {
                        cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(10, hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, Map.class);
                    }
                }
            }
        } else {
            string2 = COCIOCRRHIIRIROIHICIROOIIHCHIR.IHCHICCOIOOCRIHIHCCHIICCRCORCI(string);
            if (string2 != null && string2.contains("Map")) {
                cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(6, hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, Map.class);
            }
        }
        return cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == null ? null : new HRHHIHCRCCIORIOOIIHROOIIRHIOHH(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
    }

    static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n, HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, Class<?> clazz) {
        return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(n, hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC(clazz));
    }

    private static String IOIIOOORHIIOIRCRIHRRRCCORCOCHR(String string) {
        if (string.startsWith("java.util.Arrays$")) {
            return string.substring("java.util.Arrays$".length());
        }
        return null;
    }

    private static String HOHRIHCCHICIHHHIIHOIHOHHIHRRRH(String string) {
        if (string.startsWith("java.util.Collections$")) {
            return string.substring("java.util.Collections$".length());
        }
        return null;
    }

    private static String IHCHICCOIOOCRIHIHCCHIICCRCORCI(String string) {
        if (string.startsWith("java.util.ImmutableCollections$")) {
            return string.substring("java.util.ImmutableCollections$".length());
        }
        return null;
    }

    private static String OHROHHCOOOHRHHOHIRIRCHHHHHHHHH(String string) {
        return string.startsWith("Singleton") ? string.substring(9) : null;
    }

    private static String CROOOHHHOOHCIROIICHIHHORRICIOC(String string) {
        return string.startsWith("Synchronized") ? string.substring(12) : null;
    }

    private static String RIOHOIRRRCCHRIOOHOOCORHIHCHRCC(String string) {
        return string.startsWith("Unmodifiable") ? string.substring(12) : null;
    }

    private static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    implements OHICCRROROHOORIOHHOIHIHHIRCOHC<Object, Object> {
        private final HCOOHOOCIIIHOICIOCHCOCCOIIIIIH HRIIICCOOHOHORCCRHOCRCOCRIOCCI;
        private final int CHOCOCORHHCHIRHHRHORIOROIIICIR;

        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n, HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH) {
            super();
            this.HRIIICCOOHOHORCCRHOCRCOCRIOCCI = hCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
            this.CHOCOCORHHCHIRHHRHORIOROIIICIR = n;
        }

        @Override
        public Object convert(Object object) {
            if (object == null) {
                return null;
            }
            switch (this.CHOCOCORHHCHIRHHRHORIOROIIICIR) {
                case 1: {
                    Set set = (Set)object;
                    this.IRORIHCOOIIIHOOIRHIORCHRRIRIIO(set.size());
                    return Collections.singleton(set.iterator().next());
                }
                case 2: {
                    List list = (List)object;
                    this.IRORIHCOOIIIHOOIRHIORCHRRIRIIO(list.size());
                    return Collections.singletonList(list.get(0));
                }
                case 3: {
                    Map map = (Map)object;
                    this.IRORIHCOOIIIHOOIRHIORCHRRIRIIO(map.size());
                    Map.Entry entry = map.entrySet().iterator().next();
                    return Collections.singletonMap(entry.getKey(), entry.getValue());
                }
                case 4: {
                    return Collections.unmodifiableSet((Set)object);
                }
                case 5: {
                    return Collections.unmodifiableList((List)object);
                }
                case 6: {
                    return Collections.unmodifiableMap((Map)object);
                }
                case 7: {
                    return Collections.synchronizedSet((Set)object);
                }
                case 9: {
                    return Collections.synchronizedList((List)object);
                }
                case 8: {
                    return Collections.synchronizedCollection((Collection)object);
                }
                case 10: {
                    return Collections.synchronizedMap((Map)object);
                }
            }
            return object;
        }

        @Override
        public HCOOHOOCIIIHOICIOCHCOCCOIIIIIH ICOIIRIRRICCHHCCHRIHCHIROCOOHO(RHRIIIOICIOOICOHOIHHIIRORHORIR rHRIIIOICIOOICOHOIHHIIRORHORIR) {
            return this.HRIIICCOOHOHORCCRHOCRCOCRIOCCI;
        }

        @Override
        public HCOOHOOCIIIHOICIOCHCOCCOIIIIIH HRIIORRRCCIIHRRIOHOHHIHROCIOHI(RHRIIIOICIOOICOHOIHHIIRORHORIR rHRIIIOICIOOICOHOIHHIIRORHORIR) {
            return this.HRIIICCOOHOHORCCRHOCRCOCRIOCCI;
        }

        private void IRORIHCOOIIIHOOIRHIORCHRRIRIIO(int n) {
            if (n != 1) {
                throw new IllegalArgumentException("Can not deserialize Singleton container from " + n + " entries");
            }
        }
    }
}

