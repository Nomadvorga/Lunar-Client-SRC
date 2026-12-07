package recovered.nativegui.settings;

import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.IROOICRHIOHHCHCHOCCRCROCRRCOHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.util.COIRICIRIIORIRCORHOHICHOHHHRHO;
import com.moonsworth.lunar.client.util.CRHICOOOCRHRIIHHOHHCRHICHIHROC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.io.File;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.function.Predicate;
import org.jetbrains.annotations.Contract;
import recovered.nativegui.options.Option;

public abstract class SettingsSection
   extends OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<Option<?>>
   implements OOOIOHCCCRHHIIRHHIORRIOIRORICO,
   CRHICOOOCRHRIIHHOHHCRHICHIHROC {
   public Set<Option<?>> getRootOptions() {
      return this.RCCRRRHIORICCOIIRHCOOHICRHHHOI;
   }

   @Contract("-> new")
   public Set<Option<?>> IROOOHHROICCHORCICOCRCORHIRROH() {
      LinkedHashSet var1 = new LinkedHashSet();

      for (Option var3 : this.RCCRRRHIORICCOIIRHCOOHICRHHHOI) {
         var1.add(var3);
         this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var3, var1x -> {
            var1.add(var1x);
            return false;
         });
      }

      return var1;
   }

   private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Option<?> var1, Predicate<Option<?>> var2) {
      for (Option var4 : var1.getChildren()) {
         if (var2.test(var4)) {
            return;
         }

         this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var4, var2);
      }
   }

   public boolean RIHHCOORHOIOORCHCHICRCHRCIOCIO() {
      return true;
   }

   public void init() {
      super.init();
      this.IOHICCCIICRHRCRRRHROIHCOCIOICI();
   }

   public void close() {
      super.close();
      if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.HIRRCRCOOCOCCIIHOOIOCCIICIRROO() == null) {
         this.HHRCIRORROORRCRIICRRHCROCOHOOH();
      }
   }

   public boolean HHHIRCRIRRRIROICRRRHICRCICOHRI() {
      return false;
   }

   public File ORCHOHHRRIHOOOHIHRRHHOOROIOORR() {
      return this.HHHIRCRIRRRIROICRRRHICRCICOHRI()
         ? new File(COIRICIRIIORIRCORHOHICHOHHHRHO.OCRCHRCCOHHRCHHHCHIORHRIHROHHI, this.CHHCIHCHCHIIHOCICIICHHCRCOOOOI())
         : new File(
            COIRICIRIIORIRCORHOHICHOHHHRHO.OCRCHRCCOHHRCHHHCHIORHRIHROHHI
               + File.separator
               + OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HHOOIRRROIHOCRHHHOICCHCRRRORIR().CRHRIRRCCCOOOHICIIHCIOIORIICOH().getName(),
            this.CHHCIHCHCHIIHOCICIICHHCRCOOOOI()
         );
   }

   private void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(JsonObject var1, boolean var2) {
      boolean var3 = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this, var1) && this.RIHHCOORHOIOORCHCHICRCHRCIOCIO();

      for (Option var5 : this.IROOOHHROICCHORCICOCRCORHIRROH()) {
         if (var2 || !var5.HCHHIHHHCORCORRRCCHROCCIIRIRCH()) {
            try {
               var5.load(var1);
            } catch (Exception var7) {
               var7.printStackTrace();
            }
         }
      }

      if (var3) {
         this.RCCCHHOIROHHRCCHROIRHCOCCCOICO(true);
      }
   }

   public void load(JsonObject var1) {
      this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var1, this.HHHIRCRIRRRIROICRRRHICRCICOHRI());
   }

   private void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(JsonObject var1, boolean var2) {
      var1.addProperty("version", ICOIIRIRRICCHHCCHRIHCHIROCOOHO.IOHHRRIHOHRIRIHCRRRIOOIIORIRIH);

      for (Option var4 : this.IROOOHHROICCHORCICOCRCORHIRROH()) {
         if (var2 || !var4.HCHHIHHHCORCORRRCCHROCCIIRIRCH()) {
            try {
               var4.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var1);
            } catch (Exception var6) {
               var6.printStackTrace();
            }
         }
      }
   }

   public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(JsonObject var1) {
      this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var1, this.HHHIRCRIRRRIROICRRRHICRCICOHRI());
   }

   protected abstract void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CRRRHIIOROHIIOHRHHHRHOHIHCROHC var1);

   protected CRRRHIIOROHIIOHRHHHRHOHIHCROHC RHICIHOOIHORHHHRHOOIIICRHRIHRC() {
      return new CRRRHIIOROHIIOHRHHHRHOHIHCROHC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC::new);
   }

   protected final Set<Option<?>> ROIOOIHCHOICRHIOIICRIIHCOCCORR() {
      return new LinkedHashSet<>();
   }

   public void CIHIRRICOCRIRICRRHHIIIOOOOIIRC() {
      this.getRootOptions().addAll(this.CCRCHCIRICIRCICOIRICICHORRRIII());
   }

   private Set<Option<?>> CCRCHCIRICIRCICOIRICICHORRRIII() {
      CRRRHIIOROHIIOHRHHHRHOHIHCROHC var1 = this.RHICIHOOIHORHHHRHOOIIICRHRIHRC();
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1);
      return CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         var1.ORICOCHHIOCOICHORCIOHRIICOCCRC(),
         var1.HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(
            this.getClass().getSimpleName(),
            com.moonsworth.lunar.client.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RIOHICOHHCOICORRHIRICCOOCIICHC
         ),
         com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.RRHICHRIRRRCORIIIOICHIOIROCCRO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.HRRORHCICICCIOHRCCHHOOOIHOHOCI
            == null,
         null
      );
   }
}
