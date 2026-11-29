package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.google.errorprone.annotations.Immutable;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CHRIIOHRRICCRRCRHHRHCHHHRRCIIH;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIIRRCRRCIICRRIRICCOHRROHIOICO;
import org.checkerframework.checker.nullness.qual.Nullable;

@Immutable(
   containerOf = {"N"}
)
@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
public abstract class IROORICIORORHHCIRCHOCRHIOOCHHR<N> implements Iterable<N> {
   private final N RHCHHCOOORRCROIOICOHOOHRCHOCRI;
   private final N IORIRIIHIIRORIIHRCOCHCICCCCOOR;

   private IROORICIORORHHCIRCHOCRHIOOCHHR(N var1, N var2) {
      this.RHCHHCOOORRCROIOICOHOOHRCHOCRI = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         (N)var1
      );
      this.IORIRIIHIIRORIIHRCOCHCICCCCOOR = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         (N)var2
      );
   }

   public static <N> IROORICIORORHHCIRCHOCRHIOOCHHR<N> COIIHHICRRRHRRCHHOIIORHHICIOOO(N var0, N var1) {
      return new IROORICIORORHHCIRCHOCRHIOOCHHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR<>(var0, var1);
   }

   public static <N> IROORICIORORHHCIRCHOCRHIOOCHHR<N> OOCOCHORHCRCROHCICCHIIRCHCOIIR(N var0, N var1) {
      return new IROORICIORORHHCIRCHOCRHIOOCHHR.OROIHROHIRIOOOCCICOOOICHRCOCHI<>(var1, var0);
   }

   static <N> IROORICIORORHHCIRCHOCRHIOOCHHR<N> RHCIRCIHHHIORORHORCHCOIHCRHRHR(HHCOIIRRIHCRORHHOIOOCHHHCHCCRH<?> var0, N var1, N var2) {
      return var0.isDirected() ? COIIHHICRRRHRRCHHOIIORHHICIOOO((N)var1, (N)var2) : OOCOCHORHCRCROHCICCHIIRCHCOIIR((N)var1, (N)var2);
   }

   static <N> IROORICIORORHHCIRCHOCRHIOOCHHR<N> RHCIRCIHHHIORORHORCHCOIHCRHRHR(COIIHHICRRRHRRCHHOIIORHHICIOOO<?, ?> var0, N var1, N var2) {
      return var0.isDirected() ? COIIHHICRRRHRRCHHOIIORHHICIOOO((N)var1, (N)var2) : OOCOCHORHCRCROHCICCHIIRCHCOIIR((N)var1, (N)var2);
   }

   public abstract N source();

   public abstract N target();

   public final N OOHOHORIICHOOIHOCCOCIIHCHIRCCR() {
      return this.RHCHHCOOORRCROIOICOHOOHRCHOCRI;
   }

   public final N CHHORRRCIRRHRICRORHHOCHCIRHIOI() {
      return this.IORIRIIHIIRORIIHRCOCHCICCCCOOR;
   }

   public final N IROOHRICRICIIIIIRHOHCRRRICHORO(Object var1) {
      if (var1.equals(this.RHCHHCOOORRCROIOICOHOOHRCHOCRI)) {
         return this.IORIRIIHIIRORIIHRCOCHCICCCCOOR;
      } else if (var1.equals(this.IORIRIIHIIRORIIHRCOCHCICCCCOOR)) {
         return this.RHCHHCOOORRCROIOICOHOOHRCHOCRI;
      } else {
         throw new IllegalArgumentException("EndpointPair " + this + " does not contain node " + var1);
      }
   }

   public abstract boolean isOrdered();

   public final HIIRRCRRCIICRRIRICCOHRROHIOICO<N> RCIHCOICICOCCOHCIIIOCHRRHCRCHC() {
      return CHRIIOHRRICCRRCRHHRHCHHHRRCIIH.IIHCRRRORCCHCOCRHOIHICRHROHRHO(this.RHCHHCOOORRCROIOICOHOOHRCHOCRI, this.IORIRIIHIIRORIIHRCOCHCICCCCOOR);
   }

   @Override
   public abstract boolean equals(@Nullable Object var1);

   @Override
   public abstract int hashCode();

   private static final class OROIHROHIRIOOOCCICOOOICHRCOCHI<N> extends IROORICIORORHHCIRCHOCRHIOOCHHR<N> {
      private OROIHROHIRIOOOCCICOOOICHRCOCHI(N var1, N var2) {
         super(var1, var2);
      }

      @Override
      public N source() {
         throw new UnsupportedOperationException(
            "Cannot call source()/target() on a EndpointPair from an undirected graph. Consider calling adjacentNode(node) if you already have a node, or nodeU()/nodeV() if you don't."
         );
      }

      @Override
      public N target() {
         throw new UnsupportedOperationException(
            "Cannot call source()/target() on a EndpointPair from an undirected graph. Consider calling adjacentNode(node) if you already have a node, or nodeU()/nodeV() if you don't."
         );
      }

      @Override
      public boolean isOrdered() {
         return false;
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         if (var1 == this) {
            return true;
         } else if (!(var1 instanceof IROORICIORORHHCIRCHOCRHIOOCHHR)) {
            return false;
         } else {
            IROORICIORORHHCIRCHOCRHIOOCHHR var2 = (IROORICIORORHHCIRCHOCRHIOOCHHR)var1;
            if (this.isOrdered() != var2.isOrdered()) {
               return false;
            } else {
               return this.OOHOHORIICHOOIHOCCOCIIHCHIRCCR().equals(var2.OOHOHORIICHOOIHOCCOCIIHCHIRCCR())
                  ? this.CHHORRRCIRRHRICRORHHOCHCIRHIOI().equals(var2.CHHORRRCIRRHRICRORHHOCHCIRHIOI())
                  : this.OOHOHORIICHOOIHOCCOCIIHCHIRCCR().equals(var2.CHHORRRCIRRHRICRORHHOCHCIRHIOI())
                     && this.CHHORRRCIRRHRICRORHHOCHCIRHIOI().equals(var2.OOHOHORIICHOOIHOCCOCIIHCHIRCCR());
            }
         }
      }

      @Override
      public int hashCode() {
         return this.OOHOHORIICHOOIHOCCOCIIHCHIRCCR().hashCode() + this.CHHORRRCIRRHRICRORHHOCHCIRHIOI().hashCode();
      }

      @Override
      public String toString() {
         return "[" + this.OOHOHORIICHOOIHOCCOCIIHCHIRCCR() + ", " + this.CHHORRRCIRRHRICRORHHOCHCIRHIOI() + "]";
      }
   }

   private static final class RHCIRCIHHHIORORHORCHCOIHCRHRHR<N> extends IROORICIORORHHCIRCHOCRHIOOCHHR<N> {
      private RHCIRCIHHHIORORHORCHCOIHCRHRHR(N var1, N var2) {
         super(var1, var2);
      }

      @Override
      public N source() {
         return this.OOHOHORIICHOOIHOCCOCIIHCHIRCCR();
      }

      @Override
      public N target() {
         return this.CHHORRRCIRRHRICRORHHOCHCIRHIOI();
      }

      @Override
      public boolean isOrdered() {
         return true;
      }

      @Override
      public boolean equals(@Nullable Object var1) {
         if (var1 == this) {
            return true;
         } else if (!(var1 instanceof IROORICIORORHHCIRCHOCRHIOOCHHR)) {
            return false;
         } else {
            IROORICIORORHHCIRCHOCRHIOOCHHR var2 = (IROORICIORORHHCIRCHOCRHIOOCHHR)var1;
            return this.isOrdered() != var2.isOrdered() ? false : this.source().equals(var2.source()) && this.target().equals(var2.target());
         }
      }

      @Override
      public int hashCode() {
         return com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRHHIICHIHHRROHRRHCORCOHRCHCIO.hashCode(
            this.source(), this.target()
         );
      }

      @Override
      public String toString() {
         return "<" + this.source() + " -> " + this.target() + ">";
      }
   }
}
