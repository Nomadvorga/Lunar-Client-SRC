package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.client.util.IICICHCOORCHOCOHHHRIICIRCOOROC;
import com.moonsworth.lunar.client.util.IROHHIRHRCOOHRHIOOCRHCHHIIRRII;
import java.util.concurrent.atomic.AtomicBoolean;

public abstract class OHICCRROROHOORIOHHOIHIHHIRCOHC
   extends com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
   protected IROHHIRHRCOOHRHIOOCRHCHHIIRRII OROHHOOCIHIROIRIICIHOHOROIHRIH = new IROHHIRHRCOOHRHIOOCRHCHHIIRRII();
   protected AtomicBoolean OROORHHOOCHORHHHIHIHHOIIHCHRRI = new AtomicBoolean();

   public OHICCRROROHOORIOHHOIHIHHIRCOHC(
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1
   ) {
      super(var1);
   }

   protected void RCORHCHCCORHIOICHIHCOOHHHOOHHH(float var1, float var2) {
      if (this.OROORHHOOCHORHHHIHIHHOIIHCHRRI.get()) {
         if (!com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIROCHRHRCOOIIRIOROIOICOOHHORH()
            .ORRHOCCIOCCOHRHRRCRHRCROROCIOI(0)) {
            this.OROORHHOOCHORHHHIHIHHOIIHCHRRI.set(false);
            return;
         }

         double var3 = var1 - this.OROHHOOCIHIROIRIICIHOHOROIHRIH.x;
         double var5 = var2 - this.OROHHOOCIHIROIRIICIHOHOROIHRIH.y;
         IICICHCOORCHOCOHHHRIICIRCOOROC var7 = com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.IROICCOROICCRCOCCOHHHRORCHRIRR();
         if (var3 >= var7.CIOHIIOHHRHCRIRIRROCORHCOOCOCR() - this.width / 2.0F) {
            var3 = (float)var7.CIOHIIOHHRHCRIRIRROCORHCOOCOCR() - this.width / 2.0F;
         } else if (var3 <= -this.width / 2.0F) {
            var3 = -this.width / 2.0F;
         }

         if (var5 >= var7.OOHIROHRCRCHIHCIHCRRCIRHCHHRII() - this.height / 2.0F) {
            var5 = (float)var7.OOHIROHRCRCHIHCIHCRRCIRHCHHRII() - this.height / 2.0F;
         } else if (var5 <= -this.height / 2.0F) {
            var5 = -this.height / 2.0F;
         }

         this.CRHICOOOCRHRIIHHOHHCRHICHIHROC((float)var3, (float)var5, this.width, this.height);
      }
   }

   protected void ORROHCOIIRHIHRRRICICIHOOCIOIRO(float var1, float var2) {
      this.OROHHOOCIHIROIRIICIHOHOROIHRIH.set(var1 - this.x, var2 - this.y);
      this.OROORHHOOCHORHHHIHIHHOIIHCHRRI.set(true);
   }

   protected void HORHCHOROCHRRHHICRRHORORRRRHHH() {
      if (this.OROORHHOOCHORHHHIHIHHOIIHCHRRI.get()) {
         this.OROORHHOOCHORHHHIHIHHOIIHCHRRI.set(false);
      }
   }
}
