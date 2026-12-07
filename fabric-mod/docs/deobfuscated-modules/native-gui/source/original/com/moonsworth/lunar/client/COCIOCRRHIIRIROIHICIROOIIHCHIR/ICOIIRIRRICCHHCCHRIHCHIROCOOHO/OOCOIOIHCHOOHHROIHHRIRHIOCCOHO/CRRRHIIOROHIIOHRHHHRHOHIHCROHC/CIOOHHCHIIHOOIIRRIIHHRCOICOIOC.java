package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.lunarclient.dfu.serialization.Codec;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRHHIHCRCCIORIOOIIHROOIIRHIOHH;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.HHIICHROIRHHCIRCIIOCOOHICCRIOC;
import com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import lombok.Generated;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC extends HHIICHROIRHHCIRCIIOCOOHICCRIOC<Set<String>> {
   private final List<String> IHHIHRIORICIRHICHIIHIHICRCHHOC = new ArrayList<>();
   private Consumer<String> OCCRRHIICCRHIRRRIRIOHRRCCRCHOI;
   private Consumer<Set<String>> OHHIIHCICOHOCOCRCOIHHCHCCCRICH;
   private final Function<String, String> RIIORRIRROHHCHRROOCRICICROHOCO;

   public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var1,
      Collection<String> var2,
      Set<String> var3,
      Function<String, String> var4
   ) {
      super(
         var1,
         com.moonsworth.lunar.client.util.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(Codec.STRING),
         com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.MODIFIABLE_LIST,
         var3
      );
      this.RIIORRIRROHHCHRROOCRICICROHOCO = var4;
      this.IHHIHRIORICIRHICHIIHIHICRCHHOC.addAll(var2);
      this.RRIIHIRHRCOROIRHHIRRIROHCOCRRH(new HashSet<>(var3));
   }

   @Override
   protected void ROOCCOCIHOOIHIIICCIOORRHCHHHIC() {
      super.ROOCCOCIHOOIHIIICCIOORRHCHHHIC();
      if (this.OHHIIHCICOHOCOCRCOIHHCHCCCRICH != null) {
         this.OHHIIHCICOHOCOCRCOIHHCHCCCRICH.accept(this.get());
      }
   }

   @Override
   public void RROROORHOCIHOHRICIOICCHICCRORH(String var1) {
   }

   public void HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(Set<String> var1) {
      super.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(new LinkedHashSet(var1));
   }

   public Optional<Set<String>> CHCHHICOCCCOCHRIHRICCOIHOIOCIO(String var1) {
      return Optional.empty();
   }

   public boolean HIHHHCIRHCOIOHOHIHROOICROROCCO(String var1) {
      boolean var2 = this.get().add(var1);
      if (this.OCCRRHIICCRHIRRRIRIOHRRCCRCHOI != null) {
         this.OCCRRHIICCRHIRRRIRIOHRRCCRCHOI.accept(var1);
      }

      return var2;
   }

   public boolean remove(String var1) {
      boolean var2 = this.get().remove(var1);
      if (this.OCCRRHIICCRHIRRRIRIOHRRCCRCHOI != null) {
         this.OCCRRHIICCRHIRRRIRIOHRRCCRCHOI.accept(var1);
      }

      return var2;
   }

   public boolean contains(String var1) {
      return this.get().contains(var1);
   }

   @Override
   public HRHHIHCRCCIORIOOIIHROOIIRHIOHH<com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1
   ) {
      return new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(this, var1);
   }

   @Override
   public void reset() {
      this.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(new LinkedHashSet<>());
   }

   @Override
   public boolean isDefault() {
      return this.getValue().isEmpty();
   }

   @Generated
   public List<String> OROCCROIICCOCOOCOCOOHOIHIRHIRH() {
      return this.IHHIHRIORICIRHICHIIHIHICRCHHOC;
   }

   @Generated
   public void ORROHCOIIRHIHRRRICICIHOOCIOIRO(Consumer<String> var1) {
      this.OCCRRHIICCRHIRRRIRIOHRRCCRCHOI = var1;
   }

   @Generated
   protected void CICIOCIOOCROCIORCRHOHHRRIOOHHI(Consumer<Set<String>> var1) {
      this.OHHIIHCICOHOCOCRCOIHHCHCCCRICH = var1;
   }

   @Generated
   public Function<String, String> CORRROOOOOIRRHOHOCIHRHHRRIIHIO() {
      return this.RIIORRIRROHHCHRROOCRICICROHOCO;
   }
}
