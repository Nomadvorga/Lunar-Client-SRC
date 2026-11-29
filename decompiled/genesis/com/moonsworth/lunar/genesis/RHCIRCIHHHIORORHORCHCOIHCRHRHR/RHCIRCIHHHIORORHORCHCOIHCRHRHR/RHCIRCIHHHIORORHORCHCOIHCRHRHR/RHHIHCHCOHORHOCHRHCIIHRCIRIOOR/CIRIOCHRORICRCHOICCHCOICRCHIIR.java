package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIIRRCRRCIICRRIRICCOHRROHIOICO;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OICRCCIHHCROIIIRRIOIIOOOHOHOIC;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RIHOIOIHIIHHORRORRIICOCHRCIIII;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Queue;
import java.util.Set;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
public abstract class CIRIOCHRORICRCHOICCHCOICRCHIIR<N> {
   public static <N> CIRIOCHRORICRCHOICCHCOICRCHIIR<N> RHCIRCIHHHIORORHORCHCOIHCRHRHR(IOHOIRHOROHCIHROHHIIOROHCOHCCO<N> var0) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      return new CIRIOCHRORICRCHOICCHCOICRCHIIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR<>(var0);
   }

   public static <N> CIRIOCHRORICRCHOICCHCOICRCHIIR<N> OROIHROHIRIOOOCCICOOOICHRCOCHI(IOHOIRHOROHCIHROHHIIOROHCOHCCO<N> var0) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var0
      );
      if (var0 instanceof CRRCORCHIOCRROCCCHRORCOORCCRCI) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
            ((CRRCORCHIOCRROCCCHRORCOORCCRCI)var0).isDirected(), "Undirected graphs can never be trees."
         );
      }

      if (var0 instanceof COIIHHICRRRHRRCHHOIIORHHICIOOO) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(
            ((COIIHHICRRRHRRCHHOIIORHHICIOOO)var0).isDirected(), "Undirected networks can never be trees."
         );
      }

      return new CIRIOCHRORICRCHOICCHCOICRCHIIR.ORHIICHHOORORCHROCCICIIICCRHHI<>(var0);
   }

   public abstract Iterable<N> breadthFirst(N var1);

   public abstract Iterable<N> breadthFirst(Iterable<? extends N> var1);

   public abstract Iterable<N> depthFirstPreOrder(N var1);

   public abstract Iterable<N> depthFirstPreOrder(Iterable<? extends N> var1);

   public abstract Iterable<N> depthFirstPostOrder(N var1);

   public abstract Iterable<N> depthFirstPostOrder(Iterable<? extends N> var1);

   private CIRIOCHRORICRCHOICCHCOICRCHIIR() {
   }

   private static final class ORHIICHHOORORCHROCCICIIICCRHHI<N> extends CIRIOCHRORICRCHOICCHCOICRCHIIR<N> {
      private final IOHOIRHOROHCIHROHHIIOROHCOHCCO<N> CCRRHCIHIROCOCICRRRIIROOCOHORH;

      ORHIICHHOORORCHROCCICIIICCRHHI(IOHOIRHOROHCIHROHHIIOROHCOHCCO<N> var1) {
         this.CCRRHCIHIROCOCICRRRIIROOCOHORH = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
      }

      @Override
      public Iterable<N> breadthFirst(N var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         return this.breadthFirst(RIHOIOIHIIHHORRORRIICOCHRCIIII.HOORCHHCRHIOHIRRIOORICOCCHIORC((N)var1));
      }

      @Override
      public Iterable<N> breadthFirst(final Iterable<? extends N> var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         if (OICRCCIHHCROIIIRRIOIIOOOHOHOIC.isEmpty(var1)) {
            return RIHOIOIHIIHHORRORRIICOCHRCIIII.ORRIIHHIIHRHOORHCHROORORICRRRI();
         } else {
            for (Object var3 : var1) {
               this.checkThatNodeIsInTree((N)var3);
            }

            return new Iterable<N>() {
               @Override
               public Iterator<N> iterator() {
                  return ORHIICHHOORORCHROCCICIIICCRHHI.this.new RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1);
               }
            };
         }
      }

      @Override
      public Iterable<N> depthFirstPreOrder(N var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         return this.depthFirstPreOrder(RIHOIOIHIIHHORRORRIICOCHRCIIII.HOORCHHCRHIOHIRRIOORICOCCHIORC((N)var1));
      }

      @Override
      public Iterable<N> depthFirstPreOrder(final Iterable<? extends N> var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         if (OICRCCIHHCROIIIRRIOIIOOOHOHOIC.isEmpty(var1)) {
            return RIHOIOIHIIHHORRORRIICOCHRCIIII.ORRIIHHIIHRHOORHCHROORORICRRRI();
         } else {
            for (Object var3 : var1) {
               this.checkThatNodeIsInTree((N)var3);
            }

            return new Iterable<N>() {
               @Override
               public Iterator<N> iterator() {
                  return ORHIICHHOORORCHROCCICIIICCRHHI.this.new ORHIICHHOORORCHROCCICIIICCRHHI(var1);
               }
            };
         }
      }

      @Override
      public Iterable<N> depthFirstPostOrder(N var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         return this.depthFirstPostOrder(RIHOIOIHIIHHORRORRIICOCHRCIIII.HOORCHHCRHIOHIRRIOORICOCCHIORC((N)var1));
      }

      @Override
      public Iterable<N> depthFirstPostOrder(final Iterable<? extends N> var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         if (OICRCCIHHCROIIIRRIOIIOOOHOHOIC.isEmpty(var1)) {
            return RIHOIOIHIIHHORRORRIICOCHRCIIII.ORRIIHHIIHRHOORHCHROORORICRRRI();
         } else {
            for (Object var3 : var1) {
               this.checkThatNodeIsInTree((N)var3);
            }

            return new Iterable<N>() {
               @Override
               public Iterator<N> iterator() {
                  return ORHIICHHOORORCHROCCICIIICCRHHI.this.new OROIHROHIRIOOOCCICOOOICHRCOCHI(var1);
               }
            };
         }
      }

      private void checkThatNodeIsInTree(N var1) {
         this.CCRRHCIHIROCOCICRRRIIROOCOHORH.successors((N)var1);
      }

      private final class ORHIICHHOORORCHROCCICIIICCRHHI extends HIIRRCRRCIICRRIRICCOHRROHIOICO<N> {
         private final Deque<Iterator<? extends N>> COCCIROCRRHHICHIIRICRICICRHORO = new ArrayDeque<>();

         ORHIICHHOORORCHROCCICIIICCRHHI(Iterable<? extends N> var2) {
            this.COCCIROCRRHHICHIIRICRICICRHORO.addLast(var2.iterator());
         }

         @Override
         public boolean hasNext() {
            return !this.COCCIROCRRHHICHIIRICRICICRHORO.isEmpty();
         }

         @Override
         public N next() {
            Iterator var1 = this.COCCIROCRRHHICHIIRICRICICRHORO.getLast();
            Object var2 = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
               var1.next()
            );
            if (!var1.hasNext()) {
               this.COCCIROCRRHHICHIIRICRICICRHORO.removeLast();
            }

            Iterator var3 = ORHIICHHOORORCHROCCICIIICCRHHI.this.CCRRHCIHIROCOCICRRRIIROOCOHORH.successors((N)var2).iterator();
            if (var3.hasNext()) {
               this.COCCIROCRRHHICHIIRICRICICRHORO.addLast(var3);
            }

            return (N)var2;
         }
      }

      private final class OROIHROHIRIOOOCCICOOOICHRCOCHI
         extends com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI<N> {
         private final ArrayDeque<CIRIOCHRORICRCHOICCHCOICRCHIIR.ORHIICHHOORORCHROCCICIIICCRHHI<N>.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR> RHOHOCIOHHCCICHRHCOIOIOOHRRHOO = new ArrayDeque<>();

         OROIHROHIRIOOOCCICOOOICHRCOCHI(Iterable<? extends N> var2) {
            this.RHOHOCIOHHCCICHRHCOIOIOOHRRHOO
               .addLast(
                  new CIRIOCHRORICRCHOICCHCOICRCHIIR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(null, var2)
               );
         }

         @Override
         protected N computeNext() {
            while (!this.RHOHOCIOHHCCICHRHCOIOIOOHRRHOO.isEmpty()) {
               CIRIOCHRORICRCHOICCHCOICRCHIIR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1 = this.RHOHOCIOHHCCICHRHCOIOIOOHRRHOO
                  .getLast();
               if (var1.OROCIOIHHORORROOHOHCHHICRIICRR.hasNext()) {
                  Object var2 = var1.OROCIOIHHORORROOHOHCHHICRIICRR.next();
                  this.RHOHOCIOHHCCICHRHCOIOIOOHRRHOO.addLast(this.HCCHCHCCOHIICIORIRORRIRRHIHROH((N)var2));
               } else {
                  this.RHOHOCIOHHCCICHRHCOIOIOOHRRHOO.removeLast();
                  if (var1.HRCROCICHRRRHOOHIOOHORCRIIRIOO != null) {
                     return var1.HRCROCICHRRRHOOHIOOHORCRIIRIOO;
                  }
               }
            }

            return (N)this.CRCROHRCORCCHIIORHCRIIRRRRCOCC();
         }

         CIRIOCHRORICRCHOICCHCOICRCHIIR.ORHIICHHOORORCHROCCICIIICCRHHI<N>.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR HCCHCHCCOHIICIORIRORRIRRHIHROH(
            N var1
         ) {
            return new CIRIOCHRORICRCHOICCHCOICRCHIIR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var1, ORHIICHHOORORCHROCCICIIICCRHHI.this.CCRRHCIHIROCOCICRRRIIROOCOHORH.successors((N)var1)
            );
         }

         private final class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
            @Nullable
            final N HRCROCICHRRRHOOHIOOHORCRIIRIOO;
            final Iterator<? extends N> OROCIOIHHORORROOHOHCHHICRIICRR;

            RHCIRCIHHHIORORHORCHCOIHCRHRHR(@Nullable N var2, Iterable<? extends N> var3) {
               this.HRCROCICHRRRHOOHIOOHORCRIIRIOO = (N)var2;
               this.OROCIOIHHORORROOHOHCHHICRIICRR = var3.iterator();
            }
         }
      }

      private final class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends HIIRRCRRCIICRRIRICCOHRROHIOICO<N> {
         private final Queue<N> HCCOCHORRCIIOHOCOHHCIOORICCIOO = new ArrayDeque<>();

         RHCIRCIHHHIORORHORCHCOIHCRHRHR(Iterable<? extends N> var2) {
            for (Object var4 : var2) {
               this.HCCOCHORRCIIOHOCOHHCIOORICCIOO.add((N)var4);
            }
         }

         @Override
         public boolean hasNext() {
            return !this.HCCOCHORRCIIOHOCOHHCIOORICCIOO.isEmpty();
         }

         @Override
         public N next() {
            Object var1 = this.HCCOCHORRCIIOHOCOHHCIOORICCIOO.remove();
            OICRCCIHHCROIIIRRIOIIOOOHOHOIC.addAll(
               this.HCCOCHORRCIIOHOCOHHCIOORICCIOO, ORHIICHHOORORCHROCCICIIICCRHHI.this.CCRRHCIHIROCOCICRRRIIROOCOHORH.successors((N)var1)
            );
            return (N)var1;
         }
      }
   }

   private static enum OROIHROHIRIOOOCCICOOOICHRCOCHI {
      PREORDER,
      POSTORDER;
   }

   private static final class RHCIRCIHHHIORORHORCHCOIHCRHRHR<N> extends CIRIOCHRORICRCHOICCHCOICRCHIIR<N> {
      private final IOHOIRHOROHCIHROHHIIOROHCOHCCO<N> CICCRHCOHIOCCICOOIOHHICOICRIHH;

      RHCIRCIHHHIORORHORCHCOIHCRHRHR(IOHOIRHOROHCIHROHHIIOROHCOHCCO<N> var1) {
         this.CICCRHCOHIOCCICOOIOHHICOICRIHH = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
      }

      @Override
      public Iterable<N> breadthFirst(N var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         return this.breadthFirst(RIHOIOIHIIHHORRORRIICOCHRCIIII.HOORCHHCRHIOHIRRIOORICOCCHIORC((N)var1));
      }

      @Override
      public Iterable<N> breadthFirst(final Iterable<? extends N> var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         if (OICRCCIHHCROIIIRRIOIIOOOHOHOIC.isEmpty(var1)) {
            return RIHOIOIHIIHHORRORRIICOCHRCIIII.ORRIIHHIIHRHOORHCHROORORICRRRI();
         } else {
            for (Object var3 : var1) {
               this.checkThatNodeIsInGraph((N)var3);
            }

            return new Iterable<N>() {
               @Override
               public Iterator<N> iterator() {
                  return RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.new RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1);
               }
            };
         }
      }

      @Override
      public Iterable<N> depthFirstPreOrder(N var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         return this.depthFirstPreOrder(RIHOIOIHIIHHORRORRIICOCHRCIIII.HOORCHHCRHIOHIRRIOORICOCCHIORC((N)var1));
      }

      @Override
      public Iterable<N> depthFirstPreOrder(final Iterable<? extends N> var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         if (OICRCCIHHCROIIIRRIOIIOOOHOHOIC.isEmpty(var1)) {
            return RIHOIOIHIIHHORRORRIICOCHRCIIII.ORRIIHHIIHRHOORHCHROORORICRRRI();
         } else {
            for (Object var3 : var1) {
               this.checkThatNodeIsInGraph((N)var3);
            }

            return new Iterable<N>() {
               @Override
               public Iterator<N> iterator() {
                  return RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.new OROIHROHIRIOOOCCICOOOICHRCOCHI(
                     var1, CIRIOCHRORICRCHOICCHCOICRCHIIR.OROIHROHIRIOOOCCICOOOICHRCOCHI.PREORDER
                  );
               }
            };
         }
      }

      @Override
      public Iterable<N> depthFirstPostOrder(N var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         return this.depthFirstPostOrder(RIHOIOIHIIHHORRORRIICOCHRCIIII.HOORCHHCRHIOHIRRIOORICOCCHIORC((N)var1));
      }

      @Override
      public Iterable<N> depthFirstPostOrder(final Iterable<? extends N> var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         if (OICRCCIHHCROIIIRRIOIIOOOHOHOIC.isEmpty(var1)) {
            return RIHOIOIHIIHHORRORRIICOCHRCIIII.ORRIIHHIIHRHOORHCHROORORICRRRI();
         } else {
            for (Object var3 : var1) {
               this.checkThatNodeIsInGraph((N)var3);
            }

            return new Iterable<N>() {
               @Override
               public Iterator<N> iterator() {
                  return RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.new OROIHROHIRIOOOCCICOOOICHRCOCHI(
                     var1, CIRIOCHRORICRCHOICCHCOICRCHIIR.OROIHROHIRIOOOCCICOOOICHRCOCHI.POSTORDER
                  );
               }
            };
         }
      }

      private void checkThatNodeIsInGraph(N var1) {
         this.CICCRHCOHIOCCICOOIOHHICOICRIHH.successors((N)var1);
      }

      private final class OROIHROHIRIOOOCCICOOOICHRCOCHI
         extends com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI<N> {
         private final Deque<CIRIOCHRORICRCHOICCHCOICRCHIIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR<N>.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR> OOOOROIRHRCOHCOHROIRHRCROHRHHC = new ArrayDeque<>();
         private final Set<N> RIHIIRHCCHHOIHRRRICCHOIHROOCRO = new HashSet<>();
         private final CIRIOCHRORICRCHOICCHCOICRCHIIR.OROIHROHIRIOOOCCICOOOICHRCOCHI CRIORCRRCOOHCHRCCIHCOHHHICRCRR;

         OROIHROHIRIOOOCCICOOOICHRCOCHI(Iterable<? extends N> var2, CIRIOCHRORICRCHOICCHCOICRCHIIR.OROIHROHIRIOOOCCICOOOICHRCOCHI var3) {
            this.OOOOROIRHRCOHCOHROIRHRCROHRHHC
               .push(
                  new CIRIOCHRORICRCHOICCHCOICRCHIIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(null, var2)
               );
            this.CRIORCRRCOOHCHRCCIHCOHHHICRCRR = var3;
         }

         @Override
         protected N computeNext() {
            while (!this.OOOOROIRHRCOHCOHROIRHRCROHRHHC.isEmpty()) {
               CIRIOCHRORICRCHOICCHCOICRCHIIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1 = this.OOOOROIRHRCOHCOHROIRHRCROHRHHC
                  .getFirst();
               boolean var2 = this.RIHIIRHCCHHOIHRRRICCHOIHROOCRO.add(var1.CRIHCORIOIORROCROCICROOHHRCOOO);
               boolean var3 = !var1.ROROCHOCORHRRCHRCRRHRCOCHHCRCH.hasNext();
               boolean var4 = var2 && this.CRIORCRRCOOHCHRCCIHCOHHHICRCRR == CIRIOCHRORICRCHOICCHCOICRCHIIR.OROIHROHIRIOOOCCICOOOICHRCOCHI.PREORDER
                  || var3 && this.CRIORCRRCOOHCHRCCIHCOHHHICRCRR == CIRIOCHRORICRCHOICCHCOICRCHIIR.OROIHROHIRIOOOCCICOOOICHRCOCHI.POSTORDER;
               if (var3) {
                  this.OOOOROIRHRCOHCOHROIRHRCROHRHHC.pop();
               } else {
                  Object var5 = var1.ROROCHOCORHRRCHRCRRHRCOCHHCRCH.next();
                  if (!this.RIHIIRHCCHHOIHRRRICCHOIHROOCRO.contains(var5)) {
                     this.OOOOROIRHRCOHCOHROIRHRCROHRHHC.push(this.RHRCOIOIHCOCRCIORROCCOCRIRHCIH((N)var5));
                  }
               }

               if (var4 && var1.CRIHCORIOIORROCROCICROOHHRCOOO != null) {
                  return var1.CRIHCORIOIORROCROCICROOHHRCOOO;
               }
            }

            return (N)this.CRCROHRCORCCHIIORHCRIIRRRRCOCC();
         }

         CIRIOCHRORICRCHOICCHCOICRCHIIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR<N>.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR RHRCOIOIHCOCRCIORROCCOCRIRHCIH(
            N var1
         ) {
            return new CIRIOCHRORICRCHOICCHCOICRCHIIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var1, RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.CICCRHCOHIOCCICOOIOHHICOICRIHH.successors((N)var1)
            );
         }

         private final class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
            @Nullable
            final N CRIHCORIOIORROCROCICROOHHRCOOO;
            final Iterator<? extends N> ROROCHOCORHRRCHRCRRHRCOCHHCRCH;

            RHCIRCIHHHIORORHORCHCOIHCRHRHR(@Nullable N var2, Iterable<? extends N> var3) {
               this.CRIHCORIOIORROCROCICROOHHRCOOO = (N)var2;
               this.ROROCHOCORHRRCHRCRRHRCOCHHCRCH = var3.iterator();
            }
         }
      }

      private final class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends HIIRRCRRCIICRRIRICCOHRROHIOICO<N> {
         private final Queue<N> COOHRHOIRIHIIIRHOOOHCCHRRRHRCO = new ArrayDeque<>();
         private final Set<N> RIHIRICOOCROCCOROCCHIRICRCOCHH = new HashSet<>();

         RHCIRCIHHHIORORHORCHCOIHCRHRHR(Iterable<? extends N> var2) {
            for (Object var4 : var2) {
               if (this.RIHIRICOOCROCCOROCCHIRICRCOCHH.add((N)var4)) {
                  this.COOHRHOIRIHIIIRHOOOHCCHRRRHRCO.add((N)var4);
               }
            }
         }

         @Override
         public boolean hasNext() {
            return !this.COOHRHOIRIHIIIRHOOOHCCHRRRHRCO.isEmpty();
         }

         @Override
         public N next() {
            Object var1 = this.COOHRHOIRIHIIIRHOOOHCCHRRRHRCO.remove();

            for (Object var3 : RHCIRCIHHHIORORHORCHCOIHCRHRHR.this.CICCRHCOHIOCCICOOIOHHICOICRIHH.successors((N)var1)) {
               if (this.RIHIRICOOCROCCOROCCHIRICRCOCHH.add((N)var3)) {
                  this.COOHRHOIRIHIIIRHOOOHCCHRRRHRCO.add((N)var3);
               }
            }

            return (N)var1;
         }
      }
   }
}
