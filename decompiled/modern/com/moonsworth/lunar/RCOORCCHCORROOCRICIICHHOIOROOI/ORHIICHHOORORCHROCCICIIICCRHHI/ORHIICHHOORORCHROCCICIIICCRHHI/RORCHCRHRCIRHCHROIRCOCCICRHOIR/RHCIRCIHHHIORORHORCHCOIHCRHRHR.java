package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.network.BandwidthDebugMonitor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 19
)
@Mixin({BandwidthDebugMonitor.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Inject(
      method = {"onReceive"},
      at = {@At("RETURN")}
   )
   private void lunar$logBandwidth(int var1, CallbackInfo var2) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO().ICICCROHICHHRCORRCRORCCRROCCOH().isEnabled()) {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORRCROOCOCIORCIHHRRHCCCIOCROCH
            .ICIOORHRIRIRORIRCCHCRRRRHCRRRI(var1);
      }
   }
}
