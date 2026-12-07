package recovered.nativegui.mods;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import java.util.Locale;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.base.NativeScreenAndDraw;
import recovered.nativegui.settings.ModuleSettingsPanel;
import recovered.nativegui.shell.ModBrowserShell;

public class ModOptionsButton extends GuiComponent {
   private final OOCOIOIHCHOOHHROIHHRIRHIOCCOHO RIHRCIIHRROROIHOOHIHHCHCCCCHRR = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(553648127, 1358954495);
   private static final HHHIHHHCCHIORIOORIHOICHOORCOOR IOOHCHOHRCOHCRHOHRIRCOHHCHRHIO = HHHIHHHCCHIORIOORIHOICHOORCOOR.create(
      "lunar", "icons/mainmenu/cog-20x20.png"
   );

   public ModOptionsButton(GuiComponent var1, ModBrowserShell var2, CRRRHIIOROHIIOHRHHHRHOHIHCROHC var3) {
      super(var1);
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((var2x, var3x, var4) -> {
         try {
            var2.setActivePanel(new ModuleSettingsPanel(var2, var3));
            var2.setActiveTab(0);
         } catch (Exception var6) {
            var6.printStackTrace();
         }

         return true;
      });
   }

   @Override
   public void update() {
   }

   @Override
   public void renderComponent(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, float var2, float var3, boolean var4) {
      NativeScreenAndDraw.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(
         var1,
         this.x,
         this.y,
         this.width,
         this.height,
         this.RIHRCIIHRROROIHOOHIHHCHCCCCHRR.OHCOOCHRIORIROIHHCOOIRRCCHOCOC(var4 && this.containsPointer(var2, var3))
      );
      NativeScreenAndDraw.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(var1, this.x, this.y + 1.0F, 1.0F, this.height - 2.0F, 553648127);
      NativeScreenAndDraw.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(var1, this.x + this.width - 1.0F, this.y + 1.0F, 1.0F, this.height - 2.0F, 553648127);
      NativeScreenAndDraw.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(var1, this.x + this.width - 21.0F, this.y + 1.0F, 1.0F, this.height - 2.0F, 553648127);
      NativeScreenAndDraw.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(var1, this.x, this.y, this.width, 1.0F, 553648127);
      NativeScreenAndDraw.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(var1, this.x, this.y + this.height - 1.0F, this.width, 1.0F, 553648127);
      NativeScreenAndDraw.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var1, IOOHCHOHRCOHCRHOHRIRCOHHCHRHIO, this.x + this.width - 15.0F, this.y + 5.5F, 9.0F, 9.0F, -1);
      String var5 = this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO("options", new Object[0]).toUpperCase(Locale.ROOT).replace("", " ").trim();
      HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.IRIHHIHIHCCHCIICCCCRICOCIRRICO()
         .HRIIORRRCCIIHRRIOHOHHIHROCIOHI(var1, var5, this.x + (this.width - 21.0F) / 2.0F, this.y + 6.0F, -1);
   }

   @Override
   public void onTypedKey(char var1, com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2) {
   }

   @Override
   public void close() {
   }
}
