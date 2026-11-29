package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RORCHCRHRCIRHCHROIRCOCCICRHOIR;

import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR;
import java.util.Iterator;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.LongStream;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
public final class IHCOHCICCORIIRCIRIORIICICHOIRC {
   private long count = 0L;
   private double mean = 0.0;
   private double sumOfSquaresOfDeltas = 0.0;
   private double min = Double.NaN;
   private double max = Double.NaN;

   public void add(double var1) {
      if (this.count == 0L) {
         this.count = 1L;
         this.mean = var1;
         this.min = var1;
         this.max = var1;
         if (!com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.isFinite(
            var1
         )) {
            this.sumOfSquaresOfDeltas = Double.NaN;
         }
      } else {
         this.count++;
         if (com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.isFinite(
               var1
            )
            && com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.isFinite(
               this.mean
            )) {
            double var3 = var1 - this.mean;
            this.mean = this.mean + var3 / (double)this.count;
            this.sumOfSquaresOfDeltas = this.sumOfSquaresOfDeltas + var3 * (var1 - this.mean);
         } else {
            this.mean = calculateNewMeanNonFinite(this.mean, var1);
            this.sumOfSquaresOfDeltas = Double.NaN;
         }

         this.min = Math.min(this.min, var1);
         this.max = Math.max(this.max, var1);
      }
   }

   public void addAll(Iterable<? extends Number> var1) {
      for (Number var3 : var1) {
         this.add(var3.doubleValue());
      }
   }

   public void addAll(Iterator<? extends Number> var1) {
      while (var1.hasNext()) {
         this.add(((Number)var1.next()).doubleValue());
      }
   }

   public void addAll(double... var1) {
      for (double var5 : var1) {
         this.add(var5);
      }
   }

   public void addAll(int... var1) {
      for (int var5 : var1) {
         this.add((double)var5);
      }
   }

   public void addAll(long... var1) {
      for (long var5 : var1) {
         this.add((double)var5);
      }
   }

   public void addAll(DoubleStream var1) {
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var1.collect(IHCOHCICCORIIRCIRIORIICICHOIRC::new, IHCOHCICCORIIRCIRIORIICICHOIRC::add, IHCOHCICCORIIRCIRIORIICICHOIRC::RHCIRCIHHHIORORHORCHCOIHCRHRHR)
      );
   }

   public void addAll(IntStream var1) {
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var1.collect(IHCOHCICCORIIRCIRIORIICICHOIRC::new, IHCOHCICCORIIRCIRIORIICICHOIRC::add, IHCOHCICCORIIRCIRIORIICICHOIRC::RHCIRCIHHHIORORHORCHCOIHCRHRHR)
      );
   }

   public void addAll(LongStream var1) {
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var1.collect(IHCOHCICCORIIRCIRIORIICICHOIRC::new, IHCOHCICCORIIRCIRIORIICICHOIRC::add, IHCOHCICCORIIRCIRIORIICICHOIRC::RHCIRCIHHHIORORHORCHCOIHCRHRHR)
      );
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(RORCHCRHRCIRHCHROIRCOCCICRHOIR var1) {
      if (var1.count() != 0L) {
         this.merge(var1.count(), var1.mean(), var1.sumOfSquaresOfDeltas(), var1.min(), var1.max());
      }
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(IHCOHCICCORIIRCIRIORIICICHOIRC var1) {
      if (var1.count() != 0L) {
         this.merge(var1.count(), var1.mean(), var1.sumOfSquaresOfDeltas(), var1.min(), var1.max());
      }
   }

   private void merge(long var1, double var3, double var5, double var7, double var9) {
      if (this.count == 0L) {
         this.count = var1;
         this.mean = var3;
         this.sumOfSquaresOfDeltas = var5;
         this.min = var7;
         this.max = var9;
      } else {
         this.count += var1;
         if (com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.isFinite(
               this.mean
            )
            && com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.isFinite(
               var3
            )) {
            double var11 = var3 - this.mean;
            this.mean = this.mean + var11 * (double)var1 / (double)this.count;
            this.sumOfSquaresOfDeltas = this.sumOfSquaresOfDeltas + var5 + var11 * (var3 - this.mean) * (double)var1;
         } else {
            this.mean = calculateNewMeanNonFinite(this.mean, var3);
            this.sumOfSquaresOfDeltas = Double.NaN;
         }

         this.min = Math.min(this.min, var7);
         this.max = Math.max(this.max, var9);
      }
   }

   public RORCHCRHRCIRHCHROIRCOCCICRHOIR RORHCCHCIOOOIIHOIRORCIRHOHCIHR() {
      return new RORCHCRHRCIRHCHROIRCOCCICRHOIR(this.count, this.mean, this.sumOfSquaresOfDeltas, this.min, this.max);
   }

   public long count() {
      return this.count;
   }

   public double mean() {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkState(this.count != 0L);
      return this.mean;
   }

   public final double HOCHRRORHHHRCCOOOIRRHROCCOIRRR() {
      return this.mean * (double)this.count;
   }

   public final double CROIRCROIHOCIRICHOOOCIHOIIHIOC() {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkState(this.count != 0L);
      if (Double.isNaN(this.sumOfSquaresOfDeltas)) {
         return Double.NaN;
      } else {
         return this.count == 1L ? 0.0 : ORHIICHHOORORCHROCCICIIICCRHHI.ensureNonNegative(this.sumOfSquaresOfDeltas) / (double)this.count;
      }
   }

   public final double IICIRCHCRCHICHRIHOHOHOOCROICRC() {
      return Math.sqrt(this.CROIRCROIHOCIRICHOOOCIHOIIHIOC());
   }

   public final double RRIRCORICIOIOIHHIICIOHHHICOIRI() {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkState(this.count > 1L);
      return Double.isNaN(this.sumOfSquaresOfDeltas)
         ? Double.NaN
         : ORHIICHHOORORCHROCCICIIICCRHHI.ensureNonNegative(this.sumOfSquaresOfDeltas) / (double)(this.count - 1L);
   }

   public final double OOOHCICRROOOIRORICOCHORRIHIHHI() {
      return Math.sqrt(this.RRIRCORICIOIOIHHIICIOHHHICOIRI());
   }

   public double min() {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkState(this.count != 0L);
      return this.min;
   }

   public double max() {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkState(this.count != 0L);
      return this.max;
   }

   double sumOfSquaresOfDeltas() {
      return this.sumOfSquaresOfDeltas;
   }

   static double calculateNewMeanNonFinite(double var0, double var2) {
      if (com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.isFinite(
         var0
      )) {
         return var2;
      } else {
         return !com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.isFinite(
                  var2
               )
               && var0 != var2
            ? Double.NaN
            : var0;
      }
   }
}
