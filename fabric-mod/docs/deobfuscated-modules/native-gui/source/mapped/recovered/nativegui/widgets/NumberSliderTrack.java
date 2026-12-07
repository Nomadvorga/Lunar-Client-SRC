package recovered.nativegui.widgets;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.base.NativeScreenAndDraw;
import recovered.nativegui.options.NumberOption;

public class NumberSliderTrack<T extends Number & Comparable<T>> extends GuiComponent {
   private final CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RCCIIHHIRCIOHHCIIOCOIHCHIRHHHR;
   private double CIRCOCOHHRHOICRRORICRRORIOHIII;
   private T CHIOIRRCIHIIHROHCHRHRCOCHRRHHC;
   private int RCIHHIHCCRIRIHHHRORIHOHIRHCOCR = 0;
   private int RIRCHROHOOOOCOOIHRCCORCHOCRIHR = 0;
   private boolean ICCHHCOIICCHRIHOCHRCRCCIHORIOC;
   private NumberOption<T> RHRRCHOHCICRROCIHHIORIOROOHHHI;

   public NumberSliderTrack(NumberOption<T> var1, GuiComponent var2) {
      super(var2);
      this.RCCIIHHIRCIOHHCIIOCOIHCHIRHHHR = new ICOIIRIRRICCHHCCHRIHCHIROCOOHO(500L);
      this.RHRRCHOHCICRROCIHHIORIOROOHHHI = var1;
      this.CIRCOCOHHRHOICRRORICRRORIOHIII = ((Number)var1.get()).doubleValue();
      this.CHIOIRRCIHIIHROHCHRHRCOCHRRHHC = (T)var1.get();
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((var1x, var2x, var3) -> {
         this.ICCHHCOIICCHRIHOCHRCRCCIHORIOC = true;
         return true;
      });
   }

   @Override
   public void setBounds(float var1, float var2, float var3, float var4) {
      super.setBounds(var1 + 4.0F, var2, var3 - 8.0F, var4);
   }

   @Override
   public float getHeight() {
      return 14.0F;
   }

   @Override
   public void update() {
      this.RCIHHIHCCRIRIHHHRORIHOHIRHCOCR = this.RIRCHROHOOOOCOOIHRCCORCHOCRIHR;
      this.RIRCHROHOOOOCOOIHRCCORCHOCRIHR = this.RIRCHROHOOOOCOOIHRCCORCHOCRIHR + (this.ICCHHCOIICCHRIHOCHRCRCCIHORIOC ? 40 : -40);
      if (this.RIRCHROHOOOOCOOIHRCCORCHOCRIHR < 0) {
         this.RIRCHROHOOOOCOOIHRCCORCHOCRIHR = 0;
      }

      if (this.RIRCHROHOOOOCOOIHRCCORCHOCRIHR > 255) {
         this.RIRCHROHOOOOCOOIHRCCORCHOCRIHR = 255;
      }
   }

   private void RHICIHRCRIRRROHCICHOIRCRIRIICO() {
      float var1 = this.RCCIIHHIRCIOHHCIIOCOIHCHIRHHHR.RRCCOOCROOIICIIHROCRHCOHHCCOIR();
      float var2 = var1;
      if (this.RCCIIHHIRCIOHHCIIOCOIHCHIRHHHR.HHICRRIHHOHORRHOOHOOOIHCIHIHRO()) {
         this.RCCIIHHIRCIOHHCIIOCOIHCHIRHHHR.start();
         this.CIRCOCOHHRHOICRRORICRRORIOHIII = this.CHIOIRRCIHIIHROHCHRHRCOCHRRHHC.doubleValue();
         this.CHIOIRRCIHIIHROHCHRHRCOCHRRHHC = this.RHRRCHOHCICRROCIHHIORIOROOHHHI.get();
      } else {
         if (var1 > 0.5F) {
            this.RCCIIHHIRCIOHHCIIOCOIHCHIRHHHR.RCIHRICOHHRRCHICIICHOHCCIROROH(250L);
            var1 = 0.5F;
         }

         double var3 = this.CIRCOCOHHRHOICRRORICRRORIOHIII + (this.CHIOIRRCIHIIHROHCHRHRCOCHRRHHC.doubleValue() - this.CIRCOCOHHRHOICRRORICRRORIOHIII) * var2;
         this.CIRCOCOHHRHOICRRORICRRORIOHIII = (var3 - this.RHRRCHOHCICRROCIHHIORIOROOHHHI.get().doubleValue() * var1) / (1.0F - var1);
         this.CHIOIRRCIHIIHROHCHRHRCOCHRRHHC = this.RHRRCHOHCICRROCIHHIORIOROOHHHI.get();
      }
   }

   @Override
   public void renderComponent(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, float var2, float var3, boolean var4) {
      boolean var5 = this.CHIRIIHCCIHHROOCIOIIHOOOCORRII();
      float var6 = this.IHCCIHIORRHOOOOOOCHCOOCHHIIHOI();
      if (!var5) {
         this.ICCHHCOIICCHRIHOCHRCRCCIHORIOC = false;
      } else {
         float var7 = this.RHRRCHOHCICRROCIHHIORIOROOHHHI.getMin().floatValue();
         float var8 = this.RHRRCHOHCICRROCIHHIORIOROOHHHI.getMax().floatValue();
         float var9 = var2 - this.x - var6;
         float var10 = var9 / this.RRHHIOORHOCCHIHOHOOCCCICOCIIHH();
         double var11 = 0.01;
         float var13;
         if (var10 <= 0.01) {
            var13 = var7;
         } else if (var10 >= 0.99) {
            var13 = var8;
         } else {
            var13 = var7 + var10 * (var8 - var7);
            if (OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOHOHORRHICIRHROHCORROIIOIRICO()
                  .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
                     com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_LSHIFT
                  )
               || OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOHOHORRHICIRHROHCORROIIOIRICO()
                  .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
                     com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_RSHIFT
                  )) {
               double var14 = Math.log10(var8 - var7) + 0.001;
               if (var14 < 0.0) {
                  var14 = 0.0;
               }

               var11 = Math.pow(10.0, (int)var14) / 10.0;
            }
         }

         this.RHRRCHOHCICRROCIHHIORIOROOHHHI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(Math.round(var13 / var11) * var11);
      }

      double var19 = Math.abs(this.RHRRCHOHCICRROCIHHIORIOROOHHHI.get().doubleValue() - this.CHIOIRRCIHIIHROHCHRHRCOCHRRHHC.doubleValue());
      if (var19 > 0.01F) {
         this.RHICIHRCRIRRROHCICHOIRCRIRIICO();
      }

      float var20 = this.RHRRCHOHCICRROCIHHIORIOROOHHHI.getMin().floatValue();
      float var21 = this.RHRRCHOHCICRROCIHHIORIOROOHHHI.getMax().floatValue();
      Number var22 = this.RHRRCHOHCICRROCIHHIORIOROOHHHI.get();
      float var12 = var22.floatValue();
      float var23 = (var12 - var20) / (var21 - var20);
      float var24 = this.RRHHIOORHOCCHIHOHOOCCCICOCIIHH() * var23;
      if (this.RCCIIHHIRCIOHHCIIOCOIHCHIRHHHR.isActive()) {
         float var15 = (float)(this.CIRCOCOHHRHOICRRORICRRORIOHIII - var20) / (var21 - var20);
         float var16 = this.RRHHIOORHOCCHIHOHOOCCCICOCIIHH() * var23;
         float var17 = this.RRHHIOORHOCCHIHOHOOCCCICOCIIHH() * var15;
         float var18 = var17 - var16;
         var24 = var17 - var18 * this.RCCIIHHIRCIOHHCIIOCOIHCHIRHHHR.RRCCOOCROOIICIIHROCRHCOHHCCOIR();
      }

      float var25 = this.height / 4.0F;
      NativeScreenAndDraw.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(
         var1, this.x + var6, this.y + this.height / 2.0F - var25 / 2.0F, this.RRHHIOORHOCCHIHOHOOCCCICOCIIHH(), var25, -15066341
      );
      int var26 = (int)(
         this.RCIHHIHCCRIRIHHHRORIHOHIRHCOCR
            + (this.RIRCHROHOOOOCOOIHRCCORCHOCRIHR - this.RCIHHIHCCRIRIHHHRORIHOHIRHCOCR) * var1.ORRIRICIRCHIIOCIROCORIOIOIRHIR()
      );
      if (var26 > 50) {
         this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var1, var26, var20, var21);
      }

      this.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(var1, var24);
   }

   private void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, int var2, float var3, float var4) {
      int var5 = 1;
      int var6 = 0;
      if (Math.round((var4 - var3) * 100.0F) % 100 == 0) {
         if (this.RHRRCHOHCICRROCIHHIORIOROOHHHI.IRIOCHHHOOORCORCOHICOHHIHORORI() >= 2) {
            var5 = Math.round(var4 - var3);
            var6 = this.RHRRCHOHCICRROCIHHIORIOROOHHHI.IRIOCHHHOOORCORCOHICOHHIHORORI();
         } else if (this.RHRRCHOHCICRROCIHHIORIOROOHHHI.HHIHCCRCORRHOHIRHCCOHOHHRHCCHR()) {
            var5 = Math.round(var4 - var3);
         }
      }

      if (var5 > 20) {
         var5 = 1;
      }

      float var7 = this.IHCCIHIORRHOOOOOOCHCOOCHHIIHOI();

      for (int var8 = 0; var8 <= var5; var8++) {
         float var9 = this.RRHHIOORHOCCHIHOHOOCCCICOCIIHH() / var5;
         float var10 = var7 + var8 * var9;
         this.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(var1, var10, var2);

         for (int var11 = 1; var11 < var6; var11++) {
            this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var1, var10 + var9 * var11 / var6, var2);
         }
      }
   }

   private void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, float var2, float var3, int var4) {
      if (!(var3 <= 0.0F)) {
         NativeScreenAndDraw.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(var1, this.x + var2, this.y + this.height / 2.0F - var3 / 2.0F, 1.0F, var3, var4 << 24 | 3684416);
      }
   }

   private void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, float var2, int var3) {
      this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var1, var2, this.height / 4.0F + 2.0F, var3);
   }

   private void ICOIIRIRRICCHHCCHRIHCHIROCOOHO(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, float var2, int var3) {
      this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var1, var2, this.height / 4.0F, var3);
   }

   private void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, float var2) {
      float var3 = this.height / 3.0F;
      float var4 = this.IHCCIHIORRHOOOOOOCHCOOCHHIIHOI();
      NativeScreenAndDraw.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(var1, (double)(this.x + var2 + var4), (double)(this.y + this.height / 2.0F), (double)var3, -11561732);
      NativeScreenAndDraw.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, this.x + var2 + var4, this.y + this.height / 2.0F, var3, var3 - 1.0F, 1.0, 1, 1.0, 620756991);
   }

   @Override
   public void onTypedKey(char var1, com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2) {
   }

   @Override
   public void close() {
   }

   private float RRHHIOORHOCCHIHOHOOCCCICOCIIHH() {
      return this.width - this.height / 3.0F * 2.0F;
   }

   private float IHCCIHIORRHOOOOOOCHCOOCHHIIHOI() {
      return (this.width - this.RRHHIOORHOCCHIHOHOOCCCICOCIIHH()) / 2.0F;
   }

   public boolean CHIRIIHCCIHHROOCIOIIHOOOCORRII() {
      return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIROCHRHRCOOIIRIOROIOICOOHHORH().ORRHOCCIOCCOHRHRRCRHRCROROCIOI(0) && this.ICCHHCOIICCHRIHOCHRCRCCIHORIOC;
   }
}
