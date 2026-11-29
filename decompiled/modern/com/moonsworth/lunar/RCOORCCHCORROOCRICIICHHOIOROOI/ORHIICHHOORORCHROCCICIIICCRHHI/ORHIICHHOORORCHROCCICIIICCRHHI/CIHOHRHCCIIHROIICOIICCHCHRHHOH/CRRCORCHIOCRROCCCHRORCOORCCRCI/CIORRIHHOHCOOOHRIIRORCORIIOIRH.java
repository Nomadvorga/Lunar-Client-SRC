package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 35
)
@Mixin({LightTexture.class})
public class CIORRIHHOHCOOOHRIIRORCORIIOIRH {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @Redirect(
      method = {"updateLightTexture"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/GameRenderer;getNightVisionScale$v1_16_1(Lnet/minecraft/world/entity/LivingEntity;F)F"
      )}
   )
   private float lunar$blockNightVision(LivingEntity var1, float var2) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .HHIICIROICOIIIORORCHOIHIHRRIRH()
            .CHIHCORHOCOICIIIHHIRRORHCHCRCH()
         ? 0.0F
         : GameRenderer.getNightVisionScale$v1_16_1(var1, var2);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @ModifyExpressionValue(
      method = {"updateLightTexture"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/renderer/LightTexture;blockLightRedFlicker:F",
         opcode = 180
      )}
   )
   private float lunar$updateBlockLight(float var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .HHIICIROICOIIIORORCHOIHIHRRIRH()
            .CHIHCORHOCOICIIIHHIRRORHCHCRCH()
         ? 100.0F
         : var1;
   }
}
