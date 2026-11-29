package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.IROORICIORORHHCIRCHOCRHIOOCHHR;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.platform.TextureUtil;
import com.mojang.blaze3d.platform.NativeImage.Format;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuSampler;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.renderpearl.api.textures.AddressMode;
import com.mojang.renderpearl.api.textures.FilterMode;
import com.mojang.renderpearl.backend.common.BaseGpuTexture;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.CIORRIHHOHCOOOHRIIRORCORIIOIRH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.nio.ByteBuffer;
import net.minecraft.client.renderer.texture.AbstractTexture;
import org.joml.Vector4f;
import org.lwjgl.opengl.GL11;
import org.lwjgl.system.MemoryUtil;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@Mixin({AbstractTexture.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR
   implements HHCOIIRRIHCRORHHOIOOCHHHCHCCRH,
   com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Shadow
   public GpuTexture texture$v1_21_5;
   @Shadow
   public GpuSampler sampler$v1_21_11;
   @Shadow
   public GpuTextureView textureView$v1_21_6;
   @Shadow
   public com.mojang.renderpearl.api.textures.GpuSampler sampler$v26_3;
   @Shadow
   public com.mojang.renderpearl.api.textures.GpuTextureView textureView$v26_3;
   @Shadow
   public int id$v1_16_1;
   @Shadow
   public com.mojang.renderpearl.api.textures.GpuTexture texture$v26_3;

   @Shadow
   public abstract int getId$v1_16_1();

   @Shadow
   public abstract void setFilter$v1_16_1(boolean var1, boolean var2);

   @Shadow
   public abstract void bind$v1_16_1();

   public void bridge$setFilter(boolean var1, boolean var2) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         FilterMode var3 = var1 ? FilterMode.LINEAR : FilterMode.NEAREST;
         AddressMode var4 = this.sampler$v26_3.getAddressModeU();
         AddressMode var5 = this.sampler$v26_3.getAddressModeV();
         this.sampler$v26_3 = RenderSystem.getSamplerCache$v1_21_11().getSampler$v26_3(var4, var5, var3, var3, var2);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
         com.mojang.blaze3d.textures.FilterMode var6 = var1 ? com.mojang.blaze3d.textures.FilterMode.LINEAR : com.mojang.blaze3d.textures.FilterMode.NEAREST;
         com.mojang.blaze3d.textures.AddressMode var7 = this.sampler$v1_21_11.getAddressModeU();
         com.mojang.blaze3d.textures.AddressMode var8 = this.sampler$v1_21_11.getAddressModeV();
         this.sampler$v1_21_11 = RenderSystem.getSamplerCache$v1_21_11().getSampler$v1_21_11(var7, var8, var6, var6, var2);
      } else {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 7) {
            this.bind$v1_16_1();
         }

         this.setFilter$v1_16_1(var1, var2);
      }
   }

   public void bridge$allocate(
      boolean var1,
      boolean var2,
      int var3,
      int var4,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH var5,
      boolean var6,
      boolean var7
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         BaseGpuTexture var8 = (BaseGpuTexture)this.texture$v26_3;
         if (var8 == null || var8.width != var3 || var8.height != var4) {
            if (this.texture$v26_3 != null) {
               this.texture$v26_3.close();
            }

            if (this.textureView$v26_3 != null) {
               this.textureView$v26_3.close();
            }

            if (var7
               && var5
                  == com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RGBA8
               )
             {
               var6 = true;
            }

            byte var9;
            if (var6) {
               var9 = 15;
            } else {
               var9 = 7;
            }

            this.texture$v26_3 = RenderSystem.getDevice$v26_3()
               .createTexture(
                  "",
                  var9,
                  com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI(
                     var5
                  ),
                  var3,
                  var4,
                  1,
                  1
               );
            this.textureView$v26_3 = RenderSystem.getDevice$v26_3().createTextureView(this.texture$v26_3);
            if (var7
               && var5
                  == com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RGBA8
               )
             {
               RenderSystem.getDevice$v26_3().createCommandEncoder().clearColorTexture(this.texture$v26_3, new Vector4f(0.0F, 0.0F, 0.0F, 0.0F));
            }
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         GpuTexture var10 = this.texture$v1_21_5;
         if (var10 == null || var10.width != var3 || var10.height != var4) {
            if (this.texture$v1_21_5 != null) {
               this.texture$v1_21_5.close();
            }

            if (this.textureView$v1_21_6 != null) {
               this.textureView$v1_21_6.close();
            }

            if (var7
               && var5
                  == com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RGBA8
               )
             {
               var6 = true;
            }

            byte var12;
            if (var6) {
               var12 = 15;
            } else {
               var12 = 7;
            }

            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
               this.texture$v1_21_5 = RenderSystem.getDevice$v26_1()
                  .createTexture$v26_2(
                     "",
                     var12,
                     com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                        var5
                     ),
                     var3,
                     var4,
                     1,
                     1
                  );
               this.textureView$v1_21_6 = RenderSystem.getDevice$v26_1().createTextureView(this.texture$v1_21_5);
               if (var7
                  && var5
                     == com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RGBA8
                  )
                {
                  RenderSystem.getDevice$v26_1().createCommandEncoder().clearColorTexture$v26_2(this.texture$v1_21_5, new Vector4f(0.0F, 0.0F, 0.0F, 0.0F));
               }
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
               this.texture$v1_21_5 = RenderSystem.getDevice$v26_1()
                  .createTexture$v26_1(
                     "",
                     var12,
                     com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                        var5
                     ),
                     var3,
                     var4,
                     1,
                     1
                  );
               this.textureView$v1_21_6 = RenderSystem.getDevice$v26_1().createTextureView(this.texture$v1_21_5);
            } else {
               this.texture$v1_21_5 = RenderSystem.getDevice$v1_21_5()
                  .createTexture$v1_21_6(
                     "",
                     var12,
                     com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                        var5
                     ),
                     var3,
                     var4,
                     1,
                     1
                  );
               this.textureView$v1_21_6 = RenderSystem.getDevice$v1_21_5().createTextureView$v1_21_6(this.texture$v1_21_5);
            }
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         GpuTexture var11 = this.texture$v1_21_5;
         if ((var11 == null || var11.width != var3 || var11.height != var4) && this.texture$v1_21_5 != null) {
            this.texture$v1_21_5.close();
         }

         this.texture$v1_21_5 = RenderSystem.getDevice$v1_21_5()
            .createTexture$v1_21_5(
               "",
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  var5
               ),
               var3,
               var4,
               1
            );
      } else {
         TextureUtil.prepareImage$v1_16_1(this.getId$v1_16_1(), var3, var4);
      }

      this.bridge$setFilter(var1, var2);
   }

   public void bridge$upload(int var1, int var2, int var3, int var4, int[] var5) {
      int var6 = var3 * var4 * 4;
      ByteBuffer var7 = com.moonsworth.lunar.client.util.RORCHCRHRCIRHCHROIRCOCCICRHOIR.CRRCORCHIOCRROCCCHRORCOORCCRCI.OIICICCCCCORIIRORROIRROICIIIOR(var6);
      var7.limit(var6);
      long var8 = MemoryUtil.memAddress(var7);

      for (int var10 = 0; var10 < var5.length; var10++) {
         MemoryUtil.memPutInt(var8 + (long)var10 * 4L, var5[var10]);
      }

      this.lunar$uploadCompactRgba(var1, var2, var3, var4, var7);
   }

   public void bridge$uploadBgra(int var1, int var2, int var3, int var4, ByteBuffer var5, int var6, int var7, int var8) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 29) {
         this.lunar$uploadOpenGl(var1, var2, var3, var4, var5.duplicate(), 32993, var6, var7, var8);
      } else {
         int var9 = var3 * var4 * 4;
         ByteBuffer var10 = com.moonsworth.lunar.client.util.RORCHCRHRCIRHCHROIRCOCCICRHOIR.CRRCORCHIOCRROCCCHRORCOORCCRCI.OIICICCCCCORIIRORROIRROICIIIOR(var9);
         var10.limit(var9);
         long var11 = MemoryUtil.memAddress(var5) + (long)var7 * (long)var8 + (long)var6 * 4L;
         long var13 = MemoryUtil.memAddress(var10);

         for (int var15 = 0; var15 < var4; var15++) {
            long var16 = var11 + (long)var15 * (long)var8;

            for (int var18 = 0; var18 < var3; var18++) {
               int var19 = MemoryUtil.memGetInt(var16 + (long)var18 * 4L);
               MemoryUtil.memPutInt(var13, var19 & -16711936 | (var19 & 0xFF0000) >>> 16 | (var19 & 0xFF) << 16);
               var13 += 4L;
            }
         }

         this.lunar$uploadCompactRgba(var1, var2, var3, var4, var10);
      }
   }

   @Unique
   private void lunar$uploadCompactRgba(int var1, int var2, int var3, int var4, ByteBuffer var5) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 29) {
         this.lunar$uploadOpenGl(var1, var2, var3, var4, var5, 6408, 0, 0, var3 * 4);
      } else {
         byte var6 = 0;
         byte var7 = 0;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
            RenderSystem.getDevice$v26_3().createCommandEncoder().writeToTexture(this.texture$v26_3, var5, var6, var7, var1, var2, var3, var4);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
            RenderSystem.getDevice$v26_1().createCommandEncoder().writeToTexture$v26_2(this.texture$v1_21_5, var5, var6, var7, var1, var2, var3, var4);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
            RenderSystem.getDevice$v26_1()
               .createCommandEncoder()
               .writeToTexture$v26_1(this.texture$v1_21_5, var5, Format.RGBA, var6, var7, var1, var2, var3, var4);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
            RenderSystem.getDevice$v1_21_5()
               .createCommandEncoder()
               .writeToTexture$v1_21_9(this.texture$v1_21_5, var5, Format.RGBA, var6, var7, var1, var2, var3, var4);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
            RenderSystem.getDevice$v1_21_5()
               .createCommandEncoder()
               .writeToTexture$v1_21_6(this.texture$v1_21_5, var5.asIntBuffer(), Format.RGBA, var6, var7, var1, var2, var3, var4);
         } else {
            RenderSystem.getDevice$v1_21_5()
               .createCommandEncoder()
               .writeToTexture$v1_21_5(this.texture$v1_21_5, var5.asIntBuffer(), Format.RGBA, var6, var1, var2, var3, var4);
         }
      }
   }

   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 28
   )
   private void lunar$uploadOpenGl(int var1, int var2, int var3, int var4, ByteBuffer var5, int var6, int var7, int var8, int var9) {
      int var10 = GlStateManager.TEXTURES[GlStateManager.activeTexture].binding;
      int var11 = GL11.glGetInteger(3315);
      int var12 = GL11.glGetInteger(3316);
      int var13 = GL11.glGetInteger(3314);
      int var14 = GL11.glGetInteger(3317);

      try {
         this.bind$v1_16_1();
         GlStateManager._pixelStore(3315, var8);
         GlStateManager._pixelStore(3316, var7);
         GlStateManager._pixelStore(3317, 4);
         GlStateManager._pixelStore(3314, var9 / 4);
         GlStateManager._texSubImage2D(3553, 0, var1, var2, var3, var4, var6, 5121, MemoryUtil.memAddress(var5));
      } finally {
         GlStateManager._pixelStore(3315, var11);
         GlStateManager._pixelStore(3316, var12);
         GlStateManager._pixelStore(3317, var14);
         GlStateManager._pixelStore(3314, var13);
         RenderSystem.bindTexture$v1_16_1(var10);
      }
   }

   public CIORRIHHOHCOOOHRIIRORCORIIOIRH bridge$getSamplerResource() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.IROORICIORORHHCIRCHOCRHIOOCHHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            this.textureView$v26_3, RenderSystem.getSamplerCache$v1_21_11().getClampToEdge$v26_3(FilterMode.NEAREST, false)
         );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
         return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.IROORICIORORHHCIRCHOCRHIOOCHHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            this.textureView$v1_21_6, RenderSystem.getSamplerCache$v1_21_11().getClampToEdge$v1_21_11(com.mojang.blaze3d.textures.FilterMode.NEAREST, false)
         );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.create(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI)this.textureView$v1_21_6
         );
      } else {
         return (CIORRIHHOHCOOOHRIIRORCORIIOIRH)(OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 29
            ? com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.IHCOHCICCORIIRCIRIORIICICHOIRC.create(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.texture$v1_21_5
            )
            : com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.create(
               this.id$v1_16_1
            ));
      }
   }
}
