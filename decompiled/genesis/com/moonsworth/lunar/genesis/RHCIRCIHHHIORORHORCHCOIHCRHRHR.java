package com.moonsworth.lunar.genesis;

import com.moonsworth.lunar.ichor.CRRCORCHIOCRROCCCHRORCOORCCRCI;
import com.moonsworth.lunar.ichor.OCHHHRRCORHOOIICIROCOCIORICCOH;
import com.moonsworth.lunar.ichor.api.IchorAPI;
import com.moonsworth.lunar.ichor.util.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH;
import com.moonsworth.lunar.ichor.util.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI;
import com.moonsworth.lunar.ichor.util.OOIOHIROHHHOCIRHHIIIRROOOCHOCR;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ConcurrentHashMap.KeySetView;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Consumer;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;
import java.util.zip.ZipFile;
import org.jctools.queues.MpmcUnboundedXaddArrayQueue;

public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   public static final IRHHIIIRICCRCHHCHHIRHIIOOOIRRI CICRCOIIOHOIHIORICIHHOCOIRCOHO = new IRHHIIIRICCRCHHCHHIRHIIOOOIRRI("Genesis/Baker")
      .CICRCCRIICCIIOHIIOHOCRRIHCOCHI(Paths.get(".ichor/genesis.log"));
   static final boolean IHRHCICCOHOIRROIOOCRROICHCCIHO = Boolean.parseBoolean(System.getProperty("ichor.debugBakedClasses", "false"))
      || Boolean.parseBoolean(System.getProperty("ichor.debugPrebakedClasses", "false"));

   public static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      CRRCORCHIOCRROCCCHRORCOORCCRCI var0, CIHOHRHCCIIHROIICOIICCHCHRHHOH var1, Path var2, Map<String, byte[]> var3, OCHHHRRCORHOOIICIROCOCIORICCOH var4
   ) {
      try {
         if (!Files.exists(var2)) {
            OROIHROHIRIOOOCCICOOOICHRCOCHI(var0, var1, var2, var3, var4);
         } else {
            try (ZipFile var5 = new ZipFile(var2.toFile())) {
               CICRCOIIOHOIHIORICIHHOCOIRCOHO.info("Found class cache: " + var2);
               CICRCOIIOHOIHIORICIHHOCOIRCOHO.info("Loading baked classes...");
               Enumeration var6 = var5.entries();
               long var7 = System.nanoTime();

               while (var6.hasMoreElements()) {
                  ZipEntry var9 = (ZipEntry)var6.nextElement();
                  String var10 = var9.getName();

                  byte[] var11;
                  try (InputStream var12 = var5.getInputStream(var9)) {
                     var11 = var12.readAllBytes();
                  }

                  if (IHRHCICCOHOIRROIOOCRROICHCCIHO) {
                     CICRCOIIOHOIHIORICIHHOCOIRCOHO.info("Loading baked class " + var10 + " @ " + var11.length + " bytes");
                  }

                  var3.put(var10, var11);
               }

               long var21 = System.nanoTime();
               double var22 = (double)(var21 - var7) / (double)Duration.ofSeconds(1L).toNanos();
               System.out.printf("Loaded baked classes in %.2f seconds \n", var22);
               if (var4 != null && var0.ORCHHCRRIRCCHOCCIIOOCCCRCROIIO().IICOICORRHHICIROORIHCRIOOIROIH() != null) {
                  com.moonsworth.lunar.ichor.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI var13 = new com.moonsworth.lunar.ichor.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                     var4, var3, var0x -> true
                  );
                  var0.ORCHHCRRIRCCHOCCIIOOCCCRCROIIO().IICOICORRHHICIROORIHCRIOOIROIH().add(var13);
               }

               CICRCOIIOHOIHIORICIHHOCOIRCOHO.info("Loaded " + var3.size() + " baked classes.");
               if (var4 == null) {
                  var0.RIHRCOOIHCHCHIROOCRRROCICCCIHC();
               }
            } catch (ZipException var19) {
               OROIHROHIRIOOOCCICOOOICHRCOCHI(var0, var1, var2, var3, var4);
            }
         }
      } catch (Throwable var20) {
         throw var20;
      }
   }

   private static void OROIHROHIRIOOOCCICOOOICHRCOCHI(
      CRRCORCHIOCRROCCCHRORCOORCCRCI var0, CIHOHRHCCIIHROIICOIICCHCHRHHOH var1, Path var2, Map<String, byte[]> var3, OCHHHRRCORHOOIICIROCOCIORICCOH var4
   ) {
      com.moonsworth.lunar.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI var5 = com.moonsworth.lunar.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.IHROROCHCCRRHIHCRCROROHHIIHCIO(
         var0.ORCHHCRRIRCCHOCCIIOOCCCRCROIIO().CRCCCHICRRCICHCCRHOHRCIIIHOCOH()
      );
      CICRCOIIOHOIHIORICIHHOCOIRCOHO.info("Missing class cache: " + var2);
      CICRCOIIOHOIHIORICIHHOCOIRCOHO.info("Baking classes...");
      var1.RIHOICHRRHCCOIOCCHOCORCHIROHOC();
      long var6 = System.currentTimeMillis();
      System.out.println("LUNARCLIENT_STATUS_BUILD_CACHE");
      MpmcUnboundedXaddArrayQueue var8 = new MpmcUnboundedXaddArrayQueue(100, 4);
      Set var9 = var0.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var5.IOCICHIHCIRRCIRHRIIIRIIICHHCHH());
      if (var9.isEmpty()) {
         throw new IllegalStateException("No bake candidates found?? There are probably missing jars.");
      } else {
         for (String var11 : var9) {
            String var12 = var1.CRCCHCHIIIRIRHORICIORCROCCRIOC(var11);
            if (IHRHCICCOHOIRROIOOCRROICHCCIHO) {
               if (var11.equals(var12)) {
                  CICRCOIIOHOIHIORICIHHOCOIRCOHO.info("Baking " + var11);
               } else {
                  CICRCOIIOHOIHIORICIHHOCOIRCOHO.info("Baking " + var11 + " -> " + var12);
               }
            }

            var8.offer(var12);
         }

         int var21 = var9.size();
         CICRCOIIOHOIHIORICIHHOCOIRCOHO.info("Found " + var21 + " classes to bake.");
         AtomicLong var22 = new AtomicLong();
         KeySetView var23 = ConcurrentHashMap.newKeySet();
         Consumer var13 = var8x -> {
            String var9x = var8x.replace('/', '.');
            if (IHRHCICCOHOIRROIOOCRROICHCCIHO) {
               CICRCOIIOHOIHIORICIHHOCOIRCOHO.info("[" + Thread.currentThread().getName() + "] Handling " + var8x);
            }

            if (RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var9x) && var23.add(var8x)) {
               if (IHRHCICCOHOIRROIOOCRROICHCCIHO) {
                  CICRCOIIOHOIHIORICIHHOCOIRCOHO.info("[" + Thread.currentThread().getName() + "] Baking " + var8x + " (" + var3.size() + ")");
               }

               try {
                  CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var18x = var1.OCHHHRRCORHOOIICIROCOCIORICCOH(
                     var8x, () -> var0.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var8x, null, var1, null, var4)
                  );
                  if (!var18x.OOICROICHCRRRRCHICIHCHRORCIIIO()) {
                     if (IHRHCICCOHOIRROIOOCRROICHCCIHO) {
                        CICRCOIIOHOIHIORICIHHOCOIRCOHO.info(
                           "[" + Thread.currentThread().getName() + "] Baking " + var8x + " already baked by the game classloader"
                        );
                     }

                     return;
                  }

                  HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var11x = var18x.RCOIOHRHIHIHCOHIHCROCIRHHRCIOC();
                  byte[] var12x = var11x.COCORRCCHHICIIHCHCIRHROIRRCIOC();
                  if (IHRHCICCOHOIRROIOOCRROICHCCIHO && var12x == null) {
                     CICRCOIIOHOIHIORICIHHOCOIRCOHO.info("[" + Thread.currentThread().getName() + "] Baking " + var8x + " returned null bytes");
                  }

                  int var13x = var3.size();
                  if (var13x % 25 == 0) {
                     long var14x = System.currentTimeMillis();
                     if (var14x - var22.get() >= 1000L) {
                        var22.set(var14x);
                        float var16x = (float)(var21 + var8.size());
                        System.out.println("LUNARCLIENT_BAKE_PROGRESS " + Math.min((float)var13x / var16x * 100.0F, 100.0F));
                     }
                  }

                  for (String var20x : com.moonsworth.lunar.ichor.util.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OIOHOIHIOIHOOIRCICHCHROCIHIHCR(var12x)) {
                     var20x = var1.CRCCHCHIIIRIRHORICIORCROCCRIOC(var20x);
                     if (!var23.contains(var20x) && !var3.containsKey(var20x) && RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var20x)) {
                        if (IHRHCICCOHOIRROIOOCRROICHCCIHO) {
                           CICRCOIIOHOIHIORICIHHOCOIRCOHO.info("[" + Thread.currentThread().getName() + "] Baking : " + var8x + " offers " + var20x);
                        }

                        var8.offer(var20x);
                     }
                  }
               } catch (Exception var17x) {
                  if (IHRHCICCOHOIRROIOOCRROICHCCIHO) {
                     CICRCOIIOHOIHIORICIHHOCOIRCOHO.warn("Couldn't find class bytes for " + var8x + " : " + var17x.getMessage());
                  }

                  if (!(var17x instanceof ClassNotFoundException)) {
                     throw var17x;
                  }
               }
            } else if (var3.containsKey(var8x) && IHRHCICCOHOIRROIOOCRROICHCCIHO) {
               byte[] var10 = (byte[])var3.get(var8x);
               CICRCOIIOHOIHIORICIHHOCOIRCOHO.info(
                  "[" + Thread.currentThread().getName() + "] Baking " + var8x + " already baked :" + (var10 == null ? "null" : var10.length + " bytes")
               );
            }
         };
         AtomicBoolean var14 = new AtomicBoolean(false);
         var0.OCIIICIRHCOIRCCRRHRHIRCOIRCICR()
            .IHORCHICRROCRHOIHCOIRHCIHIHCII(
               var1x -> {
                  CICRCOIIOHOIHIORICIHHOCOIRCOHO.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ERROR,
                     "Cancelling prebaking class cache because of an error in the IchorPipeline.",
                     var1x
                  );
                  var14.set(true);
               }
            );
         Runnable var15 = () -> {
            if (!var14.get()) {
               for (String var9x : var0.getSyntheticClasses()) {
                  var13.accept(var1.CRCCHCHIIIRIRHORICIORCROCCRIOC(var9x));
               }

               var3.putAll(var0.getExtraClassDefinitions());
               CICRCOIIOHOIHIORICIHHOCOIRCOHO.info("Baked " + var3.size() + " classes in " + (System.currentTimeMillis() - var6) + "ms.");
               TreeMap var11x = new TreeMap(var3);

               try {
                  System.out.println("LUNARCLIENT_STATUS_SAVING_CACHE");
                  OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var11x, var2.toFile());
               } catch (IOException var10) {
                  CICRCOIIOHOIHIORICIHHOCOIRCOHO.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ERROR, "Failed to write class cache: ", var10
                  );
               }
            }
         };
         int var16 = Runtime.getRuntime().availableProcessors();
         ExecutorService var17 = Executors.newFixedThreadPool(var16);
         AtomicInteger var18 = new AtomicInteger(var16);
         ArrayList var19 = new ArrayList();

         for (int var20 = 0; var20 < var16; var20++) {
            var19.add(
               () -> {
                  Object var5x = null;

                  while (!var8.isEmpty()) {
                     if (var14.get()) {
                        return null;
                     }

                     var5x = (String)var8.relaxedPoll();
                     if (var5x != null) {
                        try {
                           var13.accept(var5x);
                        } catch (Throwable var7) {
                           CICRCOIIOHOIHIORICIHHOCOIRCOHO.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                              IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ERROR, "Failed to bake " + var5x + ": ", var7
                           );
                        }
                     }
                  }

                  if (var18.decrementAndGet() == 0) {
                     var15.run();
                  }

                  return null;
               }
            );
         }

         List var24 = var19.stream().map(var17::submit).toList();
         Runtime.getRuntime()
            .addShutdownHook(
               new Thread(
                  () -> {
                     try {
                        for (Future var2x : var24) {
                           var2x.get();
                        }
                     } catch (ExecutionException | InterruptedException var3x) {
                        CICRCOIIOHOIHIORICIHHOCOIRCOHO.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                           IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ERROR, "Failed to write class cache: ", var3x
                        );
                     }
                  }
               )
            );
      }
   }

   private static boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(CIHOHRHCCIIHROIICOIICCHCHRHHOH var0, String var1) {
      var1 = var1.replace('/', '.');
      return com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var0.CIICOCHROOOORCCICIOIOHIOCCROHR())
         && !var0.isExcluded(var1)
         && OOHCOROHIOHRCRHOCCOIHICROOHROO(var1);
   }

   public static boolean OOHCOROHIOHRCRHOCCOIHICROOHROO(String var0) {
      if (IchorAPI.getClassCacheLevel() == null) {
         return !var0.startsWith("srg.net.optifine") && !var0.startsWith("it.unimi.dsi.fastutil");
      } else {
         boolean var1 = var0.startsWith("net.minecraft.") || var0.startsWith("com.mojang.") || !var0.contains(".") || var0.startsWith("com.moonsworth.");
         return var1 & var0.indexOf(36) == var0.lastIndexOf(36);
      }
   }
}
