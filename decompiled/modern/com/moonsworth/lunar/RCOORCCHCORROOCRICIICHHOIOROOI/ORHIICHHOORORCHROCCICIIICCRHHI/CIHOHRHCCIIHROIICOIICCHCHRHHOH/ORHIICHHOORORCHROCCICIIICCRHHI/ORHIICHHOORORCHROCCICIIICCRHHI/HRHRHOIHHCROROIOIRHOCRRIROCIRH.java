package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.platform.NativeImage.Format;
import com.mojang.blaze3d.systems.CommandEncoder_v26_1;
import com.mojang.blaze3d.systems.GpuDevice_v26_1;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.commands.CommandEncoder;
import com.mojang.renderpearl.api.device.GpuDevice;
import com.mojang.renderpearl.api.textures.GpuTexture;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Collection;
import java.util.function.IntConsumer;
import lombok.Generated;
import net.minecraft.client.renderer.texture.MipmapGenerator;
import net.minecraft.client.renderer.texture.SpriteContents;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.SpriteContents.AnimatedTexture;
import net.minecraft.client.renderer.texture.SpriteContents.AnimationState;
import net.minecraft.client.renderer.texture.TextureAtlasSprite.Ticker;
import net.minecraft.resources.Identifier;

public class HRHRHOIHHCROROIOIRHOCRRIROCIRH
   extends com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   private final TextureAtlas ROHOIOHOICHOOORORRHHRRORICORIC;
   private boolean HOHHIIHRRCOHROICIOORCIHOCHROCO = false;
   private boolean dirty = false;

   protected boolean OOOOHOHOOCORRRRHORHIICOIICRCRC(String var1) {
      com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH();
      if (var2 != null && var2.OIOCROCICCICIHRCCOOOIRICRHHCRO().IIORCRRHHHIHHCRHOICHCRCCHIOHHR() != null) {
         TextureAtlasSprite var3 = (TextureAtlasSprite)this.ROHOIOHOICHOOORORRHHRRORICORIC
            .texturesByName
            .get((Identifier)RROHRHCCHOHRRRCIOHHIICIRHRICCC.CHHIRRCHHRIOHOHCIHRCRHHOHHRHCR(var1));
         if (var3 == null) {
            return false;
         } else {
            com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.IHCOHCICCORIIRCIRIORIICICHOIRC.ORHIICHHOORORCHROCCICIIICCRHHI var4 = var2.OIOCROCICCICIHRCCOOOIRICRHHCRO()
               .IIORCRRHHHIHHCRHOICHCRCCHIOHHR()
               .IOROHHCRHIIORHOIRHROCOIROOCHHR();
            boolean var5 = var4.IROCHHHIHOHRCIRRIIROIRIRICRORO(var1);
            boolean var6 = false;

            for (String var8 : this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OHOICORIHCIHIRCCHHCIRHIIICOOIH)var3,
               var1
            )) {
               Identifier var9;
               try {
                  var9 = (Identifier)RROHRHCCHOHRRRCIOHHIICIRHRICCC.CHHIRRCHHRIOHOHCIHRCRHHOHHRHCR(var8);
               } catch (RuntimeException var18) {
                  com.moonsworth.lunar.client.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI(
                     "[TextureUpdater] Invalid sprite location %s (%s)", new Object[]{var8, var18.getMessage()}
                  );
                  continue;
               }

               TextureAtlasSprite var10 = (TextureAtlasSprite)this.ROHOIOHOICHOOORORRHHRRORICORIC.texturesByName.get(var9);
               if (var10 != null) {
                  NativeImage[] var11 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 15 ? var10.mainImage$v1_16_1 : var10.contents$v1_19_3.byMipLevel;
                  NativeImage var12 = var11[0];
                  if (var12.format != Format.RGBA) {
                     com.moonsworth.lunar.client.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI(
                        "[TextureUpdater] Skipping %s, not RGBA", new Object[]{var8}
                     );
                  } else {
                     com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OHOICORIHCIHIRCCHHCIRHIIICOOIH var13 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OHOICORIHCIHIRCCHHCIRHIIICOOIH)var10;
                     com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var14 = var13.bridge$getSourceImage();
                     if (!var5) {
                        if (var14 == null) {
                           continue;
                        }

                        var13.bridge$setSourceImage(null);
                     }

                     if (var14 != null) {
                        this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var14, var12);
                     } else {
                        var13.bridge$setSourceImage(this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var12));
                     }

                     if (var5) {
                        CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var12, var1, var8);
                     }

                     int var15 = var11.length - 1;

                     for (int var16 = 1; var16 <= var15; var16++) {
                        if (var11[var16] != null) {
                           var11[var16].close();
                        }
                     }

                     if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 28) {
                        this.ROHOIOHOICHOOORORRHHRRORICORIC.bind$v1_16_1();
                     }

                     if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 15) {
                        ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.IROORICIORORHHCIRCHOCRHIOOCHHR.IHCOHCICCORIIRCIRIORIICICHOIRC)var10)
                           .bridge$setMainImage$v1_16_1(MipmapGenerator.generateMipLevels$v1_16_1(var12, var15));
                        var10.uploadFirstFrame$v1_16_1();
                     } else {
                        SpriteContents var19 = var10.contents$v1_19_3;
                        var19.byMipLevel = new NativeImage[]{var12};
                        var19.increaseMipLevel(var15);
                        if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
                           for (int var17 = 0; var17 < var19.byMipLevel.length; var17++) {
                              if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
                                 var10.uploadFirstFrame$v26_3(this.ROHOIOHOICHOOORORRHHRRORICORIC.getTexture$v26_3(), var17);
                              } else {
                                 var10.uploadFirstFrame$v1_21_11(this.ROHOIOHOICHOOORORRHHRRORICORIC.getTexture$v1_21_5(), var17);
                              }
                           }
                        } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
                           var10.uploadFirstFrame$v1_21_5(this.ROHOIOHOICHOOORORRHHRRORICORIC.getTexture$v1_21_5());
                        } else {
                           var10.uploadFirstFrame$v1_16_1();
                        }
                     }

                     this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var10);
                     com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CHHIRRCHHRIOHOHCIHRCRHHOHHRHCR()
                        .ifPresent(var1x -> var1x.updateMultiTextureSprite(var13));
                     var6 = true;
                  }
               }
            }

            return var6;
         }
      } else {
         return false;
      }
   }

   public boolean IHCOHCICCORIIRCIRIORIICICHOIRC(Collection<String> var1) {
      boolean var2 = super.IHCOHCICCORIIRCIRIORIICICHOIRC(var1);
      if (var2 && OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
         if (this.HOHHIIHRRCOHROICIOORCIHOCHROCO) {
            this.dirty = true;
         } else {
            ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.IROORICIORORHHCIRCHOCRHIOOCHHR.CRROROCORRCIRRHIIORHICIRIHICIH)this.ROHOIOHOICHOOORORRHHRRORICORIC)
               .bridge$uploadInitialContents$v1_21_11();
         }
      }

      return var2;
   }

   public void CIHORHCICHCOOICCHRHOIHICCOICHC() {
      this.HOHHIIHRRCOHROICIOORCIHOCHROCO = true;
   }

   public void RCRCHRHHCOIHHRIRCROHOIRRCHORCI() {
      if (this.HOHHIIHRRCOHROICIOORCIHOCHROCO) {
         this.HOHHIIHRRCOHROICIOORCIHOCHROCO = false;
         if (this.dirty) {
            this.dirty = false;
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
               ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.IROORICIORORHHCIRCHOCRHIOOCHHR.CRROROCORRCIRRHIIORHICIRIHICIH)this.ROHOIOHOICHOOORORRHHRRORICORIC)
                  .bridge$uploadInitialContents$v1_21_11();
            }
         }
      }
   }

   private void OROIHROHIRIOOOCCICOOOICHRCOCHI(TextureAtlasSprite var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
         SpriteContents var2 = var1.contents$v1_19_3;
         AnimatedTexture var3 = var2.animatedTexture;
         if (var3 == null) {
            return;
         }

         for (AnimationState var5 : this.ROHOIOHOICHOOORORRHHRRORICORIC.animatedTexturesStates$v1_21_11) {
            AnimatedTexture var6 = var5.animationInfo;
            if (var3.equals(var6)) {
               var5.frame = var5.subFrame = 0;
               var5.isDirty = true;
               IntConsumer var7 = var3x -> {
                  com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.IROORICIORORHHCIRCHOCRHIOOCHHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var4 = (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.IROORICIORORHHCIRCHOCRHIOOCHHR.OROIHROHIRIOOOCCICOOOICHRCOCHI)var6;
                  int var5x = var4.bridge$getFrameX(var3x) * var2.width;
                  int var6x = var4.bridge$getFrameY(var3x) * var2.height;
                  if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
                     GpuTexture var7x = ((GpuTextureView)var5.frameTexturesByIndex$v26_3.get(var3x)).texture();

                     for (int var8x = 0; var8x < var2.byMipLevel.length; var8x++) {
                        GpuDevice var9x = RenderSystem.getDevice$v26_3();
                        CommandEncoder var10 = var9x.createCommandEncoder();
                        NativeImage var11x = var2.byMipLevel[var8x];
                        GpuBuffer var12x = var9x.createBuffer(() -> "Temp texture buffer", 16, var11x.getPixelBytes$v26_2());

                        try {
                           var10.copyBufferToTexture(
                              var12x.slice(),
                              var5x >> var8x,
                              var6x >> var8x,
                              var11x.getWidth(),
                              var11x.getHeight(),
                              var7x,
                              0,
                              0,
                              var2.width >> var8x,
                              var2.height >> var8x,
                              var8x,
                              0
                           );
                        } catch (Throwable var18) {
                           if (var12x != null) {
                              try {
                                 var12x.close();
                              } catch (Throwable var16) {
                                 var18.addSuppressed(var16);
                              }
                           }

                           throw var18;
                        }

                        if (var12x != null) {
                           var12x.close();
                        }
                     }
                  } else {
                     com.mojang.blaze3d.textures.GpuTexture var19 = ((com.mojang.blaze3d.textures.GpuTextureView)var5.frameTexturesByIndex$v1_21_11.get(var3x)).texture;

                     for (int var20 = 0; var20 < var2.byMipLevel.length; var20++) {
                        if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
                           GpuDevice_v26_1 var21 = RenderSystem.getDevice$v26_1();
                           CommandEncoder_v26_1 var22 = var21.createCommandEncoder();
                           NativeImage var23 = var2.byMipLevel[var20];
                           com.mojang.blaze3d.buffers.GpuBuffer var24 = var21.createBuffer(() -> "Temp texture buffer", 16, var23.getPixelBytes$v26_2());

                           try {
                              var22.copyBufferToTexture$v26_2(
                                 var24.slice$v1_21_6(),
                                 var5x >> var20,
                                 var6x >> var20,
                                 var23.getWidth(),
                                 var23.getHeight(),
                                 var19,
                                 0,
                                 0,
                                 var2.width >> var20,
                                 var2.height >> var20,
                                 var20,
                                 0
                              );
                           } catch (Throwable var17) {
                              if (var24 != null) {
                                 try {
                                    var24.close();
                                 } catch (Throwable var15) {
                                    var17.addSuppressed(var15);
                                 }
                              }

                              throw var17;
                           }

                           if (var24 != null) {
                              var24.close();
                           }
                        } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
                           RenderSystem.getDevice$v26_1()
                              .createCommandEncoder()
                              .writeToTexture$v26_1(
                                 var19, var2.byMipLevel[var20], var20, 0, 0, 0, var2.width >> var20, var2.height >> var20, var5x >> var20, var6x >> var20
                              );
                        } else {
                           RenderSystem.getDevice$v1_21_5()
                              .createCommandEncoder()
                              .writeToTexture$v1_21_6(
                                 var19, var2.byMipLevel[var20], var20, 0, 0, 0, var2.width >> var20, var2.height >> var20, var5x >> var20, var6x >> var20
                              );
                        }
                     }
                  }
               };
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 35) {
                  var6.getUniqueFrames$v1_19_3().forEach(var7);
               } else {
                  var6.getUniqueFrames$v26_1().forEach(var7);
               }
            }
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
         AnimatedTexture var8 = var1.contents$v1_19_3.animatedTexture;
         if (var8 == null) {
            return;
         }

         for (Ticker var11 : this.ROHOIOHOICHOOORORRHHRRORICORIC.animatedTextures$v1_19_3) {
            if (var11 instanceof net.minecraft.client.renderer.texture.SpriteContents.Ticker) {
               net.minecraft.client.renderer.texture.SpriteContents.Ticker var12 = (net.minecraft.client.renderer.texture.SpriteContents.Ticker)var11;
               if (var8.equals(var12.animationInfo)) {
                  var12.frame = var12.subFrame = 0;
               }
            }
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         net.minecraft.client.renderer.texture.TextureAtlasSprite.AnimatedTexture var9 = var1.animatedTexture$v1_17_0;
         if (var9 != null) {
            var9.frame = var9.subFrame = 0;
         }
      } else {
         var1.frame$v1_16_1 = var1.subFrame$v1_16_1 = 0;
      }
   }

   private com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      NativeImage var1
   ) {
      int var2 = var1.getWidth();
      int var3 = var1.getHeight();
      int[] var4 = new int[var2 * var3];

      for (int var5 = 0; var5 < var4.length; var5++) {
         int var6 = var5 % var2;
         int var7 = var5 / var2;
         var4[var5] = CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var6, var7);
      }

      return new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var4, var2, var3
      );
   }

   private void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1,
      NativeImage var2
   ) {
      int[] var3 = var1.HRIRRHHCOCOROHCRHIIOIRIOHOHRII();
      int var4 = var1.width();

      for (int var5 = 0; var5 < var3.length; var5++) {
         int var6 = var5 % var4;
         int var7 = var5 / var4;
         CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var6, var7, var3[var5]);
      }
   }

   @Generated
   public HRHRHOIHHCROROIOIRHOCRRIROCIRH(TextureAtlas var1) {
      this.ROHOIOHOICHOOORORRHHRRORICORIC = var1;
   }
}
