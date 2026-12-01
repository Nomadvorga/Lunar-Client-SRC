package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ICIRHCORRIORIIHIHICIIIHIOROHRC;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.ORROHCOIIRHIHRRRICICIHOOCIOIRO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import lombok.Generated;
import org.apache.commons.io.IOUtils;
import org.jetbrains.annotations.Nullable;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO {
   private static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO RCCIHHHRHHRRHIOCHOCHIRHRICROCO;
   private static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HORCCRCCHOHRRCHCCRIHHOHICCRHRR;
   private static HHHIHHHCCHIORIOORIHOICHOORCOOR HHHICORCIRIIHRCCIIRRHHRIRIHOCI = HHHIHHHCCHIORIOORIHOICHOORCOOR.create(
      "lunar", "sound_mod/sound_mappings.json"
   );
   private Map<HHHIHHHCCHIORIOORIHOICHOORCOOR, String> ICOCIRIHIOHOOHHCHRRCHIRICIOCIO = new HashMap<>();
   private Map<String, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> IRHOOOCIOOHIIRCRICHHCOHCRCOICH = new HashMap<>();

   public static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO IIHICOICOHHHIRIHOOCOHIHRIIRHCR() {
      if (RCCIHHHRHHRRHIOCHOCHIRHRICROCO == null) {
         RCCIHHHRHHRRHIOCHOCHIRHRICROCO = CROCIIIIHCOHCRHOOCIHCOCRIOHOIR(true);
      }

      return RCCIHHHRHHRRHIOCHOCHIRHRICROCO;
   }

   public static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO OIRHRRCIHIROIHIRCIOORIOCIIHOOR() {
      if (HORCCRCCHOHRRCHCCRIHHOHICCRHRR == null) {
         HORCCRCCHOHRRCHCCRIHHOHICCRHRR = CROCIIIIHCOHCRHOOCIHCOCRIOHOIR(false);
      }

      return HORCCRCCHOHRRCHCCRIHHOHICCRHRR;
   }

   private static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO CROCIIIIHCOHCRHOOCIHCOCRIOHOIR(boolean var0) {
      HRIIORRRCCIIHRRIOHOHHIHROCIOHI var1 = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getResourceManager();
      OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2 = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO();

      try {
         JsonObject var3 = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HHHICORCIRIIHRCCIIRRHHRIRIHOCI, var1);
         if (var3 == null) {
            return var2;
         }

         JsonObject var4 = var3.get(var0 ? "modern" : "legacy").getAsJsonObject();

         for (Entry var6 : var4.get("name_mappings").getAsJsonObject().entrySet()) {
            var2.ICOCIRIHIOHOOHHCHRRCHIRICIOCIO.put(HHHIHHHCCHIORIOORIHOICHOORCOOR.create((String)var6.getKey()), ((JsonElement)var6.getValue()).getAsString());
         }

         for (Entry var11 : var4.get("category_mappings").getAsJsonObject().entrySet()) {
            OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var7 = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC();
            JsonObject var8 = ((JsonElement)var11.getValue()).getAsJsonObject();
            var7.OCOOCRCOHHHORIORCORRCHCIRCCOHH = (String)var11.getKey();
            var7.prettyName = var8.get("pretty_name").getAsString();
            var7.RCCICCIORHHRIHHCRCHOICRCCHHOCO = var7.OCOOCRCOHHHORIORCORRCHCIRCCOHH;
            var7.index = 0;
            var2.IRHOOOCIOOHIIRCRICHHCOHCRCOICH.put((String)var11.getKey(), var7);
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var8, var7, var7.RCCICCIORHHRIHHCRCHOICRCCHHOCO, 1);
         }
      } catch (Exception var9) {
         CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var9, "Loading SoundMappings");
      }

      return var2;
   }

   private static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      JsonObject var0, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1, String var2, int var3
   ) {
      if (var0.has("sub_mappings")) {
         var0.get("sub_mappings").getAsJsonObject().entrySet().forEach(var3x -> {
            OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var4 = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC();
            var4.OCOOCRCOHHHORIORCORRCHCIRCCOHH = (String)var3x.getKey();
            var4.prettyName = ((JsonElement)var3x.getValue()).getAsJsonObject().get("pretty_name").getAsString();
            var4.RCCICCIORHHRIHHCRCHOICRCCHHOCO = var2 + "." + var4.OCOOCRCOHHHORIORCORRCHCIRCCOHH;
            var4.index = var3;
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(((JsonElement)var3x.getValue()).getAsJsonObject(), var4, var4.RCCICCIORHHRIHHCRCHOICRCCHHOCO, var3 + 1);
            var1.ICRRIORROCCIICHCRIIHIOIIOOHHCI.put(var4.OCOOCRCOHHHORIORCORRCHCIRCCOHH, var4);
         });
      }
   }

   @Nullable
   private static JsonObject CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HHHIHHHCCHIORIOORIHOICHOORCOOR var0, HRIIORRRCCIIHRRIOHOHHIHROCIOHI var1) {
      String var2 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var0, var1);
      return var2 == null ? null : new JsonParser().parse(var2).getAsJsonObject();
   }

   @Nullable
   private static String OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(HHHIHHHCCHIORIOORIHOICHOORCOOR var0, HRIIORRRCCIIHRRIOHOHHIHROCIOHI var1) {
      ICOIIRIRRICCHHCCHRIHCHIROCOOHO var2 = var1.bridge$getResource(var0);
      if (var2 == null) {
         com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(
            "Couldn't find the sound mappings file: " + var0, new Object[0]
         );
         return null;
      }

      try (InputStream var3 = var2.bridge$getInputStream()) {
         return IOUtils.toString(var3);
      }
   }

   @Generated
   public Map<HHHIHHHCCHIORIOORIHOICHOORCOOR, String> ROOHHCOCIIIIORIRORCCIHHROOOCIR() {
      return this.ICOCIRIHIOHOOHHCHRRCHIRICIOCIO;
   }

   @Generated
   public Map<String, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> HOIOIOROHIHORIHRICRCIOHCCCCHHR() {
      return this.IRHOOOCIOOHIIRCRICHHCOHCRCOICH;
   }

   public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
      private String OCOOCRCOHHHORIORCORRCHCIRCCOHH;
      private String prettyName;
      private String RCCICCIORHHRIHHCRCHOICRCCHHOCO;
      private int index = 0;
      private Map<String, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> ICRRIORROCCIICHCRIIHIOIIOOHHCI = new HashMap<>();

      @Generated
      public String CHIOOCOCRCHRIRHCOHRIHCRRIORCRO() {
         return this.OCOOCRCOHHHORIORCORRCHCIRCCOHH;
      }

      @Generated
      public String getPrettyName() {
         return this.prettyName;
      }

      @Generated
      public String HOHHCOHHOOIRIIROCOIIHHHIOCHCCR() {
         return this.RCCICCIORHHRIHHCRCHOICRCCHHOCO;
      }

      @Generated
      public int getIndex() {
         return this.index;
      }

      @Generated
      public Map<String, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> COCHHIORHRIRHCIIIOOOCCRCHHHRCO() {
         return this.ICRRIORROCCIICHCRIIHIOIIOOHHCI;
      }
   }
}
