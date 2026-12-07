package recovered.nativegui.waypoints;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.COCRHOOHOCCIIRORRHHCRCHOHHCHCI;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.util.HOCOROROOHOOCRHOROHHCIOOHIIIRO;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.LinkedHashMap;
import recovered.nativegui.base.NativeScreenAndDraw;

public class MapWaypointContextMenu extends CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<Waypoint> {
   private float ORHOOCOICCHIOIROCOOOHIHORORCRC = -1.0F;

   public MapWaypointContextMenu(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var1, double var2, double var4, float var6, float var7, Waypoint var8) {
      super(var1, var2, var4, var6, var7, var8);
   }

   public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, CRRRHIIOROHIIOHRHHHRHOHIHCROHC var2, float var3, float var4, float var5) {
      String var6 = HOCOROROOHOOCRHOROHHCIOOHIIIRO.HOOOIOROIRCICCRORHCORIHRRICHRI(((Waypoint)this.IORROCHIOCHCHIHOIOROCOHCHHHCCR()).getName());
      var1.push();
      var1.translate(var4, var5, 0.0);
      var1.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(-var3, 0.0F, 0.0F, 1.0F);
      var1.translate(-OCCCRIOCCCOCOHHROCOICRIIHCICIC.HCICROIRIRHCCICIHROOIHRHHRCORO().bridge$getStringWidth(var6) / 2.0F, -4.0, 0.0);
      OCCCRIOCCCOCOHHROCOICRIIHCICIC.HCICROIRIRHCCICIHROOIHRHHRCORO()
         .bridge$drawString(
            var1,
            var6,
            0.0F,
            0.0F,
            ((Waypoint)this.IORROCHIOCHCHIHOIOROCOHCHHHCCR())
               .HROICCRIHOICROORCIOHIHIRHROHII()
               .COOIOIRIHHHIHCCHICICCHHCCHIROR()
               .RIROOIHICOOHIRHOCOORICRIIICRHH(),
            this.IHRIHOIHHCRCRRIOOHHOCICHROICHO().RHICIOCRHCRIIROHORCHRIIHIICROR().CRROCOHOCHOCHHCOCRCRHCOROOIIIR()
         );
      var1.pop();
   }

   public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1,
      OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var2,
      float var3,
      float var4
   ) {
      String[] var5 = var1.ICOIIRIRRICCHHCCHRIHCHIROCOOHO("waypointTooltip", new Object[]{((Waypoint)this.IORROCHIOCHCHIHOIOROCOHCHHHCCR()).getName()})
         .split("\n");
      float var6 = 0.0F;

      for (String var10 : var5) {
         var6 = Math.max(var6, HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OIOCIIHCCRCCOIHICOORHCHCRCIRHR().HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR(var10) + 8.0F);
      }

      float var14 = var3 + 9.0F;
      float var15 = var4 + 9.0F;
      var2.push();
      var2.OIIRHIIOIORCIRIOHCHIOOICRHRHIR();
      var2.translate(0.0, 0.0, 10.0);
      NativeScreenAndDraw.RRHICHRIRRRCORIIIOICHIOIROCCRO(
         var2, var14, var15, var6, HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OIOCIIHCCRCCOIHICOORHCHCRCIRHR().getHeight() * var5.length * 2 + 5, 5.0F, Integer.MIN_VALUE
      );
      int var16 = 0;

      for (String var13 : var5) {
         HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OIOCIIHCCRCCOIHICOORHCHCRCIRHR().ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var2, var13, var14 + 4.0F, var15 + 2.0F + var16, -1);
         var16 += HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OIOCIIHCCRCCOIHICOORHCHCRCIRHR().getHeight() * 2;
      }

      var2.pop();
   }

   public void HIRRCCHORRRRRRCORCHCIHHHRCRORI() {
      this.ORHOOCOICCHIOIROCOOOHIHORORCRC = (float)((Waypoint)this.IORROCHIOCHCHIHOIOROCOHCHHHCCR()).RROROHIROIIHRCICHHRHICOOROCCCH().bridge$yCoord();
   }

   public void COIRICIRIIORIRCORHOHICHOHHHRHO(float var1, float var2) {
      COCRHOOHOCCIIRORRHHCRCHOHHCHCI var3 = ((Waypoint)this.IORROCHIOCHCHIHOIOROCOHCHHHCCR()).RROROHIROIIHRCICHHRHICOOROCCCH();
      double var4 = var3.bridge$xCoord() + var1;
      double var6 = var3.bridge$zCoord() + var2;
      ((Waypoint)this.IORROCHIOCHCHIHOIOROCOHCHHHCCR())
         .COCIOCRRHIIRIROIHICIROOIIHCHIR(
            COCRHOOHOCCIIRORRHHCRCHOHHCHCI.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(
               var4, this.OHICCRROROHOORIOHHOIHIHHIRCOHC((int)Math.round(var4), (int)this.ORHOOCOICCHIOIROCOOOHIHORORCRC, (int)Math.round(var6)), var6
            )
         );
   }

   public void HRCIHROHROIICCOOOCCIIICIRHICHO() {
      com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
         .IOIIOOIRRROHOCHOOROIHRHHCOHOIO()
         .HHRCIRORROORRCRIICRRHCROCOHOOH();
      com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
         .IOIIOOIRRROHOCHOOROIHRHHCOHOIO()
         .OOCORORCRICIHCCHIHCIRIIROCRCHR();
      this.ORHOOCOICCHIOIROCOOOHIHORORCRC = -1.0F;
   }

   public int OHICCRROROHOORIOHHOIHIHHIRCOHC(int var1, int var2, int var3) {
      ICOIIRIRRICCHHCCHRIHCHIROCOOHO var4 = OCCCRIOCCCOCOHHROCOICRIIHCICIC.HIRRCRCOOCOCCIIHOOIOCCIICIRROO();
      if (var4 == null) {
         return var2;
      }

      if (var2 <= var4.bridge$getMinBuildHeight()) {
         var2 = var4.bridge$getMinBuildHeight() + 1;
      }

      com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCICIOHOOIIHHHIRCHORHIIHOHRIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var5 = var4.bridge$getChunk(
         var1 >> 4, var3 >> 4
      );
      if (var5 == null) {
         return var2;
      }

      int var6 = var1 & 15;
      int var7 = 0;
      int var8 = var3 & 15;
      if (var5.bridge$getBlockState(var6, var2, var8).bridge$getBlock().bridge$isAir()
         && var5.bridge$getBlockState(var6, var2 - 1, var8).bridge$getBlock().bridge$isAir()) {
         while (var7 < var2) {
            if (this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var5, var6, var2 - var7, var8)) {
               return var2 - var7;
            }

            var7++;
         }

         var7 = 0;
      }

      while (var7 < var4.bridge$getMaxBuildHeight() || var7 > var4.bridge$getMaxBuildHeight() + 1) {
         if (var7 > var4.bridge$getMaxBuildHeight() + 1 && this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var5, var6, var2 - var7, var8)) {
            return var2 - var7;
         }

         if (var7 < var4.bridge$getMaxBuildHeight() && this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var5, var6, var2 + var7, var8)) {
            return var2 + var7;
         }

         var7++;
      }

      return this.IHRIHOIHHCRCRRIOOHHOCICHROICHO().CORHRHIHCHHCIIIORHORHHRIHRHRIO().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var5, var1, var2 - 1, var3) + 1;
   }

   private boolean OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
      com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCICIOHOOIIHHHIRCHORHIIHOHRIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1,
      int var2,
      int var3,
      int var4
   ) {
      return var1.bridge$getBlockState(var2, var3, var4).bridge$getBlock().bridge$isAir()
         && !var1.bridge$getBlockState(var2, var3 - 1, var4).bridge$getBlock().bridge$isAir();
   }

   public LinkedHashMap<String, Runnable> CICHOHICIHCHCIIRORHIOCOROICHRR() {
      LinkedHashMap var1 = new LinkedHashMap();
      var1.put(
         "edit",
         () -> DriverScreenManager.COOHHOHROOCRICIRHRICICHOROCCRO()
            .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
               DriverRoutes.CONFIGURE_WAYPOINT,
               ConfigureWaypointProps.RORCHRIROHHHICHIIOCRIIRRRCCIIR()
                  .HOORCORCIORCOHHIHHCCROOOIRRIHR(((Waypoint)this.IORROCHIOCHCHIHOIOROCOHCHHHCCR()).getServer())
                  .RIHOOIRHCROHCIROHRORHICRICOOHI(((Waypoint)this.IORROCHIOCHCHIHOIOROCOHCHHHCCR()).getWorld())
                  .CIOCIICRIROCRCCIHCRHIHRCORIRII(((Waypoint)this.IORROCHIOCHCHIHOIOROCOHCHHHCCR()).getName())
                  .RRHICHRIRRRCORIIIOICHIOIROCCRO(((Waypoint)this.IORROCHIOCHCHIHOIOROCOHCHHHCCR()).RROROHIROIIHRCICHHRHICOOROCCCH().bridge$xCoord())
                  .OHICCRROROHOORIOHHOIHIHHIRCOHC(((Waypoint)this.IORROCHIOCHCHIHOIOROCOHCHHHCCR()).RROROHIROIIHRCICHHRHICOOROCCCH().bridge$yCoord())
                  .OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(((Waypoint)this.IORROCHIOCHCHIHOIOROCOHCHHHCCR()).RROROHIROIIHRCICHHRHICOOROCCCH().bridge$zCoord())
                  .CORCHHRRIIIRIRICIICCCOHHICOOHH()
            )
      );
      var1.put(
         "remove",
         () -> com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
            .IOIIOOIRRROHOCHOOROIHRHHCOHOIO()
            .OOOIOHCCCRHHIIRHHIORRIOIRORICO((Waypoint)this.IORROCHIOCHCHIHOIOROCOHCHHHCCR())
      );
      return var1;
   }
}
