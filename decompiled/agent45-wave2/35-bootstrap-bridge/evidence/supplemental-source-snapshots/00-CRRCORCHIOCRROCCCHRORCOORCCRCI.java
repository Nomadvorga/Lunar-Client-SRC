package com.moonsworth.lunar.ichor;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIHORHCOOHICHOIOORCRCIRRRRHIOI;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HROIIHRHICIICIRIRIOIICHRIOHCOO;
import com.moonsworth.lunar.genesis.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OOCCHCHCHICHHCOORHRCOIRIOIORHR;
import com.moonsworth.lunar.ichor.util.FatalIchorError;
import com.moonsworth.lunar.ichor.util.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH;
import com.moonsworth.lunar.ichor.util.IHCOHCICCORIIRCIRIORIICICHOIRC;
import com.moonsworth.lunar.ichor.util.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR;
import com.moonsworth.lunar.ichor.util.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI;
import com.moonsworth.lunar.ichor.util.IROORICIORORHHCIRCHOCRHIOOCHHR;
import com.moonsworth.lunar.ichor.util.OOIOHIROHHHOCIRHHIIIRROOOCHOCR;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.ServiceLoader;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javax.annotation.Nullable;
import lombok.Generated;
import org.cadixdev.bombe.provider.ClassProvider;
import org.cadixdev.lorenz.MappingSet;
import org.cadixdev.lorenz.io.MappingsReader;

public class CRRCORCHIOCRROCCCHRORCOORCCRCI implements AutoCloseable {
   public static final boolean HRHHIOHICCHOHHORROOCIRHIHIHOOC = Boolean.parseBoolean(System.getProperty("ichor.debugPipelineTimings", "false"));
   public static final String OIHHOHHIIOOHCHRCHCOIRRIHIHOHHR = "absolute::";
   public static final IRHHIIIRICCRCHHCHHIRHIIOOOIRRI RCIICIOICRRHCROIIHCIORHHOHORIH = new IRHHIIIRICCRCHHCHHIRHIIOOOIRRI("IchorPipeline");
   private final ClassLoader RHHHIHCIOIHCHHOCCHRICICHROCRIO;
   @Nullable
   private ClassLoader CRCOOIHCCRCORRICOHHCOIIRCHCRCR;
   private final CCCRIROROCORHRRIIOCIOHRCROIOHH HHICIHRHCCRHICCICCCHHICHCCRRHI;
   private final Map<String, RHHIHCHCOHORHOCHRHCIIHRCIRIOOR> ICHCIHIRORIHHOROHCCRCIROCOCCHR;
   private final Map<Object, CIHOHRHCCIIHROIICOIICCHCHRHHOH> OHROORIOHRCHHHCRCOIICIIIROICOO;
   private final List<OCHHHRRCORHOOIICIROCOCIORICCOH> CHCIOOOOOCIRIIHRCCIOIHHHOIHCCH;
   private final ORHIICHHOORORCHROCCICIIICCRHHI IOROIOIOCIOIOICCIIRIHHOCIHICRO;
   private final OOCCHCHCHICHHCOORHRCOIRIOIORHR<String, String, String> CRROCHOOCOIRCOIHOCCHOHIRIIIIRR;
   private final OOCCHCHCHICHHCOORHRCOIRIOIORHR<String, String, String> RRHIIROHROIIOOIOORICIHHROHHIRO;
   private final List<RCOORCCHCORROOCRICIICHHOIOROOI> IHRHHCOIRCCRHCICHIRHCHHRCCIIHH;
   private final Set<String> RHHICHRCIHOCICRCIHROIRICIIIHHC;
   private final IHCOHCICCORIIRCIRIORIICICHOIRC COCOCRIRRRCCRHOHOIIOIOOOOROCRH;
   @Nullable
   private Path COHHOHCHRIOOHRCCHHHCICCHOIHROR;
   private final CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR OCHCRHCRCRCCOCOCOIRHCHRRHHHIIR = new CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR();

   public CRRCORCHIOCRROCCCHRORCOORCCRCI(List<OCHHHRRCORHOOIICIROCOCIORICCOH> var1, ORHIICHHOORORCHROCCICIIICCRHHI var2, ClassLoader var3) {
      if (HRHHIOHICCHOHHORROOCIRHIHIHOOC) {
         RCIICIOICRRHCROIIHCIORHHOHORIH.info("Creating pipeline for " + var1);
      }

      this.CHCIOOOOOCIRIIHRCCIOIHHHOIHCCH = var1;
      if (var1.isEmpty()) {
         throw new IllegalArgumentException("Must provide at least one InjectStage");
      } else {
         this.ICHCIHIRORIHHOROHCCRCIROCOCCHR = new ConcurrentHashMap<>();
         this.OHROORIOHRCHHHCRCOIICIIIROICOO = new ConcurrentHashMap<>();
         this.IOROIOIOCIOIOICCIIRIHHOCIHICRO = var2;
         this.CRROCHOOCOIRCOIHOCCHOHIRIIIIRR = HIHORHCOOHICHOIOORCRCIRRRRHIOI.CICIOCROIOCOOCOHHOICIRHROHOOCC();
         this.RRHIIROHROIIOOIOORICIHHROHHIRO = HROIIHRHICIICIRIRIOIICHRIOHCOO.OCICOIRCOOHRHOCOHORHRHOIHOCCHO();
         this.HHICIHRHCCRHICCICCCHHICHCCRRHI = new CCCRIROROCORHRRIIOCIOHRCROIOHH(this);
         this.RHHICHRCIHOCICRCIHROIRICIIIHHC = new HashSet<>();
         this.IHRHHCOIRCCRHCICHIRHCHHRCCIIHH = new ArrayList<>();
         this.COCOCRIRRRCCRHOHOIIOIOOOOROCRH = new IHCOHCICCORIIRCIRIORIICICHOIRC();
         long var4 = System.currentTimeMillis();
         this.RHHHIHCIOIHCHHOCCHRICICHROCRIO = var3;
         if (HRHHIOHICCHOHHORROOCIRHIHIHOOC) {
            RCIICIOICRRHCROIIHCIORHHOHORIH.info("attempting to load IchorModules using " + var3);
         }

         Iterator var6 = ServiceLoader.load(RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.class, var3).iterator();
         ArrayList var7 = new ArrayList();
         var6.forEachRemaining(var7::add);
         Collections.sort(var7);
         var7.forEach(var1x -> {
            if (HRHHIOHICCHOHHORROOCIRHIHIHOOC) {
               RCIICIOICRRHCROIIHCIORHHOHORIH.info("found IchorModule " + var1x.getClass().getName());
            }

            this.RHHICHRCIHOCICRCIHROIRICIIIHHC.add(var1x.getClass().getName());
            this.ICHCIHIRORIHHOROHCCRCIROCOCCHR.put(var1x.getId(), var1x);

            for (RCOORCCHCORROOCRICIICHHOIOROOI var3x : var1x.init(this)) {
               this.RHHICHRCIHOCICRCIHROIRICIIIHHC.add(var3x.getClass().getName());
               this.IHRHHCOIRCCRHCICHIRHCHHRCCIIHH.add(var3x);
            }

            Map var4x = var1x.getRequiredFiles(this);
            if (var4x != null) {
               this.CRROCHOOCOIRCOIHOCCHOHIRIIIIRR.row(var1x.getId()).putAll(var4x);
            }
         });
         if (HRHHIOHICCHOHHORROOCIRHIHIHOOC && this.ICHCIHIRORIHHOROHCCRCIROCOCCHR.isEmpty()) {
            RCIICIOICRRHCROIIHCIORHHOHORIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ERROR,
               "Couldn't find any IchorModules on the classpath! This is likely a fatal error."
            );
         }

         this.IHRHHCOIRCCRHCICHIRHCHHRCCIIHH.forEach(var1x -> var1x.loadIchor(this.HHICIHRHCCRHICCICCCHHICHCCRRHI));
         this.CCIHCCHHHOOIRHOCOCIOHRRHCCOICC();
         if (HRHHIOHICCHOHHORROOCIRHIHIHOOC) {
            long var8 = System.currentTimeMillis() - var4;
            RCIICIOICRRHCROIIHCIORHHOHORIH.info(
               "Found " + this.CRROCHOOCOIRCOIHOCCHOHIRIIIIRR.size() + " external files and " + this.IHRHHCOIRCCRHCICHIRHCHHRCCIIHH.size() + " IchorLoaders."
            );
            RCIICIOICRRHCROIIHCIORHHOHORIH.info("Done creating IchorPipeline in " + var8 + "ms.");
         }
      }
   }

   public void ORHIICHHOORORCHROCCICIIICCRHHI(RCOORCCHCORROOCRICIICHHOIOROOI var1) {
      this.RHHICHRCIHOCICRCIHROIRICIIIHHC.add(var1.getClass().getName());
      this.IHRHHCOIRCCRHCICHIRHCHHRCCIIHH.add(var1);
      var1.loadIchor(this.HHICIHRHCCRHICCICCCHHICHCCRRHI);
   }

   private void CCIHCCHHHOOIRHOCOCIOHRRHCCOICC() {
      for (RCOORCCHCORROOCRICIICHHOIOROOI var2 : this.IHRHHCOIRCCRHCICHIRHCHHRCCIIHH) {
         if (var2 instanceof com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI) {
            com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var3 = (com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var2;

            for (JsonObject var6 : var3.CIHOHRHCCIIHROIICOIICCHCHRHHOH(this.HHICIHRHCCRHICCICCCHHICHCCRRHI)) {
               try {
                  JsonElement var7 = var6.get("mappings");
                  if (var7 != null) {
                     JsonObject var8 = var7.getAsJsonObject();

                     for (String var10 : var8.keySet()) {
                        JsonElement var11 = var8.get(var10);
                        if (var11 != null) {
                           JsonObject var12 = var11.getAsJsonObject();

                           for (String var14 : var12.keySet()) {
                              String var15 = var12.get(var14).getAsString();
                              this.RRHIIROHROIIOOIOORICIHHROHHIRO.put(var10, var14, var15);
                           }
                        }
                     }
                  }
               } catch (Exception var16) {
                  RCIICIOICRRHCROIIHCIORHHOHORIH.warn("Failed reading refmap json from %s: %s %s", var3.getId(), var16.getClass().getName(), var16.getMessage());
               }
            }
         }
      }
   }

   public HHCOIIRRIHCRORHHOIOOCHHHCHCCRH RHCIRCIHHHIORORHORCHCOIHCRHRHR(String var1, @Nullable byte[] var2, ClassLoader var3) {
      try {
         return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var2, var3, null, null);
      } catch (Throwable var5) {
         throw var5;
      }
   }

   public HHCOIIRRIHCRORHHOIOOCHHHCHCCRH RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      String var1, @Nullable byte[] var2, ClassLoader var3, @Nullable OCHHHRRCORHOOIICIROCOCIORICCOH var4, @Nullable OCHHHRRCORHOOIICIROCOCIORICCOH var5
   ) {
      try {
         if (var1.endsWith("module-info")) {
            return new HHCOIIRRIHCRORHHOIOOCHHHCHCCRH(var1, var2);
         } else {
            this.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var3);
            long var6 = System.currentTimeMillis();
            String var8 = var1;
            HashSet var9 = new HashSet();
            var9.add(var1);
            List var10 = this.CHCIOOOOOCIRIIHRCCIOIHHHOIHCCH;
            if (var4 != null) {
               int var11 = var10.indexOf(var4);
               if (var11 != -1 && var11 != var10.size() - 1) {
                  var10 = var10.subList(var11 + 1, var10.size());
               }
            }

            if (var5 != null) {
               int var22 = var10.indexOf(var5);
               if (var22 != -1) {
                  var10 = var10.subList(0, var22 + 1);
               }
            }

            for (int var23 = var10.size() - 1; var23 >= 0; var23--) {
               OCHHHRRCORHOOIICIROCOCIORICCOH var12 = (OCHHHRRCORHOOIICIROCOCIORICCOH)var10.get(var23);
               var8 = this.HHICIHRHCCRHICCICCCHHICHCCRRHI.ORHIICHHOORORCHROCCICIIICCRHHI(var12, var8);
               var9.add(var8);
            }

            for (OCHHHRRCORHOOIICIROCOCIORICCOH var26 : var10) {
               HashSet var13 = new HashSet();

               for (String var15 : var9) {
                  var13.add(this.HHICIHRHCCRHICCICCCHHICHCCRRHI.ORHIICHHOORORCHROCCICIIICCRHHI(var26, var15));
               }

               var9.addAll(var13);
            }

            int var25 = 0;
            String var27 = var8;
            byte[] var29 = var2;
            Optional var30 = this.IOROIOIOCIOIOICCIIRIHHOCIHICRO.RORHIICOCCORRHOOCIHRHRCOCRHHOR(var9);
            if (var30.isPresent()) {
               com.moonsworth.lunar.ichor.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var31 = (com.moonsworth.lunar.ichor.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var30.get();
               var25 = var10.indexOf(var31.IOOIOHRHHHRIHRORHCHRRIORIOCCCO()) + 1;
               var27 = var31.className();
               var29 = var31.COCORRCCHHICIIHCHCIRHROIRRCIOC();
            }

            if (var29 == null) {
               Function var32;
               if (var3 instanceof IIRRCOIICHHCIOHHOOIOHIHIHHCHCR var16) {
                  var32 = var16::HRHIROCHRIHRIROHRIICIOIHICCROH;
               } else {
                  var32 = var3::getResourceAsStream;
               }

               InputStream var34 = (InputStream)var32.apply(var8.replace('.', '/').concat(".class"));
               if (var34 == null) {
                  var34 = (InputStream)var32.apply(var1.replace('.', '/').concat(".class"));
               }

               if (var34 == null) {
                  for (String var18 : var9) {
                     var34 = (InputStream)var32.apply(var18.replace('.', '/').concat(".class"));
                     if (var34 != null) {
                        break;
                     }
                  }
               }

               if (var34 == null) {
                  for (RCOORCCHCORROOCRICIICHHOIOROOI var40 : this.IHRHHCOIRCCRHCICHIRHCHHRCCIIHH) {
                     if (var40 instanceof ClassProvider var19) {
                        var29 = var19.get(var8.replace('.', '/'));
                        if (var29 != null) {
                           break;
                        }
                     }
                  }
               }

               if (var29 == null && var34 != null) {
                  var29 = var34.readAllBytes();
                  var34.close();
               }
            }

            com.moonsworth.lunar.ichor.util.CIHOHRHCCIIHROIICOIICCHCHRHHOH var33 = null;
            if (var29 != null) {
               var33 = new com.moonsworth.lunar.ichor.util.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var29);
            }

            OCHHHRRCORHOOIICIROCOCIORICCOH[] var35 = new OCHHHRRCORHOOIICIROCOCIORICCOH[var10.size() - var25];

            for (int var37 = var25; var37 < var10.size(); var37++) {
               var35[var37 - var25] = (OCHHHRRCORHOOIICIROCOCIORICCOH)var10.get(var37);
            }

            if (var33 == null
               || !var1.startsWith("org.spongepowered.asm.mixin.") && !var1.startsWith("com.llamalad7.mixinextras.") && !var1.startsWith("kotlin.")) {
               try {
                  var33 = this.HHICIHRHCCRHICCICCCHHICHCCRRHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var35, var3, true, var27, var33);
               } catch (Throwable var20) {
                  throw new FatalIchorError("Failed to transform " + var1, var20);
               }
            }

            if (var33 != null && !var33.CRIOCCHCRCRHICRHCIRRRHRRICOROR()) {
               var33.RRCRCCCOHORHHIIOHCIRCHORIIHOCI(0);
            }

            if (var33 != null) {
               var29 = this.HHICIHRHCCRHICCICCCHHICHCCRRHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var35[var35.length - 1], var3, var33.getClassNode(), var5 == null);
            }

            if (var29 == null) {
               String var39 = var1;
               if (!var8.equals(var1)) {
                  var39 = var8 + "(" + var1 + ")";
               }

               throw new ClassNotFoundException("IchorPipeline can't find class in " + var3.getName() + ": " + var39);
            } else {
               var27 = var33.getClassNode().name.replace('/', '.');
               long var38 = System.currentTimeMillis() - var6;
               if (HRHHIOHICCHOHHORROOCIRHIHIHOOC) {
                  this.OCHCRHCRCRCCOCOCOIRHCHRRHHHIIR.IICRCCCICCRIHCCORICCROOCRRCRRI.put(var27, var38);
               }

               return new HHCOIIRRIHCRORHHOIOOCHHHCHCCRH(var27, var29);
            }
         }
      } catch (Throwable var21) {
         throw var21;
      }
   }

   public void HICHCIIRIOROHCRRIHHRICRHHCHRHO() {
      if (HRHHIOHICCHOHHORROOCIRHIHIHOOC) {
         RCIICIOICRRHCROIIHCIORHHOHORIH.info("========= Debugging class transformation times =========");
         RCIICIOICRRHCROIIHCIORHHOHORIH.info(
            "Time since IchorPipeline init: " + (System.currentTimeMillis() - this.OCHCRHCRCRCCOCOCOIRHCHRRHHHIIR.CRCCCHHCCCHIOOOIRRIIRIHCHCHHOC) + "ms"
         );
         RCIICIOICRRHCROIIHCIORHHOHORIH.info(
            "Time spent in IchorClassLoader.getTransformedClass(): " + this.OCHCRHCRCRCCOCOCOIRHCHRRHHHIIR.RCICIHOORRHCHOIIHORICORHIROORC.get() + "ms"
         );
         RCIICIOICRRHCROIIHCIORHHOHORIH.info(
            "Time spent in IchorClassLoader.getTransformedClass() on the main thread: "
               + this.OCHCRHCRCRCCOCOCOIRHCHRRHHHIIR.ICHRRHCOIOIRRRCRCRRCOROHOCOIOO.get()
               + "ms"
         );
         long var1 = this.OCHCRHCRCRCCOCOCOIRHCHRRHHHIIR.IICRCCCICCRIHCCORICCROOCRRCRRI.values().stream().mapToLong(var0 -> var0).sum();
         RCIICIOICRRHCROIIHCIORHHOHORIH.info("classes: " + var1 + "ms");
         this.OCHCRHCRCRCCOCOCOIRHCHRRHHHIIR
            .IICRCCCICCRIHCCORICCROOCRRCRRI
            .entrySet()
            .stream()
            .sorted(Entry.<String, Long>comparingByValue().reversed())
            .limit(5L)
            .forEach(var1x -> {
               long var2 = this.OCHCRHCRCRCCOCOCOIRHCHRRHHHIIR.ROCOOORIRRIRIRROIICOCRIRICHCRO.getOrDefault(var1x.getKey(), 0L);
               RCIICIOICRRHCROIIHCIORHHOHORIH.info("- " + var1x.getKey() + ": " + var1x.getValue() + "ms" + (var2 > 0L ? " (mixin: " + var2 + "ms)" : ""));
            });
         HashMap var3 = new HashMap();
         this.OCHCRHCRCRCCOCOCOIRHCHRRHHHIIR.IICRCCCICCRIHCCORICCROOCRRCRRI.forEach((var1x, var2) -> {
            StringBuilder var3x;
            if (var1x.contains(".")) {
               String[] var4x = var1x.split("\\.");
               var3x = new StringBuilder(var4x[0]);

               for (int var5 = 1; var5 < Math.min(2, var4x.length - 1); var5++) {
                  var3x.append(".").append(var4x[var5]);
               }
            } else {
               var3x = new StringBuilder(var1x);
            }

            var3.merge(var3x.toString(), var2, Long::sum);
         });
         RCIICIOICRRHCROIIHCIORHHOHORIH.info("packages:");
         var3.entrySet()
            .stream()
            .sorted(Entry.comparingByValue().reversed())
            .limit(10L)
            .forEach(var0 -> RCIICIOICRRHCROIIHCIORHHOHORIH.info("- " + (String)var0.getKey() + ": " + var0.getValue() + "ms"));
         long var4 = this.OCHCRHCRCRCCOCOCOIRHCHRRHHHIIR.HROHHOOHHHHIOIOHHROCIRHROROICC.values().stream().mapToLong(var0 -> var0).sum();
         if (var4 > 2000L) {
            RCIICIOICRRHCROIIHCIORHHOHORIH.info("remapping: " + var4 + "ms");
            this.OCHCRHCRCRCCOCOCOIRHCHRRHHHIIR
               .HROHHOOHHHHIOIOHHROCIRHROROICC
               .entrySet()
               .stream()
               .sorted(Entry.<String, Long>comparingByValue().reversed())
               .limit(15L)
               .forEach(var0 -> RCIICIOICRRHCROIIHCIORHHOHORIH.info("- " + var0.getKey() + ": " + var0.getValue() + "ms"));
         }

         RCIICIOICRRHCROIIHCIORHHOHORIH.info("nectar timings:");
         this.OCHCRHCRCRCCOCOCOIRHCHRRHHHIIR
            .IROOCCCOHHCORCHCOROCOCOCCRHOIC
            .entrySet()
            .stream()
            .sorted(Entry.<String, Long>comparingByValue().reversed())
            .limit(10L)
            .filter(var0 -> var0.getValue() > 200L)
            .forEach(var0 -> RCIICIOICRRHCROIIHCIORHHOHORIH.info("- " + var0.getKey() + ": " + var0.getValue() + "ms"));
         RCIICIOICRRHCROIIHCIORHHOHORIH.info("nectar matches:");
         this.OCHCRHCRCRCCOCOCOIRHCHRRHHHIIR
            .ROCORHHCIOCIOCHOHIORHIRHCOICIH
            .entrySet()
            .stream()
            .sorted(Entry.<String, Long>comparingByValue().reversed())
            .limit(10L)
            .filter(var0 -> var0.getValue() > 500L)
            .forEach(var0 -> RCIICIOICRRHCROIIHCIORHHOHORIH.info("- " + var0.getKey() + ": " + var0.getValue()));
         RCIICIOICRRHCROIIHCIORHHOHORIH.info("========================================================");
      }
   }

   public com.moonsworth.lunar.ichor.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR OROIHROHIRIOOOCCICOOOICHRCOCHI(
      String var1, @Nullable byte[] var2, ClassLoader var3
   ) {
      com.moonsworth.lunar.ichor.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4 = new com.moonsworth.lunar.ichor.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var1, var2
      );

      for (OCHHHRRCORHOOIICIROCOCIORICCOH var6 : this.CHCIOOOOOCIRIIHRCCIOIHHHOIHCCH) {
         var4 = this.HHICIHRHCCRHICCICCCHHICHCCRRHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var6, var3, var4);
      }

      return var4;
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(Path var1, Path var2, ClassLoader var3) {
      try {
         OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var1,
            var2,
            (var3x, var4) -> {
               String var5x = var3x.replace('.', '/').concat(".class");
               com.moonsworth.lunar.ichor.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var6 = this.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  var5x, var4, var3
               );
               String var7 = var6.RRRIHRCOCIRIICOHHOIOROIRHOCRCO().replace(".class", "").replace('/', '.');

               HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var8;
               try {
                  var8 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var7, var6.HHRHHOOOCHHHCICCHHOHHRCRCHCHCR(), var3);
               } catch (Throwable var11) {
                  RCIICIOICRRHCROIIHCIORHHOHORIH.warn("Failed to transform " + var7 + " from " + var1 + ": " + var11.getMessage());
                  var8 = new HHCOIIRRIHCRORHHOIOOCHHHCHCCRH(var7, var4);
               }

               HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var9 = var8;
               String var10 = com.moonsworth.lunar.ichor.util.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HCCOOCCICRRRICHIIIRRCOROCORIHR(
                     var8.COCORRCCHHICIIHCHCIRHROIRRCIOC()
                  )
                  .orElseGet(
                     () -> this.HHICIHRHCCRHICCICCCHHICHCCRRHI.CCCRIROROCORHRRIIOCIOHRCROIOHH(this.HOIRIICOCCIIHIHHRHHORRICCHHRCH().get(0), var9.className())
                  );
               return new HHCOIIRRIHCRORHHOIOOCHHHCHCCRH(var10, var8.COCORRCCHHICIIHCHCIRHROIRRCIOC());
            }
         );
      } catch (IOException var5) {
         throw var5;
      }
   }

   public Optional<com.moonsworth.lunar.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH var1
   ) {
      return this.ORCHHCRRIRCCHOCCIIOOCCCRCROIIO().IIIRIOIIOOCRRHOHHHIOCCRIRCOOCC().RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1);
   }

   public Optional<MappingSet> RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH var1,
      Function<Reader, MappingsReader> var2
   ) {
      return this.ORCHHCRRIRCCHOCCIIOOCCCRCROIIO()
         .IIIRIOIIOOCRRHOHHHIOCCRIRCOOCC()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1)
         .map(
            var2x -> {
               MappingsReader var3 = (MappingsReader)var2.apply(
                  new InputStreamReader(new ByteArrayInputStream(var2x.IHHOORIRCORCIRIIHOOCIHRIOHRRHO()), StandardCharsets.UTF_8)
               );

               try {
                  MappingSet var4 = var3.read();
                  var3.close();
                  return var4;
               } catch (IOException var6) {
                  throw new FatalIchorError("Failed to parse mappings from " + var1.HHHOOHICHOICIOIRICCRIIOCRIRICH(), var6);
               }
            }
         );
   }

   public Optional<MappingSet> OROIHROHIRIOOOCCICOOOICHRCOCHI(
      com.moonsworth.lunar.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH var1
   ) {
      return this.ORCHHCRRIRCCHOCCIIOOCCCRCROIIO()
         .IIIRIOIIOOCRRHOHHHIOCCRIRCOOCC()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1)
         .map(
            var1x -> {
               try {
                  MappingSet var3;
                  try (MappingsReader var2 = com.moonsworth.lunar.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RCIIRORIHROCIOCOICHOHCCIRRRICC
                        .createReader(new ByteArrayInputStream(var1x.IHHOORIRCORCIRIIHOOCIHRIOHRRHO()))) {
                     var3 = var2.read();
                  }

                  return var3;
               } catch (IOException var7) {
                  throw new FatalIchorError("Failed to parse mappings from " + var1.HHHOOHICHOICIOIRICCRIIOCRIRICH(), var7);
               }
            }
         );
   }

   public Optional<Path> CROOHORCRCOOHIOHCROOHICRIOHIIO(String var1) {
      return this.CRROCHOOCOIRCOIHOCCHOHIRIIIIRR.column(var1).values().stream().findAny().flatMap(this::CROICOICHHCOHRCRIOOCCIHROHOHRC);
   }

   public Optional<Path> CROICOICHHCOHRCRIOOCCIHROHOHRC(String var1) {
      try {
         Path var2 = this.IOROIOIOCIOIOICCIIRIHHOCIHICRO.classpathDir();
         Path var3 = this.IOROIOIOCIOIOICCIIRIHHOCIHICRO.overridesDir();
         boolean var4 = var3 != null;
         Object var5 = null;
         if (var1.startsWith("absolute::")) {
            var5 = Paths.get(var1.substring("absolute::".length()));
         } else if (var1.endsWith(".jar")) {
            if (var4) {
               var5 = var3.resolve(var1);
               if (Files.notExists((Path)var5)) {
                  var5 = var2.resolve(var1);
               }
            } else {
               var5 = var2.resolve(var1);
            }
         } else {
            var5 = this.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var1, var2);
            if (var4) {
               Path var6 = this.CIHOHRHCCIIHROIICOIICCHCHRHHOH(var1, var3);
               if (var6 != null) {
                  var5 = var6;
               }
            }
         }

         return Optional.ofNullable((Path)var5);
      } catch (Throwable var7) {
         throw var7;
      }
   }

   private Path CIHOHRHCCIIHROIICOIICCHCHRHHOH(String var1, Path var2) {
      try {
         Path var3 = null;

         try (Stream var4 = Files.list(var2)) {
            Optional var5 = var4.filter(var1x -> var1x.getFileName().toString().startsWith(var1)).filter(var1x -> {
               boolean var2x = this.IOROIOIOCIOIOICCIIRIHHOCIHICRO.IHCHHOIRRCOIHHOROHOIIHOOHOCHRH() == null;
               String var3x = var1x.getFileName().toString();
               return var2x || this.IOROIOIOCIOIOICCIIRIHHOCIHICRO.IHCHHOIRRCOIHHOROHOIIHOOHOCHRH().contains(var3x);
            }).findFirst();
            if (var5.isPresent()) {
               var3 = (Path)var5.get();
            }
         }

         return var3;
      } catch (Throwable var9) {
         throw var9;
      }
   }

   public Collection<Path> ROOORHORHCIRORICHIHIOHRHRIHHIO() {
      return this.CRROCHOOCOIRCOIHOCCHOHIRIIIIRR
         .values()
         .stream()
         .map(this::CROICOICHHCOHRCRIOOCCIHROHOHRC)
         .flatMap(Optional::stream)
         .collect(Collectors.toList());
   }

   public RHHIHCHCOHORHOCHRHCIIHRCIRIOOR RCHHHHRIORHORIICHCCORHORROIIIH(String var1) {
      return this.CRROCHOOCOIRCOIHOCCHOHIRIIIIRR
         .column(var1)
         .keySet()
         .stream()
         .findAny()
         .flatMap(this::CCOOOCORCHOIIOICOCRICHIOORHICC)
         .orElseThrow(() -> new IllegalArgumentException("No module found for file key " + var1));
   }

   public List<JsonObject> IHRHRIHHCRHHOCRCRHHRIOIICCCROI() {
      ArrayList var1 = new ArrayList();

      for (RCOORCCHCORROOCRICIICHHOIOROOI var3 : this.IHRHHCOIRCCRHCICHIRHCHHRCCIIHH) {
         if (var3 instanceof com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var4) {
            var1.addAll(var4.CIHOHRHCCIIHROIICOIICCHCHRHHOH(this.HHICIHRHCCRHICCICCCHHICHCCRRHI));
         }
      }

      return var1;
   }

   public String HHRCRRIRHRIHRCIICHHIOIRCRHORHI(String var1, String var2) {
      String var3 = this.RRHIIROHROIIOOIOORICIHHROHHIRO.get(var1, var2);
      return var3 == null ? var2 : var3;
   }

   public Stream<com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI> IHOCOCIIORCIRICOIOCIORIOCHCORC() {
      return this.IHRHHCOIRCCRHCICHIRHCHHRCCIIHH
         .stream()
         .filter(var0 -> var0 instanceof com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)
         .map(var0 -> (com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var0);
   }

   public <T extends RCOORCCHCORROOCRICIICHHOIOROOI> Optional<T> IHORIHCCRHIIROCRHRICIOCIROOOCC(Class<T> var1) {
      return this.IHRHHCOIRCCRHCICHIRHCHHRCCIIHH.stream().filter(var1::isInstance).map(var1::cast).findFirst();
   }

   public <T extends RCOORCCHCORROOCRICIICHHOIOROOI & com.moonsworth.lunar.ichor.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI> void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      Class<T> var1, MappingSet var2, ClassProvider var3
   ) {
      this.<RCOORCCHCORROOCRICIICHHOIOROOI>IHORIHCCRHIIROCRHRICIOCIROOOCC(var1)
         .ifPresent(
            var2x -> ((com.moonsworth.lunar.ichor.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI)var2x)
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var3)
         );
   }

   public boolean hasModule(String var1) {
      return this.ICHCIHIRORIHHOROHCCRCIROCOCCHR.containsKey(var1);
   }

   public Optional<RHHIHCHCOHORHOCHRHCIIHRCIRIOOR> CCOOOCORCHOIIOICOCRICHIOORHICC(String var1) {
      return Optional.ofNullable(this.ICHCIHIRORIHHOROHCCRCIROCOCCHR.get(var1));
   }

   private void RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(ClassLoader var1) {
      if (this.CRCOOIHCCRCORRICOHHCOIIRCHCRCR != var1) {
         if (this.CRCOOIHCCRCORRICOHHCOIIRCHCRCR != null) {
            RCIICIOICRRHCROIIHCIORHHOHORIH.info("Switching running ClassLoader from " + this.CRCOOIHCCRCORRICOHHCOIIRCHCRCR.getName() + " to " + var1.getName());
         }

         this.CRCOOIHCCRCORRICOHHCOIIRCHCRCR = var1;
         if (var1 instanceof com.moonsworth.lunar.ichor.api.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2) {
            var2.IICORCHRCRCHRIRHCRRORIIRORCHCC(this.RHHICHRCIHOCICRCIHROIRICIIIHHC);
         }
      }
   }

   @Override
   public void close() {
      this.HHICIHRHCCRHICCICCCHHICHCCRRHI.close();
      this.OHROORIOHRCHHHCRCOIICIIIROICOO.clear();
      this.ICHCIHIRORIHHOROHCCRCIROCOCCHR.clear();
      this.IHRHHCOIRCCRHCICHIRHCHHRCCIIHH.clear();
      this.RHHICHRCIHOCICRCIHROIRICIIIHHC.clear();
      this.CRROCHOOCOIRCOIHOCCHOHIRIIIIRR.clear();
      if (HRHHIOHICCHOHHORROOCIRHIHIHOOC) {
         this.OCHCRHCRCRCCOCOCOIRHCHRRHHHIIR.HCHHHIOHRIORCHOOIOCROHHOICCIRH.clear();
      }
   }

   public Set<String> CRRCORCHIOCRROCCCHRORCOORCCRCI(ClassLoader var1) {
      this.HHICIHRHCCRHICCICCCHHICHCCRRHI.CCCRIROROCORHRRIIOCIOHRCROIOHH(var1);
      return this.HHICIHRHCCRHICCICCCHHICHCCRRHI
         .IORHIRHCIHOCRIOCICCOIIHIHCHOCO()
         .stream()
         .filter(var0 -> var0.OCHIRIOROIORCIIRICCICORCRRRORR().hasMixinRuntime())
         .flatMap(var0 -> var0.IOROHHIIHHOIOHCIORIORHRHHRHHCH().getMixinAndTargetClasses().stream())
         .collect(Collectors.toSet());
   }

   public Set<String> getSyntheticClasses() {
      HashSet var1 = new HashSet();

      for (OROIHROHIRIOOOCCICOOOICHRCOCHI var3 : this.HHICIHRHCCRHICCICCCHHICHCCRRHI.IORHIRHCIHOCRIOCICCOIIHIHCHOCO()) {
         if (var3.OCHIRIOROIORCIIRICCICORCRRRORR().hasMixinRuntime()) {
            var1.addAll(var3.IOROHHIIHHOIOHCIORIORHRHHRHHCH().getSyntheticClasses());
         }
      }

      return var1;
   }

   public Map<String, byte[]> getExtraClassDefinitions() {
      HashMap var1 = new HashMap();

      for (OROIHROHIRIOOOCCICOOOICHRCOCHI var3 : this.HHICIHRHCCRHICCICCCHHICHCCRRHI.IORHIRHCIHOCRIOCICCOIIHIHCHOCO()) {
         if (var3.OCHIRIOROIORCIIRICCICORCRRRORR().hasMixinRuntime()) {
            var1.putAll(var3.IOROHHIIHHOIOHCIORIORHRHHRHHCH().getExtraClassDefinitions());
         }
      }

      return var1;
   }

   public void RIHRCOOIHCHCHIROOCRRROCICCCIHC() {
      this.HHICIHRHCCRHICCICCCHHICHCCRRHI.HRCRORHHHHCIHIOOORHIHCRCHCOHOO.set(true);

      for (OCHHHRRCORHOOIICIROCOCIORICCOH var2 : this.HOIRIICOCCIIHIHHRHHORRICCHHRCH()) {
         if (var2.hasMixinRuntime()) {
            this.HHICIHRHCCRHICCICCCHHICHCCRRHI.HRIOCCHICHIOOICOOCCRCHORIIRCOH.add(var2);
         }
      }

      for (OROIHROHIRIOOOCCICOOOICHRCOCHI var4 : this.HHICIHRHCCRHICCICCCHHICHCCRRHI.IORHIRHCIHOCRIOCICCOIIHIHCHOCO()) {
         var4.CIHCRCROIROHIHRHOOORORCCHRCRRR = true;
      }
   }

   public Set<String> RHCIRCIHHHIORORHORCHCOIHCRHRHR(ClassLoader var1, Path var2) {
      Set var3 = this.CRRCORCHIOCRROCCCHRORCOORCCRCI(var1);
      OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var3);

      for (Path var5 : this.ROOORHORHCIRORICHIHIOHRHRIHHIO()) {
         OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var5, var3);
      }

      return var3;
   }

   public CIHOHRHCCIIHROIICOIICCHCHRHHOH HOOIRCHOCHCICRHRHRIOCRORCORIIH(Object var1) {
      CIHOHRHCCIIHROIICOIICCHCHRHHOH var2 = this.OHROORIOHRCHHHCRCOIICIIIROICOO.get(var1);
      if (var2 == null) {
         throw new IllegalArgumentException(var1.toString() + " isn't an instance of an Ichor injection!");
      } else {
         return var2;
      }
   }

   @Nullable
   public IROORICIORORHHCIRCHOCRHIOOCHHR OOOOOHHRRCCHRRCHCOIHCOIIRORRRO(String var1) {
      return !HRHHIOHICCHOHHORROOCIRHIHIHOOC ? null : this.OCHCRHCRCRCCOCOCOIRHCHRRHHHIIR.HCHHHIOHRIORCHOOIOCROHHOICCIRH.get(var1);
   }

   @Generated
   public ClassLoader OROCORRCOORHOIIHIOIORROCRIIIOC() {
      return this.RHHHIHCIOIHCHHOCCHRICICHROCRIO;
   }

   @Nullable
   @Generated
   public ClassLoader RCCRRRROCHIOIOHCORIORCHCHOIHHR() {
      return this.CRCOOIHCCRCORRICOHHCOIIRCHCRCR;
   }

   @Generated
   public CCCRIROROCORHRRIIOCIOHRCROIOHH RCHRRRCHHRCHHIICHHCOHICCOIIOIH() {
      return this.HHICIHRHCCRHICCICCCHHICHCCRRHI;
   }

   @Generated
   public Map<String, RHHIHCHCOHORHOCHRHCIIHRCIRIOOR> HCROHIOOOIOCHIOOORRIOCRHCICICC() {
      return this.ICHCIHIRORIHHOROHCCRCIROCOCCHR;
   }

   @Generated
   public Map<Object, CIHOHRHCCIIHROIICOIICCHCHRHHOH> COCROHCCHHCIHHCOCHORICORRCCRRI() {
      return this.OHROORIOHRCHHHCRCOIICIIIROICOO;
   }

   @Generated
   public List<OCHHHRRCORHOOIICIROCOCIORICCOH> HOIRIICOCCIIHIHHRHHORRICCHHRCH() {
      return this.CHCIOOOOOCIRIIHRCCIOIHHHOIHCCH;
   }

   @Generated
   public ORHIICHHOORORCHROCCICIIICCRHHI ORCHHCRRIRCCHOCCIIOOCCCRCROIIO() {
      return this.IOROIOIOCIOIOICCIIRIHHOCIHICRO;
   }

   @Generated
   public OOCCHCHCHICHHCOORHRCOIRIOIORHR<String, String, String> CIICCCRCIIRRRHRIIIRCOHRRCIHHHI() {
      return this.CRROCHOOCOIRCOIHOCCHOHIRIIIIRR;
   }

   @Generated
   public List<RCOORCCHCORROOCRICIICHHOIOROOI> OIRHIOIHICIOIICIOCORCIHRIROICC() {
      return this.IHRHHCOIRCCRHCICHIRHCHHRCCIIHH;
   }

   @Generated
   public Set<String> ORCCCRRRHRCCORCCCICOHCIHRORCHI() {
      return this.RHHICHRCIHOCICRCIHROIRICIIIHHC;
   }

   @Generated
   public IHCOHCICCORIIRCIRIORIICICHOIRC OCIIICIRHCOIRCCRRHRHIRCOIRCICR() {
      return this.COCOCRIRRRCCRHOHOIIOIOOOOROCRH;
   }

   @Nullable
   @Generated
   public Path CRHHOHCRRCCHOHHIICORRIHRIIHCHI() {
      return this.COHHOHCHRIOOHRCCHHHCICCHOIHROR;
   }

   @Generated
   public CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR CRRCCHCRHORCCOOHOOHICIHRHHIOOH() {
      return this.OCHCRHCRCRCCOCOCOIRHCHRRHHHIIR;
   }

   @Generated
   public void IOHOIRHOROHCIHROHHIIOROHCOHCCO(@Nullable Path var1) {
      this.COHHOHCHRIOOHRCCHHHCICCHOIHROR = var1;
   }

   public static class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
      @Nullable
      private final Map<String, Long> IROOCCCOHHCORCHCOROCOCOCCRHOIC = CRRCORCHIOCRROCCCHRORCOORCCRCI.HRHHIOHICCHOHHORROOCIRHIHIHOOC
         ? new ConcurrentHashMap<>()
         : null;
      @Nullable
      private final Map<String, Long> ROCORHHCIOCIOCHOHIORHIRHCOICIH = CRRCORCHIOCRROCCCHRORCOORCCRCI.HRHHIOHICCHOHHORROOCIRHIHIHOOC
         ? new ConcurrentHashMap<>()
         : null;
      @Nullable
      private final Map<String, Long> IICRCCCICCRIHCCORICCROOCRRCRRI = CRRCORCHIOCRROCCCHRORCOORCCRCI.HRHHIOHICCHOHHORROOCIRHIHIHOOC
         ? new ConcurrentHashMap<>()
         : null;
      @Nullable
      public final Map<String, Long> ROCOOORIRRIRIRROIICOCRIRICHCRO = CRRCORCHIOCRROCCCHRORCOORCCRCI.HRHHIOHICCHOHHORROOCIRHIHIHOOC
         ? new ConcurrentHashMap<>()
         : null;
      @Nullable
      public final Map<String, Long> HROHHOOHHHHIOIOHHROCIRHROROICC = CRRCORCHIOCRROCCCHRORCOORCCRCI.HRHHIOHICCHOHHORROOCIRHIHIHOOC
         ? new ConcurrentHashMap<>()
         : null;
      @Nullable
      private final Map<String, IROORICIORORHHCIRCHOCRHIOOCHHR> HCHHHIOHRIORCHOOIOCROHHOICCIRH = CRRCORCHIOCRROCCCHRORCOORCCRCI.HRHHIOHICCHOHHORROOCIRHIHIHOOC
         ? new ConcurrentHashMap<>()
         : null;
      final AtomicLong RCICIHOORRHCHOIIHORICORHIROORC = new AtomicLong(0L);
      final AtomicLong ICHRRHCOIOIRRRCRCRRCOROHOCOIOO = new AtomicLong(0L);
      private final long CRCCCHHCCCHIOOOIRRIIRIHCHCHHOC = System.currentTimeMillis();

      @Nullable
      @Generated
      public Map<String, Long> OHCCOROIIIIIOIRRCORHHORORICOHH() {
         return this.IROOCCCOHHCORCHCOROCOCOCCRHOIC;
      }

      @Nullable
      @Generated
      public Map<String, Long> IRCIRCHORHRHCIHCHCIHHORCRIRRRC() {
         return this.ROCORHHCIOCIOCHOHIORHIRHCOICIH;
      }

      @Nullable
      @Generated
      public Map<String, Long> ORORCROCOORHCOIHHORORHRIRRRIRR() {
         return this.IICRCCCICCRIHCCORICCROOCRRCRRI;
      }

      @Nullable
      @Generated
      public Map<String, Long> CORCROROCHHIRROHIRCIRICHCOOOHI() {
         return this.ROCOOORIRRIRIRROIICOCRIRICHCRO;
      }

      @Nullable
      @Generated
      public Map<String, Long> HHOROHOCHCRCIICCIHOHOHICRHOIHR() {
         return this.HROHHOOHHHHIOIOHHROCIRHROROICC;
      }

      @Nullable
      @Generated
      public Map<String, IROORICIORORHHCIRCHOCRHIOOCHHR> HOHICRCICORCHROORRCORRRORIICRO() {
         return this.HCHHHIOHRIORCHOOIOCROHHOICCIRH;
      }

      @Generated
      public AtomicLong RIIRHCHOOORHRRIRICOORIIHHOIHIC() {
         return this.RCICIHOORRHCHOIIHORICORHIROORC;
      }

      @Generated
      public AtomicLong CICOHIIOCROOIROIHIORICCHRHHIHI() {
         return this.ICHRRHCOIOIRRRCRCRRCOROHOCOIOO;
      }

      @Generated
      public long IIIOCHOHHHRHRCROHOIOROOCOCCRCH() {
         return this.CRCCCHHCCCHIOOOIRRIIRIHCHCHHOC;
      }
   }
}
