package com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.HHIICHROIRHHCIRCIIOCOOHICCRIOC;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.HRCICCIHHCRCROOIHHCIIHRHOIHOOI;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.RHRIIIOICIOOICOHOIHHIIRORHORIR;
import com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.CRHICOOOCRHRIIHHOHHCRHICHIHROC;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public abstract class OHICCRROROHOORIOHHOIHIHHIRCOHC
   implements CIOOHHCHIIHOOIIRRIIHHRCOICOIOC,
   com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
   protected static Optional<HHIICHROIRHHCIRCIIOCOOHICCRIOC<?>> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HRCICCIHHCRCROOIHHCIIHRHOIHOOI var0, String var1, String var2) {
      com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HRCICCIHHCRCROOIHHCIIHRHOIHOOI var3 = com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
         .RCORCIHOIIRIHOIROIOCCCCHHOCHHC();

      Set var4 = switch (var0) {
         case GENERAL -> var3.IHHRIHHRIROIICHHCHHRHRHCRRICIR().IROOOHHROICCHORCICOCRCORHIRROH();
         case PERFORMANCE -> var3.OORCHCIHCOCHRCICHHIOIOHOHHIOOR().IROOOHHROICCHORCICOCRCORHIRROH();
         case CONTROLS -> var3.RICOOOICICRCRRIRCRRORORRCOOCOR().IROOOHHROICCHORCICOCRCORHIRROH();
         case FEATURE -> {
            Optional var5 = com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
               .HCHOCOCCCICHICOCHCCCORIOOHCIRI()
               .IROOOHHROICCHORCICOCRCORHIRROH()
               .stream()
               .filter(var1x -> var1x.getId().equals(var2))
               .findFirst();
            if (var5.isPresent()) {
               RHRIIIOICIOOICOHOIHHIIRORHORIR var6 = (RHRIIIOICIOOICOHOIHHIIRORHORIR)((com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC)var5.get())
                  .HRHHIHCRCCIORIOOIIHROOIIRHIOHH(CRHICOOOCRHRIIHHOHHCRHICHIHROC.ICIRCRIHROIOOORRIRRHOCRRICIICH);
               if (var6 == null) {
                  throw new IllegalArgumentException("Feature does not have options: " + var2);
               }

               yield var6.RRRIIIRIORHCIHRRORIRCOCHOCHRHC();
            } else {
               for (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC var7 : com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
                  .HCHOCOCCCICHICOCHCCCORIOOHCIRI()
                  .IROOOHHROICCHORCICOCRCORHIRROH()) {
                  if (var7.RCORHCHCCORHIOICHIHCOOHHHOOHHH(CRHICOOOCRHRIIHHOHHCRHICHIHROC.HCOORCHIRORROCCRIHRHCHOIOOHICC)) {
                     com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI var8 = (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI)var7.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(
                        CRHICOOOCRHRIIHHOHHCRHICHIHROC.HCOORCHIRORROCCRIHRHCHOIOOHICC
                     );
                     if (var8 != null) {
                        for (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC var10 : var8.getChildren()) {
                           if (var10.getId().equals(var2)) {
                              RHRIIIOICIOOICOHOIHHIIRORHORIR var11 = (RHRIIIOICIOOICOHOIHHIIRORHORIR)var10.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(
                                 CRHICOOOCRHRIIHHOHHCRHICHIHROC.ICIRCRIHROIOOORRIRRHOCRRICIICH
                              );
                              if (var11 == null) {
                                 throw new IllegalArgumentException("Feature does not have options: " + var2);
                              }

                              yield var11.RRRIIIRIORHCIHRRORIRCOCHOCHRHC();
                           }
                        }
                     }
                  }
               }

               throw new IllegalArgumentException("Feature not found: " + var2);
            }
         }
         case REWIND -> com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
            .IHHOORORHOHIOIORRIIRRIIIRHCIHO()
            .IROOOHHROICCHORCICOCRCORHIRROH();
      };
      return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var4, var1);
   }

   private static Optional<HHIICHROIRHHCIRCIIOCOOHICCRIOC<?>> OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Collection<HHIICHROIRHHCIRCIIOCOOHICCRIOC<?>> var0, String var1) {
      for (HHIICHROIRHHCIRCIIOCOOHICCRIOC var3 : var0) {
         if (!(var3 instanceof com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CRHICOOOCRHRIIHHOHHCRHICHIHROC)) {
            if (var3.getId().equals(var1)) {
               return Optional.of(var3);
            }

            List var4 = var3.getChildren();
            if (var4 != null && !var4.isEmpty()) {
               OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var4, var1);
            }
         }
      }

      return Optional.empty();
   }
}
