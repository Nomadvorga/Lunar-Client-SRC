package recovered.nativegui.options;

import com.lunarclient.dfu.serialization.Codec;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH;
import java.util.Optional;
import lombok.Generated;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.widgets.AutoHotkeyRow;
import recovered.nativegui.widgets.OptionRow;

public class AutoHotkeyOption extends Option<String> {
   private boolean IOHHOCRHOROOHCRRICCRIRHCCHOOCC;
   private final ModifiedKeybindOption IRIOICRCOOCHIIRHOCHOORROCORIOH;
   private final int IOHOIIRHCROOOHROCHHCCRIOROIIIO;
   private final CRRRHIIOROHIIOHRHHHRHOHIHCROHC RHCOIHCHHHORRICOHOHIRIIICHORRC;
   private boolean OIIIIOCHIICCHRROIICRROHRRHROCH = false;

   public AutoHotkeyOption(
      CRRRHIIOROHIIOHRHHHRHOHIHCROHC var1,
      int var2,
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var3,
      String var4,
      OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var5
   ) {
      super(var3, Codec.STRING, CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.KEYBIND, var4);
      this.IOHOIIRHCROOOHROCHHCCRIOROIIIO = var2;
      this.RHCOIHCHHHORRICOHOHIRIIICHORRC = var1;
      this.IRIOICRCOOCHIIRHOCHOORROCORIOH = new ModifiedKeybindOption(var1, var3, var5);
   }

   @Override
   protected void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      com.moonsworth.lunar.client.util.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<Option<?>> var1
   ) {
      super.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1);
      var1.OHICCRROROHOORIOHHOIHIHHIRCOHC(new Option[]{this.IRIOICRCOOCHIIRHOCHOORROCORIOH});
   }

   @Override
   public String getName() {
      return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO("autoHotkey", new Object[]{this.IOHOIIRHCROOOHROCHHCCRIOROIIIO});
   }

   @Override
   public OptionRow<?> createRow(GuiComponent var1) {
      return new AutoHotkeyRow(this, var1);
   }

   @Override
   public void reset() {
      super.reset();
      this.IRIOICRCOOCHIIRHOCHOORROCORIOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_NONE, false, false, false);
   }

   @Override
   public boolean isDefault() {
      return super.isDefault() && this.IRIOICRCOOCHIIRHOCHOORROCORIOH.isDefault();
   }

   public Optional<String> CHCHHICOCCCOCHRIHRICCOIHOIOCIO(String var1) {
      return Optional.ofNullable(var1);
   }

   @Generated
   public boolean HHICCIHIROOOHHCRRRHOCIRCHRCIHH() {
      return this.IOHHOCRHOROOHCRRICCRIRHCCHOOCC;
   }

   @Generated
   public ModifiedKeybindOption HHORIOIIHOHICCCRCOOOROOHHROHOI() {
      return this.IRIOICRCOOCHIIRHOCHOORROCORIOH;
   }

   @Generated
   public int getIndex() {
      return this.IOHOIIRHCROOOHROCHHCCRIOROIIIO;
   }

   @Generated
   public CRRRHIIOROHIIOHRHHHRHOHIHCROHC ROHORRCRIRHCOHCRICHICRRIRHIROH() {
      return this.RHCOIHCHHHORRICOHOHIRIIICHORRC;
   }

   @Generated
   public boolean CIHCHRHICOCIICOCHIRCIRRHHHROCC() {
      return this.OIIIIOCHIICCHRROIICRROHRRHROCH;
   }

   @Generated
   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof AutoHotkeyOption var2)) {
         return false;
      } else if (!var2.canEqual(this)) {
         return false;
      } else if (!super.equals(var1)) {
         return false;
      } else if (this.HHICCIHIROOOHHCRRRHOCIRCHRCIHH() != var2.HHICCIHIROOOHHCRRRHOCIRCHRCIHH()) {
         return false;
      } else if (this.getIndex() != var2.getIndex()) {
         return false;
      } else if (this.CIHCHRHICOCIICOCHIRCIRRHHHROCC() != var2.CIHCHRHICOCIICOCHIRCIRRHHHROCC()) {
         return false;
      } else {
         ModifiedKeybindOption var3 = this.HHORIOIIHOHICCCRCOOOROOHHROHOI();
         ModifiedKeybindOption var4 = var2.HHORIOIIHOHICCCRCOOOROOHHROHOI();
         if (var3 == null ? var4 == null : var3.equals(var4)) {
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC var5 = this.ROHORRCRIRHCOHCRICHICRRIRHIROH();
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC var6 = var2.ROHORRCRIRHCOHCRICHICRRIRHIROH();
            return var5 == null ? var6 == null : var5.equals(var6);
         } else {
            return false;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object var1) {
      return var1 instanceof AutoHotkeyOption;
   }

   @Generated
   @Override
   public int hashCode() {
      byte var1 = 59;
      int var2 = super.hashCode();
      var2 = var2 * 59 + (this.HHICCIHIROOOHHCRRRHOCIRCHRCIHH() ? 79 : 97);
      var2 = var2 * 59 + this.getIndex();
      var2 = var2 * 59 + (this.CIHCHRHICOCIICOCHIRCIRRHHHROCC() ? 79 : 97);
      ModifiedKeybindOption var3 = this.HHORIOIIHOHICCCRCOOOROOHHROHOI();
      var2 = var2 * 59 + (var3 == null ? 43 : var3.hashCode());
      CRRRHIIOROHIIOHRHHHRHOHIHCROHC var4 = this.ROHORRCRIRHCOHCRICHICRRIRHIROH();
      return var2 * 59 + (var4 == null ? 43 : var4.hashCode());
   }

   @Generated
   public void OOCOICCCRHRHHORIIOOOHCHROROOCI(boolean var1) {
      this.IOHHOCRHOROOHCRRICCRIRHCCHOOCC = var1;
   }

   @Generated
   public void ROORHCRRCIICRHORCCCCHHHRCRRIOC(boolean var1) {
      this.OIIIIOCHIICCHRROIICRROHRRHROCH = var1;
   }
}
