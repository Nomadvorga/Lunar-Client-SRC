package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import lombok.Generated;

public class HHOROIOROHOCRHCRCCCHORRCIORIRI
   extends HRHHIHCRCCIORIOOIIHROOIIRHIOHH<com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> {
   private Runnable ICIRCIIHIROCIOCOCRCCIHRRCROCCR;

   public HHOROIOROHOCRHCRCCCHORRCIORIRI(
      com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var1,
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var2
   ) {
      super(var1, var2);
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((var2x, var3, var4) -> {
         var1.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(!var1.CRROCOHOCHOCHHCOCRCRHCOROOIIIR());
         if (this.ICIRCIIHIROCIOCOCRCCIHRRCROCCR != null) {
            this.ICIRCIIHIROCIOCOCRCCIHRRCROCCR.run();
         }

         return true;
      });
   }

   @Override
   public void COIRICIRIIORIRCORHOHICHOHHHRHO(float var1, float var2, float var3) {
      super.CRHICOOOCRHRIIHHOHHCRHICHIHROC(var1, var2, var3, this.getHeight());
   }

   @Override
   public float getHeight() {
      return this.getOption().isHidden() ? 0.0F : 14.0F;
   }

   @Override
   public boolean COIRIRRHOOOIHCRHCHOCOHOHRIIHCC() {
      return true;
   }

   @Override
   public void update() {
   }

   @Override
   public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(
      com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1,
      float var2,
      float var3,
      boolean var4
   ) {
      com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CIHIHHOHCROCOOICIOIHRHIOIHRCHH()
         .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var1, this.option.getName(), this.x + 13.0F, this.y + 1.5F, -4079426);
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
         var1,
         this.x,
         this.y + 2.0F,
         8.0F,
         8.0F,
         4.0F,
         var4 && this.COCIOCRRHIIRIROIHICIROOIIHCHIR(var2, var3) ? -11561732 : -1437625092,
         true,
         true,
         true,
         true
      );
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         var1, this.x + 1.0F, this.y + 3.0F, 6.0F, 6.0F, 2.0F, 905969663, true, true, true, true
      );
      if (this.option.CRROCOHOCHOCHHCOCRCRHCOROOIIIR()) {
         com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
            var1,
            com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR.create(
               "lunar", "icons/settings/checked-14x14.png"
            ),
            3.0F,
            this.x + 1.0F,
            this.y + 2.5F,
            -1
         );
      }
   }

   @Override
   public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      char var1, com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2
   ) {
   }

   @Override
   public void close() {
   }

   @Generated
   public void IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH(Runnable var1) {
      this.ICIRCIIHIROCIOCOCRCCIHRRCROCCR = var1;
   }
}
