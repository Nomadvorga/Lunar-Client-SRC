package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.HORHHICRICRIRORRRICCCOOHOHHIHI;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.awt.image.ImageObserver;
import org.lwjgl.system.MemoryUtil;

public class CIORRIHHOHCOOOHRIIRORCORIIOIRH implements HORHHICRICRIRORRRICCCOOHOHHIHI {
   public BufferedImage OROIHROHIRIOOOCCICOOOICHRCOCHI(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI var1
   ) {
      if (var1 == null) {
         return null;
      } else {
         int var2 = var1.bridge$getWidth();
         int var3 = var1.bridge$getHeight();
         int[] var4 = new int[var2 * var3];
         var1.bridge$checkAllocated();
         MemoryUtil.memIntBuffer(var1.bridge$getPixels(), (int)var1.bridge$size()).get(var4);
         BufferedImage var5 = new BufferedImage(var2, var3, 2);
         var5.setRGB(0, 0, var2, var3, var4, 0, var2);
         return var5;
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI OROIHROHIRIOOOCCICOOOICHRCOCHI(
      BufferedImage var1
   ) {
      if (var1 == null) {
         return null;
      } else {
         int var2 = var1.getWidth();
         int var3 = var1.getHeight();
         int[] var4 = new int[var2 * var3];
         var1.getRGB(0, 0, var2, var3, var4, 0, var2);
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI var5 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.HOHCICRCRCCOIHRHIRCRROIORCCHII()
            .CIHOHRHCCIIHROIICOIICCHCHRHHOH(var2, var3);
         var5.bridge$checkAllocated();
         MemoryUtil.memIntBuffer(var5.bridge$getPixels(), (int)var5.bridge$size()).put(var4);
         return var5;
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI ORHIICHHOORORCHROCCICIIICCRHHI(
      BufferedImage var1
   ) {
      if (var1 == null) {
         return null;
      } else {
         int var2 = var1.getWidth();
         int var3 = var1.getHeight();
         int[] var4 = new int[var2 * var3];
         RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, 0, 0, var2, var3, var4, 0, var2);
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI var5 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.HOHCICRCRCCOIHRHIRCRROIORCCHII()
            .CIHOHRHCCIIHROIICOIICCHCHRHHOH(var2, var3);
         var5.bridge$checkAllocated();
         MemoryUtil.memIntBuffer(var5.bridge$getPixels(), (int)var5.bridge$size()).put(var4);
         return var5;
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI var1,
      int var2
   ) {
      int var3 = var1.bridge$getWidth();
      int var4 = var1.bridge$getHeight();
      int var5 = var4 * var2 / var3;
      BufferedImage var6 = new BufferedImage(var2, var5, 2);
      Graphics2D var7 = var6.createGraphics();
      Object var8 = RenderingHints.VALUE_INTERPOLATION_NEAREST_NEIGHBOR;
      if (var2 < var3 || var2 % var3 != 0) {
         var8 = RenderingHints.VALUE_INTERPOLATION_BILINEAR;
      }

      var7.setRenderingHint(RenderingHints.KEY_INTERPOLATION, var8);
      var7.drawImage(this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1), 0, 0, var2, var5, (ImageObserver)null);
      return this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var6);
   }

   private static int[] RHCIRCIHHHIORORHORCHCOIHCRHRHR(BufferedImage var0, int var1, int var2, int var3, int var4, int[] var5, int var6, int var7) {
      int var8 = var6;
      int var11 = var0.getRaster().getNumBands();
      int var12 = var0.getRaster().getDataBuffer().getDataType();

      Object var10 = switch (var12) {
         case 0 -> new byte[var11];
         case 1 -> new short[var11];
         default -> throw new IllegalArgumentException("Unknown data buffer type: " + var12);
         case 3 -> new int[var11];
         case 4 -> new float[var11];
         case 5 -> new double[var11];
      };
      if (var5 == null) {
         var5 = new int[var6 + var4 * var7];
      }

      for (int var13 = var2; var13 < var2 + var4; var8 += var7) {
         int var9 = var8;

         for (int var14 = var1; var14 < var1 + var3; var14++) {
            Object var15 = var0.getRaster().getDataElements(var14, var13, var10);
            int var16 = var0.getColorModel().getAlpha(var15) << 24
               | var0.getColorModel().getBlue(var15) << 16
               | var0.getColorModel().getGreen(var15) << 8
               | var0.getColorModel().getRed(var15) << 0;
            var5[var9++] = var16;
         }

         var13++;
      }

      return var5;
   }
}
