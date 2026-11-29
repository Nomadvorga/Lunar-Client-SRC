/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.util.opus.Opus
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.ORROHCOIIRHIHRRRICICIHOOCIOIRO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.util.RHOOCIRCIOICHIOOOCHOIHRRROIIOC;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;
import java.util.Arrays;
import org.lwjgl.actually3.BufferUtils;
import org.lwjgl.util.opus.Opus;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
extends CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    private static final com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RIOCORIHIIOCCOCOHHCHCROICIHIOI = com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.MONO16;
    private static final int RHHRRIOHCOCOICOCCCIOCHHHIIOOOR = 48000;
    private static final int RICOCHHRCOHIOHCRRHCCIRRCIROIIR = 20;
    private Process COOOCIIIOIROCROHIIIIHOOCOIROCH;

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
        super();
        this.OHRRHCRORRCHRIRICIRHHRHROOIIHR.IRRRHCCICRHCRIOOCIRHRIHHORHORI(RIOCORIHIIOCCOCOHHCHCROICIHIOI.getChannels());
        this.OHRRHCRORRCHRIRICIRHHRHROOIIHR.OCRRHOIHRICOCOOCCCCRCRRORRRIRR(48000);
        this.OHRRHCRORRCHRIRICIRHHRHROOIIHR.setFrameSize((int)((double)this.OHRRHCRORRCHRIRICIRHHRHROOIIHR.getFrequency() * 0.02));
        this.OHRRHCRORRCHRIRICIRHHRHROOIIHR.OOIRHICIRHHHCOIRRRHIRCHCIOCOII(RIOCORIHIIOCCOCOHHCHCROICIHIOI.getBytesPerSample());
        this.ORRCIOCIOHHICHOHCHOIIRRICCHOCR();
    }

    @Override
    public void start() {
        int n = this.OHRRHCRORRCHRIRICIRHHRHROOIIHR.getFrameSize() * this.OHRRHCRORRCHRIRICIRHHRHROOIIHR.getChannels();
        int n2 = n * this.OHRRHCRORRCHRIRICIRHHRHROOIIHR.getBytesPerSample();
        int n3 = this.OHRRHCRORRCHRIRICIRHHRHROOIIHR.getFrameSize() * 2 * 4;
        ByteBuffer byteBuffer = BufferUtils.createByteBuffer(n2).order(ByteOrder.LITTLE_ENDIAN);
        ShortBuffer shortBuffer = byteBuffer.asShortBuffer();
        ByteBuffer byteBuffer2 = BufferUtils.createByteBuffer(n2).order(ByteOrder.LITTLE_ENDIAN);
        byte[] byArray = new byte[n2];
        ByteBuffer byteBuffer3 = BufferUtils.createByteBuffer(n3).order(ByteOrder.LITTLE_ENDIAN);
        ByteBuffer byteBuffer4 = BufferUtils.createByteBuffer(n3).order(ByteOrder.LITTLE_ENDIAN);
        ByteBuffer byteBuffer5 = ByteBuffer.allocate(n3 * 3).order(ByteOrder.LITTLE_ENDIAN);
        this.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(() -> {
            try {
                long l = System.currentTimeMillis();
                if (!this.RRHCHIHCROOIROOOROIRORCOIOIRRH()) {
                    throw new RuntimeException("Failed to start audio capture");
                }
                boolean bl = false;
                long l2 = 0L;
                byte[] byArray2 = new byte[n3];
                while (!Thread.currentThread().isInterrupted() && this.COOOCIIIOIROCROHIIIIHOOCOIROCH != null && this.COOOCIIIOIROCROHIIIIHOOCOIROCH.isAlive()) {
                    int n2;
                    if (l2 >= 20L) {
                        Arrays.fill(byArray2, (byte)0);
                        n2 = byArray2.length;
                        l2 -= 20L;
                    } else {
                        n2 = this.COOOCIIIOIROCROHIIIIHOOCOIROCH.getInputStream().read(byArray2);
                        if (!bl) {
                            bl = true;
                            l2 = System.currentTimeMillis() - l;
                        }
                    }
                    if (n2 < 0) {
                        break;
                    }
                    if (!this.CCHRRIRROICCRCOCOICCORHRHORIHR()) {
                        byteBuffer5.put(byArray2, 0, n2);
                    }
                    while (byteBuffer5.position() >= n3) {
                        byteBuffer5.flip();
                        byteBuffer4.clear().put(byteBuffer5.array(), 0, n3).flip();
                        byteBuffer5.position(n3).compact();
                        byteBuffer3.clear().put(byteBuffer4).flip();
                        byteBuffer4.clear();
                        CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(byteBuffer3, byteBuffer4, this.OHRRHCRORRCHRIRICIRHHRHROOIIHR.getFrameSize(), 1);
                        byteBuffer.clear().put(byteBuffer4).flip();
                        byteBuffer2.clear();
                        int n3 = Opus.opus_encode((long)this.CORHIORRRIHIIIHIHCIRHOCHHRRICC, (ShortBuffer)shortBuffer, (int)this.OHRRHCRORRCHRIRICIRHHRHROOIIHR.getFrameSize(), (ByteBuffer)byteBuffer2);
                        byteBuffer2.get(byArray, 0, n3);
                        for (DataOutputStream dataOutputStream : this.IHCHIHCIHRIIHROORIIIOCHHCCROHO) {
                            RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(dataOutputStream, n3);
                            dataOutputStream.write(byArray, 0, n3);
                        }
                    }
                }
            }
            catch (IOException iOException) {
                CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(iOException, "Rewind");
            }
            finally {
                if (this.COOOCIIIOIROCROHIIIIHOOCOIROCH != null) {
                    this.COOOCIIIOIROCROHIIIIHOOCOIROCH.destroy();
                }
            }
        });
    }

    private boolean RRHCHIHCROOIROOOROIRORCOIOIRRH() {
        try {
            File file;
            Object object = "natives/rewind-audio-helper";
            if (!com.moonsworth.lunar.client.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RIOHICOHHCOICORRHIRICCOOCIICHC) {
                object = "natives/common/" + (RHOOCIRCIOICHIOOOCHOIHRRROIIOC.isAppleSilicon() ? "aarch64" : "x86") + "/macos/rewind-audio-helper";
            }
            if ((file = new File((String)object)).isFile()) {
                file.setExecutable(true);
            }
            ProcessBuilder processBuilder = new ProcessBuilder(new String[]{object});
            processBuilder.redirectError(ProcessBuilder.Redirect.INHERIT);
            this.COOOCIIIOIROCROHIIIIHOOCOIROCH = processBuilder.start();
            return true;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return false;
        }
    }

    @Override
    public void stop() {
        if (this.COOOCIIIOIROCROHIIIIHOOCOIROCH != null) {
            this.COOOCIIIOIROCROHIIIIHOOCOIROCH.destroy();
        }
        super.stop();
    }

    static {
    }
}

