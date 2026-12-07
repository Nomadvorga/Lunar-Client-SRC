package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import lombok.Generated;

public class OCOCOCCRHCHOHCCHOROCHRHOIIIIRR
   extends com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
   protected String text;
   protected final com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HOOOHOIIRHRCRHORIHHIIIIHCRIHRO;
   protected com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HHROCOCOCCRRCOIORRIROOCIIHHIOH = new com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
      540752699, 553648127
   );
   protected boolean active;
   protected float offset;

   public OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1, String var2
   ) {
      this(
         var1,
         var2,
         com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.IRIHHIHIHCCHCIICCCCRICOCIRRICO()
      );
   }

   public OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1,
      String var2,
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var3
   ) {
      super(var1);
      this.text = var2;
      this.HOOOHOIIRHRCRHORIHHIIIIHCRIHRO = var3;
      this.width = var3.HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR(this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this.text, new Object[0]).replace("", " ").trim()) + 16.0F;
   }

   public void CICIOCIOOCROCIORCRHOHHRRIOOHHI(float var1, float var2) {
      super.CRHICOOOCRHRIIHHOHHCRHICHIHROC(
         var1,
         var2,
         this.HOOOHOIIRHRCRHORIHHIIIIHCRIHRO
               .HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR(this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this.text, new Object[0]).replace("", " ").trim())
            + 16.0F,
         16.0F
      );
   }

   public void setText(String var1) {
      this.text = var1;
   }

   @Override
   public void update() {
   }

   @Override
   public void close() {
   }

   @Override
   public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      char var1, com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2
   ) {
   }

   @Override
   public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(
      com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1,
      float var2,
      float var3,
      boolean var4
   ) {
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         var1,
         this.x,
         this.y,
         this.width,
         this.height,
         4.0F,
         0,
         547529378,
         this.HHROCOCOCCRRCOIORRIROOCIIHHIOH.OHCOOCHRIORIROIHHCOOIRRCCHOCOC(this.active || var4 && this.COCIOCRRHIIRIROIHICIROOIIHCHIR(var2, var3))
      );
      float var5 = this.HOOOHOIIRHRCRHORIHHIIIIHCRIHRO.getHeight();
      String var6 = this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this.text, new Object[0]).replace("", " ").trim();
      this.HOOOHOIIRHRCRHORIHHIIIIHCRIHRO
         .HRIIORRRCCIIHRRIOHOHHIHROCIOHI(var1, var6, this.x + this.width / 2.0F + 1.0F, this.y + this.height / 2.0F - var5 + 1.0F - this.offset, 536870912);
      this.HOOOHOIIRHRCRHORIHHIIIIHCRIHRO
         .HRIIORRRCCIIHRRIOHOHHIHROCIOHI(
            var1,
            var6,
            this.x + this.width / 2.0F,
            this.y + this.height / 2.0F - var5 - this.offset,
            this.COCIOCRRHIIRIROIHICIROOIIHCHIR(var2, var3) && var4 ? -4275267 : -1765882947
         );
   }

   @Generated
   public String getText() {
      return this.text;
   }

   @Generated
   public void setActive(boolean var1) {
      this.active = var1;
   }

   @Generated
   public void RORRORIHIIOIOOIRHIHIIIHROCOHHR(float var1) {
      this.offset = var1;
   }
}
