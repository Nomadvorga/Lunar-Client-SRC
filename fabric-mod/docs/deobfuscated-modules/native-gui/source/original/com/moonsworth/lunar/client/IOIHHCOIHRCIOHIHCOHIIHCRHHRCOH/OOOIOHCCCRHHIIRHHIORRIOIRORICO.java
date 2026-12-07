package com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonSyntaxException;
import com.lunarclient.dfu.datafixers.util.Either;
import com.lunarclient.dfu.serialization.Codec;
import com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH;
import com.moonsworth.lunar.client.util.COCICIOHOOIIHHHIRCHORHIIHOHRIR;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.awt.Color;
import java.util.EnumMap;
import java.util.Objects;
import java.util.Optional;
import java.util.function.BiFunction;
import java.util.function.BooleanSupplier;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;

public class OOOIOHCCCRHHIIRHHIORRIOIRORICO
   extends CCIHRCIHIIRIRCCRORROORHRRRICCC<Integer>
   implements com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
   public static final OOOIOHCCCRHHIIRHHIORRIOIRORICO IOCRRIICHRICCHCHRHCIHIOHHORCCH = new OOOIOHCCCRHHIIRHHIORRIOIRORICO("", -1);
   private static final EnumMap<com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO, OOOIOHCCCRHHIIRHHIORRIOIRORICO> ICOCIHRHOHROCROIOHHRIOCCCICOOI = new EnumMap<>(
      com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.class
   );
   public static final Codec<Integer> OICOOROIROIOCICHCRHROIHRIIORIC = Codec.either(
         Codec.INT, com.moonsworth.lunar.client.util.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HCCOROHCOIRIOIHHHRHRHORCHOHIHR
      )
      .xmap(var0 -> var0.left().or(() -> var0.right().or(Optional::empty)).orElse(null), Either::left);
   private float red;
   private float green;
   private float blue;
   private float alpha;
   private float OHIHIIHCRCCIICHHCCHHIICOCORHRH;
   private float OIRIROHCHCRRIHHCCROIHHIOHICCHC;
   private float ORRRRROOHOIHROCIICROIIROCRCIHH;
   private final com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO IROIHOIRCOROCRCHORHHOOHOCOIROO;
   private final CCIHRCIHIIRIRCCRORROORHRRRICCC<Integer> OCRCHOROIOOOOROOIOROCIIIIHOIRO;
   private final OHICCRROROHOORIOHHOIHIHHIRCOHC<OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> OHCIIOROCRRCRRCIOOOOHORCHOCIIR;
   private boolean IOORHCHCHIRRHORIROOORIHIIHICHH = true;
   private boolean OHCCCOHHOCIRIHRCIIHCHCOHRRCCHR = true;

   public static OOOIOHCCCRHHIIRHHIORRIOIRORICO CRRRHIIOROHIIOHRHHHRHOHIHCROHC(
      com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO var0
   ) {
      return ICOCIHRHOHROCROIOHHRIOCCCICOOI.computeIfAbsent(var0, var0x -> new OOOIOHCCCRHHIIRHHIORRIOIRORICO("", var0x.getAdventureColor().value()));
   }

   public OOOIOHCCCRHHIIRHHIORRIOIRORICO(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var1,
      Integer var2,
      BooleanSupplier var3,
      boolean var4
   ) {
      super(
         var1,
         OICOOROIROIOCICHCRHROIHRIIORIC,
         com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.COLOR_PICKER,
         var2,
         Integer.MIN_VALUE,
         Integer.MAX_VALUE,
         0,
         var3
      );
      this.IROIHOIRCOROCRCHORHHOOHOCOIROO = new com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("chroma", var4);
      this.OCRCHOROIOOOOROOIOROCIIIIHOIRO = new CCIHRCIHIIRIRCCRORROORHRRRICCC<>("chromaSpeed", 40, 1, 100);
      this.OHCIIOROCRRCRRCIOOOOHORCHOCIIR = new OHICCRROROHOORIOHHOIHIHHIRCOHC<>(
         "chromaType", OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.WAVE
      );
      this.RHOIIIICRIIICCHOHCROCORCCCHCII(this.getValue());
      this.IHHIIORIHHHOHCCOOIOHIOIRHHHHOC();
   }

   public OOOIOHCCCRHHIIRHHIORRIOIRORICO(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var1,
      Integer var2,
      BooleanSupplier var3
   ) {
      this(var1, var2, var3, false);
   }

   public OOOIOHCCCRHHIIRHHIORRIOIRORICO(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var1,
      Integer var2,
      boolean var3
   ) {
      this(var1, var2, () -> false, var3);
   }

   public OOOIOHCCCRHHIIRHHIORRIOIRORICO(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var1,
      com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO var2
   ) {
      this(var1, Objects.requireNonNull(var2.getAdventureColor()).value() | 0xFF000000, () -> false);
   }

   public OOOIOHCCCRHHIIRHHIORRIOIRORICO(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var1,
      Integer var2
   ) {
      this(var1, var2, () -> false);
   }

   public OOOIOHCCCRHHIIRHHIORRIOIRORICO(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var1,
      float var2,
      float var3,
      float var4
   ) {
      this(var1, var2, var3, var4, 1.0F);
   }

   public OOOIOHCCCRHHIIRHHIORRIOIRORICO(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var1,
      float var2,
      float var3,
      float var4,
      float var5
   ) {
      this(var1, com.moonsworth.lunar.client.util.ROHRORIOICHORHHHCRCIIRRHCCCOIR.CCIHRCIHIIRIRCCRORROORHRRRICCC(var2, var3, var4, var5));
   }

   @Override
   protected void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      com.moonsworth.lunar.client.util.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<HHIICHROIRHHCIRCIIOCOOHICCRIOC<?>> var1
   ) {
      super.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1);
      var1.OHICCRROROHOORIOHHOIHIHHIRCOHC(
         new HHIICHROIRHHCIRCIIOCOOHICCRIOC[]{this.IROIHOIRCOROCRCHORHHOOHOCOIROO, this.OCRCHOROIOOOOROOIOROCIIIIHOIRO, this.OHCIIOROCRRCRRCIOOOOHORCHOCIIR}
      );
   }

   public boolean CRIHCRIRROOHHOHCCHOCIICHHIRRHR(OOOIOHCCCRHHIIRHHIORRIOIRORICO var1) {
      if (!this.IROIHOIRCOROCRCHORHHOOHOCOIROO.CRROCOHOCHOCHHCOCRCRHCOROOIIIR()
         || var1.OCRCHOROIOOOOROOIOROCIIIIHOIRO.get().equals(this.OCRCHOROIOOOOROOIOROCIIIIHOIRO.get())
            && var1.OHCIIOROCRRCRRCIOOOOHORCHOCIIR.get() == this.OHCIIOROCRRCRRCIOOOOHORCHOCIIR.get()) {
         float var2 = Math.abs(var1.OHIHIIHCRCCIICHHCCHHIICOCORHRH - this.OHIHIIHCRCCIICHHCCHHIICOCORHRH);
         if (var2 > 0.015F) {
            return false;
         }

         float var3 = Math.abs(var1.OIRIROHCHCRRIHHCCROIHHIOHICCHC - this.OIRIROHCHCRRIHHCCROIHHIOHICCHC);
         if (var3 > 0.015F) {
            return false;
         }

         float var4 = Math.abs(var1.ORRRRROOHOIHROCIICROIIROCRCIHH - this.ORRRRROOHOIHROCIICROIIROCRCIHH);
         if (var4 > 0.015F) {
            return false;
         }

         float var5 = Math.abs(var1.alpha - this.alpha);
         return var5 <= 0.015F;
      } else {
         return false;
      }
   }

   public OOOIOHCCCRHHIIRHHIORRIOIRORICO HHRIHRRCCRRRIHRIORCORHIHRICORR(boolean var1) {
      this.IOORHCHCHIRRHORIROOORIHIIHICHH = var1;
      return this;
   }

   public boolean RRHIRRHCHOROIHHOROHCRCHOOCOOOI() {
      return this.IOORHCHCHIRRHORIROOORIHIIHICHH;
   }

   public OOOIOHCCCRHHIIRHHIORRIOIRORICO OIIRHIIOIORCIRIOHCHIOOICRHRHIR(boolean var1) {
      this.OHCCCOHHOCIRIHRCIIHCHCOHRRCCHR = var1;
      return this;
   }

   public boolean CIORIRHIOORHOIRRIORCCHIHHCHRRH() {
      return this.OHCCCOHHOCIRIHRCIIHCHCOHRRCCHR;
   }

   public void ORHHHIOORROROCCHCIRHHCIHHHIHRC(Integer var1) {
      if (!this.OHCCCOHHOCIRIHRCIIHCHCOHRRCCHR) {
         var1 = var1 & 16777215 | 0xFF000000;
      }

      this.RHOIIIICRIIICCHOHCROCORCCCHCII(var1);
      this.IHHIIORIHHHOHCCOOIOHIOIRHHHHOC();
      super.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1);
   }

   @Override
   public void RROROORHOCIHOHRICIOICCHICCRORH(String var1) {
      try {
         int var2 = RHRHCRCRIIIRHOIRCHOIOHOIOIIIRR(var1);
         this.ORHHHIOORROROCCHCIRHHCIHHHIHRC(var2);
      } catch (NumberFormatException var7) {
         try {
            JsonElement var3 = JsonParser.parseString(var1);
            if (var3.isJsonObject()) {
               JsonObject var4 = var3.getAsJsonObject();
               if (var4.has("chroma")) {
                  JsonObject var5 = var4.getAsJsonObject("chroma");
                  if (var5.has("chroma")) {
                     this.IROIHOIRCOROCRCHORHHOOHOCOIROO.RROROORHOCIHOHRICIOICCHICCRORH(var5.get("chroma").getAsString());
                  }

                  if (var5.has("chromaType")) {
                     this.OHCIIOROCRRCRRCIOOOOHORCHOCIIR.RROROORHOCIHOHRICIOICCHICCRORH(var5.get("chromaType").getAsString());
                  }

                  if (var5.has("chromaSpeed")) {
                     this.OCRCHOROIOOOOROOIOROCIIIIHOIRO.RROROORHOCIHOHRICIOICCHICCRORH(var5.get("chromaSpeed").getAsString());
                  }
               }

               if (var4.has("hex")) {
                  this.ORHHHIOORROROCCHCIRHHCIHHHIHRC(RHRHCRCRIIIRHOIRCHOIOHOIOIIIRR(var4.get("hex").getAsString()));
               } else {
                  if (var4.has("hue")) {
                     this.OHIHIIHCRCCIICHHCCHHIICOCORHRH = var4.get("hue").getAsFloat();
                  }

                  if (var4.has("brightness")) {
                     this.ORRRRROOHOIHROCIICROIIROCRCIHH = var4.get("brightness").getAsFloat();
                  }

                  if (var4.has("saturation")) {
                     this.OIRIROHCHCRRIHHCCROIHHIOHICCHC = var4.get("saturation").getAsFloat();
                  }

                  if (var4.has("opacity") && this.OHCCCOHHOCIRIHRCIIHCHCOHRRCCHR) {
                     this.alpha = var4.get("opacity").getAsFloat();
                  }

                  this.HHHIROICRIOHRRHCRHCCIOIHCCOROC();
               }
            }
         } catch (JsonSyntaxException var6) {
            super.RROROORHOCIHOHRICIOICCHICCRORH(var1);
         }
      }
   }

   @Override
   public Optional<Integer> CHCHHICOCCCOCHRIHRICCOIHOIOCIO(String var1) {
      try {
         return Optional.of(RHRHCRCRIIIRHOIRCHOIOHOIOIIIRR(var1));
      } catch (Exception var3) {
         var3.printStackTrace();
         return super.CHCHHICOCCCOCHRIHRICCOIHOIOCIO(var1);
      }
   }

   public static int RHRHCRCRIIIRHOIRCHOIOHOIOIIIRR(String var0) {
      if (var0.startsWith("#")) {
         var0 = var0.substring(1);
      }

      return (int)Long.parseLong(var0, 16);
   }

   public void RRHICHRIRRRCORIIIOICHIOIROCCRO(OOOIOHCCCRHHIIRHHIORRIOIRORICO var1) {
      this.ICOOOHHIRCHHHHCOCOOCCCICOHHHII().RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(var1.ICOOOHHIRCHHHHCOCOOCCCICOHHHII().CRROCOHOCHOCHHCOCRCRHCOROOIIIR());
      this.OIOIORIOOIOHROOORCHHOCOCCHIIIR().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1.OIOIORIOOIOHROOORCHHOCOCCHIIIR().get());
      this.CRRCRORIRIOOIIOORIOIRHHOICOHCO().RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(var1.CRRCRORIRIOOIIOORIOIRHHOICOHCO().get());
      this.ORHHHIOORROROCCHCIRHHCIHHHIHRC(var1.RIROOIHICOOHIRHOCOORICRIIICRHH());
   }

   @Override
   public void COIRICIRIIORIRCORHOHICHOHHHRHO(Object var1) {
      if (var1 instanceof OOOIOHCCCRHHIIRHHIORRIOIRORICO var2) {
         this.ICOOOHHIRCHHHHCOCOOCCCICOHHHII().COIRICIRIIORIRCORHOHICHOHHHRHO(var2.ICOOOHHIRCHHHHCOCOOCCCICOHHHII().CRROCOHOCHOCHHCOCRCRHCOROOIIIR());
         this.OIOIORIOOIOHROOORCHHOCOCCHIIIR().COIRICIRIIORIRCORHOHICHOHHHRHO(var2.OIOIORIOOIOHROOORCHHOCOCCHIIIR().get());
         this.CRRCRORIRIOOIIOORIOIRHHOICOHCO().COIRICIRIIORIRCORHOHICHOHHHRHO(var2.CRRCRORIRIOOIIOORIOIRHHOICOHCO().get());
         if (!this.OHCCCOHHOCIRIHRCIIHCHCOHRRCCHR) {
            var1 = var2.RIROOIHICOOHIRHOCOORICRIIICRHH() & 16777215 | 0xFF000000;
         } else {
            var1 = var2.RIROOIHICOOHIRHOCOORICRIIICRHH();
         }
      }

      if (var1 instanceof Integer var3) {
         this.RHOIIIICRIIICCHOHCROCORCCCHCII(var3);
         this.IHHIIORIHHHOHCCOOIOHIOIRHHHHOC();
         super.COIRICIRIIORIRCORHOHICHOHHHRHO(var3);
      }
   }

   public Integer RIROOIHICOOHIRHOCOORICRIIICRHH() {
      Integer var1 = (Integer)super.get();
      if (!this.OHCCCOHHOCIRIHRCIIHCHCOHRRCCHR) {
         var1 = var1 & 16777215 | 0xFF000000;
      }

      return var1;
   }

   public Integer HHOOHHCICIICOHRRCORRHIOOCORHII(float var1) {
      if (this.IROIHOIRCOROCRCHORHHOOHOCOIROO.CRROCOHOCHOCHHCOCRCRHCOROOIIIR()) {
         var1 = com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.IROICCOROICCRCOCCOHHHRORCHRIRR()
                  .getScaledWidth()
               + com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.IROICCOROICCRCOCCOHHHRORCHRIRR()
                  .getScaledHeight()
            - var1;
         return this.OHCIIOROCRRCRRCIOOOOHORCHOCIIR
            .get()
            .getColor(
               var1,
               new OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
                  this.OIOIORIOOIOHROOORCHHOCOCCHIIIR().get(),
                  this.HIRORRCIHHIOCCORIRCHHHOIRCOOCI(),
                  this.CIIHHRRCRHRCCORHIIOROOICRCHIHC(),
                  this.HRIRICCOOHOCHHOIRHICHRCICIOHRR()
               )
            );
      } else {
         return this.RIROOIHICOOHIRHOCOORICRIIICRHH();
      }
   }

   public float RCOROIRCCIOOIOHIOICHOHIHCRIRRO(float var1) {
      return (this.HHOOHHCICIICOHRRCORRHIOOCORHII(var1) >> 16 & 0xFF) / 255.0F;
   }

   public float ROOHICICCOOOCHOHCCRCCIRHCHOHCI(float var1) {
      return (this.HHOOHHCICIICOHRRCORRHIOOCORHII(var1) >> 8 & 0xFF) / 255.0F;
   }

   public float RRIRRIHICRHRRHORRCIRIRRCRHHROR(float var1) {
      return (this.HHOOHHCICIICOHRRCORRHIOOCORHII(var1) & 0xFF) / 255.0F;
   }

   public float HCIOHOHIHCHRRCORCCHRICCRRHICII(float var1) {
      return !this.OHCCCOHHOCIRIHRCIIHCHCOHRRCCHR ? 255.0F : (this.HHOOHHCICIICOHRRCORRHIOOCORHII(var1) >> 24 & 0xFF) / 255.0F;
   }

   public float HIRORRCIHHIOCCORIRCHHHOIRCOOCI() {
      return this.OHCCCOHHOCIRIHRCIIHCHCOHRRCCHR ? this.alpha : 1.0F;
   }

   private void RHOIIIICRIIICCHOHCROCORCCCHCII(int var1) {
      this.RCHCROOHOOIICIOHCCOCCCCORCRHCC(var1);
      if (!this.OHCCCOHHOCIRIHRCIIHCHCOHRRCCHR) {
         this.alpha = 1.0F;
      } else {
         this.alpha = (var1 >> 24 & 0xFF) / 255.0F;
      }
   }

   private void RCHCROOHOOIICIOHCCOCCCCORCRHCC(int var1) {
      this.red = (var1 >> 16 & 0xFF) / 255.0F;
      this.green = (var1 >> 8 & 0xFF) / 255.0F;
      this.blue = (var1 & 0xFF) / 255.0F;
   }

   private void IHHIIORIHHHOHCCOOIOHIOIRHHHHOC() {
      float[] var1 = Color.RGBtoHSB((int)(this.red * 255.0F), (int)(this.green * 255.0F), (int)(this.blue * 255.0F), new float[3]);
      this.OHIHIIHCRCCIICHHCCHHIICOCORHRH = var1[0];
      this.OIRIROHCHCRRIHHCCROIHHIOHICCHC = var1[1];
      this.ORRRRROOHOIHROCIICROIIROCRCIHH = var1[2];
   }

   public void CCHRCIIOCOOCHICHORRHRRORCHOIOH(float var1) {
      this.red = var1;
      this.OOIRIOOOHIRORCOROOHHRRIHHCROHC();
   }

   public void IROOICRHIOHHCHCHOCCRCROCRRCOHR(float var1) {
      this.green = var1;
      this.OOIRIOOOHIRORCOROOHHRRIHHCROHC();
   }

   public void IHIHROICRRHCROCIIIOOHIIHICORIH(float var1) {
      this.blue = var1;
      this.OOIRIOOOHIRORCOROOHHRRIHHCROHC();
   }

   public void OCRRHOIHRICOCOOCCCCRCRRORRRIRR(float var1) {
      if (!this.OHCCCOHHOCIRIHRCIIHCHCOHRRCCHR) {
         var1 = 1.0F;
      }

      this.alpha = var1;
      this.OOIRIOOOHIRORCOROOHHRRIHHCROHC();
   }

   private void OOIRIOOOHIRORCOROOHHRRIHHCROHC() {
      this.IHHIIORIHHHOHCCOOIOHIOIRHHHHOC();
      super.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         com.moonsworth.lunar.client.util.ROHRORIOICHORHHHCRCIIRRHCCCOIR.CCIHRCIHIIRIRCCRORROORHRRRICCC(
            this.red, this.green, this.blue, this.HIRORRCIHHIOCCORIRCHHHOIRCOOCI()
         )
      );
   }

   public void IRRRHCCICRHCRIOOCIRHRIHHORHORI(float var1) {
      this.OHIHIIHCRCCIICHHCCHHIICOCORHRH = var1;
      this.HHHIROICRIOHRRHCRHCCIOIHCCOROC();
   }

   public void OOIRHICIRHHHCOIRRRHIRCHCIOCOII(float var1) {
      this.OIRIROHCHCRRIHHCCROIHHIOHICCHC = var1;
      this.HHHIROICRIOHRRHCRHCCIOIHCCOROC();
   }

   public void OORHCRIROIRCRHHOHIORRHIIHHOIRH(float var1) {
      this.ORRRRROOHOIHROCIICROIIROCRCIHH = var1;
      this.HHHIROICRIOHRRHCRHCCIOIHCCOROC();
   }

   private void HHHIROICRIOHRRHCRHCCIOIHCCOROC() {
      int var1 = Color.HSBtoRGB(this.OHIHIIHCRCCIICHHCCHHIICOCORHRH, this.OIRIROHCHCRRIHHCCROIHHIOHICCHC, this.ORRRRROOHOIHROCIICROIIROCRCIHH);
      this.RCHCROOHOOIICIOHCCOCCCCORCRHCC(var1);
      super.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         com.moonsworth.lunar.client.util.ROHRORIOICHORHHHCRCIIRRHCCCOIR.CCIHRCIHIIRIRCCRORROORHRRRICCC(
            this.red, this.green, this.blue, this.HIRORRCIHHIOCCORIRCHHHOIRCOOCI()
         )
      );
   }

   public void HIROCRRHOHHIHRCOHRRRIOICHOIRRC() {
      this.red = com.moonsworth.lunar.client.util.COIRICIRIIORIRCORHOHICHOHHHRHO.OICRCOCICHHORHRCIRIIORCORRCIRI.nextFloat();
      this.blue = com.moonsworth.lunar.client.util.COIRICIRIIORIRCORHOHICHOHHHRHO.OICRCOCICHHORHRCIRIIORCORRCIRI.nextFloat();
      this.green = com.moonsworth.lunar.client.util.COIRICIRIIORIRCORHOHICHOHHHRHO.OICRCOCICHHORHRCIRIIORCORRCIRI.nextFloat();
      this.OOIRIOOOHIRORCOROOHHRRIHHCROHC();
   }

   public float OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
      com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1,
      String var2,
      float var3,
      float var4
   ) {
      float var5 = OCCCRIOCCCOCOHHROCOICRIIHCICIC.HCICROIRIRHCCICIHROOIHRHHRCORO().bridge$getStringWidth(var2);
      return this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var1, var2, var3 - var5 / 2.0F, var4, true);
   }

   public float CRRRHIIOROHIIOHRHHHRHOHIHCROHC(
      com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1,
      String var2,
      float var3,
      float var4
   ) {
      return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, var2, var3, var4, false);
   }

   public float CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1,
      String var2,
      float var3,
      float var4,
      boolean var5
   ) {
      float var6 = OCCCRIOCCCOCOHHROCOICRIIHCICIC.HCICROIRIRHCCICIHROOIHRHHRCORO().bridge$getStringWidth(var2);
      return this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var1, var2, var3 - var6 / 2.0F, var4, var5);
   }

   public float CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1,
      String var2,
      float var3,
      float var4,
      boolean var5,
      @Nullable OOOIOHCCCRHHIIRHHIORRIOIRORICO var6
   ) {
      if (var6 == null) {
         return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, var2, var3, var4, var5);
      }

      float var7 = OCCCRIOCCCOCOHHROCOICRIIHCICIC.HCICROIRIRHCCICIHROOIHRHHRCORO().bridge$getStringWidth(var2);
      return this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var1, var2, var3 - var7 / 2.0F, var4, var5, var6);
   }

   public float CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(
      com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1,
      String var2,
      float var3,
      float var4
   ) {
      return this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var1, var2, var3, var4, false);
   }

   public float CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1,
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2,
      String var3,
      float var4,
      float var5
   ) {
      return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, var2, var3, var4, var5, false);
   }

   public float OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
      com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1,
      String var2,
      float var3,
      float var4,
      boolean var5
   ) {
      if (var2 == null) {
         return var3;
      }

      if (this.IROIHOIRCOROCRCHORHHOOHOCOIROO.CRROCOHOCHOCHHCOCRCRHCOROOIIIR()) {
         float var6 = var3;

         for (char var10 : com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.getTextWithoutFormattingCodes(
               var2
            )
            .toCharArray()) {
            var6 = OCCCRIOCCCOCOHHROCOICRIIHCICIC.HCICROIRIRHCCICIHROOIHRHHRCORO()
               .bridge$drawString(
                  var1,
                  String.valueOf(var10),
                  var6,
                  var4,
                  com.moonsworth.lunar.client.util.ROHRORIOICHORHHHCRCIIRRHCCCOIR.CHHOCHRCRRORIOIHOOCCCHIHRIHROC(
                     this.HHOOHHCICIICOHRRCORRHIOOCORHII(var6 + var4), 4
                  ),
                  var5
               );
            if (var5) {
               var6--;
            }
         }

         return var6;
      } else {
         return OCCCRIOCCCOCOHHROCOICRIIHCICIC.HCICROIRIRHCCICIHROOIHRHHRCORO()
            .bridge$drawString(
               var1,
               var2,
               var3,
               var4,
               com.moonsworth.lunar.client.util.ROHRORIOICHORHHHCRCIIRRHCCCOIR.CHHOCHRCRRORIOIHOOCCCHIHRIHROC(
                  this.HHOOHHCICIICOHRRCORRHIOOCORHII(var3 + var4), 4
               ),
               var5
            );
      }
   }

   public float OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
      com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1,
      String var2,
      float var3,
      float var4,
      boolean var5,
      @Nullable OOOIOHCCCRHHIIRHHIORRIOIRORICO var6
   ) {
      if (var2 == null) {
         return var3;
      }

      if (var6 == null) {
         return this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var1, var2, var3, var4, var5);
      }

      boolean var7 = this.IROIHOIRCOROCRCHORHHOOHOCOIROO.CRROCOHOCHOCHHCOCRCRHCOROOIIIR();
      if (this == var6) {
         return OCCCRIOCCCOCOHHROCOICRIIHCICIC.HCICROIRIRHCCICIHROOIHRHHRCORO()
            .bridge$drawString(
               var1,
               var2,
               var3,
               var4,
               com.moonsworth.lunar.client.util.ROHRORIOICHORHHHCRCIIRRHCCCOIR.CHHOCHRCRRORIOIHOOCCCHIHRIHROC(
                  this.HHOOHHCICIICOHRRCORRHIOOCORHII(var3 + var4), 4
               ),
               var5
            );
      }

      float var8 = var3;
      char[] var9 = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.getTextWithoutFormattingCodes(
            var2
         )
         .toCharArray();

      for (int var10 = 0; var10 < var9.length; var10++) {
         char var11 = var9[var10];
         if (var10 == 0 || var10 == var9.length - 1) {
            var8 = OCCCRIOCCCOCOHHROCOICRIIHCICIC.HCICROIRIRHCCICIHROOIHRHHRCORO()
               .bridge$drawString(
                  var1,
                  String.valueOf(var11),
                  var8,
                  var4,
                  com.moonsworth.lunar.client.util.ROHRORIOICHORHHHCRCIIRRHCCCOIR.CHHOCHRCRRORIOIHOOCCCHIHRIHROC(
                     var6.HHOOHHCICIICOHRRCORRHIOOCORHII(var8 + var4), 4
                  ),
                  var5
               );
         } else if (var7) {
            var8 = OCCCRIOCCCOCOHHROCOICRIIHCICIC.HCICROIRIRHCCICIHROOIHRHHRCORO()
               .bridge$drawString(
                  var1,
                  String.valueOf(var11),
                  var8,
                  var4,
                  com.moonsworth.lunar.client.util.ROHRORIOICHORHHHCRCIIRRHCCCOIR.CHHOCHRCRRORIOIHOOCCCHIHRIHROC(
                     this.HHOOHHCICIICOHRRCORRHIOOCORHII(var8 + var4), 4
                  ),
                  var5
               );
         } else {
            String var12 = var2.substring(1, var2.length() - 1);
            var8 = OCCCRIOCCCOCOHHROCOICRIIHCICIC.HCICROIRIRHCCICIHROOIHRHHRCORO()
               .bridge$drawString(
                  var1,
                  var12,
                  var8,
                  var4,
                  com.moonsworth.lunar.client.util.ROHRORIOICHORHHHCRCIIRRHCCCOIR.CHHOCHRCRRORIOIHOOCCCHIHRIHROC(
                     this.HHOOHHCICIICOHRRCORRHIOOCORHII(var8 + var4), 4
                  ),
                  var5
               );
            var10 += var9.length - 3;
         }

         if (var5) {
            var8--;
         }
      }

      return var8;
   }

   public float CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1,
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2,
      String var3,
      float var4,
      float var5,
      boolean var6
   ) {
      if (var3 == null) {
         return var4;
      }

      if (this.IROIHOIRCOROCRCHORHHOOHOCOIROO.CRROCOHOCHOCHHCOCRCRHCOROOIIIR()) {
         float var7 = var4;

         for (char var11 : com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.getTextWithoutFormattingCodes(
               var3
            )
            .toCharArray()) {
            var7 = var2.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var1, String.valueOf(var11), var7, var5, this.HHOOHHCICIICOHRRCORRHIOOCORHII(var7 + var5), var6) + 1.0F;
            if (var6) {
               var7--;
            }
         }

         return var7;
      } else {
         return var2.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var1, var3, var4, var5, this.HHOOHHCICIICOHRRCORRHIOOCORHII(var4 + var5), var6);
      }
   }

   public float CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1,
      com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var2,
      float var3,
      float var4,
      boolean var5
   ) {
      if (this.IROIHOIRCOROCRCHORHHOOHOCOIROO.CRROCOHOCHOCHHCOCRCRHCOROOIIIR()) {
         float var6 = var3;
         String var7 = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IRRHOCROIIICHCOICOCCCHIOROOHIO()
            .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var2);

         for (char var11 : com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.getTextWithoutFormattingCodes(
               var7
            )
            .toCharArray()) {
            var6 = OCCCRIOCCCOCOHHROCOICRIIHCICIC.HCICROIRIRHCCICIHROOIHRHHRCORO()
               .bridge$drawString(
                  var1,
                  String.valueOf(var11),
                  var6,
                  var4,
                  com.moonsworth.lunar.client.util.ROHRORIOICHORHHHCRCIIRRHCCCOIR.CHHOCHRCRRORIOIHOOCCCHIHRIHROC(
                     this.HHOOHHCICIICOHRRCORRHIOOCORHII(var6 + var4), 4
                  ),
                  var5
               );
            if (var5) {
               var6--;
            }
         }

         return var6;
      } else {
         return OCCCRIOCCCOCOHHROCOICRIIHCICIC.HCICROIRIRHCCICIHROOIHRHHRCORO()
            .bridge$drawString(
               var1,
               var2,
               var3,
               var4,
               com.moonsworth.lunar.client.util.ROHRORIOICHORHHHCRCIIRRHCCCOIR.CHHOCHRCRRORIOIHOOCCCHIHRIHROC(
                  this.HHOOHHCICIICOHRRCORRHIOOCORHII(var3 + var4), 4
               ),
               var5
            );
      }
   }

   public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1,
      float var2,
      float var3,
      float var4,
      float var5,
      boolean var6
   ) {
      float var7 = var2 + var4;
      float var8 = var3 + var5;
      if (var6) {
         int[] var9 = this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var2 + 1.0F, var3 + 1.0F, var7 + 1.0F, var8 + 1.0F, true);
         com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
            var1, var2 + 1.0F, var3 + 1.0F, var4, var5, var9
         );
      }

      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         var1, var2, var3, var4, var5, this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var2, var3, var7, var8, false)
      );
   }

   public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(
      com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1,
      float var2,
      float var3,
      float var4,
      float var5
   ) {
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         var1, var2, var3, var4, var5, this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var2, var3, var2 + var4, var3 + var4, false)
      );
   }

   public int[] CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(float var1, float var2, float var3, float var4, boolean var5) {
      return var5
         ? new int[]{
            com.moonsworth.lunar.client.util.ROHRORIOICHORHHHCRCIIRRHCCCOIR.RRIOICOHOICCOHCIIORRHRIIHIOHRH(this.HHOOHHCICIICOHRRCORRHIOOCORHII(var3 + var2)),
            com.moonsworth.lunar.client.util.ROHRORIOICHORHHHCRCIIRRHCCCOIR.RRIOICOHOICCOHCIIORRHRIIHIOHRH(this.HHOOHHCICIICOHRRCORRHIOOCORHII(var1 + var4))
         }
         : new int[]{this.HHOOHHCICIICOHRRCORRHIOOCORHII(var3 + var2), this.HHOOHHCICIICOHRRCORRHIOOCORHII(var1 + var4)};
   }

   public int[] OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(float var1, float var2, float var3, float var4, boolean var5) {
      return var5
         ? new int[]{
            com.moonsworth.lunar.client.util.ROHRORIOICHORHHHCRCIIRRHCCCOIR.RRIOICOHOICCOHCIIORRHRIIHIOHRH(this.HHOOHHCICIICOHRRCORRHIOOCORHII(var1 + var4)),
            com.moonsworth.lunar.client.util.ROHRORIOICHORHHHCRCIIRRHCCCOIR.RRIOICOHOICCOHCIIORRHRIIHIOHRH(this.HHOOHHCICIICOHRRCORRHIOOCORHII(var3 + var4)),
            com.moonsworth.lunar.client.util.ROHRORIOICHORHHHCRCIIRRHCCCOIR.RRIOICOHOICCOHCIIORRHRIIHIOHRH(this.HHOOHHCICIICOHRRCORRHIOOCORHII(var3 + var2)),
            com.moonsworth.lunar.client.util.ROHRORIOICHORHHHCRCIIRRHCCCOIR.RRIOICOHOICCOHCIIORRHRIIHIOHRH(this.HHOOHHCICIICOHRRCORRHIOOCORHII(var1 + var2))
         }
         : new int[]{
            this.HHOOHHCICIICOHRRCORRHIOOCORHII(var1 + var4),
            this.HHOOHHCICIICOHRRCORRHIOOCORHII(var3 + var4),
            this.HHOOHHCICIICOHRRCORRHIOOCORHII(var3 + var2),
            this.HHOOHHCICIICOHRRCORRHIOOCORHII(var1 + var2)
         };
   }

   public int[] CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(float var1, float var2, float var3, float var4, boolean var5, boolean var6) {
      if (this.IROIHOIRCOROCRCHORHHOOHOCOIROO.CRROCOHOCHOCHHCOCRCRHCOROOIIIR()) {
         return new int[]{this.RIROOIHICOOHIRHOCOORICRIIICRHH()};
      } else {
         return var6 ? this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, var2, var3, var4, var5) : this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var1, var2, var3, var4, var5);
      }
   }

   public int[] CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1, float var2
   ) {
      return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, var2, false);
   }

   public int[] CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1, float var2, boolean var3
   ) {
      return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, var2, false, false);
   }

   public int[] CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1,
      float var2,
      boolean var3,
      boolean var4
   ) {
      if (this.IROIHOIRCOROCRCHORHHOOHOCOIROO.CRROCOHOCHOCHHCOCRCRHCOROOIIIR()) {
         float var5 = var1.ROOHHORCHIRCOOIICHICRRHORORROI();
         float var6 = var1.HORHICIIHOOROHORCHOICHCRRIHOCO();
         float var7 = var5 - var2;
         float var8 = var6 - var2;
         float var9 = var5 + var1.getWidth() + var2;
         float var10 = var6 + var1.getHeight() + var2;
         return var3 ? this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var7, var8, var9, var10, var4) : this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var7, var8, var9, var10, var4);
      } else {
         return new int[]{this.RIROOIHICOOHIRHOCOORICRIIICRHH()};
      }
   }

   public int[] CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1,
      float var2,
      COCICIOHOOIIHHHIRCHORHIIHOHRIR var3
   ) {
      return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, var2, var3, false);
   }

   public int[] CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1,
      float var2,
      COCICIOHOOIIHHHIRCHORHIIHOHRIR var3,
      boolean var4
   ) {
      return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, var2, var3, false, false);
   }

   public int[] CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1,
      float var2,
      COCICIOHOOIIHHHIRCHORHIIHOHRIR var3,
      boolean var4,
      boolean var5
   ) {
      float var6 = var1.ROOHHORCHIRCOOIICHICRRHORORROI();
      float var7 = var1.HORHICIIHOOROHORCHOICHCRRIHOCO();
      float var8 = var3 == COCICIOHOOIIHHHIRCHORHIIHOHRIR.LEFT ? var6 : var6 - var2;
      float var9 = var3 == COCICIOHOOIIHHHIRCHORHIIHOHRIR.BOTTOM ? var7 : var7 - var2;
      float var10 = var3 == COCICIOHOOIIHHHIRCHORHIIHOHRIR.RIGHT ? var6 + var1.getWidth() : var6 + var1.getWidth() + var2;
      float var11 = var3 == COCICIOHOOIIHHHIRCHORHIIHOHRIR.TOP ? var7 + var1.getHeight() : var7 + var1.getHeight() + var2;
      return var4 ? this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var8, var9, var10, var11, var5) : this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var8, var9, var10, var11, var5);
   }

   public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1,
      com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7
   ) {
      int[] var8 = this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var2, var7);
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         var1, var3, var4, var5, var6, var7, var8
      );
   }

   public void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(
      com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1,
      float var2,
      float var3,
      float var4,
      float var5
   ) {
      if (var2 < var4) {
         float var6 = var2;
         var2 = var4;
         var4 = var6;
      }

      if (var3 < var5) {
         float var7 = var3;
         var3 = var5;
         var5 = var7;
      }

      this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var1, var2, var3, var4, var5);
   }

   @Override
   public com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRHHIHCRCCIORIOOIIHROOIIRHIOHH<OOOIOHCCCRHHIIRHHIORRIOIRORICO> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1
   ) {
      return new com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(
         this, var1
      );
   }

   @Override
   public void reset() {
      this.IROIHOIRCOROCRCHORHHOOHOCOIROO.reset();
      this.OCRCHOROIOOOOROOIOROCIIIIHOIRO.reset();
      this.OHCIIOROCRRCRRCIOOOOHORCHOCIIR.reset();
      super.reset();
   }

   @Override
   public JsonElement provide() {
      int var1 = this.RIROOIHICOOHIRHOCOORICRIIICRHH();
      int var2 = var1 << 8 | var1 >>> 24;
      JsonObject var3 = (JsonObject)super.provide();
      var3.addProperty("value", "#" + String.format("%08x", var2));
      JsonObject var4 = new JsonObject();
      var4.add("chroma", this.IROIHOIRCOROCRCHORHHOOHOCOIROO.provide());
      var4.add("chromaSpeed", this.OCRCHOROIOOOOROOIOROCIIIIHOIRO.provide());
      var4.add("chromaType", this.OHCIIOROCRRCRRCIOOOOHORCHOCIIR.provide());
      var3.add("chroma", var4);
      var3.addProperty("hex", String.format("%08x", this.RIROOIHICOOHIRHOCOORICRIIICRHH()));
      var3.addProperty("hue", this.OHIHIIHCRCCIICHHCCHHIICOCORHRH);
      var3.addProperty("saturation", this.OIRIROHCHCRRIHHCCROIHHIOHICCHC);
      var3.addProperty("brightness", this.ORRRRROOHOIHROCIICROIIROCRCIHH);
      var3.addProperty("alpha", this.alpha);
      return var3;
   }

   @Nullable
   @Override
   public JsonElement IRHOORHHHHOHCCCHORHCICHIIHHCII() {
      return this.provide();
   }

   @Override
   public boolean isDefault() {
      return super.isDefault()
         && this.IROIHOIRCOROCRCHORHHOOHOCOIROO.isDefault()
         && this.OCRCHOROIOOOOROOIOROCIIIIHOIRO.isDefault()
         && this.OHCIIOROCRRCRRCIOOOOHORCHOCIIR.isDefault();
   }

   public int IOOIRIRICCIHRCHRIRIROHIRHICROH(float var1) {
      return this.HHOOHHCICIICOHRRCORRHIOOCORHII(var1);
   }

   public boolean OHORORIOHHIOCHICHRICIIRIHROORH() {
      return this.IROIHOIRCOROCRCHORHHOOHOCOIROO.CRROCOHOCHOCHHCOCRCRHCOROOIIIR();
   }

   @Generated
   public float OOORHRIROCRCCIIROICHOHCHHHHRIH() {
      return this.red;
   }

   @Generated
   public float COIRIOOCCIHHHCORHRIRRCRIRRICRR() {
      return this.green;
   }

   @Generated
   public float RCHCCCCOOIHRCIIOICHOROROIRIIOO() {
      return this.blue;
   }

   @Generated
   public float RHRHHHHIORRHHHHCIHHIRCOROCHOOH() {
      return this.OHIHIIHCRCCIICHHCCHHIICOCORHRH;
   }

   @Generated
   public float CIIHHRRCRHRCCORHIIOROOICRCHIHC() {
      return this.OIRIROHCHCRRIHHCCROIHHIOHICCHC;
   }

   @Generated
   public float HRIRICCOOHOCHHOIRHICHRCICIOHRR() {
      return this.ORRRRROOHOIHROCIICROIIROCRCIHH;
   }

   @Generated
   public com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO ICOOOHHIRCHHHHCOCOOCCCICOHHHII() {
      return this.IROIHOIRCOROCRCHORHHOOHOCOIROO;
   }

   @Generated
   public CCIHRCIHIIRIRCCRORROORHRRRICCC<Integer> OIOIORIOOIOHROOORCHHOCOCCHIIIR() {
      return this.OCRCHOROIOOOOROOIOROCIIIIHOIRO;
   }

   @Generated
   public OHICCRROROHOORIOHHOIHIHHIRCOHC<OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> CRRCRORIRIOOIIOORIOIRHHOICOHCO() {
      return this.OHCIIOROCRRCRRCIOOOOHORCHOCIIR;
   }

   public record CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
      private final int RHIICIORIOHCORCCHHCIICCIIRRORC;
      private final float CIIHRORHRCHCHIIROCHRHCRRIOCHIR;
      private final float ICHHOHRORRIOOROIHHHCIORHHHHHCI;
      private final float IOOHCCRICCCOOHOOHOHHIHICCRORCR;

      public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int var1, float var2, float var3, float var4) {
         this.RHIICIORIOHCORCCHHCIICCIIRRORC = var1;
         this.CIIHRORHRCHCHIIROCHRHCRRIOCHIR = var2;
         this.ICHHOHRORRIOOROIHHHCIORHHHHHCI = var3;
         this.IOOHCCRICCCOOHOOHOHHIHICCRORCR = var4;
      }

      public int CIRCRRIHOORIHORCHICCCIOIOORICO() {
         return this.RHIICIORIOHCORCCHHCIICCIIRRORC;
      }

      public float OHOOCIRCIORHCRIHCCOCOOCOCRRCOI() {
         return this.CIIHRORHRCHCHIIROCHRHCRRIOCHIR;
      }

      public float HICHIOOIOHCOOCRIOICCHCOOIOOCHH() {
         return this.ICHHOHRORRIOOROIHHHCIORHHHHHCI;
      }

      public float RRIHCRICHIOOHROCORHOCHICIOCROO() {
         return this.IOOHCCRICCCOOHOOHOHHIHICCRORCR;
      }
   }

   public enum OOCOIOIHCHOOHHROIHHRIRHIOCCOHO implements COCIOCRRHIIRIROIHICIROOIIHCHIR {
      WAVE(
         "wave",
         com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.PI_MOTION_EASE_IN_OUT_STROKE,
         (var0, var1) -> {
            double var2 = (101.0F - var1.CIRCRRIHOORIHORCHICCCIOIOORICO()) / 100.0F;
            double var4 = 2.0E7 * var2;
            double var6 = 1.0E10 * var2;
            float var8 = (float)((OCCCRIOCCCOCOHHROCOICRIIHCICIC.IRCCCOOHCIIOHORICOOHRORCRRCROO() + var0.floatValue() * var4) / var6 % 1.0);
            return (int)(var1.OHOOCIRCIORHCRIHCCOCOOCOCRRCOI() * 255.0F) << 24
               | Color.HSBtoRGB(var8, var1.HICHIOOIOHCOOCRIOICCHCOOIOOCHH(), var1.RRIHCRICHIOOHROCORHOCHICIOCROO()) & 16777215;
         }
      ),
      SHIFT(
         "shift",
         com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.PI_REPEAT_SQUARE_STROKE,
         (var0, var1) -> {
            float var2 = (101.0F - var1.CIRCRRIHOORIHORCHICCCIOIOORICO()) / 100.0F;
            float var3 = 1.0E10F * var2;
            float var4 = (float)OCCCRIOCCCOCOHHROCOICRIIHCICIC.IRCCCOOHCIIOHORICOOHRORCRRCROO() / var3 % 1.0F;
            return (int)(var1.OHOOCIRCIORHCRIHCCOCOOCOCRRCOI() * 255.0F) << 24
               | Color.HSBtoRGB(var4, var1.HICHIOOIOHCOOCRIOICCHCOOIOOCHH(), var1.RRIHCRICHIOOHROCORHOCHICIOCROO()) & 16777215;
         }
      );

      private final String id;
      private final com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC icon;
      private final BiFunction<Float, OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC, Integer> color;

      public int getColor(float var1, OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var2) {
         return this.color.apply(var1, var2);
      }

      @Override
      public String id() {
         return this.id;
      }

      @Override
      public String toString() {
         return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this.id, new Object[0]);
      }

      @Override
      public com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC icon() {
         return this.icon;
      }

      @Generated
      OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
         String var3,
         com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var4,
         BiFunction<Float, OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC, Integer> var5
      ) {
         this.id = var3;
         this.icon = var4;
         this.color = var5;
      }
   }
}
