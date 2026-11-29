package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import net.minecraft.client.gui.screens.PauseScreen;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({PauseScreen.class})
public interface IHCOHCICCORIIRCIRIORIICICHOIRC {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15,
      max = 38
   )
   @Mutable
   @Accessor("SHARE_TO_LAN$v1_19_3")
   static void bridge$setShareToLan$v1_19_3(Component var0) {
      throw new AssertionError();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15
   )
   @Mutable
   @Accessor("PLAYER_REPORTING$v1_19_3")
   static void bridge$setPlayerReporting$v1_19_3(Component var0) {
      throw new AssertionError();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
   @Mutable
   @Accessor("MULTIPLAYER_OPTIONS$v26_2")
   static void bridge$setMultiPlayerOptions$v26_2(Component var0) {
      throw new AssertionError();
   }
}
