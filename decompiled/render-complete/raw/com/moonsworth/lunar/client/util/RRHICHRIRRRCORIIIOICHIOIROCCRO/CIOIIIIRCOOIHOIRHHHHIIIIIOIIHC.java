/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL13
 *  org.lwjgl.opengl.GL15
 */
package com.moonsworth.lunar.client.util.RRHICHRIRRRCORIIIOICHIOIROCCRO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.COIRICIRIIORIRCORHOHICHOHHHRHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.RHRIIIOICIOOICOHOIHHIIRORHORIR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.RRHICHRIRRRCORIIIOICHIOIROCCRO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.lunar.client.util.RRHICHRIRRRCORIIIOICHIOIROCCRO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import mchorse.emoticons.skin_n_bones.api.bobj.BOBJLoader;
import org.jetbrains.annotations.NotNull;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL15;

public class CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
implements OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    private final FloatBuffer HHHOHIOHCCHIOHHOIRCIHCROCRROIC;
    private final IntBuffer indices;
    private final com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HHOOHHCROHCCIIOCICHOOOROOICCOR;
    private int vertexBuffer;
    private int normalBuffer;
    private int RCRRRHHRHHRRCIOOOCHOIHRIOOCHCH;
    private int indexBuffer;

    @Override
    public int RCHCCOOHHIHICRIRRHCCROCRCCCICI() {
        return this.HHHOHIOHCCHIOHHOIRCIHCROCRROIC.capacity() + this.indices.capacity();
    }

    protected CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(BOBJLoader.CompiledData compiledData) {
        super();
        this.HHHOHIOHCCHIOHHOIRCIHCROCRROIC = BufferUtils.createFloatBuffer((int)compiledData.texData.length);
        this.HHHOHIOHCCHIOHHOIRCIHCROCRROIC.put(compiledData.texData).flip();
        this.indices = BufferUtils.createIntBuffer((int)compiledData.indexData.length);
        this.indices.put(compiledData.indexData).flip();
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$submit(() -> this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(compiledData));
        this.HHOOHHCROHCCIIOCICHOOOROOICCOR = this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(compiledData.posData);
    }

    @Override
    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(max=7)
    public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR) {
        COIRICIRIIORIRCORHOHICHOHHHRHO cOIRICIRIIORIRCORHOHICHOHHHRHO = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.HIRCICROHHHRICIRIROOCRCHHCCHOR.get(hHHIHHHCCHIORIOORIHOICHOORCOOR);
        cOIRICIRIIORIRCORHOHICHOHHHRHO.bridge$setupRenderState();
        GL15.glBindBuffer((int)34962, (int)this.vertexBuffer);
        GL11.glVertexPointer((int)4, (int)5126, (int)0, (long)0L);
        GL15.glBindBuffer((int)34962, (int)this.normalBuffer);
        GL11.glNormalPointer((int)5126, (int)0, (long)0L);
        GL15.glBindBuffer((int)34962, (int)this.RCRRRHHRHHRRCIOOOCHOIHRIOOCHCH);
        GL11.glTexCoordPointer((int)2, (int)5126, (int)0, (long)0L);
        GL11.glEnableClientState((int)32884);
        GL11.glEnableClientState((int)32885);
        GL11.glEnableClientState((int)32888);
        GL15.glBindBuffer((int)34963, (int)this.indexBuffer);
        GL11.glDrawElements((int)4, (int)this.indices.capacity(), (int)5125, (long)0L);
        GL15.glBindBuffer((int)34963, (int)0);
        GL15.glBindBuffer((int)34962, (int)0);
        GL11.glDisableClientState((int)32884);
        GL11.glDisableClientState((int)32885);
        GL11.glDisableClientState((int)32888);
        cOIRICIRIIORIRCORHOHICHOHHHRHO.bridge$clearRenderState();
    }

    @Override
    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=6, max=7)
    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(COIRICIRIIORIRCORHOHICHOHHHRHO cOIRICIRIIORIRCORHOHICHOHHHRHO, HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, RHRIIIOICIOOICOHOIHHIIRORHORIR rHRIIIOICIOOICOHOIHHIIRORHORIR) {
        cOIRICIRIIORIRCORHOHICHOHHHRHO.bridge$setupRenderState();
        OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RCRCOHOIRHIIRIIIOOOHIIHOCIICRI();
        int n = hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.ORRIROCCOHHIIRHHRIOROOHICIRIOC().get();
        com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COIHOHIIRHHRROORIIRORHIOHHRCRO().RRHCHHIIRRCCCRRRHOOCCOROCOIIHI();
        GL11.glEnable((int)2912);
        rHRIIIOICIOOICOHOIHHIIRORHORIR.RHHOCRRIHIRORIORIRRCHOOHORCICI();
        oOOIOHCCCRHHIIRHHIORRIOIRORICO.RROCOOIHCRCOOHOCRICCHRIOCHHICI();
        oOOIOHCCCRHHIIRHHIORRIOIRORICO.RCHCROOHOOIICIOHCCOCCCCORCRHCC();
        rHRIIIOICIOOICOHOIHHIIRORHORIR.IRHCOICIHOCOOHIIRCOHHCIHOCHIHC();
        com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ROHRCOCIOHCROOHCICRRCRHIHHOIOI().HIRIOIHHICOROHROCOROOICHIIOIOO().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.HOOIOCIHRHIHCRRORICHHOIIRHOCRR().bridge$last().bridge$pose());
        GL15.glBindBuffer((int)34962, (int)this.vertexBuffer);
        GL11.glVertexPointer((int)4, (int)5126, (int)0, (long)0L);
        GL15.glBindBuffer((int)34962, (int)this.normalBuffer);
        GL11.glNormalPointer((int)5126, (int)0, (long)0L);
        GL13.glClientActiveTexture((int)(33984 + oOOIOHCCCRHHIIRHHIORRIOIRORICO.OIOOORRIHHRHOOIICHOCHIROCCCIRO()));
        GL15.glBindBuffer((int)34962, (int)this.RCRRRHHRHHRRCIOOOCHOIHRIOOCHCH);
        GL11.glTexCoordPointer((int)2, (int)5126, (int)0, (long)0L);
        GL13.glMultiTexCoord2s((int)(33984 + oOOIOHCCCRHHIIRHHIORRIOIRORICO.HRICHRORCCRRRCRIHIRIICHOOORHCI()), (short)((short)(n & 0xFF)), (short)((short)(n >> 16 & 0xFF)));
        GL11.glEnableClientState((int)32884);
        GL11.glEnableClientState((int)32885);
        GL11.glEnableClientState((int)32888);
        GL15.glBindBuffer((int)34963, (int)this.indexBuffer);
        com.moonsworth.lunar.client.RRHICHRIRRRCORIIIOICHIOIROCCRO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ROHRORIOICHORHHHCRCIIRRHCCCOIR(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class).ifPresent(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC::beforeOBJMeshRender);
        GL11.glDrawElements((int)4, (int)this.indices.capacity(), (int)5125, (long)0L);
        GL15.glBindBuffer((int)34963, (int)0);
        GL15.glBindBuffer((int)34962, (int)0);
        GL11.glDisableClientState((int)32884);
        GL11.glDisableClientState((int)32885);
        GL11.glDisableClientState((int)32888);
        rHRIIIOICIOOICOHOIHHIIRORHORIR.HHOCRRRICCOOHRORRIOCIIHCCICICI();
        GL11.glDisable((int)2912);
        cOIRICIRIIORIRCORHOHICHOHHHRHO.bridge$clearRenderState();
    }

    @Override
    public void delete() {
        GL15.glDeleteBuffers((int)this.vertexBuffer);
        GL15.glDeleteBuffers((int)this.normalBuffer);
        GL15.glDeleteBuffers((int)this.RCRRRHHRHHRRCIOOOCHOIHRIOOCHCH);
        GL15.glDeleteBuffers((int)this.indexBuffer);
    }

    @Override
    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HOIIOOCRIIHICCRIHRHHIHRHIRCCIO() {
        return this.HHOOHHCROHCCIIOCICHOOOROOICCOR;
    }

    private com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CRRRHIIOROHIIOHRHHHRHOHIHCROHC(float[] fArray) {
        float f = Float.MAX_VALUE;
        float f2 = Float.MAX_VALUE;
        float f3 = Float.MAX_VALUE;
        float f4 = -3.4028235E38f;
        float f5 = -3.4028235E38f;
        float f6 = -3.4028235E38f;
        for (int i = 0; i < fArray.length / 4; ++i) {
            float f7 = fArray[i * 4 + 3];
            float f8 = fArray[i * 4] / f7;
            float f9 = fArray[i * 4 + 1] / f7;
            float f10 = fArray[i * 4 + 2] / f7;
            if (f8 < f) {
                f = f8;
            }
            if (f8 > f4) {
                f4 = f8;
            }
            if (f9 < f2) {
                f2 = f9;
            }
            if (f9 > f5) {
                f5 = f9;
            }
            if (f10 < f3) {
                f3 = f10;
            }
            if (!(f10 > f6)) continue;
            f6 = f10;
        }
        return com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(f, f2, f3, f4, f5, f6);
    }

    private void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(@NotNull BOBJLoader.CompiledData compiledData) {
        FloatBuffer floatBuffer = BufferUtils.createFloatBuffer((int)compiledData.posData.length);
        floatBuffer.put(compiledData.posData).flip();
        FloatBuffer floatBuffer2 = BufferUtils.createFloatBuffer((int)compiledData.normData.length);
        floatBuffer2.put(compiledData.normData).flip();
        this.vertexBuffer = GL15.glGenBuffers();
        GL15.glBindBuffer((int)34962, (int)this.vertexBuffer);
        GL15.glBufferData((int)34962, (FloatBuffer)floatBuffer, (int)35048);
        this.normalBuffer = GL15.glGenBuffers();
        GL15.glBindBuffer((int)34962, (int)this.normalBuffer);
        GL15.glBufferData((int)34962, (FloatBuffer)floatBuffer2, (int)35044);
        this.RCRRRHHRHHRRCIOOOCHOIHRIOOCHCH = GL15.glGenBuffers();
        GL15.glBindBuffer((int)34962, (int)this.RCRRRHHRHHRRCIOOOCHOIHRIOOCHCH);
        GL15.glBufferData((int)34962, (FloatBuffer)this.HHHOHIOHCCHIOHHOIRCIHCROCRROIC, (int)35044);
        this.indexBuffer = GL15.glGenBuffers();
        GL15.glBindBuffer((int)34963, (int)this.indexBuffer);
        GL15.glBufferData((int)34963, (IntBuffer)this.indices, (int)35044);
        GL15.glBindBuffer((int)34962, (int)0);
        GL15.glBindBuffer((int)34963, (int)0);
    }
}

