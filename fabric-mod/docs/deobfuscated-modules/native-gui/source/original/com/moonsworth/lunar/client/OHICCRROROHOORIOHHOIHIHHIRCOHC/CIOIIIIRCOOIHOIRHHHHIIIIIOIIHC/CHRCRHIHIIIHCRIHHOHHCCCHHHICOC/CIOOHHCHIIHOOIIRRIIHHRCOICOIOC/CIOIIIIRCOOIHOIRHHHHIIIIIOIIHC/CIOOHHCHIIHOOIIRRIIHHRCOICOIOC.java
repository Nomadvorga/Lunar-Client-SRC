package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.COCRHOOHOCCIIRORRHHCRCHOHHCHCI;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.util.COIRICIRIIORIRCORHOHICHOHHHRHO;
import com.moonsworth.lunar.client.util.HOCHCCRHOCCRIIRHHOCHOOCRIHOIHH;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.io.File;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
   extends com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
   private final String RICROOHCROIIHCROCOOHIORCOHHCRR = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getMcDataDir()
      + "options/skytils/waypoints.json";

   public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String var1, String var2) {
      super(var1, var2);
   }

   @Override
   public List<ICOIIRIRRICCHHCCHRIHCHIROCOOHO<String, String>> HOOCIRHCIHOHCIRCCOIIHORHRICIHR() {
      String var1 = this.OORRHCIHCRCIORRHHRHIOIOICHOCHR();
      return var1 == null ? Collections.emptyList() : List.of(ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RHOIROOICIIRHHIHICCHOCCHIOHROO(null, var1));
   }

   private String OORRHCIHCRCIORRHHRHIOIOICHOCHR() {
      File var1 = new File(this.RICROOHCROIIHCROCOOHIORCOHHCRR);
      return var1.exists() && var1.isFile() ? Files.readString(var1.toPath()) : null;
   }

   @Override
   protected Collection<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> HIHIOORROORIICRIHCRIIHRRHIRHOR(
      @Nullable String var1, String var2
   ) {
      com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
         "Waypoints", "Importing waypoints from Skytils: " + var1, new Object[0]
      );
      ArrayList var3 = new ArrayList();
      String var4 = this.OROCIOIHRCOIRCIHHHRHHORCOORHII(var2);
      if (var4 == null) {
         return List.of();
      }

      JsonObject var5 = (JsonObject)COIRICIRIIORIRCORHOHICHOHHHRHO.HHRIOCCICHIOHOHCRRCIOOCCHCOICI.fromJson(var4, JsonObject.class);

      for (JsonElement var8 : var5.getAsJsonArray("categories")) {
         JsonObject var9 = var8.getAsJsonObject();
         JsonArray var10 = var9.getAsJsonArray("waypoints");
         CRRRHIIOROHIIOHRHHHRHOHIHCROHC var11 = null;
         if (var9.has("location")) {
            var11 = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.getByMode(var9.get("location").getAsString());
         }

         for (JsonElement var13 : var10) {
            com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var14 = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
               var13, var11
            );
            var3.add(var14);
         }
      }

      return var3;
   }

   private String OROCIOIHRCOIRCIHHHRHHORCOORHII(String var1) {
      if (var1.startsWith("<Skytils-Waypoint-Data>(V1):") && var1.length() >= 29) {
         String var2 = var1.substring(28);
         return HOCHCCRHOCCRIIRHHOCHOOCRIHOIHH.IROICCIOOIIIRCIRICHOOOHCHCORIC(var2);
      } else {
         return null;
      }
   }

   @NotNull
   private static CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(JsonElement var0, CRRRHIIOROHIIOHRHHHRHOHIHCROHC var1) {
      JsonObject var2 = var0.getAsJsonObject();
      return com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HCICOORORIORHIOHRRHCCOOOICIOCR()
         .RHOCRHCCCHRHRCCHIRRROOHHIICHHO(var2.get("name").getAsString())
         .HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(
            COCRHOOHOCCIIRORRHHCRCHOHHCHCI.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(var2.get("x").getAsDouble(), var2.get("y").getAsDouble(), var2.get("z").getAsDouble())
         )
         .CCRHRCHCHRROCRRCRIICHCHRRHRRRH(true)
         .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var1)
         .OOCICCRCRHCIHCCOHCOCHOIIHRICOH(
            com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.IIOIIHOOOCIOCOHOIOIHHIHROCHIHI()
         )
         .IICRCIROHRRHRCCHOOOCCRHCRRRCRH(false)
         .OHIHHCRIHHOROCHIIICHCRIRROORII("")
         .CIOOORRIHCCCOHOROICOCHHRRCHHOO();
   }
}
