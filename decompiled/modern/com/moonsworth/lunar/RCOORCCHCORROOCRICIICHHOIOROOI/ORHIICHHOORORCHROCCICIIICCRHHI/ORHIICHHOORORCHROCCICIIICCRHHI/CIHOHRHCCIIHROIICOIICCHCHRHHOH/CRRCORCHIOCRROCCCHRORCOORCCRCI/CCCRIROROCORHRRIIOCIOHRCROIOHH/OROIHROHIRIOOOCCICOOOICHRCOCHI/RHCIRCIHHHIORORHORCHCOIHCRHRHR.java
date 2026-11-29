package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.renderer.entity.state.ArmedEntityRenderState;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 33
)
@Mixin({ArmedEntityRenderState.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 34
   )
   @Inject(
      method = {"extractArmedEntityRenderState$v1_21_4"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void lunar$fastExtract$v1_21_9(LivingEntity var0, ArmedEntityRenderState var1, ItemModelResolver var2, CallbackInfo var3) {
      if (lunar$canReuseState$v1_21_9(var0, var1)) {
         var3.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @Inject(
      method = {"extractArmedEntityRenderState$v1_21_11"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void lunar$fastExtract$v1_21_11(LivingEntity var0, ArmedEntityRenderState var1, ItemModelResolver var2, float var3, CallbackInfo var4) {
      if (lunar$canReuseState$v1_21_9(var0, var1)) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
            var1.swingAnimation$v26_3 = var0.getSwingAnimation$v26_3(var3);
         } else {
            var1.attackTime$v1_21_11 = var0.getAttackAnim$v1_16_1(var3);
         }

         var4.cancel();
      }
   }

   @Unique
   private static boolean lunar$canReuseState$v1_21_9(LivingEntity var0, ArmedEntityRenderState var1) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var0;
      return OHOICORIHCIHIRCCHHCIRHIIICOOIH.HIROCIHCHHRRIOCHRIRICIHIOIOIHI
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
            .CCCIIOORRCHHIHRHCOHICHIHOIHRRH()
            .RIHRRHIHOCROOIORRCCROCORRIOCIC()
         && !var2.lunar$staleState()
         && var2.lunar$getLastRenderState() == var1;
   }
}
