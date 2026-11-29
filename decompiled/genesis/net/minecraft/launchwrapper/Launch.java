package net.minecraft.launchwrapper;

import com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import com.moonsworth.lunar.ichor.api.IchorAPI;
import com.moonsworth.lunar.ichor.util.CRROROCORRCIRRHIIORHICIRIHICIH;
import com.moonsworth.lunar.ichor.util.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI;
import java.io.File;
import java.net.URL;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

@CRROROCORRCIRRHIIORHICIRIHICIH
public class Launch {
   private static final String GAME_DIRECTORY_OVERRIDE = System.getProperty("ichor.gameDirectory", null);
   @CRROROCORRCIRRHIIORHICIRIHICIH
   public static File minecraftHome = getMinecraftFolder().toFile();
   @CRROROCORRCIRRHIIORHICIRIHICIH
   public static File assetsDir = new File(minecraftHome, "assets");
   @CRROROCORRCIRRHIIORHICIRIHICIH
   public static Map<String, Object> blackboard = new HashMap<>();
   @CRROROCORRCIRRHIIORHICIRIHICIH
   public static LaunchClassLoader classLoader;
   public static final IRHHIIIRICCRCHHCHHIRHIIOOOIRRI ICHOR_LOGGER = IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.HHROIIORHHIIOIOIRCRRROCRHCHICH(Launch.class);
   public static ClassLoader ichor$parentClassLoader;
   public String profile;

   public Launch(ClassLoader var1) {
      ichor$parentClassLoader = var1;
      classLoader = new LaunchClassLoader(new URL[0], var1);
   }

   public void launch(String var1, File var2, File var3, String... var4) {
      try {
         List var5 = (List)blackboard.get("TweakClasses");
         List var6 = (List)blackboard.get("Tweaks");
         minecraftHome = var2;
         assetsDir = var3;
         var5.addAll(Arrays.asList(var4));
         HashSet var7 = new HashSet();
         ArrayList var8 = new ArrayList();

         boolean var9;
         do {
            var9 = false;
            Iterator var10 = var5.iterator();

            while (var10.hasNext()) {
               String var11 = (String)var10.next();
               if (!var7.add(var11)) {
                  var10.remove();
               } else {
                  Class var12 = Class.forName(var11, true, ichor$parentClassLoader);
                  var6.add((ITweaker)var12.getConstructor().newInstance());
                  var10.remove();
                  var9 = true;
               }
            }

            for (Iterator var16 = var6.iterator(); var16.hasNext(); var9 = true) {
               ITweaker var19 = (ITweaker)var16.next();
               var19.acceptOptions(new ArrayList<>(), minecraftHome, var3, var1);
               var19.injectIntoClassLoader(classLoader);
               var8.add(var19);
               var16.remove();
            }
         } while (var9);

         for (ITweaker var17 : var8) {
            var17.getLaunchArguments();
         }

         lateReselectModdedMixins();
         ICHOR_LOGGER.info("Finished LCL TweakClass setup. Currently there are " + classLoader.getTransformers().size() + " transformers");

         for (IClassTransformer var18 : classLoader.getTransformers()) {
            ICHOR_LOGGER.info("- %s", var18);
         }
      } catch (Throwable var13) {
         throw var13;
      }
   }

   private static void lateReselectModdedMixins() {
      ICHOR_LOGGER.info("Reselecting mixins");

      for (OROIHROHIRIOOOCCICOOOICHRCOCHI var1 : IchorAPI.getPipeline(classLoader.getParent())
         .orElseThrow()
         .RCHRRRCHHRCHHIICHHCOHICCOIIOIH()
         .IORHIRHCIHOCRIOCICCOIIHIHCHOCO()) {
         if ("MIXIN".equals(var1.OCHIRIOROIORCIIRICCICORCRRRORR().name())) {
            var1.IOROHHIIHHOIOHCIORIORHRHHRHHCH().reselectMixins();
         }
      }
   }

   public static Path getMinecraftFolder() {
      if (GAME_DIRECTORY_OVERRIDE != null) {
         return Paths.get(GAME_DIRECTORY_OVERRIDE);
      } else {
         String var0 = System.getProperty("os.name").toLowerCase(Locale.ROOT);
         if (var0.contains("win")) {
            return Paths.get(System.getenv("APPDATA"), ".minecraft");
         } else if (var0.contains("mac") || var0.contains("darwin")) {
            return Paths.get(System.getProperty("user.home"), "Library/Application Support/minecraft");
         } else if (var0.contains("linux")) {
            return Paths.get(System.getProperty("user.home"), ".minecraft/");
         } else {
            throw new RuntimeException("Failed to determine Minecraft directory for OS: " + var0);
         }
      }
   }

   public static void main(String[] var0) {
      String var1 = System.getProperty("sun.java.command");
      String[] var2 = var1.split(" ");
      String[] var3 = new String[var2.length - 1];
      System.arraycopy(var2, 1, var3, 0, var3.length);
      Class.forName("com.moonsworth.lunar.genesis.Genesis").getDeclaredMethod("main", String[].class).invoke(null, var3);
   }

   static {
      blackboard.put("TweakClasses", new ArrayList());
      blackboard.put("Tweaks", new ArrayList());
      blackboard.put("ArgumentList", new ArrayList());
   }
}
