package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import lombok.Generated;

public class RCRCIRCCHIIHOCCRRICHICCCRHRHIH
   extends com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
   protected double OROCCCHIORCHCCCOHHIRRHHOCIROIH;
   protected float CHRRHCCIIHCCROCOHIOHIIRIHHOHCH;
   protected float HRRIORICIHIHRCRHIHIHIIIOOHOIOC;
   protected boolean RORCRIIOIIRCROCHHRIRRIOCOORIHR;
   protected boolean RRIRRORHCCICHCCIRHIORCHORCOHOH;
   protected float HORHIRHOROIRIHHOOOHOCCCROHHCHR;
   private boolean HCIOORHCHHHOORICHRCOIOOHCOOIOO;
   private final boolean CCHHRHCHRICOHHHIRCRROHRHHHIICR;
   private boolean ORHHOICRIIOHRICICRCORRCRHIRCHC;

   public RCRCIRCCHIIHOCCRRICHICCCRHRHIH(
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1
   ) {
      this(var1, false);
   }

   public RCRCIRCCHIIHOCCRRICHICCCRHRHIH(
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1, boolean var2
   ) {
      super(var1);
      this.CCHHRHCHRICOHHHIRCRROHRHHHIICR = var2;
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((var1x, var2x, var3) -> {
         if (this.COCIOCRRHIIRIROIHICIROOIIHCHIR(var1x, var2x)) {
            this.HCIOORHCHHHOORICHRCOIOOHCOOIOO = true;
            return true;
         } else {
            return false;
         }
      });
   }

   @Override
   public boolean COCIOCRRHIIRIROIHICIROOIIHCHIR(float var1, float var2) {
      return var1 >= this.x && var1 <= this.x + this.width && var2 > this.y && var2 < this.y + this.height;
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
   }

   public float HIIICRCHICHHHOOHRHHORRIHRIIOHH() {
      return this.CHRRHCCIIHCCROCOHIOHIIRIHHOHCH;
   }

   public void HRIIORRRCCIIHRRIOHOHHIHROCIOHI(
      com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1,
      float var2,
      float var3,
      boolean var4
   ) {
      this.ORHHOICRIIOHRICICRCORRCRHIRCHC = this.CCHHRHCHRICOHHHIRCRROHRHHHIICR
         || this.HIROIIHIICIHICRIOHHCROCROHCCRO != null && this.HIROIIHIICIHICRIOHHCROCROHCCRO.COCIOCRRHIIRIROIHICIROOIIHCHIR(var2, var3);
      if (this.HIROIIHIICIHICRIOHHCROCROHCCRO != null
         && !this.HIROIIHIICIHICRIOHHCROCROHCCRO.COCIOCRRHIIRIROIHICIROOIIHCHIR(var2, var3)
         && this.OROCCCHIORCHCCCOHHIRRHHOCIROIH != 0.0) {
         this.OROCCCHIORCHCCCOHHIRRHHOCIROIH = 0.0;
      }

      double var5 = Math.round(this.OROCCCHIORCHCCCOHHIRRHHOCIROIH / 5.0);
      this.OROCCCHIORCHCCCOHHIRRHHOCIROIH -= var5;
      if (this.OROCCCHIORCHCCCOHHIRRHHOCIROIH != 0.0) {
         this.CHRRHCCIIHCCROCOHIOHIIRIHHOHCH = (float)(this.CHRRHCCIIHCCROCOHIOHIIRIHHOHCH + var5);
      }

      if (this.RRIRRORHCCICHCCIRHIORCHORCOHOH) {
         if (this.CHRRHCCIIHCCROCOHIOHIIRIHHOHCH < -this.HRRIORICIHIHRCRHIHIHIIIOOHOIOC + this.height) {
            this.CHRRHCCIIHCCROCOHIOHIIRIHHOHCH = -this.HRRIORICIHIHRCRHIHIHIIIOOHOIOC + this.height;
            this.OROCCCHIORCHCCCOHHIRRHHOCIROIH = 0.0;
         }

         if (this.CHRRHCCIIHCCROCOHIOHIIRIHHOHCH > 0.0F) {
            this.CHRRHCCIIHCCROCOHIOHIIRIHHOHCH = 0.0F;
            this.OROCCCHIORCHCCCOHHIRRHHOCIROIH = 0.0;
         }
      }

      com.moonsworth.lunar.client.util.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.IOHHOHCICHOIRHRCCCRIOOHHHHIHRI()
         .HIRIRRCOOOORIICRCCCRCRRCIRCRHO(this.CHRRHCCIIHCCROCOHIOHIIRIHHOHCH);
      var1.push();
      var1.translate(0.0, this.CHRRHCCIIHCCROCOHIOHIIRIHHOHCH, 0.0);
   }

   public void OOOIOHCCCRHHIIRHHIORRIOIRORICO(
      com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1,
      float var2,
      float var3,
      boolean var4
   ) {
      this.RRIRRORHCCICHCCIRHIORCHORCOHOH = true;
      var1.pop();
      boolean var5 = this.OICORRHOOOIOHHCIOCOHCRIHIOOHCC();
      if (this.RORCRIIOIIRCROCHHRIRRIOCOORIHR
         && (
            !com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIROCHRHRCOOIIRIOROIOICOOHHORH()
                  .ORRHOCCIOCCOHRHRRCRHRCROROCIOI(0)
               || !this.COCIOCRRHIIRIROIHICIROOIIHCHIR(var2, var3)
               || !var4
         )) {
         this.RORCRIIOIIRCROCHHRIRRIOCOORIHR = false;
      }

      if (this.HCIOORHCHHHOORICHRCOIOOHCOOIOO
         && !com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIROCHRHRCOOIIRIOROIOICOOHHORH()
            .ORRHOCCIOCCOHRHRRCRHRCROROCIOI(0)) {
         this.HCIOORHCHHHOORICHRCOIOOHCOOIOO = false;
      }

      float var6 = this.height;
      float var7 = this.HRRIORICIHIHRCRHIHIHIIIOOHOIOC;
      float var8 = var6 / var7 * 100.0F;
      float var9 = var6 / 100.0F * var8;
      float var10 = this.CHRRHCCIIHCCROCOHIOHIIRIHHOHCH / 100.0F * var8;
      if (com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIROCHRHRCOOIIRIOROIOICOOHHORH().ORRHOCCIOCCOHRHRRCRHRCROROCIOI(0)
         && this.HCIOORHCHHHOORICHRCOIOOHCOOIOO) {
         float var11 = var3 - this.y;
         float var12 = var11 / this.height;
         this.CHRRHCCIIHCCROCOHIOHIIRIHHOHCH = -(this.HRRIORICIHIHRCRHIHIHIIIOOHOIOC - this.height / 2.0F)
            + this.HRRIORICIHIHRCRHIHIHIIIOOHOIOC * var12
            + var9 / 2.0F;
      }

      if (var5) {
         float var13 = this.height;
         if (this.RORCRIIOIIRCROCHHRIRRIOCOORIHR) {
            if (this.CHRRHCCIIHCCROCOHIOHIIRIHHOHCH != this.HORHIRHOROIRIHHOOOHOCCCROHHCHR
               && this.HORHIRHOROIRIHHOOOHOCCCROHHCHR != var9 / 2.0F
               && this.HORHIRHOROIRIHHOOOHOCCCROHHCHR != var9 / 2.0F + -this.HRRIORICIHIHRCRHIHIHIIIOOHOIOC + var13) {
               if (var3 > this.y + this.height - var9 - var9 / 4.0F + var10) {
                  this.CHRRHCCIIHCCROCOHIOHIIRIHHOHCH = var7 / 7.0F;
               } else if (var3 < this.y + this.height - var9 / 4.0F + var10) {
                  this.CHRRHCCIIHCCROCOHIOHIIRIHHOHCH += var7 / 7.0F;
               }

               this.HORHIRHOROIRIHHOOOHOCCCROHHCHR = this.CHRRHCCIIHCCROCOHIOHIIRIHHOHCH;
            } else if (var3 > this.y + this.height - var9 - var9 / 4.0F + var10 || var3 < this.y + this.height - var9 / 4.0F - var10) {
               this.HORHIRHOROIRIHHOOOHOCCCROHHCHR = 1.0F;
            }
         }

         if (this.CHRRHCCIIHCCROCOHIOHIIRIHHOHCH < -this.HRRIORICIHIHRCRHIHIHIIIOOHOIOC + var13) {
            this.CHRRHCCIIHCCROCOHIOHIIRIHHOHCH = -this.HRRIORICIHIHRCRHIHIHIIIOOHOIOC + var13;
            this.OROCCCHIORCHCCCOHHIRRHHOCIROIH = 0.0;
         }

         if (this.CHRRHCCIIHCCROCOHIOHIIRIHHOHCH > 0.0F) {
            this.CHRRHCCIIHCCROCOHIOHIIRIHHOHCH = 0.0F;
            this.OROCCCHIORCHCCCOHHIRRHHOCIROIH = 0.0;
         }

         boolean var14 = var2 >= this.x && var2 <= this.x + this.width && var3 > this.y + this.height - var9 + var10 && var3 < this.y + this.height + var10;
         com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(
            var1, this.x, this.y, this.width, this.height, 540884285
         );
         com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(
            var1,
            this.x,
            this.y + this.height + var10 - var9,
            this.width,
            var9,
            !var4
                  || !var14
                     && (
                        !com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIROCHRHRCOOIIRIOROIOICOOHHORH()
                              .ORRHOCCIOCCOHRHRRCRHRCROROCIOI(0)
                           || !this.HCIOORHCHHHOORICHRCOIOOHCOOIOO
                     )
               ? 551740130
               : 1625481954
         );
      }

      if (!var5 && this.CHRRHCCIIHCCROCOHIOHIIRIHHOHCH != 0.0F) {
         this.CHRRHCCIIHCCROCOHIOHIIRIHHOHCH = 0.0F;
      }
   }

   public void CRIHCRIRROOHHOHCCHOCIICHHIRRHR(
      com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1,
      float var2,
      float var3,
      boolean var4
   ) {
      if (this.HIROIIHIICIHICRIOHHCROCROHCCRO != null
         && !this.HIROIIHIICIHICRIOHHCROCROHCCRO.COCIOCRRHIIRIROIHICIROOIIHCHIR(var2, var3)
         && this.OROCCCHIORCHCCCOHHIRRHHOCIROIH != 0.0) {
         this.OROCCCHIORCHCCCOHHIRRHHOCIROIH = 0.0;
      }

      double var5 = Math.round(this.OROCCCHIORCHCCCOHHIRRHHOCIROIH / 5.0);
      this.OROCCCHIORCHCCCOHHIRRHHOCIROIH -= var5;
      if (this.OROCCCHIORCHCCCOHHIRRHHOCIROIH != 0.0) {
         this.CHRRHCCIIHCCROCOHIOHIIRIHHOHCH = (float)(this.CHRRHCCIIHCCROCOHIOHIIRIHHOHCH - var5);
      }

      if (this.RRIRRORHCCICHCCIRHIORCHORCOHOH) {
         if (this.CHRRHCCIIHCCROCOHIOHIIRIHHOHCH < -this.HRRIORICIHIHRCRHIHIHIIIOOHOIOC + this.height) {
            this.CHRRHCCIIHCCROCOHIOHIIRIHHOHCH = -this.HRRIORICIHIHRCRHIHIHIIIOOHOIOC + this.height;
            this.OROCCCHIORCHCCCOHHIRRHHOCIROIH = 0.0;
         }

         if (this.CHRRHCCIIHCCROCOHIOHIIRIHHOHCH > 0.0F) {
            this.CHRRHCCIIHCCROCOHIOHIIRIHHOHCH = 0.0F;
            this.OROCCCHIORCHCCCOHHIRRHHOCIROIH = 0.0;
         }
      }

      var1.push();
      var1.translate(0.0, -this.CHRRHCCIIHCCROCOHIOHIIRIHHOHCH, 0.0);
   }

   public boolean OICORRHOOOIOHHCIOCOHCRIHIOOHCC() {
      return this.HRRIORICIHIHRCRHIHIHIIIOOHOIOC > this.height;
   }

   public void RRHICHRIRRRCORIIIOICHIOIROCCRO(
      com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1,
      float var2,
      float var3,
      boolean var4
   ) {
      this.RRIRRORHCCICHCCIRHIORCHORCOHOH = true;
      var1.pop();
      com.moonsworth.lunar.client.util.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.COOCOOOHIOOOOCHRIRIRORHOHIOCHR.IOHHOHCICHOIRHRCCCRIOOHHHHIHRI()
         .CIHCOHCHICIIRHIHRCCIRORRIOOHHO(this.CHRRHCCIIHCCROCOHIOHIIRIHHOHCH);
      boolean var5 = this.OICORRHOOOIOHHCIOCOHCRIHIOOHCC();
      if (this.RORCRIIOIIRCROCHHRIRRIOCOORIHR
         && (
            !com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIROCHRHRCOOIIRIOROIOICOOHHORH()
                  .ORRHOCCIOCCOHRHRRCRHRCROROCIOI(0)
               || !this.COCIOCRRHIIRIROIHICIROOIIHCHIR(var2, var3)
               || !var4
         )) {
         this.RORCRIIOIIRCROCHHRIRRIOCOORIHR = false;
      }

      if (this.HCIOORHCHHHOORICHRCOIOOHCOOIOO
         && !com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIROCHRHRCOOIIRIOROIOICOOHHORH()
            .ORRHOCCIOCCOHRHRRCRHRCROROCIOI(0)) {
         this.HCIOORHCHHHOORICHRCOIOOHCOOIOO = false;
      }

      float var6 = this.height;
      float var7 = this.HRRIORICIHIHRCRHIHIHIIIOOHOIOC;
      float var8 = var6 / var7 * 100.0F;
      float var9 = var6 / 100.0F * var8;
      float var10 = this.CHRRHCCIIHCCROCOHIOHIIRIHHOHCH / 100.0F * var8;
      if (com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIROCHRHRCOOIIRIOROIOICOOHHORH().ORRHOCCIOCCOHRHRRCRHRCROROCIOI(0)
         && this.HCIOORHCHHHOORICHRCOIOOHCOOIOO) {
         float var11 = var3 - this.y;
         float var12 = var11 / this.height;
         this.CHRRHCCIIHCCROCOHIOHIIRIHHOHCH = -(this.HRRIORICIHIHRCRHIHIHIIIOOHOIOC * var12) + var9 / 2.0F + var12;
      }

      if (var5) {
         float var13 = this.height;
         boolean var14 = var2 >= this.x && var2 <= this.x + this.width && var3 > this.y - var10 && var3 < this.y + var9 - var10;
         if (this.RORCRIIOIIRCROCHHRIRRIOCOORIHR) {
            if (this.CHRRHCCIIHCCROCOHIOHIIRIHHOHCH != this.HORHIRHOROIRIHHOOOHOCCCROHHCHR
               && this.HORHIRHOROIRIHHOOOHOCCCROHHCHR != var9 / 2.0F
               && this.HORHIRHOROIRIHHOOOHOCCCROHHCHR != var9 / 2.0F + -this.HRRIORICIHIHRCRHIHIHIIIOOHOIOC + var13) {
               if (var3 > this.y + var9 - var9 / 4.0F - var10) {
                  this.CHRRHCCIIHCCROCOHIOHIIRIHHOHCH -= var7 / 7.0F;
               } else if (var3 < this.y + var9 / 4.0F - var10) {
                  this.CHRRHCCIIHCCROCOHIOHIIRIHHOHCH += var7 / 7.0F;
               }

               this.HORHIRHOROIRIHHOOOHOCCCROHHCHR = this.CHRRHCCIIHCCROCOHIOHIIRIHHOHCH;
            } else if (var3 > this.y + var9 - var9 / 4.0F - var10 || var3 < this.y + var9 / 4.0F - var10) {
               this.HORHIRHOROIRIHHOOOHOCCCROHHCHR = 1.0F;
            }
         }

         if (this.CHRRHCCIIHCCROCOHIOHIIRIHHOHCH < -this.HRRIORICIHIHRCRHIHIHIIIOOHOIOC + var13) {
            this.CHRRHCCIIHCCROCOHIOHIIRIHHOHCH = -this.HRRIORICIHIHRCRHIHIHIIIOOHOIOC + var13;
            this.OROCCCHIORCHCCCOHHIRRHHOCIROIH = 0.0;
         }

         if (this.CHRRHCCIIHCCROCOHIOHIIRIHHOHCH > 0.0F) {
            this.CHRRHCCIIHCCROCOHIOHIIRIHHOHCH = 0.0F;
            this.OROCCCHIORCHCCCOHHIRRHHOCIROIH = 0.0;
         }

         com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(
            var1, this.x, this.y, this.width, this.height, 540884285
         );
         com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(
            var1,
            this.x,
            this.y - var10,
            this.width,
            var9,
            !var4
                  || !var14
                     && (
                        !com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIROCHRHRCOOIIRIOROIOICOOHHORH()
                              .ORRHOCCIOCCOHRHRRCRHRCROROCIOI(0)
                           || !this.HCIOORHCHHHOORICHRCOIOOHCOOIOO
                     )
               ? 551740130
               : 1625481954
         );
      }

      if (!var5 && this.CHRRHCCIIHCCROCOHIOHIIRIHHOHCH != 0.0F) {
         this.CHRRHCCIIHCCROCOHIOHIIRIHHOHCH = 0.0F;
      }
   }

   @Override
   public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      char var1, com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2
   ) {
   }

   @Override
   public boolean OHCHCIIRRHCIOICIRRHHCRICOHCIOO(int var1) {
      if (super.OHCHCIIRRHCIOICIRRHHCRICOHCIOO(var1)) {
         return true;
      } else if (var1 != 0 && this.ORHHOICRIIOHRICICRCORRCRHIRCHC && this.HRRIORICIHIHRCRHIHIHIIIOOHOIOC >= this.height) {
         this.OROCCCHIORCHCCCOHHIRRHHOCIROIH += var1 / 3.0F;
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void close() {
   }

   @Generated
   public void RROCCHHCCCHHOOHOIIHHHRRICIROHO(double var1) {
      this.OROCCCHIORCHCCCOHHIRRHHOCIROIH = var1;
   }

   @Generated
   public double OROHOCCCHOIRCIHIIRCOHICIROHRHO() {
      return this.OROCCCHIORCHCCCOHHIRRHHOCIROIH;
   }

   @Generated
   public void RHRCHOOIIHCRHHHOIOHIHRIIIOOCHI(float var1) {
      this.CHRRHCCIIHCCROCOHIOHIIRIHHOHCH = var1;
   }

   @Generated
   public void ORICIOIIIIIORCHCICCRHRORRRCCHR(float var1) {
      this.HRRIORICIHIHRCRHIHIHIIIOOHOIOC = var1;
   }

   @Generated
   public boolean CHIRIIHCCIHHROOCIOIIHOOOCORRII() {
      return this.RORCRIIOIIRCROCHHRIRRIOCOORIHR;
   }

   @Generated
   public boolean CRRCHCROHRCCRORHCCRROHHOCIRIIR() {
      return this.HCIOORHCHHHOORICHRCOIOOHCOOIOO;
   }
}
