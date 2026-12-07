package recovered.nativegui.widgets;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RHRIIIOICIOOICOHOIHHIIRORHORIR;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import lombok.Generated;
import recovered.nativegui.base.EditingState;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.base.NativeScreenAndDraw;
import recovered.nativegui.options.ModifiedKeybindOption;

public class ModifiedKeybindRow extends LabelledInputRow<ModifiedKeybindOption> implements EditingState {
   private final RHRIIIOICIOOICOHOIHHIIRORHORIR OOIRRHOOIHHRIRHHIIHRRRHOOROHIC;
   private boolean OORCIRHCIRRROICCRIHCOCCHHIIICI;
   private OOCOIOIHCHOOHHROIHHRIRHIOCCOHO IRIOCIRIRCRCRRRCICRHCRORHROHOI = null;
   private String name;

   public ModifiedKeybindRow(ModifiedKeybindOption var1, GuiComponent var2) {
      super(var1, var2);
      this.name = var1.getName();
      this.OHRCOIRROHCOCCCROOCIIOHHCOCOHC = new CRRRHIIOROHIIOHRHHHRHOHIHCROHC(this, var1.OHHCOCORRICRIIIOORORIOOCOHIHCO());
      this.OHRCOIRROHCOCCCROOCIIOHHCOCOHC.HHRORCOIORCORROCIRORIIOROOCOHC(() -> !this.OORCIRHCIRRROICCRIHCOCCHHIIICI && !var1.isUnique() ? -2538942 : -4275267);
      this.OOIRRHOOIHHRIRHHIIHRRRHOOROHIC = new RHRIIIOICIOOICOHOIHHIIRORHORIR(this, "resetToDefaults", NativeScreenAndDraw.OIOOROOOHOIHICCIRHROCOIHCCIRRR);
      this.OOIRRHOOIHHRIRHHIIHRRRHOOROHIC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((var2x, var3, var4) -> {
         this.OORCIRHCIRRROICCRIHCOCCHHIIICI = false;
         this.OHRCOIRROHCOCCCROOCIIOHHCOCOHC.setActive(false);
         this.resetOptionAndRefresh();
         this.OHRCOIRROHCOCCCROOCIIOHHCOCOHC.setText(var1.OHHCOCORRICRIIIOORORIOOCOHIHCO());
         return true;
      });
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((var2x, var3, var4) -> {
         if ((var4 == 4 || var4 == 5 || var4 == 3 || var4 == 2) && this.OORCIRHCIRRROICCRIHCOCCHHIIICI) {
            this.OORCIRHCIRRROICCRIHCOCCHHIIICI = false;
            this.OHRCOIRROHCOCCCROOCIIOHHCOCOHC.setActive(false);
            var1.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.valueOf("KEY_MOUSE" + (var4 + 1)), false, false, false);
            this.OHRCOIRROHCOCCCROOCIIOHHCOCOHC.setText(var1.get().ORHHCRHCCHCRRCCCOHHHRCRHHOCRCR().getName());
            return true;
         }

         if (this.OOIRRHOOIHHRIRHHIIHRRRHOOROHIC.containsPointer(var2x, var3)) {
            return this.OOIRRHOOIHHRIRHHIIHRRRHOOROHIC.dispatchPrimaryInput(var2x, var3, var4);
         }

         if (!this.OHRCOIRROHCOCCCROOCIIOHHCOCOHC.containsPointer(var2x, var3)) {
            return false;
         }

         if (var4 == 1 && !this.OORCIRHCIRRROICCRIHCOCCHHIIICI) {
            var1.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_NONE, false, false, false);
            this.OHRCOIRROHCOCCCROOCIIOHHCOCOHC.setText(var1.get().ORHHCRHCCHCRRCCCOHHHRCRHHOCRCR().getName());
         } else {
            this.OORCIRHCIRRROICCRIHCOCCHHIIICI = !this.OORCIRHCIRRROICCRIHCOCCHHIIICI;
            if (this.OORCIRHCIRRROICCRIHCOCCHHIIICI) {
               this.OHRCOIRROHCOCCCROOCIIOHHCOCOHC.setText("?");
            } else {
               this.OHRCOIRROHCOCCCROOCIIOHHCOCOHC.setText(var1.OHHCOCORRICRIIIOORORIOOCOHIHCO());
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
      if (this.IRIOCIRIRCRCRRRCICRHCRORHROHOI != null
         && this.OORCIRHCIRRROICCRIHCOCCHHIIICI
         && !this.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(this.IRIOCIRIRCRCRRRCICRHCRORHROHOI)) {
         this.option.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(this.IRIOCIRIRCRCRRRCICRHCRORHROHOI, false, false, false);
         this.OORCIRHCIRRROICCRIHCOCCHHIIICI = false;
         this.IRIOCIRIRCRCRRRCICRHCRORHROHOI = null;
         this.OHRCOIRROHCOCCCROOCIIOHHCOCOHC.setText(this.option.get().ORHHCRHCCHCRRCCCOHHHRCRHHOCRCR().getName());
      }
   }

   @Override
   public void renderComponent(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, float var2, float var3, boolean var4) {
      HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.IOIHIHIRIIRRRICHOOIHRRHRHIOOCH().ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var1, this.name, this.x, this.y + 1.5F, -4079426);
      this.OHRCOIRROHCOCCCROOCIIOHHCOCOHC.setBounds(this.x + this.width - 82.0F, this.y + 2.0F, 70.0F, 12.0F);
      this.OHRCOIRROHCOCCCROOCIIOHHCOCOHC.renderComponent(var1, var2, var3, var4);
      if (!this.option.isDefault()) {
         this.OOIRRHOOIHHRIRHHIIHRRRHOOROHIC.setBounds(this.x + this.width - 9.0F, this.y + 3.0F, 8.0F, 8.0F);
         this.OOIRRHOOIHHRIRHHIIHRRRHOOROHIC.renderComponent(var1, var2, var3, var4);
      }
   }

   @Override
   public void onTypedKey(char var1, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2) {
      if (this.OORCIRHCIRRROICCRIHCOCCHHIIICI) {
         if (var2 == OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_ESCAPE) {
            this.option.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_NONE, false, false, false);
            this.OORCIRHCIRRROICCRIHCOCCHHIIICI = false;
            this.IRIOCIRIRCRCRRRCICRHCRORHROHOI = null;
            this.OHRCOIRROHCOCCCROOCIIOHHCOCOHC.setText(this.option.get().ORHHCRHCCHCRRCCCOHHHRCRHHOCRCR().getName());
            return;
         }

         if (var2 == OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_LSHIFT
            || var2 == OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_LCONTROL
            || var2 == OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_LMENU) {
            this.IRIOCIRIRCRCRRRCICRHCRORHROHOI = var2;
            return;
         }

         this.option
            .OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
               var2,
               this.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_LSHIFT),
               this.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_LMENU),
               this.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_LCONTROL)
            );
         this.OORCIRHCIRRROICCRIHCOCCHHIIICI = false;
         this.IRIOCIRIRCRCRRRCICRHCRORHROHOI = null;
         this.OHRCOIRROHCOCCCROOCIIOHHCOCOHC.setText(this.option.OHHCOCORRICRIIIOORORIOOCOHIHCO());
      }
   }

   @Override
   public void close() {
   }

   private boolean OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var1) {
      if (com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOHOHORRHICIRHROHCORROIIOIRICO()
         .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_LSHIFT)) {
         return var1 == OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_LSHIFT;
      } else if (NativeScreenAndDraw.isCtrlKeyDown()) {
         return var1 == OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_LCONTROL;
      } else {
         return com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOHOHORRHICIRHROHCORROIIOIRICO()
               .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_LMENU)
            ? var1 == OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_LMENU
            : com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOHOHORRHICIRHROHCORROIIOIRICO()
               .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1);
      }
   }

   @Override
   public boolean containsTooltipPointer(float var1, float var2) {
      return super.containsTooltipPointer(var1, var2)
         && !this.OHRCOIRROHCOCCCROOCIIOHHCOCOHC.containsPointer(var1, var2)
         && !this.OOIRRHOOIHHRIRHHIIHRRRHOOROHIC.containsPointer(var1, var2);
   }

   @Override
   public boolean isEditing() {
      return this.OORCIRHCIRRROICCRIHCOCCHHIIICI;
   }

   @Override
   public boolean containsPointer(float var1, float var2) {
      return super.containsPointer(var1, var2) || this.isEditing();
   }

   @Generated
   public void setName(String var1) {
      this.name = var1;
   }
}
