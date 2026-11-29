/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.hash.Hashing
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.common.hash.Hashing;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.util.COIRICIRIIORIRCORHOHICHOHHHRHO;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.nio.ByteBuffer;
import java.nio.ShortBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.Random;
import java.util.UUID;
import java.util.function.Supplier;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import lombok.Generated;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<AudioInputStream> {
    final private com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CICCIROOCIOIIORRRHHHHHHRIRRRIC;
    final private com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CICICIOHICHIICHOOIHCIRCCCRHRRO;
    private AudioFormat OHHROIOIIHRRHCIIOIRHOROCHHORCC;
    private byte[] data;
    final private File CIOIRRCHICOCIICRRIORRORRIICIRC;
    private boolean supported = true;
    private long duration;
    private long position = 0L;

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(File file, String string, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2) {
        super(file, string, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        this.CICCIROOCIOIIORRRHHHHHHRIRRRIC = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
        this.CICICIOHICHIICHOOIHCIRCCCRHRRO = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2;
        File file2 = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IHIHROICRRHCROCIIIOOHIIHICORIH(UUID.fromString(this.COIHRICORCRHCHRCIRCHRIRRRRICIH));
        this.CIOIRRCHICOCIICRRIORRORRIICIRC = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2.OIHCCHOIIHRHRORIORHCHIRROOHCHI().contains(file2.getName()) ? new File(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO2.HOORCCRHHIHHHCRCCCRIIIHIHCCHIO(), file2.getName()) : file2;
        this.init();
        this.IRHCHICHICRCCHRCIIHHCOOIOHIHRI();
    }

    @Override
    public void HHHICCOCCOHIICCHRIHIOOOHHHROHH(String string) {
        boolean bl = !Objects.equals(this.key, string);
        super.HHHICCOCCOHIICCHRIHIOOOHHHROHH(string);
        if (bl) {
            try {
                this.IRHCHICHICRCCHRCIIHHCOOIOHIHRI();
                com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RRCCRROCIICRHCOCCCRIIHROHOOIRC();
                this.play();
            }
            catch (IOException iOException) {
                throw new RuntimeException(iOException);
            }
        }
    }

    @Override
    public String getName() {
        return this.CIOIRRCHICOCIICRRIORRORRIICIRC.getName();
    }

    @Override
    public boolean isValid() {
        return this.supported && this.CIOIRRCHICOCIICRRIORRORRIICIRC != null && this.CIOIRRCHICOCIICRRIORRORRIICIRC.isFile();
    }

    @Override
    protected void createSource() {
        super.createSource();
    }

    private void RRIIHIRHRCOROIRHHIRRIROHCOCRRH(Supplier<AudioInputStream> supplier) {
        File file = new File(this.OROOIOCIIOOCHIRHCHCHIOIHRIIOIR, "audio_cache");
        file.mkdirs();
        File file2 = new File(file, this.getHash() + ".json");
        if (file2.isFile()) {
            JsonObject jsonObject = COIRICIRIIORIRCORHOHICHOHHHRHO.HHRIOCCICHIOHOHCRRCIOOCCHCOICI.fromJson((Reader)new FileReader(file2), JsonObject.class);
            this.duration = jsonObject.get("duration").getAsLong();
            return;
        }
        try (Object object = supplier.get();){
            float f = this.OHHROIOIIHRRHCIIOIRHOROCHHORCC.getFrameRate() / 1000.0f;
            long l = 0L;
            if (((AudioInputStream)object).getFrameLength() != -1L) {
                this.duration = (long)((double)((AudioInputStream)object).getFrameLength() / (double)f);
            } else {
                int n;
                byte[] byArray = new byte[4096];
                while ((n = ((AudioInputStream)object).read(byArray)) != -1) {
                    l += (long)n;
                }
                this.duration = (long)((double)l / (double)this.ORORHRORHHRCRHHRCCHHHICRHRRRCO.getChannels() / (double)this.ORORHRORHHRCRHHRCCHHHICRHRRRCO.getBytesPerSample() / (double)f);
            }
        }
        object = new JsonObject();
        ((JsonObject)object).addProperty("duration", this.duration);
        try (FileWriter fileWriter = new FileWriter(file2);){
            COIRICIRIIORIRCORHOHICHOHHHRHO.HHRIOCCICHIOHOHCRRCIOOCCHCOICI.toJson((JsonElement)object, (Appendable)fileWriter);
        }
    }

    @Override
    protected void init() {
        super.init();
        if (!this.isValid()) {
            return;
        }
        this.data = new byte[this.frameSize * this.OHHROIOIIHRRHCIIOIRHOROCHHORCC.getChannels() * (this.OHHROIOIIHRRHCIIOIRHOROCHHORCC.getSampleSizeInBits() / 8)];
        this.RRIIHIRHRCOROIRHHIRRIROHCOCRRH(this::IRHCCOORRRHCRROIRRHOOCRCCHCOCO);
    }

    protected AudioInputStream IRHCCOORRRHCRROIRRHOOCRCCHCOCO() {
        try {
            AudioInputStream audioInputStream = AudioSystem.getAudioInputStream(this.CIOIRRCHICOCIICRRIORRORRIICIRC);
            this.OHHROIOIIHRRHCIIOIRHOROCHHORCC = audioInputStream.getFormat();
            if (this.OHHROIOIIHRRHCIIOIRHOROCHHORCC.getEncoding() != AudioFormat.Encoding.PCM_SIGNED || this.OHHROIOIIHRRHCIIOIRHOROCHHORCC.isBigEndian() || this.OHHROIOIIHRRHCIIOIRHOROCHHORCC.getSampleSizeInBits() > 16) {
                int n = this.OHHROIOIIHRRHCIIOIRHOROCHHORCC.getChannels() == -1 ? 2 : this.OHHROIOIIHRRHCIIOIRHOROCHHORCC.getChannels();
                this.OHHROIOIIHRRHCIIOIRHOROCHHORCC = new AudioFormat(AudioFormat.Encoding.PCM_SIGNED, this.OHHROIOIIHRRHCIIOIRHOROCHHORCC.getSampleRate(), 16, n, n * 2, this.OHHROIOIIHRRHCIIOIRHOROCHHORCC.getSampleRate(), false);
                audioInputStream = AudioSystem.getAudioInputStream(this.OHHROIOIIHRRHCIIOIRHOROCHHORCC, audioInputStream);
            }
            this.position = 0L;
            return audioInputStream;
        }
        catch (Exception exception) {
            this.supported = false;
            throw new RuntimeException(exception);
        }
    }

    @Override
    protected com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HOCCORRCHOOHRIIRIHHIRROOHHICHR() {
        return com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getFormat(this.OHHROIOIIHRRHCIIOIRHOROCHHORCC.getChannels(), this.OHHROIOIIHRRHCIIOIRHOROCHHORCC.getSampleSizeInBits() / 8);
    }

    @Override
    protected int CRIHCOHCIICHHRCIHIHCRCORHOOOOR() {
        return (int)this.OHHROIOIIHRRHCIIOIRHOROCHHORCC.getSampleRate();
    }

    @Override
    protected int HCIIHOHRHCIORCCHRROIHHRIOOIIOR() {
        return 1024;
    }

    @Override
    protected String IOIRRIOORHRCHIHRHRCHCIHCCCROCO() {
        byte[] byArray = this.COIHRICORCRHCHRCIRCHRIRRRRICIH.getBytes(StandardCharsets.UTF_8);
        byte[] byArray2 = new byte[(int)Math.min(4096L, this.CIOIRRCHICOCIICRRIORRORRIICIRC.length()) + byArray.length];
        System.arraycopy(byArray, 0, byArray2, 0, byArray.length);
        try (FileInputStream fileInputStream = new FileInputStream(this.CIOIRRCHICOCIICRRIORRORRIICIRC);){
            ((InputStream)fileInputStream).read(byArray2, byArray.length, byArray2.length - byArray.length);
        }
        return Hashing.md5().hashBytes(byArray2).toString();
    }

    protected void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(AudioInputStream audioInputStream) {
        long l;
        int n;
        long l2 = this.data.length;
        for (l = 0L; l < l2; l += (long)n) {
            int n2 = (int)Math.min((long)this.data.length, l2 - l);
            n = audioInputStream.read(this.data, 0, n2);
            if (n != -1) continue;
            this.HIHRCOCCIOCIIRIOOIIIRHCCCRHHCI(true);
            break;
        }
        this.position += l;
    }

    @Override
    protected void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(AudioInputStream audioInputStream, ByteBuffer byteBuffer, ShortBuffer shortBuffer) {
        int n = audioInputStream.read(this.data);
        if (n == -1) {
            this.HIHRCOCCIOCIIRIOOIIIRHCCCRHHCI(true);
            return;
        }
        this.position += (long)n;
        if (this.key != null) {
            Random random = new Random((long)this.key.hashCode() + this.position);
            for (int i = 0; i < this.data.length; ++i) {
                this.data[i] = (byte)(this.data[i] + random.nextInt(256) - 128);
            }
        }
        byteBuffer.clear();
        byteBuffer.put(this.data);
        byteBuffer.flip();
        shortBuffer.clear();
        shortBuffer.put(byteBuffer.asShortBuffer());
        shortBuffer.flip();
    }

    @Override
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<AudioInputStream> CIROCCCCRICIRCHCRRIHCCOIRRIRCC() {
        return new CRRRHIIOROHIIOHRHHHRHOHIHCROHC(this.OROOIOCIIOOCHIRHCHCHIOIHRIIOIR, this.OCHOOROOOHICHRIIIHIOIIHCOCHOHC, this.CHIHOIHHIOOOICICIIHRCHRIIOCCRR, this.CICCIROOCIOIIORRRHHHHHHRIRRRIC, this.CICICIOHICHIICHOOIHCIRCCCRHRRO);
    }

    @Override
    @Generated
    public long IRCHIHICCOCIROHHOORRRRIROIICIO() {
        return this.duration;
    }

    @Override
    protected void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(InputStream inputStream, ByteBuffer byteBuffer, ShortBuffer shortBuffer) {
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((AudioInputStream)inputStream, byteBuffer, shortBuffer);
    }

    @Override
    protected void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(InputStream inputStream) {
        this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((AudioInputStream)inputStream);
    }

    @Override
    protected InputStream CCOOCHHRORCHHRCCCIIIOCORHRRRII() {
        return this.IRHCCOORRRHCRROIRRHOOCRCCHCOCO();
    }
}

