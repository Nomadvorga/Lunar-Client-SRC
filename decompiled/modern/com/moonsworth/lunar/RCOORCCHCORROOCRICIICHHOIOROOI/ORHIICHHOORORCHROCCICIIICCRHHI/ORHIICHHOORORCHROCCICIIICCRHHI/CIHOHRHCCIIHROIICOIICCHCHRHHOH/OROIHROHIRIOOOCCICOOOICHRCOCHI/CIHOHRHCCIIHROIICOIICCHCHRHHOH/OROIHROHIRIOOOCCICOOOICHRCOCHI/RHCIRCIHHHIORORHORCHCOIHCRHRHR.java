package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.lunarclient.apollo.module.serverlink.ServerLinkModule;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORIRROORIIOOHHOHRIHCCRRHIORIOI;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.stream.Stream;
import net.minecraft.client.gui.screens.dialog.DialogConnectionAccess;
import net.minecraft.client.gui.screens.dialog.ServerLinksDialogScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.server.ServerLinks.Entry;
import net.minecraft.server.dialog.ActionButton;
import net.minecraft.server.dialog.ServerLinksDialog;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 30
)
@Mixin({ServerLinksDialogScreen.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Shadow
   private static ActionButton createDialogClickAction(ServerLinksDialog var0, Entry var1) {
      throw new AssertionError();
   }

   @ModifyReturnValue(
      method = {"createListActions(Lnet/minecraft/server/dialog/ServerLinksDialog;Lnet/minecraft/client/gui/screens/dialog/DialogConnectionAccess;)Ljava/util/stream/Stream;"},
      at = {@At("RETURN")}
   )
   private Stream<ActionButton> apollo$appendServerLinks(Stream<ActionButton> var1, ServerLinksDialog var2, DialogConnectionAccess var3) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
         .CRRCORCHIOCRROCCCHRORCOORCCRCI(ServerLinkModule.class)
         .map(var0 -> ((ORIRROORIIOOHHOHRIHCCRRHIORIOI)var0).OHRCHICIRCCHCIRHORHRHHOIOOOOIR())
         .filter(var0 -> !var0.isEmpty())
         .map(
            var2x -> Stream.concat(
                  var1,
                  var2x.stream()
                     .map(
                        var1xx -> createDialogClickAction(
                              var2, Entry.custom((Component)CCCRIROROCORHRRIIOCIOHRCROIOHH.asBridge(var1xx.IHOCORIHHROHOIHCICIHOHIIHRHIHH()), var1xx.uri())
                           )
                     )
               )
         )
         .orElse(var1);
   }
}
