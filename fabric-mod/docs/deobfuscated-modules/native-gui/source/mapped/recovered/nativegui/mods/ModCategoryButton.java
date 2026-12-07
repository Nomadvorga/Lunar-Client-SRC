package recovered.nativegui.mods;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import lombok.Generated;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.base.NativeScreenAndDraw;
import recovered.nativegui.shell.HeaderTab;

public class ModCategoryButton extends HeaderTab {
   private final CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC OIOHHORHCIHCHRIROIRIIIRIRORRII;

   public ModCategoryButton(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var1, GuiComponent var2) {
      super(var2, var1.toString().toUpperCase());
      this.OIOHHORHCIHCHRIROIRIIIRIRORRII = var1;
      this.HHROCOCOCCRRCOIORRIROOCIIHHIOH = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(-2141746990, -11561732);
      if (var1 == CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CCCOOICOOIOICHROCRIHHCOORHCORH) {
         this.HHROCOCOCCRRCOIORRIROOCIIHHIOH = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(-2142268416, -11561984);
      }

      this.width = this.HOOOHOIIRHRCRHORIHHIIIIHCRIHRO
            .HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR(
               this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this.OIOHHORHCIHCHRIROIRIIIRIRORRII.toString(), new Object[0]).replace("", " ").trim()
            )
         + 16.0F;
   }

   public ModCategoryButton(String var1, GuiComponent var2) {
      super(var2, var1.toUpperCase());
      this.OIOHHORHCIHCHRIROIRIIIRIRORRII = null;
      this.HHROCOCOCCRRCOIORRIROOCIIHHIOH = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(-2141746990, -11561732);
      this.width = this.HOOOHOIIRHRCRHORIHHIIIIHCRIHRO
            .HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR(this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var1, new Object[0]).replace("", " ").trim())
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
      String var6 = this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(
            this.OIOHHORHCIHCHRIROIRIIIRIRORRII == null ? this.getText() : this.OIOHHORHCIHCHRIROIRIIIRIRORRII.toString(), new Object[0]
         )
         .toUpperCase()
         .replace("", " ")
         .trim();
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
   public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC OHOHHIRICCCRHIRHHHIIIOIOHIIOOC() {
      return this.OIOHHORHCIHCHRIROIRIIIRIRORRII;
   }
}
