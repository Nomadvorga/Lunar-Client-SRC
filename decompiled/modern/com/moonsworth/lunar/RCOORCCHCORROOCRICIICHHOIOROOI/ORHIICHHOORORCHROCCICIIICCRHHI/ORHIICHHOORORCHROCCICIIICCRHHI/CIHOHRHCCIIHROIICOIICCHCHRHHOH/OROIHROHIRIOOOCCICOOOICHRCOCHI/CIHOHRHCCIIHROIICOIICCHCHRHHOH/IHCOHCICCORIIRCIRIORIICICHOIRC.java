package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.google.common.collect.Lists;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.lunarclient.gameipc.browser.v1.OpenUrlRequest.Initiator;
import com.mojang.blaze3d.Blaze3D;
import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.vertex.PoseStack;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.HORHHICRICRIRORRRICCCOOHOHHIHI;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.HRHRHOIHHCROROIOIRHOCRRIROCIRH;
import com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRORHCOICCROICICCIOHROHOCIROOR;
import com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IICORCHRCRCHRIRHCRRORIIRORCHCC;
import com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI;
import com.moonsworth.lunar.client.util.CIHCCCICCIHOORHHIIORCHICRIROCI;
import com.moonsworth.lunar.client.util.ICRCIICHCHRORCHIHHCRCCICRIIOII;
import com.moonsworth.lunar.client.util.OHCCHIOCOIOIOCOHICCOHHCRIOOOIR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.lib.adventure.text.TranslatableComponent;
import java.io.File;
import java.io.InputStream;
import java.net.URI;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Supplier;
import java.util.stream.Stream;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.components.Widget;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.narration.NarratableEntry;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.packs.PackSelectionScreen;
import net.minecraft.client.gui.screens.packs.TransferableSelectionList_v1_16_1;
import net.minecraft.client.gui.screens.packs.TransferableSelectionList_v1_21_9;
import net.minecraft.client.gui.screens.packs.PackSelectionModel_v1_16_5.EntryBase;
import net.minecraft.client.gui.screens.packs.TransferableSelectionList_v1_16_1.PackEntry;
import net.minecraft.client.gui.screens.packs.TransferableSelectionList_v1_21_9.Entry;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackCompatibility;
import net.minecraft.util.Util;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({PackSelectionScreen.class})
public abstract class IHCOHCICCORIIRCIRIORIICICHOIRC extends Screen implements HORHHICRICRIRORRRICCCOOHOHHIHI {
   @Unique
   private final RROHRHCCHOHRRRCIOHHIICIRHRICCC lunar$rpggIcon = RROHRHCCHOHRRRCIOHHIICIRHRICCC.CRRCORCHIOCRROCCCHRORCOORCCRCI("lunar", "logo/logo-rpgg.png");
   @Shadow
   public Button doneButton;
   @Final
   @Shadow
   public static Component DIRECTORY_BUTTON_TOOLTIP;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @Shadow
   public TransferableSelectionList_v1_16_1 availablePackList$v1_16_1;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @Shadow
   public TransferableSelectionList_v1_16_1 selectedPackList$v1_16_1;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @Shadow
   public TransferableSelectionList_v1_21_9 availablePackList$v1_21_9;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @Shadow
   public TransferableSelectionList_v1_21_9 selectedPackList$v1_21_9;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 15
   )
   @Final
   @Shadow
   public Screen lastScreen$v1_16_1;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   @Final
   @Shadow
   public File packDir$v1_16_1;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15
   )
   @Final
   @Shadow
   public Path packDir$v1_19_3;
   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   private List<PackEntry> lunar$availableResourcePacks$v1_16_1;
   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   private List<net.minecraft.client.gui.screens.packs.TransferableSelectionList_v1_21_9.PackEntry> lunar$availableResourcePacks$v1_21_9;
   @Unique
   private EditBox lunar$searchField;
   @Unique
   private final List<IICORCHRCRCHRIRHCRRORIIRORCHCC<?>> lunar$components = new ArrayList<>();
   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   private Map<File, com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI> lunar$resourcePackFolderEntries$v1_16_1;
   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   private Map<File, com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH> lunar$resourcePackFolderEntries$v1_21_9;
   @Unique
   private Boolean lunar$isResourcePackScreen;
   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   private List<PackEntry> lunar$searchList$v1_16_1;
   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   private List<Entry> lunar$searchList$v1_21_9;
   @Unique
   private Button lunar$openFolderButton;
   @Unique
   @Nullable
   private File lunar$openFolder;
   @Unique
   private Button lunar$buttonDone;

   @Shadow
   protected abstract void reload();

   @Shadow
   protected abstract void repositionElements$v1_20_5();

   @Unique
   private boolean lunar$isResourcePackScreen() {
      if (this.lunar$isResourcePackScreen != null) {
         return this.lunar$isResourcePackScreen;
      } else {
         this.lunar$isResourcePackScreen = false;
         if (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asAdventure(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.title
            ) instanceof TranslatableComponent var1
            && var1.key().contains("resource")) {
            this.lunar$isResourcePackScreen = true;
         }

         return this.lunar$isResourcePackScreen;
      }
   }

   @Inject(
      method = {"init()V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$init(CallbackInfo var1) {
      if (this.lunar$isResourcePackScreen()) {
         var1.cancel();
         this.lunar$rememberOpenFolder();
         byte var2 = 0;
         byte var3 = 0;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
            var2 = 11;
            var3 = 20;
         }

         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH var4 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIHCRCOOCCCCHHHOIHRICHRRIHCRHI();
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
            this.lunar$availableResourcePacks$v1_21_9 = new ArrayList<>();
            this.lunar$resourcePackFolderEntries$v1_21_9 = new HashMap<>();
         } else {
            this.lunar$availableResourcePacks$v1_16_1 = new ArrayList<>();
            this.lunar$resourcePackFolderEntries$v1_16_1 = new HashMap<>();
         }

         this.lunar$searchField = new EditBox(
            this.font,
            this.width / 2 - 204 - var2,
            this.height - 70 + var3,
            200,
            18,
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIHCRCOOCCCCHHHOIHRICHRRIHCRHI()
               .OCRRCCIOIOHIIICHIHRCOOHRORHIOI("Search")
         );
         this.lunar$buttonDone = var4.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            this.width / 2 + 4 + var2, this.height - 48 + var3, 150, 20, CommonComponents.GUI_DONE, var1x -> this.onClose()
         );
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRROROCORRCIRRHIIORHICIRIHICIH var5 = new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRROROCORRCIRRHIIORHICIRIHICIH(
            this, DIRECTORY_BUTTON_TOOLTIP
         );
         URI var6;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
            var6 = this.packDir$v1_19_3.toUri();
         } else {
            var6 = this.packDir$v1_16_1.toURI();
         }

         this.lunar$openFolderButton = var4.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            this.width / 2 - 154 - var2,
            this.height - 48 + var3,
            150,
            20,
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIHCRCOOCCCCHHHOIHRICHRRIHCRHI()
               .OCRRCCIOIOHIIICHIHRCOOHRORHIOI("pack.openFolder"),
            var1x -> {
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
                  Blaze3D.openUri$v26_3(var6);
               } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
                  Util.getPlatform$v1_21_11().openUri$v1_21_11(var6);
               } else {
                  Util.getPlatform$v1_16_1().openUri(var6);
               }
            },
            var5
         );
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
            this.availablePackList$v1_21_9 = (TransferableSelectionList_v1_21_9)var4.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               this.minecraft,
               this,
               200,
               this.height - 24,
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIHCRCOOCCCCHHHOIHRICHRRIHCRHI()
                  .OCRRCCIOIOHIIICHIHRCOOHRORHIOI("pack.available.title")
            );
            this.selectedPackList$v1_21_9 = (TransferableSelectionList_v1_21_9)var4.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               this.minecraft,
               this,
               200,
               this.height - 75,
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIHCRCOOCCCCHHHOIHRICHRRIHCRHI()
                  .OCRRCCIOIOHIIICHIHRCOOHRORHIOI("pack.selected.title")
            );
         } else {
            this.availablePackList$v1_16_1 = (TransferableSelectionList_v1_16_1)var4.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               this.minecraft,
               this,
               200,
               this.height - 24,
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIHCRCOOCCCCHHHOIHRICHRRIHCRHI()
                  .OCRRCCIOIOHIIICHIHRCOOHRORHIOI("pack.available.title")
            );
            this.selectedPackList$v1_16_1 = (TransferableSelectionList_v1_16_1)var4.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               this.minecraft,
               this,
               200,
               this.height - 75,
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIHCRCOOCCCCHHHOIHRICHRRIHCRHI()
                  .OCRRCCIOIOHIIICHIHRCOOHRORHIOI("pack.selected.title")
            );
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
            GuiEventListener var7 = (GuiEventListener)((Renderable)((NarratableEntry)this.lunar$searchField));
            GuiEventListener var8 = (GuiEventListener)((Renderable)((NarratableEntry)this.lunar$buttonDone));
            GuiEventListener var9 = (GuiEventListener)((Renderable)((NarratableEntry)this.lunar$openFolderButton));
            this.addRenderableWidget$v1_17_0(var7);
            this.doneButton = (Button)this.addRenderableWidget$v1_17_0(var8);
            this.addRenderableWidget$v1_17_0(var9);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
            GuiEventListener var10 = (GuiEventListener)((Widget)((NarratableEntry)this.lunar$searchField));
            GuiEventListener var12 = (GuiEventListener)((Widget)((NarratableEntry)this.lunar$buttonDone));
            GuiEventListener var14 = (GuiEventListener)((Widget)((NarratableEntry)this.lunar$openFolderButton));
            this.renderables$v1_17_0.add((Widget)var10);
            this.addWidget(var10);
            this.renderables$v1_17_0.add((Widget)var12);
            this.doneButton = (Button)this.addWidget(var12);
            this.renderables$v1_17_0.add((Widget)var14);
            this.addWidget(var14);
         } else {
            this.addButton$v1_16_1(this.lunar$searchField);
            this.doneButton = (Button)this.addButton$v1_16_1(this.lunar$buttonDone);
            this.addButton$v1_16_1(this.lunar$openFolderButton);
         }

         this.lunar$components.clear();
         com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI var11 = com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
            .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
            .CRHIIORHHIIHICHOCCHRRIRCCCCRRO();
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CCCRIROROCORHRRIIOCIOHRCROIOHH var13 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .IIORCRRHHHIHHCRHOICHCRCCHIOHHR();
         this.lunar$components.add(new CRORHCOICCROICICCIOHROHOCIROOR(var13.IHROORRRCHRIOHICOHHROOOIRRIRRH(), null, var1x -> {
            if ((Boolean)var1x.get() && !var13.isEnabled()) {
               var13.HCCOHCHROCCHIOOHCORCHCOORICRIO(HRHRHOIHHCROROIOIRHOCRRIROCIRH.IOOOCOIHCICCHCICCOOCRRIIRHHRII).ifPresent(var0x -> var0x.setEnabled(true));
            }
         }));
         IICORCHRCRCHRIRHCRRORIIRORCHCC var15;
         this.lunar$components
            .add(
               var15 = com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
                  .OIOCROCICCICIHRCCOOOIRICRHHCRO()
                  .ROOCCIOHHIRCRHHRHIHOHICORRHCRC()
                  .CHCHOIHOIHIOICCOHIROHOIRIOHORI()
                  .IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(null)
            );
         this.lunar$components.add(new CRORHCOICCROICICCIOHROHOCIROOR(var13.OHHIOHOHCHORRRHIIOOHICOCCORIIC(), null, var1x -> {
            if ((Boolean)var1x.get() && !var13.isEnabled()) {
               var13.HCCOHCHROCCHIOOHCORCHCOORICRIO(HRHRHOIHHCROROIOIRHOCRRIROCIRH.IOOOCOIHCICCHCICCOOCRRIIRHHRII).ifPresent(var0x -> var0x.setEnabled(true));
            }
         }));
         this.lunar$components.add(var11.ICOHHRHRROICHRHRIRHRHCIIHCHRRR().IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(null));
         this.lunar$components.add(var11.OICIOIIRCRIHRICCRIIOCOIOICRHOI().IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(null));
         this.children
            .add(
               new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH(
                  this.lunar$components, var15, this::lunar$discoverResourcePacks
               )
            );
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
            this.renderables$v1_19_3.add((Renderable)this.availablePackList$v1_21_9);
            this.children.add(this.availablePackList$v1_21_9);
            this.renderables$v1_19_3.add((Renderable)this.selectedPackList$v1_21_9);
            this.children.add(this.selectedPackList$v1_21_9);
         } else {
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 20) {
               this.renderables$v1_19_3.add((Renderable)this.availablePackList$v1_16_1);
            }

            this.children.add(this.availablePackList$v1_16_1);
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 20) {
               this.renderables$v1_19_3.add((Renderable)this.selectedPackList$v1_16_1);
            }

            this.children.add(this.selectedPackList$v1_16_1);
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
            this.repositionElements$v1_20_5();
         } else {
            this.lunar$repositionElements();
         }

         this.reload();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   public boolean mouseClicked$v1_16_1(double var1, double var3, int var5) {
      return !this.lunar$mouseClicked(var1, var3, var5) ? super.mouseClicked$v1_16_1(var1, var3, var5) : true;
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

      return !this.lunar$mouseClicked(var1.x(), var1.y(), var3) ? super.mouseClicked$v1_21_9(var1, var2) : true;
   }

   @Unique
   public boolean lunar$mouseClicked(double var1, double var3, int var5) {
      byte var6 = 0;
      byte var7 = 0;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         var6 = 11;
         var7 = 20;
      }

      int var8 = this.width / 2 - 200 - var6;
      int var9 = this.height - 46 + var7;
      if (var5 == 0 && var1 >= (double)var8 && var1 <= (double)(var8 + 30) && var3 >= (double)var9 && var3 <= (double)(var9 + 20)) {
         com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.ICCHCHHICCOCICOORORHIRRHRICRRI();
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .ROCIRCRRRHCIOIOOORHHRRIOHRICCI()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OCHHHRRCORHOOIICIROCOCIORICCOH.INFO,
               com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RORCHCRHRCIRHCHROIRCOCCICRHOIR.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(
                  "urlOpened", new Object[0]
               )
            );
         com.moonsworth.lunar.client.util.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
            CIHCCCICCIHOORHHIIORCHICRIROCI.CCIOCIRRRHHHRIRRHRROCHOHRCHRHR, Initiator.INITIATOR_UNSPECIFIED
         );
         return true;
      } else {
         return false;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22
   )
   @Inject(
      method = {"repositionElements$v1_20_5"},
      at = {@At("HEAD")}
   )
   private void lunar$onRepositionElements(CallbackInfo var1) {
      if (this.lunar$isResourcePackScreen()) {
         this.lunar$repositionElements();
      }
   }

   @Unique
   private void lunar$repositionElements() {
      if (this.lunar$searchField != null && this.lunar$buttonDone != null && this.lunar$openFolderButton != null) {
         byte var1 = 0;
         byte var2 = 0;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
            var1 = 11;
            var2 = 20;
         }

         this.lunar$searchField.x = this.width / 2 - 204 - var1;
         this.lunar$searchField.y = this.height - 70 + var2;
         this.lunar$buttonDone.x = this.width / 2 + 4 + var1;
         this.lunar$buttonDone.y = this.height - 48 + var2;
         this.lunar$openFolderButton.x = this.width / 2 - 154 - var1;
         this.lunar$openFolderButton.y = this.height - 48 + var2;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 19) {
            this.availablePackList$v1_16_1.setLeftPos$v1_16_1(this.width / 2 - 4 - 200);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
            this.availablePackList$v1_21_9.setX$v1_19_3(this.width / 2 - 4 - 200);
         } else {
            this.availablePackList$v1_16_1.setX$v1_19_3(this.width / 2 - 4 - 200);
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 19) {
            this.selectedPackList$v1_16_1.setLeftPos$v1_16_1(this.width / 2 + 4);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
            this.selectedPackList$v1_21_9.setX$v1_19_3(this.width / 2 + 4);
         } else {
            this.selectedPackList$v1_16_1.setX$v1_19_3(this.width / 2 + 4);
         }

         int var3 = this.width / 2 + 9 + var1;
         int var4 = this.height - 125 + var2;

         for (IICORCHRCRCHRIRHCRRORIIRORCHCC var6 : this.lunar$components) {
            var6.HORHHICRICRIRORRRICCCOOHOHHIHI((float)var3, (float)var4, 190.0F);
            var4 = (int)((float)var4 + var6.getHeight());
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22
   )
   @Inject(
      method = {"repositionElements$v1_20_5"},
      at = {@At("TAIL")}
   )
   private void lunar$onRepositionElements$v1_20_5(CallbackInfo var1) {
      if (this.lunar$isResourcePackScreen()) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
            this.availablePackList$v1_21_9.setHeight$v1_20_2(this.height - 86);
            this.selectedPackList$v1_21_9.setHeight$v1_20_2(this.height - 140);
         } else {
            this.availablePackList$v1_16_1.setHeight$v1_20_2(this.height - 86);
            this.selectedPackList$v1_16_1.setHeight$v1_20_2(this.height - 140);
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 7,
      max = 32
   )
   @Inject(
      method = {"updateList$v1_16_5"},
      at = {@At("HEAD")}
   )
   private void lunar$captureOpenFolder$v1_16_5(
      TransferableSelectionList_v1_16_1 var1, Stream<net.minecraft.client.gui.screens.packs.PackSelectionModel_v1_16_5.Entry> var2, CallbackInfo var3
   ) {
      if (this.lunar$isResourcePackScreen() && var1 == this.availablePackList$v1_16_1) {
         this.lunar$rememberOpenFolder();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 7,
      max = 32
   )
   @Inject(
      method = {"updateList$v1_16_5"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/stream/Stream;forEach(Ljava/util/function/Consumer;)V",
         shift = Shift.BEFORE
      )},
      cancellable = true
   )
   private void lunar$onUpdateList(
      TransferableSelectionList_v1_16_1 var1, Stream<net.minecraft.client.gui.screens.packs.PackSelectionModel_v1_16_5.Entry> var2, CallbackInfo var3
   ) {
      if (this.lunar$isResourcePackScreen() && var1 == this.availablePackList$v1_16_1) {
         var3.cancel();
         File var4;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
            var4 = this.minecraft.resourcePackDirectory$v1_19_3.toFile();
         } else {
            var4 = this.minecraft.resourcePackDirectory$v1_16_1;
         }

         File var5 = this.lunar$openFolder;
         this.lunar$openFolder = null;
         this.lunar$resourcePackFolderEntries$v1_16_1.clear();
         if (com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
               .OIOCROCICCICIHRCCOOOIRICRHHCRO()
               .ROOCCIOHHIRCRHHRHIHOHICORRHCRC()
               .isEnabled()
            && var4.exists()
            && var4.isDirectory()) {
            String[] var6 = var4.list(ICRCIICHCHRORCHIHHCRCCICRIIOII.ROOHCHCCOOICIIOROOHRHROCOOIHOR());
            if (var6 != null) {
               for (String var10 : var6) {
                  File var11 = new File(var4, var10);
                  this.availablePackList$v1_16_1
                     .children()
                     .add(
                        com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                           this.minecraft,
                           this.availablePackList$v1_16_1,
                           this,
                           var11,
                           var4,
                           null,
                           () -> this.lunar$availableResourcePacks$v1_16_1,
                           this.lunar$resourcePackFolderEntries$v1_16_1
                        )
                     );
               }
            }
         }

         var2.forEach(
            var3x -> {
               boolean var4x = false;
               PackEntry var5x = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 16
                  ? new PackEntry(this.minecraft, var1, var3x)
                  : new PackEntry(this.minecraft, var1, this, var3x);
               if (var3x.getCompatibility() == PackCompatibility.COMPATIBLE
                  || (Boolean)com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
                     .OIOCROCICCICIHRCCOOOIRICRHHCRO()
                     .ROOCCIOHHIRCRHHRHIHOHICORRHCRC()
                     .CHCHOIHOIHIOICCOHIROHOIRIOHORI()
                     .get()) {
                  if (var3x instanceof EntryBase) {
                     Pack var6x = ((EntryBase)var3x).pack;
                     File var7 = ICRCIICHCHRORCHIHHCRCCICRIIOII.OCHHHRRCORHOOIICIROCOCIORICCOH(var4, var6x.getId());
                     if (var7 != null) {
                        File var8 = var7.getParentFile();
                        if (var8 != var4) {
                           com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI var9 = this.lunar$resourcePackFolderEntries$v1_16_1
                              .get(var8);
                           if (var9 != null) {
                              var9.CROCIRCHHRIIIOHHRCHCCRCHCIRHHI().add(var5x);
                              var4x = true;
                           }
                        }
                     }
                  }

                  if (!var4x) {
                     var1.children().add(var5x);
                  }
               }
            }
         );

         for (PackEntry var14 : var1.children()) {
            if (var14 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI
               )
             {
               ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI)var14)
                  .OIRIROHOIHIOHIHRHHOICOIORHRRCI();
            }
         }

         this.lunar$availableResourcePacks$v1_16_1.clear();
         this.lunar$availableResourcePacks$v1_16_1.addAll(this.availablePackList$v1_16_1.children());
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI var13 = this.lunar$resourcePackFolderEntries$v1_16_1
            .get(var5);
         if (var13 != null) {
            var13.open();
         }
      }
   }

   @Unique
   private void lunar$rememberOpenFolder() {
      File var1;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         var1 = this.lunar$resourcePackFolderEntries$v1_21_9 == null ? null : this.lunar$findOpenFolder$v1_21_9();
      } else {
         var1 = this.lunar$resourcePackFolderEntries$v1_16_1 == null ? null : this.lunar$findOpenFolder$v1_16_1();
      }

      if (var1 != null) {
         this.lunar$openFolder = var1;
      }
   }

   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @Nullable
   private File lunar$findOpenFolder$v1_16_1() {
      for (PackEntry var3 : this.lunar$searchList$v1_16_1 != null ? this.lunar$searchList$v1_16_1 : this.availablePackList$v1_16_1.children()) {
         if (var3 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RCOORCCHCORROOCRICIICHHOIOROOI
            )
          {
            for (java.util.Map.Entry var5 : this.lunar$resourcePackFolderEntries$v1_16_1.entrySet()) {
               if (((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI)var5.getValue())
                     .CROCIRCHHRIIIOHHRCHCCRCHCIRHHI()
                     .get(0)
                  == var3) {
                  return (File)var5.getKey();
               }
            }
         }
      }

      return null;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @WrapWithCondition(
      method = {"populateLists$v1_21_9"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/packs/TransferableSelectionList_v1_21_9;updateList(Ljava/util/stream/Stream;Lnet/minecraft/client/gui/screens/packs/PackSelectionModel_v1_16_5$EntryBase;)V",
         ordinal = 1
      )}
   )
   private boolean lunar$onUpdateList$v1_21_9(
      TransferableSelectionList_v1_21_9 var1, Stream<net.minecraft.client.gui.screens.packs.PackSelectionModel_v1_16_5.Entry> var2, EntryBase var3
   ) {
      if (!this.lunar$isResourcePackScreen()) {
         return true;
      } else {
         File var4 = this.minecraft.resourcePackDirectory$v1_19_3.toFile();
         this.lunar$rememberOpenFolder();
         File var5 = this.lunar$openFolder;
         this.lunar$openFolder = null;
         this.lunar$resourcePackFolderEntries$v1_21_9.clear();
         ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.availablePackList$v1_21_9)
            .bridge$clearEntries();
         if (com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
               .OIOCROCICCICIHRCCOOOIRICRHHCRO()
               .ROOCCIOHHIRCRHHRHIHOHICORRHCRC()
               .isEnabled()
            && var4.exists()
            && var4.isDirectory()) {
            String[] var6 = var4.list(ICRCIICHCHRORCHIHHCRCCICRIIOII.ROOHCHCCOOICIIOROOHRHROCOOIHOR());
            if (var6 != null) {
               for (String var10 : var6) {
                  File var11 = new File(var4, var10);
                  ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.availablePackList$v1_21_9)
                     .bridge$addEntry(
                        com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                           this.minecraft,
                           this.availablePackList$v1_21_9,
                           this,
                           var11,
                           var4,
                           null,
                           () -> this.lunar$availableResourcePacks$v1_21_9,
                           this.lunar$resourcePackFolderEntries$v1_21_9
                        )
                     );
               }
            }
         }

         var2.forEach(
            var2x -> {
               boolean var3x = false;
               TransferableSelectionList_v1_21_9 var10002 = this.availablePackList$v1_21_9;
               Objects.requireNonNull(this.availablePackList$v1_21_9);
               net.minecraft.client.gui.screens.packs.TransferableSelectionList_v1_21_9.PackEntry var4x = new net.minecraft.client.gui.screens.packs.TransferableSelectionList_v1_21_9.PackEntry(
                  var10002, this.minecraft, this.availablePackList$v1_21_9, var2x
               );
               if (var2x.getCompatibility() == PackCompatibility.COMPATIBLE
                  || (Boolean)com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
                     .OIOCROCICCICIHRCCOOOIRICRHHCRO()
                     .ROOCCIOHHIRCRHHRHIHOHICORRHCRC()
                     .CHCHOIHOIHIOICCOHIROHOIRIOHORI()
                     .get()) {
                  if (var2x instanceof EntryBase) {
                     Pack var5x = ((EntryBase)var2x).pack;
                     File var6x = ICRCIICHCHRORCHIHHCRCCICRIIOII.OCHHHRRCORHOOIICIROCOCIORICCOH(var4, var5x.getId());
                     if (var6x != null) {
                        File var7 = var6x.getParentFile();
                        if (var7 != var4) {
                           com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH var8 = this.lunar$resourcePackFolderEntries$v1_21_9
                              .get(var7);
                           if (var8 != null) {
                              var8.CROCIRCHHRIIIOHHRCHCCRCHCIRHHI().add(var4x);
                              var3x = true;
                           }
                        }
                     }
                  }

                  if (!var3x) {
                     ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.availablePackList$v1_21_9)
                        .bridge$addEntry(var4x);
                  }
               }
            }
         );

         for (Entry var14 : this.availablePackList$v1_21_9.children()) {
            if (var14 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH
               )
             {
               ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH)var14)
                  .OIRIROHOIHIOHIHRHHOICOIORHRRCI();
            }
         }

         this.lunar$availableResourcePacks$v1_21_9.clear();
         List var13 = this.availablePackList$v1_21_9
            .children()
            .stream()
            .filter(var0 -> var0 instanceof net.minecraft.client.gui.screens.packs.TransferableSelectionList_v1_21_9.PackEntry)
            .map(var0 -> (net.minecraft.client.gui.screens.packs.TransferableSelectionList_v1_21_9.PackEntry)var0)
            .toList();
         this.lunar$availableResourcePacks$v1_21_9.addAll(var13);
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH var15 = this.lunar$resourcePackFolderEntries$v1_21_9
            .get(var5);
         if (var15 != null) {
            var15.open();
         }

         return false;
      }
   }

   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @Nullable
   private File lunar$findOpenFolder$v1_21_9() {
      for (Entry var3 : this.lunar$searchList$v1_21_9 != null ? this.lunar$searchList$v1_21_9 : this.availablePackList$v1_21_9.children()) {
         if (var3 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR
            )
          {
            for (java.util.Map.Entry var5 : this.lunar$resourcePackFolderEntries$v1_21_9.entrySet()) {
               if (((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH)var5.getValue())
                     .CROCIRCHHRIIIOHHRCHCCRCHCIRHHI()
                     .get(0)
                  == var3) {
                  return (File)var5.getKey();
               }
            }
         }
      }

      return null;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @ModifyExpressionValue(
      method = {"populateLists$v1_21_9"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/packs/PackSelectionModel_v1_16_5;getSelected()Ljava/util/stream/Stream;"
      )}
   )
   private Stream<net.minecraft.client.gui.screens.packs.PackSelectionModel_v1_16_5.Entry> lunar$hideLunarCosmeticsPack$v1_21_9(
      Stream<net.minecraft.client.gui.screens.packs.PackSelectionModel_v1_16_5.Entry> var1
   ) {
      return !this.lunar$isResourcePackScreen()
         ? var1
         : var1.filter(
            var0 -> {
               if (var0 instanceof EntryBase var1x
                  && com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     var1x.pack
                  )) {
                  return false;
               }

               return true;
            }
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 16,
      max = 32
   )
   @Inject(
      method = {"lambda$updateList$2$v1_19_4", "lambda$updateList$3$v1_20_5"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/List;add(Ljava/lang/Object;)Z"
      )},
      cancellable = true
   )
   private void lunar$hideLunarCosmeticsPack$v1_19_4(
      TransferableSelectionList_v1_16_1 var1, String var2, net.minecraft.client.gui.screens.packs.PackSelectionModel_v1_16_5.Entry var3, CallbackInfo var4
   ) {
      if (var1 == this.selectedPackList$v1_16_1
         && var3 instanceof EntryBase var5
         && com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var5.pack
         )) {
         var4.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 6
   )
   @Inject(
      method = {"lambda$updateList$3$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/List;add(Ljava/lang/Object;)Z"
      )},
      cancellable = true
   )
   private void lunar$hideLunarCosmeticsPack$v1_16_1(
      TransferableSelectionList_v1_16_1 var1, net.minecraft.client.gui.screens.packs.PackSelectionModel_v1_16_1.Entry var2, CallbackInfo var3
   ) {
      if (var1 == this.selectedPackList$v1_16_1
         && var2 instanceof net.minecraft.client.gui.screens.packs.PackSelectionModel_v1_16_1.EntryBase var4
         && com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var4.pack
         )) {
         var3.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 7,
      max = 14
   )
   @Inject(
      method = {"lambda$updateList$3$v1_16_5", "lambda$updateList$2$v1_17_0"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/List;add(Ljava/lang/Object;)Z"
      )},
      cancellable = true
   )
   private void lunar$hideLunarCosmeticsPack$v1_16_5(
      TransferableSelectionList_v1_16_1 var1, net.minecraft.client.gui.screens.packs.PackSelectionModel_v1_16_5.Entry var2, CallbackInfo var3
   ) {
      if (var1 == this.selectedPackList$v1_16_1
         && var2 instanceof EntryBase var4
         && com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var4.pack
         )) {
         var3.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({15})
   @Inject(
      method = {"lambda$updateList$3$v1_16_5", "lambda$updateList$2$v1_17_0"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/List;add(Ljava/lang/Object;)Z"
      )},
      cancellable = true
   )
   private void lunar$hideLunarCosmeticsPack$v1_19_3(
      TransferableSelectionList_v1_16_1 var1, net.minecraft.client.gui.screens.packs.PackSelectionModel_v1_16_5.Entry var2, CallbackInfo var3
   ) {
      if (var1 == this.selectedPackList$v1_16_1
         && var2 instanceof EntryBase var4
         && com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var4.pack
         )) {
         var3.cancel();
      }
   }

   @Unique
   private void lunar$discoverResourcePacks() {
      this.reload();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 15
   )
   @Inject(
      method = {"onClose"},
      at = {@At("RETURN")}
   )
   private void lunar$onClose(CallbackInfo var1) {
      if (this.lunar$isResourcePackScreen()) {
         if (this.minecraft != null) {
            this.minecraft.setScreen$v1_16_1(this.lastScreen$v1_16_1);
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   public boolean keyReleased$v1_21_9(KeyEvent var1) {
      Supplier var2 = () -> super.keyReleased$v1_21_9(var1);
      return this.lunar$keyReleased(var2);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   public boolean keyReleased$v1_16_1(int var1, int var2, int var3) {
      Supplier var4 = () -> super.keyReleased$v1_16_1(var1, var2, var3);
      return this.lunar$keyReleased(var4);
   }

   @Unique
   public boolean lunar$keyReleased(Supplier<Boolean> var1) {
      if (!this.lunar$isResourcePackScreen()) {
         return (Boolean)var1.get();
      } else {
         boolean var2 = (Boolean)var1.get();
         if (!this.lunar$searchField.getValue().isEmpty()) {
            this.lunar$updateSearchList();
         } else {
            this.lunar$clearSearchList();
         }

         return var2;
      }
   }

   @Unique
   private void lunar$clearSearchList() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         if (this.lunar$searchList$v1_21_9 != null) {
            ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.availablePackList$v1_21_9)
               .bridge$clearEntries();

            for (Entry var2 : this.lunar$searchList$v1_21_9) {
               ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.availablePackList$v1_21_9)
                  .bridge$addEntry(var2);
            }

            this.lunar$searchList$v1_21_9 = null;
         }
      } else if (this.lunar$searchList$v1_16_1 != null) {
         ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.availablePackList$v1_16_1)
            .bridge$clearEntries();

         for (PackEntry var4 : this.lunar$searchList$v1_16_1) {
            ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.availablePackList$v1_16_1)
               .bridge$addEntry(var4);
         }

         this.lunar$searchList$v1_16_1 = null;
      }
   }

   @Unique
   private void lunar$updateSearchList() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         if (this.lunar$searchList$v1_21_9 == null) {
            this.lunar$searchList$v1_21_9 = Lists.newArrayList(this.availablePackList$v1_21_9.children);
         }

         HashMap var1 = new HashMap();

         for (Entry var3 : this.lunar$searchList$v1_21_9) {
            if (var3 instanceof net.minecraft.client.gui.screens.packs.TransferableSelectionList_v1_21_9.PackEntry) {
               net.minecraft.client.gui.screens.packs.TransferableSelectionList_v1_21_9.PackEntry var4 = (net.minecraft.client.gui.screens.packs.TransferableSelectionList_v1_21_9.PackEntry)var3;
               if (!var1.containsKey(var4.pack.getTitle().getString())) {
                  if (var4 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR
                     )
                   {
                     var1.put(var4.pack.getTitle().getString(), var4);
                  } else {
                     String var5 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CIHOHRHCCIIHROIICOIICCHCHRHHOH.getTextWithoutFormattingCodes(
                        var4.pack.getTitle().getString()
                     );
                     String var6 = this.lunar$searchField.getValue();
                     var6 = OHCCHIOCOIOIOCOHICCOHHCRIOOOIR.RHRHROHCOHHOHRIHOOCIHHIOCCCCCR(var6);
                     String[] var7 = var5.split(" ");

                     for (String var11 : var7) {
                        var11 = OHCCHIOCOIOIOCOHICCOHHCRIOOOIR.RHRHROHCOHHOHRIHOOCIHHIOCCCCCR(var11);
                        if (var11.startsWith(var6)) {
                           var1.put(var4.pack.getTitle().getString(), var4);
                        }
                     }
                  }
               }
            }
         }

         ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.availablePackList$v1_21_9)
            .bridge$clearEntries();

         for (Entry var16 : var1.values()) {
            ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.availablePackList$v1_21_9)
               .bridge$addEntry(var16);
         }
      } else {
         if (this.lunar$searchList$v1_16_1 == null) {
            this.lunar$searchList$v1_16_1 = Lists.newArrayList(this.availablePackList$v1_16_1.children);
         }

         HashMap var12 = new HashMap();

         for (PackEntry var17 : this.lunar$searchList$v1_16_1) {
            String var19 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 6
               ? var17.pack$v1_16_1.getTitle().getString()
               : var17.pack$v1_16_5.getTitle().getString();
            if (!var12.containsKey(var19)) {
               if (var17 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RCOORCCHCORROOCRICIICHHOIOROOI
                  )
                {
                  var12.put(var19, var17);
               } else {
                  String var20 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CIHOHRHCCIIHROIICOIICCHCHRHHOH.getTextWithoutFormattingCodes(
                     var19
                  );
                  String var22 = this.lunar$searchField.getValue();
                  var22 = OHCCHIOCOIOIOCOHICCOHHCRIOOOIR.RHRHROHCOHHOHRIHOOCIHHIOCCCCCR(var22);
                  String[] var24 = var20.split(" ");

                  for (String var29 : var24) {
                     var29 = OHCCHIOCOIOIOCOHICCOHHCRIOOOIR.RHRHROHCOHHOHRIHOOCIHHIOCCCCCR(var29);
                     if (var29.startsWith(var22)) {
                        var12.put(var19, var17);
                     }
                  }
               }
            }
         }

         ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.availablePackList$v1_16_1)
            .bridge$clearEntries();

         for (PackEntry var18 : var12.values()) {
            ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.availablePackList$v1_16_1)
               .bridge$addEntry(var18);
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({6})
   public void tick() {
      super.tick();
      if (this.lunar$isResourcePackScreen()) {
         this.lunar$searchField.tick$v1_16_1();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 7,
      max = 18
   )
   @Inject(
      method = {"tick$v1_16_5()V"},
      at = {@At("HEAD")}
   )
   private void lunar$tick(CallbackInfo var1) {
      if (this.lunar$isResourcePackScreen()) {
         this.lunar$searchField.tick$v1_16_1();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 15
   )
   public void renderDirtBackground$v1_16_1(int var1) {
      if (!this.lunar$shouldRenderBackground()) {
         this.renderBackground$v1_16_1(new PoseStack());
      } else {
         super.renderDirtBackground$v1_16_1(var1);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({16})
   public void renderDirtBackground$v1_19_4(PoseStack var1) {
      if (!this.lunar$shouldRenderBackground()) {
         this.renderBackground$v1_16_1(var1);
      } else {
         super.renderDirtBackground$v1_19_4(var1);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 21
   )
   public void renderDirtBackground$v1_20_0(GuiGraphics var1) {
      if (!this.lunar$shouldRenderBackground()) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19) {
            this.renderTransparentBackground$v1_20_2(var1);
         } else {
            this.renderBackground$v1_20_0(var1);
         }
      } else {
         super.renderDirtBackground$v1_20_0(var1);
      }
   }

   @Unique
   private boolean lunar$shouldRenderBackground() {
      return !this.lunar$isResourcePackScreen()
         ? true
         : OHOIRHHIIHOICOHCOCICHIOHICCCOH.OHHCIORHRIIHICHIROOICRRCRHRHOC() == null
            || !(Boolean)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
               .CRHIIORHHIIHICHOCCHRRIRCCCCRRO()
               .ICOHHRHRROICHRHRIRHRHCIIHCHRRR()
               .get();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 21
   )
   @Inject(
      method = {"render$v1_16_1", "render$v1_20_0"},
      at = {@At("HEAD")}
   )
   private void lunar$preRender_v1_16_1(CallbackInfo var1) {
      this.lunar$preRender();
   }

   @Unique
   private void lunar$preRender() {
      boolean var1 = this.lunar$shouldRenderBackground();
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.availablePackList$v1_21_9).ext$setRenderBackgrounds(var1);
         ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.selectedPackList$v1_21_9).ext$setRenderBackgrounds(var1);
      } else {
         ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.availablePackList$v1_16_1).ext$setRenderBackgrounds(var1);
         ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.selectedPackList$v1_16_1).ext$setRenderBackgrounds(var1);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 16
   )
   @Inject(
      method = {"render$v1_16_1"},
      at = {@At("RETURN")}
   )
   private void lunar$onRender_v1_16_1(PoseStack var1, int var2, int var3, float var4, CallbackInfo var5) {
      this.lunar$renderAddedElements(null, var1, var2, var3);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 21
   )
   @Inject(
      method = {"render$v1_20_0"},
      at = {@At("RETURN")}
   )
   private void lunar$onRender_v1_20_0(GuiGraphics var1, int var2, int var3, float var4, CallbackInfo var5) {
      this.lunar$renderAddedElements((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1, var1.pose$v1_20_0(), var2, var3);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 35
   )
   public void render$v1_20_0(GuiGraphics var1, int var2, int var3, float var4) {
      this.lunar$preRender();
      super.render$v1_20_0(var1, var2, var3, var4);
      this.lunar$renderAddedElements((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1, (PoseStack)((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1).bridge$getPoseStack(), var2, var3);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   public void extractRenderState$v26_1(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      this.lunar$preRender();
      super.extractRenderState$v26_1(var1, var2, var3, var4);
      this.lunar$renderAddedElements((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1, (PoseStack)((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1).bridge$getPoseStack(), var2, var3);
   }

   @Unique
   private void lunar$renderAddedElements(CIORRIHHOHCOOOHRIIRORCORIIOIRH var1, PoseStack var2, int var3, int var4) {
      if (this.lunar$isResourcePackScreen()) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI var5 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCRRCCIOIOHIIICHIHRCOOHRORHIOI()
            .bridge$getRenderBuffers()
            .bridge$bufferSource();
         OOIOHIROHHHOCIRHHIIIRROOOCHOCR var6 = OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1)
            .OROIHROHIRIOOOCCICOOOICHRCOCHI(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var2
            )
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var5)
            .ORHIICHHOORORCHROCCICIIICCRHHI(com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR())
            .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
         var6.HOOICCCHRHCCCIOCHIHOIOCOIHIRII();
         var6.translate(0.0, 0.0, 10.0);
         byte var7 = 0;
         byte var8 = 0;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
            var7 = 11;
            var8 = 20;
         }

         if (this.lunar$shouldRenderBackground()) {
            short var9 = 200;
            byte var10 = 74;
            int var11 = this.width / 2 + 4 + var7;
            int var12 = this.height - 126 + var8;
            com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
               var6, (float)var11, (float)var12, (float)var9, (float)var10, -1879048192
            );
         }

         com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI var16 = new com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI(
            (double)var3, (double)var4
         );
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI var17 = var6.OHROIIIOCIRHIHCIOOICCHHCROCIII();

         for (IICORCHRCRCHRIRHCRRORIIRORCHCC var20 : this.lunar$components) {
            var20.OROIHROHIRIOOOCCICOOOICHRCOCHI(var17, var16, var20.OROIHROHIRIOOOCCICOOOICHRCOCHI(var16));
         }

         byte var19 = 30;
         byte var21 = 20;
         int var13 = this.width / 2 - 200 - var7;
         int var14 = this.height - 46 + var8;
         boolean var15 = var3 >= var13 && var3 <= var13 + 30 && var4 >= var14 && var4 <= var14 + 20;
         com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
            var6, this.lunar$rpggIcon, (float)var13, (float)var14, (float)var19, (float)var21, var15 ? -1 : -1342177281
         );
         var6.OROIHROHIRIOOOCCICOOOICHRCOCHI(1.0F, 1.0F, 1.0F, 1.0F);
         var6.HIOHCOOHCRRIRHIHIIRHCIHRCCOHHO();
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
            var6.OCIIRCIIRRIOCCHRHIICIIOROHCOCO().IRRCHCIRIRCOOOOHCROCCOOCROIIIH();
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 7
   )
   @Redirect(
      method = {"loadPackIcon$v1_16_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/platform/NativeImage;read(Ljava/io/InputStream;)Lcom/mojang/blaze3d/platform/NativeImage;"
      )}
   )
   private NativeImage lunar$onLoadPackIcon(InputStream var1, TextureManager var2, Pack var3) {
      try {
         int var4 = com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IHRIROIRHHCOIIOIHIRRCRROCOCHII();
         NativeImage var5 = NativeImage.read(var1);
         if (var5.getWidth() <= var4 && var5.getHeight() <= var4) {
            return var5;
         } else {
            com.moonsworth.lunar.client.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
               "MemoryFix", "Scaling resource pack icon from " + var5.getWidth() + " to " + var4, new Object[0]
            );
            NativeImage var6 = (NativeImage)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCHHRCIHCOHRRRRHCHRCCCROHICHIR()
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI)var5,
                  var4
               );
            var5.close();
            return var6;
         }
      } catch (Throwable var7) {
         throw var7;
      }
   }

   @Inject(
      method = {"onClose"},
      at = {@At("TAIL")}
   )
   private void lunar$onSelectPack(CallbackInfo var1) {
      if (this.lunar$isResourcePackScreen()) {
         com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               ORIRROORIIOOHHOHRIHCCRRHIORIOI.class,
               () -> new ORIRROORIIOOHHOHRIHCCRRHIORIOI(OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getSelectedResourcePack())
            );
      }
   }

   public void bridge$handlePackSwapList() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         this.lunar$searchList$v1_21_9 = Lists.newArrayList(this.availablePackList$v1_21_9.children);
      } else {
         this.lunar$searchList$v1_16_1 = Lists.newArrayList(this.availablePackList$v1_16_1.children);
      }
   }
}
