/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.BufferUtils
 */
package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.nio.ByteBuffer;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;
import org.lwjgl.BufferUtils;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    private static final int RCORCRCOHCICCICORORIIOCCHOOOHC = 4;
    private static final int IRRIIOORRCHHIOOCIOOOHRORIOHICH = 5;
    private int width = -1;
    private int height = -1;
    private int OIHHCICIIORCROORORHOOORRIRHOHO = 0;
    private final ArrayBlockingQueue<ByteBuffer> CHHCIOROICHRCHCOCCICRIOOHIHCRC = new ArrayBlockingQueue(5);
    private final ArrayBlockingQueue<ByteBuffer> ORRHCCCICHCHRRIIRICOIOCHHHCIOR = new ArrayBlockingQueue(5);
    private final AtomicInteger CIIOOHIOICRICHHRHHIORCOCCOHCHI = new AtomicInteger(0);

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        super();
    }

    @Override
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ByteBuffer byteBuffer) {
        if (byteBuffer != null && byteBuffer.capacity() == this.OIHHCICIIORCROORORHOOORRIRHOHO) {
            this.ORRHCCCICHCHRRIIRICOIOCHHHCIOR.put(byteBuffer);
        }
    }

    @Override
    public boolean isFull() {
        return this.CIIOOHIOICRICHHRHHIORCOCCOHCHI.get() + this.CHHCIOROICHRCHCOCCICRIOOHIHCRC.size() >= 5;
    }

    @Override
    public boolean ICOIIRIRRICCHHCCHRIHCHIROCOOHO(com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
        this.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getWidth(), cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.getHeight());
        if (this.CIIOOHIOICRICHHRHHIORCOCCOHCHI.get() >= 5) {
            return false;
        }
        ByteBuffer byteBuffer = this.ORRHCCCICHCHRRIIRICOIOCHHHCIOR.poll();
        if (byteBuffer == null) {
            return false;
        }
        ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().ICHORIOHHRRRHHHICOIRHCIOHHIIHH().ORIIHCRRCCHORRIHCIRIRHRCIOHCOH().IHOOHCOIRHIIORHRHIHIHIOIRHROHI();
        com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2 = iCOIIRIRRICCHHCCHRIHCHIROCOOHO.ROICCCHOHHRHOROCHROOOHRHHOIIOC().OCRIRHOHOCHRIOHHCRHHCOOORCIRIO();
        this.CIIOOHIOICRICHHRHHIORCOCCOHCHI.incrementAndGet();
        com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.bridge$getColorTexture(true), 0, 0, this.width, this.height, com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RGBA8, byteBuffer2 -> {
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(byteBuffer2, byteBuffer);
            this.CHHCIOROICHRCHCOCCICRIOOHIHCRC.offer(byteBuffer);
            this.CIIOOHIOICRICHHRHHIORCOCCOHCHI.decrementAndGet();
        });
        return true;
    }

    @Override
    public ByteBuffer CIOHHHRCICHRIRHICRHIOROOROOIOR() {
        return this.CHHCIOROICHRCHCOCCICRIOOHIHCRC.poll();
    }

    @Override
    public void close() {
        this.CHHCIOROICHRCHCOCCICRIOOHIHCRC.clear();
        this.ORRHCCCICHCHRRIIRICOIOCHHHCIOR.clear();
        this.CIIOOHIOICRICHHRHHIORCOCCOHCHI.set(0);
        this.width = -1;
        this.height = -1;
        this.OIHHCICIIORCROORORHOOORRIRHOHO = 0;
    }

    private void HRHHIHCRCCIORIOOIIHROOIIRHIOHH(int n, int n2) {
        int n3 = n * n2 * 4;
        if (n == this.width && n2 == this.height && this.OIHHCICIIORCROORORHOOORRIRHOHO == n3) {
            return;
        }
        this.CHHCIOROICHRCHCOCCICRIOOHIHCRC.clear();
        this.ORRHCCCICHCHRRIIRICOIOCHHHCIOR.clear();
        this.width = n;
        this.height = n2;
        this.OIHHCICIIORCROORORHOOORRIRHOHO = n3;
        for (int i = 0; i < 5; ++i) {
            this.ORRHCCCICHCHRRIIRICOIOCHHHCIOR.offer(BufferUtils.createByteBuffer((int)this.OIHHCICIIORCROORORHOOORRIRHOHO));
        }
    }

    private static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        byteBuffer2.clear();
        int n = byteBuffer.position();
        int n2 = byteBuffer.limit();
        int n3 = n2 - n;
        int n4 = 0;
        while (n4 + 3 < n3) {
            byte by = byteBuffer.get(n + n4);
            byte by2 = byteBuffer.get(n + n4 + 1);
            byte by3 = byteBuffer.get(n + n4 + 2);
            byte by4 = byteBuffer.get(n + n4 + 3);
            byteBuffer2.put(by3).put(by2).put(by).put(by4);
            n4 += 4;
        }
        byteBuffer2.flip();
    }
}

