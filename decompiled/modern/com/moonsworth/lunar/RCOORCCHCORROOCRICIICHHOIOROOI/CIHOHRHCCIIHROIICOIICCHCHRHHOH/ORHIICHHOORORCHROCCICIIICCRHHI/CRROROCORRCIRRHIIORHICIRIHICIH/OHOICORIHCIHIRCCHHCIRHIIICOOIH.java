package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.vertex.ByteBufferBuilder;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Objects;
import java.util.Optional;
import net.minecraft.client.renderer.OutlineBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.MultiBufferSource.BufferSource;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 38
)
@Mixin({OutlineBufferSource.class})
public abstract class OHOICORIHCIHIRCCHHCIRHIIICOOIH
   implements com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH {
   @Final
   @Shadow
   public BufferSource outlineBufferSource;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29
   )
   @Unique
   private boolean lunar$depthifyRenderTypes;

   @Shadow
   public abstract void endOutlineBatch();

   @Shadow
   public abstract VertexConsumer getBuffer$v1_16_1(RenderType var1);

   @Shadow
   public abstract VertexConsumer getBuffer$v1_21_11(net.minecraft.client.renderer.rendertype.RenderType var1);

   public void bridge$endBatch() {
      this.endOutlineBatch();
   }

   public void bridge$endBatch(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var1
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
         this.outlineBufferSource.endBatch$v1_21_11((net.minecraft.client.renderer.rendertype.RenderType)var1);
      } else {
         this.outlineBufferSource.endBatch$v1_16_1((RenderType)var1);
      }
   }

   public Optional<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI> bridge$getBuffer(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var1
   ) {
      VertexConsumer var2;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
         var2 = this.getBuffer$v1_21_11((net.minecraft.client.renderer.rendertype.RenderType)var1);
      } else {
         var2 = this.getBuffer$v1_16_1((RenderType)var1);
      }

      return var2 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI
         ? Optional.of(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI)var2
         )
         : Optional.empty();
   }

   public boolean isOutlineBufferSource() {
      return true;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29
   )
   @Override
   public void lunar$setDepthifyRenderTypesOnOutlineBufferSource(boolean var1) {
      this.lunar$depthifyRenderTypes = var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29,
      max = 34
   )
   @WrapMethod(
      method = {"getBuffer$v1_16_1"}
   )
   private VertexConsumer lunar$changeBufferRenderType(RenderType var1, Operation<VertexConsumer> var2) {
      Objects.requireNonNull(var2);
      Operation var3 = var2;
      return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var1x -> (VertexConsumer)var3.call(new Object[]{var1x}), var1, this.lunar$depthifyRenderTypes
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @WrapMethod(
      method = {"getBuffer$v1_21_11"}
   )
   private VertexConsumer lunar$changeBufferRenderType(net.minecraft.client.renderer.rendertype.RenderType var1, Operation<VertexConsumer> var2) {
      Objects.requireNonNull(var2);
      Operation var3 = var2;
      return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var1x -> (VertexConsumer)var3.call(new Object[]{var1x}), var1, this.lunar$depthifyRenderTypes
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @WrapOperation(
      method = {"<init>()V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/MultiBufferSource;immediate$v1_21_0(Lcom/mojang/blaze3d/vertex/ByteBufferBuilder;)Lnet/minecraft/client/renderer/MultiBufferSource$BufferSource;"
      )}
   )
   private BufferSource lunar$addGlowDepthFixedBuffers(ByteBufferBuilder var1, Operation<BufferSource> var2) {
      return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var1
      );
   }
}
