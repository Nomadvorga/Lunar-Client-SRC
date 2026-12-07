package com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;

import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import lombok.Generated;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC extends CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
   private String server;
   private String world;
   private String name;
   private Double x;
   private Double y;
   private Double ROHCRHIHHCCRCRHIRORCIIROHIRRCR;

   @Override
   protected void ROHRORIOICHORHHHCRCIIRRHCCCOIR(JsonObject var1) {
      if (this.server != null && this.world != null && this.name != null) {
         JsonObject var2 = new JsonObject();
         var2.addProperty("server", this.server);
         var2.addProperty("world", this.world);
         var2.addProperty("name", this.name);
         var1.add("waypoint", var2);
      }

      if (this.x != null && this.y != null && this.ROHCRHIHHCCRCRHIRORCIIROHIRRCR != null) {
         JsonObject var3 = new JsonObject();
         var3.addProperty("x", this.x);
         var3.addProperty("y", this.y);
         var3.addProperty("z", this.ROHCRHIHHCCRCRHIRORCIIROHIRRCR);
         var1.add("location", var3);
      }

      super.ROHRORIOICHORHHHCRCIIRRHCCCOIR(var1);
   }

   @Generated
   CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String var1, String var2, String var3, Double var4, Double var5, Double var6) {
      this.server = var1;
      this.world = var2;
      this.name = var3;
      this.x = var4;
      this.y = var5;
      this.ROHCRHIHHCCRCRHIRORCIIROHIRRCR = var6;
   }

   @Generated
   public static com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RORCHRIROHHHICHIIOCRIIRRRCCIIR() {
      return new com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC();
   }

   @Generated
   public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
      @Generated
      private String server;
      @Generated
      private String world;
      @Generated
      private String name;
      @Generated
      private Double x;
      @Generated
      private Double y;
      @Generated
      private Double ROHCRHIHHCCRCRHIRORCIIROHIRRCR;

      @Generated
      CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
      }

      @Generated
      public com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HOORCORCIORCOHHIHHCCROOOIRRIHR(
         String var1
      ) {
         this.server = var1;
         return this;
      }

      @Generated
      public com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RIHOOIRHCROHCIROHRORHICRICOOHI(
         String var1
      ) {
         this.world = var1;
         return this;
      }

      @Generated
      public com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CIOCIICRIROCRCCIHCRHIHRCORIRII(
         String var1
      ) {
         this.name = var1;
         return this;
      }

      @Generated
      public com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RRHICHRIRRRCORIIIOICHIOIROCCRO(
         Double var1
      ) {
         this.x = var1;
         return this;
      }

      @Generated
      public com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OHICCRROROHOORIOHHOIHIHHIRCOHC(
         Double var1
      ) {
         this.y = var1;
         return this;
      }

      @Generated
      public com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(
         Double var1
      ) {
         this.ROHCRHIHHCCRCRHIRORCIIROHIRRCR = var1;
         return this;
      }

      @Generated
      public com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CORCHHRRIIIRIRICIICCCOHHICOOHH() {
         return new com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
            this.server, this.world, this.name, this.x, this.y, this.ROHCRHIHHCCRCRHIRORCIIROHIRRCR
         );
      }

      @Generated
      @Override
      public String toString() {
         return "ConfigureWaypointProps.ConfigureWaypointPropsBuilder(server="
            + this.server
            + ", world="
            + this.world
            + ", name="
            + this.name
            + ", x="
            + this.x
            + ", y="
            + this.y
            + ", z="
            + this.ROHCRHIHHCCRCRHIRORCIIROHIRRCR
            + ")";
      }
   }
}
