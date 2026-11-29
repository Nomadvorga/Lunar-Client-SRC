package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.COIIHHICRRRHRRCHHOIIORHHICIOOO;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 26
)
@Mixin({EntityRenderState.class})
public abstract class ORHIICHHOORORCHROCCICIIICCRHHI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI,
   com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI,
   com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI {
   @Shadow
   public double x;
   @Shadow
   public double y;
   @Shadow
   public double z;
   @Shadow
   public float ageInTicks;
   @Shadow
   public float boundingBoxWidth;
   @Shadow
   public float boundingBoxHeight;
   @Shadow
   public float eyeHeight;
   @Shadow
   public double distanceToCameraSq;
   @Shadow
   public boolean isInvisible;
   @Shadow
   public boolean isDiscrete;
   @Shadow
   public boolean displayFireAnimation;
   @Shadow
   @Nullable
   public Vec3 passengerOffset;
   @Shadow
   @Nullable
   public Component nameTag;
   @Shadow
   @Nullable
   public Vec3 nameTagAttachment;
   @Shadow
   public int outlineColor$v1_21_9;
   @Unique
   private double lunar$motionX;
   @Unique
   private double lunar$motionY;
   @Unique
   private double lunar$motionZ;
   @Unique
   private com.moonsworth.lunar.lib.adventure.text.Component lunar$nameTag;
   @Unique
   private int lunar$entityId;
   @Unique
   private boolean lunar$glowWithDepth = false;

   @Shadow
   public abstract boolean appearsGlowing$v1_21_9();

   public double bridge$getPosX() {
      return this.x;
   }

   public double bridge$getPosY() {
      return this.y;
   }

   public double bridge$getPosZ() {
      return this.z;
   }

   public double bridge$getMotionX() {
      return this.lunar$motionX;
   }

   public double bridge$getMotionY() {
      return this.lunar$motionY;
   }

   public double bridge$getMotionZ() {
      return this.lunar$motionZ;
   }

   public float bridge$ageInTicks() {
      return this.ageInTicks;
   }

   public float bridge$getWidth() {
      return this.boundingBoxWidth;
   }

   public float bridge$getHeight() {
      return this.boundingBoxHeight;
   }

   public float bridge$getEyeHeight() {
      return this.eyeHeight;
   }

   public double bridge$distanceToCameraSq() {
      return this.distanceToCameraSq;
   }

   public boolean bridge$isInvisible() {
      return this.isInvisible;
   }

   public boolean bridge$isVisiblyCrouching() {
      return this.isDiscrete;
   }

   public boolean bridge$isDiscrete() {
      return this.isDiscrete;
   }

   public boolean bridge$isOnFire() {
      return this.displayFireAnimation;
   }

   public int bridge$getEntityId() {
      return this.lunar$entityId;
   }

   @Nullable
   public COIIHHICRRRHRRCHHOIIORHHICIOOO bridge$getPassengerOffset(
      @Nullable com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH var1
   ) {
      return (COIIHHICRRRHRRCHHOIIORHHICIOOO)this.passengerOffset;
   }

   @Nullable
   public com.moonsworth.lunar.lib.adventure.text.Component bridge$getCustomName() {
      return this.bridge$getDisplayNameTag();
   }

   @Nullable
   public com.moonsworth.lunar.lib.adventure.text.Component bridge$getDisplayNameTag() {
      if (this.lunar$nameTag != null) {
         return this.lunar$nameTag;
      } else {
         return this.nameTag == null
            ? null
            : com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asAdventure(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.nameTag
            );
      }
   }

   @Nullable
   public COIIHHICRRRHRRCHHOIIORHHICIOOO bridge$getNameTagAttachment() {
      return (COIIHHICRRRHRRCHHOIIORHHICIOOO)this.nameTagAttachment;
   }

   @Override
   public void lunar$extractEntity(Entity var1) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH var2 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var1;
      this.lunar$motionX = var2.bridge$getMotionX();
      this.lunar$motionY = var2.bridge$getMotionY();
      this.lunar$motionZ = var2.bridge$getMotionZ();
      if (var2 instanceof OOIOHIROHHHOCIRHHIIIRROOOCHOCR var3) {
         this.lunar$nameTag = var3.lunar$getDisplayNameTag(this.nameTag);
      } else {
         this.lunar$nameTag = null;
      }

      this.lunar$entityId = var2.bridge$getEntityId();
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33
         && this.appearsGlowing$v1_21_9()
         && com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CICCOHHRICROIIICCIRIRCCCORCICO
            != null) {
         this.lunar$glowWithDepth = com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CICCOHHRICROIIICCIRIRCCCORCICO
            .IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(var2);
      }
   }

   public int bridge$getOutlineColor() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33 ? this.outlineColor$v1_21_9 : super.bridge$getOutlineColor();
   }

   @Override
   public boolean lunar$isGlowWithDepth() {
      return this.lunar$glowWithDepth;
   }
}
