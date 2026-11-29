package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.GpuBuffer.MappedView;
import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.platform.NativeImage.Format;
import com.mojang.blaze3d.systems.GpuDevice_v1_21_5;
import com.mojang.blaze3d.systems.GpuDevice_v26_1;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.math.Vector3f;
import com.mojang.renderpearl.api.device.GpuDevice;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.function.Supplier;
import java.util.stream.Stream;
import net.minecraft.client.renderer.block.model.BlockElementFace;
import net.minecraft.client.renderer.block.model.BlockFaceUV;
import net.minecraft.client.renderer.block.model.FaceBakery;
import net.minecraft.client.renderer.block.model.ItemOverrides;
import net.minecraft.client.renderer.block.model.ItemTransforms;
import net.minecraft.client.renderer.texture.Stitcher_v1_16_1;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureAtlas.Preparations;
import net.minecraft.client.renderer.texture.TextureAtlasSprite.Info;
import net.minecraft.client.resources.metadata.animation.AnimationMetadataSection;
import net.minecraft.client.resources.model.BlockModelRotation_v1_16_1;
import net.minecraft.client.resources.model.SimpleBakedModel;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.profiling.ProfilerFiller;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({TextureAtlas.class})
public abstract class COCRRIIORICRHHIIIIORHRCHRIOCHR
   implements com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   @Unique
   private static final FaceBakery lunar$bakery = new FaceBakery();
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @Unique
   private static int lunar$globalUboOffset;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35,
      max = 39
   )
   @Unique
   private static GpuBuffer lunar$offloadedBuffer;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Unique
   private static com.mojang.renderpearl.api.buffers.GpuBuffer lunar$offloadedBuffer$v26_3;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @Unique
   private boolean lunar$usingOffloadedBuffer;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35,
      max = 38
   )
   @Unique
   private MappedView lunar$mappedView;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
   @Unique
   private com.mojang.blaze3d.buffers.GpuBufferSlice.MappedView lunar$mappedView$v26_2;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Unique
   private com.mojang.renderpearl.api.buffers.GpuBufferSlice.MappedView lunar$mappedView$v26_3;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @Unique
   private int lunar$uboOffset;
   @Final
   @Shadow
   public Identifier location;

   @Inject(
      method = {"cycleAnimationFrames"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$rewindSkipCompute(CallbackInfo var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .CRROROCORRCIRRHIIORHICIRIHICIH(var0 -> var0.CHRHIIHRRRHOIHICIOICHCRIRRRHOR().HOHIICORIRHCICIOROOIIHIIIRIRRO() / 50L > 20L)) {
         var1.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   @Inject(
      method = {"reload$v1_16_1"},
      at = {@At("RETURN")}
   )
   private void lunar$setAtlas$v1_16_1(Preparations var1, CallbackInfo var2) {
      if (TextureAtlas.LOCATION_BLOCKS.equals(this.location)) {
         com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.IHCOHCICCORIIRCIRIORIICICHOIRC.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH(
               (TextureAtlas)this
            )
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15
   )
   @Inject(
      method = {"upload$v1_19_3"},
      at = {@At("RETURN")}
   )
   private void lunar$setAtlas$v1_19_3(net.minecraft.client.renderer.texture.SpriteLoader.Preparations var1, CallbackInfo var2) {
      if (TextureAtlas.LOCATION_BLOCKS.equals(this.location)) {
         com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.IHCOHCICCORIIRCIRIORIICICHOIRC.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH(
               (TextureAtlas)this
            )
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   @Inject(
      method = {"prepareToStitch$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/texture/Stitcher_v1_16_1;registerSprite(Lnet/minecraft/client/renderer/texture/TextureAtlasSprite$Info;)V",
         ordinal = 1,
         shift = Shift.AFTER
      )}
   )
   private void lunar$onPrepareStitch(
      ResourceManager var1, Stream<Identifier> var2, ProfilerFiller var3, int var4, CallbackInfoReturnable<Preparations> var5, @Local Stitcher_v1_16_1 var6
   ) {
      if (TextureAtlas.LOCATION_BLOCKS.equals(this.location)) {
         byte var7 = 64;
         var6.registerSprite(
            new Info(
               (Identifier)com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CCCRIROROCORHRRIIOCIOHRCROIOHH.OIHOOHCRRICOCCRHIHCIOIOHCOHOOR,
               var7,
               var7,
               AnimationMetadataSection.EMPTY$v1_16_1
            )
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   @WrapOperation(
      method = {"prepareToStitch$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/texture/TextureAtlas;getLoadedSprites$v1_16_1(Lnet/minecraft/server/packs/resources/ResourceManager;Lnet/minecraft/client/renderer/texture/Stitcher_v1_16_1;I)Ljava/util/List;"
      )}
   )
   private List<TextureAtlasSprite> lunar$onStitch(
      TextureAtlas var1, ResourceManager var2, Stitcher_v1_16_1 var3, int var4, Operation<List<TextureAtlasSprite>> var5
   ) {
      List var6 = (List)var5.call(new Object[]{var1, var2, var3, var4});
      if (TextureAtlas.LOCATION_BLOCKS.equals(this.location)) {
         var3.gatherSprites(
            (var3x, var4x, var5x, var6x, var7) -> {
               if (var3x.name()
                  .equals(
                     com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CCCRIROROCORHRRIIOCIOHRCROIOHH.OIHOOHCRRICOCCRHIHCIOIOHCOHOOR
                  )) {
                  byte var8 = 64;
                  NativeImage var9 = new NativeImage(Format.RGBA, var8, var8, true);
                  com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     var9, var3x.name()
                  );
                  TextureAtlasSprite var10 = TextureAtlasSprite.newInstance$v1_16_1((TextureAtlas)this, var3x, var4, var4x, var5x, var6x, var7, var9);
                  com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CHHIRRCHHRIOHOHCIHRCRHHOHHRHCR()
                     .ifPresent(
                        var1xx -> var1xx.callSpriteUpdate(
                              (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OHOICORIHCIHIRCCHHCIRHIIICOOIH)var10
                           )
                     );
                  var6.add(var10);
                  this.lunar$makeBarrierModel(var10);
               }
            }
         );
      }

      return var6;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   @Unique
   private void lunar$makeBarrierModel(TextureAtlasSprite var1) {
      HashMap var2 = new HashMap();
      Arrays.stream(Direction.values())
         .map(
            var1x -> lunar$bakery.bakeQuad$v1_16_1(
                  new Vector3f(0.0F, 0.0F, 0.0F),
                  new Vector3f(16.0F, 16.0F, 16.0F),
                  new BlockElementFace(var1x, -1, "#" + var1x.getSerializedName(), new BlockFaceUV(new float[]{0.0F, 0.0F, 16.0F, 16.0F}, 0)),
                  var1,
                  var1x,
                  BlockModelRotation_v1_16_1.X0_Y0,
                  null,
                  true,
                  var1.getName$v1_16_1()
               )
         )
         .forEach(var1x -> var2.put(var1x.getDirection$v1_16_1(), Collections.singletonList(var1x)));
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHIRCHOHCCIOIORIHHOIOHORCCHICH = new SimpleBakedModel(
         Collections.emptyList(), var2, true, true, true, var1, ItemTransforms.NO_TRANSFORMS, ItemOverrides.EMPTY
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @WrapOperation(
      method = {"uploadInitialContents$v1_21_11"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/lwjgl/system/MemoryUtil;memAlloc(I)Ljava/nio/ByteBuffer;"
      )}
   )
   private ByteBuffer lunar$prepareBufferBeforeTextures(int var1, Operation<ByteBuffer> var2) {
      this.lunar$usingOffloadedBuffer = com.moonsworth.lunar.client.util.CRORHCOICCROICICCIOHROHOCIROOR.CHCRRROROCIHHCHHORHIHIIOCIHIIO()
         && (long)(lunar$globalUboOffset + var1) < 8388608L;
      if (!this.lunar$usingOffloadedBuffer) {
         return (ByteBuffer)var2.call(new Object[]{var1});
      } else {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
            if (lunar$offloadedBuffer$v26_3 == null) {
               lunar$offloadedBuffer$v26_3 = RenderSystem.getDevice$v26_3().createBuffer(() -> "SpriteAnimationInfo", 130, 8388608L);
            }
         } else if (lunar$offloadedBuffer == null) {
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
               lunar$offloadedBuffer = RenderSystem.getDevice$v26_1().createBuffer(() -> "SpriteAnimationInfo", 130, 8388608L);
            } else {
               lunar$offloadedBuffer = RenderSystem.getDevice$v1_21_5().createBuffer$v1_21_11(() -> "SpriteAnimationInfo", 130, 8388608L);
            }
         }

         this.lunar$uboOffset = lunar$globalUboOffset;
         lunar$globalUboOffset += var1;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
            this.lunar$mappedView$v26_3 = lunar$offloadedBuffer$v26_3.slice((long)this.lunar$uboOffset, (long)var1).map(false, true);
            return this.lunar$mappedView$v26_3.data;
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 39) {
            this.lunar$mappedView$v26_2 = lunar$offloadedBuffer.slice$v1_21_11((long)this.lunar$uboOffset, (long)var1).map$v26_2(false, true);
            return this.lunar$mappedView$v26_2.data;
         } else {
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
               this.lunar$mappedView = RenderSystem.getDevice$v26_1()
                  .backend
                  .createCommandEncoder()
                  .mapBuffer$v26_1(lunar$offloadedBuffer.slice$v1_21_11((long)this.lunar$uboOffset, (long)var1), false, true);
            } else {
               this.lunar$mappedView = RenderSystem.getDevice$v1_21_5()
                  .createCommandEncoder()
                  .mapBuffer$v1_21_6(lunar$offloadedBuffer.slice$v1_21_11((long)this.lunar$uboOffset, (long)var1), false, true);
            }

            return this.lunar$mappedView.data();
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({35})
   @WrapOperation(
      method = {"uploadInitialContents$v1_21_11"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/systems/GpuDevice_v1_21_5;createBuffer$v1_21_6(Ljava/util/function/Supplier;ILjava/nio/ByteBuffer;)Lcom/mojang/blaze3d/buffers/GpuBuffer;"
      )}
   )
   private GpuBuffer lunar$usePreparedBuffer$v1_21_11(GpuDevice_v1_21_5 var1, Supplier<String> var2, int var3, ByteBuffer var4, Operation<GpuBuffer> var5) {
      if (!this.lunar$usingOffloadedBuffer) {
         return (GpuBuffer)var5.call(new Object[]{var1, var2, var3, var4});
      } else {
         this.lunar$mappedView.close();
         return lunar$offloadedBuffer;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 39
   )
   @WrapOperation(
      method = {"uploadInitialContents$v1_21_11"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/systems/GpuDevice_v26_1;createBuffer(Ljava/util/function/Supplier;ILjava/nio/ByteBuffer;)Lcom/mojang/blaze3d/buffers/GpuBuffer;"
      )}
   )
   private GpuBuffer lunar$usePreparedBuffer$v26_1(GpuDevice_v26_1 var1, Supplier<String> var2, int var3, ByteBuffer var4, Operation<GpuBuffer> var5) {
      if (!this.lunar$usingOffloadedBuffer) {
         return (GpuBuffer)var5.call(new Object[]{var1, var2, var3, var4});
      } else {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
            this.lunar$mappedView$v26_2.close();
         } else {
            this.lunar$mappedView.close();
         }

         return lunar$offloadedBuffer;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @WrapOperation(
      method = {"uploadInitialContents$v1_21_11"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/renderpearl/api/device/GpuDevice;createBuffer(Ljava/util/function/Supplier;ILjava/nio/ByteBuffer;)Lcom/mojang/renderpearl/api/buffers/GpuBuffer;"
      )}
   )
   private com.mojang.renderpearl.api.buffers.GpuBuffer lunar$usePreparedBuffer$v26_3(
      GpuDevice var1, Supplier<String> var2, int var3, ByteBuffer var4, Operation<com.mojang.renderpearl.api.buffers.GpuBuffer> var5
   ) {
      if (!this.lunar$usingOffloadedBuffer) {
         return (com.mojang.renderpearl.api.buffers.GpuBuffer)var5.call(new Object[]{var1, var2, var3, var4});
      } else {
         this.lunar$mappedView$v26_3.close();
         return lunar$offloadedBuffer$v26_3;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({35})
   @WrapOperation(
      method = {"uploadInitialContents$v1_21_11"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/lwjgl/system/MemoryUtil;memFree(Ljava/nio/Buffer;)V"
      )}
   )
   private void lunar$dontMemFree$v1_21_11(Buffer var1, Operation<Void> var2) {
      if (!this.lunar$usingOffloadedBuffer) {
         var2.call(new Object[]{var1});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @WrapOperation(
      method = {"uploadInitialContents$v1_21_11"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/lwjgl/system/MemoryUtil;memFree(Ljava/nio/ByteBuffer;)V"
      )}
   )
   private void lunar$dontMemFree$v26_1(ByteBuffer var1, Operation<Void> var2) {
      if (!this.lunar$usingOffloadedBuffer) {
         var2.call(new Object[]{var1});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35,
      max = 39
   )
   @WrapOperation(
      method = {"uploadInitialContents$v1_21_11"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/buffers/GpuBuffer;close()V"
      )}
   )
   private void lunar$dontCloseBuffer$v1_21_11(GpuBuffer var1, Operation<Void> var2) {
      if (!this.lunar$usingOffloadedBuffer) {
         var2.call(new Object[]{var1});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @WrapOperation(
      method = {"uploadInitialContents$v1_21_11"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/renderpearl/api/buffers/GpuBuffer;close()V"
      )}
   )
   private void lunar$dontCloseBuffer$v26_3(com.mojang.renderpearl.api.buffers.GpuBuffer var1, Operation<Void> var2) {
      if (!this.lunar$usingOffloadedBuffer) {
         var2.call(new Object[]{var1});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35,
      max = 39
   )
   @WrapOperation(
      method = {"uploadInitialContents$v1_21_11"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/buffers/GpuBuffer;slice$v1_21_11(JJ)Lcom/mojang/blaze3d/buffers/GpuBufferSlice;"
      )}
   )
   private GpuBufferSlice lunar$offsetSlice$v26_2(GpuBuffer var1, long var2, long var4, Operation<GpuBufferSlice> var6) {
      return !this.lunar$usingOffloadedBuffer
         ? (GpuBufferSlice)var6.call(new Object[]{var1, var2, var4})
         : (GpuBufferSlice)var6.call(new Object[]{var1, var2 + (long)this.lunar$uboOffset, var4});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @WrapOperation(
      method = {"uploadInitialContents$v1_21_11"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/renderpearl/api/buffers/GpuBuffer;slice(JJ)Lcom/mojang/renderpearl/api/buffers/GpuBufferSlice;"
      )}
   )
   private com.mojang.renderpearl.api.buffers.GpuBufferSlice lunar$offsetSlice$v26_3(
      com.mojang.renderpearl.api.buffers.GpuBuffer var1, long var2, long var4, Operation<com.mojang.renderpearl.api.buffers.GpuBufferSlice> var6
   ) {
      return !this.lunar$usingOffloadedBuffer
         ? (com.mojang.renderpearl.api.buffers.GpuBufferSlice)var6.call(new Object[]{var1, var2, var4})
         : (com.mojang.renderpearl.api.buffers.GpuBufferSlice)var6.call(new Object[]{var1, var2 + (long)this.lunar$uboOffset, var4});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @Override
   public void lunar$clearGlobalUboOffset() {
      lunar$globalUboOffset = 0;
   }
}
