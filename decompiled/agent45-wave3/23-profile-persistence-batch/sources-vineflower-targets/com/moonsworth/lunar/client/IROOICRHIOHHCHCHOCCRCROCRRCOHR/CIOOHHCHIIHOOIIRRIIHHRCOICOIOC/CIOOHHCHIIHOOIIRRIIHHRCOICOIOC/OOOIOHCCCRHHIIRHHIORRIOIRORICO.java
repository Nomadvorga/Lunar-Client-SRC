package com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HHIICHROIRHHCIRCIIOCOOHICCRIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

public class OOOIOHCCCRHHIIRHHIORRIOIRORICO implements CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
   public OOOIOHCCCRHHIIRHHIORRIOIRORICO() {
   }

   public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var1, Object var2, JsonObject var3) {
      if (var2 instanceof CIOOHHCHIIHOOIIRRIIHHRCOICOIOC) {
         if (var3.has("options")) {
            var3 = var3.getAsJsonObject("options");
            if (var3.has("fullBright")) {
               try {
                  com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.valueOf(
                     var3.get("fullBright").getAsString()
                  );
               } catch (IllegalArgumentException | NullPointerException var5) {
                  return;
               }

               this.RRHICHRIRRRCORIIIOICHIOIROCCRO("", var3);
               this.RRHICHRIRRRCORIIIOICHIOIROCCRO("Shift", var3);
               this.RRHICHRIRRRCORIIIOICHIOIROCCRO("Control", var3);
               this.RRHICHRIRRRCORIIIOICHIOIROCCRO("Alt", var3);
            }
         }
      }
   }

   private void RRHICHRIRRRCORIIIOICHIOIROCCRO(String var1, JsonObject var2) {
      String var3 = "fullBright" + var1;
      if (var2.has(var3)) {
         String var4 = "fullBrightToggle" + var1;
         var2.add(var4, var2.remove(var3));
      }
   }
}
