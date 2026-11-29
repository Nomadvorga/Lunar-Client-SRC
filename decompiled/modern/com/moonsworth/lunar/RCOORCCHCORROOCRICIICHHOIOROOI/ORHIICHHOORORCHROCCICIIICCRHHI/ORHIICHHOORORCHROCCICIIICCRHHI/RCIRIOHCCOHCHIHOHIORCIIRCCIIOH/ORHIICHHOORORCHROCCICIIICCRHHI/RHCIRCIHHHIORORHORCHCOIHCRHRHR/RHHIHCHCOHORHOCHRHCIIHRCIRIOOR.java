package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({Level.class})
public abstract class RHHIHCHCOHORHOCHRHCIIHRCIRIOOR implements AutoCloseable, LevelAccessor {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @Inject(
      method = {"tickBlockEntities"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$rewindSkipCompute$v1_21_9(CallbackInfo var1) {
      if ((Level)this instanceof ClientLevel) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OCCIROIIRHHCICOOOIIHROHIHRCICI()
            .CRROROCORRCIRRHIIORHICIRIHICIH(var0 -> var0.CHRHIIHRRRHOIHICIOICHCRIRRRHOR().HOHIICORIRHCICIOROOIIHIIIRIRRO() / 50L > 20L)) {
            var1.cancel();
         }
      }
   }
}
