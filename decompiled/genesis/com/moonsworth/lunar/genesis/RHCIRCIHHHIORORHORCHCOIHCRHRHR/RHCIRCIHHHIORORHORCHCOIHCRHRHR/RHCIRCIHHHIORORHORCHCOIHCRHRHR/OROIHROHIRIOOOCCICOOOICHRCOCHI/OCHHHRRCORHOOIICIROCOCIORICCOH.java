package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.ForOverride;
import com.google.errorprone.annotations.concurrent.LazyInit;
import java.io.Serializable;
import java.util.Iterator;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
public abstract class OCHHHRRCORHOOIICIROCOCIORICCOH<A, B> implements HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<A, B> {
   private final boolean ROIHCOCIIICCHCOCORCRIHCHHHOROH;
   @LazyInit
   @Nullable
   private transient OCHHHRRCORHOOIICIROCOCIORICCOH<B, A> ICHCIIOOHIIHRCIOHROCROIRHOCHHI;

   protected OCHHHRRCORHOOIICIROCOCIORICCOH() {
      this(true);
   }

   OCHHHRRCORHOOIICIROCOCIORICCOH(boolean var1) {
      this.ROIHCOCIIICCHCOCORCRIHCHHHOROH = var1;
   }

   @ForOverride
   protected abstract B doForward(A var1);

   @ForOverride
   protected abstract A doBackward(B var1);

   @CanIgnoreReturnValue
   @Nullable
   public final B HROIOHHIIHORHROIOHROHHCCCCHRIO(@Nullable A var1) {
      return this.correctedDoForward((A)var1);
   }

   @Nullable
   B correctedDoForward(@Nullable A var1) {
      if (this.ROIHCOCIIICCHCOCORCRIHCHHHOROH) {
         return var1 == null ? null : COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(this.doForward((A)var1));
      } else {
         return this.doForward((A)var1);
      }
   }

   @Nullable
   A correctedDoBackward(@Nullable B var1) {
      if (this.ROIHCOCIIICCHCOCORCRIHCHHHOROH) {
         return var1 == null ? null : COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(this.doBackward((B)var1));
      } else {
         return this.doBackward((B)var1);
      }
   }

   @CanIgnoreReturnValue
   public Iterable<B> convertAll(final Iterable<? extends A> var1) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1, "fromIterable");
      return new Iterable<B>() {
         @Override
         public Iterator<B> iterator() {
            return new Iterator<B>() {
               private final Iterator<? extends A> RROIICHRHIIIIIHRIRROOCCRCRRCOR = var1.iterator();

               @Override
               public boolean hasNext() {
                  return this.RROIICHRHIIIIIHRIRROOCCRCRRCOR.hasNext();
               }

               @Override
               public B next() {
                  return (B)OCHHHRRCORHOOIICIROCOCIORICCOH.this.HROIOHHIIHORHROIOHROHHCCCCHRIO((A)this.RROIICHRHIIIIIHRIRROOCCRCRRCOR.next());
               }

               @Override
               public void remove() {
                  this.RROIICHRHIIIIIHRIRROOCCRCRRCOR.remove();
               }
            };
         }
      };
   }

   @CanIgnoreReturnValue
   public OCHHHRRCORHOOIICIROCOCIORICCOH<B, A> IHOOCRHRICIIOORRHHORHOCIHICORO() {
      OCHHHRRCORHOOIICIROCOCIORICCOH var1 = this.ICHCIIOOHIIHRCIOHROCROIRHOCHHI;
      return var1 == null
         ? (
            this.ICHCIIOOHIIHRCIOHROCROIRHOCHHI = (OCHHHRRCORHOOIICIROCOCIORICCOH<B, A>)(new OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH<>(
               this
            ))
         )
         : var1;
   }

   public final <C> OCHHHRRCORHOOIICIROCOCIORICCOH<A, C> RHCIRCIHHHIORORHORCHCOIHCRHRHR(OCHHHRRCORHOOIICIROCOCIORICCOH<B, C> var1) {
      return this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1);
   }

   <C> OCHHHRRCORHOOIICIROCOCIORICCOH<A, C> OROIHROHIRIOOOCCICOOOICHRCOCHI(OCHHHRRCORHOOIICIROCOCIORICCOH<B, C> var1) {
      return new OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR<>(this, COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1));
   }

   @Deprecated
   @CanIgnoreReturnValue
   @Nullable
   @Override
   public final B apply(@Nullable A var1) {
      return this.HROIOHHIIHORHROIOHROHHCCCCHRIO((A)var1);
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      return super.equals(var1);
   }

   public static <A, B> OCHHHRRCORHOOIICIROCOCIORICCOH<A, B> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<? super A, ? extends B> var0, HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<? super B, ? extends A> var1
   ) {
      return new OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI<>(var0, var1);
   }

   public static <T> OCHHHRRCORHOOIICIROCOCIORICCOH<T, T> RRHHCRCIIIOHIICHCORHCCHROIRIHR() {
      return OCHHHRRCORHOOIICIROCOCIORICCOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHIOOCIORICIRHOCHOCOHRRRCCOCCR;
   }

   private static final class CIHOHRHCCIIHROIICOIICCHCHRHHOH<A, B> extends OCHHHRRCORHOOIICIROCOCIORICCOH<B, A> implements Serializable {
      final OCHHHRRCORHOOIICIROCOCIORICCOH<A, B> COOIOIHRCOIHRIIIRRIIRRICCRRHIR;
      private static final long CHOIOHCCRRRRIHORRIOIHRIHOHCCOH = 0L;

      CIHOHRHCCIIHROIICOIICCHCHRHHOH(OCHHHRRCORHOOIICIROCOCIORICCOH<A, B> var1) {
         this.COOIOIHRCOIHRIIIRRIIRRICCRRHIR = var1;
      }

      @Override
      protected A doForward(B var1) {
         throw new AssertionError();
      }

      @Override
      protected B doBackward(A var1) {
         throw new AssertionError();
      }

      @Nullable
      @Override
      A correctedDoForward(@Nullable B var1) {
         return this.COOIOIHRCOIHRIIIRRIIRRICCRRHIR.correctedDoBackward((B)var1);
      }

      @Nullable
      @Override
      B correctedDoBackward(@Nullable A var1) {
         return this.COOIOIHRCOIHRIIIRRIIRRICCRRHIR.correctedDoForward((A)var1);
      }

      @Override
      public OCHHHRRCORHOOIICIROCOCIORICCOH<A, B> IHOOCRHRICIIOORRHHORHOCIHICORO() {
         return this.COOIOIHRCOIHRIIIRRIIRRICCRRHIR;
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         if (var1 instanceof OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH) {
            OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH var2 = (OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var1;
            return this.COOIOIHRCOIHRIIIRRIIRRICCRRHIR.equals(var2.COOIOIHRCOIHRIIIRRIIRRICCRRHIR);
         } else {
            return false;
         }
      }

      @Override
      public int hashCode() {
         return ~this.COOIOIHRCOIHRIIIRRIIRRICCRRHIR.hashCode();
      }

      @Override
      public String toString() {
         return this.COOIOIHRCOIHRIIIRRIIRRICCRRHIR + ".reverse()";
      }
   }

   private static final class ORHIICHHOORORCHROCCICIIICCRHHI<T> extends OCHHHRRCORHOOIICIROCOCIORICCOH<T, T> implements Serializable {
      static final OCHHHRRCORHOOIICIROCOCIORICCOH.ORHIICHHOORORCHROCCICIIICCRHHI<?> RHIOOCIORICIRHOCHOCOHRRRCCOCCR = new OCHHHRRCORHOOIICIROCOCIORICCOH.ORHIICHHOORORCHROCCICIIICCRHHI();
      private static final long IIHRHCOCIHHROCIHCORCRIHRRHIORI = 0L;

      @Override
      protected T doForward(T var1) {
         return (T)var1;
      }

      @Override
      protected T doBackward(T var1) {
         return (T)var1;
      }

      public OCHHHRRCORHOOIICIROCOCIORICCOH.ORHIICHHOORORCHROCCICIIICCRHHI<T> OHIRHRCHOIRRCIIHRROHCOHHOCRIOO() {
         return this;
      }

      @Override
      <S> OCHHHRRCORHOOIICIROCOCIORICCOH<T, S> OROIHROHIRIOOOCCICOOOICHRCOCHI(OCHHHRRCORHOOIICIROCOCIORICCOH<T, S> var1) {
         return COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1, "otherConverter");
      }

      @Override
      public String toString() {
         return "Converter.identity()";
      }

      private Object readResolve() {
         return RHIOOCIORICIRHOCHOCOHRRRCCOCCR;
      }
   }

   private static final class OROIHROHIRIOOOCCICOOOICHRCOCHI<A, B> extends OCHHHRRCORHOOIICIROCOCIORICCOH<A, B> implements Serializable {
      private final HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<? super A, ? extends B> RRHOIHORCIHHRORHROICIRRIRRHRHR;
      private final HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<? super B, ? extends A> IOCOCCIOROIHCCHCRIHCOCRCHRRROO;

      private OROIHROHIRIOOOCCICOOOICHRCOCHI(
         HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<? super A, ? extends B> var1, HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<? super B, ? extends A> var2
      ) {
         this.RRHOIHORCIHHRORHROICIRRIRRHRHR = COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1);
         this.IOCOCCIOROIHCCHCRIHCOCRCHRRROO = COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var2);
      }

      @Override
      protected B doForward(A var1) {
         return (B)this.RRHOIHORCIHHRORHROICIRRIRRHRHR.apply((A)var1);
      }

      @Override
      protected A doBackward(B var1) {
         return (A)this.IOCOCCIOROIHCCHCRIHCOCRCHRRROO.apply((B)var1);
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         if (!(var1 instanceof OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI)) {
            return false;
         } else {
            OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI var2 = (OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI)var1;
            return this.RRHOIHORCIHHRORHROICIRRIRRHRHR.equals(var2.RRHOIHORCIHHRORHROICIRRIRRHRHR)
               && this.IOCOCCIOROIHCCHCRIHCOCRCHRRROO.equals(var2.IOCOCCIOROIHCCHCRIHCOCRCHRRROO);
         }
      }

      @Override
      public int hashCode() {
         return this.RRHOIHORCIHHRORHROICIRRIRRHRHR.hashCode() * 31 + this.IOCOCCIOROIHCCHCRIHCOCRCHRRROO.hashCode();
      }

      @Override
      public String toString() {
         return "Converter.from(" + this.RRHOIHORCIHHRORHROICIRRIRRHRHR + ", " + this.IOCOCCIOROIHCCHCRIHCOCRCHRRROO + ")";
      }
   }

   private static final class RHCIRCIHHHIORORHORCHCOIHCRHRHR<A, B, C> extends OCHHHRRCORHOOIICIROCOCIORICCOH<A, C> implements Serializable {
      final OCHHHRRCORHOOIICIROCOCIORICCOH<A, B> IOROORICCCHHIRIOCCORRRCHIHHRIH;
      final OCHHHRRCORHOOIICIROCOCIORICCOH<B, C> HICORCRIIIRRHIOCROCIIOCIIORIRC;
      private static final long ROHHOHHHCCHIRIRICOCOIROOCRCIHC = 0L;

      RHCIRCIHHHIORORHORCHCOIHCRHRHR(OCHHHRRCORHOOIICIROCOCIORICCOH<A, B> var1, OCHHHRRCORHOOIICIROCOCIORICCOH<B, C> var2) {
         this.IOROORICCCHHIRIOCCORRRCHIHHRIH = var1;
         this.HICORCRIIIRRHIOCROCIIOCIIORIRC = var2;
      }

      @Override
      protected C doForward(A var1) {
         throw new AssertionError();
      }

      @Override
      protected A doBackward(C var1) {
         throw new AssertionError();
      }

      @Nullable
      @Override
      C correctedDoForward(@Nullable A var1) {
         return this.HICORCRIIIRRHIOCROCIIOCIIORIRC.correctedDoForward(this.IOROORICCCHHIRIOCCORRRCHIHHRIH.correctedDoForward((A)var1));
      }

      @Nullable
      @Override
      A correctedDoBackward(@Nullable C var1) {
         return this.IOROORICCCHHIRIOCCORRRCHIHHRIH.correctedDoBackward(this.HICORCRIIIRRHIOCROCIIOCIIORIRC.correctedDoBackward((C)var1));
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         if (!(var1 instanceof OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)) {
            return false;
         } else {
            OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = (OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1;
            return this.IOROORICCCHHIRIOCCORRRCHIHHRIH.equals(var2.IOROORICCCHHIRIOCCORRRCHIHHRIH)
               && this.HICORCRIIIRRHIOCROCIIOCIIORIRC.equals(var2.HICORCRIIIRRHIOCROCIIOCIIORIRC);
         }
      }

      @Override
      public int hashCode() {
         return 31 * this.IOROORICCCHHIRIOCCORRRCHIHHRIH.hashCode() + this.HICORCRIIIRRHIOCROCIIOCIIORIRC.hashCode();
      }

      @Override
      public String toString() {
         return this.IOROORICCCHHIRIOCCORRRCHIHHRIH + ".andThen(" + this.HICORCRIIIRRHIOCROCIIOCIIORIRC + ")";
      }
   }
}
