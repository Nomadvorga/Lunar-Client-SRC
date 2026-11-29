package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.mojang.blaze3d.vertex.PoseStack;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OHOICORIHCIHIRCCHHCIRHIIICOOIH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.spectator.SpectatorGui;
import net.minecraft.client.gui.spectator.SpectatorMenuItem;
import net.minecraft.client.gui.spectator.categories.SpectatorPage;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({SpectatorGui.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 16
   )
   @Shadow
   protected abstract void renderSlot$v1_16_1(PoseStack var1, int var2, int var3, float var4, float var5, SpectatorMenuItem var6);

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 35
   )
   @Shadow
   protected abstract void renderSlot$v1_20_0(GuiGraphics var1, int var2, int var3, float var4, float var5, SpectatorMenuItem var6);

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Shadow
   protected abstract void extractSlot$v26_1(GuiGraphicsExtractor var1, int var2, int var3, float var4, float var5, SpectatorMenuItem var6);

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 16
   )
   @Inject(
      method = {"renderPage$v1_16_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$renderCustomPage$v1_16_5(PoseStack var1, float var2, int var3, int var4, SpectatorPage var5, CallbackInfo var6) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var7 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IORORCHRIOCCIHOIOORIOOCOOICICI()
         .RHIHOCOROCOHIOOICOOOHIORHRHOOI();
      if (var7.isEnabled() && var7.OOOHHHIHROHIIHHHHHIIHORHOHHHIH()) {
         var6.cancel();
         ORHIICHHOORORCHROCCICIIICCRHHI var8 = new ORHIICHHOORORCHROCCICIIICCRHHI(
            OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
               .ORHIICHHOORORCHROCCICIIICCRHHI(
                  com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR()
               )
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCRRCCIOIOHIIICHIHRCOOHRORHIOI()
                     .bridge$getRenderBuffers()
                     .bridge$bufferSource()
               )
               .OROIHROHIRIOOOCCICOOOICHRCOCHI((CCCRIROROCORHRRIIOCIOHRCROIOHH)var1)
               .CHOOORROCOIIRRHCOHHHIIIRCIORCI()
         );
         OHOICORIHCIHIRCCHHCIRHIIICOOIH var9 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC();
         var9.OCOHRICHIOHHCRCHOOOCCHOCRRRHHO();
         int var10 = var3 - 91;
         var7.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var8, (float)var10, (float)var4, var5.getSelectedSlot(), var2);

         for (int var11 = 0; var11 < 9; var11++) {
            int var12 = (int)var7.OROIHROHIRIOOOCCICOOOICHRCOCHI((float)var10, var11);
            float var13 = var7.ORHIICHHOORORCHROCCICIIICCRHHI((float)var4, var11);
            this.renderSlot$v1_16_1(var1, var11, var12, var13, var2, var5.getItem(var11));
         }

         var9.CHCIOOCOHRIHCHCIOIOROHHOCROIRR();
      }
   }

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 35
   )
   @Inject(
      method = {"renderPage$v1_20_0"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$renderCustomPage$v1_20_0(GuiGraphics var1, float var2, int var3, int var4, SpectatorPage var5, CallbackInfo var6) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var7 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IORORCHRIOCCIHOIOORIOOCOOICICI()
         .RHIHOCOROCOHIOOICOOOHIORHRHOOI();
      if (var7.isEnabled() && var7.OOOHHHIHROHIIHHHHHIIHORHOHHHIH()) {
         var6.cancel();
         Object var8;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
            var8 = new CIHOHRHCCIIHROIICOIICCHCHRHHOH((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1);
         } else {
            var8 = new ORHIICHHOORORCHROCCICIIICCRHHI(
               OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
                  .ORHIICHHOORORCHROCCICIIICCRHHI(
                     com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR()
                  )
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1)
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR((RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var1.bufferSource$v1_20_0)
                  .OROIHROHIRIOOOCCICOOOICHRCOCHI((CCCRIROROCORHRRIIOCIOHRCROIOHH)var1.pose$v1_20_0)
                  .CHOOORROCOIIRRHCOHHHIIIRCIORCI()
            );
         }

         int var9 = var3 - 91;
         var7.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)var8,
            (float)var9,
            (float)var4,
            var5.getSelectedSlot(),
            var2
         );

         for (int var10 = 0; var10 < 9; var10++) {
            int var11 = (int)var7.OROIHROHIRIOOOCCICOOOICHRCOCHI((float)var9, var10);
            float var12 = var7.ORHIICHHOORORCHROCCICIIICCRHHI((float)var4, var10);
            this.renderSlot$v1_20_0(var1, var10, var11, var12, var2, var5.getItem(var10));
         }
      }
   }

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Inject(
      method = {"extractPage$v26_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$renderCustomPage$v26_1(GuiGraphicsExtractor var1, float var2, int var3, int var4, SpectatorPage var5, CallbackInfo var6) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var7 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IORORCHRIOCCIHOIOORIOOCOOICICI()
         .RHIHOCOROCOHIOOICOOOHIORHRHOOI();
      if (var7.isEnabled() && var7.OOOHHHIHROHIIHHHHHIIHORHOHHHIH()) {
         var6.cancel();
         CIHOHRHCCIIHROIICOIICCHCHRHHOH var8 = new CIHOHRHCCIIHROIICOIICCHCHRHHOH((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1);
         int var9 = var3 - 91;
         var7.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var8, (float)var9, (float)var4, var5.getSelectedSlot(), var2);

         for (int var10 = 0; var10 < 9; var10++) {
            int var11 = (int)var7.OROIHROHIRIOOOCCICOOOICHRCOCHI((float)var9, var10);
            float var12 = var7.ORHIICHHOORORCHROCCICIIICCRHHI((float)var4, var10);
            this.extractSlot$v26_1(var1, var10, var11, var12, var2, var5.getItem(var10));
         }
      }
   }
}
