package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCOCOHOCHICRCRIIHROCRCHROICICH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.OCHHHRRCORHOOIICIROCOCIORICCOH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.renderer.block.LiquidBlockRenderer;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 35
)
@Mixin({LiquidBlockRenderer.class})
public class CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @Redirect(
      method = {"tesselate$v1_19_pre"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/level/material/FluidState;is$v1_18_2(Lnet/minecraft/tags/TagKey;)Z"
      )}
   )
   private boolean lunar$changeLavaToWaterTexture$v1_19_pre(FluidState var1, TagKey<Fluid> var2) {
      OCHHHRRCORHOOIICIROCOCIORICCOH var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .HIRHCCRCHOORCORIHHROORRRIROHCC()
         .IIRIIIOHIIORHOCICRIIOIOIRRIHHH();
      return var3.IRCRIICHCOOROOORIHRCCRHRROIHCC() ? false : var1.is$v1_18_2(var2);
   }
}
