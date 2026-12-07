package com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.client.util.OCOIRIOIHHHOOIRICRIOCRORIIOROI;
import java.util.UUID;
import javax.annotation.Nullable;
import lombok.Generated;
import lombok.NonNull;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO implements HRIIORRRCCIIHRRIOHOHHIHROCIOHI {
   @NonNull
   private UUID id;
   @NonNull
   private String name;
   @Nullable
   private String server;
   private boolean visible;
   private int HHIOHHRIICIHCHRCOIOIOOORRRCICI;
   private boolean isDefault;
   private long ICICOHRRCCIOOCOCROIIIOIRCIROCH;
   private boolean ICCCIRCICCICOCRHOHRCIRICRCCRHR;
   private CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC ORHCOCIORROCIRIIHIOHHHIRIOHROC;
   private boolean OHOHOHHHHRICCCCRORIIOROOHHOORR;

   public JsonElement IRHOORHHHHOHCCCHORHCICHIIHHCII() {
      JsonObject var1 = new JsonObject();
      var1.addProperty("id", this.id.toString());
      var1.addProperty("name", this.name);
      if (this.server != null) {
         var1.addProperty("server", this.server);
      }

      var1.addProperty("visible", this.visible);
      var1.addProperty("sortIndex", this.HHIOHHRIICIHCHRCOIOIOOORRRCICI);
      var1.addProperty("isDefault", this.isDefault);
      var1.addProperty("renderOptionsOverrideMembers", this.ROIRIHRRCCIIHCHOICRHRCICCRCCOR());
      var1.add("renderConfig", this.ORHCOCIORROCIRIIHIOHHHIRIOHROC.IRHOORHHHHOHCCCHORHCICHIIHHCII());
      var1.addProperty("addedAt", OCOIRIOIHHHOOIRICRIOCRORIIOROI.CHROIIOOOOICOOOROICIRHHOOORHHR(this.ICICOHRRCCIOOCOCROIIIOIRCIROCH));
      return var1;
   }

   public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(JsonObject var1) {
      var1.addProperty("id", this.getId().toString());
      var1.addProperty("name", this.getName());
      var1.addProperty("visible", this.isVisible());
      var1.addProperty("sortIndex", this.RRHOHCIOIHHCIIRRORRHCOHCOROOOI());
      var1.addProperty("isDefault", this.isDefault());
      var1.addProperty("addedAtMs", this.HIOCCCRIOOOHCIRCRHIOCCHROOOCIR());
      var1.addProperty("renderOptionsOverrideMembers", this.ROIRIHRRCCIIHCHOICRHRCICCRCCOR());
      if (this.getServer() != null) {
         var1.addProperty("server", this.getServer());
      }

      CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var2 = this.HROICCRIHOICROORCIOHIHIRHROHII();
      JsonObject var3 = new JsonObject();
      var2.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var3);
      var1.add("renderConfig", var3);
   }

   public static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO ICOIIRIRRICCHHCCHRIHCHIROCOOHO(String var0, JsonObject var1) {
      CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var2 = new CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC();
      var2.load(var1.get("renderConfig").getAsJsonObject());
      OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var3 = HIIOCHOCCCOCRIHCORORRHCCOIICHC()
         .RIHCHRHCOIHIIOIRIHOROCOCCCROHH(UUID.fromString(var0))
         .ICOICHIIIHRCCRCIHCIHORCROHIOIH(var1.get("name").getAsString())
         .OOHOHORRHICIRHROHCORROIIOIRICO(var1.get("visible").getAsBoolean())
         .ICIRCOCOCIOCCCOHHIHHOIRHICRCHC(var1.get("sortIndex").getAsInt())
         .CIROCHRHRCOOIIRIOROIOICOOHHORH(var1.get("isDefault").getAsBoolean())
         .CCHCCRIHHCROOCROOIHHOOORCOOHIO(var1.get("addedAtMs").getAsLong())
         .ICCOICHROCRHRICRIIHRRHRIOOOIRO(var1.get("renderOptionsOverrideMembers").getAsBoolean())
         .CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var2)
         .IHOORRHHOHIHCCORRHIOHRIIIOCRCO();
      if (var1.has("server")) {
         var3.RHOHOHIRCCOIIRIRIHOROIIOCCRHHC(var1.get("server").getAsString());
      }

      return var3;
   }

   @Generated
   private static UUID CHIHIOICRRIOOCOCRIRCRHRCHCOCOO() {
      return UUID.randomUUID();
   }

   @Generated
   private static String HRRCCOOOOCIIORIIROCIRICHIOHRCI() {
      return "";
   }

   @Generated
   private static boolean CICICIOHICHIICHOOIHCIRCCCRHRRO() {
      return true;
   }

   @Generated
   private static int ICRRORICHHHOROIROHOHIHRIOICIHC() {
      return -1;
   }

   @Generated
   private static boolean HIOOHOIHIRHCHRIRROIOIRHCHHHROC() {
      return false;
   }

   @Generated
   private static long OIORRRORCOIHIHRCRHOIRCCROICORO() {
      return System.currentTimeMillis();
   }

   @Generated
   private static boolean CRHORCIIOOIOOOICCRRRRICIHCORCH() {
      return false;
   }

   @Generated
   private static CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC CIOICHIOCIROOOHRICHRRCHHRORROO() {
      return CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HIHOOHHRCCHRROHROIRCCROCIIOORO;
   }

   @Generated
   private static boolean COIHIOCIOCOCROHIROOOHIIIRRHCIR() {
      return false;
   }

   @Generated
   public static OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HIIOCHOCCCOCRIHCORORRHCCOIICHC() {
      return new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC();
   }

   @Generated
   public void CCIHRCIHIIRIRCCRORROORHRRRICCC(@NonNull UUID var1) {
      if (var1 == null) {
         throw new NullPointerException("id is marked non-null but is null");
      }

      this.id = var1;
   }

   @Generated
   public void setName(@NonNull String var1) {
      if (var1 == null) {
         throw new NullPointerException("name is marked non-null but is null");
      }

      this.name = var1;
   }

   @Generated
   public void RHOHOHIRCCOIIRIRIHOROIIOCCRHHC(@Nullable String var1) {
      this.server = var1;
   }

   @Generated
   public void setVisible(boolean var1) {
      this.visible = var1;
   }

   @Generated
   public void HIHCRHHRRCCOOCIRHHOROHRROOIHCO(int var1) {
      this.HHIOHHRIICIHCHRCOIOIOOORRRCICI = var1;
   }

   @Generated
   public void setDefault(boolean var1) {
      this.isDefault = var1;
   }

   @Generated
   public void IIOCHICCOCIOOHOOIRIROHRHHIOIHH(long var1) {
      this.ICICOHRRCCIOOCOCROIIIOIRCIROCH = var1;
   }

   @Generated
   public void COIHOHIIRHHRROORIIRORHIOHHRCRO(boolean var1) {
      this.ICCCIRCICCICOCRHOHRCIRICRCCRHR = var1;
   }

   @Generated
   public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var1) {
      this.ORHCOCIORROCIRIIHIOHHHIRIOHROC = var1;
   }

   @Generated
   public void OOICCIORCRIRCCCHICHOOCHIOOORIC(boolean var1) {
      this.OHOHOHHHHRICCCCRORIIOROOHHOORR = var1;
   }

   @NonNull
   @Generated
   public UUID getId() {
      return this.id;
   }

   @NonNull
   @Generated
   public String getName() {
      return this.name;
   }

   @Nullable
   @Generated
   public String getServer() {
      return this.server;
   }

   @Generated
   public boolean isVisible() {
      return this.visible;
   }

   @Generated
   public int RRHOHCIOIHHCIIRRORRHCOHCOROOOI() {
      return this.HHIOHHRIICIHCHRCOIOIOOORRRCICI;
   }

   @Generated
   public boolean isDefault() {
      return this.isDefault;
   }

   @Generated
   public long HIOCCCRIOOOHCIRCRHIOCCHROOOCIR() {
      return this.ICICOHRRCCIOOCOCROIIIOIRCIROCH;
   }

   @Generated
   public boolean isOrdered() {
      return this.ICCCIRCICCICOCRHOHRCIRICRCCRHR;
   }

   @Generated
   public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC HROICCRIHOICROORCIOHIHIRHROHII() {
      return this.ORHCOCIORROCIRIIHIOHHHIRIOHROC;
   }

   @Generated
   public boolean ROIRIHRRCCIIHCHOICRHRCICCRCCOR() {
      return this.OHOHOHHHHRICCCCRORIIOROOHHOORR;
   }

   @Generated
   @Override
   public String toString() {
      return "WaypointGroup(id="
         + this.getId()
         + ", name="
         + this.getName()
         + ", server="
         + this.getServer()
         + ", visible="
         + this.isVisible()
         + ", sortIndex="
         + this.RRHOHCIOIHHCIIRRORRHCOHCOROOOI()
         + ", isDefault="
         + this.isDefault()
         + ", addedAtMs="
         + this.HIOCCCRIOOOHCIRCRHIOCCHROOOCIR()
         + ", isOrdered="
         + this.isOrdered()
         + ", renderConfig="
         + this.HROICCRIHOICROORCIOHIHIRHROHII()
         + ", renderOptionsOverrideMembers="
         + this.ROIRIHRRCCIIHCHOICRHRCICCRCCOR()
         + ")";
   }

   @Generated
   public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
      @NonNull UUID var1,
      @NonNull String var2,
      @Nullable String var3,
      boolean var4,
      int var5,
      boolean var6,
      long var7,
      boolean var9,
      CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var10,
      boolean var11
   ) {
      if (var1 == null) {
         throw new NullPointerException("id is marked non-null but is null");
      }

      if (var2 == null) {
         throw new NullPointerException("name is marked non-null but is null");
      }

      this.id = var1;
      this.name = var2;
      this.server = var3;
      this.visible = var4;
      this.HHIOHHRIICIHCHRCOIOIOOORRRCICI = var5;
      this.isDefault = var6;
      this.ICICOHRRCCIOOCOCROIIIOIRCIROCH = var7;
      this.ICCCIRCICCICOCRHOHRCIRICRCCRHR = var9;
      this.ORHCOCIORROCIRIIHIOHHHIRIOHROC = var10;
      this.OHOHOHHHHRICCCCRORIIOROOHHOORR = var11;
   }

   @Generated
   public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
      this.id = CHIHIOICRRIOOCOCRIRCRHRCHCOCOO();
      this.name = HRRCCOOOOCIIORIIROCIRICHIOHRCI();
      this.visible = CICICIOHICHIICHOOIHCIRCCCRHRRO();
      this.HHIOHHRIICIHCHRCOIOIOOORRRCICI = ICRRORICHHHOROIROHOHIHRIOICIHC();
      this.isDefault = HIOOHOIHIRHCHRIRROIOIRHCHHHROC();
      this.ICICOHRRCCIOOCOCROIIIOIRCIROCH = OIORRRORCOIHIHRCRHOIRCCROICORO();
      this.ICCCIRCICCICOCRHOHRCIRICRCCRHR = CRHORCIIOOIOOOICCRRRRICIHCORCH();
      this.ORHCOCIORROCIRIIHIOHHHIRIOHROC = CIOICHIOCIROOOHRICHRRCHHRORROO();
      this.OHOHOHHHHRICCCCRORIIOROOHHOORR = COIHIOCIOCOCROHIROOOHIIIRRHCIR();
   }

   @Generated
   public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
      @Generated
      private boolean ICOHORCCHRORRRCOIHIICCHOICOHHH;
      @Generated
      private UUID OOROROIIIORHOICOHRCCRIRRRROHIR;
      @Generated
      private boolean HIROOICRRIOOOCRRRHHHOHHHCIHIOC;
      @Generated
      private String ROCORCOIHHROIICCOCHIIOCCIIOCHR;
      @Generated
      private String server;
      @Generated
      private boolean CIHIIORIIHHRHRRHCROIHHHOHCHIIR;
      @Generated
      private boolean CRORCRICOCICCIRCOROIHIRHIHOOCI;
      @Generated
      private boolean RRHCCCOHHCOIORIORCIHCICHOCOIRH;
      @Generated
      private int CHIHHICRIIOHRHRHRCICHCOHRIICRO;
      @Generated
      private boolean HHHOORRORIRIROICRRRICOHHHOOICI;
      @Generated
      private boolean OIHCOCROCICICIICHOOHCHCRIOCRHH;
      @Generated
      private boolean IRRCCCRCHHOHRCHCHRHRIIHCRROICH;
      @Generated
      private long OIHICRCHOOICRICIIOHOIRICIHROHI;
      @Generated
      private boolean RIOORHHCIHCCRICCCHRIRRORHHROCH;
      @Generated
      private boolean IHIRCICHCRIRORICOCCOCHCICHICOC;
      @Generated
      private boolean IORIRRRHCOCOCIRCROHIHROOCOIHII;
      @Generated
      private CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC CCIROROICOROIHIICCHRHCCRIHOCCI;
      @Generated
      private boolean RRIIRCHRRRRIOHOOICHCCICCROHRCC;
      @Generated
      private boolean HCIORCHIHHCCRHHOORCICIOCOIHHOI;

      @Generated
      CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
      }

      @Generated
      public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RIHCHRHCOIHIIOIRIHOROCOCCCROHH(@NonNull UUID var1) {
         if (var1 == null) {
            throw new NullPointerException("id is marked non-null but is null");
         }

         this.OOROROIIIORHOICOHRCCRIRRRROHIR = var1;
         this.ICOHORCCHRORRRCOIHIICCHOICOHHH = true;
         return this;
      }

      @Generated
      public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC ICOICHIIIHRCCRCIHCIHORCROHIOIH(@NonNull String var1) {
         if (var1 == null) {
            throw new NullPointerException("name is marked non-null but is null");
         }

         this.ROCORCOIHHROIICCOCHIIOCCIIOCHR = var1;
         this.HIROOICRRIOOOCRRRHHHOHHHCIHIOC = true;
         return this;
      }

      @Generated
      public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RCIRIHCCRIICOCRCOHOHRHOHHIRRIR(@Nullable String var1) {
         this.server = var1;
         return this;
      }

      @Generated
      public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OOHOHORRHICIRHROHCORROIIOIRICO(boolean var1) {
         this.CRORCRICOCICCIRCOROIHIRHIHOOCI = var1;
         this.CIHIIORIIHHRHRRHCROIHHHOHCHIIR = true;
         return this;
      }

      @Generated
      public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC ICIRCOCOCIOCCCOHHIHHOIRHICRCHC(int var1) {
         this.CHIHHICRIIOHRHRHRCICHCOHRIICRO = var1;
         this.RRHCCCOHHCOIORIORCIHCICHOCOIRH = true;
         return this;
      }

      @Generated
      public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CIROCHRHRCOOIIRIOROIOICOOHHORH(boolean var1) {
         this.OIHCOCROCICICIICHOOHCHCRIOCRHH = var1;
         this.HHHOORRORIRIROICRRRICOHHHOOICI = true;
         return this;
      }

      @Generated
      public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CCHCCRIHHCROOCROOIHHOOORCOOHIO(long var1) {
         this.OIHICRCHOOICRICIIOHOIRICIHROHI = var1;
         this.IRRCCCRCHHOHRCHCHRHRIIHCRROICH = true;
         return this;
      }

      @Generated
      public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RCRCOHOIRHIIRIIIOOOHIIHOCIICRI(boolean var1) {
         this.IHIRCICHCRIRORICOCCOCHCICHICOC = var1;
         this.RIOORHHCIHCCRICCCHRIRRORHHROCH = true;
         return this;
      }

      @Generated
      public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CRRRHIIOROHIIOHRHHHRHOHIHCROHC(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var1) {
         this.CCIROROICOROIHIICCHRHCCRIHOCCI = var1;
         this.IORIRRRHCOCOCIRCROHIHROOCOIHII = true;
         return this;
      }

      @Generated
      public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC ICCOICHROCRHRICRIIHRRHRIOOOIRO(boolean var1) {
         this.HCIORCHIHHCCRHHOORCICIOCOIHHOI = var1;
         this.RRIIRCHRRRRIOHOOICHCCICCROHRCC = true;
         return this;
      }

      @Generated
      public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO IHOORRHHOHIHCCORRHIOHRIIIOCRCO() {
         UUID var1 = this.OOROROIIIORHOICOHRCCRIRRRROHIR;
         if (!this.ICOHORCCHRORRRCOIHIICCHOICOHHH) {
            var1 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CHIHIOICRRIOOCOCRIRCRHRCHCOCOO();
         }

         String var2 = this.ROCORCOIHHROIICCOCHIIOCCIIOCHR;
         if (!this.HIROOICRRIOOOCRRRHHHOHHHCIHIOC) {
            var2 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRRCCOOOOCIIORIIROCIRICHIOHRCI();
         }

         boolean var3 = this.CRORCRICOCICCIRCOROIHIRHIHOOCI;
         if (!this.CIHIIORIIHHRHRRHCROIHHHOHCHIIR) {
            var3 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CICICIOHICHIICHOOIHCIRCCCRHRRO();
         }

         int var4 = this.CHIHHICRIIOHRHRHRCICHCOHRIICRO;
         if (!this.RRHCCCOHHCOIORIORCIHCICHOCOIRH) {
            var4 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICRRORICHHHOROIROHOHIHRIOICIHC();
         }

         boolean var5 = this.OIHCOCROCICICIICHOOHCHCRIOCRHH;
         if (!this.HHHOORRORIRIROICRRRICOHHHOOICI) {
            var5 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIOOHOIHIRHCHRIRROIOIRHCHHHROC();
         }

         long var6 = this.OIHICRCHOOICRICIIOHOIRICIHROHI;
         if (!this.IRRCCCRCHHOHRCHCHRHRIIHCRROICH) {
            var6 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OIORRRORCOIHIHRCRHOIRCCROICORO();
         }

         boolean var8 = this.IHIRCICHCRIRORICOCCOCHCICHICOC;
         if (!this.RIOORHHCIHCCRICCCHRIRRORHHROCH) {
            var8 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRHORCIIOOIOOOICCRRRRICIHCORCH();
         }

         CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var9 = this.CCIROROICOROIHIICCHRHCCRIHOCCI;
         if (!this.IORIRRRHCOCOCIRCROHIHROOCOIHII) {
            var9 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOICHIOCIROOOHRICHRRCHHRORROO();
         }

         boolean var10 = this.HCIORCHIHHCCRHHOORCICIOCOIHHOI;
         if (!this.RRIIRCHRRRRIOHOOICHCCICCROHRCC) {
            var10 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COIHIOCIOCOCROHIROOOHIIIRRHCIR();
         }

         return new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var1, var2, this.server, var3, var4, var5, var6, var8, var9, var10);
      }

      @Generated
      @Override
      public String toString() {
         return "WaypointGroup.WaypointGroupBuilder(id$value="
            + this.OOROROIIIORHOICOHRCCRIRRRROHIR
            + ", name$value="
            + this.ROCORCOIHHROIICCOCHIIOCCIIOCHR
            + ", server="
            + this.server
            + ", visible$value="
            + this.CRORCRICOCICCIRCOROIHIRHIHOOCI
            + ", sortIndex$value="
            + this.CHIHHICRIIOHRHRHRCICHCOHRIICRO
            + ", isDefault$value="
            + this.OIHCOCROCICICIICHOOHCHCRIOCRHH
            + ", addedAtMs$value="
            + this.OIHICRCHOOICRICIIOHOIRICIHROHI
            + ", isOrdered$value="
            + this.IHIRCICHCRIRORICOCCOCHCICHICOC
            + ", renderConfig$value="
            + this.CCIROROICOROIHIICCHRHCCRIHOCCI
            + ", renderOptionsOverrideMembers$value="
            + this.HCIORCHIHHCCRHHOORCICIOCOIHHOI
            + ")";
      }
   }
}
