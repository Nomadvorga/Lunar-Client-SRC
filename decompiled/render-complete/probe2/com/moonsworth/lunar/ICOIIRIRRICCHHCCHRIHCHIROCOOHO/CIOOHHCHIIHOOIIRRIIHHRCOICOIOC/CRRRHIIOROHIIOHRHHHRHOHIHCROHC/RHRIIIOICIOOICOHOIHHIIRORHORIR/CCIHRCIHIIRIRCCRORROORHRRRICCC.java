/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RHRIIIOICIOOICOHOIHHIIRORHORIR;

import java.io.Serializable;

public abstract class CCIHRCIHIIRIRCCRORROORHRRRICCC {
    public static final CCIHRCIHIIRIRCCRORROORHRRRICCC HORCOOOHIORHCHCCRIRCOHHRCORCRI = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO();

    protected CCIHRCIHIIRIRCCRORROORHRRRICCC() {
        super();
    }

    public static CCIHRCIHIIRIRCCRORROORHRRRICCC ORICIOIIIIIORCHCICCRHRORRRCCHR(final String string, final String string2) {
        boolean bl;
        boolean bl2 = string != null && !string.isEmpty();
        boolean bl3 = bl = string2 != null && !string2.isEmpty();
        if (bl2) {
            if (bl) {
                return new CCIHRCIHIIRIRCCRORROORHRRRICCC(){

                    @Override
                    public String RIIIHHCRHORCIHORROOOHOHIRORHRI(String string3) {
                        return string + string3 + string2;
                    }

                    @Override
                    public String CROIHICOCCHHCHCHHHCHCIOORCHCOR(String string3) {
                        String string22;
                        if (string3.startsWith(string) && (string22 = string3.substring(string.length())).endsWith(string2)) {
                            return string22.substring(0, string22.length() - string2.length());
                        }
                        return null;
                    }

                    public String toString() {
                        return "[PreAndSuffixTransformer('" + string + "','" + string2 + "')]";
                    }
                };
            }
            return new CCIHRCIHIIRIRCCRORROORHRRRICCC(){

                @Override
                public String RIIIHHCRHORCIHORROOOHOHIRORHRI(String string2) {
                    return string + string2;
                }

                @Override
                public String CROIHICOCCHHCHCHHHCHCIOORCHCOR(String string2) {
                    if (string2.startsWith(string)) {
                        return string2.substring(string.length());
                    }
                    return null;
                }

                public String toString() {
                    return "[PrefixTransformer('" + string + "')]";
                }
            };
        }
        if (bl) {
            return new CCIHRCIHIIRIRCCRORROORHRRRICCC(){

                @Override
                public String RIIIHHCRHORCIHORROOOHOHIRORHRI(String string) {
                    return string + string2;
                }

                @Override
                public String CROIHICOCCHHCHCHHHCHCIOORCHCOR(String string) {
                    if (string.endsWith(string2)) {
                        return string.substring(0, string.length() - string2.length());
                    }
                    return null;
                }

                public String toString() {
                    return "[SuffixTransformer('" + string2 + "')]";
                }
            };
        }
        return HORCOOOHIORHCHCCRIRCOHHRCORCRI;
    }

    public static CCIHRCIHIIRIRCCRORROORHRRRICCC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CCIHRCIHIIRIRCCRORROORHRRRICCC cCIHRCIHIIRIRCCRORROORHRRRICCC, CCIHRCIHIIRIRCCRORROORHRRRICCC cCIHRCIHIIRIRCCRORROORHRRRICCC2) {
        return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cCIHRCIHIIRIRCCRORROORHRRRICCC, cCIHRCIHIIRIRCCRORROORHRRRICCC2);
    }

    public abstract String RIIIHHCRHORCIHORROOOHOHIRORHRI(String var1);

    public abstract String CROIHICOCCHHCHCHHHCHCIOORCHCOR(String var1);

    static {
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends CCIHRCIHIIRIRCCRORROORHRRRICCC
    implements Serializable {
        private static final long OCOOHOCCICIOOHHCRICIHICRIHOOOO = 1L;
        protected final CCIHRCIHIIRIRCCRORROORHRRRICCC CHIICCHRHCCHHOHICIOCHOICOCHOIO;
        protected final CCIHRCIHIIRIRCCRORROORHRRRICCC IIRIRHIIOOICROHCHRICOIRRRHOHCC;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CCIHRCIHIIRIRCCRORROORHRRRICCC cCIHRCIHIIRIRCCRORROORHRRRICCC, CCIHRCIHIIRIRCCRORROORHRRRICCC cCIHRCIHIIRIRCCRORROORHRRRICCC2) {
            super();
            this.CHIICCHRHCCHHOHICIOCHOICOCHOIO = cCIHRCIHIIRIRCCRORROORHRRRICCC;
            this.IIRIRHIIOOICROHCHRICOIRRRHOHCC = cCIHRCIHIIRIRCCRORROORHRRRICCC2;
        }

        @Override
        public String RIIIHHCRHORCIHORROOOHOHIRORHRI(String string) {
            return this.CHIICCHRHCCHHOHICIOCHOICOCHOIO.RIIIHHCRHORCIHORROOOHOHIRORHRI(this.IIRIRHIIOOICROHCHRICOIRRRHOHCC.RIIIHHCRHORCIHORROOOHOHIRORHRI(string));
        }

        @Override
        public String CROIHICOCCHHCHCHHHCHCIOORCHCOR(String string) {
            if ((string = this.CHIICCHRHCCHHOHICIOCHOICOCHOIO.CROIHICOCCHHCHCHHHCHCIOORCHCOR(string)) != null) {
                string = this.IIRIRHIIOOICROHCHRICOIRRRHOHCC.CROIHICOCCHHCHCHHHCHCIOORCHCOR(string);
            }
            return string;
        }

        public String toString() {
            return "[ChainedTransformer(" + this.CHIICCHRHCCHHOHICIOCHOICOCHOIO + ", " + this.IIRIRHIIOOICROHCHRICOIRRRHOHCC + ")]";
        }
    }

    protected static final class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
    extends CCIHRCIHIIRIRCCRORROORHRRRICCC
    implements Serializable {
        private static final long IOOHOOOHORHIRHCHOOIIIHIOHRCHRR = 1L;

        protected OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
            super();
        }

        @Override
        public String RIIIHHCRHORCIHORROOOHOHIRORHRI(String string) {
            return string;
        }

        @Override
        public String CROIHICOCCHHCHCHHHCHCIOORCHCOR(String string) {
            return string;
        }
    }
}

