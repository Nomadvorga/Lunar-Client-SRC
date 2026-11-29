package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Queue;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
public final class HOCRCRHOOOHCHHHCCROIOOCRHHOCCR<E> extends HCICOOROOIHHHHOCICIHRORRHCIRHC<E> implements Serializable {
   private final Queue<E> OOOCICRRIOCHRIIORCHHHOHORHRIHO;
   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH
   final int HCOCOHIHHHRICCOHICORICHOHOOROO;
   private static final long HIRIOIRCRHIIHRHIORICHOOHICICHO = 0L;

   private HOCRCRHOOOHCHHHCCROIOOCRHHOCCR(int var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
         var1 >= 0, "maxSize (%s) must >= 0", var1
      );
      this.OOOCICRRIOCHRIIORCHHHOHORHRIHO = new ArrayDeque<>(var1);
      this.HCOCOHIHHHRICCOHICORICHOHOOROO = var1;
   }

   public static <E> HOCRCRHOOOHCHHHCCROIOOCRHHOCCR<E> CCOOHRIIICOIORCCHHOOOCOHHOORRO(int var0) {
      return new HOCRCRHOOOHCHHHCCROIOOCRHHOCCR<>(var0);
   }

   public int remainingCapacity() {
      return this.HCOCOHIHHHRICCOHICORICHOHOOROO - this.size();
   }

   @Override
   protected Queue<E> delegate() {
      return this.OOOCICRRIOCHRIIORCHHHOHORHRIHO;
   }

   @CanIgnoreReturnValue
   @Override
   public boolean offer(E var1) {
      return this.add((E)var1);
   }

   @CanIgnoreReturnValue
   @Override
   public boolean add(E var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      if (this.HCOCOHIHHHRICCOHICORICHOHOOROO == 0) {
         return true;
      } else {
         if (this.size() == this.HCOCOHIHHHRICCOHICORICHOHOOROO) {
            this.OOOCICRRIOCHRIIORCHHHOHORHRIHO.remove();
         }

         this.OOOCICRRIOCHRIIORCHHHOHORHRIHO.add((E)var1);
         return true;
      }
   }

   @CanIgnoreReturnValue
   @Override
   public boolean addAll(Collection<? extends E> var1) {
      int var2 = var1.size();
      if (var2 >= this.HCOCOHIHHHRICCOHICORICHOHOOROO) {
         this.clear();
         return OICRCCIHHCROIIIRRIOIIOOOHOHOIC.addAll(this, OICRCCIHHCROIIIRRIOIIOOOHOHOIC.skip(var1, var2 - this.HCOCOHIHHHRICCOHICORICHOHOOROO));
      } else {
         return this.standardAddAll(var1);
      }
   }

   @Override
   public boolean contains(Object var1) {
      return this.delegate()
         .contains(
            com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
               var1
            )
         );
   }

   @CanIgnoreReturnValue
   @Override
   public boolean remove(Object var1) {
      return this.delegate()
         .remove(
            com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
               var1
            )
         );
   }
}
