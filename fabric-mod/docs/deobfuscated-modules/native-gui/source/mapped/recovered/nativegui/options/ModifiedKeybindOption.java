package recovered.nativegui.options;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.COIRICIRIIORIRCORHOHICHOHHHRHO;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import java.util.function.BooleanSupplier;
import lombok.Generated;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.base.NativeScreenAndDraw;
import recovered.nativegui.widgets.ModifiedKeybindRow;
import recovered.nativegui.widgets.OptionRow;

public class ModifiedKeybindOption extends COIRICIRIIORIRCORHOHICHOHHHRHO<HCOOHOOCIIIHOICIOCHCOCCOIIIIIH> {
   public static final Set<ModifiedKeybindOption> COCORRRIRRHHOHCRCOCRCHHCRHHRIH = new HashSet<>();
   private boolean ROCCOHOHROHRRRHROROIIOICHORIOO;

   public ModifiedKeybindOption(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var1,
      OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2
   ) {
      this(null, var1, new HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(false, false, false, var2), true);
   }

   public ModifiedKeybindOption(
      CRRRHIIOROHIIOHRHHHRHOHIHCROHC var1,
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var2,
      OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var3,
      boolean var4,
      boolean var5,
      boolean var6
   ) {
      this(var1, var2, new HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(var4, var5, var6, var3), true);
   }

   public ModifiedKeybindOption(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var1,
      OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2,
      boolean var3,
      boolean var4,
      boolean var5
   ) {
      this(null, var1, new HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(var3, var4, var5, var2), true);
   }

   public ModifiedKeybindOption(
      CRRRHIIOROHIIOHRHHHRHOHIHCROHC var1,
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var2,
      OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var3,
      BooleanSupplier var4
   ) {
      this(var1, var2, new HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(false, false, false, var3), true);
      this.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(var4);
   }

   public ModifiedKeybindOption(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var1,
      OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2,
      BooleanSupplier var3
   ) {
      this(null, var1, new HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(false, false, false, var2), true);
      this.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(var3);
   }

   public ModifiedKeybindOption(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var1,
      OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2,
      BooleanSupplier var3,
      boolean var4
   ) {
      this(null, var1, new HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(false, false, false, var2), var4);
      this.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(var3);
   }

   public ModifiedKeybindOption(
      CRRRHIIOROHIIOHRHHHRHOHIHCROHC var1,
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var2,
      OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var3
   ) {
      this(var1, var2, new HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(false, false, false, var3), true);
   }

   public ModifiedKeybindOption(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var1,
      OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2,
      boolean var3
   ) {
      this(null, var1, new HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(false, false, false, var2), var3);
   }

   public ModifiedKeybindOption(
      CRRRHIIOROHIIOHRHHHRHOHIHCROHC var1,
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var2,
      OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var3,
      boolean var4
   ) {
      this(var1, var2, new HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(false, false, false, var3), var4);
   }

   public ModifiedKeybindOption(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var1,
      HCOOHOOCIIIHOICIOCHCOCCOIIIIIH var2
   ) {
      this(null, var1, var2, true);
   }

   public ModifiedKeybindOption(
      CRRRHIIOROHIIOHRHHHRHOHIHCROHC var1,
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var2,
      HCOOHOOCIIIHOICIOCHCOCCOIIIIIH var3
   ) {
      this(var1, var2, var3, true);
   }

   public ModifiedKeybindOption(
      CRRRHIIOROHIIOHRHHHRHOHIHCROHC var1,
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var2,
      HCOOHOOCIIIHOICIOCHCOCCOIIIIIH var3,
      boolean var4
   ) {
      super(var1, var2, HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.HRICRRRHHOHRIHRRICOCOHHHHOCHHO, var3);
      COCORRRIRRHHOHCRCOCRCHHCRHHRIH.add(this);
      this.ROCCOHOHROHRRRHROROIIOICHORIOO = var4;
   }

   public ModifiedKeybindOption HICHRCIIIRIHIHRICIOIRRHCRHCIHI(boolean var1) {
      this.ROCCOHOHROHRRRHROROIIOICHORIOO = var1;
      return this;
   }

   public ModifiedKeybindOption IOOCROOOCRIHORCCHIIIRIHRRIIIHI() {
      this.get().RHCCHHOHOIRRORIHCOOCHOCORRCHIO(true);
      return this;
   }

   public ModifiedKeybindOption ICORHHCRCCOOIHOHRIORHIIRICIRIH() {
      this.get().OHICIIOCRCHRIHIICOHHRRRHRICCHO(true);
      return this;
   }

   public ModifiedKeybindOption IIORRCIRIIOHCRCICIORHORRHICHRI() {
      this.get().HOOHCIRIHIHIHRHOROHORROHCOROOC(true);
      return this;
   }

   @NotNull
   public String OHHCOCORRICRIIIOORORIOOCOHIHCO() {
      return (
            this.get().RHCRIIICHRROORIIHROROORORCHROI()
               ? "CTRL + "
               : (this.get().HHOIHOHCROHOCIHORICHHCOCRCROII() ? "ALT + " : (this.get().CRHCRRIIIRIIIRORCIRRRROCHHRRRO() ? "SHIFT + " : ""))
         )
         + this.get().ORHHCRHCCHCRRCCCOHHHRCRHHOCRCR().getName();
   }

   @Override
   public OptionRow<?> createRow(GuiComponent var1) {
      return new ModifiedKeybindRow(this, var1);
   }

   @Override
   public boolean isKeyDown() {
      if (this.get().CRHCRRIIIRIIIRORCIRRRROCHHRRRO()
         && !com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOHOHORRHICIRHROHCORROIIOIRICO()
            .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_LSHIFT)) {
         return false;
      } else if (this.get().RHCRIIICHRROORIIHROROORORCHROI() && !NativeScreenAndDraw.isCtrlKeyDown()) {
         return false;
      } else {
         return this.get().HHOIHOHCROHOCIHORICHHCOCRCROII()
               && !com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOHOHORRHICIRHROHCORROIIOIRICO()
                  .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_LMENU)
            ? false
            : com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOHOHORRHICIRHROHCORROIIOIRICO()
               .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.get().ORHHCRHCCHCRRCCCOHHHRCRHHOCRCR());
      }
   }

   public static int HIHHRHRCCROOCRHOCIIROIOICIHHOH() {
      return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOHOHORRHICIRHROHCORROIIOIRICO()
            .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_LSHIFT),
         NativeScreenAndDraw.isCtrlKeyDown(),
         com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOHOHORRHICIRHROHCORROIIOIRICO()
            .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_LMENU)
      );
   }

   public static int CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(boolean var0, boolean var1, boolean var2) {
      return (var0 ? 1 : 0) | (var1 ? 2 : 0) | (var2 ? 4 : 0);
   }

   public boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var1, int var2) {
      if (this.get().CRHCRRIIIRIIIRORCIRRRROCHHRRRO() == ((var2 & 1) == 0)) {
         return false;
      } else if (this.get().RHCRIIICHRROORIIHROROORORCHROI() == ((var2 & 2) == 0)) {
         return false;
      } else {
         return this.get().HHOIHOHCROHOCIHORICHHCOCRCROII() == ((var2 & 4) == 0) ? false : this.get().ORHHCRHCCHCRRCCCOHHHRCRHHOCRCR() == var1;
      }
   }

   @Override
   public boolean IOHRRHRIRCOIOORHIRHIICICIOROIR() {
      if (this.get().CRHCRRIIIRIIIRORCIRRRROCHHRRRO()
         && !com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOHOHORRHICIRHROHCORROIIOIRICO()
            .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_LSHIFT)) {
         return false;
      } else {
         return this.get().RHCRIIICHRROORIIHROROORORCHROI() && !NativeScreenAndDraw.isCtrlKeyDown()
            ? false
            : !this.get().HHOIHOHCROHOCIHORICHHCOCRCROII()
               || com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOHOHORRHICIRHROHCORROIIOIRICO()
                  .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_LMENU);
      }
   }

   @Override
   public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO RHOIOCIROICIOCIROOOOIHRROOHRCO() {
      return this.get().ORHHCRHCCHCRRCCCOHHHRCRHHOCRCR();
   }

   public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH var1) {
      super.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(var1);
      OCCCRIOCCCOCOHHROCOICRIIHCICIC.HRRIRIIHRHHHCHCRIHCRROCOOCOICI(this);
   }

   public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var1, boolean var2, boolean var3, boolean var4) {
      this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(new HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(var3, var2, var4, var1));
   }

   @Override
   public void RROROORHOCIHOHRICIOICCHICCRORH(String var1) {
   }

   public Optional<HCOOHOOCIIIHOICIOCHCOCCOIIIIIH> CHCHHICOCCCOCHRIHRICCOIHOIOCIO(String var1) {
      return Optional.empty();
   }

   @Override
   public String toString() {
      return (
            this.get().RHCRIIICHRROORIIHROROORORCHROI()
               ? "CTRL + "
               : (this.get().HHOIHOHCROHOCIHORICHHCOCRCROII() ? "ALT + " : (this.get().CRHCRRIIIRIIIRORCIRRRROCHHRRRO() ? "SHIFT + " : ""))
         )
         + this.get().ORHHCRHCCHCRRCCCOHHHRCRHHOCRCR().getName();
   }

   public boolean CHHRORROCHCCIRRHCHIIHOHROOCRIH() {
      if (this.ROHORRCRIRHCOHCRICHICRRIRHIROH() != null && !this.ROHORRCRIRHCOHCRICHICRRIRHIROH().isEnabled()) {
         return false;
      } else if (this.HHCRHRHIIHOICOIIHOOHRHRICCRCHI() && OCCCRIOCCCOCOHHROCOICRIIHCICIC.IHORCCRIHROICOIRHOCICHIOOIHIIR() != null) {
         return false;
      } else {
         return this.IOIIHIRROOHCIHIOOHOIHCRCCRHRIO()
               && com.moonsworth.lunar.client.IHRRIHORRHOCOIOROOCIHROHHCOIRH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ORRIICIIICORHCRROCCCRHHROHHIOO()
            ? false
            : this.isKeyDown();
      }
   }

   public void remove() {
      COCORRRIRRHHOHCRCOCRCHHCRHHRIH.remove(this);
   }

   @Override
   public JsonElement provide() {
      JsonObject var1 = (JsonObject)super.provide();
      JsonObject var2 = new JsonObject();
      var2.addProperty("value", this.getValue().ORHHCRHCCHCRRCCCOHHHRCRHHOCRCR().getName());
      var2.addProperty("shift", this.getValue().CRHCRRIIIRIIIRORCIRRRROCHHRRRO());
      var2.addProperty("control", this.getValue().RHCRIIICHRROORIIHROROORORCHROI());
      var2.addProperty("alt", this.getValue().HHOIHOHCROHOCIHORICHHCOCRCROII());
      JsonObject var3 = new JsonObject();
      var3.addProperty("value", this.getDefaultValue().ORHHCRHCCHCRRCCCOHHHRCRHHOCRCR().getName());
      var3.addProperty("shift", this.getDefaultValue().CRHCRRIIIRIIIRORCIRRRROCHHRRRO());
      var3.addProperty("control", this.getDefaultValue().RHCRIIICHRROORIIHROROORORCHROI());
      var3.addProperty("alt", this.getDefaultValue().HHOIHOHCROHOCIHORICHHCOCRCROII());
      var1.add("value", var2);
      var1.add("default", var3);
      return var1;
   }

   @Nullable
   @Override
   public JsonElement IRHOORHHHHOHCCCHORHCICHIIHHCII() {
      return this.provide();
   }

   @Generated
   public boolean OHHOOOHIRRCCOCRRIHRIHOCOHOOIRO() {
      return this.ROCCOHOHROHRRRHROROIIOICHORIOO;
   }
}
