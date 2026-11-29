package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.lunarclient.apollo.module.serverlink.ServerLinkModule;
import com.lunarclient.gameipc.browser.v1.OpenUrlRequest.Initiator;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRORHCOICCROICICCIOHROHOCIROOR;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI;
import com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORIRROORIIOOHHOHRIHCCRRHIORIOI;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.client.util.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import java.net.URI;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import lombok.Generated;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.ContainerObjectSelectionList;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.components.Widget;
import net.minecraft.client.gui.components.ContainerObjectSelectionList.Entry;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.narration.NarratableEntry;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jspecify.annotations.NonNull;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 23
)
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR
   extends Screen
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   private static final int CHHCOIRRROHIIOOOOIHIORRCOCHHHC = 40;
   private static final int IRRRCIIORHCCRIHHCIOOCHOHOORRCH = 30;
   private static final int HRRROOOHHRIHROHIOHIHCHCOCICHHR = 64;
   private static final int HCIRRIIIOIRIHHIOOIRHOOCIHIIRHC = 10;
   private static final int RHCORIHICROCHHIROHHCOCIIHOCOHH = 8;
   public CRORHCOICCROICICCIOHROHOCIROOR OCIOROIRIOICRIRHCCHCOIRIRORRIH;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 23
   )
   private ContainerObjectSelectionList<com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR> ROOIOHRCRORIICRHCOORRRHOOICIIC;
   @Nullable
   private final RROHRHCCHOHRRRCIOHHIICIRHRICCC IIHCCIHHOOOIRROHCHCHIRRRRIOHRO;
   private final Collection<com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR> ROCIRHICRIOOHHIOROHCHCIOHOIROO;

   public RHCIRCIHHHIORORHORCHCOIHCRHRHR(CRORHCOICCROICICCIOHROHOCIROOR var1) {
      super(
         CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIHCRCOOCCCCHHHOIHRICHRRIHCRHI()
            .HOHCICRCRCCOIHRHIRCRROIORCCHII(
               OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                  .OICHORHOCRIRIORIHIOOIICIHRCROC()
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR("gui.apollo.serverLinks", "title", new Object[0])
            )
      );
      this.OCIOROIRIOICRIRHCCHCOIRIRORRIH = var1;
      Optional var2 = com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
         .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
         .CRRCORCHIOCRROCCCHRORCOORCCRCI(ServerLinkModule.class)
         .map(var0 -> (ORIRROORIIOOHHOHRIHCCRRHIORIOI)var0);
      if (var2.isPresent()) {
         ORIRROORIIOOHHOHRIHCCRRHIORIOI var3 = (ORIRROORIIOOHHOHRIHCCRRHIORIOI)var2.get();
         this.IIHCCIHHOOOIRROHCHCHIRRRRIOHRO = var3.getResource();
         this.ROCIRHICRIOOHHIOROHCHCIOHOIROO = var3.OHRCHICIRCCHCIRHORHRHHOIOOOOIR();
      } else {
         this.IIHCCIHHOOOIRROHCHCHIRRRRIOHRO = null;
         this.ROCIRHICRIOOHHIOROHCHCIOHOIROO = Collections.emptyList();
      }
   }

   public void init() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 16) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 20) {
            this.ROOIOHRCRORIICRHCOORRRHOOICIIC = new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI(
               this.minecraft, this.width, this
            );
         } else {
            this.ROOIOHRCRORIICRHCOORRRHOOICIIC = new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
               this.minecraft, this.width, this
            );
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 6) {
         this.ROOIOHRCRORIICRHCOORRRHOOICIIC = new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
            this.minecraft, this.width, this
         );
      }

      this.CIICRRHCCIORRCOCHRCCRIHIHOROOC();
   }

   public void onClose() {
      OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$displayScreen(this.OCIOROIRIOICRIRHCCHCOIRIRORRIH);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 16
   )
   public void render$v1_16_1(@NonNull PoseStack var1, int var2, int var3, float var4) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 8 && this.ROOIOHRCRORIICRHCOORRRHOOICIIC != null) {
         this.ROOIOHRCRORIICRHCOORRRHOOICIIC.render$v1_16_1(var1, var2, var3, var4);
      }

      super.render$v1_16_1(var1, var2, var3, var4);
      if (this.IIHCCIHHOOOIRROHCHCHIRRRRIOHRO == null) {
         int var5 = (int)OHOIRHHIIHOICOHCOCICHIOHICCCOH.IORRRROOIRHRCIRCRRHRIIHCCROCIO()
            .bridge$getStringWidth(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.title
            );
         int var6 = (this.width - var5) / 2;
         OOIOHIROHHHOCIRHHIIIRROOOCHOCR var7 = OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
            .OROIHROHIRIOOOCCICOOOICHRCOCHI((CCCRIROROCORHRRIIOCIOHRCROIOHH)var1)
            .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.IORRRROOIRHRCIRCRRHRIIHCCROCIO()
            .bridge$drawString(
               var7,
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.title,
               (float)var6,
               20.0F,
               16777215,
               false
            );
      } else {
         this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, this.IIHCCIHHOOOIRROHCHCHIRRRRIOHRO);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 16
   )
   public void renderBackground$v1_16_1(@NonNull PoseStack var1) {
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 32
   )
   public void render$v1_20_0(@NonNull GuiGraphics var1, int var2, int var3, float var4) {
      super.render$v1_20_0(var1, var2, var3, var4);
      if (this.IIHCCIHHOOOIRROHCHCHIRRRRIOHRO == null) {
         int var5 = (int)OHOIRHHIIHOICOHCOCICHIOHICCCOH.IORRRROOIRHRCIRCRRHRIIHCCROCIO()
            .bridge$getStringWidth(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.title
            );
         int var6 = (this.width - var5) / 2;
         ((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1)
            .bridge$drawString$v1_20_0(
               OHOIRHHIIHOICOHCOCICHIOHICCCOH.IORRRROOIRHRCIRCRRHRIIHCCROCIO(),
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.title,
               var6,
               20,
               16777215,
               false
            );
      } else {
         this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, this.IIHCCIHHOOOIRROHCHCHIRRRRIOHRO);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 18
   )
   public void renderBackground$v1_20_0(@NonNull GuiGraphics var1) {
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 19,
      max = 32
   )
   public void renderBackground$v1_20_2(@NonNull GuiGraphics var1, int var2, int var3, float var4) {
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 16
   )
   private void RHCIRCIHHHIORORHORCHCOIHCRHRHR(PoseStack var1, RROHRHCCHOHRRRCIOHHIICIRHRICCC var2) {
      int var3 = this.width / 2 - 32;
      RenderSystem.enableBlend$v1_16_1();
      RenderSystem.defaultBlendFunc$v1_16_1();
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         RenderSystem.setShaderColor$v1_17_0(1.0F, 1.0F, 1.0F, 1.0F);
         RenderSystem.setShaderTexture$v1_17_0(0, (Identifier)var2);
      } else {
         this.minecraft.getTextureManager().bind$v1_16_1((Identifier)var2);
      }

      AbstractTexture var4 = this.minecraft.getTextureManager().getTexture((Identifier)var2);
      var4.setFilter$v1_16_1(true, false);
      OOIOHIROHHHOCIRHHIIIRROOOCHOCR var5 = OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
         .OROIHROHIRIOOOCCICOOOICHRCOCHI((CCCRIROROCORHRRIIOCIOHRCROIOHH)var1)
         .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
      RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI(var5, var2, (float)var3, 10.0F, 64.0F, 64.0F, -1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17
   )
   private void RHCIRCIHHHIORORHORCHCOIHCRHRHR(GuiGraphics var1, RROHRHCCHOHRRRCIOHHIICIRHRICCC var2) {
      int var3 = this.width / 2 - 32;
      AbstractTexture var4 = this.minecraft.getTextureManager().getTexture((Identifier)var2);
      var4.setFilter$v1_16_1(true, false);
      RenderSystem.enableBlend$v1_16_1();
      RenderSystem.defaultBlendFunc$v1_16_1();
      ((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1).bridge$blit$v1_20_0(var2, var3, 10, 0, 0, 64, 64, 64, 64);
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(Button var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
         this.addRenderableWidget$v1_17_0((GuiEventListener)((Renderable)((NarratableEntry)var1)));
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         this.renderables$v1_17_0.add((Widget)((GuiEventListener)((NarratableEntry)var1)));
         this.addWidget((GuiEventListener)((Widget)((NarratableEntry)var1)));
      } else {
         this.addButton$v1_16_1(var1);
      }
   }

   private int height() {
      return this.IIHCCIHHOOOIRROHCHCHIRRRRIOHRO == null ? 40 : Math.max(40, 82);
   }

   private void CIICRRHCCIORRCOCHRCCRIHIHOROOC() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 14) {
         this.addRenderableWidget$v1_17_0((GuiEventListener)((NarratableEntry)((Renderable)this.ROOIOHRCRORIICRHCOORRRHOOICIIC)));
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         this.renderables$v1_17_0.add(this.ROOIOHRCRORIICRHCOORRRHOOICIIC);
         this.addWidget((GuiEventListener)((NarratableEntry)this.ROOIOHRCRORIICRHCOORRRHOOICIIC));
      } else {
         this.children.add(this.ROOIOHRCRORIICRHCOORRRHOOICIIC);
      }

      ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.ROOIOHRCRORIICRHCOORRRHOOICIIC).ext$setRenderBackgrounds(false);
      Button var1 = CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIHCRCOOCCCCHHHOIHRICHRRIHCRHI()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.width / 2 - 100, this.height - 30 + 5, 200, 20, CommonComponents.GUI_BACK, var1x -> this.onClose());
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1);
   }

   private void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      ContainerObjectSelectionList<com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR> var1
   ) {
      CIHOHRHCCIIHROIICOIICCHCHRHHOH var2 = CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIHCRCOOCCCCHHHOIHRICHRRIHCRHI();
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO();

      for (com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var5 : this.ROCIRHICRIOOHHIOROHCHCIOHOIROO) {
         Component var6 = (Component)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asBridge(
            var5.IHOCORIHHROHOIHCICIHOHIIHRHIHH()
         );
         Button var7 = var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            0,
            0,
            310,
            20,
            var6,
            var3x -> {
               URI var4 = var5.uri();
               String var5x = var4.toString();
               com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var6x = var3.bridge$getGameSettings();
               if (var6x.bridge$isChatLinks()) {
                  if (var6x.bridge$isChatPromptLinks()) {
                     var3.bridge$displayScreen(
                        com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.HOHCICRCRCCOIHRHIRCRROIORCCHII()
                           .RHCIRCIHHHIORORHORCHCOIHCRHRHR((CRORHCOICCROICICCIOHROHOCIROOR)this, var5x, var4, false)
                     );
                  } else {
                     RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI(var5x, Initiator.INITIATOR_UNSPECIFIED);
                  }
               }
            }
         );
         ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1)
            .bridge$addEntry(
               new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  var7
               )
            );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 20,
      max = 24
   )
   private final class ORHIICHHOORORCHROCCICIIICCRHHI
      extends ContainerObjectSelectionList<com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR> {
      ORHIICHHOORORCHROCCICIIICCRHHI(
         Minecraft var2,
         int var3,
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4
      ) {
         super(var2, var3, var4.height - var4.height() - 30, var4.height(), 25);
         RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this);
      }

      public int getRowWidth() {
         return 310;
      }

      public int contentHeight() {
         return 0;
      }

      public double scrollRate() {
         return 0.0;
      }

      @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
         max = 27
      )
      public int getScrollbarPosition$v1_16_1() {
         return this.width / 2 + this.getRowWidth() / 2 + 4;
      }

      @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
         min = 15
      )
      public void updateWidgetNarration$v1_19_3(@NonNull NarrationElementOutput var1) {
      }

      @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({16})
      public void renderWidget$v1_19_4(@NonNull PoseStack var1, int var2, int var3, float var4) {
      }

      @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
         min = 17,
         max = 35
      )
      public void renderWidget$v1_20_0(@NonNull GuiGraphics var1, int var2, int var3, float var4) {
         this.hovered$v1_17_0 = this.isMouseOver((double)var2, (double)var3)
            ? (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.getEntryAtPosition(
               (double)var2, (double)var3
            )
            : null;
         this.enableScissor$v1_20_0(var1);
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
            this.renderListItems$v1_20_5(var1, var2, var3, var4);
         } else {
            this.renderList$v1_20_0(var1, var2, var3, var4);
         }

         var1.disableScissor();
         int var5 = this.getMaxScroll$v1_16_1();
         if (var5 > 0) {
            int var6 = this.getScrollbarPosition$v1_16_1();
            int var7 = (int)((float)(this.height * this.height) / (float)this.getMaxPosition$v1_16_1());
            var7 = Mth.clamp(var7, 32, this.height - 8);
            int var8 = (int)this.getScrollAmount$v1_16_1() * (this.height - var7) / var5 + this.getY$v1_19_3();
            if (var8 < this.getY$v1_19_3()) {
               var8 = this.getY$v1_19_3();
            }

            var1.fill(var6, this.getY$v1_19_3(), var6 + 6, this.getY$v1_19_3() + this.getHeight(), -16777216);
            var1.blitSprite$v1_20_2(SCROLLER_SPRITE$v1_20_2, var6, var8, 6, var7);
         }

         this.renderDecorations$v1_20_0(var1, var2, var3);
         RenderSystem.disableBlend$v1_16_1();
      }

      @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
         min = 22,
         max = 35
      )
      public void renderListSeparators$v1_20_5(@NonNull GuiGraphics var1) {
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 19
   )
   private final class OROIHROHIRIOOOCCICOOOICHRCOCHI
      extends ContainerObjectSelectionList<com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR> {
      OROIHROHIRIOOOCCICOOOICHRCOCHI(
         Minecraft var2,
         int var3,
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4
      ) {
         super(var2, var3, var4.height, var4.height(), var4.height - 30, 25);
         RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this);
      }

      public int getRowWidth() {
         return 310;
      }

      public int contentHeight() {
         return 0;
      }

      public double scrollRate() {
         return 0.0;
      }

      @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
         max = 27
      )
      public int getScrollbarPosition$v1_16_1() {
         return this.width / 2 + this.getRowWidth() / 2 + 4;
      }

      @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
         min = 15
      )
      public void updateWidgetNarration$v1_19_3(@NonNull NarrationElementOutput var1) {
      }

      @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({16})
      public void renderWidget$v1_19_4(@NonNull PoseStack var1, int var2, int var3, float var4) {
      }

      @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
         min = 20,
         max = 35
      )
      public void renderWidget$v1_20_0(@NonNull GuiGraphics var1, int var2, int var3, float var4) {
      }

      @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
         min = 22,
         max = 35
      )
      public void renderListSeparators$v1_20_5(@NonNull GuiGraphics var1) {
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 6,
      max = 23
   )
   private static final class RHCIRCIHHHIORORHORCHCOIHCRHRHR
      extends Entry<com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR> {
      private final Button RHHHOOORIOHIIHOIHCHHCRHCIRIRIO;

      @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
         max = 16
      )
      public void render$v1_16_1(@NotNull PoseStack var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, boolean var9, float var10) {
         this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.RHHHOOORIOHIIHOIHCHHCRHCIRIRIO, var4, var3);
         this.RHHHOOORIOHIIHOIHCHHCRHCIRIRIO.render$v1_16_1(var1, var7, var8, var10);
      }

      @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
         min = 17,
         max = 32
      )
      public void render$v1_20_0(@NonNull GuiGraphics var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, boolean var9, float var10) {
         this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.RHHHOOORIOHIIHOIHCHHCRHCIRIRIO, var4, var3);
         this.RHHHOOORIOHIIHOIHCHHCRHCIRIRIO.render$v1_20_0(var1, var7, var8, var10);
      }

      @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
         min = 33,
         max = 35
      )
      public void renderContent$v1_21_9(@NonNull GuiGraphics var1, int var2, int var3, boolean var4, float var5) {
      }

      @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
         min = 36
      )
      public void extractContent$v26_1(@NonNull GuiGraphicsExtractor var1, int var2, int var3, boolean var4, float var5) {
      }

      @NotNull
      public List<? extends GuiEventListener> children() {
         return Collections.singletonList(this.RHHHOOORIOHIIHOIHCHHCRHCIRIRIO);
      }

      @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
         min = 8
      )
      @NotNull
      public List<? extends NarratableEntry> narratables$v1_17_0() {
         return Collections.singletonList((NarratableEntry)this.RHHHOOORIOHIIHOIHCHHCRHCIRIRIO);
      }

      private void RHCIRCIHHHIORORHORCHCOIHCRHRHR(Button var1, int var2, int var3) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
            var1.setX$v1_19_3(var2);
            var1.setY$v1_19_3(var3);
         } else {
            var1.x = var2;
            var1.y = var3;
         }
      }

      @Generated
      public RHCIRCIHHHIORORHORCHCOIHCRHRHR(Button var1) {
         this.RHHHOOORIOHIIHOIHCHHCRHCIRIRIO = var1;
      }
   }
}
