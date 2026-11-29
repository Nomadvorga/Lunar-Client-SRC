package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.RegistrySetBuilder.BootstrappedRegistryState;
import net.minecraft.core.RegistrySetBuilder.BuildState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 15
)
@Mixin({RegistrySetBuilder.class})
public class CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 19
   )
   @WrapWithCondition(
      method = {"build$v1_19_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/core/RegistrySetBuilder$BuildState;reportRemainingUnreferencedValues$v1_19_3()V"
      )}
   )
   private boolean bridge$ignoreErrors$v1_19_3(BuildState var1) {
      return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCOHIHHOHRHIHICRCORRORRORCIOHO.get() == 0;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 20,
      max = 39
   )
   @WrapWithCondition(
      method = {"build$v1_19_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/core/RegistrySetBuilder$BuildState;reportNotCollectedHolders$v1_20_3()V"
      )}
   )
   private boolean bridge$ignoreErrors$v1_20_3(BuildState var1) {
      return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCOHIHHOHRHIHICRCORRORRORCIOHO.get() == 0;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @WrapWithCondition(
      method = {"build$v26_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/core/RegistrySetBuilder$BootstrappedRegistryState;errorOnMissingHolders(Lnet/minecraft/core/RegistrySetBuilder$BuildState;)V"
      )}
   )
   private boolean bridge$ignoreErrors$v26_3(BootstrappedRegistryState<?> var1, BuildState var2) {
      return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCOHIHHOHRHIHICRCORRORRORCIOHO.get() == 0;
   }
}
