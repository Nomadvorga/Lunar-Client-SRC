package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import java.util.Locale;

public class ICOIIRIRRICCHHCCHRIHCHIROCOOHO
   extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.HRIIORRRCCIIHRRIOHOHHIHROCIOHI>
   implements COOCOOOHIOOOOCHRIRIRORHOHIOCHR {
   public ICOIIRIRRICCHHCCHRIHCHIROCOOHO(
      com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.HRIIORRRCCIIHRRIOHOHHIHROCIOHI var1,
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var2
   ) {
      super(var1, var2);
   }

   @Override
   public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(
      com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1,
      float var2,
      float var3,
      boolean var4
   ) {
      float var5 = com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OIOCIIHCCRCCOIHICOORHCHCRCIRHR()
         .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var1, this.option.getName().toUpperCase(Locale.ROOT), this.x, this.y + 1.5F, 1356059603);
      if (this.option.get()) {
         com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
            var1,
            com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR.create(
               "lunar", "icons/down-arrow-32x32.png"
            ),
            var5 + 3.0F,
            this.y + 1.5F,
            7.0F,
            7.0F,
            -1
         );
      } else {
         com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
            var1,
            com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR.create(
               "lunar", "icons/right-arrow-32x32.png"
            ),
            var5 + 3.0F,
            this.y + 1.5F,
            7.0F,
            7.0F,
            -1
         );
      }

      if (this.option.get()) {
         this.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(var1, var2, var3);
      }

      super.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var1, var2, var3, var4);
   }

   @Override
   protected float HRCOROCROCHHHCIOCCIHHORCROROOR() {
      return 100.0F;
   }

   @Override
   protected float HOCIRCCHIOCIROHHHHCCOHCOIIICRO() {
      return 10.0F;
   }

   @Override
   protected boolean ORRHOCCIOCCOHRHRRCRHRCROROCIOI(float var1, float var2) {
      this.option.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(!this.option.get());
      return super.ORRHOCCIOCCOHRHRRCRHRCROROCIOI(var1, var2);
   }

   @Override
   protected float HHOICRIICHCIRORCHHORCCHCHCCHOH() {
      return 10.0F;
   }

   @Override
   protected float HHCHRIOOHOHHROIIROHIRRRCRRCOHO() {
      return -20.0F;
   }

   @Override
   public float getHeight() {
      return this.option.get() ? this.height : this.HOCIRCCHIOCIROHHHHCCOHCOIIICRO();
   }

   @Override
   public boolean COIRIRRHOOOIHCRHCHOCOHOHRIIHCC() {
      return false;
   }
}
