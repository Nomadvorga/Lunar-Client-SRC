package recovered.nativegui.widgets;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.options.OptionGroup;

public class OptionGroupHeadingRow extends OptionRow<OptionGroup> {
   public OptionGroupHeadingRow(OptionGroup var1, GuiComponent var2) {
      super(var1, var2);
   }

   @Override
   public float getHeight() {
      return this.getOption().isHidden() ? 0.0F : 12.0F;
   }

   @Override
   public boolean usesHalfWidth() {
      return this.getOption().HIHCORCRIIROIHORHRCHCOHHRHIOHC();
   }

   @Override
   public void update() {
   }

   @Override
   public void renderComponent(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, float var2, float var3, boolean var4) {
      HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OIOCIIHCCRCCOIHICOORHCHCRCIRHR()
         .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(
            var1,
            this.option.get().toUpperCase(),
            this.x + (this.option.IICIROOCHORIOIIHHHOOCCCCCICCHH() ? 0.0F : 8.0F),
            this.y + 3.0F,
            this.getOption().getColor()
         );
   }

   @Override
   public void onTypedKey(char var1, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2) {
   }

   @Override
   public void close() {
   }
}
