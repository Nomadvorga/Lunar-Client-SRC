package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HCCOHCHROCCHIOOHCORCHCOORICRIO;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.List;
import java.util.Optional;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.multiplayer.ClientLevel.ClientLevelData;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.RegistryAccess_v1_16_1.RegistryHolder;
import net.minecraft.network.protocol.game.ClientboundLoginPacket;
import net.minecraft.network.protocol.game.CommonPlayerSpawnInfo;
import net.minecraft.network.protocol.game.GamePacketTypes;
import net.minecraft.world.level.Level;

public class IRHHIIIRICCRCHHCHHIRHIIOOOIRRI
   extends COCRRIIORICRHHIIIIORHRCHRIOCHR
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI {
   public IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(List<HCCOHCHROCCHIOOHCORCHCOORICRIO> var1) {
      super(
         ClientboundLoginPacket.class,
         OHOIRHHIIHOICOHCOCICHIOHICCCOH(() -> OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 21 ? null : GamePacketTypes.CLIENTBOUND_LOGIN),
         var1
      );
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI var2
   ) {
      Level var3 = (Level)var1;
      LocalPlayer var4 = (LocalPlayer)var2;
      ClientPacketListener var5 = var4.connection;
      MultiPlayerGameMode var6 = Minecraft.getInstance().gameMode;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 6) {
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)(
            new ClientboundLoginPacket(
               var4.getId(),
               var6.localPlayerMode,
               var6.previousLocalPlayerMode,
               var3.biomeManager.biomeZoomSeed,
               var3.getLevelData().isHardcore(),
               var5.levels,
               (RegistryHolder)var5.registryAccess$v1_16_1,
               var3.dimensionTypeKey$v1_16_1(),
               var3.dimension(),
               0,
               var5.serverChunkRadius,
               var4.isReducedDebugInfo(),
               var4.shouldShowDeathScreen(),
               var3.isDebug(),
               ((ClientLevelData)var3.getLevelData()).isFlat
            )
         );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 9) {
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)(
            new ClientboundLoginPacket(
               var4.getId(),
               var6.localPlayerMode,
               var6.previousLocalPlayerMode,
               var3.biomeManager.biomeZoomSeed,
               var3.getLevelData().isHardcore(),
               var5.levels,
               (net.minecraft.core.RegistryAccess_v1_16_5.RegistryHolder)var5.registryAccess$v1_16_5,
               var3.dimensionType(),
               var3.dimension(),
               0,
               var5.serverChunkRadius,
               var4.isReducedDebugInfo(),
               var4.shouldShowDeathScreen(),
               var3.isDebug(),
               ((ClientLevelData)var3.getLevelData()).isFlat
            )
         );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 10) {
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)(
            new ClientboundLoginPacket(
               var4.getId(),
               var3.getLevelData().isHardcore(),
               var6.localPlayerMode,
               var6.previousLocalPlayerMode,
               var5.levels,
               (net.minecraft.core.RegistryAccess_v1_16_5.RegistryHolder)var5.registryAccess$v1_16_5,
               var3.dimensionType(),
               var3.dimension(),
               var3.biomeManager.biomeZoomSeed,
               0,
               var5.serverChunkRadius,
               var5.serverSimulationDistance$v1_18_1,
               var4.isReducedDebugInfo(),
               var4.shouldShowDeathScreen(),
               var3.isDebug(),
               ((ClientLevelData)var3.getLevelData()).isFlat
            )
         );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 11) {
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)(
            new ClientboundLoginPacket(
               var4.getId(),
               var3.getLevelData().isHardcore(),
               var6.localPlayerMode,
               var6.previousLocalPlayerMode,
               var5.levels,
               var5.registryAccess$v1_18_2,
               var3.dimensionTypeRegistration$v1_18_2(),
               var3.dimension(),
               var3.biomeManager.biomeZoomSeed,
               0,
               var5.serverChunkRadius,
               var5.serverSimulationDistance$v1_18_1,
               var4.isReducedDebugInfo(),
               var4.shouldShowDeathScreen(),
               var3.isDebug(),
               ((ClientLevelData)var3.getLevelData()).isFlat
            )
         );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 16) {
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)(
            new ClientboundLoginPacket(
               var4.getId(),
               var3.getLevelData().isHardcore(),
               var6.localPlayerMode,
               var6.previousLocalPlayerMode,
               var5.levels,
               OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 14 ? var5.registryAccess$v1_18_2 : var5.registryAccess$v1_19_3.compositeAccess(),
               var3.dimensionTypeId$v1_19_pre(),
               var3.dimension(),
               var3.biomeManager.biomeZoomSeed,
               0,
               var5.serverChunkRadius,
               var5.serverSimulationDistance$v1_18_1,
               var4.isReducedDebugInfo(),
               var4.shouldShowDeathScreen(),
               var3.isDebug(),
               ((ClientLevelData)var3.getLevelData()).isFlat,
               var4.lastDeathLocation$v1_19_pre
            )
         );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 18) {
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)(
            new ClientboundLoginPacket(
               var4.getId(),
               var3.getLevelData().isHardcore(),
               var6.localPlayerMode,
               var6.previousLocalPlayerMode,
               var5.levels,
               var5.registryAccess$v1_19_3.compositeAccess(),
               var3.dimensionTypeId$v1_19_pre(),
               var3.dimension(),
               var3.biomeManager.biomeZoomSeed,
               0,
               var5.serverChunkRadius,
               var5.serverSimulationDistance$v1_18_1,
               var4.isReducedDebugInfo(),
               var4.shouldShowDeathScreen(),
               var3.isDebug(),
               ((ClientLevelData)var3.getLevelData()).isFlat,
               var4.lastDeathLocation$v1_19_pre,
               var4.portalCooldown
            )
         );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 21) {
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)(
            new ClientboundLoginPacket(
               var4.getId(),
               var3.getLevelData().isHardcore(),
               var5.levels,
               0,
               var5.serverChunkRadius,
               var5.serverSimulationDistance$v1_18_1,
               var4.isReducedDebugInfo(),
               var4.shouldShowDeathScreen(),
               var4.getDoLimitedCrafting$v1_20_2(),
               new CommonPlayerSpawnInfo(
                  var3.dimensionTypeId$v1_19_pre(),
                  var3.dimension(),
                  var3.biomeManager.biomeZoomSeed,
                  var6.localPlayerMode,
                  var6.previousLocalPlayerMode,
                  var3.isDebug(),
                  ((ClientLevelData)var3.getLevelData()).isFlat,
                  var4.lastDeathLocation$v1_19_pre,
                  var4.portalCooldown
               )
            )
         );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 25) {
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)(
            new ClientboundLoginPacket(
               var4.getId(),
               var3.getLevelData().isHardcore(),
               var5.levels,
               0,
               var5.serverChunkRadius,
               var5.serverSimulationDistance$v1_18_1,
               var4.isReducedDebugInfo(),
               var4.shouldShowDeathScreen(),
               var4.getDoLimitedCrafting$v1_20_2(),
               new CommonPlayerSpawnInfo(
                  var3.dimensionTypeRegistration$v1_18_2(),
                  var3.dimension(),
                  var3.biomeManager.biomeZoomSeed,
                  var6.localPlayerMode,
                  var6.previousLocalPlayerMode,
                  var3.isDebug(),
                  ((ClientLevelData)var3.getLevelData()).isFlat,
                  var4.lastDeathLocation$v1_19_pre,
                  var4.portalCooldown
               ),
               false
            )
         );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 38) {
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)(
            new ClientboundLoginPacket(
               var4.getId(),
               var3.getLevelData().isHardcore(),
               var5.levels,
               0,
               var5.serverChunkRadius,
               var5.serverSimulationDistance$v1_18_1,
               var4.isReducedDebugInfo(),
               var4.shouldShowDeathScreen(),
               var4.getDoLimitedCrafting$v1_20_2(),
               new CommonPlayerSpawnInfo(
                  var3.dimensionTypeRegistration$v1_18_2(),
                  var3.dimension(),
                  var3.biomeManager.biomeZoomSeed,
                  var6.localPlayerMode,
                  var6.previousLocalPlayerMode,
                  var3.isDebug(),
                  ((ClientLevelData)var3.getLevelData()).isFlat,
                  var4.lastDeathLocation$v1_19_pre,
                  var4.portalCooldown,
                  ((ClientLevel)var3).getSeaLevel$v1_21_2()
               ),
               false
            )
         );
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 39
            ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)(
               new ClientboundLoginPacket(
                  var4.getId(),
                  var3.getLevelData().isHardcore(),
                  var5.levels,
                  0,
                  var5.serverChunkRadius,
                  var5.serverSimulationDistance$v1_18_1,
                  var4.isReducedDebugInfo(),
                  var4.shouldShowDeathScreen(),
                  var4.getDoLimitedCrafting$v1_20_2(),
                  new CommonPlayerSpawnInfo(
                     var3.dimensionTypeRegistration$v1_18_2(),
                     var3.dimension(),
                     var3.biomeManager.biomeZoomSeed,
                     var6.localPlayerMode,
                     var6.previousLocalPlayerMode,
                     var3.isDebug(),
                     ((ClientLevelData)var3.getLevelData()).isFlat,
                     var4.lastDeathLocation$v1_19_pre,
                     var4.portalCooldown,
                     ((ClientLevel)var3).getSeaLevel$v1_21_2()
                  ),
                  var5.onlineMode$v26_2(),
                  false
               )
            )
            : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)(
               new ClientboundLoginPacket(
                  var4.getId(),
                  var3.getLevelData().isHardcore(),
                  var5.levels,
                  0,
                  var5.serverChunkRadius,
                  var5.serverSimulationDistance$v1_18_1,
                  var4.isReducedDebugInfo(),
                  var4.shouldShowDeathScreen(),
                  var4.getDoLimitedCrafting$v1_20_2(),
                  new CommonPlayerSpawnInfo(
                     var3.dimensionTypeRegistration$v1_18_2(),
                     var3.dimension(),
                     var3.biomeManager.biomeZoomSeed,
                     var6.localPlayerMode,
                     Optional.ofNullable(var6.previousLocalPlayerMode),
                     var3.isDebug(),
                     ((ClientLevelData)var3.getLevelData()).isFlat,
                     var4.lastDeathLocation$v1_19_pre,
                     var4.portalCooldown,
                     ((ClientLevel)var3).getSeaLevel$v1_21_2()
                  ),
                  var5.onlineMode$v26_2(),
                  false
               )
            );
      }
   }
}
