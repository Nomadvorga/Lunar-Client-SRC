/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CCIHRCIHIIRIRCCRORROORHRRRICCC;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OHICCRROROHOORIOHHOIHIHHIRCOHC;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;

public class RHRIIIOICIOOICOHOIHHIIRORHORIR
implements CCIHRCIHIIRIRCCRORROORHRRRICCC,
Serializable {
    private final static long RHHRROOCIIOORCRIIRCCCRCHCROOHH = 1L;
    private final static OHICCRROROHOORIOHHOIHIHHIRCOHC OCIRCIOIRRIHCCCCIHICOORIRROCHR = OHICCRROROHOORIOHHOIHIHHIRCOHC.IHCHCOIHRIOCOCIHHIIIRIRIRORROR();
    protected final String HIRICIHIORRCHHIHCOHIIRRHCCHICC;
    protected byte[] OIRRHOCCOCHHHROOCIIOROIHHRHCRI;
    protected byte[] IRHRHRCIICRHCRCOOOHROICCIIRCIR;
    protected char[] HOHCORCHROCORIOHIOIOICRHOOHICC;
    protected transient String OCHCOOIRCOIOCOOICORHCOOCHHRRRC;

    public RHRIIIOICIOOICOHOIHHIIRORHORIR(String string) {
        super();
        if (string == null) {
            throw new IllegalStateException("Null String illegal for SerializedString");
        }
        this.HIRICIHIORRCHHIHCOHIIRRHCCHICC = string;
    }

    private void readObject(ObjectInputStream objectInputStream) {
        this.OCHCOOIRCOIOCOOICORHCOOCHHRRRC = objectInputStream.readUTF();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) {
        objectOutputStream.writeUTF(this.HIRICIHIORRCHHIHCOHIIRRHCCHICC);
    }

    protected Object readResolve() {
        return new RHRIIIOICIOOICOHOIHHIIRORHORIR(this.OCHCOOIRCOIOCOOICORHCOOCHHRRRC);
    }

    @Override
    public final String getValue() {
        return this.HIRICIHIORRCHHIHCOHIIRRHCCHICC;
    }

    @Override
    public final int ORRIOOCIOROHCIOOIOHOCRHOIICIRO() {
        return this.HIRICIHIORRCHHIHCOHIIRRHCCHICC.length();
    }

    @Override
    public final char[] CIOOCIOCRRHOHHIHIOOICROROORRHH() {
        char[] cArray = this.HOHCORCHROCORIOHIOIOICRHOOHICC;
        if (cArray == null) {
            this.HOHCORCHROCORIOHIOIOICRHOOHICC = cArray = OCIRCIOIRRIHCCCCIHICOORIRROCHR.CIICOCIIOOCOICHOIIOCIRCHHOOORH(this.HIRICIHIORRCHHIHCOHIIRRHCCHICC);
        }
        return cArray;
    }

    @Override
    public final byte[] HOHHIIHIROIOOCRCHCORCCIHOOHCRH() {
        byte[] byArray = this.OIRRHOCCOCHHHROOCIIOROIHHRHCRI;
        if (byArray == null) {
            this.OIRRHOCCOCHHHROOCIIOROIHHRHCRI = byArray = OCIRCIOIRRIHCCCCIHICOORIRROCHR.OROCROHOORHHOCORHHHICOCRORHHHH(this.HIRICIHIORRCHHIHCOHIIRRHCCHICC);
        }
        return byArray;
    }

    @Override
    public final byte[] CCCHOHRROCHOCICOCIIORRCRHIHHRC() {
        byte[] byArray = this.IRHRHRCIICRHCRCOOOHROICCIIRCIR;
        if (byArray == null) {
            this.IRHRHRCIICRHCRCOOOHROICCIIRCIR = byArray = OCIRCIOIRRIHCCCCIHICOORIRROCHR.RHCIRHCCHCRHIRIOHOCRIROOCOICOI(this.HIRICIHIORRCHHIHCOHIIRRHCCHICC);
        }
        return byArray;
    }

    @Override
    public int CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(char[] cArray, int n) {
        int n2;
        char[] cArray2 = this.HOHCORCHROCORIOHIOIOICRHOOHICC;
        if (cArray2 == null) {
            this.HOHCORCHROCORIOHIOIOICRHOOHICC = cArray2 = OCIRCIOIRRIHCCCCIHICOORIRROCHR.CIICOCIIOOCOICHOIIOCIRCHHOOORH(this.HIRICIHIORRCHHIHCOHIIRRHCCHICC);
        }
        if (n + (n2 = cArray2.length) > cArray.length) {
            return -1;
        }
        System.arraycopy(cArray2, 0, cArray, n, n2);
        return n2;
    }

    @Override
    public int CRHICOOOCRHRIIHHOHHCRHICHIHROC(byte[] byArray, int n) {
        int n2;
        byte[] byArray2 = this.OIRRHOCCOCHHHROOCIIOROIHHRHCRI;
        if (byArray2 == null) {
            this.OIRRHOCCOCHHHROOCIIOROIHHRHCRI = byArray2 = OCIRCIOIRRIHCCCCIHICOORIRROCHR.OROCROHOORHHOCORHHHICOCRORHHHH(this.HIRICIHIORRCHHIHCOHIIRRHCCHICC);
        }
        if (n + (n2 = byArray2.length) > byArray.length) {
            return -1;
        }
        System.arraycopy(byArray2, 0, byArray, n, n2);
        return n2;
    }

    @Override
    public int OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(char[] cArray, int n) {
        String string = this.HIRICIHIORRCHHIHCOHIIRRHCCHICC;
        int n2 = string.length();
        if (n + n2 > cArray.length) {
            return -1;
        }
        string.getChars(0, n2, cArray, n);
        return n2;
    }

    @Override
    public int IHRRIHORRHOCOIOROOCIHROHHCOIRH(byte[] byArray, int n) {
        int n2;
        byte[] byArray2 = this.IRHRHRCIICRHCRCOOOHROICCIIRCIR;
        if (byArray2 == null) {
            this.IRHRHRCIICRHCRCOOOHROICCIIRCIR = byArray2 = OCIRCIOIRRIHCCCCIHICOORIRROCHR.RHCIRHCCHCRHIRIOHOCRIROOCOICOI(this.HIRICIHIORRCHHIHCOHIIRRHCCHICC);
        }
        if (n + (n2 = byArray2.length) > byArray.length) {
            return -1;
        }
        System.arraycopy(byArray2, 0, byArray, n, n2);
        return n2;
    }

    @Override
    public int RCORHCHCCORHIOICHIHCOOHHHOOHHH(OutputStream outputStream) {
        byte[] byArray = this.OIRRHOCCOCHHHROOCIIOROIHHRHCRI;
        if (byArray == null) {
            this.OIRRHOCCOCHHHROOCIIOROIHHRHCRI = byArray = OCIRCIOIRRIHCCCCIHICOORIRROCHR.OROCROHOORHHOCORHHHICOCRORHHHH(this.HIRICIHIORRCHHIHCOHIIRRHCCHICC);
        }
        int n = byArray.length;
        outputStream.write(byArray, 0, n);
        return n;
    }

    @Override
    public int HRHHIHCRCCIORIOOIIHROOIIRHIOHH(OutputStream outputStream) {
        byte[] byArray = this.IRHRHRCIICRHCRCOOOHROICCIIRCIR;
        if (byArray == null) {
            this.IRHRHRCIICRHCRCOOOHROICCIIRCIR = byArray = OCIRCIOIRRIHCCCCIHICOORIRROCHR.RHCIRHCCHCRHIRIOHOCRIROOCOICOI(this.HIRICIHIORRCHHIHCOHIIRRHCCHICC);
        }
        int n = byArray.length;
        outputStream.write(byArray, 0, n);
        return n;
    }

    @Override
    public int IHRRIHORRHOCOIOROOCIHROHHCOIRH(ByteBuffer byteBuffer) {
        int n;
        byte[] byArray = this.OIRRHOCCOCHHHROOCIIOROIHHRHCRI;
        if (byArray == null) {
            this.OIRRHOCCOCHHHROOCIIOROIHHRHCRI = byArray = OCIRCIOIRRIHCCCCIHICOORIRROCHR.OROCROHOORHHOCORHHHICOCRORHHHH(this.HIRICIHIORRCHHIHCOHIIRRHCCHICC);
        }
        if ((n = byArray.length) > byteBuffer.remaining()) {
            return -1;
        }
        byteBuffer.put(byArray, 0, n);
        return n;
    }

    @Override
    public int OICHIRCRICRRCCOCCIRIIOCOOHOHCR(ByteBuffer byteBuffer) {
        int n;
        byte[] byArray = this.IRHRHRCIICRHCRCOOOHROICCIIRCIR;
        if (byArray == null) {
            this.IRHRHRCIICRHCRCOOOHROICCIIRCIR = byArray = OCIRCIOIRRIHCCCCIHICOORIRROCHR.RHCIRHCCHCRHIRIOHOCRIROOCOICOI(this.HIRICIHIORRCHHIHCOHIIRRHCCHICC);
        }
        if ((n = byArray.length) > byteBuffer.remaining()) {
            return -1;
        }
        byteBuffer.put(byArray, 0, n);
        return n;
    }

    public final String toString() {
        return this.HIRICIHIORRCHHIHCOHIIRRHCCHICC;
    }

    public final int hashCode() {
        return this.HIRICIHIORRCHHIHCOHIIRRHCCHICC.hashCode();
    }

    public final boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (object == null || object.getClass() != this.getClass()) {
            return false;
        }
        RHRIIIOICIOOICOHOIHHIIRORHORIR rHRIIIOICIOOICOHOIHHIIRORHORIR = (RHRIIIOICIOOICOHOIHHIIRORHORIR)object;
        return this.HIRICIHIORRCHHIHCOHIIRRHCCHICC.equals(rHRIIIOICIOOICOHOIHHIIRORHORIR.HIRICIHIORRCHHIHCOHIIRRHCCHICC);
    }

    static {
    }
}

