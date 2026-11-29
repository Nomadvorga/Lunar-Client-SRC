package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CRHHIICHIHHRROHRRHCORCOHRCHCIO;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.player.ClientInput;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.phys.Vec2;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({ClientInput.class})
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI implements CRHHIICHIHHRROHRRHCORCOHRCHCIO {
   @Shadow
   public boolean shiftKeyDown$v1_16_1;
   @Shadow
   public boolean jumping$v1_16_1;
   @Shadow
   public float leftImpulse$v1_16_1;
   @Shadow
   public float forwardImpulse$v1_16_1;
   @Shadow
   public Input keyPresses$v1_21_2;

   @Shadow
   public abstract Vec2 getMoveVector();

   public float bridge$getStrafeSpeed() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29 ? this.getMoveVector().x : this.leftImpulse$v1_16_1;
   }

   public float bridge$getForwardSpeed() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29 ? this.getMoveVector().y : this.forwardImpulse$v1_16_1;
   }

   public boolean bridge$isSneaking() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26 ? this.keyPresses$v1_21_2.shift : this.shiftKeyDown$v1_16_1;
   }

   public boolean bridge$isJumping() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26 ? this.keyPresses$v1_21_2.jump : this.jumping$v1_16_1;
   }

   public void bridge$setMoveStrafe(float var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI)this.getMoveVector())
            .bridge$setX(var1);
      } else {
         this.leftImpulse$v1_16_1 = var1;
      }
   }

   public void bridge$setMoveForward(float var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI)this.getMoveVector())
            .bridge$setY(var1);
      } else {
         this.forwardImpulse$v1_16_1 = var1;
      }
   }

   public void bridge$setJump(boolean var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
         ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.keyPresses$v1_21_2)
            .bridge$setJump(var1);
      } else {
         this.jumping$v1_16_1 = var1;
      }
   }

   public void bridge$setSneak(boolean var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
         ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.keyPresses$v1_21_2)
            .bridge$setShift(var1);
      } else {
         this.shiftKeyDown$v1_16_1 = var1;
      }
   }
}
