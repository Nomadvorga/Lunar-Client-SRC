package com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.IICORCHRCRCHRIRHCRRORIIRORCHCC;

import com.mojang.authlib.GameProfile;
import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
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
   private static CompletableFuture<Frozen> OHCIIIHIRHHRROIIOHHIHHROCCRIRH;

   public RHCIRCIHHHIORORHORCHCOIHCRHRHR(Minecraft var1) {
      super(
         var1,
         new Connection(PacketFlow.CLIENTBOUND),
         new CommonListenerCookie(
            new LevelLoadTracker(),
            new GameProfile(UUID.randomUUID(), var1.user.getName()),
            var1.getTelemetryManager().createWorldSessionManager(false, Duration.ofSeconds(0L), null),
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

   public static void CIRRIHOOHHROOCIOCOOIOOOORRCIRH() {
      if (OHCIIIHIRHHRROIIOHHIHHROCCRIRH == null) {
         OHCIIIHIRHHRROIIOHHIHHROCCRIRH = CompletableFuture.supplyAsync(() -> {
            Frozen var0;
            try {
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCOHIHHOHRHIHICRCORRORRORCIOHO.incrementAndGet();
               var0 = COIIHHRCCCICHHCORIORHOICIHCRIH();
            } finally {
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCOHIHHOHRHIHICRCORRORRORCIOHO.decrementAndGet();
            }

            return var0;
         });
      }
   }

   public static Frozen RHCIRCIHHHIORORHORCHCOIHCRHRHR(Minecraft var0) {
      return OHCIIIHIRHHRROIIOHHIHHROCCRIRH.join();
   }

   private static Frozen COIIHHRCCCICHHCORIORHOICIHCRIH() {
      try {
         Minecraft var0 = Minecraft.getInstance();
         PackRepository var1 = new PackRepository(new RepositorySource[]{new ServerPacksSource(var0.directoryValidator())});
         TracingExecutor var2 = Util.backgroundExecutor();
         CloseableResourceManager var3 = (CloseableResourceManager)new PackConfig(var1, WorldDataConfiguration.DEFAULT, false, true)
            .createResourceManager()
            .getSecond();
         LayeredRegistryAccess var4 = RegistryLayer.createRegistryAccess();
         List var5 = TagLoader.loadTagsForExistingRegistries(var3, var4.getLayer(RegistryLayer.STATIC));
         Frozen var6 = var4.getAccessForLoading(RegistryLayer.WORLDGEN);
         List var7 = TagLoader.buildUpdatedLookups(var6, var5);
         Frozen var8 = (Frozen)RegistryDataLoader.load(var3, var7, RegistryDataLoader.WORLDGEN_REGISTRIES, var2).get();
         LayeredRegistryAccess var9 = var4.replaceFrom(RegistryLayer.WORLDGEN, new Frozen[]{var8});
         return var9.compositeAccess();
      } catch (Throwable var10) {
         throw var10;
      }
   }
}
