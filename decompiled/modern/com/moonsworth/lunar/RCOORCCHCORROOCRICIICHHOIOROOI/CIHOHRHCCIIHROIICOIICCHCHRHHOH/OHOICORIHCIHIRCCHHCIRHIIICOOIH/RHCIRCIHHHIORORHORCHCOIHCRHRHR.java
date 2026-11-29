package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OHOICORIHCIHIRCCHHCIRHIIICOOIH;

import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent_v1_19_pre;
import net.minecraft.network.chat.numbers.NumberFormat;
import net.minecraft.network.chat.numbers.StyledFormat;
import net.minecraft.world.scores.Objective;
import net.minecraft.world.scores.PlayerScoreEntry;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 20
)
@Mixin({PlayerScoreEntry.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Mutable
   @Final
   @Shadow
   public int value;

   @Shadow
   public abstract Component ownerName();

   @Shadow
   public abstract MutableComponent_v1_19_pre formatValue(NumberFormat var1);

   @Shadow
   public abstract String owner();

   public String bridge$getPlayerName() {
      return this.owner();
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getPlayerComponentBridge() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.ownerName();
   }

   public com.moonsworth.lunar.lib.adventure.text.Component bridge$getPlayerComponent() {
      return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asAdventure(
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.ownerName()
      );
   }

   public com.moonsworth.lunar.lib.adventure.text.Component bridge$getScoreComponent(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI.OROIHROHIRIOOOCCICOOOICHRCOCHI var1
   ) {
      NumberFormat var2 = ((Objective)var1).numberFormatOrDefault$v1_20_3(StyledFormat.SIDEBAR_DEFAULT);
      return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asAdventure(
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.formatValue(
            var2
         )
      );
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getScoreComponentBridge(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI.OROIHROHIRIOOOCCICOOOICHRCOCHI var1
   ) {
      NumberFormat var2 = ((Objective)var1).numberFormatOrDefault$v1_20_3(StyledFormat.SIDEBAR_DEFAULT);
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.formatValue(
         var2
      );
   }

   public int bridge$getScorePoints() {
      return this.value;
   }

   public void bridge$setScorePoints(int var1) {
      this.value = var1;
   }
}
