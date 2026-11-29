/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 *  lombok.Generated
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import java.util.Optional;
import java.util.Set;
import lombok.Generated;

public interface CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
    public void bridge$loadOptions();

    public void bridge$saveOptions();

    public void bridge$setThirdPersonView(int var1);

    public int bridge$getThirdPersonView();

    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO bridge$getScreenshotKey();

    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO bridge$getDropKey();

    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO bridge$keyBindForward();

    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO bridge$keyBindLeft();

    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO bridge$keyBindBack();

    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO bridge$keyBindRight();

    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO bridge$keyBindJump();

    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO bridge$keyBindAttack();

    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO bridge$keyBindUseItem();

    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO bridge$keyBindPickBlock();

    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO bridge$keyBindSprint();

    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO bridge$keyBindSneak();

    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO bridge$keyBindPlayerList();

    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO bridge$keyBindTogglePerspective();

    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO[] bridge$getKeyBindings();

    public void bridge$setKeyBinds(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO[] var1);

    public int bridge$getGuiScale();

    public boolean bridge$isFancyGraphics();

    public boolean bridge$isFabulousGraphics();

    public int bridge$getRenderDistance();

    default public int bridge$getEffectiveRenderDistance() {
        return this.bridge$getRenderDistance();
    }

    public void bridge$setGamma(float var1);

    public void bridge$setGammaOverride(float var1);

    public void bridge$removeGammaOverride();

    public void bridge$setForceUnicode(boolean var1);

    public boolean bridge$isForceUnicode();

    default public boolean bridge$isSettingGamma() {
        return false;
    }

    default public void bridge$postSetGammaByUser() {
    }

    public boolean bridge$showDebugInfo();

    public Set<ICOIIRIRRICCHHCCHRIHCHIROCOOHO> bridge$getModelParts();

    public boolean bridge$isHideGui();

    public void bridge$setHideGui(boolean var1);

    public float bridge$getChatScale();

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=1)
    public boolean bridge$showHat();

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=1)
    public boolean bridge$showJacket();

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=1)
    public boolean bridge$showRightSleeve();

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=1)
    public boolean bridge$showLeftSleeve();

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=1)
    public boolean bridge$showRightPant();

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=1)
    public boolean bridge$showLeftPant();

    public void bridge$setOptionFloatValue(int var1, float var2);

    public void bridge$setFancyGraphics(boolean var1);

    public void bridge$setKeyBindState(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var1, boolean var2);

    public void bridge$unpressAllKeys();

    public void bridge$setSmoothCamera(boolean var1);

    public boolean bridge$getSmoothCamera();

    default public void bridge$updateVSync() {
    }

    default public void bridge$setToggleSprint(boolean bl) {
    }

    default public void bridge$setToggleSneak(boolean bl) {
    }

    default public boolean bridge$getToggleSprint() {
        return false;
    }

    default public boolean bridge$getToggleSneak() {
        return false;
    }

    default public Optional<com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> bridge$getZoomKey() {
        return Optional.empty();
    }

    public int bridge$getFrameRateLimit();

    public void bridge$setFrameRateLimit(int var1);

    public boolean bridge$getVSync();

    public boolean bridge$getAmbientOcclusion();

    public boolean bridge$getEntityShadows();

    public double bridge$getEntityScaling();

    public CRRRHIIOROHIIOHRHHHRHOHIHCROHC bridge$getPrioritizeChunkUpdates();

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC bridge$getCloudStatus();

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO bridge$getParticleStatus();

    default public int bridge$getSimulationDistance() {
        return this.bridge$getRenderDistance();
    }

    public int bridge$getBiomeBlend();

    public int bridge$getFov();

    public void bridge$setVBO(boolean var1);

    public boolean bridge$isChatLinks();

    public boolean bridge$isChatPromptLinks();

    public double bridge$getNotificationDisplayTime();

    public boolean bridge$isShowSubtitles();

    public void bridge$setShowSubtitles(boolean var1);

    public boolean bridge$isAdvancedItemTooltips();

    public float bridge$getMasterVolume();

    default public boolean bridge$isStreamKey(com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO oOCOIOIHCHOOHHROIHHRIRHIOCCOHO) {
        return false;
    }

    default public double getPanoramaSpeed() {
        return 1.0;
    }

    default public boolean bridge$getRawMouseInput() {
        return false;
    }

    default public void bridge$setRawMouseInput(boolean bl) {
    }

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=1)
    default public boolean bridge$isNativeTransport() {
        return false;
    }

    public static enum OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
        ALL(1),
        DECREASED(2),
        MINIMAL(3);

        private final int protoId;

        @Generated
        public int getProtoId() {
            return this.protoId;
        }

        @Generated
        private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(int n2) {
            this.protoId = n2;
        }

        static {
        }
    }

    public static enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        OFF(3),
        FAST(2),
        FANCY(1);

        private final int protoId;

        @Generated
        public int getProtoId() {
            return this.protoId;
        }

        @Generated
        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int n2) {
            this.protoId = n2;
        }

        static {
        }
    }

    public static enum CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
        NONE(1),
        PLAYER_AFFECTED(2),
        NEARBY(3),
        UNSPECIFIED(0);

        private final int protoId;

        @Generated
        public int getProtoId() {
            return this.protoId;
        }

        @Generated
        private CRRRHIIOROHIIOHRHHHRHOHIHCROHC(int n2) {
            this.protoId = n2;
        }

        static {
        }
    }
}

