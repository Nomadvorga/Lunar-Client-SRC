/*
 * Decompiled with CFR 0.152.
 */
package com.moonsworth.lunar.client.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;

import javax.vecmath.Matrix4f;
import javax.vecmath.Vector3f;
import mchorse.emoticons.morph.Morph;

public class HRIIORRRCCIIHRRIOHOHHIHROCIOHI {
    final private float[] HOHRHHHOIHIIHHCHIIIRIROOOIHIOR;
    final private float[] rotation;
    final private float[] scale;
    static public final HRIIORRRCCIIHRRIOHOHHIHROCIOHI IOIRCCHIOIIHCCCOROHIIHRICIOOHR = new HRIIORRRCCIIHRRIOHOHHIHROCIOHI();
    static final private Matrix4f HCHHCIOIIIOHOOOROIROOHCCHRCICH = new Matrix4f();

    private HRIIORRRCCIIHRRIOHOHHIHROCIOHI() {
        super();
        this.HOHRHHHOIHIIHHCHIIIRIROOOIHIOR = null;
        this.rotation = null;
        this.scale = null;
    }

    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI(Morph morph) {
        super();
        this.HOHRHHHOIHIIHHCHIIIRIROOOIHIOR = morph.getTranslate();
        this.rotation = morph.getRotation();
        this.scale = morph.getScale();
    }

    public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(Matrix4f matrix4f) {
        if (this.HOHRHHHOIHIIHHCHIIIRIROOOIHIOR != null && this.HOHRHHHOIHIIHHCHIIIRIROOOIHIOR.length == 3) {
            HCHHCIOIIIOHOOOROIROOHCCHRCICH.setIdentity();
            HCHHCIOIIIOHOOOROIROOHCCHRCICH.setTranslation(new Vector3f(this.HOHRHHHOIHIIHHCHIIIRIROOOIHIOR[0], this.HOHRHHHOIHIIHHCHIIIRIROOOIHIOR[1], this.HOHRHHHOIHIIHHCHIIIRIROOOIHIOR[2]));
            matrix4f.mul(HCHHCIOIIIOHOOOROIROOHCCHRCICH);
        }
        if (this.rotation != null && this.rotation.length == 3) {
            HCHHCIOIIIOHOOOROIROOHCCHRCICH.rotX((float)Math.toRadians(this.rotation[0]));
            matrix4f.mul(HCHHCIOIIIOHOOOROIROOHCCHRCICH);
            HCHHCIOIIIOHOOOROIROOHCCHRCICH.rotY((float)Math.toRadians(this.rotation[1]));
            matrix4f.mul(HCHHCIOIIIOHOOOROIROOHCCHRCICH);
            HCHHCIOIIIOHOOOROIROOHCCHRCICH.rotZ((float)Math.toRadians(this.rotation[2]));
            matrix4f.mul(HCHHCIOIIIOHOOOROIROOHCCHRCICH);
        }
        if (this.scale != null && this.scale.length == 3) {
            HCHHCIOIIIOHOOOROIROOHCCHRCICH.setIdentity();
            HCHHCIOIIIOHOOOROIROOHCCHRCICH.setM00(this.scale[0]);
            HCHHCIOIIIOHOOOROIROOHCCHRCICH.setM11(this.scale[1]);
            HCHHCIOIIIOHOOOROIROOHCCHRCICH.setM22(this.scale[2]);
            matrix4f.mul(HCHHCIOIIIOHOOOROIROOHCCHRCICH);
        }
    }

    static {
    }
}

