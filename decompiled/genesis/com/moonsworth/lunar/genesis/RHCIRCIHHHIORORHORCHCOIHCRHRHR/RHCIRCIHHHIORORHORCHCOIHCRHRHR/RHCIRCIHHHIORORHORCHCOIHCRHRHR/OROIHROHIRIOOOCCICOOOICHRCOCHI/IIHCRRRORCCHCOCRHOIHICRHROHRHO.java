package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import java.util.Collections;
import java.util.Set;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
final class IIHCRRRORCCHCOCRHOIHICRHROHRHO<T> extends CRORHCOICCROICICCIOHROHOCIROOR<T> {
   private final T CROCRIIIHIIROOOHRRCCRHHOHIOHCH;
   private static final long ORRHIROHCIRCIOOHROOHOOCCOORHRI = 0L;

   IIHCRRRORCCHCOCRHOIHICRHROHRHO(T var1) {
      this.CROCRIIIHIIROOOHRRCCRHHOHIOHCH = (T)var1;
   }

   @Override
   public boolean isPresent() {
      return true;
   }

   @Override
   public T get() {
      return this.CROCRIIIHIIROOOHRRCCRHHOHIOHCH;
   }

   @Override
   public T or(T var1) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1, "use Optional.orNull() instead of Optional.or(null)");
      return this.CROCRIIIHIIROOOHRRCCRHHOHIOHCH;
   }

   @Override
   public CRORHCOICCROICICCIOHROHOCIROOR<T> RHCIRCIHHHIORORHORCHCOIHCRHRHR(CRORHCOICCROICICCIOHROHOCIROOR<? extends T> var1) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1);
      return this;
   }

   @Override
   public T RHCIRCIHHHIORORHORCHCOIHCRHRHR(HIRHRIOROIICIHRHHHOOHOIOICCCOI<? extends T> var1) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1);
      return this.CROCRIIIHIIROOOHRRCCRHHOHIOHCH;
   }

   @Override
   public T orNull() {
      return this.CROCRIIIHIIROOOHRRCCRHHOHIOHCH;
   }

   @Override
   public Set<T> asSet() {
      return Collections.singleton(this.CROCRIIIHIIROOOHRRCCRHHOHIOHCH);
   }

   @Override
   public <V> CRORHCOICCROICICCIOHROHOCIROOR<V> RHCIRCIHHHIORORHORCHCOIHCRHRHR(HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<? super T, V> var1) {
      return (CRORHCOICCROICICCIOHROHOCIROOR<V>)(new IIHCRRRORCCHCOCRHOIHICRHROHRHO<>(
         COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1.apply(this.CROCRIIIHIIROOOHRRCCRHHOHIOHCH), "the Function passed to Optional.transform() must not return null."
         )
      ));
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      if (var1 instanceof IIHCRRRORCCHCOCRHOIHICRHROHRHO) {
         IIHCRRRORCCHCOCRHOIHICRHROHRHO var2 = (IIHCRRRORCCHCOCRHOIHICRHROHRHO)var1;
         return this.CROCRIIIHIIROOOHRRCCRHHOHIOHCH.equals(var2.CROCRIIIHIIROOOHRRCCRHHOHIOHCH);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return 1502476572 + this.CROCRIIIHIIROOOHRRCCRHHOHIOHCH.hashCode();
   }

   @Override
   public String toString() {
      return "Optional.of(" + this.CROCRIIIHIIROOOHRRCCRHHOHIOHCH + ")";
   }
}
