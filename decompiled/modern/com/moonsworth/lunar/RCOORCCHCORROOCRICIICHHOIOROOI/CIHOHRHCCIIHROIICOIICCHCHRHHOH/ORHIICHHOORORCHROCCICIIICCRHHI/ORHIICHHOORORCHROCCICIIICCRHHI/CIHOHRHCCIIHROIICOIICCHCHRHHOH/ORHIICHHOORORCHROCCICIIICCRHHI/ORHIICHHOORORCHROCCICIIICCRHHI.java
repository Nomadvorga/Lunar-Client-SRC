package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.MultiLineLabel;
import net.minecraft.client.gui.screens.packs.TransferableSelectionList_v1_16_1.PackEntry;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 32
)
@Mixin({PackEntry.class})
public interface ORHIICHHOORORCHROCCICIIICCRHHI {
   @Invoker("cacheName$v1_16_5")
   static FormattedCharSequence bridge$cacheName$v1_16_5(Minecraft var0, Component var1) {
      throw new AssertionError();
   }

   @Invoker("cacheDescription$v1_16_5")
   static MultiLineLabel bridge$cacheDescription$v1_16_5(Minecraft var0, Component var1) {
      throw new AssertionError();
   }
}
