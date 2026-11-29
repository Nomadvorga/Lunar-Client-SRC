package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import net.minecraft.network.chat.ClickEvent_v1_21_5;
import net.minecraft.network.chat.ClickEvent_v1_21_5.CopyToClipboard;
import net.minecraft.network.chat.ClickEvent_v1_21_5.RunCommand;
import net.minecraft.network.chat.ClickEvent_v1_21_5.SuggestCommand;
import org.spongepowered.asm.mixin.Mixin;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 29
)
@Mixin({ClickEvent_v1_21_5.class})
public interface ORHIICHHOORORCHROCCICIIICCRHHI
   extends com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   default String bridge$getValue() {
      if (this instanceof CopyToClipboard var1) {
         return var1.value;
      } else if (this instanceof RunCommand var2) {
         return var2.command;
      } else {
         return this instanceof SuggestCommand var3 ? var3.command : null;
      }
   }
}
