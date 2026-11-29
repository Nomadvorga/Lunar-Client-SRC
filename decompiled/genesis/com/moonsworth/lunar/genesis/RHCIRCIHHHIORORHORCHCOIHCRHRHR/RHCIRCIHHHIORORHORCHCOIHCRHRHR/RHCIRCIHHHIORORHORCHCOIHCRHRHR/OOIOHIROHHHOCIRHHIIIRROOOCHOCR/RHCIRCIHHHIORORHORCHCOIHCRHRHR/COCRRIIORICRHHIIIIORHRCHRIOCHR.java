package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHROOHRCHRHHHHROHIIOIRHCRROCR;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

@CanIgnoreReturnValue
@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
public abstract class COCRRIIORICRHHIIIIORHRCHRIOCHR extends CIHROOHRCHRHHHHROHIIOIRHCRROCR implements ExecutorService {
   protected COCRRIIORICRHHIIIIORHRCHRIOCHR() {
   }

   protected abstract ExecutorService delegate();

   @Override
   public boolean awaitTermination(long var1, TimeUnit var3) {
      return this.delegate().awaitTermination(var1, var3);
   }

   @Override
   public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> var1) {
      return this.delegate().invokeAll(var1);
   }

   @Override
   public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> var1, long var2, TimeUnit var4) {
      return this.delegate().invokeAll(var1, var2, var4);
   }

   @Override
   public <T> T invokeAny(Collection<? extends Callable<T>> var1) {
      return this.delegate().invokeAny(var1);
   }

   @Override
   public <T> T invokeAny(Collection<? extends Callable<T>> var1, long var2, TimeUnit var4) {
      return this.delegate().invokeAny(var1, var2, var4);
   }

   @Override
   public boolean isShutdown() {
      return this.delegate().isShutdown();
   }

   @Override
   public boolean isTerminated() {
      return this.delegate().isTerminated();
   }

   @Override
   public void shutdown() {
      this.delegate().shutdown();
   }

   @Override
   public List<Runnable> shutdownNow() {
      return this.delegate().shutdownNow();
   }

   @Override
   public void execute(Runnable var1) {
      this.delegate().execute(var1);
   }

   @Override
   public <T> Future<T> submit(Callable<T> var1) {
      return this.delegate().submit(var1);
   }

   @Override
   public Future<?> submit(Runnable var1) {
      return this.delegate().submit(var1);
   }

   @Override
   public <T> Future<T> submit(Runnable var1, T var2) {
      return this.delegate().submit(var1, (T)var2);
   }
}
