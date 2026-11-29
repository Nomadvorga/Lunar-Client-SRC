package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import java.util.List;
import net.minecraft.client.gui.screens.inventory.AbstractSignEditScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 15
)
@Mixin({AbstractSignEditScreen.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 16
   )
   @ModifyArgs(
      method = {"removed"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/network/protocol/game/ServerboundSignUpdatePacket;<init>(Lnet/minecraft/core/BlockPos;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V"
      )}
   )
   private void lunar$onSignFinished$v1_19_3(Args var1) {
      String[] var2 = new String[]{(String)var1.get(1), (String)var1.get(2), (String)var1.get(3), (String)var1.get(4)};
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI.RCOORCCHCORROOCRICIICHHOIOROOI var3 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI.RCOORCCHCORROOCRICIICHHOIOROOI)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI.RCOORCCHCORROOCRICIICHHOIOROOI.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI.RCOORCCHCORROOCRICIICHHOIOROOI(
                  var2
               )
         );
      if (var3 != null) {
         var1.set(1, var2[0]);
         var1.set(2, var2[1]);
         var1.set(3, var2[2]);
         var1.set(4, var2[3]);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 39
   )
   @ModifyArgs(
      method = {"removed"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/network/protocol/game/ServerboundSignUpdatePacket;<init>(Lnet/minecraft/core/BlockPos;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V"
      )}
   )
   private void lunar$onSignFinished$v1_20_0(Args var1) {
      String[] var2 = new String[]{(String)var1.get(2), (String)var1.get(3), (String)var1.get(4), (String)var1.get(5)};
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI.RCOORCCHCORROOCRICIICHHOIOROOI var3 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI.RCOORCCHCORROOCRICIICHHOIOROOI)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI.RCOORCCHCORROOCRICIICHHOIOROOI.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI.RCOORCCHCORROOCRICIICHHOIOROOI(
                  var2
               )
         );
      if (var3 != null) {
         var1.set(2, var2[0]);
         var1.set(3, var2[1]);
         var1.set(4, var2[2]);
         var1.set(5, var2[3]);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @ModifyArg(
      method = {"removed"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/network/protocol/game/ServerboundSignUpdatePacket;<init>(Lnet/minecraft/core/BlockPos;Ljava/util/List;Lnet/minecraft/world/level/block/entity/SignTextSlot;)V"
      )},
      index = 1
   )
   private List<String> lunar$onSignFinished$v26_3(List<String> var1) {
      String[] var2 = var1.toArray(new String[0]);
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI.RCOORCCHCORROOCRICIICHHOIOROOI var3 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI.RCOORCCHCORROOCRICIICHHOIOROOI)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI.RCOORCCHCORROOCRICIICHHOIOROOI.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI.RCOORCCHCORROOCRICIICHHOIOROOI(
                  var2
               )
         );
      if (var3 != null) {
         var1 = List.of(var2);
      }

      return var1;
   }
}
