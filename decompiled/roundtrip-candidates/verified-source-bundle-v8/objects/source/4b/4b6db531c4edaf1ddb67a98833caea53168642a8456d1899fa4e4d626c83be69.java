/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.io.LittleEndianDataOutputStream
 *  com.google.common.primitives.Bytes
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.util.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.common.io.LittleEndianDataOutputStream;
import com.google.common.primitives.Bytes;
import com.moonsworth.lunar.client.util.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.util.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import lombok.Generated;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    public static final byte[] CRIHHCHIRORCIOICHIRHHCCIOHROCH = new byte[]{79, 103, 103, 83};
    public static final int RRRRCOIHRHHHIIIHHRHCHIRHRHHRCC = 255;
    private int version = 0;
    private int HRCICCOCHRHRIIOOCHCOCRRIHOOOHH = 0;
    private long HOOCRCCRHOOOORCCRCHICCCRRIIRIC;
    private long OHRRIIOIOHIOCORHOIHCHOIRCICHCR;
    private long ICHHCRRIRHCIRIHRRIOIHOCIRRRHOH;
    private int OHIRRCIRRORRIICCCHHHHHIRHCHRCH;
    private byte[] CHRICRROOOICHICCHCORHRIHRHIRII = new byte[0];
    private final List<byte[]> OCHIIOICOCIHIIOCHCCHCOCIOIOIOR = new LinkedList<byte[]>();

    private CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
        super();
    }

    public static CRRRHIIOROHIIOHRHHHRHOHIHCROHC HRIOIHCOCCICRORIOCCHOHCHCRCRIC() {
        return new CRRRHIIOROHIIOHRHHHRHOHIHCROHC();
    }

    public void OHIOHHCROCIOHRCHIORHCOHIHICCIO(int n) {
        this.HRCICCOCHRHRIIOOCHCOCRRIHOOOHH = n & 7;
    }

    public boolean HIICORORRRCOOHCRICICOCOHRORHRR() {
        return (this.HRCICCOCHRHRIIOOCHCOCRRIHOOOHH & 1) != 0;
    }

    public void OIHOOHOIRICHRCHOIICHIHRRIRRRCC() {
        this.HRCICCOCHRHRIIOOCHCOCRRIHOOOHH |= 1;
    }

    public boolean RIIOHRIHCIRIHRHOCOHOCHRHHOIHRI() {
        return (this.HRCICCOCHRHRIIOOCHCOCRRIHOOOHH & 2) != 0;
    }

    public void OCHRHRIRRCOOOICRIOHROCIOROOCOI() {
        this.HRCICCOCHRHRIIOOCHCOCRRIHOOOHH |= 2;
    }

    public boolean RRHIHICRIIIIRCIHICCIORCHIICHCC() {
        return (this.HRCICCOCHRHRIIOOCHCOCRRIHOOOHH & 4) != 0;
    }

    public void RIOCHOICORHCHOOHOIORRROCIIIOCI() {
        this.HRCICCOCHRHRIIOOCHCOCRRIHOOOHH |= 4;
    }

    public int HHRHCCCRHIICCHCHCCHCHCIOROHICC() {
        if (this.OHIRRCIRRORRIICCCHHHHHIRHCHRCH == 0) {
            byte[] byArray = this.IOHICOOROIIHCHRIORHOCHOIRIORIH();
            this.OHIRRCIRRORRIICCCHHHHHIRHCHRCH = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO(byArray);
        }
        return this.OHIRRCIRRORRIICCCHHHHHIRHCHRCH;
    }

    void OIIOROIHHHHRIORIHICRHIOICOCIOI(int n) {
        this.OHIRRCIRRORRIICCCHHHHHIRHCHRCH = n;
    }

    public int OCRCIIOHHCCORICIHHCICRORCIRHHH() {
        return this.CHRICRROOOICHICCHCORHRIHRHIRII != null ? this.CHRICRROOOICHICCHCORHRIHRHIRII.length : 0;
    }

    public boolean CCOHRCIOHCCRHCHHCCICCICHIIIOOI() {
        return Byte.toUnsignedInt(this.CHRICRROOOICHICCHCORHRIHRHIRII[this.OCRCIIOHHCCORICIHHCICRORCIRHHH() - 1]) < 255;
    }

    public void CRIHCRIRROOHHOHCCHOCIICHHIRRHR(byte[] byArray) {
        this.CHRICRROOOICHICCHCORHRIHRHIRII = Bytes.concat((byte[][])new byte[][]{this.CHRICRROOOICHICCHCORHRIHRHIRII, this.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(byArray.length, false)});
        this.OCHIIOICOCIHIIOCHCCHCOCIOIOIOR.add(byArray);
    }

    public void RRHICHRIRRRCORIIIOICHIOIROCCRO(byte[] byArray) {
        if (byArray.length % 255 != 0) {
            throw new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Not a partial data packet");
        }
        this.CHRICRROOOICHICCHCORHRIHRHIRII = Bytes.concat((byte[][])new byte[][]{this.CHRICRROOOICHICCHCORHRIHRHIRII, this.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(byArray.length, true)});
        this.OCHIIOICOCIHIIOCHCCHCOCIOIOIOR.add(byArray);
    }

    public byte[] RIOIHCHCCCOIIIHRRHRRCHORHHCCRH() {
        if (this.OHIRRCIRRORRIICCCHHHHHIRHCHRCH == 0) {
            byte[] byArray = this.IOHICOOROIIHCHRIORHOCHOIRIORIH();
            this.OHIRRCIRRORRIICCCHHHHHIRHCHRCH = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO(byArray);
        }
        return this.IOHICOOROIIHCHRIORHOCHOIRIORIH();
    }

    private byte[] IOHICOOROIIHCHRIORHOCHOIRIORIH() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        LittleEndianDataOutputStream littleEndianDataOutputStream = new LittleEndianDataOutputStream((OutputStream)byteArrayOutputStream);
        try {
            littleEndianDataOutputStream.write(CRIHHCHIRORCIOICHIRHHCCIOHROCH);
            littleEndianDataOutputStream.write(this.version);
            littleEndianDataOutputStream.write(this.HRCICCOCHRHRIIOOCHCOCRRIHOOOHH);
            littleEndianDataOutputStream.writeLong(this.HOOCRCCRHOOOORCCRCHICCCRRIIRIC);
            littleEndianDataOutputStream.writeInt((int)this.OHRRIIOIOHIOCORHOIHCHOIRCICHCR);
            littleEndianDataOutputStream.writeInt((int)this.ICHHCRRIRHCIRIHRRIOIHOCIRRRHOH);
            littleEndianDataOutputStream.writeInt(this.OHIRRCIRRORRIICCCHHHHHIRHCHRCH);
            littleEndianDataOutputStream.write(this.OCRCIIOHHCCORICIHHCICRORCIRHHH());
            littleEndianDataOutputStream.write(this.CHRICRROOOICHICCHCORHRIHRHIRII);
            for (byte[] byArray : this.OCHIIOICOCIHIIOCHCCHCOCIOIOIOR) {
                littleEndianDataOutputStream.write(byArray);
            }
        }
        catch (IOException iOException) {
            throw new RuntimeException("OggPage dump to byte array error", iOException);
        }
        return byteArrayOutputStream.toByteArray();
    }

    private byte[] OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(int n, boolean bl) {
        int n2 = n / 255;
        if (bl) {
            byte[] byArray = new byte[n2];
            Arrays.fill(byArray, (byte)-1);
            return byArray;
        }
        int n3 = n % 255;
        byte[] byArray = new byte[n2 + 1];
        Arrays.fill(byArray, 0, n2, (byte)-1);
        byArray[n2] = (byte)n3;
        return byArray;
    }

    @Generated
    public int getVersion() {
        return this.version;
    }

    @Generated
    public long HHCIOICICOROHRCCRCCCRIHHHORRHI() {
        return this.HOOCRCCRHOOOORCCRCHICCCRRIIRIC;
    }

    @Generated
    public void RCRRCRHHHROHIICRIORCORRRHOIHOO(long l) {
        this.HOOCRCCRHOOOORCCRCHICCCRRIIRIC = l;
    }

    @Generated
    public long HCICRIIIOIHIOOIIHIHHRIOOHOIRCI() {
        return this.OHRRIIOIOHIOCORHOIHCHOIRCICHCR;
    }

    @Generated
    public void CCOICHHORHHIHOCCROHHOHORCOOCII(long l) {
        this.OHRRIIOIOHIOCORHOIHCHOIRCICHCR = l;
    }

    @Generated
    public long CORICOIHOHCORORRHIRHOROIHRORRC() {
        return this.ICHHCRRIRHCIRIHRRIOIHOCIRRRHOH;
    }

    @Generated
    public void CCCIIRCCRROOHRROOHRICOCRRIIHOO(long l) {
        this.ICHHCRRIRHCIRIHRRIOIHOCIRRRHOH = l;
    }

    @Generated
    public byte[] CRHOIHHIHHHHIIRHRHRCHOHHCICHOO() {
        return this.CHRICRROOOICHICCHCORHRIHRHIRII;
    }

    @Generated
    public List<byte[]> HICOOCIORRIIRCHRIIHIHCIHOHOICO() {
        return this.OCHIIOICOCIHIIOCHCCHCOCIOIOIOR;
    }

    static {
    }
}

