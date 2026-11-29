package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH;

import com.mojang.authlib.GameProfile;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import io.netty.channel.ChannelFuture;
import java.io.File;
import java.net.InetSocketAddress;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.server.IntegratedServer;
import net.minecraft.client.server.LanServerPinger;
import net.minecraft.network.chat.Component;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.MinecraftServer.MultiplayerScope;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.permissions.LevelBasedPermissionSet;
import net.minecraft.server.players.NameAndId;
import net.minecraft.world.Difficulty;
import net.minecraft.world.level.GameType;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({IntegratedServer.class})
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI
   extends MinecraftServer
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIICOCHROOOORCCICIOIOHIOCCROHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Shadow
   @Nullable
   public LanServerPinger lanPinger;
   @Final
   @Shadow
   public Minecraft minecraft;
   @Shadow
   public GameType publishedGameType$v1_17_0;
   @Shadow
   public int publishedPort;
   @Shadow
   public GameType gameTypeForOtherPlayers$v26_2;
   @Shadow
   public MultiplayerScope multiplayerScope$v26_2;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Shadow
   public abstract boolean publishServer$v1_16_1(GameType var1, boolean var2, int var3);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
   @Shadow
   public abstract boolean publishServer$v26_2(MultiplayerScope var1, @org.jetbrains.annotations.Nullable GameType var2, boolean var3, int var4);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Shadow
   public abstract boolean publishServer$v26_3(MultiplayerScope var1, boolean var2, int var3);

   @Shadow
   public abstract void setGuestCommandAccess$v26_3(boolean var1);

   public boolean bridge$isReady() {
      return this.isReady;
   }

   public int bridge$getPublishedPort() {
      return this.lanPinger != null ? Integer.parseInt(this.lanPinger.serverAddress) : -1;
   }

   public boolean bridge$isPublished() {
      return this.lanPinger != null || this.publishedPort > -1;
   }

   public void bridge$publishWorldToLan(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.OROIHROHIRIOOOCCICOOOICHRCOCHI var1, boolean var2, int var3
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         this.publishServer$v26_3(MultiplayerScope.LAN, var2, var3);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 39) {
         this.publishServer$v26_2(MultiplayerScope.LAN, GameType.byId(var1.getId()), var2, var3);
      } else {
         this.publishServer$v1_16_1(GameType.byId(var1.getId()), var2, var3);
      }
   }

   public void bridge$updateLanWorld(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.OROIHROHIRIOOOCCICOOOICHRCOCHI var1, boolean var2
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         this.setGuestCommandAccess$v26_3(var2);
      } else {
         GameType var3 = GameType.byId(var1.getId());
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 8) {
            this.getPlayerList().setOverrideGameMode$v1_16_1(var3);
            this.getPlayerList().setAllowCheatsForAllPlayers$v1_16_1(var2);
         } else {
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 39) {
               this.gameTypeForOtherPlayers$v26_2 = var3;
            } else {
               this.publishedGameType$v1_17_0 = var3;
            }

            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
               this.getPlayerList().setAllowCommandsForAllPlayers$v1_20_5(var2);
            } else {
               this.getPlayerList().setAllowCheatsForAllPlayers$v1_16_1(var2);
            }
         }
      }

      GameProfile var5 = this.minecraft.player.getGameProfile();
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
         LevelBasedPermissionSet var4 = this.getProfilePermissions$v1_21_11(NameAndId.newInstance(var5));
         this.minecraft.player.setPermissions$v1_21_11(var4);
      } else {
         int var6;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
            var6 = this.getProfilePermissions$v1_21_9(NameAndId.newInstance(var5));
         } else {
            var6 = this.getProfilePermissions$v1_16_1(var5);
         }

         this.minecraft.player.setPermissionLevel$v1_16_1(var6);
      }
   }

   public void bridge$closeLanServer(int var1) {
      List var2 = this.getPlayerList().players;

      for (int var3 = var2.size() - 1; var3 >= 0; var3--) {
         ServerPlayer var4 = (ServerPlayer)var2.get(var3);
         if (!var4.getUUID().equals(OHOIRHHIIHOICOHCOCICHIOHICCCOH.IRICCRRCHIHRRHICRHCOIHCIHOIROI().bridge$getUniqueID())) {
            Component var5 = (Component)CCCRIROROCORHRRIIOCIOHRCROIOHH.asBridge(com.moonsworth.lunar.lib.adventure.text.Component.text("World has been closed"));
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19) {
               var4.connection.disconnect(var5);
            } else {
               var4.connection.disconnect$v1_16_1(var5);
            }
         }
      }

      List var9 = this.getConnection().channels;

      for (int var10 = var9.size() - 1; var10 >= 0; var10--) {
         Object var11 = var9.get(var10);
         if (var11 instanceof ChannelFuture var6 && var6.channel().localAddress() instanceof InetSocketAddress var7 && var7.getPort() == var1) {
            var6.channel().close().syncUninterruptibly();
            var9.remove(var11);
            if (this.lanPinger != null) {
               this.lanPinger.interrupt();
               this.lanPinger = null;
            }

            this.publishedPort = -1;
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
               this.multiplayerScope$v26_2 = MultiplayerScope.OFF;
            }

            return;
         }
      }
   }

   public void bridge$setAllowCheats(boolean var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         this.setGuestCommandAccess$v26_3(var1);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         this.getPlayerList().setAllowCommandsForAllPlayers$v1_20_5(var1);
      } else {
         this.getPlayerList().setAllowCheatsForAllPlayers$v1_16_1(var1);
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$getGameType() {
      return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.OROIHROHIRIOOOCCICOOOICHRCOCHI.getByID(
         this.getDefaultGameType().getId()
      );
   }

   public boolean bridge$isAllowCheats() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22 ? this.getWorldData().isAllowCommands$v1_20_5() : this.getWorldData().getAllowCommands$v1_16_1();
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getDifficulty() {
      return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.byId(
         this.getWorldData().getDifficulty().getId()
      );
   }

   public void bridge$setDifficulty(com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1) {
      this.setDifficulty(Difficulty.byId(var1.id), true);
   }

   public List<RHHIHCHCOHORHOCHRHCIIHRCIRIOOR> bridge$getPlayers() {
      return this.playerList.getPlayers();
   }

   public void bridge$haltServer() {
      this.halt(true);
   }

   public File bridge$getWorldDirectory() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 11
         ? this.storageSource.levelPath$v1_16_1.toFile()
         : this.storageSource.levelDirectory$v1_19_pre.path().toFile();
   }
}
