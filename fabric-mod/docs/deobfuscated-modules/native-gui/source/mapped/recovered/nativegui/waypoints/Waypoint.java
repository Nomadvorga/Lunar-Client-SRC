package recovered.nativegui.waypoints;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.COCRHOOHOCCIIRORRHHCRCHOHHCHCI;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.RRRHHRIRCHOHIRORRCRCHIROOHCHRO.RRHICHRIRRRCORIIIOICHIOIROCCRO.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.OHICCRROROHOORIOHHOIHIHHIRCOHC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.lunar.client.util.OCOIRIOIHHHOOIRICRIOCRORIIOROI;
import javax.annotation.Nullable;
import lombok.Generated;
import lombok.NonNull;
import org.apache.commons.lang3.text.WordUtils;
import org.intellij.lang.annotations.Subst;

public class Waypoint implements HRIIORRRCCIIHRRIOHOHHIHROCIOHI {
   private transient double distance;
   @NonNull
   private String name;
   @NonNull
   private COCRHOOHOCCIIRORRHHCRCHOHHCHCI HIHRCOIROCOROOCHIHRIRIOCIRIIOO;
   @NonNull
   private String world;
   private int dimension;
   private CRRRHIIOROHIIOHRHHHRHOHIHCROHC IICIHRORORIOCIRCCHRIRCRIHIOCCC;
   private boolean RHHIOORIOIRCIOOOCHHCHOCHROOCHI;
   private boolean HHICHHOIHOOIHOOOCIRCCRCRIIHOCR;
   @Nullable
   private String CHIIOHROHRHICRRHRRRHRCCRCOHOOO;
   private boolean visible;
   private boolean HIOHCCHRRICCCRROCIIRROIHOIIOCI;
   @NonNull
   private String server;
   private boolean HOHHOIOHRHHHHCCOHCOHRHCORRCHOO;
   private long ICICOHRRCCIOOCOCROIIIOIRCIROCH;
   private int HHIOHHRIICIHCHRCOIOIOOORRRCICI;
   @Nullable
   private WaypointGroup ROHRHIRCRCCHROCCHOHIOOICRHRHIO;
   private int ICIHOROHIROHRIOCOHCICCCOIIHCCI;
   private WaypointDisplayOptions ORHCOCIORROCIRIIHIOHHHIRIOHROC;

   public boolean shouldRender() {
      return !com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
            .HCHOCOCCCICHICOCHCCCORIOOHCIRI()
            .CHOCIRHRCOHCCIROHRCCORIRIHOCHC()
            .HRHHOCROHHIOHRRHIHRICRIOORICRO()
         && OCCCRIOCCCOCOHHROCOICRIIHCICIC.HIRRCRCOOCOCCIIHOOIOCCIICIRROO() != null
         && com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC().ORIIIROHHCIROHHRIRRHOIROOCOICO(this.world)
         && (this.dimension == -999 || OCCCRIOCCCOCOHHROCOICRIIHCICIC.HIRRCRCOOCOCCIIHOOIOCCIICIRROO().bridge$getDimensionId() == this.dimension)
         && (this.RHHIOORIOIRCIOOOCHHCHOCHROOCHI || this.server.equals(WaypointManager.IIOIIHOOOCIOCOHOIOIHHIHROCHIHI()))
         && (
            !this.RHHIOORIOIRCIOOOCHHCHOCHROOCHI
               || OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().ICHCRCHCRHOOCIHOHCHIHCHICCCOOC().isEnabled()
         )
         && (!this.RHHIOORIOIRCIOOOCHHCHOCHROOCHI || OHICCRROROHOORIOHHOIHIHHIRCOHC.IRCRRROCOHCHCHCOHCOIORCCCRIHHH() == this.IICIHRORORIOCIRCCHRIRCRIHIOCCC)
         && (
            !this.HHICHHOIHOOIHOOOCIRCCRCRIIHOCR
               || OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC()
                  .HCHOCOCCCICHICOCHCCCORIOOHCIRI()
                  .IHCOIOROHCIIIIHHCCIOHRIIRIHRHR()
                  .CICRCIHIICCRIIIIHRHHRRRRHRIORH()
                  .CRROCOHOCHOCHHCOCRCRHCOROOIIIR()
         );
   }

   public boolean ORIIIROHHCIROHHRIRRHOIROOCOICO(String var1) {
      return var1.isEmpty()
         || this.world.isEmpty()
         || com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC().ORIIIROHHCIROHHRIRRHOIROOCOICO(var1);
   }

   public String getLabel() {
      return this.name.isEmpty() ? "W" : this.name.substring(0, 1).toUpperCase();
   }

   public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(Waypoint var1) {
      this.name = var1.name;
      this.HIHRCOIROCOROOCHIHRIRIOCIRIIOO = var1.HIHRCOIROCOROOCHIHRIRIOCIRIIOO;
      this.dimension = var1.dimension;
      this.CHIIOHROHRHICRRHRRRHRCCRCOHOOO = var1.CHIIOHROHRHICRRHRRRHRCCRCOHOOO;
      this.IICIHRORORIOCIRCCHRIRCRIHIOCCC = var1.IICIHRORORIOCIRCCHRIRCRIHIOCCC;
      this.RHHIOORIOIRCIOOOCHHCHOCHROOCHI = var1.RHHIOORIOIRCIOOOCHHCHOCHROOCHI;
      this.ROHRHIRCRCCHROCCHOHIOOICRHRHIO = var1.ROHRHIRCRCCHROCCHOHIOOICRHRHIO;
      this.ORHCOCIORROCIRIIHIOHHHIRIOHROC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(var1.ORHCOCIORROCIRIIHIOHHHIRIOHROC);
   }

   public JsonElement IRHOORHHHHOHCCCHORHCICHIIHHCII() {
      JsonObject var1 = new JsonObject();
      var1.addProperty("name", this.name);
      var1.addProperty("icon", this.ORHCOCIORROCIRIIHIOHHHIRIOHROC.getIcon().name());
      var1.addProperty("server", this.server);
      var1.addProperty("isHandledByServer", this.CHHCIHOCCIRIIOICROOCRHHCRHRHHR());
      var1.addProperty("isDeathWaypoint", this.HHICHHOIHOOIHOOOCIRCCRCRIIHOCR);
      var1.addProperty("skyBlockLocation", this.IICIHRORORIOCIRCCHRIRCRIHIOCCC.name());
      var1.addProperty("skyBlockLocationName", this.IICIHRORORIOCIRCCHRIRCRIHIOCCC.getMapValue());
      JsonObject var2 = new JsonObject();
      var2.addProperty("x", this.HIHRCOIROCOROOCHIHRIRIOCIRIIOO.bridge$xCoord());
      var2.addProperty("y", this.HIHRCOIROCOROOCHIHRIRIOCIRIIOO.bridge$yCoord());
      var2.addProperty("z", this.HIHRCOIROCOROOCHIHRIRIOCIRIIOO.bridge$zCoord());
      JsonObject var3 = new JsonObject();
      var3.addProperty("name", this.world);
      var2.add("world", var3);
      var1.add("location", var2);
      var1.addProperty("dimension", this.dimension);
      if (this.OOOIRHOOHIHHRIRCOIHRIIIOHHRIIC() != null && !this.OOOIRHOOHIHHRIRCOIHRIIIOHHRIIC().isEmpty() && (this.dimension < -1 || this.dimension > 1)) {
         var1.addProperty("dimensionKey", ROHRRROHHICRHHICOHOCHIRHCRHHIR(this.OOOIRHOOHIHHRIRCOIHRIIIOHHRIIC()));
      }

      var1.addProperty("visible", this.visible);
      var1.add("renderConfig", this.ORHCOCIORROCIRIIHIOHHHIRIOHROC.IRHOORHHHHOHCCCHORHCICHIIHHCII());
      var1.addProperty("sortIndex", this.HHIOHHRIICIHCHRCOIOIOOORRRCICI);
      if (this.ROHRHIRCRCCHROCCHOHIOOICRHRHIO != null) {
         var1.addProperty("groupId", this.ROHRHIRCRCCHROCCHOHIOOICRHRHIO.getId().toString());
      }

      var1.addProperty("addedAt", OCOIRIOIHHHOOIRICRIOCRORIIOROI.CHROIIOOOOICOOOROICIRHHOOORHHR(this.ICICOHRRCCIOOCOCROIIIOIRCIROCH));
      return var1;
   }

   @Subst("dimensionName")
   public static String ROHRRROHHICRHHICOHOCHIRHCRHHIR(String var0) {
      var0 = OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().RRRHRHICRHOCRRIIROORCHRHOICHCO(var0);
      return var0.contains(":") ? WordUtils.capitalizeFully(var0.substring(var0.indexOf(58) + 1).replace('_', ' ')) : var0;
   }

   @Generated
   private static double HCOOHIRORIHOROIRIOIIHRCRIIIHCH() {
      return -1.0;
   }

   @Generated
   private static String HRRCCOOOOCIIORIIROCIRICHIOHRCI() {
      return "";
   }

   @Generated
   private static int CHIHOIHHIOOOICICIIHRCHRIIOCCRR() {
      return -999;
   }

   @Generated
   private static CRRRHIIOROHIIOHRHHHRHOHIHCROHC HICCRHCCCCRIHIOCHIOIOHRCHHCIIR() {
      return CRRRHIIOROHIIOHRHHHRHOHIHCROHC.NONE;
   }

   @Generated
   private static boolean OOROICCRRHCOCHCOHHRCCROHOICRHI() {
      return false;
   }

   @Generated
   private static boolean CICCIROOCIOIIORRRHHHHHHRIRRRIC() {
      return false;
   }

   @Generated
   private static boolean CICICIOHICHIICHOOIHCIRCCCRHRRO() {
      return true;
   }

   @Generated
   private static boolean OHHROIOIIHRRHCIIOIRHOROCHHORCC() {
      return false;
   }

   @Generated
   private static boolean CIOIRRCHICOCIICRRIORRORRIICIRC() {
      return true;
   }

   @Generated
   private static long OIORRRORCOIHIHRCRHOIRCCROICORO() {
      return System.currentTimeMillis();
   }

   @Generated
   private static int ICRRORICHHHOROIROHOHIHRIOICIHC() {
      return -1;
   }

   @Generated
   private static int OOHROIOICICCOOHHIRHHOOOCOHROII() {
      return -1;
   }

   @Generated
   private static WaypointDisplayOptions CIOICHIOCIROOOHRICHRRCHHRORROO() {
      return WaypointDisplayOptions.HIHOOHHRCCHRROHROIRCCROCIIOORO;
   }

   @Generated
   public static Waypoint.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HCICOORORIORHIOHRRHCCOOOICIOCR() {
      return new Waypoint.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC();
   }

   @Generated
   public void HCHOIHIRCROIOHHRHIOIOIOORRRIRC(double var1) {
      this.distance = var1;
   }

   @Generated
   public void setName(@NonNull String var1) {
      if (var1 == null) {
         throw new NullPointerException("name is marked non-null but is null");
      }

      this.name = var1;
   }

   @Generated
   public void COCIOCRRHIIRIROIHICIROOIIHCHIR(@NonNull COCRHOOHOCCIIRORRHHCRCHOHHCHCI var1) {
      if (var1 == null) {
         throw new NullPointerException("location is marked non-null but is null");
      }

      this.HIHRCOIROCOROOCHIHRIRIOCIRIIOO = var1;
   }

   @Generated
   public void OHCHCIIRRHCIOICIRRHHCRICOHCIOO(@NonNull String var1) {
      if (var1 == null) {
         throw new NullPointerException("world is marked non-null but is null");
      }

      this.world = var1;
   }

   @Generated
   public void CHRHRRCRCRORROCROOOCOOCHIOHOHO(int var1) {
      this.dimension = var1;
   }

   @Generated
   public void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(CRRRHIIOROHIIOHRHHHRHOHIHCROHC var1) {
      this.IICIHRORORIOCIRCCHRIRCRIHIOCCC = var1;
   }

   @Generated
   public void ORIIIROHHCIROHHRIRRHOIROOCOICO(boolean var1) {
      this.RHHIOORIOIRCIOOOCHHCHOCHROOCHI = var1;
   }

   @Generated
   public void OHCHCIIRRHCIOICIRRHHCRICOHCIOO(boolean var1) {
      this.HHICHHOIHOOIHOOOCIRCCRCRIIHOCR = var1;
   }

   @Generated
   public void CHOCHCRIRRCCRHCIHOHRHORORCCICC(@Nullable String var1) {
      this.CHIIOHROHRHICRRHRRRHRCCRCOHOOO = var1;
   }

   @Generated
   public void setVisible(boolean var1) {
      this.visible = var1;
   }

   @Generated
   public void CHCCRIHCHHCOIOCHICOIIRIRCRRRCC(boolean var1) {
      this.HIOHCCHRRICCCRROCIIRROIHOIIOCI = var1;
   }

   @Generated
   public void RHOHOHIRCCOIIRIRIHOROIIOCCRHHC(@NonNull String var1) {
      if (var1 == null) {
         throw new NullPointerException("server is marked non-null but is null");
      }

      this.server = var1;
   }

   @Generated
   public void OHHIIRHIHORROIHCOCCRIHCRRHRCHC(boolean var1) {
      this.HOHHOIOHRHHHHCCOHCOHRHCORRCHOO = var1;
   }

   @Generated
   public void IIOCHICCOCIOOHOOIRIROHRHHIOIHH(long var1) {
      this.ICICOHRRCCIOOCOCROIIIOIRCIROCH = var1;
   }

   @Generated
   public void HIHCRHHRRCCOOCIRHHOROHRROOIHCO(int var1) {
      this.HHIOHHRIICIHCHRCOIOIOOORRRCICI = var1;
   }

   @Generated
   public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(@Nullable WaypointGroup var1) {
      this.ROHRHIRCRCCHROCCHOHIOOICRHRHIO = var1;
   }

   @Generated
   public void ICRRCCIHHHOCCCHCHHOICHRRHRIROR(int var1) {
      this.ICIHOROHIROHRIOCOHCICCCOIIHCCI = var1;
   }

   @Generated
   public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(WaypointDisplayOptions var1) {
      this.ORHCOCIORROCIRIIHIOHHHIRIOHROC = var1;
   }

   @Generated
   public double getDistance() {
      return this.distance;
   }

   @NonNull
   @Generated
   public String getName() {
      return this.name;
   }

   @NonNull
   @Generated
   public COCRHOOHOCCIIRORRHHCRCHOHHCHCI RROROHIROIIHRCICHHRHICOOROCCCH() {
      return this.HIHRCOIROCOROOCHIHRIRIOCIRIIOO;
   }

   @NonNull
   @Generated
   public String getWorld() {
      return this.world;
   }

   @Generated
   public int getDimension() {
      return this.dimension;
   }

   @Generated
   public CRRRHIIOROHIIOHRHHHRHOHIHCROHC RHICIIOCROHROHIROIOOCIIHIHROCI() {
      return this.IICIHRORORIOCIRCCHRIRCRIHIOCCC;
   }

   @Generated
   public boolean ORROCOCIOHORHOIRICORHIIOHHIHHO() {
      return this.RHHIOORIOIRCIOOOCHHCHOCHROOCHI;
   }

   @Generated
   public boolean HCIHCCIHHIOCRCIIIIIICCIOCOHRRC() {
      return this.HHICHHOIHOOIHOOOCIRCCRCRIIHOCR;
   }

   @Nullable
   @Generated
   public String OOOIRHOOHIHHRIRCOIHRIIIOHHRIIC() {
      return this.CHIIOHROHRHICRRHRRRHRCCRCOHOOO;
   }

   @Generated
   public boolean isVisible() {
      return this.visible;
   }

   @Generated
   public boolean RCHCIOCHRIOIORIOCOICIRHHOOIRIR() {
      return this.HIOHCCHRRICCCRROCIIRROIHOIIOCI;
   }

   @NonNull
   @Generated
   public String getServer() {
      return this.server;
   }

   @Generated
   public boolean CHHCIHOCCIRIIOICROOCRHHCRHRHHR() {
      return this.HOHHOIOHRHHHHCCOHCOHRHCORRCHOO;
   }

   @Generated
   public long HIOCCCRIOOOHCIRCRHIOCCHROOOCIR() {
      return this.ICICOHRRCCIOOCOCROIIIOIRCIROCH;
   }

   @Generated
   public int RRHOHCIOIHHCIIRRORRHCOHCOROOOI() {
      return this.HHIOHHRIICIHCHRCOIOIOOORRRCICI;
   }

   @Nullable
   @Generated
   public WaypointGroup CHCICCRROICIRICOIIIOHCICCCIHIH() {
      return this.ROHRHIRCRCCHROCCHOHIOOICRHRHIO;
   }

   @Generated
   public int IRCIIRHRIHCICCIOHCCOCCRIIHHRHO() {
      return this.ICIHOROHIROHRIOCOHCICCCOIIHCCI;
   }

   @Generated
   public WaypointDisplayOptions HROICCRIHOICROORCIOHIHIRHROHII() {
      return this.ORHCOCIORROCIRIIHIOHHHIRIOHROC;
   }

   @Generated
   @Override
   public String toString() {
      return "Waypoint(distance="
         + this.getDistance()
         + ", name="
         + this.getName()
         + ", location="
         + this.RROROHIROIIHRCICHHRHICOOROCCCH()
         + ", world="
         + this.getWorld()
         + ", dimension="
         + this.getDimension()
         + ", skyBlockLocation="
         + this.RHICIIOCROHROHIROIOOCIIHIHROCI()
         + ", isSkyBlockWaypoint="
         + this.ORROCOCIOHORHOIRICORHIIOHHIHHO()
         + ", isDeathWaypoint="
         + this.HCIHCCIHHIOCRCIIIIIICCIOCOHRRC()
         + ", customDimensionKey="
         + this.OOOIRHOOHIHHRIRCOIHRIIIOHHRIIC()
         + ", visible="
         + this.isVisible()
         + ", forced="
         + this.RCHCIOCHRIOIORIOCOICIRHHOOIRIR()
         + ", server="
         + this.getServer()
         + ", handledByServer="
         + this.CHHCIHOCCIRIIOICROOCRHHCRHRHHR()
         + ", addedAtMs="
         + this.HIOCCCRIOOOHCIRCRHIOCCHROOOCIR()
         + ", sortIndex="
         + this.RRHOHCIOIHHCIIRRORRHCOHCOROOOI()
         + ", group="
         + this.CHCICCRROICIRICOIIIOHCICCCIHIH()
         + ", groupIndex="
         + this.IRCIIRHRIHCICCIOHCCOCCRIIHHRHO()
         + ", renderConfig="
         + this.HROICCRIHOICROORCIOHIHIRHROHII()
         + ")";
   }

   @Generated
   public Waypoint(
      double var1,
      @NonNull String var3,
      @NonNull COCRHOOHOCCIIRORRHHCRCHOHHCHCI var4,
      @NonNull String var5,
      int var6,
      CRRRHIIOROHIIOHRHHHRHOHIHCROHC var7,
      boolean var8,
      boolean var9,
      @Nullable String var10,
      boolean var11,
      boolean var12,
      @NonNull String var13,
      boolean var14,
      long var15,
      int var17,
      @Nullable WaypointGroup var18,
      int var19,
      WaypointDisplayOptions var20
   ) {
      if (var3 == null) {
         throw new NullPointerException("name is marked non-null but is null");
      }

      if (var4 == null) {
         throw new NullPointerException("location is marked non-null but is null");
      }

      if (var5 == null) {
         throw new NullPointerException("world is marked non-null but is null");
      }

      if (var13 == null) {
         throw new NullPointerException("server is marked non-null but is null");
      }

      this.distance = var1;
      this.name = var3;
      this.HIHRCOIROCOROOCHIHRIRIOCIRIIOO = var4;
      this.world = var5;
      this.dimension = var6;
      this.IICIHRORORIOCIRCCHRIRCRIHIOCCC = var7;
      this.RHHIOORIOIRCIOOOCHHCHOCHROOCHI = var8;
      this.HHICHHOIHOOIHOOOCIRCCRCRIIHOCR = var9;
      this.CHIIOHROHRHICRRHRRRHRCCRCOHOOO = var10;
      this.visible = var11;
      this.HIOHCCHRRICCCRROCIIRROIHOIIOCI = var12;
      this.server = var13;
      this.HOHHOIOHRHHHHCCOHCOHRHCORRCHOO = var14;
      this.ICICOHRRCCIOOCOCROIIIOIRCIROCH = var15;
      this.HHIOHHRIICIHCHRCOIOIOOORRRCICI = var17;
      this.ROHRHIRCRCCHROCCHOHIOOICRHRHIO = var18;
      this.ICIHOROHIROHRIOCOHCICCCOIIHCCI = var19;
      this.ORHCOCIORROCIRIIHIOHHHIRIOHROC = var20;
   }

   @Generated
   public Waypoint() {
      this.distance = HCOOHIRORIHOROIRIOIIHRCRIIIHCH();
      this.name = HRRCCOOOOCIIORIIROCIRICHIOHRCI();
      this.dimension = CHIHOIHHIOOOICICIIHRCHRIIOCCRR();
      this.IICIHRORORIOCIRCCHRIRCRIHIOCCC = HICCRHCCCCRIHIOCHIOIOHRCHHCIIR();
      this.RHHIOORIOIRCIOOOCHHCHOCHROOCHI = OOROICCRRHCOCHCOHHRCCROHOICRHI();
      this.HHICHHOIHOOIHOOOCIRCCRCRIIHOCR = CICCIROOCIOIIORRRHHHHHHRIRRRIC();
      this.visible = CICICIOHICHIICHOOIHCIRCCCRHRRO();
      this.HIOHCCHRRICCCRROCIIRROIHOIIOCI = OHHROIOIIHRRHCIIOIRHOROCHHORCC();
      this.HOHHOIOHRHHHHCCOHCOHRHCORRCHOO = CIOIRRCHICOCIICRRIORRORRIICIRC();
      this.ICICOHRRCCIOOCOCROIIIOIRCIROCH = OIORRRORCOIHIHRCRHOIRCCROICORO();
      this.HHIOHHRIICIHCHRCOIOIOOORRRCICI = ICRRORICHHHOROIROHOHIHRIOICIHC();
      this.ICIHOROHIROHRIOCOHCICCCOIIHCCI = OOHROIOICICCOOHHIRHHOOOCOHROII();
      this.ORHCOCIORROCIRIIHIOHHHIRIOHROC = CIOICHIOCIROOOHRICHRRCHHRORROO();
   }

   @Generated
   public static class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
      @Generated
      private boolean IRCHCORCIHHICHHCIHORORIHROIIOR;
      @Generated
      private double CCCOOICOOIICHCHOCIOHIOOOORCRII;
      @Generated
      private boolean HIROOICRRIOOOCRRRHHHOHHHCIHIOC;
      @Generated
      private String ROCORCOIHHROIICCOCHIIOCCIIOCHR;
      @Generated
      private COCRHOOHOCCIIRORRHHCRCHOHHCHCI HIHRCOIROCOROOCHIHRIRIOCIRIIOO;
      @Generated
      private String world;
      @Generated
      private boolean ROHIORRCRIIHCCHHOIHOHICCCOHRHH;
      @Generated
      private int OHOHIROOCOIOROCCORHHIRRHHHOHRC;
      @Generated
      private boolean OIOHCRIHIICHIIHIIHHOOCCROCCIRH;
      @Generated
      private CRRRHIIOROHIIOHRHHHRHOHIHCROHC COHOIIHRIOIHRHORRRORCHOOIRHOHO;
      @Generated
      private boolean HCOHRRIICORHHHOHRORCOIOCHROOCR;
      @Generated
      private boolean OIHRCOIOROOIIHRCCICRCIIRCIROCR;
      @Generated
      private boolean RIRHCOIOIIOCORRCCOCIHCOOCIHCRC;
      @Generated
      private boolean IHCCICRCICROIIOICHIHIOHOIORHIR;
      @Generated
      private String CHIIOHROHRHICRRHRRRHRCCRCOHOOO;
      @Generated
      private boolean CIHIIORIIHHRHRRHCROIHHHOHCHIIR;
      @Generated
      private boolean CRORCRICOCICCIRCOROIHIRHIHOOCI;
      @Generated
      private boolean OCICHCHIHHCCHIHIRHOCCIHOHRCOCR;
      @Generated
      private boolean CHHCRICHRIRHCORICORRIOHRIIRHRO;
      @Generated
      private String server;
      @Generated
      private boolean IOICOIRICCRHHRRHHOOHIIOHOHHROI;
      @Generated
      private boolean CCOHHHRIHHHCCICHROORRCHORIIRII;
      @Generated
      private boolean IRRCCCRCHHOHRCHCHRHRIIHCRROICH;
      @Generated
      private long OIHICRCHOOICRICIIOHOIRICIHROHI;
      @Generated
      private boolean RRHCCCOHHCOIORIORCIHCICHOCOIRH;
      @Generated
      private int CHIHHICRIIOHRHRHRCICHCOHRIICRO;
      @Generated
      private WaypointGroup ROHRHIRCRCCHROCCHOHIOOICRHRHIO;
      @Generated
      private boolean CROHHIOHOOHIRCHHIHHOHCHHCOCRRO;
      @Generated
      private int HCRCOCCCRRCRHHIIHOHRHOOIORRRIC;
      @Generated
      private boolean IORIRRRHCOCOCIRCROHIHROOCOIHII;
      @Generated
      private WaypointDisplayOptions CCIROROICOROIHIICCHRHCCRIHOCCI;

      @Generated
      CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
      }

      @Generated
      public Waypoint.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HHRORCOIORCORROCIRORIIOROOCOHC(double var1) {
         this.CCCOOICOOIICHCHOCIOHIOOOORCRII = var1;
         this.IRCHCORCIHHICHHCIHORORIHROIIOR = true;
         return this;
      }

      @Generated
      public Waypoint.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RHOCRHCCCHRHRCCHIRRROOHHIICHHO(@NonNull String var1) {
         if (var1 == null) {
            throw new NullPointerException("name is marked non-null but is null");
         }

         this.ROCORCOIHHROIICCOCHIIOCCIIOCHR = var1;
         this.HIROOICRRIOOOCRRRHHHOHHHCIHIOC = true;
         return this;
      }

      @Generated
      public Waypoint.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(@NonNull COCRHOOHOCCIIRORRHHCRCHOHHCHCI var1) {
         if (var1 == null) {
            throw new NullPointerException("location is marked non-null but is null");
         }

         this.HIHRCOIROCOROOCHIHRIRIOCIRIIOO = var1;
         return this;
      }

      @Generated
      public Waypoint.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OHIHHCRIHHOROCHIIICHCRIRROORII(@NonNull String var1) {
         if (var1 == null) {
            throw new NullPointerException("world is marked non-null but is null");
         }

         this.world = var1;
         return this;
      }

      @Generated
      public Waypoint.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HCHOROIRRCCORHROCICIRIIROCHCHR(int var1) {
         this.OHOHIROOCOIOROCCORHHIRRHHHOHRC = var1;
         this.ROHIORRCRIIHCCHHOIHOHICCCOHRHH = true;
         return this;
      }

      @Generated
      public Waypoint.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC ICOIIRIRRICCHHCCHRIHCHIROCOOHO(CRRRHIIOROHIIOHRHHHRHOHIHCROHC var1) {
         this.COHOIIHRIOIHRHORRRORCHOOIRHOHO = var1;
         this.OIOHCRIHIICHIIHIIHHOOCCROCCIRH = true;
         return this;
      }

      @Generated
      public Waypoint.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CCRHRCHCHRROCRRCRIICHCHRRHRRRH(boolean var1) {
         this.OIHRCOIOROOIIHRCCICRCIIRCIROCR = var1;
         this.HCOHRRIICORHHHOHRORCOIOCHROOCR = true;
         return this;
      }

      @Generated
      public Waypoint.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HIROCRRRRIOROOOCOHRIHICHCIRRIC(boolean var1) {
         this.IHCCICRCICROIIOICHIHIOHOIORHIR = var1;
         this.RIRHCOIOIIOCORRCCOCIHCOOCIHCRC = true;
         return this;
      }

      @Generated
      public Waypoint.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC ICHIOHHHICCICOHIRCCRCIIHCCCRRO(@Nullable String var1) {
         this.CHIIOHROHRHICRRHRRRHRCCRCOHOOO = var1;
         return this;
      }

      @Generated
      public Waypoint.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC HRRIOCCRRHOHIRHCIHIRHHHRIORRCR(boolean var1) {
         this.CRORCRICOCICCIRCOROIHIRHIHOOCI = var1;
         this.CIHIIORIIHHRHRRHCROIHHHOHCHIIR = true;
         return this;
      }

      @Generated
      public Waypoint.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IIROHCHIHCHRRIHCCHHHRIHIHICRII(boolean var1) {
         this.CHHCRICHRIRHCORICORRIOHRIIRHRO = var1;
         this.OCICHCHIHHCCHIHIRHOCCIHOHRCOCR = true;
         return this;
      }

      @Generated
      public Waypoint.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OOCICCRCRHCIHCCOHCOCHOIIHRICOH(@NonNull String var1) {
         if (var1 == null) {
            throw new NullPointerException("server is marked non-null but is null");
         }

         this.server = var1;
         return this;
      }

      @Generated
      public Waypoint.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IICRCIROHRRHRCCHOOOCCRHCRRRCRH(boolean var1) {
         this.CCOHHHRIHHHCCICHROORRCHORIIRII = var1;
         this.IOICOIRICCRHHRRHHOOHIIOHOHHROI = true;
         return this;
      }

      @Generated
      public Waypoint.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC RROCCHHCCCHHOOHOIIHHHRRICIROHO(long var1) {
         this.OIHICRCHOOICRICIIOHOIRICIHROHI = var1;
         this.IRRCCCRCHHOHRCHCHRHRIIHCRROICH = true;
         return this;
      }

      @Generated
      public Waypoint.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC CROCIIIIHCOHCRHOOCIHCOCRIOHOIR(int var1) {
         this.CHIHHICRIIOHRHRHRCICHCOHRIICRO = var1;
         this.RRHCCCOHHCOIORIORCIHCICHOCOIRH = true;
         return this;
      }

      @Generated
      public Waypoint.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(@Nullable WaypointGroup var1) {
         this.ROHRHIRCRCCHROCCHOHIOOICRHRHIO = var1;
         return this;
      }

      @Generated
      public Waypoint.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC IRRRICRICIOHRRICOROHRIRIHRIOOI(int var1) {
         this.HCRCOCCCRRCRHHIIHOHRHOOIORRRIC = var1;
         this.CROHHIOHOOHIRCHHIHHOHCHHCOCRRO = true;
         return this;
      }

      @Generated
      public Waypoint.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(WaypointDisplayOptions var1) {
         this.CCIROROICOROIHIICCHRHCCRIHOCCI = var1;
         this.IORIRRRHCOCOCIRCROHIHROOCOIHII = true;
         return this;
      }

      @Generated
      public Waypoint CIOOORRIHCCCOHOROICOCHHRRCHHOO() {
         double var1 = this.CCCOOICOOIICHCHOCIOHIOOOORCRII;
         if (!this.IRCHCORCIHHICHHCIHORORIHROIIOR) {
            var1 = Waypoint.HCOOHIRORIHOROIRIOIIHRCRIIIHCH();
         }

         String var3 = this.ROCORCOIHHROIICCOCHIIOCCIIOCHR;
         if (!this.HIROOICRRIOOOCRRRHHHOHHHCIHIOC) {
            var3 = Waypoint.HRRCCOOOOCIIORIIROCIRICHIOHRCI();
         }

         int var4 = this.OHOHIROOCOIOROCCORHHIRRHHHOHRC;
         if (!this.ROHIORRCRIIHCCHHOIHOHICCCOHRHH) {
            var4 = Waypoint.CHIHOIHHIOOOICICIIHRCHRIIOCCRR();
         }

         CRRRHIIOROHIIOHRHHHRHOHIHCROHC var5 = this.COHOIIHRIOIHRHORRRORCHOOIRHOHO;
         if (!this.OIOHCRIHIICHIIHIIHHOOCCROCCIRH) {
            var5 = Waypoint.HICCRHCCCCRIHIOCHIOIOHRCHHCIIR();
         }

         boolean var6 = this.OIHRCOIOROOIIHRCCICRCIIRCIROCR;
         if (!this.HCOHRRIICORHHHOHRORCOIOCHROOCR) {
            var6 = Waypoint.OOROICCRRHCOCHCOHHRCCROHOICRHI();
         }

         boolean var7 = this.IHCCICRCICROIIOICHIHIOHOIORHIR;
         if (!this.RIRHCOIOIIOCORRCCOCIHCOOCIHCRC) {
            var7 = Waypoint.CICCIROOCIOIIORRRHHHHHHRIRRRIC();
         }

         boolean var8 = this.CRORCRICOCICCIRCOROIHIRHIHOOCI;
         if (!this.CIHIIORIIHHRHRRHCROIHHHOHCHIIR) {
            var8 = Waypoint.CICICIOHICHIICHOOIHCIRCCCRHRRO();
         }

         boolean var9 = this.CHHCRICHRIRHCORICORRIOHRIIRHRO;
         if (!this.OCICHCHIHHCCHIHIRHOCCIHOHRCOCR) {
            var9 = Waypoint.OHHROIOIIHRRHCIIOIRHOROCHHORCC();
         }

         boolean var10 = this.CCOHHHRIHHHCCICHROORRCHORIIRII;
         if (!this.IOICOIRICCRHHRRHHOOHIIOHOHHROI) {
            var10 = Waypoint.CIOIRRCHICOCIICRRIORRORRIICIRC();
         }

         long var11 = this.OIHICRCHOOICRICIIOHOIRICIHROHI;
         if (!this.IRRCCCRCHHOHRCHCHRHRIIHCRROICH) {
            var11 = Waypoint.OIORRRORCOIHIHRCRHOIRCCROICORO();
         }

         int var13 = this.CHIHHICRIIOHRHRHRCICHCOHRIICRO;
         if (!this.RRHCCCOHHCOIORIORCIHCICHOCOIRH) {
            var13 = Waypoint.ICRRORICHHHOROIROHOHIHRIOICIHC();
         }

         int var14 = this.HCRCOCCCRRCRHHIIHOHRHOOIORRRIC;
         if (!this.CROHHIOHOOHIRCHHIHHOHCHHCOCRRO) {
            var14 = Waypoint.OOHROIOICICCOOHHIRHHOOOCOHROII();
         }

         WaypointDisplayOptions var15 = this.CCIROROICOROIHIICCHRHCCRIHOCCI;
         if (!this.IORIRRRHCOCOCIRCROHIHROOCOIHII) {
            var15 = Waypoint.CIOICHIOCIROOOHRICHRRCHHRORROO();
         }

         return new Waypoint(
            var1,
            var3,
            this.HIHRCOIROCOROOCHIHRIRIOCIRIIOO,
            this.world,
            var4,
            var5,
            var6,
            var7,
            this.CHIIOHROHRHICRRHRRRHRCCRCOHOOO,
            var8,
            var9,
            this.server,
            var10,
            var11,
            var13,
            this.ROHRHIRCRCCHROCCHOHIOOICRHRHIO,
            var14,
            var15
         );
      }

      @Generated
      @Override
      public String toString() {
         return "Waypoint.WaypointBuilder(distance$value="
            + this.CCCOOICOOIICHCHOCIOHIOOOORCRII
            + ", name$value="
            + this.ROCORCOIHHROIICCOCHIIOCCIIOCHR
            + ", location="
            + this.HIHRCOIROCOROOCHIHRIRIOCIRIIOO
            + ", world="
            + this.world
            + ", dimension$value="
            + this.OHOHIROOCOIOROCCORHHIRRHHHOHRC
            + ", skyBlockLocation$value="
            + this.COHOIIHRIOIHRHORRRORCHOOIRHOHO
            + ", isSkyBlockWaypoint$value="
            + this.OIHRCOIOROOIIHRCCICRCIIRCIROCR
            + ", isDeathWaypoint$value="
            + this.IHCCICRCICROIIOICHIHIOHOIORHIR
            + ", customDimensionKey="
            + this.CHIIOHROHRHICRRHRRRHRCCRCOHOOO
            + ", visible$value="
            + this.CRORCRICOCICCIRCOROIHIRHIHOOCI
            + ", forced$value="
            + this.CHHCRICHRIRHCORICORRIOHRIIRHRO
            + ", server="
            + this.server
            + ", handledByServer$value="
            + this.CCOHHHRIHHHCCICHROORRCHORIIRII
            + ", addedAtMs$value="
            + this.OIHICRCHOOICRICIIOHOIRICIHROHI
            + ", sortIndex$value="
            + this.CHIHHICRIIOHRHRHRCICHCOHRIICRO
            + ", group="
            + this.ROHRHIRCRCCHROCCHOHIOOICRHRHIO
            + ", groupIndex$value="
            + this.HCRCOCCCRRCRHHIIHOHRHOOIORRRIC
            + ", renderConfig$value="
            + this.CCIROROICOROIHIICCHRHCCRIHOCCI
            + ")";
      }
   }
}
