/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CCIHRCIHIIRIRCCRORROORHRRRICCC;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CICIOCIOOCROCIORCRHOHHRRIOOHHI;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COCICIOHOOIIHHHIRCHORHIIHOHRIR;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COIRICIRIIORIRCORHOHICHOHHHRHO;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OCOIRIOIHHHOOIRICRIOCRORIIOROI;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC.IHRRIHORRHOCOIOROOCIHROHHCOIRH;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OICHIRCRICRRCCOCCIRIIOCOOHOHCR;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ORROHCOIIRHIHRRRICICIHOOCIOIRO;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RCORHCHCCORHIOICHIHCOOHHHOOHHH;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RHRIIIOICIOOICOHOIHHIIRORHORIR;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import java.io.Closeable;
import java.io.Flushable;
import java.io.InputStream;
import java.io.Reader;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public abstract class OHICCRROROHOORIOHHOIHIHHIRCOHC
implements COCICIOHOOIIHHHIRCHORHIIHOHRIR,
Closeable,
Flushable {
    protected final static com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC.RRHICHRIRRRCORIIIOICHIOIROCCRO<HRRIHIOIRHRCOCIHRHIRIHRROCOOHI> RCHHRHROIHICHHCRRIHRIIIRHRCOCI = com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HRRIHIOIRHRCOCIHRHIRIHRROCOOHI.values());
    protected final static com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC.RRHICHRIRRRCORIIIOICHIOIROCCRO<HRRIHIOIRHRCOCIHRHIRIHRROCOOHI> CCRIOICROHHIIOCRRIHHHCCORHCIHI = RCHHRHROIHICHHCRRIHRIIIRHRCOCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HRRIHIOIRHRCOCIHRHIRIHRROCOOHI.CAN_WRITE_FORMATTED_NUMBERS);
    protected final static com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC.RRHICHRIRRRCORIIIOICHIOIROCCRO<HRRIHIOIRHRCOCIHRHIRIHRROCOOHI> OHHCIICHCHCRHHROCCORCICRHOOHOI = RCHHRHROIHICHHCRRIHRIIIRHRCOCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HRRIHIOIRHRCOCIHRHIRIHRROCOOHI.CAN_WRITE_BINARY_NATIVELY);
    protected OCOIRIOIHHHOOIRICRIOCRORIIOROI IOIRICIOCRHOIOCIHOIICCRRIHRRII;

    protected OHICCRROROHOORIOHHOIHIHHIRCOHC() {
        super();
    }

    public abstract OHICCRROROHOORIOHHOIHIHHIRCOHC OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OICHIRCRICRRCCOCCIRIIOCOOHOHCR var1);

    public abstract OICHIRCRICRRCCOCCIRIIOCOOHOHCR RHRHIIHHICCRIIRCOIHRHCIOROHORO();

    @Override
    public abstract CICIOCIOOCROCIORCRHOHHRRIOOHHI version();

    public abstract RHRIIIOICIOOICOHOIHHIIRORHORIR HRRHCRROIHOHORICRRHORHCIRICOCC();

    public Object HCOROHIOOHCHOCRCOCHHCICIOCHIRC() {
        return null;
    }

    public Object IRCRRCROORICCORRHCIICOCROIIHCO() {
        return this.RRIIRHOCCHIRHRROCIORRCRICCRCOO();
    }

    public void OICROHIICHRROOHCOIHROHOROIHCHH(Object object) {
        this.IORICCOHRORHOIROROHOCRCORCHORI(object);
    }

    public Object RRIIRHOCCHIRHRROCIORRCRICCRCOO() {
        RHRIIIOICIOOICOHOIHHIIRORHORIR rHRIIIOICIOOICOHOIHHIIRORHORIR = this.HRRHCRROIHOHORICRRHORHCIRICOCC();
        return rHRIIIOICIOOICOHOIHHIIRORHORIR == null ? null : rHRIIIOICIOOICOHOIHHIIRORHORIR.RRIIRHOCCHIRHRROCIORRCRICCRCOO();
    }

    public void IORICCOHRORHOIROROHOCRCORCHORI(Object object) {
        RHRIIIOICIOOICOHOIHHIIRORHORIR rHRIIIOICIOOICOHOIHHIIRORHORIR = this.HRRHCRROIHOHORICRRHORHCIRICOCC();
        if (rHRIIIOICIOOICOHOIHHIIRORHORIR != null) {
            rHRIIIOICIOOICOHOIHHIIRORHORIR.IORICCOHRORHOIROROHOCRCORCHORI(object);
        }
    }

    public abstract OHICCRROROHOORIOHHOIHIHHIRCOHC CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1);

    public abstract OHICCRROROHOORIOHHOIHIHHIRCOHC ICOIIRIRRICCHHCCHRIHCHIROCOOHO(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1);

    public final OHICCRROROHOORIOHHOIHIHHIRCOHC OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, boolean bl) {
        if (bl) {
            this.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        } else {
            this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        }
        return this;
    }

    public abstract boolean CRRRHIIOROHIIOHRHHHRHOHIHCROHC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1);

    public boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RCORHCHCCORHIOICHIHCOOHHHOOHHH rCORHCHCCORHIOICHIHCOOHHHOOHHH) {
        return this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(rCORHCHCCORHIOICHIHCOOHHHOOHHH.mappedFeature());
    }

    public abstract int COHCHCCOIIHRCRCIRIROOCICRHCIHO();

    @Deprecated
    public abstract OHICCRROROHOORIOHHOIHIHHIRCOHC CHCOCIOCIHCHRIIHIOIHCRCCCIIOCH(int var1);

    public OHICCRROROHOORIOHHOIHIHHIRCOHC RRHOROCHIOOIOIIICCOHHHCHOCOCRH(int n, int n2) {
        int n3 = this.COHCHCCOIIHRCRCIRIROOCICRHCIHO();
        int n4 = n3 & ~n2 | n & n2;
        return this.CHCOCIOCIHCHRIIHIOIHCRCCCIIOCH(n4);
    }

    public int HORHRHCRIROCCCOCCCHHOCRHOHRHIH() {
        return 0;
    }

    public OHICCRROROHOORIOHHOIHIHHIRCOHC HIHRCOCCIOCIIRIOOIIIRHCCCRHHCI(int n, int n2) {
        return this;
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC) {
        throw new UnsupportedOperationException(String.format("Generator of type %s does not support schema of type '%s'", this.getClass().getName(), cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OCHHHHHRIHRHHOORORCIHOOOIOHIRC()));
    }

    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC CICIHHIIHCRIOOCHRCIHCICOIOIIOH() {
        return null;
    }

    public OHICCRROROHOORIOHHOIHIHHIRCOHC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OCOIRIOIHHHOOIRICRIOCRORIIOROI oCOIRIOIHHHOOIRICRIOCRORIIOROI) {
        this.IOIRICIOCRHOIOCIHOIICCRRIHRRII = oCOIRIOIHHHOOIRICRIOCRORIIOROI;
        return this;
    }

    public OCOIRIOIHHHOOIRICRIOCRORIIOROI HCHCICRIRRCRHORRRRRCCHRCIOIOCC() {
        return this.IOIRICIOCRHOIOCIHOIICCRRIHRRII;
    }

    public abstract OHICCRROROHOORIOHHOIHIHHIRCOHC RHRRHICHRCCHIHHOCIHICCRRIIHIHO();

    public OHICCRROROHOORIOHHOIHIHHIRCOHC HCIRIRCRCHROCCHHCCRHCOICCROCCR(int n) {
        return this;
    }

    public int HHIOHHOROHCHCOOHRCHCOIIOHIHCOR() {
        return 0;
    }

    public com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC HHIIHHRCHOCRCCOHIRIOOOORORHCHH() {
        return null;
    }

    public OHICCRROROHOORIOHHOIHIHHIRCOHC CRRRHIIOROHIIOHRHHHRHOHIHCROHC(com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC) {
        return this;
    }

    public OHICCRROROHOORIOHHOIHIHHIRCOHC OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(CCIHRCIHIIRIRCCRORROORHRRRICCC cCIHRCIHIIRIRCCRORROORHRRRICCC) {
        throw new UnsupportedOperationException();
    }

    public int RRRCRRROIOIHORIRICHHROOCOIORIR() {
        return -1;
    }

    public boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC) {
        return false;
    }

    public boolean IRRHRCRROHCOHHOROOICRHHOROHIIR() {
        return false;
    }

    public boolean OHIOIIORIHHOHRHHORCCCOHCOCIRRI() {
        return false;
    }

    public boolean OHRIOORHIHRIOORRRCRCICCCRRICOR() {
        return false;
    }

    public boolean HOCCHHOIOIOOOIOIRORICCHOHIHIOR() {
        return true;
    }

    public boolean ICRRHIHIORRIHRHCIOIHRHOOHRICIO() {
        return false;
    }

    public com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC.RRHICHRIRRRCORIIIOICHIOIROCCRO<HRRIHIOIRHRCOCIHRHIRIHRROCOOHI> IIOHRCIOCRHROOICRRIRRHHIOHRCCR() {
        return RCHHRHROIHICHHCRRIHRIIIRHRCOCI;
    }

    public abstract void IOOCOROCIHOHRRHRRORCCIRRIRIIHH();

    @Deprecated
    public void OOCIIROHICCOCOOCIIOCOHCHOIRIIH(int n) {
        this.IOOCOROCIHOHRRHRRORCCIRRIRIIHH();
    }

    public void ICHOCHCHOIORIOCHHCOROIIRICICIC(Object object) {
        this.IOOCOROCIHOHRRHRRORCCIRRIRIIHH();
        this.IORICCOHRORHOIROROHOCRCORCHORI(object);
    }

    public void RHRIIIOICIOOICOHOIHHIIRORHORIR(Object object, int n) {
        this.OOCIIROHICCOCOOCIIOCOHCHOIRIIH(n);
        this.IORICCOHRORHOIROROHOCRCORCHORI(object);
    }

    public abstract void CCCROCOOHCCOCCHCHCRCOHHRIHRORO();

    public abstract void HCCCRIIHOOROCROOIRHIRIOOIHCHCO();

    public void IHOROIOOICOOHOCCRCOHHRCHICICHC(Object object) {
        this.HCCCRIIHOOROCROOIRHIRIOOIHCHCO();
        this.IORICCOHRORHOIROROHOCRCORCHORI(object);
    }

    public void COIRICIRIIORIRCORHOHICHOHHHRHO(Object object, int n) {
        this.IHOROIOOICOOHOCCRCOHHRCHICICHC(object);
    }

    public abstract void ORCRIOHHCCHHRCCRHHOOOOHRCORIOC();

    public abstract void RROHICRRCCIOCCCIOHOHHHIRORHORO(String var1);

    public abstract void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(CCIHRCIHIIRIRCCRORROORHRRRICCC var1);

    public void HRIHCRHHRICRORRIRORRCCOHHCIOCR(long l) {
        this.RROHICRRCCIOCCCIOHOHHHIRORHORO(Long.toString(l));
    }

    public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(int[] nArray, int n, int n2) {
        if (nArray == null) {
            throw new IllegalArgumentException("null array");
        }
        this.HRIOHIIRHHRHHCRORHHIIIICCRRICC(nArray.length, n, n2);
        this.RHRIIIOICIOOICOHOIHHIIRORHORIR(nArray, n2);
        int n3 = n + n2;
        for (int i = n; i < n3; ++i) {
            this.RIHOIIRICHOCIOIHRHOICIOICCHIRI(nArray[i]);
        }
        this.CCCROCOOHCCOCCHCHCRCOHHRIHRORO();
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(long[] lArray, int n, int n2) {
        if (lArray == null) {
            throw new IllegalArgumentException("null array");
        }
        this.HRIOHIIRHHRHHCRORHHIIIICCRRICC(lArray.length, n, n2);
        this.RHRIIIOICIOOICOHOIHHIIRORHORIR(lArray, n2);
        int n3 = n + n2;
        for (int i = n; i < n3; ++i) {
            this.ICRHHCCCCORROROOCRCIROCCRHHCCR(lArray[i]);
        }
        this.CCCROCOOHCCOCCHCHCRCOHHRIHRORO();
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(double[] dArray, int n, int n2) {
        if (dArray == null) {
            throw new IllegalArgumentException("null array");
        }
        this.HRIOHIIRHHRHHCRORHHIIIICCRRICC(dArray.length, n, n2);
        this.RHRIIIOICIOOICOHOIHHIIRORHORIR(dArray, n2);
        int n3 = n + n2;
        for (int i = n; i < n3; ++i) {
            this.OIOOOOOHIHOOOCOOOIOHCIIRROHIOI(dArray[i]);
        }
        this.CCCROCOOHCCOCCHCHCRCOHHRIHRORO();
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String[] stringArray, int n, int n2) {
        if (stringArray == null) {
            throw new IllegalArgumentException("null array");
        }
        this.HRIOHIIRHHRHHCRORHHIIIICCRRICC(stringArray.length, n, n2);
        this.RHRIIIOICIOOICOHOIHHIIRORHORIR(stringArray, n2);
        int n3 = n + n2;
        for (int i = n; i < n3; ++i) {
            this.writeString(stringArray[i]);
        }
        this.CCCROCOOHCCOCCHCHCRCOHHRIHRORO();
    }

    public abstract void writeString(String var1);

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Reader reader, int n) {
        this.OOORRIIHOHRCOCRICHRHROCOHHRCOR();
    }

    public abstract void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(char[] var1, int var2, int var3);

    public abstract void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(CCIHRCIHIIRIRCCRORROORHRRRICCC var1);

    public abstract void OIHIOOCCCHCCROOIHIRCOIIRRRHRCC(byte[] var1, int var2, int var3);

    public abstract void HHHIHHHCCHIORIOORIHOICHOORCOOR(byte[] var1, int var2, int var3);

    public abstract void IRRIICRIRCORCHHRICCHRHHCCRIRCH(String var1);

    public abstract void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(String var1, int var2, int var3);

    public abstract void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(char[] var1, int var2, int var3);

    public abstract void OCOIRIOIHHHOOIRICRIOCRORIIOROI(char var1);

    public void ICOIIRIRRICCHHCCHRIHCHIROCOOHO(CCIHRCIHIIRIRCCRORROORHRRRICCC cCIHRCIHIIRIRCCRORROORHRRRICCC) {
        this.IRRIICRIRCORCHHRICCHRHHCCRIRCH(cCIHRCIHIIRIRCCRORROORHRRRICCC.getValue());
    }

    public abstract void RCOIHHHIIRCICHORRIRCHOHRICOORH(String var1);

    public abstract void ICOIIRIRRICCHHCCHRIHCHIROCOOHO(String var1, int var2, int var3);

    public abstract void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(char[] var1, int var2, int var3);

    public void HRIIORRRCCIIHRRIOHOHHIHROCIOHI(CCIHRCIHIIRIRCCRORROORHRRRICCC cCIHRCIHIIRIRCCRORROORHRRRICCC) {
        this.RCOIHHHIIRCICHORRIRCHOHRICOORH(cCIHRCIHIIRIRCCRORROORHRRRICCC.getValue());
    }

    public abstract void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1, byte[] var2, int var3, int var4);

    public void RCRCIRCCHIIHOCCRRICHICCCRHRHIH(byte[] byArray, int n, int n2) {
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RRRHIHRCIOOIRHHHCCCCRRCHHIICHO(), byArray, n, n2);
    }

    public void RCIHRICOHHRRCHICIICHOHCCIROROH(byte[] byArray) {
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RRRHIHRCIOOIRHHHCCCCRRCHHIICHO(), byArray, 0, byArray.length);
    }

    public int RRHICHRIRRRCORIIIOICHIOIROCCRO(InputStream inputStream, int n) {
        return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RRRHIHRCIOOIRHHHCCCCRRCHHIICHO(), inputStream, n);
    }

    public abstract int CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1, InputStream var2, int var3);

    public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(short s2) {
        this.RIHOIIRICHOCIOIHRHOICIOICCHIRI(s2);
    }

    public abstract void RIHOIIRICHOCIOIHRHOICIOICCHIRI(int var1);

    public abstract void ICRHHCCCCORROROOCRCIROCCRHHCCR(long var1);

    public abstract void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(BigInteger var1);

    public abstract void OIOOOOOHIHOOOCOOOIOHCIIRROHIOI(double var1);

    public abstract void RCHCRROHHCHOCOCRCICIICCICIHRIC(float var1);

    public abstract void COIRICIRIIORIRCORHOHICHOHHHRHO(BigDecimal var1);

    public abstract void HHRIRHRIRROICHRICOCIICOCOCHOIO(String var1);

    public void ICOIIRIRRICCHHCCHRIHCHIROCOOHO(char[] cArray, int n, int n2) {
        this.HHRIRHRIRROICHRICOCIICOCOCHOIO(new String(cArray, n, n2));
    }

    public abstract void writeBoolean(boolean var1);

    public abstract void IIRHHHRCHRCOROOOOIOCRRRCOHOOOC();

    public void CRHOIHOICCCHCRHCCCOOCCRRIICCRC(Object object) {
        if (object == null) {
            this.IIRHHHRCHRCOROOOOIOCRRRCOHOOOC();
            return;
        }
        if (object instanceof byte[]) {
            this.RCIHRICOHHRRCHICIICHOHCCIROROH((byte[])object);
            return;
        }
        throw new RRHICHRIRRRCORIIIOICHIOIROCCRO("No native support for writing embedded objects of type " + object.getClass().getName(), this);
    }

    public void CHRHRRCRCRORROCROOOCOOCHIOHOHO(Object object) {
        throw new RRHICHRIRRRCORIIIOICHIOIROCCRO("No native support for writing Object Ids", this);
    }

    public void HIHCRHHRRCCOOCIRHHOROHRROOIHCO(Object object) {
        throw new RRHICHRIRRRCORIIIOICHIOIROCCRO("No native support for writing Object Ids", this);
    }

    public void ICRRCCIHHHOCCCHCHHOICHRRHRIROR(Object object) {
        throw new RRHICHRIRRRCORIIIOICHIOIROCCRO("No native support for writing Type Ids", this);
    }

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        Object object = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRIOIIIOCCRRRIIHCICIOHICRORIIR;
        COIRICIRIIORIRCORHOHICHOHHHRHO cOIRICIRIIORIRCORHOHICHOHHHRHO = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.CICRIRHOIHIHHIIIICORRCHCOIOOHC;
        if (this.OHIOIIORIHHOHRHHORCCCOHCOCIRRI()) {
            cRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIIOOICORRHCIRHIORHRCCRIIRCROH = false;
            this.ICRRCCIHHHOCCCHCHHOICHRRHRIROR(object);
        } else {
            String string = object instanceof String ? (String)object : String.valueOf(object);
            cRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIIOOICORRHCIRHIORHRCCRIIRCROH = true;
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.CICOHIROHIIIIHIOOOIHIOCRHORCHC;
            if (cOIRICIRIIORIRCORHOHICHOHHHRHO != COIRICIRIIORIRCORHOHICHOHHHRHO.START_OBJECT && cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.requiresObjectContext()) {
                cRRRHIIOROHIIOHRHHHRHOHIHCROHC.CICOHIROHIIIIHIOOOIHIOCRHORCHC = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.WRAPPER_ARRAY;
            }
            switch (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
                case PARENT_PROPERTY: {
                    break;
                }
                case PAYLOAD_PROPERTY: {
                    break;
                }
                case METADATA_PROPERTY: {
                    this.IHOROIOOICOOHOCCRCOHHRCHICICHC(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.OIOCRRIIICRROICIHOHOHIRRHOHIRH);
                    this.OIOOOOOHIHOOOCOOOIOHCIIRROHIOI(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRROHCHIIHROICHHHCIRRRRRIOIOR, string);
                    return cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
                }
                case WRAPPER_OBJECT: {
                    this.HCCCRIIHOOROCROOIRHIRIOOIHCHCO();
                    this.RROHICRRCCIOCCCIOHOHHHIRORHORO(string);
                    break;
                }
                default: {
                    this.IOOCOROCIHOHRRHRRORCCIRRIRIIHH();
                    this.writeString(string);
                }
            }
        }
        if (cOIRICIRIIORIRCORHOHICHOHHHRHO == COIRICIRIIORIRCORHOHICHOHHHRHO.START_OBJECT) {
            this.IHOROIOOICOOHOCCRCOHHRCHICICHC(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.OIOCRRIIICRROICIHOHOHIRRHOHIRH);
        } else if (cOIRICIRIIORIRCORHOHICHOHHHRHO == COIRICIRIIORIRCORHOHICHOHHHRHO.START_ARRAY) {
            this.IOOCOROCIHOHRRHRRORCCIRRIRIIHH();
        }
        return cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
    }

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        COIRICIRIIORIRCORHOHICHOHHHRHO cOIRICIRIIORIRCORHOHICHOHHHRHO = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.CICRIRHOIHIHHIIIICORRCHCOIOOHC;
        if (cOIRICIRIIORIRCORHOHICHOHHHRHO == COIRICIRIIORIRCORHOHICHOHHHRHO.START_OBJECT) {
            this.ORCRIOHHCCHHRCCRHHOOOOHRCORIOC();
        } else if (cOIRICIRIIORIRCORHOHICHOHHHRHO == COIRICIRIIORIRCORHOHICHOHHHRHO.START_ARRAY) {
            this.CCCROCOOHCCOCCHCHCRCOHHRIHRORO();
        }
        if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIIOOICORRHCIRHIORHRCCRIIRCROH) {
            switch (cRRRHIIOROHIIOHRHHHRHOHIHCROHC.CICOHIROHIIIIHIOOOIHIOCRHORCHC) {
                case WRAPPER_ARRAY: {
                    this.CCCROCOOHCCOCCHCHCRCOHHRIHRORO();
                    break;
                }
                case PARENT_PROPERTY: {
                    Object object = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRIOIIIOCCRRRIIHCICIOHICRORIIR;
                    String string = object instanceof String ? (String)object : String.valueOf(object);
                    this.OIOOOOOHIHOOOCOOOIOHCIIRROHIOI(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRROHCHIIHROICHHHCIRRRRRIOIOR, string);
                    break;
                }
                case PAYLOAD_PROPERTY: 
                case METADATA_PROPERTY: {
                    break;
                }
                default: {
                    this.ORCRIOHHCCHHRCCRHHOOOOHRCORIOC();
                }
            }
        }
        return cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
    }

    public void HCHOROIRRCCORHROCICIRIIROCHCHR(Object object) {
        this.CROCIIIIHCOHCRHOOCIHCOCRIOHOIR(object);
    }

    public abstract void CROCIIIIHCOHCRHOOCIHCOCRIOHOIR(Object var1);

    public abstract void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ORROHCOIIRHIHRRRICICIHOOCIOIRO var1);

    public void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(String string, byte[] byArray) {
        this.RROHICRRCCIOCCCIOHOHHHIRORHORO(string);
        this.RCIHRICOHHRRCHICIICHOHCCIROROH(byArray);
    }

    public void OIHIOOCCCHCCROOIHIRCOIIRRRHRCC(String string, boolean bl) {
        this.RROHICRRCCIOCCCIOHOHHHIRORHORO(string);
        this.writeBoolean(bl);
    }

    public void HHOCCCOIROCOHRHCHHIIHRHCOHRCCC(String string) {
        this.RROHICRRCCIOCCCIOHOHHHIRORHORO(string);
        this.IIRHHHRCHRCOROOOOIOCRRRCOHOOOC();
    }

    public void OIOOOOOHIHOOOCOOOIOHCIIRROHIOI(String string, String string2) {
        this.RROHICRRCCIOCCCIOHOHHHIRORHORO(string);
        this.writeString(string2);
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, short s2) {
        this.RROHICRRCCIOCCCIOHOHHHIRORHORO(string);
        this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(s2);
    }

    public void ORROHCOIIRHIHRRRICICIHOOCIOIRO(String string, int n) {
        this.RROHICRRCCIOCCCIOHOHHHIRORHORO(string);
        this.RIHOIIRICHOCIOIHRHOICIOICCHIRI(n);
    }

    public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(String string, long l) {
        this.RROHICRRCCIOCCCIOHOHHHIRORHORO(string);
        this.ICRHHCCCCORROROOCRCIROCCRHHCCR(l);
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, BigInteger bigInteger) {
        this.RROHICRRCCIOCCCIOHOHHHIRORHORO(string);
        this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(bigInteger);
    }

    public void ICOIIRIRRICCHHCCHRIHCHIROCOOHO(String string, float f) {
        this.RROHICRRCCIOCCCIOHOHHHIRORHORO(string);
        this.RCHCRROHHCHOCOCRCICIICCICIHRIC(f);
    }

    public void OOOIOHCCCRHHIIRHHIORRIOIRORICO(String string, double d) {
        this.RROHICRRCCIOCCCIOHOHHHIRORHORO(string);
        this.OIOOOOOHIHOOOCOOOIOHCIIRROHIOI(d);
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String string, BigDecimal bigDecimal) {
        this.RROHICRRCCIOCCCIOHOHHHIRORHORO(string);
        this.COIRICIRIIORIRCORHOHICHOHHHRHO(bigDecimal);
    }

    public void RRHCHHCOORORRROOOICCCICRRRIIOH(String string) {
        this.RROHICRRCCIOCCCIOHOHHHIRORHORO(string);
        this.IOOCOROCIHOHRRHRRORCCIRRIRIIHH();
    }

    public void OOICCRCIROCIOIOICOICICCCOORCRI(String string) {
        this.RROHICRRCCIOCCCIOHOHHHIRORHORO(string);
        this.HCCCRIIHOOROCROOIRHIRIOOIHCHCO();
    }

    public void CRHICOOOCRHRIIHHOHHCRHICHIHROC(String string, Object object) {
        this.IHRRIHORRHOCOIOROOCIHROHHCOIRH(string, object);
    }

    public void IHRRIHORRHOCOIOROOCIHROHHCOIRH(String string, Object object) {
        this.RROHICRRCCIOCCCIOHOHHHIRORHORO(string);
        this.CROCIIIIHCOHCRHOOCIHCOCRIOHOIR(object);
    }

    public void COOCRHIIHOICROIRCRCCHORCHCROCR(String string) {
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH) {
        COIRICIRIIORIRCORHOHICHOHHHRHO cOIRICIRIIORIRCORHOHICHOHHHRHO = hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.IIHRCRIHORRIOROCRCROOOIHRIHIHH();
        int n = cOIRICIRIIORIRCORHOHICHOHHHRHO == null ? -1 : cOIRICIRIIORIRCORHOHICHOHHHRHO.id();
        switch (n) {
            case -1: {
                this.COHOICHHCCOCRHIIRHOHOHOOHOCIIC("No current event to copy");
                break;
            }
            case 1: {
                this.HCCCRIIHOOROCROOIRHIRIOOIHCHCO();
                break;
            }
            case 2: {
                this.ORCRIOHHCCHHRCCRHHOOOOHRCORIOC();
                break;
            }
            case 3: {
                this.IOOCOROCIHOHRRHRRORCCIRRIRIIHH();
                break;
            }
            case 4: {
                this.CCCROCOOHCCOCCHCHCRCOHHRIHRORO();
                break;
            }
            case 5: {
                this.RROHICRRCCIOCCCIOHOHHHIRORHORO(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OCHIHHCOCRRCRHOIHOCHCOROICIICI());
                break;
            }
            case 6: {
                this.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH);
                break;
            }
            case 7: {
                this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH);
                break;
            }
            case 8: {
                this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH);
                break;
            }
            case 9: {
                this.writeBoolean(true);
                break;
            }
            case 10: {
                this.writeBoolean(false);
                break;
            }
            case 11: {
                this.IIRHHHRCHRCOROOOOIOCRRRCOHOOOC();
                break;
            }
            case 12: {
                this.CROCIIIIHCOHCRHOOCIHCOCRIOHOIR(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.HOHIICRCHIHRCCROCHRHCHIRHRIOOH());
                break;
            }
            default: {
                throw new IllegalStateException("Internal error: unknown current token, " + (Object)((Object)cOIRICIRIIORIRCORHOHICHOHHHRHO));
            }
        }
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH) {
        COIRICIRIIORIRCORHOHICHOHHHRHO cOIRICIRIIORIRCORHOHICHOHHHRHO = hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.IIHRCRIHORRIOROCRCROOOIHRIHIHH();
        int n = cOIRICIRIIORIRCORHOHICHOHHHRHO == null ? -1 : cOIRICIRIIORIRCORHOHICHOHHHRHO.id();
        switch (n) {
            case -1: {
                this.COHOICHHCCOCRHIIRHOHOHOOHOCIIC("No current event to copy");
                break;
            }
            case 1: {
                this.HCCCRIIHOOROCROOIRHIRIOOIHCHCO();
                break;
            }
            case 2: {
                this.ORCRIOHHCCHHRCCRHHOOOOHRCORIOC();
                break;
            }
            case 3: {
                this.IOOCOROCIHOHRRHRRORCCIRRIRIIHH();
                break;
            }
            case 4: {
                this.CCCROCOOHCCOCCHCHCRCOHHRIHRORO();
                break;
            }
            case 5: {
                this.RROHICRRCCIOCCCIOHOHHHIRORHORO(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OCHIHHCOCRRCRHOIHOCHCOROICIICI());
                break;
            }
            case 6: {
                this.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH);
                break;
            }
            case 7: {
                this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH);
                break;
            }
            case 8: {
                this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH);
                break;
            }
            case 9: {
                this.writeBoolean(true);
                break;
            }
            case 10: {
                this.writeBoolean(false);
                break;
            }
            case 11: {
                this.IIRHHHRCHRCOROOOOIOCRRRCOHOOOC();
                break;
            }
            case 12: {
                this.CROCIIIIHCOHCRHOOCIHCOCRIOHOIR(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.HOHIICRCHIHRCCROCHRHCHIRHRIOOH());
                break;
            }
            default: {
                throw new IllegalStateException("Internal error: unknown current token, " + (Object)((Object)cOIRICIRIIORIRCORHOHICHOHHHRHO));
            }
        }
    }

    public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH) {
        int n;
        COIRICIRIIORIRCORHOHICHOHHHRHO cOIRICIRIIORIRCORHOHICHOHHHRHO = hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.IIHRCRIHORRIOROCRCROOOIHRIHIHH();
        int n2 = n = cOIRICIRIIORIRCORHOHICHOHHHRHO == null ? -1 : cOIRICIRIIORIRCORHOHICHOHHHRHO.id();
        if (n == 5) {
            this.RROHICRRCCIOCCCIOHOHHHIRORHORO(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OCHIHHCOCRRCRHOIHOCHCOROICIICI());
            cOIRICIRIIORIRCORHOHICHOHHHRHO = hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.IRROIIIHHCRRRCCHRRHHIRCHOCRIHI();
            n = cOIRICIRIIORIRCORHOHICHOHHHRHO == null ? -1 : cOIRICIRIIORIRCORHOHICHOHHHRHO.id();
        }
        switch (n) {
            case 1: {
                this.HCCCRIIHOOROCROOIRHIRIOOIHCHCO();
                this.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH);
                return;
            }
            case 3: {
                this.IOOCOROCIHOHRRHRRORCCIRRIRIIHH();
                this.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH);
                return;
            }
        }
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH);
    }

    protected void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH) {
        COIRICIRIIORIRCORHOHICHOHHHRHO cOIRICIRIIORIRCORHOHICHOHHHRHO;
        int n = 1;
        block14: while ((cOIRICIRIIORIRCORHOHICHOHHHRHO = hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.IRROIIIHHCRRRCCHRRHHIRCHOCRIHI()) != null) {
            switch (cOIRICIRIIORIRCORHOHICHOHHHRHO.id()) {
                case 5: {
                    this.RROHICRRCCIOCCCIOHOHHHIRORHORO(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OCHIHHCOCRRCRHOIHOCHCOROICIICI());
                    continue block14;
                }
                case 3: {
                    this.IOOCOROCIHOHRRHRRORCCIRRIRIIHH();
                    ++n;
                    continue block14;
                }
                case 1: {
                    this.HCCCRIIHOOROCROOIRHIRIOOIHCHCO();
                    ++n;
                    continue block14;
                }
                case 4: {
                    this.CCCROCOOHCCOCCHCHCRCOHHRIHRORO();
                    if (--n != 0) continue block14;
                    return;
                }
                case 2: {
                    this.ORCRIOHHCCHHRCCRHHOOOOHRCORIOC();
                    if (--n != 0) continue block14;
                    return;
                }
                case 6: {
                    this.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH);
                    continue block14;
                }
                case 7: {
                    this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH);
                    continue block14;
                }
                case 8: {
                    this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH);
                    continue block14;
                }
                case 9: {
                    this.writeBoolean(true);
                    continue block14;
                }
                case 10: {
                    this.writeBoolean(false);
                    continue block14;
                }
                case 11: {
                    this.IIRHHHRCHRCOROOOOIOCRRRCOHOOOC();
                    continue block14;
                }
                case 12: {
                    this.CROCIIIIHCOHCRHOOCIHCOCRIOHOIR(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.HOHIICRCHIHRCCROCHRHCHIRHRIOOH());
                    continue block14;
                }
            }
            throw new IllegalStateException("Internal error: unknown current token, " + (Object)((Object)cOIRICIRIIORIRCORHOHICHOHHHRHO));
        }
    }

    protected void ICOIIRIRRICCHHCCHRIHCHIROCOOHO(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH) {
        HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.IRIOCICROHIIHRCCHHCRICHHIHHHHC();
        if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO == HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.BIG_DECIMAL) {
            this.COIRICIRIIORIRCORHOHICHOHHHRHO(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.IHIRHCOHROHHCHRCORCRIORCIIICCR());
        } else if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO == HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.FLOAT) {
            this.RCHCRROHHCHOCOCRCICIICCICIHRIC(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.getFloatValue());
        } else {
            this.OIOOOOOHIHOOOCOOOIOHCIIRROHIOI(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.getDoubleValue());
        }
    }

    protected void HRIIORRRCCIIHRRIOHOHHIHROCIOHI(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH) {
        Number number = hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.HOIRHOCCIOIIRRORIRCHCRORIIHRRI();
        if (number instanceof BigDecimal) {
            this.COIRICIRIIORIRCORHOHICHOHHHRHO((BigDecimal)number);
        } else if (number instanceof Double) {
            this.OIOOOOOHIHOOOCOOOIOHCIIRROHIOI(number.doubleValue());
        } else {
            this.RCHCRROHHCHOCOCRCICIICCICIHRIC(number.floatValue());
        }
    }

    protected void OOOIOHCCCRHHIIRHHIORRIOIRORICO(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH) {
        HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.IRIOCICROHIIHRCCHHCRICHHIHHHHC();
        if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO == HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.INT) {
            this.RIHOIIRICHOCIOIHRHOICIOICCHIRI(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OHCOOROCHRHIOHIIOHRHCIOHIIRCII());
        } else if (oOCOIOIHCHOOHHROIHHRIRHIOCCOHO == HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.LONG) {
            this.ICRHHCCCCORROROOCRCIROCCRHHCCR(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.getLongValue());
        } else {
            this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.RIICIRRIIIOOCHORRHCCROCRRIROIC());
        }
    }

    protected void CRIHCRIRROOHHOHCCHOCIICHHIRRHR(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH) {
        if (hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CRHHCRROHIIRIHCHCHCORIOICRHROO()) {
            this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.RCHOICIRHRRHCIHRIRICICORCICOCR(), hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.IHROIIRRORICRIROIIOIRROIOCCHOR(), hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOOICHIOCIROORCOIIRIHHHCHOHHOI());
        } else {
            this.writeString(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.getText());
        }
    }

    @Override
    public abstract void flush();

    public abstract boolean isClosed();

    @Override
    public abstract void close();

    protected void COHOICHHCCOCRHIIRHOHOHOOHOCIIC(String string) {
        throw new RRHICHRIRRRCORIIIOICHIOIROCCRO(string, this);
    }

    protected final void ORCIIICIIROHRCIIOCROOHIOHIRRCR() {
        IHRRIHORRHOCOIOROOCIHROHHCOIRH.ORIRCHCOOCCROORCOCHHICCIOHOHCR();
    }

    protected void OOORRIIHOHRCOCRICHRHROCOHHRCOR() {
        throw new UnsupportedOperationException("Operation not supported by generator of type " + this.getClass().getName());
    }

    protected final void HRIOHIIRHHRHHCRORHHIIIICCRRICC(int n, int n2, int n3) {
        if (n2 < 0 || n2 + n3 > n) {
            throw new IllegalArgumentException(String.format("invalid argument(s) (offset=%d, length=%d) for input array of %d element", n2, n3, n));
        }
    }

    protected void IRRRICRICIOHRRICOROHRIRIHRIOOI(Object object) {
        if (object == null) {
            this.IIRHHHRCHRCOROOOOIOCRRRCOHOOOC();
            return;
        }
        if (object instanceof String) {
            this.writeString((String)object);
            return;
        }
        if (object instanceof Number) {
            Number number = (Number)object;
            if (number instanceof Integer) {
                this.RIHOIIRICHOCIOIHRHOICIOICCHIRI(number.intValue());
                return;
            }
            if (number instanceof Long) {
                this.ICRHHCCCCORROROOCRCIROCCRHHCCR(number.longValue());
                return;
            }
            if (number instanceof Double) {
                this.OIOOOOOHIHOOOCOOOIOHCIIRROHIOI(number.doubleValue());
                return;
            }
            if (number instanceof Float) {
                this.RCHCRROHHCHOCOCRCICIICCICIHRIC(number.floatValue());
                return;
            }
            if (number instanceof Short) {
                this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(number.shortValue());
                return;
            }
            if (number instanceof Byte) {
                this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(number.byteValue());
                return;
            }
            if (number instanceof BigInteger) {
                this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((BigInteger)number);
                return;
            }
            if (number instanceof BigDecimal) {
                this.COIRICIRIIORIRCORHOHICHOHHHRHO((BigDecimal)number);
                return;
            }
            if (number instanceof AtomicInteger) {
                this.RIHOIIRICHOCIOIHRHOICIOICCHIRI(((AtomicInteger)number).get());
                return;
            }
            if (number instanceof AtomicLong) {
                this.ICRHHCCCCORROROOCRCIROCCRHHCCR(((AtomicLong)number).get());
                return;
            }
        } else {
            if (object instanceof byte[]) {
                this.RCIHRICOHHRRCHICIICHOHCCIROROH((byte[])object);
                return;
            }
            if (object instanceof Boolean) {
                this.writeBoolean((Boolean)object);
                return;
            }
            if (object instanceof AtomicBoolean) {
                this.writeBoolean(((AtomicBoolean)object).get());
                return;
            }
        }
        throw new IllegalStateException("No ObjectCodec defined for the generator, can only serialize simple wrapper types (type passed " + object.getClass().getName() + ")");
    }

    static {
    }

    public static enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        AUTO_CLOSE_TARGET(true),
        AUTO_CLOSE_JSON_CONTENT(true),
        FLUSH_PASSED_TO_STREAM(true),
        QUOTE_FIELD_NAMES(true),
        QUOTE_NON_NUMERIC_NUMBERS(true),
        ESCAPE_NON_ASCII(false),
        WRITE_NUMBERS_AS_STRINGS(false),
        WRITE_BIGDECIMAL_AS_PLAIN(false),
        STRICT_DUPLICATE_DETECTION(false),
        IGNORE_UNKNOWN(false),
        USE_FAST_DOUBLE_WRITER(false),
        WRITE_HEX_UPPER_CASE(true);

        private final boolean _defaultState;
        private final int _mask;

        public static int collectDefaults() {
            int n = 0;
            for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC : CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.values()) {
                if (!cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.enabledByDefault()) continue;
                n |= cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getMask();
            }
            return n;
        }

        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(boolean bl) {
            this._defaultState = bl;
            this._mask = 1 << this.ordinal();
        }

        public boolean enabledByDefault() {
            return this._defaultState;
        }

        public boolean enabledIn(int n) {
            return (n & this._mask) != 0;
        }

        public int getMask() {
            return this._mask;
        }

        static {
        }
    }
}

