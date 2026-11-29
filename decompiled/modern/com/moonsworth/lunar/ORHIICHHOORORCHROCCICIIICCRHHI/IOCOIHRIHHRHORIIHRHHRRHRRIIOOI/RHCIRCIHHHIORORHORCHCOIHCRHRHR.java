package com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI;

import com.mojang.authlib.GameProfile;
import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Stream;
import net.minecraft.TracingExecutor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.CommonListenerCookie;
import net.minecraft.client.multiplayer.LevelLoadTracker;
import net.minecraft.core.LayeredRegistryAccess;
import net.minecraft.core.RegistryAccess.Frozen;
import net.minecraft.network.Connection;
import net.minecraft.network.protocol.PacketFlow;
import net.minecraft.resources.RegistryDataLoader;
import net.minecraft.server.RegistryLayer;
import net.minecraft.server.ServerLinks;
import net.minecraft.server.WorldLoader.PackConfig;
import net.minecraft.server.packs.repository.PackRepository;
import net.minecraft.server.packs.repository.RepositorySource;
import net.minecraft.server.packs.repository.ServerPacksSource;
import net.minecraft.server.packs.resources.CloseableResourceManager;
import net.minecraft.tags.TagLoader;
import net.minecraft.util.Util;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.level.WorldDataConfiguration;

public class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends ClientPacketListener {
   public RHCIRCIHHHIORORHORCHCOIHCRHRHR(Minecraft var1) {
      super(
         var1,
         new Connection(PacketFlow.CLIENTBOUND),
         new CommonListenerCookie(
            new LevelLoadTracker(),
            new GameProfile(UUID.randomUUID(), var1.user.getName()),
            var1.getTelemetryManager().createWorldSessionManager(false, Duration.ofSeconds(0L), null, UUID.randomUUID()),
            RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1),
            FeatureFlagSet.of(),
            "lunar-ui",
            null,
            null,
            Map.of(),
            null,
            Map.of(),
            ServerLinks.EMPTY,
            Map.of(),
            true
         )
      );
      this.playerInfoMap.put(this.getLocalGameProfile().id(), new OROIHROHIRIOOOCCICOOOICHRCOCHI(this.getLocalGameProfile()));
   }

   private static Frozen RHCIRCIHHHIORORHORCHCOIHCRHRHR(Minecraft var0) {
      Frozen var1;
      try {
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCOHIHHOHRHIHICRCORRORRORCIOHO.incrementAndGet();
         var1 = OROIHROHIRIOOOCCICOOOICHRCOCHI(var0);
      } finally {
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCOHIHHOHRHIHICRCORRORRORCIOHO.decrementAndGet();
      }

      return var1;
   }

   private static Frozen OROIHROHIRIOOOCCICOOOICHRCOCHI(Minecraft var0) {
      try {
         PackRepository var1 = new PackRepository(new RepositorySource[]{new ServerPacksSource(var0.directoryValidator())});
         TracingExecutor var2 = Util.backgroundExecutor();
         CloseableResourceManager var3 = (CloseableResourceManager)new PackConfig(var1, WorldDataConfiguration.DEFAULT, false, true)
            .createResourceManager()
            .getSecond();
         LayeredRegistryAccess var4 = RegistryLayer.createRegistryAccess();
         List var5 = TagLoader.loadTagsForExistingRegistries(var3, var4.getLayer(RegistryLayer.STATIC));
         Frozen var6 = var4.getAccessForLoading(RegistryLayer.WORLDGEN);
         List var7 = TagLoader.buildUpdatedLookups(var6, var5);
         CompletableFuture var8 = RegistryDataLoader.load(var3, var7, RegistryDataLoader.WORLDGEN_REGISTRIES, var2)
            .thenComposeAsync(
               var4x -> {
                  List var5x = Stream.concat(var7.stream(), var4x.listRegistries()).toList();
                  return RegistryDataLoader.load(var3, var5x, RegistryDataLoader.DIMENSION_REGISTRIES, var2)
                     .thenApplyAsync(var2xx -> var4.replaceFrom(RegistryLayer.WORLDGEN, new Frozen[]{var4x, var2xx}));
               }
            );
         var0.managedBlock(var8::isDone);
         return ((LayeredRegistryAccess)var8.get()).compositeAccess();
      } catch (Throwable var9) {
         throw var9;
      }
   }
}
