package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.platform.MacosUtil;
import com.mojang.blaze3d.vertex.PoseStack;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.HCCOHCHROCCHIOOHCORCHCOORICRIO;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI;
import com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CRRCORCHIOCRROCCCHRORCOORCCRCI;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Optional;
import net.minecraft.client.Minecraft;
import net.minecraft.client.MouseHandler;
import net.minecraft.client.MouseHandler.LastClick;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.input.MouseButtonInfo;
import net.minecraft.util.Util;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Unique;

public class ORHIICHHOORORCHROCCICIIICCRHHI extends Screen implements HCCOHCHROCCHIOOHCORCHCOORICRIO {
   private final com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH HOCORCICCCOCORCHRRHIROOOIRRIHO;
   private boolean allowUserInput = false;

   public ORHIICHHOORORCHROCCICIIICCRHHI(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH var1
   ) {
      super(
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIHCRCOOCCCCHHHOIHRICHRRIHCRHI()
            .HOHCICRCRCCOIHRHIRCRROIORCCHII("ScreenInjector")
      );
      this.HOCORCICCCOCORCHRRHIROOOIRRIHO = var1;
   }

   public boolean shouldCloseOnEsc() {
      CRRCORCHIOCRROCCCHRORCOORCCRCI var1 = (CRRCORCHIOCRROCCCHRORCOORCCRCI)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(CRRCORCHIOCRROCCCHRORCOORCCRCI.class, () -> new CRRCORCHIOCRROCCCHRORCOORCCRCI(this.HOCORCICCCOCORCHRRHIROOOIRRIHO));
      return super.shouldCloseOnEsc() && (var1 == null || !var1.isCancelled()) && this.HOCORCICCCOCORCHRRHIROOOIRRIHO.shouldCloseOnEsc();
   }

   public void bridge$drawScreen(IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1, int var2, int var3, float var4) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         this.extractRenderStateWithTooltipAndSubtitles$v26_1(
            (GuiGraphicsExtractor)var1.OCIIRCIIRRIOCCHRHIICIIOROHCOCO().OIHOHRIOIHCCHHHRCHCHICOROORROI().orElseThrow(), var2, var3, var4
         );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         this.renderWithTooltipAndSubtitles$v1_21_9(
            (GuiGraphics)var1.OCIIRCIIRRIOCCHRHIICIIOROHCOCO().OIHOHRIOIHCCHHHRCHCHICOROORROI().orElseThrow(), var2, var3, var4
         );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         this.renderWithTooltip$v1_20_0((GuiGraphics)var1.OCIIRCIIRRIOCCHRHIICIIOROHCOCO().OIHOHRIOIHCCHHHRCHCHICOROORROI().orElseThrow(), var2, var3, var4);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 17) {
         super.renderWithTooltip$v1_20_0((GuiGraphics)var1.OCIIRCIIRRIOCCHRHIICIIOROHCOCO().OIHOHRIOIHCCHHHRCHCHICOROORROI().orElseThrow(), var2, var3, var4);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
         this.renderWithTooltip$v1_19_3((PoseStack)var1.OCIIRCIIRRIOCCHRHIICIIOROHCOCO().HOCOHICHOHIORIOCHOCOHOIRIOIORR(), var2, var3, var4);
      } else {
         this.render$v1_16_1((PoseStack)var1.OCIIRCIIRRIOCCHRHIICIIOROHCOCO().HOCOHICHOHIORIOCHOCOHOIRIOIORR(), var2, var3, var4);
      }
   }

   public void bridge$setWorldAndResolution(int var1, int var2) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
         this.init$v1_21_11(var1, var2);
      } else {
         this.init$v1_16_1(Minecraft.getInstance(), var1, var2);
      }
   }

   public void bridge$updateScreen() {
      this.tick();
   }

   public Optional<String> OORCCCCHCICHCHCOOROCCRCOHOCCIO() {
      return this.HOCORCICCCOCORCHRRHIROOOIRRIHO.OORCCCCHCICHCHCOOROCCRCOHOCCIO();
   }

   public int bridge$getWidth() {
      return this.width;
   }

   public int bridge$getHeight() {
      return this.height;
   }

   public boolean bridge$hasTextFieldFocused() {
      if (this.HOCORCICCCOCORCHRRHIROOOIRRIHO instanceof RCOORCCHCORROOCRICIICHHOIOROOI var1 && var1.HOCCRHRRIOOORIOCOIHICIHCOOHHOO()) {
         return true;
      }

      return false;
   }

   public boolean bridge$allowUserInput() {
      return this.allowUserInput;
   }

   public void bridge$setAllowUserInput(boolean var1) {
      this.allowUserInput = var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 32
   )
   public void renderWithTooltip$v1_20_0(GuiGraphics var1, int var2, int var3, float var4) {
      var1.nextStratum$v1_21_6();
      this.render$v1_20_0(var1, var2, var3, var4);
      var1.renderDeferredTooltip$v1_21_6();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 35
   )
   public void renderWithTooltipAndSubtitles$v1_21_9(GuiGraphics var1, int var2, int var3, float var4) {
      var1.nextStratum$v1_21_6();
      this.render$v1_20_0(var1, var2, var3, var4);
      var1.renderDeferredElements$v1_21_9();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   public void extractRenderStateWithTooltipAndSubtitles$v26_1(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      var1.nextStratum();
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1, var2, var3, var4);
      var1.extractDeferredElements(var2, var3, var4);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 35
   )
   public void render$v1_20_0(GuiGraphics var1, int var2, int var3, float var4) {
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1, var2, var3, var4);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   public void extractRenderState$v26_1(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1, var2, var3, var4);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17
   )
   private void RHCIRCIHHHIORORHORCHCOIHCRHRHR(CIORRIHHOHCOOOHRIIRORCORIIOIRH var1, int var2, int var3, float var4) {
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var1.bridge$getPoseStack(), var2, var3, var4);
   }

   public void render$v1_16_1(PoseStack var1, int var2, int var3, float var4) {
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(null, (CCCRIROROCORHRRIIOCIOHRCROIOHH)var1, var2, var3, var4);
   }

   @Unique
   private void RHCIRCIHHHIORORHORCHCOIHCRHRHR(CIORRIHHOHCOOOHRIIRORCORIIOIRH var1, CCCRIROROCORHRRIIOCIOHRCROIOHH var2, int var3, int var4, float var5) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI var6 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCRRCCIOIOHIIICHIHRCOOHRORHIOI()
         .bridge$getRenderBuffers()
         .bridge$bufferSource();
      OOIOHIROHHHOCIRHHIIIRROOOCHOCR var7 = OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1)
         .OROIHROHIRIOOOCCICOOOICHRCOCHI(var2)
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var6)
         .ORHIICHHOORORCHROCCICIIICCRHHI(com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR())
         .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
      var7.HOCOHICHOHIORIOCHOCOHOIRIOIORR().bridge$pushPose();
      Object var8;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30 && var1 != null) {
         var8 = new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
            var1
         );
      } else {
         var8 = new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI(
            var7
         );
      }

      this.HOCORCICCCOCORCHRRHIROOOIRRIHO
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)var8,
            new com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI(
               (double)var3, (double)var4
            ),
            var5
         );
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         var7.HOCOHICHOHIORIOCHOCOHOIRIOIORR().bridge$popPose();
      }

      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION > 8) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC()
            .CIRICHOIRHOIHICCHOHCRIOHORROOH()
            .OCHHHRRCORHOOIICIROCOCIORICCOH(1.0F, 1.0F, 1.0F, 1.0F);
      }

      var6.bridge$endBatch();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 34
   )
   public void init$v1_16_1(@NotNull Minecraft var1, int var2, int var3) {
      super.init$v1_16_1(var1, var2, var3);
      this.HOCORCICCCOCORCHRRHIROOOIRRIHO
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH)var1,
            new com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI(
               (double)var2, (double)var3
            )
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   public void init$v1_21_11(int var1, int var2) {
      super.init$v1_21_11(var1, var2);
      this.HOCORCICCCOCORCHRRHIROOOIRRIHO
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH)Minecraft.getInstance(),
            new com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI(
               (double)var1, (double)var2
            )
         );
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40
         && (
            this.HOCORCICCCOCORCHRRHIROOOIRRIHO instanceof com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3
                  && var3.OHROCOCCCIRORCCROOIIOOIRCRICHO().IHIIIIHCIHICIOOOIHIORORHRIROIR()
               || this.HOCORCICCCOCORCHRRHIROOOIRRIHO instanceof RCOORCCHCORROOCRICIICHHOIOROOI
         )) {
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$onTextInputFocusChange(this, true);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   public boolean mouseClicked$v1_16_1(double var1, double var3, int var5) {
      this.HOCORCICCCOCORCHRRHIROOOIRRIHO
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            new com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI(var1, var3), var5
         );
      return true;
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

      this.HOCORCICCCOCORCHRRHIROOOIRRIHO
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            new com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI(var1.x(), var1.y()),
            var3
         );
      return true;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   public boolean mouseReleased$v1_21_9(MouseButtonEvent var1) {
      int var2 = var1.button();
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         var2 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHICOHORCOHOOOHRIIHIOIHHHCOHRO(
            var2
         );
      }

      this.HOCORCICCCOCORCHRRHIROOOIRRIHO
         .OROIHROHIRIOOOCCICOOOICHRCOCHI(
            new com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI(var1.x(), var1.y()),
            var2
         );
      return true;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   public boolean mouseReleased$v1_16_1(double var1, double var3, int var5) {
      this.HOCORCICCCOCORCHRRHIROOOIRRIHO
         .OROIHROHIRIOOOCCICOOOICHRCOCHI(
            new com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI(var1, var3), var5
         );
      return true;
   }

   public boolean mouseDragged$v1_21_9(MouseButtonEvent var1, double var2, double var4) {
      return true;
   }

   public boolean mouseDragged$v1_16_1(double var1, double var3, int var5, double var6, double var8) {
      return true;
   }

   public void removed() {
      super.removed();
      this.HOCORCICCCOCORCHRRHIROOOIRRIHO.onGuiClosed();
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$onTextInputFocusChange(this, false);
      }
   }

   public void mouseMoved(double var1, double var3) {
      super.mouseMoved(var1, var3);
      this.HOCORCICCCOCORCHRRHIROOOIRRIHO.handleMouseInput();
   }

   public void tick() {
      this.HOCORCICCCOCORCHRRHIROOOIRRIHO.updateScreen();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   public boolean charTyped$v1_16_1(char var1, int var2) {
      super.charTyped$v1_16_1(var1, var2);
      this.HOCORCICCCOCORCHRRHIROOOIRRIHO
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var1,
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IOOHOOORRHRHCCICICOCCCHCIRRCRR(
               var2
            )
         );
      return true;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   public boolean charTyped$v1_21_9(CharacterEvent var1) {
      super.charTyped$v1_21_9(var1);
      int var2 = var1.codepoint();
      int var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 35 ? var1.modifiers$v1_21_9() : 0;
      if (Character.isBmpCodePoint(var2)) {
         this.HOCORCICCCOCORCHRRHIROOOIRRIHO
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               (char)var2,
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IOOHOOORRHRHCCICICOCCCHCIRRCRR(
                  var3
               )
            );
      } else if (Character.isValidCodePoint(var2)) {
         this.HOCORCICCCOCORCHRRHIROOOIRRIHO
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               Character.highSurrogate(var2),
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IOOHOOORRHRHCCICICOCCCHCIRRCRR(
                  var3
               )
            );
         this.HOCORCICCCOCORCHRRHIROOOIRRIHO
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               Character.lowSurrogate(var2),
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IOOHOOORRHRHCCICICOCCCHCIRRCRR(
                  var3
               )
            );
      }

      return true;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   public boolean keyPressed$v1_16_1(int var1, int var2, int var3) {
      boolean var4 = super.keyPressed$v1_16_1(var1, var2, var3);
      this.HOCORCICCCOCORCHRRHIROOOIRRIHO
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            Character.forDigit(var1, 10),
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IOOHOOORRHRHCCICICOCCCHCIRRCRR(
               var1
            )
         );
      return var4;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   public boolean keyPressed$v1_21_9(KeyEvent var1) {
      boolean var2 = super.keyPressed$v1_21_9(var1);
      char var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40 ? 0 : Character.forDigit(var1.key(), 10);
      this.HOCORCICCCOCORCHRRHIROOOIRRIHO
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var3,
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IOOHOOORRHRHCCICICOCCCHCIRRCRR(
               var1.key()
            )
         );
      return var2;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 18
   )
   public boolean mouseScrolled$v1_16_1(double var1, double var3, double var5) {
      super.mouseScrolled$v1_16_1(var1, var3, var5);
      this.HOCORCICCCOCORCHRRHIROOOIRRIHO
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            (int)(var5 * 120.0),
            new com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI(var1, var3)
         );
      return true;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 19
   )
   public boolean mouseScrolled$v1_20_2(double var1, double var3, double var5, double var7) {
      super.mouseScrolled$v1_20_2(var1, var3, var5, var7);
      this.HOCORCICCCOCORCHRRHIROOOIRRIHO
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            (int)(var7 * 120.0),
            new com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI(var1, var3)
         );
      return true;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH CRHIIORCRIIOOROIRCIIICCRIIHCCO() {
      return this.HOCORCICCCOCORCHRRHIROOOIRRIHO;
   }

   public boolean isPauseScreen() {
      return this.HOCORCICCCOCORCHRRHIROOOIRRIHO.doesGuiPauseGame();
   }

   public void bridge$mouseClicked(int var1, int var2, int var3) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         var3 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IHRIROIRHHCOIIOIHIRRCRROCOCHII(
            var3
         );
      }

      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
         long var4 = Util.getMillis();
         MouseHandler var6 = Minecraft.getInstance().mouseHandler;
         LastClick var7 = var6.lastClick$v1_21_11;
         boolean var8 = var7 != null && var4 - var7.time < 250L && var6.lastClickButton$v1_21_9 == var3;
         this.mouseClicked$v1_21_9(new MouseButtonEvent((double)var1, (double)var2, new MouseButtonInfo(var3, 0)), var8);
         var6.lastClick$v1_21_11 = LastClick.newInstance(var4, var7 != null ? var7.screen : null);
         var6.lastClickButton$v1_21_9 = var3;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         long var9 = Util.getMillis();
         MouseHandler var10 = Minecraft.getInstance().mouseHandler;
         boolean var11 = var9 - var10.lastClickTime$v1_21_9 < 250L && var10.lastClickButton$v1_21_9 == var3;
         this.mouseClicked$v1_21_9(new MouseButtonEvent((double)var1, (double)var2, new MouseButtonInfo(var3, 0)), var11);
         var10.lastClickTime$v1_21_9 = var9;
         var10.lastClickButton$v1_21_9 = var3;
      } else {
         this.mouseClicked$v1_16_1((double)var1, (double)var2, var3);
      }
   }

   public void bridge$mouseReleased(int var1, int var2, int var3) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         this.mouseReleased$v1_21_9(
            new MouseButtonEvent(
               (double)var1,
               (double)var2,
               new MouseButtonInfo(
                  com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IHRIROIRHHCOIIOIHIRRCRROCOCHII(
                     var3
                  ),
                  0
               )
            )
         );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         this.mouseReleased$v1_21_9(new MouseButtonEvent((double)var1, (double)var2, new MouseButtonInfo(var3, 0)));
      } else {
         this.mouseReleased$v1_16_1((double)var1, (double)var2, var3);
      }
   }

   public void bridge$mouseClickMove(int var1, int var2, int var3, long var4, double var6, double var8) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         this.mouseDragged$v1_16_1(
            (double)var1,
            (double)var2,
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IHRIROIRHHCOIIOIHIRRCRROCOCHII(
               var3
            ),
            var6,
            var8
         );
      } else {
         this.mouseDragged$v1_16_1((double)var1, (double)var2, var3, var6, var8);
      }
   }

   public boolean bridge$isShiftKeyDown() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         return InputConstants.isKeyDown$v26_3(225) || InputConstants.isKeyDown$v26_3(229);
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 33
            ? Screen.hasShiftDown$v1_16_1()
            : InputConstants.isKeyDown$v1_21_9(Minecraft.getInstance().getWindow(), 340)
               || InputConstants.isKeyDown$v1_21_9(Minecraft.getInstance().getWindow(), 344);
      }
   }

   public boolean bridge$isCtrlKeyDown() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         return MacosUtil.IS_MACOS$v1_21_2
            ? InputConstants.isKeyDown$v26_3(224) || InputConstants.isKeyDown$v26_3(228)
            : InputConstants.isKeyDown$v26_3(227) || InputConstants.isKeyDown$v26_3(231);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 33) {
         return Screen.hasControlDown$v1_16_1();
      } else {
         return MacosUtil.IS_MACOS$v1_21_2
            ? InputConstants.isKeyDown$v1_21_9(Minecraft.getInstance().getWindow(), 343)
               || InputConstants.isKeyDown$v1_21_9(Minecraft.getInstance().getWindow(), 347)
            : InputConstants.isKeyDown$v1_21_9(Minecraft.getInstance().getWindow(), 341)
               || InputConstants.isKeyDown$v1_21_9(Minecraft.getInstance().getWindow(), 345);
      }
   }

   public void bridge$mouseScrolled(int var1, int var2, double var3, double var5) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19) {
         this.mouseScrolled$v1_20_2((double)var1, (double)var2, var3, var5);
      } else {
         this.mouseScrolled$v1_16_1((double)var1, (double)var2, var5);
      }
   }

   public void bridge$keyTyped(char var1, int var2, int var3) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         this.keyPressed$v1_21_9(new KeyEvent(var2, -1, var3));
      } else {
         this.keyPressed$v1_16_1(var2, -1, var3);
      }
   }

   public void bridge$keyReleased(int var1, int var2) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         this.keyReleased$v1_21_9(new KeyEvent(var1, -1, var2));
      } else {
         this.keyReleased$v1_16_1(var1, -1, var2);
      }
   }

   public void bridge$charTyped(char var1, int var2) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         this.charTyped$v1_21_9(new CharacterEvent(var1));
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         this.charTyped$v1_21_9(new CharacterEvent(var1, var2));
      } else {
         this.charTyped$v1_16_1(var1, var2);
      }
   }
}
