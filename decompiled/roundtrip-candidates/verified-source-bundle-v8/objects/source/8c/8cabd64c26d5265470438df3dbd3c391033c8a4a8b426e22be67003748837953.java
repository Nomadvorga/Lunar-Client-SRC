/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  org.lwjgl.openal.AL10
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.io.EOFException;
import java.io.File;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import lombok.Generated;
import org.lwjgl.actually3.BufferUtils;
import org.lwjgl.openal.AL10;

public abstract class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<T extends InputStream> {
    private static final int IHHCOCOHORRIRIHHRCOCOHIHOCOIIR = 4;
    private int CHOCRCIIHHCOIIOCRCHOIRHCRICIRH;
    private final int[] IHOHRCROOICHHHHIRHRRHHCCCIRIRH = new int[4];
    protected final String OCHOOROOOHICHRIIIHIOIIHCOCHOHC;
    protected final String COIHRICORCRHCHRCIRCHRIRRRRICIH;
    protected final File OROOIOCIIOOCHIRHCHCHIOIHRIIOIR;
    protected T ICHOOHROOCRRORIHRIHHRIOIICCOHC;
    protected com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC ORORHRORHHRCRHHRCCHHHICRHRRRCO;
    protected int frequency;
    protected int frameSize;
    private long time = 0L;
    private long HRICCHHCCRHOCHIOOCRHOIRORRHORH = 0L;
    private double IRHOCCOHRHOROCIRORRORRHIOIHIIC = 1.0;
    private boolean paused = false;
    protected ByteBuffer IIIHHCOHCCOORIIOORCHICCOHIIHCI;
    protected ShortBuffer IROOHRCHCRHRCRRCHHRCHOOICORHOC;
    protected ShortBuffer HCOOHIRORIHOROIRIOIIHRCRIIIHCH;
    private List<Float> HRRCCOOOOCIIORIIROCIRICHIOHRCI;
    protected final com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CHIHOIHHIOOOICICIIHRCHRIIOCCRR;
    private String hash;
    protected String key;
    private boolean HICCRHCCCCRIHIOCHIOIOHRCHHCIIR = false;
    private boolean eof = false;
    private float volume = 1.0f;

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(File file, String string, com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        super();
        this.OROOIOCIIOOCHIRHCHCHIOIHRIIOIR = file;
        this.OCHOOROOOHICHRIIIHIOIIHCOCHOHC = string;
        this.COIHRICORCRHCHRCIRCHRIRRRRICIH = string.split("://")[1];
        this.CHIHOIHHIOOOICICIIHRCHRIIOCCRR = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
    }

    public boolean isValid() {
        return true;
    }

    protected void init() {
        if (!this.isValid()) {
            return;
        }
        try {
            this.ICHOOHROOCRRORIHRIHHRIOIICCOHC = this.CCOOCHHRORCHHRCCCIIIOCORHRRRII();
        }
        catch (RuntimeException runtimeException) {
            return;
        }
        this.ORORHRORHHRCRHHRCCHHHICRHRRRCO = this.HOCCORRCHOOHRIIRIHHIRROOHHICHR();
        this.frequency = this.CRIHCOHCIICHHRCIHIHCRCORHOOOOR();
        this.frameSize = this.HCIIHOHRHCIORCCHRROIHHRIOOIIOR();
        this.hash = this.IOIRRIOORHRCHIHRHRCHCIHCCCROCO();
        this.HIHRCOCCIOCIIRIOOIIIRHCCCRHHCI(false);
        int n = this.frameSize * this.ORORHRORHHRCRHHRCCHHHICRHRRRCO.getChannels() * this.ORORHRORHHRCRHHRCCHHHICRHRRRCO.getBytesPerSample();
        this.IIIHHCOHCCOORIIOORCHICCOHIIHCI = BufferUtils.createByteBuffer(n);
        this.IROOHRCHCRHRCRRCHHRCHOOICORHOC = BufferUtils.createShortBuffer(n);
        this.HCOOHIRORIHOROIRIOIIHRCRIIIHCH = BufferUtils.createShortBuffer(n);
    }

    protected void IRHCHICHICRCCHRCIIHHCOOIOHIHRI() {
        if (!this.isValid()) {
            return;
        }
        this.HRRCCOOOOCIIORIIROCIRICHIOHRCI = this.CHIHOIHHIOOOICICIIHRCHRIIOCCRR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.hash, this);
    }

    public List<Float> ICOCRHHOICOHICRORCCCCOORHOIROC() {
        try (T t2 = this.CCOOCHHRORCHHRCCCIIIOCORHRRRII();){
            ArrayList<Float> arrayList = new ArrayList<Float>();
            float f = (float)Math.pow(2.0, this.ORORHRORHHRCRHHRCCHHHICRHRRRCO.getBytesPerSample() * 8 - 1);
            while (true) {
                try {
                    this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(t2, this.IIIHHCOHCCOORIIOORCHICCOHIIHCI, this.IROOHRCHCRHRCRRCHHRCHOOICORHOC);
                }
                catch (EOFException eOFException) {
                    break;
                }
                long l = 0L;
                long l2 = this.IROOHRCHCRHRCRRCHHRCHOOICORHOC.remaining();
                if (l2 <= 0L) break;
                int n = 0;
                while ((long)n < l2) {
                    l += (long)Math.abs(this.IROOHRCHCRHRCRRCHHRCHOOICORHOC.get());
                    ++n;
                }
                float f2 = (float)l / (float)l2;
                arrayList.add(Float.valueOf(f2 / f));
            }
            ArrayList<Float> arrayList2 = arrayList;
            return arrayList2;
        }
    }

    static void IOICOHICHOIIIIHICRHOCHHICIHRRH() {
        int n = AL10.alGetError();
        if (n != 0) {
            throw new RuntimeException(AL10.alGetString((int)n));
        }
    }

    protected void createSource() {
        this.CHOCRCIIHHCOIIOCRCHOIRHCRICIRH = AL10.alGenSources();
        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IOICOHICHOIIIIHICRHOCHHICIHRRH();
        for (int i = 0; i < 4; ++i) {
            this.IHOHRCROOICHHHHIRHRRHHCCCIRIRH[i] = AL10.alGenBuffers();
            OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IOICOHICHOIIIIHICRHOCHHICIHRRH();
        }
    }

    protected abstract T CCOOCHHRORCHHRCCCIIIOCORHRRRII();

    protected abstract com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HOCCORRCHOOHRIIRIHHIRROOHHICHR();

    protected abstract int CRIHCOHCIICHHRCIHIHCRCORHOOOOR();

    protected abstract int HCIIHOHRHCIORCCHRROIHHRIOOIIOR();

    protected abstract String IOIRRIOORHRCHIHRHRCHCIHCCCROCO();

    public abstract long IRCHIHICCOCIROHHOORRRRIROIICIO();

    public abstract String getName();

    public float ICOHOIROCCIOHOCHHCROOORRIORORO() {
        return (float)this.frequency / (float)this.frameSize;
    }

    public void RHOOCIRCIOICHIOOOCHOIHRRROIIOC(float f) {
        this.volume = f;
        if (this.CHOCRCIIHHCOIIOCRCHOIRHCRICIRH != 0) {
            AL10.alSourcef((int)this.CHOCRCIIHHCOIIOCRCHOIRHCRICIRH, (int)4106, (float)Math.min(1.0f, f));
        }
    }

    public void CORCRIRHROCICICHRHCIRCIHRHCIIO(double d) {
        if (this.CHOCRCIIHHCOIIOCRCHOIRHCRICIRH != 0 && this.IRHOCCOHRHOROCIRORRORRHIOIHIIC != d) {
            this.IRHOCCOHRHOROCIRORRORRHIOIHIIC = d;
            AL10.alSourcef((int)this.CHOCRCIIHHCOIIOCRCHOIRHCRICIRH, (int)4099, (float)((float)d));
        }
    }

    public void play() {
        if (!this.isValid()) {
            return;
        }
        if (this.IIIHHCOHCCOORIIOORCHICCOHIIHCI == null) {
            this.init();
        }
        if (this.CHOCRCIIHHCOIIOCRCHOIRHCRICIRH == 0) {
            this.createSource();
        }
        if (this.ICHOOHROOCRRORIHRIHHRIOIICCOHC != null) {
            ((InputStream)this.ICHOOHROOCRRORIHRIHHRIOIICCOHC).close();
        }
        try {
            this.ICHOOHROOCRRORIHRIHHRIOIICCOHC = this.CCOOCHHRORCHHRCCCIIIOCORHRRRII();
        }
        catch (RuntimeException runtimeException) {
            runtimeException.printStackTrace();
            return;
        }
        this.HIHRCOCCIOCIIRIOOIIIRHCCCRHHCI(false);
        this.time = 0L;
        this.HRICCHHCCRHOCHIOOCRHOIRORRHORH = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getRealSystemTime();
        this.IRHOCCOHRHOROCIRORRORRHIOIHIIC = 1.0;
        AL10.alSourcei((int)this.CHOCRCIIHHCOIIOCRCHOIRHCRICIRH, (int)514, (int)1);
        AL10.alDistanceModel((int)0);
        AL10.alListener3f((int)4100, (float)0.0f, (float)0.0f, (float)0.0f);
        AL10.alSourcef((int)this.CHOCRCIIHHCOIIOCRCHOIRHCRICIRH, (int)4110, (float)1.0f);
        AL10.alSourcef((int)this.CHOCRCIIHHCOIIOCRCHOIRHCRICIRH, (int)4106, (float)0.0f);
        this.paused = true;
    }

    public void stop() {
        if (this.ICHOOHROOCRRORIHRIHHRIOIICCOHC == null) {
            return;
        }
        AL10.alSourceStop((int)this.CHOCRCIIHHCOIIOCRCHOIRHCRICIRH);
        int n = AL10.alGetSourcei((int)this.CHOCRCIIHHCOIIOCRCHOIRHCRICIRH, (int)4118);
        for (int i = 0; i < n; ++i) {
            AL10.alSourceUnqueueBuffers((int)this.CHOCRCIIHHCOIIOCRCHOIRHCRICIRH);
        }
        ((InputStream)this.ICHOOHROOCRRORIHRIHHRIOIICCOHC).close();
        this.ICHOOHROOCRRORIHRIHHRIOIICCOHC = null;
        this.HIHRCOCCIOCIIRIOOIIIRHCCCRHHCI(true);
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2, boolean bl) {
        int n;
        int n2;
        if (this.CHOCRCIIHHCOIIOCRCHOIRHCRICIRH == 0 || this.ICHOOHROOCRRORIHRIHHRIOIICCOHC == null) {
            return;
        }
        if (bl) {
            this.paused = false;
            if (!oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2.IORCCIORCOCIHCICIRRIROIHHROIHR().ICHOIICHHIRCHIRCOIICRIIHRHOCCI()) {
                return;
            }
        } else {
            int n3 = n2 = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2.CCHRRIRROICCRCOCOICCORHRHORIHR() || oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIIRRCICIRRRRCCCRCROCOHRHRHORO() || com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CHIRIIHCCIHHROOCIOIIHOOOCORRII() ? 1 : 0;
            if (this.paused != n2) {
                this.paused = n2;
                if (this.paused) {
                    AL10.alSourcePause((int)this.CHOCRCIIHHCOIIOCRCHOIRHCRICIRH);
                } else {
                    AL10.alSourcePlay((int)this.CHOCRCIIHHCOIIOCRCHOIRHCRICIRH);
                }
            }
        }
        if ((n2 = AL10.alGetSourcei((int)this.CHOCRCIIHHCOIIOCRCHOIRHCRICIRH, (int)4112)) != 4114 && !this.paused && !this.eof) {
            AL10.alSourcePlay((int)this.CHOCRCIIHHCOIIOCRCHOIRHCRICIRH);
        } else if (this.eof && n2 == 4114) {
            AL10.alSourceStop((int)this.CHOCRCIIHHCOIIOCRCHOIRHCRICIRH);
        }
        this.RRHOROCHIOOIOIIICCOHHHCHOCOCRH(true);
        if (!bl) {
            long l = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getRealSystemTime();
            if (!this.paused) {
                this.COCICIOHOOIIHHHIRCHORHIIHOHRIR((long)((double)(l - this.HRICCHHCCRHOCHIOOCRHOIRORRHORH) * this.IRHOCCOHRHOROCIRORRORRHIOIHIIC));
            } else {
                this.HRICCHHCCRHOCHIOOCRHOIRORRHORH = l;
                return;
            }
        }
        int n4 = AL10.alGetSourcei((int)this.CHOCRCIIHHCOIIOCRCHOIRHCRICIRH, (int)4118);
        for (n = 0; n < n4; ++n) {
            this.OOHIORROICIOOIIORRHRCHIHCRCIHR(AL10.alSourceUnqueueBuffers((int)this.CHOCRCIIHHCOIIOCRCHOIRHCRICIRH));
        }
        n = AL10.alGetSourcei((int)this.CHOCRCIIHHCOIIOCRCHOIRHCRICIRH, (int)4117);
        if (n == 0) {
            for (int n5 : this.IHOHRCROOICHHHHIRHRRHHCCCIRIRH) {
                this.OOHIORROICIOOIIORRHRCHIHCRCIHR(n5);
            }
        }
    }

    public void COCICIOHOOIIHHHIRCHORHIIHOHRIR(long l) {
        this.time += l;
        this.HRICCHHCCRHOCHIOOCRHOIRORRHORH = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getRealSystemTime();
    }

    public void skip(long l) {
        if (this.eof || this.ICHOOHROOCRRORIHRIHHRIOIICCOHC == null) {
            return;
        }
        this.time += l;
        long l2 = l * (long)this.frequency / 1000L;
        for (long i = 0L; i <= l2 - (long)this.frameSize && !this.eof; i += (long)this.frameSize) {
            try {
                this.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(this.ICHOOHROOCRRORIHRIHHRIOIICCOHC);
                continue;
            }
            catch (EOFException eOFException) {
                this.HIHRCOCCIOCIIRIOOIIIRHCCCRHHCI(true);
                return;
            }
        }
    }

    protected abstract void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(T var1);

    private void OOHIORROICIOOIIORRHRCHIHCRCIHR(int n) {
        if (this.eof) {
            return;
        }
        try {
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.ICHOOHROOCRRORIHRIHHRIOIICCOHC, this.IIIHHCOHCCOORIIOORCHICCOHIIHCI, this.IROOHRCHCRHRCRRCHHRCHOOICORHOC);
        }
        catch (EOFException eOFException) {
            this.HIHRCOCCIOCIIRIOOIIIRHCCCRHHCI(true);
            return;
        }
        ShortBuffer shortBuffer = this.IROOHRCHCRHRCRRCHHRCHOOICORHOC;
        if (this.volume > 1.0f) {
            while (shortBuffer.remaining() >= 1) {
                short s2 = shortBuffer.get();
                int n2 = (int)((float)s2 * this.volume);
                if (n2 > Short.MAX_VALUE) {
                    n2 = Short.MAX_VALUE;
                } else if (n2 < Short.MIN_VALUE) {
                    n2 = Short.MIN_VALUE;
                }
                this.HCOOHIRORIHOROIRIOIIHRCRIIIHCH.put((short)n2);
            }
            shortBuffer.flip();
            this.HCOOHIRORIHOROIRIOIIHRCRIIIHCH.flip();
            shortBuffer = this.HCOOHIRORIHOROIRIOIIHRCRIIIHCH;
        }
        AL10.alBufferData((int)n, (int)this.ORORHRORHHRCRHHRCCHHHICRHRRRCO.getAlFormat(), (ShortBuffer)shortBuffer, (int)this.frequency);
        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IOICOHICHOIIIIHICRHOCHHICIHRRH();
        AL10.alSourceQueueBuffers((int)this.CHOCRCIIHHCOIIOCRCHOIRHCRICIRH, (int)n);
        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IOICOHICHOIIIIHICRHOCHHICIHRRH();
    }

    protected abstract void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(T var1, ByteBuffer var2, ShortBuffer var3);

    public void cleanup() {
        if (this.ICHOOHROOCRRORIHRIHHRIOIICCOHC == null) {
            return;
        }
        this.stop();
        AL10.alDeleteSources((int)this.CHOCRCIIHHCOIIOCRCHOIRHCRICIRH);
        for (int n : this.IHOHRCROOICHHHHIRHRRHHCCCIRIRH) {
            AL10.alDeleteBuffers((int)n);
        }
        this.CHOCRCIIHHCOIIOCRCHOIRHCRICIRH = 0;
    }

    public abstract OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<T> CIROCCCCRICIRCHCRRIHCCOIRRIRCC();

    public void reload() {
        this.CHOCRCIIHHCOIIOCRCHOIRHCRICIRH = 0;
        this.play();
    }

    @Generated
    public long getTime() {
        return this.time;
    }

    @Generated
    public double RCIHIROOHIHOIHCCRHOOCCIRRHOOOO() {
        return this.IRHOCCOHRHOROCIRORRORRHIOIHIIC;
    }

    @Generated
    public List<Float> CCRCIROOIHOIHCOCRCHHCHIOOHIHRI() {
        return this.HRRCCOOOOCIIORIIROCIRICHIOHRCI;
    }

    @Generated
    public String getHash() {
        return this.hash;
    }

    @Generated
    public String getKey() {
        return this.key;
    }

    @Generated
    public void HHHICCOCCOHIICCHRIHIOOOHHHROHH(String string) {
        this.key = string;
    }

    @Generated
    public void RRHOROCHIOOIOIIICCOHHHCHOCOCRH(boolean bl) {
        this.HICCRHCCCCRIHIOCHIOIOHRCHHCIIR = bl;
    }

    @Generated
    public boolean HIIRRCICORROIHCHHIIRRCCCCIOOHI() {
        return this.HICCRHCCCCRIHIOCHIOIOHRCHHCIIR;
    }

    @Generated
    public void HIHRCOCCIOCIIRIOOIIIRHCCCRHHCI(boolean bl) {
        this.eof = bl;
    }

    public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends TypeAdapter<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<?>> {
        private final com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OOROICCRRHCOCHCOHHRCCROHOICRHI;

        public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonWriter jsonWriter, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<?> oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
            jsonWriter.value(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OCHOOROOOHICHRIIIHIOIIHCOCHOHC);
        }

        public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<?> HHRORCOIORCORROCIRORIIOROOCOHC(JsonReader jsonReader) {
            String string = jsonReader.nextString();
            String string2 = string.split("://")[0];
            if (string2.equals("media")) {
                return new CRRRHIIOROHIIOHRHHHRHOHIHCROHC(this.OOROICCRRHCOCHCOHHRCCROHOICRHI.RIROCIIRIHIOHRCCCHHHHCICOCRHRR(), string, this.OOROICCRRHCOCHCOHHRCCROHOICRHI.OOIOOHOHHRHCHHHIIOHCOCORRRIOOR(), this.OOROICCRRHCOCHCOHHRCCROHOICRHI.ROCHOIOCCHHCHOICCRRRIOCIHOCRHO().CIRCCHHCOHROOCROORIRCCIRIHIRCI(), this.OOROICCRRHCOCHCOHHRCCROHOICRHI.HROOIOOHIROOHOHCIIRRCRIHIOOHRR());
            }
            return new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(this.OOROICCRRHCOCHCOHHRCCROHOICRHI.RIROCIIRIHIOHRCCCHHHHCICOCRHRR(), string, this.OOROICCRRHCOCHCOHHRCCROHOICRHI.OOIOOHOHHRHCHHHIIOHCOCORRRIOOR(), this.OOROICCRRHCOCHCOHHRCCROHOICRHI.COIRICIRIIORIRCORHOHICHOHHHRHO(UUID.fromString(string2)));
        }

        @Generated
        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
            super();
            this.OOROICCRRHCOCHCOHHRCCROHOICRHI = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
        }

        @Override
        public /* synthetic */ Object read(JsonReader jsonReader) {
            return this.HHRORCOIORCORROCIRORIIOROOCOHC(jsonReader);
        }

        @Override
        public /* synthetic */ void write(JsonWriter jsonWriter, Object object) {
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(jsonWriter, (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)object);
        }
    }
}

