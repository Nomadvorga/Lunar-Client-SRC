package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.HORHHICRICRIRORRRICCCOOHOHHIHI;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.List;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.packs.PackSelectionScreen;
import net.minecraft.client.gui.screens.packs.TransferableSelectionList_v1_16_1;
import net.minecraft.client.gui.screens.packs.TransferableSelectionList_v1_16_1.PackEntry;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.server.packs.repository.PackCompatibility;
import org.spongepowered.asm.mixin.Unique;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 32
)
public class RCOORCCHCORROOCRICIICHHOIOROOI extends PackEntry {
   private final String CCHCCOORCIICHIICIRRCCRHIOHRCIR;
   private final Supplier<List<PackEntry>> OHHICHOHICCHRHHIRHHCRCORHRRHHI;

   public static RCOORCCHCORROOCRICIICHHOIOROOI RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      Minecraft var0, TransferableSelectionList_v1_16_1 var1, Screen var2, String var3, Supplier<List<PackEntry>> var4
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 16) {
         return new RCOORCCHCORROOCRICIICHHOIOROOI(var0, var1, var3, var4);
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 7
            ? new RCOORCCHCORROOCRICIICHHOIOROOI(var0, var1, var2, var3, var4)
            : new RCOORCCHCORROOCRICIICHHOIOROOI(var0, var1, var2, var3, var4, false);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 6
   )
   private RCOORCCHCORROOCRICIICHHOIOROOI(
      Minecraft var1, TransferableSelectionList_v1_16_1 var2, Screen var3, String var4, Supplier<List<PackEntry>> var5, boolean var6
   ) {
      super(var1, var2, var3, new RHCIRCIHHHIORORHORCHCOIHCRHRHR(var4));
      ((RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.pack$v1_16_1).RHCIRCIHHHIORORHORCHCOIHCRHRHR(this);
      this.CCHCCOORCIICHIICIRRCCRHIOHRCIR = var4;
      this.OHHICHOHICCHRHHIRHHCRCORHRRHHI = var5;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 7,
      max = 15
   )
   private RCOORCCHCORROOCRICIICHHOIOROOI(Minecraft var1, TransferableSelectionList_v1_16_1 var2, Screen var3, String var4, Supplier<List<PackEntry>> var5) {
      super(var1, var2, var3, new OROIHROHIRIOOOCCICOOOICHRCOCHI(var4));
      ((OROIHROHIRIOOOCCICOOOICHRCOCHI)this.pack$v1_16_5).OROIHROHIRIOOOCCICOOOICHRCOCHI(this);
      this.CCHCCOORCIICHIICIRRCCRHIOHRCIR = var4;
      this.OHHICHOHICCHRHHIRHHCRCORHRRHHI = var5;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 16
   )
   private RCOORCCHCORROOCRICIICHHOIOROOI(Minecraft var1, TransferableSelectionList_v1_16_1 var2, String var3, Supplier<List<PackEntry>> var4) {
      super(var1, var2, new OROIHROHIRIOOOCCICOOOICHRCOCHI(var3));
      ((OROIHROHIRIOOOCCICOOOICHRCOCHI)this.pack$v1_16_5).OROIHROHIRIOOOCCICOOOICHRCOCHI(this);
      this.CCHCCOORCIICHIICIRRCCRHIOHRCIR = var3;
      this.OHHICHOHICCHRHHIRHHCRCORHRRHHI = var4;
   }

   public boolean OIOOHORIOHOCIIRHCROCRHCRICHRRR() {
      return true;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   public boolean mouseClicked$v1_16_1(double var1, double var3, int var5) {
      return this.lunar$mouseClicked(var1, var3, var5);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   public boolean mouseClicked$v1_21_9(MouseButtonEvent var1, boolean var2) {
      int var3 = var1.button();
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         var3 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHICOHORCOHOOOHRIIHIOIHHHCOHRO(
            var3
         );
      }

      return this.lunar$mouseClicked(var1.x(), var1.y(), var3);
   }

   @Unique
   public boolean lunar$mouseClicked(double var1, double var3, int var5) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 21 || this.OIOOHORIOHOCIIRHCROCRHCRICHRRR() && var1 - (double)this.parent.getRowLeft() <= 32.0) {
         PackSelectionScreen var6;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 16) {
            var6 = this.parent.screen$v1_19_4;
         } else {
            var6 = (PackSelectionScreen)this.screen$v1_16_1;
         }

         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var7 = (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var6.availablePackList$v1_16_1;
         var7.bridge$clearEntries();

         for (PackEntry var9 : this.OHHICHOHICCHRHHIRHHCRCORHRRHHI.get()) {
            boolean var10;
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 6) {
               var10 = var9.pack$v1_16_1.getCompatibility() == PackCompatibility.COMPATIBLE;
            } else {
               var10 = var9.pack$v1_16_5.getCompatibility() == PackCompatibility.COMPATIBLE;
            }

            if (var10
               || (Boolean)com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
                  .OIOCROCICCICIHRCCOOOIRICRHHCRO()
                  .ROOCCIOHHIRCRHHRHIHOHICORRHCRC()
                  .CHCHOIHOIHIOICCOHIROHOIRIOHORI()
                  .get()) {
               var7.bridge$addEntry(var9);
            }

            ((HORHHICRICRIRORRRICCCOOHOHHIHI)var6).bridge$handlePackSwapList();
            var6.keyReleased$v1_16_1(0, 0, 0);
         }
      }

      return false;
   }
}
