package recovered.nativegui.mods;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.base.NativeScreenAndDraw;
import recovered.nativegui.settings.ModuleSettingsPanel;
import recovered.nativegui.shell.ModBrowserShell;

public class CompactModSettingsButton extends GuiComponent {
   private final OOCOIOIHCHOOHHROIHHRIRHIOCCOHO RORRIHRRRIIHCOROICCROIRIRHCRIH = new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(-1593835521, -1);
   private static final HHHIHHHCCHIORIOORIHOICHOORCOOR RIIIRHHCIIRIRIIHICOOICICCRRRRC = HHHIHHHCCHIORIOORIHOICHOORCOOR.create(
      "lunar", "icons/mainmenu/cog-20x20.png"
   );

   public CompactModSettingsButton(GuiComponent var1, ModBrowserShell var2, CRRRHIIOROHIIOHRHHHRHOHIHCROHC var3) {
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
      int var5 = this.RORRIHRRRIIHCOROICCROIRIRHCRIH.OHCOOCHRIORIROIHHCOOIRRCCHOCOC(var4 && this.containsPointer(var2, var3)) & 0xFF000000 | 16777215;
      NativeScreenAndDraw.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var1, RIIIRHHCIIRIRIIHICOOICICCRRRRC, this.x + 6.0F, this.y + 6.0F, 9.0F, 9.0F, var5);
      NativeScreenAndDraw.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var1, this.x, this.y + 6.0F, this.x + 0.5F, this.y + this.height - 6.0F, 536870911);
   }

   @Override
   public void onTypedKey(char var1, com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2) {
   }

   @Override
   public void close() {
   }
}
