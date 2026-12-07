package recovered.nativegui.options;

import com.lunarclient.dfu.serialization.Codec;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RCORHCHCCORHIOICHIHCOOHHHOOHHH;
import com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.IHRRIHORRHOCOIOROOCIHROHHCOIRH.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH;
import java.util.Optional;
import java.util.function.BooleanSupplier;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.widgets.BooleanToggleRow;
import recovered.nativegui.widgets.OptionRow;

public class BooleanOption extends Option<Boolean> {
   private boolean HCRCIOHHHHCCCCCIICRHOROHCOHCIR = true;
   private boolean OICIRIRCOCCIORRHIOHICROCRRRCOH = false;
   @Nullable
   private BooleanSupplier IIOIRRHCIICIOOICRIIIIHCIRCHOOC;

   public BooleanOption(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var1,
      Boolean var2,
      BooleanSupplier var3
   ) {
      super(var1, Codec.BOOL, CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHECKBOX, var2, var3);
   }

   public BooleanOption(
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var1,
      Boolean var2
   ) {
      super(var1, Codec.BOOL, CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHECKBOX, var2);
   }

   public BooleanOption IIRRROHRRORIORHIHHHIHHRCROHROC() {
      this.HCRCIOHHHHCCCCCIICRHOROHCOHCIR = false;
      return this;
   }

   @com.moonsworth.lunar.client.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      HOCIRIHOICOCRRIRHCRCCHCOHCRHHH = com.moonsworth.lunar.client.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.DYNAMICLISTENER_ISENABLED
   )
   public Boolean CRROCOHOCHOCHHCOCRCRHCOROOIIIR() {
      ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this);
      return this.IIOIRRHCIICIOOICRIIIIHCIRCHOOC != null ? this.IIOIRRHCIICIOOICRIIIIHCIRCHOOC.getAsBoolean() || (Boolean)super.get() : (Boolean)super.get();
   }

   @Override
   public void RROROORHOCIHOHRICIOICCHICCRORH(String var1) {
      this.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(Boolean.parseBoolean(var1));
   }

   public Optional<Boolean> CHCHHICOCCCOCHRIHRICCOIHOIOCIO(String var1) {
      return Optional.of(Boolean.parseBoolean(var1));
   }

   @Override
   public OptionRow<?> createRow(GuiComponent var1) {
      return !this.getChildren().isEmpty() ? new RCORHCHCCORHIOICHIHCOOHHHOOHHH(this, var1) : new BooleanToggleRow(this, var1);
   }

   @Generated
   public boolean COIRIRRHOOOIHCRHCHOCOHOHRIIHCC() {
      return this.HCRCIOHHHHCCCCCIICRHOROHCOHCIR;
   }

   @Generated
   public boolean RORCOIORROHRCOIHHCRHICIIOCICHI() {
      return this.OICIRIRCOCCIORRHIOHICROCRRRCOH;
   }

   @Nullable
   @Generated
   public BooleanSupplier IHRIIRHROIHOHHHOCHHICHCORRHRRI() {
      return this.IIOIRRHCIICIOOICRIIIIHCIRCHOOC;
   }

   @Generated
   public void ORCIOOIIHRRRHRHOHIROHIIOROIOIO(boolean var1) {
      this.OICIRIRCOCCIORRHIOHICROCRRRCOH = var1;
   }

   @Generated
   public void OOOIOHCCCRHHIIRHHIORRIOIRORICO(@Nullable BooleanSupplier var1) {
      this.IIOIRRHCIICIOOICRIIIIHCIRCHOOC = var1;
   }
}
