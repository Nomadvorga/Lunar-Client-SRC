package recovered.nativegui.widgets;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RHRIIIOICIOOICOHOIHHIIRORHORIR;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import recovered.nativegui.base.EditingState;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.base.NativeScreenAndDraw;
import recovered.nativegui.options.KeybindOption;

public class KeybindRow extends LabelledInputRow<KeybindOption> implements EditingState {
   private final RHRIIIOICIOOICOHOIHHIIRORHORIR OOHCRHHHOCHOCHRHCIROICCCOIHIRI;
   private boolean OORCIRHCIRRROICCRIHCOCCHHIIICI;

   public KeybindRow(KeybindOption var1, GuiComponent var2) {
      super(var1, var2);
      this.OHRCOIRROHCOCCCROOCIIOHHCOCOHC = new CRRRHIIOROHIIOHRHHHRHOHIHCROHC(this, this.getName());
      this.OHRCOIRROHCOCCCROOCIIOHHCOCOHC.HHRORCOIORCORROCIRORIIOROOCOHC(() -> !this.OORCIRHCIRRROICCRIHCOCCHHIIICI && !var1.isUnique() ? -2538942 : -4275267);
      this.OOHCRHHHOCHOCHRHCIROICCCOIHIRI = new RHRIIIOICIOOICOHOIHHIIRORHORIR(this, "resetToDefaults", NativeScreenAndDraw.OIOOROOOHOIHICCIRHROCOIHCCIRRR);
      this.OOHCRHHHOCHOCHRHCIROICCCOIHIRI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((var1x, var2x, var3) -> {
         this.OORCIRHCIRRROICCRIHCOCCHHIIICI = false;
         this.OHRCOIRROHCOCCCROOCIIOHHCOCOHC.setActive(false);
         this.resetOptionAndRefresh();
         this.OHRCOIRROHCOCCCROOCIIOHHCOCOHC.setText(this.getName());
         return true;
      });
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((var2x, var3, var4) -> {
         if ((var4 == 4 || var4 == 5 || var4 == 3 || var4 == 2) && this.OORCIRHCIRRROICCRIHCOCCHHIIICI) {
            this.OORCIRHCIRRROICCRIHCOCCHHIIICI = false;
            this.OHRCOIRROHCOCCCROOCIIOHHCOCOHC.setActive(false);
            var1.RROROORHOCIHOHRICIOICCHICCRORH(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.valueOf("KEY_MOUSE" + (var4 + 1)).name());
            this.OHRCOIRROHCOCCCROOCIIOHHCOCOHC.setText(var1.get());
            return true;
         }

         if (this.OOHCRHHHOCHOCHRHCIROICCCOIHIRI.containsPointer(var2x, var3)) {
            return this.OOHCRHHHOCHOCHRHCIROICCCOIHIRI.dispatchPrimaryInput(var2x, var3, var4);
         }

         if (!this.OHRCOIRROHCOCCCROOCIIOHHCOCOHC.containsPointer(var2x, var3)) {
            return false;
         }

         if (var4 == 1 && !this.OORCIRHCIRRROICCRIHCOCCHHIIICI) {
            var1.RROROORHOCIHOHRICIOICCHICCRORH(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_NONE.name());
            this.OHRCOIRROHCOCCCROOCIIOHHCOCOHC.setText(this.getName());
         } else {
            this.OORCIRHCIRRROICCRIHCOCCHHIIICI = !this.OORCIRHCIRRROICCRIHCOCCHHIIICI;
            if (this.OORCIRHCIRRROICCRIHCOCCHHIIICI) {
               this.OHRCOIRROHCOCCCROOCIIOHHCOCOHC.setText("?");
            } else {
               this.OHRCOIRROHCOCCCROOCIIOHHCOCOHC.setText(this.getName());
            }
         }

         return true;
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
      this.OHRCOIRROHCOCCCROOCIIOHHCOCOHC.update();
   }

   @Override
   public void layoutRow(float var1, float var2, float var3) {
      super.setBounds(var1, var2, var3, this.getHeight());
      this.OHRCOIRROHCOCCCROOCIIOHHCOCOHC.setBounds(var1 + var3 - 82.0F, var2 + 2.0F, 70.0F, 12.0F);
      this.OOHCRHHHOCHOCHRHCIROICCCOIHIRI.setBounds(var1 + var3 - 9.0F, var2 + 3.0F, 8.0F, 8.0F);
   }

   @Override
   public void renderComponent(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, float var2, float var3, boolean var4) {
      HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.IOIHIHIRIIRRRICHOOIHRRHRHIOOCH()
         .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var1, this.option.getName(), this.x, this.y + 1.5F, -4079426);
      this.OHRCOIRROHCOCCCROOCIIOHHCOCOHC.renderComponent(var1, var2, var3, var4);
      if (!this.option.isDefault()) {
         this.OOHCRHHHOCHOCHRHCIROICCCOIHIRI.renderComponent(var1, var2, var3, var4);
      }
   }

   @Override
   public void onTypedKey(char var1, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2) {
      if (this.OORCIRHCIRRROICCRIHCOCCHHIIICI) {
         if (var2 == OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_ESCAPE) {
            this.option.RROROORHOCIHOHRICIOICCHICCRORH(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_NONE.name());
            this.OHRCOIRROHCOCCCROOCIIOHHCOCOHC.setText(this.getName());
            this.OORCIRHCIRRROICCRIHCOCCHHIIICI = false;
            return;
         }

         this.OORCIRHCIRRROICCRIHCOCCHHIIICI = false;
         this.option.RROROORHOCIHOHRICIOICCHICCRORH(var2.name());
         this.OHRCOIRROHCOCCCROOCIIOHHCOCOHC.setText(this.getName());
      }
   }

   @Override
   public void close() {
   }

   private String getName() {
      return OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.valueOf(this.option.get()).getName();
   }

   @Override
   public boolean containsTooltipPointer(float var1, float var2) {
      return super.containsTooltipPointer(var1, var2)
         && !this.OHRCOIRROHCOCCCROOCIIOHHCOCOHC.containsPointer(var1, var2)
         && !this.OOHCRHHHOCHOCHRHCIROICCCOIHIRI.containsPointer(var1, var2);
   }

   @Override
   public boolean isEditing() {
      return this.OORCIRHCIRRROICCRIHCOCCHHIIICI;
   }

   @Override
   public boolean containsPointer(float var1, float var2) {
      return super.containsPointer(var1, var2) || this.isEditing();
   }
}
