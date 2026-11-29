package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.mojang.blaze3d.vertex.PoseStack;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Optional;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.block.BlockModelRenderState;
import net.minecraft.client.renderer.block.BlockModelResolver;
import net.minecraft.client.renderer.block.BlockRenderDispatcher;
import net.minecraft.client.renderer.block.model.BlockDisplayContext;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;

public class RHCIRCIHHHIORORHORCHCOIHCRHRHR
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2,
      int var3,
      int var4
   ) {
      BlockState var5 = ((Block)var2).defaultBlockState();
      PoseStack var6 = (PoseStack)var1.OCIIRCIIRRIOCCHRHIICIIOROHCOCO().HOCOHICHOHIORIOCHOCOHOIRIOIORR();
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         if (var5.getRenderShape() != RenderShape.INVISIBLE) {
            Minecraft var11 = Minecraft.getInstance();
            BlockModelResolver var12 = var11.entityRenderDispatcher.blockModelResolver$v26_1;
            BlockModelRenderState var14 = new BlockModelRenderState();
            var12.update(var14, var5, BlockDisplayContext.create());
            var14.submit(var6, var11.levelRenderer.submitNodeStorage$v1_21_9, var4, OverlayTexture.NO_OVERLAY, 0);
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.ROIOORHHOCHOHROOHIRCCICHHHORIC();
            } else {
               var11.gameRenderer.featureRenderDispatcher$v1_21_9.renderAllFeatures$v1_21_9();
            }
         }
      } else {
         Optional var7 = var1.OCIIRCIIRRIOCCHRHIICIIOROHCOCO().CCRIIOCIROOCIOOORCOHIOORHRHHCC();
         if (var7.isPresent()
            && var7.get() instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI var8
            )
          {
            MultiBufferSource var13 = (MultiBufferSource)var8;
            BlockRenderDispatcher var10 = Minecraft.getInstance().getBlockRenderer$v1_16_1();
            var10.renderSingleBlock(var5, var6, var13, var4, OverlayTexture.NO_OVERLAY);
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 35) {
               var8.bridge$endBatch(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)ItemBlockRenderTypes.getRenderType$v1_21_11(
                     var5
                  )
               );
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
               var8.bridge$endBatch(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)ItemBlockRenderTypes.getRenderType$v1_21_2(
                     var5
                  )
               );
            } else {
               var8.bridge$endBatch(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)ItemBlockRenderTypes.getRenderType$v1_16_1(
                     var5, false
                  )
               );
            }
         }
      }
   }

   public void IHCRCOIIIHICHOICHOIOIOOCRCIROR() {
   }
}
