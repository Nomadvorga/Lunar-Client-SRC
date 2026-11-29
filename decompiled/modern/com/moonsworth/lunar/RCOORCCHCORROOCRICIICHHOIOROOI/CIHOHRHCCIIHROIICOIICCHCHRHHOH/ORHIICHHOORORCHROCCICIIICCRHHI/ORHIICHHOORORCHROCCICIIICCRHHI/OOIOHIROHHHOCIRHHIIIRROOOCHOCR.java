package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.mojang.blaze3d.vertex.PoseStack;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRORHCOICCROICICCIOHROHOCIROOR;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.MouseHandler;
import net.minecraft.client.MouseHandler.LastClick;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.events.AbstractContainerEventHandler;
import net.minecraft.client.gui.components.events.ContainerEventHandler;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.BookEditScreen;
import net.minecraft.client.gui.screens.inventory.SignEditScreen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.input.MouseButtonInfo;
import net.minecraft.client.renderer.CubeMap;
import net.minecraft.client.renderer.texture.CubeMapTexture;
import net.minecraft.client.renderer.texture.SimpleTexture;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({Screen.class})
public abstract class OOIOHIROHHHOCIRHHIIIRROOOCHOCR extends AbstractContainerEventHandler implements CRORHCOICCROICICCIOHROHOCIROOR, ContainerEventHandler {
   @Final
   @Shadow
   public List<GuiEventListener> children;
   @Shadow
   public int width;
   @Shadow
   public int height;
   @Final
   @Shadow
   public Font font;
   @Final
   @Shadow
   @Nullable
   public Minecraft minecraft;
   @Unique
   private boolean lunar$allowUserInput = false;
   @Unique
   private int lunar$inventoryScale = 0;
   @Unique
   private float lunar$inventoryScaleFactor = 1.0F;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 29
   )
   @Final
   @Shadow
   public static CubeMap CUBE_MAP$v1_20_5;
   @Unique
   private static RROHRHCCHOHRRRCIOHHIICIRHRICCC lunar$panoramaBaseLocation;

   @Shadow
   public abstract void init$v1_16_1(Minecraft var1, int var2, int var3);

   @Shadow
   public abstract void tick();

   @Shadow
   public abstract boolean keyPressed$v1_16_1(int var1, int var2, int var3);

   @Shadow
   public abstract void render$v1_16_1(PoseStack var1, int var2, int var3, float var4);

   @Shadow
   public abstract void renderWithTooltip$v1_20_0(GuiGraphics var1, int var2, int var3, float var4);

   @Shadow
   public abstract void renderWithTooltip$v1_19_3(PoseStack var1, int var2, int var3, float var4);

   @Shadow
   public static boolean hasShiftDown$v1_16_1() {
      return false;
   }

   @Shadow
   public static boolean hasControlDown$v1_16_1() {
      return false;
   }

   @Shadow
   public abstract void renderWithTooltipAndSubtitles$v1_21_9(GuiGraphics var1, int var2, int var3, float var4);

   @Shadow
   public abstract void init$v1_21_11(int var1, int var2);

   @Shadow
   public abstract void extractRenderStateWithTooltipAndSubtitles$v26_1(GuiGraphicsExtractor var1, int var2, int var3, float var4);

   public void bridge$drawScreen(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
      int var2,
      int var3,
      float var4
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         this.extractRenderStateWithTooltipAndSubtitles$v26_1(
            (GuiGraphicsExtractor)var1.OCIIRCIIRRIOCCHRHIICIIOROHCOCO().OIHOHRIOIHCCHHHRCHCHICOROORROI().orElseThrow(), var2, var3, var4
         );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         this.renderWithTooltipAndSubtitles$v1_21_9(
            (GuiGraphics)var1.OCIIRCIIRRIOCCHRHIICIIOROHCOCO().OIHOHRIOIHCCHHHRCHCHICOROORROI().orElseThrow(), var2, var3, var4
         );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 17) {
         this.renderWithTooltip$v1_20_0((GuiGraphics)var1.OCIIRCIIRRIOCCHRHIICIIOROHCOCO().OIHOHRIOIHCCHHHRCHCHICOROORROI().orElseThrow(), var2, var3, var4);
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

   public int bridge$getWidth() {
      return this.width;
   }

   public int bridge$getHeight() {
      return this.height;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @Inject(
      method = {"keyPressed$v1_16_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void webosr$keyPressed$v1_16_1(CallbackInfoReturnable<Boolean> var1) {
      if (com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OOIIOCIIIOCOIIOOICRCOIIICOCCOC()
            != null
         && com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OOIIOCIIIOCOIIOOICRCOIIICOCCOC()
            .OORIOCHCCCRRHCROCCHHCORRROOCIC()
         && this == (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39 ? this.minecraft.gui.screen$v26_2 : this.minecraft.screen$v1_16_1)) {
         var1.setReturnValue(false);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @Inject(
      method = {"keyPressed$v1_21_9"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void webosr$keyPressed$v1_21_9(CallbackInfoReturnable<Boolean> var1) {
      if (com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OOIIOCIIIOCOIIOOICRCOIIICOCCOC()
            != null
         && com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OOIIOCIIIOCOIIOOICRCOIIICOCCOC()
            .OORIOCHCCCRRHCROCCHHCORRROOCIC()
         && this == (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39 ? this.minecraft.gui.screen$v26_2 : this.minecraft.screen$v1_16_1)) {
         var1.setReturnValue(false);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   public boolean keyReleased$v1_21_9(KeyEvent var1) {
      return com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OOIIOCIIIOCOIIOOICRCOIIICOCCOC()
               != null
            && com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OOIIOCIIIOCOIIOOICRCOIIICOCCOC()
               .OORIOCHCCCRRHCROCCHHCORRROOCIC()
            && this == (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39 ? this.minecraft.gui.screen$v26_2 : this.minecraft.screen$v1_16_1)
         ? false
         : super.keyReleased$v1_21_9(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   public boolean keyReleased$v1_16_1(int var1, int var2, int var3) {
      return com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OOIIOCIIIOCOIIOOICRCOIIICOCCOC()
               != null
            && com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OOIIOCIIIOCOIIOOICRCOIIICOCCOC()
               .OORIOCHCCCRRHCROCCHHCORRROOCIC()
            && this == (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39 ? this.minecraft.gui.screen$v26_2 : this.minecraft.screen$v1_16_1)
         ? false
         : super.keyReleased$v1_16_1(var1, var2, var3);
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
         boolean var8 = var7 != null && var4 - var7.time < 250L && var7.screen == this && var6.lastClickButton$v1_21_9 == var3;
         this.mouseClicked$v1_21_9(new MouseButtonEvent((double)var1, (double)var2, new MouseButtonInfo(var3, 0)), var8);
         var6.lastClick$v1_21_11 = LastClick.newInstance(var4, (Screen)this);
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
         var3 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IHRIROIRHHCOIIOIHIRRCRROCOCHII(
            var3
         );
      }

      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         this.mouseReleased$v1_21_9(new MouseButtonEvent((double)var1, (double)var2, new MouseButtonInfo(var3, 0)));
      } else {
         this.mouseReleased$v1_16_1((double)var1, (double)var2, var3);
      }
   }

   public void bridge$mouseClickMove(int var1, int var2, int var3, long var4, double var6, double var8) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         var3 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IHRIROIRHHCOIIOIHIRRCRROCOCHII(
            var3
         );
      }

      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         this.mouseDragged$v1_21_9(new MouseButtonEvent((double)var1, (double)var2, new MouseButtonInfo(var3, 0)), var6, var8);
      } else {
         this.mouseDragged$v1_16_1((double)var1, (double)var2, var3, var6, var8);
      }
   }

   public boolean bridge$isShiftKeyDown() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 32 ? hasShiftDown$v1_16_1() : this.minecraft.hasShiftDown$v1_21_9();
   }

   public boolean bridge$isCtrlKeyDown() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 32 ? hasControlDown$v1_16_1() : this.minecraft.hasControlDown$v1_21_9();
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

   public boolean bridge$hasTextFieldFocused() {
      if (!(this instanceof SignEditScreen) && !(this instanceof BookEditScreen)) {
         for (GuiEventListener var2 : this.children) {
            if (var2 instanceof EditBox var3 && var3.focused) {
               return true;
            }
         }

         return false;
      } else {
         return true;
      }
   }

   public boolean bridge$hasWidgetAt(int var1, int var2) {
      for (GuiEventListener var4 : this.children) {
         if (var4.isMouseOver((double)var1, (double)var2)) {
            return true;
         }
      }

      return false;
   }

   public boolean bridge$allowUserInput() {
      return this.lunar$allowUserInput;
   }

   public void bridge$setAllowUserInput(boolean var1) {
      this.lunar$allowUserInput = var1;
   }

   public int bridge$getInventoryScale() {
      return this.lunar$inventoryScale;
   }

   public void bridge$setInventoryScale(int var1) {
      this.lunar$inventoryScale = var1;
   }

   public float bridge$getInventoryScaleFactor() {
      return this.lunar$inventoryScaleFactor;
   }

   public void bridge$setInventoryScaleFactor(float var1) {
      this.lunar$inventoryScaleFactor = var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22
   )
   public void bridge$setPanorama(RROHRHCCHOHRRRCIOHHIICIRHRICCC var1) {
      if (lunar$panoramaBaseLocation != var1) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
            if (this.minecraft != null) {
               CubeMap var9;
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
                  var9 = this.minecraft.gameRenderer.guiRenderer$v1_21_6.cubeMap$v26_1;
               } else {
                  var9 = this.minecraft.gameRenderer.getPanorama$v1_21_6().cubeMap;
               }

               ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var9)
                  .bridge$setLocation$v1_21_6((Identifier)var1);
               CubeMapTexture var11 = new CubeMapTexture(var9.location$v1_21_6);
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.RROOORCCHOCIOIOCHIICHRCOHORHOH()) {
                  OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO()
                     .bridge$getTextureManager()
                     .bridge$loadTexture(var1, (HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)var11);
                  lunar$panoramaBaseLocation = var1;
               }
            }
         } else {
            RROHRHCCHOHRRRCIOHHIICIRHRICCC[] var2 = this.lunar$createPanoramaArray(
               com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCOOCICOCIICCOOHHRRIRCOIOCIRHC()
            );
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 27) {
               for (int var3 = 0; var3 < CUBE_MAP$v1_20_5.images$v1_16_1.length; var3++) {
                  CUBE_MAP$v1_20_5.images$v1_16_1[var3] = (Identifier)var2[var3];
               }
            } else {
               ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)CUBE_MAP$v1_20_5)
                  .bridge$setSides$v1_21_4(List.of(var2));
            }

            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 28) {
               TextureManager var10 = Minecraft.getInstance().getTextureManager();

               for (RROHRHCCHOHRRRCIOHHIICIRHRICCC var7 : var2) {
                  Identifier var8 = (Identifier)var7;
                  var10.registerAndLoad$v1_21_4(var8, new SimpleTexture(var8));
               }
            }

            lunar$panoramaBaseLocation = var1;
         }
      }
   }

   @Unique
   private RROHRHCCHOHRRRCIOHHIICIRHRICCC[] lunar$createPanoramaArray(RROHRHCCHOHRRRCIOHHIICIRHRICCC var1) {
      RROHRHCCHOHRRRCIOHHIICIRHRICCC[] var2 = new RROHRHCCHOHRRRCIOHHIICIRHRICCC[6];

      for (int var3 = 0; var3 < 6; var3++) {
         var2[var3] = RROHRHCCHOHRRRCIOHHIICIRHRICCC.CRRCORCHIOCRROCCCHRORCOORCCRCI(var1.bridge$getDomain(), var1.bridge$getPath() + "_" + var3 + ".png");
      }

      return var2;
   }
}
