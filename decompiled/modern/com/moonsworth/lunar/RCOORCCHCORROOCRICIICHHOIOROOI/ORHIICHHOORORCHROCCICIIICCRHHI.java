package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI;

import com.mojang.serialization.Codec;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;
import javax.annotation.ParametersAreNonnullByDefault;
import lombok.Generated;
import net.minecraft.client.OptionInstance;
import net.minecraft.client.Options;
import net.minecraft.client.OptionInstance.SliderableValueSet;
import net.minecraft.client.OptionInstance.TooltipSupplier;
import net.minecraft.client.OptionInstance.ValueUpdateListener;
import net.minecraft.client.gui.components.AbstractWidget;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 12
)
@ParametersAreNonnullByDefault
public class ORHIICHHOORORCHROCCICIIICCRHHI implements SliderableValueSet<Double> {
   private final SliderableValueSet<Double> CHOICRCCOHOHCIRCIRCOHHOIOIOROI;

   public double IHCOHCICCORIIRCIRIORIICICHOIRC(Double var1) {
      return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IHOIIOCHORCOCRRRHIRORHRHOIHIRO
         ? 1.0
         : this.CHOICRCCOHOHCIRCIRCOHHOIOIOROI.toSliderValue(var1);
   }

   public Double RRIOHIIROHIROCIHCICIIHRORCCRRC(double var1) {
      return (Double)this.CHOICRCCOHOHCIRCIRCOHHOIOIOROI.fromSliderValue(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   public Function<OptionInstance<Double>, AbstractWidget> createButton$v1_19_pre(TooltipSupplier<Double> var1, Options var2, int var3, int var4, int var5) {
      return this.CHOICRCCOHOHCIRCIRCOHHOIOIOROI.createButton$v1_19_pre(var1, var2, var3, var4, var5);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15,
      max = 38
   )
   public Function<OptionInstance<Double>, AbstractWidget> createButton$v1_19_3(
      TooltipSupplier<Double> var1, Options var2, int var3, int var4, int var5, Consumer<Double> var6
   ) {
      return this.CHOICRCCOHOHCIRCIRCOHHOIOIOROI.createButton$v1_19_3(var1, var2, var3, var4, var5, var6);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   public Function<OptionInstance<Double>, AbstractWidget> createButton$v26_2(
      TooltipSupplier<Double> var1, Options var2, int var3, int var4, int var5, ValueUpdateListener<? super Double> var6
   ) {
      return this.CHOICRCCOHOHCIRCIRCOHHOIOIOROI.createButton$v26_2(var1, var2, var3, var4, var5, var6);
   }

   public Optional<Double> IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(Double var1) {
      return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IHOIIOCHORCOCRRRHIRORHRHOIHIRO
         ? Optional.of(var1)
         : this.CHOICRCCOHOHCIRCIRCOHHOIOIOROI.validateValue(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 12,
      max = 35
   )
   public Codec<Double> codecVanilla$v1_19_pre() {
      return this.CHOICRCCOHOHCIRCIRCOHHOIOIOROI.codecVanilla$v1_19_pre();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   public Codec<Double> codec$v26_1() {
      return this.CHOICRCCOHOHCIRCIRCOHHOIOIOROI.codec$v26_1();
   }

   @Generated
   public ORHIICHHOORORCHROCCICIIICCRHHI(SliderableValueSet<Double> var1) {
      this.CHOICRCCOHOHCIRCIRCOHHOIOIOROI = var1;
   }
}
