package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.resource.GraphicsResourceAllocator;
import com.mojang.blaze3d.systems.RenderPass_v1_21_5;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.PostChain;
import net.minecraft.client.renderer.PostPass;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@Mixin({PostChain.class})
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI implements CCCRIROROCORHRRIIOCIOHRCROIOHH {
   @Final
   @Shadow
   public List<PostPass> passes;
   @Unique
   private Identifier lunar$id;

   @Shadow
   public abstract String getName$v1_16_1();

   @Shadow
   public abstract void process$v1_16_1(float var1);

   @Shadow
   public abstract void close$v1_16_1();

   @Shadow
   public abstract void process$v1_21_2(RenderTarget var1, GraphicsResourceAllocator var2);

   @Shadow
   public abstract void process$v1_21_5(RenderTarget var1, GraphicsResourceAllocator var2, Consumer<RenderPass_v1_21_5> var3);

   public List<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.CIHOHRHCCIIHROIICOIICCHCHRHHOH> bridge$listShaders() {
      return this.passes
         .stream()
         .map(
            var0 -> (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var0
         )
         .collect(Collectors.toList());
   }

   public String bridge$getShaderGroupName() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26 ? this.lunar$id.toString() : this.getName$v1_16_1();
   }

   public void bridge$process(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI var1,
      float var2
   ) {
      Minecraft var3 = Minecraft.getInstance();
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         this.process$v1_21_2((RenderTarget)var1, var3.gameRenderer.resourcePool$v1_21_2);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         this.process$v1_21_5((RenderTarget)var1, var3.gameRenderer.resourcePool$v1_21_2, var0 -> {
         });
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
         this.process$v1_21_2((RenderTarget)var1, var3.gameRenderer.resourcePool$v1_21_2);
      } else {
         this.process$v1_16_1(var2);
      }
   }

   public void bridge$close() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
         this.lunar$id = null;
      } else {
         this.close$v1_16_1();
      }
   }

   public void bridge$setID$v1_21_2(RROHRHCCHOHRRRCIOHHIICIRHRICCC var1) {
      this.lunar$id = (Identifier)var1;
   }
}
