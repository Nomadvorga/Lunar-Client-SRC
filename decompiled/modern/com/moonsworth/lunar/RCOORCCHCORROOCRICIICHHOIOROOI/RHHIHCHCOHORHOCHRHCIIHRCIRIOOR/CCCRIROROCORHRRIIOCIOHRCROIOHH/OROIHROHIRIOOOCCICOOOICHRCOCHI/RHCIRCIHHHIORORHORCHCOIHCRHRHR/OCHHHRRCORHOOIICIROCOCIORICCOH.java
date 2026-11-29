package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.google.common.collect.Lists;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.HORHHICRICRIRORRRICCCOOHOHHIHI;
import com.moonsworth.lunar.client.util.ICRCIICHCHRORCHIHHCRCCICRIIOII;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Supplier;
import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.MultiLineTextWidget;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.packs.PackSelectionScreen;
import net.minecraft.client.gui.screens.packs.TransferableSelectionList_v1_21_9;
import net.minecraft.client.gui.screens.packs.TransferableSelectionList_v1_21_9.PackEntry;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.ComponentUtils;
import net.minecraft.network.chat.Style;
import net.minecraft.server.packs.repository.PackCompatibility;
import org.spongepowered.asm.mixin.Unique;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 33
)
public class OCHHHRRCORHOOIICIROCOCIORICCOH extends PackEntry {
   private final List<PackEntry> HHCIOCRRIRCCRCOROCRORRCHCIIHCR;
   private com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR HCOICOOICOHORCCOICROOHIOIHCHHH;
   private int CICOIRHRHRCOHOOCCICOIIHRRCCOOH;
   private int CCIHIRORCRRRCHOHCCIHIROHHHICOI;

   public static OCHHHRRCORHOOIICIROCOCIORICCOH RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      Minecraft var0,
      TransferableSelectionList_v1_21_9 var1,
      Screen var2,
      File var3,
      File var4,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var5,
      Supplier<List<PackEntry>> var6,
      Map<File, OCHHHRRCORHOOIICIROCOCIORICCOH> var7
   ) {
      return new OCHHHRRCORHOOIICIROCOCIORICCOH(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   private OCHHHRRCORHOOIICIROCOCIORICCOH(
      Minecraft var1,
      TransferableSelectionList_v1_21_9 var2,
      Screen var3,
      File var4,
      File var5,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var6,
      Supplier<List<PackEntry>> var7,
      Map<File, OCHHHRRCORHOOIICIROCOCIORICCOH> var8
   ) {
      Objects.requireNonNull(var2);
      super(var2, var1, var2, new CIHOHRHCCIIHROIICOIICCHCHRHHOH(var4));
      this.HHCIOCRRIRCCRCOROCRORRCHCIIHCR = Lists.newArrayList();
      this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   private void OROIHROHIRIOOOCCICOOOICHRCOCHI(
      Minecraft var1,
      TransferableSelectionList_v1_21_9 var2,
      Screen var3,
      File var4,
      File var5,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var6,
      Supplier<List<PackEntry>> var7,
      Map<File, OCHHHRRCORHOOIICIROCOCIORICCOH> var8
   ) {
      ((CIHOHRHCCIIHROIICOIICCHCHRHHOH)this.pack).RHCIRCIHHHIORORHORCHCOIHCRHRHR(this);
      this.HCOICOOICOHORCCOICROOHIOIHCHHH = var6;
      var8.put(var4, this);
      this.HHCIOCRRIRCCRCOROCRORRCHCIIHCR.add(RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var2, var5.getName(), var7));
      String[] var9 = var4.list(ICRCIICHCHRORCHIHHCRCCICRIIOII.ROOHCHCCOOICIIOROOHRHROCOOIHOR());
      if (var9 != null) {
         for (String var13 : var9) {
            File var14 = new File(var4, var13);
            this.HHCIOCRRIRCCRCOROCRORRCHCIIHCR
               .add(RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var2, var3, var14, var4, null, () -> this.HHCIOCRRIRCCRCOROCRORRCHCIIHCR, var8));
         }
      }
   }

   public void OIRIROHOIHIOHIHRHHOICOIORHRRCI() {
      this.CCIHIRORCRRRCHOHCCIHIROHHHICOI = OROIHROHIRIOOOCCICOOOICHRCOCHI(this);
      this.CICOIRHRHRCOHOOCCICOIIHRRCCOOH = ORHIICHHOORORCHROCCICIIICCRHHI(this);

      for (PackEntry var2 : this.HHCIOCRRIRCCRCOROCRORRCHCIIHCR) {
         if (var2 instanceof OCHHHRRCORHOOIICIROCOCIORICCOH) {
            ((OCHHHRRCORHOOIICIROCOCIORICCOH)var2).OIRIROHOIHIOHIHRHHOICOIORHRRCI();
         }
      }

      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var3 = (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)this;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
         var3.bridge$setNameWidget$v1_21_11(new StringWidget(this.pack.getTitle(), this.minecraft.font));
         var3.bridge$setDescriptionWidget$v1_21_11(
            new MultiLineTextWidget(
               ComponentUtils.mergeStyles$v1_21_11(this.pack.getExtendedDescription(), Style.EMPTY.withColor$v1_17_0(-8355712)), this.minecraft.font
            )
         );
         this.descriptionWidget$v1_21_11.setMaxRows$v1_19_4(2);
      } else {
         var3.bridge$setNameDisplayCache$v1_21_9(
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.bridge$cacheName$v1_21_9(
               this.minecraft, this.pack.getTitle()
            )
         );
         var3.bridge$setDescriptionDisplayCache$v1_21_9(
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.bridge$cacheDescription$v1_21_9(
               this.minecraft, this.pack.getExtendedDescription()
            )
         );
      }
   }

   public boolean OIOOHORIOHOCIIRHCROCRHCRICHRRR() {
      return true;
   }

   private static int OROIHROHIRIOOOCCICOOOICHRCOCHI(OCHHHRRCORHOOIICIROCOCIORICCOH var0) {
      int var1 = 0;

      for (PackEntry var3 : var0.HHCIOCRRIRCCRCOROCRORRCHCIIHCR) {
         if (var3 instanceof OCHHHRRCORHOOIICIROCOCIORICCOH) {
            var1 += 1 + OROIHROHIRIOOOCCICOOOICHRCOCHI((OCHHHRRCORHOOIICIROCOCIORICCOH)var3);
         }
      }

      return var1;
   }

   private static int ORHIICHHOORORCHROCCICIIICCRHHI(OCHHHRRCORHOOIICIROCOCIORICCOH var0) {
      int var1 = 0;

      for (PackEntry var3 : var0.HHCIOCRRIRCCRCOROCRORRCHCIIHCR) {
         if (var3 instanceof OCHHHRRCORHOOIICIROCOCIORICCOH) {
            var1 += ORHIICHHOORORCHROCCICIIICCRHHI((OCHHHRRCORHOOIICIROCOCIORICCOH)var3);
         } else if (!(var3 instanceof RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)) {
            var1++;
         }
      }

      return var1;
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
         this.open();
      }

      return false;
   }

   public void open() {
      PackSelectionScreen var1 = this.parent.screen;
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1.availablePackList$v1_21_9;
      var2.bridge$clearEntries();

      for (PackEntry var4 : this.HHCIOCRRIRCCRCOROCRORRCHCIIHCR) {
         boolean var5 = var4.pack.getCompatibility() == PackCompatibility.COMPATIBLE;
         if (var5
            || (Boolean)com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
               .OIOCROCICCICIHRCCOOOIRICRHHCRO()
               .ROOCCIOHHIRCRHHRHIHOHICORRHCRC()
               .CHCHOIHOIHIOICCOHIROHOIRIOHORI()
               .get()) {
            var2.bridge$addEntry(var4);
         }
      }

      ((HORHHICRICRIRORRRICCCOOHOHHIHI)var1).bridge$handlePackSwapList();
      var1.keyReleased$v1_21_9(new KeyEvent(0, 0, 0));
   }

   @Generated
   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR ROCCICRHHHRIRRROROIIHCOCOOIRRH() {
      return this.HCOICOOICOHORCCOICROOHIOIHCHHH;
   }

   @Generated
   public int CCHIHICCOCIHOHROHIIIRCOHHIRICR() {
      return this.CICOIRHRHRCOHOOCCICOIIHRRCCOOH;
   }

   @Generated
   public int IORRHCOCOCCOCOORCHIOIRCROHOORI() {
      return this.CCIHIRORCRRRCHOHCCIHIROHHHICOI;
   }

   @Generated
   public List<PackEntry> CROCIRCHHRIIIOHHRCHCCRCHCIRHHI() {
      return this.HHCIOCRRIRCCRCOROCRORRCHCIIHCR;
   }

   @Generated
   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1
   ) {
      this.HCOICOOICOHORCCOICROOHIOIHCHHH = var1;
   }
}
