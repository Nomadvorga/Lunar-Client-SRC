package recovered.nativegui.editor;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RRHICHRIRRRCORIIIOICHIOIROCCRO;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.lunar.client.util.ROHRORIOICHORHHHCRCIIRRHCCCOIR;
import java.util.concurrent.ThreadLocalRandom;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.base.NativeScreenAndDraw;

public class AnimatedLunarLogo extends GuiComponent {
   private static final int RHOCIORRROCHOCCCCOIROHCOHIOCII = 8;
   private static final float OIROIOROIHHIHOIHCIHRRCOROCCRRO = 0.15F;
   private static final HHHIHHHCCHIORIOORIHOICHOORCOOR CRCIRRICOHOOHHHHORROOIORHOOOOC = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IIRCHORCHOCCHOCRRORRCOOHIHIHOH
      ? HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "animatedlogo/128/logo-anniversary-hat.png")
      : HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "animatedlogo/128/logo_128_no_stars.png");
   private static final HHHIHHHCCHIORIOORIHOICHOORCOOR[] OOIHRCIIORCHOCHRRCRRIRROIOHHCC = new HHHIHHHCCHIORIOORIHOICHOORCOOR[8];
   private final AnimatedLunarLogo.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC[] OOIOROOHHROCRICHCHRIOOOHOHHIRH = new AnimatedLunarLogo.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC[8];
   private final float[] IRCIRCIOHHICOOOROHRORHCCCHRCHI = new float[8];
   private boolean IHCOOICOHRIHHOCHOOHHCHRHRHICHR = true;
   private final boolean OHHIHCOCOCIHCOHRIROOIHICOHCCHI;
   private final boolean CHHHIICIHRCOOHIORRIIRHIIRRIOIO;

   public AnimatedLunarLogo(GuiComponent var1, boolean var2, boolean var3) {
      super(var1);

      for (int var4 = 1; var4 <= 8; var4++) {
         if (OOIHRCIIORCHOCHRRCRRIRROIOHHCC[var4 - 1] == null) {
            OOIHRCIIORCHOCHRRCRRIRROIOHHCC[var4 - 1] = HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "animatedlogo/128/logo_128_star_" + var4 + ".png");
         }
      }

      this.ORIOIORHICCHHHCRRIROCHOHIIRCCO();
      this.CHHHIICIHRCOOHIORRIIRHIIRRIOIO = var3;
      this.OHHIHCOCOCIHCOHRIROOIHICOHCCHI = var2;
   }

   private void ORIOIORHICCHHHCRRIROCHOHIIRCCO() {
      for (int var1 = 1; var1 <= 8; var1++) {
         if (this.OOIOROOHHROCRICHCHRIOOOHOHHIRH[var1 - 1] != null && !this.OOIOROOHHROCRICHCHRIOOOHOHHIRH[var1 - 1].RCCRRIHCCIOHICHCOCIICIRORORIHR()) {
            this.IHCOOICOHRIHHOCHOOHHCHRHRHICHR = false;
         }

         if (this.OOIOROOHHROCRICHCHRIOOOHOHHIRH[var1 - 1] == null || !this.OOIOROOHHROCRICHCHRIOOOHOHHIRH[var1 - 1].RCCRRIHCCIOHICHCOCIICIRORORIHR()) {
            long var2 = ThreadLocalRandom.current().nextLong(4000L, 12000L);
            if (this.IHCOOICOHRIHHOCHOOHHCHRHRHICHR) {
               this.IRCIRCIOHHICOOOROHRORHCCCHRCHI[var1 - 1] = Math.max(ThreadLocalRandom.current().nextFloat(), 0.8F);
            }

            this.OOIOROOHHROCRICHCHRIOOOHOHHIRH[var1 - 1] = new AnimatedLunarLogo.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var2);
         }
      }
   }

   @Override
   public void update() {
   }

   @Override
   public void renderComponent(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, float var2, float var3, boolean var4) {
      if (!com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RROCCHHCCCHHOOHOIIHHHRRICIROHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CROHCIRIHHHRCOHCIOCHIRHICOIOOO
         )
       {
         if (this.HHCCIOICCOHOHIIOCIHORRIRICOHOH.getAsBoolean()) {
            var1.push();
            if (this.OHHIHCOCOCIHCOHRIROOIHICOHCCHI) {
               NativeScreenAndDraw.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
                  var1, CRCIRRICOHOOHHHHORROOIORHOOOOC, this.x + 1.0F, this.y + 1.0F, this.width, this.height, 855638016
               );
            }

            int var5;
            if (!this.CHHHIICIHRCOOHIORRIIRHIIRRIOIO) {
               var5 = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC()
                     .RCORCIHOIIRIHOIROIOCCCCHHOCHHC()
                     .IHHRIHHRIROIICHHCHHRHRHCRRICIR()
                     .IOHIICOIRHIRCIHCIIOORRCRHHRCOC()
                     .HHOOHHCICIICOHRRCORRHIOOCORHII(0.0F)
                  | 0xFF000000;
            } else {
               var5 = -1;
            }

            NativeScreenAndDraw.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var1, CRCIRRICOHOOHHHHORROOIORHOOOOC, this.x, this.y, this.width, this.height, var5);

            for (int var6 = 0; var6 < 8; var6++) {
               AnimatedLunarLogo.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var7 = this.OOIOROOHHROCRICHCHRIOOOHOHHIRH[var6];
               if (!var7.COIHRCRCHIRHCHHICHHCIRHHRCIICC()) {
                  var7.start();
               }

               var1.push();
               if (!var7.RCCRRIHCCIOHICHCOCIICIRORORIHR()) {
                  this.ORIOIORHICCHHHCRRIROCHOHIIRCCO();
               }

               float var8 = var7.RRRRORORHCOOCCCOHRROROIOCOCCRI();
               if (var7.CHIHRHCICHCHRRRCICCCOIIRIIRHRI() && this.IHCOOICOHRIHHOCHOOHHCHRHRHICHR) {
                  this.IHCOOICOHRIHHOCHOOHHCHRHRHICHR = false;
               }

               if (this.IHCOOICOHRIHHOCHOOHHCHRHRHICHR) {
                  var8 = Math.max(var8, this.IRCIRCIOHHICOOOROHRORHCCCHRCHI[var6]);
               }

               if (this.OHHIHCOCOCIHCOHRIROOIHICOHCCHI) {
                  NativeScreenAndDraw.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
                     var1,
                     OOIHRCIIORCHOCHRRCRRIRROIOHHCC[var6],
                     this.x + 1.0F,
                     this.y + 1.0F,
                     this.width,
                     this.height,
                     ROHRORIOICHORHHHCRCIIRRHCCCOIR.CCIHRCIHIIRIRCCRORROORHRRRICCC(0.0F, 0.0F, 0.0F, var8 / 5.0F)
                  );
               }

               NativeScreenAndDraw.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
                  var1,
                  OOIHRCIIORCHOCHRRCRRIRROIOHHCC[var6],
                  this.x,
                  this.y,
                  this.width,
                  this.height,
                  ROHRORIOICHORHHHCRCIIRRHCCCOIR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(var5, var8)
               );
               var1.pop();
            }

            var1.pop();
         }
      }
   }

   @Override
   public void onTypedKey(char var1, com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2) {
   }

   @Override
   public void close() {
   }

   private static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC extends RRHICHRIRRRCORIIIOICHIOIROCCRO {
      private ICOIIRIRRICCHHCCHRIHCHIROCOOHO OOOIOROIHIOHRCORIROIIHRCRHIHCI;
      private ICOIIRIRRICCHHCCHRIHCHIROCOOHO ROOIHIOHRHRRCHIRHOIORIRCCOCICI;

      private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(long var1) {
         super((long)((float)var1 * 1.0F));
         this.OOOIOROIHIOHRCORIROIIHRCRHIHCI = new ICOIIRIRRICCHHCCHRIHCHIROCOOHO(Math.min((long)Math.min((float)var1 * 0.2F, 3000.0F), 1500L));
         this.ROOIHIOHRHRRCHIRHOIORIRCCOCICI = new ICOIIRIRRICCHHCCHRIHCHIROCOOHO(Math.min((long)((float)var1 * 0.4F), 5000L));
      }

      @Override
      public void start() {
         super.start();
         if (!this.OOOIOROIHIOHRCORIROIIHRCRHIHCI.COIHRCRCHIRHCHHICHHCIRHHRCIICC()) {
            this.OOOIOROIHIOHRCORIROIIHRCRHIHCI.start();
         }
      }

      boolean CHIHRHCICHCHRRRCICCCOIIRIIRHRI() {
         return this.OOOIOROIHIOHRCORIROIIHRCRHIHCI.HHICRRIHHOHORRHOOHOOOIHCIHIHRO();
      }

      float RRRRORORHCOOCCCOHRROROIOCOCCRI() {
         if (!this.OOOIOROIHIOHRCORIROIIHRCRHIHCI.COIHRCRCHIRHCHHICHHCIRHHRCIICC()) {
            this.OOOIOROIHIOHRCORIROIIHRCRHIHCI.start();
         }

         if (this.OOOIOROIHIOHRCORIROIIHRCRHIHCI.RCCRRIHCCIOHICHCOCIICIRORORIHR()) {
            return Math.max(1.0F * this.OOOIOROIHIOHRCORIROIIHRCRHIHCI.RRCCOOCROOIICIIHROCRHCOHHCCOIR(), 0.15F);
         }

         if (this.RHOCIRICCCRIICROIHRCORIRIICORR() <= this.ROOIHIOHRHRRCHIRHOIORIRCCOCICI.getDurationMs()) {
            if (!this.ROOIHIOHRHRRCHIRHOIORIRCCOCICI.COIHRCRCHIRHCHHICHHCIRHHRCIICC()) {
               this.ROOIHIOHRHRRCHIRHOIORIRCCOCICI.start();
            }

            return 1.0F - 0.85F * this.ROOIHIOHRHRRCHIRHOIORIRCCOCICI.RRCCOOCROOIICIIHROCRHCOHHCCOIR();
         } else {
            return 1.0F;
         }
      }
   }
}
