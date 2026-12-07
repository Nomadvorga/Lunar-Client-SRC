package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

public class OHICCRROROHOORIOHHOIHIHHIRCOHC extends RRHICHRIRRRCORIIIOICHIOIROCCRO {
   private boolean IOHRIOIIORRCHRHHCIOHOIRHOORIIH;

   public OHICCRROROHOORIOHHOIHIHHIRCOHC(long var1) {
      super(var1, 1.0F);
   }

   public OHICCRROROHOORIOHHOIHIHHIRCOHC(long var1, float var3) {
      super(var1, var3);
   }

   public float HRIIHIRIRHRHCRRHOIIRRRRCIRHRHH(boolean var1) {
      this.HROOHCOIOIOCOHHHCIOHHOOCRHROOR(var1);
      if (this.RCCRRIHCCIOHICHCOCIICIRORORIHR()) {
         return super.RRCCOOCROOIICIIHROCRHCOHHCCOIR();
      } else {
         return var1 ? 1.0F : 0.0F;
      }
   }

   private void HROOHCOIOIOCOHHHCIOHHOOCRHROOR(boolean var1) {
      if (var1 && !this.IOHRIOIIORRCHRHHCIOHOIRHOORIIH) {
         this.IOHRIOIIORRCHRHHCIOHOIRHOORIIH = true;
         this.start();
      } else if (this.IOHRIOIIORRCHRHHCIOHOIRHOORIIH && !var1) {
         this.IOHRIOIIORRCHRHHCIOHOIRHOORIIH = false;
         this.start();
      }
   }
}
