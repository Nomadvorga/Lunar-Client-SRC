package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.client.gui.components.ChatComponent.ChatGraphicsAccess;
import net.minecraft.client.gui.components.ChatComponent.DisplayMode;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 35
)
@Mixin({ChatComponent.class})
public class RHHIHCHCOHORHOCHRHCIIHRCIRIOOR
   implements com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Unique
   private boolean lunar$rendering;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({35})
   @WrapMethod(
      method = {"render$v1_21_11(Lnet/minecraft/client/gui/components/ChatComponent$ChatGraphicsAccess;IIZ)V"}
   )
   private void lunar$render(ChatGraphicsAccess var1, int var2, int var3, boolean var4, Operation<Void> var5) {
      this.lunar$rendering = true;

      try {
         var5.call(new Object[]{var1, var2, var3, var4});
      } finally {
         this.lunar$rendering = false;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @WrapMethod(
      method = {"extractRenderState$v26_1(Lnet/minecraft/client/gui/components/ChatComponent$ChatGraphicsAccess;IILnet/minecraft/client/gui/components/ChatComponent$DisplayMode;)V"}
   )
   private void lunar$render(ChatGraphicsAccess var1, int var2, int var3, DisplayMode var4, Operation<Void> var5) {
      this.lunar$rendering = true;

      try {
         var5.call(new Object[]{var1, var2, var3, var4});
      } finally {
         this.lunar$rendering = false;
      }
   }

   @Override
   public boolean lunar$rendering() {
      return this.lunar$rendering;
   }
}
