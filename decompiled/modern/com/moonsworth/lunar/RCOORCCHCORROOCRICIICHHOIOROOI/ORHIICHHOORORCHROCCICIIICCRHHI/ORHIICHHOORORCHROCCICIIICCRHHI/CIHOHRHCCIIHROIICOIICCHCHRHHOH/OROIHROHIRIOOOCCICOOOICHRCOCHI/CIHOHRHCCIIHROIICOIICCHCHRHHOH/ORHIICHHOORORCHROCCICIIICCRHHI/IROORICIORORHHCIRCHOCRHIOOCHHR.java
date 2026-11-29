package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.EffectRenderingInventoryScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen_v1_16_1;
import net.minecraft.client.gui.screens.inventory.InventoryScreen_v1_20_0;
import net.minecraft.client.gui.screens.inventory.InventoryScreen_v1_21_0;
import net.minecraft.client.gui.screens.recipebook.RecipeBookComponent_v1_16_1;
import net.minecraft.client.gui.screens.recipebook.RecipeUpdateListener;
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
@Mixin({InventoryScreen_v1_16_1.class, InventoryScreen_v1_20_0.class, InventoryScreen_v1_21_0.class})
public abstract class IROORICIORORHHCIRCHOCRHIOOCHHR extends EffectRenderingInventoryScreen implements RecipeUpdateListener {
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

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 19
   )
   @WrapOperation(
      method = {"renderEntityInInventoryFollowsMouse$v1_20_2", "renderEntityInInventoryFollowsMouse"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/GuiGraphics;enableScissor(IIII)V"
      )}
   )
   private static void lunar$transformEntityScissor$v1_20_2(GuiGraphics var0, int var1, int var2, int var3, int var4, Operation<Void> var5) {
      int[] var6 = new int[]{var1, var2, var3, var4};
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var7 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IORORCHRIOCCIHOIOORIOOCOOICICI()
         .OOHCHRCROIOCCCICIHCHORROHCCROR();
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH var8 = var7.isEnabled()
         ? var7.HHCCHRHOCHOCOOHCRHCHICCRRCIICH()
         : null;
      if (var8 != null) {
         var8.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var6, 1.0F);
      }

      var5.call(new Object[]{var0, var6[0], var6[1], var6[2], var6[3]});
   }
}
