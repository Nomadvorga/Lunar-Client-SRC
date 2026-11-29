/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.ARBFramebufferObject
 *  org.lwjgl.opengl.EXTFramebufferObject
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL30
 *  org.lwjgl.system.MemoryUtil
 */
package com.moonsworth.lunar.client.util.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHICCRROROHOORIOHHOIHIHHIRCOHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHICCRROROHOORIOHHOIHIHHIRCOHC.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.function.Consumer;
import org.lwjgl.opengl.ARBFramebufferObject;
import org.lwjgl.opengl.EXTFramebufferObject;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;
import org.lwjgl.system.MemoryUtil;

public class HRIIORRRCCIIHRRIOHOHHIHROCIOHI {
    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI() {
        super();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, int n, int n2, int n3, int n4, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, Consumer<ByteBuffer> consumer) {
        ByteBuffer byteBuffer = MemoryUtil.memCalloc((int)(n3 * n4 * 4));
        try {
            int n5;
            int n6;
            int n7;
            if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RGBA8) {
                n7 = 6408;
                n6 = 5121;
            } else if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.DEPTH32) {
                n7 = 6402;
                n6 = 5126;
            } else {
                throw new RuntimeException("Unsupported readback format " + cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.name());
            }
            if (hCOOHOOCIIIHOICIOCHCOCCOIIIIIH instanceof OCOCOCCRHCHOHCCHOROCHRHOIIIIRR) {
                OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR = (OCOCOCCRHCHOHCCHOROCHRHOIIIIRR)hCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
                n5 = oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.lunar$getHandle();
            } else {
                n5 = 0;
            }
            boolean bl = hCOOHOOCIIIHOICIOCHCOCCOIIIIIH instanceof com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHICCRROROHOORIOHHOIHIHHIRCOHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
            OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RCRCOHOIRHIIRIIIOOOHIIHOCIICRI().CCHOOOCRCCIICIRROICHCCHCIIHRRO();
            switch (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2) {
                case BASE: {
                    int n8 = n7 == 6408 ? 36064 : 36096;
                    int n9 = GL11.glGetInteger((int)36010);
                    int n10 = bl ? 0 : GL30.glGenFramebuffers();
                    GL30.glBindFramebuffer((int)36008, (int)n10);
                    GL30.glFramebufferTexture2D((int)36008, (int)n8, (int)3553, (int)n5, (int)0);
                    GL11.glReadPixels((int)n, (int)n2, (int)n3, (int)n4, (int)n7, (int)n6, (ByteBuffer)byteBuffer);
                    GL30.glBindFramebuffer((int)36008, (int)n9);
                    if (bl) break;
                    GL30.glDeleteFramebuffers((int)n10);
                    break;
                }
                case ARB: {
                    int n11 = n7 == 6408 ? 36064 : 36096;
                    int n12 = GL11.glGetInteger((int)36010);
                    int n13 = GL11.glGetInteger((int)36006);
                    int n14 = bl ? 0 : ARBFramebufferObject.glGenFramebuffers();
                    ARBFramebufferObject.glBindFramebuffer((int)36160, (int)n14);
                    ARBFramebufferObject.glFramebufferTexture2D((int)36160, (int)n11, (int)3553, (int)n5, (int)0);
                    if (n7 == 6402 && !bl) {
                        GL11.glDrawBuffer((int)0);
                        GL11.glReadBuffer((int)0);
                    }
                    GL11.glReadPixels((int)n, (int)n2, (int)n3, (int)n4, (int)n7, (int)n6, (ByteBuffer)byteBuffer);
                    ARBFramebufferObject.glBindFramebuffer((int)36008, (int)n12);
                    ARBFramebufferObject.glBindFramebuffer((int)36009, (int)n13);
                    if (bl) break;
                    ARBFramebufferObject.glDeleteFramebuffers((int)n14);
                    break;
                }
                case EXT: {
                    int n15 = n7 == 6408 ? 36064 : 36096;
                    int n16 = GL11.glGetInteger((int)36006);
                    int n17 = bl ? 0 : EXTFramebufferObject.glGenFramebuffersEXT();
                    EXTFramebufferObject.glBindFramebufferEXT((int)36160, (int)n17);
                    EXTFramebufferObject.glFramebufferTexture2DEXT((int)36160, (int)n15, (int)3553, (int)n5, (int)0);
                    if (n7 == 6402 && !bl) {
                        GL11.glDrawBuffer((int)0);
                        GL11.glReadBuffer((int)0);
                    }
                    GL11.glReadPixels((int)n, (int)n2, (int)n3, (int)n4, (int)n7, (int)n6, (ByteBuffer)byteBuffer);
                    EXTFramebufferObject.glBindFramebufferEXT((int)36160, (int)n16);
                    if (bl) break;
                    EXTFramebufferObject.glDeleteFramebuffersEXT((int)n17);
                }
            }
            consumer.accept(byteBuffer);
        }
        finally {
            MemoryUtil.memFree((Buffer)byteBuffer);
        }
    }
}

