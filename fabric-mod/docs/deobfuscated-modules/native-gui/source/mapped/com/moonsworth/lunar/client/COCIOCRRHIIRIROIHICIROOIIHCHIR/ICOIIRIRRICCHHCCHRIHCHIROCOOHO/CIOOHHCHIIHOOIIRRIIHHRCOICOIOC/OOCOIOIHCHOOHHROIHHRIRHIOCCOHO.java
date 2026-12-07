package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import java.awt.Color;
import lombok.Generated;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO extends RRHICHRIRRRCORIIIOICHIOIROCCRO {
   private int CCRHROOIHIOCRHIOIOOIIHCHOOHOCI;
   private int ICRIOHRICRHIRCCHHOCRORICOHCORI;
   private boolean OIHIHICIRRHORCRHCORIRRCIOCIHRR;

   public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(long var1, int var3, int var4) {
      super(var1);
      this.CCRHROOIHIOCRHIOIOOIIHCHOOHOCI = var3;
      this.ICRIOHRICRHIRCCHHOCRORICOHCORI = var4;
   }

   public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(int var1, int var2) {
      this(125L, var1, var2);
   }

   public float OHRHCHRCRHRRHICOCRRCOROHIOCHOO(boolean var1) {
      this.HROOHCOIOIOCOHHHCIOHHOOCRHROOR(var1);
      if (this.RCCRRIHCCIOHICHCOCIICIRORORIHR()) {
         float var2 = super.RRCCOOCROOIICIIHROCRHCOHHCCOIR();
         return this.OIHIHICIRRHORCRHCORIRRCIOCIHRR ? var2 : 1.0F - var2;
      } else {
         return this.OIHIHICIRRHORCRHCORIRRCIOCIHRR ? 1.0F : 0.0F;
      }
   }

   public int OHCOOCHRIORIROIHHCOOIRRCCHOCOC(boolean var1) {
      this.HROOHCOIOIOCOHHHCIOHHOOCRHROOR(var1);
      if (this.RCCRRIHCCIOHICHCOCIICIRORORIHR()) {
         float var2 = super.RRCCOOCROOIICIIHROCRHCOHHCCOIR();
         Color var3 = new Color(this.OIHIHICIRRHORCRHCORIRRCIOCIHRR ? this.CCRHROOIHIOCRHIOIOOIIHCHOOHOCI : this.ICRIOHRICRHIRCCHHOCRORICOHCORI, true);
         Color var4 = new Color(this.OIHIHICIRRHORCRHCORIRRCIOCIHRR ? this.ICRIOHRICRHIRCCHHOCRORICOHCORI : this.CCRHROOIHIOCRHIOIOOIIHCHOOHOCI, true);
         int var5 = (int)Math.abs(var2 * var4.getRed() + (1.0F - var2) * var3.getRed());
         int var6 = (int)Math.abs(var2 * var4.getGreen() + (1.0F - var2) * var3.getGreen());
         int var7 = (int)Math.abs(var2 * var4.getBlue() + (1.0F - var2) * var3.getBlue());
         int var8 = (int)Math.abs(var2 * var4.getAlpha() + (1.0F - var2) * var3.getAlpha());
         return (var8 & 0xFF) << 24 | (var5 & 0xFF) << 16 | (var6 & 0xFF) << 8 | var7 & 0xFF;
      } else {
         return var1 ? this.ICRIOHRICRHIRCCHHOCRORICOHCORI : this.CCRHROOIHIOCRHIOIOOIIHCHOOHOCI;
      }
   }

   private void HROOHCOIOIOCOHHHCIOHHOOCRHROOR(boolean var1) {
      if (var1 && !this.OIHIHICIRRHORCRHCORIRRCIOCIHRR) {
         this.OIHIHICIRRHORCRHCORIRRCIOCIHRR = true;
         this.start();
      } else if (this.OIHIHICIRRHORCRHCORIRRCIOCIHRR && !var1) {
         this.OIHIHICIRRHORCRHCORIRRCIOCIHRR = false;
         this.start();
      }
   }

   @Generated
   public void CCRHRCHCHRROCRRCRIICHCHRRHRRRH(int var1) {
      this.CCRHROOIHIOCRHIOIOOIIHCHOOHOCI = var1;
   }

   @Generated
   public void HIROCRRRRIOROOOCOHRIHICHCIRRIC(int var1) {
      this.ICRIOHRICRHIRCCHHOCRORICOHCORI = var1;
   }

   @Generated
   public int IHHCHORHCHCIOOOIHRRHHICIRCRHRR() {
      return this.ICRIOHRICRHIRCCHHOCRORICOHCORI;
   }
}
