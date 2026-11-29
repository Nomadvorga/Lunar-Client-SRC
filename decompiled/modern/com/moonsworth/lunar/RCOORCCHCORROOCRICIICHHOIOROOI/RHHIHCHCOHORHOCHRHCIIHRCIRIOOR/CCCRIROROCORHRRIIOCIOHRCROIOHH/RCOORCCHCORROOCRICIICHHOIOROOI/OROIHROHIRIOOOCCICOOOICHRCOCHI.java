package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI;

import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.io.File;
import java.nio.file.Path;
import java.util.Optional;
import javax.annotation.Nullable;
import net.minecraft.DetectedVersion;
import net.minecraft.WorldVersion;
import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.PackLocationInfo;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.PathPackResources;
import net.minecraft.server.packs.metadata.MetadataSectionSerializer;
import net.minecraft.server.packs.metadata.MetadataSectionType_v1_21_4;
import net.minecraft.server.packs.metadata.pack.PackMetadataSection;
import net.minecraft.server.packs.metadata.pack.PackMetadataSectionSerializer;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraft.util.InclusiveRange;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 15
)
public class OROIHROHIRIOOOCCICOOOICHRCOCHI extends PathPackResources {
   public static final String HHOCIOOCOCCHHCORCCRROOOIOROIIR = "lunar";
   public static final String OCORICHHOCHCICROCCHOOIIIIIOCCC = "lunar-jit";
   public static final String HCROOCIHORCHOIIHOIHROOORIRRIRC = "lunar-emoji";
   public static OROIHROHIRIOOOCCICOOOICHRCOCHI OHIHIOOHHOOROIROIHRCCIHHHIRIHR;
   public final String CHRRCORHIICCOIROOHHCCRIIHICRII;
   public final String ORHHRIHCHHRHOCRROICRROIRRCHIRR;
   public final String IHOIHRIHROHOHOIIICHRIOCIOOCCCI;

   public static OROIHROHIRIOOOCCICOOOICHRCOCHI OROIHROHIRIOOOCCICOOOICHRCOCHI(String var0, String var1, String var2, File var3) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22
         ? new OROIHROHIRIOOOCCICOOOICHRCOCHI(var0, var1, var2, var3.toPath(), true)
         : new OROIHROHIRIOOOCCICOOOICHRCOCHI(var0, var1, var2, var3.toPath());
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 21
   )
   private OROIHROHIRIOOOCCICOOOICHRCOCHI(String var1, String var2, String var3, Path var4) {
      super("lunar", var4, true);
      this.CHRRCORHIICCOIROOHHCCRIIHICRII = var1;
      this.ORHHRIHCHHRHOCRROICRROIRRCHIRR = var2;
      this.IHOIHRIHROHOHOIIICHRIOCIOOCCCI = var3;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22
   )
   private OROIHROHIRIOOOCCICOOOICHRCOCHI(String var1, String var2, String var3, Path var4, boolean var5) {
      super(PackLocationInfo.newInstance(var2, Component.literal$v1_19_pre(var1), PackSource.BUILT_IN, Optional.empty()), var4);
      this.CHRRCORHIICCOIROOHHCCRIIHICRII = var1;
      this.ORHHRIHCHHRHOCRROICRROIRRCHIRR = var2;
      this.IHOIHRIHROHOHOIIICHRIOCIOOCCCI = var3;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 27
   )
   @Nullable
   public <T> T getMetadataSection$v1_16_1(MetadataSectionSerializer<T> var1) {
      return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 27
   )
   public <T> T RHCIRCIHHHIORORHORCHCOIHCRHRHR(MetadataSectionSerializer<T> var1) {
      Component var2 = CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIHCRCOOCCCCHHHOIHRICHRRIHCRHI().HOHCICRCRCCOIHRHIRCRROIORCCHII(this.IHOIHRIHROHOHOIIICHRIOCIOOCCCI);
      int var3 = CRCRICRRRCOCCIOIICCCORRHHIROHH();
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 18 && var1 instanceof PackMetadataSectionSerializer) {
         return (T)PackMetadataSection.newInstance$v1_16_1(var2, var3);
      } else {
         return (T)(OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19 && var1 == PackMetadataSection.TYPE$v1_19_3
            ? PackMetadataSection.newInstance$v1_20_2(var2, var3, Optional.empty())
            : null);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 28
   )
   @Nullable
   public <T> T getMetadataSection(MetadataSectionType_v1_21_4<T> var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 32 && var1 == PackMetadataSection.TYPE$v1_21_4) {
         Component var4 = CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIHCRCOOCCCCHHHOIHRICHRRIHCRHI().HOHCICRCRCCOIHRHIRCRROIORCCHII(this.IHOIHRIHROHOHOIIICHRIOCIOOCCCI);
         int var3 = CRCRICRRRCOCCIOIICCCORRHHIROHH();
         return (T)PackMetadataSection.newInstance$v1_20_2(var4, var3, Optional.empty());
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33 && var1 == PackMetadataSection.CLIENT_TYPE$v1_21_9) {
         Component var2 = CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIHCRCOOCCCCHHHOIHRICHRRIHCRHI().HOHCICRCRCCOIHRHIRCRROIORCCHII(this.IHOIHRIHROHOHOIIICHRIOCIOOCCCI);
         return (T)PackMetadataSection.newInstance$v1_21_9(
            var2, InclusiveRange.newInstance$v1_20_2(DetectedVersion.createBuiltIn$v1_21_9("lunar", "lunar").packVersion$v1_21_9(PackType.CLIENT_RESOURCES))
         );
      } else {
         return null;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   public static int CRCRICRRRCOCCIOIICCCORRHHIROHH() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         DetectedVersion var0;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 10) {
            var0 = (DetectedVersion)DetectedVersion.tryDetectVersion$v1_18_1();
         } else {
            var0 = (DetectedVersion)DetectedVersion.tryDetectVersion$v1_16_1();
         }

         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30
            ? ((WorldVersion)var0).packVersion$v1_21_6(PackType.CLIENT_RESOURCES)
            : var0.resourcePackVersion$v1_17_0;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 7) {
         return 6;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 6) {
         return 5;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 4) {
         return 3;
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 2 ? 2 : 1;
      }
   }

   public static boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(Pack var0) {
      return "lunar".equals(var0.getId()) || "lunar-jit".equals(var0.getId()) || "lunar-emoji".equals(var0.getId());
   }
}
