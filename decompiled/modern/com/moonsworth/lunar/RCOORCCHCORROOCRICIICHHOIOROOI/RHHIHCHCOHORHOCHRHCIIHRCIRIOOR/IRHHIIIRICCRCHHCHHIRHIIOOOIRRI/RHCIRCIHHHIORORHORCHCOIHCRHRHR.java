package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.platform.TextureUtil;
import com.mojang.blaze3d.platform.NativeImage.Format;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.renderpearl.backend.common.BaseGpuTexture;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.CRRCORCHIOCRROCCCHRORCOORCCRCI;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RCOORCCHCORROOCRICIICHHOIOROOI;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RORCHCRHRCIRHCHROIRCOCCICRHOIR;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import net.minecraft.client.renderer.texture.AbstractTexture;
import org.lwjgl.system.MemoryUtil;

public class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements CCCRIROROCORHRRIIOCIOHRCROIOHH {
   private static final int OCICROOIICCHIOICHRRIROIROHHROI = 16777216;
   private static final int ORIRIOOHOORRORHHCICIRHRHORRCIC = 67108864;
   private static final IntBuffer CHRHRCICCIIOCOOHOCRHCOOIHCOHRH = ByteBuffer.allocateDirect(67108864).order(ByteOrder.nativeOrder()).asIntBuffer();

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(RCOORCCHCORROOCRICIICHHOIOROOI var1, HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var2) {
      if (!RenderSystem.isOnRenderThread()) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
            RenderSystem.queueFencedTask$v1_21_5(() -> this.ORHIICHHOORORCHROCCICIIICCRHHI(var1, var2));
         } else {
            RenderSystem.recordRenderCall$v1_16_1(() -> this.ORHIICHHOORORCHROCCICIIICCRHHI(var1, var2));
         }
      } else {
         this.ORHIICHHOORORCHROCCICIIICCRHHI(var1, var2);
      }
   }

   public CRRCORCHIOCRROCCCHRORCOORCCRCI RCOORCCHCORROOCRICIICHHOIOROOI(int var1, int var2, int var3) {
      NativeImage var4 = NativeImage.newInstance(Format.RGBA, var2, var3, true);
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 28) {
         RenderSystem.bindTexture$v1_16_1(var1);
         var4.downloadTexture$v1_16_1(0, false);
         return new OROIHROHIRIOOOCCICOOOICHRCOCHI(var4);
      } else {
         throw new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.IHCOHCICCORIIRCIRIORIICICHOIRC.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH();
      }
   }

   private void ORHIICHHOORORCHROCCICIIICCRHHI(RCOORCCHCORROOCRICIICHHOIOROOI var1, HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var2) {
      if (!com.moonsworth.lunar.client.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CHRCHROHHHIIRHRROCCHIRCRROHRRC) {
         int var3 = var1.getWidth() * var1.getHeight() * 4;
         if (var3 > 128000) {
            com.moonsworth.lunar.client.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
               "Texture Loader", "Loading large texture: %s size: %,d bytes", new Object[]{var1.getName(), var3}
            );
         }
      }

      int var8 = var1.getWidth() * var1.getHeight();
      CHRHRCICCIIOCOOHOCRHCOOIHCOHRH.clear();
      CHRHRCICCIIOCOOHOCRHCOOIHCOHRH.put(var1.RCOOHRIOOOORCCIOHICRHCCOOHCIRR(), 0, var8);
      CHRHRCICCIIOCOOHOCRHCOOIHCOHRH.flip();
      NativeImage var4 = NativeImage.newInstance(Format.RGBA, var1.getWidth(), var1.getHeight(), false, MemoryUtil.memAddress(CHRHRCICCIIOCOOHOCRHCOOIHCOHRH));
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         AbstractTexture var5 = (AbstractTexture)var2;
         BaseGpuTexture var6 = (BaseGpuTexture)var5.texture$v26_3;
         if (var6 == null || var6.width != var4.getWidth() || var6.height != var4.getHeight()) {
            if (var6 != null) {
               if (var5.textureView$v26_3 != null) {
                  var5.textureView$v26_3.close();
               }

               var6.close();
            }

            byte var7 = 7;
            var5.texture$v26_3 = RenderSystem.getDevice$v26_3()
               .createTexture(
                  var2.toString(),
                  var7,
                  RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI(
                     com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RGBA8
                  ),
                  var4.getWidth(),
                  var4.getHeight(),
                  1,
                  1
               );
         }

         RenderSystem.getDevice$v26_3().createCommandEncoder().writeToTexture(var5.texture$v26_3, var4);
         var5.textureView$v26_3 = RenderSystem.getDevice$v26_3().createTextureView(var5.texture$v26_3);
         var2.bridge$setFilter(var1.CHHHORHOHCHIICCOROICIRIOCHOIRR(), false);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         AbstractTexture var9 = (AbstractTexture)var2;
         GpuTexture var11 = var9.texture$v1_21_5;
         if (var11 == null || var11.width != var4.getWidth() || var11.height != var4.getHeight()) {
            if (var11 != null) {
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30 && var9.textureView$v1_21_6 != null) {
                  var9.textureView$v1_21_6.close();
               }

               var11.close();
            }

            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
               byte var12 = 7;
               var9.texture$v1_21_5 = RenderSystem.getDevice$v26_1()
                  .createTexture$v26_2(
                     var2.toString(),
                     var12,
                     RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                        com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RGBA8
                     ),
                     var4.getWidth(),
                     var4.getHeight(),
                     1,
                     1
                  );
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
               byte var13 = 7;
               var9.texture$v1_21_5 = RenderSystem.getDevice$v26_1()
                  .createTexture$v26_1(
                     var2.toString(),
                     var13,
                     RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                        com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RGBA8
                     ),
                     var4.getWidth(),
                     var4.getHeight(),
                     1,
                     1
                  );
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
               byte var14 = 7;
               var9.texture$v1_21_5 = RenderSystem.getDevice$v1_21_5()
                  .createTexture$v1_21_6(
                     var2.toString(),
                     var14,
                     RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                        com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RGBA8
                     ),
                     var4.getWidth(),
                     var4.getHeight(),
                     1,
                     1
                  );
            } else {
               var9.texture$v1_21_5 = RenderSystem.getDevice$v1_21_5()
                  .createTexture$v1_21_5(
                     var2.toString(),
                     RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                        com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RGBA8
                     ),
                     var4.getWidth(),
                     var4.getHeight(),
                     1
                  );
            }
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
            RenderSystem.getDevice$v26_1().createCommandEncoder().writeToTexture(var9.texture$v1_21_5, var4);
            var9.textureView$v1_21_6 = RenderSystem.getDevice$v26_1().createTextureView(var9.texture$v1_21_5);
         } else {
            RenderSystem.getDevice$v1_21_5().createCommandEncoder().writeToTexture(var9.texture$v1_21_5, var4);
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
               var9.textureView$v1_21_6 = RenderSystem.getDevice$v1_21_5().createTextureView$v1_21_6(var9.texture$v1_21_5);
            }
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
            var2.bridge$setFilter(var1.CHHHORHOHCHIICCOROICIRIOCHOIRR(), false);
         } else if (var1.CHHHORHOHCHIICCOROICIRIOCHOIRR()) {
            var2.bridge$setFilter(true, false);
         }
      } else {
         int var10 = ((RORCHCRHRCIRHCHROIRCOCCICRHOIR)var2).lunar$getHandle();
         TextureUtil.prepareImage$v1_16_1(var10, var1.getWidth(), var1.getHeight());
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 28) {
            if (var1.CHHHORHOHCHIICCOROICIRIOCHOIRR()) {
               GlStateManager._texParameter(3553, 10241, 9729);
               GlStateManager._texParameter(3553, 10240, 9729);
            } else {
               GlStateManager._texParameter(3553, 10241, 9728);
               GlStateManager._texParameter(3553, 10240, 9728);
            }

            var4.upload$v1_21_4(0, 0, 0, 0, 0, var1.getWidth(), var1.getHeight(), false);
         } else {
            var4.upload$v1_16_1(
               0, 0, 0, 0, 0, var1.getWidth(), var1.getHeight(), var1.CHHHORHOHCHIICCOROICIRIOCHOIRR(), var1.CCIRHCHOCHORCIORCCCIHOCRCIOCOH(), false, false
            );
         }
      }

      var4.pixels = 0L;
   }
}
