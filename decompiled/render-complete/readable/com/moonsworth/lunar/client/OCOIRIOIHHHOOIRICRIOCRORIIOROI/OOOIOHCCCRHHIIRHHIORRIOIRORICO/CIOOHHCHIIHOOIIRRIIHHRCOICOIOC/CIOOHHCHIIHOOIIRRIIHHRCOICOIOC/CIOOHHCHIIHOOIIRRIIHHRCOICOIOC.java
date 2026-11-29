/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.primitives.Floats
 *  com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 *  it.unimi.dsi.fastutil.ints.IntArrays
 *  lombok.Generated
 *  org.apache.commons.lang3.mutable.MutableInt
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 *  org.lwjgl.system.MemoryUtil
 */
package com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.common.primitives.Floats;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.COIRICIRIIORIRCORHOHICHOHHHRHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import it.unimi.dsi.fastutil.ints.IntArrays;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import lombok.Generated;
import org.apache.commons.lang3.mutable.MutableInt;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.lwjgl.system.MemoryUtil;

@com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=8)
public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
implements com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    final private com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CHHOOHCHHCHORCRCHORHHORICCRCCO;
    final private ByteBuffer OIHCHROOHHIHOHHHOHRCROROIOROII;
    final private ByteBuffer RCICHIOHRCHCHCIROHICCIHORCHCCR;
    final private int vertices;

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, int n) {
        super();
        this.CHHOOHCHHCHORCRCHORHHORICCRCCO = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
        this.OIHCHROOHHIHOHHHOHRCROROIOROII = byteBuffer.order(ByteOrder.nativeOrder());
        this.RCICHIOHRCHCHCIROHICCIHORCHCCR = byteBuffer2.order(ByteOrder.nativeOrder());
        this.vertices = n;
    }

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(COIRICIRIIORIRCORHOHICHOHHHRHO cOIRICIRIIORIRCORHOHICHOHHHRHO, Vector3f vector3f) {
        int[] nArray = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(vector3f, this.HRCHRHRCOHICICRORCIOHHCHOCRICO());
        int n = cOIRICIRIIORIRCORHOHICHOHHHRHO.bridge$getVertexFormatMode().getPrimitiveStride();
        OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = this.CHHOOHCHHCHORCRCHORHHORICCRCCO.bridge$getIndexType();
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION <= 28) {
            this.RCICHIOHRCHCHCIROHICCIHORCHCCR.clear();
            MutableInt mutableInt = new MutableInt(0);
            for (int n2 : nArray) {
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(mutableInt, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, n2 * n + 0);
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(mutableInt, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, n2 * n + 1);
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(mutableInt, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, n2 * n + 2);
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(mutableInt, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, n2 * n + 2);
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(mutableInt, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, n2 * n + 3);
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(mutableInt, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, n2 * n + 0);
            }
            this.bridge$updateIndexBuffer(this.RCICHIOHRCHCHCIROHICCIHORCHCCR);
        } else {
            this.RCICHIOHRCHCHCIROHICCIHORCHCCR.clear();
            for (int n3 : nArray) {
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.RCICHIOHRCHCHCIROHICCIHORCHCCR, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, n3 * n + 0);
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.RCICHIOHRCHCHCIROHICCIHORCHCCR, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, n3 * n + 1);
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.RCICHIOHRCHCHCIROHICCIHORCHCCR, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, n3 * n + 2);
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.RCICHIOHRCHCHCIROHICCIHORCHCCR, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, n3 * n + 2);
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.RCICHIOHRCHCHCIROHICCIHORCHCCR, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, n3 * n + 3);
                this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.RCICHIOHRCHCHCIROHICCIHORCHCCR, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, n3 * n + 0);
            }
            this.RCICHIOHRCHCHCIROHICCIHORCHCCR.flip();
            this.CHHOOHCHHCHORCRCHORHHORICCRCCO.bridge$updateIndexBuffer(this.RCICHIOHRCHCHCIROHICCIHORCHCCR);
        }
    }

    private Vector3f[] HRCHRHRCOHICICRORCIOHHCHOCRICO() {
        int n = this.CHHOOHCHHCHORCRCHORHHORICCRCCO.bridge$getVertexFormatMode().getPrimitiveStride();
        FloatBuffer floatBuffer = this.OIHCHROOHHIHOHHHOHRCROROIOROII.asFloatBuffer();
        int n2 = this.CHHOOHCHHCHORCRCHORHHORICCRCCO.bridge$getVertexFormat().RRCORHCRIHIHRIHCHOROHRCIIRHCOR();
        int n3 = n2 * n;
        int n4 = this.vertices / n;
        Vector3f[] vector3fArray = new Vector3f[n4];
        for (int i = 0; i < n4; ++i) {
            float f = floatBuffer.get(i * n3);
            float f2 = floatBuffer.get(i * n3 + 1);
            float f3 = floatBuffer.get(i * n3 + 2);
            float f4 = floatBuffer.get(i * n3 + n2 * 2);
            float f5 = floatBuffer.get(i * n3 + n2 * 2 + 1);
            float f6 = floatBuffer.get(i * n3 + n2 * 2 + 2);
            vector3fArray[i] = new Vector3f((f + f4) / 2.0f, (f2 + f5) / 2.0f, (f3 + f6) / 2.0f);
        }
        return vector3fArray;
    }

    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(MutableInt mutableInt, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, int n) {
        switch (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
            case BYTE: {
                this.RCICHIOHRCHCHCIROHICCIHORCHCCR.put(mutableInt.getAndAdd(1), (byte)n);
                break;
            }
            case SHORT: {
                this.RCICHIOHRCHCHCIROHICCIHORCHCCR.putShort(mutableInt.getAndAdd(2), (short)n);
                break;
            }
            case INT: {
                this.RCICHIOHRCHCHCIROHICCIHORCHCCR.putInt(mutableInt.getAndAdd(4), n);
            }
        }
    }

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=29)
    private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ByteBuffer byteBuffer, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, int n) {
        switch (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
            case BYTE: {
                byteBuffer.put((byte)n);
                break;
            }
            case SHORT: {
                byteBuffer.putShort((short)n);
                break;
            }
            case INT: {
                byteBuffer.putInt(n);
            }
        }
    }

    private static int[] CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Vector3f vector3f, Vector3f[] vector3fArray) {
        float[] fArray = new float[vector3fArray.length];
        int[] nArray = new int[vector3fArray.length];
        int n3 = 0;
        while (n3 < vector3fArray.length) {
            fArray[n3] = vector3f.distanceSquared((Vector3fc)vector3fArray[n3]);
            nArray[n3] = n3++;
        }
        IntArrays.mergeSort((int[])nArray, (n, n2) -> Floats.compare((float)fArray[n2], (float)fArray[n]));
        return nArray;
    }

    @Override
    public void bridge$close() {
        this.CHHOOHCHHCHORCRCHORHHORICCRCCO.bridge$close();
        MemoryUtil.memFree((Buffer)this.OIHCHROOHHIHOHHHOHRCROROIOROII);
        MemoryUtil.memFree((Buffer)this.RCICHIOHRCHCHCIROHICCIHORCHCCR);
    }

    @Override
    @Generated
    public void bridge$draw(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, COIRICIRIIORIRCORHOHICHOHHHRHO cOIRICIRIIORIRCORHOHICHOHHHRHO) {
        this.CHHOOHCHHCHORCRCHORHHORICCRCCO.bridge$draw(oOCOIOIHCHOOHHROIHHRIRHIOCCOHO, cOIRICIRIIORIRCORHOHICHOHHHRHO);
    }

    @Override
    @Generated
    public int bridge$getVertexBufferId() {
        return this.CHHOOHCHHCHORCRCHORHHORICCRCCO.bridge$getVertexBufferId();
    }

    @Override
    @Generated
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO bridge$getVertexFormat() {
        return this.CHHOOHCHHCHORCRCHORHHORICCRCCO.bridge$getVertexFormat();
    }

    @Override
    @Generated
    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO bridge$getVertexFormatMode() {
        return this.CHHOOHCHHCHORCRCHORHHORICCRCCO.bridge$getVertexFormatMode();
    }

    @Override
    @Generated
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC bridge$getIndexType() {
        return this.CHHOOHCHHCHORCRCHORHHORICCRCCO.bridge$getIndexType();
    }

    @Override
    @Generated
    public void bridge$bind() {
        this.CHHOOHCHHCHORCRCHORHHORICCRCCO.bridge$bind();
    }

    @Override
    @Generated
    public void bridge$unbind() {
        this.CHHOOHCHHCHORCRCHORHHORICCRCCO.bridge$unbind();
    }

    @Override
    @Generated
    public void bridge$uploadWithBuffers(Object object, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, COIRICIRIIORIRCORHOHICHOHHHRHO cOIRICIRIIORIRCORHOHICHOHHHRHO) {
        this.CHHOOHCHHCHORCRCHORHHORICCRCCO.bridge$uploadWithBuffers(object, byteBuffer, byteBuffer2, cOIRICIRIIORIRCORHOHICHOHHHRHO);
    }

    @Override
    @Generated
    public void bridge$updateIndexBuffer(ByteBuffer byteBuffer) {
        this.CHHOOHCHHCHORCRCHORHHORICCRCCO.bridge$updateIndexBuffer(byteBuffer);
    }
}

