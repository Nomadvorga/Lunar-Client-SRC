package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.InputStream;
import java.nio.file.Path;
import java.util.Enumeration;
import java.util.Optional;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import net.minecraft.client.resources.PackResourcesAdapterV4;
import net.minecraft.server.packs.CompositePackResources;
import net.minecraft.server.packs.FilePackResources;
import net.minecraft.server.packs.FixedPathPackResources;
import net.minecraft.server.packs.FolderPackResources;
import net.minecraft.server.packs.OverlayedPackResources;
import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.PathPackResources;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 14
)
@Mixin({PackResourcesAdapterV4.class})
public class RHHIHCHCOHORHOCHRHCIIHRCIRIOOR
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR {
   @Final
   @Shadow
   public PackResources pack;

   public InputStream bridge$getInputStream(RROHRHCCHOHRRRCIOHHIICIRHRICCC var1) {
      return ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)this.pack)
         .bridge$getInputStream(var1);
   }

   public String bridge$getPackName() {
      return ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)this.pack)
         .bridge$getPackName();
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getDescription() {
      return ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)this.pack)
         .bridge$getDescription();
   }

   public Optional<BufferedImage> bridge$getPackImage() {
      return ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)this.pack)
         .bridge$getPackImage();
   }

   public boolean bridge$hasPath(String var1) {
      return this.bridge$hasPath(this.pack, var1);
   }

   @Unique
   private boolean bridge$hasPath(PackResources var1, String var2) {
      if (var1 instanceof FilePackResources var3) {
         ZipFile var9;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION > 18) {
            var9 = ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCHHHRRCORHOOIICIROCOCIORICCOH)var3.zipFileAccess$v1_20_2)
               .bridge$getOrCreateZipFile();
         } else {
            var9 = ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI)var3)
               .bridge$getOrCreateZipFile$v1_16_1();
         }

         Enumeration var10 = var9.entries();

         while (var10.hasMoreElements()) {
            if (((ZipEntry)var10.nextElement()).getName().startsWith(var2)) {
               return true;
            }
         }
      } else {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 14 && var1 instanceof FolderPackResources var4) {
            Path var15 = var4.file$v1_16_1.toPath();
            return new File(var15.toFile(), var2).exists();
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15 && var1 instanceof PathPackResources var5) {
            Path var14 = var5.root;
            return new File(var14.toFile(), var2).exists();
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19 && OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 39 && var1 instanceof CompositePackResources var6) {
            for (PackResources var18 : var6.packResourcesStack) {
               if (this.bridge$hasPath(var18, var2)) {
                  return true;
               }
            }
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40 && var1 instanceof OverlayedPackResources var7) {
            for (PackResources var17 : var7.packResourcesStack) {
               if (this.bridge$hasPath(var17, var2)) {
                  return true;
               }
            }
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40 && var1 instanceof FixedPathPackResources var8) {
            for (Path var16 : var8.rootPaths) {
               if (new File(var16.toFile(), var2).exists()) {
                  return true;
               }
            }
         }
      }

      return false;
   }
}
