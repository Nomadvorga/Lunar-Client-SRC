package com.moonsworth.lunar.bridge.v1_21_1;

import com.mojang.authlib.GameProfile;
import java.time.Duration;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.CommonListenerCookie;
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
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.level.WorldDataConfiguration;

public class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends ClientPacketListener {
   private static CompletableFuture<Frozen> OHCIIIHIRHHRROIIOHHIHHROCCRIRH;

   public RHCIRCIHHHIORORHORCHCOIHCRHRHR(Minecraft var1) {
      super(
         var1,
         new Connection(PacketFlow.CLIENTBOUND),
         new CommonListenerCookie(
            new GameProfile(UUID.randomUUID(), var1.user.getName()),
            var1.getTelemetryManager().createWorldSessionManager(false, Duration.ofSeconds(0L), null),
            HOHRCICIRCOOOCHRHCRHOHOROCCCRI(),
            FeatureFlagSet.of(),
            "lunar-ui",
            null,
            null,
            Map.of(),
            null,
            false,
            Map.of(),
            ServerLinks.EMPTY
         )
      );
      this.playerInfoMap.put(this.getLocalGameProfile().getId(), new OROIHROHIRIOOOCCICOOOICHRCOCHI(this.getLocalGameProfile()));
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

   public static Frozen HOHRCICIRCOOOCHRHCRHOHOROCCCRI() {
      return OHCIIIHIRHHRROIIOHHIHHROCCRIRH.join();
   }

   private static Frozen COIIHHRCCCICHHCORIORHOICIHCRIH() {
      PackRepository var0 = new PackRepository(new RepositorySource[]{new ServerPacksSource(Minecraft.getInstance().directoryValidator())});
      CloseableResourceManager var1 = (CloseableResourceManager)new PackConfig(var0, WorldDataConfiguration.DEFAULT, false, true)
         .createResourceManager()
         .getSecond();
      LayeredRegistryAccess var2 = RegistryLayer.createRegistryAccess();
      Frozen var3 = var2.getAccessForLoading(RegistryLayer.WORLDGEN);
      Frozen var4 = RegistryDataLoader.load(var1, var3, RegistryDataLoader.WORLDGEN_REGISTRIES);
      LayeredRegistryAccess var5 = var2.replaceFrom(RegistryLayer.WORLDGEN, new Frozen[]{var4});
      return var5.compositeAccess();
   }
}
