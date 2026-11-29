package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR;

import com.google.common.hash.Hashing;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import com.mojang.authlib.minecraft.MinecraftProfileTexture.Type;
import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.renderpearl.api.textures.GpuSampler;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Path;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.HttpTexture;
import net.minecraft.client.renderer.texture.SkinTextureDownloader;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.client.resources.SkinManager;
import net.minecraft.client.resources.SkinManager.TextureCache;
import net.minecraft.core.ClientAsset_v1_21_9.Texture;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;
import net.minecraft.world.entity.player.PlayerSkin;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({SkinManager.class})
public abstract class CRRCORCHIOCRROCCCHRORCOORCCRCI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.CRROROCORRCIRRHIIORHICIRIHICIH {
   @Final
   @Shadow
   public TextureCache skinTextures$v1_20_2;
   @Final
   @Shadow
   public SkinTextureDownloader skinTextureDownloader$v1_21_9;

   @Shadow
   public Map<Type, MinecraftProfileTexture> getInsecureSkinInformation$v1_16_1(GameProfile var1) {
      throw new AssertionError();
   }

   @Shadow
   public Identifier registerTexture$v1_16_1(MinecraftProfileTexture var1, Type var2) {
      throw new AssertionError();
   }

   @Shadow
   public abstract PlayerSkin getInsecureSkin$v1_20_2(GameProfile var1);

   @Shadow
   public abstract Supplier<PlayerSkin> createLookup$v1_21_9(GameProfile var1, boolean var2);

   @Shadow
   public abstract CompletableFuture<PlayerSkin> getOrLoad$v1_20_2(GameProfile var1);

   @Shadow
   public abstract CompletableFuture<Optional<PlayerSkin>> getOrLoad$v1_21_4(GameProfile var1);

   @Shadow
   public abstract CompletableFuture<PlayerSkin> get$v1_21_9(GameProfile var1);

   public RROHRHCCHOHRRRCIOHHIICIRHRICCC bridge$registerTexture(MinecraftProfileTexture var1, Type var2) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19) {
         try {
            String var3 = Hashing.sha1().hashUnencodedChars(var1.getHash()).toString();
            Identifier var4 = ((OCHHHRRCORHOOIICIROCOCIORICCOH)this.skinTextures$v1_20_2).bridge$getTextureLocation(var3);
            Path var5 = this.skinTextures$v1_20_2.root.resolve(var3.length() > 2 ? var3.substring(0, 2) : "xx").resolve(var3);
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 28) {
               CompletableFuture.<NativeImage>supplyAsync(
                     () -> {
                        NativeImage var3x;
                        try {
                           if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
                              var3x = ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.IROORICIORORHHCIRCHOCRHIOOCHHR.CRRCORCHIOCRROCCCHRORCOORCCRCI)this.skinTextureDownloader$v1_21_9)
                                 .bridge$downloadSkin$v1_21_9(var5, var1.getUrl());
                           } else {
                              var3x = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.IROORICIORORHHCIRCHOCRHIOOCHHR.CRRCORCHIOCRROCCCHRORCOORCCRCI.bridge$downloadSkin$v1_21_4(
                                 var5, var1.getUrl()
                              );
                           }
                        } catch (IOException var5x) {
                           throw new UncheckedIOException(var5x);
                        }

                        return this.skinTextures$v1_20_2.type == Type.SKIN
                           ? com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.IROORICIORORHHCIRCHOCRHIOOCHHR.CRRCORCHIOCRROCCCHRORCOORCCRCI.bridge$processLegacySkin(
                              var3x, var1.getUrl()
                           )
                           : var3x;
                     },
                     Util.nonCriticalIoPool$v1_21_2().forName("downloadTexture")
                  )
                  .thenCompose(
                     var1x -> CompletableFuture.supplyAsync(
                           () -> {
                              DynamicTexture var2x;
                              if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
                                 var2x = new DynamicTexture(var4::toString, var1x);
                              } else {
                                 var2x = new DynamicTexture(var1x);
                              }

                              if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
                                 GpuSampler var3x = var2x.sampler$v26_3;
                                 var2x.sampler$v26_3 = RenderSystem.getSamplerCache$v1_21_11()
                                    .getSampler$v26_3(var3x.getAddressModeU(), var3x.getAddressModeV(), var3x.getMinFilter(), var3x.getMagFilter(), false);
                              } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
                                 com.mojang.blaze3d.textures.GpuSampler var4x = var2x.sampler$v1_21_11;
                                 var2x.sampler$v1_21_11 = RenderSystem.getSamplerCache$v1_21_11()
                                    .getSampler$v1_21_11(var4x.getAddressModeU(), var4x.getAddressModeV(), var4x.getMinFilter(), var4x.getMagFilter(), false);
                              } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
                                 GpuTexture var5x = var2x.texture$v1_21_5;
                                 var5x.setTextureFilter$v1_21_5(var5x.minFilter$v1_21_5, var5x.magFilter$v1_21_5, false);
                              } else {
                                 var2x.setFilter$v1_16_1(var2x.defaultBlur$v1_21_2, false);
                              }

                              Minecraft.getInstance().getTextureManager().register(var4, var2x);
                              return var4;
                           },
                           Minecraft.getInstance()
                        )
                  );
            } else {
               CompletableFuture var6 = new CompletableFuture();
               HttpTexture var7 = new HttpTexture(
                  var5.toFile(),
                  var1.getUrl(),
                  DefaultPlayerSkin.getDefaultTexture$v1_20_2(),
                  this.skinTextures$v1_20_2.type == Type.SKIN,
                  () -> var6.complete(var4)
               );
               this.skinTextures$v1_20_2.textureManager$v1_20_2.register(var4, var7);
            }

            return (RROHRHCCHOHRRRCIOHHIICIRHRICCC)var4;
         } catch (Exception var8) {
            throw new RuntimeException("Couldn't register texture " + var1.toString(), var8);
         }
      } else {
         return (RROHRHCCHOHRRRCIOHHIICIRHRICCC)this.registerTexture$v1_16_1(var1, var2);
      }
   }

   public Optional<RROHRHCCHOHRRRCIOHHIICIRHRICCC> bridge$getSkinLocation(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1, Type var2
   ) {
      Identifier var3 = null;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
            PlayerSkin var4 = this.createLookup$v1_21_9((GameProfile)var1, true).get();
            if (var4 != null) {
               switch (var2) {
                  case SKIN:
                     var3 = var4.body$v1_21_9().texturePath();
                     break;
                  case CAPE:
                     Texture var8 = var4.cape$v1_21_9();
                     var3 = var8 == null ? null : var8.texturePath();
                     break;
                  case ELYTRA:
                     Texture var5 = var4.elytra$v1_21_9();
                     var3 = var5 == null ? null : var5.texturePath();
               }
            }
         } else {
            PlayerSkin var6 = this.getInsecureSkin$v1_20_2((GameProfile)var1);
            if (var6 != null) {
               switch (var2) {
                  case SKIN:
                     var3 = var6.texture$v1_20_2();
                     break;
                  case CAPE:
                     var3 = var6.capeTexture$v1_20_2();
                     break;
                  case ELYTRA:
                     var3 = var6.elytraTexture$v1_20_2();
               }
            }
         }
      } else {
         MinecraftProfileTexture var7 = this.getInsecureSkinInformation$v1_16_1((GameProfile)var1).get(var2);
         if (var7 != null) {
            var3 = this.registerTexture$v1_16_1(var7, var2);
         }
      }

      return Optional.ofNullable((RROHRHCCHOHRRRCIOHHIICIRHRICCC)var3);
   }

   public boolean bridge$isSkinLoaded(com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1) {
      GameProfile var2 = (GameProfile)var1;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         return this.get$v1_21_9(var2).getNow(null) != null;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19) {
         PlayerSkin var3;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 28) {
            var3 = this.getOrLoad$v1_21_4(var2).getNow(Optional.empty()).orElse(null);
         } else {
            var3 = this.getOrLoad$v1_20_2(var2).getNow(null);
         }

         return var3 != null;
      } else {
         return !this.getInsecureSkinInformation$v1_16_1(var2).isEmpty();
      }
   }
}
