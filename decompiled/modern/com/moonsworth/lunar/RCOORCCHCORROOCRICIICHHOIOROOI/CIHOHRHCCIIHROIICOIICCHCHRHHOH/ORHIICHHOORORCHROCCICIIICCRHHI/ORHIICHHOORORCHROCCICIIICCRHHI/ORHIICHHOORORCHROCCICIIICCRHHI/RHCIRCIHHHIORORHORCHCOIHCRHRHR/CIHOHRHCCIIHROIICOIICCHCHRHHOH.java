package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.moonsworth.lunar.client.util.CHCRRRHICORRHCHROCHIOHRROIRCRR;
import com.moonsworth.lunar.client.util.HHOCCRHIIHHCOCRHHCCICROIHRORCC;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Comparator;
import java.util.List;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.state.GuiElementRenderState;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.client.gui.render.state.ScreenArea;
import net.minecraft.client.gui.render.state.GuiRenderState.Node;
import net.minecraft.client.gui.render.state.pip.PictureInPictureRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 30,
   max = 35
)
@Mixin({GuiRenderState.class})
public class CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   @WrapOperation(
      method = {"navigateToAboveHighestElementWithIntersectingBounds"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/render/state/GuiRenderState;hasIntersection(Lnet/minecraft/client/gui/navigation/ScreenRectangle;Ljava/util/List;)Z"
      )}
   )
   private boolean lunar$skipHasIntersectionChecks(GuiRenderState var1, ScreenRectangle var2, List<? extends ScreenArea> var3, Operation<Boolean> var4) {
      return false;
   }

   @ModifyVariable(
      method = {"navigateToAboveHighestElementWithIntersectingBounds"},
      at = {@At(
         value = "STORE",
         ordinal = 1
      )}
   )
   private boolean lunar$doIntersection(boolean var1, @Local Node var2, @Local(argsOnly = true) ScreenRectangle var3) {
      return CHCRRRHICORRHCHROCHIOHRROIRCRR.ICOCIHIIIOICRHICCHHRCCIIORRRHC != null
         ? ((CRRCORCHIOCRROCCCHRORCOORCCRCI)var2).lunar$intersects(CHCRRRHICORRHCHROCHIOHRROIRCRR.ICOCIHIIIOICRHICCHHRCCIIORRRHC)
         : ((CRRCORCHIOCRROCCCHRORCOORCCRCI)var2)
            .lunar$intersects(HHOCCRHIIHHCOCRHHCCICROIHRORCC.HORHHICRICRIRORRRICCCOOHOHHIHI(var3.left(), var3.top(), var3.width(), var3.height()));
   }

   @Inject(
      method = {"findAppropriateNode"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$skipNavigate(ScreenArea var1, CallbackInfoReturnable<Boolean> var2) {
      if (CHCRRRHICORRHCHROCHIOHRROIRCRR.OHHCRIHCRRORHCRCOIRIRCRHCRRROR) {
         var2.setReturnValue(true);
      }
   }

   @ModifyVariable(
      method = {"sortElements"},
      at = {@At("HEAD")},
      argsOnly = true
   )
   private Comparator<GuiElementRenderState> lunar$replaceSortComparator(Comparator<GuiElementRenderState> var1) {
      return RHCIRCIHHHIORORHORCHCOIHCRHRHR.IIHOIRRCHCOIOIRHCORHRHIIOORIRH;
   }

   @Inject(
      method = {"submitPicturesInPictureState"},
      at = {@At("HEAD")}
   )
   private void lunar$capturePipTransform$v1_21_6(PictureInPictureRenderState var1, CallbackInfo var2) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HIRRCRHRCICRRCHRRIHROICHCCIRRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IORORCHRIOCCIHOIOORIOOCOOICICI()
         .OOHCHRCROIOCCCICIHCHORROHCCROR();
      if (var3.isEnabled()) {
         var3.CRHHIICHIHHRROHRRHCORCOHRCHCIO(var1);
      }
   }
}
