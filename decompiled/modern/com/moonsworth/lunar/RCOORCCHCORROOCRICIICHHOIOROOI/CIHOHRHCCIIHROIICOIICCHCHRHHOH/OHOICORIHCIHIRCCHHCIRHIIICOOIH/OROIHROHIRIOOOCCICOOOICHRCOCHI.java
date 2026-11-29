package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OHOICORIHCIHIRCCHHCIRHIIICOOIH;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent_v1_16_1;
import net.minecraft.network.chat.MutableComponent_v1_19_pre;
import net.minecraft.network.chat.Style;
import net.minecraft.world.scores.Score;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({Score.class})
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Shadow
   public abstract String getOwner$v1_16_1();

   @Shadow
   public abstract int getScore$v1_16_1();

   @Shadow
   public abstract void setScore$v1_16_1(int var1);

   @Shadow
   public abstract void value$v1_20_3(int var1);

   @Shadow
   public abstract int value$v1_20_3();

   @Shadow
   public abstract Component display$v1_20_3();

   public String bridge$getPlayerName() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 19
         ? this.getOwner$v1_16_1()
         : com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asLegacyString(
            this.bridge$getPlayerComponent()
         );
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getPlayerComponentBridge() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 20) {
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.display$v1_20_3();
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12
            ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)Component.literal$v1_19_pre(
               this.getOwner$v1_16_1()
            )
            : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIHCRCOOCCCCHHHOIHRICHRRIHCRHI()
               .HOHCICRCRCCOIHRHIRCRROIORCCHII(this.getOwner$v1_16_1());
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getScoreComponentBridge(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI.OROIHROHIRIOOOCCICOOOICHRCOCHI var1
   ) {
      Object var2;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12) {
         var2 = Component.literal$v1_19_pre(String.valueOf(this.bridge$getScorePoints()));
         if (var2 instanceof MutableComponent_v1_19_pre var3) {
            var3.setStyle(Style.EMPTY.withColor(ChatFormatting.RED));
         }
      } else {
         var2 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIHCRCOOCCCCHHHOIHRICHRRIHCRHI()
            .HOHCICRCRCCOIHRHIRCRROIORCCHII(String.valueOf(this.bridge$getScorePoints()));
         if (var2 instanceof MutableComponent_v1_16_1 var4) {
            var4.setStyle(Style.EMPTY.withColor(ChatFormatting.RED));
         }
      }

      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var2;
   }

   public com.moonsworth.lunar.lib.adventure.text.Component bridge$getPlayerComponent() {
      return (com.moonsworth.lunar.lib.adventure.text.Component)(OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 19
         ? com.moonsworth.lunar.lib.adventure.text.Component.text(this.getOwner$v1_16_1())
         : com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asAdventure(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.display$v1_20_3()
         ));
   }

   public int bridge$getScorePoints() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 19 ? this.getScore$v1_16_1() : this.value$v1_20_3();
   }

   public void bridge$setScorePoints(int var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 19) {
         this.setScore$v1_16_1(var1);
      } else {
         this.value$v1_20_3(var1);
      }
   }
}
