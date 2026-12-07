package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COOCOOOHIOOOOCHRIRIRORHOHIOCHR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import lombok.Generated;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
   implements com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
   private final float OIORCRHCORICRHHOCRCRRHHOHIOIRC = 1048.0F;
   protected final HHHIHHHCCHIORIOORIHOICHOORCOOR IOHRCIRHIOCHRHROOHCHHCHOCCRIHI;
   protected final HHHIHHHCCHIORIOORIHOICHOORCOOR OCIHHIRRRCCHIHHCOHHOOHCHHRICIO;
   private final float OCCROOHRRORROHOHHICHHCCIHRHRRR;
   protected int index;
   protected int remaining;
   protected boolean[] rendered;
   protected com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC[] RRIIRIOOORCIIICCHOIRCIHOORRCHH = new com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC[256];
   protected Font ICHCCOHORRORCHORHIOCIIOIIOCOOR;
   protected boolean antiAlias;
   protected boolean HIICIIHIHIOICOHOOOHCIHORICROOO;
   protected int CRCHHIIRROCRIHHHROOHRCIRORHICH = -1;
   protected int ROCHHRHICIRHCHCHCIHCHOHRCOCCCI = 0;

   public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HHHIHHHCCHIORIOORIHOICHOORCOOR var1, float var2) {
      this.IOHRCIRHIOCHRHROOHCHHCHOCCRIHI = var1;
      String var3 = var1.bridge$getPath();
      var3 = var3.substring(var3.indexOf(47) + 1, var3.indexOf(46));
      this.OCIHHIRRRCCHIHHCOHHOOHCHHRICIO = HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", var3 + "-cfont_default-" + (int)var2);
      this.OCCROOHRRORROHOHHICHHCCIHRHRRR = var2;
      this.antiAlias = true;
      this.HIICIIHIHIOICOHOOOHCIHORICROOO = true;
   }

   public boolean RCIHRICHIRHCOOIRICRHORCRCCCCHR() {
      if (this.ICHCCOHORRORCHORHIOCIIOIIOCOOR != null) {
         return true;
      }

      Font var1;
      try {
         if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORHOOHOICRRRIOIORIOIHORCRRICIC()
            && OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getResourceManager() != null) {
            ICOIIRIRRICCHHCCHRIHCHIROCOOHO var4 = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII()
               .bridge$getResourceManager()
               .bridge$getResource(this.IOHRCIRHIOCHRHROOHCHHCHOCCRIHI);
            if (var4 != null) {
               var1 = Font.createFont(0, var4.bridge$getInputStream()).deriveFont(this.OCCROOHRRORROHOHHICHHCCIHRHRRR);
            } else {
               com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(
                  "Couldn't find the CFont resource file: " + this.IOHRCIRHIOCHRHROOHCHHCHOCCRIHI, new Object[0]
               );
               var1 = new Font("Arial", 0, (int)this.OCCROOHRRORROHOHHICHHCCIHRHRRR);
            }
         } else {
            InputStream var2 = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII()
               .bridge$getMcDefaultResourcePack()
               .bridge$getInputStream(this.IOHRCIRHIOCHRHROOHCHHCHOCCRIHI);
            var1 = Font.createFont(0, var2).deriveFont(this.OCCROOHRRORROHOHHICHHCCIHRHRRR);
         }
      } catch (Exception var3) {
         var1 = new Font("Arial", 0, (int)this.OCCROOHRRORROHOHHICHHCCIHRHRRR);
      }

      this.ICHCCOHORRORCHORHIOCIIOIIOCOOR = var1;
      OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getTextureManager().bridge$deleteTexture(this.OCIHHIRRRCCHIHHCOHHOOHCHHRICIO);
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         this.OCIHHIRRRCCHIHHCOHHOOHCHHRICIO,
         this.ICHCCOHORRORCHORHIOCIIOIIOCOOR,
         this.antiAlias,
         this.HIICIIHIHIOICOHOOOHCIHORICROOO,
         this.RRIIRIOOORCIIICCHOIRCIHOORRCHH
      );
      return true;
   }

   public String RIRHICORRHHCRIOOROHRIOICCRIOCC() {
      return this.IOHRCIRHIOCHRHROOHCHHCHOCCRIHI.bridge$getPath();
   }

   protected void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      HHHIHHHCCHIORIOORIHOICHOORCOOR var1,
      Font var2,
      boolean var3,
      boolean var4,
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC[] var5
   ) {
      try {
         BufferedImage var6 = this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var2, var3, var4, var5);
         CRIHCRIRROOHHOHCCHOCIICHHIRRHR var7 = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC()
            .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var6);
         OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getTextureManager().bridge$loadTexture(var1, var7);
      } catch (Throwable var8) {
         throw var8;
      }
   }

   protected BufferedImage CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      Font var1,
      boolean var2,
      boolean var3,
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC[] var4
   ) {
      short var5 = 1048;
      BufferedImage var6 = new BufferedImage(var5, var5, 2);
      Graphics2D var7 = (Graphics2D)var6.getGraphics();
      var7.setFont(var1);
      var7.setColor(new Color(255, 255, 255, 0));
      var7.fillRect(0, 0, var5, var5);
      var7.setColor(Color.WHITE);
      var7.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, var3 ? RenderingHints.VALUE_FRACTIONALMETRICS_ON : RenderingHints.VALUE_FRACTIONALMETRICS_OFF);
      var7.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, var2 ? RenderingHints.VALUE_TEXT_ANTIALIAS_ON : RenderingHints.VALUE_TEXT_ANTIALIAS_OFF);
      var7.setRenderingHint(RenderingHints.KEY_ANTIALIASING, var2 ? RenderingHints.VALUE_ANTIALIAS_ON : RenderingHints.VALUE_ANTIALIAS_OFF);
      FontMetrics var8 = var7.getFontMetrics();
      int var9 = 0;
      int var10 = 0;
      int var11 = 1;

      for (int var12 = 0; var12 < var4.length; var12++) {
         char var13 = (char)var12;
         com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var14 = new com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC();
         Rectangle2D var15 = var8.getStringBounds(String.valueOf(var13), var7);
         var14.width = var15.getBounds().width + 8;
         var14.height = var15.getBounds().height;
         if (var10 + var14.width >= var5) {
            var10 = 0;
            var11 += var9;
            var9 = 0;
         }

         if (var14.height > var9) {
            var9 = var14.height;
         }

         var14.HOORCCORICCCCIORIHIHRRRROHCCRR = var10;
         var14.HRCHORHRHRCIHRHIIOCCCOHHCHRRRC = var11;
         if (var14.height > this.CRCHHIIRROCRIHHHROOHRCIRORHICH) {
            this.CRCHHIIRROCRIHHHROOHRCIRORHICH = var14.height;
         }

         var4[var12] = var14;
         var7.drawString(String.valueOf(var13), var10 + 2, var11 + var8.getAscent());
         var10 += var14.width;
      }

      return var6;
   }

   protected void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var1,
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var2,
      float var3,
      float var4,
      int var5
   ) {
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         var1, var3, var4, var2.width, var2.height, var2.HOORCCORICCCCIORIHIHRRRROHCCRR, var2.HRCHORHRHRCIHRHIIOCCCOHHCHRRRC, var2.width, var2.height, var5
      );
   }

   @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(min = 30)
   protected void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      COOCOOOHIOOOOCHRIRIRORHOHIOCHR var1,
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var2,
      OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var3,
      HHHIHHHCCHIORIOORIHOICHOORCOOR var4
   ) {
      int var5 = Math.round(var3.x());
      int var6 = Math.round(var3.y());
      int var7 = var3.RHICHHHHCCCORCICORHOOHICIIHCCR();
      var1.bridge$blit$v1_21_6(
         com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICCRHICROOCCCOROOCOROCOHCRIOIC,
         var4,
         var5,
         var6,
         var2.HOORCCORICCCCIORIHIHRRRROHCCRR,
         var2.HRCHORHRHRCIHRHIIOCCCOHHCHRRRC,
         var2.width,
         var2.height,
         1048,
         1048,
         var7
      );
   }

   private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9, int var10
   ) {
      float var11 = var6 / 1048.0F;
      float var12 = var7 / 1048.0F;
      float var13 = var8 / 1048.0F;
      float var14 = var9 / 1048.0F;
      var1.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(var2, var3)
         .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var11, var12)
         .CCIHRCIHIIRIRCCRORROORHRRRICCC(var10)
         .OCHCHHRHHCIIIHRHIROOIHRCIRIHHI();
      var1.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(var2, var3 + var5)
         .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var11, var12 + var14)
         .CCIHRCIHIIRIRCCRORROORHRRRICCC(var10)
         .OCHCHHRHHCIIIHRHIROOIHRCIRIHHI();
      var1.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(var2 + var4, var3 + var5)
         .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var11 + var13, var12 + var14)
         .CCIHRCIHIIRIRCCRORROORHRRRICCC(var10)
         .OCHCHHRHHCIIIHRHIROOIHRCIRIHHI();
      var1.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(var2 + var4, var3)
         .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var11 + var13, var12)
         .CCIHRCIHIIRIRCCRORROORHRRRICCC(var10)
         .OCHCHHRHHCIIIHRHIROOIHRCIRIHHI();
   }

   protected void markRendered() {
      if (!this.rendered[this.index]) {
         this.rendered[this.index] = true;
         this.remaining--;
      }
   }

   public int getHeight() {
      return (this.CRCHHIIRROCRIHHHROOHRCIRORHICH - 8) / 2;
   }

   public float HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR(String var1) {
      int var2 = 0;

      for (char var6 : var1.toCharArray()) {
         if (var6 < this.RRIIRIOOORCIIICCHOIRCIHOORRCHH.length) {
            var2 += this.RRIIRIOOORCIIICCHOIRCIHOORRCHH[var6].width - 8 + this.ROCHHRHICIRHCHCHCIHCHOHRCOCCCI;
         }
      }

      return var2 / 2.0F;
   }

   @Generated
   public Font ROCHCRIHORRCCRCIICOCRIHIOOORRO() {
      return this.ICHCCOHORRORCHORHIOCIIOIIOCOOR;
   }

   @Generated
   public boolean isAntiAlias() {
      return this.antiAlias;
   }

   @Generated
   public boolean HIIRRRIICIOHOHOIHCRCRIHIORIRHH() {
      return this.HIICIIHIHIOICOHOOOHCIHORICROOO;
   }

   protected static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
      public int width;
      public int height;
      public int HOORCCORICCCCIORIHIHRRRROHCCRR;
      public int HRCHORHRHRCIHRHIIOCCCOHHCHRRRC;

      @Generated
      public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
      }
   }
}
