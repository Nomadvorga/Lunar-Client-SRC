/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 *  org.lwjgl.BufferUtils
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GL15
 */
package mchorse.emoticons.skin_n_bones.api.animation;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHICCRROROHOORIOHHOIHIHHIRCOHC.OICHIRCRICRRCCOCCIRIIOCOOHOHCR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHICCRROROHOORIOHHOIHIHHIRCOHC.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.lunar.client.util.ROHRORIOICHORHHHCRCIIRRHCCCOIR;
import com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import javax.vecmath.Matrix4f;
import javax.vecmath.Vector3f;
import javax.vecmath.Vector4f;
import mchorse.emoticons.skin_n_bones.api.animation.Animation;
import mchorse.emoticons.skin_n_bones.api.animation.AnimationMeshConfig;
import mchorse.emoticons.skin_n_bones.api.bobj.BOBJArmature;
import mchorse.emoticons.skin_n_bones.api.bobj.BOBJBone;
import mchorse.emoticons.skin_n_bones.api.bobj.BOBJLoader;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;

public class AnimationMesh {
    public Animation owner;
    public HHHIHHHCCHIORIOORIHOICHOORCOOR texture;
    public String name;
    public BOBJLoader.CompiledData data;
    public BOBJArmature armature;
    public FloatBuffer vertices;
    public FloatBuffer normals;
    public FloatBuffer textcoords;
    public IntBuffer indices;
    @OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(max=5)
    public int vertexBuffer;
    @OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(max=5)
    public int normalBuffer;
    @OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(max=5)
    public int texcoordBuffer;
    @OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(max=5)
    public int indexBuffer;
    private float[] currentVertices;
    private float[] currentNormals;

    public AnimationMesh(Animation animation, String string, BOBJLoader.CompiledData compiledData) {
        super();
        this.owner = animation;
        this.name = string;
        this.data = compiledData;
        this.armature = this.data.mesh.armature;
        this.armature.initArmature();
        OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$submit(this::initBuffers);
    }

    private void initBuffers() {
        this.vertices = BufferUtils.createFloatBuffer((int)this.data.posData.length);
        this.vertices.put(this.data.posData).flip();
        this.normals = BufferUtils.createFloatBuffer((int)this.data.normData.length);
        this.normals.put(this.data.normData).flip();
        this.textcoords = BufferUtils.createFloatBuffer((int)this.data.texData.length);
        this.textcoords.put(this.data.texData).flip();
        this.indices = BufferUtils.createIntBuffer((int)this.data.indexData.length);
        this.indices.put(this.data.indexData).flip();
        if (com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getMinecraftVersion().OICOHIHIOROHRIRIIHCHOCOHHCCHOH()) {
            return;
        }
        this.vertexBuffer = GL15.glGenBuffers();
        GL15.glBindBuffer((int)34962, (int)this.vertexBuffer);
        GL15.glBufferData((int)34962, (FloatBuffer)this.vertices, (int)35048);
        this.normalBuffer = GL15.glGenBuffers();
        GL15.glBindBuffer((int)34962, (int)this.normalBuffer);
        GL15.glBufferData((int)34962, (FloatBuffer)this.normals, (int)35044);
        this.texcoordBuffer = GL15.glGenBuffers();
        GL15.glBindBuffer((int)34962, (int)this.texcoordBuffer);
        GL15.glBufferData((int)34962, (FloatBuffer)this.textcoords, (int)35044);
        this.indexBuffer = GL15.glGenBuffers();
        GL15.glBindBuffer((int)34963, (int)this.indexBuffer);
        GL15.glBufferData((int)34963, (IntBuffer)this.indices, (int)35044);
        GL15.glBindBuffer((int)34962, (int)0);
        GL15.glBindBuffer((int)34963, (int)0);
    }

    public int getFiltering() {
        return GL11.glGetTexParameteri((int)3553, (int)10241);
    }

    public void setFiltering(int n) {
        GL11.glTexParameteri((int)3553, (int)10241, (int)n);
        GL11.glTexParameteri((int)3553, (int)10240, (int)n);
    }

    public void delete() {
        if (!com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getMinecraftVersion().OICOHIHIOROHRIRIIHCHOCOHHCCHOH()) {
            GL15.glDeleteBuffers((int)this.vertexBuffer);
            GL15.glDeleteBuffers((int)this.normalBuffer);
            GL15.glDeleteBuffers((int)this.texcoordBuffer);
            GL15.glDeleteBuffers((int)this.indexBuffer);
        }
        this.vertices = null;
        this.normals = null;
        this.textcoords = null;
        this.indices = null;
    }

    public void updateMesh(boolean bl) {
        Vector4f vector4f = new Vector4f();
        Vector4f vector4f2 = new Vector4f(0.0f, 0.0f, 0.0f, 0.0f);
        Vector3f vector3f = new Vector3f();
        Vector3f vector3f2 = new Vector3f(0.0f, 0.0f, 0.0f);
        float[] fArray = this.data.posData;
        float[] fArray2 = new float[fArray.length];
        float[] fArray3 = this.data.normData;
        float[] fArray4 = new float[fArray3.length];
        Matrix4f[] matrix4fArray = this.armature.matrices;
        int n = fArray2.length / 4;
        for (int i = 0; i < n; ++i) {
            int n2 = 0;
            for (int j = 0; j < 4; ++j) {
                float f = this.data.weightData[i * 4 + j];
                if (!(f > 0.0f)) continue;
                int n3 = this.data.boneIndexData[i * 4 + j];
                vector4f.set(fArray[i * 4], fArray[i * 4 + 1], fArray[i * 4 + 2], 1.0f);
                matrix4fArray[n3].transform(vector4f);
                vector4f.scale(f);
                vector4f2.add(vector4f);
                vector3f.set(fArray3[i * 3], fArray3[i * 3 + 1], fArray3[i * 3 + 2]);
                matrix4fArray[n3].transform(vector3f);
                vector3f.scale(f);
                vector3f2.add(vector3f);
                ++n2;
            }
            if (n2 == 0) {
                vector3f2.set(fArray3[i * 3], fArray3[i * 3 + 1], fArray3[i * 3 + 2]);
                vector4f2.set(fArray[i * 4], fArray[i * 4 + 1], fArray[i * 4 + 2], 1.0f);
            }
            fArray2[i * 4] = vector4f2.x;
            fArray2[i * 4 + 1] = vector4f2.y;
            fArray2[i * 4 + 2] = vector4f2.z;
            fArray2[i * 4 + 3] = vector4f2.w;
            fArray4[i * 3] = vector3f2.x;
            fArray4[i * 3 + 1] = vector3f2.y;
            fArray4[i * 3 + 2] = vector3f2.z;
            vector4f2.set(0.0f, 0.0f, 0.0f, 0.0f);
            vector3f2.set(0.0f, 0.0f, 0.0f);
        }
        if (bl) {
            this.currentNormals = fArray4;
            this.currentVertices = fArray2;
        } else {
            this.updateVertices(fArray2);
            this.updateNormals(fArray4);
        }
    }

    @OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(max=5)
    public void updateVertices(float[] fArray) {
        this.vertices.clear();
        this.vertices.put(fArray).flip();
        GL15.glBindBuffer((int)34962, (int)this.vertexBuffer);
        GL15.glBufferData((int)34962, (FloatBuffer)this.vertices, (int)35048);
    }

    @OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(max=5)
    public void updateNormals(float[] fArray) {
        this.normals.clear();
        this.normals.put(fArray).flip();
        GL15.glBindBuffer((int)34962, (int)this.normalBuffer);
        GL15.glBufferData((int)34962, (FloatBuffer)this.normals, (int)35048);
    }

    @OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=6)
    public void renderModern(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, AnimationMeshConfig animationMeshConfig, HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI, boolean bl, AnimationMeshConfig.ExtraRenderedSprite extraRenderedSprite) {
        CRHICOOOCRHRIIHHOHHCRHICHIHROC cRHICOOOCRHRIIHHOHHCRHICHIHROC;
        CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
        if (animationMeshConfig != null && !animationMeshConfig.visible) {
            return;
        }
        if (this.currentVertices == null) {
            this.currentVertices = this.data.posData;
        }
        if (this.currentNormals == null) {
            this.currentNormals = this.data.normData;
        }
        float[] fArray = this.currentVertices;
        float[] fArray2 = this.currentNormals;
        int n = animationMeshConfig != null ? animationMeshConfig.color : 0xFFFFFF;
        HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR = this.getTexture(animationMeshConfig);
        HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI2 = hRIIORRRCCIIHRRIOHOHHIHROCIOHI;
        if (extraRenderedSprite != null) {
            hHHIHHHCCHIORIOORIHOICHOORCOOR = extraRenderedSprite.atlasLocation;
            hRIIORRRCCIIHRRIOHOHHIHROCIOHI = extraRenderedSprite.sprite.bridge$wrap(hRIIORRRCCIIHRRIOHOHHIHROCIOHI);
        }
        if ((cRRRHIIOROHIIOHRHHHRHOHIHCROHC = (cRHICOOOCRHRIIHHOHHCRHICHIHROC = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getTextureManager().bridge$getTexture(hHHIHHHCCHIORIOORIHOICHOORCOOR)).HCRCCIRICIICHCHROIOOIIHOHHIIOI()) instanceof RRHICHRIRRRCORIIIOICHIOIROCCRO) {
            RRHICHRIRRRCORIIIOICHIOIROCCRO rRHICHRIRRRCORIIIOICHIOIROCCRO = (RRHICHRIRRRCORIIIOICHIOIROCCRO)cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
            rRHICHRIRRRCORIIIOICHIOIROCCRO.COIRICIRIIORIRCORHOHICHOHHHRHO(true);
        }
        if (hHHIHHHCCHIORIOORIHOICHOORCOOR != null && !hHHIHHHCCHIORIOORIHOICHOORCOOR.bridge$getPath().contains("leather")) {
            n = 0xFFFFFF;
        }
        int n2 = ROHRORIOICHORHHHCRCIIRRHCCCOIR.RICOCIIRRROHRICORHORRCIHIOIHRI(n);
        int n3 = ROHRORIOICHORHHHCRCIIRRHCCCOIR.ORCIOOIIHRRRHRHOHIROHIIOROIOIO(n);
        int n4 = ROHRORIOICHORHHHCRCIIRRHCCCOIR.HHRIHRRCCRRRIHRIORCORHIHRICORR(n);
        CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC = hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.HOOIOCIHRHIHCRRORICHHOIIRHOCRR().bridge$last();
        int n5 = hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.ORRIROCCOHHIIRHHRIOROOHICIRIOC().get();
        for (int i = 0; i < fArray.length / 4; ++i) {
            float f = fArray[i * 4];
            float f2 = fArray[i * 4 + 1];
            float f3 = fArray[i * 4 + 2];
            float f4 = fArray[i * 4 + 3];
            float f5 = fArray2[i * 3];
            float f6 = fArray2[i * 3 + 1];
            float f7 = fArray2[i * 3 + 2];
            float f8 = this.data.texData[i * 2];
            float f9 = this.data.texData[i * 2 + 1];
            hRIIORRRCCIIHRRIOHOHHIHROCIOHI.bridge$vertex(cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.bridge$pose(), f / f4, f2 / f4, f3 / f4).bridge$color(n2, n3, n4, 255).bridge$uv(f8, f9).bridge$overlayCoords(0, 10).bridge$uv2(n5 & 0xFFFF, n5 >> 16 & 0xFFFF).bridge$normal(cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.bridge$normal(), f5, f6, f7).bridge$endVertex();
            if (i % 3 != 2 || !bl || !(hRIIORRRCCIIHRRIOHOHHIHROCIOHI2 instanceof com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)) continue;
            com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO = (com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO)((Object)hRIIORRRCCIIHRRIOHOHHIHROCIOHI2);
            HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI3 = oOCOIOIHCHOOHHROIHHRIRHIOCCOHO.bridge$first();
            hRIIORRRCCIIHRRIOHOHHIHROCIOHI3.bridge$vertex(cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.bridge$pose(), f / f4, f2 / f4, f3 / f4).bridge$color(n2, n3, n4, 255).bridge$uv(f8, f9).bridge$overlayCoords(0, 10).bridge$uv2(n5 & 0xFFFF, n5 >> 16 & 0xFFFF).bridge$normal(cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.bridge$normal(), f5, f6, f7).bridge$endVertex();
        }
    }

    @OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(max=5)
    public void renderLegacy(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR oCOCOCCRHCHOHCCHOROCHRHOIIIIRR, ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO, AnimationMeshConfig animationMeshConfig) {
        int n;
        OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RCRCOHOIRHIIRIIIOOOHIIHOCIICRI();
        OICHIRCRICRRCCOCCIRIIOCOOHOHCR oICHIRCRICRRCCOCCIRIIOCOOHOHCR = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRRIOCCRRHOHIRHCIHIRHHHRIORRCR().bridge$getTextureManager();
        if (animationMeshConfig != null && !animationMeshConfig.visible) {
            return;
        }
        HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR = this.getTexture(animationMeshConfig);
        boolean bl = animationMeshConfig != null && animationMeshConfig.smooth;
        boolean bl2 = animationMeshConfig != null && animationMeshConfig.normals;
        boolean bl3 = animationMeshConfig == null || animationMeshConfig.lighting;
        float f = oOOIOHCCCRHHIIRHHIORRIOIRORICO.IRHIROHOCCIRICHHORHICHOCOHHOOC();
        float f2 = oOOIOHCCCRHHIIRHHIORRIOIRORICO.IOIHCHROCORHHCOHRHOIRRHIRCOCIH();
        CRHICOOOCRHRIIHHOHHCRHICHIHROC cRHICOOOCRHRIIHHOHHCRHICHIHROC = oICHIRCRICRRCCOCCIRIIOCOOHOHCR.bridge$getTexture(hHHIHHHCCHIORIOORIHOICHOORCOOR);
        CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = cRHICOOOCRHRIIHHOHHCRHICHIHROC.HCRCCIRICIICHCHROIOOIIHOHHIIOI();
        if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC instanceof RRHICHRIRRRCORIIIOICHIOIROCCRO) {
            RRHICHRIRRRCORIIIOICHIOIROCCRO rRHICHRIRRRCORIIIOICHIOIROCCRO = (RRHICHRIRRRCORIIIOICHIOIROCCRO)cRRRHIIOROHIIOHRHHHRHOHIHCROHC;
            rRHICHRIRRRCORIIIOICHIOIROCCRO.COIRICIRIIORIRCORHOHICHOHHHRHO(true);
        }
        if (hHHIHHHCCHIORIOORIHOICHOORCOOR != null) {
            oICHIRCRICRRCCOCCIRIIOCOOHOHCR.bridge$bindTexture(hHHIHHHCCHIORIOORIHOICHOORCOOR);
            if (animationMeshConfig != null) {
                this.setFiltering(animationMeshConfig.filtering);
            }
        }
        if (bl && bl2) {
            oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.GL_SMOOTH);
        }
        if (!bl2) {
            oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.HORRCIHRRICOHIRCROHHICHHOIHCRR();
        }
        if (!bl3) {
            oOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oOOIOHCCCRHHIIRHHIORRIOIRORICO.HRICHRORCCRRRCRIHIRIICHOOORHCI(), 240.0f, 240.0f);
        }
        int n2 = n = animationMeshConfig != null ? animationMeshConfig.color : 0xFFFFFF;
        if (hHHIHHHCCHIORIOORIHOICHOORCOOR != null && !hHHIHHHCCHIORIOORIHOICHOORCOOR.bridge$getPath().contains("leather")) {
            n = 0xFFFFFF;
        }
        float f3 = (float)(n >> 16 & 0xFF) / 255.0f;
        float f4 = (float)(n >> 8 & 0xFF) / 255.0f;
        float f5 = (float)(n & 0xFF) / 255.0f;
        oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(f3, f4, f5, 1.0f);
        oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.RICOCIIRRROHRICORHORRCIHIOIHRI();
        oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.HOOHCIRIHIHIHRHOROHORROHCOROOC();
        GL15.glBindBuffer((int)34962, (int)this.vertexBuffer);
        GL11.glVertexPointer((int)4, (int)5126, (int)0, (long)0L);
        GL15.glBindBuffer((int)34962, (int)this.normalBuffer);
        GL11.glNormalPointer((int)5126, (int)0, (long)0L);
        GL15.glBindBuffer((int)34962, (int)this.texcoordBuffer);
        GL11.glTexCoordPointer((int)2, (int)5126, (int)0, (long)0L);
        GL11.glEnableClientState((int)32884);
        GL11.glEnableClientState((int)32885);
        GL11.glEnableClientState((int)32888);
        GL15.glBindBuffer((int)34963, (int)this.indexBuffer);
        GL11.glDrawElements((int)4, (int)this.data.indexData.length, (int)5125, (long)0L);
        GL15.glBindBuffer((int)34963, (int)0);
        GL15.glBindBuffer((int)34962, (int)0);
        GL11.glDisableClientState((int)32884);
        GL11.glDisableClientState((int)32885);
        GL11.glDisableClientState((int)32888);
        if (bl && bl2) {
            oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.GL_FLAT);
        }
        if (!bl2) {
            oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.RCCCHCHRRCIIHRRRHOHHRCHHICRRRI();
        }
        if (!bl3) {
            oOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(oOOIOHCCCRHHIIRHHIORRIOIRORICO.HRICHRORCCRRRCRIHIRIICHOOORHCI(), f, f2);
        }
        oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.HICHRCIIIRIHIHRICIOIRRHCRHCIHI();
        oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.HCIHCHOIRHICOHOIRCIHCRCICRRCOO();
        oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.GL_SRC_ALPHA, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.GL_ONE_MINUS_SRC_ALPHA);
        if (iCOIIRIRRICCHHCCHRIHCHIROCOOHO.bridge$getGameSettings().bridge$showDebugInfo() && !iCOIIRIRRICCHHCCHRIHCHIROCOOHO.bridge$getGameSettings().bridge$isHideGui()) {
            oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.HORRCIHRRICOHIRCROHHICHHOIHCRR();
            oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.ROORHCRRCIICRHORCCCCHHHRCRRIOC();
            oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.CICOHICROHIIIHCOIIROCCICOHOIHI();
            for (BOBJBone bOBJBone : this.data.mesh.armature.orderedBones) {
                Vector4f vector4f = new Vector4f(0.0f, 0.0f, 0.0f, 1.0f);
                Vector4f vector4f2 = new Vector4f(0.0f, bOBJBone.length, 0.0f, 1.0f);
                Vector4f vector4f3 = new Vector4f(0.1f, 0.0f, 0.0f, 1.0f);
                Vector4f vector4f4 = new Vector4f(0.0f, 0.1f, 0.0f, 1.0f);
                Vector4f vector4f5 = new Vector4f(0.0f, 0.0f, 0.1f, 1.0f);
                Matrix4f matrix4f = bOBJBone.mat;
                matrix4f.transform(vector4f);
                matrix4f.transform(vector4f2);
                matrix4f.transform(vector4f3);
                matrix4f.transform(vector4f4);
                matrix4f.transform(vector4f5);
                GL11.glPointSize((float)5.0f);
                GL11.glBegin((int)0);
                oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(1.0f, 1.0f, 1.0f);
                GL11.glVertex3f((float)vector4f.x, (float)vector4f.y, (float)vector4f.z);
                GL11.glEnd();
                GL11.glLineWidth((float)1.0f);
                GL11.glBegin((int)1);
                oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(0.9f, 0.9f, 0.9f);
                GL11.glVertex3f((float)vector4f.x, (float)vector4f.y, (float)vector4f.z);
                GL11.glVertex3f((float)vector4f2.x, (float)vector4f2.y, (float)vector4f2.z);
                GL11.glEnd();
                GL11.glLineWidth((float)2.0f);
                GL11.glBegin((int)1);
                oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(1.0f, 0.0f, 0.0f);
                GL11.glVertex3f((float)vector4f.x, (float)vector4f.y, (float)vector4f.z);
                GL11.glVertex3f((float)vector4f3.x, (float)vector4f3.y, (float)vector4f3.z);
                GL11.glEnd();
                GL11.glBegin((int)1);
                oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(0.0f, 1.0f, 0.0f);
                GL11.glVertex3f((float)vector4f.x, (float)vector4f.y, (float)vector4f.z);
                GL11.glVertex3f((float)vector4f4.x, (float)vector4f4.y, (float)vector4f4.z);
                GL11.glEnd();
                GL11.glBegin((int)1);
                oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(0.0f, 0.0f, 1.0f);
                GL11.glVertex3f((float)vector4f.x, (float)vector4f.y, (float)vector4f.z);
                GL11.glVertex3f((float)vector4f5.x, (float)vector4f5.y, (float)vector4f5.z);
                GL11.glEnd();
            }
            oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(1.0f, 1.0f, 1.0f);
            GL11.glLineWidth((float)1.0f);
            oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.OIIRHIIOIORCIRIOHCHIOOICRHRHIR();
            oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.RCCCHCHRRCIIHRRRHOHHRCHHICRRRI();
            oCOCOCCRHCHOHCCHOROCHRHOIIIIRR.ORHRRCORORRHIRIHHHICIOORIHOOIR();
        }
    }

    public HHHIHHHCCHIORIOORIHOICHOORCOOR getTexture(AnimationMeshConfig animationMeshConfig) {
        if (animationMeshConfig == null) {
            return this.texture;
        }
        return animationMeshConfig.texture == null ? this.texture : animationMeshConfig.texture;
    }
}

