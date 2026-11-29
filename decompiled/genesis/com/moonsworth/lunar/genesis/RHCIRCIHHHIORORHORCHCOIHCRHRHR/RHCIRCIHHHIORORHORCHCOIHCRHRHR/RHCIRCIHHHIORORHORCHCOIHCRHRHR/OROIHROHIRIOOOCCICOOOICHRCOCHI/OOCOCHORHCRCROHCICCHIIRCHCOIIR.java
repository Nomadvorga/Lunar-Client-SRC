package com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

@com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   emulated = true
)
public final class OOCOCHORHCRCROHCICCHIIRCHCOIIR {
   private final CCCRIROROCORHRRIIOCIOHRCROIOHH CCORRORHCIOCRHCICOCCCIHHRROHIC;
   private final boolean OIROOOCIHIOCOHCROCCHHHHIIRRHIO;
   private final OOCOCHORHCRCROHCICCHIIRCHCOIIR.ORHIICHHOORORCHROCCICIIICCRHHI IHOCROCOIHOOIORRHIHHICROIRIHCH;
   private final int OIOICCROHRRRIORCORCOCOROHCOCCH;

   private OOCOCHORHCRCROHCICCHIIRCHCOIIR(OOCOCHORHCRCROHCICCHIIRCHCOIIR.ORHIICHHOORORCHROCCICIIICCRHHI var1) {
      this(var1, false, CCCRIROROCORHRRIIOCIOHRCROIOHH.RHOOIICORIOIOHCRCICIROOROOOOHI(), Integer.MAX_VALUE);
   }

   private OOCOCHORHCRCROHCICCHIIRCHCOIIR(
      OOCOCHORHCRCROHCICCHIIRCHCOIIR.ORHIICHHOORORCHROCCICIIICCRHHI var1, boolean var2, CCCRIROROCORHRRIIOCIOHRCROIOHH var3, int var4
   ) {
      this.IHOCROCOIHOOIORRHIHHICROIRIHCH = var1;
      this.OIROOOCIHIOCOHCROCCHHHHIIRRHIO = var2;
      this.CCORRORHCIOCRHCICOCCCIHHRROHIC = var3;
      this.OIOICCROHRRRIORCORCOCOROHCOCCH = var4;
   }

   public static OOCOCHORHCRCROHCICCHIIRCHCOIIR OHOICORIHCIHIRCCHHCIRHIIICOOIH(char var0) {
      return CIHOHRHCCIIHROIICOIICCHCHRHHOH(CCCRIROROCORHRRIIOCIOHRCROIOHH.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(var0));
   }

   public static OOCOCHORHCRCROHCICCHIIRCHCOIIR CIHOHRHCCIIHROIICOIICCHCHRHHOH(final CCCRIROROCORHRRIIOCIOHRCROIOHH var0) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var0);
      return new OOCOCHORHCRCROHCICCHIIRCHCOIIR(
         new OOCOCHORHCRCROHCICCHIIRCHCOIIR.ORHIICHHOORORCHROCCICIIICCRHHI() {
            public OOCOCHORHCRCROHCICCHIIRCHCOIIR.OROIHROHIRIOOOCCICOOOICHRCOCHI OROIHROHIRIOOOCCICOOOICHRCOCHI(
               OOCOCHORHCRCROHCICCHIIRCHCOIIR var1, CharSequence var2
            ) {
               return new OOCOCHORHCRCROHCICCHIIRCHCOIIR.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1, var2) {
                  @Override
                  int separatorStart(int var1) {
                     return var0.indexIn(this.IHIICCOIOCICCHCOCHCCHOHRCIIOOI, var1);
                  }

                  @Override
                  int separatorEnd(int var1) {
                     return var1 + 1;
                  }
               };
            }
         }
      );
   }

   public static OOCOCHORHCRCROHCICCHIIRCHCOIIR RIHOIHHCHCIHOIRHRIOIOOHOCROCCR(final String var0) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(var0.length() != 0, "The separator may not be the empty string.");
      return var0.length() == 1
         ? OHOICORIHCIHIRCCHHCIRHIIICOOIH(var0.charAt(0))
         : new OOCOCHORHCRCROHCICCHIIRCHCOIIR(
            new OOCOCHORHCRCROHCICCHIIRCHCOIIR.ORHIICHHOORORCHROCCICIIICCRHHI() {
               public OOCOCHORHCRCROHCICCHIIRCHCOIIR.OROIHROHIRIOOOCCICOOOICHRCOCHI OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  OOCOCHORHCRCROHCICCHIIRCHCOIIR var1, CharSequence var2
               ) {
                  return new OOCOCHORHCRCROHCICCHIIRCHCOIIR.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1, var2) {
                     @Override
                     public int separatorStart(int var1) {
                        int var2 = var0.length();
                        int var3 = var1;

                        label24:
                        for (int var4 = this.IHIICCOIOCICCHCOCHCCHOHRCIIOOI.length() - var2; var3 <= var4; var3++) {
                           for (int var5 = 0; var5 < var2; var5++) {
                              if (this.IHIICCOIOCICCHCOCHCCHOHRCIIOOI.charAt(var5 + var3) != var0.charAt(var5)) {
                                 continue label24;
                              }
                           }

                           return var3;
                        }

                        return -1;
                     }

                     @Override
                     public int separatorEnd(int var1) {
                        return var1 + var0.length();
                     }
                  };
               }
            }
         );
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public static OOCOCHORHCRCROHCICCHIIRCHCOIIR OROIHROHIRIOOOCCICOOOICHRCOCHI(Pattern var0) {
      return RHCIRCIHHHIORORHORCHCOIHCRHRHR(new IIRRCOIICHHCIOHHOOIOHIHIHHCHCR(var0));
   }

   private static OOCOCHORHCRCROHCICCHIIRCHCOIIR RHCIRCIHHHIORORHORCHCOIHCRHRHR(final CRRCORCHIOCRROCCCHRORCOORCCRCI var0) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(!var0.CCCRIROROCORHRRIIOCIOHRCROIOHH("").matches(), "The pattern may not match the empty string: %s", var0);
      return new OOCOCHORHCRCROHCICCHIIRCHCOIIR(
         new OOCOCHORHCRCROHCICCHIIRCHCOIIR.ORHIICHHOORORCHROCCICIIICCRHHI() {
            public OOCOCHORHCRCROHCICCHIIRCHCOIIR.OROIHROHIRIOOOCCICOOOICHRCOCHI OROIHROHIRIOOOCCICOOOICHRCOCHI(
               OOCOCHORHCRCROHCICCHIIRCHCOIIR var1, CharSequence var2
            ) {
               final RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var3 = var0.CCCRIROROCORHRRIIOCIOHRCROIOHH(var2);
               return new OOCOCHORHCRCROHCICCHIIRCHCOIIR.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1, var2) {
                  @Override
                  public int separatorStart(int var1) {
                     return var3.find(var1) ? var3.start() : -1;
                  }

                  @Override
                  public int separatorEnd(int var1) {
                     return var3.end();
                  }
               };
            }
         }
      );
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
   public static OOCOCHORHCRCROHCICCHIIRCHCOIIR HCCROOORCRHIOOCRRROHRICIICHIIC(String var0) {
      return RHCIRCIHHHIORORHORCHCOIHCRHRHR(IICORCHRCRCHRIRHCRRORIIRORCHCC.CICRHHOOCIIOOIHIOICHHOIIRHORCC(var0));
   }

   public static OOCOCHORHCRCROHCICCHIIRCHCOIIR CIOCHOICOOCCHHOIHCCCIOOOOOIHRO(final int var0) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(var0 > 0, "The length may not be less than 1");
      return new OOCOCHORHCRCROHCICCHIIRCHCOIIR(
         new OOCOCHORHCRCROHCICCHIIRCHCOIIR.ORHIICHHOORORCHROCCICIIICCRHHI() {
            public OOCOCHORHCRCROHCICCHIIRCHCOIIR.OROIHROHIRIOOOCCICOOOICHRCOCHI OROIHROHIRIOOOCCICOOOICHRCOCHI(
               OOCOCHORHCRCROHCICCHIIRCHCOIIR var1, CharSequence var2
            ) {
               return new OOCOCHORHCRCROHCICCHIIRCHCOIIR.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1, var2) {
                  @Override
                  public int separatorStart(int var1) {
                     int var2 = var1 + var0;
                     return var2 < this.IHIICCOIOCICCHCOCHCCHOHRCIIOOI.length() ? var2 : -1;
                  }

                  @Override
                  public int separatorEnd(int var1) {
                     return var1;
                  }
               };
            }
         }
      );
   }

   public OOCOCHORHCRCROHCICCHIIRCHCOIIR OIRRCHRCIOIOORORRCOORHCCHRRIOH() {
      return new OOCOCHORHCRCROHCICCHIIRCHCOIIR(
         this.IHOCROCOIHOOIORRHIHHICROIRIHCH, true, this.CCORRORHCIOCRHCICOCCCIHHRROHIC, this.OIOICCROHRRRIORCORCOCOROHCOCCH
      );
   }

   public OOCOCHORHCRCROHCICCHIIRCHCOIIR RHOHROCCIRHIHRHCIRICIHOCROCHOI(int var1) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(var1 > 0, "must be greater than zero: %s", var1);
      return new OOCOCHORHCRCROHCICCHIIRCHCOIIR(
         this.IHOCROCOIHOOIORRHIHHICROIRIHCH, this.OIROOOCIHIOCOHCROCCHHHHIIRRHIO, this.CCORRORHCIOCRHCICOCCCIHHRROHIC, var1
      );
   }

   public OOCOCHORHCRCROHCICCHIIRCHCOIIR IIROHHOCOCCHORIICCCCCRIROOIHCC() {
      return this.CCCRIROROCORHRRIIOCIOHRCROIOHH(CCCRIROROCORHRRIIOCIOHRCROIOHH.ICCIORCRHIIRHOHOHRRHHHHCOCIRRO());
   }

   public OOCOCHORHCRCROHCICCHIIRCHCOIIR CCCRIROROCORHRRIIOCIOHRCROIOHH(CCCRIROROCORHRRIIOCIOHRCROIOHH var1) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1);
      return new OOCOCHORHCRCROHCICCHIIRCHCOIIR(
         this.IHOCROCOIHOOIORRHIHHICROIRIHCH, this.OIROOOCIHIOCOHCROCCHHHHIIRRHIO, var1, this.OIOICCROHRRRIORCORCOCOROHCOCCH
      );
   }

   public Iterable<String> split(final CharSequence var1) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1);
      return new Iterable<String>() {
         @Override
         public Iterator<String> iterator() {
            return OOCOCHORHCRCROHCICCHIIRCHCOIIR.this.splittingIterator(var1);
         }

         @Override
         public String toString() {
            return ORIRROORIIOOHHOHRIHCCRRHIORIOI.RIRIROHCOOROCCICIHORROICHOHCII(", ")
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(new StringBuilder().append('['), this)
               .append(']')
               .toString();
         }
      };
   }

   private Iterator<String> splittingIterator(CharSequence var1) {
      return this.IHOCROCOIHOOIORRHIHHICROIRIHCH.ORHIICHHOORORCHROCCICIIICCRHHI(this, var1);
   }

   public List<String> splitToList(CharSequence var1) {
      COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var1);
      Iterator var2 = this.splittingIterator(var1);
      ArrayList var3 = new ArrayList();

      while (var2.hasNext()) {
         var3.add(var2.next());
      }

      return Collections.unmodifiableList(var3);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   public Stream<String> splitToStream(CharSequence var1) {
      return StreamSupport.stream(this.split(var1).spliterator(), false);
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   public OOCOCHORHCRCROHCICCHIIRCHCOIIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR CRIHHROCRIRROCICIHRHOORRIIHOII(String var1) {
      return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(RIHOIHHCHCIHOIRHRIOIOOHOCROCCR(var1));
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   public OOCOCHORHCRCROHCICCHIIRCHCOIIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR HHCOIIRRIHCRORHHOIOOCHHHCHCCRH(char var1) {
      return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(OHOICORIHCIHIRCCHHCIRHIIICOOIH(var1));
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   public OOCOCHORHCRCROHCICCHIIRCHCOIIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR RHCIRCIHHHIORORHORCHCOIHCRHRHR(OOCOCHORHCRCROHCICCHIIRCHCOIIR var1) {
      return new OOCOCHORHCRCROHCICCHIIRCHCOIIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this, var1);
   }

   private interface ORHIICHHOORORCHROCCICIIICCRHHI {
      Iterator<String> ORHIICHHOORORCHROCCICIIICCRHHI(OOCOCHORHCRCROHCICCHIIRCHCOIIR var1, CharSequence var2);
   }

   private abstract static class OROIHROHIRIOOOCCICOOOICHRCOCHI
      extends com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI<String> {
      final CharSequence IHIICCOIOCICCHCOCHCCHOHRCIIOOI;
      final CCCRIROROCORHRRIIOCIOHRCROIOHH CHRCHIIRICRHCRIOOIHRIIIRIHRIRH;
      final boolean HCCHCRROIIHHRIHOIOIOOHHRRCIRIH;
      int offset = 0;
      int limit;

      abstract int separatorStart(int var1);

      abstract int separatorEnd(int var1);

      protected OROIHROHIRIOOOCCICOOOICHRCOCHI(OOCOCHORHCRCROHCICCHIIRCHCOIIR var1, CharSequence var2) {
         this.CHRCHIIRICRHCRIOOIHRIIIRIHRIRH = var1.CCORRORHCIOCRHCICOCCCIHHRROHIC;
         this.HCCHCRROIIHHRIHOIOIOOHHRRCIRIH = var1.OIROOOCIHIOCOHCROCCHHHHIIRRHIO;
         this.limit = var1.OIOICCROHRRRIORCORCOCOROHCOCCH;
         this.IHIICCOIOCICCHCOCHCCHOHRCIIOOI = var2;
      }

      protected String computeNext() {
         int var1 = this.offset;

         while (this.offset != -1) {
            int var2 = var1;
            int var4 = this.separatorStart(this.offset);
            int var3;
            if (var4 == -1) {
               var3 = this.IHIICCOIOCICCHCOCHCCHOHRCIIOOI.length();
               this.offset = -1;
            } else {
               var3 = var4;
               this.offset = this.separatorEnd(var4);
            }

            if (this.offset != var1) {
               while (var2 < var3 && this.CHRCHIIRICRHCRIOOIHRIIIRIHRIRH.matches(this.IHIICCOIOCICCHCOCHCCHOHRCIIOOI.charAt(var2))) {
                  var2++;
               }

               while (var3 > var2 && this.CHRCHIIRICRHCRIOOIHRIIIRIHRIRH.matches(this.IHIICCOIOCICCHCOCHCCHOHRCIIOOI.charAt(var3 - 1))) {
                  var3--;
               }

               if (!this.HCCHCRROIIHHRIHOIOIOOHHRRCIRIH || var2 != var3) {
                  if (this.limit == 1) {
                     var3 = this.IHIICCOIOCICCHCOCHCCHOHRCIIOOI.length();
                     this.offset = -1;

                     while (var3 > var2 && this.CHRCHIIRICRHCRIOOIHRIIIRIHRIRH.matches(this.IHIICCOIOCICCHCOCHCCHOHRCIIOOI.charAt(var3 - 1))) {
                        var3--;
                     }
                  } else {
                     this.limit--;
                  }

                  return this.IHIICCOIOCICCHCOCHCCHOHRCIIOOI.subSequence(var2, var3).toString();
               }

               var1 = this.offset;
            } else {
               this.offset++;
               if (this.offset > this.IHIICCOIOCICCHCOCHCCHOHRCIIOOI.length()) {
                  this.offset = -1;
               }
            }
         }

         return this.IHOHCIOCHCOCCHOOOHOHIRORRCCORH();
      }
   }

   @com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
   public static final class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
      private static final String COIRHCCRIIHOIIOHRCIHOHIIRIIIOO = "Chunk [%s] is not a valid entry";
      private final OOCOCHORHCRCROHCICCHIIRCHCOIIR RRCCOCOIRHHHRHOHIIICIICIIHIHRH;
      private final OOCOCHORHCRCROHCICCHIIRCHCOIIR OHIRIHOOCRCRCIRIHRIRIIOOOOICRO;

      private RHCIRCIHHHIORORHORCHCOIHCRHRHR(OOCOCHORHCRCROHCICCHIIRCHCOIIR var1, OOCOCHORHCRCROHCICCHIIRCHCOIIR var2) {
         this.RRCCOCOIRHHHRHOHIIICIICIIHIHRH = var1;
         this.OHIRIHOOCRCRCIRIHRIRIIOOOOICRO = COCRRIIORICRHHIIIIORHRCHRIOCHR.checkNotNull(var2);
      }

      public Map<String, String> split(CharSequence var1) {
         LinkedHashMap var2 = new LinkedHashMap();

         for (String var4 : this.RRCCOCOIRHHHRHOHIIICIICIIHIHRH.split(var1)) {
            Iterator var5 = this.OHIRIHOOCRCRCIRIHRIRIIOOOOICRO.splittingIterator(var4);
            COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(var5.hasNext(), "Chunk [%s] is not a valid entry", var4);
            String var6 = (String)var5.next();
            COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(!var2.containsKey(var6), "Duplicate key [%s] found.", var6);
            COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(var5.hasNext(), "Chunk [%s] is not a valid entry", var4);
            String var7 = (String)var5.next();
            var2.put(var6, var7);
            COCRRIIORICRHHIIIIORHRCHRIOCHR.checkArgument(!var5.hasNext(), "Chunk [%s] is not a valid entry", var4);
         }

         return Collections.unmodifiableMap(var2);
      }
   }
}
