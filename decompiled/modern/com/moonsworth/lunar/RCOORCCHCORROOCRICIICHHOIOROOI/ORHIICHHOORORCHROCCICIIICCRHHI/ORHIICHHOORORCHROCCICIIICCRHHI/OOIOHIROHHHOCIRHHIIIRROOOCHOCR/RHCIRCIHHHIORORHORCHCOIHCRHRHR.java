package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR;

import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import net.minecraft.world.scores.PlayerTeam;
import net.minecraft.world.scores.Scoreboard;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({Scoreboard.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Shadow
   public abstract PlayerTeam getPlayerTeam(String var1);

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 9
   )
   @Inject(
      method = {"addPlayerTeam"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/lang/IllegalArgumentException;<init>(Ljava/lang/String;)V",
         ordinal = 1,
         shift = Shift.BEFORE
      )},
      cancellable = true
   )
   private void lunar$cancelDuplicateTeamError(String var1, CallbackInfoReturnable<PlayerTeam> var2) {
      var2.setReturnValue(this.getPlayerTeam(var1));
   }
}
