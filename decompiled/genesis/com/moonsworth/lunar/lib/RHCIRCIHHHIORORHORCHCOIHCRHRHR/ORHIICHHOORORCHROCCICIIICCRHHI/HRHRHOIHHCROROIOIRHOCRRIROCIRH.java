package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI;

import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

public class HRHRHOIHHCROROIOIRHOCRRIROCIRH<T> implements Closeable, Iterator<T> {
   protected static final HRHRHOIHHCROROIOIRHOCRRIROCIRH<?> OCOORHCOORHICOHHIRCRCRCOHCIOIO = new HRHRHOIHHCROROIOIRHOCRRIROCIRH(
      null, null, null, null, false, null
   );
   protected static final int CRCCRRORIRCOIIOIRROCIICIRRRROO = 0;
   protected static final int OOOCHOCHHCCCHROHHCHCRIIOOHCIRO = 1;
   protected static final int OOHOIOCRCRCROCHHCHORRICOCCHHRC = 2;
   protected static final int CHRHIOHOOOOOOCIIRHIIOOOHICIRHC = 3;
   protected final IRHHIIIRICCRCHHCHHIRHIIOOOIRRI RIROORHRHOORIICRCRCORRHROIHRRH;
   protected final CRRCORCHIOCRROCCCHRORCOORCCRCI IHCCOHHIHIRHHCHIIROOIHRRIIRIOI;
   protected final IROORICIORORHHCIRCHOCRHIOOCHHR<T> RHCCRROIRRORRRROHIOHCRRHCRRICH;
   protected final com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI OIOIOROOCIHCICCROCOOHOHHCORRCO;
   protected final com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH IRRCORIOCOIIRCHRIHOROHOIOIROOO;
   protected final T IORICRCRRCOHOOIHHCICCCIRCHCROO;
   protected final boolean CHRCHHCHIOCROICORRHOIICHHHHHHI;
   protected int IHHCORHOOCORHIIHICOHCIRHRHHCCO;

   protected HRHRHOIHHCROROIOIRHOCRRIROCIRH(
      IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var2,
      CRRCORCHIOCRROCCCHRORCOORCCRCI var3,
      IROORICIORORHHCIRCHOCRHIOOCHHR<?> var4,
      boolean var5,
      Object var6
   ) {
      this.RIROORHRHOORIICRCRCORRHROIHRRH = var1;
      this.OIOIOROOCIHCICCROCOOHOHHCORRCO = var2;
      this.IHCCOHHIHIRHHCHIIROOIHRRIIRIOI = var3;
      this.RHCCRROIRRORRRROHIOHCRRHCRRICH = var4;
      this.CHRCHHCHIOCROICORRHOIICHHHHHHI = var5;
      if (var6 == null) {
         this.IORICRCRRCOHOOIHHCICCCIRCHCROO = null;
      } else {
         this.IORICRCRRCOHOOIHHCICCCIRCHCROO = (T)var6;
      }

      if (var2 == null) {
         this.IRRCORIOCOIIRCHRIHOROHOIOIROOO = null;
         this.IHHCORHOOCORHIIHICOHCIRHRHHCCO = 0;
      } else {
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH var7 = var2.RHRRHIOCOHIHCHOHRHIOHOHRIICICR();
         if (var5 && var2.OIIIIHCCCHCRIHCHOOOIRHCHCICHRC()) {
            var2.ICIRCROOHCRHRCRHHCIHICCRIRRRIC();
         } else {
            com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHCCCICCIHOORHHIIORCHICRIROCI var8 = var2.ROCIOHRCICHCCRROOCHHHHCHIOIIOI();
            if (var8 == com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHCCCICCIHOORHHIIORCHICRIROCI.START_OBJECT
               || var8 == com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHCCCICCIHOORHHIIORCHICRIROCI.START_ARRAY) {
               var7 = var7.HCOORCHICCRCRCRCRCCOCCRHCOCCRI();
            }
         }

         this.IRRCORIOCOIIRCHRIHOROHOIOIROOO = var7;
         this.IHHCORHOOCORHIIHICOHCIRHRHHCCO = 2;
      }
   }

   public static <T> HRHRHOIHHCROROIOIRHOCRRIROCIRH<T> HCIOHIHRRCIORIRRCRRRHROHHIRHOH() {
      return (HRHRHOIHHCROROIOIRHOCRRIROCIRH<T>)OCOORHCOORHICOHHIRCRCRCOHCIOIO;
   }

   @Override
   public boolean hasNext() {
      try {
         return this.CORHORHOHOOHRRROIICCHORHHCIOOC();
      } catch (OOIOHIROHHHOCIRHHIIIRROOOCHOCR var2) {
         return this.<Boolean>RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2);
      } catch (IOException var3) {
         return this.<Boolean>OROIHROHIRIOOOCCICOOOICHRCOCHI(var3);
      }
   }

   @Override
   public T next() {
      try {
         return this.nextValue();
      } catch (OOIOHIROHHHOCIRHHIIIRROOOCHOCR var2) {
         return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2);
      } catch (IOException var3) {
         return this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var3);
      }
   }

   @Override
   public void remove() {
      throw new UnsupportedOperationException();
   }

   @Override
   public void close() {
      if (this.IHHCORHOOCORHIIHICOHCIRHRHHCCO != 0) {
         this.IHHCORHOOCORHIIHICOHCIRHRHHCCO = 0;
         if (this.OIOIOROOCIHCICCROCOOHOHHCORRCO != null) {
            this.OIOIOROOCIHCICCROCOOHOHHCORRCO.close();
         }
      }
   }

   public boolean CORHORHOHOOHRRROIICCHORHHCIOOC() {
      switch (this.IHHCORHOOCORHIIHICOHCIRHRHHCCO) {
         case 0:
            return false;
         case 1:
            this.IICCOCCHCIIRRRICCHHRIHIIOHHIIR();
         case 2:
            if (this.OIOIOROOCIHCICCROCOOHOHHCORRCO == null) {
               return false;
            } else {
               com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHCCCICCIHOORHHIIORCHICRIROCI var1 = this.OIOIOROOCIHCICCROCOOHOHHCORRCO
                  .ROCIOHRCICHCCRROOCHHHHCHIOIIOI();
               if (var1 == null) {
                  var1 = this.OIOIOROOCIHCICCROCOOHOHHCORRCO.CIORRCRHCOIROOIOICICROIHHICHIO();
                  if (var1 == null
                     || var1 == com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHCCCICCIHOORHHIIORCHICRIROCI.END_ARRAY
                     )
                   {
                     this.IHHCORHOOCORHIIHICOHCIRHRHHCCO = 0;
                     if (this.CHRCHHCHIOCROICORRHOIICHHHHHHI) {
                        this.OIOIOROOCIHCICCROCOOHOHHCORRCO.close();
                     }

                     return false;
                  }
               }

               this.IHHCORHOOCORHIIHICOHCIRHRHHCCO = 3;
               return true;
            }
         case 3:
         default:
            return true;
      }
   }

   public T nextValue() {
      switch (this.IHHCORHOOCORHIIHICOHCIRHRHHCCO) {
         case 0:
            return this.RROHHOIIOHRHOIRICOCOCOCIRCRORC();
         case 1:
         case 2:
            if (!this.CORHORHOHOOHRRROIICCHORHHCIOOC()) {
               return this.RROHHOIIOHRHOIRICOCOCOCIRCRORC();
            }
         case 3:
         default:
            byte var1 = 1;

            Object var3;
            try {
               Object var2;
               if (this.IORICRCRRCOHOOIHHCICCCIRCHCROO == null) {
                  var2 = this.RHCCRROIRRORRRROHIOHCRRHCRRICH.deserialize(this.OIOIOROOCIHCICCROCOOHOHHCORRCO, this.IHCCOHHIHIRHHCHIIROOIHRRIIRIOI);
               } else {
                  this.RHCCRROIRRORRRROHIOHCRRHCRRICH
                     .deserialize(this.OIOIOROOCIHCICCROCOOHOHHCORRCO, this.IHCCOHHIHIRHHCHIIROOIHRRIIRIOI, this.IORICRCRRCOHOOIHHCICCCIRCHCROO);
                  var2 = this.IORICRCRRCOHOOIHHCICCCIRCHCROO;
               }

               var1 = 2;
               var3 = var2;
            } finally {
               this.IHHCORHOOCORHIIHICOHCIRHRHHCCO = var1;
               this.OIOIOROOCIHCICCROCOOHOHHCORRCO.ICIRCROOHCRHRCRHHCIHICCRIRRRIC();
            }

            return (T)var3;
      }
   }

   public List<T> CHHHIIIHIROCCHIIIOCCIHIROCIIII() {
      return this.IHHRCHCHIHOHRCHICRICRRIHHICOII(new ArrayList<>());
   }

   public <L extends List<? super T>> L IHHRCHCHIHOHRCHICRICRRIHHICOII(L var1) {
      while (this.CORHORHOHOOHRRROIICCHORHHCIOOC()) {
         var1.add(this.nextValue());
      }

      return (L)var1;
   }

   public <C extends Collection<? super T>> C CICRCCRIICCIIOHIIOHOCRRIHCOCHI(C var1) {
      while (this.CORHORHOHOOHRRROIICCHORHHCIOOC()) {
         var1.add(this.nextValue());
      }

      return (C)var1;
   }

   public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI OHCOOCCCHRROCORCRCCCRHCIRROHHI() {
      return this.OIOIOROOCIHCICCROCOOHOHHCORRCO;
   }

   public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH IIRCOCOOHCHRCHRHOIRICHRIHHOIHI() {
      return this.OIOIOROOCIHCICCROCOOHOHHCORRCO.RRCHHOHRCRICIRROCRHCHRCRRHRCII();
   }

   public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR OHHOHOCCCIIORIOHICIHRROCCOCRRR() {
      return this.OIOIOROOCIHCICCROCOOHOHHCORRCO.OHHOHOCCCIIORIOHICIHRROCCOCRRR();
   }

   protected void IICCOCCHCIIRRRICCHHRIHIIOHHIIR() {
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1 = this.OIOIOROOCIHCICCROCOOHOHHCORRCO;
      if (var1.RHRRHIOCOHIHCHOHRHIOHOHRIICICR() != this.IRRCORIOCOIIRCHRIHOROHOIOIROOO) {
         while (true) {
            com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHCCCICCIHOORHHIIORCHICRIROCI var2 = var1.CIORRCRHCOIROOIOICICROIHHICHIO();
            if (var2 != com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHCCCICCIHOORHHIIORCHICRIROCI.END_ARRAY
               && var2 != com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHCCCICCIHOORHHIIORCHICRIROCI.END_OBJECT) {
               if (var2 != com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHCCCICCIHOORHHIIORCHICRIROCI.START_ARRAY
                  && var2 != com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHCCCICCIHOORHHIIORCHICRIROCI.START_OBJECT
                  )
                {
                  if (var2 == null) {
                     return;
                  }
               } else {
                  var1.ICIHCHCRRIOIHIROCCIRIICRRROIRC();
               }
            } else if (var1.RHRRHIOCOHIHCHOHRHIOHOHRIICICR() == this.IRRCORIOCOIIRCHRIHOROHOIOIROOO) {
               var1.ICIRCROOHCRHRCRHHCIHICCRIRRRIC();
               return;
            }
         }
      }
   }

   protected <R> R RROHHOIIOHRHOIRICOCOCOCIRCRORC() {
      throw new NoSuchElementException();
   }

   protected <R> R RHCIRCIHHHIORORHORCHCOIHCRHRHR(OOIOHIROHHHOCIRHHIIIRROOOCHOCR var1) {
      throw new HCCOHCHROCCHIOOHCORCHCOORICRIO(var1.getMessage(), var1);
   }

   protected <R> R OROIHROHIRIOOOCCICOOOICHRCOCHI(IOException var1) {
      throw new RuntimeException(var1.getMessage(), var1);
   }
}
