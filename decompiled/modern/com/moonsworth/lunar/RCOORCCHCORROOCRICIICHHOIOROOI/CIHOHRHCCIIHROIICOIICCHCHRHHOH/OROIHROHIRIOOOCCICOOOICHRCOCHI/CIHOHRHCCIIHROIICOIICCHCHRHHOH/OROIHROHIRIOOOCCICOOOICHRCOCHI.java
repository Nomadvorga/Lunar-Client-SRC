package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.platform.TextureUtil;
import com.mojang.blaze3d.systems.GpuSurface;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.renderpearl.api.GpuFormat;
import com.mojang.renderpearl.backend.opengl.GlDevice;
import com.mojang.renderpearl.backend.opengl.GlTexture;
import com.mojang.renderpearl.frontend.FrontendCommandEncoder;
import com.mojang.renderpearl.frontend.FrontendGpuDevice;
import com.mojang.renderpearl.frontend.FrontendGpuSurface;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.CIORRIHHOHCOOOHRIIRORCORIIOIRH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.IROORICIORORHHCIRCHOCRHIOOCHHR;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RORCHCRHRCIRHCHROIRCOCCICRHOIR;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.IHCOHCICCORIIRCIRIORIICICHOIRC;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ARGB;
import org.spongepowered.asm.mixin.Dynamic;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({RenderTarget.class})
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI,
   com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Shadow
   public int width;
   @Shadow
   public int height;
   @Shadow
   public int viewWidth$v1_16_1;
   @Shadow
   public int viewHeight$v1_16_1;
   @Shadow
   public int colorTextureId$v1_16_1;
   @Mutable
   @Final
   @Shadow
   public boolean useDepth$v1_16_1;
   @Shadow
   public int depthBufferId$v1_16_1;
   @Shadow
   public int frameBufferId$v1_16_1;
   @Shadow
   public GpuTexture colorTexture$v1_21_5;
   @Shadow
   public GpuTexture depthTexture$v1_21_5;
   @Unique
   private int lunar$clearColor = -1;
   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   private boolean lunar$linearFiltering$v1_21_11 = false;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 28
   )
   @Shadow
   public int filterMode$v1_16_1;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29,
      max = 34
   )
   @Shadow
   public FilterMode filterMode$v1_21_5;
   @Shadow
   public GpuTextureView depthTextureView$v1_21_6;
   @Shadow
   public GpuTextureView colorTextureView$v1_21_6;
   @Shadow
   public com.mojang.renderpearl.api.textures.GpuTextureView depthTextureView$v26_3;
   @Shadow
   public com.mojang.renderpearl.api.textures.GpuTextureView colorTextureView$v26_3;
   @Shadow
   public com.mojang.renderpearl.api.textures.GpuTexture colorTexture$v26_3;
   @Shadow
   public com.mojang.renderpearl.api.textures.GpuTexture depthTexture$v26_3;
   @Mutable
   @Shadow
   @Final
   public GpuFormat depthFormat$v26_3;
   @Unique
   private boolean lunar$useMainDepth = false;

   @Shadow
   public abstract void unbindWrite$v1_16_1();

   @Shadow
   public abstract void bindWrite$v1_16_1(boolean var1);

   @Shadow
   public abstract void blitToScreen$v1_16_1(int var1, int var2);

   @Shadow
   public abstract void destroyBuffers();

   @Shadow
   public abstract void resize$v1_16_1(int var1, int var2, boolean var3);

   @Shadow
   public abstract void clear$v1_16_1(boolean var1);

   @Shadow
   public abstract void setClearColor$v1_16_1(float var1, float var2, float var3, float var4);

   @Shadow
   public abstract void blitToScreen$v1_16_1(int var1, int var2, boolean var3);

   @Shadow
   public abstract void blitAndBlendToScreen$v1_21_2(int var1, int var2);

   @Shadow
   public abstract void resize$v1_21_2(int var1, int var2);

   @Shadow
   public abstract void clear$v1_21_2();

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 28
   )
   @Shadow
   public abstract void setFilterMode$v1_16_1(int var1);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29,
      max = 34
   )
   @Shadow
   public abstract void setFilterMode$v1_21_5(FilterMode var1);

   @Shadow
   public abstract void blitAndBlendToTexture$v1_21_5(GpuTexture var1);

   @Shadow
   public abstract void blitAndBlendToTexture$v1_21_6(GpuTextureView var1);

   @Shadow
   public abstract void blitToScreen$v1_21_5();

   @Shadow
   public abstract GpuTexture getColorTexture$v1_21_5();

   @Shadow
   public abstract void blitAndBlendToTexture$v26_2(GpuTextureView var1, GpuTextureView var2);

   @Shadow
   public abstract GpuTextureView getColorTextureView$v1_21_6();

   @Shadow
   public abstract GpuTexture getDepthTexture$v1_21_5();

   @Shadow
   public abstract void blitAndBlendToTexture$v26_3(
      com.mojang.renderpearl.api.textures.GpuTextureView var1, com.mojang.renderpearl.api.textures.GpuTextureView var2
   );

   @Shadow
   public abstract com.mojang.renderpearl.api.textures.GpuTexture getColorTexture$v26_3();

   @Shadow
   public abstract com.mojang.renderpearl.api.textures.GpuTextureView getColorTextureView$v26_3();

   public int bridge$framebufferWidth() {
      return this.width;
   }

   public int bridge$framebufferHeight() {
      return this.height;
   }

   public int bridge$framebufferTextureWidth() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33 ? this.width : this.viewWidth$v1_16_1;
   }

   public int bridge$framebufferTextureHeight() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33 ? this.height : this.viewHeight$v1_16_1;
   }

   public int bridge$getFramebufferTexture() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         return this.colorTexture$v26_3 != null ? ((GlTexture)this.colorTexture$v26_3).id : -1;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         return this.colorTexture$v1_21_5 != null ? ((com.mojang.blaze3d.opengl.GlTexture)this.colorTexture$v1_21_5).id : -1;
      } else {
         return this.colorTextureId$v1_16_1;
      }
   }

   public IROORICIORORHHCIRCHOCRHIOOCHHR bridge$getColorTexture(boolean var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         com.mojang.renderpearl.api.textures.FilterMode var3 = this.lunar$linearFiltering$v1_21_11
            ? com.mojang.renderpearl.api.textures.FilterMode.LINEAR
            : com.mojang.renderpearl.api.textures.FilterMode.NEAREST;
         return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.IROORICIORORHHCIRCHOCRHIOOCHHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            this.getColorTextureView$v26_3(), RenderSystem.getSamplerCache$v1_21_11().getClampToEdge$v26_3(var3, false)
         );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
         FilterMode var2 = this.lunar$linearFiltering$v1_21_11 ? FilterMode.LINEAR : FilterMode.NEAREST;
         return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.IROORICIORORHHCIRCHOCRHIOOCHHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            this.getColorTextureView$v1_21_6(), RenderSystem.getSamplerCache$v1_21_11().getClampToEdge$v1_21_11(var2, false)
         );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         return IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.create(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI)this.getColorTextureView$v1_21_6()
         );
      } else {
         return (IROORICIORORHHCIRCHOCRHIOOCHHR)(OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 29
            ? IHCOHCICCORIIRCIRIORIICICHOIRC.create(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.getColorTexture$v1_21_5()
            )
            : RORCHCRHRCIRHCHROIRCOCCICRHOIR.create(this.colorTextureId$v1_16_1));
      }
   }

   public CIORRIHHOHCOOOHRIIRORCORIIOIRH bridge$getDepthTexture() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.IROORICIORORHHCIRCHOCRHIOOCHHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            this.depthTextureView$v26_3,
            RenderSystem.getSamplerCache$v1_21_11().getClampToEdge$v26_3(com.mojang.renderpearl.api.textures.FilterMode.NEAREST, false)
         );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
         return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.IROORICIORORHHCIRCHOCRHIOOCHHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            this.depthTextureView$v1_21_6, RenderSystem.getSamplerCache$v1_21_11().getClampToEdge$v1_21_11(FilterMode.NEAREST, false)
         );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         return IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.create(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI)this.depthTextureView$v1_21_6
         );
      } else {
         return (CIORRIHHOHCOOOHRIIRORCORIIOIRH)(OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 29
            ? IHCOHCICCORIIRCIRIORIICICHOIRC.create(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.depthTexture$v1_21_5
            )
            : RORCHCRHRCIRHCHROIRCOCCICRHOIR.create(this.depthBufferId$v1_16_1));
      }
   }

   public boolean bridge$isLinearFiltering() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
         return this.lunar$linearFiltering$v1_21_11;
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29 ? this.filterMode$v1_21_5 == FilterMode.LINEAR : this.filterMode$v1_16_1 == 9729;
      }
   }

   public void bridge$setLinearFiltering(boolean var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
         this.lunar$linearFiltering$v1_21_11 = var1;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         this.setFilterMode$v1_21_5(var1 ? FilterMode.LINEAR : FilterMode.NEAREST);
      } else if (this.bridge$isLinearFiltering() != var1) {
         this.setFilterMode$v1_16_1(var1 ? 9729 : 9728);
      }
   }

   public boolean bridge$isTopDown() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 29) {
         return false;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 40) {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36
            ? RenderSystem.getDevice$v26_1().createCommandEncoder().backend instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI
            : RenderSystem.getDevice$v1_21_5().createCommandEncoder() instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI;
      } else {
         if (RenderSystem.getDevice$v26_3().createCommandEncoder() instanceof FrontendCommandEncoder var1
            && var1.backend instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI
            )
          {
            return true;
         }

         return false;
      }
   }

   public void bridge$present() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         FrontendGpuSurface var1 = (FrontendGpuSurface)Minecraft.getInstance().windowSurface$v26_3();
         if (var1.hasImageAcquired) {
            var1.blitFromTexture(RenderSystem.getDevice$v26_3().createCommandEncoder(), this.colorTextureView$v26_3);
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 39) {
         GpuSurface var2 = Minecraft.getInstance().windowSurface$v26_2();
         if (var2.hasImageAcquired) {
            var2.blitFromTexture(RenderSystem.getDevice$v26_1().createCommandEncoder(), this.colorTextureView$v1_21_6);
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         RenderSystem.getDevice$v26_1().createCommandEncoder().presentTexture$v26_1(this.colorTextureView$v1_21_6);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         RenderSystem.getDevice$v1_21_5().createCommandEncoder().presentTexture$v1_21_6(this.colorTextureView$v1_21_6);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         RenderSystem.getDevice$v1_21_5().createCommandEncoder().presentTexture$v1_21_5(this.colorTexture$v1_21_5);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         GlStateManager._glBindFramebuffer(36009, 0);
         this.blitToScreen$v1_16_1(this.width, this.height);
         this.bindWrite$v1_16_1(false);
      } else {
         RenderSystem.matrixMode$v1_16_1(5889);
         RenderSystem.pushMatrix$v1_16_1();
         RenderSystem.matrixMode$v1_16_1(5888);
         RenderSystem.pushMatrix$v1_16_1();
         GlStateManager._glBindFramebuffer(36009, 0);
         this.blitToScreen$v1_16_1(this.width, this.height);
         this.bindWrite$v1_16_1(false);
         RenderSystem.matrixMode$v1_16_1(5889);
         RenderSystem.popMatrix$v1_16_1();
         RenderSystem.matrixMode$v1_16_1(5888);
         RenderSystem.popMatrix$v1_16_1();
      }
   }

   public void bridge$unbindFrameBuffer() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         if (((FrontendGpuDevice)RenderSystem.getDevice$v26_3()).backend instanceof GlDevice) {
            com.mojang.renderpearl.backend.opengl.GlStateManager._glBindFramebuffer(36160, 0);
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         com.mojang.blaze3d.opengl.GlStateManager._glBindFramebuffer(36160, 0);
      } else {
         this.unbindWrite$v1_16_1();
      }
   }

   public void bridge$delete() {
      if (this instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1
         )
       {
         var1.RCOCOHRRIIRIOCCIRROCCCIRHOHCIH();
      }

      this.destroyBuffers();
   }

   public void bridge$setClearColor(float var1, float var2, float var3, float var4) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         this.lunar$clearColor = ARGB.colorFromFloat(var4, var1, var2, var3);
      } else {
         this.setClearColor$v1_16_1(var1, var2, var3, var4);
      }
   }

   public void bridge$frameBufferRender(int var1, int var2) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         FrontendGpuSurface var3 = (FrontendGpuSurface)Minecraft.getInstance().windowSurface$v26_3();
         if (var3.hasImageAcquired) {
            var3.blitFromTexture(RenderSystem.getDevice$v26_3().createCommandEncoder(), this.colorTextureView$v26_3);
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 39) {
         GpuSurface var4 = Minecraft.getInstance().windowSurface$v26_2();
         if (var4.hasImageAcquired) {
            var4.blitFromTexture(RenderSystem.getDevice$v26_1().createCommandEncoder(), this.colorTextureView$v1_21_6);
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         this.blitToScreen$v1_21_5();
      } else {
         this.blitToScreen$v1_16_1(var1, var2);
      }
   }

   public void bridge$frameBufferRender(int var1, int var2, boolean var3) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         this.blitAndBlendToTexture$v26_3(this.colorTextureView$v26_3, this.depthTextureView$v26_3);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 39) {
         this.blitAndBlendToTexture$v26_2(this.colorTextureView$v1_21_6, this.depthTextureView$v1_21_6);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         this.blitAndBlendToTexture$v1_21_6(this.colorTextureView$v1_21_6);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         this.blitAndBlendToTexture$v1_21_5(this.colorTexture$v1_21_5);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
         this.blitAndBlendToScreen$v1_21_2(var1, var2);
      } else {
         this.blitToScreen$v1_16_1(var1, var2, var3);
      }
   }

   public void bridge$createBindFramebuffer(int var1, int var2) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
         this.resize$v1_21_2(var1, var2);
      } else {
         this.resize$v1_16_1(var1, var2, Minecraft.ON_OSX$v1_16_1);
      }
   }

   public void bridge$framebufferClear() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         if (this.colorTexture$v26_3 != null) {
            RenderSystem.getDevice$v26_3()
               .createCommandEncoder()
               .clearColorTexture(this.colorTexture$v26_3, ARGB.vector4fFromARGB32$v1_21_11(this.lunar$clearColor));
         }

         if (this.depthTexture$v26_3 != null) {
            RenderSystem.getDevice$v26_3().createCommandEncoder().clearDepthTexture(this.depthTexture$v26_3, 0.0);
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 39) {
         if (this.colorTexture$v1_21_5 != null) {
            RenderSystem.getDevice$v26_1()
               .createCommandEncoder()
               .clearColorTexture$v26_2(this.colorTexture$v1_21_5, ARGB.vector4fFromARGB32$v1_21_11(this.lunar$clearColor));
         }

         if (this.depthTexture$v1_21_5 != null) {
            RenderSystem.getDevice$v26_1().createCommandEncoder().clearDepthTexture(this.depthTexture$v1_21_5, 0.0);
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         if (this.colorTexture$v1_21_5 != null) {
            RenderSystem.getDevice$v26_1().createCommandEncoder().clearColorTexture$v26_1(this.colorTexture$v1_21_5, this.lunar$clearColor);
         }

         if (this.depthTexture$v1_21_5 != null) {
            RenderSystem.getDevice$v26_1().createCommandEncoder().clearDepthTexture(this.depthTexture$v1_21_5, 1.0);
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         if (this.colorTexture$v1_21_5 != null) {
            RenderSystem.getDevice$v1_21_5().createCommandEncoder().clearColorTexture(this.colorTexture$v1_21_5, this.lunar$clearColor);
         }

         if (this.depthTexture$v1_21_5 != null) {
            RenderSystem.getDevice$v1_21_5().createCommandEncoder().clearDepthTexture(this.depthTexture$v1_21_5, 1.0);
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
         this.clear$v1_21_2();
      } else {
         this.clear$v1_16_1(Minecraft.ON_OSX$v1_16_1);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 28
   )
   @Inject(
      method = {"setFilterMode$v1_16_1(I)V"},
      at = {@At("RETURN")}
   )
   private void lunar$enableClamping(CallbackInfo var1) {
      if (this.colorTextureId$v1_16_1 != -1) {
         GlStateManager._bindTexture(this.colorTextureId$v1_16_1);
         GlStateManager._texParameter(3553, 10242, 33071);
         GlStateManager._texParameter(3553, 10243, 33071);
      }

      if (this.useDepth$v1_16_1 && this.depthBufferId$v1_16_1 != -1) {
         GlStateManager._bindTexture(this.depthBufferId$v1_16_1);
         GlStateManager._texParameter(3553, 10242, 33071);
         GlStateManager._texParameter(3553, 10243, 33071);
         GlStateManager._bindTexture(0);
      } else if (this.colorTextureId$v1_16_1 != -1) {
         GlStateManager._bindTexture(0);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 28
   )
   @Redirect(
      method = {"destroyBuffers"},
      at = {@At(
         value = "FIELD",
         target = "Lcom/mojang/blaze3d/pipeline/RenderTarget;colorTextureId:I",
         opcode = 180
      )}
   )
   private int lunar$doNotDeleteTexture(RenderTarget var1) {
      if (this instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2
         && !var2.OCROOOHCCIIOHRIRHHRRHOROHRRIRH()) {
         return -1;
      }

      return this.colorTextureId$v1_16_1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 28
   )
   @Redirect(
      method = {"createBuffers$v1_16_1", "createBuffers$v1_21_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/platform/TextureUtil;generateTextureId()I",
         ordinal = 0
      )}
   )
   private int lunar$doNotRecreateTexture() {
      return this.colorTextureId$v1_16_1 > -1
            && this instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR
         ? this.colorTextureId$v1_16_1
         : TextureUtil.generateTextureId$v1_16_1();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29
   )
   @WrapMethod(
      method = {"destroyBuffers"}
   )
   private void lunar$doNotDeleteTexture$v1_21_5(Operation<Void> var1) {
      if (!(
            this instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2
         )
         || var2.OCROOOHCCIIOHRIRHHRRHOROHRRIRH()) {
         var1.call(new Object[0]);
         return;
      }

      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         com.mojang.renderpearl.api.textures.GpuTexture var3 = this.colorTexture$v26_3;
         this.colorTexture$v26_3 = null;
         com.mojang.renderpearl.api.textures.GpuTextureView var4 = this.colorTextureView$v26_3;
         this.colorTextureView$v26_3 = null;
         var1.call(new Object[0]);
         this.colorTexture$v26_3 = var3;
         this.colorTextureView$v26_3 = var4;
      } else {
         GpuTexture var5 = this.colorTexture$v1_21_5;
         GpuTextureView var6 = null;
         this.colorTexture$v1_21_5 = null;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
            var6 = this.colorTextureView$v1_21_6;
            this.colorTextureView$v1_21_6 = null;
         }

         var1.call(new Object[0]);
         this.colorTexture$v1_21_5 = var5;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
            this.colorTextureView$v1_21_6 = var6;
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29,
      max = 39
   )
   @WrapWithCondition(
      method = {"createBuffers$v1_21_2"},
      at = {@At(
         value = "FIELD",
         target = "Lcom/mojang/blaze3d/pipeline/RenderTarget;colorTexture$v1_21_5:Lcom/mojang/blaze3d/textures/GpuTexture;",
         opcode = 181
      )}
   )
   private boolean lunar$doNotRecreateTexture$v1_21_5(RenderTarget var1, GpuTexture var2) {
      return this instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR
         ? this.colorTexture$v1_21_5 == null
         : true;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @WrapWithCondition(
      method = {"createBuffers$v1_21_2"},
      at = {@At(
         value = "FIELD",
         target = "Lcom/mojang/blaze3d/pipeline/RenderTarget;colorTexture$v26_3:Lcom/mojang/renderpearl/api/textures/GpuTexture;",
         opcode = 181
      )}
   )
   private boolean lunar$doNotRecreateTexture$v26_3(RenderTarget var1, com.mojang.renderpearl.api.textures.GpuTexture var2) {
      return this instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR
         ? this.colorTexture$v26_3 == null
         : true;
   }

   public void bridge$blitToScreen(int var1, int var2, int var3, int var4, boolean var5) {
      this.bridge$blitToRenderTarget(
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getMainRenderTarget(),
         0,
         0,
         this.width,
         this.height,
         var1,
         var2,
         var3,
         var4,
         var5
      );
   }

   public void bridge$blitToRenderTarget(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI var1,
      int var2,
      int var3,
      int var4,
      int var5,
      int var6,
      int var7,
      int var8,
      int var9,
      boolean var10
   ) {
      int var11 = var4 - var2;
      int var12 = var5 - var3;
      int var13 = var8 - var6;
      int var14 = var9 - var7;
      if (var11 != 0 && var12 != 0 && var13 != 0 && var14 != 0) {
         boolean var15;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
               boolean var10000;
               label94: {
                  if (RenderSystem.getDevice$v26_3().createCommandEncoder() instanceof FrontendCommandEncoder var16
                     && var16.backend instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI
                     )
                   {
                     var10000 = true;
                     break label94;
                  }

                  var10000 = false;
               }

               var15 = var10000;
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
               var15 = RenderSystem.getDevice$v26_1().createCommandEncoder().backend instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI;
            } else {
               var15 = RenderSystem.getDevice$v1_21_5().createCommandEncoder() instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI;
            }
         } else {
            var15 = false;
         }

         if (var15) {
            var3 = this.height - var5;
            var7 = var1.bridge$framebufferHeight() - var9;
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29 && var11 > 0 && var12 > 0 && var11 == var13 && var12 == var14 && !var15) {
            int var29 = Math.max(0, Math.max(-var2, -var6));
            int var33 = Math.max(0, Math.max(-var3, -var7));
            var2 += var29;
            var6 += var29;
            var3 += var33;
            var7 += var33;
            var11 = Math.min(var11 - var29, Math.min(this.bridge$framebufferTextureWidth() - var2, var1.bridge$framebufferTextureWidth() - var6));
            var12 = Math.min(var12 - var33, Math.min(this.bridge$framebufferTextureHeight() - var3, var1.bridge$framebufferTextureHeight() - var7));
            if (var11 <= 0 || var12 <= 0) {
               return;
            }

            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
               RenderSystem.getDevice$v26_3()
                  .createCommandEncoder()
                  .copyTextureToTexture(this.getColorTexture$v26_3(), ((RenderTarget)var1).getColorTexture$v26_3(), 0, var6, var7, var2, var3, var11, var12);
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
               RenderSystem.getDevice$v26_1()
                  .createCommandEncoder()
                  .copyTextureToTexture(this.getColorTexture$v1_21_5(), ((RenderTarget)var1).getColorTexture$v1_21_5(), 0, var6, var7, var2, var3, var11, var12);
            } else {
               RenderSystem.getDevice$v1_21_5()
                  .createCommandEncoder()
                  .copyTextureToTexture(this.getColorTexture$v1_21_5(), ((RenderTarget)var1).getColorTexture$v1_21_5(), 0, var6, var7, var2, var3, var11, var12);
            }
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.IROORICIORORHHCIRCHOCRHIOOCHHR var27;
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
               com.mojang.renderpearl.api.textures.FilterMode var30 = var10
                  ? com.mojang.renderpearl.api.textures.FilterMode.LINEAR
                  : com.mojang.renderpearl.api.textures.FilterMode.NEAREST;
               var27 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.IROORICIORORHHCIRCHOCRHIOOCHHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  this.getColorTextureView$v26_3(), RenderSystem.getSamplerCache$v1_21_11().getClampToEdge$v26_3(var30, false)
               );
            } else {
               FilterMode var31 = var10 ? FilterMode.LINEAR : FilterMode.NEAREST;
               var27 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.IROORICIORORHHCIRCHOCRHIOOCHHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  this.getColorTextureView$v1_21_6(), RenderSystem.getSamplerCache$v1_21_11().getClampToEdge$v1_21_11(var31, false)
               );
            }

            this.lunar$blitPass$v1_21_5(var1, var27, var2, var3, var11, var12, var6, var7, var13, var14);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
            FilterMode var28 = var10 ? FilterMode.LINEAR : FilterMode.NEAREST;
            GpuTexture var32 = this.getColorTexture$v1_21_5();
            FilterMode var18 = var32.minFilter$v1_21_5;
            FilterMode var19 = var32.magFilter$v1_21_5;
            boolean var20 = var32.useMipmaps$v1_21_5;
            var32.setTextureFilter$v1_21_5(var28, var28, false);
            this.lunar$blitPass$v1_21_5(var1, this.bridge$getColorTexture(true), var2, var3, var11, var12, var6, var7, var13, var14);
            var32.setTextureFilter$v1_21_5(var18, var19, var20);
         } else {
            GlStateManager._glBindFramebuffer(36008, this.frameBufferId$v1_16_1);
            GlStateManager._glBindFramebuffer(36009, ((RenderTarget)var1).frameBufferId$v1_16_1);
            GlStateManager._glBlitFrameBuffer(var2, var3, var4, var5, var6, var7, var8, var9, 16384, var10 ? 9729 : 9728);
            GlStateManager._glBindFramebuffer(36160, 0);
         }
      }
   }

   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29
   )
   private void lunar$blitPass$v1_21_5(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI var1,
      IROORICIORORHHCIRCHOCRHIOOCHHR var2,
      int var3,
      int var4,
      int var5,
      int var6,
      int var7,
      int var8,
      int var9,
      int var10
   ) {
      OOIOHIROHHHOCIRHHIIIRROOOCHOCR var11 = OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IRCIOOIIICIOCCOOIOIHRIRHICRIIO()
         .OROIHROHIRIOOOCCICOOOICHRCOCHI((CCCRIROROCORHRRIIOCIOHRCROIOHH)(new PoseStack()))
         .CHOOORROCOIIRRHCOHHHIIIRCIORCI();
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 30) {
         ;
      }

      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC().IHCOHCICCORIIRCIRIORIICICHOIRC(false);
      OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OHIHOIOCRIHOCIRIIIIHRIORIHOIRO()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var11,
            var2,
            var1,
            var10x -> {
               var10x.bridge$getShaderUniform("SourceRect")
                  .bridge$set(
                     new float[]{
                        (float)var3 / (float)this.width, (float)var4 / (float)this.height, (float)var5 / (float)this.width, (float)var6 / (float)this.height
                     }
                  );
               float var11x = (float)var1.bridge$framebufferWidth();
               float var12 = (float)var1.bridge$framebufferHeight();
               var10x.bridge$getShaderUniform("DestinationRect")
                  .bridge$set(new float[]{(float)var7 / var11x, (float)var8 / var12, (float)var9 / var11x, (float)var10 / var12});
            }
         );
   }

   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   private void lunar$copyToRenderTarget$v26_3(RenderTarget var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      com.mojang.renderpearl.api.textures.GpuTexture var10 = this.getColorTexture$v26_3();
      com.mojang.renderpearl.api.textures.GpuTexture var11 = var1.getColorTexture$v26_3();
      int var12 = var4 - var2;
      int var13 = var5 - var3;
      if (var10 != null && var11 != null && var10 != var11 && var10.getFormat() == var11.getFormat()) {
         if (var12 > 0 && var13 > 0 && var12 == var8 - var6 && var13 == var9 - var7) {
            if (var2 >= 0 && var3 >= 0 && var4 <= var10.getWidth(0) && var5 <= var10.getHeight(0)) {
               if (var6 >= 0 && var7 >= 0 && var8 <= var11.getWidth(0) && var9 <= var11.getHeight(0)) {
                  RenderSystem.getDevice$v26_3().createCommandEncoder().copyTextureToTexture(var10, var11, 0, var6, var7, var2, var3, var12, var13);
               }
            }
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29
   )
   @Override
   public void lunar$useMainDepth() {
      this.destroyBuffers();
      this.lunar$useMainDepth = true;
      this.resize$v1_21_2(this.width, this.height);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29
   )
   @WrapMethod(
      method = {"createBuffers$v1_21_2"}
   )
   private void lunar$disableDepthTexture(int var1, int var2, Operation<Void> var3) {
      if (!this.lunar$useMainDepth) {
         var3.call(new Object[]{var1, var2});
      } else {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
            GpuFormat var4 = this.depthFormat$v26_3;
            this.depthFormat$v26_3 = null;
            var3.call(new Object[]{var1, var2});
            this.depthFormat$v26_3 = var4;
         } else {
            this.useDepth$v1_16_1 = false;
            var3.call(new Object[]{var1, var2});
            this.useDepth$v1_16_1 = true;
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
            this.depthTextureView$v26_3 = RenderSystem.getDevice$v26_3()
               .createTextureView(Minecraft.getInstance().gameRenderer.mainRenderTarget$v26_2().getDepthTexture$v26_3());
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
            this.depthTextureView$v1_21_6 = RenderSystem.getDevice$v26_1()
               .createTextureView(Minecraft.getInstance().gameRenderer.mainRenderTarget$v26_2().getDepthTexture$v1_21_5());
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
            this.depthTextureView$v1_21_6 = RenderSystem.getDevice$v26_1()
               .createTextureView(Minecraft.getInstance().getMainRenderTarget$v1_16_1().getDepthTexture$v1_21_5());
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
            this.depthTextureView$v1_21_6 = RenderSystem.getDevice$v1_21_5()
               .createTextureView$v1_21_6(Minecraft.getInstance().getMainRenderTarget$v1_16_1().getDepthTexture$v1_21_5());
         } else {
            this.depthTexture$v1_21_5 = Minecraft.getInstance().getMainRenderTarget$v1_16_1().getDepthTexture$v1_21_5();
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({29})
   @WrapWithCondition(
      method = {"destroyBuffers"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/textures/GpuTexture;close()V",
         ordinal = 0
      )}
   )
   @Dynamic
   private boolean lunar$disableReleaseTextureId$1_21_5(GpuTexture var1) {
      return !this.lunar$useMainDepth;
   }
}
