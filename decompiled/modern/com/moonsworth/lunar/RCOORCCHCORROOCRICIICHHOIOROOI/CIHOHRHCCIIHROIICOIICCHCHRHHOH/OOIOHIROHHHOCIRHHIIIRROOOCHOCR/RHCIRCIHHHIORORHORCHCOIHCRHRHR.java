package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OOIOHIROHHHOCIRHHIIIRROOOCHOCR;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.ORHIICHHOORORCHROCCICIIICCRHHI;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RCOORCCHCORROOCRICIICHHOIOROOI;
import io.netty.channel.Channel;
import io.netty.channel.ChannelHandlerContext;
import java.net.SocketAddress;
import net.minecraft.network.Connection;
import net.minecraft.network.PacketListener;
import net.minecraft.network.ProtocolInfo;
import net.minecraft.network.chat.Component;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({Connection.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements ORHIICHHOORORCHROCCICIIICCRHHI {
   @Shadow
   public PacketListener packetListener;
   @Shadow
   public Channel channel;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22
   )
   @Unique
   private RCOORCCHCORROOCRICIICHHOIOROOI lunar$clientboundProtocolInfo;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22
   )
   @Unique
   private RCOORCCHCORROOCRICIICHHOIOROOI lunar$serverboundProtocolInfo;
   @Unique
   @Nullable
   private String lunar$enteredHostName;
   @Unique
   private volatile boolean lunar$disconnectedForProfiling;

   @Shadow
   public abstract boolean isConnected();

   @Shadow
   public abstract boolean isMemoryConnection();

   @Shadow
   public abstract void disconnect(Component var1);

   @Shadow
   public abstract SocketAddress getRemoteAddress();

   @Shadow
   public abstract void channelInactive(ChannelHandlerContext var1);

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$getClientPacketListener() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.packetListener;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22
   )
   @Inject(
      method = {"setupInboundProtocol$v1_20_5"},
      at = {@At("TAIL")}
   )
   private void lunar$setupInboundProtocol(ProtocolInfo<PacketListener> var1, PacketListener var2, CallbackInfo var3) {
      this.lunar$clientboundProtocolInfo = (RCOORCCHCORROOCRICIICHHOIOROOI)var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22
   )
   @Inject(
      method = {"setupOutboundProtocol$v1_20_5"},
      at = {@At("TAIL")}
   )
   private void lunar$setupOutboundProtocol(ProtocolInfo<PacketListener> var1, CallbackInfo var2) {
      this.lunar$serverboundProtocolInfo = (RCOORCCHCORROOCRICIICHHOIOROOI)var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22
   )
   public RCOORCCHCORROOCRICIICHHOIOROOI bridge$getClientboundProtocolInfo() {
      return this.lunar$clientboundProtocolInfo;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22
   )
   public RCOORCCHCORROOCRICIICHHOIOROOI bridge$getServerboundProtocolInfo() {
      return this.lunar$serverboundProtocolInfo;
   }

   @Nullable
   public String bridge$getEnteredHostName() {
      return this.lunar$enteredHostName;
   }

   public void bridge$setEnteredHostName(@Nullable String var1) {
      this.lunar$enteredHostName = var1;
   }

   public SocketAddress bridge$getRemoteAddress() {
      return this.getRemoteAddress();
   }

   public void bridge$channelInactive() {
      this.channelInactive(null);
   }

   public boolean bridge$disconnectForProfiling() {
      if (!this.lunar$disconnectedForProfiling && this.isConnected() && !this.isMemoryConnection()) {
         this.lunar$disconnectedForProfiling = true;
         this.channel.config().setAutoRead(false);
         this.channel.close();
         return true;
      } else {
         return false;
      }
   }

   @Inject(
      method = {"handleDisconnection", "tick", "send(Lnet/minecraft/network/protocol/Packet;)V", "send$v1_16_1", "send$v1_19_2", "send$v1_20_2", "send$v1_21_6", "runOnceConnected$v1_20_2", "flushChannel$v1_20_2", "channelRead0(Lio/netty/channel/ChannelHandlerContext;Lnet/minecraft/network/protocol/Packet;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$skipDetachedNetworkWork(CallbackInfo var1) {
      if (this.lunar$disconnectedForProfiling) {
         var1.cancel();
      }
   }
}
