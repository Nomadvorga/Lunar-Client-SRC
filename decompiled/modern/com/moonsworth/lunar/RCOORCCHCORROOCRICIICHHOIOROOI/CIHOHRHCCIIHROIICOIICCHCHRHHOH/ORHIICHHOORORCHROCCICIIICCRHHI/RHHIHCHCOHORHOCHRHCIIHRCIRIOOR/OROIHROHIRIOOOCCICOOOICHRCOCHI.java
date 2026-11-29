package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CRRCORCHIOCRROCCCHRORCOORCCRCI;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.network.protocol.status.ClientboundStatusResponsePacket;
import net.minecraft.network.protocol.status.ServerStatus;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(
   targets = {"net.minecraft.client.multiplayer.ServerStatusPinger$1"}
)
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Final
   @Shadow
   public ServerData val$data;

   @Inject(
      method = {"handleStatusResponse(Lnet/minecraft/network/protocol/status/ClientboundStatusResponsePacket;)V"},
      at = {@At("HEAD")}
   )
   private void impl$onResponse(ClientboundStatusResponsePacket var1, CallbackInfo var2) {
      ServerStatus var3 = var1.status;
      ((ORHIICHHOORORCHROCCICIIICCRHHI)this.val$data).setLunarServer(((CRRCORCHIOCRROCCCHRORCOORCCRCI)var3).getLunarServer());
   }

   @Inject(
      method = {"handlePongResponse"},
      at = {@At("TAIL")}
   )
   private void lunar$onPong(CallbackInfo var1) {
      ORHIICHHOORORCHROCCICIIICCRHHI var2 = (ORHIICHHOORORCHROCCICIIICCRHHI)this.val$data;
      if (var2.bridge$getPingCallback() != null) {
         var2.bridge$getPingCallback().accept(((ServerData)var2).ping);
      }
   }
}
