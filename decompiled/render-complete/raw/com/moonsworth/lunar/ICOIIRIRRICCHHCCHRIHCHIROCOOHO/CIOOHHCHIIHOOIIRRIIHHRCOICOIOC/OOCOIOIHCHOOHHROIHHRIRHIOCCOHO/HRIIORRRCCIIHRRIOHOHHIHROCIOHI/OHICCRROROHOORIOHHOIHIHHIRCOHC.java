/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRHICOOOCRHRIIHHOHHCRHICHIHROC;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC.COIRICIRIIORIRCORHOHICHOHHHRHO;
import java.io.IOException;
import java.util.Arrays;

public final class OHICCRROROHOORIOHHOIHIHHIRCOHC {
    private static final char[] IIIIIOCCRCRORORIOIRCHORCIHORHO = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HOICHCRIORCOCICIHHOROHIOIHHCCR(true);
    private static final byte[] HOCIIHICHOICHICOOCOOHCCRHROOOH = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CCCRCHCORCIIRCRRORRCCIIRROOIRO(true);
    private static final int OICRHIIIIHICCOHHOOOHCRCCCRCHHI = 55296;
    private static final int HHIRHRCIRCCIHIHIOCOCCRIOCRCCOO = 56319;
    private static final int OCCRHCOOIHOCORICIHORHOOHRCIHCI = 56320;
    private static final int CCCHHCOCIOOCICIOCCHIOICRRRIORH = 57343;
    static final int OROIRCIRCHIICOCOOCRICRIIRCICRI = 16;
    static final int CRRHIRICOHIRRHHOCCRRHHCIIHCOHI = 32000;
    static final int CRCOCCCRRHOHHIOCRCICRHCIIORROR = 24;
    static final int HHCIIOCHRRHIOCCIIHHRHIHICOOHCO = 32000;
    private static final OHICCRROROHOORIOHHOIHIHHIRCOHC IORRCOCHHOHOHHIICCCRIHRCHHRIHO = new OHICCRROROHOORIOHHOIHIHHIRCOHC();

    public OHICCRROROHOORIOHHOIHIHHIRCOHC() {
        super();
    }

    public static OHICCRROROHOORIOHHOIHIHHIRCOHC IHCHCOIHRIOCOCIHHIIIRIRIRORROR() {
        return IORRCOCHHOHOHHIICCCRIHRCHHRIHO;
    }

    public char[] CIICOCIIOOCOICHOIIOCIRCHHOOORH(String string) {
        int n = string.length();
        char[] cArray = new char[OHICCRROROHOORIOHHOIHIHHIRCOHC.RCIIICIRCCIHCHCHROCORHRIOHIRCC(n)];
        int[] nArray = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RCORCIOOOCRICOCCHRICIRIRIOOICC();
        int n2 = nArray.length;
        int n3 = 0;
        COIRICIRIIORIRCORHOHICHOHHHRHO cOIRICIRIIORIRCORHOHICHOHHHRHO = null;
        int n4 = 0;
        char[] cArray2 = null;
        block6: while (n3 < n) {
            int n5;
            int n6;
            char c;
            while ((c = string.charAt(n3)) >= n2 || nArray[c] == 0) {
                if (n4 >= cArray.length) {
                    if (cOIRICIRIIORIRCORHOHICHOHHHRHO == null) {
                        cOIRICIRIIORIRCORHOHICHOHHHRHO = COIRICIRIIORIRCORHOHICHOHHHRHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(cArray);
                    }
                    try {
                        cArray = cOIRICIRIIORIRCORHOHICHOHHHRHO.OOCHCIHRIHRRHHOICORROHORIOOICR();
                    }
                    catch (IOException iOException) {
                        throw new IllegalStateException(iOException);
                    }
                    n4 = 0;
                }
                cArray[n4++] = c;
                if (++n3 < n) continue;
                break block6;
            }
            if (cArray2 == null) {
                cArray2 = this.IHCOICROCHCCOHCICCRHCIORCOCOHH();
            }
            int n7 = n6 = (n5 = nArray[c = string.charAt(n3++)]) < 0 ? this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(c, cArray2) : this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(n5, cArray2);
            if (n4 + n6 > cArray.length) {
                int n8 = cArray.length - n4;
                if (n8 > 0) {
                    System.arraycopy(cArray2, 0, cArray, n4, n8);
                }
                if (cOIRICIRIIORIRCORHOHICHOHHHRHO == null) {
                    cOIRICIRIIORIRCORHOHICHOHHHRHO = COIRICIRIIORIRCORHOHICHOHHHRHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(cArray);
                }
                try {
                    cArray = cOIRICIRIIORIRCORHOHICHOHHHRHO.OOCHCIHRIHRRHHOICORROHORIOOICR();
                }
                catch (IOException iOException) {
                    throw new IllegalStateException(iOException);
                }
                int n9 = n6 - n8;
                System.arraycopy(cArray2, n8, cArray, 0, n9);
                n4 = n9;
                continue;
            }
            System.arraycopy(cArray2, 0, cArray, n4, n6);
            n4 += n6;
        }
        if (cOIRICIRIIORIRCORHOHICHOHHHRHO == null) {
            return Arrays.copyOfRange(cArray, 0, n4);
        }
        cOIRICIRIIORIRCORHOHICHOHHHRHO.HCHORICOIROIIHIIOHOIIIHRHCHIRC(n4);
        try {
            return cOIRICIRIIORIRCORHOHICHOHHHRHO.CRIIRCOIIHIRIRIRHHRCICIIRORHHI();
        }
        catch (IOException iOException) {
            throw new IllegalStateException(iOException);
        }
    }

    public char[] HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(CharSequence charSequence) {
        if (charSequence instanceof String) {
            return this.CIICOCIIOOCOICHOIIOCIRCHHOOORH((String)charSequence);
        }
        COIRICIRIIORIRCORHOHICHOHHHRHO cOIRICIRIIORIRCORHOHICHOHHHRHO = null;
        int n = charSequence.length();
        char[] cArray = new char[OHICCRROROHOORIOHHOIHIHHIRCOHC.RCIIICIRCCIHCHCHROCORHRIOHIRCC(n)];
        int[] nArray = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RCORCIOOOCRICOCCHRICIRIRIOOICC();
        int n2 = nArray.length;
        int n3 = 0;
        int n4 = 0;
        char[] cArray2 = null;
        block6: while (n3 < n) {
            int n5;
            int n6;
            char c;
            while ((c = charSequence.charAt(n3)) >= n2 || nArray[c] == 0) {
                if (n4 >= cArray.length) {
                    if (cOIRICIRIIORIRCORHOHICHOHHHRHO == null) {
                        cOIRICIRIIORIRCORHOHICHOHHHRHO = COIRICIRIIORIRCORHOHICHOHHHRHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(cArray);
                    }
                    try {
                        cArray = cOIRICIRIIORIRCORHOHICHOHHHRHO.OOCHCIHRIHRRHHOICORROHORIOOICR();
                    }
                    catch (IOException iOException) {
                        throw new IllegalStateException(iOException);
                    }
                    n4 = 0;
                }
                cArray[n4++] = c;
                if (++n3 < n) continue;
                break block6;
            }
            if (cArray2 == null) {
                cArray2 = this.IHCOICROCHCCOHCICCRHCIORCOCOHH();
            }
            int n7 = n6 = (n5 = nArray[c = charSequence.charAt(n3++)]) < 0 ? this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(c, cArray2) : this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(n5, cArray2);
            if (n4 + n6 > cArray.length) {
                int n8 = cArray.length - n4;
                if (n8 > 0) {
                    System.arraycopy(cArray2, 0, cArray, n4, n8);
                }
                if (cOIRICIRIIORIRCORHOHICHOHHHRHO == null) {
                    cOIRICIRIIORIRCORHOHICHOHHHRHO = COIRICIRIIORIRCORHOHICHOHHHRHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(cArray);
                }
                try {
                    cArray = cOIRICIRIIORIRCORHOHICHOHHHRHO.OOCHCIHRIHRRHHOICORROHORIOOICR();
                }
                catch (IOException iOException) {
                    throw new IllegalStateException(iOException);
                }
                int n9 = n6 - n8;
                System.arraycopy(cArray2, n8, cArray, 0, n9);
                n4 = n9;
                continue;
            }
            System.arraycopy(cArray2, 0, cArray, n4, n6);
            n4 += n6;
        }
        if (cOIRICIRIIORIRCORHOHICHOHHHRHO == null) {
            return Arrays.copyOfRange(cArray, 0, n4);
        }
        cOIRICIRIIORIRCORHOHICHOHHHRHO.HCHORICOIROIIHIIOHOIIIHRHCHIRC(n4);
        try {
            return cOIRICIRIIORIRCORHOHICHOHHHRHO.CRIIRCOIIHIRIRIRHHRCICIIRORHHI();
        }
        catch (IOException iOException) {
            throw new IllegalStateException(iOException);
        }
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CharSequence charSequence, StringBuilder stringBuilder) {
        int[] nArray = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RCORCIOOOCRICOCCHRICIRIRIOOICC();
        int n = nArray.length;
        int n2 = 0;
        int n3 = charSequence.length();
        char[] cArray = null;
        block0: while (n2 < n3) {
            int n4;
            char c;
            while ((c = charSequence.charAt(n2)) >= n || nArray[c] == 0) {
                stringBuilder.append(c);
                if (++n2 < n3) continue;
                break block0;
            }
            if (cArray == null) {
                cArray = this.IHCOICROCHCCOHCICCRHCIORCOCOHH();
            }
            int n5 = (n4 = nArray[c = charSequence.charAt(n2++)]) < 0 ? this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(c, cArray) : this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(n4, cArray);
            stringBuilder.append(cArray, 0, n5);
        }
    }

    public byte[] OROCROHOORHHOCORHHHICOCRORHHHH(String string) {
        int n = 0;
        int n2 = string.length();
        int n3 = 0;
        byte[] byArray = new byte[OHICCRROROHOORIOHHOIHIHHIRCOHC.HCICORIRRHCCIRIIIRCCIHCHIHORRI(n2)];
        com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = null;
        block0: while (n < n2) {
            int n4;
            int[] nArray = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RCORCIOOOCRICOCCHRICIRIRIOOICC();
            while ((n4 = string.charAt(n)) <= 127 && nArray[n4] == 0) {
                if (n3 >= byArray.length) {
                    if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC == null) {
                        cRRRHIIOROHIIOHRHHHRHOHIHCROHC = com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CCIHRCIHIIRIRCCRORROORHRRRICCC(byArray, n3);
                    }
                    byArray = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICCIOHIRCCHRHRHOCOROHOIIIICHOI();
                    n3 = 0;
                }
                byArray[n3++] = (byte)n4;
                if (++n < n2) continue;
                break block0;
            }
            if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC == null) {
                cRRRHIIOROHIIOHRHHHRHOHIHCROHC = com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CCIHRCIHIIRIRCCRORROORHRRRICCC(byArray, n3);
            }
            if (n3 >= byArray.length) {
                byArray = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICCIOHIRCCHRHRHOCOROHOIIIICHOI();
                n3 = 0;
            }
            if ((n4 = string.charAt(n++)) <= 127) {
                int n5 = nArray[n4];
                n3 = this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(n4, n5, cRRRHIIOROHIIOHRHHHRHOHIHCROHC, n3);
                byArray = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.OHIIRHHOOOHIOIOOHHHIRICCHCORRO();
                continue;
            }
            if (n4 <= 2047) {
                byArray[n3++] = (byte)(0xC0 | n4 >> 6);
                n4 = 0x80 | n4 & 0x3F;
            } else if (n4 < 55296 || n4 > 57343) {
                byArray[n3++] = (byte)(0xE0 | n4 >> 12);
                if (n3 >= byArray.length) {
                    byArray = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICCIOHIRCCHRHRHOCOROHOIIIICHOI();
                    n3 = 0;
                }
                byArray[n3++] = (byte)(0x80 | n4 >> 6 & 0x3F);
                n4 = 0x80 | n4 & 0x3F;
            } else {
                if (n4 > 56319) {
                    OHICCRROROHOORIOHHOIHIHHIRCOHC.OIHOIROHIHIHOCIROHCOICIRCOIRCC(n4);
                }
                if (n >= n2) {
                    OHICCRROROHOORIOHHOIHIHHIRCOHC.OIHOIROHIHIHOCIROHCOICIRCOIRCC(n4);
                }
                if ((n4 = OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOCIOHIRRRHHHIHCOHRCOIHHCOHHC(n4, string.charAt(n++))) > 0x10FFFF) {
                    OHICCRROROHOORIOHHOIHIHHIRCOHC.OIHOIROHIHIHOCIROHCOICIRCOIRCC(n4);
                }
                byArray[n3++] = (byte)(0xF0 | n4 >> 18);
                if (n3 >= byArray.length) {
                    byArray = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICCIOHIRCCHRHRHOCOROHOIIIICHOI();
                    n3 = 0;
                }
                byArray[n3++] = (byte)(0x80 | n4 >> 12 & 0x3F);
                if (n3 >= byArray.length) {
                    byArray = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICCIOHIRCCHRHRHOCOROHOIIIICHOI();
                    n3 = 0;
                }
                byArray[n3++] = (byte)(0x80 | n4 >> 6 & 0x3F);
                n4 = 0x80 | n4 & 0x3F;
            }
            if (n3 >= byArray.length) {
                byArray = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICCIOHIRCCHRHRHOCOROHOIIIICHOI();
                n3 = 0;
            }
            byArray[n3++] = (byte)n4;
        }
        if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC == null) {
            return Arrays.copyOfRange(byArray, 0, n3);
        }
        return cRRRHIIOROHIIOHRHHHRHOHIHCROHC.IHOHIRCCRCOCOICCOIIORRHIHRROOR(n3);
    }

    public byte[] RHCIRHCCHCRHIRIOHOCRIROOCOICOI(String string) {
        int n = 0;
        int n2 = string.length();
        int n3 = 0;
        byte[] byArray = new byte[OHICCRROROHOORIOHHOIHIHHIRCOHC.HCICORIRRHCCIRIIIRCCIHCHIHORRI(n2)];
        int n4 = byArray.length;
        com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = null;
        block0: while (n < n2) {
            int n5 = string.charAt(n++);
            while (n5 <= 127) {
                if (n3 >= n4) {
                    if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC == null) {
                        cRRRHIIOROHIIOHRHHHRHOHIHCROHC = com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CCIHRCIHIIRIRCCRORROORHRRRICCC(byArray, n3);
                    }
                    byArray = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICCIOHIRCCHRHRHOCOROHOIIIICHOI();
                    n4 = byArray.length;
                    n3 = 0;
                }
                byArray[n3++] = (byte)n5;
                if (n >= n2) break block0;
                n5 = string.charAt(n++);
            }
            if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC == null) {
                cRRRHIIOROHIIOHRHHHRHOHIHCROHC = com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CCIHRCIHIIRIRCCRORROORHRRRICCC(byArray, n3);
            }
            if (n3 >= n4) {
                byArray = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICCIOHIRCCHRHRHOCOROHOIIIICHOI();
                n4 = byArray.length;
                n3 = 0;
            }
            if (n5 < 2048) {
                byArray[n3++] = (byte)(0xC0 | n5 >> 6);
            } else if (n5 < 55296 || n5 > 57343) {
                byArray[n3++] = (byte)(0xE0 | n5 >> 12);
                if (n3 >= n4) {
                    byArray = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICCIOHIRCCHRHRHOCOROHOIIIICHOI();
                    n4 = byArray.length;
                    n3 = 0;
                }
                byArray[n3++] = (byte)(0x80 | n5 >> 6 & 0x3F);
            } else {
                if (n5 > 56319) {
                    OHICCRROROHOORIOHHOIHIHHIRCOHC.OIHOIROHIHIHOCIROHCOICIRCOIRCC(n5);
                }
                if (n >= n2) {
                    OHICCRROROHOORIOHHOIHIHHIRCOHC.OIHOIROHIHIHOCIROHCOICIRCOIRCC(n5);
                }
                if ((n5 = OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOCIOHIRRRHHHIHCOHRCOIHHCOHHC(n5, string.charAt(n++))) > 0x10FFFF) {
                    OHICCRROROHOORIOHHOIHIHHIRCOHC.OIHOIROHIHIHOCIROHCOICIRCOIRCC(n5);
                }
                byArray[n3++] = (byte)(0xF0 | n5 >> 18);
                if (n3 >= n4) {
                    byArray = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICCIOHIRCCHRHRHOCOROHOIIIICHOI();
                    n4 = byArray.length;
                    n3 = 0;
                }
                byArray[n3++] = (byte)(0x80 | n5 >> 12 & 0x3F);
                if (n3 >= n4) {
                    byArray = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICCIOHIRCCHRHRHOCOROHOIIIICHOI();
                    n4 = byArray.length;
                    n3 = 0;
                }
                byArray[n3++] = (byte)(0x80 | n5 >> 6 & 0x3F);
            }
            if (n3 >= n4) {
                byArray = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICCIOHIRCCHRHRHOCOROHOIIIICHOI();
                n4 = byArray.length;
                n3 = 0;
            }
            byArray[n3++] = (byte)(0x80 | n5 & 0x3F);
        }
        if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC == null) {
            return Arrays.copyOfRange(byArray, 0, n3);
        }
        return cRRRHIIOROHIIOHRHHHRHOHIHCROHC.IHOHIRCCRCOCOICCOIIORRHIHRROOR(n3);
    }

    public byte[] ROHRORIOICHORHHHCRCIIRRHCCCOIR(CharSequence charSequence) {
        int n = 0;
        int n2 = charSequence.length();
        int n3 = 0;
        byte[] byArray = new byte[OHICCRROROHOORIOHHOIHIHHIRCOHC.HCICORIRRHCCIRIIIRCCIHCHIHORRI(n2)];
        int n4 = byArray.length;
        com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = null;
        block0: while (n < n2) {
            int n5 = charSequence.charAt(n++);
            while (n5 <= 127) {
                if (n3 >= n4) {
                    if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC == null) {
                        cRRRHIIOROHIIOHRHHHRHOHIHCROHC = com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CCIHRCIHIIRIRCCRORROORHRRRICCC(byArray, n3);
                    }
                    byArray = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICCIOHIRCCHRHRHOCOROHOIIIICHOI();
                    n4 = byArray.length;
                    n3 = 0;
                }
                byArray[n3++] = (byte)n5;
                if (n >= n2) break block0;
                n5 = charSequence.charAt(n++);
            }
            if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC == null) {
                cRRRHIIOROHIIOHRHHHRHOHIHCROHC = com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CCIHRCIHIIRIRCCRORROORHRRRICCC(byArray, n3);
            }
            if (n3 >= n4) {
                byArray = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICCIOHIRCCHRHRHOCOROHOIIIICHOI();
                n4 = byArray.length;
                n3 = 0;
            }
            if (n5 < 2048) {
                byArray[n3++] = (byte)(0xC0 | n5 >> 6);
            } else if (n5 < 55296 || n5 > 57343) {
                byArray[n3++] = (byte)(0xE0 | n5 >> 12);
                if (n3 >= n4) {
                    byArray = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICCIOHIRCCHRHRHOCOROHOIIIICHOI();
                    n4 = byArray.length;
                    n3 = 0;
                }
                byArray[n3++] = (byte)(0x80 | n5 >> 6 & 0x3F);
            } else {
                if (n5 > 56319) {
                    OHICCRROROHOORIOHHOIHIHHIRCOHC.OIHOIROHIHIHOCIROHCOICIRCOIRCC(n5);
                }
                if (n >= n2) {
                    OHICCRROROHOORIOHHOIHIHHIRCOHC.OIHOIROHIHIHOCIROHCOICIRCOIRCC(n5);
                }
                if ((n5 = OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOCIOHIRRRHHHIHCOHRCOIHHCOHHC(n5, charSequence.charAt(n++))) > 0x10FFFF) {
                    OHICCRROROHOORIOHHOIHIHHIRCOHC.OIHOIROHIHIHOCIROHCOICIRCOIRCC(n5);
                }
                byArray[n3++] = (byte)(0xF0 | n5 >> 18);
                if (n3 >= n4) {
                    byArray = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICCIOHIRCCHRHRHOCOROHOIIIICHOI();
                    n4 = byArray.length;
                    n3 = 0;
                }
                byArray[n3++] = (byte)(0x80 | n5 >> 12 & 0x3F);
                if (n3 >= n4) {
                    byArray = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICCIOHIRCCHRHRHOCOROHOIIIICHOI();
                    n4 = byArray.length;
                    n3 = 0;
                }
                byArray[n3++] = (byte)(0x80 | n5 >> 6 & 0x3F);
            }
            if (n3 >= n4) {
                byArray = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICCIOHIRCCHRHRHOCOROHOIIIICHOI();
                n4 = byArray.length;
                n3 = 0;
            }
            byArray[n3++] = (byte)(0x80 | n5 & 0x3F);
        }
        if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC == null) {
            return Arrays.copyOfRange(byArray, 0, n3);
        }
        return cRRRHIIOROHIIOHRHHHRHOHIHCROHC.IHOHIRCCRCOCOICCOIIORRHIHRROOR(n3);
    }

    private char[] IHCOICROCHCCOHCICCRHCIORCOCOHH() {
        char[] cArray = new char[6];
        cArray[0] = 92;
        cArray[2] = 48;
        cArray[3] = 48;
        return cArray;
    }

    private int CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n, char[] cArray) {
        cArray[1] = 117;
        cArray[4] = IIIIIOCCRCRORORIOIRCHORCIHORHO[n >> 4];
        cArray[5] = IIIIIOCCRCRORORIOIRCHORCIHORHO[n & 0xF];
        return 6;
    }

    private int OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(int n, char[] cArray) {
        cArray[1] = (char)n;
        return 2;
    }

    private int CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n, int n2, com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC, int n3) {
        cRRRHIIOROHIIOHRHHHRHOHIHCROHC.HROCRCIORHCOCORRHOCRHOIRIRRRCH(n3);
        cRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRRHCRCIICHCOOIRRRHIHICHCIOOHC(92);
        if (n2 < 0) {
            cRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRRHCRCIICHCOOIRRRHIHICHCIOOHC(117);
            if (n > 255) {
                int n4 = n >> 8;
                cRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRRHCRCIICHCOOIRRRHIHICHCIOOHC(HOCIIHICHOICHICOOCOOHCCRHROOOH[n4 >> 4]);
                cRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRRHCRCIICHCOOIRRRHIHICHCIOOHC(HOCIIHICHOICHICOOCOOHCCRHROOOH[n4 & 0xF]);
                n &= 0xFF;
            } else {
                cRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRRHCRCIICHCOOIRRRHIHICHCIOOHC(48);
                cRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRRHCRCIICHCOOIRRRHIHICHCIOOHC(48);
            }
            cRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRRHCRCIICHCOOIRRRHIHICHCIOOHC(HOCIIHICHOICHICOOCOOHCCRHROOOH[n >> 4]);
            cRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRRHCRCIICHCOOIRRRHIHICHCIOOHC(HOCIIHICHOICHICOOCOOHCCRHROOOH[n & 0xF]);
        } else {
            cRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRRHCRCIICHCOOIRRRHIHICHCIOOHC((byte)n2);
        }
        return cRRRHIIOROHIIOHRHHHRHOHIHCROHC.OIROROCOIORCOIHOORCRRIICIHIOII();
    }

    private static int CIOCIOHIRRRHHHIHCOHRCOIHHCOHHC(int n, int n2) {
        if (n2 < 56320 || n2 > 57343) {
            throw new IllegalArgumentException("Broken surrogate pair: first char 0x" + Integer.toHexString(n) + ", second 0x" + Integer.toHexString(n2) + "; illegal combination");
        }
        return 65536 + (n - 55296 << 10) + (n2 - 56320);
    }

    private static void OIHOIROHIHIHOCIROHCOICIRCOIRCC(int n) {
        throw new IllegalArgumentException(CRHICOOOCRHRIIHHOHHCRHICHIHROC.HICHHCIHRHROHIHRHORHCICIOOIIHC(n));
    }

    static int RCIIICIRCCIHCHCHROCORHRIOHIRCC(int n) {
        int n2 = Math.max(16, n + Math.min(6 + (n >> 3), 1000));
        return Math.min(n2, 32000);
    }

    static int HCICORIRRHCCIRIIIRCCIHCHIHORRI(int n) {
        int n2 = Math.max(24, n + 6 + (n >> 1));
        return Math.min(n2, 32000);
    }

    static {
    }
}

