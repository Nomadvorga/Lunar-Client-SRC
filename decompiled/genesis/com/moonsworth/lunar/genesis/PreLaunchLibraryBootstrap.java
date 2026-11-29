package com.moonsworth.lunar.genesis;

import com.moonsworth.lunar.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import com.moonsworth.lunar.ichor.util.CRRCORCHIOCRROCCCHRORCOORCCRCI;
import com.moonsworth.lunar.ichor.util.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI;
import com.moonsworth.lunar.ichor.util.OCHHHRRCORHOOIICIROCOCIORICCOH;
import com.moonsworth.lunar.ichor.util.OOIOHIROHHHOCIRHHIIIRROOOCHOCR;
import java.io.FileNotFoundException;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.jetbrains.annotations.Nullable;

@CRRCORCHIOCRROCCCHRORCOORCCRCI
public class PreLaunchLibraryBootstrap implements Function<PreLaunchLibraryBootstrap.RHCIRCIHHHIORORHORCHCOIHCRHRHR, List<Path>> {
   public static final IRHHIIIRICCRCHHCHHIRHIIOOOIRRI LOGGER = new IRHHIIIRICCRCHHCHHIRHIIOOOIRRI("Genesis/PreLaunch")
      .CICRCCRIICCIIOHIIOHOCRRIHCOCHI(Paths.get(".ichor/genesis.log"));

   public List<Path> apply(PreLaunchLibraryBootstrap.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1) {
      com.moonsworth.lunar.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHRHOHOIRROICORHCRHHCOROCORIOO(null);
      com.moonsworth.lunar.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI var2 = com.moonsworth.lunar.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ICIIIOCRORRCCHICCICOIIOHHHIIHR(
            var1.mcVersionName()
         )
         .orElseThrow(() -> new IllegalArgumentException("Invalid Minecraft version: " + var1.mcVersionName()));
      RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var3 = new RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(
         new com.moonsworth.lunar.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
            new com.moonsworth.lunar.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
               var1.mxCacheDir()
            )
         )
      );
      var3.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         new com.moonsworth.lunar.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH(
            "mcVer", var2.IOIRCIHOCIHRCOOCOHCOCHIRRHIHRO()
         )
      );
      var3.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         new com.moonsworth.lunar.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH("mcId", var2.getId())
      );
      com.moonsworth.lunar.ichor.ORHIICHHOORORCHROCCICIIICCRHHI var4 = new com.moonsworth.lunar.ichor.ORHIICHHOORORCHROCCICIIICCRHHI(
         var1.classpathDir(),
         var1.classpathDir(),
         var1.overridesDir(),
         var3,
         null,
         null,
         null,
         Map.of("mcVer", var2.IOIRCIHOCIHRCOOCOHCOCHIRRHIHRO(), "legacy", var2.IOHOIOORHOIOIIRCOIOCICCOHOOHOR())
      );
      String var5 = System.getProperty("ichor.launch.libraries", null);
      HashMap var6 = new HashMap();
      if (var5 != null) {
         String[] var7 = var5.split(",");

         for (String var11 : var7) {
            String[] var12 = var11.split("=");
            var6.put(var12[0], var12[1]);
         }
      }

      String var13 = System.getProperty("ichor.fabricLoaderVersion", null);
      if (var13 != null) {
         var6.put("FABRIC_LOADER", var13);
      }

      return download(var4, var6, var1.extraLibsDir());
   }

   public static Path[] download(
      com.moonsworth.lunar.RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI var0,
      com.moonsworth.lunar.ichor.ORHIICHHOORORCHROCCICIIICCRHHI var1,
      @Nullable String var2,
      Path var3,
      OROIHROHIRIOOOCCICOOOICHRCOCHI var4
   ) {
      Path var5 = com.moonsworth.lunar.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.getMinecraftFolder().resolve("libraries");
      String[] var6 = var0.mavenIds(var2);
      Path[] var7 = new Path[var6.length];
      URL[] var8 = Arrays.stream(var6).map(var1x -> {
         try {
            return com.moonsworth.lunar.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.download(var1x, var5).toUri().toURL();
         } catch (FileNotFoundException | MalformedURLException var3x) {
            throw new RuntimeException(var3x);
         }
      }).toList().toArray(new URL[0]);

      for (URL var12 : var8) {
         var4.addURL(var12);
      }

      Thread.currentThread().setContextClassLoader(var4);

      try {
         try (com.moonsworth.lunar.ichor.CRRCORCHIOCRROCCCHRORCOORCCRCI var17 = new com.moonsworth.lunar.ichor.CRRCORCHIOCRROCCCHRORCOORCCRCI(
               List.of(var0), var1, var4
            )) {
            for (int var18 = 0; var18 < var6.length; var18++) {
               String var19 = var6[var18];
               Path var20 = com.moonsworth.lunar.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.download(var19, var5);
               if (var20 == null) {
                  throw new IllegalStateException("Couldn't download " + var19);
               }

               Path var13 = var3.resolve(var19.replaceAll("[:.-]+", "_") + "-lunar-" + var0.getTransformerVersion() + ".jar");
               var7[var18] = var13;
               if (Files.isRegularFile(var20)) {
                  if (Files.exists(var13)) {
                     if (OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IHHIHHCRHRRICOORHOOHRIHRHICRRH(var13)) {
                        continue;
                     }

                     LOGGER.warn("Existing transformed output '%s' is corrupt, deleting", var13.getFileName());
                  }

                  var17.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var20, var13, var4);
               }
            }
         }

         return var7;
      } catch (Exception var16) {
         throw new IllegalStateException("Failed to download and transform library " + var0.name() + " " + var2, var16);
      }
   }

   public static List<Path> download(com.moonsworth.lunar.ichor.ORHIICHHOORORCHROCCICIIICCRHHI var0, Map<String, String> var1, Path var2) {
      try {
         Files.createDirectories(var2);
         OROIHROHIRIOOOCCICOOOICHRCOCHI var3 = (OROIHROHIRIOOOCCICOOOICHRCOCHI)com.moonsworth.lunar.RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI.class
            .getClassLoader();
         HashSet var4 = new HashSet();

         try {
            ServiceLoader.load(com.moonsworth.lunar.RORCHCRHRCIRHCHROIRCOCCICRHOIR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.class, var3)
               .iterator()
               .forEachRemaining(var1x -> var4.addAll(Arrays.asList(var1x.RHCIRCIHHHIORORHORCHCOIHCRHRHR())));
         } catch (ServiceConfigurationError var6) {
            throw new ServiceConfigurationError(
               "Failed to find PreLaunchLibraryRequests! PreLaunchLibrary is loaded in "
                  + var3.getName()
                  + " and PreLaunchLibraryRequest is loaded in "
                  + com.moonsworth.lunar.RORCHCRHRCIRHCHROIRCOCCICRHOIR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.class.getClassLoader().getName()
                  + " (they should be the same).",
               var6
            );
         }

         return var4.isEmpty() ? List.of() : var4.stream().flatMap(var4x -> {
            Path[] var5 = download(var4x, var0, (String)var1.get(var4x.name()), var2, var3);
            return Stream.of(var5);
         }).collect(Collectors.toList());
      } catch (Throwable var7) {
         throw var7;
      }
   }

   @OCHHHRRCORHOOIICIROCOCIORICCOH
   public static record RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
      private final String mcVersionName;
      private final Path mxCacheDir;
      private final Path classpathDir;
      private final Path overridesDir;
      private final Path extraLibsDir;

      public RHCIRCIHHHIORORHORCHCOIHCRHRHR(String var1, Path var2, Path var3, Path var4, Path var5) {
         this.mcVersionName = var1;
         this.mxCacheDir = var2;
         this.classpathDir = var3;
         this.overridesDir = var4;
         this.extraLibsDir = var5;
      }
   }
}
