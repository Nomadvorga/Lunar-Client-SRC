package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRHHIHCRCCIORIOOIIHROOIIRHIOHH;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RCRCIRCCHIIHOCCRRICHICCCRHRHIH;
import com.moonsworth.lunar.client.util.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.COOCOOOHIOOOOCHRIRIRORHOHIOCHR;
import java.util.ArrayList;
import java.util.List;
import lombok.Generated;

public class OHICCRROROHOORIOHHOIHIHHIRCOHC
   extends HRHHIHCRCCIORIOOIIHROOIIRHIOHH<RRHICHRIRRRCORIIIOICHIOIROCCRO>
   implements com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
   private static final float OHCIICRORCCRRIRHHROIIIRHIRRCIR = 140.0F;
   private static final float CROICHHHCORHHOIHRRCCHOCOHICRCR = 5.0F;
   private static final float ORCRCROICIHIRCCCHRCIIHICRORIOH = 12.0F;
   private static final float COCCHRICCCICCHORHIHCOOORHCOIOR = 10.0F;
   private final List<CRIHCRIRROOHHOHCCHOCIICHHIRRHR> HRHOCHHRORRCCHRIOIORCIORCICOII = new ArrayList<>();
   private final RCRCIRCCHIIHOCCRRICHICCCRHRHIH OCOORIHHCCHIRCROCROOORCHIORCHR = new RCRCIRCCHIIHOCCRRICHICCCRHRHIH(this);

   public OHICCRROROHOORIOHHOIHIHHIRCOHC(
      RRHICHRIRRRCORIIIOICHIOIROCCRO var1,
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var2
   ) {
      super(var1, var2);
      this.option.COCRHOOHOCCIIRORRHHCRCHOHHCHCI(var1x -> this.CROIOIHCIIHICOIHIIIHCHIHHCIOIH());
      this.CROIOIHCIIHICOIHIIIHCHIHHCIOIH();
   }

   private void CROIOIHCIIHICOIHIIIHCHIHHCIOIH() {
      this.HRHOCHHRORRCCHRIOIORCIORCICOII.clear();
      List var1 = this.option.get();

      for (int var2 = 0; var2 < var1.size(); var2++) {
         int var3 = var2;
         CRIHCRIRROOHHOHCCHOCIICHHIRRHR var4 = new CRIHCRIRROOHHOHCCHOCIICHHIRRHR(this, (String)var1.get(var3));
         var4.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(() -> this.RCROIRIHIHHHRCHROCHRCCCICCROHR(var3));
         var4.RCORHCHCCORHIOICHIHCOOHHHOOHHH(() -> this.HOCCCHCIRCORHRCCHCCORIICCROIRO(var3));
         var4.RORIIRIHCOCCRRORHRIHRRROOOHOOO(var3 == 0);
         var4.CHCOIIHRHRCOHROOORCOHHHCIRHCHI(var3 == var1.size() - 1);
         this.HRHOCHHRORRCCHRIOIORCIORCICOII.add(var4);
      }

      this.CRHICOOOCRHRIIHHOHHCRHICHIHROC(this.x, this.y, this.width, this.height);
   }

   @Override
   public void COIRICIRIIORIRCORHOHICHOHHHRHO(float var1, float var2, float var3) {
      this.CRHICOOOCRHRIIHHOHHCRHICHIHROC(var1, var2, var3 - 5.0F, this.getHeight());
   }

   @Override
   public void CRHICOOOCRHRIIHHOHHCRHICHIHROC(float var1, float var2, float var3, float var4) {
      super.CRHICOOOCRHRIIHHOHHCRHICHIHROC(var1, var2, var3, var4);
      float var5 = var3 - 10.0F;
      this.OCOORIHHCCHIRCROCROOORCHIORCHR.CRHICOOOCRHRIIHHOHHCRHICHIHROC(var1 + var5 - 4.0F, var2, 4.0F, var4 - 4.0F);

      for (int var6 = 0; var6 < this.HRHOCHHRORRCCHRIOIORCIORCICOII.size(); var6++) {
         this.HRHOCHHRORRCCHRIOIORCIORCICOII.get(var6).CRHICOOOCRHRIIHHOHHCRHICHIHROC(var1, var2 + var6 * 12.0F, var5, 12.0F);
      }
   }

   @Override
   public float getHeight() {
      return this.getOption().isHidden() ? 0.0F : Math.min(140.0F, 12.0F * this.HRHOCHHRORRCCHRIOIORCIORCICOII.size() + 2.0F);
   }

   @Override
   public boolean COIRIRRHOOOIHCRHCHOCOHOHRIIHCC() {
      return true;
   }

   private void RCROIRIHIHHHRCHROCHRCCCICCROHR(int var1) {
      ArrayList var2 = new ArrayList<>(this.option.get());
      if (var1 > 0 && var1 < var2.size()) {
         String var3 = (String)var2.get(var1 - 1);
         var2.set(var1 - 1, (String)var2.get(var1));
         var2.set(var1, var3);
         this.option.HRRIRIIHRHHHCHCRIHCRROCOOCOICI(var2);
      }
   }

   private void HOCCCHCIRCORHRCCHCCORIICCROIRO(int var1) {
      ArrayList var2 = new ArrayList<>(this.option.get());
      if (var1 >= 0 && var1 < var2.size() - 1) {
         String var3 = (String)var2.get(var1 + 1);
         var2.set(var1 + 1, (String)var2.get(var1));
         var2.set(var1, var3);
         this.option.HRRIRIIHRHHHCHCRIHCRROCOOCOICI(var2);
      }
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
      var1.push();
      COOCOOOHIOOOOCHRIRIRORHOHIOCHR var5 = COOCOOOHIOOOOCHRIRIRORHOHIOCHR.IOHHOHCICHOIRHRCCCRIOOHHHHIHRI();
      var5.HIHIOORROORIICRIHCRIIHRRHIRHOR(var1);
      var5.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var1, this.x, this.y, this.width, this.height);
      this.OCOORIHHCCHIRCROCROOORCHIORCHR.ORICIOIIIIIORCHCICCRHRORRRCCHR(12.0F * this.HRHOCHHRORRCCHRIOIORCIORCICOII.size());
      this.OCOORIHHCCHIRCROCROOORCHIORCHR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(var1, var2, var3, var4);
      var1.pop();
      if (!this.option.isDefault()) {
         boolean var6 = var4 && var3 >= this.y && var3 < this.y + 12.0F && var2 >= this.x + this.width - 10.0F;
         int var7 = com.moonsworth.lunar.client.util.ROHRORIOICHORHHHCRCIIRRHCCCOIR.CCIHRCIHIIRIRCCRORROORHRRRICCC(1.0F, 1.0F, 1.0F, var6 ? 0.9F : 0.65F);
         com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
            var1,
            com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OIOOROOOHOIHICCIRHROCOIHCCIRRR,
            this.x + this.width - 8.0F,
            this.y + 3.0F,
            6.0F,
            6.0F,
            var7
         );
      }

      for (CRIHCRIRROOHHOHCCHOCIICHHIRRHR var12 : this.HRHOCHHRORRCCHRIOIORCIORCICOII) {
         float var8 = var12.getY();
         var12.setY(var8 + this.OCOORIHHCCHIRCROCROOORCHIORCHR.HIIICRCHICHHHOOHRHHORRIHRIIOHH());
         boolean var9 = var12.getY() + var12.getHeight() < this.OCOORIHHCCHIRCROCROOORCHIORCHR.getY();
         boolean var10 = var12.getY() > this.y + this.height;
         if (!var9 && !var10) {
            var12.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var1, var2, var3 - this.OCOORIHHCCHIRCROCROOORCHIORCHR.HIIICRCHICHHHOOHRHHORRIHRIIOHH(), true);
         }

         var12.setY(var8);
      }

      var1.push();
      this.OCOORIHHCCHIRCROCROOORCHIORCHR.RRHICHRIRRRCORIIIOICHIOIROCCRO(var1, var2, var3, var4 && var2 > this.x + this.width - 4.0F);
      var5.IRIRRICCOHORHCCCIIOHOOCOIIROHI(var1);
      var5.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var1, this.x, this.y, this.width, this.height, 1.0F);
      var1.pop();
   }

   @Override
   public boolean OHCHCIIRRHCIOICIRRHHCRICOHCIOO(int var1) {
      return super.OHCHCIIRRHCIOICIRRHHCRICOHCIOO(var1) || this.OCOORIHHCCHIRCROCROOORCHIORCHR.OHCHCIIRRHCIOICIRRHHCRICOHCIOO(var1);
   }

   @Override
   public boolean CORCRIRHROCICICHRHCIRCIHRHCIIO(float var1, float var2, int var3) {
      if (var2 >= this.y && var2 < this.y + 12.0F && var1 >= this.x + this.width - 10.0F) {
         this.ROIOIOOIHROROHHCHRHROHROIROIRO();
         return true;
      }

      if (var2 >= this.OCOORIHHCCHIRCROCROOORCHIORCHR.getY()
         && var2 < this.OCOORIHHCCHIRCROCROOORCHIORCHR.getY() + this.OCOORIHHCCHIRCROCROOORCHIORCHR.getHeight()) {
         if (var1 >= this.OCOORIHHCCHIRCROCROOORCHIORCHR.getX()
            && var1 <= this.OCOORIHHCCHIRCROCROOORCHIORCHR.getX() + this.OCOORIHHCCHIRCROCROOORCHIORCHR.getWidth()) {
            this.OCOORIHHCCHIRCROCROOORCHIORCHR.CORCRIRHROCICICHRHCIRCIHRHCIIO(var1, var2, var3);
         } else {
            for (CRIHCRIRROOHHOHCCHOCIICHHIRRHR var5 : this.HRHOCHHRORRCCHRIOIORCIORCICOII) {
               if (var5.COCIOCRRHIIRIROIHICIROOIIHCHIR(var1, var2 - this.OCOORIHHCCHIRCROCROOORCHIORCHR.HIIICRCHICHHHOOHRHHORRIHRIIOHH())
                  && var5.CORCRIRHROCICICHRHCIRCIHRHCIIO(var1, var2 - this.OCOORIHHCCHIRCROCROOORCHIORCHR.HIIICRCHICHHHOOHRHHORRIHRIIOHH(), var3)) {
                  return true;
               }
            }
         }
      }

      return super.CORCRIRHROCICICHRHCIRCIHRHCIIO(var1, var2, var3);
   }

   @Override
   public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      char var1, com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2
   ) {
      for (CRIHCRIRROOHHOHCCHOCIICHHIRRHR var4 : this.HRHOCHHRORRCCHRIOIORCIORCICOII) {
         var4.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, var2);
      }
   }

   @Override
   public void close() {
   }

   @Override
   public boolean isEditing() {
      return false;
   }

   @Generated
   public RCRCIRCCHIIHOCCRRICHICCCRHRHIH OCIRROCRHOHCOORIOCOCOIHRIRRRRI() {
      return this.OCOORIHHCCHIRCROCROOORCHIORCHR;
   }
}
