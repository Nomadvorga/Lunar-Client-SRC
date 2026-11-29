package com.moonsworth.lunar.modern.optifine.mixin;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.optifine.shaders.Shaders;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin({LivingEntityRenderer.class})
public class CIORRIHHOHCOOOHRIIRORCORIIOIRH {
   @Redirect(
      method = {"render"},
      at = {@At(
         value = "INVOKE",
         target = "net/optifine/shaders/Shaders.setEntityColor (FFFF)V"
      )}
   )
   private void lunar$applyHitColorOverride(float var1, float var2, float var3, float var4) {
      if (var1 == 1.0F && var2 == 0.0F && var3 == 0.0F && var4 == 0.3F) {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HCCOHCHROCCHIOOHCORCHCOORICRIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var5 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .IORIHICHCIOCHRIOOCCIRHRCHRICOI();
         Shaders.setEntityColor(
            var5.RROHRHCCHOHRRRCIOHHIICIRHRICCC(var1),
            var5.IICORCHRCRCHRIRHCRRORIIRORCHCC(var2),
            var5.COCRRIIORICRHHIIIIORHRCHRIOCHR(var3),
            var5.HCCOHCHROCCHIOOHCORCHCOORICRIO(var4)
         );
      } else {
         Shaders.setEntityColor(var1, var2, var3, var4);
      }
   }
}
