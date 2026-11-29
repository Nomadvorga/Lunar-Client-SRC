package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundTabListPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({ClientboundTabListPacket.class})
public interface ORHIICHHOORORCHROCCICIIICCRHHI {
   @Mutable
   @Accessor("header")
   void bridge$setHeader(Component var1);

   @Mutable
   @Accessor("footer")
   void bridge$setFooter(Component var1);
}
