package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI;

import net.minecraft.client.gui.screens.inventory.AbstractFurnaceScreen_v1_16_1;
import net.minecraft.client.gui.screens.inventory.AbstractFurnaceScreen_v1_21_0;
import net.minecraft.client.gui.screens.recipebook.AbstractFurnaceRecipeBookComponent;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 25
)
@Pseudo
@Mixin({AbstractFurnaceScreen_v1_16_1.class, AbstractFurnaceScreen_v1_21_0.class})
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Shadow
   public boolean widthTooNarrow;
   @Final
   @Shadow
   public AbstractFurnaceRecipeBookComponent recipeBookComponent;

   @Redirect(
      method = {"init"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/recipebook/AbstractFurnaceRecipeBookComponent;updateScreenPosition(II)I"
      )},
      require = 0,
      expect = 0
   )
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   private int lunar$onUpdateScreenPos$v1_17(AbstractFurnaceRecipeBookComponent var1, int var2, int var3) {
      return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var1, var2, var3, this.widthTooNarrow
      );
   }

   @Redirect(
      method = {"init"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/recipebook/AbstractFurnaceRecipeBookComponent;updateScreenPosition(ZII)I"
      )},
      require = 0,
      expect = 0
   )
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   private int lunar$onUpdateScreenPos$v1_16(AbstractFurnaceRecipeBookComponent var1, boolean var2, int var3, int var4) {
      return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var1, var3, var4, this.widthTooNarrow
      );
   }

   @Redirect(
      method = {"lambda$init$0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/recipebook/AbstractFurnaceRecipeBookComponent;updateScreenPosition(II)I"
      )},
      require = 0,
      expect = 0
   )
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   private int lunar$onUpdateScreenPos$onClick$v1_17(AbstractFurnaceRecipeBookComponent var1, int var2, int var3) {
      return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var1, var2, var3, this.widthTooNarrow
      );
   }

   @Redirect(
      method = {"lambda$init$0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/recipebook/AbstractFurnaceRecipeBookComponent;updateScreenPosition(ZII)I"
      )},
      require = 0,
      expect = 0
   )
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   private int lunar$onUpdateScreenPos$onClick$v1_16(AbstractFurnaceRecipeBookComponent var1, boolean var2, int var3, int var4) {
      return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var1, var3, var4, this.widthTooNarrow
      );
   }
}
