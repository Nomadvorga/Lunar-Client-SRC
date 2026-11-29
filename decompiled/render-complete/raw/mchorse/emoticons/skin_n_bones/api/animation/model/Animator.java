/*
 * Decompiled with CFR 0.152.
 */
package mchorse.emoticons.skin_n_bones.api.animation.model;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.RHRIIIOICIOOICOHOIHHIIRORHORIR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import mchorse.emoticons.skin_n_bones.api.animation.Animation;
import mchorse.emoticons.skin_n_bones.api.animation.model.ActionPlayback;
import mchorse.emoticons.skin_n_bones.api.animation.model.AnimatorActionsConfig;
import mchorse.emoticons.skin_n_bones.api.animation.model.AnimatorController;
import mchorse.emoticons.skin_n_bones.api.animation.model.IAnimator;
import mchorse.emoticons.skin_n_bones.api.bobj.BOBJArmature;

public class Animator
implements IAnimator {
    public ActionPlayback idle;
    public ActionPlayback walking;
    public ActionPlayback running;
    public ActionPlayback sprinting;
    public ActionPlayback crouching;
    public ActionPlayback crouchingIdle;
    public ActionPlayback swimming;
    public ActionPlayback swimmingIdle;
    public ActionPlayback flying;
    public ActionPlayback flyingIdle;
    public ActionPlayback riding;
    public ActionPlayback ridingIdle;
    public ActionPlayback dying;
    public ActionPlayback falling;
    public ActionPlayback sleeping;
    public ActionPlayback jump;
    public ActionPlayback swipe;
    public ActionPlayback hurt;
    public ActionPlayback land;
    public ActionPlayback shoot;
    public ActionPlayback consume;
    public ActionPlayback emote;
    public ActionPlayback active;
    public ActionPlayback lastActive;
    public List<ActionPlayback> actions = new ArrayList<ActionPlayback>();
    public double prevX = 3.4028234663852886E38;
    public double prevZ = 3.4028234663852886E38;
    public double prevMY;
    public boolean wasOnGround = true;
    public boolean wasShooting = false;
    public boolean wasConsuming = false;
    public AnimatorController controller;

    public Animator(AnimatorController animatorController) {
        super();
        this.controller = animatorController;
        this.refresh();
    }

    @Override
    public void refresh() {
        AnimatorActionsConfig animatorActionsConfig = this.controller.userConfig.actions;
        Animation animation = this.controller.animation;
        this.idle = animation.createAction(this.idle, animatorActionsConfig.getConfig("idle"), true);
        this.walking = animation.createAction(this.walking, animatorActionsConfig.getConfig("walking"), true);
        this.running = animation.createAction(this.running, animatorActionsConfig.getConfig("running"), true);
        this.sprinting = animation.createAction(this.sprinting, animatorActionsConfig.getConfig("sprinting"), true);
        this.crouching = animation.createAction(this.crouching, animatorActionsConfig.getConfig("crouching"), true);
        this.crouchingIdle = animation.createAction(this.crouchingIdle, animatorActionsConfig.getConfig("crouching_idle"), true);
        this.swimming = animation.createAction(this.swimming, animatorActionsConfig.getConfig("swimming"), true);
        this.swimmingIdle = animation.createAction(this.swimmingIdle, animatorActionsConfig.getConfig("swimming_idle"), true);
        this.flying = animation.createAction(this.flying, animatorActionsConfig.getConfig("flying"), true);
        this.flyingIdle = animation.createAction(this.flyingIdle, animatorActionsConfig.getConfig("flying_idle"), true);
        this.riding = animation.createAction(this.riding, animatorActionsConfig.getConfig("riding"), true);
        this.ridingIdle = animation.createAction(this.ridingIdle, animatorActionsConfig.getConfig("riding_idle"), true);
        this.dying = animation.createAction(this.dying, animatorActionsConfig.getConfig("dying"), false);
        this.falling = animation.createAction(this.falling, animatorActionsConfig.getConfig("falling"), true);
        this.sleeping = animation.createAction(this.sleeping, animatorActionsConfig.getConfig("sleeping"), true);
        this.swipe = animation.createAction(this.swipe, animatorActionsConfig.getConfig("swipe"), false);
        this.jump = animation.createAction(this.jump, animatorActionsConfig.getConfig("jump"), false, 2);
        this.hurt = animation.createAction(this.hurt, animatorActionsConfig.getConfig("hurt"), false, 3);
        this.land = animation.createAction(this.land, animatorActionsConfig.getConfig("land"), false);
        this.shoot = animation.createAction(this.shoot, animatorActionsConfig.getConfig("shoot"), true);
        this.consume = animation.createAction(this.consume, animatorActionsConfig.getConfig("consume"), true);
    }

    @Override
    public void setEmote(ActionPlayback actionPlayback) {
        if (actionPlayback != null) {
            this.emote = actionPlayback;
        } else if (this.emote != null) {
            this.emote = null;
            this.lastActive = null;
            this.active = null;
        }
    }

    @Override
    public void update(RRHICHRIRRRCORIIIOICHIOIROCCRO rRHICHRIRRRCORIIIOICHIOIROCCRO) {
        if (this.prevX == 3.4028234663852886E38) {
            this.prevX = rRHICHRIRRRCORIIIOICHIOIROCCRO.bridge$getPosX();
            this.prevZ = rRHICHRIRRRCORIIIOICHIOIROCCRO.bridge$getPosZ();
        }
        this.controlActions(rRHICHRIRRRCORIIIOICHIOIROCCRO);
        if (this.active != null) {
            this.active.update();
        }
        if (this.lastActive != null) {
            this.lastActive.update();
        }
        Iterator<ActionPlayback> iterator = this.actions.iterator();
        while (iterator.hasNext()) {
            ActionPlayback actionPlayback = iterator.next();
            actionPlayback.update();
            if (!actionPlayback.finishedFading()) continue;
            actionPlayback.unfade();
            iterator.remove();
        }
    }

    protected void controlActions(RRHICHRIRRRCORIIIOICHIOIROCCRO rRHICHRIRRRCORIIIOICHIOIROCCRO) {
        boolean bl;
        if (!(rRHICHRIRRRCORIIIOICHIOIROCCRO instanceof CRRRHIIOROHIIOHRHHHRHOHIHCROHC)) {
            return;
        }
        CRRRHIIOROHIIOHRHHHRHOHIHCROHC cRRRHIIOROHIIOHRHHHRHOHIHCROHC = (CRRRHIIOROHIIOHRHHHRHOHIHCROHC)rRHICHRIRRRCORIIIOICHIOIROCCRO;
        double d = rRHICHRIRRRCORIIIOICHIOIROCCRO.bridge$getPosX() - this.prevX;
        double d2 = rRHICHRIRRRCORIIIOICHIOIROCCRO.bridge$getPosZ() - this.prevZ;
        boolean bl2 = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$getPlayerCapabilities().bridge$isFlying();
        boolean bl3 = rRHICHRIRRRCORIIIOICHIOIROCCRO.bridge$isInWater();
        float f = bl2 ? 0.1f : (bl3 ? 0.025f : 0.01f);
        boolean bl4 = bl = Math.abs(d) > (double)f || Math.abs(d2) > (double)f;
        if (this.emote != null) {
            this.setActiveAction(this.emote);
        } else if (rRHICHRIRRRCORIIIOICHIOIROCCRO.bridge$getHealth() <= 0.0f) {
            this.setActiveAction(this.dying);
        } else if (rRHICHRIRRRCORIIIOICHIOIROCCRO.bridge$isSleeping()) {
            this.setActiveAction(this.sleeping);
        } else if (bl3) {
            this.setActiveAction(!bl ? this.swimmingIdle : this.swimming);
        } else if (rRHICHRIRRRCORIIIOICHIOIROCCRO.bridge$isRiding()) {
            CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC = rRHICHRIRRRCORIIIOICHIOIROCCRO.bridge$getRidingEntity();
            bl = Math.abs(cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.bridge$getPosX() - this.prevX) > (double)f || Math.abs(cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.bridge$getPosZ() - this.prevZ) > (double)f;
            this.prevX = cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.bridge$getPosX();
            this.prevZ = cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.bridge$getPosZ();
            this.setActiveAction(!bl ? this.ridingIdle : this.riding);
        } else if (bl2) {
            this.setActiveAction(!bl ? this.flyingIdle : this.flying);
        } else {
            float f2 = (float)((double)Math.round(Math.sqrt(d * d + d2 * d2) * 1000.0) / 1000.0);
            if (rRHICHRIRRRCORIIIOICHIOIROCCRO.bridge$isSneaking()) {
                f2 /= 0.065f;
                this.setActiveAction(!bl ? this.crouchingIdle : this.crouching);
                if (this.crouching != null) {
                    this.crouching.setSpeed(rRHICHRIRRRCORIIIOICHIOIROCCRO.bridge$getMoveForward() > 0.0f ? f2 : -f2);
                }
            } else if (!rRHICHRIRRRCORIIIOICHIOIROCCRO.bridge$isOnGround() && rRHICHRIRRRCORIIIOICHIOIROCCRO.bridge$getMotionY() < 0.0 && rRHICHRIRRRCORIIIOICHIOIROCCRO.bridge$getFallDistance() > 1.25) {
                this.setActiveAction(this.falling);
            } else if (cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$isSprinting() && this.sprinting != null) {
                this.setActiveAction(this.sprinting);
                this.sprinting.setSpeed(f2 / 0.281f);
            } else {
                this.setActiveAction(!bl ? this.idle : this.running);
                f2 /= 0.216f;
                if (this.running != null) {
                    this.running.setSpeed(rRHICHRIRRRCORIIIOICHIOIROCCRO.bridge$getMoveForward() >= 0.0f ? f2 : -f2);
                }
                if (this.walking != null) {
                    this.walking.setSpeed(rRHICHRIRRRCORIIIOICHIOIROCCRO.bridge$getMoveForward() > 0.0f ? f2 : -f2);
                }
            }
        }
        if (!rRHICHRIRRRCORIIIOICHIOIROCCRO.bridge$isOnGround() && this.wasOnGround && Math.abs(rRHICHRIRRRCORIIIOICHIOIROCCRO.bridge$getMotionY()) > (double)0.2f) {
            this.wasOnGround = false;
        }
        boolean bl5 = this.wasShooting;
        boolean bl6 = this.wasConsuming;
        RHRIIIOICIOOICOHOIHHIIRORHORIR rHRIIIOICIOOICOHOIHHIIRORHORIR = cRRRHIIOROHIIOHRHHHRHOHIHCROHC.bridge$getHeldItem();
        if (rHRIIIOICIOOICOHOIHHIIRORHORIR != null && !rHRIIIOICIOOICOHOIHHIIRORHORIR.bridge$isEmpty()) {
            if (((CRRRHIIOROHIIOHRHHHRHOHIHCROHC)rRHICHRIRRRCORIIIOICHIOIROCCRO).bridge$getItemInUseCount() > 0) {
                RHRIIIOICIOOICOHOIHHIIRORHORIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC cIOOHHCHIIHOOIIRRIIHHRCOICOIOC = rHRIIIOICIOOICOHOIHHIIRORHORIR.bridge$getItemUseAction();
                if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == RHRIIIOICIOOICOHOIHHIIRORHORIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.BOW) {
                    if (!this.actions.contains(this.shoot)) {
                        this.addAction(this.shoot);
                    }
                    this.wasShooting = true;
                } else if (cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == RHRIIIOICIOOICOHOIHHIIRORHORIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.DRINK || cIOOHHCHIIHOOIIRRIIHHRCOICOIOC == RHRIIIOICIOOICOHOIHHIIRORHORIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.EAT) {
                    if (!this.actions.contains(this.consume)) {
                        this.addAction(this.consume);
                    }
                    this.wasConsuming = true;
                }
            } else {
                this.wasShooting = false;
                this.wasConsuming = false;
            }
        } else {
            this.wasShooting = false;
            this.wasConsuming = false;
        }
        if (bl5 && !this.wasShooting && this.shoot != null) {
            this.shoot.fade();
        }
        if (bl6 && !this.wasConsuming && this.consume != null) {
            this.consume.fade();
        }
        this.prevX = rRHICHRIRRRCORIIIOICHIOIROCCRO.bridge$getPosX();
        this.prevZ = rRHICHRIRRRCORIIIOICHIOIROCCRO.bridge$getPosZ();
        this.prevMY = rRHICHRIRRRCORIIIOICHIOIROCCRO.bridge$getMotionY();
        this.wasOnGround = rRHICHRIRRRCORIIIOICHIOIROCCRO.bridge$isOnGround();
    }

    public void setActiveAction(ActionPlayback actionPlayback) {
        if (this.active == actionPlayback || actionPlayback == null) {
            return;
        }
        if (this.active != null && actionPlayback.priority < this.active.priority) {
            return;
        }
        if (this.active != null) {
            this.lastActive = this.active;
            this.lastActive.fade();
        }
        this.active = actionPlayback;
        this.active.reset();
    }

    public void addAction(ActionPlayback actionPlayback) {
        if (actionPlayback == null) {
            return;
        }
        if (this.actions.contains(actionPlayback)) {
            actionPlayback.reset();
            return;
        }
        actionPlayback.reset();
        this.actions.add(actionPlayback);
    }

    @Override
    public void applyActions(BOBJArmature bOBJArmature, float f) {
        if (this.active != null) {
            this.active.apply(bOBJArmature, f);
        }
        if (this.lastActive != null && this.lastActive.isFading()) {
            this.lastActive.applyInactive(bOBJArmature, f, 1.0f - this.lastActive.getFadeFactor(f));
        }
        for (ActionPlayback actionPlayback : this.actions) {
            if (actionPlayback.isFading()) {
                actionPlayback.applyInactive(bOBJArmature, f, 1.0f - actionPlayback.getFadeFactor(f));
                continue;
            }
            actionPlayback.apply(bOBJArmature, f);
        }
    }
}

