package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import lombok.Generated;

public class HRIOHIIRHHRHHCRORHHIIIICCRRICC
   extends com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
   private Runnable ICIRCIIHIROCIOCOCRCCIHRRCROCCR;
   private boolean state;
   private String text;

   public HRIOHIIRHHRHHCRORHHIIIICCRRICC(
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1, boolean var2
   ) {
      this(var1, var2, "");
   }

   public HRIOHIIRHHRHHCRORHHIIIICCRRICC(
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1, boolean var2, String var3
   ) {
      super(var1);
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((var1x, var2x, var3x) -> {
         this.state = !this.state;
         if (this.ICIRCIIHIROCIOCOCRCCIHRRCROCCR != null) {
            this.ICIRCIIHIROCIOCOCRCCIHRRCROCCR.run();
         }

         return true;
      });
      this.state = var2;
      this.text = var3;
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
      com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCIICRCIIOOHOCOROCCIIOHIRHIIR()
         .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var1, this.text, this.x + 13.0F, this.y + 1.5F, -4079426);
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
         var1,
         this.x + 3.0F,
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
         var1, this.x + 4.0F, this.y + 3.0F, 6.0F, 6.0F, 2.0F, 905969663, true, true, true, true
      );
      if (this.state) {
         com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
            var1,
            com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR.create(
               "lunar", "icons/settings/checked-14x14.png"
            ),
            3.0F,
            this.x + 4.0F,
            this.y + 2.6F,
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

   @Generated
   public boolean HOOHCCCOIHCHCHOHIHIIRCHROHCRRR() {
      return this.state;
   }
}
