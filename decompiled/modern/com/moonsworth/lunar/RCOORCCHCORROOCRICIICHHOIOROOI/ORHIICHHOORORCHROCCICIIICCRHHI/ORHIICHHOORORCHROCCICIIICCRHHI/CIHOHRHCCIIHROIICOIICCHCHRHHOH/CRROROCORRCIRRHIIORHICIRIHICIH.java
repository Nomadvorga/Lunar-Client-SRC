package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.google.common.base.Stopwatch;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.moonsworth.lunar.client.util.HCOOROHOIIOIHHCIIHCICROROOOHRH;
import com.moonsworth.lunar.client.util.ICRCIICHCHRORCHIHHCRCCICRIIOII;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.io.File;
import joptsimple.OptionParser;
import joptsimple.OptionSet;
import joptsimple.OptionSpec;
import net.minecraft.client.Minecraft;
import net.minecraft.client.main.GameConfig;
import net.minecraft.client.main.Main;
import net.minecraft.client.main.GameConfig.QuickPlayData;
import net.minecraft.client.main.GameConfig.QuickPlayVariant;
import net.minecraft.client.main.GameConfig.ServerData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Group;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

@Mixin({Main.class})
public abstract class CRROROCORRCIRRHIIORHICIRIHICIH {
   @Unique
   private static OptionSpec<String> lunar$installationId;
   @Unique
   private static OptionSpec<String> lunar$overwolfMuid;
   @Unique
   private static OptionSpec<String> lunar$launcherVersion;
   @Unique
   private static OptionSpec<String> lunar$launcherFeatureFlags;
   @Unique
   private static OptionSpec<String> lunar$texturesDir;
   @Unique
   private static OptionSpec<String> lunar$jitDir;
   @Unique
   private static OptionSpec<String> lunar$sentryTraceId;
   @Unique
   private static OptionSpec<Integer> lunar$ipcPort;
   @Unique
   private static OptionSpec<String> lunar$uiDir;
   @Unique
   private static OptionSpec<String> lunar$webosrDir;
   @Unique
   private static OptionSpec<String> lunar$tournamentServer;
   @Unique
   private static OptionSpec<String> lunar$launchId;
   @Unique
   private static OptionSpec<String> lunar$canaryToken;
   @Unique
   private static OptionSpec<String> lunar$multiplayerAddress;
   @Unique
   private static OptionSpec<Integer> lunar$multiplayerPort;
   @Unique
   private static OptionSpec<String> lunar$modrinthModpackProjectId;
   @Unique
   private static OptionSpec<String> lunar$modrinthModpackVersionId;
   @Unique
   private static OptionSpec<String> lunar$curseforgeModpackModId;
   @Unique
   private static OptionSpec<String> lunar$curseforgeModpackFileId;

   @Redirect(
      method = {"run$v1_19_2", "main([Ljava/lang/String;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Ljoptsimple/OptionParser;parse([Ljava/lang/String;)Ljoptsimple/OptionSet;"
      )}
   )
   private static OptionSet lunar$main$parse(OptionParser var0, String... var1) {
      OptionSet var2 = var0.parse(var1);
      HCOOROHOIIOIHHCIIHCICROROOOHRH.RHIHCHCRCROCIHRCCCOORIOOCOHORH = (String)var2.valueOf(lunar$launcherVersion);
      HCOOROHOIIOIHHCIIHCICROROOOHRH.HRRHHCHICOHRCHCOCOIRRHOOOORHCR = (String)var2.valueOf(lunar$installationId);
      HCOOROHOIIOIHHCIIHCICROROOOHRH.CHOIORRCORIIRIORCHROOOCOOHHORC = (String)var2.valueOf(lunar$overwolfMuid);
      HCOOROHOIIOIHHCIIHCICROROOOHRH.HOOIOHIROHHOCRRRCHHHCOIRCCOOHH = (String)var2.valueOf(lunar$sentryTraceId);
      HCOOROHOIIOIHHCIIHCICROROOOHRH.RHHICOOIHIOOCCHRHOCRCHHCCHHCHR = (String)var2.valueOf(lunar$tournamentServer);
      HCOOROHOIIOIHHCIIHCICROROOOHRH.CCHHCHCHCROCCRCCRCOOIRCIIOHCHH = (String)var2.valueOf(lunar$modrinthModpackProjectId);
      HCOOROHOIIOIHHCIIHCICROROOOHRH.HRHRIICCICRHRHRICHRRCOIICHRROH = (String)var2.valueOf(lunar$modrinthModpackVersionId);
      HCOOROHOIIOIHHCIIHCICROROOOHRH.IROOCHCOROIOHOCOCIRHOCCOIOIIIR = (String)var2.valueOf(lunar$curseforgeModpackModId);
      HCOOROHOIIOIHHCIIHCICROROOOHRH.ROORCICIHICOHOIHCCOIOOICHHROCO = (String)var2.valueOf(lunar$curseforgeModpackFileId);
      HCOOROHOIIOIHHCIIHCICROROOOHRH.CHRCCOCCOCHOIOIRHOOHRCCIRHCORC = (String)var2.valueOf(lunar$launchId);
      HCOOROHOIIOIHHCIIHCICROROOOHRH.HCICHHHRICRCRCCHRRRHIOHRROHCIC = (String)var2.valueOf(lunar$canaryToken);
      String var3 = (String)var2.valueOf(lunar$launcherFeatureFlags);
      if (!var3.equals("not supplied")) {
         try {
            com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.registerFromJson(
               (JsonObject)new Gson().fromJson(var3, JsonObject.class)
            );
         } catch (Exception var12) {
            com.moonsworth.lunar.client.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var12, "StartupError");
         }
      }

      String var4 = (String)var2.valueOf(lunar$texturesDir);
      if (var4 != null) {
         File var5 = new File(var4);
         System.out.println("[Bridge] Found textures dir: " + var5.getAbsolutePath());
         ICRCIICHCHRORCHIHHCRCCICRIIOII.ORHIICHHOORORCHROCCICIIICCRHHI("lunar", var5.toPath());
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  "Lunar Cosmetics", "lunar", "Lunar Client cosmetics and assets", var5
               )
            );
         } else {
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  "Lunar Cosmetics", "lunar", "Lunar Client cosmetics and assets", var5
               )
            );
         }

         HCOOROHOIIOIHHCIIHCICROROOOHRH.OCIRIHIRCOIRRIHRICRIRCCRCOHHCC = var5;
      }

      String var13 = (String)var2.valueOf(lunar$jitDir);
      if (var13 != null) {
         File var6 = new File(var13);
         System.out.println("[Bridge] Found JIT dir: " + var6.getAbsolutePath());
         ICRCIICHCHRORCHIHHCRCCICRIIOII.ORHIICHHOORORCHROCCICIIICCRHHI("lunar-jit", var6.toPath());
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHIHIOOHHOOROIROIHRCCIHHHIRIHR = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
               "Lunar JIT Assets", "lunar-jit", "Lunar Client JIT assets", var6
            );
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHIHIOOHHOOROIROIHRCCIHHHIRIHR
            );
         } else {
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HCHRHROORHRIOCRRCHCICRRRHRIIOC = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               "Lunar JIT Assets", "lunar-jit", "Lunar Client JIT assets", var6
            );
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HCHRHROORHRIOCRRCHCICRRRHRIIOC
            );
         }

         HCOOROHOIIOIHHCIIHCICROROOOHRH.OCCCOHCCRICCCOORRHHIIRRHIIHHRO = var6;
      }

      File var14 = com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCOOCIHOCIOOOHCIIICCCCORCORRC();
      if (var14 != null) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  "Lunar Emoji", "lunar-emoji", "Lunar Client emoji font", var14
               )
            );
         } else {
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  "Lunar Emoji", "lunar-emoji", "Lunar Client emoji font", var14
               )
            );
         }
      }

      Integer var7 = (Integer)var2.valueOf(lunar$ipcPort);
      if (var7 != null) {
         System.out.println("[Bridge] Found IPC port: " + var7);
         HCOOROHOIIOIHHCIIHCICROROOOHRH.ICRIHOROOHHHRIRCRORHHHCORIRRCH = var7;
      }

      String var8 = (String)var2.valueOf(lunar$uiDir);
      if (var8 != null) {
         File var9 = new File(var8);
         System.out.println("[Bridge] Found ui dir: " + var9.getAbsolutePath());
         HCOOROHOIIOIHHCIIHCICROROOOHRH.HRIHCORICOIIRRROHOCCRRHIIOROOI = var9;
      }

      String var15 = (String)var2.valueOf(lunar$webosrDir);
      if (var15 != null) {
         File var10 = new File(var15);
         System.out.println("[Bridge] Found webosr dir: " + var10.getAbsolutePath());
         HCOOROHOIIOIHHCIIHCICROROOOHRH.CIIHOORIIHRICICOIRRCCRIRCCCRRI = var10;
         HCOOROHOIIOIHHCIIHCICROROOOHRH.RHHICOOIHIOOCCHRHOCRCHHCCHHCHR = (String)var2.valueOf(lunar$tournamentServer);
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 17) {
            String var16 = (String)var2.valueOf(lunar$multiplayerAddress);
            int var11 = (Integer)var2.valueOf(lunar$multiplayerPort);
            HCOOROHOIIOIHHCIIHCICROROOOHRH.CHOCCOIRHOCCRIOORCCIHOCOOOCIRC = var16 == null ? null : var16 + (var11 != 25565 ? ":" + var11 : "");
         }

         return var2;
      } else {
         throw new RuntimeException("webosrDir not found");
      }
   }

   @Redirect(
      method = {"run$v1_19_2", "main"},
      at = {@At(
         value = "NEW",
         target = "net/minecraft/client/Minecraft"
      )}
   )
   private static Minecraft lunar$main$minecraft(GameConfig var0) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 17) {
         QuickPlayData var1;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
            var1 = new QuickPlayData(null, QuickPlayVariant.DISABLED);
         } else {
            var1 = new QuickPlayData(null, null, null, null);
         }

         var0 = new GameConfig(var0.user, var0.display, var0.location, var0.game, var1);
      } else {
         HCOOROHOIIOIHHCIIHCICROROOOHRH.CHOCCOIRHOCCRIOORCCIHOCOOOCIRC = var0.server$v1_16_1.hostname == null
            ? null
            : var0.server$v1_16_1.hostname + (var0.server$v1_16_1.port != 25565 ? ":" + var0.server$v1_16_1.port : "");
         var0 = new GameConfig(var0.user, var0.display, var0.location, var0.game, new ServerData(null, 0));
      }

      return new Minecraft(var0);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 16
   )
   @Inject(
      method = {"main([Ljava/lang/String;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Ljoptsimple/OptionParser;allowsUnrecognizedOptions()V"
      )},
      locals = LocalCapture.CAPTURE_FAILHARD
   )
   @Group(
      name = "lunar.main.options",
      min = 1,
      max = 1
   )
   private static void lunar$main$options$v1_16(String[] var0, CallbackInfo var1, OptionParser var2) {
      lunar$main$options(var2);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24
   )
   @Inject(
      method = {"main([Ljava/lang/String;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Ljoptsimple/OptionParser;allowsUnrecognizedOptions()V"
      )},
      locals = LocalCapture.CAPTURE_FAILHARD
   )
   @Group(
      name = "lunar.main.options",
      min = 1,
      max = 1
   )
   private static void lunar$main$options$v1_21(String[] var0, CallbackInfo var1, OptionParser var2) {
      lunar$main$options(var2);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 23
   )
   @Inject(
      method = {"main([Ljava/lang/String;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Ljoptsimple/OptionParser;allowsUnrecognizedOptions()V"
      )},
      locals = LocalCapture.CAPTURE_FAILHARD
   )
   @Group(
      name = "lunar.main.options",
      min = 1,
      max = 1
   )
   private static void lunar$main$options$v1_20(String[] var0, CallbackInfo var1, Stopwatch var2, Stopwatch var3, OptionParser var4) {
      lunar$main$options(var4);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 14,
      max = 15
   )
   @Inject(
      method = {"run$v1_19_2"},
      at = {@At(
         value = "INVOKE",
         target = "Ljoptsimple/OptionParser;allowsUnrecognizedOptions()V"
      )},
      locals = LocalCapture.CAPTURE_FAILHARD
   )
   @Group(
      name = "lunar.main.options",
      min = 1,
      max = 1
   )
   private static void lunar$main$options$v1_19_2(String[] var0, boolean var1, CallbackInfo var2, OptionParser var3) {
      lunar$main$options(var3);
   }

   @Unique
   private static void lunar$main$options(OptionParser var0) {
      lunar$launcherFeatureFlags = var0.accepts("launcherFeatureFlags").withRequiredArg().defaultsTo("not supplied", new String[0]);
      lunar$launcherVersion = var0.accepts("launcherVersion").withRequiredArg().defaultsTo("not supplied", new String[0]);
      lunar$installationId = var0.accepts("installationId").withRequiredArg().defaultsTo("not supplied", new String[0]);
      lunar$overwolfMuid = var0.accepts("overwolfMuid").withRequiredArg().defaultsTo("not supplied", new String[0]);
      lunar$texturesDir = var0.accepts("texturesDir").withRequiredArg();
      lunar$jitDir = var0.accepts("jitDir").withRequiredArg();
      lunar$sentryTraceId = var0.accepts("sentryTraceId").withRequiredArg().defaultsTo("not supplied", new String[0]);
      lunar$ipcPort = var0.accepts("ipcPort").withOptionalArg().ofType(Integer.class);
      lunar$uiDir = var0.accepts("uiDir").withRequiredArg();
      lunar$webosrDir = var0.accepts("webosrDir").withRequiredArg();
      lunar$tournamentServer = var0.accepts("tournamentServer").withRequiredArg();
      lunar$modrinthModpackProjectId = var0.accepts("modrinthModpackProjectId").withRequiredArg().defaultsTo("not supplied", new String[0]);
      lunar$modrinthModpackVersionId = var0.accepts("modrinthModpackVersionId").withRequiredArg().defaultsTo("not supplied", new String[0]);
      lunar$curseforgeModpackModId = var0.accepts("curseforgeModpackModId").withRequiredArg().defaultsTo("not supplied", new String[0]);
      lunar$curseforgeModpackFileId = var0.accepts("curseforgeModpackFileId").withRequiredArg().defaultsTo("not supplied", new String[0]);
      lunar$launchId = var0.accepts("launchId").withRequiredArg().defaultsTo("not supplied", new String[0]);
      lunar$canaryToken = var0.accepts("canaryToken").withRequiredArg().defaultsTo("", new String[0]);
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 17) {
         lunar$multiplayerAddress = var0.accepts("server").withRequiredArg();
         lunar$multiplayerPort = var0.accepts("port").withRequiredArg().ofType(Integer.class).defaultsTo(25565, new Integer[0]);
      }
   }
}
