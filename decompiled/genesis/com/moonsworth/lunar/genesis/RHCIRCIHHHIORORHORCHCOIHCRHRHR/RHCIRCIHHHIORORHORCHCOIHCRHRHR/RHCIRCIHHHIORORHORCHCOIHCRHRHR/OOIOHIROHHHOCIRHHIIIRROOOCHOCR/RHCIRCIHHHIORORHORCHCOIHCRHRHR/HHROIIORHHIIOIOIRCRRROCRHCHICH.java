package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

@CanIgnoreReturnValue
@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
abstract class HHROIIORHHIIOIOIRCRRROCRHCHICH extends CRIRHRHCOICCOHCOHORIRRIHRHIIHO implements ScheduledExecutorService {
   final ScheduledExecutorService HRRHIOCIICIOCIHOHICRCOHOIIORHR;

   protected HHROIIORHHIIOIOIRCRRROCRHCHICH(ScheduledExecutorService var1) {
      super(var1);
      this.HRRHIOCIICIOCIHOHICRCOHOIIORHR = var1;
   }

   @Override
   public final ScheduledFuture<?> schedule(Runnable var1, long var2, TimeUnit var4) {
      return this.HRRHIOCIICIOCIHOHICRCOHOIIORHR.schedule(this.wrapTask(var1), var2, var4);
   }

   @Override
   public final <V> ScheduledFuture<V> schedule(Callable<V> var1, long var2, TimeUnit var4) {
      return this.HRRHIOCIICIOCIHOHICRCOHOIIORHR.schedule(this.wrapTask(var1), var2, var4);
   }

   @Override
   public final ScheduledFuture<?> scheduleAtFixedRate(Runnable var1, long var2, long var4, TimeUnit var6) {
      return this.HRRHIOCIICIOCIHOHICRCOHOIIORHR.scheduleAtFixedRate(this.wrapTask(var1), var2, var4, var6);
   }

   @Override
   public final ScheduledFuture<?> scheduleWithFixedDelay(Runnable var1, long var2, long var4, TimeUnit var6) {
      return this.HRRHIOCIICIOCIHOHICRCOHOIIORHR.scheduleWithFixedDelay(this.wrapTask(var1), var2, var4, var6);
   }
}
