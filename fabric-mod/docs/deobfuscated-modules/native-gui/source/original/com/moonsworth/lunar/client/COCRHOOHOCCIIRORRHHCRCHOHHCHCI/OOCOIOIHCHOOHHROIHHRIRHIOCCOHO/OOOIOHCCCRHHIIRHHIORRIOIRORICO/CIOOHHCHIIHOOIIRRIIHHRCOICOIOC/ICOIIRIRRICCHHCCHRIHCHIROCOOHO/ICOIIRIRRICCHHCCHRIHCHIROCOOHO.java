package com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.COCRHOOHOCCIIRORRHHCRCHOHHCHCI;
import com.moonsworth.lunar.client.util.IOOIRIRICCIHRCHRIRIROHIRHICROH;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.webosr.javascript.CallbackJS;
import java.io.IOException;
import java.util.List;
import org.jetbrains.annotations.Nullable;

public class ICOIIRIRRICCHHCCHRIHCHIROCOOHO
   implements com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
   private static final COCRHOOHOCCIIRORRHHCRCHOHHCHCI ICHHRIIRCHICCRORHRCRIICOOHIICI = com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
      .IOIIOOIRRROHOCHOOROIHRHHCOHOIO();

   @Nullable
   public JsonElement IRHOORHHHHOHCCCHORHCICHIIHHCII() {
      return null;
   }

   public JsonElement provide() {
      JsonArray var1 = new JsonArray();

      for (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var3 : ICHHRIIRCHICCRORHRCRIICOOHIICI.OCRCCIHIICRRCOOIHIIIRIOCROIHOC()) {
         var1.add(var3.provide());
      }

      return var1;
   }

   @CallbackJS("searchForWaypoints")
   public static void RHCRHICCOIRRRIHOIHRIHRICHOCOCR() {
      OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII()
         .bridge$submit(
            () -> {
               for (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1 : ICHHRIIRCHICCRORHRCRIICOOHIICI.OCRCCIHIICRRCOOIHIIIRIOCROIHOC()) {
                  IOOIRIRICCIHRCHRIRIROHIRHICROH.COIRRRROHOIIRRIRCCRHIOIOCOHIHR()
                     .execute(
                        () -> {
                           JsonObject var1x = var1.provide().getAsJsonObject();

                           try {
                              JsonObject var2 = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1);
                              if (var2 != null) {
                                 var1x.add("decoded", var2);
                              }
                           } catch (Exception var3) {
                              com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(
                                 "Waypoints", var3.getMessage(), new Object[0]
                              );
                           }

                           com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COOHHOHROOCRICIRHRICICHOROCCRO()
                              .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
                                 com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COOHHOHROOCRICIRHRICICHOROCCRO()
                                    .CRIRHCOOICCCIICCCHHIOORIOHHOOR()
                                    .HORIHHOORIIHCIIOHCRRHHICORHOCR(),
                                 "waypoints:searchResult",
                                 var1x
                              );
                        }
                     );
               }
            }
         );
   }

   @CallbackJS("importWaypoints")
   public static String RHRIIICRIHOROIHCHHCRHIOIHRIIHO(String var0) {
      for (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var2 : ICHHRIIRCHICCRORHRCRIICOOHIICI.OCRCCIHIICRRCOOIHIIIRIOCROIHOC()) {
         if (var2.getName().equals(var0)) {
            JsonObject var3 = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var2);
            if (var3 != null) {
               return var3.toString();
            }
         }
      }

      return null;
   }

   private static JsonObject CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var0
   ) {
      try {
         List var1 = var0.OCRHHHROOCROHHCRCROHCCRRRCRCCC();
         JsonObject var2 = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC()
            .IOIIOOIRRROHOCHOOROIHRHHCOHOIO()
            .OOOIOHCCCRHHIIRHHIORRIOIRORICO(var1);
         JsonObject var3 = new JsonObject();
         OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().IOIIOOIRRROHOCHOOROIHRHHCOHOIO().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var3, var1);
         var3.add("context", var2);
         return var3;
      } catch (IOException var4) {
         var4.printStackTrace();
         return null;
      }
   }
}
