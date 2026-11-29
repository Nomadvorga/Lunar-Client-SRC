package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRROROCORRCIRRHIIORHICIRIHICIH;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.Option;
import net.minecraft.client.Options;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 11
)
@Mixin({Option.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   @Inject(
      method = {"lambda$static$39(Lnet/minecraft/client/Options;Ljava/lang/Double;)V", "method_18547"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/Options;gamma:D",
         opcode = 181
      )}
   )
   private static void lunar$onGammaChanged$v1_17_0(Options var0, Double var1, CallbackInfo var2) {
      changed();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 6
   )
   @Inject(
      method = {"lambda$static$31(Lnet/minecraft/client/Options;Ljava/lang/Double;)V", "method_18547"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/Options;gamma:D",
         opcode = 181
      )}
   )
   private static void lunar$onGammaChanged$v1_16_1(Options var0, Double var1, CallbackInfo var2) {
      changed();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7,
      min = 7
   )
   @Inject(
      method = {"lambda$static$37(Lnet/minecraft/client/Options;Ljava/lang/Double;)V", "method_18547"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/Options;gamma:D",
         opcode = 181
      )}
   )
   private static void lunar$onGammaChanged$v1_16_5(Options var0, Double var1, CallbackInfo var2) {
      changed();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 6
   )
   @Inject(
      method = {"lambda$static$96(Lnet/minecraft/client/Options;Ljava/lang/Boolean;)V", "method_18552"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/Options;reducedDebugInfo:Z",
         opcode = 181
      )}
   )
   private static void lunar$onReducedDebugInfoChanged$v1_16_1(Options var0, Boolean var1, CallbackInfo var2) {
      com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ROHORORCRIORIRRIICORCIRHRCIIRI();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 7,
      max = 7
   )
   @Inject(
      method = {"lambda$static$104(Lnet/minecraft/client/Options;Ljava/lang/Boolean;)V", "method_18552"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/Options;reducedDebugInfo:Z",
         opcode = 181
      )}
   )
   private static void lunar$onReducedDebugInfoChanged$v1_16_5(Options var0, Boolean var1, CallbackInfo var2) {
      com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ROHORORCRIORIRRIICORCIRHRCIIRI();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 9
   )
   @Inject(
      method = {"lambda$static$119(Lnet/minecraft/client/Options;Lnet/minecraft/client/Option;Ljava/lang/Boolean;)V", "method_18552"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/Options;reducedDebugInfo:Z",
         opcode = 181
      )}
   )
   private static void lunar$onReducedDebugInfoChanged$v1_17_0(Options var0, Option var1, Boolean var2, CallbackInfo var3) {
      com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ROHORORCRIORIRRIICORCIRHRCIIRI();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 10,
      max = 11
   )
   @Inject(
      method = {"lambda$static$133(Lnet/minecraft/client/Options;Lnet/minecraft/client/Option;Ljava/lang/Boolean;)V", "method_18552"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/Options;reducedDebugInfo:Z",
         opcode = 181
      )}
   )
   private static void lunar$onReducedDebugInfoChanged$v1_18_1(Options var0, Option var1, Boolean var2, CallbackInfo var3) {
      com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ROHORORCRIORIRRIICORCIRHRCIIRI();
   }

   @Unique
   private static void changed() {
      if (!com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RCHHOIRCRORIIHRHHHORHIRHCCRHIC
         )
       {
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .HHIICIROICOIIIORORCHOIHIHRRIRH()
            .RRHOHROHIHHHOCIHRCIIORHHCRHCCC();
      }
   }
}
