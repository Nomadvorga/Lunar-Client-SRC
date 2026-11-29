package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI;

import net.minecraft.client.gui.screens.inventory.CraftingScreen_v1_16_1;
import net.minecraft.client.gui.screens.inventory.CraftingScreen_v1_20_0;
import net.minecraft.client.gui.screens.inventory.CraftingScreen_v1_21_0;
import net.minecraft.client.gui.screens.recipebook.RecipeBookComponent_v1_16_1;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Group;
import org.spongepowered.asm.mixin.injection.Redirect;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 25
)
@Pseudo
@Mixin({CraftingScreen_v1_16_1.class, CraftingScreen_v1_20_0.class, CraftingScreen_v1_21_0.class})
public abstract class RCOORCCHCORROOCRICIICHHOIOROOI {
   @Shadow
   public boolean widthTooNarrow;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   @Redirect(
      method = {"init()V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/recipebook/RecipeBookComponent_v1_16_1;updateScreenPosition$v1_17_0(II)I"
      )}
   )
   @Group(
      name = "lunar.onUpdateScreenPos",
      min = 1,
      max = 1
   )
   private int lunar$onUpdateScreenPos$v1_17(RecipeBookComponent_v1_16_1 var1, int var2, int var3) {
      return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var1, var2, var3, this.widthTooNarrow
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   @Redirect(
      method = {"init()V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/recipebook/RecipeBookComponent_v1_16_1;updateScreenPosition$v1_16_1(ZII)I"
      )}
   )
   @Group(
      name = "lunar.onUpdateScreenPos",
      min = 1,
      max = 1
   )
   private int lunar$onUpdateScreenPos$v1_16(RecipeBookComponent_v1_16_1 var1, boolean var2, int var3, int var4) {
      return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var1, var3, var4, this.widthTooNarrow
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   @Redirect(
      method = {"lambda$init$0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/recipebook/RecipeBookComponent_v1_16_1;updateScreenPosition$v1_17_0(II)I"
      )}
   )
   @Group(
      name = "lunar.onUpdateScreenPosOnClick",
      min = 1,
      max = 1
   )
   private int lunar$onUpdateScreenPos$onClick$v1_17(RecipeBookComponent_v1_16_1 var1, int var2, int var3) {
      return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var1, var2, var3, this.widthTooNarrow
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   @Redirect(
      method = {"lambda$init$0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/recipebook/RecipeBookComponent_v1_16_1;updateScreenPosition$v1_16_1(ZII)I"
      )}
   )
   @Group(
      name = "lunar.onUpdateScreenPosOnClick",
      min = 1,
      max = 1
   )
   private int lunar$onUpdateScreenPos$onClick$v1_16(RecipeBookComponent_v1_16_1 var1, boolean var2, int var3, int var4) {
      return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var1, var3, var4, this.widthTooNarrow
      );
   }
}
