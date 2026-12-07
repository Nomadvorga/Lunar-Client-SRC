package com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.HHIICHROIRHHCIRCIIOCOOHICCRIOC;
import com.moonsworth.lunar.client.util.HCHOIHIRCROIOHHRHIOIOIOORRRIRC;
import java.util.List;
import java.util.function.BooleanSupplier;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.VisibleForTesting;

public class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC<Child> implements OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<Child> {
   private final String HIOOIRRHCCHOIOCRCOCIHOIRRCIICR;
   private final List<Child> OOHIRRCRHICCIIHRCHHIOOCICOCCII;
   @Nullable
   private BooleanSupplier IIHROOCCCCHCIHCCCOOCIHICIRROHI;
   private boolean IHOICRHIRCIHCCOOCOIHOOOIORRRCO;

   public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String var1, List<Child> var2, @Nullable BooleanSupplier var3) {
      this.HIOOIRRHCCHOIOCRCOCIHOIRRCIICR = var1;
      this.OOHIRRCRHICCIIHRCHHIOOCICOCCII = var2;
      this.IIHROOCCCCHCIHCCCOOCIHICIRROHI = var3;
      this.IHOICRHIRCIHCCOOCOIHOOOIORRRCO = var3 != null;
   }

   public boolean OICHIRCRICRRCCOCCIRIIOCOOHOHCR(HHIICHROIRHHCIRCIIOCOOHICCRIOC<?> var1) {
      return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, true);
   }

   @VisibleForTesting
   public boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HHIICHROIRHHCIRCIIOCOOHICCRIOC<?> var1, boolean var2) {
      if (this.IIHROOCCCCHCIHCCCOOCIHICIRROHI != null) {
         boolean var3 = this.IIHROOCCCCHCIHCCCOOCIHICIRROHI.getAsBoolean();
         if (this.IHOICRHIRCIHCCOOCOIHOOOIORRRCO != var3) {
            this.IHOICRHIRCIHCCOOCOIHOOOIORRRCO = var3;
            if (var2) {
               HCHOIHIRCROIOHHRHIOIOIOORRRIRC.CCHOCHCICIORICICCHIOHHCOHOHHCC();
            }
         }

         return var3 || var1.IHOORRIHIRHRHOIOOOICHRCOIHIIRH().isPresent();
      } else {
         return var1.IHOORRIHIRHRHOIOOOICHRCOIHIIRH().isPresent();
      }
   }

   @Generated
   public String getId() {
      return this.HIOOIRRHCCHOIOCRCOCIHOIRRCIICR;
   }

   @Generated
   @Override
   public List<Child> getChildren() {
      return this.OOHIRRCRHICCIIHRCHHIOOCICOCCII;
   }

   @Nullable
   @Generated
   @Override
   public BooleanSupplier IIOHOIRHRHOOCCICHOCOOCRICIOICR() {
      return this.IIHROOCCCCHCIHCCCOOCIHICIRROHI;
   }

   @Generated
   public boolean OHOROOIOHRIIOCCORICOHOIHHICHOR() {
      return this.IHOICRHIRCIHCCOOCOIHOOOIORRRCO;
   }

   @Generated
   public void CRIHCRIRROOHHOHCCHOCIICHHIRRHR(@Nullable BooleanSupplier var1) {
      this.IIHROOCCCCHCIHCCCOOCIHICIRROHI = var1;
   }
}
