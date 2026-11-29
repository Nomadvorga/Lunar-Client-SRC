package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.vertex.PoseStack;
import com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.recipebook.RecipeButton;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin({RecipeButton.class})
public class ORHIICHHOORORCHROCCICIIICCRHHI {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 16
   )
   @WrapMethod(
      method = {"renderButton$v1_16_1", "renderWidget$v1_19_4"}
   )
   private void lunar$tintRecipeSlot$v1_16_1(PoseStack var1, int var2, int var3, float var4, Operation<Void> var5) {
      this.lunar$tintRecipeSlot(() -> var5.call(new Object[]{var1, var2, var3, var4}));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 35
   )
   @WrapMethod(
      method = {"renderWidget$v1_20_0"}
   )
   private void lunar$tintRecipeSlot$v1_20_0(GuiGraphics var1, int var2, int var3, float var4, Operation<Void> var5) {
      this.lunar$tintRecipeSlot(() -> var5.call(new Object[]{var1, var2, var3, var4}));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @WrapMethod(
      method = {"extractWidgetRenderState$v26_1"}
   )
   private void lunar$tintRecipeSlot$v26_1(GuiGraphicsExtractor var1, int var2, int var3, float var4, Operation<Void> var5) {
      this.lunar$tintRecipeSlot(() -> var5.call(new Object[]{var1, var2, var3, var4}));
   }

   @Unique
   private void lunar$tintRecipeSlot(Runnable var1) {
      CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIIROIHCIRIOHCRRRCCOHRRCIRORHR();

      try {
         var1.run();
      } finally {
         CIHOHRHCCIIHROIICOIICCHCHRHHOH.OIHHOROOHICCRIHHICHOIOOICCOCRC();
      }
   }
}
