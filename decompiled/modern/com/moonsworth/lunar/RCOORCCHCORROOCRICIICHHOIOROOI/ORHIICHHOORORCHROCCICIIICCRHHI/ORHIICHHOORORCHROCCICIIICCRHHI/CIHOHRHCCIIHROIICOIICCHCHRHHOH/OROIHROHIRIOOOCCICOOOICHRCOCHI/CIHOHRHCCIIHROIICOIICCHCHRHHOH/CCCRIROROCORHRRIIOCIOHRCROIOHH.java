package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.TransferState;
import net.minecraft.client.multiplayer.resolver.ServerAddress;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ConnectScreen.class})
public abstract class CCCRIROROCORHRRIIOCIOHRCROIOHH {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15,
      max = 16
   )
   @Inject(
      method = {"startConnecting$v1_17_0"},
      at = {@At("HEAD")}
   )
   private static void lunar$setCurrentServer(Screen var0, Minecraft var1, ServerAddress var2, ServerData var3, CallbackInfo var4) {
      OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO()
         .bridge$setCurrentServer(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI)var3
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 21
   )
   @Inject(
      method = {"startConnecting$v1_20_0"},
      at = {@At("HEAD")}
   )
   private static void lunar$setCurrentServer(Screen var0, Minecraft var1, ServerAddress var2, ServerData var3, boolean var4, CallbackInfo var5) {
      OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO()
         .bridge$setCurrentServer(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI)var3
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22
   )
   @Inject(
      method = {"startConnecting$v1_20_5"},
      at = {@At("HEAD")}
   )
   private static void lunar$setCurrentServer(
      Screen var0, Minecraft var1, ServerAddress var2, ServerData var3, boolean var4, TransferState var5, CallbackInfo var6
   ) {
      OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO()
         .bridge$setCurrentServer(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI)var3
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15,
      max = 21
   )
   @WrapOperation(
      method = {"startConnecting$v1_17_0", "startConnecting$v1_20_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/ConnectScreen;connect$v1_19_3(Lnet/minecraft/client/Minecraft;Lnet/minecraft/client/multiplayer/resolver/ServerAddress;Lnet/minecraft/client/multiplayer/ServerData;)V"
      )}
   )
   private static void lunar$postEventConnect$v1_17_0(ConnectScreen var0, Minecraft var1, ServerAddress var2, ServerData var3, Operation<Void> var4) {
      lunar$connectEvent(var2, var3);
      var4.call(new Object[]{var0, var1, var2, var3});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22
   )
   @WrapOperation(
      method = {"startConnecting$v1_20_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/ConnectScreen;connect$v1_20_5(Lnet/minecraft/client/Minecraft;Lnet/minecraft/client/multiplayer/resolver/ServerAddress;Lnet/minecraft/client/multiplayer/ServerData;Lnet/minecraft/client/multiplayer/TransferState;)V"
      )}
   )
   private static void lunar$postEventConnect$v1_20_5(
      ConnectScreen var0, Minecraft var1, ServerAddress var2, ServerData var3, TransferState var4, Operation<Void> var5
   ) {
      lunar$connectEvent(var2, var3);
      var5.call(new Object[]{var0, var1, var2, var3, var4});
   }

   @Unique
   private static void lunar$connectEvent(ServerAddress var0, ServerData var1) {
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI.class,
            () -> {
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI var2 = new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  var0.getHost(), var0.getPort()
               );
               var2.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI)var1
               );
               return var2;
            }
         );
   }
}
