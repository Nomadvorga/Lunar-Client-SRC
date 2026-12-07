package recovered.nativegui.widgets;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COCICIOHOOIIHHHIRCHORHIIHOHRIR;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import java.util.List;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.options.SuppliedStringOption;

public class SuppliedStringCycleRow extends OptionRow<SuppliedStringOption> {
   private final COCICIOHOOIIHHHIRCHORHIIHOHRIR OOOCHRRCHHCRRIHCCOHCRIIROCHOIO = new COCICIOHOOIIHHHIRCHORHIIHOHRIR(
      this, HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "icons/settings/arrow-left-18x18.png"), 4.5F
   );
   private final COCICIOHOOIIHHHIRCHORHIIHOHRIR RICOROICCCOORCOICRCICIHHHRHOCI = new COCICIOHOOIIHHHIRCHORHIIHOHRIR(
      this, HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "icons/settings/arrow-right-18x18.png"), 4.5F
   );

   public SuppliedStringCycleRow(SuppliedStringOption var1, GuiComponent var2) {
      super(var1, var2);
      this.OOOCHRRCHHCRRIHCCOHCRIIROCHOIO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((var1x, var2x, var3) -> {
         List var4;
         try {
            var4 = var1.IHRRICHHHICOOCIOHICRROOHIROHIR().call();
         } catch (Exception var6) {
            throw new RuntimeException(var6);
         }

         if (var4.isEmpty()) {
            return true;
         }

         int var5 = Math.max(0, var4.indexOf(var1.get()));
         if (var5 - 1 < 0) {
            var1.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR((String)var4.get(var4.size() - 1));
         } else {
            var1.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR((String)var4.get(var5 - 1));
         }

         return true;
      });
      this.RICOROICCCOORCOICRCICIHHHRHOCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((var1x, var2x, var3) -> {
         List var4;
         try {
            var4 = var1.IHRRICHHHICOOCIOHICRROOHIROHIR().call();
         } catch (Exception var6) {
            throw new RuntimeException(var6);
         }

         if (var4.isEmpty()) {
            return true;
         }

         int var5 = Math.max(0, var4.indexOf(var1.get()));
         if (var5 + 1 >= var4.size()) {
            var1.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR((String)var4.get(0));
         } else {
            var1.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR((String)var4.get(var5 + 1));
         }

         return true;
      });
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         (var1x, var2x, var3) -> {
            if (this.OOOCHRRCHHCRRIHCCOHCRIIROCHOIO.containsPointer(var1x, var2x)) {
               return this.OOOCHRRCHHCRRIHCCOHCRIIROCHOIO.dispatchPrimaryInput(var1x, var2x, var3);
            } else {
               return this.RICOROICCCOORCOICRCICIHHHRHOCI.containsPointer(var1x, var2x)
                  ? this.RICOROICCCOORCOICRCICIHHHRHOCI.dispatchPrimaryInput(var1x, var2x, var3)
                  : false;
            }
         }
      );
   }

   @Override
   public void layoutRow(float var1, float var2, float var3) {
      super.setBounds(var1, var2, var3, this.getHeight());
      this.OOOCHRRCHHCRRIHCCOHCRIIROCHOIO.CICIOCIOOCROCIORCRHOHHRRIOOHHI(var1 + var3 - 155.0F, var2);
      this.RICOROICCCOORCOICRCICIHHHRHOCI.CICIOCIOOCROCIORCRHOHHRRIOOHHI(var1 + var3 - 30.0F, var2);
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
      this.OOOCHRRCHHCRRIHCCOHCRIIROCHOIO.renderComponent(var1, var2, var3, var4);
      this.RICOROICCCOORCOICRCICIHHHRHOCI.renderComponent(var1, var2, var3, var4);
      String var5 = this.option.CRCOROOOROOHHHCOCCORICIRHIOOOI() != null
         ? this.option.CRCOROOOROOHHHCOCCORICIRHIOOOI().apply(this.option.get())
         : this.option.get();
      if (HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCIICRCIIOOHOCOROCCIIOHIRHIIR().HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR(var5) > 110.0F) {
         var5 = HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCIICRCIIOOHOCOROCCIIOHIRHIIR()
               .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
                  var5, 110.0F - HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCIICRCIIOOHOCOROCCIIOHIRHIIR().HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR("...")
               )
            + "...";
      }

      HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCIICRCIIOOHOCOROCCIIOHIRHIIR()
         .HRIIORRRCCIIHRRIOHOHHIHROCIOHI(var1, var5, this.x + this.width - 84.0F, this.y + 2.5F, -1346256706);
   }

   @Override
   public void onTypedKey(char var1, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2) {
   }

   @Override
   public void close() {
   }

   @Override
   public boolean containsTooltipPointer(float var1, float var2) {
      return this.containsPointer(var1, var2) && var1 < this.OOOCHRRCHHCRRIHCCOHCRIIROCHOIO.getX() - 5.0F;
   }
}
