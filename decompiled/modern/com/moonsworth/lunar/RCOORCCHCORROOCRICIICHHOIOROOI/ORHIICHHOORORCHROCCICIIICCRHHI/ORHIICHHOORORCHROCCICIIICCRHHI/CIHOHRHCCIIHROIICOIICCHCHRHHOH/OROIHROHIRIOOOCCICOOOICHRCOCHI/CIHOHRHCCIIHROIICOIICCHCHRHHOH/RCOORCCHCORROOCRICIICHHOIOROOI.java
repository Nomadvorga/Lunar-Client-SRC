package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.util.Optional;
import net.minecraft.network.Connection;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(
   targets = {"net.minecraft.client.gui.screens.ConnectScreen$1"}
)
public abstract class RCOORCCHCORROOCRICIICHHOIOROOI {
   @Unique
   private static boolean lunar$joinLock = false;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 14
   )
   @Redirect(
      method = {"run()V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/network/Connection;connectToServer$v1_17_0(Ljava/net/InetSocketAddress;Z)Lnet/minecraft/network/Connection;"
      )}
   )
   private Connection lunar$postEventConnect_v1_17(InetSocketAddress var1, boolean var2) {
      OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO()
         .bridge$submit(
            () -> com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI.class,
                     () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                           var1.getHostString(), var1.getPort()
                        )
                  )
         );
      return Connection.connectToServer$v1_17_0(var1, var2);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   @Redirect(
      method = {"run()V"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/net/InetAddress;getByName(Ljava/lang/String;)Ljava/net/InetAddress;"
      )}
   )
   private InetAddress lunar$run$getIpString(String var1, @Share("ip") LocalRef<String> var2) {
      try {
         lunar$joinLock = true;
         var2.set(var1);
         Optional var3 = com.moonsworth.lunar.client.IIHCRRRORCCHCOCRHOIHICRHROHRHO.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORICHHHIHRCRIHORRIRIRROOHOIRRO
            .OROIHROHIRIOOOCCICOOOICHRCOCHI(
               com.moonsworth.lunar.client.IIHCRRRORCCHCOCRHOIHICRHROHRHO.ORHIICHHOORORCHROCCICIIICCRHHI.CCICOIHRCOCHOCCIHHIIRHHOIOCRCO(var1)
            )
            .map(com.moonsworth.lunar.client.IIHCRRRORCCHCOCRHOIHICRHROHRHO.OROIHROHIRIOOOCCICOOOICHRCOCHI::COCHOIORCOROHRIORIIHCHRCHIRHRR);
         return var3.isEmpty() ? null : ((InetSocketAddress)var3.get()).getAddress();
      } catch (Throwable var4) {
         throw var4;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   @Redirect(
      method = {"run()V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/network/Connection;connectToServer$v1_16_1(Ljava/net/InetAddress;IZ)Lnet/minecraft/network/Connection;"
      )}
   )
   private Connection lunar$postEventConnect_v1_16(InetAddress var1, int var2, boolean var3, @Share("ip") LocalRef<String> var4) {
      OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO()
         .bridge$submit(
            () -> com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI.class,
                     () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                           (String)var4.get(), var2
                        )
                  )
         );
      return Connection.connectToServer$v1_16_1(var1, var2, var3);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   @Inject(
      method = {"run()V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/network/Connection;setListener$v1_16_1(Lnet/minecraft/network/PacketListener;)V"
      )}
   )
   private void lunar$run$setListener$disableJoinLock(CallbackInfo var1) {
      lunar$joinLock = false;
   }
}
