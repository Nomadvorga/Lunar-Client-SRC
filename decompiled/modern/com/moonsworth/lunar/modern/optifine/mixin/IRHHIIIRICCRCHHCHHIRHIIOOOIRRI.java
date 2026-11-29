package com.moonsworth.lunar.modern.optifine.mixin;

import com.lunarclient.apollo.module.packetenrichment.PacketEnrichmentModule;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.gui.screens.ChatScreen;
import net.optifine.gui.GuiChatOF;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ChatScreen.class})
public class IRHHIIIRICCRCHHCHHIRHIIOOOIRRI {
   @Inject(
      method = {"init"},
      at = {@At("TAIL")}
   )
   private void apollo$handleChatOpen(CallbackInfo var1) {
      this.apollo$sendChatPacket(true);
   }

   @Inject(
      method = {"removed"},
      at = {@At("TAIL")}
   )
   private void apollo$handleChatClose(CallbackInfo var1) {
      this.apollo$sendChatPacket(false);
   }

   @Unique
   private void apollo$sendChatPacket(boolean var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getCurrentScreen() instanceof GuiChatOF) {
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
            .CRRCORCHIOCRROCCCHRORCOORCCRCI(PacketEnrichmentModule.class)
            .filter(
               var1x -> (Boolean)var1x.getOptions()
                     .get(var1 ? PacketEnrichmentModule.PLAYER_CHAT_OPEN_PACKET : PacketEnrichmentModule.PLAYER_CHAT_CLOSE_PACKET)
            )
            .ifPresent(
               var1x -> ((com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)var1x)
                     .IOCOIHRIHHRHORIIHRHHRRHRRIIOOI(var1)
            );
      }
   }
}
