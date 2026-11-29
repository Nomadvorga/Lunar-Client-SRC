package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   emulated = true
)
public final class HICIOHHOROCHOCRHOHCCHHOCCIHOHO {
   private final RORHIICOCCORRHOOCIHRHRCOCRHHOR OCHROHOOOOIHHCOCCOHHOHCHOIRCIC;
   private boolean isRunning;
   private long elapsedNanos;
   private long startTick;

   public static HICIOHHOROCHOCRHOHCCHHOCCIHOHO RIIRRIHHOHIICHOHRHROIOOOOHHHCI() {
      return new HICIOHHOROCHOCRHOHCCHHOCCIHOHO();
   }

   public static HICIOHHOROCHOCRHOHCCHHOCCIHOHO RHCIRCIHHHIORORHORCHCOIHCRHRHR(RORHIICOCCORRHOOCIHRHRCOCRHHOR var0) {
      return new HICIOHHOROCHOCRHOHCCHHOCCIHOHO(var0);
   }

   public static HICIOHHOROCHOCRHOHCCHHOCCIHOHO CHCROICCRCIIHIRCHHIHRIHCRIRHRI() {
      return new HICIOHHOROCHOCRHOHCCHHOCCIHOHO().HCRHOIOICHHCOROIOOCORHCIIOHRII();
   }

   public static HICIOHHOROCHOCRHOHCCHHOCCIHOHO OROIHROHIRIOOOCCICOOOICHRCOCHI(RORHIICOCCORRHOOCIHRHRCOCRHHOR var0) {
      return new HICIOHHOROCHOCRHOHCCHHOCCIHOHO(var0).HCRHOIOICHHCOROIOOCORHCIIOHRII();
   }

   HICIOHHOROCHOCRHOHCCHHOCCIHOHO() {
      this.OCHROHOOOOIHHCOCCOHHOHCHOIRCIC = RORHIICOCCORRHOOCIHRHRCOCRHHOR.IORIOICIIRROCOHCIHICRIOCRHHIIO();
   }

   HICIOHHOROCHOCRHOHCCHHOCCIHOHO(RORHIICOCCORRHOOCIHRHRCOCRHHOR var1) {
      this.OCHROHOOOOIHHCOCCOHHOHCHOIRCIC = COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1, "ticker");
   }

   public boolean isRunning() {
      return this.isRunning;
   }

   @CanIgnoreReturnValue
   public HICIOHHOROCHOCRHOHCCHHOCCIHOHO HCRHOIOICHHCOROIOOCORHCIIOHRII() {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkState(!this.isRunning, "This stopwatch is already running.");
      this.isRunning = true;
      this.startTick = this.OCHROHOOOOIHHCOCCOHHOHCHOIRCIC.read();
      return this;
   }

   @CanIgnoreReturnValue
   public HICIOHHOROCHOCRHOHCCHHOCCIHOHO RCCHIOCOOHCHOHCORORHCORHHIOCHO() {
      long var1 = this.OCHROHOOOOIHHCOCCOHHOHCHOIRCIC.read();
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkState(this.isRunning, "This stopwatch is already stopped.");
      this.isRunning = false;
      this.elapsedNanos = this.elapsedNanos + (var1 - this.startTick);
      return this;
   }

   @CanIgnoreReturnValue
   public HICIOHHOROCHOCRHOHCCHHOCCIHOHO HIRHRHRHRHRIRHCOHCRIHCIHRHORIR() {
      this.elapsedNanos = 0L;
      this.isRunning = false;
      return this;
   }

   private long elapsedNanos() {
      return this.isRunning ? this.OCHROHOOOOIHHCOCCOHHOHCHOIRCIC.read() - this.startTick + this.elapsedNanos : this.elapsedNanos;
   }

   public long elapsed(TimeUnit var1) {
      return var1.convert(this.elapsedNanos(), TimeUnit.NANOSECONDS);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public Duration elapsed() {
      return Duration.ofNanos(this.elapsedNanos());
   }

   @Override
   public String toString() {
      long var1 = this.elapsedNanos();
      TimeUnit var3 = chooseUnit(var1);
      double var4 = (double)var1 / (double)TimeUnit.NANOSECONDS.convert(1L, var3);
      return IICORCHRCRCHRIRHCRRORIIRORCHCC.formatCompact4Digits(var4) + " " + abbreviate(var3);
   }

   private static TimeUnit chooseUnit(long var0) {
      if (TimeUnit.DAYS.convert(var0, TimeUnit.NANOSECONDS) > 0L) {
         return TimeUnit.DAYS;
      } else if (TimeUnit.HOURS.convert(var0, TimeUnit.NANOSECONDS) > 0L) {
         return TimeUnit.HOURS;
      } else if (TimeUnit.MINUTES.convert(var0, TimeUnit.NANOSECONDS) > 0L) {
         return TimeUnit.MINUTES;
      } else if (TimeUnit.SECONDS.convert(var0, TimeUnit.NANOSECONDS) > 0L) {
         return TimeUnit.SECONDS;
      } else if (TimeUnit.MILLISECONDS.convert(var0, TimeUnit.NANOSECONDS) > 0L) {
         return TimeUnit.MILLISECONDS;
      } else {
         return TimeUnit.MICROSECONDS.convert(var0, TimeUnit.NANOSECONDS) > 0L ? TimeUnit.MICROSECONDS : TimeUnit.NANOSECONDS;
      }
   }

   private static String abbreviate(TimeUnit var0) {
      switch (var0) {
         case NANOSECONDS:
            return "ns";
         case MICROSECONDS:
            return "μs";
         case MILLISECONDS:
            return "ms";
         case SECONDS:
            return "s";
         case MINUTES:
            return "min";
         case HOURS:
            return "h";
         case DAYS:
            return "d";
         default:
            throw new AssertionError();
      }
   }
}
