package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.ORHIICHHOORORCHROCCICIIICCRHHI;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.handshake.ClientIntentionPacket;
import net.minecraft.server.network.ServerHandshakePacketListenerImpl;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ServerHandshakePacketListenerImpl.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Final
   @Shadow
   public Connection connection;

   @Inject(
      method = {"handleIntention"},
      at = {@At("HEAD")}
   )
   private void lunar$recordEnteredHostName(ClientIntentionPacket var1, CallbackInfo var2) {
      ((ORHIICHHOORORCHROCCICIIICCRHHI)this.connection).bridge$setEnteredHostName(var1.hostName);
   }
}
