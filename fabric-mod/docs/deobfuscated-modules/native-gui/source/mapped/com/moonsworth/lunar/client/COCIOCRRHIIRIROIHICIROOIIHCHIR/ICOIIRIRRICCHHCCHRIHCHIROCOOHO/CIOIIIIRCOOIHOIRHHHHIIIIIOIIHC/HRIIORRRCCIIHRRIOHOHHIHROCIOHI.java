package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;

import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.OHICCRROROHOORIOHHOIHIHHIRCOHC.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COIRICIRIIORIRCORHOHICHOHHHRHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.awt.GraphicsEnvironment;
import java.awt.MouseInfo;
import java.awt.Point;
import java.awt.PointerInfo;
import java.util.function.Consumer;
import lombok.Generated;

public class HRIIORRRCCIIHRRIOHOHHIHROCIOHI implements OOOIOHCCCRHHIIRHHIORRIOIRORICO {
   private static boolean isRunning = false;
   private static final int CCCCOICICOIOHIRCOHRIHOCHCRCROC = 8;
   private static final int RRHICOCOHIOIHOHORRHORRHROCOIHC = 560;
   private static final int RIORROCOHIIOROOCCCCHCORORCRHRR = 125;
   private static final int HHHCHOOCHCRHHRCIRCHRHCOCCIOOHH = 70;
   private boolean reset = false;
   private final Consumer<COIRICIRIIORIRCORHOHICHOHHHRHO> RICRRRRCOICCIHCIHRIOICHOOHIOCR = var1 -> this.reset = true;

   public void start() {
      if (GraphicsEnvironment.isHeadless()) {
         CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO("Unable to start polling detection thread in headless client!", new Object[0]);
      } else if (!isRunning) {
         isRunning = true;
         Thread var1 = new Thread(this::ICCIIHOIOIRHHCIIOCCOOHCOHCHOCO);
         var1.setName("PollingRateDetectionThread");
         var1.start();
         this.handle(COIRICIRIIORIRCORHOHICHOHHHRHO.class, this.RICRRRRCOICCIHCIHRIOICHOOHIOCR);
      }
   }

   public void ICCIIHOIOIRHHCIIOCCOOHCOHCHOCO() {
      boolean var1 = false;
      int var2 = 32;
      int var3 = 0;
      long var4 = 0L;
      long var6 = 0L;
      Point var8 = null;
      long var9 = System.currentTimeMillis();
      int var11 = 0;
      int var12 = 0;

      while (true) {
         if (this.reset) {
            this.reset = false;
            var3 = 0;
            var4 = 0L;
            var6 = 0L;
            var8 = null;
            var9 = System.currentTimeMillis();
            var11 = 0;
            var12 = 0;
         }

         if (var11 > 0) {
            var11--;
         } else {
            if (var12 > 100) {
               var1 = true;
            }

            try {
               Thread.sleep(1L);
            } catch (InterruptedException var15) {
            }

            var11 = var12;
         }

         PointerInfo var13 = MouseInfo.getPointerInfo();
         if (var13 != null) {
            Point var14 = var13.getLocation();
            if (!var14.equals(var8)) {
               var8 = var14;
               var6++;
            }

            var4++;
            if (System.currentTimeMillis() - var9 >= 125L) {
               if (var4 / 2L < 70L) {
                  var12++;
               }

               if (var6 - 1L >= 70L) {
                  OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII()
                     .bridge$submit(
                        () -> {
                           com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO var0 = new com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO(
                              RRHICHRIRRRCORIIIOICHIOIROCCRO.WARNING.getIcon(),
                              OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC()
                                 .OIHIOICCCIHOCIHIHHIIOIHICIICCI()
                                 .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("polling_rate", "title", new Object[0]),
                              OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC()
                                 .OIHIOICCCIHOCIHIHHIIOIHICIICCI()
                                 .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("polling_rate", "desc", new Object[0])
                           );
                           var0.RHOIROOICIIRHHIHICCHOCCHIOHROO(6000L);
                           com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
                              .CHHCCRHIOIIHOHIOHRHIIHHRIRICOI()
                              .OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var0);
                           OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC()
                              .COICICRRCRICROHHCHCCRRRCHHHCOR()
                              .OCOCOCCRHCHOHCCHOROCHRHOIIIIRR("event:lunar.polling_rate", 1);
                        }
                     );
                  break;
               }

               if (var6 + 14L >= 70L) {
                  var12 += 2;
               } else if (var6 + 35L >= 70L) {
                  var12++;
               } else if (var6 != 0L) {
                  if (++var3 > 30) {
                     break;
                  }
               } else {
                  var3 = 0;
               }

               var6 = 0L;
               var4 = 0L;
               if (var1) {
                  if (var2-- == 0) {
                     break;
                  }
               } else if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.IHORCCRIHROICOIRHOCICHIOOIHIIR() != CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class) {
                  var1 = true;
               }

               var9 = System.currentTimeMillis();
            }
         }
      }

      OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII()
         .bridge$submit(
            () -> com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CHICOCHHHIRRCIRCCRIIHRHRROICOH()
               .CRRRHIIOROHIIOHRHHHRHOHIHCROHC(COIRICIRIIORIRCORHOHICHOHHHRHO.class, this.RICRRRRCOICCIHCIHRIOICHOOHIOCR)
         );
   }
}
