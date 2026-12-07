package recovered.nativegui.settings;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import lombok.Generated;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.base.NativeScreenAndDraw;
import recovered.nativegui.shell.HeaderTab;

public class GeneralSettingsCategoryButton extends HeaderTab {
   private final GeneralSettingsCategory RCCHICHOHORRIOCCHOIIIRCCOIICCC;

   public GeneralSettingsCategoryButton(GeneralSettingsCategory var1, GuiComponent var2) {
      super(var2, var1.toString().toUpperCase());
      this.RCCHICHOHORRIOCCHOIIIRCCOIICCC = var1;
      this.HHROCOCOCCRRCOIORRIROOCIIHHIOH = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(-2142268164, -11561732);
      this.width = this.HOOOHOIIRHRCRHORIHHIIIIHCRIHRO
            .HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR(
               this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this.RCCHICHOHORRIOCCHOIIIRCCOIICCC.toString(), new Object[0]).replace("", " ").trim()
            )
         + 16.0F;
   }

   @Override
   public void CICIOCIOOCROCIORCRHOHHRRIOOHHI(float var1, float var2) {
      super.setBounds(var1, var2, this.width, 14.0F);
   }

   @Override
   public void renderComponent(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, float var2, float var3, boolean var4) {
      NativeScreenAndDraw.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         var1,
         this.x,
         this.y,
         this.width,
         this.height,
         4.0F,
         0,
         !this.active && !this.containsPointer(var2, var3) ? 547529378 : 1621271202,
         this.HHROCOCOCCRRCOIORRIROOCIIHHIOH.OHCOOCHRIORIROIHHCOOIRRCCHOCOC(this.active || var4 && this.containsPointer(var2, var3))
      );
      float var5 = this.HOOOHOIIRHRCRHORIHHIIIIHCRIHRO.getHeight();
      String var6 = this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this.RCCHICHOHORRIOCCHOIIIRCCOIICCC.toString(), new Object[0]).toUpperCase().replace("", " ").trim();
      this.HOOOHOIIRHRCRHORIHHIIIIHCRIHRO
         .HRIIORRRCCIIHRRIOHOHHIHROCIOHI(var1, var6, this.x + this.width / 2.0F + 1.0F, this.y + this.height / 2.0F - var5 + 1.0F - this.offset, 536870912);
      this.HOOOHOIIRHRCRHORIHHIIIIHCRIHRO
         .HRIIORRRCCIIHRRIOHOHHIHROCIOHI(
            var1,
            var6,
            this.x + this.width / 2.0F,
            this.y + this.height / 2.0F - var5 - this.offset,
            !this.active && (!this.containsPointer(var2, var3) || !var4) ? -1342177281 : -1
         );
   }

   @Generated
   public GeneralSettingsCategory CCOOOOOIIIHOHORRHIOHOCROHCHICC() {
      return this.RCCHICHOHORRIOCCHOIIIRCCOIICCC;
   }
}
