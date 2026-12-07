package recovered.nativegui.widgets;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COCICIOHOOIIHHHIRCHORHIIHOHRIR;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RHRIIIOICIOOICOHOIHHIIRORHORIR;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import java.util.List;
import java.util.function.Function;
import org.jetbrains.annotations.Nullable;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.base.NativeScreenAndDraw;
import recovered.nativegui.options.CyclicListOption;

public class CyclicListRow<T> extends OptionRow<CyclicListOption<T>> {
   private final COCICIOHOOIIHHHIRCHORHIIHOHRIR OHRICRROCIICHCRHIRORHCOHHCROOC;
   private final COCICIOHOOIIHHHIRCHORHIIHOHRIR OOHRRCHHHCCCHRORCHRRCIOCOIOHCR;
   private final RHRIIIOICIOOICOHOIHHIIRORHORIR ICOCIHHIHOICIHRRIOHCOIHCHHIOOH;
   private final Function<T, String> OCCHIIIRCOIHHICRHCHRRCOHCOIOHR;

   public CyclicListRow(CyclicListOption<T> var1, GuiComponent var2, @Nullable Function<T, String> var3) {
      super(var1, var2);
      this.OCCHIIIRCOIHHICRHCHRRCOHCOIOHR = var3;
      this.OHRICRROCIICHCRHIRORHCOHHCROOC = new COCICIOHOOIIHHHIRCHORHIIHOHRIR(
         this, HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "icons/settings/arrow-left-18x18.png"), 4.5F
      );
      this.OOHRRCHHHCCCHRORCHRRCIOCOIOHCR = new COCICIOHOOIIHHHIRCHORHIIHOHRIR(
         this, HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "icons/settings/arrow-right-18x18.png"), 4.5F
      );
      this.ICOCIHHIHOICIHRRIOHCOIHCHHIOOH = new RHRIIIOICIOOICOHOIHHIIRORHORIR(this, "resetToDefaults", NativeScreenAndDraw.OIOOROOOHOIHICCIRHROCOIHCCIRRR);
      this.OHRICRROCIICHCRHIRORHCOHHCROOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((var1x, var2x, var3x) -> {
         List var4 = var1.ICHCCIHRRRICCCRIHCHIIRICHCIOOI();
         if (var4.isEmpty()) {
            return true;
         }

         int var5 = var1.ICHCCIHRRRICCCRIHCHIIRICHCIOOI().indexOf(var1.get());
         if (var5 - 1 < 0) {
            var1.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(var1.ICHCCIHRRRICCCRIHCHIIRICHCIOOI().get(var4.size() - 1));
         } else {
            var1.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(var1.ICHCCIHRRRICCCRIHCHIIRICHCIOOI().get(var5 - 1));
         }

         return true;
      });
      this.OOHRRCHHHCCCHRORCHRRCIOCOIOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((var1x, var2x, var3x) -> {
         List var4 = var1.ICHCCIHRRRICCCRIHCHIIRICHCIOOI();
         if (var4.isEmpty()) {
            return true;
         }

         int var5 = var1.ICHCCIHRRRICCCRIHCHIIRICHCIOOI().indexOf(var1.get());
         if (var5 + 1 > var4.size() - 1) {
            var1.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(var1.ICHCCIHRRRICCCRIHCHIIRICHCIOOI().get(0));
         } else {
            var1.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(var1.ICHCCIHRRRICCCRIHCHIIRICHCIOOI().get(var5 + 1));
         }

         return true;
      });
      this.ICOCIHHIHOICIHRRIOHCOIHCHHIOOH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((var1x, var2x, var3x) -> {
         this.resetOptionAndRefresh();
         return true;
      });
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         (var1x, var2x, var3x) -> {
            if (this.OHRICRROCIICHCRHIRORHCOHHCROOC.containsPointer(var1x, var2x)) {
               return this.OHRICRROCIICHCRHIRORHCOHHCROOC.dispatchPrimaryInput(var1x, var2x, var3x);
            } else if (this.OOHRRCHHHCCCHRORCHRRCIOCOIOHCR.containsPointer(var1x, var2x)) {
               return this.OOHRRCHHHCCCHRORCHRRCIOCOIOHCR.dispatchPrimaryInput(var1x, var2x, var3x);
            } else {
               return this.ICOCIHHIHOICIHRRIOHCOIHCHHIOOH.containsPointer(var1x, var2x)
                  ? this.ICOCIHHIHOICIHRRIOHCOIHCHHIOOH.dispatchPrimaryInput(var1x, var2x, var3x)
                  : false;
            }
         }
      );
   }

   @Override
   public void layoutRow(float var1, float var2, float var3) {
      super.setBounds(var1, var2, var3, this.getHeight());
      this.OHRICRROCIICHCRHIRORHCOHHCROOC.CICIOCIOOCROCIORCRHOHHRRIOOHHI(var1 + var3 - 115.0F, var2);
      this.OOHRRCHHHCCCHRORCHRRCIOCOIOHCR.CICIOCIOOCROCIORCRHOHHRRIOOHHI(var1 + var3 - 30.0F, var2);
      this.ICOCIHHIHOICIHRRIOHCOIHCHHIOOH.setBounds(var1 + var3 - 9.0F, var2 + 3.0F, 8.0F, 8.0F);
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
      this.OHRICRROCIICHCRHIRORHCOHHCROOC.renderComponent(var1, var2, var3, var4);
      this.OOHRRCHHHCCCHRORCHRRCIOCOIOHCR.renderComponent(var1, var2, var3, var4);
      if (!this.option.isDefault()) {
         this.ICOCIHHIHOICIHRRIOHCOIHCHHIOOH.renderComponent(var1, var2, var3, var4);
      }

      String var5 = this.OCCHIIIRCOIHHICRHCHRRCOHCOIOHR == null ? this.option.get().toString() : this.OCCHIIIRCOIHHICRHCHRRCOHCOIOHR.apply(this.option.get());
      HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCIICRCIIOOHOCOROCCIIOHIRHIIR()
         .HRIIORRRCCIIHRRIOHOHHIHROCIOHI(var1, var5, this.x + this.width - 64.0F, this.y + 2.5F, -1346256706);
   }

   @Override
   public void onTypedKey(char var1, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2) {
   }

   @Override
   public void close() {
   }

   @Override
   public boolean containsTooltipPointer(float var1, float var2) {
      return this.containsPointer(var1, var2) && var1 < this.OHRICRROCIICHCRHIRORHCOHHCROOC.getX() - 5.0F;
   }
}
