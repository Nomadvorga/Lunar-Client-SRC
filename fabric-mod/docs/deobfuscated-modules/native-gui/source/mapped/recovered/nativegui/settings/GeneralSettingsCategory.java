package recovered.nativegui.settings;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.COIRICIRIIORIRCORHOHICHOHHHRHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.HRCICCIHHCRCROOIHHCIIHRHOIHOOI;
import com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH;
import com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import lombok.Generated;

public enum GeneralSettingsCategory implements CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
   GENERAL("general", "general-52x52", HRCICCIHHCRCROOIHHCIIHRHOIHOOI.GENERAL),
   PERFORMANCE("performance", "performance-52x52", HRCICCIHHCRCROOIHHCIIHRHOIHOOI.PERFORMANCE),
   CONTROLS("controls", "controls-52x52", HRCICCIHHCRCROOIHHCIIHRHOIHOOI.CONTROLS);

   private final String category;
   private final HHHIHHHCCHIORIOORIHOICHOORCOOR resource;
   private final HRCICCIHHCRCROOIHHCIIHRHOIHOOI scope;

   GeneralSettingsCategory(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(ICCOICCHHHCRRRCCOIIRRCIORIOOHO = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING) String var3,
      String var4,
      HRCICCIHHCRCROOIHHCIIHRHOIHOOI var5
   ) {
      this.category = var3;
      this.resource = HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "ui/setting/" + var4 + ".png");
      this.scope = var5;
   }

   @Override
   public String toString() {
      return this.category;
   }

   public String getLanguagePath() {
      return "gui.settings";
   }

   @Generated
   public HHHIHHHCCHIORIOORIHOICHOORCOOR getResource() {
      return this.resource;
   }

   @Generated
   public HRCICCIHHCRCROOIHHCIIHRHOIHOOI getScope() {
      return this.scope;
   }
}
