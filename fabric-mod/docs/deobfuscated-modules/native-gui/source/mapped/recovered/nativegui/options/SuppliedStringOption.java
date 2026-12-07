package recovered.nativegui.options;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.lunarclient.dfu.serialization.Codec;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.Callable;
import java.util.function.BooleanSupplier;
import java.util.function.Function;
import lombok.Generated;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.widgets.OptionRow;
import recovered.nativegui.widgets.SuppliedStringCycleRow;

public class SuppliedStringOption extends Option<String> {
   private final Callable<List<String>> HIROORIHCHHOIOCOCOOOCHCIIOROII;
   private Function<String, String> ORIROORHIIOORROCHRCHIHRRIRCOHC;

   public SuppliedStringOption(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var1,
      String var2,
      Callable<List<String>> var3
   ) {
      super(var1, Codec.STRING, CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.DROPDOWN, var2);
      this.HIROORIHCHHOIOCOCOOOCHCIIOROII = var3;
   }

   public SuppliedStringOption(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var1,
      String var2,
      Callable<List<String>> var3,
      BooleanSupplier var4
   ) {
      super(var1, Codec.STRING, CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.DROPDOWN, var2, var4);
      this.HIROORIHCHHOIOCOCOOOCHCIIOROII = var3;
   }

   public SuppliedStringOption OHICCRROROHOORIOHHOIHIHHIRCOHC(Function<String, String> var1) {
      this.ORIROORHIIOORROCHRCHIHRRIRCOHC = var1;
      return this;
   }

   public Optional<String> CHCHHICOCCCOCHRIHRICCOIHOIOCIO(String var1) {
      return Optional.of(var1);
   }

   @Override
   public OptionRow<?> createRow(GuiComponent var1) {
      return new SuppliedStringCycleRow(this, null);
   }

   @Override
   public JsonElement provide() {
      JsonObject var1 = (JsonObject)super.provide();
      var1.addProperty("value", this.get());
      JsonArray var2 = new JsonArray();

      try {
         for (String var4 : this.HIROORIHCHHOIOCOCOOOCHCIIOROII.call()) {
            JsonObject var5 = new JsonObject();
            var5.addProperty("id", var4);
            var5.addProperty("name", this.ORIROORHIIOORROCHRCHIHRRIRCOHC != null ? this.ORIROORHIIOORROCHRCHIHRRIRCOHC.apply(var4) : var4);
            var2.add(var5);
         }
      } catch (Exception var6) {
         throw new RuntimeException(var6);
      }

      var1.add("choices", var2);
      return var1;
   }

   @Generated
   public Callable<List<String>> IHRRICHHHICOOCIOHICRROOHIROHIR() {
      return this.HIROORIHCHHOIOCOCOOOCHCIIOROII;
   }

   @Generated
   public Function<String, String> CRCOROOOROOHHHCOCCORICIRHIOOOI() {
      return this.ORIROORHIIOORROCHRCHIHRRIRCOHC;
   }
}
