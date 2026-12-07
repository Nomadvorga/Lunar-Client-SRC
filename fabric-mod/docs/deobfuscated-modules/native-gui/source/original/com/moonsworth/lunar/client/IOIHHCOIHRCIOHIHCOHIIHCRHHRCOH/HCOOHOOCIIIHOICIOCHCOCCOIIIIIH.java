package com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH;

import com.lunarclient.dfu.serialization.Codec;
import com.lunarclient.dfu.serialization.codecs.RecordCodecBuilder;
import lombok.Generated;

public class HCOOHOOCIIIHOICIOCHCOCCOIIIIIH {
   public static final Codec<HCOOHOOCIIIHOICIOCHCOCCOIIIIIH> HRICRRRHHOHRIHRRICOCOHHHHOCHHO = RecordCodecBuilder.create(
      var0 -> var0.group(
            Codec.BOOL.optionalFieldOf("alt", false).forGetter(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH::HHOIHOHCROHOCIHORICHHCOCRCROII),
            Codec.BOOL.optionalFieldOf("shift", false).forGetter(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH::CRHCRRIIIRIIIRORCIRRRROCHHRRRO),
            Codec.BOOL.optionalFieldOf("control", false).forGetter(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH::RHCRIIICHRROORIIHROROORORCHROI),
            com.moonsworth.lunar.client.util.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI(
                  com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO::values
               )
               .fieldOf("value")
               .forGetter(HCOOHOOCIIIHOICIOCHCOCCOIIIIIH::ORHHCRHCCHCRRCCCOHHHRCRHHOCRCR)
         )
         .apply(var0, HCOOHOOCIIIHOICIOCHCOCCOIIIIIH::new)
   );
   private boolean CHCRIOHIRICOCROOICCRHCIIHHROIR;
   private boolean HCRHCIIHCHRRHOCOIORHCOORRORRIO;
   private boolean OCCCCOOOOHOHORIOICHIICCRHOHRRR;
   private com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO RRCHCOOCIIOIOIRRHICHOCRCIOCHCI;

   public boolean hasModifiers() {
      return this.CHCRIOHIRICOCROOICCRHCIIHHROIR || this.HCRHCIIHCHRRHOCOIORHCOORRORRIO || this.OCCCCOOOOHOHORIOICHIICCRHOHRRR;
   }

   @Generated
   public boolean HHOIHOHCROHOCIHORICHHCOCRCROII() {
      return this.CHCRIOHIRICOCROOICCRHCIIHHROIR;
   }

   @Generated
   public boolean CRHCRRIIIRIIIRORCIRRRROCHHRRRO() {
      return this.HCRHCIIHCHRRHOCOIORHCOORRORRIO;
   }

   @Generated
   public boolean RHCRIIICHRROORIIHROROORORCHROI() {
      return this.OCCCCOOOOHOHORIOICHIICCRHOHRRR;
   }

   @Generated
   public com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO ORHHCRHCCHCRRCCCOHHHRCRHHOCRCR() {
      return this.RRCHCOOCIIOIOIRRHICHOCRCIOCHCI;
   }

   @Generated
   public void RHCCHHOHOIRRORIHCOOCHOCORRCHIO(boolean var1) {
      this.CHCRIOHIRICOCROOICCRHCIIHHROIR = var1;
   }

   @Generated
   public void OHICIIOCRCHRIHIICOHHRRRHRICCHO(boolean var1) {
      this.HCRHCIIHCHRRHOCOIORHCOORRORRIO = var1;
   }

   @Generated
   public void HOOHCIRIHIHIHRHOROHORROHCOROOC(boolean var1) {
      this.OCCCCOOOOHOHORIOICHIICCRHOHRRR = var1;
   }

   @Generated
   public void COCIOCRRHIIRIROIHICIROOIIHCHIR(
      com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var1
   ) {
      this.RRCHCOOCIIOIOIRRHICHOCRCIOCHCI = var1;
   }

   @Generated
   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof HCOOHOOCIIIHOICIOCHCOCCOIIIIIH var2)) {
         return false;
      } else {
         if (!var2.canEqual(this)) {
            return false;
         }

         if (this.HHOIHOHCROHOCIHORICHHCOCRCROII() != var2.HHOIHOHCROHOCIHORICHHCOCRCROII()) {
            return false;
         }

         if (this.CRHCRRIIIRIIIRORCIRRRROCHHRRRO() != var2.CRHCRRIIIRIIIRORCIRRRROCHHRRRO()) {
            return false;
         }

         if (this.RHCRIIICHRROORIIHROROORORCHROI() != var2.RHCRIIICHRROORIIHROROORORCHROI()) {
            return false;
         }

         com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var3 = this.ORHHCRHCCHCRRCCCOHHHRCRHHOCRCR();
         com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var4 = var2.ORHHCRHCCHCRRCCCOHHHRCRHHOCRCR();
         return var3 == null ? var4 == null : var3.equals(var4);
      }
   }

   @Generated
   protected boolean canEqual(Object var1) {
      return var1 instanceof HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
   }

   @Generated
   @Override
   public int hashCode() {
      byte var1 = 59;
      int var2 = 1;
      var2 = var2 * 59 + (this.HHOIHOHCROHOCIHORICHHCOCRCROII() ? 79 : 97);
      var2 = var2 * 59 + (this.CRHCRRIIIRIIIRORCIRRRROCHHRRRO() ? 79 : 97);
      var2 = var2 * 59 + (this.RHCRIIICHRROORIIHROROORORCHROI() ? 79 : 97);
      com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var3 = this.ORHHCRHCCHCRRCCCOHHHRCRHHOCRCR();
      return var2 * 59 + (var3 == null ? 43 : var3.hashCode());
   }

   @Generated
   @Override
   public String toString() {
      return "KeyBind(alt="
         + this.HHOIHOHCROHOCIHORICHHCOCRCROII()
         + ", shift="
         + this.CRHCRRIIIRIIIRORCIRRRROCHHRRRO()
         + ", control="
         + this.RHCRIIICHRROORIIHROROORORCHROI()
         + ", value="
         + this.ORHHCRHCCHCRRCCCOHHHRCRHHOCRCR()
         + ")";
   }

   @Generated
   public HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(
      boolean var1,
      boolean var2,
      boolean var3,
      com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var4
   ) {
      this.CHCRIOHIRICOCROOICCRHCIIHHROIR = var1;
      this.HCRHCIIHCHRRHOCOIORHCOORRORRIO = var2;
      this.OCCCCOOOOHOHORIOICHIICCRHOHRRR = var3;
      this.RRCHCOOCIIOIOIRRHICHOCRCIOCHCI = var4;
   }
}
