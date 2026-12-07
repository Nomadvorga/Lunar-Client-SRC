package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COOCOOOHIOOOOCHRIRIRORHOHIOCHR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.lunar.client.util.ROHRORIOICHORHHHCRCIIRRHCCCOIR;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
   extends com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
   private static final char CHROCIIHOOCCCORIIHRCIORHOIHHCH = '§';
   private static final Pattern RHHIIOCCIHICIOOIIHIHRHCIIROCRO = Pattern.compile("(?i)§[0-9A-FR]");
   private final HHHIHHHCCHIORIOORIHOICHOORCOOR RROCHRIRCHHIROROHIOIRRIHRCHCHR;
   private boolean CHOOOOIIRHHROOHICICRRHHOHICICO = false;
   private final HHHIHHHCCHIORIOORIHOICHOORCOOR HOIOOOCRRICOICIRCHORCIHCHHRIRC;
   private boolean HHOHIHOHICRROOHCRCRIOCHRCHOIHR = false;
   private final HHHIHHHCCHIORIOORIHOICHOORCOOR HOCCHHIHIICHOIRIIOROOCHRORCCRI;
   private boolean IRIHCHORHRCRCRORHHRIOOHIOHHIHH = false;
   private final int[] colorCode = new int[32];
   protected com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC[] COIRORIRRRHRIRCIIRIRCOIIOCRHHC = new com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC[256];
   protected com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC[] HOHORICOOHHCRHIHHIIRRHHHOCHHRI = new com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC[256];
   protected com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC[] RHRIORCCCIICORHIIOOCCORCHIIHCI = new com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC[256];
   private Function<Float, Integer> OICHHHCOOCIOHRHICCROCROORROHIC = null;
   private boolean shadow = false;

   public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(HHHIHHHCCHIORIOORIHOICHOORCOOR var1, float var2) {
      super(var1, var2);
      String var3 = var1.bridge$getPath();
      var3 = var3.substring(var3.indexOf(47) + 1, var3.indexOf(46));
      this.RROCHRIRCHHIROROHIOIRRIHRCHCHR = HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", var3 + "-cfont_bold-" + (int)var2);
      this.HOIOOOCRRICOICIRCHORCIHCHHRIRC = HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", var3 + "-cfont_italic-" + (int)var2);
      this.HOCCHHIHIICHOIRIIOROOCHRORCCRI = HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", var3 + "-cfont_italic_bold-" + (int)var2);
   }

   @Override
   public boolean RCIHRICHIRHCOOIRICRHORCRCCCCHR() {
      if (this.ICHCCOHORRORCHORHIOCIIOIIOCOOR != null) {
         return true;
      }

      super.RCIHRICHIRHCOOIRICRHORCRCCCCHR();
      this.ICOCRHIOICRCHRRORHCOCCOCIIOIIR();
      this.OCIOHCCRRICOHCOOOCHRIORRRHRORR();
      return true;
   }

   public float CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, String var2, double var3, double var5, int var7, int var8) {
      float var9 = this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var1, var2, var3 + 1.0, var5 + 1.0, var8, false);
      return Math.max(var9, this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var1, var2, var3, var5, var7, false));
   }

   public float CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, String var2, double var3, double var5, int var7) {
      return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, var2, var3, var5, var7, false);
   }

   public float CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, String var2, double var3, double var5, int var7, boolean var8) {
      float var9 = this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, var2, var3 + 1.0, var5 + 1.0, var7, true, var8);
      return Math.max(var9, this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, var2, var3, var5, var7, false, var8));
   }

   public float ICOIIRIRRICCHHCCHRIHCHIROCOOHO(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, String var2, float var3, float var4, int var5) {
      return this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var1, var2, var3, var4, var5, false);
   }

   public float HRIIORRRCCIIHRRIOHOHHIHROCIOHI(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, String var2, float var3, float var4, int var5) {
      return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var1, var2, var3 - this.HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR(var2) / 2.0F, var4, var5);
   }

   public float OOOIOHCCCRHHIIRHHIORRIOIRORICO(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, String var2, float var3, float var4, int var5) {
      return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var1, var2, var3 - this.HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR(var2) / 2.0F, var4, var5);
   }

   public float CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, String var2, double var3, double var5, Function<Float, Integer> var7, boolean var8
   ) {
      this.OICHHHCOOCIOHRHICCROCROORROHIC = var7;
      int var9 = (Integer)var7.apply((float)(var3 + var5));
      if (var8) {
         this.shadow = true;
         int var10 = ROHRORIOICHORHHHCRCIIRRHCCCOIR.RRIOICOHOICCOHCIIORRHRIIHIOHRH(var9);
         this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var1, var2, var3 + 1.0, var5 + 1.0, var10, false);
      }

      this.shadow = false;
      float var11 = this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var1, var2, var3, var5, var9, false);
      this.OICHHHCOOCIOHRHICCROCROORROHIC = null;
      return var11;
   }

   public float OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, String var2, double var3, double var5, int var7, boolean var8) {
      return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, var2, var3, var5, var7, var8, false);
   }

   public float CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, String var2, double var3, double var5, int var7, boolean var8, boolean var9) {
      var3 = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.IIOCHICCOCIOOHOOIRIROHRHHIOIHH(--var3);
      var5 = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.IIOCHICCOCIOOHOOIRIROHRHHIOIHH(var5);
      if (var2 == null) {
         return 0.0F;
      }

      if (var7 == 553648127) {
         var7 = 16777215;
      }

      if ((var7 & -67108864) == 0) {
         var7 |= -16777216;
      }

      if (var8) {
         var7 = (var7 & 16579836) >> 2 | var7 & 0xFF000000;
      }

      int var10 = var7 & 0xFF000000;
      double var11 = var3;
      this.rendered = new boolean[var2.length()];
      this.remaining = var2.length();
      var5 *= 2.0;
      var1.push();
      var1.scale(0.5F, 0.5F, 1.0F);
      ArrayList var13 = new ArrayList();
      HashMap var14 = new HashMap();

      while (this.remaining >= 0) {
         if (this.remaining == 0) {
            this.remaining = -1;
         }

         int var15 = var7 | var10;
         var3 = var11 * 2.0;
         int var16 = var2.length();
         HHHIHHHCCHIORIOORIHOICHOORCOOR var17 = this.OCIHHIRRRCCHIHHCOHHOOHCHHRICIO;
         com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC[] var18 = this.RRIIRIOOORCIIICCHOIRCIHOORRCHH;
         boolean var19 = false;
         boolean var20 = false;
         boolean var21 = false;
         boolean var22 = false;
         boolean var23 = false;

         for (this.index = 0; this.index < var16; this.index++) {
            char var24 = var2.charAt(this.index);
            if (var24 == 167 && this.index < var16) {
               int var53 = 21;

               try {
                  var53 = "0123456789abcdefklmnor".indexOf(Character.toLowerCase(var2.charAt(this.index + 1)));
               } catch (Exception var27) {
                  var27.printStackTrace();
               }

               if (var53 >= 16) {
                  if (var53 == 16) {
                     var19 = true;
                  } else if (var53 == 17) {
                     var20 = true;
                     if (var21) {
                        var17 = this.IRIHCHORHRCRCRORHHRIOOHIOHHIHH ? this.HOCCHHIHIICHOIRIIOROOCHRORCCRI : var17;
                        var18 = this.RHRIORCCCIICORHIIOOCCORCHIIHCI;
                     } else {
                        var17 = this.CHOOOOIIRHHROOHICICRRHHOHICICO ? this.RROCHRIRCHHIROROHIOIRRIHRCHCHR : var17;
                        var18 = this.COIRORIRRRHRIRCIIRIRCOIIOCRHHC;
                     }
                  } else if (var53 == 18) {
                     var22 = true;
                  } else if (var53 == 19) {
                     var23 = true;
                  } else if (var53 == 20) {
                     var21 = true;
                     if (var20) {
                        var17 = this.IRIHCHORHRCRCRORHHRIOOHIOHHIHH ? this.HOCCHHIHIICHOIRIIOROOCHRORCCRI : var17;
                        var18 = this.RHRIORCCCIICORHIIOOCCORCHIIHCI;
                     } else {
                        var17 = this.HHOHIHOHICRROOHCRCRIOCHRCHOIHR ? this.HOIOOOCRRICOICIRCHORCIHCHHRIRC : var17;
                        var18 = this.HOHORICOOHHCRHIHHIIRRHHHOCHHRI;
                     }
                  } else if (var53 == 21) {
                     var20 = false;
                     var21 = false;
                     var19 = false;
                     var23 = false;
                     var22 = false;
                     var15 = var7 | var10;
                     var17 = this.OCIHHIRRRCCHIHHCOHHOOHCHHRICIO;
                     var18 = this.RRIIRIOOORCIIICCHOIRCIHOORRCHH;
                  }
               } else {
                  var20 = false;
                  var21 = false;
                  var19 = false;
                  var23 = false;
                  var22 = false;
                  var17 = this.OCIHHIRRRCCHIHHCOHHOOHCHHRICIO;
                  var18 = this.RRIIRIOOORCIIICCHOIRCIHOORRCHH;
                  if (var53 < 0 || var53 > 15) {
                     var53 = 15;
                  }

                  if (var8) {
                     var53 += 16;
                  }

                  var15 = this.colorCode[var53] | var10;
               }

               this.markRendered();
               this.index++;
               this.markRendered();
            } else if (var24 < var18.length && var24 >= 0) {
               int var25 = this.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(var3, var5);
               if (var25 != -1) {
                  var15 = var25 | var10;
               }

               if (this.remaining == -1) {
                  if (var22) {
                     var13.add(
                        new com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
                           var3, var5, var18[var24], true, var15
                        )
                     );
                  }

                  if (var23) {
                     var13.add(
                        new com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
                           var3, var5, var18[var24], false, var15
                        )
                     );
                  }
               } else if (!this.rendered[this.index]) {
                  var14.computeIfAbsent(var17, var0 -> new ArrayList<>())
                     .add(
                        new com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
                           (float)var3, (float)var5, var24, var15
                        )
                     );
                  this.rendered[this.index] = true;
                  this.remaining--;
               }

               var3 += var18[var24].width - 8 + this.ROCHHRHICIRHCHCHCIHCHOHRCOCCCI;
            } else {
               this.markRendered();
            }
         }
      }

      if (!var14.isEmpty()) {
         for (Entry var34 : var14.entrySet()) {
            HHHIHHHCCHIORIOORIHOICHOORCOOR var36 = (HHHIHHHCCHIORIOORIHOICHOORCOOR)var34.getKey();
            com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC[] var38 = this.HHOROIOROHOCRHCRCCCHORRCIORIRI(
               var36
            );
            CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var43 = var1.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
               com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CROHOCIIIIIRRCRIICOCHIIHHICIRR
                  .get(var36)
            );
            var43.HRICHORICCCRCCHOICIRRHOROORIHI();
            Optional var45;
            if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION >= 30
               && var1.OICOHIHIOROHRIRIIHCHOCOHHCCHOH()
               && var9
               && (var45 = var1.ORORRCIRHORCOHRCRHOHRCHHCCCIRH().RIRCHOHHRCORHIRHHCORCRHHHIHROR()).isPresent()) {
               COOCOOOHIOOOOCHRIRIRORHOHIOCHR var47 = (COOCOOOHIOOOOCHRIRIRORHOHIOCHR)var45.get();

               for (com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var51 : (List)var34.getValue()) {
                  this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var47, var38[var51.character()], var51, var36);
               }
            } else {
               for (com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var49 : (List)var34.getValue()) {
                  this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var43, var38[var49.character()], var49.x(), var49.y(), var49.RHICHHHHCCCORCICORHOOHICIIHCCR());
               }

               var43.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
                  com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.BATCHED
               );
            }
         }
      }

      if (!var13.isEmpty()) {
         CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var33 = var1.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
            com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RIICCRIIOCRCRROIHHORHOIRORHORR
         );
         var33.HRICHORICCCRCCHOICIRRHOROORIHI();

         for (com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var37 : var13) {
            com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var39 = var37.OIOHOOCOIIHHHHOCHHCOROCHRRCRCR();
            double var44 = var37.CRCOIOCCRHIOOHHHHIHOCHIICHRHRC();
            double var48 = var37.ORCCCROOIRCHORRCIHOOHICIIHHHOI();
            double var52 = var37.IOCIHHIHIICRROCHORCHHCROHROOHR() ? var39.height / 2.0F : var39.height - 2.0;
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
               var33, var44, var48 + var52, var44 + var39.width - 8.0, var48 + var52, 1.0F, var37.RHICHHHHCCCORCICORHOOHICIIHCCR()
            );
         }

         var33.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
            com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.BATCHED
         );
      }

      var1.pop();
      return (float)(var11 + (var3 / 2.0 - var11));
   }

   private com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC[] HHOROIOROHOCRHCRCCCHORRCIORIRI(
      HHHIHHHCCHIORIOORIHOICHOORCOOR var1
   ) {
      if (var1 == this.OCIHHIRRRCCHIHHCOHHOOHCHHRICIO) {
         return this.RRIIRIOOORCIIICCHOIRCIHOORRCHH;
      } else if (var1 == this.RROCHRIRCHHIROROHIOIRRIHRCHCHR) {
         return this.COIRORIRRRHRIRCIIRIRCOIIOCRHHC;
      } else if (var1 == this.HOIOOOCRRICOICIRCHORCIHCHHRIRC) {
         return this.HOHORICOOHHCRHIHHIIRRHHHOCHHRI;
      } else if (var1 == this.HOCCHHIHIICHOIRIIOROOCHRORCCRI) {
         return this.RHRIORCCCIICORHIIOOCCORCHIIHCI;
      } else {
         throw new IllegalArgumentException("Unrecognized resource id: " + var1);
      }
   }

   private int COOCOOOHIOOOOCHRIRIRORHOHIOCHR(double var1, double var3) {
      if (this.OICHHHCOOCIOHRHICCROCROORROHIC == null) {
         return -1;
      }

      int var5 = this.OICHHHCOOCIOHRHICCROCROORROHIC.apply((float)(var1 + var3));
      if (this.shadow) {
         var5 = ROHRORIOICHORHHHCRCIIRRHCCCOIR.RRIOICOHOICCOHCIIORRHRIIHIOHRH(var5);
      }

      return var5;
   }

   public String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String var1, double var2) {
      return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, var2, false);
   }

   public String CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String var1, double var2, boolean var4) {
      StringBuilder var5 = new StringBuilder();
      float var6 = 0.0F;
      int var7 = var4 ? var1.length() - 1 : 0;
      int var8 = var4 ? -1 : 1;
      boolean var9 = false;
      boolean var10 = false;

      for (int var11 = var7; var11 >= 0 && var11 < var1.length() && var6 < (float)var2; var11 += var8) {
         char var12 = var1.charAt(var11);
         double var13 = this.HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR(String.valueOf(var12));
         if (var9) {
            var9 = false;
            if (var12 == 'l' || var12 == 'L') {
               var10 = true;
            } else if (var12 == 'r' || var12 == 'R') {
               var10 = false;
            }
         } else if (var13 < 0.0) {
            var9 = true;
         } else {
            var6 = (float)(var6 + var13);
            if (var10) {
               var6++;
            }
         }

         if (var6 > (float)var2) {
            break;
         }

         if (var4) {
            var5.insert(0, var12);
         } else {
            var5.append(var12);
         }
      }

      return var5.toString();
   }

   @Override
   public float HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR(String var1) {
      if (var1 == null) {
         return 0.0F;
      }

      int var2 = 0;
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC[] var3 = this.RRIIRIOOORCIIICCHOIRCIHOORRCHH;
      boolean var4 = false;
      boolean var5 = false;
      int var6 = var1.length();

      for (int var7 = 0; var7 < var6; var7++) {
         char var8 = var1.charAt(var7);
         if (var8 == 167 && var7 < var6) {
            int var10 = "0123456789abcdefklmnor".indexOf(var8);
            if (var10 < 16) {
               var4 = false;
               var5 = false;
            } else if (var10 == 17) {
               var4 = true;
               if (var5) {
                  var3 = this.RHRIORCCCIICORHIIOOCCORCHIIHCI;
               } else {
                  var3 = this.COIRORIRRRHRIRCIIRIRCOIIOCRHHC;
               }
            } else if (var10 == 20) {
               var5 = true;
               if (var4) {
                  var3 = this.RHRIORCCCIICORHIIOOCCORCHIIHCI;
               } else {
                  var3 = this.HOHORICOOHHCRHIHHIIRRHHHOCHHRI;
               }
            } else if (var10 == 21) {
               var4 = false;
               var5 = false;
               var3 = this.RRIIRIOOORCIIICCHOIRCIHOORRCHH;
            }

            var7++;
         } else if (var8 < var3.length && var8 >= 0) {
            com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var9 = var3[var8];
            if (var9 != null) {
               var2 += var9.width - 8 + this.ROCHHRHICIRHCHCHCIHCHOHRCOCCCI;
            }
         }
      }

      return var2 / 2.0F;
   }

   private void OCIOHCCRRICOHCOOOCHRIORRRHRORR() {
      this.CHOOOOIIRHHROOHICICRRHHOHICICO = false;
      this.HHOHIHOHICRROOHCRCRIOCHRCHOIHR = false;
      this.IRIHCHORHRCRCRORHHRIOOHIOHHIHH = false;
      OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getTextureManager().bridge$deleteTexture(this.RROCHRIRCHHIROROHIOIRRIHRCHCHR);
      OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getTextureManager().bridge$deleteTexture(this.HOIOOOCRRICOICIRCHORCIHCHHRIRC);
      OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getTextureManager().bridge$deleteTexture(this.HOCCHHIHIICHOIRIIOROOCHRORCCRI);
      com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RICRICRHCRCCOHROHIHCHHIOIOIOHC
         .submit(
            () -> {
               BufferedImage var1 = this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
                  this.ICHCCOHORRORCHORHIOCIIOIIOCOOR.deriveFont(1), this.antiAlias, this.HIICIIHIHIOICOHOOOHCIHORICROOO, this.COIRORIRRRHRIRCIIRIRCOIIOCRHHC
               );
               OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII()
                  .bridge$submit(
                     () -> {
                        CRIHCRIRROOHHOHCCHOCIICHHIRRHR var2x = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC()
                           .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1);
                        OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII()
                           .bridge$getTextureManager()
                           .bridge$loadTexture(this.RROCHRIRCHHIROROHIOIRRIHRCHCHR, var2x);
                        this.CHOOOOIIRHHROOHICICRRHHOHICICO = true;
                     }
                  );
               BufferedImage var2 = this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
                  this.ICHCCOHORRORCHORHIOCIIOIIOCOOR.deriveFont(2), this.antiAlias, this.HIICIIHIHIOICOHOOOHCIHORICROOO, this.HOHORICOOHHCRHIHHIIRRHHHOCHHRI
               );
               OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII()
                  .bridge$submit(
                     () -> {
                        CRIHCRIRROOHHOHCCHOCIICHHIRRHR var2x = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC()
                           .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var2);
                        OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII()
                           .bridge$getTextureManager()
                           .bridge$loadTexture(this.HOIOOOCRRICOICIRCHORCIHCHHRIRC, var2x);
                        this.HHOHIHOHICRROOHCRCRIOCHRCHOIHR = true;
                     }
                  );
               BufferedImage var3 = this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
                  this.ICHCCOHORRORCHORHIOCIIOIIOCOOR.deriveFont(3), this.antiAlias, this.HIICIIHIHIOICOHOOOHCIHORICROOO, this.RHRIORCCCIICORHIIOOCCORCHIIHCI
               );
               OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII()
                  .bridge$submit(
                     () -> {
                        CRIHCRIRROOHHOHCCHOCIICHHIRRHR var2x = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC()
                           .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var3);
                        OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII()
                           .bridge$getTextureManager()
                           .bridge$loadTexture(this.HOCCHHIHIICHOIRIIOROOCHRORCCRI, var2x);
                        this.IRIHCHORHRCRCRORHHRIOOHIOHHIHH = true;
                     }
                  );
            }
         );
   }

   private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var1, double var2, double var4, double var6, double var8, float var10, int var11) {
      var1.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var2, var4).CCIHRCIHIIRIRCCRORROORHRRRICCC(var11).OCHCHHRHHCIIIHRHIROOIHRCIRIHHI();
      var1.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var2, var8 + var10).CCIHRCIHIIRIRCCRORROORHRRRICCC(var11).OCHCHHRHHCIIIHRHIROOIHRCIRIHHI();
      var1.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var6, var8 + var10).CCIHRCIHIIRIRCCRORROORHRRRICCC(var11).OCHCHHRHHCIIIHRHIROOIHRCIRIHHI();
      var1.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var6, var4).CCIHRCIHIIRIRCCRORROORHRRRICCC(var11).OCHCHHRHHCIIIHRHIROOIHRCIRIHHI();
   }

   public List<String> OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String var1, double var2) {
      ArrayList var4 = new ArrayList();
      if (!(this.HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR(var1) > var2) && !var1.contains("\n")) {
         var4.add(var1);
      } else {
         String[] var5 = var1.split("\n");
         String var6 = "";
         String var7 = "";

         for (String var12 : var5) {
            if (var12.isEmpty()) {
               var4.add(var12);
            }

            String[] var13 = var12.split(" ");

            for (String var17 : var13) {
               if (this.HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR(var6 + var17 + " ") < var2) {
                  var6 = var6 + var17 + " ";
               } else {
                  var4.add(var6);
                  var6 = var7 + var17 + " ";
               }

               Matcher var18 = RHHIIOCCIHICIOOIIHIHRHCIIROCRO.matcher(var17);
               String var19 = "";

               while (var18.find()) {
                  var19 = var18.group();
               }

               if (!var19.isEmpty()) {
                  var7 = var19;
               }
            }

            float var8;
            if (!var6.isEmpty() && (var8 = this.HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR(var6)) > 0.0F) {
               if (var8 < var2) {
                  var4.add(var6);
               } else {
                  var4.addAll(this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var6, var2));
               }

               var6 = "";
            }
         }
      }

      return var4;
   }

   public List<String> CRRRHIIOROHIIOHRHHHRHOHIHCROHC(String var1, double var2) {
      ArrayList var4 = new ArrayList();
      StringBuilder var5 = new StringBuilder();
      char var6 = 'F';
      char[] var7 = var1.toCharArray();

      for (int var8 = 0; var8 < var7.length; var8++) {
         char var9 = var7[var8];
         if (var9 == 167 && var8 < var7.length - 1) {
            var6 = var7[var8 + 1];
         }

         if (this.HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR(var5.toString() + var9) < var2) {
            var5.append(var9);
         } else {
            var4.add(var5.toString());
            var5 = new StringBuilder("§" + var6 + var9);
         }
      }

      if (!var5.isEmpty()) {
         var4.add(var5.toString());
      }

      return var4;
   }

   private void ICOCRHIOICRCHRRORHCOCCOCIIOIIR() {
      for (int var1 = 0; var1 < 32; var1++) {
         int var2 = (var1 >> 3 & 1) * 85;
         int var3 = (var1 >> 2 & 1) * 170 + var2;
         int var4 = (var1 >> 1 & 1) * 170 + var2;
         int var5 = (var1 & 1) * 170 + var2;
         if (var1 == 6) {
            var3 += 85;
         }

         if (var1 >= 16) {
            var3 /= 4;
            var4 /= 4;
            var5 /= 4;
         }

         this.colorCode[var1] = (var3 & 0xFF) << 16 | (var4 & 0xFF) << 8 | var5 & 0xFF;
      }
   }

   protected record CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
      private final float OCHOOCHIRHCROOCCCOOROHHROHHCOC;
      private final float RRIRHHROIHRCOHHIIRHIOCRRHCOHRI;
      private final char OIHRIRICOROCIIRHIOCRHICOCRCRRC;
      private final int HOIOIROHHIHHIIIROICOIOHRRROHRH;

      protected CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(float var1, float var2, char var3, int var4) {
         this.OCHOOCHIRHCROOCCCOOROHHROHHCOC = var1;
         this.RRIRHHROIHRCOHHIIRHIOCRRHCOHRI = var2;
         this.OIHRIRICOROCIIRHIOCRHICOCRCRRC = var3;
         this.HOIOIROHHIHHIIIROICOIOHRRROHRH = var4;
      }

      public float x() {
         return this.OCHOOCHIRHCROOCCCOOROHHROHHCOC;
      }

      public float y() {
         return this.RRIRHHROIHRCOHHIIRHIOCRRHCOHRI;
      }

      public char character() {
         return this.OIHRIRICOROCIIRHIOCRHICOCRCRRC;
      }

      public int RHICHHHHCCCORCICORHOOHICIIHCCR() {
         return this.HOIOIROHHIHHIIIROICOIOHRRROHRH;
      }
   }

   private record OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
      private final double HIRCCCRCIRCRROCOHCHCCICCROHIRH;
      private final double CHHHHHCHCICHCORHRCHOHCOOHCIRHO;
      private final com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC ICRCIHRRCOIOCOHIRHOCHOOHIOCICI;
      private final boolean IRCCRHIOHRIICOCOCHHRHOIRHOHHOO;
      private final int IRCRIHHRCOCOIHROCCIIIRRROROIRC;

      private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
         double var1,
         double var3,
         com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var5,
         boolean var6,
         int var7
      ) {
         this.HIRCCCRCIRCRROCOHCHCCICCROHIRH = var1;
         this.CHHHHHCHCICHCORHRCHOHCOOHCIRHO = var3;
         this.ICRCIHRRCOIOCOHIRHOCHOOHIOCICI = var5;
         this.IRCCRHIOHRIICOCOCHHRHOIRHOHHOO = var6;
         this.IRCRIHHRCOCOIHROCCIIIRRROROIRC = var7;
      }

      public double CRCOIOCCRHIOOHHHHIHOCHIICHRHRC() {
         return this.HIRCCCRCIRCRROCOHCHCCICCROHIRH;
      }

      public double ORCCCROOIRCHORRCIHOOHICIIHHHOI() {
         return this.CHHHHHCHCICHCORHRCHOHCOOHCIRHO;
      }

      public com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OIOHOOCOIIHHHHOCHHCOROCHRRCRCR() {
         return this.ICRCIHRRCOIOCOHIRHOCHOOHIOCICI;
      }

      public boolean IOCIHHIHIICRROCHORCHHCROHROOHR() {
         return this.IRCCRHIOHRIICOCOCHHRHOIRHOHHOO;
      }

      public int RHICHHHHCCCORCICORHOOHICIIHCCR() {
         return this.IRCRIHHRCOCOIHROCCIIIRRROROIRC;
      }
   }
}
