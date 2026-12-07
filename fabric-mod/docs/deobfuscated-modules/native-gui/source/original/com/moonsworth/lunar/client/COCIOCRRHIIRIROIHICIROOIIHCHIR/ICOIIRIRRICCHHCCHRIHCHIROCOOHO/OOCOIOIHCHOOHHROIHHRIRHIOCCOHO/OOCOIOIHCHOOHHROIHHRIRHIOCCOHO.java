package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.client.util.HHCRICOHICCHRIORHROHRICHRCRRCH;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public abstract class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<O extends com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.HHIICHROIRHHCIRCIIOCOOHICCRIOC<?>>
   extends HRHHIHCRCCIORIOOIIHROOIIRHIOHH<O>
   implements com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC,
   COOCOOOHIOOOOCHRIRIRORHOHIOCHR {
   protected final List<HRHHIHCRCCIORIOOIIHROOIIRHIOHH<?>> IRRRHIRRRHRRCRIOHRCRIIOOOCOCOC;
   protected final List<HRHHIHCRCCIORIOOIIHROOIIRHIOHH<?>> RRIRCHOIIRORRRIHHOOIIHIOROOHHH;
   protected float height;
   protected String OHCRORROIORCHOCIOCRORRRIRORHCO = "";

   public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
      O var1, com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var2
   ) {
      this((O)var1, var1.getChildren(), var2);
   }

   public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
      O var1,
      Collection<com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.HHIICHROIRHHCIRCIIOCOOHICCRIOC<?>> var2,
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var3
   ) {
      super((O)var1, var3);
      this.IRRRHIRRRHRRCRIOHRCRIIOOOCOCOC = new ArrayList<>();

      for (com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.HHIICHROIRHHCIRCIIOCOOHICCRIOC var5 : var2) {
         this.IRRRHIRRRHRRCRIOHRCRIIOOOCOCOC.add(var5.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this));
      }

      this.RRIRCHOIIRORRRIHHOOIIHIOROOHHH = Collections.synchronizedList(new ArrayList<>());
      this.CCHICHOORHHRCCHHOHOCCCCIIHOCOH();
      this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(
         (var1x, var2x, var3x) -> {
            for (com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var5x : this.IRRRHIRRRHRRCRIOHRCRIIOOOCOCOC) {
               if (var5x.COCIOCRRHIIRIROIHICIROOIIHCHIR(var1x, var2x)
                  && this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var5x, var1x, var2x)
                  && var5x.ORROHCOIIRHIHRRRICICIHOOCIOIRO(var1x, var2x, var3x)) {
                  if (this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1x, var2x, var3x, true)) {
                     com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.COIIRORIOORICRRHCHOIHICHOIHOOR();
                     this.CCHICHOORHHRCCHHOHOCCCCIIHOCOH();
                  }

                  return true;
               }
            }

            return false;
         }
      );
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         (var1x, var2x, var3x) -> {
            if (this.IHIHROICRRHCROCIIIOOHIIHICORIH(var1x, var2x, var3x)) {
               return true;
            }

            for (HRHHIHCRCCIORIOOIIHROOIIRHIOHH var5x : this.IRRRHIRRRHRRCRIOHRCRIIOOOCOCOC) {
               if (!this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var5x)
                  && var5x.COCIOCRRHIIRIROIHICIROOIIHCHIR(var1x, var2x)
                  && var5x.CORCRIRHROCICICHRHCIRCIHRHCIIO(var1x, var2x, var3x)) {
                  if (this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1x, var2x, var3x, false)) {
                     com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.COIIRORIOORICRRHCHOIHICHOIHOOR();
                     this.CCHICHOORHHRCCHHOHOCCCCIIHOCOH();
                  }

                  return true;
               }
            }

            return false;
         }
      );
      this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
         (var1x, var2x, var3x) -> {
            for (HRHHIHCRCCIORIOOIIHROOIIRHIOHH var5x : this.IRRRHIRRRHRRCRIOHRCRIIOOOCOCOC) {
               if (!this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var5x)
                  && var5x.CICIOCIOOCROCIORCRHOHHRRIOOHHI(var1x, var2x, var3x)
                  && var5x.COCIOCRRHIIRIROIHICIROOIIHCHIR(var1x, var2x)) {
                  if (this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1x, var2x, var3x, true)) {
                     this.CCHICHOORHHRCCHHOHOCCCCIIHOCOH();
                  }

                  return true;
               }
            }

            return false;
         }
      );
   }

   protected boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(float var1, float var2, int var3, boolean var4) {
      return true;
   }

   protected void CCHICHOORHHRCCHHOHOCCCCIIHOCOH() {
      float var1 = 0.0F;
      boolean var2 = false;
      float var3 = 0.0F;

      for (HRHHIHCRCCIORIOOIIHROOIIRHIOHH var5 : this.COIOOORCOCICRCHCROICCHORORCOCR()) {
         boolean var6 = var5.COIRIRRHOOOIHCRHCHOCOHOHRIIHCC();
         float var7 = var5.getHeight();
         if (var7 != 0.0F) {
            if (var6) {
               if (!var2) {
                  var2 = true;
                  var1 = var7;
               } else {
                  var2 = false;
                  var3 += Math.max(var1, var7);
                  var1 = 0.0F;
               }
            } else {
               if (var2) {
                  var2 = false;
                  var3 += var1;
                  var1 = 0.0F;
               }

               var3 += var7;
            }
         }
      }

      if (var2) {
         var3 += var1;
      }

      this.height = var3 + this.HOCIRCCHIOCIROHHHHCCOHCOIIICRO();
   }

   protected float HRCOROCROCHHHCIOCCIHHORCROROOR() {
      return this.width;
   }

   protected float HOCIRCCHIOCIROHHHHCCOHCOIIICRO() {
      return this.height;
   }

   protected boolean ORRHOCCIOCCOHRHRRCRHRCROROCIOI(float var1, float var2) {
      this.CCHICHOORHHRCCHHOHOCCCCIIHOCOH();
      return true;
   }

   protected boolean IHIHROICRRHCROCIIIOOHIIHICORIH(float var1, float var2, int var3) {
      return var1 > this.x && var1 < this.x + this.HRCOROCROCHHHCIOCCIHHORCROROOR() && var2 > this.y && var2 < this.y + this.HOCIRCCHIOCIROHHHHCCOHCOIIICRO()
         ? this.ORRHOCCIOCCOHRHRRCRHRCROROCIOI(var1, var2)
         : false;
   }

   protected float HHOICRIICHCIRORCHHORCCHCHCCHOH() {
      return 0.0F;
   }

   protected float IHOCHOCRIRORIRIORRCIOOHHOHCHRC() {
      return 0.0F;
   }

   protected float HHCHRIOOHOHHROIIROHIRRRCRRCOHO() {
      return 0.0F;
   }

   @Override
   public void COIRICIRIIORIRCORHOHICHOHHHRHO(float var1, float var2, float var3) {
      super.COIRICIRIIORIRCORHOHICHOHHHRHO(var1, var2, var3);
      float var4 = 0.0F;
      int var5 = 0;
      float var6 = var2 + this.HOCIRCCHIOCIROHHHHCCOHCOIIICRO();

      for (HRHHIHCRCCIORIOOIIHROOIIRHIOHH var8 : this.IRRRHIRRRHRRCRIOHRCRIIOOOCOCOC) {
         if (!this.OHCRORROIORCHOCIOCRORRRIRORHCO.isBlank() && !this.RRIRCHOIIRORRRIHHOOIIHIOROOHHH.contains(var8)) {
            var8.COIRICIRIIORIRCORHOHICHOHHHRHO(var1 - var3, var2, var3);
         } else if (!var8.getOption().isHidden()) {
            boolean var9 = var8.COIRIRRHOOOIHCRHCHOCOHOHRIIHCC();
            float var10 = var9 ? var3 / 2.0F : var3;
            if (var5 == 2) {
               var5 = 0;
               var6 += var4;
               var4 = 0.0F;
            }

            if (!var9) {
               var5 = 0;
               var6 += var4;
               var4 = 0.0F;
            }

            var8.COIRICIRIIORIRCORHOHICHOHHHRHO(
               var1 + var5 * (var3 / 2.0F) + this.HHOICRIICHCIRORCHHORCCHCHCCHOH(),
               var6 + this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC(),
               var10 + this.HHCHRIOOHOHHROIIROHIRRRCRRCOHO()
            );
            if (var8.getHeight() > var4) {
               var4 = var8.getHeight();
            }

            if (!var9) {
               var6 += var4;
               var4 = 0.0F;
            } else {
               var5++;
            }
         }
      }

      this.CCHICHOORHHRCCHHOHOCCCCIIHOCOH();
   }

   @Override
   public void update() {
      for (com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var2 : this.IRRRHIRRRHRRCRIOHRCRIIOOOCOCOC) {
         if (var2.OHHOOCRCHIHIHICCCOOHOOHHRRHHOO()) {
            var2.update();
         }
      }
   }

   protected void HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(
      com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1,
      float var2,
      float var3
   ) {
      for (HRHHIHCRCCIORIOOIIHROOIIRHIOHH var5 : this.COIOOORCOCICRCHCROICCHORORCOCR()) {
         if (!this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var5)) {
            var5.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var1, var2, var3, var5.COCIOCRRHIIRIROIHICIROOIIHCHIR(var2, var3));
            if (var5.CORCRIRHROCICICHRHCIRCIHRHCIIO(var2, var3)) {
               var5.ROHRORIOICHORHHHCRCIIRRHCCCOIR(var1, var2, var3);
            }
         }
      }
   }

   @Override
   public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(
      com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1,
      float var2,
      float var3,
      boolean var4
   ) {
   }

   @Override
   public void ROHRORIOICHORHHHCRCIIRRHCCCOIR(
      com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1,
      float var2,
      float var3
   ) {
      if (var2 < this.x + this.HRCOROCROCHHHCIOCCIHHORCROROOR() && var3 < this.y + this.HOCIRCCHIOCIROHHHHCCOHCOIIICRO()) {
         super.ROHRORIOICHORHHHCRCIIRRHCCCOIR(var1, var2, var3);
      } else {
         for (HRHHIHCRCCIORIOOIIHROOIIRHIOHH var5 : this.COIOOORCOCICRCHCROICCHORORCOCR()) {
            if (!this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var5) && var5.CORCRIRHROCICICHRHCIRCIHRHCIIO(var2, var3)) {
               var5.ROHRORIOICHORHHHCRCIIRRHCCCOIR(var1, var2, var3);
            }
         }
      }
   }

   @Override
   public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      char var1, com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2
   ) {
      for (com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var4 : this.IRRRHIRRRHRRCRIOHRCRIIOOOCOCOC) {
         if (var4.OHHOOCRCHIHIHICCCOOHOOHHRRHHOO()) {
            var4.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, var2);
         }
      }
   }

   @Override
   public boolean OHCHCIIRRHCIOICIRRHHCRICOHCIOO(int var1) {
      if (super.OHCHCIIRRHCIOICIRRHHCRICOHCIOO(var1)) {
         return true;
      }

      for (com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var3 : this.IRRRHIRRRHRRCRIOHRCRIIOOOCOCOC) {
         if (var3.OHHOOCRCHIHIHICCCOOHOOHHRRHHOO() && var3.OHCHCIIRRHCIOICIRRHHCRICOHCIOO(var1)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void close() {
      for (com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var2 : this.IRRRHIRRRHRRCRIOHRCRIIOOOCOCOC) {
         if (var2.OHHOOCRCHIHIHICCCOOHOOHHRRHHOO()) {
            var2.close();
         }
      }
   }

   protected boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1,
      float var2,
      float var3,
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC... var4
   ) {
      List var5 = Arrays.asList(var4);
      boolean var6 = true;

      for (int var7 = this.IRRRHIRRRHRRCRIOHRCRIIOOOCOCOC.size() - 1; var7 >= 0; var7--) {
         com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var8 = this.IRRRHIRRRHRRCRIOHRCRIIOOOCOCOC
            .get(var7);
         if (var8 == var1) {
            break;
         }

         if (!var5.contains(var8) && var8.COCIOCRRHIIRIROIHICIROOIIHCHIR(var2, var3)) {
            var6 = false;
            break;
         }
      }

      return var6;
   }

   public boolean OOHRCOCCHRRRRCIOHORHRIHIHRIHII(String var1) {
      boolean var2 = false;
      this.OHCRORROIORCHOCIOCRORRRIRORHCO = var1;
      var1 = var1.toLowerCase();
      if (var1.isBlank()) {
         for (HRHHIHCRCCIORIOOIIHROOIIRHIOHH var9 : this.IRRRHIRRRHRRCRIOHRCRIIOOOCOCOC) {
            if (var9 instanceof OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var10) {
               var10.OOHRCOCCHRRRRCIOHORHRIHIHRIHII(var1);
            }
         }

         return false;
      } else {
         this.RRIRCHOIIRORRRIHHOOIIHIOROOHHH.clear();
         if (this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.getOption(), var1)) {
            this.RRIRCHOIIRORRRIHHOOIIHIOROOHHH.addAll(this.IRRRHIRRRHRRCRIOHRCRIIOOOCOCOC);
            return true;
         }

         for (HRHHIHCRCCIORIOOIIHROOIIRHIOHH var4 : this.IRRRHIRRRHRRCRIOHRCRIIOOOCOCOC) {
            if (var4 instanceof OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var5) {
               if (var5.OOHRCOCCHRRRRCIOHORHRIHIHRIHII(var1)) {
                  this.RRIRCHOIIRORRRIHHOOIIHIOROOHHH.add(var4);
                  var2 = true;
               }
            } else if (!(var4 instanceof OCOIRIOIHHHOOIRICRIOCRORIIOROI)) {
               com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.HHIICHROIRHHCIRCIIOCOOHICCRIOC var6 = var4.getOption();
               if (this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var6, var1)) {
                  this.RRIRCHOIIRORRRIHHOOIIHIOROOHHH.add(var4);
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   private boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.HHIICHROIRHHCIRCIIOCOOHICCRIOC<?> var1, String var2
   ) {
      String var3 = HHCRICOHICCHRIORHROHRICHRCRRCH.RICIHIHORRICCHIOOIORROHIHRRHHI(var2);
      String var4 = var1 instanceof com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OCOIRIOIHHHOOIRICRIOCRORIIOROI
         ? ((com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OCOIRIOIHHHOOIRICRIOCRORIIOROI)var1).RIRCIHCCROORCHCOCHOCOIROCRICHR().get()
         : var1.getId();
      String var5 = var4 + "Description";
      String var6 = var1.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var5, new Object[0]);
      if (!var1.getName().toLowerCase().contains(var2) && !var1.getId().toLowerCase().contains(var2)) {
         if (!var5.equals(var6) && var6.toLowerCase().contains(var2)) {
            return true;
         }

         String[] var7 = var1.getName().split(" ");

         for (String var11 : var7) {
            var11 = HHCRICOHICCHRIORHROHRICHRCRRCH.RICIHIHORRICCHIOOIORROHIHRRHHI(var11);
            if (var11.startsWith(var3)) {
               return true;
            }
         }

         return false;
      } else {
         return true;
      }
   }

   @Override
   public List<HRHHIHCRCCIORIOOIIHROOIIRHIOHH<?>> ICHCCIHRRRICCCRIHCHIIRICHCIOOI() {
      return this.IRRRHIRRRHRRCRIOHRCRIIOOOCOCOC;
   }

   public List<HRHHIHCRCCIORIOOIIHROOIIRHIOHH<?>> COIOOORCOCICRCHCROICCHORORCOCR() {
      return this.OHCRORROIORCHOCIOCRORRRIRORHCO.isBlank() ? this.IRRRHIRRRHRRCRIOHRCRIIOOOCOCOC : this.RRIRCHOIIRORRRIHHOOIIHIOROOHHH;
   }

   @Override
   public boolean HRHOOHOHROORIOHOIIIOORHCCHCRCR() {
      boolean var1 = false;

      for (HRHHIHCRCCIORIOOIIHROOIIRHIOHH var3 : this.IRRRHIRRRHRRCRIOHRCRIIOOOCOCOC) {
         if (var3 instanceof OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var4) {
            boolean var5 = var4.HRHOOHOHROORIOHOIIIOORHCCHCRCR();
            if (var5) {
               var1 = true;
            }
         }

         if (com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(
            var3
         )) {
            var1 = true;
         }
      }

      return var1;
   }

   protected boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HRHHIHCRCCIORIOOIIHROOIIRHIOHH<?> var1) {
      return !var1.OHHOOCRCHIHIHICCCOOHOOHHRRHHOO() || var1.getOption().isHidden();
   }

   @Override
   public boolean isEditing() {
      for (HRHHIHCRCCIORIOOIIHROOIIRHIOHH var2 : this.IRRRHIRRRHRRCRIOHRCRIIOOOCOCOC) {
         if (var2 instanceof com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC var3
            && var3.isEditing()) {
            return true;
         }
      }

      return false;
   }
}
