package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.COCRHOOHOCCIIRORRHHCRCHOHHCHCI;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.util.COIRICIRIIORIRCORHOHICHOHHHRHO;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import recovered.nativegui.waypoints.Waypoint;
import recovered.nativegui.waypoints.WaypointManager;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
   extends com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
   public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String var1) {
      super(var1, null);
   }

   @Override
   public List<ICOIIRIRRICCHHCCHRIHCHIROCOOHO<String, String>> HOOCIRHCIHOHCIRCCOIIHORHRICIHR() {
      return List.of();
   }

   @Override
   protected Collection<Waypoint> HIHIOORROORIICRIHCRIIHRRHIRHOR(@Nullable String var1, String var2) {
      com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
         "Waypoints", "Importing waypoints from ColeWeight: " + var1, new Object[0]
      );
      JsonArray var3 = (JsonArray)COIRICIRIIORIRCORHOHICHOHHHRHO.HHRIOCCICHIOHOHCRRCIOOCCHCOICI.fromJson(var2, JsonArray.class);
      ArrayList var4 = new ArrayList();

      for (JsonElement var6 : var3) {
         Waypoint var7 = CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var6);
         var4.add(var7);
      }

      return var4;
   }

   @NotNull
   private static Waypoint CRRRHIIOROHIIOHRHHHRHOHIHCROHC(JsonElement var0) {
      JsonObject var1 = var0.getAsJsonObject();
      CRRRHIIOROHIIOHRHHHRHOHIHCROHC var2 = null;
      if (var1.has("skyblockLocation")) {
         var2 = CRRRHIIOROHIIOHRHHHRHOHIHCROHC.getByMapValue(var1.get("skyblockLocation").getAsString());
      }

      String var3 = var1.get("options").getAsJsonObject().get("name").getAsString();
      Waypoint var4 = Waypoint.HCICOORORIORHIOHRRHCCOOOICIOCR()
         .RHOCRHCCCHRHRCCHIRRROOHHIICHHO(var3)
         .HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(
            COCRHOOHOCCIIRORRHHCRCHOHHCHCI.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(var1.get("x").getAsDouble(), var1.get("y").getAsDouble(), var1.get("z").getAsDouble())
         )
         .CCRHRCHCHRROCRRCRIICHCHRRHRRRH(true)
         .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var2)
         .OOCICCRCRHCIHCCOHCOCHOIIHRICOH(WaypointManager.IIOIIHOOOCIOCOHOIOIHHIHROCHIHI())
         .IICRCIROHRRHRCCHOOOCCRHCRRRCRH(false)
         .OHIHHCRIHHOROCHIIICHCRIRROORII("")
         .CIOOORRIHCCCOHOROICOCHHRRCHHOO();
      float var5 = var1.has("a") ? var1.get("a").getAsFloat() : 1.0F;
      var4.HROICCRIHOICROORCIOHIHIRHROHII().COOIOIRIHHHIHCCHICICCHHCCHIROR().OCRRHOIHRICOCOOCCCCRCRRORRRIRR(var5);
      var4.HROICCRIHOICROORCIOHIHIRHROHII().COOIOIRIHHHIHCCHICICCHHCCHIROR().CCHRCIIOCOOCHICHORRHRRORCHOIOH(var1.get("r").getAsFloat());
      var4.HROICCRIHOICROORCIOHIHIRHROHII().COOIOIRIHHHIHCCHICICCHHCCHIROR().IROOICRHIOHHCHCHOCCRCROCRRCOHR(var1.get("g").getAsFloat());
      var4.HROICCRIHOICROORCIOHIHIRHROHII().COOIOIRIHHHIHCCHICICCHHCCHIROR().IHIHROICRRHCROCIIIOOHIIHICORIH(var1.get("b").getAsFloat());
      return var4;
   }
}
