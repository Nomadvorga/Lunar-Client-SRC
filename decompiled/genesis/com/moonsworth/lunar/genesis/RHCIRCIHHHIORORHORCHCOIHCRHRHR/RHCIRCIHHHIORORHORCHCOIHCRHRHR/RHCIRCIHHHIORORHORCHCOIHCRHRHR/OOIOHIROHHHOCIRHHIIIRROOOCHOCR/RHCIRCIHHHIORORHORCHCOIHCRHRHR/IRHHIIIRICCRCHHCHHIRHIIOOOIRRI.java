package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.j2objc.annotations.ReflectionSupport;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
@ReflectionSupport(ReflectionSupport.Level.FULL)
public class IRHHIIIRICCRCHHCHHIRHIIOOOIRRI extends Number implements Serializable {
   private static final long COROIHRRCIHCCOIIOORCIHRHICIOOO = 0L;
   private transient volatile long value;
   private static final AtomicLongFieldUpdater<IRHHIIIRICCRCHHCHHIRHIIOOOIRRI> OOIIOOHCHHHORRHOIHCHOHIHIOHHIO = AtomicLongFieldUpdater.newUpdater(
      IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.class, "value"
   );

   public IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(double var1) {
      this.value = Double.doubleToRawLongBits(var1);
   }

   public IRHHIIIRICCRCHHCHHIRHIIOOOIRRI() {
   }

   public final double IOHIRROIRRIOOHOHIRHCOIHIOCIRHR() {
      return Double.longBitsToDouble(this.value);
   }

   public final void CICCHHOOCIHHOIIORCICIIHCCHRHOI(double var1) {
      long var3 = Double.doubleToRawLongBits(var1);
      this.value = var3;
   }

   public final void RHROCRIRICCORHOOORCIROIHOORHCO(double var1) {
      long var3 = Double.doubleToRawLongBits(var1);
      OOIIOOHCHHHORRHOIHCHOHIHIOHHIO.lazySet(this, var3);
   }

   public final double RHORICHCROORHIOHCHRORIIIOOCRCC(double var1) {
      long var3 = Double.doubleToRawLongBits(var1);
      return Double.longBitsToDouble(OOIIOOHCHHHORRHOIHCHOHIHIOHHIO.getAndSet(this, var3));
   }

   public final boolean IOCOIHRIHHRHORIIHRHHRRHRRIIOOI(double var1, double var3) {
      return OOIIOOHCHHHORRHOIHCHOHIHIOHHIO.compareAndSet(this, Double.doubleToRawLongBits(var1), Double.doubleToRawLongBits(var3));
   }

   public final boolean IIHCRRRORCCHCOCRHOIHICRHROHRHO(double var1, double var3) {
      return OOIIOOHCHHHORRHOIHCHOHIHIOHHIO.weakCompareAndSet(this, Double.doubleToRawLongBits(var1), Double.doubleToRawLongBits(var3));
   }

   @CanIgnoreReturnValue
   public final double HOHCIIORCRCOOHROHHCICROHIIIHIR(double var1) {
      long var3;
      double var5;
      long var9;
      do {
         var3 = this.value;
         var5 = Double.longBitsToDouble(var3);
         double var7 = var5 + var1;
         var9 = Double.doubleToRawLongBits(var7);
      } while (!OOIIOOHCHHHORRHOIHCHOHIHIOHHIO.compareAndSet(this, var3, var9));

      return var5;
   }

   @CanIgnoreReturnValue
   public final double IORIOHRIRCHHOROIIIRIHHOIROIHRO(double var1) {
      long var3;
      double var7;
      long var9;
      do {
         var3 = this.value;
         double var5 = Double.longBitsToDouble(var3);
         var7 = var5 + var1;
         var9 = Double.doubleToRawLongBits(var7);
      } while (!OOIIOOHCHHHORRHOIHCHOHIHIOHHIO.compareAndSet(this, var3, var9));

      return var7;
   }

   @Override
   public String toString() {
      return Double.toString(this.IOHIRROIRRIOOHOHIRHCOIHIOCIRHR());
   }

   @Override
   public int intValue() {
      return (int)this.IOHIRROIRRIOOHOHIRHCOIHIOCIRHR();
   }

   @Override
   public long longValue() {
      return (long)this.IOHIRROIRRIOOHOHIRHCOIHIOCIRHR();
   }

   @Override
   public float floatValue() {
      return (float)this.IOHIRROIRRIOOHOHIRHCOIHIOCIRHR();
   }

   @Override
   public double doubleValue() {
      return this.IOHIRROIRRIOOHOHIRHCOIHIOCIRHR();
   }

   private void writeObject(ObjectOutputStream var1) {
      var1.defaultWriteObject();
      var1.writeDouble(this.IOHIRROIRRIOOHOHIRHCOIHIOCIRHR());
   }

   private void readObject(ObjectInputStream var1) {
      var1.defaultReadObject();
      this.CICCHHOOCIHHOIIORCICIIHCCHRHOI(var1.readDouble());
   }
}
