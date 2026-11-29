package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.LightmapRenderStateExtractor;
import net.minecraft.util.ARGB;
import net.minecraft.world.attribute.EnvironmentAttribute;
import net.minecraft.world.attribute.EnvironmentAttributeProbe;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 36
)
@Mixin({LightmapRenderStateExtractor.class})
public class CIHCCCICCIHOORHHIIORCHICRIROCI {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Redirect(
      method = {"extract"},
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
      min = 39
   )
   @Redirect(
      method = {"extract"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/GameRenderer;nightVisionScale$v26_2(Lnet/minecraft/world/entity/LivingEntity;F)F"
      )}
   )
   private float lunar$blockNightVision$v26_2(LivingEntity var1, float var2) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .HHIICIROICOIIIORORCHOIHIHRRIRH()
            .CHIHCORHOCOICIIIHHIRRORHCHCRCH()
         ? 0.0F
         : GameRenderer.nightVisionScale$v26_2(var1, var2);
   }

   @Redirect(
      method = {"extract"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/attribute/EnvironmentAttributeProbe;getValue(Lnet/minecraft/world/attribute/EnvironmentAttribute;F)Ljava/lang/Object;"
      )}
   )
   private <T> T lunar$whiteAmbientLight(EnvironmentAttributeProbe var1, EnvironmentAttribute<T> var2, float var3) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         if (var2 == EnvironmentAttributes.AMBIENT_LIGHT_COLOR$v26_3
            && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .OIOCROCICCICIHRCCOOOIRICRHHCRO()
               .HHIICIROICOIIIORORCHOIHIHRRIRH()
               .CHIHCORHOCOICIIIHHIRRORHCHCRCH()) {
            return (T)ARGB.vector3fFromRGB24(-1);
         }
      } else if (var2 == EnvironmentAttributes.AMBIENT_LIGHT_COLOR$v26_1
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .HHIICIROICOIIIORORCHOIHIHRRIRH()
            .CHIHCORHOCOICIIIHHIRRORHCHCRCH()) {
         return (T)-1;
      }

      return (T)var1.getValue(var2, var3);
   }

   @ModifyExpressionValue(
      method = {"extract"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/renderer/LightmapRenderStateExtractor;blockLightFlicker:F",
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
