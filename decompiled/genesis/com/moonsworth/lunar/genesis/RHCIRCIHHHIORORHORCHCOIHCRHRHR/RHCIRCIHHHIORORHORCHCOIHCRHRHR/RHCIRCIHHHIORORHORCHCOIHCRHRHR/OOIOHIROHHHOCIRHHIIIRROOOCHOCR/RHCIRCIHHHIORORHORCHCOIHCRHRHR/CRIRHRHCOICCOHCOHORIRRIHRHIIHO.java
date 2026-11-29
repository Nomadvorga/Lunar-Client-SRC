package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIIRCOCIRRROCRCICORRRIOCRRIRRC;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

@CanIgnoreReturnValue
@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
abstract class CRIRHRHCOICCOHCOHORIRRIHRHIIHO implements ExecutorService {
   private final ExecutorService COHCCOHRIHORHORHOCHHRROCRIIOHO;

   protected CRIRHRHCOICCOHCOHORIRRIHRHIIHO(ExecutorService var1) {
      this.COHCCOHRIHORHORHOCHHRROCRIIOHO = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
   }

   protected abstract <T> Callable<T> wrapTask(Callable<T> var1);

   protected Runnable wrapTask(Runnable var1) {
      final Callable var2 = this.wrapTask(Executors.callable(var1, null));
      return new Runnable() {
         @Override
         public void run() {
            try {
               var2.call();
            } catch (Exception var2x) {
               com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IHOIHCCHCHHOHRIIHHHIIRICOCICHO.throwIfUnchecked(
                  var2x
               );
               throw new RuntimeException(var2x);
            }
         }
      };
   }

   private <T> CIIRCOCIRRROCRCICORRRIOCRRIRRC<Callable<T>> IHOIHCCHCHHOHRIIHHHIIRICOCICHO(Collection<? extends Callable<T>> var1) {
      CIIRCOCIRRROCRCICORRRIOCRRIRRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = CIIRCOCIRRROCRCICORRRIOCRRIRRC.OCCORCOOIOICCRHCCOHHOIHCHRRRHR();

      for (Callable var4 : var1) {
         var2.RHCRORHHHHHOOICIOORORRHCIHOCII(this.wrapTask(var4));
      }

      return var2.IRICRCRCICCCCCROOCOOCOHRIORHRC();
   }

   @Override
   public final void execute(Runnable var1) {
      this.COHCCOHRIHORHORHOCHHRROCRIIOHO.execute(this.wrapTask(var1));
   }

   @Override
   public final <T> Future<T> submit(Callable<T> var1) {
      return this.COHCCOHRIHORHORHOCHHRROCRIIOHO
         .submit(
            this.wrapTask(
               com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
                  var1
               )
            )
         );
   }

   @Override
   public final Future<?> submit(Runnable var1) {
      return this.COHCCOHRIHORHORHOCHHRROCRIIOHO.submit(this.wrapTask(var1));
   }

   @Override
   public final <T> Future<T> submit(Runnable var1, T var2) {
      return this.COHCCOHRIHORHORHOCHHRROCRIIOHO.submit(this.wrapTask(var1), (T)var2);
   }

   @Override
   public final <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> var1) {
      return this.COHCCOHRIHORHORHOCHHRROCRIIOHO.invokeAll(this.IHOIHCCHCHHOHRIIHHHIIRICOCICHO(var1));
   }

   @Override
   public final <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> var1, long var2, TimeUnit var4) {
      return this.COHCCOHRIHORHORHOCHHRROCRIIOHO.invokeAll(this.IHOIHCCHCHHOHRIIHHHIIRICOCICHO(var1), var2, var4);
   }

   @Override
   public final <T> T invokeAny(Collection<? extends Callable<T>> var1) {
      return this.COHCCOHRIHORHORHOCHHRROCRIIOHO.invokeAny(this.IHOIHCCHCHHOHRIIHHHIIRICOCICHO(var1));
   }

   @Override
   public final <T> T invokeAny(Collection<? extends Callable<T>> var1, long var2, TimeUnit var4) {
      return this.COHCCOHRIHORHORHOCHHRROCRIIOHO.invokeAny(this.IHOIHCCHCHHOHRIIHHHIIRICOCICHO(var1), var2, var4);
   }

   @Override
   public final void shutdown() {
      this.COHCCOHRIHORHORHOCHHRROCRIIOHO.shutdown();
   }

   @Override
   public final List<Runnable> shutdownNow() {
      return this.COHCCOHRIHORHORHOCHHRROCRIIOHO.shutdownNow();
   }

   @Override
   public final boolean isShutdown() {
      return this.COHCCOHRIHORHORHOCHHRROCRIIOHO.isShutdown();
   }

   @Override
   public final boolean isTerminated() {
      return this.COHCCOHRIHORHORHOCHHRROCRIIOHO.isTerminated();
   }

   @Override
   public final boolean awaitTermination(long var1, TimeUnit var3) {
      return this.COHCCOHRIHORHORHOCHHRROCRIIOHO.awaitTermination(var1, var3);
   }
}
