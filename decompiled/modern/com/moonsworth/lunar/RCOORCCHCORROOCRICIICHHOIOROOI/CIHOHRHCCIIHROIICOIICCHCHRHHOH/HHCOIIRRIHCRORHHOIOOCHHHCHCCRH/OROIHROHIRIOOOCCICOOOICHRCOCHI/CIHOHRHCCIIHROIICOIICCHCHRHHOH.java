package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.mojang.blaze3d.platform.NativeImage;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import java.awt.image.BufferedImage;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.Optional;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.FilePackResources;
import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.FilePackResources.SharedZipFileAccess;
import net.minecraft.server.packs.resources.IoSupplier;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 40
)
@Mixin({FilePackResources.class})
public abstract class CIHOHRHCCIIHROIICOIICCHCHRHHOH
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR,
   PackResources {
   @Shadow
   @Final
   public SharedZipFileAccess zipFileAccess$v1_20_2;

   @Shadow
   public abstract void close();

   @Shadow
   public abstract IoSupplier<InputStream> getRootResource$v1_19_3(String... var1);

   public InputStream bridge$getInputStream(RROHRHCCHOHRRRCIOHHIICIRHRICCC var1) {
      IoSupplier var2 = this.getResource$v1_19_3(PackType.CLIENT_RESOURCES, (Identifier)var1);
      if (var2 == null) {
         throw new IOException("Couldn't find resource " + var1.bridge$getDomain() + ":" + var1.bridge$getPath());
      } else {
         return (InputStream)var2.get();
      }
   }

   public Optional<BufferedImage> bridge$getPackImage() {
      try {
         try {
            InputStream var1 = null;
            IoSupplier var2 = this.getRootResource$v1_19_3("pack.png");
            if (var2 != null) {
               var1 = (InputStream)var2.get();
            }

            if (var1 == null) {
               return Optional.empty();
            } else {
               com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI var3 = null;

               Optional var5;
               try {
                  var3 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI)NativeImage.read(
                     var1
                  );
                  BufferedImage var4 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCHHRCIHCOHRRRRHCHRCCCROHICHIR()
                     .OROIHROHIRIOOOCCICOOOICHRCOCHI(var3);
                  var3.bridge$close();
                  var3 = null;
                  var5 = Optional.ofNullable(var4);
               } catch (Exception var11) {
                  if (var3 != null) {
                     var3.bridge$close();
                  }

                  return Optional.empty();
               } finally {
                  var1.close();
               }

               return var5;
            }
         } catch (FileNotFoundException var13) {
            return Optional.empty();
         }
      } catch (Throwable var14) {
         throw var14;
      }
   }

   public void bridge$close() {
      this.close();
   }

   public String bridge$getPackName() {
      return ((FilePackResources)this).location().id();
   }

   public boolean bridge$hasPath(String var1) {
      ZipFile var2 = ((OCHHHRRCORHOOIICIROCOCIORICCOH)this.zipFileAccess$v1_20_2).bridge$getOrCreateZipFile();
      Enumeration var3 = var2.entries();

      while (var3.hasMoreElements()) {
         if (((ZipEntry)var3.nextElement()).getName().startsWith(var1)) {
            return true;
         }
      }

      return false;
   }
}
