package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.advancements.DisplayInfo;
import net.minecraft.client.multiplayer.ClientAdvancements;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({ClientAdvancements.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @WrapOperation(
      method = {"update"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/advancements/DisplayInfo;shouldShowToast$v1_16_1()Z"
      ), @At(
         value = "INVOKE",
         target = "Lnet/minecraft/advancements/DisplayInfo;showToast$v26_3()Z"
      )}
   )
   private boolean impl$shouldShowToast(DisplayInfo var1, Operation<Boolean> var2) {
      return (Boolean)var2.call(new Object[]{var1})
         && (Boolean)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
            .CRHIIORHHIIHICHOCCHRRIRCCCCRRO()
            .IHCROIICIICCORIHOORCIIROORCRHC()
            .get();
   }
}
