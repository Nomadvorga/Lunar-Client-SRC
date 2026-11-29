package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.renderpearl.api.commands.RenderPass.RenderArea;
import com.mojang.renderpearl.frontend.FrontendRenderPass;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRHHIICHIHHRROHRRHCORCOHRCHCIO;
import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import net.minecraft.util.Mth;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 40
)
@Mixin({FrontendRenderPass.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements CRHHIICHIHHRROHRRHCORCOHRCHCIO {
   @Shadow
   @Final
   public RenderArea renderArea;

   @WrapMethod(
      method = {"enableScissor"}
   )
   private void lunar$clampScissor(int var1, int var2, int var3, int var4, Operation<Void> var5) {
      int var6 = this.renderArea.x();
      int var7 = this.renderArea.y();
      int var8 = var6 + this.renderArea.width();
      int var9 = var7 + this.renderArea.height();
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
