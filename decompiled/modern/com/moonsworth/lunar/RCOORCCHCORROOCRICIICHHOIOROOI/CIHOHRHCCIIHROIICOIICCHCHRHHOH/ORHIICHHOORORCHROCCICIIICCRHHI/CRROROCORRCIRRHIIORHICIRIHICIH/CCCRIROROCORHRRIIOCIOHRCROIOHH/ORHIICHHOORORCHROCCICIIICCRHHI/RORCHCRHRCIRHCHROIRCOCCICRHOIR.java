package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.lunarclient.apollo.module.entity.EntityModule;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.renderer.entity.state.SheepRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 26
)
@Mixin({SheepRenderState.class})
public abstract class RORCHCRHRCIRHCHROIRCOCCICRHOIR {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @Shadow
   public int id$v1_21_2;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29,
      max = 32
   )
   @ModifyReturnValue(
      method = {"isJebSheep$v1_21_5"},
      at = {@At("RETURN")}
   )
   private boolean apollo$shouldMakeSheepRainbow(boolean var1) {
      return var1
         || OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
            .CRRCORCHIOCRROCCCHRORCOORCCRCI(EntityModule.class)
            .map(
               var0 -> (com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH)var0
            )
            .filter(var1x -> var1x.IHHIHHCRHRRICOORHOOHRIHRHICRRH(this.id$v1_21_2))
            .isPresent();
   }
}
