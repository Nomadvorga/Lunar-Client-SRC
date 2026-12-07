package com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH;
import java.util.function.BooleanSupplier;
import java.util.function.Supplier;
import lombok.Generated;
import recovered.nativegui.options.BooleanOption;

public class OCOIRIOIHHHOOIRICRIOCRORIIOROI extends BooleanOption {
   private final Supplier<String> OIOHOHCOOCCOIRHOCIICORIHHIHORH;

   public OCOIRIOIHHHOOIRICRIOCRORIIOROI(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var1,
      String var2,
      Boolean var3,
      BooleanSupplier var4
   ) {
      super(var1, var3, var4);
      this.OIOHOHCOOCCOIRHOCIICORIHHIHORH = () -> this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var2, new Object[0]);
   }

   public OCOIRIOIHHHOOIRICRIOCRORIIOROI(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var1,
      String var2,
      Boolean var3
   ) {
      super(var1, var3);
      this.OIOHOHCOOCCOIRHOCIICORIHHIHORH = () -> this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var2, new Object[0]);
   }

   public OCOIRIOIHHHOOIRICRIOCRORIIOROI(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var1,
      Supplier<String> var2,
      Boolean var3,
      BooleanSupplier var4
   ) {
      super(var1, var3, var4);
      this.OIOHOHCOOCCOIRHOCIICORIHHIHORH = var2;
   }

   public OCOIRIOIHHHOOIRICRIOCRORIIOROI(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var1,
      Supplier<String> var2,
      Boolean var3
   ) {
      super(var1, var3);
      this.OIOHOHCOOCCOIRHOCIICORIHHIHORH = var2;
   }

   @Override
   public String getName() {
      return this.OIOHOHCOOCCOIRHOCIICORIHHIHORH.get();
   }

   @Override
   public JsonElement provide() {
      JsonObject var1 = (JsonObject)super.provide();
      var1.addProperty("name", this.RIRCIHCCROORCHCOCHOCOIROCRICHR().get());
      return var1;
   }

   @Generated
   public Supplier<String> RIRCIHCCROORCHCOCHOCOIROCRICHR() {
      return this.OIOHOHCOOCCOIRHOCIICORIHHIHORH;
   }
}
