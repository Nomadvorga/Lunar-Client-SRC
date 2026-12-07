package recovered.nativegui.options;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH;
import java.util.Optional;
import java.util.function.BooleanSupplier;
import java.util.function.Supplier;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.widgets.EnumCycleRow;
import recovered.nativegui.widgets.OptionRow;

public class EnumOption<T extends Enum<T> & COCIOCRRHIIRIROIHICIROOIIHCHIR> extends Option<T> {
   private final Enum<T>[] OCRHHOIRCCCCOHHHIOHRHORICHOHII;
   private boolean OHRIRCRCCIICCCICCOCHHRHCIORHII = false;

   public EnumOption(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var1,
      T var2
   ) {
      this(var1, (T)var2, (Enum<T>[])var2.getClass().getEnumConstants());
   }

   public EnumOption(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var1,
      T var2,
      BooleanSupplier var3
   ) {
      this(var1, (T)var2, var3, (Enum<T>[])var2.getClass().getEnumConstants());
   }

   public EnumOption(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var1,
      T var2,
      Enum<T>[] var3
   ) {
      super(
         var1,
         COCIOCRRHIIRIROIHICIROOIIHCHIR.IHCIOIHHOIIRHHRCCCICOHCCRHOHCI((Supplier<T[]>)(() -> (Enum[])var2.getClass().getEnumConstants())),
         CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RADIO,
         (T)var2
      );
      this.OCRHHOIRCCCCOHHHIOHRHORICHOHII = var3;
   }

   public EnumOption(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var1,
      T var2,
      BooleanSupplier var3,
      Enum<T>[] var4
   ) {
      super(
         var1,
         COCIOCRRHIIRIROIHICIROOIIHCHIR.IHCIOIHHOIIRHHRCCCICOHCCRHOHCI((Supplier<T[]>)(() -> (Enum[])var2.getClass().getEnumConstants())),
         CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RADIO,
         (T)var2,
         var3
      );
      this.OCRHHOIRCCCCOHHHIOHRHORICHOHII = var4;
   }

   public EnumOption<T> IRCCOICCRIHIIRCHOIHORHRIOOROCO() {
      this.OHRIRCRCCIICCCICCOCHHRHCIORHII = true;
      return this;
   }

   @Override
   public void RROROORHOCIHOHRICIOICCHICCRORH(String var1) {
      Enum var2 = this.HIHOROOIHRHOOOHORHHHORHHRHHIHO(var1);
      if (var2 != null) {
         super.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR((T)var2);
      }
   }

   public Optional<T> CHCHHICOCCCOCHRIHRICCOIHOIOCIO(String var1) {
      return Optional.ofNullable(this.HIHOROOIHRHOOOHORHHHORHHRHHIHO(var1));
   }

   private T HIHOROOIHRHOOOHORHHHORHHRHHIHO(String var1) {
      Class var2 = this.getValue().getClass();

      for (Enum var6 : (Enum[])var2.getEnumConstants()) {
         if (((COCIOCRRHIIRIROIHICIROOIIHCHIR)var6).id().equals(var1)) {
            return (T)var6;
         }
      }

      return null;
   }

   @Override
   public OptionRow<?> createRow(GuiComponent var1) {
      return new EnumCycleRow<>(this, var1, this.OCRHHOIRCCCCOHHHIOHRHORICHOHII);
   }

   @Override
   public JsonElement provide() {
      JsonObject var1 = (JsonObject)super.provide();
      var1.addProperty("value", this.get() == null ? "" : this.get().id());
      var1.addProperty("hideRecommended", this.OHRIRCRCCIICCCICCOCHHRHCIORHII);
      if (this.getValue() != null) {
         JsonArray var2 = new JsonArray();

         for (Enum var6 : (Enum[])this.getValue().getClass().getEnumConstants()) {
            COCIOCRRHIIRIROIHICIROOIIHCHIR var7 = (COCIOCRRHIIRIROIHICIROOIIHCHIR)var6;
            var2.add(var7.provide());
         }

         var1.add("choices", var2);
      }

      return var1;
   }

   protected JsonPrimitive OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(T var1) {
      return new JsonPrimitive(var1 == null ? "null" : ((COCIOCRRHIIRIROIHICIROOIIHCHIR)var1).id());
   }
}
