package recovered.nativegui.waypoints;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.moonsworth.webosr.javascript.CallbackJS;
import java.util.Optional;
import org.jetbrains.annotations.Nullable;

public class WaypointDataCallbacks
   implements com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC {
   @CallbackJS("updateWaypointSortIndexes")
   public static void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(WaypointDataCallbacks.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC[] var0) {
      for (WaypointDataCallbacks.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var4 : var0) {
         HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(var4.IICOCHCICOCHROHHIHHHRCOICHOIHC, var4.OOOIRORICRHROICHHRIRCIOCORRRCR, var4.HICIRIRIHRIHRCIIICOCHRIHICCHOH)
            .ifPresent(var1 -> var1.HIHCRHHRRCCOOCIRHHOROHRROOIHCO(var4.IORRCRROCICHORCCHROROOOIIICORH));
      }

      com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
         .IOIIOOIRRROHOCHOOROIHRHHCOHOIO()
         .OOCORORCRICIHCCHIHCIRIIROCRCHR();
   }

   @CallbackJS("setActiveSortIndex")
   public static void IOOIRIRICCIHRCHRIRIROHIRHICROH(Integer var0) {
      com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
         .IOIIOOIRRROHOCHOOROIHRHHCOHOIO()
         .HIHCRHHRRCCOOCIRHHOROHRROOIHCO(var0);
   }

   private static Optional<Waypoint> HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(String var0, String var1, String var2) {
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

   public record CIOOHHCHIIHOOIIRRIIHHRCOICOIOC() {
      @SerializedName("server")
      private final String IICOCHCICOCHROHHIHHHRCOICHOIHC;
      @SerializedName("world")
      private final String OOOIRORICRHROICHHRIRCIOCORRRCR;
      @SerializedName("name")
      private final String HICIRIRIHRIHRCIIICOCHRIHICCHOH;
      @SerializedName("sortIndex")
      private final Integer IORRCRROCICHORCCHROROOOIIICORH;

      public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String var1, String var2, String var3, Integer var4) {
         this.IICOCHCICOCHROHHIHHHRCOICHOIHC = var1;
         this.OOOIRORICRHROICHHRIRCIOCORRRCR = var2;
         this.HICIRIRIHRIHRCIIICOCHRIHICCHOH = var3;
         this.IORRCRROCICHORCCHROROOOIIICORH = var4;
      }

      @SerializedName("server")
      public String CCCIHHIHRRHOROCIHHHHOOCCCOHOCI() {
         return this.IICOCHCICOCHROHHIHHHRCOICHOIHC;
      }

      @SerializedName("world")
      public String IRIHOCROCHHHHIRICOOCRCCOHCRRCR() {
         return this.OOOIRORICRHROICHHRIRCIOCORRRCR;
      }

      @SerializedName("name")
      public String name() {
         return this.HICIRIRIHRIHRCIIICOCHRIHICCHOH;
      }

      @SerializedName("sortIndex")
      public Integer ORCRCHCRHROCHRRROICIIORICHHIHR() {
         return this.IORRCRROCICHORCCHROROOOIIICORH;
      }
   }
}
