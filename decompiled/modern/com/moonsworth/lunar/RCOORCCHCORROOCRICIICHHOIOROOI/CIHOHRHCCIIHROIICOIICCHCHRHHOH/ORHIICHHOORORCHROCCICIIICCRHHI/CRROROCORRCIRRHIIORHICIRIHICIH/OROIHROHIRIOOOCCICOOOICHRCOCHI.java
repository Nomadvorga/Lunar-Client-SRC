package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH;

import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Optional;
import java.util.function.Function;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.MultiBufferSource.BufferSource;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 38
)
@Mixin({BufferSource.class})
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI,
   com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHCCCICCIHOORHHIIORCHICRIROCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @Unique
   private BufferSource bridge$delegate;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @Unique
   private Function<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH, com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI> bridge$getVertexConsumer;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 6,
      max = 23
   )
   @Shadow
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"optifine"}
   )
   public Optional<RenderType> lastState$v1_16_1;

   @Shadow
   public abstract void endBatch();

   @Shadow
   public abstract void endBatch$v1_16_1(RenderType var1);

   @Shadow
   public abstract void endBatch$v1_21_11(net.minecraft.client.renderer.rendertype.RenderType var1);

   @Shadow
   public abstract VertexConsumer getBuffer$v1_16_1(RenderType var1);

   @Shadow
   public abstract VertexConsumer getBuffer$v1_21_11(net.minecraft.client.renderer.rendertype.RenderType var1);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 38
   )
   @Shadow
   public abstract void endLastBatch$v1_17_0();

   public void bridge$endBatch() {
      this.endBatch();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 7,
      max = 38
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      absent = {"optifine"}
   )
   public void bridge$endLastBatch() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 7) {
         if (this.lastState$v1_16_1.isPresent()) {
            this.endBatch$v1_16_1(this.lastState$v1_16_1.get());
         }
      } else {
         this.endLastBatch$v1_17_0();
      }
   }

   public void bridge$endBatch(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var1
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
         this.endBatch$v1_21_11((net.minecraft.client.renderer.rendertype.RenderType)var1);
      } else {
         this.endBatch$v1_16_1((RenderType)var1);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   public void bridge$setDelegate(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var1,
      Function<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH, com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI> var2
   ) {
      this.bridge$delegate = (BufferSource)var1;
      this.bridge$getVertexConsumer = var2;
   }

   public Optional<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI> bridge$getBuffer(
      @NotNull com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var1
   ) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35
         ? Optional.of(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI)this.getBuffer$v1_21_11(
               (net.minecraft.client.renderer.rendertype.RenderType)var1
            )
         )
         : Optional.of(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI)this.getBuffer$v1_16_1(
               (RenderType)var1
            )
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 34
   )
   @Inject(
      method = {"getBuffer$v1_16_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bridge$getBuffer$head(RenderType var1, CallbackInfoReturnable<VertexConsumer> var2) {
      if (this.bridge$getVertexConsumer != null) {
         var2.setReturnValue(
            (VertexConsumer)this.bridge$getVertexConsumer
               .apply(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)var1
               )
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @Inject(
      method = {"getBuffer$v1_21_11"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bridge$getBuffer$head$v1_21_11(net.minecraft.client.renderer.rendertype.RenderType var1, CallbackInfoReturnable<VertexConsumer> var2) {
      if (this.bridge$getVertexConsumer != null) {
         var2.setReturnValue(
            (VertexConsumer)this.bridge$getVertexConsumer
               .apply(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)var1
               )
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @Inject(
      method = {"endLastBatch$v1_17_0"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bridge$endLastBatch$head(CallbackInfo var1) {
      if (this.bridge$delegate != null) {
         this.bridge$delegate.endLastBatch$v1_17_0();
         var1.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @Inject(
      method = {"endBatch()V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bridge$endBatch$head(CallbackInfo var1) {
      if (this.bridge$delegate != null) {
         this.bridge$delegate.endBatch();
         var1.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 34
   )
   @Inject(
      method = {"endBatch$v1_16_1(Lnet/minecraft/client/renderer/RenderType;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bridge$endBatchRenderType$head(RenderType var1, CallbackInfo var2) {
      if (this.bridge$delegate != null) {
         this.bridge$delegate.endBatch$v1_16_1(var1);
         var2.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @Inject(
      method = {"endBatch$v1_21_11(Lnet/minecraft/client/renderer/rendertype/RenderType;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bridge$endBatchRenderType$head$v1_21_11(net.minecraft.client.renderer.rendertype.RenderType var1, CallbackInfo var2) {
      if (this.bridge$delegate != null) {
         this.bridge$delegate.endBatch$v1_21_11(var1);
         var2.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 34
   )
   @Inject(
      method = {"endBatch$v1_21_0"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bridge$endBatchRenderTypeBuffer$head(RenderType var1, BufferBuilder var2, CallbackInfo var3) {
      if (this.bridge$delegate != null) {
         ((RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.bridge$delegate).bridge$endBatch$v1_21_0(var1, var2);
         var3.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @Inject(
      method = {"endBatch$v1_21_11(Lnet/minecraft/client/renderer/rendertype/RenderType;Lcom/mojang/blaze3d/vertex/BufferBuilder;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bridge$endBatchRenderTypeBuffer$head$v1_21_11(net.minecraft.client.renderer.rendertype.RenderType var1, BufferBuilder var2, CallbackInfo var3) {
      if (this.bridge$delegate != null) {
         ((RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.bridge$delegate).bridge$endBatch$v1_21_11(var1, var2);
         var3.cancel();
      }
   }
}
