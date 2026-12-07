package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import lombok.Generated;

public abstract class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
   protected long startTime;
   protected long OORRRICRHCROOCOCCHHCIOCIOOIRHO;
   protected long durationMs;
   protected boolean active = true;
   protected float ICROHCCRRIOROOIIRIICRRIOOHOHOR;
   protected long RRIRHOHCCHRHHOHRHOHROIHIOOIRRC;
   protected final float IHHIRHCOHCHICHCCCRHCICRIRCRROO;
   private boolean CICIIRIRHHHRCIOIOOCCIHOHHHORII;
   private int IORIOHHCOROORHCOOROOROOHOHCROC = 1;
   private int IIHOIOIICHHICIRRIRCHRRRCHORORI = 1;
   private boolean IIHIICOHHROOOOIRRRHHORHRHIICRR;
   private boolean RRHIORHHHCRHOROCHIIOHIOOHOIOIR;

   public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(long var1, float var3) {
      this.durationMs = var1;
      this.IHHIRHCOHCHICHCCCRHCICRIRCRROO = var3;
   }

   protected abstract float RCCRRHCRCCORHRRORCRCROHOHCOOIO();

   protected abstract long CCCIIRCCRROOHRROOHRICOCRRIIHOO(float var1);

   public void start() {
      this.startTime = System.currentTimeMillis();
      this.active = true;
   }

   public void RCIHRICOHHRRCHICIICHOHCCIROROH(long var1) {
      this.startTime = System.currentTimeMillis() - var1;
      this.active = true;
   }

   public void HHROCCHCOIHHCIRCROIHRROHRRORHO() {
      this.CICIIRIRHHHRCIOIOOCCIHOHHHORII = true;
   }

   public boolean COIHRCRCHIRHCHHICHHCIRHHRCIICC() {
      return this.startTime != 0L;
   }

   public boolean HHICRRIHHOHORRHOOHOOOIHCIHIHRO() {
      return this.CHIHHHHCHIHRHRCHOOHRHHROIOOIHI() <= 0L && this.active;
   }

   public void stop() {
      this.startTime = 0L;
      this.IORIOHHCOROORHCOOROOROOHOHCROC = 1;
      this.active = false;
   }

   public boolean RCCRRIHCCIOHICHCOCIICIRORORIHR() {
      return this.startTime != 0L && this.CHIHHHHCHIHRHRCHOOHRHHROIOOIHI() > 0L;
   }

   private float ICOOOHCHCHOHCROCCRCOIHOIHHCOCR() {
      if (this.startTime == 0L) {
         return 0.0F;
      } else {
         return this.CHIHHHHCHIHRHRCHOOHRHHROIOOIHI() <= 0L ? 1.0F : this.RCCRRHCRCCORHRRORCRCROHOHCOOIO();
      }
   }

   public float RRCCOOCROOIICIIHROCRHCOHHCCOIR() {
      if (this.startTime == 0L) {
         return 0.0F;
      }

      if (!this.HHICRRIHHOHORRHOOHOOOIHCIHIHRO()) {
         return this.active ? this.RCCRRHCRCCORHRRORCRCROHOHCOOIO() : this.ICROHCCRRIOROOIIRIICRRIOOHOHOR;
      }

      if (this.CICIIRIRHHHRCIOIOOCCIHOHHHORII
         || this.IIHOIOIICHHICIRRIRCHRRRCHORORI >= 1 && this.IORIOHHCOROORHCOOROOROOHOHCROC < this.IIHOIOIICHHICIRRIRCHRRRCHORORI) {
         this.start();
         this.IORIOHHCOROORHCOOROOROOHOHCROC++;
      }

      return this.IIHIICOHHROOOOIRRRHHORHRHIICRR ? 1.0F - this.IHHIRHCOHCHICHCCCRHCICRIRCRROO : this.IHHIRHCOHCHICHCCCRHCICRIRCRROO;
   }

   public void pause() {
      this.active = false;
      this.ICROHCCRRIOROOIIRIICRRIOOHOHOR = this.RCCRRHCRCCORHRRORCRCROHOHCOOIO();
      this.RRIRHOHCCHRHHOHRHOHROIHIOOIRRC = System.currentTimeMillis() - this.startTime;
   }

   public void CIIIROCCOHROIICHCIOICRRRIHOCOI() {
      this.startTime = System.currentTimeMillis() - this.RRIRHOHCCHRHHOHRHOHROIHIOOIRRC;
      this.active = true;
   }

   public long RHOCIRICCCRIICROIHRCORIRIICORR() {
      long var1;
      if (this.active) {
         var1 = this.CHIHHHHCHIHRHRCHOOHRHHROIOOIHI();
      } else {
         var1 = System.currentTimeMillis() - this.RRIRHOHCCHRHHOHRHOHROIHIOOIRRC + this.durationMs - System.currentTimeMillis();
      }

      return Math.min(this.durationMs, Math.max(0L, var1));
   }

   public long ICCROROOIRCIOCRCHIICRCIIIOIHHR() {
      return this.durationMs - this.RHOCIRICCCRIICROIHRCORIRIICORR();
   }

   protected long CHIHHHHCHIHRHRCHOOHRHHROIOOIHI() {
      return this.startTime + this.durationMs - System.currentTimeMillis();
   }

   @Generated
   public long getStartTime() {
      return this.startTime;
   }

   @Generated
   public long ICOROIIOHIORCOHCHCIOORRHORHRRI() {
      return this.OORRRICRHCROOCOCCHHCIOCIOOIRHO;
   }

   @Generated
   public long getDurationMs() {
      return this.durationMs;
   }

   @Generated
   public void setDurationMs(long var1) {
      this.durationMs = var1;
   }

   @Generated
   public boolean isActive() {
      return this.active;
   }

   @Generated
   public float ICICHRHRIICRRRCICORHRIIRCCIOIC() {
      return this.ICROHCCRRIOROOIIRIICRRIOOHOHOR;
   }

   @Generated
   public long OHIOCHRIRIORRCHHCHORCRIHORHRRR() {
      return this.RRIRHOHCCHRHHOHRHOHROIHIOOIRRC;
   }

   @Generated
   public float HHRHHCOHOORROHCORIHHIRCROCRRHH() {
      return this.IHHIRHCOHCHICHCCCRHCICRIRCRROO;
   }

   @Generated
   public boolean ICCICICCORHRIICIOOIHCOCIOORIIC() {
      return this.CICIIRIRHHHRCIOIOOCCIHOHHHORII;
   }

   @Generated
   public void OHHIIRHIHORROIHCOCCRIHCRRHRCHC(int var1) {
      this.IIHOIOIICHHICIRRIRCHRRRCHORORI = var1;
   }

   @Generated
   public void ICCRRORCICHHCRHROIOHOIOROHHROH(boolean var1) {
      this.IIHIICOHHROOOOIRRRHHORHRHIICRR = var1;
   }

   @Generated
   public boolean CCCCOHOOHHCHIOROOHHHHOIIRCIRIH() {
      return this.IIHIICOHHROOOOIRRRHHORHRHIICRR;
   }

   @Generated
   public boolean IHCHCCOHOCRHHCRHHHIHICIHROHOCC() {
      return this.RRHIORHHHCRHOROCHIIOHIOOHOIOIR;
   }
}
