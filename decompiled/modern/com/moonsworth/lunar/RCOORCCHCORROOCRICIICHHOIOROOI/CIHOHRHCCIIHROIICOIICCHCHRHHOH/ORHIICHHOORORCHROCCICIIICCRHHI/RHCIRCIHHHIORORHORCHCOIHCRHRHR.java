package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI;

import net.minecraft.client.Camera;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({Camera.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Shadow
   public Vec3 position;
   @Shadow
   public float xRot;
   @Shadow
   public float yRot;
   @Shadow
   public float eyeHeight;
   @Shadow
   public float eyeHeightOld;

   public double bridge$getPosX() {
      return this.position.x;
   }

   public double bridge$getPosY() {
      return this.position.y;
   }

   public double bridge$getPosZ() {
      return this.position.z;
   }

   public float bridge$getYaw() {
      return this.yRot;
   }

   public float bridge$getPitch() {
      return this.xRot;
   }

   public void bridge$setEyeHeight(float var1) {
      this.eyeHeightOld = var1;
      this.eyeHeight = var1;
   }
}
