package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.systems.GpuQuery;
import com.mojang.blaze3d.systems.TimerQuery.FrameProfile;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 35,
   max = 38
)
@Mixin({FrameProfile.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Shadow
   public long timerResult$v1_21_11;
   @Unique
   private boolean lunar$completed$v1_21_11;

   @Inject(
      method = {"cancel"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$keepCompletedResult$v1_21_11(CallbackInfo var1) {
      if (this.lunar$completed$v1_21_11) {
         var1.cancel();
      }
   }

   @Inject(
      method = {"isDone"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$checkCompletion$v1_21_11(CallbackInfoReturnable<Boolean> var1) {
      if (this.lunar$completed$v1_21_11) {
         var1.setReturnValue(true);
      }
   }

   @Inject(
      method = {"get"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$getCompletedResult$v1_21_11(CallbackInfoReturnable<Long> var1) {
      if (this.lunar$completed$v1_21_11) {
         var1.setReturnValue(this.timerResult$v1_21_11);
      }
   }

   @WrapOperation(
      method = {"cancel", "isDone", "get"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/systems/GpuQuery;close()V"
      )},
      require = 3
   )
   private void lunar$completeQuery$v1_21_11(GpuQuery var1, Operation<Void> var2) {
      this.lunar$completed$v1_21_11 = true;
      var2.call(new Object[]{var1});
   }
}
