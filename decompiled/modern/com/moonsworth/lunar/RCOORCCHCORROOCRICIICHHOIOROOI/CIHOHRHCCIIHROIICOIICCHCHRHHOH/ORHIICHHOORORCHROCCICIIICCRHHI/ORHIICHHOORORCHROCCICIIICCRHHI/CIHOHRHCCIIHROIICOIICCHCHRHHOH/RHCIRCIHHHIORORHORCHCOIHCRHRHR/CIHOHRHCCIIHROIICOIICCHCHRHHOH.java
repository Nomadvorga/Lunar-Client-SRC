package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.gui.screens.inventory.AbstractRecipeBookScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen_v1_16_1;
import net.minecraft.client.gui.screens.inventory.InventoryScreen_v1_20_0;
import net.minecraft.client.gui.screens.inventory.InventoryScreen_v1_21_0;
import net.minecraft.client.gui.screens.inventory.InventoryScreen_v1_21_2;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;

@Pseudo
@Mixin({InventoryScreen_v1_16_1.class, InventoryScreen_v1_20_0.class, InventoryScreen_v1_21_0.class, InventoryScreen_v1_21_2.class})
public abstract class CIHOHRHCCIIHROIICOIICCHCHRHHOH
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   public boolean bridge$isRecipeBookVisible() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 16) {
         return ((InventoryScreen_v1_16_1)this).recipeBookComponent.isVisible();
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 23) {
         return ((InventoryScreen_v1_20_0)this).recipeBookComponent.isVisible();
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 25
            ? ((InventoryScreen_v1_21_0)this).recipeBookComponent.isVisible()
            : ((AbstractRecipeBookScreen)this).recipeBookComponent.isVisible();
      }
   }

   public boolean bridge$isWidthTooNarrow() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 16) {
         return ((InventoryScreen_v1_16_1)this).widthTooNarrow;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 23) {
         return ((InventoryScreen_v1_20_0)this).widthTooNarrow;
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 25
            ? ((InventoryScreen_v1_21_0)this).widthTooNarrow
            : ((AbstractRecipeBookScreen)this).widthTooNarrow;
      }
   }
}
