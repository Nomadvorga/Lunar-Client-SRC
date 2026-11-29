package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import net.minecraft.client.gui.components.PlayerTabOverlay;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent_v1_16_1;
import net.minecraft.network.chat.MutableComponent_v1_19_pre;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({PlayerTabOverlay.class})
public interface CCCRIROROCORHRRIIOCIOHRCROIOHH {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 11
   )
   @Invoker("decorateName$v1_16_1")
   Component bridge$decorateName$v1_16_1(PlayerInfo var1, MutableComponent_v1_16_1 var2);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 12
   )
   @Invoker("decorateName$v1_19_pre")
   Component bridge$decorateName$v1_19_pre(PlayerInfo var1, MutableComponent_v1_19_pre var2);
}
