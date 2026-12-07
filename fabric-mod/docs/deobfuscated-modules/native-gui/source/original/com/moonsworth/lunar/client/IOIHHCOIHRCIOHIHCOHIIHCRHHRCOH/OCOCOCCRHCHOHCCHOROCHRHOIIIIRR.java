package com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH;

import com.lunarclient.dfu.serialization.Codec;
import com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH;
import java.util.Optional;
import lombok.Generated;

public class OCOCOCCRHCHOHCCHOROCHRHOIIIIRR extends HHIICHROIRHHCIRCIIOCOOHICCRIOC<String> {
   private boolean IOHHOCRHOROOHCRRICCRIRHCCHOOCC;
   private final ROHRORIOICHORHHHCRCIIRRHCCCOIR IRIOICRCOOCHIIRHOCHOORROCORIOH;
   private final int IOHOIIRHCROOOHROCHHCCRIOROIIIO;
   private final com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC RHCOIHCHHHORRICOHOHIRIIICHORRC;
   private boolean OIIIIOCHIICCHRROIICRROHRRHROCH = false;

   public OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(
      com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC var1,
      int var2,
      @CCCCROOICIHRIRRCOOHHRROHOHOOIH(
   ICCOICCHHHCRRRCCOIIRRCIORIOOHO = com.moonsworth.lunar.client.util.CCCCROOICIHRIRRCOOHHRROHOHOOIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.SETTING
) String var3,
      String var4,
      com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var5
   ) {
      super(
         var3,
         Codec.STRING,
         com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.KEYBIND,
         var4
      );
      this.IOHOIIRHCROOOHROCHHCCRIOROIIIO = var2;
      this.RHCOIHCHHHORRICOHOHIRIIICHORRC = var1;
      this.IRIOICRCOOCHIIRHOCHOORROCORIOH = new ROHRORIOICHORHHHCRCIIRRHCCCOIR(var1, var3, var5);
   }

   @Override
   protected void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      com.moonsworth.lunar.client.util.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<HHIICHROIRHHCIRCIIOCOOHICCRIOC<?>> var1
   ) {
      super.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1);
      var1.OHICCRROROHOORIOHHOIHIHHIRCOHC(new HHIICHROIRHHCIRCIIOCOOHICCRIOC[]{this.IRIOICRCOOCHIIRHOCHOORROCORIOH});
   }

   @Override
   public String getName() {
      return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO("autoHotkey", new Object[]{this.IOHOIIRHCROOOHROCHHCCRIOROIIIO});
   }

   @Override
   public com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRHHIHCRCCIORIOOIIHROOIIRHIOHH<?> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1
   ) {
      return new com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ROHRORIOICHORHHHCRCIIRRHCCCOIR(
         this, var1
      );
   }

   @Override
   public void reset() {
      super.reset();
      this.IRIOICRCOOCHIIRHOCHOORROCORIOH
         .OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
            com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_NONE, false, false, false
         );
   }

   @Override
   public boolean isDefault() {
      return super.isDefault() && this.IRIOICRCOOCHIIRHOCHOORROCORIOH.isDefault();
   }

   public Optional<String> CHCHHICOCCCOCHRIHRICCOIHOIOCIO(String var1) {
      return Optional.ofNullable(var1);
   }

   @Generated
   public boolean HHICCIHIROOOHHCRRRHOCIRCHRCIHH() {
      return this.IOHHOCRHOROOHCRRICCRIRHCCHOOCC;
   }

   @Generated
   public ROHRORIOICHORHHHCRCIIRRHCCCOIR HHORIOIIHOHICCCRCOOOROOHHROHOI() {
      return this.IRIOICRCOOCHIIRHOCHOORROCORIOH;
   }

   @Generated
   public int getIndex() {
      return this.IOHOIIRHCROOOHROCHHCCRIOROIIIO;
   }

   @Generated
   public com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC ROHORRCRIRHCOHCRICHICRRIRHIROH() {
      return this.RHCOIHCHHHORRICOHOHIRIIICHORRC;
   }

   @Generated
   public boolean CIHCHRHICOCIICOCHIRCIRRHHHROCC() {
      return this.OIIIIOCHIICCHRROIICRROHRRHROCH;
   }

   @Generated
   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var2)) {
         return false;
      } else if (!var2.canEqual(this)) {
         return false;
      } else if (!super.equals(var1)) {
         return false;
      } else if (this.HHICCIHIROOOHHCRRRHOCIRCHRCIHH() != var2.HHICCIHIROOOHHCRRRHOCIRCHRCIHH()) {
         return false;
      } else if (this.getIndex() != var2.getIndex()) {
         return false;
      } else if (this.CIHCHRHICOCIICOCHIRCIRRHHHROCC() != var2.CIHCHRHICOCIICOCHIRCIRRHHHROCC()) {
         return false;
      } else {
         ROHRORIOICHORHHHCRCIIRRHCCCOIR var3 = this.HHORIOIIHOHICCCRCOOOROOHHROHOI();
         ROHRORIOICHORHHHCRCIIRRHCCCOIR var4 = var2.HHORIOIIHOHICCCRCOOOROOHHROHOI();
         if (var3 == null ? var4 == null : var3.equals(var4)) {
            com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC var5 = this.ROHORRCRIRHCOHCRICHICRRIRHIROH();
            com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC var6 = var2.ROHORRCRIRHCOHCRICHICRRIRHIROH();
            return var5 == null ? var6 == null : var5.equals(var6);
         } else {
            return false;
         }
      }
   }

   @Generated
   protected boolean canEqual(Object var1) {
      return var1 instanceof OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
   }

   @Generated
   @Override
   public int hashCode() {
      byte var1 = 59;
      int var2 = super.hashCode();
      var2 = var2 * 59 + (this.HHICCIHIROOOHHCRRRHOCIRCHRCIHH() ? 79 : 97);
      var2 = var2 * 59 + this.getIndex();
      var2 = var2 * 59 + (this.CIHCHRHICOCIICOCHIRCIRRHHHROCC() ? 79 : 97);
      ROHRORIOICHORHHHCRCIIRRHCCCOIR var3 = this.HHORIOIIHOHICCCRCOOOROOHHROHOI();
      var2 = var2 * 59 + (var3 == null ? 43 : var3.hashCode());
      com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC var4 = this.ROHORRCRIRHCOHCRICHICRRIRHIROH();
      return var2 * 59 + (var4 == null ? 43 : var4.hashCode());
   }

   @Generated
   public void OOCOICCCRHRHHORIIOOOHCHROROOCI(boolean var1) {
      this.IOHHOCRHOROOHCRRICCRIRHCCHOOCC = var1;
   }

   @Generated
   public void ROORHCRRCIICRHORCCCCHHHRCRRIOC(boolean var1) {
      this.OIIIIOCHIICCHRROIICRROHRRHROCH = var1;
   }
}
