package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import com.moonsworth.lunar.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.COCRHOOHOCCIIRORRHHCRCHOHHCHCI;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
   extends com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
   public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String var1) {
      super(var1, null);
   }

   @Override
   public List<ICOIIRIRRICCHHCCHRIHCHIROCOOHO<String, String>> HOOCIRHCIHOHCIRCCOIIHORHRICIHR() {
      File var1 = new File(OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getMcDataDir(), "journeymap/data");
      if (var1.exists() && var1.isDirectory()) {
         File[] var2 = var1.listFiles();
         if (var2 == null) {
            return Collections.emptyList();
         }

         ArrayList var3 = new ArrayList();

         for (File var7 : var2) {
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var7, var3);
         }

         return var3;
      } else {
         return Collections.emptyList();
      }
   }

   private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(File var1, List<ICOIIRIRRICCHHCCHRIHCHIROCOOHO<String, String>> var2) {
      if (var1.isDirectory()) {
         String var3 = var1.getName();
         File[] var4 = var1.listFiles();
         if (var4 != null) {
            for (File var8 : var4) {
               if (var8.isDirectory()) {
                  this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var8, var3, var2);
               }
            }
         }
      }
   }

   private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(File var1, String var2, List<ICOIIRIRRICCHHCCHRIHCHIROCOOHO<String, String>> var3) {
      String var4 = var1.getName().replaceAll("~", " ");
      File var5 = new File(var1, "waypoints");
      if (var5.exists() && var5.isDirectory()) {
         File[] var6 = var5.listFiles();
         if (var6 != null) {
            for (File var10 : var6) {
               if (var10.isFile() && var10.getName().endsWith(".json")) {
                  try {
                     String var11 = Files.readString(var10.toPath());
                     String var12 = var2 + ":" + var4;
                     var3.add(ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RHOIROOICIIRHHIHICCHOCCHIOHROO(var12, var11));
                  } catch (IOException var13) {
                     com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(
                        "JourneyMap", "Failed to read waypoint file: " + var10.getPath(), new Object[]{var13}
                     );
                  }
               }
            }
         }
      }
   }

   @Override
   protected Collection<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> HIHIOORROORIICRIHCRIIHRRHIRHOR(
      String var1, String var2
   ) {
      com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
         "JourneyMap", "Importing waypoints from JourneyMap: " + var1, new Object[0]
      );

      try {
         JsonObject var3 = JsonParser.parseString(var2).getAsJsonObject();
         return this.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(var3, var1);
      } catch (JsonParseException var4) {
         com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(
            "JourneyMap", "Failed to parse JSON data: " + var4.getMessage(), new Object[]{var4}
         );
         return Collections.emptyList();
      }
   }

   private Collection<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> CRIHCRIRROOHHOHCCHOCIICHHIRRHR(
      JsonObject var1, String var2
   ) {
      for (String var5 : List.of("name", "x", "y", "z", "dimensions")) {
         if (!var1.has(var5)) {
            com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(
               "JourneyMap", "Skipping waypoint with missing required field: " + var5, new Object[0]
            );
            return Collections.emptyList();
         }
      }

      String var16 = var1.get("name").getAsString();
      float var17 = this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var1.get("x").getAsString(), 0.0F);
      float var6 = this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var1.get("y").getAsString(), 0.0F);
      float var7 = this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var1.get("z").getAsString(), 0.0F);
      boolean var8 = !var1.has("enable") || var1.get("enable").getAsBoolean();
      JsonArray var9 = var1.get("dimensions").getAsJsonArray();
      ArrayList var10 = new ArrayList();

      for (JsonElement var12 : var9) {
         String var13 = var12.getAsString();
         int var14 = this.ICRIROOHCRHHCHROORRCROOIOOROOI(var13);
         com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var15 = com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HCICOORORIORHIOHRRHCCOOOICIOCR()
            .RHOCRHCCCHRHRCCHIRRROOHHIICHHO(var16)
            .HRRIOCCRRHOHIRHCIHIRHHHRIORRCR(var8)
            .HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(COCRHOOHOCCIIRORRHHCRCHOHHCHCI.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(var17, var6, var7))
            .OOCICCRCRHCIHCCOHCOCHOIIHRICOH(var2)
            .HCHOROIRRCCORHROCICIRIIROCHCHR(var14)
            .OHIHHCRIHHOROCHIIICHCRIRROORII("")
            .IICRCIROHRRHRCCHOOOCCRHCRRRCRH(false)
            .CIOOORRIHCCCOHOROICOCHHRRCHHOO();
         this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var15, var1);
         var10.add(var15);
      }

      return var10;
   }

   private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1,
      JsonObject var2
   ) {
      if (var2.has("r") && var2.has("g") && var2.has("b")) {
         float var3 = this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var2.get("r").getAsString(), 0.0F) / 255.0F;
         float var4 = this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var2.get("g").getAsString(), 0.0F) / 255.0F;
         float var5 = this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var2.get("b").getAsString(), 0.0F) / 255.0F;
         float var6 = var2.has("a") ? this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var2.get("a").getAsString(), 255.0F) / 255.0F : 1.0F;
         var1.HROICCRIHOICROORCIOHIHIRHROHII().COOIOIRIHHHIHCCHICICCHHCCHIROR().CCHRCIIOCOOCHICHORRHRRORCHOIOH(var3);
         var1.HROICCRIHOICROORCIOHIHIRHROHII().COOIOIRIHHHIHCCHICICCHHCCHIROR().IROOICRHIOHHCHCHOCCRCROCRRCOHR(var4);
         var1.HROICCRIHOICROORCIOHIHIRHROHII().COOIOIRIHHHIHCCHICICCHHCCHIROR().IHIHROICRRHCROCIIIOOHIIHICORIH(var5);
         var1.HROICCRIHOICROORCIOHIHIRHROHII().COOIOIRIHHHIHCCHICICCHHCCHIROR().OCRRHOIHRICOCOOCCCCRCRRORRRIRR(var6);
      } else {
         var1.HROICCRIHOICROORCIOHIHIRHROHII().COOIOIRIHHHIHCCHICICCHHCCHIROR().HIROCRRHOHHIHRCOHRRRIOICHOIRRC();
      }
   }
}
