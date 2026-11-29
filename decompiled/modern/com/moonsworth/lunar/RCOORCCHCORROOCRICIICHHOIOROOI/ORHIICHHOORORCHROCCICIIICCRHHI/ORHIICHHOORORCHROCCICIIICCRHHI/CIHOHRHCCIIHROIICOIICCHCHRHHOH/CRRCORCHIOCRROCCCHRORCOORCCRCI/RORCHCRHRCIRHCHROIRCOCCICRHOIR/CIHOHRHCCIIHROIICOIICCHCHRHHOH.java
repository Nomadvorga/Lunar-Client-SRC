package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.MeshData;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import net.minecraft.client.renderer.DynamicGpuData;
import net.minecraft.client.renderer.DynamicUniforms;
import net.minecraft.client.renderer.rendertype.OutputTarget;
import net.minecraft.client.renderer.rendertype.PreparedRenderType;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.TextureTransform;
import net.minecraft.client.renderer.rendertype.RenderSetup.TextureBinding;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.joml.Vector4fc;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 35
)
@Mixin(
   value = {RenderType.class},
   priority = 1001
)
public class CIHOHRHCCIIHROIICOIICCHCHRHHOH implements RHHIHCHCOHORHOCHRHCIIHRCIRIOOR {
   @Final
   @Shadow
   public RenderSetup state;
   @Unique
   private List<Consumer<RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR>> lunar$renderTasks;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @ModifyArg(
      method = {"draw$v1_21_11"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/DynamicUniforms;writeTransform$v1_21_11(Lorg/joml/Matrix4fc;Lorg/joml/Vector4fc;Lorg/joml/Vector3fc;Lorg/joml/Matrix4fc;)Lcom/mojang/blaze3d/buffers/GpuBufferSlice;"
      )},
      index = 1
   )
   private Vector4fc lunar$injectColor(Vector4fc var1) {
      Vector4f var2 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC()
         .RCHRCRIICHIIIHHRCCOOOHOIROIRCC();
      return (Vector4fc)(var2 == null ? var1 : var2);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
   @WrapOperation(
      method = {"writeDynamicTransforms$v26_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/DynamicUniforms;writeTransform$v26_2(Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;)Lcom/mojang/blaze3d/buffers/GpuBufferSlice;"
      )}
   )
   private GpuBufferSlice lunar$injectColor$v26_2(DynamicUniforms var1, Matrix4f var2, Matrix4f var3, Operation<GpuBufferSlice> var4) {
      if (this.lunar$renderTasks != null) {
         int var5 = 0;

         for (int var6 = this.lunar$renderTasks.size(); var5 < var6; var5++) {
            this.lunar$renderTasks.get(var5).accept(RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.SETUP);
         }
      }

      boolean var11 = this.state.textureTransform == TextureTransform.GLINT_TEXTURING && !this.state.textures.containsKey("GlintSampler");
      boolean var12 = false;
      if (var11 && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO() != null) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI var7 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHIRRHHRIHCOHRRIRHCCOCRHOIOHIO();
         int var8 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var7
         );
         if (var8 != -1) {
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC()
               .RCOORCCHCORROOCRICIICHHOIOROOI(
                  IROORICIORORHHCIRCHOCRHIOOCHHR.IOICRRHIHRRIRICCOROCRRRHIICIIO(var8),
                  IROORICIORORHHCIRCHOCRHIOOCHHR.CIICOCRCHIHICCCCOOIOOCRIRHCOIO(var8),
                  IROORICIORORHHCIRCHOCRHIOOCHHR.HOOCCCCCHCRIIRRIROORHRIRCCIHRI(var8)
               );
            var12 = true;
         }
      }

      Vector4f var13 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC()
         .RCHRCRIICHIIIHHRCCOOOHOIROIRCC();
      if (var13 == null) {
         return (GpuBufferSlice)var4.call(new Object[]{var1, var2, var3});
      } else {
         GpuBufferSlice var14 = var1.writeTransform$v26_2(var2, var13, (Vector3f)DynamicUniforms.NO_OFFSET$v26_2, var3);
         if (var12) {
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC()
               .RCOORCCHCORROOCRICIICHHOIOROOI(1.0F, 1.0F, 1.0F);
         }

         if (this.lunar$renderTasks != null) {
            int var9 = 0;

            for (int var10 = this.lunar$renderTasks.size(); var9 < var10; var9++) {
               this.lunar$renderTasks.get(var9).accept(RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CLEAR);
            }
         }

         return var14;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @WrapOperation(
      method = {"writeDynamicTransforms$v26_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/DynamicGpuData;writeTransform(Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;)Lcom/mojang/renderpearl/api/buffers/GpuBufferSlice;"
      )}
   )
   private com.mojang.renderpearl.api.buffers.GpuBufferSlice lunar$injectColor$v26_3(
      DynamicGpuData var1, Matrix4f var2, Matrix4f var3, Operation<com.mojang.renderpearl.api.buffers.GpuBufferSlice> var4
   ) {
      if (this.lunar$renderTasks != null) {
         int var5 = 0;

         for (int var6 = this.lunar$renderTasks.size(); var5 < var6; var5++) {
            this.lunar$renderTasks.get(var5).accept(RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.SETUP);
         }
      }

      boolean var11 = this.state.textureTransform == TextureTransform.GLINT_TEXTURING && !this.state.textures.containsKey("GlintSampler");
      boolean var12 = false;
      if (var11 && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO() != null) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI var7 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHIRRHHRIHCOHRRIRHCCOCRHOIOHIO();
         int var8 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var7
         );
         if (var8 != -1) {
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC()
               .RCOORCCHCORROOCRICIICHHOIOROOI(
                  IROORICIORORHHCIRCHOCRHIOOCHHR.IOICRRHIHRRIRICCOROCRRRHIICIIO(var8),
                  IROORICIORORHHCIRCHOCRHIOOCHHR.CIICOCRCHIHICCCCOOIOOCRIRHCOIO(var8),
                  IROORICIORORHHCIRCHOCRHIOOCHHR.HOOCCCCCHCRIIRRIROORHRIRCCIHRI(var8)
               );
            var12 = true;
         }
      }

      Vector4f var13 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC()
         .RCHRCRIICHIIIHHRCCOOOHOIROIRCC();
      if (var13 == null) {
         return (com.mojang.renderpearl.api.buffers.GpuBufferSlice)var4.call(new Object[]{var1, var2, var3});
      } else {
         com.mojang.renderpearl.api.buffers.GpuBufferSlice var14 = var1.writeTransform(var2, var13, (Vector3f)DynamicGpuData.NO_OFFSET, var3);
         if (var12) {
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC()
               .RCOORCCHCORROOCRICIICHHOIOROOI(1.0F, 1.0F, 1.0F);
         }

         if (this.lunar$renderTasks != null) {
            int var9 = 0;

            for (int var10 = this.lunar$renderTasks.size(); var9 < var10; var9++) {
               this.lunar$renderTasks.get(var9).accept(RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CLEAR);
            }
         }

         return var14;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @WrapMethod(
      method = {"draw$v1_21_11"}
   )
   private void lunar$onDraw$v1_21_11(MeshData var1, Operation<Void> var2) {
      this.lunar$onDraw(() -> var2.call(new Object[]{var1}));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Unique
   private void lunar$onDraw(Runnable var1) {
      if (this.lunar$renderTasks != null) {
         int var2 = 0;

         for (int var3 = this.lunar$renderTasks.size(); var2 < var3; var2++) {
            this.lunar$renderTasks.get(var2).accept(RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.SETUP);
         }
      }

      boolean var8 = this.state.textureTransform == TextureTransform.GLINT_TEXTURING;
      String var9 = this.state.textures.containsKey("GlintSampler") ? "GlintSampler" : "Sampler0";
      boolean var4 = false;
      TextureBinding var5 = null;
      if (var8 && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO() != null) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI var6 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHIRRHHRIHCOHRRIRHCCOCRHOIOHIO();
         int var7 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var6
         );
         if (var7 != -1 && !this.state.textures.containsKey("GlintSampler")) {
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC()
               .RCOORCCHCORROOCRICIICHHOIOROOI(
                  IROORICIORORHHCIRCHOCRHIOOCHHR.IOICRRHIHRRIRICCOROCRRRHIICIIO(var7),
                  IROORICIORORHHCIRCHOCRHIOOCHHR.CIICOCRCHIHICCCCOOIOOCRIRHCOIO(var7),
                  IROORICIORORHHCIRCHOCRHIOOCHHR.HOOCCCCCHCRIIRRIROORHRIRCCIHRI(var7)
               );
            var4 = true;
         }

         if (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI(
            var6
         )) {
            var5 = (TextureBinding)this.state.textures.get(var9);
            this.state
               .textures
               .put(
                  var9,
                  TextureBinding.newInstance$v1_21_11(
                     com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RROCIHIOCCHCOCHHCIHHCICCROHRRI,
                     () -> null
                  )
               );
         }
      }

      var1.run();
      if (var4) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC()
            .RCOORCCHCORROOCRICIICHHOIOROOI(1.0F, 1.0F, 1.0F);
      }

      if (var5 != null) {
         this.state.textures.put(var9, var5);
      }

      if (this.lunar$renderTasks != null) {
         int var10 = 0;

         for (int var11 = this.lunar$renderTasks.size(); var10 < var11; var10++) {
            this.lunar$renderTasks.get(var10).accept(RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CLEAR);
         }
      }
   }

   @Override
   public void lunar$appendTask(Consumer<RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR> var1) {
      if (this.lunar$renderTasks == null) {
         this.lunar$renderTasks = new ArrayList<>();
      }

      this.lunar$renderTasks.add(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
   @ModifyArg(
      method = {"prepare$v26_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/rendertype/PreparedRenderType;<init>(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/client/renderer/rendertype/OutputTarget;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lcom/mojang/blaze3d/systems/ScissorState;Ljava/util/List;)V"
      )}
   )
   private OutputTarget lunar$renderTargetOverride(OutputTarget var1) {
      return (OutputTarget)(var1 != OutputTarget.OUTLINE_TARGET && var1 != OutputTarget.WEATHER_TARGET && var1 != OutputTarget.ITEM_ENTITY_TARGET
         ? new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI(
            var1.getRenderTarget()
         )
         : var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Inject(
      method = {"prepare$v26_2"},
      at = {@At("RETURN")}
   )
   private void lunar$attachRenderType(CallbackInfoReturnable<PreparedRenderType> var1) {
      PreparedRenderType var2 = (PreparedRenderType)var1.getReturnValue();
      if (var2 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3
         )
       {
         var3.lunar$setRenderType((HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)this);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @ModifyExpressionValue(
      method = {"draw$v1_21_11"},
      at = {@At(
         value = "FIELD",
         target = "Lcom/mojang/blaze3d/systems/RenderSystem;outputColorTextureOverride$v1_21_6:Lcom/mojang/blaze3d/textures/GpuTextureView;",
         opcode = 178
      )}
   )
   private GpuTextureView lunar$removePictureInPictureOverrideColor(GpuTextureView var1, @Local RenderTarget var2) {
      return var2 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR
         ? null
         : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @ModifyExpressionValue(
      method = {"draw$v1_21_11"},
      at = {@At(
         value = "FIELD",
         target = "Lcom/mojang/blaze3d/systems/RenderSystem;outputDepthTextureOverride$v1_21_6:Lcom/mojang/blaze3d/textures/GpuTextureView;",
         opcode = 178
      )}
   )
   private GpuTextureView lunar$removePictureInPictureOverrideDepth(GpuTextureView var1, @Local RenderTarget var2) {
      return var2 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR
         ? null
         : var1;
   }
}
