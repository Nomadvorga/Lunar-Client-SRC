package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ORROHCOIIRHIHRRRICICIHOOCIOIRO<T extends Enum<T> & com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.COCIOCRRHIIRIROIHICIROOIIHCHIR>
   extends HRHHIHCRCCIORIOOIIHROOIIRHIOHH<com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OHICCRROROHOORIOHHOIHIHHIRCOHC<T>> {
   private static final com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HICRCRRICORCOCCCIHHCOCHOROROII = com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OCHOORIROHRCHCOOIOCCCCHIOIRIRH;
   private static final int ORICOIHCOHRHIOHRCRHCHRIICRRCIR = 10;
   private final List<Enum<T>> HIOOCHHOCHCOCIHCCIRRHHCIIRRCCR = new ArrayList<>();
   private final List<com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> OICIORHRIHIIHIRICRIHICRHOIOIIH = new ArrayList<>();
   private final List<com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> HOHHCHRCHROCROHRICICICHRIRCRHO = new ArrayList<>();

   public ORROHCOIIRHIHRRRICICIHOOCIOIRO(
      com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OHICCRROROHOORIOHHOIHIHHIRCOHC<T> var1,
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var2
   ) {
      super(var1, var2);
      Class var3 = ((Enum)var1.get()).getClass();
      Enum[] var4 = (Enum[])var3.getEnumConstants();

      for (Enum var8 : var4) {
         this.HIOOCHHOCHCOCIHCCIRRHHCIIRRCCR.add(var8);
         this.OICIORHRIHIIHIRICRIHICRHOIOIIH
            .add(
               new com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
                  553648127, -1593835521
               )
            );
         this.HOHHCHRCHROCROHRICICICHRIRCRHO
            .add(
               new com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
                  553648127, 1174405119
               )
            );
      }

      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((var2x, var3x, var4x) -> {
         float var5 = (this.width - 10 * (this.HIOOCHHOCHCOCIHCCIRRHHCIIRRCCR.size() - 1)) / this.HIOOCHHOCHCOCIHCCIRRHHCIIRRCCR.size();
         int var6 = (int)((var2x - this.x) / (var5 + 10.0F));
         if (var6 >= 0 && var6 < this.HIOOCHHOCHCOCIHCCIRRHHCIIRRCCR.size()) {
            if ((var2x - this.x) % (var5 + 10.0F) > var5) {
               return false;
            }

            var1.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR((T)this.HIOOCHHOCHCOCIHCCIRRHHCIIRRCCR.get(var6));
            return true;
         } else {
            return false;
         }
      });
   }

   @Override
   public void COIRICIRIIORIRCORHOHICHOHHHRHO(float var1, float var2, float var3) {
      super.CRHICOOOCRHRIIHHOHHCRHICHIHROC(var1, var2, var3, this.getHeight());
   }

   @Override
   public float getHeight() {
      return this.getOption().isHidden() ? 0.0F : 15.0F;
   }

   @Override
   public boolean COIRIRRHOOOIHCRHCHOCOHOHRIIHCC() {
      return false;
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
      float var5 = (this.width - 10 * (this.HIOOCHHOCHCOCIHCCIRRHHCIIRRCCR.size() - 1)) / this.HIOOCHHOCHCOCIHCCIRRHHCIIRRCCR.size();
      var4 = var4 && this.COCIOCRRHIIRIROIHICIROOIIHCHIR(var2, var3);
      float var6 = this.y + 2.0F;
      float var7 = this.x;

      for (int var8 = 0; var8 < this.HIOOCHHOCHCOCIHCCIRRHHCIIRRCCR.size(); var8++) {
         Enum var9 = this.HIOOCHHOCHCOCIHCCIRRHHCIIRRCCR.get(var8);
         boolean var10 = var9 == this.getOption().get();
         boolean var11 = var4 && var2 > var7 && var2 < var7 + var5;
         int var12 = this.OICIORHRIHIIHIRICRIHICRHOIOIIH.get(var8).OHCOOCHRIORIROIHHCOOIRRCCHOCOC(var10);
         int var13 = this.HOHHCHRCHROCROHRICICICHRIRCRHO.get(var8).OHCOOCHRIORIROIHHCOOIRRCCHOCOC(var11);
         com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
            var1, var7, var6, var5, this.height - 3.0F, 4.0F, 1076176165, var12, var13
         );
         String var14 = var9.toString().toUpperCase(Locale.ROOT).replace("", " ").trim();
         float var15 = (int)(var7 + var5 / 2.0F - HICRCRRICORCOCCCIHHCOCHOROROII.HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR(var14) / 2.0F);
         float var16 = (int)(var6 + (this.height - 3.0F) / 2.0F - HICRCRRICORCOCCCIHHCOCHOROROII.getHeight());
         HICRCRRICORCOCCCIHHCOCHOROROII.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var1, var14, var15 + 1.0F, var16 + 1.0F, 536870912);
         HICRCRRICORCOCCCIHHCOCHOROROII.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var1, var14, var15, var16, -4275267);
         var7 += var5 + 10.0F;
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

   @Override
   public boolean CORCRIRHROCICICHRHCIRCIHRHCIIO(float var1, float var2) {
      return false;
   }
}
