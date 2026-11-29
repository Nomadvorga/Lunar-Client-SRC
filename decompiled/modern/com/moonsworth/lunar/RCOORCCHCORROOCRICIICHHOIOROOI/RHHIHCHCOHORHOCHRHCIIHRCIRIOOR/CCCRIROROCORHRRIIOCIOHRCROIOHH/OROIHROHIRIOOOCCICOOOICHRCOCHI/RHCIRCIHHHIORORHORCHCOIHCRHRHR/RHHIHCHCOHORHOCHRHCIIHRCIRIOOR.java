package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.HORHHICRICRIRORRRICCCOOHOHHIHI;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.packs.PackSelectionScreen;
import net.minecraft.client.gui.screens.packs.TransferableSelectionList_v1_21_9;
import net.minecraft.client.gui.screens.packs.TransferableSelectionList_v1_21_9.PackEntry;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.server.packs.repository.PackCompatibility;
import org.spongepowered.asm.mixin.Unique;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 33
)
public class RHHIHCHCOHORHOCHRHCIIHRCIRIOOR extends PackEntry {
   private final String RRHCIIROOOCOCRRRHHRCOCCHOCIHIH;
   private final Supplier<List<PackEntry>> HICHCRORCOOOCCIRRIHCIIRROICICI;

   public static RHHIHCHCOHORHOCHRHCIIHRCIRIOOR RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      Minecraft var0, TransferableSelectionList_v1_21_9 var1, String var2, Supplier<List<PackEntry>> var3
   ) {
      return new RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var0, var1, var2, var3);
   }

   private RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(Minecraft var1, TransferableSelectionList_v1_21_9 var2, String var3, Supplier<List<PackEntry>> var4) {
      Objects.requireNonNull(var2);
      super(var2, var1, var2, new OROIHROHIRIOOOCCICOOOICHRCOCHI(var3));
      ((OROIHROHIRIOOOCCICOOOICHRCOCHI)this.pack).RHCIRCIHHHIORORHORCHCOIHCRHRHR(this);
      this.RRHCIIROOOCOCRRRHHRCOCCHOCIHIH = var3;
      this.HICHCRORCOOOCCIRRIHCIIRROICICI = var4;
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
      if (this.OIOOHORIOHOCIIRHCROCRHCRICHRRR() && var1 - (double)this.parent.getRowLeft() <= 32.0) {
         PackSelectionScreen var6 = this.parent.screen;
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var7 = (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var6.availablePackList$v1_21_9;
         var7.bridge$clearEntries();

         for (PackEntry var9 : this.HICHCRORCOOOCCIRRIHCIIRROICICI.get()) {
            boolean var10 = var9.pack.getCompatibility() == PackCompatibility.COMPATIBLE;
            if (var10
               || (Boolean)com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
                  .OIOCROCICCICIHRCCOOOIRICRHHCRO()
                  .ROOCCIOHHIRCRHHRHIHOHICORRHCRC()
                  .CHCHOIHOIHIOICCOHIROHOIRIOHORI()
                  .get()) {
               var7.bridge$addEntry(var9);
            }

            ((HORHHICRICRIRORRRICCCOOHOHHIHI)var6).bridge$handlePackSwapList();
            var6.keyReleased$v1_21_9(new KeyEvent(0, 0, 0));
         }
      }

      return false;
   }
}
