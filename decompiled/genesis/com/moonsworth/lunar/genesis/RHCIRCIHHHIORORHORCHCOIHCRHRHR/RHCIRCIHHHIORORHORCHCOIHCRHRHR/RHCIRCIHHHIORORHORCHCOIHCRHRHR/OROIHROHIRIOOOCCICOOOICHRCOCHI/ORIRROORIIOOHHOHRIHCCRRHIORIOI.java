package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.IOException;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
public class ORIRROORIIOOHHOHRIHCCRRHIORIOI {
   private final String RRIICCHHIHRHOOIOOIIHOOCICHCRIO;

   public static ORIRROORIIOOHHOHRIHCCRRHIORIOI RIRIROHCOOROCCICIHORROICHOHCII(String var0) {
      return new ORIRROORIIOOHHOHRIHCCRRHIORIOI(var0);
   }

   public static ORIRROORIIOOHHOHRIHCCRRHIORIOI OOIOHIROHHHOCIRHHIIIRROOOCHOCR(char var0) {
      return new ORIRROORIIOOHHOHRIHCCRRHIORIOI(String.valueOf(var0));
   }

   private ORIRROORIIOOHHOHRIHCCRRHIORIOI(String var1) {
      this.RRIICCHHIHRHOOIOOIIHOOCICHCRIO = COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1);
   }

   private ORIRROORIIOOHHOHRIHCCRRHIORIOI(ORIRROORIIOOHHOHRIHCCRRHIORIOI var1) {
      this.RRIICCHHIHRHOOIOOIIHOOCICHCRIO = var1.RRIICCHHIHRHOOIOOIIHOOCICHCRIO;
   }

   @CanIgnoreReturnValue
   public <A extends Appendable> A appendTo(A var1, Iterable<?> var2) {
      return this.appendTo((A)var1, var2.iterator());
   }

   @CanIgnoreReturnValue
   public <A extends Appendable> A appendTo(A var1, Iterator<?> var2) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1);
      if (var2.hasNext()) {
         var1.append(this.toString(var2.next()));

         while (var2.hasNext()) {
            var1.append(this.RRIICCHHIHRHOOIOOIIHOOCICHCRIO);
            var1.append(this.toString(var2.next()));
         }
      }

      return (A)var1;
   }

   @CanIgnoreReturnValue
   public final <A extends Appendable> A RHCIRCIHHHIORORHORCHCOIHCRHRHR(A var1, Object[] var2) {
      return this.appendTo((A)var1, Arrays.asList(var2));
   }

   @CanIgnoreReturnValue
   public final <A extends Appendable> A RHCIRCIHHHIORORHORCHCOIHCRHRHR(A var1, @Nullable Object var2, @Nullable Object var3, Object... var4) {
      return this.appendTo((A)var1, iterable(var2, var3, var4));
   }

   @CanIgnoreReturnValue
   public final StringBuilder RHCIRCIHHHIORORHORCHCOIHCRHRHR(StringBuilder var1, Iterable<?> var2) {
      return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var2.iterator());
   }

   @CanIgnoreReturnValue
   public final StringBuilder RHCIRCIHHHIORORHORCHCOIHCRHRHR(StringBuilder var1, Iterator<?> var2) {
      try {
         this.appendTo(var1, var2);
         return var1;
      } catch (IOException var4) {
         throw new AssertionError(var4);
      }
   }

   @CanIgnoreReturnValue
   public final StringBuilder RHCIRCIHHHIORORHORCHCOIHCRHRHR(StringBuilder var1, Object[] var2) {
      return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, Arrays.asList(var2));
   }

   @CanIgnoreReturnValue
   public final StringBuilder RHCIRCIHHHIORORHORCHCOIHCRHRHR(StringBuilder var1, @Nullable Object var2, @Nullable Object var3, Object... var4) {
      return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, iterable(var2, var3, var4));
   }

   public final String CIHOHRHCCIIHROIICOIICCHCHRHHOH(Iterable<?> var1) {
      return this.ORHIICHHOORORCHROCCICIIICCRHHI(var1.iterator());
   }

   public final String ORHIICHHOORORCHROCCICIIICCRHHI(Iterator<?> var1) {
      return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(new StringBuilder(), var1).toString();
   }

   public final String IROORICIORORHHCIRCHOCRHIOOCHHR(Object[] var1) {
      return this.CIHOHRHCCIIHROIICOIICCHCHRHHOH(Arrays.asList(var1));
   }

   public final String RHCIRCIHHHIORORHORCHCOIHCRHRHR(@Nullable Object var1, @Nullable Object var2, Object... var3) {
      return this.CIHOHRHCCIIHROIICOIICCHCHRHHOH(iterable(var1, var2, var3));
   }

   public ORIRROORIIOOHHOHRIHCCRRHIORIOI CCIOOROOHCOCIOCIIOCCCHIHHHOHOI(final String var1) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1);
      return new ORIRROORIIOOHHOHRIHCCRRHIORIOI(this) {
         @Override
         CharSequence toString(@Nullable Object var1x) {
            return (CharSequence)(var1x == null ? var1 : ORIRROORIIOOHHOHRIHCCRRHIORIOI.this.toString(var1x));
         }

         @Override
         public ORIRROORIIOOHHOHRIHCCRRHIORIOI CCIOOROOHCOCIOCIIOCCCHIHHHOHOI(String var1x) {
            throw new UnsupportedOperationException("already specified useForNull");
         }

         @Override
         public ORIRROORIIOOHHOHRIHCCRRHIORIOI COCRCRRORRHHIOHIRRICCCIHOCHCHR() {
            throw new UnsupportedOperationException("already specified useForNull");
         }
      };
   }

   public ORIRROORIIOOHHOHRIHCCRRHIORIOI COCRCRRORRHHIOHIRRICCCIHOCHCHR() {
      return new ORIRROORIIOOHHOHRIHCCRRHIORIOI(this) {
         @Override
         public <A extends Appendable> A appendTo(A var1, Iterator<?> var2) {
            COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1, "appendable");
            COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var2, "parts");

            while (var2.hasNext()) {
               Object var3 = var2.next();
               if (var3 != null) {
                  var1.append(ORIRROORIIOOHHOHRIHCCRRHIORIOI.this.toString(var3));
                  break;
               }
            }

            while (var2.hasNext()) {
               Object var4 = var2.next();
               if (var4 != null) {
                  var1.append(ORIRROORIIOOHHOHRIHCCRRHIORIOI.this.RRIICCHHIHRHOOIOOIIHOOCICHCRIO);
                  var1.append(ORIRROORIIOOHHOHRIHCCRRHIORIOI.this.toString(var4));
               }
            }

            return (A)var1;
         }

         @Override
         public ORIRROORIIOOHHOHRIHCCRRHIORIOI CCIOOROOHCOCIOCIIOCCCHIHHHOHOI(String var1) {
            throw new UnsupportedOperationException("already specified skipNulls");
         }

         @Override
         public ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR OIOHHCIIRHHOHRCHORIORIHICOOCOI(String var1) {
            throw new UnsupportedOperationException("can't use .skipNulls() with maps");
         }
      };
   }

   public ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR CIORRIHHOHCOOOHRIIRORCORIIOIRH(char var1) {
      return this.OIOHHCIIRHHOHRCHORIORIHICOOCOI(String.valueOf(var1));
   }

   public ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR OIOHHCIIRHHOHRCHORIORIHICOOCOI(String var1) {
      return new ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this, var1);
   }

   CharSequence toString(Object var1) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1);
      return (CharSequence)(var1 instanceof CharSequence ? (CharSequence)var1 : var1.toString());
   }

   private static Iterable<Object> iterable(final Object var0, final Object var1, final Object[] var2) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var2);
      return new AbstractList<Object>() {
         @Override
         public int size() {
            return var2.length + 2;
         }

         @Override
         public Object get(int var1x) {
            switch (var1x) {
               case 0:
                  return var0;
               case 1:
                  return var1;
               default:
                  return var2[var1x - 2];
            }
         }
      };
   }

   public static final class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
      private final ORIRROORIIOOHHOHRIHCCRRHIORIOI OIIRHCCHOHORCROCIIHOOHOCCROIIO;
      private final String ORICCCOIICIHCHCRHHRIHOCRIRIIRI;

      private RHCIRCIHHHIORORHORCHCOIHCRHRHR(ORIRROORIIOOHHOHRIHCCRRHIORIOI var1, String var2) {
         this.OIIRHCCHOHORCROCIIHOOHOCCROIIO = var1;
         this.ORICCCOIICIHCHCRHHRIHOCRIRIIRI = COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var2);
      }

      @CanIgnoreReturnValue
      public <A extends Appendable> A appendTo(A var1, Map<?, ?> var2) {
         return this.appendTo((A)var1, var2.entrySet());
      }

      @CanIgnoreReturnValue
      public StringBuilder appendTo(StringBuilder var1, Map<?, ?> var2) {
         return this.appendTo(var1, var2.entrySet());
      }

      @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
      @CanIgnoreReturnValue
      public <A extends Appendable> A appendTo(A var1, Iterable<? extends Entry<?, ?>> var2) {
         return this.appendTo((A)var1, var2.iterator());
      }

      @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
      @CanIgnoreReturnValue
      public <A extends Appendable> A appendTo(A var1, Iterator<? extends Entry<?, ?>> var2) {
         COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1);
         if (var2.hasNext()) {
            Entry var3 = (Entry)var2.next();
            var1.append(this.OIIRHCCHOHORCROCIIHOOHOCCROIIO.toString(var3.getKey()));
            var1.append(this.ORICCCOIICIHCHCRHHRIHOCRIRIIRI);
            var1.append(this.OIIRHCCHOHORCROCIIHOOHOCCROIIO.toString(var3.getValue()));

            while (var2.hasNext()) {
               var1.append(this.OIIRHCCHOHORCROCIIHOOHOCCROIIO.RRIICCHHIHRHOOIOOIIHOOCICHCRIO);
               Entry var4 = (Entry)var2.next();
               var1.append(this.OIIRHCCHOHORCROCIIHOOHOCCROIIO.toString(var4.getKey()));
               var1.append(this.ORICCCOIICIHCHCRHHRIHOCRIRIIRI);
               var1.append(this.OIIRHCCHOHORCROCIIHOOHOCCROIIO.toString(var4.getValue()));
            }
         }

         return (A)var1;
      }

      @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
      @CanIgnoreReturnValue
      public StringBuilder appendTo(StringBuilder var1, Iterable<? extends Entry<?, ?>> var2) {
         return this.appendTo(var1, var2.iterator());
      }

      @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
      @CanIgnoreReturnValue
      public StringBuilder appendTo(StringBuilder var1, Iterator<? extends Entry<?, ?>> var2) {
         try {
            this.appendTo(var1, var2);
            return var1;
         } catch (IOException var4) {
            throw new AssertionError(var4);
         }
      }

      public String join(Map<?, ?> var1) {
         return this.join(var1.entrySet());
      }

      @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
      public String join(Iterable<? extends Entry<?, ?>> var1) {
         return this.join(var1.iterator());
      }

      @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
      public String join(Iterator<? extends Entry<?, ?>> var1) {
         return this.appendTo(new StringBuilder(), var1).toString();
      }

      public ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR CRHRHRHCOIOCOORHCICHCCICRHHHCI(String var1) {
         return new ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            this.OIIRHCCHOHORCROCIIHOOHOCCROIIO.CCIOOROOHCOCIOCIIOCCCHIHHHOHOI(var1), this.ORICCCOIICIHCHCRHHRIHOCRIRIIRI
         );
      }
   }
}
