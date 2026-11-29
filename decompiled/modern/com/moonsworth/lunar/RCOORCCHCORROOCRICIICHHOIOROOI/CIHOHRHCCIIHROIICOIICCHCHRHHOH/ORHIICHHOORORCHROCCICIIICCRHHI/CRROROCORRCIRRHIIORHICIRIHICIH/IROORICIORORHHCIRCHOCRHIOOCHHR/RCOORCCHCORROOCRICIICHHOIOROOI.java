package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.IROORICIORORHHCIRCHOCRHIOOCHHR;

import com.google.common.net.MediaType;
import com.mojang.blaze3d.platform.NativeImage;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORIRROORIIOOHHOHRIHCCRRHIORIOI;
import com.moonsworth.lunar.client.util.CCHCIRIHRCIORCCICROORRCCRORRCC;
import com.moonsworth.lunar.client.util.CIICOCHROOOORCCICIOIOHIOCCROHR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.HttpTexture;
import net.minecraft.client.renderer.texture.SimpleTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.Util;
import org.apache.commons.io.FileUtils;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 27
)
@Mixin({HttpTexture.class})
public abstract class RCOORCCHCORROOCRICIICHHOIOROOI extends SimpleTexture implements ORIRROORIIOOHHOHRIHCCRRHIORIOI {
   @Shadow
   public boolean uploaded;
   @Shadow
   @Nullable
   public CompletableFuture<?> future;
   @Final
   @Shadow
   @Nullable
   public File file;
   @Final
   @Shadow
   public String urlString;
   @Final
   @Shadow
   public boolean processLegacySkin;
   @Unique
   private boolean actuallyUploadedToOpenGl = false;
   @Unique
   private CompletableFuture<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.CRRCORCHIOCRROCCCHRORCOORCCRCI> requestFuture;
   @Nullable
   private MediaType mimeType = null;

   @Shadow
   @Nullable
   public abstract NativeImage load(InputStream var1);

   @Shadow
   public abstract void loadCallback(NativeImage var1);

   @Shadow
   @Nullable
   public abstract NativeImage processLegacySkin$v1_17_0(NativeImage var1);

   @Shadow
   public static NativeImage processLegacySkin$v1_16_1(NativeImage var0) {
      return null;
   }

   public RCOORCCHCORROOCRICIICHHOIOROOI(Identifier var1) {
      super(var1);
   }

   @Unique
   private Executor bridge$backgroundExecutor() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
         return Util.backgroundExecutor$v1_21_2().service;
      } else {
         return (Executor)(OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 10 ? Util.backgroundExecutor$v1_18_1() : Util.backgroundExecutor$v1_16_1());
      }
   }

   @Inject(
      method = {"upload"},
      at = {@At("HEAD")}
   )
   private void impl$onGlUpload(NativeImage var1, CallbackInfo var2) {
      if (this.requestFuture != null) {
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OROIHROHIRIOOOCCICOOOICHRCOCHI var3 = new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
            var1
         );
         this.requestFuture.complete(var3);
         this.requestFuture = null;
      }

      this.actuallyUploadedToOpenGl = true;
   }

   public void setMimeType(@Nullable MediaType var1) {
      this.mimeType = var1;
   }

   @Overwrite
   public void load$v1_16_1(ResourceManager var1) {
      Minecraft.getInstance().execute(() -> {
         if (!this.uploaded) {
            try {
               super.load$v1_16_1(var1);
            } catch (IOException var3) {
            }

            this.uploaded = true;
         }
      });
      if (this.future == null) {
         NativeImage var2;
         if (this.file != null && this.file.isFile()) {
            var2 = this.bridge$load(null, this.file);
         } else {
            var2 = null;
         }

         if (var2 != null) {
            this.loadCallback(var2);
         } else {
            this.future = CompletableFuture.runAsync(() -> {
               HttpURLConnection var1x = null;

               try {
                  var1x = (HttpURLConnection)new URL(this.urlString).openConnection(Minecraft.getInstance().getProxy());
                  if (this.urlString.contains(CIICOCHROOOORCCICIOIOHIOCCROHR.ORHOOCOICICRHRIHCOICRRCRRORROC)) {
                     var1x.setRequestProperty("Referer", "LunarClient-Java");
                  }

                  if (this.mimeType != null) {
                     var1x.setRequestProperty("Accept", this.mimeType.toString());
                  }

                  var1x.setDoInput(true);
                  var1x.setDoOutput(false);
                  var1x.connect();
                  if (var1x.getResponseCode() / 100 == 2) {
                     Object var2x;
                     if (this.file != null) {
                        FileUtils.copyInputStreamToFile(var1x.getInputStream(), this.file);
                        var2x = new FileInputStream(this.file);
                     } else {
                        var2x = var1x.getInputStream();
                     }

                     Minecraft.getInstance().execute(() -> {
                        NativeImage var2xx = this.bridge$load(var2x, null);
                        if (var2xx != null) {
                           this.loadCallback(var2xx);
                        }
                     });
                     return;
                  }
               } catch (Exception var27) {
                  System.err.println("Couldn't download http texture");
                  var27.printStackTrace();
                  return;
               } finally {
                  if (var1x != null && var1x.getErrorStream() != null) {
                     try (InputStream var7 = var1x.getErrorStream()) {
                        while (var7.skip(2048L) > 0L) {
                        }
                     } catch (Exception var26) {
                     }
                  }
               }
            }, this.bridge$backgroundExecutor());
         }
      }
   }

   @Unique
   private NativeImage bridge$load(InputStream var1, File var2) {
      if (var1 != null && var2 != null) {
         var1 = null;
      }

      BufferedImage var3;
      try {
         var3 = CCHCIRIHRCIORCCICROORRCCRORRCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var2);
      } catch (IOException var5) {
         com.moonsworth.lunar.client.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var5, "Loading WebTexture");
         return null;
      }

      NativeImage var4 = (NativeImage)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCHHRCIHCOHRRRRHCHRCCCROHICHIR()
         .ORHIICHHOORORCHROCCICIIICCRHHI(var3);
      if (var4 != null && this.processLegacySkin) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
            var4 = this.processLegacySkin$v1_17_0(var4);
         } else {
            var4 = processLegacySkin$v1_16_1(var4);
         }
      }

      return var4;
   }

   public CompletableFuture<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.CRRCORCHIOCRROCCCHRORCOORCCRCI> bridge$requestContent() {
      if (this.actuallyUploadedToOpenGl) {
         return this.file != null && this.file.isFile()
            ? CompletableFuture.supplyAsync(
               () -> {
                  NativeImage var1 = this.bridge$load(null, this.file);
                  return new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                     var1
                  );
               },
               this.bridge$backgroundExecutor()
            )
            : CompletableFuture.failedFuture(new IllegalStateException("HttpTexture is already uploaded & no cache file exists"));
      } else {
         if (this.requestFuture == null) {
            this.requestFuture = new CompletableFuture<>();
         }

         return this.requestFuture;
      }
   }

   public File bridge$getFile() {
      return this.file;
   }
}
