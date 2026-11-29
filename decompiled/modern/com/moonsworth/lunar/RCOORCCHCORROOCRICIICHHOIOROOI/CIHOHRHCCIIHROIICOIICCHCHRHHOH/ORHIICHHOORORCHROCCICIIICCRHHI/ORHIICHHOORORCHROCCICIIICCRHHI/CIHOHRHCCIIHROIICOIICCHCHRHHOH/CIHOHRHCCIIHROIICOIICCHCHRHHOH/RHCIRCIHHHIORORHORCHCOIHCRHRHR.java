package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.gui.screens.recipebook.RecipeBookComponent_v1_16_1;
import net.minecraft.client.gui.screens.recipebook.RecipeBookComponent_v1_21_2;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Pseudo
@Mixin({RecipeBookComponent_v1_16_1.class, RecipeBookComponent_v1_21_2.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Shadow
   public int xOffset;

   @Inject(
      method = {"initVisuals$v1_17_0", "initVisuals$v1_16_1", "initVisuals"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/gui/screens/recipebook/RecipeBookComponent_v1_16_1;xOffset:I",
         shift = Shift.AFTER,
         ordinal = 0
      ), @At(
         value = "FIELD",
         target = "Lnet/minecraft/client/gui/screens/recipebook/RecipeBookComponent_v1_21_2;xOffset:I",
         shift = Shift.AFTER,
         ordinal = 0
      )}
   )
   private void lunar$keepInventoryCentered(CallbackInfo var1) {
      boolean var2 = (Boolean)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
         .CRHIIORHHIIHICHOCCHRRIRCCCCRRO()
         .ROOIHOHOCCRHOCRORCRHCCCIRHHOIR()
         .get();
      if (var2) {
         this.xOffset = 163;
      }
   }

   @Inject(
      method = {"isOffsetNextToMainGUI"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$keepInventoryOpen(CallbackInfoReturnable<Boolean> var1) {
      if (this.xOffset == 163) {
         var1.setReturnValue(true);
      }
   }
}
