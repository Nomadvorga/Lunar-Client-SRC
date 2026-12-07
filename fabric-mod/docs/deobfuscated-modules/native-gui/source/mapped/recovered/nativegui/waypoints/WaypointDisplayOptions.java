package recovered.nativegui.waypoints;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import lombok.Generated;
import recovered.nativegui.options.ColorOption;

public class WaypointDisplayOptions implements HRIIORRRCCIIHRRIOHOHHIHROCIOHI {
   public static WaypointDisplayOptions HIHOOHHRCCHRROHROIRCCROCIIOORO = new WaypointDisplayOptions();
   private final ColorOption OCIOROICIOCRRHRCRORHOIOROIROCO = new ColorOption("color", 0);
   private boolean OHRIHOHHIHRICHIRIRCIIIHOIOCOOH = true;
   private CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RCORCIOOOCRICOCCHRICIRIRIOOICC = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.PI_MAP_PIN_SOLID;
   private boolean HHCRHRCCCHROIIHROCCRRROHHCICOH = false;
   private boolean CIOOORHHORHCIIOORIRCHHOHRHRHCC = true;
   private boolean IOICRCHROROICCCHIHRRCORIICICCO = true;

   public void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(WaypointDisplayOptions var1) {
      this.OHRIHOHHIHRICHIRIRCIIIHOIOCOOH = var1.OHRIHOHHIHRICHIRIRCIIIHOIOCOOH;
      this.RCORCIOOOCRICOCCHRICIRIRIOOICC = var1.RCORCIOOOCRICOCCHRICIRIRIOOICC;
      this.HHCRHRCCCHROIIHROCCRRROHHCICOH = var1.HHCRHRCCCHROIIHROCCRRROHHCICOH;
      this.CIOOORHHORHCIIOORIRCHHOHRHRHCC = var1.CIOOORHHORHCIIOORIRCHHOHRHRHCC;
      this.IOICRCHROROICCCHIHRRCORIICICCO = var1.IOICRCHROROICCCHIHRRCORIICICCO;
      this.OCIOROICIOCRRHRCRORHOIOROIROCO.RRHICHRIRRRCORIIIOICHIOIROCCRO(var1.OCIOROICIOCRRHRCRORHOIOROIROCO);
   }

   public void load(JsonObject var1) {
      if (var1.has("color")) {
         this.OCIOROICIOCRRHRCRORHOIOROIROCO.load(var1);
      }

      if (var1.has("showBeam")) {
         this.OHRIHOHHIHRICHIRIRCIIIHOIOCOOH = var1.get("showBeam").getAsBoolean();
      }

      if (var1.has("icon")) {
         this.RCORCIOOOCRICOCCHRICIRIRIOOICC = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.valueOf(var1.get("icon").getAsString());
      }

      if (var1.has("highlightBlock")) {
         this.HHCRHRCCCHROIIHROCCRRROHHCICOH = var1.get("highlightBlock").getAsBoolean();
      }

      if (var1.has("showText")) {
         this.CIOOORHHORHCIIOORIRCHHOHRHRHCC = var1.get("showText").getAsBoolean();
      }

      if (var1.has("showDistance")) {
         this.IOICRCHROROICCCHIHRRCORIICICCO = var1.get("showDistance").getAsBoolean();
      }
   }

   public JsonElement IRHOORHHHHOHCCCHORHCICHIIHHCII() {
      JsonObject var1 = new JsonObject();
      var1.addProperty("showBeam", this.OHRIHOHHIHRICHIRIRCIIIHOIOCOOH);
      var1.addProperty("showText", this.CIOOORHHORHCIIOORIRCHHOHRHRHCC);
      var1.addProperty("showDistance", this.IOICRCHROROICCCHIHRRCORIICICCO);
      var1.addProperty("highlightBlock", this.HHCRHRCCCHROIIHROCCRRROHHCICOH);
      var1.addProperty("icon", this.RCORCIOOOCRICOCCHRICIRIRIOOICC.ordinal());
      var1.add("color", this.OCIOROICIOCRRHRCRORHOIOROIROCO.provide());
      return var1;
   }

   public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(JsonObject var1) {
      var1.addProperty("showBeam", this.OHRIHOHHIHRICHIRIRCIIIHOIOCOOH);
      var1.addProperty("showText", this.CIOOORHHORHCIIOORIRCHHOHRHRHCC);
      var1.addProperty("showDistance", this.IOICRCHROROICCCHIHRRCORIICICCO);
      var1.addProperty("highlightBlock", this.HHCRHRCCCHROIIHROCCRRROHHCICOH);
      var1.addProperty("icon", this.RCORCIOOOCRICOCCHRICIRIRIOOICC.name());
      this.OCIOROICIOCRRHRCRORHOIOROIROCO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var1);
   }

   @Generated
   public ColorOption COOIOIRIHHHIHCCHICICCHHCCHIROR() {
      return this.OCIOROICIOCRRHRCRORHOIOROIROCO;
   }

   @Generated
   public boolean IHCHHHIRIRCOOOIORIHOHHOCCOIHOO() {
      return this.OHRIHOHHIHRICHIRIRCIIIHOIOCOOH;
   }

   @Generated
   public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC getIcon() {
      return this.RCORCIOOOCRICOCCHRICIRIRIOOICC;
   }

   @Generated
   public boolean IHCHCCCROICRCCHHORCRCRROIIRCRO() {
      return this.HHCRHRCCCHROIIHROCCRRROHHCICOH;
   }

   @Generated
   public boolean CHCICHCRORCICOOHROOHCICOIOIHOI() {
      return this.CIOOORHHORHCIIOORIRCHHOHRHRHCC;
   }

   @Generated
   public boolean RCHCOICIHICCORHORIHOIRIHOHOROC() {
      return this.IOICRCHROROICCCHIHRRCORIICICCO;
   }

   @Generated
   public void ICICICCCCIIOIROIRHRCROICORCHII(boolean var1) {
      this.OHRIHOHHIHRICHIRIRCIIIHOIOCOOH = var1;
   }

   @Generated
   public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1) {
      this.RCORCIOOOCRICOCCHRICIRIRIOOICC = var1;
   }

   @Generated
   public void HRHOCCCIROCHRHCICOCRRROOCIIRHH(boolean var1) {
      this.HHCRHRCCCHROIIHROCCRRROHHCICOH = var1;
   }

   @Generated
   public void RCROIRIHIHHHRCHROCHRCCCICCROHR(boolean var1) {
      this.CIOOORHHORHCIIOORIRCHHOHRHRHCC = var1;
   }

   @Generated
   public void HOCCCHCIRCORHRCCHCCORIICCROIRO(boolean var1) {
      this.IOICRCHROROICCCHIHRRCORIICICCO = var1;
   }

   @Generated
   public WaypointDisplayOptions(boolean var1, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var2, boolean var3, boolean var4, boolean var5) {
      this.OHRIHOHHIHRICHIRIRCIIIHOIOCOOH = var1;
      this.RCORCIOOOCRICOCCHRICIRIRIOOICC = var2;
      this.HHCRHRCCCHROIIHROCCRRROHHCICOH = var3;
      this.CIOOORHHORHCIIOORIRCHHOHRHRHCC = var4;
      this.IOICRCHROROICCCHIHRRCORIICICCO = var5;
   }

   @Generated
   public WaypointDisplayOptions() {
   }
}
