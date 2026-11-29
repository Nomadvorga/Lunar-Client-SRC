package com.moonsworth.lunar.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.moonsworth.lunar.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Optional;
import lombok.Generated;

public class CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   public static final String OIOIIOCOOOOOCORHIOOCOOOIIHCIRH = "https://launchermeta.mojang.com/mc/game/version_manifest.json";
   private static String OIOHIIRIRRHIRHOHRICCROCOCCCCRH = null;
   @SerializedName("latest")
   private JsonObject RRCCIIIOHIIRHCCHRHRROHOCRCHHOO;
   @SerializedName("versions")
   private ORHIICHHOORORCHROCCICIIICCRHHI[] CHICOHIRHIORCHICOCCRRHCCHIHOCR;

   public static CIHOHRHCCIIHROIICOIICCHCHRHHOH OIICRICICOHRHORHICOHIOIIHRRIHI() {
      try {
         if (OIOHIIRIRRHIRHOHRICCROCOCCCCRH == null) {
            OIOHIIRIRRHIRHOHRICCROCOCCCCRH = OCHHHRRCORHOOIICIROCOCIORICCOH.HHCHICIHCHCRRCCRHHRCIICOORRIHO(
               "https://launchermeta.mojang.com/mc/game/version_manifest.json"
            );
         }

         CIHOHRHCCIIHROIICOIICCHCHRHHOH var0 = com.moonsworth.lunar.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HRIHOIHIRROIOHHIHCCHHHCOHROORH
            .fromJson(OIOHIIRIRRHIRHOHRICCROCOCCCCRH, CIHOHRHCCIIHROIICOIICCHCHRHHOH.class);
         RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0);
         return var0;
      } catch (Throwable var1) {
         throw var1;
      }
   }

   public static CIHOHRHCCIIHROIICOIICCHCHRHHOH HRRHIRHIICRICHHIORIORIORRRIHRC(byte[] var0) {
      return com.moonsworth.lunar.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HRIHOIHIRROIOHHIHCCHHHCOHROORH
         .fromJson(new String(var0, StandardCharsets.UTF_8), CIHOHRHCCIIHROIICOIICCHCHRHHOH.class);
   }

   private static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(CIHOHRHCCIIHROIICOIICCHCHRHHOH var0) {
      ORHIICHHOORORCHROCCICIIICCRHHI[] var1 = var0.CHICOHIRHIORCHICOCCRRHCCHIHOCR;
      Arrays.sort(
         var1,
         (var0x, var1x) -> !COIIHOOIROORCIHCOOOCOHROCCCHHC(var0x.getId()) && !COIIHOOIROORCIHCOOOCOHROCCCHHC(var1x.getId())
               ? RCCORIRHIRICHIORRHCCCRRRRORHHH(var0x.getId(), var1x.getId())
               : var0x.HHIHOOCCIRRHIROROROIHRHOCIIIOC().compareTo(var1x.HHIHOOCCIRRHIROROROIHRHOCIIIOC())
      );

      for (int var2 = 1; var2 < var1.length; var2++) {
         var1[var2].OROIHROHIRIOOOCCICOOOICHRCOCHI(var1[var2 - 1]);
      }
   }

   private static boolean COIIHOOIROORCIHCOOOCOHROCCCHHC(String var0) {
      return var0.startsWith("a") || var0.startsWith("b") || var0.startsWith("1") || !var0.contains(".") && var0.contains("w");
   }

   private static int RCCORIRHIRICHIORRHCCCRRRRORHHH(String var0, String var1) {
      int var2 = var0.indexOf(45);
      int var3 = var1.indexOf(45);
      String[] var4 = (var2 == -1 ? var0 : var0.substring(0, var2)).split("\\.");
      String[] var5 = (var3 == -1 ? var1 : var1.substring(0, var3)).split("\\.");
      String var6 = var2 == -1 ? "" : var0.substring(var2 + 1);
      String var7 = var3 == -1 ? "" : var1.substring(var3 + 1);

      for (int var8 = 0; var8 < Math.max(var4.length, var5.length); var8++) {
         int var9 = var8 < var4.length ? RIOORRHCOOHCRRRHRCCCRRCCRROCHR(var4[var8]) : 0;
         int var10 = var8 < var5.length ? RIOORRHCOOHCRRRHRCCCRRCCRROCHR(var5[var8]) : 0;
         if (var9 != var10) {
            return Integer.compare(var9, var10);
         }
      }

      int var11 = CICOIRHCHROROIHHRICRROOHHIOIIO(var6);
      int var12 = CICOIRHCHROROIHHRICRROOHHIOIIO(var7);
      return var11 != var12 ? Integer.compare(var11, var12) : Integer.compare(IIORRHROHOHCCHCRHHCHCCHICROCCI(var6), IIORRHROHOHCCHCRHHCHCCHICROCCI(var7));
   }

   private static int CICOIRHCHROROIHHRICRROOHHIOIIO(String var0) {
      if (var0.startsWith("snapshot-")) {
         return 0;
      } else if (var0.startsWith("pre-")) {
         return 1;
      } else {
         return var0.startsWith("rc-") ? 2 : 3;
      }
   }

   private static int IIORRHROHOHCCHCRHHCHCCHICROCCI(String var0) {
      int var1 = var0.lastIndexOf(45);
      return var1 == -1 ? 0 : RIOORRHCOOHCRRRHRCCCRRCCRROCHR(var0.substring(var1 + 1));
   }

   private static int RIOORRHCOOHCRRRHRCCCRRCCRROCHR(String var0) {
      try {
         return Integer.parseInt(var0);
      } catch (NumberFormatException var2) {
         return 0;
      }
   }

   public Optional<ORHIICHHOORORCHROCCICIIICCRHHI> ORCHHORHOCCCRHRHIRICROIORCIHRR(String var1) {
      for (ORHIICHHOORORCHROCCICIIICCRHHI var5 : this.CHICOHIRHIORCHICOCCRRHCCHIHOCR) {
         if (var5.getId().equals(var1)) {
            return Optional.of(var5);
         }
      }

      return Optional.empty();
   }

   @Generated
   public JsonObject OHRHCRCOHRIHCIHCICHOCRRIIOCCOC() {
      return this.RRCCIIIOHIIRHCCHRHRROHOCRCHHOO;
   }

   @Generated
   public ORHIICHHOORORCHROCCICIIICCRHHI[] CCHORROHRORCCCICHHHICOROCCCOIR() {
      return this.CHICOHIRHIORCHICOCCRRHCCHIHOCR;
   }

   @Generated
   public void HROIIHRHICIICIRIRIOIICHRIOHCOO(JsonObject var1) {
      this.RRCCIIIOHIIRHCCHRHRROHOCRCHHOO = var1;
   }

   @Generated
   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(ORHIICHHOORORCHROCCICIIICCRHHI[] var1) {
      this.CHICOHIRHIORCHICOCCRRHCCHIHOCR = var1;
   }

   @Generated
   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof CIHOHRHCCIIHROIICOIICCHCHRHHOH var2)) {
         return false;
      } else if (!var2.canEqual(this)) {
         return false;
      } else {
         JsonObject var3 = this.OHRHCRCOHRIHCIHCICHOCRRIIOCCOC();
         JsonObject var4 = var2.OHRHCRCOHRIHCIHCICHOCRRIIOCCOC();
         return (var3 == null ? var4 == null : var3.equals(var4))
            ? Arrays.deepEquals(this.CCHORROHRORCCCICHHHICOROCCCOIR(), var2.CCHORROHRORCCCICHHHICOROCCCOIR())
            : false;
      }
   }

   @Generated
   protected boolean canEqual(Object var1) {
      return var1 instanceof CIHOHRHCCIIHROIICOIICCHCHRHHOH;
   }

   @Generated
   @Override
   public int hashCode() {
      byte var1 = 59;
      int var2 = 1;
      JsonObject var3 = this.OHRHCRCOHRIHCIHCICHOCRRIIOCCOC();
      var2 = var2 * 59 + (var3 == null ? 43 : var3.hashCode());
      return var2 * 59 + Arrays.deepHashCode(this.CCHORROHRORCCCICHHHICOROCCCOIR());
   }

   @Generated
   @Override
   public String toString() {
      return "VersionManifest(latest="
         + this.OHRHCRCOHRIHCIHCICHOCRRIIOCCOC()
         + ", versions="
         + Arrays.deepToString(this.CCHORROHRORCCCICHHHICOROCCCOIR())
         + ")";
   }
}
