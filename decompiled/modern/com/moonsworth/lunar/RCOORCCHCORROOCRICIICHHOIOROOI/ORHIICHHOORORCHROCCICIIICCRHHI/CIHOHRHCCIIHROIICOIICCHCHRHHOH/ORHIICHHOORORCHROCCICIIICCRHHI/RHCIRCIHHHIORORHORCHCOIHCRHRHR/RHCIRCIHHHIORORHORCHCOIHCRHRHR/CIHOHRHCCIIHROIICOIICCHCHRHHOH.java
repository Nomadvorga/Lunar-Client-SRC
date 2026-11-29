package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import lombok.Generated;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.FontDescription.Resource;
import net.minecraft.resources.Identifier;
import net.minecraft.util.FormattedCharSequence;

public final class CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   private static final char ORHROOCHHRORCOIHHICOHHIHCRICCO = '\ue000';
   private static final char HICIICIOCIRCOCCOHOCRCCCCRIOIHC = '\ue7ff';
   private static Style HOCIROICHHIHCHICHHCROHHHOCIHIO;

   public static boolean HORCHRCOROIIICCIOHHIOCOHHOHROC(int var0) {
      return var0 >= 57344 && var0 <= 59391;
   }

   public static int OOIOIICORIHOCCOIOORHOCRRROCHOR(String var0) {
      for (int var1 = 0; var1 < var0.length(); var1++) {
         if (HORCHRCOROIIICCIOHHIOCOHHOHROC(var0.charAt(var1))) {
            return var1;
         }
      }

      return -1;
   }

   public static FormattedCharSequence RHCIRCIHHHIORORHORCHCOIHCRHRHR(FormattedCharSequence var0) {
      return var1 -> var0.accept(
            (var1x, var2, var3) -> var1.accept(var1x, HORCHRCOROIIICCIOHHIOCOHHOHROC(var3) ? RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2) : var2, var3)
         );
   }

   public static FormattedCharSequence RORIHCCIRCROCCIHIHIHRICCROCCOC(String var0) {
      return RHCIRCIHHHIORORHORCHCOIHCRHRHR(FormattedCharSequence.forward(var0, Style.EMPTY));
   }

   private static Style RHCIRCIHHHIORORHORCHCOIHCRHRHR(Style var0) {
      if (var0 != Style.EMPTY) {
         return OROIHROHIRIOOOCCICOOOICHRCOCHI(var0);
      } else {
         if (HOCIROICHHIHCHICHHCROHHHOCIHIO == null) {
            HOCIROICHHIHCHICHHCROHHHOCIHIO = OROIHROHIRIOOOCCICOOOICHRCOCHI(Style.EMPTY);
         }

         return HOCIROICHHIHCHICHHCROHHHOCIHIO;
      }
   }

   private static Style OROIHROHIRIOOOCCICOOOICHRCOCHI(Style var0) {
      Style var1;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         var1 = var0.withFont$v1_21_9(Resource.newInstance((Identifier)RROHRHCCHOHRRRCIOHHIICIRHRICCC.CRRCORCHIOCRROCCCHRORCOORCCRCI("lunar", "emoji")));
      } else {
         var1 = var0.withFont$v1_16_1((Identifier)RROHRHCCHOHRRRCIOHHIICIRHRICCC.CRRCORCHIOCRROCCCHRORCOORCCRCI("lunar", "emoji"));
      }

      var1 = var1.withColor(ChatFormatting.WHITE);
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 28) {
         var1 = var1.withShadowColor$v1_21_4(0);
      }

      return var1;
   }

   @Generated
   private CIHOHRHCCIIHROIICOIICCHCHRHHOH() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }
}
