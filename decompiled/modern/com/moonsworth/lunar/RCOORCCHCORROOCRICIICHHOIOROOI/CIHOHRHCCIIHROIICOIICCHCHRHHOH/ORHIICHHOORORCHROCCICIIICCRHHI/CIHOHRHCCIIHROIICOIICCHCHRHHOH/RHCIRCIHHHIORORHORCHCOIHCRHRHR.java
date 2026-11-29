package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import net.minecraft.SharedConstants;
import net.minecraft.client.main.Main;
import net.minecraft.util.Util;
import net.minecraft.util.Util.OS_v1_16_1;
import net.minecraft.util.Util.OS_v1_21_11;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Group;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({Main.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 14,
      max = 15,
      inverted = true
   )
   @Inject(
      method = {"main([Ljava/lang/String;)V"},
      at = {@At("HEAD")}
   )
   @Group(
      name = "lunar.main.properties",
      min = 1,
      max = 1
   )
   private static void bridge$main(String[] var0, CallbackInfo var1) {
      bridge$init();
   }

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 14,
      max = 15
   )
   @Inject(
      method = {"run$v1_19_2"},
      at = {@At("HEAD")}
   )
   @Group(
      name = "lunar.main.properties",
      min = 1,
      max = 1
   )
   private static void bridge$main$properties$v1_19_2(String[] var0, boolean var1, CallbackInfo var2) {
      bridge$init();
   }

   @Unique
   private static void bridge$init() {
      System.setProperty("apple.awt.application.name", "Lunar Client");
      System.setProperty("jna.library.path", System.getProperty("java.library.path"));
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
         System.setProperty("java.awt.headless", Boolean.valueOf(Util.getPlatform$v1_21_11() == OS_v1_21_11.OSX).toString());
      } else {
         System.setProperty("java.awt.headless", Boolean.valueOf(Util.getPlatform$v1_16_1() == OS_v1_16_1.OSX).toString());
      }

      System.setProperty("gson.allowCapturingTypeVariables", "true");
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         SharedConstants.tryDetectVersion$v1_17_0();
      }

      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI()
      );
   }
}
