/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import java.util.List;
import java.util.UUID;
import org.jetbrains.annotations.Nullable;

public interface OOOIOHCCCRHHIIRHHIORRIOIRORICO
extends CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
    default public String bridge$getSkinType() {
        return "default";
    }

    public boolean bridge$isSpectator();

    @Override
    public int bridge$getEntityId();

    public String bridge$getName();

    public boolean bridge$isUsingItem();

    public boolean bridge$isRiding();

    public boolean bridge$showHat();

    public boolean bridge$showJacket();

    public boolean bridge$showLeftPants();

    public boolean bridge$showRightPants();

    public boolean bridge$showLeftSleeve();

    public boolean bridge$showRightSleeve();

    public boolean bridge$showCape();

    public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC bridge$getPlayerType();

    public UUID bridge$getUniqueID();

    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC bridge$getBoundingBox();

    public boolean bridge$isSkinTextureUploaded();

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=26)
    default public void bridge$setSkinTextureUploaded(boolean bl) {
    }

    default public HHHIHHHCCHIORIOORIHOICHOORCOOR bridge$getLocationSkin() {
        return null;
    }

    default public HHHIHHHCCHIORIOORIHOICHOORCOOR bridge$getLocationSkinNoOverride() {
        return null;
    }

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=26)
    default public void bridge$setLocationSkin(HHHIHHHCCHIORIOORIHOICHOORCOOR hHHIHHHCCHIORIOORIHOICHOORCOOR) {
    }

    public boolean bridge$isEmoting();

    @Nullable
    public <C> C bridge$getEmoteController();

    @Nullable
    public <C> List<C> bridge$getWornCosmetics();

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=26)
    @Nullable
    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC bridge$getClothCloakState();

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=26)
    @Nullable
    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO bridge$getShaderCloakState();

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=6)
    @Nullable
    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC bridge$getBakedHelmetModel();

    default public boolean bridge$isSelf() {
        return this.bridge$getPlayerType() == CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SELF;
    }

    default public boolean OOOCHRCHHIOOHICCOICIHIHOHRRCOR() {
        return this.bridge$isDummySelf() || this.bridge$isDummyMannequin();
    }

    default public boolean bridge$isDummySelf() {
        return this.bridge$getPlayerType() == CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.DUMMY_SELF;
    }

    default public boolean bridge$isDummyMannequin() {
        return this.bridge$getPlayerType() == CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.DUMMY_MANNEQUIN;
    }

    default public void bridge$setLunarLogoNameTagWorkaround(boolean bl) {
    }

    default public void bridge$setLunarBadgeNameTagWorkaround(boolean bl) {
    }

    default public boolean bridge$isMainHandSwapped() {
        return false;
    }

    public static enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
        DUMMY_SELF,
        DUMMY_MANNEQUIN,
        MANNEQUIN,
        SELF,
        OTHER;


        private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
        }

        static {
        }
    }
}

