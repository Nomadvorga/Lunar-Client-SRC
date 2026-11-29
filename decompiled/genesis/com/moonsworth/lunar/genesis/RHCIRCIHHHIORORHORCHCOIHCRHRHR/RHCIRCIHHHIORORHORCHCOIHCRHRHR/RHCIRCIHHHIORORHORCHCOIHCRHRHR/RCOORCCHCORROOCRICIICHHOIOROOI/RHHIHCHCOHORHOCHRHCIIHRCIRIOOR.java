package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RCOORCCHCORROOCRICIICHHOIOROOI;

import com.google.j2objc.annotations.Weak;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.Executor;
import org.checkerframework.checker.nullness.qual.Nullable;

class RHHIHCHCOHORHOCHRHCIIHRCIRIOOR {
   @Weak
   private CCCRIROROCORHRRIIOCIOHRCROIOHH RHRCHIHHIHROHIRHORCRHCROOROORI;
   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH
   final Object RRIHHIOCIHHHRRICCHOHRIHHIHHIIO;
   private final Method IIHHROOORIORHCRORCROIORRRRRHCC;
   private final Executor CIOIRRHHHCRCCRHHIOIHCRORRHOIOO;

   static RHHIHCHCOHORHOCHRHCIIHRCIRIOOR RHCIRCIHHHIORORHORCHCOIHCRHRHR(CCCRIROROCORHRRIIOCIOHRCROIOHH var0, Object var1, Method var2) {
      return (RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)(isDeclaredThreadSafe(var2)
         ? new RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var0, var1, var2)
         : new RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1, var2));
   }

   private RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(CCCRIROROCORHRRIIOCIOHRCROIOHH var1, Object var2, Method var3) {
      this.RHRCHIHHIHROHIRHORCRHCROOROORI = var1;
      this.RRIHHIOCIHHHRRICCHOHRIHHIHHIIO = COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var2);
      this.IIHHROOORIORHCRORCROIORRRRRHCC = var3;
      var3.setAccessible(true);
      this.CIOIRRHHHCRCCRHHIOIHCRORRHOIOO = var1.CHICRHHHIIOIRHORORIICIOIIORORI();
   }

   final void RIIRCHROICOICIIOHCRRRIRRROCORI(final Object var1) {
      this.CIOIRRHHHCRCCRHHIOIHCRORRHOIOO
         .execute(
            new Runnable() {
               @Override
               public void run() {
                  try {
                     RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.this.invokeSubscriberMethod(var1);
                  } catch (InvocationTargetException var2) {
                     RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.this.RHRCHIHHIHROHIRHORCRHCROOROORI
                        .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2.getCause(), RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.this.IORCHCCOCCCRIIIRCCIOIHRCCIROIC(var1));
                  }
               }
            }
         );
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH
   void invokeSubscriberMethod(Object var1) {
      try {
         this.IIHHROOORIORHCRORCROIORRRRRHCC.invoke(this.RRIHHIOCIHHHRRICCHOHRIHHIHHIIO, COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1));
      } catch (IllegalArgumentException var3) {
         throw new Error("Method rejected target/argument: " + var1, var3);
      } catch (IllegalAccessException var4) {
         throw new Error("Method became inaccessible: " + var1, var4);
      } catch (InvocationTargetException var5) {
         if (var5.getCause() instanceof Error) {
            throw (Error)var5.getCause();
         } else {
            throw var5;
         }
      }
   }

   private CRRCORCHIOCRROCCCHRORCOORCCRCI IORCHCCOCCCRIIIRCCIOIHRCCIROIC(Object var1) {
      return new CRRCORCHIOCRROCCCHRORCOORCCRCI(
         this.RHRCHIHHIHROHIRHORCRHCROOROORI, var1, this.RRIHHIOCIHHHRRICCHOHRIHHIHHIIO, this.IIHHROOORIORHCRORCROIORRRRRHCC
      );
   }

   @Override
   public final int hashCode() {
      return (31 + this.IIHHROOORIORHCRORCROIORRRRRHCC.hashCode()) * 31 + System.identityHashCode(this.RRIHHIOCIHHHRRICCHOHRIHHIHHIIO);
   }

   @Override
   public final boolean equals(@Nullable Object var1) {
      if (!(var1 instanceof RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)) {
         return false;
      } else {
         RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var2 = (RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var1;
         return this.RRIHHIOCIHHHRRICCHOHRIHHIHHIIO == var2.RRIHHIOCIHHHRRICCHOHRIHHIHHIIO
            && this.IIHHROOORIORHCRORCROIORRRRRHCC.equals(var2.IIHHROOORIORHCRORCROIORRRRRHCC);
      }
   }

   private static boolean isDeclaredThreadSafe(Method var0) {
      return var0.getAnnotation(
            com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class
         )
         != null;
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH
   static final class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends RHHIHCHCOHORHOCHRHCIIHRCIRIOOR {
      private RHCIRCIHHHIORORHORCHCOIHCRHRHR(CCCRIROROCORHRRIIOCIOHRCROIOHH var1, Object var2, Method var3) {
         super(var1, var2, var3);
      }

      @Override
      void invokeSubscriberMethod(Object var1) {
         synchronized (this) {
            super.invokeSubscriberMethod(var1);
         }
      }
   }
}
