package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.systems.RenderPass_v26_1;
import com.mojang.blaze3d.systems.RenderPass_v26_1.RenderArea;
import net.minecraft.util.Mth;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 36,
   max = 39
)
@Mixin({RenderPass_v26_1.class})
public class CRHHIICHIHHRROHRRHCORCOHRCHCIO
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRHHIICHIHHRROHRRHCORCOHRCHCIO {
   @Shadow
   @Final
   public RenderArea renderArea$v26_2;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @WrapMethod(
      method = {"enableScissor"}
   )
   private void lunar$clampScissor(int var1, int var2, int var3, int var4, Operation<Void> var5) {
      int var6 = this.renderArea$v26_2.x();
      int var7 = this.renderArea$v26_2.y();
      int var8 = var6 + this.renderArea$v26_2.width();
      int var9 = var7 + this.renderArea$v26_2.height();
      int var10 = Mth.clamp(var1, var6, var8);
      int var11 = Mth.clamp(var2, var7, var9);
      int var12 = Mth.clamp(var1 + var3, var6, var8);
      int var13 = Mth.clamp(var2 + var4, var7, var9);
      int var14 = var12 - var10;
      int var15 = var13 - var11;
      if (var14 > 0 && var15 > 0) {
         var5.call(new Object[]{var10, var11, var14, var15});
      }
   }
}
