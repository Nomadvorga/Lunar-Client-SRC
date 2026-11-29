package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.gui.components.CommandSuggestions;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.InBedChatScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({ChatScreen.class})
public abstract class ORHIICHHOORORCHROCCICIIICCRHHI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR {
   @Shadow
   public String initial;
   @Shadow
   public CommandSuggestions commandSuggestions;

   public String bridge$getInitialText() {
      return this.initial;
   }

   public boolean bridge$isSuggestionOverlayVisible() {
      if (this.commandSuggestions == null) {
         return false;
      } else if (this.commandSuggestions.suggestions != null) {
         return true;
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 7
            ? !this.commandSuggestions.commandUsage$v1_16_5.isEmpty()
            : !this.commandSuggestions.commandUsage$v1_16_1.isEmpty();
      }
   }

   public boolean bridge$isBedChat() {
      return this instanceof InBedChatScreen;
   }
}
