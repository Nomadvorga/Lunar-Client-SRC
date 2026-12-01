package com.moonsworth.lunar.client.util.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
   public static final CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RRHHRIICIROIIRHCRCRROHORRCHOHC = new CIOOHHCHIIHOOIIRRIIHHRCOICOIOC();
   public float[] IICCOCCIHCOCCHHCIHRICROHHOOIHR = new float[16];
   public int size = 0;

   public void ROOHICICCOOOCHOHCCRCCIRHCHOHCI(int var1) {
      int var2 = this.IICCOCCIHCOCCHHCIHRICROHHOOIHR.length - this.size;
      if (var2 < var1) {
         float[] var3 = new float[Math.max(this.IICCOCCIHCOCCHHCIHRICROHHOOIHR.length * 2, this.size + var1)];
         System.arraycopy(this.IICCOCCIHCOCCHHCIHRICROHHOOIHR, 0, var3, 0, this.IICCOCCIHCOCCHHCIHRICROHHOOIHR.length);
         this.IICCOCCIHCOCCHHCIHRICROHHOOIHR = var3;
      }
   }
}
