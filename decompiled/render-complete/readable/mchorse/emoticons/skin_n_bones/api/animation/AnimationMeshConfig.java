/*
 * Decompiled with CFR 0.152.
 */
package mchorse.emoticons.skin_n_bones.api.animation;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHICCRROROHOORIOHHOIHIHHIRCOHC.COIRICIRIIORIRCORHOHICHOHHHRHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;

public class AnimationMeshConfig {
    public HHHIHHHCCHIORIOORIHOICHOORCOOR texture;
    public ExtraRenderedSprite extraAttachedPass;
    public int filtering = 9728;
    public boolean normals = false;
    public boolean smooth = false;
    public boolean visible = true;
    public boolean lighting = true;
    public int color = 10511680;
    public boolean animatedTexture = false;
    public boolean hasLoadedAnimatedTexture;

    public AnimationMeshConfig() {
        super();
    }

    public AnimationMeshConfig mchorse_emoticons_skin_n_bones_api_animation_AnimationMeshConfig_clone() {
        AnimationMeshConfig animationMeshConfig = new AnimationMeshConfig();
        animationMeshConfig.texture = this.texture;
        animationMeshConfig.filtering = this.filtering;
        animationMeshConfig.normals = this.normals;
        animationMeshConfig.smooth = this.smooth;
        animationMeshConfig.visible = this.visible;
        animationMeshConfig.lighting = this.lighting;
        animationMeshConfig.color = this.color;
        animationMeshConfig.animatedTexture = this.animatedTexture;
        animationMeshConfig.hasLoadedAnimatedTexture = this.hasLoadedAnimatedTexture;
        return animationMeshConfig;
    }

    public Object java_lang_Object_clone() {
        return this.mchorse_emoticons_skin_n_bones_api_animation_AnimationMeshConfig_clone();
    }

    public static final class ExtraRenderedSprite {
        public HHHIHHHCCHIORIOORIHOICHOORCOOR atlasLocation;
        public COIRICIRIIORIRCORHOHICHOHHHRHO sprite;
        public HRIIORRRCCIIHRRIOHOHHIHROCIOHI renderType;

        public ExtraRenderedSprite(HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR, COIRICIRIIORIRCORHOHICHOHHHRHO cOIRICIRIIORIRCORHOHICHOHHHRHO, HRIIORRRCCIIHRRIOHOHHIHROCIOHI hRIIORRRCCIIHRRIOHOHHIHROCIOHI) {
            super();
            this.atlasLocation = hHHIHHHCCHIORIOORIHOICHOORCOOR;
            this.sprite = cOIRICIRIIORIRCORHOHICHOHHHRHO;
            this.renderType = hRIIORRRCCIIHRRIOHOHHIHROCIOHI;
        }
    }
}

