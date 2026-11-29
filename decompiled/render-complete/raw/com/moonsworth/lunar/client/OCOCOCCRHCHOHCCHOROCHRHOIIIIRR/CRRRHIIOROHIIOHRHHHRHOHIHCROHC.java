/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.nanovg.NSVGImage
 *  org.lwjgl.nanovg.NVGColor
 *  org.lwjgl.nanovg.NVGPaint
 *  org.lwjgl.nanovg.NanoSVG
 *  org.lwjgl.nanovg.NanoVG
 *  org.lwjgl.nanovg.NanoVGGL2
 *  org.lwjgl.nanovg.NanoVGGL3
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL14
 *  org.lwjgl.opengl.GL15
 *  org.lwjgl.opengl.GL30
 *  org.lwjgl.system.MemoryUtil
 */
package com.moonsworth.lunar.client.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import javax.annotation.Nullable;
import org.lwjgl.nanovg.NSVGImage;
import org.lwjgl.nanovg.NVGColor;
import org.lwjgl.nanovg.NVGPaint;
import org.lwjgl.nanovg.NanoSVG;
import org.lwjgl.nanovg.NanoVG;
import org.lwjgl.nanovg.NanoVGGL2;
import org.lwjgl.nanovg.NanoVGGL3;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL14;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL30;
import org.lwjgl.system.MemoryUtil;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
    public static final int DEFAULT_FLAGS = 7;
    private static final Map<String, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> CIOROHCHCICICICHCRCRRIOROICIRR = new HashMap<String, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>();
    private static long ICCIROHIRRRCCRCHHROIHRIHRRRCCC = -1L;

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC() {
        super();
    }

    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, Consumer<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> consumer) {
        boolean bl = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getMinecraftVersion().RCHHCIHHOROIOOHICOCCHCOROCRIOC();
        if (ICCIROHIRRRCCRCHHROIHRIHRRRCCC == -1L) {
            long l = ICCIROHIRRRCCRCHHROIHRIHRRRCCC = bl ? NanoVGGL3.nvgCreate((int)1) : NanoVGGL2.nvgCreate((int)1);
            if (ICCIROHIRRRCCRCHHROIHRIHRRRCCC <= 0L) {
                throw new RuntimeException("Failed to create nvg context");
            }
        }
        ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRRIOCCRRHOHIRHCIHIRHHHRIORRCR();
        oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.push();
        int n = GL11.glGetInteger((int)32873);
        int n2 = GL11.glGetInteger((int)32969);
        int n3 = GL11.glGetInteger((int)32968);
        int n4 = GL11.glGetInteger((int)32971);
        int n5 = GL11.glGetInteger((int)32970);
        int n6 = bl ? GL11.glGetInteger((int)34962) : -1;
        int n7 = bl ? GL11.glGetInteger((int)34229) : -1;
        boolean bl2 = oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.IHRHRICROCIOROHHHOHIIOIIRIRCRI();
        boolean bl3 = GL11.glIsEnabled((int)2884);
        boolean bl4 = GL11.glIsEnabled((int)2929);
        NanoVG.nvgBeginFrame((long)ICCIROHIRRRCCRCHHROIHRIHRRRCCC, (float)iCOIIRIRRICCHHCCHRIHCHIROCOOHO.bridge$displayWidth(), (float)iCOIIRIRRICCHHCCHRIHCHIROCOOHO.bridge$displayHeight(), (float)1.0f);
        consumer.accept(new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO());
        NanoVG.nvgEndFrame((long)ICCIROHIRRRCCRCHHROIHRIHRRRCCC);
        oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.pop();
        if (bl4) {
            GL11.glEnable((int)2929);
        } else {
            GL11.glDisable((int)2929);
        }
        if (bl3) {
            GL11.glEnable((int)2884);
        } else {
            GL11.glDisable((int)2884);
        }
        if (bl2) {
            GL11.glEnable((int)3042);
        } else {
            GL11.glDisable((int)3042);
        }
        GL14.glBlendFuncSeparate((int)n2, (int)n3, (int)n4, (int)n5);
        GL11.glBindTexture((int)3553, (int)n);
        if (bl) {
            GL15.glBindBuffer((int)34962, (int)n6);
            GL30.glBindVertexArray((int)n7);
        }
    }

    static {
    }

    public static final class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
        public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
            super();
        }

        @Nullable
        private static InputStream IROOICRHIOHHCHCHOCCRCROCRRCOHR(HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR) {
            com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getResourceManager().bridge$getResource(hHHIHHHCCHIORIOORIHOICHOORCOOR);
            if (iCOIIRIRRICCHHCCHRIHCHIROCOOHO != null) {
                return iCOIIRIRRICCHHCCHRIHCHIROCOOHO.bridge$getInputStream();
            }
            return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class.getClassLoader().getResourceAsStream(String.format("assets/%s/%s", hHHIHHHCCHIORIOORIHOICHOORCOOR.bridge$getDomain(), hHHIHHHCCHIORIOORIHOICHOORCOOR.bridge$getPath()));
        }

        @Nullable
        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR, float f, float f2) {
            return CIOROHCHCICICICHCRCRRIOROICIRR.computeIfAbsent(String.format("%s-%s-%sx%s", hHHIHHHCCHIORIOORIHOICHOORCOOR.bridge$getDomain(), hHHIHHHCCHIORIOORIHOICHOORCOOR.bridge$getPath(), Float.valueOf(f), Float.valueOf(f2)), string -> {
                NSVGImage nSVGImage;
                try {
                    InputStream inputStream = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IROOICRHIOHHCHCHOCCRCROCRRCOHR(hHHIHHHCCHIORIOORIHOICHOORCOOR);
                    if (inputStream == null) {
                        return null;
                    }
                    StringBuilder stringBuilder = new StringBuilder();
                    try (BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));){
                        String string2;
                        while ((string2 = bufferedReader.readLine()) != null) {
                            stringBuilder.append(string2);
                        }
                    }
                    nSVGImage = NanoSVG.nsvgParse((CharSequence)stringBuilder.toString(), (CharSequence)"px", (float)96.0f);
                }
                catch (IOException iOException) {
                    return null;
                }
                if (nSVGImage == null) {
                    return null;
                }
                long l = NanoSVG.nsvgCreateRasterizer();
                float f3 = nSVGImage.width();
                float f4 = nSVGImage.height();
                float f5 = Math.max(f / f3, f2 / f4);
                int n = (int)(f3 *= f5);
                int n2 = (int)(f4 *= f5);
                ByteBuffer byteBuffer = MemoryUtil.memAlloc((int)(n * n2 * 4));
                NanoSVG.nsvgRasterize((long)l, (NSVGImage)nSVGImage, (float)0.0f, (float)0.0f, (float)f5, (ByteBuffer)byteBuffer, (int)n, (int)n2, (int)(n * 4));
                NanoSVG.nsvgDeleteRasterizer((long)l);
                NanoSVG.nsvgDelete((NSVGImage)nSVGImage);
                return new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(NanoVG.nvgCreateImageRGBA((long)ICCIROHIRRRCCRCHHROIHRIHRRRCCC, (int)n, (int)n2, (int)7, (ByteBuffer)byteBuffer), n, n2);
            });
        }

        public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(float f, float f2, float f3, float f4, int n) {
            NanoVG.nvgBeginPath((long)ICCIROHIRRRCCRCHHROIHRIHRRRCCC);
            NanoVG.nvgRect((long)ICCIROHIRRRCCRCHHROIHRIHRRRCCC, (float)f, (float)f2, (float)f3, (float)f4);
            try (NVGColor nVGColor = this.ORIIIROHHCIROHHRIRRHOIROOCOICO(n);){
                NanoVG.nvgFillColor((long)ICCIROHIRRRCCRCHHROIHRIHRRRCCC, (NVGColor)nVGColor);
                NanoVG.nvgFill((long)ICCIROHIRRRCCRCHHROIHRIHRRRCCC);
            }
        }

        public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR, float f, float f2, float f3, float f4) {
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(hHHIHHHCCHIORIOORIHOICHOORCOOR, f3, f4);
            if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC != null && cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CHCRIIHCCIOCOOIORHRIHORHOHCIHH != null) {
                try (NVGPaint nVGPaint = NVGPaint.calloc();){
                    NanoVG.nvgBeginPath((long)ICCIROHIRRRCCRCHHROIHRIHRRRCCC);
                    NanoVG.nvgImagePattern((long)ICCIROHIRRRCCRCHHROIHRIHRRRCCC, (float)f, (float)f2, (float)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OICIIHRHROOROHIOOIRRORCRCCRRIH, (float)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ORRIRHCHHRCCCORIRRRIRCHRRCHCRH, (float)0.0f, (int)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CHCRIIHCCIOCOOIORHRIHORHOHCIHH, (float)1.0f, (NVGPaint)nVGPaint);
                    NanoVG.nvgRect((long)ICCIROHIRRRCCRCHHROIHRIHRRRCCC, (float)f, (float)f2, (float)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OICIIHRHROOROHIOOIRRORCRCCRRIH, (float)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ORRIRHCHHRCCCORIRRRIRCHRRCHCRH);
                    NanoVG.nvgFillPaint((long)ICCIROHIRRRCCRCHHROIHRIHRRRCCC, (NVGPaint)nVGPaint);
                    NanoVG.nvgFill((long)ICCIROHIRRRCCRCHHROIHRIHRRRCCC);
                }
            }
        }

        public NVGColor ORIIIROHHCIROHHRIRRHOIROOCOICO(int n) {
            NVGColor nVGColor = NVGColor.calloc();
            NanoVG.nvgRGBA((byte)((byte)(n >> 16 & 0xFF)), (byte)((byte)(n >> 8 & 0xFF)), (byte)((byte)(n & 0xFF)), (byte)((byte)(n >> 24 & 0xFF)), (NVGColor)nVGColor);
            return nVGColor;
        }
    }

    public static final class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
    extends Record {
        private final Integer CHCRIIHCCIOCOOIORHRIHORHOHCIHH;
        private final int OICIIHRHROOROHIOOIRRORCRCCRRIH;
        private final int ORRIRHCHHRCCCORIRRRIRCHRRCHCRH;

        public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Integer n, int n2, int n3) {
            super();
            this.CHCRIIHCCIOCOOIORHRIHORHOHCIHH = n;
            this.OICIIHRHROOROHIOOIRRORCRCCRRIH = n2;
            this.ORRIRHCHHRCCCORIRRRIRCHRRCHCRH = n3;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "address;width;height", "CHCRIIHCCIOCOOIORHRIHORHOHCIHH", "OICIIHRHROOROHIOOIRRORCRCCRRIH", "ORRIRHCHHRCCCORIRRRIRCHRRCHCRH"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "address;width;height", "CHCRIIHCCIOCOOIORHRIHORHOHCIHH", "OICIIHRHROOROHIOOIRRORCRCCRRIH", "ORRIRHCHHRCCCORIRRRIRCHRRCHCRH"}, this);
        }

        @Override
        public final boolean equals(Object object) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class, "address;width;height", "CHCRIIHCCIOCOOIORHRIHORHOHCIHH", "OICIIHRHROOROHIOOIRRORCRCCRRIH", "ORRIRHCHHRCCCORIRRRIRCHRRCHCRH"}, this, object);
        }

        public Integer RIHCRHOCCORCOOOIHOCIHHCCRICICC() {
            return this.CHCRIIHCCIOCOOIORHRIHORHOHCIHH;
        }

        public int IHICCIOHICICOHCCRIOIIRCHIROICR() {
            return this.OICIIHRHROOROHIOOIRRORCRCCRRIH;
        }

        public int HRIORROCHCICHCHCIRHRIRHCCCCOII() {
            return this.ORRIRHCHHRCCCORIRRRIRCHRRCHCRH;
        }
    }
}

