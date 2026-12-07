package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;
import lombok.Generated;

public abstract class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC implements OOOIOHCCCRHHIIRHHIORRIOIRORICO {
   private final String CRHCRIOCICCIHHICHCHHCHOCOOOCOC;
   private final HHHIHHHCCHIORIOORIHOICHOORCOOR OOHCRORROCCRHORIRCOIICHORIOHRC;

   public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String var1, String var2) {
      this.CRHCRIOCICCIHHICHCHHCHOCOOOCOC = var1;
      this.OOHCRORROCCRHORIRCOIICHORIOHRC = var2 == null ? null : HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", var2);
   }

   public abstract List<ICOIIRIRRICCHHCCHRIHCHIROCOOHO<String, String>> HOOCIRHCIHOHCIRCCOIIHORHRICIHR();

   public List<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> OCRHHHROOCROHHCRCROHCCRRRCRCCC() {
      List var1 = this.HOOCIRHCIHOHCIRCCOIIHORHRICIHR();
      if (var1 != null && !var1.isEmpty()) {
         ArrayList var2 = new ArrayList();

         for (ICOIIRIRRICCHHCCHRIHCHIROCOOHO var4 : var1) {
            try {
               Collection var5 = this.HHOROIOROHOCRHCRCCCHORRCIORIRI((String)var4.RIHRHOHHOORHCHOOHICRRHRRCICCRI, (String)var4.ROHICRCORCHCHIIHHOROIORIRRCIIO);
               if (var5 != null) {
                  var2.addAll(var5);
               }
            } catch (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var6) {
               com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(
                  "Waypoints", "Failed to decode waypoint data from " + (String)var4.RIHRHOHHOORHCHOOHICRRHRRCICCRI + ": " + var6.getMessage(), new Object[0]
               );
            }
         }

         return var2;
      } else {
         return Collections.emptyList();
      }
   }

   public Collection<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> HHOROIOROHOCRHCRCCCHORRCIORIRI(
      @Nullable String var1, String var2
   ) {
      if (var2 != null && !var2.trim().isEmpty()) {
         try {
            Collection var3 = this.HIHIOORROORIICRIHCRIIHRRHIRHOR(var1, var2);
            return var3 != null ? var3 : Collections.emptyList();
         } catch (Exception var4) {
            throw new com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
               "Failed to decode waypoint data: " + var4.getMessage(), var4
            );
         }
      } else {
         return Collections.emptyList();
      }
   }

   protected abstract Collection<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> HIHIOORROORIICRIHCRIIHRRHIRHOR(
      @Nullable String var1, String var2
   );

   protected int parseInt(String var1, int var2) {
      try {
         return var1 != null ? Integer.parseInt(var1.trim()) : var2;
      } catch (NumberFormatException var4) {
         return var2;
      }
   }

   protected float CRRRHIIOROHIIOHRHHHRHOHIHCROHC(String var1, float var2) {
      try {
         return var1 != null ? Float.parseFloat(var1.trim()) : var2;
      } catch (NumberFormatException var4) {
         return var2;
      }
   }

   protected boolean parseBoolean(String var1, boolean var2) {
      if (var1 == null) {
         return var2;
      }

      String var3 = var1.trim().toLowerCase();

      return switch (var3) {
         case "true", "1", "yes", "enabled" -> true;
         case "false", "0", "no", "disabled" -> false;
         default -> var2;
      };
   }

   protected int ICRIROOHCRHHCHROORRCROOIOOROOI(String var1) {
      if (var1 == null) {
         return 0;
      } else {
         String var2 = var1.toLowerCase();
         if (var2.contains("nether") || var2.equals("-1")) {
            return -1;
         } else {
            return !var2.contains("end") && !var2.equals("1") ? 0 : 1;
         }
      }
   }

   protected String HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(String var1, boolean var2) {
      if (var1 != null && !var1.trim().isEmpty()) {
         String var3 = var1.trim();
         return var2 ? "mp:" + var3 : "sp:" + var3;
      } else {
         return var2 ? "mp:unknown" : "sp:unknown";
      }
   }

   public JsonElement provide() {
      JsonObject var1 = new JsonObject();
      var1.addProperty("name", this.CRHCRIOCICCIHHICHCHHCHOCOOOCOC);
      if (this.OOHCRORROCCRHORIRCOIICHORIOHRC != null) {
         var1.addProperty("icon", this.OOHCRORROCCRHORIRCOIICHORIOHRC.bridge$getPath());
      }

      return var1;
   }

   @Generated
   public String getName() {
      return this.CRHCRIOCICCIHHICHCHHCHOCOOOCOC;
   }

   public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC extends IOException {
      public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
      }

      public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String var1) {
         super(var1);
      }

      public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String var1, Throwable var2) {
         super(var1, var2);
      }
   }
}
