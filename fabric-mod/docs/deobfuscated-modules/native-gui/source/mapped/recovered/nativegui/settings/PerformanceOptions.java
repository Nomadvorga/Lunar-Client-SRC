package recovered.nativegui.settings;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HRHHIHCRCCIORIOOIIHROOIIRHIOHH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HRIOHIIRHHRHHCRORHHIIIICCRRICC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RRHICHRIRRRCORIIIOICHIOIROCCRO.CCIHRCIHIIRIRCCRORROORHRRRICCC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;
import recovered.nativegui.options.BooleanOption;
import recovered.nativegui.options.EnumOption;
import recovered.nativegui.options.NumberOption;
import recovered.nativegui.options.Option;

public class PerformanceOptions
   extends SettingsSection
   implements HRIIORRRCCIIHRRIOHOHHIHROCIOHI,
   OOOIOHCCCRHHIIRHHIORRIOIRORICO,
   com.moonsworth.lunar.client.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOOIOHCCCRHHIIRHHIORRIOIRORICO {
   private final CRRRHIIOROHIIOHRHHHRHOHIHCROHC RIORHIRICHOHOOIROIRCIHHIIRRCIO = new CRRRHIIOROHIIOHRHHHRHOHIHCROHC();
   private final BooleanOption RRIHHHICRROHRCORICRROROOIIIIOI = new BooleanOption("renderRegions", true);
   private final BooleanOption IHIIRHCCRIORHRRHIHIIICROIOIIIO = new BooleanOption("fastNametags", true);
   private final BooleanOption IHOHRICRHRCOCHOCRIIHRORCCORICI = new BooleanOption("turboEntityMode", true);
   private final EnumOption<PerformanceOptions.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> HHCIIHCOCIRIIRCHCIOIRHIOOIHCCH = new EnumOption<>(
      "lazyChunkLoading", PerformanceOptions.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.MEDIUM
   );
   private final BooleanOption HHIROICORRIOIRCCHCHRHROCORIIHR = new BooleanOption("hudCaching", true);
   private final NumberOption<Integer> IORIOOCRRCHHHRIHHOCOICOCRHROHR = new NumberOption<>("entities", 48, 16, 256);
   private final NumberOption<Integer> HOCORCIOROIHOCOHOHOIHHHOHIICHC = new NumberOption<>("tileEntities", 48, 16, 256);
   private final BooleanOption ICHCOOIRICCRHOHCCCIIHIOCRHCCOH = new BooleanOption("particlePhysics", false);
   private final BooleanOption HRIIOHCHOHCRHROICRHOOIORROHOOR = new BooleanOption("shouldLimitUnfocusedFps", true);
   private final NumberOption<Integer> RROIOIHCHHRIHIOICRCIRIRHOOHHRR = new NumberOption<>("limitFps", 30, 15, 300);
   private final NumberOption<Integer> OORCRIROCHIOIHOOHCHCORCIRRRHHI = new NumberOption<>("menuFpsLimit", 120, 30, 500);
   private final Map<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO, Double> OHCOHHRROHOIOHHICRCHCCRHIIOROR = OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION >= 6
      ? null
      : new ConcurrentHashMap<>();
   private int OCIRRORIOIROIRRHHROOCHOOCICHIO;

   public PerformanceOptions() {
      if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION < 6) {
         this.handle(CCIHRCIHIIRIRCCRORROORHRRRICCC.class, this::OOCOIOIHCHOOHHROIHHRIRHIOCCOHO);
      }
   }

   @Override
   protected void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC var1
   ) {
      var1.OHICCRROROHOORIOHHOIHIHHIRCOHC("turboOptions", var1x -> var1x.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(this.IHOHRICRHRCOCHOCRIIHRORCCORICI))
         .HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(this::HOCHRHRIHIHOOCIRCCHRHCIIOHRHCC);
      var1.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.GENERAL,
         var1x -> {
            var1x.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(this.IHIIRHCCRIORHRRHIHIIICROIOIIIO).ICOIIRIRRICCHHCCHRIHCHIROCOOHO(new int[]{1});
            ((com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)var1x.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(
                     this.RRIHHHICRROHRCORICRROROOIIIIOI
                  )
                  .ROHRORIOICHORHHHCRCIIRRHCCCOIR(new String[]{"optifine"}))
               .OCHOHCIHCCICROHHRRHCCOCIIRHRHI(1);
            var1x.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(this.HHCIIHCOCIRIIRCHCIOIRHIOOIHCCH).HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(new String[]{"sodium"});
            var1x.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(
               this.HHIROICORRIOIRCCHCHRHROCORIIHR,
               this.HRIIOHCHOHCRHROICRHOOIORROHOOR,
               this.RROIOIHCHHRIHIOICRCIRIRHOOHHRR,
               this.OORCRIROCHIOIHOOHCHCORCIRRRHHI,
               this.ICHCOOIRICCRHOHCCCIIHIOCRHCCOH
            );
         }
      );
      var1.OHICCRROROHOORIOHHOIHIHHIRCOHC("entityOptions", var1x -> {
         var1x.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(this.IORIOOCRRCHHHRIHHOCOICOCRHROHR).OCCOHCRHRCIIHHRORHHCHCHOHCIRIR();
         var1x.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(this.HOCORCIOROIHOCOHOHOIHHHOHIICHC);
      });
      this.IHOHRICRHRCOCHOCRIIHRORCCORICI.HRIOHIIRHHRHHCRORHHIIIICCRRICC(var1x -> {
         if (!this.HOCHRHRIHIHOOCIRCCHRHCIIOHRHCC()) {
            OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().RHHRCROHORHHOCHCIIOOOHRRHHCIIR().OIHOHIIHIRICCOIIHICHCHRRHRCIRR(var1x);
         }
      });
      this.IHIIRHCCRIORHRRHIHIIICROIOIIIO.HRIOHIIRHHRHHCRORHHIIIICCRRICC(var0 -> {
         if (!var0) {
            OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().RROHICRRCCIOCCCIOHOHHHIRORHORO().onDisable();
         }
      });
      this.RRIHHHICRROHRCORICRROROOIIIIOI.HRIOHIIRHHRHHCRORHHIIIICCRRICC(var0 -> {
         if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION >= 1) {
            com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHHIIRHIHORROIHCOCCRIHCRRHRCHC().ifPresent(var1x -> {
               boolean var2 = var1x.getConfig().getRenderRegions();
               if (var2 != var0) {
                  var1x.getConfig().setRenderRegions(var0);
                  var1x.getConfig().updateLevelRenderer();
               }
            });
         }
      });
   }

   @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(max = 5)
   public boolean IIHCHIIHCOIICRRCIOCOIRHHHHHRHR(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var1) {
      if (var1 != OCCCRIOCCCOCOHHROCOICRIIHCICIC.CCIHIHOOROCICIHIOIHCRHHRIHCORH()
         && !(
            var1 instanceof com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC
         )) {
         if (com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getMinecraftVersion()
               != com.moonsworth.lunar.RHRIIIOICIOOICOHOIHHIIRORHORIR.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.IOOHHIHIRCOIRRCRROCHIOHIHHRCCH
            || !(var1 instanceof HCOOHOOCIIIHOICIOCHCOCCOIIIIIH)
               && !(var1 instanceof com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.RRHICHRIRRRCORIIIOICHIOIROCCRO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI)) {
            double var2 = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getRenderViewEntity().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1);
            float var4 = this.IORIOOCRRCHHHRIHHOCOICOCRHROHR.get().intValue();
            return !(var2 > var4 * var4);
         } else {
            return true;
         }
      } else {
         return true;
      }
   }

   @com.moonsworth.lunar.ichor.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(max = 5)
   public boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var1, double var2, double var4, double var6) {
      if (var1 == null) {
         return true;
      }

      double var8 = var2 * var2 + var4 * var4 + var6 * var6;
      float var10 = this.IORIOOCRRCHHHRIHHOCOICOCRHROHR.get().intValue();
      return !(var8 > var10 * var10);
   }

   public boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      @Nullable OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var1,
      com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var2
   ) {
      com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HHRORCOIORCORROCIRORIIOROOCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC var3 = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC()
         .HCHOCOCCCICHICOCHCCCORIOOHCIRI()
         .HCCCHHRHRCCRHROICCCIHHRIOOORRC();
      if (var2
            == com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HOCCCHCIRCORHRCCHCCORIICCROIRO()
               .IOHCRHOCHHHROCICCROHIHRRIHRRHH()
         && var3.OCIRRIIROOHRCOIROHOIIRCOOOCHRR()) {
         return false;
      }

      if (var3.ICCOORRIHCCROORCCOCCHIIIRHCRIO() && var2 != null && var2.bridge$isSkull()) {
         return false;
      }

      if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION >= 6) {
         return true;
      }

      if (var1 == null) {
         return false;
      }

      Double var4 = this.OHCOHHRROHOIOHHICRCHCCRHIIOROR
         .computeIfAbsent(
            var1,
            var0 -> {
               HRIOHIIRHHRHHCRORHHIIIICCRRICC var1x = var0.bridge$getPos();
               return OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII()
                  .bridge$getRenderViewEntity()
                  .CRIHCRIRROOHHOHCCHOCIICHHIRRHR(var1x.bridge$getX(), var1x.bridge$getY(), var1x.bridge$getZ());
            }
         );
      float var5 = this.HOCORCIOROIHOCOHOHOIHHHOHIICHC.get().intValue();
      return !(var4 > var5 * var5);
   }

   public boolean HOCHRHRIHIHOOCIRCCHRHCIIOHRHCC() {
      return OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION < 8
         || com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OHHIIRHIHORROIHCOCCRIHCRRHRCHC().isPresent()
         || !com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.TURBO_ENGINE.isEnabled();
   }

   private void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(CCIHRCIHIIRIRCCRORROORHRRRICCC var1) {
      if (this.OCIRRORIOIROIRRHHROOCHOOCICHIO > 15) {
         this.OHCOHHRROHOIOHHICRCHCCRHIIOROR.clear();
         this.OCIRRORIOIROIRRHHROOCHOOCICHIO = 0;
      }

      this.OCIRRORIOIROIRRHHROOCHOOCICHIO++;
   }

   public String CHHCIHCHCHIIHOCICIICHHCRCOOOOI() {
      return "performance.json";
   }

   @Nullable
   public JsonElement IRHOORHHHHOHCCCHORHCICHIIHHCII() {
      return this.provide();
   }

   public JsonElement provide() {
      JsonArray var1 = new JsonArray(this.getRootOptions().size());

      for (Option var3 : this.getRootOptions()) {
         var1.add(var3.provide());
      }

      return var1;
   }

   @Generated
   public BooleanOption CCOORCRRRIOIRHHOCHCCROROOHCROR() {
      return this.RRIHHHICRROHRCORICRROROOIIIIOI;
   }

   @Generated
   public BooleanOption RIRCOCCIHCIOHCHCRHOCOHHCCRICOH() {
      return this.IHIIRHCCRIORHRRHIHIIICROIOIIIO;
   }

   @Generated
   public BooleanOption CICOCICHHRCORORCRIHHOIIOIOHORR() {
      return this.IHOHRICRHRCOCHOCRIIHRORCCORICI;
   }

   @Generated
   public EnumOption<PerformanceOptions.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> ROHCHHCOROOCRORHOCICOHCCIROIIR() {
      return this.HHCIIHCOCIRIIRCHCIOIRHIOOIHCCH;
   }

   @Generated
   public BooleanOption RCIRRRROIROOCHOCCIHCCCHCRRIOHI() {
      return this.HHIROICORRIOIRCCHCHRHROCORIIHR;
   }

   @Generated
   public NumberOption<Integer> RCROHCORHROCRROHCHOHCOHCORCOHH() {
      return this.IORIOOCRRCHHHRIHHOCOICOCRHROHR;
   }

   @Generated
   public NumberOption<Integer> IOORCHORHOHIIRORHOOHCOOIOCCROO() {
      return this.HOCORCIOROIHOCOHOHOIHHHOHIICHC;
   }

   @Generated
   public BooleanOption HHICRROHOCHCCIIOCROHCCHRRRRROR() {
      return this.ICHCOOIRICCRHOHCCCIIHIOCRHCCOH;
   }

   @Generated
   public BooleanOption CCIROOIHOCRRHORRIHRRHIRHRIRHRI() {
      return this.HRIIOHCHOHCRHROICRHOOIORROHOOR;
   }

   @Generated
   public NumberOption<Integer> OCIOHIIIICIORIRIIHCCHROHHHRCIO() {
      return this.RROIOIHCHHRIHIOICRCIRIRHOOHHRR;
   }

   @Generated
   public NumberOption<Integer> HOOOOHHHIIOHCIOIIOCHOOOCCCORHH() {
      return this.OORCRIROCHIOIHOOHCHCORCIRRRHHI;
   }

   @Generated
   public Map<OOCOIOIHCHOOHHROIHHRIRHIOCCOHO, Double> CHRICIHRHRIRRCIRHORIRRCCOHRROR() {
      return this.OHCOHHRROHOIOHHICRCHCCRHIIOROR;
   }

   @Generated
   public int RIRRCIIHIOOOHRCIHCOOCHHRICRRII() {
      return this.OCIRRORIOIROIRRHHROOCHOOCICHIO;
   }

   @Generated
   public CRRRHIIOROHIIOHRHHHRHOHIHCROHC OIHORHCRHIIHROHCIHIIIICCRIOORI() {
      return this.RIORHIRICHOHOOIROIRCIHHIIRRCIO;
   }

   public enum CIOOHHCHIIHOOIIRRIIHHRCOICOIOC implements COCIOCRRHIIRIROIHICIROOIIHCHIR {
      NORMAL("offVanilla", 1, 2),
      HIGHEST("highest", 2, 6),
      HIGH("high", 5, 3),
      MEDIUM("medium", 10, 1),
      LOW("low", 15, 4),
      EXTREME_LOW("lowest", 30, 5);

      private final String id;
      private final int amount;
      private final int protoId;

      @Override
      public String id() {
         return this.id;
      }

      @Override
      public String toString() {
         return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this.id, new Object[0]);
      }

      @Generated
      CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String var3, int var4, int var5) {
         this.id = var3;
         this.amount = var4;
         this.protoId = var5;
      }

      @Generated
      public int getAmount() {
         return this.amount;
      }

      @Generated
      public int getProtoId() {
         return this.protoId;
      }
   }
}
