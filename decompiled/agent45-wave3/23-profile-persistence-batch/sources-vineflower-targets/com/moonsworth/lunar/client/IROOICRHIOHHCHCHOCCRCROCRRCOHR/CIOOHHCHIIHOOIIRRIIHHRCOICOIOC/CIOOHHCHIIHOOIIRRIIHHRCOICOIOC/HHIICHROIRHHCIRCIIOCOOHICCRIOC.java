package com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HCCROCCCIOOCIORICICOICCCCIIIOI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import java.util.Objects;

public class HHIICHROIRHHCIRCIIOCOOHICCRIOC implements CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
   public HHIICHROIRHHCIRCIIOCOOHICCRIOC() {
   }

   public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var1, Object var2, JsonObject var3) {
      if (var2 instanceof CIOOHHCHIIHOOIIRRIIHHRCOICOIOC && var3.has("options")) {
         var3 = var3.getAsJsonObject("options");
         String var4 = "snaplookKey";
         if (var3.has(var4) && !var3.get(var4).isJsonNull()) {
            String var5 = "mode";
            String var6;
            if (var3.has(var5) && !var3.get(var5).isJsonNull()) {
               var6 = var3.get(var5).getAsString();
            } else {
               var6 = "ThirdPerson";
            }

            if (Objects.equals(var6, "Forward")) {
               var3.add("forwardPersonKey", var3.get(var4));
               var3.addProperty("thirdPersonKey", "KEY_NONE");
            } else {
               var3.add("thirdPersonKey", var3.get(var4));
               var3.addProperty("forwardPersonKey", "KEY_NONE");
            }
         }
      }
   }
}
