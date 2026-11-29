package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.mojang.blaze3d.platform.NativeImage;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Path;
import java.util.Enumeration;
import java.util.Optional;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.AbstractPackResources;
import net.minecraft.server.packs.CompositePackResources;
import net.minecraft.server.packs.FilePackResources;
import net.minecraft.server.packs.FolderPackResources;
import net.minecraft.server.packs.PackLocationInfo;
import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.PathPackResources;
import net.minecraft.server.packs.resources.IoSupplier;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 39
)
@Mixin({AbstractPackResources.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR,
   PackResources {
   @Final
   @Shadow
   public String name$v1_19_3;
   @Final
   @Shadow
   public PackLocationInfo location$v1_20_5;

   @Shadow
   @NotNull
   public abstract InputStream getResource$v1_16_1(PackType var1, Identifier var2);

   @Shadow
   public abstract String getName$v1_16_1();

   public InputStream bridge$getInputStream(RROHRHCCHOHRRRCIOHHIICIRHRICCC var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
         IoSupplier var2 = this.getResource$v1_19_3(PackType.CLIENT_RESOURCES, (Identifier)var1);
         if (var2 == null) {
            throw new IOException("Couldn't find resource " + var1.bridge$getDomain() + ":" + var1.bridge$getPath());
         } else {
            return (InputStream)var2.get();
         }
      } else {
         return this.getResource$v1_16_1(PackType.CLIENT_RESOURCES, (Identifier)var1);
      }
   }

   public Optional<BufferedImage> bridge$getPackImage() {
      try {
         try {
            InputStream var1 = null;
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
               IoSupplier var2 = this.getRootResource$v1_19_3(new String[]{"pack.png"});
               if (var2 != null) {
                  var1 = (InputStream)var2.get();
               }
            } else {
               var1 = this.getRootResource$v1_16_1("pack.png");
            }

            if (var1 == null) {
               return Optional.empty();
            } else {
               com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI var14 = null;

               Optional var4;
               try {
                  var14 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI)NativeImage.read(
                     var1
                  );
                  BufferedImage var3 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCHHRCIHCOHRRRRHCHRCCCROHICHIR()
                     .OROIHROHIRIOOOCCICOOOICHRCOCHI(var14);
                  var14.bridge$close();
                  var14 = null;
                  var4 = Optional.ofNullable(var3);
               } catch (Exception var10) {
                  if (var14 != null) {
                     var14.bridge$close();
                  }

                  return Optional.empty();
               } finally {
                  var1.close();
               }

               return var4;
            }
         } catch (FileNotFoundException var12) {
            return Optional.empty();
         }
      } catch (Throwable var13) {
         throw var13;
      }
   }

   public void bridge$close() {
      this.close$v1_16_1();
   }

   public String bridge$getPackName() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         return this.location$v1_20_5.id();
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15 ? this.name$v1_19_3 : this.getName$v1_16_1();
      }
   }

   public boolean bridge$hasPath(String var1) {
      return this.bridge$hasPath(this, var1);
   }

   @Unique
   private boolean bridge$hasPath(PackResources var1, String var2) {
      if (var1 instanceof FilePackResources var3) {
         ZipFile var7;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION > 18) {
            var7 = ((OCHHHRRCORHOOIICIROCOCIORICCOH)var3.zipFileAccess$v1_20_2).bridge$getOrCreateZipFile();
         } else {
            var7 = ((ORHIICHHOORORCHROCCICIIICCRHHI)var3).bridge$getOrCreateZipFile$v1_16_1();
         }

         Enumeration var8 = var7.entries();

         while (var8.hasMoreElements()) {
            if (((ZipEntry)var8.nextElement()).getName().startsWith(var2)) {
               return true;
            }
         }
      } else {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 14 && var1 instanceof FolderPackResources var4) {
            Path var11 = var4.file$v1_16_1.toPath();
            return new File(var11.toFile(), var2).exists();
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15 && var1 instanceof PathPackResources var5) {
            Path var10 = var5.root;
            return new File(var10.toFile(), var2).exists();
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19 && var1 instanceof CompositePackResources var6) {
            for (PackResources var12 : var6.packResourcesStack) {
               if (this.bridge$hasPath(var12, var2)) {
                  return true;
               }
            }
         }
      }

      return false;
   }
}
