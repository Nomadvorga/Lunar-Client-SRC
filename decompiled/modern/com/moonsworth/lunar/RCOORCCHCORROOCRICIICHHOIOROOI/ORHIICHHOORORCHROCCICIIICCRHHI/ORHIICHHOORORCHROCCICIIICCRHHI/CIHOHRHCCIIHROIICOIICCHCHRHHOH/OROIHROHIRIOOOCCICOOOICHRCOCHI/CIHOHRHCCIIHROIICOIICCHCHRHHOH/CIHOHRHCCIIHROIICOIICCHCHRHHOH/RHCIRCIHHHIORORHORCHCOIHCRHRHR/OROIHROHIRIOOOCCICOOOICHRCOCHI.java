package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.llamalad7.mixinextras.sugar.Local;
import com.lunarclient.gameipc.browser.v1.OpenUrlRequest.Initiator;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRORHCOICCROICICCIOHROHOCIROOR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.client.util.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import java.net.URI;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Button.OnPress;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.multiplayer.ServerLinksScreen.LinkListEntry;
import net.minecraft.server.ServerLinks.Entry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 24,
   max = 29
)
@Mixin({LinkListEntry.class})
public class OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Shadow
   public AbstractWidget button;

   @ModifyArg(
      method = {"<init>(Lnet/minecraft/client/gui/screens/Screen;Lnet/minecraft/server/ServerLinks$Entry;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/components/Button;builder$v1_19_3(Lnet/minecraft/network/chat/Component;Lnet/minecraft/client/gui/components/Button$OnPress;)Lnet/minecraft/client/gui/components/Button$Builder;"
      )},
      index = 1
   )
   private OnPress lunar$allowChatPromptOff(OnPress var1, @Local(argsOnly = true) Screen var2, @Local(argsOnly = true) Entry var3) {
      return var2x -> {
         URI var3x = var3.link();
         String var4 = var3x.toString();
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var5 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO()
            .bridge$getGameSettings();
         if (var5.bridge$isChatLinks()) {
            if (var5.bridge$isChatPromptLinks()) {
               OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO()
                  .bridge$displayScreen(
                     com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.HOHCICRCRCCOIHRHIRCRROIORCCHII()
                        .RHCIRCIHHHIORORHORCHCOIHCRHRHR((CRORHCOICCROICICCIOHROHOCIROOR)var2, var4, var3x, false)
                  );
            } else {
               RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI(var4, Initiator.INITIATOR_UNSPECIFIED);
            }
         }
      };
   }
}
