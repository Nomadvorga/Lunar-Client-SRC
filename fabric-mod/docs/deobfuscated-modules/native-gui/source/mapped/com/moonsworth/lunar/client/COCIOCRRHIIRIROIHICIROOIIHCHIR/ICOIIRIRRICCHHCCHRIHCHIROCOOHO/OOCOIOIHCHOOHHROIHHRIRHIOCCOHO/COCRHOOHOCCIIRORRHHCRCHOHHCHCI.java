package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.options.EnumOption;
import recovered.nativegui.widgets.OptionRow;

public class COCRHOOHOCCIIRORRHHCRCHOHHCHCI<T extends Enum<T> & COCIOCRRHIIRIROIHICIROOIIHCHIR> extends OptionRow<EnumOption<T>> {
   private final COCICIOHOOIIHHHIRCHORHIIHOHRIR RCRHHRIOHRCRIOOCHOIHHCRROOIIHC = new COCICIOHOOIIHHHIRCHORHIIHOHRIR(
      this, HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "icons/settings/arrow-left-18x18.png"), 4.5F
   );
   private final COCICIOHOOIIHHHIRCHORHIIHOHRIR OCCCIHHORHOOROCCIORORICRRORORR = new COCICIOHOOIIHHHIRCHORHIIHOHRIR(
      this, HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "icons/settings/arrow-right-18x18.png"), 4.5F
   );

   public COCRHOOHOCCIIRORRHHCRCHOHHCHCI(EnumOption<T> var1, GuiComponent var2) {
      super(var1, var2);
      Class var3 = ((Enum)var1.get()).getClass();
      Enum[] var4 = (Enum[])var3.getEnumConstants();
      int var5 = var4.length;
      this.RCRHHRIOHRCRIOOCHOIHHCRROOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((var3x, var4x, var5x) -> {
         int var6 = ((Enum)var1.get()).ordinal();
         if (var6 - 1 < 0) {
            var1.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR((T)var4[var5 - 1]);
         } else {
            var1.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR((T)var4[var6 - 1]);
         }

         return true;
      });
      this.OCCCIHHORHOOROCCIORORICRRORORR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((var3x, var4x, var5x) -> {
         int var6 = ((Enum)var1.get()).ordinal();
         if (var6 + 1 >= var5) {
            var1.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR((T)var4[0]);
         } else {
            var1.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR((T)var4[var6 + 1]);
         }

         return true;
      });
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         (var1x, var2x, var3x) -> {
            if (this.RCRHHRIOHRCRIOOCHOIHHCRROOIIHC.containsPointer(var1x, var2x)) {
               return this.RCRHHRIOHRCRIOOCHOIHHCRROOIIHC.dispatchPrimaryInput(var1x, var2x, var3x);
            } else {
               return this.OCCCIHHORHOOROCCIORORICRRORORR.containsPointer(var1x, var2x)
                  ? this.OCCCIHHORHOOROCCIORORICRRORORR.dispatchPrimaryInput(var1x, var2x, var3x)
                  : false;
            }
         }
      );
   }

   @Override
   public void layoutRow(float var1, float var2, float var3) {
      super.setBounds(var1, var2, var3, this.getHeight());
      this.RCRHHRIOHRCRIOOCHOIHHCRROOIIHC.CICIOCIOOCROCIORCRHOHHRRIOOHHI(var1 + var3 - 60.0F, var2);
      this.OCCCIHHORHOOROCCIORORICRRORORR.CICIOCIOOCROCIORCRHOHHRRIOOHHI(var1 + var3 - 22.0F, var2);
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
   }

   @Override
   public void renderComponent(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, float var2, float var3, boolean var4) {
      com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CIHIHHOHCROCOOICIOIHRHIOIHRCHH()
         .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var1, this.option.getName(), this.x, this.y + 1.5F, -4079426);
      this.RCRHHRIOHRCRIOOCHOIHHCRROOIIHC.renderComponent(var1, var2, var3, var4);
      this.OCCCIHHORHOOROCCIORORICRRORORR.renderComponent(var1, var2, var3, var4);
      com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCIICRCIIOOHOCOROCCIIOHIRHIIR()
         .HRIIORRRCCIIHRRIOHOHHIHROCIOHI(var1, this.option.get().toString(), this.x + this.width - 34.0F, this.y + 2.5F, -1346256706);
   }

   @Override
   public void onTypedKey(char var1, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2) {
   }

   @Override
   public void close() {
   }
}
