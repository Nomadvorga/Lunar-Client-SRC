package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.mojang.authlib.GameProfile;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import io.netty.buffer.Unpooled;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.Set;
import java.util.UUID;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.PlayerTabOverlay;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.CommonListenerCookie;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.waypoints.ClientWaypointManager;
import net.minecraft.core.Vec3i;
import net.minecraft.network.Connection;
import net.minecraft.network.DisconnectionDetails;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MessageSignature;
import net.minecraft.network.chat.MessageSignatureCache;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.waypoints.TrackedWaypoint;
import net.minecraft.world.waypoints.WaypointStyleAssets;
import net.minecraft.world.waypoints.Waypoint.Icon;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ClientPacketListener.class})
public abstract class RHHIHCHCOHORHOCHRHCIIHRCIRIOOR
   extends ClientCommonPacketListenerImpl
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR,
   ClientGamePacketListener {
   @Final
   @Shadow
   public Connection connection$v1_16_1;
   @Shadow
   public MessageSignatureCache messageSignatureCache$v1_19_3;
   @Shadow
   public boolean clientLoaded$v1_21_11;
   @Final
   @Shadow
   public Minecraft minecraft$v1_16_1;
   @Final
   @Shadow
   public Map<UUID, PlayerInfo> playerInfoMap;
   @Final
   @Shadow
   public Set<PlayerInfo> listedPlayers$v1_19_3;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 19
   )
   public RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(Minecraft var1, Connection var2, CommonListenerCookie var3) {
      super(var1, var2, var3);
   }

   @Shadow
   public abstract Collection<PlayerInfo> getOnlinePlayers();

   @Shadow
   @Nullable
   public abstract PlayerInfo getPlayerInfo(UUID var1);

   @Shadow
   public abstract Collection<PlayerInfo> getListedOnlinePlayers$v1_19_3();

   @Shadow
   public abstract ClientWaypointManager getWaypointManager$v1_21_6();

   @Unique
   private Connection bridge$getConnection() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19 ? this.connection : this.connection$v1_16_1;
   }

   public void bridge$addToSendQueue(com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH var1) {
      this.bridge$getConnection().send((Packet)var1);
   }

   public String bridge$getRegisterPacketName() {
      return "register";
   }

   public String bridge$getLCChannelName() {
      return "lunarclient:pm";
   }

   public void bridge$quit() {
      this.bridge$getConnection()
         .disconnect(
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIHCRCOOCCCCHHHOIHRICHRRIHCRHI()
               .HOHCICRCRCCOIHRHIRCRROIORCCHII("Quitting")
         );
   }

   public void bridge$transferQuit() {
      Component var1 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIHCRCOOCCCCHHHOIHRICHRRIHCRHI()
         .HOHCICRCRCCOIHRHIRCRROIORCCHII("Quitting");
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24) {
         this.connection.disconnect$v1_21_0(DisconnectionDetails.newInstance(var1));
      } else {
         Connection var2 = this.bridge$getConnection();
         if (var2.channel.isOpen()) {
            var2.channel.close().awaitUninterruptibly(2000L);
            var2.disconnectedReason$v1_16_1 = var1;
         }
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.ORHIICHHOORORCHROCCICIIICCRHHI bridge$getNetworkManager() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.ORHIICHHOORORCHROCCICIIICCRHHI)this.bridge$getConnection();
   }

   public List<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH> bridge$getPlayerInfoMap() {
      return new ArrayList<>(this.getOnlinePlayers());
   }

   public List<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH> bridge$getSortedPlayerInfoMap() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 14
         ? PlayerTabOverlay.PLAYER_ORDERING$v1_16_1.sortedCopy(this.getOnlinePlayers())
         : this.getListedOnlinePlayers$v1_19_3().stream().sorted(PlayerTabOverlay.PLAYER_COMPARATOR$v1_19_3).toList();
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH bridge$getPlayerInfo(
      UUID var1
   ) {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)this.getPlayerInfo(
         var1
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15
   )
   public byte[] bridge$serializeMessageSignatureCache() {
      FriendlyByteBuf var1 = new FriendlyByteBuf(Unpooled.buffer());

      for (MessageSignature var5 : this.messageSignatureCache$v1_19_3.entries$v1_19_3) {
         if (var5 != null) {
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.bridge$write$v26_3(
                  var1, var5
               );
            } else {
               MessageSignature.write$v1_19_3(var1, var5);
            }
         }
      }

      return var1.array();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15
   )
   public void bridge$deserializeMessageSignatureCache(byte[] var1) {
      FriendlyByteBuf var2 = new FriendlyByteBuf(Unpooled.wrappedBuffer(var1));
      ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.messageSignatureCache$v1_19_3)
         .bridge$setEntries$v1_19_3(new MessageSignature[this.messageSignatureCache$v1_19_3.entries$v1_19_3.length]);

      for (int var3 = 0; var2.isReadable(); var3++) {
         MessageSignature var4;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
            var4 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.bridge$read$v26_3(
               var2
            );
         } else {
            var4 = MessageSignature.read$v1_19_3(var2);
         }

         this.messageSignatureCache$v1_19_3.entries$v1_19_3[var3] = var4;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   public void bridge$setClientLoaded(boolean var1) {
      this.clientLoaded$v1_21_11 = var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   public boolean bridge$hasWaypoints() {
      return this.getWaypointManager$v1_21_6().hasWaypoints();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   public void bridge$addPlayerInfo(UUID var1, String var2) {
      PlayerInfo var3 = PlayerInfo.newInstance$v1_19_3(new GameProfile(var1, var2), false);
      this.playerInfoMap.put(var1, var3);
      this.listedPlayers$v1_19_3.add(var3);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   public void bridge$removePlayerInfo(UUID var1) {
      PlayerInfo var2 = this.playerInfoMap.remove(var1);
      if (var2 != null) {
         this.listedPlayers$v1_19_3.remove(var2);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   public void bridge$trackWaypoint(UUID var1, OptionalInt var2, int var3, int var4, int var5) {
      TrackedWaypoint var6 = TrackedWaypoint.setPosition(var1, this.lunar$getWaypointIcon$v1_21_6(var2), Vec3i.newInstance(var3, var4, var5));
      this.getWaypointManager$v1_21_6().trackWaypoint(var6);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   public void bridge$trackAzimuthWaypoint(UUID var1, OptionalInt var2, float var3) {
      TrackedWaypoint var4 = TrackedWaypoint.setAzimuth(var1, this.lunar$getWaypointIcon$v1_21_6(var2), var3);
      this.getWaypointManager$v1_21_6().trackWaypoint(var4);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   @Unique
   private Icon lunar$getWaypointIcon$v1_21_6(OptionalInt var1) {
      Optional var2 = var1.isPresent() ? Optional.of(var1.getAsInt()) : Optional.empty();
      return Icon.newInstance(WaypointStyleAssets.DEFAULT, var2);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   public void bridge$untrackWaypoint(UUID var1) {
      this.getWaypointManager$v1_21_6().untrackWaypoint(TrackedWaypoint.empty(var1));
   }

   @Inject(
      method = {"handleLogin", "handleRespawn"},
      at = {@At("HEAD")}
   )
   private void lunar$captureSpectatedEntity(CallbackInfo var1) {
      OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$setSpectatedEntity(null);
   }

   @WrapWithCondition(
      method = {"handleSetCamera"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/Minecraft;setCameraEntity(Lnet/minecraft/world/entity/Entity;)V"
      )}
   )
   private boolean lunar$captureSpectatedEntity(Minecraft var1, Entity var2) {
      OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO()
         .bridge$setSpectatedEntity(
            var2 == OHOIRHHIIHOICOHCOCICHIOHICCCOH.IRICCRRCHIHRRHICRHCOIHCIHOIROI()
               ? null
               : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var2
         );
      return true;
   }

   public String bridge$getServerBrand() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19 ? this.serverBrand : this.minecraft$v1_16_1.player.serverBrand$v1_16_1;
   }
}
