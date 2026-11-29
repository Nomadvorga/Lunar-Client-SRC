package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.gui.components.debug.DebugScreenEntries;
import net.minecraft.client.gui.components.debug.DebugScreenEntry;
import net.minecraft.client.gui.components.debug.DebugScreenEntryStatus;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 33
)
@Mixin({DebugScreenEntries.class})
public abstract class RORCHCRHRCIRHCHROIRCOCCICRHOIR {
   @Unique
   private static Identifier lunar$Turbo;

   @Shadow
   public static Identifier register(String var0, DebugScreenEntry var1) {
      return null;
   }

   @ModifyArgs(
      method = {"<clinit>"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/Map;of(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Map;"
      )}
   )
   private static void lunar$addDebugEntries(Args var0) {
      lunar$Turbo = register(
         "lunar_turbo",
         new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI()
      );
      lunar$addDebugEntries(var0, 1);
      lunar$addDebugEntries(var0, 3);
   }

   @Unique
   private static void lunar$addDebugEntries(Args var0, int var1) {
      Map var2 = (Map)var0.get(var1);
      HashMap var3 = new HashMap(var2);
      var3.put(lunar$Turbo, DebugScreenEntryStatus.IN_OVERLAY);
      var0.set(var1, var3);
   }
}
