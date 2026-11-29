package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.debug.DebugScreenEntries;

public final class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   private RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
   }

   public static boolean isVisible() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getGameSettings().bridge$getThirdPersonView() != 0) {
         return false;
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33
            ? Minecraft.getInstance().debugEntries$v1_21_9.isCurrentlyEnabled(DebugScreenEntries.THREE_DIMENSIONAL_CROSSHAIR)
            : OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getGameSettings().bridge$showDebugInfo()
               && !OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$isReducedDebugInfo();
      }
   }
}
