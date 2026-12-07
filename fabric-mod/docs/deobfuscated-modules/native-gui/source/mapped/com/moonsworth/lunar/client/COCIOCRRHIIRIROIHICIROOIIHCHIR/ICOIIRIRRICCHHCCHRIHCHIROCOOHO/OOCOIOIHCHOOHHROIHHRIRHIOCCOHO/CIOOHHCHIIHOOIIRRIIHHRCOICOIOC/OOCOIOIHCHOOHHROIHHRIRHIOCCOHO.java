package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.awt.image.BufferedImage;
import java.util.HashMap;
import java.util.Map;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.base.NativeScreenAndDraw;
import recovered.nativegui.widgets.OptionRow;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO
   extends OptionRow<com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> {
   private static Map<Integer, HHHIHHHCCHIORIOORIHOICHOORCOOR> CIHCOCOHIHOOIHHRRHIOIRORCHIOIH = null;

   public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
      com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var1, GuiComponent var2
   ) {
      super(var1, var2);
      if (CIHCOCOHIHOOIHHRRHIOIRORCHIOIH == null) {
         CIHCOCOHIHOOIHHRRHIOIRORCHIOIH = new HashMap<>();

         for (int var3 = 0; var3 < OOOIOHCCCRHHIIRHHIORRIOIRORICO.HRRRRHRRIHHOIRHCHIIRHORHHOCHIR.length; var3++) {
            CIHCOCOHIHOOIHHRRHIOIRORCHIOIH.put(var3, OHICCRROROHOORIOHHOIHIHHIRCOHC(OOOIOHCCCRHHIIRHHIORRIOIRORICO.HRRRRHRRIHHOIRHCHIIRHORHHOCHIR[var3], var3));
         }
      }

      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         (var2x, var3x, var4) -> {
            var1.RCCRCRCROOCHCIOHCCCRRRICOHRCHC().reload();
            int var5 = this.COCICIOHOOIIHHHIRCHORHIIHOHRIR(var2x, var3x);
            if (var5 >= 0) {
               boolean[] var6 = OOOIOHCCCRHHIIRHHIORRIOIRORICO.OIOOORRIHHRHOOIICHOCHIROCCCIRO(
                  OOOIOHCCCRHHIIRHHIORRIOIRORICO.HRRRRHRRIHHOIRHCHIIRHORHHOCHIR[var5]
               );
               if (var6 != null) {
                  com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var7 = var1.RCCRCRCROOCHCIOHCCCRRRICOHRCHC();
                  System.arraycopy(var6, 0, var7.OIRCRIHHORHCORIHHIOCORRHHRCIRC(), 0, var7.OIRCRIHHORHCORIHHIOCORRHHRCIRC().length);
                  var7.reload();
               }

               return true;
            } else {
               return false;
            }
         }
      );
   }

   private static HHHIHHHCCHIORIOORIHOICHOORCOOR OHICCRROROHOORIOHHOIHIHHIRCOHC(String var0, int var1) {
      boolean[] var2 = OOOIOHCCCRHHIIRHHIORRIOIRORICO.OIOOORRIHHRHOOIICHOCHIROCCCIRO(var0);
      if (var2 == null) {
         return null;
      }

      byte var3 = 37;
      BufferedImage var4 = new BufferedImage(var3, var3, 2);

      for (int var5 = 0; var5 < var3 * var3; var5++) {
         if (var2[var5]) {
            var4.setRGB(var5 % var4.getWidth(), var5 / var4.getHeight(), -1);
         }
      }

      HHHIHHHCCHIORIOORIHOICHOORCOOR var7 = HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "custom_crosshair_preset_" + var1);
      CRIHCRIRROOHHOHCCHOCIICHHIRRHR var6 = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC()
         .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var4);
      OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getTextureManager().bridge$loadTexture(var7, var6);
      return var7;
   }

   public int COCICIOHOOIIHHHIRCHORHIIHOHRIR(float var1, float var2) {
      if ((var1 - this.x) % 22.75F > 15.0F) {
         return -1;
      }

      if ((var2 - (this.y + 3.0F)) % 25.0F > 15.0F) {
         return -1;
      }

      int var3 = (int)Math.floor((var1 - this.x) / 22.75F);
      int var4 = (int)Math.floor((var2 - (this.y + 3.0F)) / 25.0F);
      return var3 >= 0 && var3 < 14 && var4 == 0 ? var3 : -1;
   }

   @Override
   public void update() {
   }

   @Override
   public void renderComponent(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, float var2, float var3, boolean var4) {
      int var5 = this.COCICIOHOOIIHHHIRCHORHIIHOHRIR(var2, var3);

      for (int var6 = 0; var6 < 14; var6++) {
         float var7 = this.x + 1.0F + var6 * 22.75F;
         NativeScreenAndDraw.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
            var1, var7, this.y + 3.0F, 15.0F, 15.0F, 4.0F, 1076176165, 553648127, var5 == var6 ? 1174405119 : 553648127
         );
         HHHIHHHCCHIORIOORIHOICHOORCOOR var8 = CIHCOCOHIHOOIHHRRHIOIRORCHIOIH.get(var6);
         if (var8 != null) {
            float var9 = var7 + 6.75F;
            float var10 = this.y + 10.0F;
            var1.HCIHCHOIRHICOHOIRCIHCRCICRRCOO();
            var1.ORHRRCORORRHIRIHHHICIOORIHOOIR();
            int var11 = (int)Math.floor(18.5);
            int var12 = (int)Math.ceil(18.5);
            var1.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CROHOCIIIIIRRCRIICOCHIIHHICIRR.get(var8))
               .HRICHORICCCRCCHOICIRRHOROORIHI()
               .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var9 - var11, var10 + var12, 0.0)
               .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(0.0F, 1.0F)
               .CCIHRCIHIIRIRCCRORROORHRRRICCC(-1)
               .OCHCHHRHHCIIIHRHIROOIHRCIRIHHI()
               .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var9 + var12, var10 + var12, 0.0)
               .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(1.0F, 1.0F)
               .CCIHRCIHIIRIRCCRORROORHRRRICCC(-1)
               .OCHCHHRHHCIIIHRHIROOIHRCIRIHHI()
               .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var9 + var12, var10 - var11, 0.0)
               .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(1.0F, 0.0F)
               .CCIHRCIHIIRIRCCRORROORHRRRICCC(-1)
               .OCHCHHRHHCIIIHRHIROOIHRCIRIHHI()
               .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var9 - var11, var10 - var11, 0.0)
               .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(0.0F, 0.0F)
               .CCIHRCIHIIRIRCCRORROORHRRRICCC(-1)
               .OCHCHHRHHCIIIHRHIROOIHRCIRIHHI()
               .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
                  com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.BATCHED
               );
         }
      }
   }

   @Override
   public void onTypedKey(char var1, com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2) {
   }

   @Override
   public void close() {
   }

   @Override
   public float getHeight() {
      return this.getOption().isHidden() ? 0.0F : 30.0F;
   }

   @Override
   public boolean usesHalfWidth() {
      return false;
   }

   @Override
   public String getLanguagePath() {
      return "gui.crosshair_edit";
   }
}
