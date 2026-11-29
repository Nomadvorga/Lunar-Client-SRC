package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.effect.MobEffect;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({MobEffect.class})
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Shadow
   public abstract boolean isBeneficial();

   public boolean bridge$isBadEffect() {
      return !this.isBeneficial();
   }

   public boolean bridge$hasStatusIcon() {
      return false;
   }

   public int bridge$getStatusIconIndex() {
      return 0;
   }

   public int bridge$getID() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19 ? BuiltInRegistries.MOB_EFFECT.getId((MobEffect)this) : MobEffect.getId$v1_16_1((MobEffect)this);
   }
}
