package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.util.COCOIIIHIRCIHIRRROHHRIRIHHOOCR;
import com.moonsworth.lunar.client.util.IHRRIHORRHOCOIOROOCIHROHHCOIRH;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.base.NativeScreenAndDraw;
import recovered.nativegui.widgets.OptionRow;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC
   extends OptionRow<com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC> {
   public static final HHHIHHHCCHIORIOORIHOICHOORCOOR[] RRRCIICCRIHCHHICRRHOCCRHOOIOOI = new HHHIHHHCCHIORIOORIHOICHOORCOOR[]{
      HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "previews/biome_0.png"),
      HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "previews/biome_1.png"),
      HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "previews/biome_2.png"),
      HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "previews/biome_3.png")
   };
   private boolean IHHRHORCOIOHHOOCIRCIIHROOCCCHC = false;
   private float CIROCIHHIIIOICHIHCORRCCOROIHIC = 0.0F;
   private float RHHRCHRCCOIIOOCHRIHIOCIRRCIHHC = 0.0F;
   private float OOCHCRHHHIHOHIIIRRHHHRRRHCCCII = 0.0F;
   private float CROOOHCICHHIRORCIRIRHOROORORHH = 0.0F;

   public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(
      com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC var1, GuiComponent var2
   ) {
      super(var1, var2);
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((var2x, var3, var4) -> {
         if (!(var2x < this.x + this.width - 85.0F) && !(var2x > this.x + this.width)) {
            var1.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR((int)Math.floor((var3 - this.y) * 4.0F / this.height));
            return true;
         } else {
            return false;
         }
      });
   }

   @Override
   public void update() {
      float var1 = this.IHHRHORCOIOHHOOCIRCIIHROOCCCHC ? 0.35F : 0.15F;
      this.CIROCIHHIIIOICHIHCORRCCOROIHIC = COCOIIIHIRCIHIRRROHHRIRIHHOOCR.lerp(this.CIROCIHHIIIOICHIHCORRCCOROIHIC, this.OOCHCRHHHIHOHIIIRRHHHRRRHCCCII, var1);
      this.RHHRCHRCCOIIOOCHRIHIOCIRRCIHHC = COCOIIIHIRCIHIRRROHHRIRIHHOOCR.lerp(this.RHHRCHRCCOIIOOCHRIHIOCIRRCIHHC, this.CROOOHCICHHIRORCIRIRHOROORORHH, var1);
   }

   @Override
   public void renderComponent(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, float var2, float var3, boolean var4) {
      float var5 = this.width - 85.0F;
      this.IHHRHORCOIOHHOOCIRCIIHROOCCCHC = var4 && this.containsPointer(var2, var3) && var2 < this.x + var5;
      int var6 = Math.min(3, Math.max(0, this.option.get()));
      if (this.IHHRHORCOIOHHOOCIRCIIHROOCCCHC) {
         this.OOCHCRHHHIHOHIIIRRHHHRRRHCCCII = (var2 - this.x) / var5 * 0.4F - 0.2F;
         this.CROOOHCICHHIRORCIRIRHOROORORHH = (var3 - this.y) / this.height * 0.4F - 0.2F;
      } else {
         this.OOCHCRHHHIHOHIIIRRHHHRRRHCCCII = 0.0F;
         this.CROOOHCICHHIRORCIRIRHOROORORHH = 0.0F;
      }

      NativeScreenAndDraw.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(
         var1,
         RRRCIICCRIHCHHICRRHOCCRHOOIOOI[var6],
         this.x,
         this.y,
         var5,
         this.height,
         0.2F + this.CIROCIHHIIIOICHIHCORRCCOROIHIC,
         0.2F + this.RHHRCHRCCOIIOOCHRIHIOCIRRCIHHC,
         0.8F + this.CIROCIHHIIIOICHIHCORRCCOROIHIC,
         0.8F + this.RHHRCHRCCOIIOOCHRIHIOCIRRCIHHC,
         -1
      );

      for (int var7 = 0; var7 < 4; var7++) {
         NativeScreenAndDraw.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(
            var1,
            RRRCIICCRIHCHHICRRHOCCRHOOIOOI[var7],
            this.x + this.width - 85.0F,
            this.y + var7 * this.height / 4.0F,
            85.0F,
            this.height / 4.0F,
            0.0F,
            0.2F,
            1.0F,
            0.8F,
            -1
         );
         if (var6 == var7) {
            this.OHICCRROROHOORIOHHOIHIHHIRCOHC(var1, this.x + var5, this.y + var7 * this.height / 4.0F, 85.0F, this.height / 4.0F - 1.0F, 1.0F, -10496);
         }
      }

      com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var9 = this.option
         .RCCRCRCROOCHCIOHCCCRRRICOHRCHC();
      if (this.IHHRHORCOIOHHOOCIRCIIHROOCCCHC) {
         IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
            com.moonsworth.lunar.client.util.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HIDDEN
         );
         var9.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var1, var2, var3, true);
      } else {
         float var8 = this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var9);
         var9.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var1, this.x + var5 / 2.0F - var8, this.y + this.height / 2.0F - var8, true);
      }
   }

   private float CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1
   ) {
      return var1.ORRIROOHIHICIHHOHICCCCOHIHHOIC().get() % 2 == 0 ? 0.5F : 0.0F;
   }

   private void OHICCRROROHOORIOHHOIHIHHIRCOHC(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, float var2, float var3, float var4, float var5, float var6, int var7) {
      NativeScreenAndDraw.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(var1, var2 - var6, var3 - var6, var4 + var6 * 2.0F, var6, var7);
      NativeScreenAndDraw.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(var1, var2 - var6, var3 + var5, var4 + var6 * 2.0F, var6, var7);
      NativeScreenAndDraw.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(var1, var2 - var6, var3, var6, var5, var7);
      NativeScreenAndDraw.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(var1, var2 + var4, var3, var6, var5, var7);
   }

   @Override
   public void onTypedKey(char var1, com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2) {
   }

   @Override
   public void close() {
   }

   @Override
   public float getHeight() {
      return this.getOption().isHidden() ? 0.0F : 96.0F;
   }

   @Override
   public boolean usesHalfWidth() {
      return false;
   }
}
