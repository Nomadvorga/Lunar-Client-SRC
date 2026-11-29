package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.mojang.blaze3d.opengl.GlSampler;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuSampler;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.renderer.LevelRenderer;
import org.jspecify.annotations.Nullable;
import org.lwjgl.opengl.GL33C;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 35
)
@Mixin({LevelRenderer.class})
public abstract class IROORICIORORHHCIRCHOCRHIOOCHHR {
   @Unique
   private float lunar$currentLod;
   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 39
   )
   @Nullable
   private GpuSampler lunar$terrainSampler$v1_21_11;
   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 39
   )
   @Nullable
   private GpuSampler lunar$originalTerrainSampler$v1_21_11;
   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Nullable
   private com.mojang.renderpearl.api.textures.GpuSampler lunar$terrainSampler$v26_3;
   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Nullable
   private com.mojang.renderpearl.api.textures.GpuSampler lunar$originalTerrainSampler$v26_3;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 39
   )
   @ModifyArg(
      method = {"lambda$addMainPass$1$v1_21_11", "lambda$addMainPass$0$v26_1", "lambda$addMainPass$0$v26_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/renderer/chunk/ChunkSectionsToRender;renderGroup$v1_21_11(Lnet/minecraft/client/renderer/chunk/ChunkSectionLayerGroup;Lcom/mojang/blaze3d/textures/GpuSampler;)V"
      )},
      index = 1
   )
   private GpuSampler lunar$replaceTerrainSampler$v1_21_11(GpuSampler var1) {
      float var2 = (Float)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
         .CCCIIOORRCHHIHRHCOHICHIHOIHRRH()
         .ROOICICCORHRORCOCIHRHROCCIOCRR()
         .get();
      if (var2 == 0.0F) {
         if (this.lunar$terrainSampler$v1_21_11 != null) {
            this.lunar$terrainSampler$v1_21_11.close();
            this.lunar$terrainSampler$v1_21_11 = null;
         }

         this.lunar$originalTerrainSampler$v1_21_11 = null;
         this.lunar$currentLod = 0.0F;
         return var1;
      } else {
         if (this.lunar$terrainSampler$v1_21_11 == null || this.lunar$currentLod != var2 || this.lunar$originalTerrainSampler$v1_21_11 != var1) {
            float var4 = 0.0F;
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
               var4 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCRHOIOHORCRICCHOCRCICOIORCOCC;
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCRHOIOHORCRICCHOCRCICOIORCOCC = var2;
            }

            GpuSampler var3;
            try {
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
                  var3 = RenderSystem.getDevice$v26_1()
                     .createSampler(
                        var1.getAddressModeU(), var1.getAddressModeV(), var1.getMinFilter(), var1.getMagFilter(), var1.getMaxAnisotropy(), var1.getMaxLod()
                     );
               } else {
                  var3 = RenderSystem.getDevice$v1_21_5()
                     .createSampler$v1_21_11(
                        var1.getAddressModeU(), var1.getAddressModeV(), var1.getMinFilter(), var1.getMagFilter(), var1.getMaxAnisotropy(), var1.getMaxLod()
                     );
               }
            } finally {
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
                  com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCRHOIOHORCRICCHOCRCICOIORCOCC = var4;
               }
            }

            if (var3 instanceof GlSampler var5) {
               GL33C.glSamplerParameterf(var5.getId(), 33082, var2);
            }

            if (this.lunar$terrainSampler$v1_21_11 != null) {
               this.lunar$terrainSampler$v1_21_11.close();
            }

            this.lunar$terrainSampler$v1_21_11 = var3;
            this.lunar$originalTerrainSampler$v1_21_11 = var1;
            this.lunar$currentLod = var2;
         }

         return this.lunar$terrainSampler$v1_21_11;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @ModifyExpressionValue(
      method = {"executeSolid$v26_3", "executeOit$v26_3", "executeClassicTransparency$v26_3"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/client/renderer/LevelRenderer;chunkLayerSampler$v26_3:Lcom/mojang/renderpearl/api/textures/GpuSampler;",
         opcode = 180
      )}
   )
   private com.mojang.renderpearl.api.textures.GpuSampler lunar$replaceTerrainSampler$v26_3(com.mojang.renderpearl.api.textures.GpuSampler var1) {
      float var2 = (Float)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
         .CCCIIOORRCHHIHRHCOHICHIHOIHRRH()
         .ROOICICCORHRORCOCIHRHROCCIOCRR()
         .get();
      if (var2 == 0.0F) {
         if (this.lunar$terrainSampler$v26_3 != null) {
            this.lunar$terrainSampler$v26_3.close();
            this.lunar$terrainSampler$v26_3 = null;
         }

         this.lunar$originalTerrainSampler$v26_3 = null;
         this.lunar$currentLod = 0.0F;
         return var1;
      } else {
         if (this.lunar$terrainSampler$v26_3 == null || this.lunar$currentLod != var2 || this.lunar$originalTerrainSampler$v26_3 != var1) {
            float var4 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCRHOIOHORCRICCHOCRCICOIORCOCC;
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCRHOIOHORCRICCHOCRCICOIORCOCC = var2;

            com.mojang.renderpearl.api.textures.GpuSampler var3;
            try {
               var3 = RenderSystem.getDevice$v26_3()
                  .createSampler(
                     var1.getAddressModeU(), var1.getAddressModeV(), var1.getMinFilter(), var1.getMagFilter(), var1.getMaxAnisotropy(), var1.getMaxLod()
                  );
            } finally {
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCRHOIOHORCRICCHOCRCICOIORCOCC = var4;
            }

            if (var3 instanceof com.mojang.renderpearl.backend.opengl.GlSampler var5) {
               GL33C.glSamplerParameterf(var5.getId(), 33082, var2);
            }

            if (this.lunar$terrainSampler$v26_3 != null) {
               this.lunar$terrainSampler$v26_3.close();
            }

            this.lunar$terrainSampler$v26_3 = var3;
            this.lunar$originalTerrainSampler$v26_3 = var1;
            this.lunar$currentLod = var2;
         }

         return this.lunar$terrainSampler$v26_3;
      }
   }

   @Inject(
      method = {"close"},
      at = {@At("HEAD")}
   )
   private void lunar$closeTerrainSampler$v1_21_11(CallbackInfo var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         if (this.lunar$terrainSampler$v26_3 != null) {
            this.lunar$terrainSampler$v26_3.close();
            this.lunar$terrainSampler$v26_3 = null;
         }

         this.lunar$originalTerrainSampler$v26_3 = null;
      } else {
         if (this.lunar$terrainSampler$v1_21_11 != null) {
            this.lunar$terrainSampler$v1_21_11.close();
            this.lunar$terrainSampler$v1_21_11 = null;
         }

         this.lunar$originalTerrainSampler$v1_21_11 = null;
      }

      this.lunar$currentLod = 0.0F;
   }
}
