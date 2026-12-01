package com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.util.CROHIIIHCIROOIIIRHORHOIIHOICHO;

public class COIRICIRIIORIRCORHOHICHOHHHRHO implements CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
   public COIRICIRIIORIRCORHOHICHOHHHRHO() {
   }

   public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var1, Object var2, JsonObject var3) {
      if (var2 instanceof com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CCHCCRIHHCROOCROOIHHOOORCOOHIO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC
         )
       {
         CROHIIIHCIROOIIIRHORHOIIHOICHO.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH(var3, "options").ifPresent(var2x -> {
            JsonObject var3x = new JsonObject();
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("showBloodParticles", var2x, "enabled", var3x);
            JsonObject var4 = new JsonObject();
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("bloodMultiplier", var2x, "particleMultiplier", var4);
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("playerBloodParticles", var2x, var4);
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("entityBloodParticles", var2x, var4);
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("playBloodSound", var2x, var4);
            if (!var4.isEmpty()) {
               var3x.add("options", var4);
            }

            if (!var3x.isEmpty()) {
               var3.add("PARTICLE_CHANGER_BLOOD_CHILD", var3x);
            }
         });
      }
   }

   private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String var1, JsonObject var2, String var3, JsonObject var4) {
      if (var2.has(var1)) {
         var4.add(var3, var2.remove(var1));
      }
   }

   private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String var1, JsonObject var2, JsonObject var3) {
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, var2, var1, var3);
   }
}
