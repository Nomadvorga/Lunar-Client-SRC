package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHROOHRCHRHHHHROHIIOIRHCRROCR;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

@CanIgnoreReturnValue
@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
public abstract class IOCOIHRIHHRHORIIHRHHRRHRRIIOOI<V> extends CIHROOHRCHRHHHHROHIIOIRHCRROCR implements Future<V> {
   protected IOCOIHRIHHRHORIIHRHHRRHRRIIOOI() {
   }

   protected abstract Future<? extends V> delegate();

   @Override
   public boolean cancel(boolean var1) {
      return this.delegate().cancel(var1);
   }

   @Override
   public boolean isCancelled() {
      return this.delegate().isCancelled();
   }

   @Override
   public boolean isDone() {
      return this.delegate().isDone();
   }

   @Override
   public V get() {
      return (V)this.delegate().get();
   }

   @Override
   public V get(long var1, TimeUnit var3) {
      return (V)this.delegate().get(var1, var3);
   }

   public abstract static class RHCIRCIHHHIORORHORCHCOIHCRHRHR<V> extends IOCOIHRIHHRHORIIHRHHRRHRRIIOOI<V> {
      private final Future<V> IHOOCIRRRROCHOIORHHCRRCIORCOII;

      protected RHCIRCIHHHIORORHORCHCOIHCRHRHR(Future<V> var1) {
         this.IHOOCIRRRROCHOIORHHCRRCIORCOII = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
      }

      @Override
      protected final Future<V> delegate() {
         return this.IHOOCIRRRROCHOIORHHCRRCIORCOII;
      }
   }
}
