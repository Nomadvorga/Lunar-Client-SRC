package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import com.moonsworth.lunar.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.COCRHOOHOCCIIRORRHHCRCHOHHCHCI;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.zip.DataFormatException;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import javax.annotation.Nullable;
import org.apache.commons.lang3.text.WordUtils;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
   extends com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
   public static final int IRHRCIHCOCOCIIIOROCROOHIHOICRO = 0;
   private final File RHICRCIROCHRRHOROOIOIICIORCCRC = new File(
      OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getMcDataDir(), "BLClient-Mod-Profiles"
   );
   private DataInputStream RRCRHCRIRRICCCRIIOOHCHIHCORHCO;
   private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO ICCOOCHHHOICCCOICIOROHOOIIORIC;
   private CRRRHIIOROHIIOHRHHHRHOHIHCROHC RICOHICIHHOIOCHROOOICHHHCCIIRH;

   public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String var1, String var2) {
      super(var1, var2);
   }

   @Override
   public List<ICOIIRIRRICCHHCCHRIHCHIROCOOHO<String, String>> HOOCIRHCIHOHCIRCCOIIHORHRICIHR() {
      if (this.RHICRCIROCHRRHOROOIOIICIORCCRC != null && this.RHICRCIROCHRRHOROOIOIICIORCCRC.exists() && this.RHICRCIROCHRRHOROOIOIICIORCCRC.isDirectory()) {
         File[] var1 = this.RHICRCIROCHRRHOROOIOIICIORCCRC.listFiles();
         if (var1 == null) {
            return Collections.emptyList();
         }

         ArrayList var2 = new ArrayList();

         for (File var6 : var1) {
            if (this.COIRICIRIIORIRCORHOHICHOHHHRHO(var6)) {
               String var7 = this.CRHICOOOCRHRIIHHOHHCRHICHIHROC(var6);
               if (var7 != null) {
                  var2.add(ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RHOIROOICIIRHHIHICCHOCCHIOHROO(var6.getName(), var7));
               }
            }
         }

         return var2;
      } else {
         return Collections.emptyList();
      }
   }

   private boolean COIRICIRIIORIRCORHOHICHOHHHRHO(File var1) {
      if (!var1.isFile()) {
         return false;
      }

      try (ZipFile var2 = new ZipFile(var1)) {
         return true;
      } catch (IOException var7) {
         return false;
      }
   }

   private String CRHICOOOCRHRIIHHOHHCRHICHIHROC(File var1) {
      try (ZipFile var2 = new ZipFile(var1)) {
         ZipEntry var3 = var2.getEntry("data.json");
         if (var3 != null) {
            try (
               InputStream var4 = var2.getInputStream(var3);
               BufferedReader var5 = new BufferedReader(new InputStreamReader(var4));
            ) {
               StringBuilder var6 = new StringBuilder();

               String var7;
               while ((var7 = var5.readLine()) != null) {
                  var6.append(var7);
               }

               return var6.toString();
            }
         }
      } catch (IOException var15) {
         com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(
            "Waypoints", "Failed to extract JSON from zip file: " + var1.getPath(), new Object[]{var15}
         );
      }

      return null;
   }

   @Override
   public Collection<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> HIHIOORROORIICRIHCRIIHRRHIRHOR(
      @Nullable String var1, String var2
   ) {
      if (var2.startsWith("BLCWP:") && var2.endsWith(";")) {
         return this.HIRCHHICCHIROCORICROROCCOIRCHR(var2);
      }

      com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
         "Waypoints", "Importing waypoints from Badlion: " + var1, new Object[0]
      );

      try {
         JsonObject var3 = JsonParser.parseString(var2).getAsJsonObject();
         return this.CICIOCIOOCROCIORCRHOHHRRIOOHHI(var3);
      } catch (JsonParseException var4) {
         com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(
            "Waypoints", "Failed to parse BLC JSON data: " + var4.getMessage(), new Object[]{var4}
         );
         return Collections.emptyList();
      }
   }

   private Collection<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> CICIOCIOOCROCIORCRHOHHRRIOOHHI(
      JsonObject var1
   ) {
      if (!var1.has("waypoints")) {
         return Collections.emptyList();
      }

      JsonObject var2 = var1.getAsJsonObject("waypoints");
      if (!var2.has("newWaypoints")) {
         return Collections.emptyList();
      }

      JsonArray var3 = var2.getAsJsonArray("newWaypoints");
      ArrayList var4 = new ArrayList();

      for (JsonElement var6 : var3) {
         JsonObject var7 = var6.getAsJsonObject();
         if (var7.has("waypoints")) {
            for (JsonElement var10 : var7.getAsJsonArray("waypoints")) {
               JsonObject var11 = var10.getAsJsonObject();
               com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var12 = this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
                  var11, var7
               );
               if (var12 != null) {
                  var4.add(var12);
               }
            }
         }
      }

      return var4;
   }

   private com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
      JsonObject var1, JsonObject var2
   ) {
      try {
         JsonObject var3 = this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var1, var2);
         String var4 = var3.get("TYPE").getAsString();
         String var5 = this.OOOIOHCCCRHHIIRHHIORRIOIRORICO(var4, var3);
         String var6 = this.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(var4, var3);
         return com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HCICOORORIORHIOHRRHCCOOOICIOCR()
            .RHOCRHCCCHRHRCCHIRRROOHHIICHHO(var1.get("name").getAsString())
            .HRRIOCCRRHOHIRHCIHIRHHHRIORRCR(var1.getAsJsonObject("enabled").getAsJsonPrimitive("value").getAsBoolean())
            .HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(
               COCRHOOHOCCIIRORRHHCRCHOHHCHCI.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(
                  var1.get("x").getAsDouble(), var1.get("y").getAsDouble(), var1.get("z").getAsDouble()
               )
            )
            .OOCICCRCRHCIHCCOHCOCHOIIHRICOH(this.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(var4, var3))
            .HCHOROIRRCCORHROCICIRIIROCHCHR(this.HIOORHCOIHOOOICOCRHROCHOCIICHR(var6))
            .OHIHHCRIHHOROCHIIICHCRIRROORII(var5)
            .IICRCIROHRRHRCCHOOOCCRHCRRRCRH(false)
            .CIOOORRIHCCCOHOROICOCHHRRCHHOO();
      } catch (Exception var7) {
         com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(
            "Waypoints", "Failed to create waypoint from JSON: " + var7.getMessage(), new Object[]{var7}
         );
         return null;
      }
   }

   private String HRIIORRRCCIIHRRIOHOHHIHROCIOHI(String var1, JsonObject var2) {
      return var1.equals("Singleplayer") ? "sp:" + var2.get("WORLD").getAsString() : "mp:" + var2.get("SERVER").getAsString();
   }

   private String OOOIOHCCCRHHIIRHHIORRIOIRORICO(String var1, JsonObject var2) {
      return var1.equals("Singleplayer") ? WordUtils.capitalize(var2.get("WORLD").getAsString()) : WordUtils.capitalize(var2.get("SERVER").getAsString());
   }

   private String CRIHCRIRROOHHOHCCHOCIICHHIRRHR(String var1, JsonObject var2) {
      return var1.equals("Singleplayer")
         ? WordUtils.capitalize(var2.get("WORLD_DIMENSION").getAsString())
         : WordUtils.capitalize(var2.get("SERVER_DIMENSION").getAsString());
   }

   private int HIOORHCOIHOOOICOCRHROCHOCIICHR(String var1) {
      String var2 = var1.toLowerCase();
      if (var2.contains("nether")) {
         return -1;
      } else {
         return var2.contains("end") ? 1 : 0;
      }
   }

   private JsonObject CRRRHIIOROHIIOHRHHHRHOHIHCROHC(JsonObject var1, JsonObject var2) {
      return var1.has("renderConditions")
         ? var1.getAsJsonObject("renderConditions").getAsJsonObject("values")
         : var2.getAsJsonObject("renderConditions").getAsJsonObject("values");
   }

   public Collection<com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> HIRCHHICCHIROCORICROROCCOIRCHR(
      String var1
   ) {
      byte[] var2 = Base64.getDecoder().decode(var1.substring(6, var1.length() - 1));
      this.RRCRHCRIRRICCCRIIOOHCHIHCORHCO = new DataInputStream(new ByteArrayInputStream(var2));
      int var3 = this.readUnsignedByte();
      if (var3 > 0) {
         throw new IOException("Unsupported data version: " + var3);
      }

      this.ICCOOCHHHOICCCOICIOROHOOIIORIC = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(this);

      try {
         this.RICOHICIHHOIOCHROOOICHHHCCIIRH = new CRRRHIIOROHIIOHRHHHRHOHIHCROHC(this);
      } catch (DataFormatException var5) {
         throw new IOException("Failed to initialize string decoder", var5);
      }

      com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(
         "Waypoints", "Compressed BLC waypoint format not fully implemented", new Object[0]
      );
      return Collections.emptyList();
   }

   public String readString() {
      return this.RICOHICIHHOIOCHROOOICHHHCCIIRH.readString();
   }

   public boolean readBool() {
      return this.ICCOOCHHHOICCCOICIOROHOOIIORIC.HCHOCROCHRHRORICCRRRICIIHOCORC();
   }

   public int readInt() {
      return this.RRCRHCRIRRICCCRIIOOHCHIHCORHCO.readInt();
   }

   public long HRRHCOCRHRHHOCOOIOCCROOHIHIRCO() {
      boolean var1 = this.readBool();
      if (!var1) {
         return this.readUnsignedByte();
      }

      boolean var2 = this.readBool();
      return !var2 ? this.readUnsignedShort() : this.readUnsignedInt();
   }

   private int readUnsignedShort() {
      return this.RRCRHCRIRRICCCRIIOOHCHIHCORHCO.readShort() - -32768;
   }

   public long readUnsignedInt() {
      return this.RRCRHCRIRRICCCRIIOOHCHIHCORHCO.readInt() - Integer.MIN_VALUE;
   }

   public int readUnsignedByte() {
      return this.RRCRHCRIRRICCCRIIOOHCHIHCORHCO.readByte() - -128;
   }

   public byte[] RHCOROCOCRHCCOHCOHOROIIIRIHCII(int var1) {
      byte[] var2 = new byte[var1];
      this.RRCRHCRIRRICCCRIIOOHCHIHCORHCO.read(var2);
      return var2;
   }
}
