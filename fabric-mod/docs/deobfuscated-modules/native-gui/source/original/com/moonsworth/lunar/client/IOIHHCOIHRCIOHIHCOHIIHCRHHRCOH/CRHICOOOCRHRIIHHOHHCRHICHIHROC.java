package com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH;

import com.google.gson.JsonObject;
import com.lunarclient.dfu.serialization.Codec;
import com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH;
import java.util.Optional;
import java.util.function.BooleanSupplier;
import java.util.function.Supplier;
import lombok.Generated;

public class CRHICOOOCRHRIIHHOHHCRHICHIHROC extends HHIICHROIRHHCIRCIIOCOOHICCRIOC<String> {
   private Supplier<String> RRCRCCRIOICORIIOHHIRCOIIIHRCRO = null;
   private boolean IOCOCHOIOCHCHHHIIRCIIIRCCHRICO;
   private boolean CHOORHHHCOOIOCHRHCHOCIHIIHCCIH;
   private int color = 1356059603;

   public CRHICOOOCRHRIIHHOHHCRHICHIHROC(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING_LABELS
) String var1,
      BooleanSupplier var2
   ) {
      super(
         var1,
         Codec.STRING,
         com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CATEGORY,
         var1,
         var2
      );
   }

   public CRHICOOOCRHRIIHHOHHCRHICHIHROC(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING_LABELS
) String var1
   ) {
      this(var1, () -> false);
   }

   public CRHICOOOCRHRIIHHOHHCRHICHIHROC() {
      this("", () -> false);
   }

   public CRHICOOOCRHRIIHHOHHCRHICHIHROC IOOIRIRICCIHRCHRIRIROHIRHICROH(Supplier<String> var1) {
      this.RRCRCCRIOICORIIOHHIRCOIIIHRCRO = var1;
      return this;
   }

   public CRHICOOOCRHRIIHHOHHCRHICHIHROC IHHHIRHHHORIOIRIRIRHORHRIOHOHO() {
      this.IOCOCHOIOCHCHHHIIRCIIIRCCHRICO = true;
      return this;
   }

   public CRHICOOOCRHRIIHHOHHCRHICHIHROC IRCCOOCOOCCCHIHOIHIIRIHOHCHCII(int var1) {
      this.color = var1;
      return this;
   }

   public CRHICOOOCRHRIIHHOHHCRHICHIHROC OHHCHCCHOCRCCICOIOCOIIOHORCOHC() {
      this.CHOORHHHCOOIOCHRHCHOCIHIIHCCIH = true;
      return this;
   }

   public Optional<String> CHCHHICOCCCOCHRIHRICCOIHOIOCIO(String var1) {
      return Optional.ofNullable(var1);
   }

   public String get() {
      return this.RRCRCCRIOICORIIOHHIRCOIIIHRCRO != null
         ? this.RRCRCCRIOICORIIOHHIRCOIIIHRCRO.get()
         : this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO((String)super.get(), new Object[0]);
   }

   @Override
   public String getName() {
      return this.RRCRCCRIOICORIIOHHIRCOIIIHRCRO != null
         ? this.RRCRCCRIOICORIIOHHIRCOIIIHRCRO.get()
         : this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO((String)super.get(), new Object[0]);
   }

   public String ICOIIRIRRICCHHCCHRIHCHIROCOOHO(Object... var1) {
      return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO((String)super.get(), var1);
   }

   @Override
   public com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRHHIHCRCCIORIOOIIHROOIIRHIOHH<?> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1
   ) {
      return !this.getChildren().isEmpty()
         ? new com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CCIHRCIHIIRIRCCRORROORHRRRICCC(
            this, var1
         )
         : new com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OCOIRIOIHHHOOIRICRIOCRORIIOROI(
            this, var1
         );
   }

   @Override
   public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(JsonObject var1) {
   }

   @Override
   public void load(JsonObject var1) {
   }

   @Override
   public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HRCICCIHHCRCROOIHHCIIHRHOIHOOI var1, String var2) {
      if (this.getId() != null && !this.getId().isBlank()) {
         super.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, var2);
      }
   }

   @Override
   public String getLanguagePath() {
      return super.getLanguagePath() + ".labels";
   }

   @Override
   public boolean isHidden() {
      return super.isHidden() || this.get() == null;
   }

   @Override
   public String toString() {
      return this.getId();
   }

   @Generated
   public boolean IICIROOCHORIOIIHHHOOCCCCCICCHH() {
      return this.IOCOCHOIOCHCHHHIIRCIIIRCCHRICO;
   }

   @Generated
   public boolean HIHCORCRIIROIHORHRCHCOHHRHIOHC() {
      return this.CHOORHHHCOOIOCHRHCHOCIHIIHCCIH;
   }

   @Generated
   public int getColor() {
      return this.color;
   }
}
