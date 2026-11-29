package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.GuiComponent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 16
)
@Mixin({GuiComponent.class})
public interface CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 15
   )
   @Invoker("fillGradient$v1_16_1")
   void bridge$fillGradient$v1_16_1(PoseStack var1, int var2, int var3, int var4, int var5, int var6, int var7);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({16})
   @Invoker("fillGradient$v1_19_4")
   static void bridge$fillGradient$v1_19_4(PoseStack var0, int var1, int var2, int var3, int var4, int var5, int var6) {
      throw new AssertionError();
   }
}
