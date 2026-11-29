/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.Serializable;

class CRHICOOOCRHRIIHHOHHCRHICHIHROC
implements Externalizable,
Serializable {
    protected final static int CRROCOCCIHOIIROOIRRRCHIOCHIIHI = 100000;
    private final static long ICCCHHOROIHHCOICCOOCCHIHIIRHHR = 1L;
    public byte[] IHRICRIHOIHCOIIIOIHCHHOICCCRRI;

    public CRHICOOOCRHRIIHHOHHCRHICHIHROC() {
        super();
    }

    public CRHICOOOCRHRIIHHOHHCRHICHIHROC(byte[] byArray) {
        super();
        this.IHRICRIHOIHCOIIIOIHCHHOICCCRRI = byArray;
    }

    protected Object readResolve() {
        try {
            return OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.RRRHHRIRCHOHIRORRCRCHIROOHCHRO(this.IHRICRIHOIHCOIIIOIHCHHOICCCRRI);
        }
        catch (IOException iOException) {
            throw new IllegalArgumentException("Failed to JDK deserialize `JsonNode` value: " + iOException.getMessage(), iOException);
        }
    }

    public static CRHICOOOCRHRIIHHOHHCRHICHIHROC IOHICRHRORHIHRHHHRRIHRRIRHIRHC(Object object) {
        try {
            return new CRHICOOOCRHRIIHHOHHCRHICHIHROC(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.HHROOHHRIHOHOROCRRHRCCIIHRROIR(object));
        }
        catch (IOException iOException) {
            throw new IllegalArgumentException("Failed to JDK serialize `" + object.getClass().getSimpleName() + "` value: " + iOException.getMessage(), iOException);
        }
    }

    @Override
    public void writeExternal(ObjectOutput objectOutput) {
        objectOutput.writeInt(this.IHRICRIHOIHCOIIIOIHCHHOICCCRRI.length);
        objectOutput.write(this.IHRICRIHOIHCOIIIOIHCHHOICCCRRI);
    }

    @Override
    public void readExternal(ObjectInput objectInput) {
        int n = objectInput.readInt();
        this.IHRICRIHOIHCOIIIOIHCHHOICCCRRI = this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(objectInput, n);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private byte[] CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ObjectInput objectInput, int n) {
        if (n <= 100000) {
            byte[] byArray = new byte[n];
            objectInput.readFully(byArray, 0, n);
            return byArray;
        }
        try (CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = new CRRRHIIOROHIIOHRHHHRHOHIHCROHC(100000);){
            byte[] byArray = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.IRCOCOHHHHHOICRRHOHCICRCHHCOHO();
            int n2 = 0;
            while (true) {
                int n3 = Math.min(byArray.length - n2, n);
                objectInput.readFully(byArray, 0, n3);
                n2 += n3;
                if ((n -= n3) == 0) {
                    byte[] byArray2 = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.IHOHIRCCRCOCOICCOIIORRHIHRROOR(n2);
                    return byArray2;
                }
                if (n2 != byArray.length) continue;
                byArray = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICCIOHIRCCHRHRHOCOROHOIIIICHOI();
                n2 = 0;
                continue;
                break;
            }
        }
    }
}

