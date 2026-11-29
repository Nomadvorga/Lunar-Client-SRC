package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.decoration.ArmorStand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ArmorStand.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR
   extends Entity
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 29
   )
   @WrapWithCondition(
      method = {"tick$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/LivingEntity;tick()V"
      )}
   )
   private boolean lunar$rewindPreventUselessUpdate(LivingEntity var1) {
      return !var1.isInvisible()
         ? true
         : !OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OCCIROIIRHHCICOOOIIHROHIHRCICI()
            .CRROROCORRCIRRHIIORHICIRIHICIH(var0 -> var0.CHRHIIHRRRHOIHICIOICHCRIRRRHOR().HOHIICORIRHCICIOROOIIHIIIRIRRO() / 50L > 20L);
   }

   @Inject(
      method = {"pushEntities"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$preventUselessPush(CallbackInfo var1) {
      if (this.level.isClientSide()
         && com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.FASTER_ARMORSTAND_TICK
            .isEnabled()) {
         var1.cancel();
      }
   }

   public boolean lunar$supportsTurbo() {
      return true;
   }
}
