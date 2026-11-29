package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR;

import com.google.common.base.Objects;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.client.util.RRRHOHRCHOCHHCCIHCRRIOOHRICOCO;
import com.moonsworth.lunar.lib.adventure.text.TextComponent;
import com.moonsworth.lunar.lib.adventure.text.format.Style;
import java.util.concurrent.atomic.AtomicBoolean;
import net.minecraft.locale.Language;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.FormattedCharSink;
import org.jetbrains.annotations.NotNull;

public final class ORHIICHHOORORCHROCCICIIICCRHHI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR {
   public String RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1
   ) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 7
         ? CCCRIROROCORHRRIIOCIOHRCROIOHH(((Component)var1).getVisualOrderText$v1_16_5())
         : ((Component)var1).getContents$v1_16_1();
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR CRIRHCIHRHIIORRRCOIHOOHHIRIHOI(
      String var1
   ) {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIHCRCOOCCCCHHHOIHRICHRRIHCRHI()
         .OCRRCCIOIOHIIICHIHRCOOHRORHIOI(var1);
   }

   public String OROIHROHIRIOOOCCICOOOICHRCOCHI(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1
   ) {
      return CCCRIROROCORHRRIIOCIOHRCROIOHH((Component)var1);
   }

   public String RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(String var1, String var2) {
      Language var3 = Language.getInstance();
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 16) {
         return var3.getOrDefault$v1_19_4(var1, var2);
      } else {
         return var3.has(var1) ? var3.getOrDefault(var1) : var2;
      }
   }

   public static String CIHOHRHCCIIHROIICOIICCHCHRHHOH(Component var0) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 7 ? CCCRIROROCORHRRIIOCIOHRCROIOHH(var0.getVisualOrderText$v1_16_5()) : var0.getContents$v1_16_1();
   }

   public static String CCCRIROROCORHRRIIOCIOHRCROIOHH(Component var0) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 7 ? RCOORCCHCORROOCRICIICHHOIOROOI(var0.getVisualOrderText$v1_16_5()) : var0.getString();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 7
   )
   public static String CCCRIROROCORHRRIIOCIOHRCROIOHH(FormattedCharSequence var0) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI var1 = new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI();
      var0.accept(new ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1));
      return var1.getResult();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 7
   )
   public static String RCOORCCHCORROOCRICIICHHOIOROOI(FormattedCharSequence var0) {
      StringBuilder var1 = new StringBuilder();
      var0.accept((var1x, var2, var3) -> {
         var1.appendCodePoint(var3);
         return true;
      });
      return var1.toString();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 7
   )
   public static boolean RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(FormattedCharSequence var0) {
      AtomicBoolean var1 = new AtomicBoolean(false);
      var0.accept((var1x, var2, var3) -> {
         if (var2.getColor() != null && var2.getColor().name == null) {
            var1.set(true);
         }

         return true;
      });
      return var1.get();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 7
   )
   public static com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      final FormattedCharSink var0
   ) {
      return new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         
      ) {
         public boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(int var1, Style var2, int var3) {
            return var0.accept(
               var1,
               (net.minecraft.network.chat.Style)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asBridgeStyle(
                  var2
               ),
               var3
            );
         }
      };
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 7
   )
   @NotNull
   public static TextComponent CRRCORCHIOCRROCCCHRORCOORCCRCI(FormattedCharSequence var0) {
      if (var0 == null) {
         return com.moonsworth.lunar.lib.adventure.text.Component.empty();
      } else {
         StringBuilder var1 = new StringBuilder();
         RRRHOHRCHOCHHCCIHCRRIOOHRICOCO var2 = new RRRHOHRCHOCHHCCIHCRRIOOHRICOCO(null);
         RRRHOHRCHOCHHCCIHCRRIOOHRICOCO var3 = new RRRHOHRCHOCHHCCIHCRRIOOHRICOCO(null);
         var0.accept((var3x, var4, var5) -> {
            if (var3.value == null) {
               var3.value = com.moonsworth.lunar.lib.adventure.text.Component.text().build();
               var2.value = var4;
            }

            if (!Objects.equal(var4, var2.value)) {
               RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3, var1, (net.minecraft.network.chat.Style)var2.value);
               var2.value = var4;
            }

            var1.appendCodePoint(var5);
            return true;
         });
         RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3, var1, (net.minecraft.network.chat.Style)var2.value);
         return var3.value != null ? (TextComponent)var3.value : com.moonsworth.lunar.lib.adventure.text.Component.empty();
      }
   }

   private static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      RRRHOHRCHOCHHCCIHCRRIOOHRICOCO<TextComponent> var0, StringBuilder var1, net.minecraft.network.chat.Style var2
   ) {
      if (!var1.isEmpty()) {
         TextComponent var3 = (TextComponent)com.moonsworth.lunar.lib.adventure.text.Component.text(var1.toString())
            .style(
               com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asAdventureStyle(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI)var2
               )
            );
         var0.value = ((TextComponent)var0.value).append(var3);
         var1.setLength(0);
      }
   }

   public static record RHCIRCIHHHIORORHORCHCOIHCRHRHR() implements FormattedCharSink {
      private final com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR ICHHORIIHCCIIICCRCHRCIHHICIHOI;

      public RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1
      ) {
         this.ICHHORIIHCCIIICCRCHRCIHHICIHOI = var1;
      }

      public boolean accept(int var1, net.minecraft.network.chat.Style var2, int var3) {
         return this.ICHHORIIHCCIIICCRCHRCIHHICIHOI
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var1,
               com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asAdventureStyle(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI)var2
               ),
               var3
            );
      }

      public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR IHRRCICICIROOCOIROROCIICCCORII() {
         return this.ICHHORIIHCCIIICCRCHRCIHHICIHOI;
      }
   }
}
