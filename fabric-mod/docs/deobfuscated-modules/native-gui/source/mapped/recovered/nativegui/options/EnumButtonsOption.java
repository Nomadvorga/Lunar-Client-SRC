package recovered.nativegui.options;

import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH;
import java.util.function.BooleanSupplier;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.widgets.EnumButtonsRow;
import recovered.nativegui.widgets.OptionRow;

public class EnumButtonsOption<T extends Enum<T> & COCIOCRRHIIRIROIHICIROOIIHCHIR> extends EnumOption<T> {
   public EnumButtonsOption(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var1,
      T var2
   ) {
      super(var1, (T)var2);
   }

   public EnumButtonsOption(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var1,
      T var2,
      BooleanSupplier var3
   ) {
      super(var1, (T)var2, var3);
   }

   @Override
   public OptionRow<?> createRow(GuiComponent var1) {
      return new EnumButtonsRow<>(this, var1);
   }
}
