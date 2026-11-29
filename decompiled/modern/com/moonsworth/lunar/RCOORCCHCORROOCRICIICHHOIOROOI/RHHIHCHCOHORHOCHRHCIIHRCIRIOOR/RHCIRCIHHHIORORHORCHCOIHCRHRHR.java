package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import net.minecraft.client.KeyboardHandler;
import net.minecraft.client.Minecraft;

public class RHCIRCIHHHIORORHORCHCOIHCRHRHR
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RCOORCCHCORROOCRICIICHHOIOROOI {
   public String IHOCOIIIIHIRIIHCOHOIRHIIOOHCCO() {
      if (Minecraft.getInstance() != null) {
         KeyboardHandler var1 = Minecraft.getInstance().keyboardHandler;
         if (var1 != null) {
            return var1.getClipboard();
         }
      }

      return "";
   }

   public void RHCRHIRRCHRHCHHRIIRICOCOIIOCOO(String var1) {
      if (Minecraft.getInstance() != null) {
         KeyboardHandler var2 = Minecraft.getInstance().keyboardHandler;
         if (var2 != null) {
            var2.setClipboard(var1);
         }
      }
   }
}
