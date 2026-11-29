package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH;

import java.util.concurrent.atomic.AtomicReferenceArray;

public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   public static final int RCIRHRIIOOCHHCCOCRRIHIOOHRRRRR = 0;
   public static final int CCHRICOHHOHCROIRRIHHHCRIIOHCIR = 1;
   public static final int CIHIOOHOIOIHCICOORICHICOCIHOIO = 2;
   public static final int ROORCOICRHORHOCIHIROHCRRCOIORC = 3;
   public static final int RRIHOCIHORICRICIHCIOIHIHRCIHRI = 0;
   public static final int RRCOICIROOHIRHHORRROCROCRHRROO = 1;
   public static final int OROHRHHHCICRHIIIIRIROROCCOOOIO = 2;
   public static final int RHICHHHCCCHHCHCHCCCHHRIOHICCHR = 3;
   private static final int[] COHCHICOHHCCIHRROCHOCORIHROIIH = new int[]{8000, 8000, 2000, 2000};
   private static final int[] OICOIICHIHIHHOIOCRRHICCOOIOOHI = new int[]{4000, 4000, 200, 200};
   protected final AtomicReferenceArray<byte[]> HHIRCRHHHCRRIHCICIOIOOOICOHHCI;
   protected final AtomicReferenceArray<char[]> HCCCOOOHIICOOIRRRIHCOHHIRRRCCC;

   public RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
      this(4, 4);
   }

   protected RHCIRCIHHHIORORHORCHCOIHCRHRHR(int var1, int var2) {
      this.HHIRCRHHHCRRIHCICIOIOOOICOHHCI = new AtomicReferenceArray<>(var1);
      this.HCCCOOOHIICOOIRRRIHCOHHIRRRCCC = new AtomicReferenceArray<>(var2);
   }

   public final byte[] IHOCOIIIIHIRIIHCOHOIRHIIOOHCCO(int var1) {
      return this.ORCCRCHOOIOCCORIRHICIIOCHIHHHO(var1, 0);
   }

   public byte[] ORCCRCHOOIOCCORIRHICIIOCHIHHHO(int var1, int var2) {
      int var3 = this.HIOOIIIHCHCRCOHHCIICOOHROCHOHI(var1);
      if (var2 < var3) {
         var2 = var3;
      }

      byte[] var4 = this.HHIRCRHHHCRRIHCICIOIOOOICOHHCI.getAndSet(var1, null);
      if (var4 == null || var4.length < var2) {
         var4 = this.IHHRCROORHHROOHORRIIIIOOIRHHRR(var2);
      }

      return var4;
   }

   public void ORHIICHHOORORCHROCCICIIICCRHHI(int var1, byte[] var2) {
      this.HHIRCRHHHCRRIHCICIOIOOOICOHHCI.set(var1, var2);
   }

   public final char[] CHCCHHRRCCIRHIIHHCORIIICROIHCH(int var1) {
      return this.HCIRROOCRRCOOOHIHHHHCRCCICHROI(var1, 0);
   }

   public char[] HCIRROOCRRCOOOHIHHHHCRCCICHROI(int var1, int var2) {
      int var3 = this.OHHHHIIHCCCCRIORRRIHCOROCRCCHI(var1);
      if (var2 < var3) {
         var2 = var3;
      }

      char[] var4 = this.HCCCOOOHIICOOIRRRIHCOHHIRRRCCC.getAndSet(var1, null);
      if (var4 == null || var4.length < var2) {
         var4 = this.OROHIHICIOICOHRHIIIICCCHRROICR(var2);
      }

      return var4;
   }

   public void ORHIICHHOORORCHROCCICIIICCRHHI(int var1, char[] var2) {
      this.HCCCOOOHIICOOIRRRIHCOHHIRRRCCC.set(var1, var2);
   }

   protected int HIOOIIIHCHCRCOHHCIICOOHROCHOHI(int var1) {
      return COHCHICOHHCCIHRROCHOCORIHROIIH[var1];
   }

   protected int OHHHHIIHCCCCRIORRRIHCOROCRCCHI(int var1) {
      return OICOIICHIHIHHOIOCRRHICCOOIOOHI[var1];
   }

   protected byte[] IHHRCROORHHROOHORRIIIIOOIRHHRR(int var1) {
      return new byte[var1];
   }

   protected char[] OROHIHICIOICOHRHIIIICCCHRROICR(int var1) {
      return new char[var1];
   }
}
