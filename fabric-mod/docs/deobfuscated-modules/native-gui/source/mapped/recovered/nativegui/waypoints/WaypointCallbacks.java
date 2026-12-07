package recovered.nativegui.waypoints;

import com.google.gson.annotations.SerializedName;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.COCRHOOHOCCIIRORRHHCRCHOHHCHCI;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.OHICCRROROHOORIOHHOIHIHHIRCOHC;
import com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.CRHICOOOCRHRIIHHOHHCRHICHIHROC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.webosr.javascript.CallbackJS;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import java.util.Map.Entry;

public class WaypointCallbacks
   implements com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC,
   com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
   public CRRRHIIOROHIIOHRHHHRHOHIHCROHC OIHORHCRHIIHROHCIHIIIICCRIOORI() {
      return com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
         .IOIIOOIRRROHOCHOOROIHRHHCOHOIO()
         .OIHORHCRHIIHROHCIHIIIICCRIOORI();
   }

   @CallbackJS("setEnabled")
   public static void setEnabled() {
      WaypointModule var0 = com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
         .HCHOCOCCCICHICOCHCCCORIOOHCIRI()
         .IHCOIOROHCIIIIHHCCIOHRIIRIHRHR();
      var0.CORCRIRHROCICICHRHCIRCIHRHCIIO(CRHICOOOCRHRIIHHOHHCRHICHIHROC.RCCICIHRCHHHCHRCOHHCRROCOHROOR).ifPresent(var0x -> var0x.setEnabled(true));
   }

   @CallbackJS("editWaypoint")
   public static void editWaypoint(String var0, String var1, String var2) {
      findWaypoint(var0, var1, var2)
         .ifPresent(
            var0x -> DriverScreenManager.COOHHOHROOCRICIRHRICICHOROCCRO()
               .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
                  DriverRoutes.CONFIGURE_WAYPOINT,
                  ConfigureWaypointProps.RORCHRIROHHHICHIIOCRIIRRRCCIIR()
                     .HOORCORCIORCOHHIHHCCROOOIRRIHR(var0x.getServer())
                     .RIHOOIRHCROHCIROHRORHICRICOOHI(var0x.getWorld())
                     .CIOCIICRIROCRCCIHCRHIHRCORIRII(var0x.getName())
                     .CORCHHRRIIIRIRICIICCCOHHICOOHH()
               )
         );
   }

   @CallbackJS("toggleVisibility")
   public static void toggleVisibility(String var0, String var1, String var2) {
      findWaypoint(var0, var1, var2)
         .ifPresent(
            var0x -> {
               var0x.setVisible(!var0x.isVisible());
               OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().IOIIOOIRRROHOCHOOROIHRHHCOHOIO().OOCORORCRICIHCCHIHCIRIIROCRCHR();
               com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
                  .IOIIOOIRRROHOCHOOROIHRHHCOHOIO()
                  .HHRCIRORROORRCRIICRRHCROCOHOOH();
            }
         );
   }

   @CallbackJS("deleteWaypoint")
   public static void deleteWaypoint(String var0, String var1, String var2) {
      findWaypoint(var0, var1, var2)
         .ifPresent(
            var0x -> com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
               .IOIIOOIRRROHOCHOOROIHRHHCOHOIO()
               .OOOIOHCCCRHHIIRHHIORRIOIRORICO(var0x)
         );
   }

   @CallbackJS("teleportToWaypoint")
   public static void teleportToWaypoint(String var0, String var1, String var2) {
      findWaypoint(var0, var1, var2)
         .ifPresent(
            var0x -> {
               COCRHOOHOCCIIRORRHHCRCHOHHCHCI var1x = var0x.RROROHIROIIHRCICHHRHICOOROCCCH();
               OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH()
                  .bridge$sendChatMessage("/tp " + var1x.bridge$xCoord() + " " + var1x.bridge$yCoord() + " " + var1x.bridge$zCoord());
            }
         );
   }

   @CallbackJS("addWaypoint")
   public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      String var0,
      String var1,
      WaypointCallbacks.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var2,
      String var3,
      Integer var4,
      String var5,
      Integer var6,
      Boolean var7,
      Boolean var8,
      Boolean var9,
      Boolean var10,
      String var11,
      String var12
   ) {
      UUID var13 = var5.isEmpty() ? null : UUID.fromString(var5);
      String var14 = null;

      for (Entry var16 : OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC()
         .IOIIOOIRRROHOCHOOROIHRHHCOHOIO()
         .OIIOIHIRHHOCCIIRRICICIOICIOIOO()
         .entrySet()) {
         if (Objects.equals(var16.getValue(), var4)) {
            var14 = (String)var16.getKey();
            break;
         }
      }

      if (var14 == null && (var4 < -1 || var4 > 1) && var4 == OCCCRIOCCCOCOHHROCOICRIIHCICIC.HIRRCRCOOCOCCIIHOOIOCCIICIRROO().bridge$getDimensionId()) {
         var14 = OCCCRIOCCCOCOHHROCOICRIIHCICIC.HIRRCRCOOCOCCIIHOOIOCCIICIRROO().bridge$getDimensionKey();
      }

      Waypoint var17 = Waypoint.HCICOORORIORHIOHRRHCCOOOICIOCR()
         .RHOCRHCCCHRHRCCHIRRROOHHIICHHO(var1)
         .OOCICCRCRHCIHCCOHCOCHOIIHRICOH(var3)
         .OHIHHCRIHHOROCHIIICHCRIRROORII(var2.HHCICHHCIOOHHROCRHCROCOCOHIOIR.OHOCOCIIHOIRROICOHORCIORRHIRRR)
         .HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(COCRHOOHOCCIIRORRHHCRCHOHHCHCI.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(var2.x(), var2.y(), var2.z()))
         .HCHOROIRRCCORHROCICIRIIROCHCHR(var4)
         .ICHIOHHHICCICOHIRCCRCIIHCCCRRO(var14)
         .OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
            com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
               .IOIIOOIRRROHOCHOOROIHRHHCOHOIO()
               .IICICHCOORCHOCOHHHRIICIRCOOROC(var13)
               .orElse(null)
         )
         .IICRCIROHRRHRCCHOOOCCRHCRRRCRH(false)
         .CCRHRCHCHRROCRRCRIICHCHRRHRRRH(var11 != null && OHICCRROROHOORIOHHOIHIHHIRCOHC.IICIHCHRHHOICHCHOHHRCOOOHCHRCO())
         .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(
            var11 != null && OHICCRROROHOORIOHHOIHIHHIRCOHC.IICIHCHRHHOICHCHOHHRCOOOHCHRCO()
               ? com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.valueOf(
                  var11
               )
               : com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.NONE
         )
         .OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
            new WaypointDisplayOptions(
               var8, com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.values()[var6], var9, var7, var10
            )
         )
         .CIOOORRIHCCCOHOROICOCHHRRCHHOO();
      var17.HROICCRIHOICROORCIOHIHIRHROHII().COOIOIRIHHHIHCCHICICCHHCCHIROR().RROROORHOCIHOHRICIOICCHICCRORH(var12);
      findWaypoint(var3, var2.HHCICHHCIOOHHROCRHCROCOCOHIOIR.OHOCOCIIHOIRROICOHORCIORRHIRRR, var0)
         .ifPresentOrElse(
            var1x -> var1x.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var17),
            () -> com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
               .IOIIOOIRRROHOCHOOROIHRHHCOHOIO()
               .CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(var17)
         );
      com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
         .IOIIOOIRRROHOCHOOROIHRHHCOHOIO()
         .OOCORORCRICIHCCHIHCIRIIROCRCHR();
      com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
         .IOIIOOIRRROHOCHOOROIHRHHCOHOIO()
         .HHRCIRORROORRCRIICRRHCROCOHOOH();
   }

   private static Optional<Waypoint> findWaypoint(String var0, String var1, String var2) {
      return com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
         .IOIIOOIRRROHOCHOOROIHRHHCOHOIO()
         .CRIHCRIRROOHHOHCCHOCIICHHIRRHR(var0, var1, var2);
   }

   public record CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
      @SerializedName("x")
      private final float CCOHRCHIHOROIIHOCRRHRIRHHCHIOC;
      @SerializedName("y")
      private final float CCRRCIICORRCROCORROOHRCHROCIIC;
      @SerializedName("z")
      private final float ICIRIIIIHOIHRORRIHIROHRRHRRIHR;
      @SerializedName("world")
      private final WaypointCallbacks.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HHCICHHCIOOHHROCRHCROCOCOHIOIR;

      public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(float var1, float var2, float var3, WaypointCallbacks.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var4) {
         this.CCOHRCHIHOROIIHOCRRHRIRHHCHIOC = var1;
         this.CCRRCIICORRCROCORROOHRCHROCIIC = var2;
         this.ICIRIIIIHOIHRORRIHIROHRRHRRIHR = var3;
         this.HHCICHHCIOOHHROCRHCROCOCOHIOIR = var4;
      }

      @SerializedName("x")
      public float x() {
         return this.CCOHRCHIHOROIIHOCRRHRIRHHCHIOC;
      }

      @SerializedName("y")
      public float y() {
         return this.CCRRCIICORRCROCORROOHRCHROCIIC;
      }

      @SerializedName("z")
      public float z() {
         return this.ICIRIIIIHOIHRORRIHIROHRRHRRIHR;
      }

      @SerializedName("world")
      public WaypointCallbacks.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO IHORIIRIOCCRHORIHCHCORIRRHCOCO() {
         return this.HHCICHHCIOOHHROCRHCROCOCOHIOIR;
      }
   }

   public record OOCOIOIHCHOOHHROIHHRIRHIOCCOHO() {
      @SerializedName("name")
      private final String OHOCOCIIHOIRROICOHORCIORRHIRRR;

      public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(String var1) {
         this.OHOCOCIIHOIRROICOHORCIORRHIRRR = var1;
      }

      @SerializedName("name")
      public String name() {
         return this.OHOCOCIIHOIRROICOHORCIORRHIRRR;
      }
   }
}
