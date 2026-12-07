package com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;

import com.google.gson.JsonElement;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.webosr.javascript.CallbackJS;
import org.jetbrains.annotations.Nullable;
import recovered.nativegui.options.ColorOption;
import recovered.nativegui.waypoints.WaypointModule;

public class OOOIOHCCCRHHIIRHHIORRIOIRORICO implements CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
   @CallbackJS("requestColor")
   public static String ICHRCRIOCOHIIOHCCRRHHRICRHRORH() {
      ColorOption var0 = new ColorOption("color", -1);
      var0.HIROCRRHOHHIHRCOHRRRIOICHOIRRC();
      var0.OCRRHOIHRICOCOOCCCCRCRRORRRIRR(1.0F);
      return var0.provide().toString();
   }

   @CallbackJS("showAddWaypoint")
   public static void CRIHIHHOIRROOHHHIHICIRRRRIOIIO() {
      WaypointModule.IICHIIIOIHROOCHCIRIIHHRHOOHRRH();
   }

   @Nullable
   public JsonElement IRHOORHHHHOHCCCHORHCICHIIHHCII() {
      return null;
   }

   public JsonElement provide() {
      return null;
   }
}
