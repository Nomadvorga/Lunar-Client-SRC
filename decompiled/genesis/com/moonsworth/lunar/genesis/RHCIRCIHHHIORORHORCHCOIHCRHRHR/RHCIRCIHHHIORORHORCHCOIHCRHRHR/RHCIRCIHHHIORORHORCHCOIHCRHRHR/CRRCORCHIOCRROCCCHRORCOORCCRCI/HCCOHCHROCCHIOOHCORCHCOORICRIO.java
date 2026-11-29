package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Random;
import org.checkerframework.checker.nullness.qual.Nullable;
import sun.misc.Unsafe;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
abstract class HCCOHCHROCCHIOOHCORCHCOORICRIO extends Number {
   static final ThreadLocal<int[]> OHHIHIICHCOIICOROIOHRHCCCCICOO = new ThreadLocal<>();
   static final Random CCOICIOHRHRHRIICRCRROORHCIICIC = new Random();
   static final int IHRIHOCOROCHRHOCIHOCIICICOHHII = Runtime.getRuntime().availableProcessors();
   @Nullable
   transient volatile HCCOHCHROCCHIOOHCORCHCOORICRIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR[] IROIICOICOHORCOHIHRRHCHOOHICII;
   transient volatile long base;
   transient volatile int busy;
   private static final Unsafe RROHOIROIROIICRCHHOOORIHOOCOOH;
   private static final long RCCCRIHRRCCCHRCIIIROOIOHOORHIH;
   private static final long HRIHCRHRIOOIORRIROROOCOOCIRCRC;

   final boolean CIHCCCICCIHOORHHIIORCHICRIROCI(long var1, long var3) {
      return RROHOIROIROIICRCHHOOORIHOOCOOH.compareAndSwapLong(this, RCCCRIHRRCCCHRCIIIROOIOHOORHIH, var1, var3);
   }

   final boolean IRIROHRCIIIRCRCOHIIHRCHHRIIHIR() {
      return RROHOIROIROIICRCHHOOORIHOOCOOH.compareAndSwapInt(this, HRIHCRHRIOOIORRIROROOCOOCIRCRC, 0, 1);
   }

   abstract long fn(long var1, long var3);

   final void OROIHROHIRIOOOCCICOOOICHRCOCHI(long var1, @Nullable int[] var3, boolean var4) {
      int var5;
      if (var3 == null) {
         OHHIHIICHCOIICOROIOHRHCCCCICOO.set(var3 = new int[1]);
         int var6 = CCOICIOHRHRHRIICRCRROORHCIICIC.nextInt();
         var5 = var3[0] = var6 == 0 ? 1 : var6;
      } else {
         var5 = var3[0];
      }

      boolean var34 = false;

      while (true) {
         HCCOHCHROCCHIOOHCORCHCOORICRIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR[] var7 = this.IROIICOICOHORCOHIHRRHCHOOHICII;
         int var9;
         if (this.IROIICOICOHORCOHIHRRHCHOOHICII != null && (var9 = var7.length) > 0) {
            HCCOHCHROCCHIOOHCORCHCOORICRIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var8;
            if ((var8 = var7[var9 - 1 & var5]) == null) {
               if (this.busy == 0) {
                  HCCOHCHROCCHIOOHCORCHCOORICRIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var36 = new HCCOHCHROCCHIOOHCORCHCOORICRIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1);
                  if (this.busy == 0 && this.IRIROHRCIIIRCRCOHIIHRCHHRIIHIR()) {
                     boolean var38 = false;

                     try {
                        HCCOHCHROCCHIOOHCORCHCOORICRIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR[] var14 = this.IROIICOICOHORCOHIHRRHCHOOHICII;
                        int var15;
                        int var16;
                        if (this.IROIICOICOHORCOHIHRRHCHOOHICII != null && (var15 = var14.length) > 0 && var14[var16 = var15 - 1 & var5] == null) {
                           var14[var16] = var36;
                           var38 = true;
                        }
                     } finally {
                        this.busy = 0;
                     }

                     if (var38) {
                        break;
                     }
                     continue;
                  }
               }

               var34 = false;
            } else if (!var4) {
               var4 = true;
            } else {
               long var35;
               if (var8.OHOICORIHCIHIRCCHHCIRHIIICOOIH(var35 = var8.value, this.fn(var35, var1))) {
                  break;
               }

               if (var9 >= IHRIHOCOROCHRHOCIHOCIICICOHHII || this.IROIICOICOHORCOHIHRRHCHOOHICII != var7) {
                  var34 = false;
               } else if (!var34) {
                  var34 = true;
               } else if (this.busy == 0 && this.IRIROHRCIIIRCRCOHIIHRCHHRIIHIR()) {
                  try {
                     if (this.IROIICOICOHORCOHIHRRHCHOOHICII == var7) {
                        HCCOHCHROCCHIOOHCORCHCOORICRIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR[] var37 = new HCCOHCHROCCHIOOHCORCHCOORICRIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR[var9
                           << 1];

                        for (int var39 = 0; var39 < var9; var39++) {
                           var37[var39] = var7[var39];
                        }

                        this.IROIICOICOHORCOHIHRRHCHOOHICII = var37;
                     }
                  } finally {
                     this.busy = 0;
                  }

                  var34 = false;
                  continue;
               }
            }

            int var32 = var5 ^ var5 << 13;
            int var33 = var32 ^ var32 >>> 17;
            var5 = var33 ^ var33 << 5;
            var3[0] = var5;
         } else if (this.busy == 0 && this.IROIICOICOHORCOHIHRRHCHOOHICII == var7 && this.IRIROHRCIIIRCRCOHIIHRCHHRIIHIR()) {
            boolean var12 = false;

            try {
               if (this.IROIICOICOHORCOHIHRRHCHOOHICII == var7) {
                  HCCOHCHROCCHIOOHCORCHCOORICRIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR[] var13 = new HCCOHCHROCCHIOOHCORCHCOORICRIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR[2];
                  var13[var5 & 1] = new HCCOHCHROCCHIOOHCORCHCOORICRIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1);
                  this.IROIICOICOHORCOHIHRRHCHOOHICII = var13;
                  var12 = true;
               }
            } finally {
               this.busy = 0;
            }

            if (var12) {
               break;
            }
         } else {
            long var10;
            if (this.CIHCCCICCIHOORHHIIORCHICRIROCI(var10 = this.base, this.fn(var10, var1))) {
               break;
            }
         }
      }
   }

   final void OHORIROHIOCOROIHOCCRIRROCOIHHH(long var1) {
      HCCOHCHROCCHIOOHCORCHCOORICRIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR[] var3 = this.IROIICOICOHORCOHIHRRHCHOOHICII;
      this.base = var1;
      if (var3 != null) {
         for (HCCOHCHROCCHIOOHCORCHCOORICRIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var6 : var3) {
            if (var6 != null) {
               var6.value = var1;
            }
         }
      }
   }

   private static Unsafe getUnsafe() {
      try {
         return Unsafe.getUnsafe();
      } catch (SecurityException var2) {
         try {
            return AccessController.doPrivileged(new PrivilegedExceptionAction<Unsafe>() {
               public Unsafe run() {
                  Class<Unsafe> var1 = Unsafe.class;

                  for (Field var5 : var1.getDeclaredFields()) {
                     var5.setAccessible(true);
                     Object var6 = var5.get(null);
                     if (var1.isInstance(var6)) {
                        return var1.cast(var6);
                     }
                  }

                  throw new NoSuchFieldError("the Unsafe");
               }
            });
         } catch (PrivilegedActionException var1) {
            throw new RuntimeException("Could not initialize intrinsics", var1.getCause());
         }
      }
   }

   static {
      try {
         RROHOIROIROIICRCHHOOORIHOOCOOH = getUnsafe();
         Class<HCCOHCHROCCHIOOHCORCHCOORICRIO> var0 = HCCOHCHROCCHIOOHCORCHCOORICRIO.class;
         RCCCRIHRRCCCHRCIIIROOIOHOORHIH = RROHOIROIROIICRCHHOOORIHOOCOOH.objectFieldOffset(var0.getDeclaredField("base"));
         HRIHCRHRIOOIORRIROROOCOOCIRCRC = RROHOIROIROIICRCHHOOORIHOOCOOH.objectFieldOffset(var0.getDeclaredField("busy"));
      } catch (Exception var1) {
         throw new Error(var1);
      }
   }

   static final class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
      volatile long p0;
      volatile long p1;
      volatile long p2;
      volatile long p3;
      volatile long p4;
      volatile long p5;
      volatile long p6;
      volatile long value;
      volatile long q0;
      volatile long q1;
      volatile long q2;
      volatile long q3;
      volatile long q4;
      volatile long q5;
      volatile long q6;
      private static final Unsafe RHHCCHCICCICRCOHRCIHRCHRRRIHRH;
      private static final long CIROHRIIRHRRCCROCCCCRRCHOOCIHH;

      RHCIRCIHHHIORORHORCHCOIHCRHRHR(long var1) {
         this.value = var1;
      }

      final boolean OHOICORIHCIHIRCCHHCIRHIIICOOIH(long var1, long var3) {
         return RHHCCHCICCICRCOHRCIHRCHRRRIHRH.compareAndSwapLong(this, CIROHRIIRHRRCCROCCCCRRCHOOCIHH, var1, var3);
      }

      static {
         try {
            RHHCCHCICCICRCOHRCIHRCHRRRIHRH = HCCOHCHROCCHIOOHCORCHCOORICRIO.getUnsafe();
            Class<HCCOHCHROCCHIOOHCORCHCOORICRIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR> var0 = HCCOHCHROCCHIOOHCORCHCOORICRIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class;
            CIROHRIIRHRRCCROCCCCRRCHOOCIHH = RHHCCHCICCICRCOHRCIHRCHRRRIHRH.objectFieldOffset(var0.getDeclaredField("value"));
         } catch (Exception var1) {
            throw new Error(var1);
         }
      }
   }
}
