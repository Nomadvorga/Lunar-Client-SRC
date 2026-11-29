package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import it.unimi.dsi.fastutil.objects.Object2BooleanLinkedOpenHashMap;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.stats.Stat;
import net.minecraft.stats.StatsCounter;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({StatsCounter.class})
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CRORHCOICCROICICCIOHROHOCIROOR.OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Unique
   private static final int CONVERSION_CACHE_SIZE = 30;
   @Unique
   private static final Object2BooleanLinkedOpenHashMap<String> lunar$quickAcceptanceCache = new Object2BooleanLinkedOpenHashMap<String>(30, 0.25F) {
      protected void rehash(int var1) {
      }
   };
   @Unique
   private static final List<String> IGNORED_STATS = List.copyOf(new ArrayList<String>() {
      {
         this.add("minecraft.custom:minecraft.time_since_rest");
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
            this.add("minecraft.custom:minecraft.play_time");
         } else {
            this.add("minecraft.custom:minecraft.play_one_minute");
         }

         this.add("minecraft.custom:minecraft.time_since_death");
         this.add("minecraft.custom:minecraft.total_world_time");
         this.add("minecraft.custom:minecraft.time_since_rest");
      }
   });
   @Final
   @Shadow
   public Object2IntMap<Stat<?>> stats;

   @Shadow
   public abstract void increment(Player var1, Stat<?> var2, int var3);

   @Inject(
      method = {"setValue"},
      at = {@At("HEAD")}
   )
   private void lunar$getStats(Player var1, Stat<?> var2, int var3, CallbackInfo var4) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getCurrentServerData() != null) {
         this.bridge$recordStat((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CRORHCOICCROICICCIOHROHOCIROOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var2, var3);
      }
   }

   public void bridge$increment(
      ORHIICHHOORORCHROCCICIIICCRHHI var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CRORHCOICCROICICCIOHROHOCIROOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2,
      int var3
   ) {
      this.increment((Player)var1, (Stat<?>)var2, var3);
   }

   public void bridge$setValueFromPacket(
      ORHIICHHOORORCHROCCICIIICCRHHI var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CRORHCOICCROICICCIOHROHOCIROOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2,
      int var3
   ) {
      this.stats.put((Stat)var2, var3);
   }

   public void bridge$recordStat(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CRORHCOICCROICICCIOHROHOCIROOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1, int var2
   ) {
      Stat var3 = (Stat)var1;
      String var4 = var3.getName();
      if (!IGNORED_STATS.contains(var4)) {
         if (lunar$quickAcceptanceCache.containsKey(var4)) {
            if (lunar$quickAcceptanceCache.getAndMoveToFirst(var4)) {
               int var10 = this.stats.getInt(var3);
               OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                  .OIORRRRROOOOOIOHOHCRIICCRCHOCH()
                  .HHCOIIRRIHCRORHHOIOOCHHHCHCCRH("stat:" + var4, var2 - var10);
            }

            return;
         }

         int var5 = var4.indexOf(".");
         if (var5 == -1) {
            this.lunar$putQuickCache(var4, false);
            return;
         }

         String var6 = var4.substring(0, var5);
         if (!var6.equals("minecraft")) {
            this.lunar$putQuickCache(var4, false);
            return;
         }

         int var7 = var4.indexOf(":");
         if (var7 == -1) {
            this.lunar$putQuickCache(var4, false);
            return;
         }

         String var8 = var4.substring(var7 + 1, var4.lastIndexOf("."));
         if (!var8.equals("minecraft")) {
            this.lunar$putQuickCache(var4, false);
            return;
         }

         this.lunar$putQuickCache(var4, true);
         int var9 = this.stats.getInt(var3);
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIORRRRROOOOOIOHOHCRIICCRCHOCH()
            .HHCOIIRRIHCRORHHOIOOCHHHCHCCRH("stat:" + var4, var2 - var9);
      }
   }

   @Unique
   private void lunar$putQuickCache(String var1, boolean var2) {
      lunar$quickAcceptanceCache.putAndMoveToFirst(var1, var2);
      if (lunar$quickAcceptanceCache.size() >= 30) {
         lunar$quickAcceptanceCache.removeLastBoolean();
      }
   }
}
