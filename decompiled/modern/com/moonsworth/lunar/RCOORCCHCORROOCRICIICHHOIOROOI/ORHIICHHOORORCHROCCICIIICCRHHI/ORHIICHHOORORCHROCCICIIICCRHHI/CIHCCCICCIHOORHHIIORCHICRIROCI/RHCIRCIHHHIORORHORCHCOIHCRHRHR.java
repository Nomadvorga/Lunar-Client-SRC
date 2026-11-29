package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHCCCICCIHOORHHIIORCHICRIROCI;

import com.mojang.authlib.GameProfile;
import com.mojang.blaze3d.vertex.PoseStack;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.UUID;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.model.ItemTransforms.TransformType;
import net.minecraft.client.renderer.blockentity.SkullBlockRenderer_v1_17_0;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ResolvableProfile;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SkullBlock.Type;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.LocalCapture;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 27
)
@Mixin({BlockEntityWithoutLevelRenderer.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   @Inject(
      method = {"renderRaw"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/blockentity/SkullBlockRenderer_v1_16_1;renderSkull(Lnet/minecraft/core/Direction;FLnet/minecraft/world/level/block/SkullBlock$Type;Lcom/mojang/authlib/GameProfile;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V"
      )},
      locals = LocalCapture.CAPTURE_FAILHARD,
      require = 0,
      expect = 0
   )
   private void lunar$renderRaw(
      ItemStack var1, PoseStack var2, MultiBufferSource var3, int var4, int var5, CallbackInfo var6, Item var7, Block var8, GameProfile var9
   ) {
      if (!com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CHHIRRCHHRIOHOHCIHRCRHHOHHRHCR().isEmpty()) {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HRRHIRHIICRICHHIORIORIORRRIHRC.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            (IROORICIORORHHCIRCHOCRHIOOCHHR)var1,
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var9
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   @Inject(
      method = {"renderByItem$v1_16_1", "method_3166"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/blockentity/SkullBlockRenderer_v1_16_1;renderSkull (Lnet/minecraft/core/Direction;FLnet/minecraft/world/level/block/SkullBlock$Type;Lcom/mojang/authlib/GameProfile;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;I)V"
      )},
      locals = LocalCapture.CAPTURE_FAILHARD,
      require = 0,
      expect = 0
   )
   private void lunar$renderByItem(
      ItemStack var1,
      TransformType var2,
      PoseStack var3,
      MultiBufferSource var4,
      int var5,
      int var6,
      CallbackInfo var7,
      Item var8,
      Block var9,
      GameProfile var10
   ) {
      if (!com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CHHIRRCHHRIOHOHCIHRCRHHOHHRHCR().isPresent()) {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HRRHIRHIICRICHHIORIORIORRRIHRC.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            (IROORICIORORHHCIRCHOCRHIOOCHHR)var1,
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var10
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 9,
      max = 21
   )
   @Redirect(
      method = {"renderByItem$v1_16_1", "renderByItem$v1_19_4", "method_3166", "renderRaw"},
      require = 1,
      allow = 1,
      expect = 1,
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/blockentity/SkullBlockRenderer_v1_17_0;getRenderType$v1_17_0(Lnet/minecraft/world/level/block/SkullBlock$Type;Lcom/mojang/authlib/GameProfile;)Lnet/minecraft/client/renderer/RenderType;"
      )}
   )
   private RenderType lunar$associateSkullItem(Type var1, GameProfile var2, ItemStack var3) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HRRHIRHIICRICHHIORIORIORRRIHRC.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         (IROORICIORORHHCIRCHOCRHIOOCHHR)var3,
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var2
      );
      return SkullBlockRenderer_v1_17_0.getRenderType$v1_17_0(var1, var2);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22
   )
   @Redirect(
      method = {"renderByItem$v1_16_1", "renderByItem$v1_19_4", "method_3166", "renderRaw"},
      require = 1,
      allow = 1,
      expect = 1,
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/blockentity/SkullBlockRenderer_v1_17_0;getRenderType$v1_20_5(Lnet/minecraft/world/level/block/SkullBlock$Type;Lnet/minecraft/world/item/component/ResolvableProfile;)Lnet/minecraft/client/renderer/RenderType;"
      )}
   )
   private RenderType lunar$associateSkullItem$v1_20_5(Type var1, ResolvableProfile var2, ItemStack var3) {
      if (var2 == null) {
         return SkullBlockRenderer_v1_17_0.getRenderType$v1_20_5(var1, null);
      } else {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HRRHIRHIICRICHHIORIORIORRRIHRC.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            (IROORICIORORHHCIRCHOCRHIOOCHHR)var3,
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var2.gameProfile$v1_20_5()
         );
         return SkullBlockRenderer_v1_17_0.getRenderType$v1_20_5(var1, var2);
      }
   }

   @Inject(
      method = {"renderByItem$v1_16_1", "renderByItem$v1_19_4", "method_3166", "renderRaw"},
      require = 1,
      allow = 1,
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/PoseStack;pushPose()V",
         ordinal = 0,
         shift = Shift.AFTER
      )}
   )
   private void lunar$shieldPre(CallbackInfo var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CICIRIHIHICHRCICCCHORCIHCORROO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OIICRRCRRRHIRICOCRCRHHRROCHRCH();
      int var3 = -1;
      UUID var4 = var2.ROOROCRCHOCROCRROIOOHHIHIIRICR();
      var2.IHORCHICRROCRHOIHCOIRHCIHIHCII(null);
      if (var4 != null && var2.isEnabled() && (Boolean)var2.CCRHOIOROCCROOHRIHCIIOHORHIHRI().get()) {
         var3 = var2.OIOHOIHIOIHOOIRCICHCHROCIHIHCR(var4);
      }

      var2.HIIRRCRRCIICRRIRICCOHRROHIOICO(var3);
   }

   @Inject(
      method = {"renderByItem$v1_16_1", "renderByItem$v1_19_4", "method_3166", "renderRaw"},
      require = 1,
      allow = 1,
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/vertex/PoseStack;popPose()V",
         ordinal = 0,
         shift = Shift.AFTER
      )}
   )
   private void lunar$shieldPost(CallbackInfo var1) {
      OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OIICRRCRRRHIRICOCRCRHHRROCHRCH()
         .HIIRRCRRCIICRRIRICCOHRROHIOICO(-1);
   }
}
