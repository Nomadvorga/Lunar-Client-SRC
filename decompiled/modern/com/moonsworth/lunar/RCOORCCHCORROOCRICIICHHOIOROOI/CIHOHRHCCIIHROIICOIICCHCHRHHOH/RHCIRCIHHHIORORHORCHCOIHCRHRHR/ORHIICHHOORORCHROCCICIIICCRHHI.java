package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.google.common.cache.LoadingCache;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.authlib.properties.Property;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRRCORCHIOCRROCCCHRORCOORCCRCI;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Pseudo
@Mixin(
   targets = {"com.mojang.authlib.yggdrasil.YggdrasilMinecraftSessionService", "com.mojang.authlib.services.MinecraftServicesSessionService"}
)
public class ORHIICHHOORORCHROCCICIIICCRHHI implements CRRCORCHIOCRROCCCHRORCOORCCRCI {
   @Shadow
   @Final
   private LoadingCache insecureProfiles;

   public void bridge$refresh(com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19) {
         this.insecureProfiles.refresh(var1.bridge$getId());
      } else {
         this.insecureProfiles.refresh(var1);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 20
   )
   @ModifyExpressionValue(
      method = {"getPropertySignatureState"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/authlib/properties/Property;hasSignature()Z"
      )}
   )
   private boolean lunar$fixSignatureCheck(boolean var1, @Local(argsOnly = true) Property var2) {
      return !var1 || var2.signature() != null && !var2.signature().isEmpty() ? var1 : false;
   }
}
