package com.moonsworth.lunar.ichor;

import com.moonsworth.lunar.ichor.util.CIICOCHROOOORCCICIOIOHIOCCROHR;
import com.moonsworth.lunar.ichor.util.CIORRIHHOHCOOOHRIIRORCORIIOIRH;
import com.moonsworth.lunar.ichor.util.FatalIchorError;
import com.moonsworth.lunar.ichor.util.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI;
import com.moonsworth.lunar.ichor.util.IROORICIORORHHCIRCHOCRHIOOCHHR;
import com.moonsworth.lunar.ichor.util.OHOICORIHCIHIRCCHHCIRHIIICOOIH;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.Stream;
import javax.annotation.Nullable;
import lombok.Generated;
import org.cadixdev.lorenz.MappingSet;
import org.jetbrains.annotations.NotNull;
import org.objectweb.asm.tree.AnnotationNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.util.CheckClassAdapter;

public class CCCRIROROCORHRRIIOCIOHRCROIOHH implements AutoCloseable {
   private static final int OOCIIHRIHIHORHOIIORCRHCIRROIRR = 250;
   private static final boolean IIIRROOCHHRCIRCRRROOCHCIRHCHHH = Boolean.parseBoolean(System.getProperty("ichor.failOnMixinError", "true"));
   private static final String[] IHICHORIHIHIHRIIOIHOOIHHIHCCOO = Arrays.stream(System.getProperty("ichor.dumpClasses", "").split(";"))
      .map(var0 -> var0.replace('.', '/'))
      .toArray(String[]::new);
   private static final boolean HCRHRROHOIHIRRCHORIIIIICIHRCRH = Boolean.parseBoolean(System.getProperty("ichor.markClasses", "false"));
   private static final boolean IORROHIHICOIOIRRHHCHOORCICCOOC = Boolean.parseBoolean(System.getProperty("ichor.testWriteNodesToBytes", "false"));
   private final CRRCORCHIOCRROCCCHRORCOORCCRCI COROHORCIRCROCHIHCHCOHCRRCHICH;
   private final Map<OCHHHRRCORHOOIICIROCOCIORICCOH, List<CIHOHRHCCIIHROIICOIICCHCHRHHOH>> IIHICRRIOIIOOCIIRHOHORICRRHCHH;
   private final Map<CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI, com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI> HIHRORROHRCCOCHCCHRROOORHOIOCO;
   private final Map<CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR, WeakReference<com.moonsworth.lunar.ichor.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR>> RHRIICRCIRIOROIHOICOCCIOCCRRRR;
   private volatile com.moonsworth.lunar.ichor.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR ROROROCCIOHOROIRCIRHHHCIICOORC;
   final Set<OCHHHRRCORHOOIICIROCOCIORICCOH> HRIOCCHICHIOOICOOCCRCHORIIRCOH = Collections.newSetFromMap(new ConcurrentHashMap<>(5, 1.0F));
   final AtomicBoolean HRCRORHHHHCIHIOOORHIHCRCHCOHOO = new AtomicBoolean(false);
   private final List<com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.CCCRIROROCORHRRIIOCIOHRCROIOHH> CIHCOCHCROCIOCOOIORIRRCCCHHIRC;

   public CCCRIROROCORHRRIIOCIOHRCROIOHH(CRRCORCHIOCRROCCCHRORCOORCCRCI var1) {
      this.COROHORCIRCROCHIHCHCOHCRRCHICH = var1;
      this.IIHICRRIOIIOOCIIRHOHORICRRHCHH = new ConcurrentHashMap<>(this.COROHORCIRCROCHIHCHCOHCRRCHICH.HOIRIICOCCIIHIHHRHHORRICCHHRCH().size());
      this.HIHRORROHRCCOCHCCHRROOORHOIOCO = new ConcurrentHashMap<>();
      this.RHRIICRCIRIOROIHOICOCCIOCCRRRR = Collections.synchronizedMap(new CIICOCHROOOORCCICIOIOHIOCCROHR<>(250));

      for (OCHHHRRCORHOOIICIROCOCIORICCOH var3 : this.COROHORCIRCROCHIHCHCOHCRRCHICH.HOIRIICOCCIIHIHHRHHORRICCHHRCH()) {
         this.IIHICRRIOIIOOCIIRHOHORICRRHCHH.put(var3, new CopyOnWriteArrayList<>());
      }

      this.CIHCOCHCROCIOCOOIORIRRCCCHHIRC = new ArrayList<>();

      try {
         Path var9 = Paths.get("./.ichor/dump");
         if (Files.exists(var9)) {
            try (Stream var10 = Files.walk(var9)) {
               var10.forEach(var0 -> {
                  try {
                     Files.deleteIfExists(var0);
                  } catch (IOException var2) {
                  }
               });
            }
         }
      } catch (IOException var8) {
      }
   }

   public CIHOHRHCCIIHROIICOIICCHCHRHHOH RHCIRCIHHHIORORHORCHCOIHCRHRHR(com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1) {
      this.COROHORCIRCROCHIHCHCOHCRRCHICH.ORCCCRRRHRCCORCCCICOHCIHRORCHI().add(var1.getClass().getName());
      CIHOHRHCCIIHROIICOIICCHCHRHHOH var2 = new CIHOHRHCCIIHROIICOIICCHCHRHHOH(var1, this.COROHORCIRCROCHIHCHCOHCRRCHICH);

      for (OCHHHRRCORHOOIICIROCOCIORICCOH var6 : var1.stages()) {
         List var7 = this.IIHICRRIOIIOOCIIRHOHORICRRHCHH.get(var6);
         if (var7 != null) {
            var7.add(var2);
         }
      }

      return var2;
   }

   public void CCCRIROROCORHRRIIOCIOHRCROIOHH(ClassLoader var1) {
      if (!this.HRCRORHHHHCIHIOOORHIHCRCHCOHOO.get()) {
         this.RCOORCCHCORROOCRICIICHHOIOROOI(var1);
      }
   }

   private synchronized void RCOORCCHCORROOCRICIICHHOIOROOI(ClassLoader var1) {
      if (!this.HRCRORHHHHCIHIOOORHIHCRCHCOHOO.getAndSet(true)) {
         long var2 = System.currentTimeMillis();
         long var4 = System.currentTimeMillis();

         for (OCHHHRRCORHOOIICIROCOCIORICCOH var7 : this.COROHORCIRCROCHIHCHCOHCRRCHICH.HOIRIICOCCIIHIHHRHHORRICCHHRCH()) {
            if (var7.hasMixinRuntime()) {
               CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI var8 = new CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  var7, var1
               );
               com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI var9 = this.HIHRORROHRCCOCHCCHRROOORHOIOCO
                  .computeIfAbsent(var8, var3 -> new com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI(this, var7, var1));
               CRRCORCHIOCRROCCCHRORCOORCCRCI.RCIICIOICRRHCROIIHCIORHHOHORIH.info("Loading Mixin runtime for " + var7 + " parent classloader: %s", var1);
               var9.CIIIOHOIHRCRHRCOOCCIOCICHCCOCH();
            }
         }

         long var13 = System.currentTimeMillis() - var4;
         CRRCORCHIOCRROCCCHRORCOORCCRCI.RCIICIOICRRHCROIIHCIORHHOHORIH.info("Done loading Mixin runtimes in " + var13 + "ms");
         var4 = System.currentTimeMillis();

         for (OCHHHRRCORHOOIICIROCOCIORICCOH var18 : this.COROHORCIRCROCHIHCHCOHCRRCHICH.HOIRIICOCCIIHIHHRHHORRICCHHRCH()) {
            if (var18.hasMixinRuntime()) {
               CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI var20 = new CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  var18, var1
               );
               com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI var22 = this.HIHRORROHRCCOCHCCHRROOORHOIOCO.get(var20);
               CRRCORCHIOCRROCCCHRORCOORCCRCI.RCIICIOICRRHCROIIHCIORHHOHORIH.info("Setting up mixins for " + var18);
               if (var18.name().equals("MIXIN")) {
                  if (this.COROHORCIRCROCHIHCHCOHCRRCHICH.hasModule("fabric")) {
                     this.ORHHOHOHROCCHOOORCOCRHOHIOOCIR("triggerFabricFreeze");
                  }

                  if (this.COROHORCIRCROCHIHCHCOHCRRCHICH.hasModule("forge")) {
                     this.RRHCIRIICRRCORORRRHCROHRCHHCIO();
                  }
               }

               var22.ICHORORIROOCRRCCOORCIHHOROHIRI();
            }
         }

         var13 = System.currentTimeMillis() - var4;
         CRRCORCHIOCRROCCCHRORCOORCCRCI.RCIICIOICRRHCROIIHCIORHHOHORIH.info("Done registering Mixins in " + var13 + "ms");
         var4 = System.currentTimeMillis();

         for (OCHHHRRCORHOOIICIROCOCIORICCOH var19 : this.COROHORCIRCROCHIHCHCOHCRRCHICH.HOIRIICOCCIIHIHHRHHORRICCHHRCH()) {
            if (var19.hasMixinRuntime()) {
               CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI var21 = new CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  var19, var1
               );
               com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI var23 = this.HIHRORROHRCCOCHCCHRROOORHOIOCO.get(var21);
               CRRCORCHIOCRROCCCHRORCOORCCRCI.RCIICIOICRRHCROIIHCIORHHOHORIH.info("Going to default mixins stage for " + var19);
               var23.IOROHHIIHHOIOHCIORIORHRHHRHHCH().gotoDefaultPhase();
               this.HRIOCCHICHIOOICOOCCRCHORIIRCOH.add(var19);
               com.moonsworth.lunar.ichor.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR(var23);
            }
         }

         var13 = System.currentTimeMillis() - var4;
         CRRCORCHIOCRROCCCHRORCOORCCRCI.RCIICIOICRRHCROIIHCIORHHOHORIH.info("Mixin runtimes prepared in " + var13 + "ms");
         if (this.COROHORCIRCROCHIHCHCOHCRRCHICH.hasModule("fabric")) {
            this.ORHHOHOHROCCHOOORCOCRHOHIOOCIR("triggerFabricPreLaunch");
         }

         var4 = System.currentTimeMillis() - var2;
         CRRCORCHIOCRROCCCHRORCOORCCRCI.RCIICIOICRRHCROIIHCIORHHOHORIH.info("Initialized Mixin in " + var4 + "ms");
      }
   }

   private void ORHHOHOHROCCHOOORCOCRHOHIOOCIR(String var1) {
      try {
         Class var2 = Class.forName("net.fabricmc.loader.impl.FabricLoaderImpl");
         Object var3 = var2.getDeclaredField("INSTANCE").get(null);
         var3.getClass().getDeclaredMethod(var1).invoke(var3);
      } catch (Throwable var4) {
         throw var4;
      }
   }

   private void RRHCIRIICRRCORORRRHCROHRCHHCIO() {
      try {
         Class var1 = Class.forName("com.moonsworth.lunar.forge.runtime.RuntimeForgeIchorModule");
         var1.getDeclaredMethod("initFMLTweaker", ClassLoader.class).invoke(null, this.COROHORCIRCROCHIHCHCOHCRRCHICH.RCCRRRROCHIOIOHCORIORCHCHOIHHR());
      } catch (Throwable var2) {
         throw var2;
      }
   }

   @Override
   public void close() {
      for (com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI var2 : this.HIHRORROHRCCOCHCCHRROOORHOIOCO.values()) {
         var2.close();
      }

      for (List var6 : this.IIHICRRIOIIOOCIIRHOHORICRRHCHH.values()) {
         for (CIHOHRHCCIIHROIICOIICCHCHRHHOH var4 : var6) {
            var4.close();
         }

         var6.clear();
      }

      this.IIHICRRIOIIOOCIIRHOHORICRRHCHH.clear();
      this.HIHRORROHRCCOCHCCHRROOORHOIOCO.clear();
      this.RHRIICRCIRIOROIHOICOCCIOCCRRRR.clear();
      this.CIHCOCHCROCIOCOOIORIRRCCCHHIRC.clear();
   }

   public com.moonsworth.lunar.ichor.util.CIHOHRHCCIIHROIICOIICCHCHRHHOH RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      OCHHHRRCORHOOIICIROCOCIORICCOH[] var1,
      ClassLoader var2,
      boolean var3,
      String var4,
      @Nullable com.moonsworth.lunar.ichor.util.CIHOHRHCCIIHROIICOIICCHCHRHHOH var5
   ) {
      try {
         String var6 = var4;

         for (int var7 = var1.length - 1; var7 >= 0; var7--) {
            var6 = this.ORHIICHHOORORCHROCCICIIICCRHHI(var1[var7], var6);
         }

         String var21 = var6;

         for (OCHHHRRCORHOOIICIROCOCIORICCOH var11 : var1) {
            var21 = this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var11, var21);
            var5 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var11, var2, var3, var21, var5, null);
            if (var5 != null) {
               byte[] var12 = null;
               if (IORROHIHICOIOIRRHHCHOORCICCOOC) {
                  try {
                     if (var5.CRIOCCHCRCRHICRHCIRRRHRRICOROR()) {
                        var12 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var11, var2, var5.getClassNode(), false);
                        com.moonsworth.lunar.ichor.util.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                           var5.getClassNode(), com.moonsworth.lunar.ichor.util.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIORRIHHOHCOOOHRIIRORCORIIOIRH(var12, 0)
                        );
                     }
                  } catch (Throwable var18) {
                     throw new FatalIchorError("Failed to write " + var4 + " to bytes at " + var11, var18);
                  }
               }

               String var13 = var21.replace('.', '/').replace('$', '_');
               if (OCHCOHIRRCOIOOOIHOHOOCRHRHOHIH(var13)) {
                  try {
                     if (var12 == null) {
                        if (var5.CRIOCCHCRCRHICRHCIRRRHRRICOROR()) {
                           var12 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var11, var2, var5.getClassNode(), false);
                        } else {
                           var12 = var5.getClassBytes();
                        }
                     }

                     String var14 = this.COROHORCIRCROCHIHCHCOHCRRCHICH.HOIRIICOCCIIHIHHRHHORRICCHHRCH().indexOf(var11) + "_" + var11.name();
                     String var15 = var13.substring(0, var13.lastIndexOf(47));
                     String var16 = var13.substring(var13.lastIndexOf(47) + 1);
                     Path var17 = Paths.get(".ichor/dump/" + var15 + "/" + var14 + "/" + var16 + ".class");
                     Files.createDirectories(var17.getParent());
                     Files.write(var17, var12);
                  } catch (Throwable var19) {
                     new IllegalStateException("Failed to write bytes for " + var21 + " at " + var11, var19).printStackTrace();
                  }
               }
            }
         }

         return var5;
      } catch (Throwable var20) {
         throw var20;
      }
   }

   private com.moonsworth.lunar.ichor.util.CIHOHRHCCIIHROIICOIICCHCHRHHOH RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      OCHHHRRCORHOOIICIROCOCIORICCOH var1,
      ClassLoader var2,
      boolean var3,
      String var4,
      @Nullable com.moonsworth.lunar.ichor.util.CIHOHRHCCIIHROIICOIICCHCHRHHOH var5,
      @Nullable IROORICIORORHHCIRCHOCRHIOOCHHR var6
   ) {
      com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI var7 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var2);
      if (var5 != null) {
         RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var5);
         CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI var8;
         if (!var1.shouldUseClassBytes()) {
            if (!var5.CRIOCCHCRCRHICRHCIRRRHRRICOROR()) {
               var5.RRCRCCCOHORHHIIOHCIRCHORIIHOCI(0);
            }

            var8 = new CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI(var1, var5.getClassNode().name, var5, var7);
         } else {
            var8 = new CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI(var1, var5.getClassName(), var5, var7);
         }

         List var9 = this.IIHICRRIOIIOOCIIRHOHORICRRHCHH.get(var1);
         if (var9 != null) {
            for (CIHOHRHCCIIHROIICOIICCHCHRHHOH var11 : var9) {
               var11.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var8);
            }
         }

         if (var6 != null) {
            var6.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.COROHORCIRCROCHIHCHCOHCRRCHICH, var1, var5);
         }
      }

      try {
         if (this.HRIOCCHICHIOOICOOCCRCHORIIRCOH.contains(var1)
            && var1.hasMixinRuntime()
            && (
               var3
                  || !var1.shouldUseParentAsMixinRuntime()
                     && var5 != null
                     && var5.CRIOCCHCRCRHICRHCIRRRHRRICOROR()
                     && com.moonsworth.lunar.ichor.util.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRHHIICHIHHRROHRRHCORCOHRCHCIO(var5.getClassNode())
            )
            && var7.IOROHHIIHHOIOHCIORIORHRHHRHHCH() != null) {
            if (var5 == null) {
               ClassNode var14 = var7.IOROHHIIHHOIOHCIORIORHRHHRHHCH().transformClassNode(this.COROHORCIRCROCHIHCHCOHCRRCHICH, var4, var4, null);
               if (var14 != null) {
                  var5 = new com.moonsworth.lunar.ichor.util.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var14);
               }
            } else {
               var5.HORHHICRICRIRORRRICCCOOHOHHIHI(
                  var7.IOROHHIIHHOIOHCIORIORHRHHRHHCH().transformClassNode(this.COROHORCIRCROCHIHCHCOHCRRCHICH, var4, var4, var5.getClassNode())
               );
            }
         }
      } catch (Throwable var12) {
         Object var13 = var12;
         if (var12 instanceof FatalIchorError
            || IIIRROOCHHRCIRCRRROOCHCIRHCHHH && var12 instanceof com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR) {
            throw new FatalIchorError("Failed to apply " + var1 + " to " + var4, var12);
         }

         boolean var15 = var12 instanceof IllegalArgumentException && var12.getMessage().contains("JSR/RET are not supported with computeFrames option");
         if (!var15) {
            CRRCORCHIOCRROCCCHRORCOORCCRCI.RCIICIOICRRHCROIIHCIORHHOHORIH
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ERROR,
                  " Failed to apply " + var1 + " to " + var4 + ": " + var12.getClass().getName() + " " + var12.getMessage()
               );
            if (var12 instanceof ClassCircularityError var16) {
               var13 = new RuntimeException(
                  "IchorInjector#transform: On stage " + var1 + " using " + var2.getName() + " trying to transform " + var4 + " we exploded???", var16
               );
            }

            var7.CIICOCHROOOORCCICIOIOHIOCCROHR().OCIIICIRHCOIRCCRRHRHIRCOIRCICR().HHCOIIRRIHCRORHHOIOOCHHHCHCCRH((Throwable)var13);
         }
      }

      return var5;
   }

   private static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(OCHHHRRCORHOOIICIROCOCIORICCOH var0, com.moonsworth.lunar.ichor.util.CIHOHRHCCIIHROIICOIICCHCHRHHOH var1) {
      if (HCRHRROHOIHIRRCHORIIIIICIHRCRH && var1.CRIOCCHCRCRHICRHCIRRRHRRICOROR()) {
         ClassNode var2 = var1.getClassNode();
         AnnotationNode var3 = com.moonsworth.lunar.ichor.util.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            OHOICORIHCIHIRCCHHCIRHIIICOOIH.class, Map.of("stage", var0.name(), "time", System.currentTimeMillis())
         );
         Object var4 = var2.visibleAnnotations;
         if (var4 == null) {
            var4 = new ArrayList();
         }

         var4.add(var3);
         var2.visibleAnnotations = (List<AnnotationNode>)var4;
      }
   }

   @NotNull
   private com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI RHCIRCIHHHIORORHORCHCOIHCRHRHR(OCHHHRRCORHOOIICIROCOCIORICCOH var1, ClassLoader var2) {
      com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI var3 = this.HIHRORROHRCCOCHCCHRROOORHOIOCO
         .computeIfAbsent(
            new CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1, var2),
            var3x -> new com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI(this, var1, var2)
         );
      if (var1.hasMixinRuntime() && !this.HRIOCCHICHIOOICOOCCRCHORIIRCOH.contains(var1)) {
         this.CCCRIROROCORHRRIIOCIOHRCROIOHH(var2);
      }

      return var3;
   }

   public byte[] RHCIRCIHHHIORORHORCHCOIHCRHRHR(OCHHHRRCORHOOIICIROCOCIORICCOH var1, ClassLoader var2, @Nullable ClassNode var3, boolean var4) {
      if (var3 == null) {
         return null;
      } else {
         com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI var5 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var2);
         return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var5, var3, var4);
      }
   }

   public byte[] RHCIRCIHHHIORORHORCHCOIHCRHRHR(com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI var1, @Nullable ClassNode var2, boolean var3) {
      if (var2 == null) {
         return null;
      } else {
         int var5 = var3 ? 2 : 0;
         com.moonsworth.lunar.ichor.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI var6 = new com.moonsworth.lunar.ichor.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI(
            var5, this, var1
         );

         try {
            try {
               var2.accept(var6);
            } catch (IllegalArgumentException var11) {
               if (!var11.getMessage().contains("JSR/RET")) {
                  throw var11;
               }

               var6 = new com.moonsworth.lunar.ichor.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI(var5, this, var1);
               var2.accept(new CIORRIHHOHCOOOHRIIRORCORIIOIRH(589824, var6));
            }
         } catch (Exception var12) {
            FatalIchorError var8 = new FatalIchorError("Failed to write class " + var2.name + " with COMPUTE_FRAMES", var12);

            try {
               var2.accept(new CheckClassAdapter(null, true));
            } catch (Throwable var10) {
               var8.addSuppressed(var10);
            }

            throw var8;
         }

         return var6.toByteArray();
      }
   }

   public com.moonsworth.lunar.ichor.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      OCHHHRRCORHOOIICIROCOCIORICCOH var1, ClassLoader var2, com.moonsworth.lunar.ichor.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3
   ) {
      String var4 = var3.RRRIHRCOCIRIICOHHOIOROIRHOCRCO();
      WeakReference var5 = this.RHRIICRCIRIOROIHOICOCCIOCCRRRR.get(new CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var4));
      if (var5 != null) {
         com.moonsworth.lunar.ichor.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var6 = (com.moonsworth.lunar.ichor.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var5.get();
         if (var6 != null) {
            return var6;
         }
      }

      com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI var10 = this.HIHRORROHRCCOCHCCHRROOORHOIOCO
         .computeIfAbsent(
            new CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1, var2),
            var3x -> new com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI(this, var1, var2)
         );
      List var7 = this.IIHICRRIOIIOOCIIRHOHORICRRHCHH.get(var1);
      if (var7 != null) {
         for (CIHOHRHCCIIHROIICOIICCHCHRHHOH var9 : var7) {
            var9.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3, var10);
         }
      }

      if (var3.HHRHHOOOCHHHCICCHHOHHRCRCHCHCR() != null) {
         this.RHRIICRCIRIOROIHOICOCCIOCCRRRR.put(new CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var4), new WeakReference<>(var3));
      }

      return var3;
   }

   public String OROIHROHIRIOOOCCICOOOICHRCOCHI(OCHHHRRCORHOOIICIROCOCIORICCOH var1, String var2) {
      if (var2 == null) {
         return null;
      } else {
         var2 = var2.replace('.', '/');
         List var3 = this.IIHICRRIOIIOOCIIRHOHORICRRHCHH.get(var1);
         if (var3 != null) {
            for (CIHOHRHCCIIHROIICOIICCHCHRHHOH var5 : var3) {
               for (com.moonsworth.lunar.ichor.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI var7 : var5.IOCCIORHIHICRORCOHHHRCHIOROCCR()) {
                  var2 = var7.remap(var2);
               }
            }
         }

         var2 = var2.replace('/', '.');
         return var2.intern();
      }
   }

   public String ORHIICHHOORORCHROCCICIIICCRHHI(OCHHHRRCORHOOIICIROCOCIORICCOH var1, String var2) {
      if (var2 == null) {
         return null;
      } else {
         var2 = var2.replace('.', '/');
         List var3 = this.IIHICRRIOIIOOCIIRHOHORICRRHCHH.get(var1);
         if (var3 != null) {
            ArrayList var4 = new ArrayList(var3);
            Collections.reverse(var4);

            for (CIHOHRHCCIIHROIICOIICCHCHRHHOH var6 : var4) {
               ArrayList var7 = new ArrayList<>(var6.IOCCIORHIHICRORCOHHHRCHIOROCCR());
               Collections.reverse(var7);

               for (com.moonsworth.lunar.ichor.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI var9 : var7) {
                  var2 = var9.unmap(var2);
               }
            }
         }

         var2 = var2.replace('/', '.');
         return var2.intern();
      }
   }

   public Set<String> CIHOHRHCCIIHROIICOIICCHCHRHHOH(OCHHHRRCORHOOIICIROCOCIORICCOH var1, String var2) {
      HashSet var3 = new HashSet();
      var3.add(var2);
      ArrayList var4 = new ArrayList<>(this.COROHORCIRCROCHIHCHCOHCRRCHICH.HOIRIICOCCIIHIHHRHHORRICCHHRCH());
      Collections.reverse(var4);

      for (OCHHHRRCORHOOIICIROCOCIORICCOH var6 : var4) {
         HashSet var7 = new HashSet();

         for (String var9 : var3) {
            var7.add(this.ORHIICHHOORORCHROCCICIIICCRHHI(var6, var9));
         }

         var3.addAll(var7);
      }

      return var3;
   }

   public String CIHCHRROOHCRRROCIORHIHIOORCOIH(String var1) {
      ArrayList var2 = new ArrayList<>(this.COROHORCIRCROCHIHCHCOHCRRCHICH.HOIRIICOCCIIHIHHRHHORRICCHHRCH());
      Collections.reverse(var2);

      for (OCHHHRRCORHOOIICIROCOCIORICCOH var4 : var2) {
         var1 = this.ORHIICHHOORORCHROCCICIIICCRHHI(var4, var1);
      }

      return var1;
   }

   public String CCCRIROROCORHRRIIOCIOHRCROIOHH(OCHHHRRCORHOOIICIROCOCIORICCOH var1, String var2) {
      for (OCHHHRRCORHOOIICIROCOCIORICCOH var5 : new ArrayList<>(this.COROHORCIRCROCHIHCHCOHCRRCHICH.HOIRIICOCCIIHIHHRHHORRICCHHRCH())) {
         var2 = this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var5, var2);
         if (var5 == var1) {
            break;
         }
      }

      return var2;
   }

   public String OICRCIHOCOHOOIRORCHCIORHOHHOII(String var1) {
      for (OCHHHRRCORHOOIICIROCOCIORICCOH var4 : new ArrayList<>(this.COROHORCIRCROCHIHCHCOHCRRCHICH.HOIRIICOCCIIHIHHRHHORRICCHHRCH())) {
         var1 = this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var4, var1);
      }

      return var1;
   }

   public List<MappingSet> RHCIRCIHHHIORORHORCHCOIHCRHRHR(OCHHHRRCORHOOIICIROCOCIORICCOH var1) {
      List var2 = this.IIHICRRIOIIOOCIIRHOHORICRRHCHH.get(var1);
      if (var2 == null) {
         return List.of();
      } else {
         ArrayList var3 = new ArrayList();

         for (CIHOHRHCCIIHROIICOIICCHCHRHHOH var5 : var2) {
            var3.addAll(var5.CROOHCCRIHOHORIOHCHIORHCOIIHRI());
         }

         return var3;
      }
   }

   public static boolean OCHCOHIRRCOIOOOIHOHOOCRHRHOHIH(String var0) {
      for (String var4 : IHICHORIHIHIHRIIOIHOOIHHIHCCOO) {
         if (!var4.isBlank() && var0.startsWith(var4)) {
            return true;
         }
      }

      return false;
   }

   public Collection<com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI> IORHIRHCIHOCRIOCICCOIIHIHCHOCO() {
      return this.HIHRORROHRCCOCHCCHRROOORHOIOCO.values();
   }

   public String getCommonSuperClass(String var1, String var2) {
      com.moonsworth.lunar.ichor.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 = this.ROROROCCIOHOROIRCIRHHHCIICOORC;
      if (var3 == null) {
         List var4 = this.COROHORCIRCROCHIHCHCOHCRRCHICH.HOIRIICOCCIIHIHHRHHORRICCHHRCH();
         com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI var5 = this.HIHRORROHRCCOCHCCHRROOORHOIOCO
            .values()
            .stream()
            .max(Comparator.comparingInt(var1x -> var4.indexOf(var1x.OCHIRIOROIORCIIRICCICORCRRRORR())))
            .orElseThrow(() -> new IllegalStateException("No IchorClassLoader has been created yet"));
         var3 = new com.moonsworth.lunar.ichor.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this, var5);
         this.ROROROCCIOHOROIRCIRHHHCIICOORC = var3;
      }

      return com.moonsworth.lunar.ichor.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3, var1, var2);
   }

   @Generated
   public CRRCORCHIOCRROCCCHRORCOORCCRCI CIICOCHROOOORCCICIOIOHIOCCROHR() {
      return this.COROHORCIRCROCHIHCHCOHCRRCHICH;
   }

   @Generated
   public Map<OCHHHRRCORHOOIICIROCOCIORICCOH, List<CIHOHRHCCIIHROIICOIICCHCHRHHOH>> IOROORHROHRCHHIOORHRRRIRIHIHRH() {
      return this.IIHICRRIOIIOOCIIRHOHORICRRHCHH;
   }

   @Generated
   public List<com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.CCCRIROROCORHRRIIOCIOHRCROIOHH> HIIIOOIHRICHOCIIIOHIHRORICHHHC() {
      return this.CIHCOCHCROCIOCOOIORIRRCCCHHIRC;
   }

   public static record ORHIICHHOORORCHROCCICIIICCRHHI() {
      private final OCHHHRRCORHOOIICIROCOCIORICCOH IIORCIRRCRHHHHRRORIHIOHIRCROIH;
      private final String ICOORIHOICCRCRHOOHHCOHHCHCROHI;
      private final com.moonsworth.lunar.ichor.util.CIHOHRHCCIIHROIICOIICCHCHRHHOH OHRHRHRIRCCCRHOICCOCCIRHOCORCH;
      private final com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI IRRCHRIROHIHORIHOOCIHIOIOCIROH;

      public ORHIICHHOORORCHROCCICIIICCRHHI(
         OCHHHRRCORHOOIICIROCOCIORICCOH var1,
         String var2,
         com.moonsworth.lunar.ichor.util.CIHOHRHCCIIHROIICOIICCHCHRHHOH var3,
         com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI var4
      ) {
         this.IIORCIRRCRHHHHRRORIHIOHIRCROIH = var1;
         this.ICOORIHOICCRCRHOOHHCOHHCHCROHI = var2;
         this.OHRHRHRIRCCCRHOICCOCCIRHOCORCH = var3;
         this.IRRCHRIROHIHORIHOOCIHIOIOCIROH = var4;
      }

      public byte[] CHRCHOIOIOIHHCCHHRIOOIORHOHIHO(Class<?> var1) {
         if (this.OHRHRHRIRCCCRHOICCOCCIRHOCORCH.CRIOCCHCRCRHICRHCIRRRHRRICOROR()) {
            throw new IllegalStateException(
               "Trying to get class bytes at a not-early stage: " + this.IIORCIRRCRHHHHRRORIHIOHIRCROIH + " -> " + var1.getSimpleName()
            );
         } else {
            return this.OHRHRHRIRCCCRHOICCOCCIRHOCORCH.getClassBytes();
         }
      }

      public void HOCRCRHOOOHCHHHCCROIOOCRHHOCCR(byte[] var1) {
         if (this.OHRHRHRIRCCCRHOICCOCCIRHOCORCH.CRIOCCHCRCRHICRHCIRRRHRRICOROR()) {
            throw new IllegalStateException("Trying to set class name at a not-early stage: " + this.IIORCIRRCRHHHHRRORIHIOHIRCROIH);
         } else {
            this.OHRHRHRIRCCCRHOICCOCCIRHOCORCH.CCCRIROROCORHRRIIOCIOHRCROIOHH(var1, this.OHRHRHRIRCCCRHOICCOCCIRHOCORCH.getClassName());
         }
      }

      public ClassNode ICRHIHOHHOHHCOCHOICIOCCRIICIOO(Class<?> var1) {
         if (this.OHRHRHRIRCCCRHOICCOCCIRHOCORCH.CRIOCCHCRCRHICRHCIRRRHRRICOROR()) {
            return this.OHRHRHRIRCCCRHOICCOCCIRHOCORCH.getClassNode();
         } else {
            throw new IllegalStateException("Trying to get ClassNode at an early stage: " + this.IIORCIRRCRHHHHRRORIHIOHIRCROIH + " -> " + var1.getSimpleName());
         }
      }

      public OCHHHRRCORHOOIICIROCOCIORICCOH CHOIRRCHICIHRCHHRHRICHCIIRCIRI() {
         return this.IIORCIRRCRHHHHRRORIHIOHIRCROIH;
      }

      public String className() {
         return this.ICOORIHOICCRCRHOOHHCOHHCHCROHI;
      }

      public com.moonsworth.lunar.ichor.util.CIHOHRHCCIIHROIICOIICCHCHRHHOH CRIHRCIRRIOCIHCHHRHIRCIOHHICOH() {
         return this.OHRHRHRIRCCCRHOICCOCCIRHOCORCH;
      }

      public com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI IOIICHOHORHOHCOROOCHCHORHIRIRI() {
         return this.IRRCHRIROHIHORIHOOCIHIOIOCIROH;
      }
   }

   private static record OROIHROHIRIOOOCCICOOOICHRCOCHI() {
      private final OCHHHRRCORHOOIICIROCOCIORICCOH IIRHIRHCIHCHRIHOOIIHRIROCROOOO;
      private final ClassLoader parent;

      private OROIHROHIRIOOOCCICOOOICHRCOCHI(OCHHHRRCORHOOIICIROCOCIORICCOH var1, ClassLoader var2) {
         this.IIRHIRHCIHCHRIHOOIIHRIROCROOOO = var1;
         this.parent = var2;
      }

      public OCHHHRRCORHOOIICIROCOCIORICCOH IOOIOHRHHHRIHRORHCHRRIORIOCCCO() {
         return this.IIRHIRHCIHCHRIHOOIIHRIROCROOOO;
      }

      public ClassLoader ROCRICHOHCRRIROOICRROIRHCIIHOH() {
         return this.parent;
      }
   }

   private static record RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
      private final OCHHHRRCORHOOIICIROCOCIORICCOH OICIIIIOHOCCIHHIRICRCOOROOCRRI;
      private final String HCRRHRCOCCROHOHOOIIIIIIORRCOIH;

      private RHCIRCIHHHIORORHORCHCOIHCRHRHR(OCHHHRRCORHOOIICIROCOCIORICCOH var1, String var2) {
         this.OICIIIIOHOCCIHHIRICRCOOROOCRRI = var1;
         this.HCRRHRCOCCROHOHOOIIIIIIORRCOIH = var2;
      }

      public OCHHHRRCORHOOIICIROCOCIORICCOH IOOIOHRHHHRIHRORHCHRRIORIOCCCO() {
         return this.OICIIIIOHOCCIHHIRICRCOOROOCRRI;
      }

      public String className() {
         return this.HCRRHRCOCCROHOHOOIIIIIIORRCOIH;
      }
   }
}
