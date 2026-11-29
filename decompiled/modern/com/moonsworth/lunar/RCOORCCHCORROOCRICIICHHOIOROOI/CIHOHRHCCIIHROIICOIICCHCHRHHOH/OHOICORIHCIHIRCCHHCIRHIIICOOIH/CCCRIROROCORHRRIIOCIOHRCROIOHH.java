package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OHOICORIHCIHIRCCHHCIRHIIICOOIH;

import com.google.common.collect.Lists;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.Hud;
import net.minecraft.world.scores.DisplaySlot;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.PlayerScoreEntry;
import net.minecraft.world.scores.PlayerScores;
import net.minecraft.world.scores.PlayerTeam;
import net.minecraft.world.scores.ReadOnlyScoreInfo;
import net.minecraft.world.scores.Score;
import net.minecraft.world.scores.ScoreHolder;
import net.minecraft.world.scores.Scoreboard;
import net.minecraft.world.scores.TeamColor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({Scoreboard.class})
public abstract class CCCRIROROCORHRRIIOCIOHRCROIOHH
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   @Shadow
   public abstract PlayerTeam getPlayersTeam(String var1);

   @Shadow
   public abstract Objective getDisplayObjective$v1_16_1(int var1);

   @Shadow
   public abstract Collection<Score> getPlayerScores$v1_16_1(Objective var1);

   @Shadow
   public abstract Score getOrCreatePlayerScore$v1_16_1(String var1, Objective var2);

   @Shadow
   public abstract Map<Objective, Score> getPlayerScores$v1_16_1(String var1);

   @Shadow
   public abstract Objective getDisplayObjective$v1_20_2(DisplaySlot var1);

   @Shadow
   public abstract Collection<PlayerScoreEntry> listPlayerScores$v1_20_3(Objective var1);

   @Shadow
   public abstract PlayerScores getOrCreatePlayerInfo$v1_20_3(String var1);

   @Shadow
   public abstract ReadOnlyScoreInfo getPlayerScoreInfo$v1_20_3(ScoreHolder var1, Objective var2);

   @Shadow
   public abstract PlayerTeam getPlayerTeam(String var1);

   @Shadow
   public abstract PlayerTeam addPlayerTeam(String var1);

   @Shadow
   public abstract void removePlayerTeam(PlayerTeam var1);

   @Shadow
   public abstract boolean addPlayerToTeam(String var1, PlayerTeam var2);

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI.ORHIICHHOORORCHROCCICIIICCRHHI bridge$getPlayersTeam(String var1) {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI.ORHIICHHOORORCHROCCICIIICCRHHI)this.getPlayersTeam(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   public void bridge$addPlayerToTeam(
      String var1, String var2, com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CIHOHRHCCIIHROIICOIICCHCHRHHOH var3
   ) {
      PlayerTeam var4 = this.getPlayerTeam(var2);
      if (var4 == null) {
         var4 = this.addPlayerTeam(var2);
      }

      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
         var4.setColor$v26_2(Optional.of(TeamColor.valueOf(var3.name())));
      } else {
         var4.setColor$v1_16_1(ChatFormatting.valueOf(var3.name()));
      }

      this.addPlayerToTeam(var1, var4);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   public void bridge$removeTeam(String var1) {
      PlayerTeam var2 = this.getPlayerTeam(var1);
      if (var2 != null) {
         this.removePlayerTeam(var2);
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$getObjectiveInDisplaySlot(
      int var1
   ) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19
         ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.getDisplayObjective$v1_20_2(
            (DisplaySlot)DisplaySlot.BY_ID.apply(var1)
         )
         : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.getDisplayObjective$v1_16_1(
            var1
         );
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getValueFromObjective(
      String var1, com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI.OROIHROHIRIOOOCCICOOOICHRCOCHI var2
   ) {
      Objective var3 = (Objective)var2;
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 20
         ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.getOrCreatePlayerInfo$v1_20_3(
               var1
            )
            .getOrCreate((Objective)var2, var0 -> {
            })
         : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.getOrCreatePlayerScore$v1_16_1(
            var1, var3
         );
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getExistingScore(
      String var1, com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI.OROIHROHIRIOOOCCICOOOICHRCOCHI var2
   ) {
      Objective var3 = (Objective)var2;
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 20
         ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.getPlayerScoreInfo$v1_20_3(
            ScoreHolder.forNameOnly(var1), var3
         )
         : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.getPlayerScores$v1_16_1(var1)
            .get(var3);
   }

   public Collection<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR> bridge$getSortedScores(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI.OROIHROHIRIOOOCCICOOOICHRCOCHI var1
   ) {
      Objective var2 = (Objective)var1;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
         return Lists.reverse(
            this.listPlayerScores$v1_20_3(var2)
               .stream()
               .filter(var0 -> !var0.isHidden())
               .sorted(Hud.SCORE_DISPLAY_ORDER)
               .limit(15L)
               .collect(Collectors.toList())
         );
      } else {
         return (Collection<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR>)(OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION
               >= 20
            ? Lists.reverse(
               this.listPlayerScores$v1_20_3(var2)
                  .stream()
                  .filter(var0 -> !var0.isHidden())
                  .sorted(Gui.SCORE_DISPLAY_ORDER$v1_20_3)
                  .limit(15L)
                  .collect(Collectors.toList())
            )
            : this.getPlayerScores$v1_16_1(var2));
      }
   }

   @Inject(
      method = {"removePlayerTeam"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void impl$removeTeam(PlayerTeam var1, CallbackInfo var2) {
      if (var1 == null) {
         var2.cancel();
      }
   }

   @Inject(
      method = {"removeObjective"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void impl$removeObjective(Objective var1, CallbackInfo var2) {
      if (var1 == null) {
         var2.cancel();
      }
   }
}
