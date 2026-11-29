package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import net.minecraft.core.Registry_v1_19_3;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageSources;
import net.minecraft.world.damagesource.DamageType;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 16
)
@Mixin({DamageSources.class})
public class OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Final
   @Shadow
   public Registry_v1_19_3<DamageType> damageTypes;

   @Inject(
      method = {"source(Lnet/minecraft/resources/ResourceKey;)Lnet/minecraft/world/damagesource/DamageSource;"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void impl$source(ResourceKey<DamageType> var1, CallbackInfoReturnable<DamageSource> var2) {
      if (this.damageTypes == null) {
         var2.setReturnValue(null);
      }
   }
}
