package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRROROCORRCIRRHIIORHICIRIHICIH;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.MustBeClosed;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIIRCOCIRRROCRCICORRRIOCRRIRRC;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RIORCICRCICRRIORHICHHHROHOCOCO;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RRRROCIICIHHCCOHRCHCCOIHOHCHOH;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OOCOCHORHCRCROHCICCHIIRCHCOIIR;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.io.StringReader;
import java.io.UncheckedIOException;
import java.io.Writer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.function.Consumer;
import java.util.stream.Stream;
import org.checkerframework.checker.nullness.qual.Nullable;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
public abstract class RORCHCRHRCIRHCHROIRCOCCICRHOIR {
   protected RORCHCRHRCIRHCHROIRCOCCICRHOIR() {
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   public RHHIHCHCOHORHOCHRHCIIHRCIRIOOR CRRCORCHIOCRROCCCHRORCOORCCRCI(Charset var1) {
      return new RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1);
   }

   public abstract Reader openStream();

   public BufferedReader openBufferedStream() {
      Reader var1 = this.openStream();
      return var1 instanceof BufferedReader ? (BufferedReader)var1 : new BufferedReader(var1);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   @MustBeClosed
   public Stream<String> lines() {
      BufferedReader var1 = this.openBufferedStream();
      return var1.lines().onClose(() -> {
         try {
            var1.close();
         } catch (IOException var2) {
            throw new UncheckedIOException(var2);
         }
      });
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   public com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRORHCOICCROICICCIOHROHOCIROOR<Long> RHIRCHHRORHRCOOIIRCROIHRIIHRHI() {
      return com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRORHCOICCROICICCIOHROHOCIROOR.COIOIICOHHRRROHORRRHOCIRRCRICI();
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   public long length() {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRORHCOICCROICICCIOHROHOCIROOR var1 = this.RHIRCHHRORHRCOOIIRCROIHRIIHRHI();
      if (var1.isPresent()) {
         return (Long)var1.get();
      } else {
         IROORICIORORHHCIRCHOCRHIOOCHHR var2 = IROORICIORORHHCIRCHOCRHIOOCHHR.IHCCOHOCRCCOOOCCRCCRCCOICCROOR();

         long var4;
         try {
            Reader var3 = var2.register(this.openStream());
            var4 = this.countBySkipping(var3);
         } catch (Throwable var9) {
            throw var2.rethrow(var9);
         } finally {
            var2.close();
         }

         return var4;
      }
   }

   private long countBySkipping(Reader var1) {
      long var2 = 0L;

      long var4;
      while ((var4 = var1.skip(Long.MAX_VALUE)) != 0L) {
         var2 += var4;
      }

      return var2;
   }

   @CanIgnoreReturnValue
   public long copyTo(Appendable var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      IROORICIORORHHCIRCHOCRHIOOCHHR var2 = IROORICIORORHHCIRCHOCRHIOOCHHR.IHCCOHOCRCCOOOCCRCCRCCOICCROOR();

      long var4;
      try {
         Reader var3 = var2.register(this.openStream());
         var4 = IHCOHCICCORIIRCIRIORIICICHOIRC.copy(var3, var1);
      } catch (Throwable var9) {
         throw var2.rethrow(var9);
      } finally {
         var2.close();
      }

      return var4;
   }

   @CanIgnoreReturnValue
   public long OROIHROHIRIOOOCCICOOOICHRCOCHI(CRROROCORRCIRRHIIORHICIRIHICIH var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      IROORICIORORHHCIRCHOCRHIOOCHHR var2 = IROORICIORORHHCIRCHOCRHIOOCHHR.IHCCOHOCRCCOOOCCRCCRCCOICCROOR();

      long var5;
      try {
         Reader var3 = var2.register(this.openStream());
         Writer var4 = var2.register(var1.openStream());
         var5 = IHCOHCICCORIIRCIRIORIICICHOIRC.copy(var3, var4);
      } catch (Throwable var10) {
         throw var2.rethrow(var10);
      } finally {
         var2.close();
      }

      return var5;
   }

   public String read() {
      IROORICIORORHHCIRCHOCRHIOOCHHR var1 = IROORICIORORHHCIRCHOCRHIOOCHHR.IHCCOHOCRCCOOOCCRCCRCCOICCROOR();

      String var3;
      try {
         Reader var2 = var1.register(this.openStream());
         var3 = IHCOHCICCORIIRCIRIORIICICHOIRC.toString(var2);
      } catch (Throwable var7) {
         throw var1.rethrow(var7);
      } finally {
         var1.close();
      }

      return var3;
   }

   @Nullable
   public String readFirstLine() {
      IROORICIORORHHCIRCHOCRHIOOCHHR var1 = IROORICIORORHHCIRCHOCRHIOOCHHR.IHCCOHOCRCCOOOCCRCCRCCOICCROOR();

      String var3;
      try {
         BufferedReader var2 = var1.register(this.openBufferedStream());
         var3 = var2.readLine();
      } catch (Throwable var7) {
         throw var1.rethrow(var7);
      } finally {
         var1.close();
      }

      return var3;
   }

   public CIIRCOCIRRROCRCICORRRIOCRRIRRC<String> CCRIOIHRRROCCCCIOCHCCHOHRRHCRI() {
      IROORICIORORHHCIRCHOCRHIOOCHHR var1 = IROORICIORORHHCIRCHOCRHIOOCHHR.IHCCOHOCRCCOOOCCRCCRCCOICCROOR();

      CIIRCOCIRRROCRCICORRRIOCRRIRRC var5;
      try {
         BufferedReader var2 = var1.register(this.openBufferedStream());
         ArrayList var3 = RRRROCIICIHHCCOHRCHCCOIHOHCHOH.newArrayList();

         String var4;
         while ((var4 = var2.readLine()) != null) {
            var3.add(var4);
         }

         var5 = CIIRCOCIRRROCRCICORRRIOCRRIRRC.HORHHICRICRIRORRRICCCOOHOHHIHI(var3);
      } catch (Throwable var9) {
         throw var1.rethrow(var9);
      } finally {
         var1.close();
      }

      return var5;
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   @CanIgnoreReturnValue
   public <T> T RHCIRCIHHHIORORHORCHCOIHCRHRHR(ORIRROORIIOOHHOHRIHCCRRHIORIOI<T> var1) {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
         var1
      );
      IROORICIORORHHCIRCHOCRHIOOCHHR var2 = IROORICIORORHHCIRCHOCRHIOOCHHR.IHCCOHOCRCCOOOCCRCCRCCOICCROOR();

      Object var4;
      try {
         Reader var3 = var2.register(this.openStream());
         var4 = IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3, var1);
      } catch (Throwable var8) {
         throw var2.rethrow(var8);
      } finally {
         var2.close();
      }

      return (T)var4;
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   public void forEachLine(Consumer<? super String> var1) {
      try (Stream var2 = this.lines()) {
         var2.forEachOrdered(var1);
      } catch (UncheckedIOException var15) {
         throw var15.getCause();
      }
   }

   public boolean isEmpty() {
      com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRORHCOICCROICICCIOHROHOCIROOR var1 = this.RHIRCHHRORHRCOOIIRCROIHRIIHRHI();
      if (var1.isPresent()) {
         return (Long)var1.get() == 0L;
      } else {
         IROORICIORORHHCIRCHOCRHIOOCHHR var2 = IROORICIORORHHCIRCHOCRHIOOCHHR.IHCCOHOCRCCOOOCCRCCRCCOICCROOR();

         boolean var4;
         try {
            Reader var3 = var2.register(this.openStream());
            var4 = var3.read() == -1;
         } catch (Throwable var8) {
            throw var2.rethrow(var8);
         } finally {
            var2.close();
         }

         return var4;
      }
   }

   public static RORCHCRHRCIRHCHROIRCOCCICRHOIR ICIRHCHCHORORCROCRHROHHCHHOCHR(Iterable<? extends RORCHCRHRCIRHCHROIRCOCCICRHOIR> var0) {
      return new RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI(var0);
   }

   public static RORCHCRHRCIRHCHROIRCOCCICRHOIR HHCOIIRRIHCRORHHOIOOCHHHCHCCRH(Iterator<? extends RORCHCRHRCIRHCHROIRCOCCICRHOIR> var0) {
      return ICIRHCHCHORORCROCRHROHHCHHOCHR(CIIRCOCIRRROCRCICORRRIOCRRIRRC.CCCRIROROCORHRRIIOCIOHRCROIOHH(var0));
   }

   public static RORCHCRHRCIRHCHROIRCOCCICRHOIR RHCIRCIHHHIORORHORCHCOIHCRHRHR(RORCHCRHRCIRHCHROIRCOCCICRHOIR... var0) {
      return ICIRHCHCHORORCROCRHROHHCHHOCHR(CIIRCOCIRRROCRCICORRRIOCRRIRRC.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH(var0));
   }

   public static RORCHCRHRCIRHCHROIRCOCCICRHOIR RORCHCRHRCIRHCHROIRCOCCICRHOIR(CharSequence var0) {
      return (RORCHCRHRCIRHCHROIRCOCCICRHOIR)(var0 instanceof String
         ? new RORCHCRHRCIRHCHROIRCOCCICRHOIR.CCCRIROROCORHRRIIOCIOHRCROIOHH((String)var0)
         : new RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI(var0));
   }

   public static RORCHCRHRCIRHCHROIRCOCCICRHOIR OIHHIOIIRICHHOHCIHRHORCRCIHIRR() {
      return RORCHCRHRCIRHCHROIRCOCCICRHOIR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.COHCOICRORHOCOICOHHCRIHIOHOOCH;
   }

   private static class CCCRIROROCORHRRIIOCIOHRCROIOHH extends RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI {
      protected CCCRIROROCORHRRIIOCIOHRCROIOHH(String var1) {
         super(var1);
      }

      @Override
      public Reader openStream() {
         return new StringReader((String)this.ORRHOCOCORHOIICRIRCCORHIHHHHII);
      }

      @Override
      public long copyTo(Appendable var1) {
         var1.append(this.ORRHOCOCORHOIICRIRCCORHIHHHHII);
         return (long)this.ORRHOCOCORHOIICRIRCCORHIHHHHII.length();
      }

      @Override
      public long OROIHROHIRIOOOCCICOOOICHRCOCHI(CRROROCORRCIRRHIIORHICIRIHICIH var1) {
         com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
         IROORICIORORHHCIRCHOCRHIOOCHHR var2 = IROORICIORORHHCIRCHOCRHIOOCHHR.IHCCOHOCRCCOOOCCRCCRCCOICCROOR();

         long var4;
         try {
            Writer var3 = var2.register(var1.openStream());
            var3.write((String)this.ORRHOCOCORHOIICRIRCCORHIHHHHII);
            var4 = (long)this.ORRHOCOCORHOIICRIRCCORHIHHHHII.length();
         } catch (Throwable var9) {
            throw var2.rethrow(var9);
         } finally {
            var2.close();
         }

         return var4;
      }
   }

   private static final class CIHOHRHCCIIHROIICOIICCHCHRHHOH extends RORCHCRHRCIRHCHROIRCOCCICRHOIR.CCCRIROROCORHRRIIOCIOHRCROIOHH {
      private static final RORCHCRHRCIRHCHROIRCOCCICRHOIR.CIHOHRHCCIIHROIICOIICCHCHRHHOH COHCOICRORHOCOICOHHCRIHIOHOOCH = new RORCHCRHRCIRHCHROIRCOCCICRHOIR.CIHOHRHCCIIHROIICOIICCHCHRHHOH();

      private CIHOHRHCCIIHROIICOIICCHCHRHHOH() {
         super("");
      }

      @Override
      public String toString() {
         return "CharSource.empty()";
      }
   }

   private static final class ORHIICHHOORORCHROCCICIIICCRHHI extends RORCHCRHRCIRHCHROIRCOCCICRHOIR {
      private final Iterable<? extends RORCHCRHRCIRHCHROIRCOCCICRHOIR> CCHCIORRHROCHROOIOHIIRHHOHCRCR;

      ORHIICHHOORORCHROCCICIIICCRHHI(Iterable<? extends RORCHCRHRCIRHCHROIRCOCCICRHOIR> var1) {
         this.CCHCIORRHROCHROOIOHIIRHHOHCRCR = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
      }

      @Override
      public Reader openStream() {
         return new IICORCHRCRCHRIRHCRRORIIRORCHCC(this.CCHCIORRHROCHROOIOHIIRHHOHCRCR.iterator());
      }

      @Override
      public boolean isEmpty() {
         for (RORCHCRHRCIRHCHROIRCOCCICRHOIR var2 : this.CCHCIORRHROCHROOIOHIIRHHOHCRCR) {
            if (!var2.isEmpty()) {
               return false;
            }
         }

         return true;
      }

      @Override
      public com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRORHCOICCROICICCIOHROHOCIROOR<Long> RHIRCHHRORHRCOOIIRCROIHRIIHRHI() {
         long var1 = 0L;

         for (RORCHCRHRCIRHCHROIRCOCCICRHOIR var4 : this.CCHCIORRHROCHROOIOHIIRHHOHCRCR) {
            com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRORHCOICCROICICCIOHROHOCIROOR var5 = var4.RHIRCHHRORHRCOOIIRCROIHRIIHRHI();
            if (!var5.isPresent()) {
               return com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRORHCOICCROICICCIOHROHOCIROOR.COIOIICOHHRRROHORRRHOCIRRCRICI();
            }

            var1 += var5.get();
         }

         return com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRORHCOICCROICICCIOHROHOCIROOR.ICIOORHRIRIRORIRCCHCRRRRHCRRRI(
            var1
         );
      }

      @Override
      public long length() {
         long var1 = 0L;

         for (RORCHCRHRCIRHCHROIRCOCCICRHOIR var4 : this.CCHCIORRHROCHROOIOHIIRHHOHCRCR) {
            var1 += var4.length();
         }

         return var1;
      }

      @Override
      public String toString() {
         return "CharSource.concat(" + this.CCHCIORRHROCHROOIOHIIRHHOHCRCR + ")";
      }
   }

   private static class OROIHROHIRIOOOCCICOOOICHRCOCHI extends RORCHCRHRCIRHCHROIRCOCCICRHOIR {
      private static final OOCOCHORHCRCROHCICCHIIRCHCOIIR CIRHHHRORIOOOIOCOIIHIOCCIOOROH = OOCOCHORHCRCROHCICCHIIRCHCOIIR.HCCROOORCRHIOOCRRROHRICIICHIIC(
         "\r\n|\n|\r"
      );
      protected final CharSequence ORRHOCOCORHOIICRIRCCORHIHHHHII;

      protected OROIHROHIRIOOOCCICOOOICHRCOCHI(CharSequence var1) {
         this.ORRHOCOCORHOIICRIRCCORHIHHHHII = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var1
         );
      }

      @Override
      public Reader openStream() {
         return new OCHHHRRCORHOOIICIROCOCIORICCOH(this.ORRHOCOCORHOIICRIRCCORHIHHHHII);
      }

      @Override
      public String read() {
         return this.ORRHOCOCORHOIICRIRCCORHIHHHHII.toString();
      }

      @Override
      public boolean isEmpty() {
         return this.ORRHOCOCORHOIICRIRCCORHIHHHHII.length() == 0;
      }

      @Override
      public long length() {
         return (long)this.ORRHOCOCORHOIICRIRCCORHIHHHHII.length();
      }

      @Override
      public com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRORHCOICCROICICCIOHROHOCIROOR<Long> RHIRCHHRORHRCOOIIRCROIHRIIHRHI() {
         return com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRORHCOICCROICICCIOHROHOCIROOR.ICIOORHRIRIRORIRCCHCRRRRHCRRRI(
            (long)this.ORRHOCOCORHOIICRIRCCORHIHHHHII.length()
         );
      }

      private Iterator<String> linesIterator() {
         return new com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI<String>(
            
         ) {
            Iterator<String> lines = RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIRHHHRORIOOOIOCOIIHIOCCIOOROH
               .split(OROIHROHIRIOOOCCICOOOICHRCOCHI.this.ORRHOCOCORHOIICRIRCCORHIHHHHII)
               .iterator();

            protected String computeNext() {
               if (this.lines.hasNext()) {
                  String var1 = this.lines.next();
                  if (this.lines.hasNext() || !var1.isEmpty()) {
                     return var1;
                  }
               }

               return this.CRCROHRCORCCHIIORHCRIIRRRRCOCC();
            }
         };
      }

      @Override
      public Stream<String> lines() {
         return RIORCICRCICRRIORHICHHHROHOCOCO.stream(this.linesIterator());
      }

      @Override
      public String readFirstLine() {
         Iterator var1 = this.linesIterator();
         return var1.hasNext() ? (String)var1.next() : null;
      }

      @Override
      public CIIRCOCIRRROCRCICORRRIOCRRIRRC<String> CCRIOIHRRROCCCCIOCHCCHOHRRHCRI() {
         return CIIRCOCIRRROCRCICORRRIOCRRIRRC.CCCRIROROCORHRRIIOCIOHRCROIOHH(this.linesIterator());
      }

      @Override
      public <T> T RHCIRCIHHHIORORHORCHCOIHCRHRHR(ORIRROORIIOOHHOHRIHCCRRHIORIOI<T> var1) {
         Iterator var2 = this.linesIterator();

         while (var2.hasNext() && var1.processLine((String)var2.next())) {
         }

         return (T)var1.getResult();
      }

      @Override
      public String toString() {
         return "CharSource.wrap("
            + com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.truncate(
               this.ORRHOCOCORHOIICRIRCCORHIHHHHII, 30, "..."
            )
            + ")";
      }
   }

   private final class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends RHHIHCHCOHORHOCHRHCIIHRCIRIOOR {
      final Charset HCIRCIOOCOOHRIOCHOHIOIOCOHOIOI;

      RHCIRCIHHHIORORHORCHCOIHCRHRHR(Charset var2) {
         this.HCIRCIOOCOOHRIOCHOHIOIOCOHOIOI = com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(
            var2
         );
      }

      @Override
      public RORCHCRHRCIRHCHROIRCOCCICRHOIR RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(Charset var1) {
         return var1.equals(this.HCIRCIOOCOOHRIOCHOHIOIOCOHOIOI) ? RORCHCRHRCIRHCHROIRCOCCICRHOIR.this : super.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var1);
      }

      @Override
      public InputStream openStream() {
         return new HCCOHCHROCCHIOOHCORCHCOORICRIO(RORCHCRHRCIRHCHROIRCOCCICRHOIR.this.openStream(), this.HCIRCIOOCOOHRIOCHOHIOIOCOHOIOI, 8192);
      }

      @Override
      public String toString() {
         return RORCHCRHRCIRHCHROIRCOCCICRHOIR.this.toString() + ".asByteSource(" + this.HCIRCIOOCOOHRIOCHOHIOIOCOHOIOI + ")";
      }
   }
}
