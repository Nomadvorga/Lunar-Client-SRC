package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import net.minecraft.client.particle.SingleQuadParticle;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 33
)
@Mixin({SingleQuadParticle.class})
public class CIHOHRHCCIIHROIICOIICCHCHRHHOH
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Shadow
   public float rCol$v1_21_9;
   @Shadow
   public float gCol$v1_21_9;
   @Shadow
   public float bCol$v1_21_9;
   @Shadow
   public float alpha$v1_21_9;

   public float bridge$red() {
      return this.rCol$v1_21_9;
   }

   public float bridge$green() {
      return this.gCol$v1_21_9;
   }

   public float bridge$blue() {
      return this.bCol$v1_21_9;
   }

   public float bridge$alpha() {
      return this.alpha$v1_21_9;
   }
}
