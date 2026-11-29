package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.lunarclient.common.v1.UuidAndUsername;
import com.lunarclient.websocket.hostedworld.v1.Joinability;
import com.lunarclient.websocket.hostedworld.v1.JoinHostedWorldRequest.Source;
import com.lunarclient.websocket.hostedworld.v1.ListHostedWorldsResponse.HostedWorld;
import com.mojang.blaze3d.vertex.PoseStack;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import com.moonsworth.lunar.client.util.HCICOOROOIHHHHOCICIHRORRHCIRHC;
import com.moonsworth.lunar.client.util.HOHIHIIOOCICCHCHRCOIRRHIHICOHO;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import lombok.Generated;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.gui.screens.multiplayer.ServerSelectionList.Entry;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Util;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Unique;

public class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends Entry implements AutoCloseable {
   private final JoinMultiplayerScreen HCCRHCICORIROOHCRHICRIOIIRCRRI;
   private final HostedWorld IHHIOOOCCRRCCRRRHCHOIIOHCOHOIR;
   public long RIRRHHORHHOCHIRRRROHCCOCRRRHHR;

   public RHCIRCIHHHIORORHORCHCOIHCRHRHR(JoinMultiplayerScreen var1, HostedWorld var2) {
      this.HCCRHCICORIROOHCRHICRIOIIRCRRI = var1;
      this.IHHIOOOCCRRCCRRRHCHOIIOHCOHOIR = var2;
   }

   @Override
   public void close() {
   }

   public Component getNarration() {
      return null;
   }

   public void updateNarration(@NotNull NarrationElementOutput var1) {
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
      double var6 = var1 - (double)this.list.getRowLeft();
      if (var6 <= 32.0 && var6 < 26.0 && var6 > 10.0 && this.HIRIRHRICROIICOHHROHOIOCCHRIIO()) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
            this.HCCRHCICORIROOHCRHICRIOIIRCRRI.serverSelectionList.setSelected(this);
            ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.HCCRHCICORIROOHCRHICRIOIIRCRRI)
               .bridge$onSelectedChange();
         } else {
            this.HCCRHCICORIROOHCRHICRIOIIRCRRI.setSelected$v1_16_1(this);
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
            this.join$v1_21_9();
         } else {
            this.HCCRHCICORIROOHCRHICRIOIIRCRRI.joinSelectedServer$v1_16_1();
         }

         return true;
      } else {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
            this.HCCRHCICORIROOHCRHICRIOIIRCRRI.serverSelectionList.setSelected(this);
            ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.HCCRHCICORIROOHCRHICRIOIIRCRRI)
               .bridge$onSelectedChange();
         } else {
            this.HCCRHCICORIROOHCRHICRIOIIRCRRI.setSelected$v1_16_1(this);
         }

         if (Util.getMillis() - this.RIRRHHORHHOCHIRRRROHCCOCRRRHHR < 250L && this.HIRIRHRICROIICOHHROHOIOCCHRIIO()) {
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
               this.join$v1_21_9();
            } else {
               this.HCCRHCICORIROOHCRHICRIOIIRCRRI.joinSelectedServer$v1_16_1();
            }
         }

         this.RIRRHHORHHOCHIRRRROHCCOCRRRHHR = Util.getMillis();
         return true;
      }
   }

   public boolean HIRIRHRICROIICOHHROHOIOCCHRIIO() {
      return this.IHHIOOOCCRRCCRRRHCHOIIOHCOHOIR.getJoinability() == Joinability.JOINABILITY_ALLOWED;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 16
   )
   public void render$v1_16_1(@NotNull PoseStack var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, boolean var9, float var10) {
      com.moonsworth.lunar.client.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         this.IHHIOOOCCRRCCRRRHCHOIIOHCOHOIR,
         OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
            .OROIHROHIRIOOOCCICOOOICHRCOCHI((CCCRIROROCORHRRIIOCIOHRCROIOHH)var1)
            .CHOOORROCOIIRRHCOHHHIIIRCIORCI()
            .OHROIIIOCIRHIHCIOOICCHHCROCIII(),
         var4,
         var3,
         var5,
         var6,
         var7,
         var8,
         var9
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 32
   )
   public void render$v1_20_0(GuiGraphics var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, boolean var9, float var10) {
      CIORRIHHOHCOOOHRIIRORCORIIOIRH var11 = (CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1;
      Object var12;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         var12 = new CIHOHRHCCIIHROIICOIICCHCHRHHOH(var11);
      } else {
         var12 = OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var11)
            .OROIHROHIRIOOOCCICOOOICHRCOCHI(var11.bridge$getPoseStack())
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var11.bridge$getBufferSource())
            .CHOOORROCOIIRRHCOHHHIIIRCIORCI()
            .OHROIIIOCIRHIHCIOOICCHHCROCIII();
      }

      com.moonsworth.lunar.client.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         this.IHHIOOOCCRRCCRRRHCHOIIOHCOHOIR,
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)var12,
         var4,
         var3,
         var5,
         var6,
         var7,
         var8,
         var9
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 35
   )
   public void renderContent$v1_21_9(GuiGraphics var1, int var2, int var3, boolean var4, float var5) {
      CIORRIHHOHCOOOHRIIRORCORIIOIRH var6 = (CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1;
      com.moonsworth.lunar.client.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         this.IHHIOOOCCRRCCRRRHCHOIIOHCOHOIR,
         new CIHOHRHCCIIHROIICOIICCHCHRHHOH(var6),
         this.getContentX$v1_21_9(),
         this.getContentY$v1_21_9(),
         this.getContentWidth$v1_21_9(),
         this.getContentHeight$v1_21_9(),
         var2,
         var3,
         var4
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   public void extractContent$v26_1(GuiGraphicsExtractor var1, int var2, int var3, boolean var4, float var5) {
      CIORRIHHOHCOOOHRIIRORCORIIOIRH var6 = (CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1;
      com.moonsworth.lunar.client.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         this.IHHIOOOCCRRCCRRRHCHOIIOHCOHOIR,
         new CIHOHRHCCIIHROIICOIICCHCHRHHOH(var6),
         this.getContentX$v1_21_9(),
         this.getContentY$v1_21_9(),
         this.getContentWidth$v1_21_9(),
         this.getContentHeight$v1_21_9(),
         var2,
         var3,
         var4
      );
   }

   public boolean matches$v1_21_9(Entry var1) {
      return false;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   public void join$v1_21_9() {
      UuidAndUsername var1 = this.IHHIOOOCCRRCCRRRHCHOIIOHCOHOIR.getHost();
      HOHIHIIOOCICCHCHRCOIRRHIHICOHO.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         new com.moonsworth.lunar.client.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
            HCICOOROOIHHHHOCICIHRORRHCIRHC.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1.getUuid()), var1.getUsername()
         ),
         Source.SOURCE_MULTIPLAYER_SERVER
      );
   }

   @Generated
   public HostedWorld HCCHOHHCORIHCIIIOCRORIOORHROIR() {
      return this.IHHIOOOCCRRCCRRRHCHOIIOHCOHOIR;
   }
}
