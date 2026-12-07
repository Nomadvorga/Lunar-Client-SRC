package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH;
import com.moonsworth.lunar.client.util.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;

public class OIHIOOCCCHCCROOIHIRCOIIRRRHRCC extends RRIIHIRHRCOROIRHHIRRIROHCOCRRH {
   public OIHIOOCCCHCCROOIHIRCOIIRRRHRCC(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var1,
      String var2
   ) {
      super(var1, var2);
      this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(
         com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.PLAYERS
      );
   }

   @Override
   public JsonElement provide() {
      JsonObject var1 = super.provide().getAsJsonObject();
      JsonArray var2 = new JsonArray();
      if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.HIRRCRCOOCOCCIIHOOIOCCIICIRROO() != null) {
         for (com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC var4 : OCCCRIOCCCOCOHHROCOICRIIHCICIC.HIRRCRCOOCOCCIIHOOIOCCIICIRROO()
            .bridge$getPlayerEntities()) {
            JsonObject var5 = new JsonObject();
            var5.addProperty(
               "name",
               com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.stripColor(
                        var4.bridge$getName()
                     )
                     .isBlank()
                  ? var4.bridge$getUniqueID().toString()
                  : var4.bridge$getName()
            );
            var5.addProperty("uuid", var4.bridge$getUniqueID().toString());
            var2.add(var5);
         }
      }

      if (!this.get().isEmpty() && !this.get().contains("-")) {
         String var7 = null;

         try {
            var7 = IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.ICRHICRHRIOHRORRIHIIHOIIROIOHC(Integer.parseInt(this.get()));
         } catch (Exception var6) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
               "Rewind", "Failed to get entity name for ID: %s %s", new Object[]{this.get(), var6.getMessage()}
            );
         }

         if (var7 == null) {
            var7 = "Entity";
         }

         String var9 = this.get();
         if (var9.length() > 3) {
            var9 = var9.substring(var9.length() - 3);
         }

         JsonObject var10 = new JsonObject();
         var10.addProperty("name", var7 + " (" + var9 + ")");
         var10.addProperty("uuid", this.get());
         var10.addProperty("noAvatar", true);
         var2.add(var10);
      }

      var1.add("players", var2);
      if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH() != null) {
         JsonObject var8 = new JsonObject();
         var8.addProperty(
            "name",
            com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.stripColor(
                     OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH().bridge$getName()
                  )
                  .isBlank()
               ? OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH().bridge$getUniqueID().toString()
               : OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH().bridge$getName()
         );
         var8.addProperty("uuid", OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH().bridge$getUniqueID().toString());
         var1.add("player", var8);
      }

      return var1;
   }
}
