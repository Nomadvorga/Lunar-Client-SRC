package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.toasts.SystemToast;
import net.minecraft.client.gui.components.toasts.Toast;
import net.minecraft.client.gui.components.toasts.TutorialToast;
import net.minecraft.client.gui.components.toasts.SystemToast.SystemToastId;
import net.minecraft.client.gui.components.toasts.SystemToast.SystemToastIds;
import net.minecraft.client.gui.components.toasts.ToastManager.ToastInstance;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({ToastInstance.class})
public abstract class RCIRIOHCCOHCHIHOHIORCIIRCCIIOH<T extends Toast> {
   @Final
   @Shadow
   public T toast;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 13
   )
   @Inject(
      method = {"render$v1_16_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$onRenderToast$v1_16_1(CallbackInfoReturnable<Boolean> var1) {
      if (this.lunar$shouldCancelToast()) {
         var1.setReturnValue(true);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 14,
      max = 16
   )
   @Inject(
      method = {"render$v1_19_2"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$onRenderToast$v1_19_2(CallbackInfoReturnable<Boolean> var1) {
      if (this.lunar$shouldCancelToast()) {
         var1.setReturnValue(true);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 25
   )
   @Inject(
      method = {"render$v1_20_0"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$onRenderToast$v1_20_0(CallbackInfoReturnable<Boolean> var1) {
      if (this.lunar$shouldCancelToast()) {
         var1.setReturnValue(true);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 35
   )
   @Inject(
      method = {"render$v1_21_2"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$onRenderToast$v1_21_2(GuiGraphics var1, int var2, CallbackInfo var3) {
      if (this.lunar$shouldCancelToast()) {
         var3.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Inject(
      method = {"extractRenderState$v26_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$onRenderToast$v26_1(GuiGraphicsExtractor var1, int var2, CallbackInfo var3) {
      if (this.lunar$shouldCancelToast()) {
         var3.cancel();
      }
   }

   @Unique
   public boolean lunar$shouldCancelToast() {
      return this.toast instanceof TutorialToast
            && !OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
               .CRHIIORHHIIHICHOCCHRRIRCCCCRRO()
               .CHORHHIOCRHCRCOHIHCCICOIOIOCIH()
               .get()
         ? true
         : OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 14
            && this.toast instanceof SystemToast var1
            && var1.getToken()
               == (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 19 ? SystemToastIds.UNSECURE_SERVER_WARNING$v1_19_2 : SystemToastId.UNSECURE_SERVER_WARNING)
            && !(Boolean)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
               .CRHIIORHHIIHICHOCCHRRIRCCCCRRO()
               .COCRROCIOORHCOIHRCROCCIORROIHO()
               .get();
   }
}
