package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.lunarclient.apollo.module.serverlink.ServerLinkModule;
import com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORIRROORIIOOHHOHRIHCCRRHIORIOI;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.layouts.HeaderAndFooterLayout;
import net.minecraft.client.gui.layouts.LayoutElement;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.dialog.DialogScreen;
import net.minecraft.client.gui.screens.dialog.ServerLinksDialogScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 30
)
@Mixin({DialogScreen.class})
public class OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Shadow
   public Button warningButton;
   @Shadow
   public HeaderAndFooterLayout layout;

   @Inject(
      method = {"createTitleWithWarningButton"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void apollo$titleImageHeader(CallbackInfoReturnable<LayoutElement> var1) {
      if (this instanceof ServerLinksDialogScreen) {
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
            .CRRCORCHIOCRROCCCHRORCOORCCRCI(ServerLinkModule.class)
            .map(var0 -> ((ORIRROORIIOOHHOHRIHCCRRHIORIOI)var0).getResource())
            .ifPresent(
               var2 -> var1.setReturnValue(
                     com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                        (Screen)this, var2
                     )
                  )
            );
      }
   }

   @Inject(
      method = {"repositionElements$v1_19_4"},
      at = {@At("HEAD")}
   )
   private void apollo$expandHeaderForResource(CallbackInfo var1) {
      if (this instanceof ServerLinksDialogScreen) {
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
            .CRRCORCHIOCRROCCCHRORCOORCCRCI(ServerLinkModule.class)
            .map(var0 -> ((ORIRROORIIOOHHOHRIHCCRRHIORIOI)var0).getResource())
            .ifPresent(
               var1x -> this.layout
                     .setHeaderHeight(
                        Math.max(
                           this.layout.getHeaderHeight(),
                           com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OHCRHIIRHOHIOHIOCHHOHRIROHRRHH()
                        )
                     )
            );
      }
   }

   @WrapOperation(
      method = {"init"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/dialog/DialogScreen;addRenderableWidget$v1_17_0(Lnet/minecraft/client/gui/components/events/GuiEventListener;)Lnet/minecraft/client/gui/components/events/GuiEventListener;"
      )}
   )
   private GuiEventListener apollo$skipWarningButton(DialogScreen var1, GuiEventListener var2, Operation<GuiEventListener> var3) {
      return var1 instanceof ServerLinksDialogScreen
            && var2 == this.warningButton
            && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
               .CRRCORCHIOCRROCCCHRORCOORCCRCI(ServerLinkModule.class)
               .map(var0 -> ((ORIRROORIIOOHHOHRIHCCRRHIORIOI)var0).getResource())
               .isPresent()
         ? var2
         : (GuiEventListener)var3.call(new Object[]{var1, var2});
   }
}
