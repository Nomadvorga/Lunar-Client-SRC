package recovered.nativegui.shell;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import lombok.Generated;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.base.NativeScreenAndDraw;

public class EditHudLayoutButton extends GuiComponent {
   private String text;
   private final OOCOIOIHCHOOHHROIHHRIRHIOCCOHO OIIORIROIIHIRIRHRHCOICRHRIOCIC;
   private final com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HRICORIOHCROCROIOHHOHHIIHHHOOI = new com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
      -11040558, -11561732
   );
   private boolean active;

   public EditHudLayoutButton(GuiComponent var1, String var2) {
      this(var1, var2, HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.IRIHHIHIHCCHCIICCCCRICOCIRRICO());
   }

   public EditHudLayoutButton(GuiComponent var1, String var2, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var3) {
      super(var1);
      this.text = var2;
      this.OIIORIROIIHIRIRHRHCOICRHRIOCIC = var3;
   }

   public void CICIOCIOOCROCIORCRHOHHRRIOOHHI(float var1, float var2) {
      super.setBounds(
         var1,
         var2,
         this.OIIORIROIIHIRIRHRHCOICRHRIOCIC
               .HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR(this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this.text, new Object[0]).replace("", " ").trim())
            + 16.0F,
         16.0F
      );
   }

   public void setText(String var1) {
      this.text = var1;
   }

   @Override
   public void update() {
   }

   @Override
   public void close() {
   }

   @Override
   public void onTypedKey(char var1, com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2) {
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
         1621271202,
         1621271202,
         this.HRICORIOHCROCROIOHHOHHIIHHHOOI.OHCOOCHRIORIROIHHCOOIRRCCHOCOC(this.active || var4 && this.containsPointer(var2, var3))
      );
      float var5 = this.OIIORIROIIHIRIRHRHCOICRHRIOCIC.getHeight();
      String var6 = this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this.text, new Object[0]).replace("", " ").trim();
      this.OIIORIROIIHIRIRHRHCOICRHRIOCIC
         .HRIIORRRCCIIHRRIOHOHHIHROCIOHI(var1, var6, this.x + this.width / 2.0F + 1.0F, this.y + this.height / 2.0F - var5, 536870912);
      this.OIIORIROIIHIRIRHRHCOICRHRIOCIC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(var1, var6, this.x + this.width / 2.0F, this.y + this.height / 2.0F - var5 - 1.0F, -1);
   }

   @Generated
   public String getText() {
      return this.text;
   }

   @Generated
   public void setActive(boolean var1) {
      this.active = var1;
   }
}
