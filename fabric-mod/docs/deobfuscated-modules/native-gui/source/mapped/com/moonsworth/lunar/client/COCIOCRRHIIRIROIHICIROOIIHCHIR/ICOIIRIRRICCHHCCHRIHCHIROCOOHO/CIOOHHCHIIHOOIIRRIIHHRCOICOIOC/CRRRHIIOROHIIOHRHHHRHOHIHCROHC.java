package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.client.util.ROHRORIOICHORHHHCRCIIRRHCCCOIR;
import recovered.nativegui.options.ColorOption;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC extends RRHICHRIRRRCORIIIOICHIOIROCCRO {
   private final ColorOption RRHIHCHCROOCOCRRIRIIOCIHHICIRI;
   private final ColorOption COOOOIRIIOHCROHIORRCRRICIIIOIH;
   private boolean state;

   public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(long var1, ColorOption var3, ColorOption var4) {
      super(var1);
      this.RRHIHCHCROOCOCRRIRIIOCIHHICIRI = var3;
      this.COOOOIRIIOHCROHIORRCRRICIIIOIH = var4;
   }

   public int OHCOOCHRIORIROIHHCOOIRRCCHOCOC(boolean var1) {
      return this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var1, 0.0F);
   }

   public int CRRRHIIOROHIIOHRHHHRHOHIHCROHC(boolean var1, float var2) {
      this.HROOHCOIOIOCOHHHCIOHHOOCRHROOR(var1);
      if (this.RCCRRIHCCIOHICHCOCIICIRORORIHR()) {
         float var3 = super.RRCCOOCROOIICIIHROCRHCOHHCCOIR();
         ColorOption var4 = this.state ? this.RRHIHCHCROOCOCRRIRIIOCIHHICIRI : this.COOOOIRIIOHCROHIORRCRRICIIIOIH;
         ColorOption var5 = this.state ? this.COOOOIRIIOHCROHIORRCRRICIIIOIH : this.RRHIHCHCROOCOCRRIRIIOCIHHICIRI;
         float var6 = Math.abs(var3 * var5.RCOROIRCCIOOIOHIOICHOHIHCRIRRO(var2) + (1.0F - var3) * var4.RCOROIRCCIOOIOHIOICHOHIHCRIRRO(var2));
         float var7 = Math.abs(var3 * var5.ROOHICICCOOOCHOHCCRCCIRHCHOHCI(var2) + (1.0F - var3) * var4.ROOHICICCOOOCHOHCCRCCIRHCHOHCI(var2));
         float var8 = Math.abs(var3 * var5.RRIRRIHICRHRRHORRCIRIRRCRHHROR(var2) + (1.0F - var3) * var4.RRIRRIHICRHRRHORRCIRIRRCRHHROR(var2));
         float var9 = Math.abs(var3 * var5.HCIOHOHIHCHRRCORCCHRICCRRHICII(var2) + (1.0F - var3) * var4.HCIOHOHIHCHRRCORCCHRICCRRHICII(var2));
         return ROHRORIOICHORHHHCRCIIRRHCCCOIR.CCIHRCIHIIRIRCCRORROORHRRRICCC(var6, var7, var8, var9);
      } else {
         return var1
            ? this.COOOOIRIIOHCROHIORRCRRICIIIOIH.HHOOHHCICIICOHRRCORRHIOOCORHII(var2)
            : this.RRHIHCHCROOCOCRRIRIIOCIHHICIRI.HHOOHHCICIICOHRRCORRHIOOCORHII(var2);
      }
   }

   private void HROOHCOIOIOCOHHHCIOHHOOCRHROOR(boolean var1) {
      if (var1 && !this.state) {
         this.state = true;
         this.start();
      } else if (this.state && !var1) {
         this.state = false;
         this.start();
      }
   }
}
