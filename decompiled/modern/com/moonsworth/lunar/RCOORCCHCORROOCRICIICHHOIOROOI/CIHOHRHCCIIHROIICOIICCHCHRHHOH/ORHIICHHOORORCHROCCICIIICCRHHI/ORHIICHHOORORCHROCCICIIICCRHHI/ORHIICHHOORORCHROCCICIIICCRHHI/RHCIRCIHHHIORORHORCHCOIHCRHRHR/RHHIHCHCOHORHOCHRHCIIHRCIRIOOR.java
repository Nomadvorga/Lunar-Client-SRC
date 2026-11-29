package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI;
import com.moonsworth.lunar.client.util.CHCRRRHICORRHCHROCHIOHRROIRCRR;
import com.moonsworth.lunar.client.util.HHOCCRHIIHHCOCRHHCCICROIHRORCC;
import java.util.function.Function;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.renderer.state.gui.GuiElementRenderState;
import net.minecraft.client.renderer.state.gui.GuiItemRenderState;
import net.minecraft.client.renderer.state.gui.GuiTextRenderState;
import net.minecraft.client.renderer.state.gui.ScreenArea;
import net.minecraft.client.renderer.state.gui.GuiRenderState.Node;
import net.minecraft.client.renderer.state.gui.pip.PictureInPictureRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 36
)
@Mixin({Node.class})
public class RHHIHCHCOHORHOCHRHCIIHRCIRIOOR implements CRRCORCHIOCRROCCCHRORCOORCCRCI {
   @Unique
   private final com.moonsworth.lunar.client.util.COHRCOHIIRHHOHOOICIHHHRIRRCHCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR lunar$tree = new com.moonsworth.lunar.client.util.COHRCOHIIRHHOHOOICIHHHRIRRCHCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR();

   @Override
   public boolean lunar$intersects(HHOCCRHIIHHCOCRHHCCICROIHRORCC var1) {
      return this.lunar$tree.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1);
   }

   @Unique
   private void lunar$addElm(ScreenArea var1) {
      if (CHCRRRHICORRHCHROCHIOHRROIRCRR.RIORCIIIHOHRCOHOHCHIHCIRRCIHRI) {
         ScreenRectangle var2 = var1.bounds();
         if (var2 != null) {
            this.lunar$tree
               .CCCRIROROCORHRRIIOCIOHRCROIOHH(
                  HHOCCRHIIHHCOCRHHCCICROIHRORCC.HORHHICRICRIRORRRICCCOOHOHHIHI(var2.position.x(), var2.position.y(), var2.width(), var2.height())
               );
         }
      }
   }

   @Inject(
      method = {"addItem"},
      at = {@At("TAIL")}
   )
   public void lunar$addItem(GuiItemRenderState var1, CallbackInfo var2) {
      this.lunar$addElm(var1);
   }

   @Inject(
      method = {"addGuiElement"},
      at = {@At("TAIL")}
   )
   public void lunar$addGuiElement(GuiElementRenderState var1, CallbackInfo var2) {
      this.lunar$addElm(var1);
   }

   @Inject(
      method = {"addText"},
      at = {@At("HEAD")}
   )
   private void lunar$recolorChromaText(GuiTextRenderState var1, CallbackInfo var2) {
      Function var3 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HHOHHCRCIOOIHIHHIOORHOIOHRHCHO();
      if (var3 != null && var1.ensurePrepared() instanceof IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var4) {
         var4.lunar$recolor(var3);
      }
   }

   @Inject(
      method = {"addText"},
      at = {@At("TAIL")}
   )
   public void lunar$addText(GuiTextRenderState var1, CallbackInfo var2) {
      this.lunar$addElm(var1);
   }

   @Inject(
      method = {"addPicturesInPictureState"},
      at = {@At("TAIL")}
   )
   public void lunar$addPIP(PictureInPictureRenderState var1, CallbackInfo var2) {
      this.lunar$addElm(var1);
   }
}
