package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI.OCHHHRRCORHOOIICIROCOCIORICCOH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPipeline;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import java.lang.reflect.Field;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.network.Connection;
import net.minecraft.network.PacketListener;
import net.minecraft.network.PacketSendListener_v1_19_2;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.network.protocol.common.ClientboundCustomPayloadPacket;
import net.minecraft.network.protocol.common.ClientboundPingPacket;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket.Action;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({Connection.class})
public class CCCRIROROCORHRRIIOCIOHRCROIOHH {
   @Final
   @Shadow
   public PacketFlow receiving;
   @Shadow
   public volatile PacketListener packetListener;
   @Shadow
   public Channel channel;
   @Unique
   private static final String LUNAR_HANDLER_KEY = "lunar_handler";

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   @Inject(
      method = {"sendPacket$v1_21_6"},
      at = {@At("HEAD")}
   )
   private void lunar$sendPacket(Packet<?> var1, @Nullable ChannelFutureListener var2, boolean var3, CallbackInfo var4) {
      if (var1 instanceof ClientboundCustomPayloadPacket var5) {
         CustomPacketPayload var6 = var5.payload();
         Identifier var7 = var6.type$v1_20_5().id();
         if (var7.namespace.equals("voicechat") && var7.path.equals("secret")) {
            this.lunar$rewriteSimpleVoiceChatHandshake(var6);
         }
      }

      this.lunar$checkPacket$wTapping(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 19,
      max = 22
   )
   @Inject(
      method = {"sendPacket$v1_20_2"},
      at = {@At("HEAD")}
   )
   private void lunar$sendPacket(Packet<?> var1, PacketSendListener_v1_19_2 var2, boolean var3, CallbackInfo var4) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22 && var1 instanceof ClientboundCustomPayloadPacket var5) {
         CustomPacketPayload var6 = var5.payload();
         Identifier var7 = var6.type$v1_20_5().id();
         if (var7.namespace.equals("voicechat") && var7.path.equals("secret")) {
            this.lunar$rewriteSimpleVoiceChatHandshake(var6);
         }
      }

      this.lunar$checkPacket$wTapping(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 14,
      max = 18
   )
   @Inject(
      method = {"sendPacket$v1_19_2"},
      at = {@At("HEAD")}
   )
   private void lunar$sendPacket(Packet<?> var1, PacketSendListener_v1_19_2 var2, CallbackInfo var3) {
      this.lunar$checkPacket$wTapping(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 13
   )
   @Inject(
      method = {"sendPacket$v1_16_1"},
      at = {@At("HEAD")}
   )
   private void lunar$sendPacket(Packet<?> var1, GenericFutureListener<? extends Future<? super Void>> var2, CallbackInfo var3) {
      this.lunar$checkPacket$wTapping(var1);
   }

   @Unique
   private void lunar$checkPacket$wTapping(Packet<?> var1) {
      if (var1 instanceof ServerboundPlayerCommandPacket var2) {
         if (var2.action == Action.START_SPRINTING) {
            com.moonsworth.lunar.client.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHIOHRIOOOOHCCOHCOICCHHORRIHOH = true;
         } else if (var2.action == Action.STOP_SPRINTING) {
            com.moonsworth.lunar.client.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHIOHRIOOOOHCCOHCOICCHHORRIHOH = false;
         }
      }
   }

   @Inject(
      method = {"channelActive"},
      at = {@At("HEAD")}
   )
   private void lunar$packetEvent(ChannelHandlerContext var1, CallbackInfo var2) {
      if (var1.channel().pipeline().get("lunar_handler") == null) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.OROIHROHIRIOOOCCICOOOICHRCOCHI var3 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.values()[this.receiving
            .ordinal()];
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4 = new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var3, "lunar_handler", (Connection)this
         );
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 21) {
            if (var1.channel().pipeline().get("decoder") != null) {
               var1.channel().pipeline().addBefore("decoder", "lunar_handler", var4);
            } else {
               var1.channel().pipeline().addFirst("lunar_handler", var4);
            }
         } else if (var1.channel().pipeline().get("splitter") != null) {
            var1.channel().pipeline().addAfter("splitter", "lunar_handler", var4);
         } else {
            var1.channel().pipeline().addFirst("lunar_handler", var4);
         }
      }
   }

   @WrapOperation(
      method = {"setupCompression$v1_16_1", "setupCompression$v1_17_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lio/netty/channel/ChannelPipeline;addBefore(Ljava/lang/String;Ljava/lang/String;Lio/netty/channel/ChannelHandler;)Lio/netty/channel/ChannelPipeline;"
      ), @At(
         value = "INVOKE",
         target = "Lio/netty/channel/ChannelPipeline;addAfter(Ljava/lang/String;Ljava/lang/String;Lio/netty/channel/ChannelHandler;)Lio/netty/channel/ChannelPipeline;"
      )},
      require = 2,
      expect = 2
   )
   private ChannelPipeline lunar$setCompressionTreshold(ChannelPipeline var1, String var2, String var3, ChannelHandler var4, Operation<ChannelPipeline> var5) {
      return var3.equals("decompress") && var1.get("lunar_handler") != null
         ? var1.addBefore("lunar_handler", var3, var4)
         : (ChannelPipeline)var5.call(new Object[]{var1, var2, var3, var4});
   }

   @Unique
   private void lunar$rewriteSimpleVoiceChatHandshake(Object var1) {
      try {
         Field var2 = var1.getClass().getDeclaredField("playerUUID");
         var2.setAccessible(true);
         UUID var3 = (UUID)var2.get(var1);
         com.moonsworth.lunar.client.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .HHIHOCRCRICRHROIRORRCORROCICHC()
            .HHHROCCOCHRHCRIIHCCICIHIOCIIHR(var3);
         if (var4 != null) {
            Field var5 = var1.getClass().getDeclaredField("serverPort");
            var5.setAccessible(true);
            var5.set(var1, var4.OHCHIHRRCRCICHORIHIRIOCIOIRCHC());
            Field var6 = var1.getClass().getDeclaredField("voiceHost");
            var6.setAccessible(true);
            var6.set(var1, var4.IHHHCOOOICHIROHRHHIHRHOCRICCIH());
         }
      } catch (NoSuchFieldException | IllegalAccessException var7) {
         com.moonsworth.lunar.client.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI(
            "Hosted Worlds", "Failed to rewrite SimpleVoiceChat handshake: " + var7.getMessage(), new Object[0]
         );
         var7.printStackTrace();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26
   )
   @Inject(
      method = {"channelRead0(Lio/netty/channel/ChannelHandlerContext;Lnet/minecraft/network/protocol/Packet;)V"},
      at = {@At("HEAD")}
   )
   private void lunar$onPing(ChannelHandlerContext var1, Packet<?> var2, CallbackInfo var3) {
      if (com.moonsworth.lunar.client.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.IOHIOIOOHROCICRHOOCHIHICORCCRR
            .CCOORHHRHIROCRRCIOICCHIRROIORC()
         != null) {
         if (var2 instanceof ClientboundPingPacket var4) {
            if (var4.getId() != 0) {
               OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO()
                  .bridge$submit(
                     () -> com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
                           .RHCIRCIHHHIORORHORCHCOIHCRHRHR(OCHHHRRCORHOOIICIROCOCIORICCOH.class, OCHHHRRCORHOOIICIROCOCIORICCOH::new)
                  );
            }
         }
      }
   }
}
