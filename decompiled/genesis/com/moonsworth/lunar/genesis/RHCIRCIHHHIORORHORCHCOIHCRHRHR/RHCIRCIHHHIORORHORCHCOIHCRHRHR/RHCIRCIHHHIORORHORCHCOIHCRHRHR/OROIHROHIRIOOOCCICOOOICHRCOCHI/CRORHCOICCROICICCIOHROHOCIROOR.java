package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.google.errorprone.annotations.DoNotMock;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Optional;
import java.util.Set;
import org.checkerframework.checker.nullness.qual.Nullable;

@DoNotMock("Use Optional.of(value) or Optional.absent()")
@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   serializable = true
)
public abstract class CRORHCOICCROICICCIOHROHOCIROOR<T> implements Serializable {
   private static final long CIRHIORIRICIOCOOCHHCIRRCIHIOOO = 0L;

   public static <T> CRORHCOICCROICICCIOHROHOCIROOR<T> COIOIICOHHRRROHORRRHOCIRRCRICI() {
      return RHCIRCIHHHIORORHORCHCOIHCRHRHR.OIRRHHOOHIHHHCOICCIHIIRICHCROO();
   }

   public static <T> CRORHCOICCROICICCIOHROHOCIROOR<T> ICIOORHRIRIRORIRCCHCRRRRHCRRRI(T var0) {
      return new IIHCRRRORCCHCOCRHOIHICRHROHRHO<>(COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull((T)var0));
   }

   public static <T> CRORHCOICCROICICCIOHROHOCIROOR<T> CRCHHCCCORHIHCICIIORCOORRRICCO(@Nullable T var0) {
      return (CRORHCOICCROICICCIOHROHOCIROOR<T>)(var0 == null ? COIOIICOHHRRROHORRRHOCIRRCRICI() : new IIHCRRRORCCHCOCRHOIHICRHROHRHO<>((T)var0));
   }

   @Nullable
   public static <T> CRORHCOICCROICICCIOHROHOCIROOR<T> CRRCORCHIOCRROCCCHRORCOORCCRCI(@Nullable Optional<T> var0) {
      return var0 == null ? null : CRCHHCCCORHIHCICIIORCOORRRICCO((T)var0.orElse(null));
   }

   @Nullable
   public static <T> Optional<T> OROIHROHIRIOOOCCICOOOICHRCOCHI(@Nullable CRORHCOICCROICICCIOHROHOCIROOR<T> var0) {
      return var0 == null ? null : var0.toJavaUtil();
   }

   public Optional<T> toJavaUtil() {
      return Optional.ofNullable(this.orNull());
   }

   CRORHCOICCROICICCIOHROHOCIROOR() {
   }

   public abstract boolean isPresent();

   public abstract T get();

   public abstract T or(T var1);

   public abstract CRORHCOICCROICICCIOHROHOCIROOR<T> RHCIRCIHHHIORORHORCHCOIHCRHRHR(CRORHCOICCROICICCIOHROHOCIROOR<? extends T> var1);

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   public abstract T RHCIRCIHHHIORORHORCHCOIHCRHRHR(HIRHRIOROIICIHRHHHOOHOIOICCCOI<? extends T> var1);

   @Nullable
   public abstract T orNull();

   public abstract Set<T> asSet();

   public abstract <V> CRORHCOICCROICICCIOHROHOCIROOR<V> RHCIRCIHHHIORORHORCHCOIHCRHRHR(HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<? super T, V> var1);

   @Override
   public abstract boolean equals(@Nullable Object var1);

   @Override
   public abstract int hashCode();

   @Override
   public abstract String toString();

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   public static <T> Iterable<T> presentInstances(final Iterable<? extends CRORHCOICCROICICCIOHROHOCIROOR<? extends T>> var0) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var0);
      return new Iterable<T>() {
         @Override
         public Iterator<T> iterator() {
            return new OROIHROHIRIOOOCCICOOOICHRCOCHI<T>() {
               private final Iterator<? extends CRORHCOICCROICICCIOHROHOCIROOR<? extends T>> IOHCIOCOOICHCCHCRHHICOHOIRHCCI = COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
                  var0.iterator()
               );

               @Override
               protected T computeNext() {
                  while (this.IOHCIOCOOICHCCHCRHHICOHOIRHCCI.hasNext()) {
                     CRORHCOICCROICICCIOHROHOCIROOR var1 = this.IOHCIOCOOICHCCHCRHHICOHOIRHCCI.next();
                     if (var1.isPresent()) {
                        return (T)var1.get();
                     }
                  }

                  return (T)this.IHOHCIOCHCOCCHOOOHOHIRORRCCORH();
               }
            };
         }
      };
   }
}
