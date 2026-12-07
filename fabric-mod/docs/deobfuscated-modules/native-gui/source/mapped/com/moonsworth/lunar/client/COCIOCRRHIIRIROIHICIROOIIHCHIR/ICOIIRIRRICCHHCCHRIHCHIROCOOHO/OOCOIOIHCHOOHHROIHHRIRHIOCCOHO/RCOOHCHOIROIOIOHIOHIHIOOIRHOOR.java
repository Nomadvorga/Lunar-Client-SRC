package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CORCRIRHROCICICHRHCIRCIHRHCIIO;
import com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.CRHICOOOCRHRIIHHOHHCRHICHIHROC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;
import lombok.Generated;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.base.NativeScreenAndDraw;
import recovered.nativegui.options.Option;
import recovered.nativegui.settings.ModuleSettingsPanel;
import recovered.nativegui.shell.ModBrowserScreen;
import recovered.nativegui.widgets.OptionRow;

public class RCOOHCHOIROIOIOHIOHIHIOOIRHOOR extends OptionRow<RRIIHIRHRCOROIRHHIRRIROHCOCRRH> {
   private HCHOIHIRCROIOHHRHIOIOIOORRRIRC RRRORCHRIICHHCICCICCOCRHCROOCO;

   public RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(RRIIHIRHRCOROIRHHIRRIROHCOCRRH var1, int var2, GuiComponent var3) {
      super(var1, var3);
      this.RRRORCHRIICHHCICCICCOCRHCROOCO = new HCHOIHIRCROIOHHRHIOIOIOORRRIRC(var3, var1.get());
      this.RRRORCHRIICHHCICCICCOCRHCROOCO.IIOCHICCOCIOOHOOIRIROHRHHIOIHH(var1::get);
      this.RRRORCHRIICHHCICCICCOCRHCROOCO.CORCRIRHROCICICHRHCIRCIHRHCIIO(var1::RROROORHOCIHOHRICIOICCHICCRORH);
      this.RRRORCHRIICHHCICCICCOCRHCROOCO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var1::HHICCIHIROOOHHCRRRHOCIRCHRCIHH);
      Consumer var4 = var1::OOCOICCCRHRHHORIIOOOHCHROROOCI;
      this.RRRORCHRIICHHCICCICCOCRHCROOCO.ORRHOCCIOCCOHRHRRCRHRCROROCIOI(var4.andThen(var1x -> {
         List var2x = var1x ? var1.OHOCHHIHIOHRRHCCIRRRCIRRHCHRRC : var1.HHIRIIHIHIOICCCOHHCIOHHCCCIOIH;
         var2x.forEach(var1xx -> var1xx.accept(var1.get()));
      }));
      this.RRRORCHRIICHHCICCICCOCRHCROOCO.RCHHCHIHOCHROCRROIHCHCCIHHHCCI().RCRCOHOIRHIIRIIIOOOHIIHOCIICRI(var2);
      this.RRRORCHRIICHHCICCICCOCRHCROOCO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(() -> true);
      this.RRRORCHRIICHHCICCICCOCRHCROOCO.ICIOHRROCIRCRRCRCOIRHHHOIIOOOH(var1.get());
      this.RRRORCHRIICHHCICCICCOCRHCROOCO
         .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(
            (var1x, var2x, var3x) -> {
               com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI var4x = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII()
                  .bridge$getCurrentScreen();
               if (var4x instanceof CORCRIRHROCICICHRHCIRCIHRHCIIO
                  && ((CORCRIRHROCICICHRHCIRCIHRHCIIO)var4x).HOCOICHCHHHCIOHCIIIOOCCRHOHCCO() instanceof ModBrowserScreen var6
                  && var6.HHOROCIIICIOICHICIRIRCORROIHIR().HHCHICIRCRIHCORHRIICIRROHIOCCO() instanceof ModuleSettingsPanel var7) {
                  com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.RHRIIIOICIOOICOHOIHHIIRORHORIR var12 = (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.RHRIIIOICIOOICOHOIHHIIRORHORIR)var7.ROHORRCRIRHCOHCRICHICRRIRHIROH()
                     .HRHHIHCRCCIORIOOIIHROOIIRHIOHH(CRHICOOOCRHRIIHHOHHCRHICHIHROC.ICIRCRIHROIOOORRIRRHOCRRICIICH);
                  if (var12 != null) {
                     for (Option var10 : var12.RRRIIIRIORHCIHRRORIRCOCHOCHRHC()) {
                        if (var10 instanceof RRIIHIRHRCOROIRHHIRRIROHCOCRRH var11 && !var10.getName().equals(var1.getName())) {
                           var11.OOCOICCCRHRHHORIIOOOHCHROROOCI(false);
                        }
                     }
                  }
               }

               return true;
            }
         );
      this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((var1x, var2x, var3x) -> this.RRRORCHRIICHHCICCICCOCRHCROOCO.dispatchSecondaryInput(var1x, var2x, var3x));
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((var2x, var3x, var4x) -> {
         if (this.RRRORCHRIICHHCICCICCOCRHCROOCO.containsPointer(var2x, var3x)) {
            this.RRRORCHRIICHHCICCICCOCRHCROOCO.dispatchPrimaryInput(var2x, var3x, var4x);
         } else if (var1.HHICCIHIROOOHHCRRRHOCIRCHRCIHH()) {
            var1.OOCOICCCRHRHHORIIOOOHCHROROOCI(false);
            var1.HHIRIIHIHIOICCCOHHCIOHHCCCIOIH.forEach(var1xx -> var1xx.accept(var1.get()));
         }

         return false;
      });
   }

   @Override
   public float getHeight() {
      return this.getOption().isHidden() ? 0.0F : 14.0F;
   }

   @Override
   public boolean usesHalfWidth() {
      return false;
   }

   @Override
   public void update() {
      this.RRRORCHRIICHHCICCICCOCRHCROOCO.update();
   }

   @Override
   public void renderComponent(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, float var2, float var3, boolean var4) {
      com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.IOIHIHIRIIRRRICHOOIHRRHRHIOOCH()
         .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var1, this.option.getName(), this.x, this.y + 1.5F, -4079426);
      this.RRRORCHRIICHHCICCICCOCRHCROOCO.setBounds(this.x + this.width - 90.0F, this.y + 2.0F, 90.0F, 12.0F);
      this.RRRORCHRIICHHCICCICCOCRHCROOCO.renderComponent(var1, var2, var3, var4);
   }

   @Override
   public void onTypedKey(char var1, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2) {
      if (this.RRRORCHRIICHHCICCICCOCRHCROOCO.isActive()) {
         Supplier var3 = this.RRRORCHRIICHHCICCICCOCRHCROOCO.HHICHHICCCIHRHHROCHCHORCICCIHI();
         Consumer var4 = this.RRRORCHRIICHHCICCICCOCRHCROOCO.ROOOCRICCCOCIIHCOCIIOORRRIIOHO();
         if (var2 != OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_BACK
            && var2 != OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_ESCAPE
            && var2 != OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_RETURN
            && var1 != 0
            && !NativeScreenAndDraw.isCtrlKeyDown()) {
            String var12 = (String)var3.get();
            var4.accept(var12.substring(this.RRRORCHRIICHHCICCICCOCRHCROOCO.RCHHCHIHOCHROCRROIHCHCCIHHHCCI().CRORICRRRHHHRROORCOOCOIOIIIIIO().length()));
            Character var13 = this.option.CIIIICHHIRHIROIHCIHHCOROOCIORI().apply(var1);
            var4.accept(var12);
            if (var13 != null) {
               this.RRRORCHRIICHHCICCICCOCRHCROOCO.onTypedKey(var13, var2);
            }
         } else {
            this.RRRORCHRIICHHCICCICCOCRHCROOCO.onTypedKey(var1, var2);
            String var5 = (String)var3.get();
            var4.accept("");
            StringBuilder var6 = new StringBuilder();

            for (char var10 : var5.toCharArray()) {
               Character var11 = this.option.CIIIICHHIRHIROIHCIHHCOROOCIORI().apply(var10);
               if (var11 != null) {
                  var6.append(var11);
               }
            }

            var4.accept(var6.toString());
         }
      }
   }

   @Override
   public boolean onMouseWheel(int var1) {
      return super.onMouseWheel(var1) || this.RRRORCHRIICHHCICCICCOCRHCROOCO.onMouseWheel(var1);
   }

   @Override
   public void close() {
   }

   @Generated
   public HCHOIHIRCROIOHHRHIOIOIOORRRIRC HOHOHOHHHCRHOCIRHICHCIHIRRCRIO() {
      return this.RRRORCHRIICHHCICCICCOCRHCROOCO;
   }
}
