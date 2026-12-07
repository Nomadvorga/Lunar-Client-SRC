package recovered.nativegui.waypoints;

import com.google.gson.JsonElement;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.webosr.javascript.CallbackJS;
import java.util.Optional;
import java.util.UUID;
import org.jetbrains.annotations.Nullable;

public class WaypointGroupCallbacks implements CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
   @CallbackJS("createWaypointGroup")
   public static void createWaypointGroup(String var0, String var1, Boolean var2, Boolean var3, Boolean var4, Boolean var5, Boolean var6, String var7) {
      try {
         com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var8 = com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.valueOf(
            var1
         );
         WaypointGroup var9 = WaypointGroup.HIIOCHOCCCOCRIHCORORRHCCOIICHC()
            .ICOICHIIIHRCCRCIHCIHORCROHIOIH(var0)
            .RCIRIHCCRIICOCRCOHOHRHOHHIRRIR(WaypointManager.IIOIIHOOOCIOCOHOIOIHHIHROCHIHI())
            .ICIRCOCOCIOCCCOHHIHHOIRHICRCHC(100)
            .IHOORRHHOHIHCCORRHIOHRIIIOCRCO();
         var9.OOICCIORCRIRCCCHICHOOCHIOOORIC(var2);
         var9.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(new WaypointDisplayOptions(var4, var8, var5, var3, var6));
         var9.HROICCRIHOICROORCIOHIHIRHROHII().COOIOIRIHHHIHCCHICICCHHCCHIROR().RROROORHOCIHOHRICIOICCHICCRORH(var7);
         com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
            .IOIIOOIRRROHOCHOOROIHRHHCOHOIO()
            .CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var9);
      } catch (Exception var10) {
         com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(
            "Error creating waypoint group: " + var10.getMessage(), new Object[0]
         );
      }
   }

   @CallbackJS("deleteWaypointGroup")
   public static void deleteWaypointGroup(UUID var0, boolean var1) {
      com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
         .IOIIOOIRRROHOCHOOROIHRHHCOHOIO()
         .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var0, var1);
   }

   @CallbackJS("updateWaypointGroup")
   public static void updateWaypointGroup(
      UUID var0, String var1, String var2, Boolean var3, Boolean var4, Boolean var5, Boolean var6, Boolean var7, String var8
   ) {
      try {
         com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var9 = com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.valueOf(
            var2
         );
         com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
            .IOIIOOIRRROHOCHOOROIHRHHCOHOIO()
            .IICICHCOORCHOCOHHHRIICIRCOOROC(var0)
            .ifPresent(
               var8x -> {
                  var8x.setName(var1);
                  var8x.OOICCIORCRIRCCCHICHOOCHIOOORIC(var3);
                  var8x.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(new WaypointDisplayOptions(var5, var9, var6, var4, var7));
                  var8x.HROICCRIHOICROORCIOHIHIRHROHII().COOIOIRIHHHIHCCHICICCHHCCHIROR().RROROORHOCIHOHRICIOICCHICCRORH(var8);
                  com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
                     .IOIIOOIRRROHOCHOOROIHRHHCOHOIO()
                     .OOCORORCRICIHCCHIHCIRIIROCRCHR();
                  com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
                     .IOIIOOIRRROHOCHOOROIHRHHCOHOIO()
                     .HHRCIRORROORRCRIICRRHCROCOHOOH();
               }
            );
      } catch (Exception var10) {
         com.moonsworth.lunar.client.OICHIRCRICRRCCOCCIRIIOCOOHOHCR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(
            "Error updating waypoint group: " + var10.getMessage(), new Object[0]
         );
      }
   }

   @CallbackJS("setWaypointGroup")
   public static void setWaypointGroup(String var0, String var1, String var2, UUID var3) {
      findWaypoint(var0, var1, var2)
         .ifPresent(
            var1x -> {
               com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
                  .IOIIOOIRRROHOCHOOROIHRHHCOHOIO()
                  .IICICHCOORCHOCOHHHRIICIRCOOROC(var3)
                  .ifPresent(var1x::CIOOHHCHIIHOOIIRRIIHHRCOICOIOC);
               com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
                  .IOIIOOIRRROHOCHOOROIHRHHCOHOIO()
                  .OOCORORCRICIHCCHIHCIRIIROCRCHR();
               com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
                  .IOIIOOIRRROHOCHOOROIHRHHCOHOIO()
                  .HHRCIRORROORRCRIICRRHCROCOHOOH();
            }
         );
   }

   private static Optional<Waypoint> findWaypoint(String var0, String var1, String var2) {
      return com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
         .IOIIOOIRRROHOCHOOROIHRHHCOHOIO()
         .CRIHCRIRROOHHOHCCHOCIICHHIRRHR(var0, var1, var2);
   }

   @Nullable
   public JsonElement IRHOORHHHHOHCCCHORHCICHIIHHCII() {
      return null;
   }

   public JsonElement provide() {
      return null;
   }
}
