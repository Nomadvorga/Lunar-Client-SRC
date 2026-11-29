package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCHHHRRCORHOOIICIROCOCIORICCOH;
import com.moonsworth.lunar.client.util.CRORHCOICCROICICCIOHROHOCIROOR;
import com.moonsworth.lunar.client.util.ICRCIICHCHRORCHIHHCRCCICRIIOII;
import java.io.InputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.FilePackResources;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.FilePackResources.SharedZipFileAccess;
import net.minecraft.server.packs.PackResources.ResourceOutput;
import net.minecraft.server.packs.resources.IoSupplier;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({FilePackResources.class})
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Shadow
   @Final
   public SharedZipFileAccess zipFileAccess$v1_20_2;

   @Shadow
   public abstract String addPrefix$v1_20_2(String var1);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15
   )
   @Inject(
      method = {"getResource$v1_19_3(Ljava/lang/String;)Lnet/minecraft/server/packs/resources/IoSupplier;"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$getResource(String var1, CallbackInfoReturnable<IoSupplier<InputStream>> var2) {
      if (!ICRCIICHCHRORCHIHHCRCCICRIIOII.CHOCCIOCIHIIIRCCCCHCOCICRHIICH(var1)) {
         var2.setReturnValue(null);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @Inject(
      method = {"listResources$v1_19_3"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$fastListResources(PackType var1, String var2, String var3, ResourceOutput var4, CallbackInfo var5) {
      if (CRORHCOICCROICICCIOHROHOCIROOR.CHCRRROROCIHHCHHORHIHIIOCIHIIO()) {
         if (this.zipFileAccess$v1_20_2 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI var6
            )
          {
            ZipEntry[] var15 = var6.lunar$sortedEntries();
            if (var15 != null) {
               var5.cancel();
               ZipFile var8 = ((OCHHHRRCORHOOIICIROCOCIORICCOH)this.zipFileAccess$v1_20_2).bridge$getOrCreateZipFile();
               if (var8 != null) {
                  String var9 = this.addPrefix$v1_20_2(var1.getDirectory() + "/" + var2 + "/");
                  String var10 = var9 + var3 + "/";

                  for (int var11 = lunar$lowerBound(var15, var10); var11 < var15.length; var11++) {
                     String var12 = var15[var11].getName();
                     if (!var12.startsWith(var10)) {
                        break;
                     }

                     String var13 = var12.substring(var9.length());
                     Identifier var14 = Identifier.tryBuild$v1_19_pre(var2, var13);
                     if (var14 != null) {
                        var4.accept(var14, IoSupplier.create(var8, var15[var11]));
                     } else {
                        FilePackResources.LOGGER$v1_19_pre.warn("Invalid path in datapack: {}:{}, ignoring", var2, var13);
                     }
                  }
               }
            }
         }
      }
   }

   @Unique
   private static int lunar$lowerBound(ZipEntry[] var0, String var1) {
      int var2 = 0;
      int var3 = var0.length;

      while (var2 < var3) {
         int var4 = var2 + var3 >>> 1;
         if (var0[var4].getName().compareTo(var1) < 0) {
            var2 = var4 + 1;
         } else {
            var3 = var4;
         }
      }

      return var2;
   }
}
