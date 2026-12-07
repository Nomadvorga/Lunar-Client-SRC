package recovered.nativegui.widgets;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COOCOOOHIOOOOCHRIRIRORHOHIOCHR;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.options.OptionGroup;

public class OptionGroupRow extends ExpandableOptionRow<OptionGroup> implements COOCOOOHIOOOOCHRIRIRORHOHIOCHR {
   public OptionGroupRow(OptionGroup var1, GuiComponent var2) {
      super(var1, var2);
   }

   @Override
   protected float HOCIRCCHIOCIROHHHHCCOHCOIIICRO() {
      return 8.0F;
   }

   @Override
   protected boolean ORRHOCCIOCCOHRHRRCRHRCROROCIOI(float var1, float var2) {
      return false;
   }

   @Override
   protected float HHCHRIOOHOHHROIIROHIRRRCRRCOHO() {
      return -4.0F;
   }

   @Override
   protected float IHOCHOCRIRORIRIORRCIOOHHOHCHRC() {
      return 3.0F;
   }

   @Override
   public void layoutRow(float var1, float var2, float var3) {
      var1 += 14.0F;
      super.layoutRow(var1, var2, var3);
   }

   @Override
   public float getHeight() {
      return this.getOption().isHidden() ? 0.0F : this.height + 3.0F;
   }

   @Override
   public boolean usesHalfWidth() {
      return false;
   }

   @Override
   public void renderComponent(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, float var2, float var3, boolean var4) {
      HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OIOCIIHCCRCCOIHICOORHCHCRCIRHR()
         .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var1, this.option.get().toUpperCase(), this.x - 6.0F, this.y + 3.0F, 1356059603);
      this.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(var1, var2, var3);
      super.renderComponent(var1, var2, var3, var4);
   }
}
