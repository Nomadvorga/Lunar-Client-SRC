package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OCHHHRRCORHOOIICIROCOCIORICCOH;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.nbt.TagParser_v1_16_1;
import net.minecraft.nbt.TagParser_v1_21_5;

public class RHCIRCIHHHIORORHORCHCOIHCRHRHR
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.OROIHROHIRIOOOCCICOOOICHRCOCHI IRROCCCCIRRCRCIHRRCOIOHCCOHHIH(
      String var1
   ) {
      try {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29
            ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)TagParser_v1_21_5.parseCompoundFully(
               var1
            )
            : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)TagParser_v1_16_1.parseTag(
               var1
            );
      } catch (CommandSyntaxException var3) {
         var3.printStackTrace();
         return null;
      }
   }
}
