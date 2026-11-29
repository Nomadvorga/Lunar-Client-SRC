package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.lunarclient.apollo.module.coloredfire.ColoredFireModule;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.feature.FlameFeatureRenderer_v26_2;
import net.minecraft.client.renderer.feature.FlameFeatureRenderer_v26_2.Submit;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.sprite.SpriteId;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 39
)
@Mixin({FlameFeatureRenderer_v26_2.class})
public class CCCRIROROCORHRRIIOCIOHRCROIOHH {
   @Unique
   private static final SpriteId LUNAR$FIRE_SPRITE_0 = new SpriteId(TextureAtlas.LOCATION_BLOCKS, Identifier.newInstance("minecraft", "block/fire_0"));
   @Unique
   private static final SpriteId LUNAR$FIRE_SPRITE_1 = new SpriteId(TextureAtlas.LOCATION_BLOCKS, Identifier.newInstance("minecraft", "block/fire_1"));
   @Unique
   private static com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI lunar$currentRenderEntity;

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

   @Inject(
      method = {"prepare"},
      at = {@At("HEAD")}
   )
   private void apollo$renderFlame$v26_2(Submit var1, VertexConsumer var2, TextureAtlasSprite var3, TextureAtlasSprite var4, CallbackInfo var5) {
      lunar$currentRenderEntity = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var1.entityRenderState();
   }

   @ModifyVariable(
      method = {"prepare"},
      at = {@At("HEAD")},
      ordinal = 0
   )
   private TextureAtlasSprite apollo$renderFlame$sprite0$v26_2(TextureAtlasSprite var1) {
      return this.apollo$renderFlameSprite(var1, LUNAR$FIRE_SPRITE_0);
   }

   @ModifyVariable(
      method = {"prepare"},
      at = {@At("HEAD")},
      ordinal = 1
   )
   private TextureAtlasSprite apollo$renderFlame$sprite1$v26_2(TextureAtlasSprite var1) {
      return this.apollo$renderFlameSprite(var1, LUNAR$FIRE_SPRITE_1);
   }

   @ModifyConstant(
      method = {"fireVertex"},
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
      method = {"prepare"},
      at = {@At("TAIL")}
   )
   private void apollo$renderFlame$tail(CallbackInfo var1) {
      lunar$currentRenderEntity = null;
   }
}
