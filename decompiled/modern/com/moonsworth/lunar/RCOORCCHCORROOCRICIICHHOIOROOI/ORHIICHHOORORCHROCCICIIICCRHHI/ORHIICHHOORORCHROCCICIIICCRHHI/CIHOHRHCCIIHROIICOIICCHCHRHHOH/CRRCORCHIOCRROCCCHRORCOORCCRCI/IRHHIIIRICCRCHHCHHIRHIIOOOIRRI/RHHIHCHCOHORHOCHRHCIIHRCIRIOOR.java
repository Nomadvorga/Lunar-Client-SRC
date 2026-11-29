package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.platform.NativeImage.Format;
import com.mojang.math.Quadrant;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHCCCICCIHOORHHIIORCHICRIROCI;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.renderer.block.dispatch.BlockModelRotation;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.BlockElementFace;
import net.minecraft.client.renderer.block.model.BlockFaceUV;
import net.minecraft.client.renderer.block.model.FaceBakery;
import net.minecraft.client.renderer.block.model.ItemOverrides;
import net.minecraft.client.renderer.block.model.ItemTransforms;
import net.minecraft.client.renderer.block.model.SimpleModelWrapper;
import net.minecraft.client.renderer.block.model.SingleVariant;
import net.minecraft.client.renderer.block.model.BlockElementFace.UVs;
import net.minecraft.client.renderer.texture.SpriteContents;
import net.minecraft.client.renderer.texture.SpriteLoader;
import net.minecraft.client.renderer.texture.Stitcher_v1_19_3;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.metadata.animation.AnimationMetadataSection;
import net.minecraft.client.resources.metadata.animation.FrameSize;
import net.minecraft.client.resources.model.BlockModelRotation_v1_16_1;
import net.minecraft.client.resources.model.BlockModelRotation_v1_21_11;
import net.minecraft.client.resources.model.SimpleBakedModel;
import net.minecraft.client.resources.model.ModelBaker.Interner;
import net.minecraft.client.resources.model.ModelBaker.PartCache;
import net.minecraft.client.resources.model.QuadCollection.Builder;
import net.minecraft.client.resources.model.geometry.BakedQuad.MaterialInfo;
import net.minecraft.client.resources.model.sprite.Material.Baked;
import net.minecraft.core.Direction;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceMetadata;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.jspecify.annotations.NonNull;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 15
)
@Mixin({SpriteLoader.class})
public class RHHIHCHCOHORHOCHRHCIIHRCIRIOOR {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 27
   )
   @Unique
   private static final FaceBakery lunar$bakery = new FaceBakery();
   @Final
   @Shadow
   public Identifier location;

   @WrapOperation(
      method = {"stitch"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/texture/Stitcher_v1_19_3;stitch()V"
      )}
   )
   private void lunar$onPrepareStitch(Stitcher_v1_19_3 var1, Operation<Void> var2) {
      if (TextureAtlas.LOCATION_BLOCKS.equals(this.location)) {
         byte var3 = 64;
         Identifier var4 = (Identifier)com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CCCRIROROCORHRRIIOCIOHRCROIOHH.OIHOOHCRRICOCCRHIHCIOIOHCOHOOR;
         NativeImage var5 = new NativeImage(Format.RGBA, var3, var3, true);
         CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var5, var4);
         FrameSize var6 = new FrameSize(var3, var3);
         SpriteContents var7;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
            var7 = new SpriteContents(var4, var6, var5);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19) {
            var7 = new SpriteContents(var4, var6, var5, ResourceMetadata.EMPTY);
         } else {
            var7 = new SpriteContents(var4, var6, var5, AnimationMetadataSection.EMPTY$v1_16_1);
         }

         var1.registerSprite(var7);
      }

      var2.call(new Object[]{var1});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 15
   )
   @WrapOperation(
      method = {"stitch"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/texture/SpriteLoader;getStitchedSprites$v1_19_3(Lnet/minecraft/client/renderer/texture/Stitcher_v1_19_3;)Ljava/util/Map;"
      )}
   )
   private Map lunar$stitch$v1_19_3(SpriteLoader var1, Stitcher_v1_19_3 var2, Operation<Map> var3) {
      Map var4 = (Map)var3.call(new Object[]{var1, var2});
      if (TextureAtlas.LOCATION_BLOCKS.equals(this.location)) {
         TextureAtlasSprite var5 = (TextureAtlasSprite)var4.get(
            (Identifier)com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CCCRIROROCORHRRIIOCIOHRCROIOHH.OIHOOHCRRICOCCRHIHCIOIOHCOHOOR
         );
         if (var5 != null) {
            this.lunar$makeBarrierModel(var5);
         }
      }

      return var4;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 16
   )
   @WrapOperation(
      method = {"stitch"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/texture/SpriteLoader;getStitchedSprites$v1_19_4(Lnet/minecraft/client/renderer/texture/Stitcher_v1_19_3;II)Ljava/util/Map;"
      )}
   )
   private Map lunar$stitch$v1_19_4(SpriteLoader var1, Stitcher_v1_19_3 var2, int var3, int var4, Operation<Map> var5) {
      Map var6 = (Map)var5.call(new Object[]{var1, var2, var3, var4});
      if (TextureAtlas.LOCATION_BLOCKS.equals(this.location)) {
         TextureAtlasSprite var7 = (TextureAtlasSprite)var6.get(
            (Identifier)com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CCCRIROROCORHRRIIOCIOHRCROIOHH.OIHOOHCRRICOCCRHIHCIOIOHCOHOOR
         );
         if (var7 != null) {
            this.lunar$makeBarrierModel(var7);
         }
      }

      return var6;
   }

   @Unique
   private void lunar$makeBarrierModel(TextureAtlasSprite var1) {
      Object var2;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 35) {
            Builder var3 = new Builder();
            Arrays.stream(Direction.values()).forEach(var3x -> var3.addCulledFace(var3x, this.lunar$bakeQuad(var1, var3x)));
            var2 = new SingleVariant(new SimpleModelWrapper(var3.build(), true, var1));
         } else {
            net.minecraft.client.resources.model.geometry.QuadCollection.Builder var4 = new net.minecraft.client.resources.model.geometry.QuadCollection.Builder();
            Arrays.stream(Direction.values()).forEach(var3x -> var4.addCulledFace(var3x, this.lunar$bakeQuad$v26_1(var1, var3x)));
            var2 = new net.minecraft.client.renderer.block.dispatch.SingleVariant(
               new net.minecraft.client.resources.model.SimpleModelWrapper(var4.build(), true, new Baked(var1, false))
            );
         }
      } else {
         HashMap var5 = new HashMap();
         Arrays.stream(Direction.values())
            .map(var2x -> this.lunar$bakeQuad(var1, var2x))
            .forEach(var1x -> var5.put(var1x.direction, Collections.singletonList(var1x)));
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 25) {
            var2 = new SimpleBakedModel(Collections.emptyList(), var5, true, true, true, var1, ItemTransforms.NO_TRANSFORMS, ItemOverrides.EMPTY);
         } else {
            var2 = new SimpleBakedModel(Collections.emptyList(), var5, true, true, true, var1, ItemTransforms.NO_TRANSFORMS);
         }
      }

      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OHRHORRHHRICOCIHCHORICOCRHRCCO.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHIRCHOHCCIOIORIHHOIOHORCCHICH = var2;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 35
   )
   @Unique
   private BakedQuad lunar$bakeQuad(TextureAtlasSprite var1, Direction var2) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 23) {
         return lunar$bakery.bakeQuad$v1_19_3(
            new Vector3f(0.0F, 0.0F, 0.0F),
            new Vector3f(16.0F, 16.0F, 16.0F),
            new BlockElementFace(var2, -1, "#" + var2.getSerializedName(), new BlockFaceUV(new float[]{0.0F, 0.0F, 16.0F, 16.0F}, 0)),
            var1,
            var2,
            BlockModelRotation_v1_16_1.X0_Y0,
            null,
            true,
            var1.contents$v1_19_3().name()
         );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 25) {
         return lunar$bakery.bakeQuad$v1_21_0(
            new Vector3f(0.0F, 0.0F, 0.0F),
            new Vector3f(16.0F, 16.0F, 16.0F),
            new BlockElementFace(var2, -1, "#" + var2.getSerializedName(), new BlockFaceUV(new float[]{0.0F, 0.0F, 16.0F, 16.0F}, 0)),
            var1,
            var2,
            BlockModelRotation_v1_16_1.X0_Y0,
            null,
            true
         );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 27) {
         return lunar$bakery.bakeQuad$v1_21_2(
            new Vector3f(0.0F, 0.0F, 0.0F),
            new Vector3f(16.0F, 16.0F, 16.0F),
            new BlockElementFace(var2, -1, "#" + var2.getSerializedName(), new BlockFaceUV(new float[]{0.0F, 0.0F, 16.0F, 16.0F}, 0)),
            var1,
            var2,
            BlockModelRotation_v1_16_1.X0_Y0,
            null,
            true,
            0
         );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 28) {
         return FaceBakery.bakeQuad$v1_21_4(
            new Vector3f(0.0F, 0.0F, 0.0F),
            new Vector3f(16.0F, 16.0F, 16.0F),
            new BlockElementFace(var2, -1, "#" + var2.getSerializedName(), new BlockFaceUV(new float[]{0.0F, 0.0F, 16.0F, 16.0F}, 0)),
            var1,
            var2,
            BlockModelRotation_v1_16_1.X0_Y0,
            null,
            true,
            0
         );
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 35
            ? FaceBakery.bakeQuad$v1_21_5(
               new Vector3f(0.0F, 0.0F, 0.0F),
               new Vector3f(16.0F, 16.0F, 16.0F),
               new BlockElementFace(var2, -1, "#" + var2.getSerializedName(), new UVs(0.0F, 0.0F, 16.0F, 16.0F), Quadrant.R0),
               var1,
               var2,
               BlockModelRotation_v1_16_1.X0_Y0,
               null,
               true,
               0
            )
            : FaceBakery.bakeQuad$v1_21_11(
               new PartCache() {
                  @NonNull
                  public Vector3fc vector(@NonNull Vector3fc var1) {
                     return var1;
                  }
               },
               new Vector3f(0.0F, 0.0F, 0.0F),
               new Vector3f(16.0F, 16.0F, 16.0F),
               new BlockElementFace(var2, -1, "#" + var2.getSerializedName(), new UVs(0.0F, 0.0F, 16.0F, 16.0F), Quadrant.R0),
               var1,
               var2,
               BlockModelRotation_v1_21_11.IDENTITY,
               null,
               true,
               0
            );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Unique
   private net.minecraft.client.resources.model.geometry.BakedQuad lunar$bakeQuad$v26_1(TextureAtlasSprite var1, Direction var2) {
      Vector3f var3 = new Vector3f(0.0F, 0.0F, 0.0F);
      Vector3f var4 = new Vector3f(16.0F, 16.0F, 16.0F);
      net.minecraft.client.resources.model.cuboid.CuboidFace.UVs var5 = new net.minecraft.client.resources.model.cuboid.CuboidFace.UVs(0.0F, 0.0F, 16.0F, 16.0F);
      Baked var6 = new Baked(var1, false);
      MaterialInfo var7;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         var7 = MaterialInfo.of$v26_3(
            var6,
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.bridge$computeMaterialTransparency(
               var6, var5
            ),
            -1,
            null,
            0
         );
      } else {
         var7 = MaterialInfo.of$v26_1(
            var6,
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.bridge$computeMaterialTransparency(
               var6, var5
            ),
            -1,
            true,
            0
         );
      }

      return net.minecraft.client.resources.model.cuboid.FaceBakery.bakeQuad(new Interner() {
         public Vector3fc vector(Vector3fc var1) {
            return var1;
         }

         public MaterialInfo materialInfo(MaterialInfo var1) {
            return var1;
         }
      }, var3, var4, var5, Quadrant.R0, var7, var2, BlockModelRotation.IDENTITY, null);
   }
}
