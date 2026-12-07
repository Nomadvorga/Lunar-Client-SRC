package com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.annotations.SerializedName;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.OHICCRROROHOORIOHHOIHIHHIRCOHC.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.COCRHOOHOCCIIRORRHHCRCHOHHCHCI;
import com.moonsworth.lunar.client.util.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.webosr.javascript.CallbackJS;
import java.io.File;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.commons.io.FileUtils;
import org.jetbrains.annotations.Nullable;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
   implements com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
   private static final String OHIRHRIHIICIIRRCRIOHIRRHHRHROH = "lcwaypoint";

   @Override
   public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var1,
      int var2,
      int var3,
      int var4,
      int var5
   ) {
      if (var1 == com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_V
         && com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.isCtrlKeyDown()
         && var4 == 0) {
         HOIRRRHCOHHICIHIOROCICCIIIRCIH();
      }
   }

   @CallbackJS("copyWaypoints")
   public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC[] var0) {
      AtomicInteger var1 = new AtomicInteger();
      JsonObject var2 = new JsonObject();
      JsonObject var3 = new JsonObject();
      var2.add("waypoints", var3);

      for (CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var7 : var0) {
         HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(var7.ICCIRRROIIICOICCHOCOROCCIIHICH, var7.IHIHOHIICRROIOIHIHHIRORHHIHHHR, var7.CHCIIRRHRRCOIIRORCIIIIRRHCHHIR)
            .ifPresent(var2x -> {
               var1.getAndIncrement();
               OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().IOIIOOIRRROHOCHOOROIHRHHCOHOIO().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var3, var2x);
            });
      }

      HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.HRRRRRORHOHOHHHROCOIOOIIOHICCR(var2.toString());
      if (var1.get() == 0) {
         OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC()
            .CHHCCRHIOIIHOHIOHRHIIHHRIRICOI()
            .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RRHICHRIRRRCORIIIOICHIOIROCCRO.ERROR, "Could not find waypoints to copy!");
      } else if (var1.get() == 1) {
         OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC()
            .CHHCCRHIOIIHOHIOHRHIIHHRIRICOI()
            .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
               RRHICHRIRRRCORIIIOICHIOIROCCRO.SUCCESS, "Copied waypoint", "You can import this waypoint from the waypoint UI dropdown or by pressing CTRL + V"
            );
      } else {
         OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC()
            .CHHCCRHIOIIHOHIOHRHIIHHRIRICOI()
            .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
               RRHICHRIRRRCORIIIOICHIOIROCCRO.SUCCESS,
               "Copied " + var1 + " waypoints",
               "You can import these waypoints from the waypoint UI dropdown or by pressing CTRL + V"
            );
      }
   }

   @CallbackJS("exportWaypoints")
   public static void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC[] var0) {
      AtomicInteger var1 = new AtomicInteger();
      JsonObject var2 = new JsonObject();
      JsonObject var3 = new JsonObject();
      var2.add("waypoints", var3);

      for (CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var7 : var0) {
         HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(var7.ICCIRRROIIICOICCHOCOROCCIIHICH, var7.IHIHOHIICRROIOIHIHHIRORHHIHHHR, var7.CHCIIRRHRRCOIIRORCIIIIRRHCHHIR)
            .ifPresent(var2x -> {
               var1.getAndIncrement();
               OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().IOIIOOIRRROHOCHOOROIHRHHCOHOIO().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var3, var2x);
            });
      }

      if (var3.isEmpty()) {
         OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC()
            .CHHCCRHIOIIHOHIOHRHIIHHRIRICOI()
            .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RRHICHRIRRRCORIIIOICHIOIROCCRO.ERROR, "Could not find waypoints to export!");
      } else {
         String var9 = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
         File var10 = com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(
            "Save Waypoints", new File("export-" + var9), "lcwaypoint", new String[]{"lcwaypoint"}
         );
         if (var10 != null) {
            try {
               String var11 = var10.getPath();
               if (!var11.toLowerCase().endsWith(".lcwaypoint")) {
                  var10 = new File(var11 + ".lcwaypoint");
               }

               FileUtils.write(var10, var2.toString(), Charset.defaultCharset());
               OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC()
                  .CHHCCRHIOIIHOHIOHRHIIHHRIRICOI()
                  .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RRHICHRIRRRCORIIIOICHIOIROCCRO.SUCCESS, "Successfully exported waypoints!");
            } catch (Exception var8) {
               OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC()
                  .CHHCCRHIOIIHOHIOHRHIIHHRIRICOI()
                  .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RRHICHRIRRRCORIIIOICHIOIROCCRO.ERROR, "Failed to export waypoints!");
            }
         }
      }
   }

   @CallbackJS("importWaypointsFromClipboard")
   public static String ROOOIOICOHRIROROHORRORROORHHIC() {
      String var0 = HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.ORRCRRRRIHOORHIHIOCRRCHIHOCCHI();
      if (var0 != null && !var0.isEmpty()) {
         try {
            List var6 = ICOIIRIRRICCHHCCHRIHCHIROCOOHO(JsonParser.parseString(var0).getAsJsonObject(), false);
            return OHICCRROROHOORIOHHOIHIHHIRCOHC(var6);
         } catch (Exception var5) {
            for (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var2 : OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC()
               .IOIIOOIRRROHOCHOOROIHRHHCOHOIO()
               .OCRCCIHIICRRCOOIHIIIRIOCROIHOC()) {
               try {
                  Collection var3 = var2.HHOROIOROHOCRHCRCCCHORRCIORIRI(null, var0);
                  if (var3 != null && !var3.isEmpty()) {
                     return OHICCRROROHOORIOHHOIHIHHIRCOHC(var3);
                  }
               } catch (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var4) {
               }
            }
         }
      }

      OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC()
         .CHHCCRHIOIIHOHIOHRHIIHHRIRICOI()
         .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RRHICHRIRRRCORIIIOICHIOIROCCRO.ERROR, "Failed to import waypoints from clipboard!");
      return null;
   }

   private static String OHICCRROROHOORIOHHOIHIHHIRCOHC(
      Collection<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> var0
   ) {
      JsonObject var1 = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().IOIIOOIRRROHOCHOOROIHRHHCOHOIO().OOOIOHCCCRHHIIRHHIORRIOIRORICO(var0);
      JsonObject var2 = new JsonObject();
      JsonObject var3 = new JsonObject();
      OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().IOIIOOIRRROHOCHOOROIHRHHCOHOIO().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var3, var0);
      var2.add("waypoints", var3);
      var2.add("context", var1);
      return var2.toString();
   }

   @CallbackJS("saveImportedWaypoints")
   public static void OOCRIOHHROORORHHROHOCRIOOICHRR(String var0) {
      if (var0 != null) {
         try {
            ICOIIRIRRICCHHCCHRIHCHIROCOOHO(JsonParser.parseString(var0).getAsJsonObject(), true);
         } catch (Exception var2) {
            var2.printStackTrace();
            OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC()
               .CHHCCRHIOIIHOHIOHRHIIHHRIRICOI()
               .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RRHICHRIRRRCORIIIOICHIOIROCCRO.ERROR, "Failed to import waypoint(s) from clipboard.");
         }
      }
   }

   @CallbackJS("importWaypointsFromFile")
   public static String RCHHRCORRRHHHRHHROOHOOHRHCIHOC() {
      File var0 = com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         "Select Waypoints File", null, "lcwaypoint", new String[]{"lcwaypoint"}
      );
      if (var0 != null && var0.exists()) {
         try {
            String var1 = FileUtils.readFileToString(var0, Charset.defaultCharset());
            List var2 = ICOIIRIRRICCHHCCHRIHCHIROCOOHO(JsonParser.parseString(var1).getAsJsonObject(), false);
            return OHICCRROROHOORIOHHOIHIHHIRCOHC(var2);
         } catch (Exception var3) {
         }
      }

      OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC()
         .CHHCCRHIOIIHOHIOHRHIIHHRIRICOI()
         .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RRHICHRIRRRCORIIIOICHIOIROCCRO.ERROR, "Failed to import waypoints from file!");
      return null;
   }

   @CallbackJS("pasteWaypoint")
   public static void HOIRRRHCOHHICIHIOROCICCIIIRCIH() {
      String var0 = HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.ORRCRRRRIHOORHIHIOCRRCHIHOCCHI();
      if (var0 != null) {
         try {
            ICOIIRIRRICCHHCCHRIHCHIROCOOHO(JsonParser.parseString(var0).getAsJsonObject(), true);
         } catch (Exception var2) {
            OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC()
               .CHHCCRHIOIIHOHIOHRHIIHHRIRICOI()
               .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RRHICHRIRRRCORIIIOICHIOIROCCRO.ERROR, "Failed to import waypoint(s) from clipboard.");
         }
      }
   }

   private static List<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> ICOIIRIRRICCHHCCHRIHCHIROCOOHO(
      JsonObject var0, boolean var1
   ) {
      COCRHOOHOCCIIRORRHHCRCHOHHCHCI var2 = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().IOIIOOIRRROHOCHOOROIHRHHCOHOIO();
      List var3 = var2.CROHIIIHCIROOIIIRHORHOIIHOICHO(var0);

      for (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var5 : var3) {
         String var6 = var5.getName();

         for (int var7 = 1; var2.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(var5.getServer(), var5.getWorld(), var5.getName()).isPresent(); var7++) {
            var5.setName(var6 + " (" + var7 + ")");
         }

         if (var1) {
            var2.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(var5);
         }
      }

      if (var1) {
         OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC()
            .CHHCCRHIOIIHOHIOHRHIIHHRIRICOI()
            .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(RRHICHRIRRRCORIIIOICHIOIROCCRO.SUCCESS, "Imported %s waypoint(s)!".formatted(var3.size()));
         com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
            .IOIIOOIRRROHOCHOOROIHRHHCOHOIO()
            .OOCORORCRICIHCCHIHCIRIIROCRCHR();
         com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
            .IOIIOOIRRROHOCHOOROIHRHHCOHOIO()
            .HHRCIRORROORRCRIICRRHCROCOHOOH();
      }

      return var3;
   }

   private static Optional<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(
      String var0, String var1, String var2
   ) {
      return com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
         .IOIIOOIRRROHOCHOOROIHRHHCOHOIO()
         .CRIHCRIRROOHHOHCCHOCIICHHIRRHR(var0, var1, var2);
   }

   @Nullable
   public JsonElement IRHOORHHHHOHCCCHORHCICHIIHHCII() {
      return null;
   }

   public JsonElement provide() {
      return null;
   }

   public record CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
      @SerializedName("server")
      private final String ICCIRRROIIICOICCHOCOROCCIIHICH;
      @SerializedName("world")
      private final String IHIHOHIICRROIOIHIHHIRORHHIHHHR;
      @SerializedName("name")
      private final String CHCIIRRHRRCOIIRORCIIIIRRHCHHIR;

      public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String var1, String var2, String var3) {
         this.ICCIRRROIIICOICCHOCOROCCIIHICH = var1;
         this.IHIHOHIICRROIOIHIHHIRORHHIHHHR = var2;
         this.CHCIIRRHRRCOIIRORCIIIIRRHCHHIR = var3;
      }

      @SerializedName("server")
      public String CCCIHHIHRRHOROCIHHHHOOCCCOHOCI() {
         return this.ICCIRRROIIICOICCHOCOROCCIIHICH;
      }

      @SerializedName("world")
      public String IRIHOCROCHHHHIRICOOCRCCOHCRRCR() {
         return this.IHIHOHIICRROIOIHIHHIRORHHIHHHR;
      }

      @SerializedName("name")
      public String name() {
         return this.CHCIIRRHRRCOIIRORCIIIIRRHCHHIR;
      }
   }
}
