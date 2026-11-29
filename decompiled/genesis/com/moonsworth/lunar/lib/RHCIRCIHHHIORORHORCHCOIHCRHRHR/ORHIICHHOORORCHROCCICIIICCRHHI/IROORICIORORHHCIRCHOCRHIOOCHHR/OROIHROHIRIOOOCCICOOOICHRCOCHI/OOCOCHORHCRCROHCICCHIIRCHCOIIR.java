package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import java.io.File;
import java.lang.reflect.Type;
import java.net.URI;
import java.net.URL;
import java.util.Collection;
import java.util.Currency;
import java.util.HashMap;
import java.util.Locale;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;

public class OOCOCHORHCRCROHCICCHIIRCHCOIIR {
   public static Collection<Entry<Class<?>, Object>> OCIOOHCHIOORCROIOOCRIOIRRIHRRC() {
      HashMap var0 = new HashMap();
      var0.put(URL.class, new IOHOIRHOROHCIHROHHIIOROHCOHCCO(URL.class));
      var0.put(URI.class, new IOHOIRHOROHCIHROHHIIOROHCOHCCO(URI.class));
      var0.put(Currency.class, new IOHOIRHOROHCIHROHHIIOROHCOHCCO(Currency.class));
      var0.put(UUID.class, new CICRCCRIICCIIOHIIOHOCRRIHCOCHI());
      var0.put(Pattern.class, new IOHOIRHOROHCIHROHHIIOROHCOHCCO(Pattern.class));
      var0.put(Locale.class, new IOHOIRHOROHCIHROHHIIOROHCOHCCO(Locale.class));
      var0.put(AtomicBoolean.class, OOCOCHORHCRCROHCICCHIIRCHCOIIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class);
      var0.put(AtomicInteger.class, OOCOCHORHCRCROHCICCHIIRCHCOIIR.OROIHROHIRIOOOCCICOOOICHRCOCHI.class);
      var0.put(AtomicLong.class, OOCOCHORHCRCROHCICCHIIRCHCOIIR.ORHIICHHOORORCHROCCICIIICCRHHI.class);
      var0.put(File.class, OOIOHIROHHHOCIRHHIIIRROOOCHOCR.class);
      var0.put(Class.class, OCHHHRRCORHOOIICIROCOCIORICCOH.class);
      var0.put(Void.class, ORIRROORIIOOHHOHRIHCCRRHIORIOI.OCIOIHIIIIIHHCROHRHHOCIRIIRCHH);
      var0.put(void.class, ORIRROORIIOOHHOHRIHCCRRHIORIOI.OCIOIHIIIIIHHCROHRHHOCIRIIRCHH);
      return var0.entrySet();
   }

   public static class ORHIICHHOORORCHROCCICIIICCRHHI extends CHIOICCRIHCRHRHIOOCOHIOCCCHCRH<AtomicLong> {
      public ORHIICHHOORORCHROCCICIIICCRHHI() {
         super(AtomicLong.class, false);
      }

      public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         AtomicLong var1,
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH var2,
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOCOCHORHCRCROHCICCHIIRCHCOIIR var3
      ) {
         var2.RHRCOIOIHCOCRCIORROCCOCRIRHCIH(var1.get());
      }

      @Deprecated
      @Override
      public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH getSchema(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOCOCHORHCRCROHCICCHIIRCHCOIIR var1, Type var2
      ) {
         return this.createSchemaNode("integer", true);
      }

      @Override
      public void acceptJsonFormatVisitor(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var1,
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var2
      ) {
         this.visitIntFormat(
            var1,
            var2,
            com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OROIHROHIRIOOOCCICOOOICHRCOCHI.LONG
         );
      }
   }

   public static class OROIHROHIRIOOOCCICOOOICHRCOCHI extends CHIOICCRIHCRHRHIOOCOHIOCCCHCRH<AtomicInteger> {
      public OROIHROHIRIOOOCCICOOOICHRCOCHI() {
         super(AtomicInteger.class, false);
      }

      public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         AtomicInteger var1,
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH var2,
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOCOCHORHCRCROHCICCHIIRCHCOIIR var3
      ) {
         var2.ICIIIOCRORRCCHICCICOIIOHHHIIHR(var1.get());
      }

      @Deprecated
      @Override
      public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH getSchema(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOCOCHORHCRCROHCICCHIIRCHCOIIR var1, Type var2
      ) {
         return this.createSchemaNode("integer", true);
      }

      @Override
      public void acceptJsonFormatVisitor(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var1,
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var2
      ) {
         this.visitIntFormat(
            var1,
            var2,
            com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OROIHROHIRIOOOCCICOOOICHRCOCHI.INT
         );
      }
   }

   public static class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends CHIOICCRIHCRHRHIOOCOHIOCCCHCRH<AtomicBoolean> {
      public RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
         super(AtomicBoolean.class, false);
      }

      public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         AtomicBoolean var1,
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH var2,
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOCOCHORHCRCROHCICCHIIRCHCOIIR var3
      ) {
         var2.writeBoolean(var1.get());
      }

      @Deprecated
      @Override
      public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH getSchema(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOCOCHORHCRCROHCICCHIIRCHCOIIR var1, Type var2
      ) {
         return this.createSchemaNode("boolean", true);
      }

      @Override
      public void acceptJsonFormatVisitor(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var1,
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var2
      ) {
         var1.CHCRRRHICORRHCHROCHIOHRROIRCRR(var2);
      }
   }
}
