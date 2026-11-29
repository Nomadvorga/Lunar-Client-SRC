package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI;

import com.google.common.net.MediaType;
import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.RenderSystem;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORIRROORIIOOHHOHRIHCCRRHIORIOI;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.CRRCORCHIOCRROCCCHRORCOORCCRCI;
import com.moonsworth.lunar.client.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.ORHIICHHOORORCHROCCICIIICCRHHI;
import com.moonsworth.lunar.client.util.CCHCIRIHRCIORCCICROORRCCRORRCC;
import com.moonsworth.lunar.client.util.CIICOCHROOOORCCICIOIOHIOCCROHR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.CompletableFuture;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.ReloadableTexture;
import net.minecraft.client.renderer.texture.TextureContents;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.Util;
import org.apache.commons.io.FileUtils;
import org.jetbrains.annotations.NotNull;

@OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 28
)
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends ReloadableTexture implements ORIRROORIIOOHHOHRIHCCRRHIORIOI {
   public File file;
   public String urlString;
   @Nullable
   private MediaType mimeType = null;
   private final Identifier RHRHCRRHHCIIROCCRHHOHCROCOHIOH;

   public RHCIRCIHHHIORORHORCHCOIHCRHRHR(@Nullable File var1, String var2, Identifier var3, Identifier var4) {
      super(var3);
      this.file = var1;
      this.urlString = var2;
      this.RHRHCRRHHCIIROCCRHHOHCROCOHIOH = var4;
   }

   public File bridge$getFile() {
      return this.file;
   }

   public CompletableFuture<CRRCORCHIOCRROCCCHRORCOORCCRCI> bridge$requestContent() {
      return null;
   }

   public void setMimeType(MediaType var1) {
      this.mimeType = var1;
   }

   @NotNull
   public TextureContents loadContents(ResourceManager var1) {
      NativeImage var2;
      if (this.file != null && this.file.isFile()) {
         var2 = this.ORHIICHHOORORCHROCCICIIICCRHHI(null, this.file);
      } else {
         var2 = null;
      }

      if (var2 == null) {
         CompletableFuture.<NativeImage>supplyAsync(() -> {
            HttpURLConnection var1x = null;

            NativeImage var3;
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
               if (var1x.getResponseCode() / 100 != 2) {
                  return null;
               }

               Object var2x;
               if (this.file != null) {
                  FileUtils.copyInputStreamToFile(var1x.getInputStream(), this.file);
                  var2x = new FileInputStream(this.file);
               } else {
                  var2x = var1x.getInputStream();
               }

               var3 = this.ORHIICHHOORORCHROCCICIIICCRHHI((InputStream)var2x, null);
            } catch (Exception var28) {
               System.err.println("Couldn't download http texture");
               var28.printStackTrace();
               return null;
            } finally {
               if (var1x != null && var1x.getErrorStream() != null) {
                  try (InputStream var8 = var1x.getErrorStream()) {
                     while (var8.skip(2048L) > 0L) {
                     }
                  } catch (Exception var27) {
                  }
               }
            }

            return var3;
         }, Util.nonCriticalIoPool$v1_21_2().forName("downloadTexture")).thenCompose(var1x -> {
            if (var1x != null) {
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
                  Minecraft.getInstance().schedule$v1_21_2(() -> {
                     if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
                        this.doLoad$v1_21_11(var1x);
                     } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
                        this.doLoad$v1_21_4(var1x, false, false);
                     } else {
                        this.apply(TextureContents.newInstance(var1x, null));
                     }

                     Minecraft.getInstance().textureManager.register(this.resourceId(), this);
                  });
               } else {
                  RenderSystem.recordRenderCall$v1_16_1(() -> {
                     this.apply(TextureContents.newInstance(var1x, null));
                     Minecraft.getInstance().textureManager.register(this.resourceId(), this);
                  });
               }
            }

            return CompletableFuture.completedFuture(this);
         });
      }

      return var2 == null ? TextureContents.load(var1, this.RHRHCRRHHCIIROCCRHHOHCROCOHIOH) : TextureContents.newInstance(var2, null);
   }

   private NativeImage ORHIICHHOORORCHROCCICIIICCRHHI(InputStream var1, File var2) {
      if (var1 != null && var2 != null) {
         var1 = null;
      }

      BufferedImage var3;
      try {
         var3 = CCHCIRIHRCIORCCICROORRCCRORRCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var2);
      } catch (IOException var5) {
         ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var5, "Loading WebTexture");
         return null;
      }

      return (NativeImage)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCHHRCIHCOHRRRRHCHRCCCROHICHIR()
         .ORHIICHHOORORCHROCCICIIICCRHHI(var3);
   }

   public void load$v1_16_1(ResourceManager var1) {
   }

   public void bridge$setFilter(boolean var1, boolean var2) {
   }
}
