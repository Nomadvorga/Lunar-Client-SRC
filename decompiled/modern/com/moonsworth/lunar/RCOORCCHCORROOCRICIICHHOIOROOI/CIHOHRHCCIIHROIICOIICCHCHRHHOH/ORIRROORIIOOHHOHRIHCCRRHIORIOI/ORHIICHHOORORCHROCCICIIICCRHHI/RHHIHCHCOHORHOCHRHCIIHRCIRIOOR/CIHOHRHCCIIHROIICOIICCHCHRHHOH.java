package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import net.minecraft.world.entity.player.Abilities;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({Abilities.class})
public abstract class CIHOHRHCCIIHROIICOIICCHCHRHHOH
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   @Shadow
   public boolean flying;
   @Shadow
   public float flyingSpeed;
   @Shadow
   public boolean instabuild;
   @Shadow
   public boolean invulnerable;
   @Shadow
   public boolean mayfly;

   @Shadow
   public abstract float getWalkingSpeed();

   public boolean bridge$isFlying() {
      return this.flying;
   }

   public boolean bridge$isInvulnerable() {
      return this.invulnerable;
   }

   public void bridge$setFlying(boolean var1) {
      this.flying = var1;
   }

   public float bridge$getFlySpeed() {
      return this.flyingSpeed;
   }

   public boolean bridge$isCreativeMode() {
      return this.instabuild;
   }

   public void bridge$setFlySpeed(float var1) {
      this.flyingSpeed = var1;
   }

   public float bridge$getWalkSpeed() {
      return this.getWalkingSpeed();
   }

   public boolean bridge$isAllowFlying() {
      return this.mayfly;
   }
}
