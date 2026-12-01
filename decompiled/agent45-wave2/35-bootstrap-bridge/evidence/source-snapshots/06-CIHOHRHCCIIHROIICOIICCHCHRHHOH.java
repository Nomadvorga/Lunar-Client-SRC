package com.moonsworth.lunar.genesis;

import com.moonsworth.lunar.ichor.CRRCORCHIOCRROCCCHRORCOORCCRCI;
import com.moonsworth.lunar.ichor.OCHHHRRCORHOOIICIROCOCIORICCOH;
import com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI;
import com.moonsworth.lunar.ichor.api.IchorAPI;
import com.moonsworth.lunar.ichor.util.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH;
import com.moonsworth.lunar.ichor.util.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLClassLoader;
import java.security.ProtectionDomain;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Supplier;

public final class CIHOHRHCCIIHROIICOIICCHCHRHHOH
   extends URLClassLoader
   implements com.moonsworth.lunar.ichor.api.OROIHROHIRIOOOCCICOOOICHRCOCHI,
   com.moonsworth.lunar.ichor.api.RHCIRCIHHHIORORHORCHCOIHCRHRHR,
   IIRRCOIICHHCIOHHOOIOHIHIHHCHCR {
   static final boolean OORRHORICROCHRCOHCHRCHOHORIHHI = Boolean.parseBoolean(System.getProperty("ichor.debugPrebakedClasses", "false"));
   private final CRRCORCHIOCRROCCCHRORCOORCCRCI OHHROHCHRIRHHCIOICHRHHOHOHOCCR;
   private Set<String> CRICROIRIHORRCCIHOIHIHHIOIRCCI = new HashSet<>();
   private final ConcurrentMap<String, byte[]> CRCOCHCCCHIRRHRHCCICCRRCIIHHIH = new ConcurrentHashMap<>();
   private volatile boolean HOCRIHHHOIOIROICOOORCOICCROIRO;
   private com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI HIOOOOOCOIRHOROORRIRRRIHCHIHCH;
   private final Map<String, ProtectionDomain> ICOHRIRORIOIHROOICIIOHIIIHCCHI = new ConcurrentHashMap<>();

   public CIHOHRHCCIIHROIICOIICCHCHRHHOH(URL[] var1, CRRCORCHIOCRROCCCHRORCOORCCRCI var2) {
      super("Genesis", var1, CIHOHRHCCIIHROIICOIICCHCHRHHOH.class.getClassLoader());
      this.OHHROHCHRIRHHCIOICHRHHOHOHOCCR = var2;
   }

   @Override
   public Class<?> loadClass(String var1, boolean var2) {
      if (com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, this.OHHROHCHRIRHHCIOICHRHHOHOHOCCR)
         && !this.isExcluded(var1)
         && !var1.equals(com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI.class.getName())) {
         String var3 = this.HOCRIHHHOIOIROICOOORCOICCROIRO ? this.CRCCHCHIIIRIRHORICIORCROCCRIOC(var1) : var1;
         synchronized (this.getClassLoadingLock(var3)) {
            Class var5 = this.findLoadedClass(var1);
            if (var5 != null) {
               return var5;
            } else if (var1.equals(this.getClass().getName())) {
               return this.getClass();
            } else {
               try {
                  Class var6 = this.findClass(var1);
                  if (var6 != null) {
                     if (var2) {
                        this.resolveClass(var6);
                     }

                     return var6;
                  } else {
                     return super.loadClass(var1.replace('/', '.'), var2);
                  }
               } catch (Exception var8) {
                  throw new ClassNotFoundException("Failed to find class " + var1, var8);
               }
            }
         }
      } else {
         return super.loadClass(var1.replace('/', '.'), var2);
      }
   }

   @Override
   public void CCCRIROROCORHRRIIOCIOHRCROIOHH(com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI var1) {
      this.HIOOOOOCOIRHOROORRIRRRIHCHIHCH = var1;
   }

   @Override
   public com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI OIOOHICCCROHHHCRHCHROHROIIHCHC() {
      return this.HIOOOOOCOIRHOROORRIRRRIHCHIHCH;
   }

   @Override
   protected Class<?> findClass(String var1) {
      Class var2 = this.findLoadedClass(var1);
      if (var2 != null) {
         return var2;
      } else if (com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, this.OHHROHCHRIRHHCIOICHRHHOHOHOCCR)
         && !this.isExcluded(var1)) {
         String var3 = this.HOCRIHHHOIOIROICOOORCOICCROIRO ? this.CRCCHCHIIIRIRHORICIORCROCCRIOC(var1) : var1;
         byte[] var4 = this.CRCOCHCCCHIRRHRHCCICCRRCIIHHIH.get(var3);
         HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var5;
         if (var4 != null) {
            OCHHHRRCORHOOIICIROCOCIORICCOH var6 = IchorAPI.getClassCacheLevel();
            if (var6 != null) {
               var5 = this.OHHROHCHRIRHHCIOICHRHHOHOHOCCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3, var4, this, var6, null);
            } else {
               var5 = new HHCOIIRRIHCRORHHOIOOCHHHCHCCRH(var3, var4);
            }
         } else if (this.HOCRIHHHOIOIROICOOORCOICCROIRO && com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OOHCOROHIOHRCRHOCCOIHICROOHROO(var1)) {
            OCHHHRRCORHOOIICIROCOCIORICCOH var15 = IchorAPI.getClassCacheLevel();
            CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var7 = this.OCHHHRRCORHOOIICIROCOCIORICCOH(
               var1,
               () -> var15 != null
                     ? this.OHHROHCHRIRHHCIOICHRHHOHOHOCCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, null, this, null, var15)
                     : this.OHHROHCHRIRHHCIOICHRHHOHOHOCCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, null, this)
            );
            var5 = var7.RCOIOHRHIHIHCOHIHCROCIRHHRCIOC();
            if (var15 != null) {
               var5 = this.OHHROHCHRIRHHCIOICHRHHOHOHOCCR
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var5.className(), var5.COCORRCCHHICIIHCHCIRHROIRRCIOC(), this, var15, null);
            }
         } else {
            var5 = this.OHHROHCHRIRHHCIOICHRHHOHOHOCCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, null, this);
         }

         var2 = this.findLoadedClass(var5.className());
         if (var2 != null) {
            return var2;
         } else {
            try {
               ProtectionDomain var16 = com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  this, this, var1, this.ICOHRIRORIOIHROOICIIOHIIIHCCHI
               );
               return this.defineClass(var5.className(), var5.COCORRCCHHICIIHCHCIRHROIRRCIOC(), 0, var5.COCORRCCHHICIIHCHCIRHROIRRCIOC().length, var16);
            } catch (NoClassDefFoundError var13) {
               if (var13.getMessage().contains("wrong name: ")) {
                  String var17 = var1;
                  List var8 = this.OHHROHCHRIRHHCIOICHRHHOHOHOCCR.HOIRIICOCCIIHIHHRHHORRICCHHRCH();

                  for (int var9 = var8.size() - 1; var9 >= 0; var9--) {
                     OCHHHRRCORHOOIICIROCOCIORICCOH var10 = (OCHHHRRCORHOOIICIROCOCIORICCOH)var8.get(var9);
                     var17 = this.OHHROHCHRIRHHCIOICHRHHOHOHOCCR.RCHRRRCHHRCHHIICHHCOHICCOIIOIH().ORHIICHHOORORCHROCCICIIICCRHHI(var10, var17);
                  }

                  Genesis.LOGGER.fatal("Encountered mismatched name while loading " + var1 + "!");
                  Genesis.LOGGER.fatal("  Error message: " + var13.getMessage());
                  Genesis.LOGGER
                     .fatal(
                        "  Name from class bytes: "
                           + com.moonsworth.lunar.ichor.util.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HCCOOCCICRRRICHIIIRRCOROCORIHR(
                              var5.COCORRCCHHICIIHCHCIRHROIRRCIOC()
                           )
                     );
                  Genesis.LOGGER.fatal("Remap trace for " + var1 + " -> " + var5.className() + ":");
                  int var18 = 1;

                  for (OCHHHRRCORHOOIICIROCOCIORICCOH var11 : var8) {
                     String var12 = this.OHHROHCHRIRHHCIOICHRHHOHOHOCCR.RCHRRRCHHRCHHIICHHCOHICCOIIOIH().OROIHROHIRIOOOCCICOOOICHRCOCHI(var11, var17);
                     if (!var12.equals(var17)) {
                        Genesis.LOGGER.fatal(var18 + ". " + var11.name() + ": " + var17 + " -> " + var12);
                        var18++;
                     }

                     var17 = var12;
                  }
               }

               throw var13;
            }
         }
      } else {
         return super.findClass(var1);
      }
   }

   @Override
   public InputStream getResourceAsStream(String var1) {
      if (com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this, var1)) {
         return null;
      } else {
         try {
            InputStream var2 = super.getResourceAsStream(var1);
            if (var2 == null) {
               for (RCOORCCHCORROOCRICIICHHOIOROOI var4 : this.CIICOCHROOOORCCICIOIOHIOCCROHR().OIRHIOIHICIOIICIOCORCIHRIROICC()) {
                  if (var4 instanceof com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI var5) {
                     var2 = var5.getResourceAsStream(var1);
                     if (var2 != null) {
                        break;
                     }
                  }
               }
            }

            byte[] var7 = var2 == null ? null : com.moonsworth.lunar.ichor.util.ORHIICHHOORORCHROCCICIIICCRHHI.toByteArray(var2);
            byte[] var8 = this.OHHROHCHRIRHHCIOICHRHHOHOHOCCR.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1, var7, this).HHRHHOOOCHHHCICCHHOHHRCRCHCHCR();
            return var8 == null ? null : new ByteArrayInputStream(var8);
         } catch (IOException var6) {
            throw new RuntimeException(var6);
         }
      }
   }

   @Override
   public URL findResource(String var1) {
      if (com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this, var1)) {
         return null;
      } else {
         Object var2;
         if (var1.endsWith(".class")) {
            String var3 = var1.substring(0, var1.length() - 6).replace('/', '.');
            Set var4 = this.OHHROHCHRIRHHCIOICHRHHOHOHOCCR.RCHRRRCHHRCHHIICHHCOHICCOIIOIH().CIHOHRHCCIIHROIICOIICCHCHRHHOH(null, var3);
            var2 = new ArrayList(var4.size());

            for (String var6 : var4) {
               var2.add(var6.replace('.', '/') + ".class");
            }
         } else {
            var2 = Collections.singletonList(var1);
         }

         for (String var10 : var2) {
            URL var11 = super.findResource(var10);
            if (var11 == null) {
               for (RCOORCCHCORROOCRICIICHHOIOROOI var7 : this.CIICOCHROOOORCCICIOIOHIOCCROHR().OIRHIOIHICIOIICIOCORCIHRIROICC()) {
                  if (var7 instanceof com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI var8) {
                     var11 = var8.findResource(var10);
                     if (var11 != null) {
                        break;
                     }
                  }
               }
            }

            if (var11 != null) {
               return var11;
            }
         }

         return null;
      }
   }

   @Override
   public Enumeration<URL> findResources(String var1) {
      ArrayList var2 = Collections.list(super.findResources(var1));

      for (RCOORCCHCORROOCRICIICHHOIOROOI var4 : this.CIICOCHROOOORCCICIOIOHIOCCROHR().OIRHIOIHICIOIICIOCORCIHRIROICC()) {
         if (var4 instanceof com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI) {
            com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI var5 = (com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI)var4;
            URL var6 = var5.findResource(var1);
            if (var6 != null) {
               var2.add(var6);
            }
         }
      }

      return Collections.enumeration(var2);
   }

   @Override
   public InputStream HRHIROCHRIHRIROHRIICIOIHICCROH(String var1) {
      if (com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this, var1)) {
         return null;
      } else {
         try {
            InputStream var2 = super.getResourceAsStream(var1);
            if (var2 == null) {
               var2 = this.getResourceAsStream(var1);
            }

            return var2;
         } catch (SecurityException var3) {
            throw new RuntimeException("Failed to get raw resource stream for " + var1, var3);
         }
      }
   }

   @Override
   public String toString() {
      String var1 = com.moonsworth.lunar.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.IHROROCHCCRRHIHCRCROROHHIIHCIO(
            this.OHHROHCHRIRHHCIOICHRHHOHOHOCCR.ORCHHCRRIRCCHOCCIIOOCCCRCROIIO().CRCCCHICRRCICHCCRHOHRCIIIHOCOH()
         )
         .getId();
      return "GenesisClassLoader(" + var1 + ")";
   }

   @Override
   public CRRCORCHIOCRROCCCHRORCOORCCRCI CIICOCHROOOORCCICIOIOHIOCCROHR() {
      return this.OHHROHCHRIRHHCIOICHRHHOHOHOCCR;
   }

   @Override
   public void IICORCHRCRCHRIRHCRRORIIRORCHCC(Set<String> var1) {
      this.CRICROIRIHORRCCIHOIHIHHIOIRCCI = var1;
      if (OORRHORICROCHRCOHCHRCHOHORIHHI) {
         Genesis.LOGGER.info("Excluding " + this.CRICROIRIHORRCCIHOIHIHHIOIRCCI.size() + " classes from GenesisClassLoader");

         for (String var3 : this.CRICROIRIHORRCCIHOIHIHHIOIRCCI) {
            Genesis.LOGGER.info("  excluding " + var3);
         }
      }
   }

   @Override
   public boolean isExcluded(String var1) {
      return this.CRICROIRIHORRCCIHOIHIHHIOIRCCI.contains(var1.replace('/', '.'));
   }

   @Override
   public Optional<Class<?>> CIHOHRHCCIIHROIICOIICCHCHRHHOH(String var1, byte[] var2) {
      try {
         return Optional.of(this.defineClass(var1, var2, 0, var2.length));
      } catch (ClassFormatError var4) {
         return Optional.empty();
      }
   }

   public ConcurrentMap<String, byte[]> HICHCOROCCIHOCHOCHRRIIIHRICHIR() {
      return this.CRCOCHCCCHIRRHRHCCICCRRCIIHHIH;
   }

   CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR OCHHHRRCORHOOIICIROCOCIORICCOH(String var1, Supplier<HHCOIIRRIHCRORHHOIOOCHHHCHCCRH> var2) {
      String var3 = this.CRCCHCHIIIRIRHORICIORCROCCRIOC(var1);
      synchronized (this.getClassLoadingLock(var3)) {
         byte[] var5 = this.CRCOCHCCCHIRRHRHCCICCRRCIIHHIH.get(var3);
         if (var5 != null) {
            return new CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(new HHCOIIRRIHCRORHHOIOOCHHHCHCCRH(var3, var5), false);
         } else {
            HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var6 = (HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)var2.get();
            String var7 = this.CRCCHCHIIIRIRHORICIORCROCCRIOC(var6.className());
            if (!var7.equals(var3)) {
               throw new IllegalStateException("Cache transform renamed " + var3 + " to a different canonical key " + var7);
            } else {
               this.CRCOCHCCCHIRRHRHCCICCRRCIIHHIH.put(var7, var6.COCORRCCHHICIIHCHCIRHROIRRCIOC());
               return new CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var6, true);
            }
         }
      }
   }

   String CRCCHCHIIIRIRHORICIORCROCCRIOC(String var1) {
      if (this.OHHROHCHRIRHHCIOICHRHHOHOHOCCR != null) {
         var1 = this.OHHROHCHRIRHHCIOICHRHHOHOHOCCR.RCHRRRCHHRCHHIICHHCOHICCOIIOIH().CIHCHRROOHCRRROCIORHIHIOORCOIH(var1);
         var1 = this.OHHROHCHRIRHHCIOICHRHHOHOHOCCR.RCHRRRCHHRCHHIICHHCOHICCOIIOIH().OICRCIHOCOHOOIRORCHCIORHOHHOII(var1);
      }

      return var1.replace('/', '.');
   }

   public void RIHOICHRRHCCOIOCCHOCORCHIROHOC() {
      this.HOCRIHHHOIOIROICOOORCOICCROIRO = true;
   }

   @Override
   public void close() {
      try {
         super.close();
         this.OHHROHCHRIRHHCIOICHRHHOHOHOCCR.close();
      } catch (Throwable var2) {
         throw var2;
      }
   }

   @Override
   public void addURL(URL var1) {
      try {
         super.addURL(var1);
         com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            this, this.CIICOCHROOOORCCICIOIOHIOCCROHR(), var1
         );
      } catch (Throwable var3) {
         throw var3;
      }
   }

   static {
      registerAsParallelCapable();
   }

   static record RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
      private final HHCOIIRRIHCRORHHOIOOCHHHCHCCRH IOCIICRIRHRICRORROHCIHCIHCIROR;
      private final boolean RRCCHOIHICCIOHOCRIHRRRHCIHRIHC;

      RHCIRCIHHHIORORHORCHCOIHCRHRHR(HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var1, boolean var2) {
         this.IOCIICRIRHRICRORROHCIHCIHCIROR = var1;
         this.RRCCHOIHICCIOHOCRIHRRRHCIHRIHC = var2;
      }

      public HHCOIIRRIHCRORHHOIOOCHHHCHCCRH RCOIOHRHIHIHCOHIHCROCIRHHRCIOC() {
         return this.IOCIICRIRHRICRORROHCIHCIHCIROR;
      }

      public boolean OOICROICHCRRRRCHICIHCHRORCIIIO() {
         return this.RRCCHOIHICCIOHOCRIHRRRHCIHRIHC;
      }
   }
}
