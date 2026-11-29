package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.lunarclient.apollo.module.serverlink.ServerLinkModule;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORIRROORIIOOHHOHRIHCCRRHIORIOI;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.layouts.HeaderAndFooterLayout;
import net.minecraft.client.gui.layouts.LayoutElement;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.NotNull;

@OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 24
)
public final class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   private static final int IHCHRCICIOHRCOOOIRCOROOOOHOIHO = 64;
   private static final int OOOHRIRHOHRHRCIIHHHHCHCHROHICH = 10;
   private static final int CCIOIROICRRHCRIIIIHIRIRIOOOCOH = 8;

   public static int OHCRHIIRHOHIOHIOCHHOHRIROHRRHH() {
      return 82;
   }

   public static LayoutElement RHCIRCIHHHIORORHORCHCOIHCRHRHR(Screen var0, RROHRHCCHOHRRRCIOHHIICIRHRICCC var1) {
      return RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1, var0.width, OHCRHIIRHOHIOHIOCHHOHRIROHRRHH());
   }

   public static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(Screen var0, HeaderAndFooterLayout var1, Component var2, Font var3, Operation<Void> var4) {
      RROHRHCCHOHRRRCIOHHIICIRHRICCC var5 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
         .CRRCORCHIOCRROCCCHRORCOORCCRCI(ServerLinkModule.class)
         .map(var0x -> ((ORIRROORIIOOHHOHRIHCCRRHIORIOI)var0x).getResource())
         .orElse(null);
      if (var5 == null) {
         var4.call(new Object[]{var1, var2, var3});
      } else {
         int var6 = OHCRHIIRHOHIOHIOCHHOHRIROHRRHH();
         var1.setHeaderHeight(Math.max(var1.getHeaderHeight(), var6));
         var1.addToHeader$v1_20_2(RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var5, var0.width, var6), var0x -> {
         });
      }
   }

   private static LayoutElement RHCIRCIHHHIORORHORCHCOIHCRHRHR(final Screen var0, final RROHRHCCHOHRRRCIOHHIICIRHRICCC var1, int var2, int var3) {
      return (LayoutElement)(
         new AbstractWidget(0, 0, var2, var3, Component.empty$v1_19_pre()) {
            private void OROIHROHIRIOOOCCICOOOICHRCOCHI(CIORRIHHOHCOOOHRIIRORCORIIOIRH var1x) {
               HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO()
                  .bridge$getTextureManager()
                  .bridge$getTexture(var1);
               var2.bridge$setFilter(true, false);
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 28) {
                  RenderSystem.enableBlend$v1_16_1();
                  RenderSystem.defaultBlendFunc$v1_16_1();
               }

               int var3 = (var0.width - 64) / 2;
               int var4 = this.getY$v1_19_3() + 10;
               var1x.bridge$blit$v1_20_0(var1, var3, var4, 0, 0, 64, 64, 64, 64);
            }

            public void setFocused$v1_19_4(boolean var1x) {
            }

            public boolean isFocused$v1_19_4() {
               return false;
            }

            public void updateWidgetNarration$v1_19_3(@NotNull NarrationElementOutput var1x) {
            }

            public void renderWidget$v1_19_4(@NotNull PoseStack var1x, int var2, int var3, float var4) {
            }

            public void renderWidget$v1_20_0(@NotNull GuiGraphics var1x, int var2, int var3, float var4) {
               this.OROIHROHIRIOOOCCICOOOICHRCOCHI((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1x);
            }

            @OROIHROHIRIOOOCCICOOOICHRCOCHI(
               min = 36
            )
            public void extractWidgetRenderState$v26_1(@NotNull GuiGraphicsExtractor var1x, int var2, int var3, float var4) {
               this.OROIHROHIRIOOOCCICOOOICHRCOCHI((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1x);
            }
         }
      );
   }
}
