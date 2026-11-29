package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI;

import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.io.File;
import javax.annotation.Nullable;
import net.minecraft.DetectedVersion;
import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.FolderPackResources;
import net.minecraft.server.packs.metadata.MetadataSectionSerializer;
import net.minecraft.server.packs.metadata.pack.PackMetadataSection;
import net.minecraft.server.packs.metadata.pack.PackMetadataSectionSerializer;
import net.minecraft.server.packs.repository.Pack;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 14
)
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends FolderPackResources {
   public static final String HOCOHIHHCORRHIIIRRORCHOOCOHIOI = "lunar";
   public static final String IRCICHICCIIHORRHIROOHOCIIOOOOH = "lunar-jit";
   public static final String ICIROCROCCRHIICORRIRRRIOIICCHR = "lunar-emoji";
   public static RHCIRCIHHHIORORHORCHCOIHCRHRHR HCHRHROORHRIOCRRCHCICRRRHRIIOC;
   public final String RCRRCOOOICIHICHIRRHRHHRHRIRRHH;
   public final String CRCIOHCOIOCRHHRHHIIOCHHROIHORO;
   public final String RHHCIORRICROHICCOIRCROCCCIOIOC;

   public static RHCIRCIHHHIORORHORCHCOIHCRHRHR RHCIRCIHHHIORORHORCHCOIHCRHRHR(String var0, String var1, String var2, File var3) {
      return new RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1, var2, var3);
   }

   private RHCIRCIHHHIORORHORCHCOIHCRHRHR(String var1, String var2, String var3, File var4) {
      super(var4);
      this.RCRRCOOOICIHICHIRRHRHHRHRIRRHH = var1;
      this.CRCIOHCOIOCRHHRHHIIOCHHROIHORO = var2;
      this.RHHCIORRICROHICCOIRCROCCCIOIOC = var3;
   }

   @Nullable
   public <T> T getMetadataSection$v1_16_1(MetadataSectionSerializer<T> var1) {
      return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1);
   }

   public <T> T RHCIRCIHHHIORORHORCHCOIHCRHRHR(MetadataSectionSerializer<T> var1) {
      Component var2 = CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIHCRCOOCCCCHHHOIHRICHRRIHCRHI().HOHCICRCRCCOIHRHIRCRROIORCCHII(this.RHHCIORRICROHICCOIRCROCCCIOIOC);
      int var3 = CRCRICRRRCOCCIOIICCCORRHHIROHH();
      return (T)(var1 instanceof PackMetadataSectionSerializer ? PackMetadataSection.newInstance$v1_16_1(var2, var3) : null);
   }

   public static int CRCRICRRRCOCCIOIICCCORRHHIROHH() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         DetectedVersion var0;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 10) {
            var0 = (DetectedVersion)DetectedVersion.tryDetectVersion$v1_18_1();
         } else {
            var0 = (DetectedVersion)DetectedVersion.tryDetectVersion$v1_16_1();
         }

         return var0.resourcePackVersion$v1_17_0;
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
