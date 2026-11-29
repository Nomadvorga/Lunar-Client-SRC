package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CRROROCORRCIRRHIIORHICIRIHICIH;
import com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI;
import com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import net.minecraft.network.PacketListener;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.PacketUtils;
import net.minecraft.network.protocol.common.ClientboundCustomPayloadPacket;
import net.minecraft.network.protocol.common.ClientboundDisconnectPacket;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.protocol.common.custom.DiscardedPayload;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 19
)
@Mixin({ClientCommonPacketListenerImpl.class})
public abstract class ORHIICHHOORORCHROCCICIIICCRHHI {
   @Final
   @Shadow
   public Minecraft minecraft;

   @Inject(
      method = {"handleDisconnect"},
      at = {@At("HEAD")}
   )
   private void lunar$handleDisconnect(ClientboundDisconnectPacket var1, CallbackInfo var2) {
      OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO()
         .bridge$submit(
            () -> com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.class,
                     () -> new IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(
                           com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
                              var1.reason
                           )
                        )
                  )
         );
   }

   @Inject(
      method = {"handleCustomPayload(Lnet/minecraft/network/protocol/common/ClientboundCustomPayloadPacket;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"fabric"}
   )
   private void lunar$handleCustomPayload$HEAD(ClientboundCustomPayloadPacket var1, CallbackInfo var2) {
      CustomPacketPayload var3 = var1.payload();
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         if (!(var3 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)
            && Minecraft.getInstance().player == null) {
            return;
         }
      } else if (var3 instanceof DiscardedPayload) {
         return;
      }

      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         PacketUtils.ensureRunningOnSameThread$v1_21_9((Packet)var1, (PacketListener)this, this.minecraft.packetProcessor$v1_21_9());
      } else {
         PacketUtils.ensureRunningOnSameThread$v1_16_1((Packet)var1, (PacketListener)this, this.minecraft);
      }

      CRROROCORRCIRRHIIORHICIRIHICIH var4 = CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var3);
      RROHRHCCHOHRRRCIOHHIICIRHRICCC var5 = var4.bridge$id();
      if (!var5.bridge$getPath().equals("brand")) {
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI var6 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI.class,
               () -> com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     var4
                  )
            );
         if (var6 != null && var6.isCancelled()) {
            var2.cancel();
         }
      }
   }

   @Inject(
      method = {"handleCustomPayload(Lnet/minecraft/network/protocol/common/ClientboundCustomPayloadPacket;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/telemetry/WorldSessionTelemetryManager;onServerBrandReceived(Ljava/lang/String;)V",
         shift = Shift.AFTER
      )}
   )
   private void lunar$handleBrandPayload(ClientboundCustomPayloadPacket var1, CallbackInfo var2) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(OOIOHIROHHHOCIRHHIIIRROOOCHOCR.class, () -> new OOIOHIROHHHOCIRHHIIIRROOOCHOCR("brand"));
   }
}
