package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.Enumeration;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.CompositePackResources;
import net.minecraft.server.packs.FilePackResources;
import net.minecraft.server.packs.FixedPathPackResources;
import net.minecraft.server.packs.FolderPackResources;
import net.minecraft.server.packs.OverlayedPackResources;
import net.minecraft.server.packs.PackMetadataResources;
import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.PathPackResources;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraft.server.packs.resources.IoSupplier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@Mixin({Pack.class})
public abstract class RHHIHCHCOHORHOCHRHCIIHRCIRIOOR
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR {
   @Shadow
   public abstract Component getTitle();

   @Shadow
   public abstract PackResources open$v1_16_1();

   @Shadow
   public abstract Component getDescription();

   @Shadow
   public abstract String getId();

   @Shadow
   public abstract PackSource getPackSource();

   @Shadow
   public abstract Stream<PackResources> open$v26_3();

   public boolean bridge$isVanillaPack() {
      return this.getId().equals("vanilla");
   }

   public boolean bridge$isServerPack() {
      return this.getPackSource() == PackSource.SERVER;
   }

   public InputStream bridge$getInputStream(RROHRHCCHOHRRRCIOHHIICIRHRICCC var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         return this.open$v26_3()
            .map(
               var1x -> {
                  try {
                     if (var1x instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var2x
                        )
                      {
                        return var2x.bridge$getInputStream(var1);
                     }

                     IoSupplier var3x = var1x.getResource$v1_19_3(PackType.CLIENT_RESOURCES, (Identifier)var1);
                     if (var3x != null) {
                        return (InputStream)var3x.get();
                     }
                  } catch (IOException var4) {
                  }

                  return null;
               }
            )
            .filter(Objects::nonNull)
            .findAny()
            .orElseThrow(() -> new NoSuchFileException(var1.toString()));
      } else {
         PackResources var2 = this.open$v1_16_1();
         if (var2 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var3
            )
          {
            return var3.bridge$getInputStream(var1);
         } else {
            return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 14
               ? var2.getResource$v1_16_1(PackType.CLIENT_RESOURCES, (Identifier)var1)
               : (InputStream)var2.getResource$v1_19_3(PackType.CLIENT_RESOURCES, (Identifier)var1).get();
         }
      }
   }

   public String bridge$getPackName() {
      return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
         this.getTitle()
      );
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getDescription() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.getDescription();
   }

   public Optional<BufferedImage> bridge$getPackImage() {
      try {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
            List var14 = this.open$v26_3().toList();

            Optional var15;
            try {
               var15 = var14.stream()
                  .filter(
                     var0 -> var0 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR
                  )
                  .map(
                     var0 -> ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var0)
                           .bridge$getPackImage()
                  )
                  .filter(Optional::isPresent)
                  .findAny()
                  .orElse(Optional.empty());
            } finally {
               var14.forEach(var0 -> ((PackMetadataResources)var0).close());
            }

            return var15;
         } else {
            PackResources var1 = this.open$v1_16_1();

            Optional var3;
            try {
               if (!(
                  var1 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var2
               )) {
                  return Optional.empty();
               }

               var3 = var2.bridge$getPackImage();
            } finally {
               var1.close$v1_16_1();
            }

            return var3;
         }
      } catch (Throwable var13) {
         throw var13;
      }
   }

   public boolean bridge$hasPath(String var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         List var12 = this.open$v26_3().toList();

         boolean var13;
         try {
            var13 = var12.stream().map(var2x -> this.bridge$hasPath(var2x, var1)).filter(var0 -> var0).findAny().orElse(false);
         } finally {
            var12.forEach(var0 -> ((PackMetadataResources)var0).close());
         }

         return var13;
      } else {
         PackResources var2 = this.open$v1_16_1();

         boolean var3;
         try {
            var3 = this.bridge$hasPath(var2, var1);
         } finally {
            var2.close$v1_16_1();
         }

         return var3;
      }
   }

   @Unique
   private boolean bridge$hasPath(PackResources var1, String var2) {
      if (var1 instanceof FilePackResources var3) {
         ZipFile var9;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION > 18) {
            var9 = ((OCHHHRRCORHOOIICIROCOCIORICCOH)var3.zipFileAccess$v1_20_2).bridge$getOrCreateZipFile();
         } else {
            var9 = ((ORHIICHHOORORCHROCCICIIICCRHHI)var3).bridge$getOrCreateZipFile$v1_16_1();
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

   public boolean bridge$isLunarPack() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15
         ? com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            (Pack)this
         )
         : com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            (Pack)this
         );
   }
}
