package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.lunarclient.dfu.serialization.Codec;
import com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Function;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;

public class RRIIHIRHRCOROIRHHIRRIROHCOCRRH
   extends com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.HHIICHROIRHHCIRCIIOCOOHICCRIOC<String>
   implements com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
   private boolean IRRRCHRCHHOOCRCRCCHRORHHCCHIRC;
   List<Consumer<String>> HHIRIIHIHIOICCCOHHCIOHHCCCIOIH = new CopyOnWriteArrayList<>();
   List<Consumer<String>> OHOCHHIHIOHRRHCCIRRRCIRRHCHRRC = new CopyOnWriteArrayList<>();
   private Function<String, String> HRROCHIROICCRHOIHOOCICCOIRROII = var0 -> var0;
   private Function<Character, @Nullable Character> CCRHCCOOIIICHRCOOOHHCHORHIROHH = var0 -> var0;
   private int HRRRHRCCHRCRIOROHOICCOIOHRCRCI = 256;

   public RRIIHIRHRCOROIRHHIRRIROHCOCRRH(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var1,
      String var2
   ) {
      super(
         var1,
         Codec.STRING,
         com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.TEXT,
         var2
      );
   }

   public RRIIHIRHRCOROIRHHIRRIROHCOCRRH(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var1,
      String var2,
      BooleanSupplier var3
   ) {
      super(
         var1,
         Codec.STRING,
         com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.TEXT,
         var2,
         var3
      );
   }

   public RRIIHIRHRCOROIRHHIRRIROHCOCRRH(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var1,
      String var2,
      int var3
   ) {
      super(
         var1,
         Codec.STRING,
         com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.TEXT,
         var2
      );
      this.HRRRHRCCHRCRIOROHOICCOIOHRCRCI = var3;
   }

   public RRIIHIRHRCOROIRHHIRRIROHCOCRRH(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var1,
      String var2,
      int var3,
      BooleanSupplier var4
   ) {
      super(
         var1,
         Codec.STRING,
         com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.TEXT,
         var2,
         var4
      );
      this.HRRRHRCCHRCRIOROHOICCOIOHRCRCI = var3;
   }

   public static boolean CRRRHIIOROHIIOHRHHHRHOHIHCROHC(char var0) {
      return var0 == '\b' || var0 == 0;
   }

   @Override
   public void RROROORHOCIHOHRICIOICCHICCRORH(String var1) {
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, false);
   }

   public Optional<String> CHCHHICOCCCOCHRIHRICCOIHOIOCIO(String var1) {
      return Optional.ofNullable(var1);
   }

   public boolean isEmpty() {
      return this.get() == null || this.get().trim().isEmpty();
   }

   @Override
   public HRHHIHCRCCIORIOOIIHROOIIRHIOHH<?> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1
   ) {
      RCOOHCHOIROIOIOHIOHIHIOOIRHOOR var2 = new RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(this, this.HRRRHRCCHRCRIOROHOICCOIOHRCRCI, var1);
      var2.HOHOHOHHHCRHOCIRHICHCIHIRRCRIO().RCHHCHIHOCHROCRROIHCHCCIHHHCCI().OOOIOHCCCRHHIIRHHIORRIOIRORICO(this.HRROCHIROICCRHOIHOOCICCOIRROII);
      return var2;
   }

   @Override
   public boolean isEditing() {
      return this.IRRRCHRCHHOOCRCRCCHRORHHCCHIRC;
   }

   public void RCORHCHCCORHIOICHIHCOOHHHOOHHH(Consumer<String> var1) {
      this.OHOCHHIHIOHRRHCCIRRRCIRRHCHRRC.add(var1);
   }

   public void HRHHIHCRCCIORIOOIIHROOIIRHIOHH(Consumer<String> var1) {
      this.HHIRIIHIHIOICCCOHHCIOHHCCCIOIH.add(var1);
   }

   @Generated
   public boolean HHICCIHIROOOHHCRRRHOCIRCHRCIHH() {
      return this.IRRRCHRCHHOOCRCRCCHRORHHCCHIRC;
   }

   @Generated
   public void OOCOICCCRHRHHORIIOOOHCHROROOCI(boolean var1) {
      this.IRRRCHRCHHOOCRCRCCHRORHHCCHIRC = var1;
   }

   @Generated
   public void OOOIOHCCCRHHIIRHHIORRIOIRORICO(Function<String, String> var1) {
      this.HRROCHIROICCRHOIHOOCICCOIRROII = var1;
   }

   @Generated
   public Function<Character, @Nullable Character> CIIIICHHIRHIROIHCIHHCOROOCIORI() {
      return this.CCRHCCOOIIICHRCOOOHHCHORHIROHH;
   }

   @Generated
   public void CRIHCRIRROOHHOHCCHOCIICHHIRRHR(Function<Character, @Nullable Character> var1) {
      this.CCRHCCOOIIICHRCOOOHHCHORHIROHH = var1;
   }

   @Generated
   public void HRHOCCCIROCHRHCICOCRRROOCIIRHH(int var1) {
      this.HRRRHRCCHRCRIOROHOICCOIOHRCRCI = var1;
   }
}
