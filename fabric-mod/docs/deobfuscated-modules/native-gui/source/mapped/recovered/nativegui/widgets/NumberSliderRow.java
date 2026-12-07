package recovered.nativegui.widgets;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HCHOIHIRCROIOHHRHIOIOIOORRRIRC;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RHRIIIOICIOOICOHOIHHIIRORHORIR;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;
import recovered.nativegui.base.EditingState;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.base.NativeScreenAndDraw;
import recovered.nativegui.options.NumberOption;

public class NumberSliderRow<T extends Number & Comparable<T>> extends OptionRow<NumberOption<T>> implements EditingState {
   protected final NumberSliderTrack<T> HOROCRIRHRHIHHICCCHRCRRCHHOROO;
   protected final HCHOIHIRCROIOHHRHIOIOIOORRRIRC IICHCIRIOHICHHCHHOOOOHCROCCRHH;
   @Nullable
   protected final RHRIIIOICIOOICOHOIHHIIRORHORIR HRCCIROORIOCOOIOOOCRIRHHCRRRIO;
   protected boolean HCRHIORICOHOIIIIHCIOHCRHCRRRCI = true;

   public NumberSliderRow(NumberOption<T> var1, GuiComponent var2) {
      this(var1, var2, true);
   }

   public NumberSliderRow(NumberOption<T> var1, GuiComponent var2, boolean var3) {
      super(var1, var2);
      this.HOROCRIRHRHIHHICCCHRCRRCHHOROO = new NumberSliderTrack<>(var1, this);
      this.HRCCIROORIOCOOIOOOCRIRHHCRRRIO = var3
         ? new RHRIIIOICIOOICOHOIHHIIRORHORIR(this, "resetToDefaults", NativeScreenAndDraw.OIOOROOOHOIHICCIRHROCOIHCCIRRR)
         : null;
      this.IICHCIRIOHICHHCHHOOOOHCROCCRHH = new HCHOIHIRCROIOHHRHIOIOIOORRRIRC(this, this.option.getValueAsString());
      this.IICHCIRIOHICHHCHHOOOOHCROCCRHH.IIOCHICCOCIOOHOOIRIROHRHHIOIHH(this.IICHCIRIOHICHHCHHOOOOHCROCCRHH::getText);
      this.IICHCIRIOHICHHCHHOOOOHCROCCRHH.CORCRIRHROCICICHRHCIRCIHRHCIIO(var1x -> {
         int var2x = var1x.indexOf(46);
         if (var2x >= 0) {
            int var3x = var1x.indexOf(46, var2x + 1);
            if (var3x >= 0) {
               return;
            }
         }

         var1x = (var1x.startsWith("-") ? "-" : "") + var1x.replaceAll("[^0-9.]", "");
         var1x = HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.HORROOCCIICCIRCIHICOROHOHIHICC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1x, 50.0);
         this.IICHCIRIOHICHHCHHOOOOHCROCCRHH.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(var1x, true);
         this.ICCRHHOROIIOOIIRHCOOIRICIRRHHI();
      });
      this.IICHCIRIOHICHHCHHOOOOHCROCCRHH.ORRHOCCIOCCOHRHRRCRHRCROROCIOI(var2x -> {
         if (!var2x) {
            try {
               var1.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(Double.parseDouble(this.IICHCIRIOHICHHCHHOOOOHCROCCRHH.getText()));
            } catch (NumberFormatException var4) {
            }
         }
      });
      if (this.HRCCIROORIOCOOIOOOCRIRHHCRRRIO != null) {
         this.HRCCIROORIOCOOIOOOCRIRHHCRRRIO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((var1x, var2x, var3x) -> {
            this.resetOptionAndRefresh();
            return true;
         });
      }

      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this::HIHIOORROORIICRIHCRIIHRRHIRHOR);
      this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
         (var1x, var2x, var3x) -> {
            if (this.HCRHIORICOHOIIIIHCIOHCRHCRRRCI
               && this.IICHCIRIOHICHHCHHOOOOHCROCCRHH.isActive()
               && !this.IICHCIRIOHICHHCHHOOOOHCROCCRHH.containsPointer(var1x, var2x)) {
               this.IICHCIRIOHICHHCHHOOOOHCROCCRHH.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(() -> false);
               this.IICHCIRIOHICHHCHHOOOOHCROCCRHH.HRRCRRHCRORCIOCCIICOOIOOIOOROR().accept(false);
            }

            return false;
         }
      );
   }

   protected boolean HIHIOORROORIICRIHCRIIHRRHIRHOR(float var1, float var2, int var3) {
      if (this.HOROCRIRHRHIHHICCCHRCRRCHHOROO.containsPointer(var1, var2)) {
         return this.HOROCRIRHRHIHHICCCHRCRRCHHOROO.dispatchPrimaryInput(var1, var2, var3);
      }

      if (this.HRCCIROORIOCOOIOOOCRIRHHCRRRIO != null && this.HRCCIROORIOCOOIOOOCRIRHHCRRRIO.containsPointer(var1, var2)) {
         return this.HRCCIROORIOCOOIOOOCRIRHHCRRRIO.dispatchPrimaryInput(var1, var2, var3);
      }

      if (this.HCRHIORICOHOIIIIHCIOHCRHCRRRCI && this.IICHCIRIOHICHHCHHOOOOHCROCCRHH.isActive()) {
         if (this.IICHCIRIOHICHHCHHOOOOHCROCCRHH.containsPointer(var1, var2)) {
            this.IICHCIRIOHICHHCHHOOOOHCROCCRHH.dispatchPrimaryInput(var1, var2, var3);
            return true;
         } else {
            this.IICHCIRIOHICHHCHHOOOOHCROCCRHH.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(() -> false);
            this.IICHCIRIOHICHHCHHOOOOHCROCCRHH.HRRCRRHCRORCIOCCIICOOIOOIOOROR().accept(false);
            return true;
         }
      } else if (this.HCRHIORICOHOIIIIHCIOHCRHCRRRCI
         && this.IICHCIRIOHICHHCHHOOOOHCROCCRHH.containsPointer(var1, var2)
         && !this.IICHCIRIOHICHHCHHOOOOHCROCCRHH.isActive()) {
         this.IICHCIRIOHICHHCHHOOOOHCROCCRHH.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(this.option.getValueAsString(), true);
         this.IICHCIRIOHICHHCHHOOOOHCROCCRHH.HRRCRRHCRORCIOCCIICOOIOOIOOROR().accept(true);
         this.IICHCIRIOHICHHCHHOOOOHCROCCRHH.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(() -> true);
         this.IICHCIRIOHICHHCHHOOOOHCROCCRHH.setActive(true);
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void layoutRow(float var1, float var2, float var3) {
      super.layoutRow(var1, var2, var3 + 8.0F);
      float var4 = HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.IOIHIHIRIIRRRICHOOIHRRHRHIOOCH().HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR(this.option.getName());
      float var5 = var3 - var3 / 3.0F;
      float var6 = var1 + var3 / 3.0F;
      if (var5 > var3 - (var4 + 15.0F)) {
         var5 = var3 - (var4 + 15.0F);
         var6 = var1 + var4 + 5.0F;
      }

      this.HOROCRIRHRHIHHICCCHRCRRCHHOROO.setBounds(var6, var2, var5 - (this.HRCCIROORIOCOOIOOOCRIRHHCRRRIO == null ? 0 : 10), this.height);
      if (this.HRCCIROORIOCOOIOOOCRIRHHCRRRIO != null) {
         this.HRCCIROORIOCOOIOOOCRIRHHCRRRIO.setBounds(var1 + var3 - 9.0F, var2 + 3.0F, 8.0F, 8.0F);
      }

      int var7 = Math.min((int)this.height, 12);
      this.IICHCIRIOHICHHCHHOOOOHCROCCRHH.setBounds(var6 - 20.0F, var2 + (this.height - var7) / 2.0F, 16.0F, var7);
      this.ICCRHHOROIIOOIIRHCOOIRICIRRHHI();
   }

   private void ICCRHHOROIIOOIIRHCOOIRICIRRHHI() {
      float var1 = HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.HORROOCCIICCIRCIHICOROHOHIHICC.HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR(this.IICHCIRIOHICHHCHHOOOOHCROCCRHH.getText())
         + 12.0F;
      if (var1 < 16.0F) {
         var1 = 16.0F;
      }

      if (var1 > 60.0F) {
         var1 = 60.0F;
      }

      this.IICHCIRIOHICHHCHHOOOOHCROCCRHH.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC(var1);
      this.IICHCIRIOHICHHCHHOOOOHCROCCRHH.setX(this.x + this.width / 3.0F - 4.0F - var1);
      this.IICHCIRIOHICHHCHHOOOOHCROCCRHH.RCHHCHIHOCHROCRROIHCHCCIHHHCCI().ICCOICHROCRHRICRIIHRRHRIOOOIRO(0);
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
      this.IICHCIRIOHICHHCHHOOOOHCROCCRHH.update();
      this.HOROCRIRHRHIHHICCCHRCRRCHHOROO.update();
      if (this.IICHCIRIOHICHHCHHOOOOHCROCCRHH.isActive() && !this.IICHCIRIOHICHHCHHOOOOHCROCCRHH.IRHOHHRCORRRHRRIHHRCHIORIOCCHI().getAsBoolean()) {
         OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOHOHORRHICIRHROHCORROIIOIRICO().CRHICOOOCRHRIIHHOHHCRHICHIHROC(false);
         this.IICHCIRIOHICHHCHHOOOOHCROCCRHH.setActive(false);
      }
   }

   @Override
   public void renderComponent(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, float var2, float var3, boolean var4) {
      HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.IOIHIHIRIIRRRICHOOIHRRHRHIOOCH()
         .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var1, this.option.getName(), this.x, this.y + 1.5F, -4079426);
      if (this.HCRHIORICOHOIIIIHCIOHCRHCRRRCI && this.IICHCIRIOHICHHCHHOOOOHCROCCRHH.isActive()) {
         this.IICHCIRIOHICHHCHHOOOOHCROCCRHH.renderComponent(var1, var2, var3, var4);
      } else {
         com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var5 = HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OCHHRRCRIHOHCHIRHHHRRRHOCRCIHC();
         String var6 = this.option.getValueAsString();
         float var7 = var5.HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR(var6);
         var5.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(
            var1, var6, this.x + this.width / 3.0F - 8.0F - var7, this.y + this.height / 2.0F - var5.getHeight() / 2 - 2.0F, -1879048193
         );
      }

      this.HOROCRIRHRHIHHICCCHRCRRCHHOROO.renderComponent(var1, var2, var3, var4);
      if (this.HRCCIROORIOCOOIOOOCRIRHHCRRRIO != null && !this.option.isDefault()) {
         this.HRCCIROORIOCOOIOOOCRIRHHCRRRIO.renderComponent(var1, var2, var3, var4);
      }
   }

   @Override
   public void onTypedKey(char var1, com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2) {
      this.IICHCIRIOHICHHCHHOOOOHCROCCRHH.onTypedKey(var1, var2);
   }

   @Override
   public boolean isEditing() {
      return this.IICHCIRIOHICHHCHHOOOOHCROCCRHH.isActive();
   }

   @Override
   public void close() {
   }

   @Generated
   public NumberSliderTrack<T> CROHRCICRICRIRIOICCOIOOIIICCOH() {
      return this.HOROCRIRHRHIHHICCCHRCRRCHHOROO;
   }

   @Generated
   public boolean RORCOHOHRORRCRCIOHIHHHOCCOCCIC() {
      return this.HCRHIORICOHOIIIIHCIOHCRHCRRRCI;
   }

   @Generated
   public void HOCHIIRIOIRORCHIRHCOORORCIOCHR(boolean var1) {
      this.HCRHIORICOHOIIIIHCIOHCRHCRRRCI = var1;
   }
}
