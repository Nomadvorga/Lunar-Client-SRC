package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRHHIHCRCCIORIOOIIHROOIIRHIOHH;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CRHICOOOCRHRIIHHOHHCRHICHIHROC;
import java.util.ArrayList;
import java.util.List;

public abstract class OOOIOHCCCRHHIIRHHIORRIOIRORICO extends ICOIIRIRRICCHHCCHRIHCHIROCOOHO {
   protected final float ORCRIIOCIHHOCHRRROIHCRCCOHICOR;
   protected final float RICIHRHHCRRHICRROHORRIIIOHHHHO;
   protected float CRHHOIHRRCHHOOCRICIRHOCCOROCRR;
   protected float CIRCRCORIORCHRRIRCCHHIRHIOCIRC;
   private List<HRHHIHCRCCIORIOOIIHROOIIRHIOHH<?>> HCRHHRRHRCIICIROHIIIHRRCRIRRCR;
   protected float RHHHCICIORHHICOROIRRIORIICOORO = 20.0F;

   public OOOIOHCCCRHHIIRHHIORRIOIRORICO(float var1, float var2) {
      this.ORCRIIOCIHHOCHRRROIHCRCCOHICOR = var1;
      this.RICIHRHHCRRHICRROHORRIIIOHHHHO = var2;
   }

   @Override
   protected List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> ROOCHCRRHORROCOHIIOCRIICHORCOI() {
      List var1 = super.ROOCHCRRHORROCOHIIOCRIICHORCOI();
      List var2 = this.CCHICOCIOIOCROOHOIORRCOOCHRRCI();
      ArrayList var3 = new ArrayList(var1);
      this.HCRHHRRHRCIICIROHIIIHRRCRIRRCR = new ArrayList<>();
      var2.stream().map(var0 -> var0.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)null)).forEach(var2x -> {
         this.HCRHHRRHRCIICIROHIIIHRRCRIRRCR.add((HRHHIHCRCCIORIOOIIHROOIIRHIOHH<?>)var2x);
         var3.add(var2x);
      });
      return var3;
   }

   @Override
   public void initGui() {
      this.CRHHOIHRRCHHOOCRICIRHOCCOROCRR = this.IOHHROROHRRIROCHHIOCRIHCHRIOHC() / 2.0F - this.ORCRIIOCIHHOCHRRROIHCRCCOHICOR / 2.0F;
      this.CIRCRCORIORCHRRIRCCHHIRHIOCIRC = this.RIOICRRCIHCOORIOHIRHCIHOHOIHOI() / 2.0F - this.RICIHRHHCRRHICRROHORRIIIOHHHHO / 2.0F;
      super.initGui();
   }

   @Override
   public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, int var2, int var3, float var4) {
      float var5 = 0.0F;
      int var6 = 0;
      float var7 = this.CIRCRCORIORCHRRIRCCHHIRHIOCIRC + 27.0F;

      for (HRHHIHCRCCIORIOOIIHROOIIRHIOHH var9 : this.HCRHHRRHRCIICIROHIIIHRRCRIRRCR) {
         if (!var9.getOption().isHidden()) {
            boolean var10 = var9.COIRIRRHOOOIHCRHCHOCOHOHRIIHCC();
            boolean var11 = var9.getOption() instanceof CRHICOOOCRHRIIHHOHHCRHICHIHROC;
            float var12 = this.ORCRIIOCIHHOCHRRROIHCRCCOHICOR - this.RHHHCICIORHHICOROIRRIORIICOORO;
            float var13 = var10 ? var12 / 2.0F : var12;
            if (var6 == 2) {
               var6 = 0;
               var7 += var5;
               var5 = 0.0F;
            }

            if (!var10) {
               var6 = 0;
               var7 += var5;
               var5 = 0.0F;
            }

            if (var9.getHeight() > var5) {
               var5 = var9.getHeight() + 6.0F;
            }

            var9.COIRICIRIIORIRCORHOHICHOHHHRHO(
               this.CRHHOIHRRCHHOOCRICIRHOCCOROCRR + (var11 ? 0.0F : 15.0F) + var6 * (this.ORCRIIOCIHHOCHRRROIHCRCCOHICOR / 2.0F), var7, var13
            );
            if (!var10) {
               var7 += var5;
               var5 = 0.0F;
            } else {
               if (this.HCRHHRRHRCIICIROHIIIHRRCRIRRCR.get(this.HCRHHRRHRCIICIROHIIIHRRCRIRRCR.size() - 1) == var9) {
                  var7 += var5;
               }

               var6++;
            }
         }
      }

      super.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, var2, var3, var4);
   }

   @Override
   public void OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, float var2, float var3) {
      var1.OIIRHIIOIORCIRIOHCHIOOICRHRHIR();
      var1.push();
      var1.translate(0.0, 0.0, 100.0);

      for (HRHHIHCRCCIORIOOIIHROOIIRHIOHH var5 : this.HCRHHRRHRCIICIROHIIIHRRCRIRRCR) {
         if (var5.CORCRIRHROCICICHRHCIRCIHRHCIIO(var2, var3)) {
            var5.ROHRORIOICHORHHHCRCIIRRHCCCOIR(var1, var2, var3);
         }
      }

      var1.pop();
   }
}
