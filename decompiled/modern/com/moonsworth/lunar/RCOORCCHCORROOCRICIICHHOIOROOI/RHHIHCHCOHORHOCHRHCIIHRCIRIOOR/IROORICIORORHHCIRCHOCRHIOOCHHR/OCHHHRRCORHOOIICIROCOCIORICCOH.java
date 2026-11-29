package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.VertexMultiConsumer;
import com.mojang.blaze3d.vertex.VertexMultiConsumer.Double;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CRORHCOICCROICICCIOHROHOCIROOR;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.IICORCHRCRCHRIRHCRRORIIRORCHCC;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Optional;
import java.util.function.BiFunction;
import java.util.function.Function;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.RenderStateShard;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.RenderStateShard.TextureStateShard;
import net.minecraft.client.renderer.RenderType.CompositeRenderType;
import net.minecraft.client.renderer.RenderType.CompositeState;
import net.minecraft.client.renderer.RenderType.OutlineProperty;
import net.minecraft.resources.Identifier;
import net.minecraft.util.TriState;
import net.minecraft.util.Util;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 29,
   max = 34
)
public class OCHHHRRCORHOOIICIROCOCIORICCOH {
   private static final RenderPipeline CRCRIHICICOORRCCRCICCIHCRHRIIO = CRORHCOICCROICICCIOHROHOCIROOR.bridge$register$v1_21_5(
      RenderPipeline.builder$v1_21_5(new Snippet[]{RenderPipelines.OUTLINE_SNIPPET$v1_21_5})
         .withLocation("pipeline/outline_cull_lunar_depth")
         .withDepthTestFunction$v1_21_5(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withDepthBias$v1_21_5(-1.0F, -10.0F)
         .withDepthWrite$v1_21_5(false)
         .build()
   );
   private static final RenderPipeline IHIIRROIOICHIHRIHOCOCOOIRIROHI = CRORHCOICCROICICCIOHROHOCIROOR.bridge$register$v1_21_5(
      RenderPipeline.builder$v1_21_5(new Snippet[]{RenderPipelines.OUTLINE_SNIPPET$v1_21_5})
         .withLocation("pipeline/outline_no_cull_lunar_depth")
         .withCull(false)
         .withDepthTestFunction$v1_21_5(DepthTestFunction.LEQUAL_DEPTH_TEST)
         .withDepthBias$v1_21_5(-1.0F, -10.0F)
         .withDepthWrite$v1_21_5(false)
         .build()
   );
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   private static BiFunction<Identifier, Boolean, RenderType> CORHCRCCCIRIRICHHIIHCCIIOOIHHH;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 29
   )
   private static BiFunction<Identifier, Boolean, RenderType> IIIRRHIOROCIROOICRIROHIOHOICHR;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 29
   )
   private static RenderType CIHOHRHCCIIHROIICOIICCHCHRHHOH(Identifier var0, Boolean var1) {
      return IICORCHRCRCHRIRHCRRORIIRORCHCC.bridge$create$v1_21_5(
         "outline_lunar_depth",
         1536,
         var1 ? CRCRIHICICOORRCCRCICCIHCRHRIIO : IHIIRROIOICHIHRIHOCOCOOIRIROHI,
         ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH)((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH)((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH)CompositeState.builder())
                  .bridge$setTextureState$v1_17_0(new TextureStateShard(var0, TriState.FALSE, false)))
               .bridge$setOutputState(RenderStateShard.OUTLINE_TARGET))
            .bridge$createCompositeState(OutlineProperty.IS_OUTLINE)
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   private static RenderType CCCRIROROCORHRRIIOCIOHRCROIOHH(Identifier var0, Boolean var1) {
      return IICORCHRCRCHRIRHCRRORIIRORCHCC.bridge$create$v1_21_5(
         "outline_lunar_depth",
         1536,
         var1 ? CRCRIHICICOORRCCRCICCIHCRHRIIO : IHIIRROIOICHIHRIHOCOCOOIRIROHI,
         ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH)((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH)((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH)CompositeState.builder())
                  .bridge$setTextureState$v1_17_0(new TextureStateShard(var0, false)))
               .bridge$setOutputState(RenderStateShard.OUTLINE_TARGET))
            .bridge$createCompositeState(OutlineProperty.IS_OUTLINE)
      );
   }

   public static VertexConsumer RHCIRCIHHHIORORHORCHCOIHCRHRHR(Function<RenderType, VertexConsumer> var0, RenderType var1, boolean var2) {
      if (var1.isOutline()) {
         if (var2
            && var1
               != com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.COIOOCOIHICCICORCHHHCIRRCIROOI
            )
          {
            Optional var3 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1);
            if (var3.isPresent()) {
               return (VertexConsumer)var0.apply((RenderType)var3.get());
            }
         }
      } else {
         Optional var7 = var1.outline();
         if (var7.isPresent() && var2) {
            Optional var4 = RHCIRCIHHHIORORHORCHCOIHCRHRHR((RenderType)var7.get());
            if (var4.isPresent()) {
               VertexConsumer var5 = (VertexConsumer)var0.apply(var1);
               if (var5 instanceof Double var6) {
                  return VertexMultiConsumer.create((VertexConsumer)var0.apply((RenderType)var4.get()), var6.second);
               }

               return (VertexConsumer)var0.apply((RenderType)var4.get());
            }
         }
      }

      return (VertexConsumer)var0.apply(var1);
   }

   private static Optional<RenderType> RHCIRCIHHHIORORHORCHCOIHCRHRHR(RenderType var0) {
      if (var0 instanceof CompositeRenderType var1) {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30
            ? ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CRRCORCHIOCRROCCCHRORCOORCCRCI)var1.state
                  .textureState$v1_17_0)
               .bridge$cutoutTexture()
               .map(var1x -> CORHCRCCCIRIRICHHIIHCCIIOOIHHH.apply(var1x, var1.renderPipeline$v1_21_5.isCull$v1_21_5()))
            : ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CRRCORCHIOCRROCCCHRORCOORCCRCI)var1.state
                  .textureState$v1_17_0)
               .bridge$cutoutTexture()
               .map(var1x -> IIIRRHIOROCIROOICRIROHIOHOICHR.apply(var1x, var1.renderPipeline$v1_21_5.isCull$v1_21_5()));
      } else {
         return Optional.empty();
      }
   }

   static {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         CORHCRCCCIRIRICHHIIHCCIIOOIHHH = Util.memoize$v1_17_0(OCHHHRRCORHOOIICIROCOCIORICCOH::CCCRIROROCORHRRIIOCIOHRCROIOHH);
      }

      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 29) {
         IIIRRHIOROCIROOICRIROHIOHOICHR = Util.memoize$v1_17_0(OCHHHRRCORHOOIICIROCOCIORICCOH::CIHOHRHCCIIHROIICOIICCHCHRHHOH);
      }
   }
}
