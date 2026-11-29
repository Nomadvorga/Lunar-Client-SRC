/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
 *  org.joml.Math
 *  org.joml.Vector3d
 *  org.joml.Vector3ic
 */
package com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCICIOHOOIIHHHIRCHORHIIHOHRIR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.RHRIIIOICIOOICOHOIHHIIRORHORIR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.COCRHOOHOCCIIRORRHHCRCHOHHCHCI;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HRIOHIIRHHRHHCRORHHIIIICCRRICC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Consumer;
import javax.annotation.Nullable;
import net.kyori.adventure.text.Component;
import org.joml.Math;
import org.joml.Vector3d;
import org.joml.Vector3ic;

@com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RHOHOHIRCCOIIRIRIHOROIIOCCRHHC={@com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(version=0, ICRIROOHCRHHCHROORRCROOIOOROOI={@ICOIIRIRRICCHHCCHRIHCHIROCOOHO(value={"net/minecraft/entity/Entity"})}), @com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(version=6, ICRIROOHCRHHCHROORRCROOIOOROOI={@ICOIIRIRRICCHHCCHRIHCHIROCOOHO(value={"net/minecraft/world/entity/Entity"})})})
public interface CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
extends com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=8)
    default public boolean impl$supportsTurbo() {
        return false;
    }

    @com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RHOHOHIRCCOIIRIRIHOROIIOCCRHHC={@com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(version=0, ICRIROOHCRHHCHROORRCROOIOOROOI={@ICOIIRIRRICCHHCCHRIHCHIROCOOHO(value={"isSneaking()Z"})}), @com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(version=6, ICRIROOHCRHHCHROORRCROOIOOROOI={@ICOIIRIRRICCHHCCHRIHCHIROCOOHO(value={"isShiftKeyDown()Z"})})})
    public boolean bridge$isSneaking();

    @com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RHOHOHIRCCOIIRIRIHOROIIOCCRHHC={@com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(version=0, ICRIROOHCRHHCHROORRCROOIOOROOI={@ICOIIRIRRICCHHCCHRIHCHIROCOOHO(value={"isRiding()Z"})}), @com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(version=6, ICRIROOHCRHHCHROORRCROOIOOROOI={@ICOIIRIRRICCHHCCHRIHCHIROCOOHO(value={"isPassenger()Z"})})})
    public boolean bridge$isRiding();

    @com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RHOHOHIRCCOIIRIRIHOROIIOCCRHHC={@com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(version=0, ICRIROOHCRHHCHROORRCROOIOOROOI={@ICOIIRIRRICCHHCCHRIHCHIROCOOHO(value={"ticksExisted"})}), @com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(version=6, ICRIROOHCRHHCHROORRCROOIOOROOI={@ICOIIRIRRICCHHCCHRIHCHIROCOOHO(value={"tickCount"})})})
    public int IIIHOROOCIHCCRCHHRCOCRRCICIICR();

    @com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RHOHOHIRCCOIIRIRIHOROIIOCCRHHC={@com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(version=0, ICRIROOHCRHHCHROORRCROOIOOROOI={@ICOIIRIRRICCHHCCHRIHCHIROCOOHO(value={"ticksExisted"})}), @com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(version=6, ICRIROOHCRHHCHROORRCROOIOOROOI={@ICOIIRIRRICCHHCCHRIHCHIROCOOHO(value={"tickCount"})})})
    public void HRCICCIHHCRCROOIHHCIIHRHOIHOOI(int var1);

    @com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RHOHOHIRCCOIIRIRIHOROIIOCCRHHC={@com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(version=0, ICRIROOHCRHHCHROORRCROOIOOROOI={@ICOIIRIRRICCHHCCHRIHCHIROCOOHO(value={"worldObj"})}), @com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(version=5, ICRIROOHCRHHCHROORRCROOIOOROOI={@ICOIIRIRRICCHHCCHRIHCHIROCOOHO(value={"world"})}), @com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(version=6, ICRIROOHCRHHCHROORRCROOIOOROOI={@ICOIIRIRRICCHHCCHRIHCHIROCOOHO(value={"level"})})})
    public HRIIORRRCCIIHRRIOHOHHIHROCIOHI bridge$getWorld();

    public void bridge$lerpTo(double var1, double var3, double var5, float var7, float var8);

    public void bridge$setOnGround(boolean var1);

    @Override
    @com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RHOHOHIRCCOIIRIRIHOROIIOCCRHHC={@com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(version=0, ICRIROOHCRHHCHROORRCROOIOOROOI={@ICOIIRIRRICCHHCCHRIHCHIROCOOHO(value={"posX"})}), @com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(version=6, ICRIROOHCRHHCHROORRCROOIOOROOI={@ICOIIRIRRICCHHCCHRIHCHIROCOOHO(value={"position", "x"})})})
    public double bridge$getPosX();

    public void bridge$setPosX(double var1);

    public void bridge$setChunkX(int var1);

    @Override
    @com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RHOHOHIRCCOIIRIRIHOROIIOCCRHHC={@com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(version=0, ICRIROOHCRHHCHROORRCROOIOOROOI={@ICOIIRIRRICCHHCCHRIHCHIROCOOHO(value={"posY"})}), @com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(version=6, ICRIROOHCRHHCHROORRCROOIOOROOI={@ICOIIRIRRICCHHCCHRIHCHIROCOOHO(value={"position", "y"})})})
    public double bridge$getPosY();

    public void bridge$setPosY(double var1);

    public void bridge$setChunkY(int var1);

    @Override
    @com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RHOHOHIRCCOIIRIRIHOROIIOCCRHHC={@com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(version=0, ICRIROOHCRHHCHROORRCROOIOOROOI={@ICOIIRIRRICCHHCCHRIHCHIROCOOHO(value={"posZ"})}), @com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(version=6, ICRIROOHCRHHCHROORRCROOIOOROOI={@ICOIIRIRRICCHHCCHRIHCHIROCOOHO(value={"position", "z"})})})
    public double bridge$getPosZ();

    public void bridge$setPosZ(double var1);

    public void bridge$setChunkZ(int var1);

    @com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RHOHOHIRCCOIIRIRIHOROIIOCCRHHC={@com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(version=0, ICRIROOHCRHHCHROORRCROOIOOROOI={@ICOIIRIRRICCHHCCHRIHCHIROCOOHO(value={"prevPosX"})}), @com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(version=6, ICRIROOHCRHHCHROORRCROOIOOROOI={@ICOIIRIRRICCHHCCHRIHCHIROCOOHO(value={"xo"})})})
    public double HRHHROOCOHCOCIHCCCCCIRCIORRHIO();

    public void bridge$setPreviousPosX(double var1);

    @com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RHOHOHIRCCOIIRIRIHOROIIOCCRHHC={@com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(version=0, ICRIROOHCRHHCHROORRCROOIOOROOI={@ICOIIRIRRICCHHCCHRIHCHIROCOOHO(value={"prevPosY"})}), @com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(version=6, ICRIROOHCRHHCHROORRCROOIOOROOI={@ICOIIRIRRICCHHCCHRIHCHIROCOOHO(value={"yo"})})})
    public double IRIRRCORCORRCCIROIIRIRRORHCRII();

    public void bridge$setPreviousPosY(double var1);

    @com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RHOHOHIRCCOIIRIRIHOROIIOCCRHHC={@com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(version=0, ICRIROOHCRHHCHROORRCROOIOOROOI={@ICOIIRIRRICCHHCCHRIHCHIROCOOHO(value={"prevPosZ"})}), @com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(version=6, ICRIROOHCRHHCHROORRCROOIOOROOI={@ICOIIRIRRICCHHCCHRIHCHIROCOOHO(value={"zo"})})})
    public double RCCRHHHHCOIIHHOOCOIIOIHOHHRRRC();

    public void bridge$setPreviousPosZ(double var1);

    default public void bridge$setOldPos(double d, double d2, double d3) {
    }

    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC bridge$getBlockPos();

    @Override
    public double bridge$getMotionX();

    public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(double var1);

    @Override
    public double bridge$getMotionY();

    public void bridge$setMotionY(double var1);

    @Override
    public double bridge$getMotionZ();

    public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(double var1);

    public double bridge$getRotationYaw();

    public double bridge$getRotationPitch();

    public void bridge$setRotationYaw(double var1);

    public void bridge$setRotationPitch(double var1);

    public double bridge$getPreviousRotationYaw();

    public void bridge$setPreviousRotationYaw(double var1);

    public double bridge$getPreviousRotationPitch();

    public void bridge$setPreviousRotationPitch(double var1);

    public UUID bridge$getUniqueID();

    public void bridge$setUniqueID(UUID var1);

    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC bridge$getBoundingBox();

    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC bridge$getBoundingBox(float var1);

    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC bridge$getBoundingBoxForCulling();

    default public double COCIOCRRHIIRIROIHICIROOIIHCHIR(float f) {
        return this.HRHHROOCOHCOCIHCCCCCIRCIORRHIO() + (this.bridge$getPosX() - this.HRHHROOCOHCOCIHCCCCCIRCIORRHIO()) * (double)f;
    }

    default public double HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(float f) {
        return this.IRIRRCORCORRCCIROIIRIRRORHCRII() + (this.bridge$getPosY() - this.IRIRRCORCORRCCIROIIRIRRORHCRII()) * (double)f;
    }

    default public double ROHRORIOICHORHHHCRCIIRRHCCCOIR(float f) {
        return this.RCCRHHHHCOIIHHOOCOIIOIHOHHRRRC() + (this.bridge$getPosZ() - this.RCCRHHHHCOIIHHOOCOIIOIHOHHRRRC()) * (double)f;
    }

    default public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC COOCOOOHIOOOOCHRIRIRORHOHIOCHR(float f) {
        return this.bridge$getBoundingBox().bridge$offset(this.COCIOCRRHIIRIROIHICIROOIIHCHIR(f) - this.bridge$getPosX(), this.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(f) - this.bridge$getPosY(), this.ROHRORIOICHORHHHCRCIIRRHCCCOIR(f) - this.bridge$getPosZ());
    }

    public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RIRCRHOHHORRCRROCRROHCOCOIRRRC();

    public boolean bridge$isOnGround();

    public boolean bridge$isInvisibleTo(CRRRHIIOROHIIOHRHHHRHOHIHCROHC var1);

    default public double CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC) {
        double d = this.bridge$getPosX() - cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.bridge$getPosX();
        double d2 = this.bridge$getPosY() - cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.bridge$getPosY();
        double d3 = this.bridge$getPosZ() - cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.bridge$getPosZ();
        return d * d + d2 * d2 + d3 * d3;
    }

    default public double OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC) {
        return Math.sqrt((double)this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(cIOIIIIRCOOIHOIRHHHHIIIIIOIIHC));
    }

    default public double CRIHCRIRROOHHOHCCHOCIICHHIRRHR(double d, double d2, double d3) {
        double d4 = this.bridge$getPosX() - d;
        double d5 = this.bridge$getPosY() - d2;
        double d6 = this.bridge$getPosZ() - d3;
        return d4 * d4 + d5 * d5 + d6 * d6;
    }

    default public double CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HRIOHIIRHHRHHCRORHHIIIICCRRICC hRIOHIIRHHRHHCRORHHIIIICCRRICC) {
        return this.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(hRIOHIIRHHRHHCRORHHIIIICCRRICC.bridge$getX(), hRIOHIIRHHRHHCRORHHIIIICCRRICC.bridge$getY(), hRIOHIIRHHRHHCRORHHIIIICCRRICC.bridge$getZ());
    }

    default public double OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Vector3ic vector3ic) {
        return this.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(vector3ic.x(), vector3ic.y(), vector3ic.z());
    }

    default public double RRHICHRIRRRCORIIIOICHIOIROCCRO(double d, double d2, double d3) {
        return Math.sqrt((double)this.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(d, d2, d3));
    }

    default public COCRHOOHOCCIIRORRHHCRCHOHHCHCI OCIOHIRCHIIROHCHCRCCHCOIHHIRRC() {
        return this.bridge$getViewVector(1.0f);
    }

    public COCRHOOHOCCIIRORRHHCRCHOHHCHCI bridge$getViewVector(float var1);

    public int bridge$getDimension();

    public void bridge$setDimension(int var1);

    default public String bridge$getDimensionName() {
        return "";
    }

    default public COCRHOOHOCCIIRORRHHCRCHOHHCHCI bridge$getEyePosition() {
        return this.bridge$getEyePosition(0.0f);
    }

    public COCRHOOHOCCIIRORRHHCRCHOHHCHCI bridge$getEyePosition(float var1);

    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC bridge$getRidingEntity();

    public double bridge$getFallDistance();

    public void bridge$resetFallDistance();

    public boolean bridge$hitByEntity(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var1);

    public double bridge$lastTickX();

    public void bridge$setLastTickX(double var1);

    public double bridge$lastTickY();

    public void bridge$setLastTickY(double var1);

    public double bridge$lastTickZ();

    public void bridge$setLastTickZ(double var1);

    public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO bridge$getDataWatcher();

    public boolean bridge$isRidingBoat();

    public boolean bridge$isCollidedHorizontally();

    public boolean bridge$isRemoved();

    default public double IRIRROCOOOIICCOOORRRRRCOHCIOOO() {
        double d = this.bridge$getPosX() - this.HRHHROOCOHCOCIHCCCCCIRCIORRHIO();
        double d2 = this.bridge$getPosY() - this.IRIRRCORCORRCCIROIIRIRRORHCRII();
        double d3 = this.bridge$getPosZ() - this.RCCRHHHHCOIIHHOOCOIIOIHOHHRRRC();
        return d * d + d2 * d2 + d3 * d3;
    }

    public Component bridge$getTypeName();

    public String bridge$getEntityString();

    public RHRIIIOICIOOICOHOIHHIIRORHORIR bridge$getPickResult();

    public void bridge$setCustomName(Component var1);

    public void bridge$setCustomNameVisible(boolean var1);

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=1)
    public boolean bridge$shouldShowName();

    public int bridge$getSpawnEggColor(int var1);

    public String bridge$getType();

    public boolean bridge$isGlowing();

    public void bridge$setGlowing(boolean var1);

    public void bridge$turn(float var1, float var2);

    public void bridge$setGlowingColor(int var1);

    public int bridge$getGlowingColor();

    default public void bridge$decreaseEntityIdCounter() {
    }

    public void bridge$setId(int var1);

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=6)
    default public void bridge$setNoPhysics(boolean bl) {
    }

    public boolean bridge$shouldRenderAtSqrDistance(double var1);

    public void bridge$sendPairingData(Consumer<com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC> var1);

    public boolean bridge$isInWater();

    public float bridge$maxUpStep();

    public int bridge$getMaxFallDistance();

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=8)
    default public int bridge$canTurbo() {
        return this.bridge$isGlowing() ? 1180 : -1;
    }

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=8)
    default public float bridge$minimumTurboDistance() {
        return 0.0f;
    }

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=8)
    default public boolean bridge$isTurbo() {
        return false;
    }

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=8)
    default public void bridge$setTurbo(boolean bl) {
    }

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=8)
    default public void bridge$stopTurbo(@Nullable COCRHOOHOCCIIRORRHHCRCHOHHCHCI cOCRHOOHOCCIIRORRHHCRCHOHHCHCI) {
    }

    public boolean bridge$isAlive();

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=6)
    default public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC bridge$getNbtAsComponent() {
        throw new com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC();
    }

    public boolean bridge$getNoCulling();

    public boolean bridge$isInWaterOrBubble();

    public boolean bridge$canBeCollidedWith();

    @Override
    default public float bridge$ageInTicks() {
        return this.IIIHOROOCIHCCRCHHRCOCRRCICIICR();
    }

    public boolean bridge$isItemFrame();

    public boolean bridge$isFirework();

    public boolean bridge$isWitherSkull();

    public boolean bridge$isSnowball();

    public boolean bridge$isFireball();

    public boolean bridge$isMonster();

    public boolean bridge$isMob();

    public boolean bridge$isLeashed();

    @Nullable
    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC bridge$getLeashedToEntity();

    @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min=6)
    @Nullable
    public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC bridge$getVehicle();

    public Optional<String> bridge$getTeamName();

    public Optional<String> bridge$getBoatType();

    public boolean bridge$isBoat();

    public boolean bridge$isMinecart();

    default public Vector3d bridge$getPosition() {
        return new Vector3d(this.bridge$getPosX(), this.bridge$getPosY(), this.bridge$getPosZ());
    }

    default public HRIOHIIRHHRHHCRORHHIIIICCRRICC bridge$pick$v1_16(float f, float f2, boolean bl) {
        return null;
    }

    public Vector3d bridge$getLookAngle();

    public boolean bridge$shouldRender(double var1, double var3, double var5);
}

