/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lombok.Generated
 */
package mchorse.emoticons.capabilities.cosmetic;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.lunar.client.util.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.ROHRORIOICHORHHHCRCIIRRHCCCOIR;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.vecmath.Vector4f;
import lombok.Generated;
import mchorse.emoticons.api.animation.model.AnimatorEmoticonsController;
import mchorse.emoticons.capabilities.cosmetic.ICosmetic;
import mchorse.emoticons.common.emotes.Emote;
import mchorse.emoticons.skin_n_bones.api.animation.AnimationMeshConfig;
import mchorse.emoticons.skin_n_bones.api.animation.model.ActionConfig;
import mchorse.emoticons.skin_n_bones.api.animation.model.ActionPlayback;
import mchorse.emoticons.skin_n_bones.api.bobj.BOBJArmature;

public class EmoteController
implements ICosmetic {
    public AnimatorEmoticonsController animator;
    public ActionPlayback emoteAction;
    public Emote emote;
    public ICosmetic.CosmeticMode mode = ICosmetic.CosmeticMode.CLIENT;
    public int emoteTimer;
    private double lastX;
    private double lastY;
    private double lastZ;
    private static final Map<UUID, ICosmetic> cache = new HashMap<UUID, ICosmetic>();

    public EmoteController() {
        super();
    }

    public static ICosmetic get(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC) {
        return EmoteController.get(cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.bridge$getUniqueID());
    }

    public static ICosmetic get(UUID uUID2) {
        return cache.computeIfAbsent(uUID2, uUID -> new EmoteController());
    }

    public static void postUpdate(CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        if (!cache.containsKey(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$getUniqueID())) {
            return;
        }
        cache.get(cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$getUniqueID()).update(cRRRHIIOROHIIOHRHHHRHOHIHCROHC);
    }

    public static void clearCache() {
        cache.clear();
    }

    @Override
    public ICosmetic.CosmeticMode getMode() {
        return this.mode;
    }

    @Override
    public void setMode(ICosmetic.CosmeticMode cosmeticMode) {
        this.mode = cosmeticMode;
    }

    @Override
    public void setEmote(Emote emote, CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$getWorld().bridge$isRemote()) {
            this.stopAction();
        }
        if (EmoteController.avoidEmote(cRRRHIIOROHIIOHRHHHRHOHIHCROHC)) {
            this.stopAction();
            return;
        }
        this.emote = emote;
        this.emoteTimer = 0;
        if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$getWorld().bridge$isRemote()) {
            this.setActionEmote(emote, cRRRHIIOROHIIOHRHHHRHOHIHCROHC);
        }
    }

    public static boolean avoidEmote(CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC) {
        return cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$isSneaking() || cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$isRiding() || cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$isSwimming() || cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$isElytraFlying();
    }

    @Override
    public Emote getEmote() {
        return this.emote;
    }

    @Override
    public void update(RRHICHRIRRRCORIIIOICHIOIROCCRO rRHICHRIRRRCORIIIOICHIOIROCCRO) {
        if (rRHICHRIRRRCORIIIOICHIOIROCCRO.bridge$getWorld().bridge$isRemote()) {
            this.updateClient(rRHICHRIRRRCORIIIOICHIOIROCCRO);
        }
    }

    public int loopsDone() {
        if (this.emoteTimer < this.emote.duration) {
            return 0;
        }
        return (int)Math.floor((double)this.emoteTimer / (double)this.emote.duration);
    }

    private void updateClient(RRHICHRIRRRCORIIIOICHIOIROCCRO rRHICHRIRRRCORIIIOICHIOIROCCRO) {
        if (this.mode != ICosmetic.CosmeticMode.SERVER) {
            if (this.emote != null) {
                double d;
                boolean bl = false;
                if ((this.emote.shouldStopOnMove() || rRHICHRIRRRCORIIIOICHIOIROCCRO.bridge$isRiding() || rRHICHRIRRRCORIIIOICHIOIROCCRO.bridge$isElytraFlying() || rRHICHRIRRRCORIIIOICHIOIROCCRO.bridge$isSwimming()) && (d = Math.abs(rRHICHRIRRRCORIIIOICHIOIROCCRO.bridge$getPosX() - this.lastX + (rRHICHRIRRRCORIIIOICHIOIROCCRO.bridge$getPosY() - this.lastY) + (rRHICHRIRRRCORIIIOICHIOIROCCRO.bridge$getPosZ() - this.lastZ))) > 0.015) {
                    bl = true;
                }
                if (((CRRRHIIOROHIIOHRHHHRHOHIHCROHC)rRHICHRIRRRCORIIIOICHIOIROCCRO).bridge$isUsingItem()) {
                    bl = true;
                }
                if (rRHICHRIRRRCORIIIOICHIOIROCCRO.bridge$isSneaking()) {
                    bl = true;
                }
                if (bl || this.emote.shouldLimitLoop() && this.loopsDone() > this.emote.loops() || !this.emote.looping && this.emoteTimer >= this.emote.duration) {
                    OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().OCHCOOICCCCCIOCHCHIOROROCOIOCC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((CRRRHIIOROHIIOHRHHHRHOHIHCROHC)rRHICHRIRRRCORIIIOICHIOIROCCRO, false);
                }
            }
            this.lastX = rRHICHRIRRRCORIIIOICHIOIROCCRO.bridge$getPosX();
            this.lastY = rRHICHRIRRRCORIIIOICHIOIROCCRO.bridge$getPosY();
            this.lastZ = rRHICHRIRRRCORIIIOICHIOIROCCRO.bridge$getPosZ();
        }
        if (this.emote != null && this.emoteAction != null) {
            ++this.emoteTimer;
        }
        if (this.animator != null) {
            this.animator.update(rRHICHRIRRRCORIIIOICHIOIROCCRO);
        }
    }

    private void stopAction() {
        if (this.emote != null) {
            this.emote.stopAnimation(this.animator);
            this.emote = null;
        }
    }

    private void setActionEmote(Emote emote, OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO) {
        if (this.animator == null) {
            this.setupAnimator(oOOIOHCCCRHHIIRHHIORRIOIRORICO);
        }
        if (emote != null && this.animator != null && this.animator.config != null) {
            ActionConfig actionConfig = this.animator.config.config.actions.getConfig("emote_" + emote.name);
            if (emote.name.equals("gun_lean")) {
                actionConfig.tick = 8;
            }
            this.emoteAction = this.animator.animation.createAction(null, actionConfig, emote.looping);
            this.animator.setEmote(this.emoteAction);
            emote.startAnimation(this.animator);
        } else {
            this.emoteAction = null;
            if (this.animator != null) {
                this.animator.setEmote(null);
            }
        }
    }

    @Override
    public boolean shouldRender(OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO) {
        return this.animator != null && this.emote != null && oOOIOHCCCRHHIIRHHIORRIOIRORICO.bridge$isEmoting();
    }

    @Override
    public boolean renderLegacy(COCIOCRRHIIRIROIHICIROOIIHCHIR cOCIOCRRHIIRIROIHICIROOIIHCHIR, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, double d, double d2, double d3) {
        if (this.animator == null) {
            this.setupAnimator(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
        }
        if (this.shouldRender(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC)) {
            ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRRIOCCRRHOHIRHCIHIRHHHRIORRCR();
            com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2 = iCOIIRIRRICCHHCCHRIHCHIROCOOHO.bridge$getEntityRenderDispatcher();
            cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.bridge$getLocationSkin();
            Object object = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.bridge$defaultPlayerRenderer().hasModernSkin(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) ? cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.bridge$getSkinType() : "legacy";
            Boolean bl = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().RCORCIHOIIRIHOIROIOCCCCHHOCHHC().IHHRIHHRIROIICHHCHHRHRHCRRICIR().IHIHIOHROOCIIRIHROOCIIRCOIIOOR().CRROCOHOCHOCHHCOCRCRHCOROOIIIR();
            if (bl.booleanValue() && OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION != 0) {
                object = (String)object + "_simple";
            }
            if (!((String)object).equals(this.animator.animationName)) {
                this.animator.animationName = object;
                this.animator.animation = null;
                this.animator.fetchAnimation();
            }
            if (this.animator == null || this.animator.animation == null) {
                return false;
            }
            AnimationMeshConfig animationMeshConfig = this.animator.userConfig.meshes.get("body");
            if (animationMeshConfig != null) {
                animationMeshConfig.texture = cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.bridge$getLocationSkin();
            }
            OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().RRHHOOIOHICCCHHRIHCRRHRHHHIHOC().OIRRICCOCOCICRROICRCHIIRHIICOI();
            this.animator.renderLegacy(cOCIOCRRHIIRIROIHICIROOIIHCHIR, cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, d, d2, d3, cOCIOCRRHIIRIROIHICIROOIIHCHIR.ORRIRICIRCHIIOCIROCORIOIOIRHIR());
            BOBJArmature bOBJArmature = this.animator.animation.meshes.get((int)0).armature;
            com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ROHRORIOICHORHHHCRCIIRRHCCCOIR rOHRORIOICHORHHHCRCIIRRHCCCOIR = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COICOHIIRHIHIRRICCROCCIHCHRCOI();
            if (rOHRORIOICHORHHHCRCIIRRHCCCOIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC) && OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().RCCRHCOOORIHHCOOIRHIIRHHRCRCOC().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC)) {
                Vector4f vector4f = this.animator.calcPosition(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, bOBJArmature.bones.get("head"), 0.0f, 0.0f, 0.0f, cOCIOCRRHIIRIROIHICIROOIIHCHIR.ORRIRICIRCHIIOCIROCORIOIOIRHIR());
                float f = vector4f.x - (float)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.bridge$viewerPosX();
                float f2 = vector4f.y - (float)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.bridge$viewerPosY() + 0.7f;
                float f3 = vector4f.z - (float)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC2.bridge$viewerPosZ();
                if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().CCIRHHIOHHRRCHRRCOCIHCIICRORRC().ROHIRRCOHOHIRCRCIHCHCCCRHHRHCO().isEnabled() && OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HIHCHOIRRRRHICOORCIRIRCRIOICRC().HCCHHCIIRHOOIHCHRIHIOOIOOIHOII().containsKey(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.bridge$getUniqueID())) {
                    OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COIHOHIIRHHRROORIIRORHIOHHRCRO().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OCCCRIOCCCOCOHHROCOICRIIHCICIC.HCICROIRIRHCCICIHROOIHRHHRCORO(), (List)OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HIHCHOIRRRRHICOORCIRIRCRIOICRC().HCCHHCIIRHOOIHCHRIHIOOIOOIHOII().get(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.bridge$getUniqueID()), (double)f, (double)f2, (double)f3, -0.3f, false, true, (CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
                } else {
                    OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COIHOHIIRHHRROORIIRORHIOHHRCRO().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OCCCRIOCCCOCOHHROCOICRIIHCICIC.HCICROIRIRHCCICIHROOIHRHHRCORO(), cIOOHHCHIIHOOIIRRIIHHRCOICOIOC.bridge$getDisplayNameComponent(), (double)f, (double)f2, (double)f3, -0.3f, false, true, (CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC)cIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
                }
            }
            if (this.emote != null && this.emoteAction != null && !iCOIIRIRRICCHHCCHRIHCHIROCOOHO.bridge$isGamePaused()) {
                int n = (int)this.emoteAction.getTick(cOCIOCRRHIIRIROIHICIROOIIHCHIR.ORRIRICIRCHIIOCIROCORIOIOIRHIR());
                this.emote.progressAnimation(cIOOHHCHIIHOOIIRRIIHHRCOICOIOC, bOBJArmature, this.animator, n, cOCIOCRRHIIRIROIHICIROOIIHCHIR.ORRIRICIRCHIIOCIROCORIOIOIRHIR());
            }
            return true;
        }
        return false;
    }

    @Override
    public ROHRORIOICHORHHHCRCIIRRHCCCOIR renderModern(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO, double d, double d2, double d3) {
        if (this.animator == null) {
            this.setupAnimator(oOOIOHCCCRHHIIRHHIORRIOIRORICO);
        }
        ROHRORIOICHORHHHCRCIIRRHCCCOIR rOHRORIOICHORHHHCRCIIRRHCCCOIR = new ROHRORIOICHORHHHCRCIIRRHCCCOIR();
        if (this.shouldRender(oOOIOHCCCRHHIIRHHIORRIOIRORICO)) {
            Object object;
            boolean bl = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getEntityRenderDispatcher().bridge$defaultPlayerRenderer().hasModernSkin(oOOIOHCCCRHHIIRHHIORRIOIRORICO);
            Object object2 = object = bl ? oOOIOHCCCRHHIIRHHIORRIOIRORICO.bridge$getSkinType() : "legacy";
            if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION != 0 && OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().RCORCIHOIIRIHOIROIOCCCCHHOCHHC().IHHRIHHRIROIICHHCHHRHRHCRRICIR().IHIHIOHROOCIIRIHROOCIIRCOIIOOR().CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue()) {
                object = (String)object + "_simple";
            }
            if (!((String)object).equals(this.animator.animationName)) {
                this.animator.animationName = object;
                this.animator.animation = null;
                this.animator.fetchAnimation();
            }
            if (this.animator == null || this.animator.animation == null) {
                return rOHRORIOICHORHHHCRCIIRRHCCCOIR;
            }
            this.animator.userConfig.meshes.get((Object)"body").texture = oOOIOHCCCRHHIIRHHIORRIOIRORICO.bridge$getLocationSkin();
            float f = oOOIOHCCCRHHIIRHHIORRIOIRORICO.bridge$getScale();
            hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.scale(f, f, f);
            BOBJArmature bOBJArmature = this.animator.animation.meshes.get((int)0).armature;
            ICOIIRIRRICCHHCCHRIHCHIROCOOHO iCOIIRIRRICCHHCCHRIHCHIROCOOHO = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRRIOCCRRHOHIRHCIHIRHHHRIORRCR();
            if (this.emote != null && !iCOIIRIRRICCHHCCHRIHCHIROCOOHO.bridge$isGamePaused() && this.emoteAction != null) {
                int n = (int)this.emoteAction.getTick(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.ORRIRICIRCHIIOCIROCORIOIOIRHIR());
                this.emote.progressAnimation(oOOIOHCCCRHHIIRHHIORRIOIRORICO, bOBJArmature, this.animator, n, hCOOHOOCIIIHOICIOCHCOCCOIIIIIH.ORRIRICIRCHIIOCIROCORIOIOIRHIR());
            }
            OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().RRHHOOIOHICCCHHRIHCRRHRHHHIHOC().OIRRICCOCOCICRROICRCHIIRHIICOI();
            rOHRORIOICHORHHHCRCIIRRHCCCOIR.ORHCORIOORICHOCHOHHCCRRHOICOCH(this.animator.renderModern(hCOOHOOCIIIHOICIOCHCOCCOIIIIIH, oOOIOHCCCRHHIIRHHIORRIOIRORICO, rOHRORIOICHORHHHCRCIIRRHCCCOIR, d, d2, d3));
        }
        return rOHRORIOICHORHHHCRCIIRRHCCCOIR;
    }

    public void setupAnimator(OOOIOHCCCRHHIIRHHIORRIOIRORICO oOOIOHCCCRHHIIRHHIORRIOIRORICO) {
        Object object;
        boolean bl = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getEntityRenderDispatcher().bridge$defaultPlayerRenderer().hasModernSkin(oOOIOHCCCRHHIIRHHIORRIOIRORICO);
        Object object2 = object = bl ? oOOIOHCCCRHHIIRHHIORRIOIRORICO.bridge$getSkinType() : "legacy";
        if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION != 0 && OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().RCORCIHOIIRIHOIROIOCCCCHHOCHHC().IHHRIHHRIROIICHHCHHRHRHCRRICIR().IHIHIOHROOCIIRIHROOCIIRCOIIOOR().CRROCOHOCHOCHHCOCRCRHCOROOIIIR().booleanValue()) {
            object = (String)object + "_simple";
        }
        this.animator = new AnimatorEmoticonsController((String)object);
        this.animator.fetchAnimation();
    }

    public boolean isEmoting() {
        return this.emote != null && this.animator != null;
    }

    public boolean shouldRenderCape() {
        return this.isEmoting() && this.emote.shouldRenderCape();
    }

    @Generated
    public static Map<UUID, ICosmetic> getCache() {
        return cache;
    }

    static {
    }
}

