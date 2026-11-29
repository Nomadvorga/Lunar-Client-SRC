package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.vertex.PoseStack;
import com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.recipebook.RecipeBookComponent_v1_16_1;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 25
)
@Mixin({RecipeBookComponent_v1_16_1.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 16
   )
   @WrapMethod(
      method = {"render$v1_16_1"}
   )
   private void lunar$tintRecipeBook$v1_16_1(PoseStack var1, int var2, int var3, float var4, Operation<Void> var5) {
      this.lunar$tintRecipeBook(() -> var5.call(new Object[]{var1, var2, var3, var4}));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 25
   )
   @WrapMethod(
      method = {"render$v1_20_0"}
   )
   private void lunar$tintRecipeBook$v1_20_0(GuiGraphics var1, int var2, int var3, float var4, Operation<Void> var5) {
      this.lunar$tintRecipeBook(() -> var5.call(new Object[]{var1, var2, var3, var4}));
   }

   @Unique
   private void lunar$tintRecipeBook(Runnable var1) {
      CCCRIROROCORHRRIIOCIOHRCROIOHH var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IIORCRRHHHIHHCRHOICHCRCCHIOHHR();
      if (!var2.IOCICRORROROHIHORRCOIOOICCRIHO()) {
         var1.run();
      } else {
         CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIHRCRHRRIOHOCICRICOCCRIROCCI(var2.RIIRRIOIHRHRRCRHCRIORRRRROIIRH());

         try {
            var1.run();
         } finally {
            CIHOHRHCCIIHROIICOIICCHCHRHHOH.IHIIRIIHHRIRRCROICCOIOOOIIRIIC();
         }
      }
   }
}
