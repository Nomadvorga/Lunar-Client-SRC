package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.lunarclient.apollo.module.coloredfire.ColoredFireModule;
import com.mojang.blaze3d.vertex.PoseStack.Pose;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.feature.FlameFeatureRenderer_v1_21_9;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.AtlasManager;
import net.minecraft.client.resources.model.Material;
import net.minecraft.client.resources.model.sprite.SpriteId;
import net.minecraft.resources.Identifier;
import org.joml.Quaternionf;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 33,
   max = 38
)
@Mixin({FlameFeatureRenderer_v1_21_9.class})
public class CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 35
   )
   @Unique
   private static final Material LUNAR$FIRE_MATERIAL_0 = new Material(TextureAtlas.LOCATION_BLOCKS, Identifier.newInstance("minecraft", "block/fire_0"));
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 35
   )
   @Unique
   private static final Material LUNAR$FIRE_MATERIAL_1 = new Material(TextureAtlas.LOCATION_BLOCKS, Identifier.newInstance("minecraft", "block/fire_1"));
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Unique
   private static final SpriteId LUNAR$FIRE_SPRITE_0 = new SpriteId(TextureAtlas.LOCATION_BLOCKS, Identifier.newInstance("minecraft", "block/fire_0"));
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Unique
   private static final SpriteId LUNAR$FIRE_SPRITE_1 = new SpriteId(TextureAtlas.LOCATION_BLOCKS, Identifier.newInstance("minecraft", "block/fire_1"));
   @Unique
   private static com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI lunar$currentRenderEntity;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 35
   )
   @Unique
   private TextureAtlasSprite apollo$renderFlameSprite(TextureAtlasSprite var1, Material var2) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
         .CRRCORCHIOCRROCCCHRORCOORCCRCI(ColoredFireModule.class)
         .filter(
            var0 -> lunar$currentRenderEntity != null
                  && ((com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var0)
                     .ORHIICHHOORORCHROCCICIIICCRHHI(lunar$currentRenderEntity)
         )
         .map(var1x -> Minecraft.getInstance().atlasManager$v1_21_9.get(var2))
         .orElse(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Unique
   private TextureAtlasSprite apollo$renderFlameSprite(TextureAtlasSprite var1, SpriteId var2) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
         .CRRCORCHIOCRROCCCHRORCOORCCRCI(ColoredFireModule.class)
         .filter(
            var0 -> lunar$currentRenderEntity != null
                  && ((com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var0)
                     .ORHIICHHOORORCHROCCICIIICCRHHI(lunar$currentRenderEntity)
         )
         .map(var1x -> Minecraft.getInstance().atlasManager$v26_1.get(var2))
         .orElse(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 35
   )
   @Inject(
      method = {"renderFlame$v1_21_9"},
      at = {@At("HEAD")}
   )
   private void apollo$renderFlame$v1_21_9(Pose var1, MultiBufferSource var2, EntityRenderState var3, Quaternionf var4, AtlasManager var5, CallbackInfo var6) {
      lunar$currentRenderEntity = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var3;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Inject(
      method = {"renderFlame$v26_1"},
      at = {@At("HEAD")}
   )
   private void apollo$renderFlame$v26_1(
      Pose var1,
      MultiBufferSource var2,
      EntityRenderState var3,
      Quaternionf var4,
      net.minecraft.client.resources.model.sprite.AtlasManager var5,
      CallbackInfo var6
   ) {
      lunar$currentRenderEntity = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var3;
   }

   @ModifyVariable(
      method = {"renderFlame$v1_21_9", "renderFlame$v26_1"},
      at = {@At("STORE")},
      ordinal = 0
   )
   private TextureAtlasSprite apollo$renderFlame$sprite0(TextureAtlasSprite var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 35
         ? this.apollo$renderFlameSprite(var1, LUNAR$FIRE_MATERIAL_0)
         : this.apollo$renderFlameSprite(var1, LUNAR$FIRE_SPRITE_0);
   }

   @ModifyVariable(
      method = {"renderFlame$v1_21_9", "renderFlame$v26_1"},
      at = {@At("STORE")},
      ordinal = 1
   )
   private TextureAtlasSprite apollo$renderFlame$sprite1(TextureAtlasSprite var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 35
         ? this.apollo$renderFlameSprite(var1, LUNAR$FIRE_MATERIAL_1)
         : this.apollo$renderFlameSprite(var1, LUNAR$FIRE_SPRITE_1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 35
   )
   @ModifyConstant(
      method = {"fireVertex$v1_21_9"},
      constant = {@Constant(
         intValue = -1,
         ordinal = 0
      )}
   )
   private static int apollo$fireVertex$v1_21_9(int var0) {
      return lunar$currentRenderEntity == null
         ? var0
         : 0xFF000000
            | OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
               .CRRCORCHIOCRROCCCHRORCOORCCRCI(ColoredFireModule.class)
               .map(
                  var0x -> ((com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var0x)
                        .CIHOHRHCCIIHROIICOIICCHCHRHHOH(lunar$currentRenderEntity)
               )
               .orElse(var0);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @ModifyConstant(
      method = {"fireVertex$v26_1"},
      constant = {@Constant(
         intValue = -1,
         ordinal = 0
      )}
   )
   private static int apollo$fireVertex$v26_1(int var0) {
      return lunar$currentRenderEntity == null
         ? var0
         : 0xFF000000
            | OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .ROIHROIHRORORHOOHIOHHRCRHCCIHC()
               .CRRCORCHIOCRROCCCHRORCOORCCRCI(ColoredFireModule.class)
               .map(
                  var0x -> ((com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH)var0x)
                        .CIHOHRHCCIIHROIICOIICCHCHRHHOH(lunar$currentRenderEntity)
               )
               .orElse(var0);
   }

   @Inject(
      method = {"renderFlame$v1_21_9", "renderFlame$v26_1"},
      at = {@At("TAIL")}
   )
   private void apollo$renderFlame$tail(CallbackInfo var1) {
      lunar$currentRenderEntity = null;
   }
}
