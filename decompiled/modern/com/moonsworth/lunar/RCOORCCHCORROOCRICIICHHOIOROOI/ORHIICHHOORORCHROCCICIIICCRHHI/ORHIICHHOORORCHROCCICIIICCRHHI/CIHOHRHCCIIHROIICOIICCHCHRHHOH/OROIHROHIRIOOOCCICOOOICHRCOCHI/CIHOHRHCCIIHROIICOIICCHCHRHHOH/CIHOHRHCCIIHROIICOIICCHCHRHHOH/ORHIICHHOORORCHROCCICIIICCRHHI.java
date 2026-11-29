package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.lunarclient.websocket.analytics.v1.RecordPinnedServerInteractionRequest.InteractionType;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.gui.screens.multiplayer.ServerSelectionList;
import net.minecraft.client.gui.screens.multiplayer.ServerSelectionList.Entry;
import net.minecraft.client.gui.screens.multiplayer.ServerSelectionList.NetworkServerEntry;
import net.minecraft.client.gui.screens.multiplayer.ServerSelectionList.OnlineServerEntry;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.server.LanServer;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ServerSelectionList.class})
public abstract class ORHIICHHOORORCHROCCICIIICCRHHI
   implements com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Unique
   private static final int MAX_ACTIVE_PINGER_THREADS = 30;
   @Mutable
   @Final
   @Shadow
   public static ThreadPoolExecutor THREAD_POOL;
   @Final
   @Shadow
   public JoinMultiplayerScreen screen;
   @Final
   @Shadow
   public List<OnlineServerEntry> onlineServers;
   @Unique
   private boolean lunar$hasInitializedCustomThreadPool = false;
   @Unique
   private final List<com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR> lunar$hostedWorldServerEntries = new ArrayList<>();
   @Unique
   @Nullable
   private ServerData lunar$draggingServer;

   @Inject(
      method = {"updateNetworkServers"},
      at = {@At("HEAD")}
   )
   private void lunar$onUpdateServers(List<LanServer> var1, CallbackInfo var2) {
      this.lunar$hostedWorldServerEntries.clear();
      OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .HHIHOCRCRICRHROIRORRCORROCICHC()
         .OIOHRCCCOCHOHRIHROCCRHIOHOCIIC()
         .forEach(
            var1x -> this.lunar$hostedWorldServerEntries
                  .add(
                     new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                        this.screen, var1x
                     )
                  )
         );
   }

   @WrapOperation(
      method = {"updateNetworkServers"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/List;add(Ljava/lang/Object;)Z"
      )}
   )
   private <E> boolean lunar$excludeSelfLAN(List var1, E var2, Operation<Boolean> var3) {
      if (var2 instanceof NetworkServerEntry var4
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().HHIHOCRCRICRHROIRORRCORROCICHC().IIIRICICIHOROCIHRHRIRCICIROCRC()
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 32
         && var4.getServerData$v1_16_1()
            .address
            .endsWith(
               ":"
                  + OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                     .HHIHOCRCRICRHROIRORRCORROCICHC()
                     .ICROROHCOOCIRHIRRHIRHHCROIIHHH()
                     .HIHCCIHHOCOHOHRIOCHHOCIRCOROIR()
                     .getPort()
            )) {
         return false;
      }

      return (Boolean)var3.call(new Object[]{var1, var2});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 16
   )
   @Redirect(
      method = {"updateNetworkServers"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/gui/screens/multiplayer/ServerSelectionList;networkServers:Ljava/util/List;",
         slice = "refreshEntries",
         ordinal = 0
      )}
   )
   private List lunar$excludeSelfLAN(ServerSelectionList var1, List<LanServer> var2) {
      return var2;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @Inject(
      method = {"refreshEntries"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/multiplayer/ServerSelectionList;addEntry(Lnet/minecraft/client/gui/components/AbstractSelectionList$Entry;)I"
      )}
   )
   private void lunar$addHostedWorldsEntries(CallbackInfo var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this;
         var2.bridge$addEntry(
            new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI()
         );
         this.lunar$hostedWorldServerEntries.forEach(var2::bridge$addEntry);
      } else {
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 = (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this;
         var3.bridge$addEntry(
            new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI()
         );
         this.lunar$hostedWorldServerEntries.forEach(var3::bridge$addEntry);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @Inject(
      method = {"refreshEntries"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/List;add(Ljava/lang/Object;)Z",
         shift = Shift.AFTER
      )}
   )
   private void lunar$addHostedWorldsEntries$v1_21_9(CallbackInfo var1, @Local List<Entry> var2) {
      var2.add(
         new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI()
      );
      var2.addAll(this.lunar$hostedWorldServerEntries);
   }

   @Inject(
      method = {"refreshEntries"},
      at = {@At("HEAD")}
   )
   private void lunar$resetThreadPool(CallbackInfo var1) {
      int var2 = Math.min(30, this.onlineServers.size());
      if (!this.lunar$hasInitializedCustomThreadPool) {
         this.lunar$hasInitializedCustomThreadPool = true;
         this.lunar$resetCustomThreadPool(var2);
      } else if (THREAD_POOL.getActiveCount() == var2) {
         this.lunar$resetCustomThreadPool(var2);
      }
   }

   @Unique
   private void lunar$resetCustomThreadPool(int var1) {
      THREAD_POOL.shutdownNow();
      THREAD_POOL = new ScheduledThreadPoolExecutor(var1, new ThreadFactoryBuilder().setNameFormat("Server Pinger #%d").setDaemon(true).build());
      THREAD_POOL.setKeepAliveTime(3L, TimeUnit.SECONDS);
      THREAD_POOL.allowCoreThreadTimeOut(true);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @Inject(
      method = {"setSelected(Lnet/minecraft/client/gui/screens/multiplayer/ServerSelectionList$Entry;)V"},
      at = {@At("TAIL")}
   )
   private void lunar$selectServer(Entry var1, CallbackInfo var2) {
      if (var1 instanceof OnlineServerEntry var3) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI var4 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI)var3.getServerData();
         if (var4.bridge$isPinned()) {
            OHOIRHHIIHOICOHCOCICHIOHICCCOH.RIIHOHIICRRORCOOOCIORHIHIHICOO()
               .ifPresent(var1x -> var1x.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var4, InteractionType.INTERACTION_TYPE_HOVER));
         }
      }
   }

   @Nullable
   @Override
   public ServerData lunar$getDraggingServer() {
      return this.lunar$draggingServer;
   }

   @Override
   public void lunar$setDraggingServer(@Nullable ServerData var1) {
      this.lunar$draggingServer = var1;
   }
}
