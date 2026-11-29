package org.checkerframework.checker.units;

import org.checkerframework.checker.units.qual.A;
import org.checkerframework.checker.units.qual.C;
import org.checkerframework.checker.units.qual.K;
import org.checkerframework.checker.units.qual.cd;
import org.checkerframework.checker.units.qual.degrees;
import org.checkerframework.checker.units.qual.g;
import org.checkerframework.checker.units.qual.h;
import org.checkerframework.checker.units.qual.kg;
import org.checkerframework.checker.units.qual.km;
import org.checkerframework.checker.units.qual.km2;
import org.checkerframework.checker.units.qual.kmPERh;
import org.checkerframework.checker.units.qual.m;
import org.checkerframework.checker.units.qual.m2;
import org.checkerframework.checker.units.qual.mPERs;
import org.checkerframework.checker.units.qual.mPERs2;
import org.checkerframework.checker.units.qual.min;
import org.checkerframework.checker.units.qual.mm;
import org.checkerframework.checker.units.qual.mm2;
import org.checkerframework.checker.units.qual.mol;
import org.checkerframework.checker.units.qual.radians;
import org.checkerframework.checker.units.qual.s;

public class UnitsTools {
   @mPERs2
   public static final int mPERs2 = 1;
   @radians
   public static final double rad = 1.0;
   @degrees
   public static final double deg = 1.0;
   @mm2
   public static final int mm2 = 1;
   @m2
   public static final int m2 = 1;
   @km2
   public static final int km2 = 1;
   @A
   public static final int A = 1;
   @cd
   public static final int cd = 1;
   @mm
   public static final int mm = 1;
   @m
   public static final int m = 1;
   @km
   public static final int km = 1;
   @g
   public static final int g = 1;
   @kg
   public static final int kg = 1;
   @mPERs
   public static final int mPERs = 1;
   @kmPERh
   public static final int kmPERh = 1;
   @mol
   public static final int mol = 1;
   @K
   public static final int K = 1;
   @C
   public static final int C = 1;
   @s
   public static final int s = 1;
   @min
   public static final int min = 1;
   @h
   public static final int h = 1;

   @radians
   public static double toRadians(@degrees double var0) {
      return Math.toRadians(var0);
   }

   @degrees
   public static double toDegrees(@radians double var0) {
      return Math.toDegrees(var0);
   }

   @m
   public static int fromMilliMeterToMeter(@mm int var0) {
      return var0 / 1000;
   }

   @mm
   public static int fromMeterToMilliMeter(@m int var0) {
      return var0 * 1000;
   }

   @km
   public static int fromMeterToKiloMeter(@m int var0) {
      return var0 / 1000;
   }

   @m
   public static int fromKiloMeterToMeter(@km int var0) {
      return var0 * 1000;
   }

   @kg
   public static int fromGramToKiloGram(@g int var0) {
      return var0 / 1000;
   }

   @g
   public static int fromKiloGramToGram(@kg int var0) {
      return var0 * 1000;
   }

   @kmPERh
   public static double fromMeterPerSecondToKiloMeterPerHour(@mPERs double var0) {
      return var0 * 3.6;
   }

   @mPERs
   public static double fromKiloMeterPerHourToMeterPerSecond(@kmPERh double var0) {
      return var0 / 3.6;
   }

   @C
   public static int fromKelvinToCelsius(@K int var0) {
      return var0 - 273;
   }

   @K
   public static int fromCelsiusToKelvin(@C int var0) {
      return var0 + 273;
   }

   @min
   public static int fromSecondToMinute(@s int var0) {
      return var0 / 60;
   }

   @s
   public static int fromMinuteToSecond(@min int var0) {
      return var0 * 60;
   }

   @h
   public static int fromMinuteToHour(@min int var0) {
      return var0 / 60;
   }

   @min
   public static int fromHourToMinute(@h int var0) {
      return var0 * 60;
   }
}
