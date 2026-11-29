package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH;

import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RCOORCCHCORROOCRICIICHHOIOROOI;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.nio.file.Path;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.stats.ServerStatsCounter;
import net.minecraft.stats.Stat;
import net.minecraft.stats.StatsCounter;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ServerStatsCounter.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR
   extends StatsCounter
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CRORHCOICCROICICCIOHROHOCIROOR.OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 34
   )
   @Final
   @Shadow
   public MinecraftServer server$v1_16_1;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @Unique
   private boolean lunar$isSingleplayer;

   @Redirect(
      method = {"setValue"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/stats/StatsCounter;setValue(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/stats/Stat;I)V"
      )}
   )
   private void lunar$dontUseLocalStatCounter(StatsCounter var1, Player var2, Stat<?> var3, int var4) {
      boolean var5 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35 ? this.lunar$isSingleplayer : this.server$v1_16_1.isSingleplayer();
      if (var5
         && var2 instanceof ServerPlayer var6
         && RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI(var6.gameProfile)
            .equals(OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getSession().bridge$getProfile().bridge$getName())) {
         this.bridge$recordStat((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CRORHCOICCROICICCIOHROHOCIROOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var3, var4);
      }

      this.stats.put(var3, var4);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @Inject(
      method = {"<init>(Lnet/minecraft/server/MinecraftServer;Ljava/nio/file/Path;)V"},
      at = {@At("TAIL")}
   )
   private void lunar$populateIsSingleplayer$v1_21_11(MinecraftServer var1, Path var2, CallbackInfo var3) {
      this.lunar$isSingleplayer = var1.isSingleplayer();
   }
}
