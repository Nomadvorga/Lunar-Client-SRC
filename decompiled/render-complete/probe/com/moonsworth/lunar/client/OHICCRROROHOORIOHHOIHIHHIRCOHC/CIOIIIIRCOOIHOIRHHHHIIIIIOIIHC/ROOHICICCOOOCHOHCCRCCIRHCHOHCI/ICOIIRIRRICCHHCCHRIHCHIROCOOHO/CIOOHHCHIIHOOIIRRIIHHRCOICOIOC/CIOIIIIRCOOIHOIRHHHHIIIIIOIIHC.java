/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 *  org.lwjgl.util.opus.Opus
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import java.io.DataOutputStream;
import java.nio.IntBuffer;
import java.util.HashSet;
import java.util.Set;
import lombok.Generated;
import org.lwjgl.actually3.BufferUtils;
import org.lwjgl.util.opus.Opus;

public abstract class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    protected final CRRRHIIOROHIIOHRHHHRHOHIHCROHC OHRRHCRORRCHRIRICIRHHRHROOIIHR = new CRRRHIIOROHIIOHRHHHRHOHIHCROHC();
    private boolean paused = false;
    protected long CORHIORRRIHIIIHIHCIRHOCHHRRICC;
    private Thread OIHOOCRCIOOICCHCRHICCCIIHHHCCC;
    protected final Set<DataOutputStream> IHCHIHCIHRIIHROORIIIOCHHCCROHO = new HashSet<DataOutputStream>();

    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC() {
        super();
    }

    protected void ORRCIOCIOHHICHOHCHOIIRRICCHOCR() {
        IntBuffer intBuffer = BufferUtils.createIntBuffer(1);
        this.CORHIORRRIHIIIHIHCIRHOCHHRRICC = Opus.opus_encoder_create((int)this.OHRRHCRORRCHRIRICIRHHRHROOIIHR.frequency, (int)this.OHRRHCRORRCHRIRICIRHHRHROOIIHR.channels, (int)2049, (IntBuffer)intBuffer);
        if (intBuffer.get() != 0) {
            throw new RuntimeException("Failed to create Opus encoder: " + intBuffer.get());
        }
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(DataOutputStream dataOutputStream) {
        this.IHCHIHCIHRIIHROORIIIOCHHCCROHO.add(dataOutputStream);
    }

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(DataOutputStream dataOutputStream) {
        this.IHCHIHCIHRIIHROORIIIOCHHCCROHO.remove(dataOutputStream);
    }

    public abstract void start();

    public void COOCOOOHIOOOOCHRIRIRORHOHIOCHR(Runnable runnable) {
        this.OIHOOCRCIOOICCHCRHICCCIIHHHCCC = new Thread(runnable);
        this.OIHOOCRCIOOICCHCRHICCCIIHHHCCC.start();
    }

    public void stop() {
        if (this.OIHOOCRCIOOICCHCRHICCCIIHHHCCC != null) {
            this.OIHOOCRCIOOICCHCRHICCCIIHHHCCC.interrupt();
            try {
                this.OIHOOCRCIOOICCHCRHICCCIIHHHCCC.join();
            }
            catch (InterruptedException interruptedException) {
                interruptedException.printStackTrace();
            }
        }
        if (this.CORHIORRRIHIIIHIHCIRHOCHHRRICC != 0L) {
            Opus.opus_encoder_destroy((long)this.CORHIORRRIHIIIHIHCIRHOCHHRRICC);
        }
        for (DataOutputStream dataOutputStream : this.IHCHIHCIHRIIHROORIIIOCHHCCROHO) {
            dataOutputStream.close();
        }
    }

    @Generated
    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC ICIRHRHCRIRRHCRHCHHRIIRRIRCHRR() {
        return this.OHRRHCRORRCHRIRICIRHHRHROOIIHR;
    }

    @Generated
    public boolean CCHRRIRROICCRCOCOICCORHRHORIHR() {
        return this.paused;
    }

    @Generated
    public void HHOOHHCICIICOHRRCORRHIOOCORHII(boolean bl) {
        this.paused = bl;
    }
}

