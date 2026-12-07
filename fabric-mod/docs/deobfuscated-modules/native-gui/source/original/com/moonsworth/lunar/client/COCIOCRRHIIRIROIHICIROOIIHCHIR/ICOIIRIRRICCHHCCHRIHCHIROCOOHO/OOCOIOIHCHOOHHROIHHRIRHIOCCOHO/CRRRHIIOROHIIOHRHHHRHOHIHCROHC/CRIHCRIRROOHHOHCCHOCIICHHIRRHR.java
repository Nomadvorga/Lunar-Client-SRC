package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import lombok.Generated;

public class CRIHCRIRROOHHOHCCHOCIICHHIRRHR
   extends com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
   private static final HHHIHHHCCHIORIOORIHOICHOORCOOR HOCRCCHHRCHRRHHHHORCRRICRIIRHO = HHHIHHHCCHIORIOORIHOICHOORCOOR.create(
      "lunar", "icons/assets/arrow-up-17x17-small.png"
   );
   private static final HHHIHHHCCHIORIOORIHOICHOORCOOR CCCROIROROIIRICIRRHOIIHRIHOCHI = HHHIHHHCCHIORIOORIHOICHOORCOOR.create(
      "lunar", "icons/assets/arrow-down-17x17-small.png"
   );
   private String text;
   private Runnable HRCOICCHOHOIRICIRHIRROHHOOICOC;
   private Runnable OHHRCOCRHCCCRIRIIRHOOIICOORHOO;
   private boolean isFirst;
   private boolean IHIIICIOHOROCIIRHRRRHCHIIIOOIH;
   private final com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO OOROHHHOHHOIHRIRICCHROOHRCHCCH;

   public CRIHCRIRROOHHOHCCHOCIICHHIRRHR(
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1, String var2
   ) {
      this(
         var1,
         var2,
         com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCIICRCIIOOHOCOROCCIIOHIRHIIR()
      );
   }

   public CRIHCRIRROOHHOHCCHOCIICHHIRRHR(
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1,
      String var2,
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var3
   ) {
      super(var1);
      this.text = var2;
      this.OOROHHHOHHOIHRIRICCHROOHRCHCCH = var3;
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
      boolean var5 = var4 && this.COCIOCRRHIIRIROIHICIROOIIHCHIR(var2, var3);
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         var1, this.x, this.y, this.width, this.height, 0.5F, -820044001, -820175587
      );
      float var6 = this.height - 8.0F;
      float var7 = this.y + 4.0F;
      float var8 = this.x + 4.0F;
      float var9 = this.x + this.height + 4.0F;
      boolean var10 = !this.isFirst && var5 && var2 >= this.x && var2 < this.x + this.height;
      boolean var11 = !this.IHIIICIOHOROCIIRHRRRHCHIIIOOIH && var5 && var2 >= this.x + this.height && var2 < this.x + 2.0F * this.height;
      if (!this.isFirst) {
         com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
            var1, HOCRCCHHRCHRRHHHHORCRRICRIIRHO, var8, var7, var6, var6, var10 ? -1 : -1342177281
         );
      }

      if (!this.IHIIICIOHOROCIIRHRRRHCHIIIOOIH) {
         com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
            var1, CCCROIROROIIRICIRRHOIIHRIHOCHI, var9, var7, var6, var6, var11 ? -1 : -1342177281
         );
      }

      this.OOROHHHOHHOIHRIRICCHROOHRCHCCH
         .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(
            var1,
            this.text,
            this.x + 2.0F * this.height + 4.0F,
            this.y + this.height / 2.0F - (this.OOROHHHOHHOIHRIRICCHROOHRCHCCH.getHeight() + 4.0F) / 2.0F,
            var5 ? -1 : -1342177281
         );
   }

   @Override
   public boolean CORCRIRHROCICICHRHCIRCIHRHCIIO(float var1, float var2, int var3) {
      if (!this.COCIOCRRHIIRIROIHICIROOIIHCHIR(var1, var2)) {
         return super.CORCRIRHROCICICHRHCIRCIHRHCIIO(var1, var2, var3);
      }

      if (!this.isFirst && var1 >= this.x && var1 < this.x + this.height) {
         if (this.HRCOICCHOHOIRICIRHIRROHHOOICOC != null) {
            this.HRCOICCHOHOIRICIRHIRROHHOOICOC.run();
         }

         return true;
      } else if (!this.IHIIICIOHOROCIIRHRRRHCHIIIOOIH && var1 >= this.x + this.height && var1 < this.x + 2.0F * this.height) {
         if (this.OHHRCOCRHCCCRIRIIRHOOIICOORHOO != null) {
            this.OHHRCOCRHCCCRIRIIRHOOIICOORHOO.run();
         }

         return true;
      } else {
         return super.CORCRIRHROCICICHRHCIRCIHRHCIIO(var1, var2, var3);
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
   public String getText() {
      return this.text;
   }

   @Generated
   public void setText(String var1) {
      this.text = var1;
   }

   @Generated
   public void HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(Runnable var1) {
      this.HRCOICCHOHOIRICIRHIRROHHOOICOC = var1;
   }

   @Generated
   public void RCORHCHCCORHIOICHIHCOOHHHOOHHH(Runnable var1) {
      this.OHHRCOCRHCCCRIRIIRHOOIICOORHOO = var1;
   }

   @Generated
   public void RORIIRIHCOCCRRORHRIHRRROOOHOOO(boolean var1) {
      this.isFirst = var1;
   }

   @Generated
   public void CHCOIIHRHRCOHROOORCOHHHCIRHCHI(boolean var1) {
      this.IHIIICIOHOROCIIRHRRRHCHIIIOOIH = var1;
   }
}
