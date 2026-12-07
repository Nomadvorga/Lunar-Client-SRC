package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HHIICHROIRHHCIRCIIOCOOHICCRIOC;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHICCRROROHOORIOHHOIHIHHIRCOHC;
import com.moonsworth.lunar.client.util.IICICHCOORCHOCOHHHRIICIRCOOROC;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import lombok.Generated;

public abstract class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO extends OHICCRROROHOORIOHHOIHIHHIRCOHC {
   protected List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> CCCICCRHORIRCCORRRCIHCIOIICOII = Collections.synchronizedList(this.ORRRHRHIOORIRIOHCIIOCOHHOICRIH());
   protected HHIICHROIRHHCIRCIIOCOOHICCRIOC RORRHCHHHRHRORRRCOORIRRCOCIHIC;

   public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1) {
      super(var1);
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         (var1x, var2, var3) -> {
            for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var5 : this.CCCICCRHORIRCCORRRCIHCIOIICOII) {
               if (var5.COCIOCRRHIIRIROIHICIROOIIHCHIR(var1x, var2)
                  && this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var5, var1x, var2)
                  && var5.CORCRIRHROCICICHRHCIRCIHRHCIIO(var1x, var2, var3)) {
                  ICOIIRIRRICCHHCCHRIHCHIROCOOHO.COIIRORIOORICRRHCHOIHICHOIHOOR();
                  return true;
               }
            }

            if (this.RORRHCHHHRHRORRRCOORIRRCOCIHIC != null
               && this.RORRHCHHHRHRORRRCOORIRRCOCIHIC.COCIOCRRHIIRIROIHICIROOIIHCHIR(var1x, var2)
               && this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.RORRHCHHHRHRORRRCOORIRRCOCIHIC, var1x, var2)
               && this.RORRHCHHHRHRORRRCOORIRRCOCIHIC.CORCRIRHROCICICHRHCIRCIHRHCIIO(var1x, var2, var3)) {
               ICOIIRIRRICCHHCCHRIHCHIROCOOHO.COIIRORIOORICRRHCHOIHICHOIHOOR();
               return true;
            } else {
               return true;
            }
         }
      );
      this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
         (var1x, var2, var3) -> {
            if (this.RORRHCHHHRHRORRRCOORIRRCOCIHIC != null && !this.RORRHCHHHRHRORRRCOORIRRCOCIHIC.COCIOCRRHIIRIROIHICIROOIIHCHIR(var1x, var2)) {
               this.RORRHCHHHRHRORRRCOORIRRCOCIHIC = null;
            }

            for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var5 : this.CCCICCRHORIRCCORRRCIHCIOIICOII) {
               if ((!var5.COCIOCRRHIIRIROIHICIROOIIHCHIR(var1x, var2) || !this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var5, var1x, var2))
                  && var5.CICIOCIOOCROCIORCRHOHHRRIOOHHI(var1x, var2, var3)) {
                  return true;
               }
            }

            return false;
         }
      );
   }

   public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HHIICHROIRHHCIRCIIOCOOHICCRIOC var1) {
      this.RORRHCHHHRHRORRRCOORIRRCOCIHIC = var1;
   }

   protected abstract List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> ORRRHRHIOORIRIOHCIIOCOHHOICRIH();

   @Override
   protected void RCORHCHCCORHIOICHIHCOOHHHOOHHH(float var1, float var2) {
      if (this.OROORHHOOCHORHHHIHIHHOIIHCHRRI.get()) {
         if (!com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIROCHRHRCOOIIRIOROIOICOOHHORH()
            .ORRHOCCIOCCOHRHRRCRHRCROROCIOI(0)) {
            this.OROORHHOOCHORHHHIHIHHOIIHCHRRI.set(false);
            return;
         }

         float var3 = var1 - this.OROHHOOCIHIROIRIICIHOHOROIHRIH.x;
         float var4 = var2 - this.OROHHOOCIHIROIRIICIHOHOROIHRIH.y;
         IICICHCOORCHOCOHHHRIICIRCOOROC var5 = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.IROICCOROICCRCOCCOHHHRORCHRIRR();
         if (var3 >= var5.CIOHIIOHHRHCRIRIRROCORHCOOCOCR() - this.width / 2.0F) {
            var3 = (float)var5.CIOHIIOHHRHCRIRIRROCORHCOOCOCR() - this.width / 2.0F;
         } else if (var3 <= -this.width / 2.0F) {
            var3 = -this.width / 2.0F;
         }

         if (var4 >= var5.OOHIROHRCRCHIHCIHCRRCIRHCHHRII() - this.height / 2.0F) {
            var4 = (float)var5.OOHIROHRCRCHIHCIHCRRCIRHCHHRII() - this.height / 2.0F;
         } else if (var4 <= -this.height / 2.0F) {
            var4 = -this.height / 2.0F;
         }

         float var6 = this.x - var3;
         float var7 = this.y - var4;
         this.CRHICOOOCRHRIIHHOHHCRHICHIHROC(var3, var4, this.width, this.height);

         for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var9 : this.CCCICCRHORIRCCORRRCIHCIOIICOII) {
            var9.CRHICOOOCRHRIIHHOHHCRHICHIHROC(var9.getX() - var6, var9.getY() - var7, var9.getWidth(), var9.getHeight());
         }
      }
   }

   @Override
   public void update() {
      for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var2 : this.CCCICCRHORIRCCORRRCIHCIOIICOII) {
         var2.update();
      }
   }

   @Override
   public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, float var2, float var3, boolean var4) {
      for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var6 : this.CCCICCRHORIRCCORRRCIHCIOIICOII) {
         var6.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var1, var2, var3, var4 && this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var6, var2, var3));
      }

      if (this.RORRHCHHHRHRORRRCOORIRRCOCIHIC != null) {
         this.RORRHCHHHRHRORRRCOORIRRCOCIHIC
            .CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var1, var2, var3, var4 && this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.RORRHCHHHRHRORRRCOORIRRCOCIHIC, var2, var3));
      }
   }

   @Override
   public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      char var1, com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2
   ) {
      for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var4 : this.CCCICCRHORIRCCORRRCIHCIOIICOII) {
         var4.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, var2);
      }
   }

   @Override
   public boolean OHCHCIIRRHCIOICIRRHHCRICOHCIOO(int var1) {
      if (super.OHCHCIIRRHCIOICIRRHHCRICOHCIOO(var1)) {
         return true;
      }

      for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var3 : this.CCCICCRHORIRCCORRRCIHCIOIICOII) {
         if (var3.OHCHCIIRRHCIOICIRRHHCRICOHCIOO(var1)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void close() {
      for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var2 : this.CCCICCRHORIRCCORRRCIHCIOIICOII) {
         var2.close();
      }
   }

   protected boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1, float var2, float var3, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC... var4) {
      List var5 = Arrays.asList(var4);
      if (var1 == this.RORRHCHHHRHRORRRCOORIRRCOCIHIC) {
         return true;
      }

      boolean var6 = true;

      for (int var7 = this.CCCICCRHORIRCCORRRCIHCIOIICOII.size() - 1; var7 >= 0; var7--) {
         CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var8 = this.CCCICCRHORIRCCORRRCIHCIOIICOII.get(var7);
         if (var8 == var1) {
            break;
         }

         if (!var5.contains(var8)) {
            if (this.RORRHCHHHRHRORRRCOORIRRCOCIHIC != null && this.RORRHCHHHRHRORRRCOORIRRCOCIHIC.COCIOCRRHIIRIROIHICIROOIIHCHIR(var2, var3)) {
               var6 = false;
               break;
            }

            if (var8.COCIOCRRHIIRIROIHICIROOIIHCHIR(var2, var3)) {
               var6 = false;
               break;
            }
         }
      }

      return var6;
   }

   @Generated
   public List<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> OHCOCCHIHOHHICHOOIICIOHRCHOHIH() {
      return this.CCCICCRHORIRCCORRRCIHCIOIICOII;
   }

   @Generated
   public HHIICHROIRHHCIRCIIOCOOHICCRIOC CRCOCIIORHIRRRHICRIOOICHHHORHI() {
      return this.RORRHCHHHRHRORRRCOORIRRCOCIHIC;
   }
}
