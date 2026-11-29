package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.recipebook.RecipeBookComponent_v1_21_2;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 26
)
@Mixin({RecipeBookComponent_v1_21_2.class})
public class OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 35
   )
   @WrapMethod(
      method = {"render$v1_21_2"}
   )
   private void lunar$tintRecipeBook$v1_21_2(GuiGraphics var1, int var2, int var3, float var4, Operation<Void> var5) {
      this.lunar$tintRecipeBook(() -> var5.call(new Object[]{var1, var2, var3, var4}));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @WrapMethod(
      method = {"extractRenderState$v26_1"}
   )
   private void lunar$tintRecipeBook$v26_1(GuiGraphicsExtractor var1, int var2, int var3, float var4, Operation<Void> var5) {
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
