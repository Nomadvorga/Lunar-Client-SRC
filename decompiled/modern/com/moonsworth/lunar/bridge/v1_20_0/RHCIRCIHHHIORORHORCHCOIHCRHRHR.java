package com.moonsworth.lunar.bridge.v1_20_0;

import com.mojang.authlib.GameProfile;
import java.time.Duration;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.ClientRegistryLayer;
import net.minecraft.core.LayeredRegistryAccess;
import net.minecraft.core.RegistryAccess.Frozen;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.resources.RegistryDataLoader;
import net.minecraft.server.RegistryLayer;
import net.minecraft.server.WorldLoader.PackConfig;
import net.minecraft.server.packs.repository.PackRepository;
import net.minecraft.server.packs.repository.RepositorySource;
import net.minecraft.server.packs.repository.ServerPacksSource;
import net.minecraft.server.packs.resources.CloseableResourceManager;
import net.minecraft.world.level.WorldDataConfiguration;

public class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends ClientPacketListener {
   public RHCIRCIHHHIORORHORCHCOIHCRHRHR(Minecraft var1) {
      super(
         var1,
         var1.screen,
         new Connection(PacketFlow.CLIENTBOUND),
         null,
         new GameProfile(UUID.randomUUID(), var1.user.getGameProfile().getName()),
         var1.getTelemetryManager().createWorldSessionManager(false, Duration.ofSeconds(0L), null)
      );
      this.playerInfoMap.put(this.getLocalGameProfile().getId(), new OROIHROHIRIOOOCCICOOOICHRCOCHI(this.getLocalGameProfile()));

      try {
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCOHIHHOHRHIHICRCORRORRORCIOHO.incrementAndGet();
         this.registryAccess = this.registryAccess.replaceFrom(ClientRegistryLayer.REMOTE, new Frozen[]{HOHRCICIRCOOOCHRHCRHOHOROCCCRI()});
      } finally {
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCOHIHHOHRHIHICRCORRORRORCIOHO.decrementAndGet();
      }
   }

   private static Frozen HOHRCICIRCOOOCHRHCRHOHOROCCCRI() {
      PackRepository var0 = new PackRepository(new RepositorySource[]{new ServerPacksSource()});
      CloseableResourceManager var1 = (CloseableResourceManager)new PackConfig(var0, WorldDataConfiguration.DEFAULT, false, true)
         .createResourceManager()
         .getSecond();
      LayeredRegistryAccess var2 = RegistryLayer.createRegistryAccess();
      Frozen var3 = var2.getAccessForLoading(RegistryLayer.WORLDGEN);
      Frozen var4 = RegistryDataLoader.load(var1, var3, RegistryDataLoader.WORLDGEN_REGISTRIES);
      Frozen var5 = RegistryDataLoader.load(var1, var4, RegistryDataLoader.DIMENSION_REGISTRIES);
      LayeredRegistryAccess var6 = var2.replaceFrom(RegistryLayer.WORLDGEN, new Frozen[]{var4, var5});
      return var6.getAccessFrom(RegistryLayer.WORLDGEN);
   }
}
