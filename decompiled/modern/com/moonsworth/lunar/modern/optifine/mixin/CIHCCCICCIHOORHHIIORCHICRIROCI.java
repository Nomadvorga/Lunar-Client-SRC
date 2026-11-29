package com.moonsworth.lunar.modern.optifine.mixin;

import java.util.Set;
import net.minecraft.client.Minecraft;
import net.optifine.gui.GuiScreenOF;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({Minecraft.class})
public class CIHCCCICCIHOORHHIIORCHICRIROCI {
   @Inject(
      method = {"run"},
      at = {@At("HEAD")}
   )
   public void impl$startGame(CallbackInfo var1) {
      try {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            new com.moonsworth.lunar.modern.optifine.wrapper.RCOORCCHCORROOCRICIICHHOIOROOI()
         );
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            new com.moonsworth.lunar.modern.optifine.wrapper.CCCRIROROCORHRRIIOCIOHRCROIOHH()
         );
         System.out.println("[Bridge] Using OptiFine wrapper");
      } catch (ClassNotFoundException var3) {
         System.out.println("[Bridge] Not using OptiFine wrapper");
      }
   }

   @Inject(
      method = {"run"},
      at = {@At(
         value = "HEAD",
         shift = Shift.AFTER,
         by = 3
      )}
   )
   private void lunar$blurMenusOptiFine(CallbackInfo var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.IROIOHIOOCRRCROHIRIOHIRRRRHCRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .CORRIRRHIRHIHHRCRRRRIHRIRHICOH();
      Set var3 = var2.HCCCIOHHHICHHRCOIRHHCCOHRCOOIR().HHHOIHCHRHRROCHIHRIOHICIIHICIO();
      var3.add(GuiScreenOF.class);
   }
}
