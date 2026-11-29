package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH;
import net.minecraft.client.multiplayer.chat.GuiMessage;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 36
)
@Mixin({GuiMessage.class})
public class CRROROCORRCIRRHIIORHICIRIHICIH implements HRHRHOIHHCROROIOIRHOCRRIROCIRH {
   @Unique
   private int impl$id;
   @Unique
   private boolean impl$isAddedByApollo;

   public int bridge$getLunarID() {
      return this.impl$id;
   }

   public void bridge$setLunarID(int var1) {
      this.impl$id = var1;
   }

   public boolean bridge$isAddedByApollo() {
      return this.impl$isAddedByApollo;
   }

   public void bridge$setAddedByApollo(boolean var1) {
      this.impl$isAddedByApollo = var1;
   }
}
