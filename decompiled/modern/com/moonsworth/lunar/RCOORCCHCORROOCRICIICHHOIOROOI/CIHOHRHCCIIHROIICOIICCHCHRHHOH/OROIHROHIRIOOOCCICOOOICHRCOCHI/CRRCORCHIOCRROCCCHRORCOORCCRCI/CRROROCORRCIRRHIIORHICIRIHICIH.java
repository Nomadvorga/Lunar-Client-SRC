package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.systems.RenderSystem.AutoStorageIndexBuffer;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.VertexBuffer;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.BufferBuilder.RenderedBuffer;
import com.mojang.blaze3d.vertex.MeshData.DrawState;
import com.mojang.blaze3d.vertex.VertexFormat.IndexType;
import com.mojang.blaze3d.vertex.VertexFormat.Mode;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OHOICORIHCIHIRCCHHCIRHIIICOOIH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.nio.ByteBuffer;
import java.util.function.Consumer;
import javax.annotation.Nullable;
import net.minecraft.client.renderer.CompiledShaderProgram;
import net.minecraft.client.renderer.ShaderInstance;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 28
)
@Mixin({VertexBuffer.class})
public abstract class CRROROCORRCIRRHIIORHICIRIHICIH
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Shadow
   public VertexFormat format;
   @Shadow
   public Mode mode$v1_17_0;
   @Shadow
   public AutoStorageIndexBuffer sequentialIndices$v1_19_pre;
   @Shadow
   public IndexType indexType$v1_17_0;
   @Shadow
   public boolean sequentialIndices$v1_17_0;
   @Final
   @Shadow
   public GpuBuffer vertexBuffer$v1_21_2;
   @Shadow
   public int id$v1_16_1;
   @Shadow
   public int vertextBufferId$v1_17_0;
   @Shadow
   public int vertexBufferId$v1_19_pre;
   @Shadow
   public int indexCount$v1_17_0;
   @Shadow
   public GpuBuffer indexBuffer$v1_21_2;
   @Shadow
   public int indexBufferId$v1_17_0;
   @Unique
   private int lunar$uv2Index = -1;
   @Unique
   private Runnable lunar$vertexFormatTweaker;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 11
   )
   @Shadow
   protected abstract void bindVertexArray$v1_17_0();

   @Shadow
   public abstract void bind();

   @Shadow
   public abstract void drawWithShader$v1_19_3(Matrix4f var1, Matrix4f var2, ShaderInstance var3);

   @Shadow
   public abstract void drawWithShader$v1_17_0(com.mojang.math.Matrix4f var1, com.mojang.math.Matrix4f var2, ShaderInstance var3);

   @Shadow
   public abstract void drawWithShader$v1_21_2(Matrix4f var1, Matrix4f var2, CompiledShaderProgram var3);

   @Shadow
   public abstract void close();

   @Shadow
   public abstract boolean isInvalid$v1_19_pre();

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24
   )
   @Shadow
   @Nullable
   protected abstract AutoStorageIndexBuffer uploadIndexBuffer$v1_21_0(DrawState var1, @Nullable ByteBuffer var2);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24
   )
   @Shadow
   protected abstract VertexFormat uploadVertexBuffer$v1_21_0(DrawState var1, @Nullable ByteBuffer var2);

   @Shadow
   protected abstract VertexFormat uploadVertexBuffer$v1_19_pre(
      com.mojang.blaze3d.vertex.BufferBuilder.DrawState var1, @org.jspecify.annotations.Nullable ByteBuffer var2
   );

   @Shadow
   protected abstract AutoStorageIndexBuffer uploadIndexBuffer$v1_19_pre(
      com.mojang.blaze3d.vertex.BufferBuilder.DrawState var1, @org.jspecify.annotations.Nullable ByteBuffer var2
   );

   @Shadow
   protected abstract void _drawWithShader$v1_19_3(Matrix4f var1, Matrix4f var2, ShaderInstance var3);

   @Shadow
   protected abstract void _drawWithShader$v1_17_0(com.mojang.math.Matrix4f var1, com.mojang.math.Matrix4f var2, ShaderInstance var3);

   public void bridge$bind() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8 && OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 11) {
         this.bindVertexArray$v1_17_0();
      }

      this.bind();
   }

   public void bridge$draw(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var1,
      HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var2
   ) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.OCHHHRRCORHOOIICIROCOCIORICCOH var3 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CHHIRRCHHRIOHOHCIHRCRHHOHHRHCR()
         .<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.OCHHHRRCORHOOIICIROCOCIORICCOH>map(
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.ORHIICHHOORORCHROCCICIIICCRHHI::getShaders
         )
         .orElse(null);
      boolean var4 = false;
      if (var3 != null) {
         var4 = var3.CROOORIRHCCIRROCHOOHHHCHIIOOCO();
         var3.CRORHCOICCROICICCIOHROHOCIROOR(false);
      }

      this.lunar$internalDraw(var1, var2.bridge$getVertexFormatMode(), this.lunar$vertexFormatTweaker);
      if (var3 != null) {
         var3.CRORHCOICCROICICCIOHROHOCIROOR(var4);
      }
   }

   @Unique
   private void lunar$internalDraw(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI var2,
      @Nullable Runnable var3
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
         this.bind();
         this.drawWithShader$v1_21_2((Matrix4f)var1, RenderSystem.getProjectionMatrix$v1_19_3(), RenderSystem.getShader$v1_21_2());
         VertexBuffer.unbind();
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
         this.bind();
         this.drawWithShader$v1_19_3((Matrix4f)var1, RenderSystem.getProjectionMatrix$v1_19_3(), RenderSystem.getShader$v1_17_0());
         VertexBuffer.unbind();
      } else {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 8) {
            throw new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.IHCOHCICCORIIRCIRIORIICICHOIRC.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH();
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 12) {
         }

         this.bind();
         this.drawWithShader$v1_17_0((com.mojang.math.Matrix4f)var1, RenderSystem.getProjectionMatrix$v1_17_0(), RenderSystem.getShader$v1_17_0());
         VertexBuffer.unbind();
      }
   }

   public void bridge$drawWithoutFog(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var1,
      HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var2
   ) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI var3 = var2.bridge$getVertexFormatMode();
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
         CompiledShaderProgram var4 = RenderSystem.getShader$v1_21_2();
         if (var4 == null) {
            this.lunar$internalDraw(var1, var3, null);
         } else {
            Consumer var5 = var0 -> {
               OHOICORIHCIHIRCCHHCIRHIIICOOIH var1x = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC();
               float var2x = var1x.ROHIORHHOICIOCCRIIHICRIHOROCOH();
               float var3x = var1x.CCROHIIIOCOIHRCCOOCCIRRHICIHHC();
               var1x.CCCRIROROCORHRRIIOCIOHRCROIOHH(Float.MAX_VALUE);
               var1x.RCOORCCHCORROOCRICIICHHOIOROOI(Float.MAX_VALUE);
               var0.run();
               var1x.CCCRIROROCORHRRIIOCIOHRCROIOHH(var2x);
               var1x.RCOORCCHCORROOCRICIICHHOIOROOI(var3x);
            };
            this.lunar$drawWithShaderWrapped$v1_21_2((Matrix4f)var1, RenderSystem.getProjectionMatrix$v1_19_3(), var4, var5);
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         ShaderInstance var6 = RenderSystem.getShader$v1_17_0();
         if (var6 == null) {
            this.lunar$internalDraw(var1, var3, null);
         } else {
            Consumer var7 = var0 -> {
               OHOICORIHCIHIRCCHHCIRHIIICOOIH var1x = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC();
               float var2x = var1x.ROHIORHHOICIOCCRIIHICRIHOROCOH();
               float var3x = var1x.CCROHIIIOCOIHRCCOOCCIRRHICIHHC();
               var1x.CCCRIROROCORHRRIIOCIOHRCROIOHH(Float.MAX_VALUE);
               var1x.RCOORCCHCORROOCRICIICHHOIOROOI(Float.MAX_VALUE);
               var0.run();
               var1x.CCCRIROROCORHRRIIOCIOHRCROIOHH(var2x);
               var1x.RCOORCCHCORROOCRICIICHHOIOROOI(var3x);
            };
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
               this.lunar$drawWithShaderWrapped$v1_19_3((Matrix4f)var1, RenderSystem.getProjectionMatrix$v1_19_3(), var6, var7);
            } else {
               this.lunar$drawWithShaderWrapped$v1_17_0((com.mojang.math.Matrix4f)var1, RenderSystem.getProjectionMatrix$v1_17_0(), var6, var7);
            }
         }
      } else {
         this.lunar$internalDraw(var1, var3, null);
      }
   }

   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 14
   )
   private void lunar$drawWithShaderWrapped$v1_17_0(com.mojang.math.Matrix4f var1, com.mojang.math.Matrix4f var2, ShaderInstance var3, Consumer<Runnable> var4) {
      if (!RenderSystem.isOnRenderThread()) {
         RenderSystem.recordRenderCall$v1_16_1(() -> var4.accept(() -> this._drawWithShader$v1_17_0(var1.copy(), var2.copy(), var3)));
      } else {
         var4.accept(() -> this._drawWithShader$v1_17_0(var1.copy(), var2.copy(), var3));
      }
   }

   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15,
      max = 25
   )
   private void lunar$drawWithShaderWrapped$v1_19_3(Matrix4f var1, Matrix4f var2, ShaderInstance var3, Consumer<Runnable> var4) {
      if (!RenderSystem.isOnRenderThread()) {
         RenderSystem.recordRenderCall$v1_16_1(() -> var4.accept(() -> {
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 25) {
                  this._drawWithShader$v1_19_3(new Matrix4f(var1), new Matrix4f(var2), var3);
               } else {
                  this.drawWithShader$v1_19_3(new Matrix4f(var1), new Matrix4f(var2), var3);
               }
            }));
      } else {
         var4.accept(() -> {
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 25) {
               this._drawWithShader$v1_19_3(new Matrix4f(var1), new Matrix4f(var2), var3);
            } else {
               this.drawWithShader$v1_19_3(new Matrix4f(var1), new Matrix4f(var2), var3);
            }
         });
      }
   }

   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26
   )
   private void lunar$drawWithShaderWrapped$v1_21_2(Matrix4f var1, Matrix4f var2, CompiledShaderProgram var3, Consumer<Runnable> var4) {
      if (!RenderSystem.isOnRenderThread()) {
         RenderSystem.recordRenderCall$v1_16_1(() -> var4.accept(() -> this.drawWithShader$v1_21_2(new Matrix4f(var1), new Matrix4f(var2), var3)));
      } else {
         var4.accept(() -> this.drawWithShader$v1_21_2(new Matrix4f(var1), new Matrix4f(var2), var3));
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getVertexBuffer() {
      int var1;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
         var1 = this.vertexBuffer$v1_21_2.handle$v1_21_2;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12) {
         var1 = this.vertexBufferId$v1_19_pre;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         var1 = this.vertextBufferId$v1_17_0;
      } else {
         var1 = this.id$v1_16_1;
      }

      return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.create(
         var1
      );
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.ORHIICHHOORORCHROCCICIIICCRHHI bridge$getVertexFormat() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.ORHIICHHOORORCHROCCICIIICCRHHI)this.format;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$getVertexFormatMode() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            this.mode$v1_17_0
         );
      } else {
         throw new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.IHCOHCICCORIIRCIRIORIICICHOIRC.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH();
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getIndexType() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            this.indexType$v1_17_0
         );
      } else {
         throw new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.IHCOHCICCORIIRCIRIORIICICHOIRC.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH();
      }
   }

   public void bridge$unbind() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12) {
         VertexBuffer.unbind();
      } else {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
            VertexBuffer.unbindVertexArray$v1_17_0();
         }

         VertexBuffer.unbind();
      }
   }

   public void bridge$close() {
      this.close();
   }

   public void bridge$uploadWithBuffers(Object var1, ByteBuffer var2, ByteBuffer var3, HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var4) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24) {
         MeshData var16 = (MeshData)var1;

         try {
            if (!this.isInvalid$v1_19_pre()) {
               DrawState var18 = var16.drawState();
               this.format = this.uploadVertexBuffer$v1_21_0(var18, var2);
               this.sequentialIndices$v1_19_pre = this.uploadIndexBuffer$v1_21_0(var18, var3);
               this.indexCount$v1_17_0 = var18.indexCount();
               this.indexType$v1_17_0 = var18.indexType$v1_21_0();
               this.mode$v1_17_0 = var18.mode$v1_21_0();
               return;
            }
         } finally {
            var16.close();
         }

         return;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12) {
         RenderedBuffer var15 = (RenderedBuffer)var1;

         try {
            if (!this.isInvalid$v1_19_pre()) {
               com.mojang.blaze3d.vertex.BufferBuilder.DrawState var17 = var15.drawState();
               this.format = this.uploadVertexBuffer$v1_19_pre(var17, var2);
               this.sequentialIndices$v1_19_pre = this.uploadIndexBuffer$v1_19_pre(var17, var3);
               this.indexCount$v1_17_0 = var17.indexCount$v1_17_0();
               this.indexType$v1_17_0 = var17.indexType$v1_17_0();
               this.mode$v1_17_0 = var17.mode$v1_17_0();
               return;
            }
         } finally {
            var15.release();
         }

         return;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         com.mojang.blaze3d.vertex.BufferBuilder.DrawState var5 = (com.mojang.blaze3d.vertex.BufferBuilder.DrawState)var1;
         if (this.vertextBufferId$v1_17_0 != 0) {
            BufferUploader.reset$v1_17_0();
            int var6 = var5.vertexBufferSize$v1_17_0();
            this.indexCount$v1_17_0 = var5.indexCount$v1_17_0();
            this.indexType$v1_17_0 = var5.indexType$v1_17_0();
            this.format = var5.format();
            this.mode$v1_17_0 = var5.mode$v1_17_0();
            this.sequentialIndices$v1_17_0 = var5.sequentialIndex$v1_17_0();
            this.bindVertexArray$v1_17_0();
            this.bind();
            if (!var5.indexOnly$v1_17_0()) {
               var2.limit(var6);
               RenderSystem.glBufferData$v1_16_1(34962, var2, 35048);
               var2.position(var6);
            }

            if (!this.sequentialIndices$v1_17_0) {
               var2.limit(var5.bufferSize$v1_17_0());
               RenderSystem.glBufferData$v1_16_1(34963, var2, 35048);
               var2.position(0);
            } else {
               var2.limit(var5.bufferSize$v1_17_0());
               var2.position(0);
            }

            VertexBuffer.unbind();
            VertexBuffer.unbindVertexArray$v1_17_0();
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   public void bridge$updateIndexBuffer(ByteBuffer var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12) {
         BufferUploader.invalidate$v1_19_pre();
      } else {
         BufferUploader.lastIndexBufferObject$v1_17_0 = 0;
      }

      this.bind();
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
         this.indexBuffer$v1_21_2.bind$v1_21_2();
         RenderSystem.glBufferData$v1_16_1(34963, var1, this.indexBuffer$v1_21_2.usage$v1_21_2.id$v1_21_2);
      } else {
         GlStateManager._glBindBuffer(34963, this.indexBufferId$v1_17_0);
         RenderSystem.glBufferData$v1_16_1(34963, var1, 35044);
      }

      VertexBuffer.unbind();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 11
   )
   @Inject(
      method = {"_drawWithShader$v1_17_0"},
      at = {@At(
         value = "INVOKE",
         target = "com/mojang/blaze3d/systems/RenderSystem.drawElements(III)V"
      ), @At(
         value = "INVOKE",
         target = "com/mojang/blaze3d/vertex/VertexBuffer.draw()V"
      )}
   )
   private void lunar$applyFormatTweaks(CallbackInfo var1) {
      if (this.lunar$vertexFormatTweaker != null) {
         this.lunar$vertexFormatTweaker.run();
         this.lunar$vertexFormatTweaker = null;
      }
   }
}
