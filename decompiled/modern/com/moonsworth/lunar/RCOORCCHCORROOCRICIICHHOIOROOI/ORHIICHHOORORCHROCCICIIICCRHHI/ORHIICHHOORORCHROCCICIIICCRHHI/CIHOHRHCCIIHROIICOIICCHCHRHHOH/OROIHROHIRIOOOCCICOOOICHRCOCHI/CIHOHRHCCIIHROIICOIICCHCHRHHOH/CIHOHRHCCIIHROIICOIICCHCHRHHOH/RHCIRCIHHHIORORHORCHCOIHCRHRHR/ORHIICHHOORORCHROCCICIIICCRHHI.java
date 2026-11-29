package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.lunarclient.apollo.module.serverlink.ServerLinkModule;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORIRROORIIOOHHOHRIHCCRRHIORIOI;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.multiplayer.ServerLinksScreen;
import net.minecraft.client.gui.screens.multiplayer.ServerLinksScreen.LinkList;
import net.minecraft.client.gui.screens.multiplayer.ServerLinksScreen.LinkListEntry;
import net.minecraft.network.chat.Component;
import net.minecraft.server.ServerLinks.Entry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 24,
   max = 29
)
@Mixin({LinkList.class})
public class ORHIICHHOORORCHROCCICIIICCRHHI {
   @Inject(
      method = {"<init>(Lnet/minecraft/client/Minecraft;ILnet/minecraft/client/gui/screens/multiplayer/ServerLinksScreen;)V"},
      at = {@At("TAIL")}
   )
   private void apollo$appendServerLinks(Minecraft var1, int var2, ServerLinksScreen var3, CallbackInfo var4) {
      OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
         .CRRCORCHIOCRROCCCHRORCOORCCRCI(ServerLinkModule.class)
         .map(var0 -> ((ORIRROORIIOOHHOHRIHCCRRHIORIOI)var0).OHRCHICIRCCHCIRHORHRHHOIOOOOIR())
         .ifPresent(
            var2x -> {
               LinkList var3x = (LinkList)this;

               for (com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var5 : var2x) {
                  Entry var6 = Entry.custom((Component)CCCRIROROCORHRRIIOCIOHRCROIOHH.asBridge(var5.IHOCORIHHROHOIHCICIHOHIIHRHIHH()), var5.uri());
                  ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var3x)
                     .bridge$addEntry(LinkListEntry.newInstance(var3, var6));
               }
            }
         );
   }
}
