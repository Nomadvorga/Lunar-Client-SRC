package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.moonsworth.lunar.client.CIICOCHROOOORCCICIOIOHIOCCROHR.RORCHCRHRCIRHCHROIRCOCCICRHOIR;
import com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CRHHIICHIHHRROHRRHCORCOHRCHCIO;
import com.moonsworth.lunar.client.util.CRORHCOICCROICICCIOHROHOCIROOR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import net.minecraft.server.packs.FilePackResources.SharedZipFileAccess;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 35
)
@Mixin({SharedZipFileAccess.class})
public abstract class CCCRIROROCORHRRIIOCIOHRCROIOHH
   implements com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI {
   @Shadow
   @Final
   public File file;
   @Unique
   @Nullable
   private ZipEntry[] lunar$sortedEntries;

   @Shadow
   public abstract ZipFile getOrCreateZipFile();

   @Unique
   @Nullable
   @Override
   public ZipEntry[] lunar$sortedEntries() {
      ZipEntry[] var1 = this.lunar$sortedEntries;
      if (var1 != null) {
         return var1;
      } else {
         ZipFile var2 = this.getOrCreateZipFile();
         if (var2 == null) {
            return null;
         } else {
            ArrayList var3 = new ArrayList(var2.size());
            Enumeration var4 = var2.entries();

            while (var4.hasMoreElements()) {
               ZipEntry var5 = (ZipEntry)var4.nextElement();
               if (!var5.isDirectory()) {
                  var3.add(var5);
               }
            }

            ZipEntry[] var6 = var3.toArray(new ZipEntry[0]);
            Arrays.sort(var6, Comparator.comparing(ZipEntry::getName));
            return this.lunar$sortedEntries = var6;
         }
      }
   }

   @Redirect(
      method = {"getOrCreateZipFile"},
      at = {@At(
         value = "NEW",
         target = "(Ljava/io/File;)Ljava/util/zip/ZipFile;"
      )}
   )
   private ZipFile lunar$createConcurrentZipFile(File var1) {
      try {
         if (CRORHCOICCROICICCIOHROHOCIROOR.CHCRRROROCIHHCHHORHIHIIOCIHIIO() && var1.length() <= 524288000L && this.lunar$isFasterPackLoadingEnabled()) {
            return new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var1
            );
         }
      } catch (Exception var3) {
         if (!com.moonsworth.lunar.client.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CHRCHROHHHIIRHRROCCHIRCRROHRRC) {
            com.moonsworth.lunar.client.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI(
               "Unable to properly read ZipFile: " + var3.getMessage(), new Object[0]
            );
         }
      }

      return new ZipFile(var1);
   }

   @Unique
   private boolean lunar$isFasterPackLoadingEnabled() {
      com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH();
      if (var1 == null) {
         return true;
      } else {
         CRHHIICHIHHRROHRRHCORCOHRCHCIO var2 = var1.ROCCICOIOROCHIRHCCHOIRIIHOHOOI();
         if (var2 == null) {
            return true;
         } else {
            com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH var3 = var2.CCCIIOORRCHHIHRHCOHICHIHOIHRRH();
            if (var3 == null) {
               return true;
            } else {
               RORCHCRHRCIRHCHROIRCOCCICRHOIR var4 = var3.IHRRCCRCHHIOHORIRIROCHHIRHCCRC();
               if (var4 == null) {
                  return true;
               } else {
                  Boolean var5 = (Boolean)var4.get();
                  return var5 == null || var5;
               }
            }
         }
      }
   }

   @Inject(
      method = {"close"},
      at = {@At("HEAD")}
   )
   private void lunar$clearIndexOnClose(CallbackInfo var1) {
      this.lunar$cleanIndexedEntries();
   }

   @Override
   public void lunar$cleanIndexedEntries() {
      this.lunar$sortedEntries = null;
   }
}
