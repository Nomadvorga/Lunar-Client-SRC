package com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import java.util.List;
import java.util.function.BooleanSupplier;
import lombok.Generated;
import org.jetbrains.annotations.Nullable;
import recovered.nativegui.options.Option;

public class CRRRHIIOROHIIOHRHHHRHOHIHCROHC implements OOCOIOIHCHOOHHROIHHRIRHIOCCOHO<CRRRHIIOROHIIOHRHHHRHOHIHCROHC> {
   private final List<CRRRHIIOROHIIOHRHHHRHOHIHCROHC> ORHIHHHHIOHRCIOHRHRORHCIOCRCOI;
   private final Option<?> HOHHRRHICORCHCROCIRHRRIOIOHCIR;
   private final List<CRRRHIIOROHIIOHRHHHRHOHIHCROHC> IRRROCHCROCOOCICOHCRCORCOHHIHO;
   @Nullable
   private BooleanSupplier IIHROOCCCCHCIHCCCOOCIHICIRROHI;
   private boolean HOCHRCRORHCCROCCIIIRCRHIIRIOOR;
   private boolean IHCIIOCHHRCHROOCCIHRCOCHRIRRCO;

   @Override
   public String toString() {
      return this.getClass().getSimpleName() + " - " + this.HOHHRRHICORCHCROCIRHRRIOIOHCIR.toString();
   }

   @Override
   public int hashCode() {
      return this.HOHHRRHICORCHCROCIRHRRIOIOHCIR.hashCode();
   }

   @Override
   public boolean equals(Object var1) {
      return var1 instanceof CRRRHIIOROHIIOHRHHHRHOHIHCROHC var2 ? var2.HHRHCOHCHCCOOCHCOIHORRICCRCCHR().equals(this.HHRHCOHCHCCOOCHCOIHORRICCRCCHR()) : false;
   }

   @Generated
   public List<CRRRHIIOROHIIOHRHHHRHOHIHCROHC> RHCORROHCCICOHHCICRIOIRIICHOHI() {
      return this.ORHIHHHHIOHRCIOHRHRORHCIOCRCOI;
   }

   @Generated
   public Option<?> HHRHCOHCHCCOOCHCOIHORRICCRCCHR() {
      return this.HOHHRRHICORCHCROCIRHRRIOIOHCIR;
   }

   @Generated
   @Override
   public List<CRRRHIIOROHIIOHRHHHRHOHIHCROHC> getChildren() {
      return this.IRRROCHCROCOOCICOHCRCORCOHHIHO;
   }

   @Nullable
   @Generated
   @Override
   public BooleanSupplier IIOHOIRHRHOOCCICHOCOOCRICIOICR() {
      return this.IIHROOCCCCHCIHCCCOOCIHICIRROHI;
   }

   @Generated
   public boolean HHCHHOROHHCOHHCHIROIRRHROICIOO() {
      return this.HOCHRCRORHCCROCCIIIRCRHIIRIOOR;
   }

   @Generated
   public boolean HICOHICHCICICCIICOHICRRRIRHORO() {
      return this.IHCIIOCHHRCHROOCCIHRCOCHRIRRCO;
   }

   @Generated
   public void CRIHCRIRROOHHOHCCHOCIICHHIRRHR(@Nullable BooleanSupplier var1) {
      this.IIHROOCCCCHCIHCCCOOCIHICIRROHI = var1;
   }

   @Generated
   public void CIOOHROCRROCCORRIOOORORRCIRIOH(boolean var1) {
      this.HOCHRCRORHCCROCCIIIRCRHIIRIOOR = var1;
   }

   @Generated
   public void ICOOIOIOOIHIRIICHRICCIHHRRHHCC(boolean var1) {
      this.IHCIIOCHHRCHROOCCIHRCOCHRIRRCO = var1;
   }

   @Generated
   public CRRRHIIOROHIIOHRHHHRHOHIHCROHC(
      List<CRRRHIIOROHIIOHRHHHRHOHIHCROHC> var1,
      Option<?> var2,
      List<CRRRHIIOROHIIOHRHHHRHOHIHCROHC> var3,
      @Nullable BooleanSupplier var4,
      boolean var5,
      boolean var6
   ) {
      this.ORHIHHHHIOHRCIOHRHRORHCIOCRCOI = var1;
      this.HOHHRRHICORCHCROCIRHRRIOIOHCIR = var2;
      this.IRRROCHCROCOOCICOHCRCORCOHHIHO = var3;
      this.IIHROOCCCCHCIHCCCOOCIHICIRROHI = var4;
      this.HOCHRCRORHCCROCCIIIRCRHIIRIOOR = var5;
      this.IHCIIOCHHRCHROOCCIHRCOCHRIRRCO = var6;
   }
}
