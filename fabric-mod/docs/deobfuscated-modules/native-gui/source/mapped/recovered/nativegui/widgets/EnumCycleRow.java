package recovered.nativegui.widgets;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COCICIOHOOIIHHHIRCHORHIIHOHRIR;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RHRIIIOICIOOICOHOIHHIIRORHORIR;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.base.NativeScreenAndDraw;
import recovered.nativegui.options.EnumOption;

public class EnumCycleRow<T extends Enum<T> & COCIOCRRHIIRIROIHICIROOIIHCHIR> extends OptionRow<EnumOption<T>> {
   private final COCICIOHOOIIHHHIRCHORHIIHOHRIR CRCHOCOIICIIOCOHHRHIHCHRIHHOIC = new COCICIOHOOIIHHHIRCHORHIIHOHRIR(
      this, HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "icons/settings/arrow-left-18x18.png"), 4.5F
   );
   private final COCICIOHOOIIHHHIRCHORHIIHOHRIR CROHIOIHRRCRIRCRRHIHOHOCIRCORI = new COCICIOHOOIIHHHIRCHORHIIHOHRIR(
      this, HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "icons/settings/arrow-right-18x18.png"), 4.5F
   );
   private final RHRIIIOICIOOICOHOIHHIIRORHORIR ORRIOICCOOIHIRHIRHORRCOHRROCRO = new RHRIIIOICIOOICOHOIHHIIRORHORIR(
      this, "resetToDefaults", NativeScreenAndDraw.OIOOROOOHOIHICCIRHROCOIHCCIRRR
   );

   public EnumCycleRow(EnumOption<T> var1, GuiComponent var2, Enum<T>[] var3) {
      super(var1, var2);
      int var4 = var3.length;
      this.CRCHOCOIICIIOCOHHRHIHCHRIHHOIC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((var3x, var4x, var5) -> {
         int var6 = ((Enum)var1.get()).ordinal();
         if (var6 - 1 < 0) {
            var1.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR((T)var3[var4 - 1]);
         } else {
            var1.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR((T)var3[var6 - 1]);
         }

         return true;
      });
      this.CROHIOIHRRCRIRCRRHIHOHOCIRCORI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((var3x, var4x, var5) -> {
         int var6 = ((Enum)var1.get()).ordinal();
         if (var6 + 1 >= var4) {
            var1.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR((T)var3[0]);
         } else {
            var1.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR((T)var3[var6 + 1]);
         }

         return true;
      });
      this.ORRIOICCOOIHIRHIRHORRCOHRROCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((var1x, var2x, var3x) -> {
         this.resetOptionAndRefresh();
         return true;
      });
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         (var1x, var2x, var3x) -> {
            if (this.CRCHOCOIICIIOCOHHRHIHCHRIHHOIC.containsPointer(var1x, var2x)) {
               return this.CRCHOCOIICIIOCOHHRHIHCHRIHHOIC.dispatchPrimaryInput(var1x, var2x, var3x);
            } else if (this.CROHIOIHRRCRIRCRRHIHOHOCIRCORI.containsPointer(var1x, var2x)) {
               return this.CROHIOIHRRCRIRCRRHIHOHOCIRCORI.dispatchPrimaryInput(var1x, var2x, var3x);
            } else {
               return this.ORRIOICCOOIHIRHIRHORRCOHRROCRO.containsPointer(var1x, var2x)
                  ? this.ORRIOICCOOIHIRHIRHORRCOHRROCRO.dispatchPrimaryInput(var1x, var2x, var3x)
                  : false;
            }
         }
      );
   }

   @Override
   public void layoutRow(float var1, float var2, float var3) {
      super.setBounds(var1, var2, var3, this.getHeight());
      this.CRCHOCOIICIIOCOHHRHIHCHRIHHOIC.CICIOCIOOCROCIORCRHOHHRRIOOHHI(var1 + var3 - 115.0F, var2);
      this.CROHIOIHRRCRIRCRRHIHOHOCIRCORI.CICIOCIOOCROCIORCRHOHHRRIOOHHI(var1 + var3 - 30.0F, var2);
      this.ORRIOICCOOIHIRHIRHORRCOHRROCRO.setBounds(var1 + var3 - 9.0F, var2 + 3.0F, 8.0F, 8.0F);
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
      HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.IOIHIHIRIIRRRICHOOIHRRHRHIOOCH()
         .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var1, this.option.getName(), this.x, this.y + 1.5F, -4079426);
      this.CRCHOCOIICIIOCOHHRHIHCHRIHHOIC.renderComponent(var1, var2, var3, var4);
      this.CROHIOIHRRCRIRCRRHIHOHOCIRCORI.renderComponent(var1, var2, var3, var4);
      if (!this.option.isDefault()) {
         this.ORRIOICCOOIHIRHIRHORRCOHRROCRO.renderComponent(var1, var2, var3, var4);
      }

      HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCIICRCIIOOHOCOROCCIIOHIRHIIR()
         .HRIIORRRCCIIHRRIOHOHHIHROCIOHI(var1, this.option.get().toString(), this.x + this.width - 64.0F, this.y + 2.5F, -1346256706);
   }

   @Override
   public void onTypedKey(char var1, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2) {
   }

   @Override
   public void close() {
   }

   @Override
   public boolean containsTooltipPointer(float var1, float var2) {
      return this.containsPointer(var1, var2) && var1 < this.CRCHOCOIICIIOCOHHRHIHCHRIHHOIC.getX() - 5.0F;
   }
}
