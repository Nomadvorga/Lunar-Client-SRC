package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.VertexMultiConsumer;
import com.mojang.blaze3d.vertex.VertexMultiConsumer.Double;
import com.mojang.renderpearl.api.pipeline.CompareOp;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.COCRRIIORICRHHIIIIORHRCHRIOCHR;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CRORHCOICCROICICCIOHROHOCIROOR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import it.unimi.dsi.fastutil.objects.Object2ObjectLinkedOpenHashMap;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.BiFunction;
import java.util.function.Function;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.MultiBufferSource.BufferSource;
import net.minecraft.client.renderer.rendertype.OutputTarget;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderSetup.OutlineProperty;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 35
)
public class CRRCORCHIOCRROCCCHRORCOORCCRCI {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({35})
   private static com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI ORCIHORHOCOIIICHHHOHRHIRCHCIIC;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({35})
   private static com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI CRROOIHOCCOHIORHHIIIIOIIHCOROC;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   private static com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI OCOIHRCCRICRRCIOHOICRHCCORIRIH;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   private static com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI OOCOHHRORHIHIRRCRCCOOHICOOOCOR;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   private static BiFunction<Identifier, Boolean, RenderType> RHHOHIORRHOCCCCCCCCHOORRIOORCI;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   private static List<RenderType> IRRHCIHIIRHCOHIHHOIOOCIRCRIHIC;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   private static List<Object2ObjectLinkedOpenHashMap<RenderType, ByteBufferBuilder>> RROCCOOOHIHRHOROICCIHOHRHCOHOR;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({35})
   private static RenderType RHCIRCIHHHIORORHORCHCOIHCRHRHR(Identifier var0, Boolean var1) {
      return COCRRIIORICRHHIIIIORHRCHRIOCHR.bridge$create(
         "outline_lunar_depth",
         RenderSetup.builder$v1_21_11((RenderPipeline)(var1 ? ORCIHORHOCOIIICHHHOHRHIRCHCIIC : CRROOIHOCCOHIORHHIIIIOIIHCOROC))
            .withTexture("Sampler0", var0)
            .setOutputTarget$v1_21_11(OutputTarget.OUTLINE_TARGET)
            .setOutline(OutlineProperty.IS_OUTLINE)
            .createRenderSetup()
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 39
   )
   private static RenderType OROIHROHIRIOOOCCICOOOICHRCOCHI(Identifier var0, Boolean var1) {
      RenderType var2 = COCRRIIORICRHHIIIIORHRCHRIOCHR.bridge$create(
         "outline_lunar_depth",
         RenderSetup.builder$v1_21_11((RenderPipeline)(var1 ? OCOIHRCCRICRRCIOHOICRHCCORIRIH : OOCOHHRORHIHIRRCRCCOOHICOOOCOR))
            .withTexture("Sampler0", var0)
            .setOutputTarget$v1_21_11(OutputTarget.OUTLINE_TARGET)
            .setOutline(OutlineProperty.IS_OUTLINE)
            .createRenderSetup()
      );
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 38) {
         IRRHCIHIIRHCOHIHHOIOOCIRCRIHIC.add(var2);

         for (Object2ObjectLinkedOpenHashMap var4 : RROCCOOOHIHRHOROICCIHOHRHCOHOR) {
            var4.put(var2, new ByteBufferBuilder(var2.bufferSize$v1_21_11()));
         }
      }

      return var2;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   private static RenderType ORHIICHHOORORCHROCCICIIICCRHHI(Identifier var0, Boolean var1) {
      RenderType var2 = COCRRIIORICRHHIIIIORHRCHRIOCHR.bridge$create(
         "outline_lunar_depth",
         RenderSetup.builder$v26_3((com.mojang.renderpearl.api.pipeline.RenderPipeline)(var1 ? OCOIHRCCRICRRCIOHOICRHCCORIRIH : OOCOHHRORHIHIRRCRCCOOHICOOOCOR))
            .withTexture("Sampler0", var0)
            .setOutline(OutlineProperty.IS_OUTLINE)
            .createRenderSetup()
      );
      ((HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)var2)
         .bridge$setRenderTarget(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI)Minecraft.getInstance()
               .levelRenderer
               .targets$v1_21_2
               .entityOutline
         );
      return var2;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   public static BufferSource RHCIRCIHHHIORORHORCHCOIHCRHRHR(ByteBufferBuilder var0) {
      Object2ObjectLinkedOpenHashMap var1 = new Object2ObjectLinkedOpenHashMap();

      for (RenderType var3 : IRRHCIHIIRHCOHIHHOIOOCIRCRIHIC) {
         var1.put(var3, new ByteBufferBuilder(var3.bufferSize$v1_21_11()));
      }

      RROCCOOOHIHRHOROICCIHOHRHCOHOR.add(var1);

      try {
         for (Constructor var5 : BufferSource.class.getDeclaredConstructors()) {
            if (var5.getParameterCount() == 2 && var5.getParameterTypes()[0] == ByteBufferBuilder.class) {
               var5.setAccessible(true);
               return (BufferSource)var5.newInstance(var0, var1);
            }
         }
      } catch (IllegalAccessException | InvocationTargetException | InstantiationException var6) {
         throw new RuntimeException(var6);
      }

      throw new IllegalStateException();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35,
      max = 38
   )
   public static VertexConsumer RHCIRCIHHHIORORHORCHCOIHCRHRHR(Function<RenderType, VertexConsumer> var0, RenderType var1, boolean var2) {
      if (var1.isOutline()) {
         if (var2
            && var1
               != com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.COIOOCOIHICCICORCHHHCIRRCIROOI
            )
          {
            Optional var3 = ORHIICHHOORORCHROCCICIIICCRHHI(var1);
            if (var3.isPresent()) {
               return (VertexConsumer)var0.apply((RenderType)var3.get());
            }
         }
      } else {
         Optional var7 = var1.outline();
         if (var7.isPresent() && var2) {
            Optional var4 = ORHIICHHOORORCHROCCICIIICCRHHI((RenderType)var7.get());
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

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   public static RenderType OROIHROHIRIOOOCCICOOOICHRCOCHI(RenderType var0) {
      return var0
               != com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.COIOOCOIHICCICORCHHHCIRRCIROOI
            && var0
               != com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.CROOIRHCRIRHHCRICOOCICHHIOIORR
         ? ORHIICHHOORORCHROCCICIIICCRHHI(var0).orElse(var0)
         : var0;
   }

   private static Optional<RenderType> ORHIICHHOORORCHROCCICIIICCRHHI(RenderType var0) {
      return var0.state
         .textures
         .values()
         .stream()
         .findFirst()
         .map(
            var1 -> OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40
                  ? RHHOHIORRHOCCCCCCCCHOORRIOORCI.apply(var1.location(), var0.state.pipeline$v26_3.isCull())
                  : RHHOHIORRHOCCCCCCCCHOORRIOORCI.apply(var1.location(), var0.state.pipeline$v1_21_11.isCull$v1_21_5())
         );
   }

   static {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36 && OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 38) {
         IRRHCIHIIRHCOHIHHOIOOCIRCRIHIC = new ArrayList<>();
         RROCCOOOHIHRHOROICCIHOHRHCOHOR = new ArrayList<>();
      }

      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 35) {
         ORCIHORHOCOIIICHHHOHRHIRCHCIIC = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)CRORHCOICCROICICCIOHROHOCIROOR.bridge$register$v1_21_5(
            RenderPipeline.builder$v1_21_5(new Snippet[]{RenderPipelines.OUTLINE_SNIPPET$v1_21_5})
               .withLocation("pipeline/outline_cull_lunar_depth")
               .withDepthTestFunction$v1_21_5(DepthTestFunction.LEQUAL_DEPTH_TEST)
               .withDepthBias$v1_21_5(-1.0F, -10.0F)
               .withDepthWrite$v1_21_5(false)
               .build()
         );
         CRROOIHOCCOHIORHHIIIIOIIHCOROC = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)CRORHCOICCROICICCIOHROHOCIROOR.bridge$register$v1_21_5(
            RenderPipeline.builder$v1_21_5(new Snippet[]{RenderPipelines.OUTLINE_SNIPPET$v1_21_5})
               .withLocation("pipeline/outline_no_cull_lunar_depth")
               .withCull(false)
               .withDepthTestFunction$v1_21_5(DepthTestFunction.LEQUAL_DEPTH_TEST)
               .withDepthBias$v1_21_5(-1.0F, -10.0F)
               .withDepthWrite$v1_21_5(false)
               .build()
         );
         RHHOHIORRHOCCCCCCCCHOORRIOORCI = Util.memoize$v1_17_0(CRRCORCHIOCRROCCCHRORCOORCCRCI::RHCIRCIHHHIORORHORCHCOIHCRHRHR);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         OCOIHRCCRICRRCIOHOICRHCCORIRIH = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)CRORHCOICCROICICCIOHROHOCIROOR.bridge$register$v26_3(
            com.mojang.renderpearl.api.pipeline.RenderPipeline.builder(
                  new com.mojang.renderpearl.api.pipeline.RenderPipeline.Snippet[]{RenderPipelines.OUTLINE_SNIPPET$v26_3}
               )
               .withLocation("pipeline/outline_cull_lunar_depth")
               .withDepthStencilState(DepthStencilState.newInstance(CompareOp.GREATER_THAN_OR_EQUAL, false, 1.0F, 10.0F))
               .build()
         );
         OOCOHHRORHIHIRRCRCCOOHICOOOCOR = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)CRORHCOICCROICICCIOHROHOCIROOR.bridge$register$v26_3(
            com.mojang.renderpearl.api.pipeline.RenderPipeline.builder(
                  new com.mojang.renderpearl.api.pipeline.RenderPipeline.Snippet[]{RenderPipelines.OUTLINE_SNIPPET$v26_3}
               )
               .withLocation("pipeline/outline_no_cull_lunar_depth")
               .withCull(false)
               .withDepthStencilState(DepthStencilState.newInstance(CompareOp.GREATER_THAN_OR_EQUAL, false, 1.0F, 10.0F))
               .build()
         );
         RHHOHIORRHOCCCCCCCCHOORRIOORCI = Util.memoize$v1_17_0(CRRCORCHIOCRROCCCHRORCOORCCRCI::ORHIICHHOORORCHROCCICIIICCRHHI);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         OCOIHRCCRICRRCIOHOICRHCCORIRIH = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)CRORHCOICCROICICCIOHROHOCIROOR.bridge$register$v1_21_5(
            RenderPipeline.builder$v1_21_5(new Snippet[]{RenderPipelines.OUTLINE_SNIPPET$v1_21_5})
               .withLocation("pipeline/outline_cull_lunar_depth")
               .withDepthStencilState$v26_1(
                  com.mojang.blaze3d.pipeline.DepthStencilState.newInstance(
                     OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39
                        ? com.mojang.blaze3d.platform.CompareOp.GREATER_THAN_OR_EQUAL
                        : com.mojang.blaze3d.platform.CompareOp.LESS_THAN_OR_EQUAL,
                     false,
                     OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39 ? 1.0F : -1.0F,
                     OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39 ? 10.0F : -10.0F
                  )
               )
               .build()
         );
         OOCOHHRORHIHIRRCRCCOOHICOOOCOR = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)CRORHCOICCROICICCIOHROHOCIROOR.bridge$register$v1_21_5(
            RenderPipeline.builder$v1_21_5(new Snippet[]{RenderPipelines.OUTLINE_SNIPPET$v1_21_5})
               .withLocation("pipeline/outline_no_cull_lunar_depth")
               .withCull(false)
               .withDepthStencilState$v26_1(
                  com.mojang.blaze3d.pipeline.DepthStencilState.newInstance(
                     OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39
                        ? com.mojang.blaze3d.platform.CompareOp.GREATER_THAN_OR_EQUAL
                        : com.mojang.blaze3d.platform.CompareOp.LESS_THAN_OR_EQUAL,
                     false,
                     OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39 ? 1.0F : -1.0F,
                     OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39 ? 10.0F : -10.0F
                  )
               )
               .build()
         );
         RHHOHIORRHOCCCCCCCCHOORRIOORCI = Util.memoize$v1_17_0(CRRCORCHIOCRROCCCHRORCOORCCRCI::OROIHROHIRIOOOCCICOOOICHRCOCHI);
      }
   }
}
