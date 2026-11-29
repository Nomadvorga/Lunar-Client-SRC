package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.OCHHHRRCORHOOIICIROCOCIORICCOH;

import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import java.util.Map;
import net.minecraft.world.scores.DisplaySlot;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.PlayerScores;
import net.minecraft.world.scores.Score;
import net.minecraft.world.scores.Scoreboard;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({Scoreboard.class})
public interface RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 6,
      max = 18
   )
   @Mutable
   @Accessor("displayObjectives$v1_16_1")
   void bridge$setDisplayObjectives$v1_16_1(Objective[] var1);

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 19
   )
   @Mutable
   @Accessor("displayObjectives$v1_20_2")
   void bridge$setDisplayObjectives$v1_20_2(Map<DisplaySlot, Objective> var1);

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 6,
      max = 19
   )
   @Mutable
   @Accessor("playerScores$v1_16_1")
   void bridge$setPlayerScores$v1_16_1(Map<String, Map<Objective, Score>> var1);

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 20
   )
   @Mutable
   @Accessor("playerScores$v1_20_3")
   void bridge$setPlayerScores$v1_20_3(Map<String, PlayerScores> var1);
}
