package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.mojang.blaze3d.ProjectionType;
import com.mojang.blaze3d.buffers.BufferType;
import com.mojang.blaze3d.buffers.BufferUsage;
import com.mojang.blaze3d.opengl.GlBuffer;
import com.mojang.blaze3d.opengl.GlStateManager;
import com.mojang.blaze3d.opengl.GlTexture;
import com.mojang.blaze3d.opengl.GlTextureView;
import com.mojang.blaze3d.systems.GpuDevice_v1_21_5;
import com.mojang.blaze3d.systems.GpuDevice_v26_1;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.MeshData;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexBuffer;
import com.mojang.blaze3d.vertex.VertexSorting;
import com.mojang.blaze3d.vertex.BufferBuilder.RenderedBuffer;
import com.mojang.blaze3d.vertex.MeshData.DrawState;
import com.mojang.blaze3d.vertex.VertexBuffer.Usage;
import com.mojang.datafixers.util.Pair;
import com.mojang.math.Axis;
import com.mojang.math.Vector3f;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import com.mojang.renderpearl.api.device.DeviceInfo;
import com.mojang.renderpearl.api.device.GpuDevice;
import com.mojang.renderpearl.api.vertex.VertexFormat;
import com.mojang.renderpearl.backend.api.GpuDeviceBackend;
import com.mojang.renderpearl.backend.opengl.GlDevice;
import com.mojang.renderpearl.backend.vulkan.VulkanDevice;
import com.mojang.renderpearl.frontend.FrontendGpuDevice;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CRROROCORRCIRRHIIORHICIRIHICIH;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHCCCICCIHOORHHIIORCHICRIROCI;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import com.moonsworth.lunar.client.util.CIHROOHRCHRHHHHROHIIOIRHCRROCR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.FogParameters;
import net.minecraft.client.renderer.GameRenderer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector4f;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL31;
import org.lwjgl.opengl.GL45C;
import org.lwjgl.opengl.GLCapabilities;
import org.lwjgl.opengl.KHRDebug;
import org.lwjgl.system.MemoryUtil;
import org.lwjgl.vulkan.VkCommandBuffer;
import org.spongepowered.asm.mixin.Unique;

public class ORHIICHHOORORCHROCCICIIICCRHHI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.ORHIICHHOORORCHROCCICIIICCRHHI,
   com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.OROIHROHIRIOOOCCICOOOICHRCOCHI {
   public static int RHCRHHIIIRCCHRRCIHHHHCIRRCHRII = 0;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 25
   )
   private static boolean IOOHRIHCHRIRCHCROCICIROICHCOHI;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   @Unique
   private static Vector4f RRCOIHHRROCCRROIOCICCOOCHCRCIO;
   @Unique
   private static com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI RIIORRRCOHOIIHIOIRCIOICHRCCORR;

   public boolean COIHRCRCIORIICROHOHCHHCIORIOHC() {
      return RenderSystem.isOnRenderThread();
   }

   public boolean CIRORHRHCCOCCCRHRHOOORRORIHCCI() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29 ? RenderSystem.isOnRenderThread() : RenderSystem.isOnRenderThreadOrInit$v1_16_1();
   }

   public boolean RCIORORCHRHOCOOIRHCHHRIHRIRIHC() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29 ? false : RenderSystem.isInInit$v1_16_1;
   }

   public void OROICCIRHHRIIOCRHOIORROHCCCOCI() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
            RenderSystem.modelViewStack$v1_20_5.pushMatrix();
         } else {
            RenderSystem.modelViewStack$v1_17_0.pushPose();
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 25) {
            RenderSystem.applyModelViewMatrix$v1_17_0();
         }
      } else {
         RenderSystem.pushMatrix$v1_16_1();
      }
   }

   public void IHIOHHHHCRCOIIROHHIICORHCOICIR() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
            RenderSystem.modelViewStack$v1_20_5.popMatrix();
         } else {
            RenderSystem.modelViewStack$v1_17_0.popPose();
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 25) {
            RenderSystem.applyModelViewMatrix$v1_17_0();
         }
      } else {
         RenderSystem.popMatrix$v1_16_1();
      }
   }

   public void bridge$scale(float var1, float var2, float var3) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
            RenderSystem.modelViewStack$v1_20_5.scale(var1, var2, var3);
         } else {
            RenderSystem.modelViewStack$v1_17_0.scale(var1, var2, var3);
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 25) {
            RenderSystem.applyModelViewMatrix$v1_17_0();
         }
      } else {
         RenderSystem.scalef$v1_16_1(var1, var2, var3);
      }
   }

   public void bridge$translate(float var1, float var2, float var3) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
            RenderSystem.modelViewStack$v1_20_5.translate(var1, var2, var3);
         } else {
            RenderSystem.modelViewStack$v1_17_0.translate((double)var1, (double)var2, (double)var3);
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 25) {
            RenderSystem.applyModelViewMatrix$v1_17_0();
         }
      } else {
         RenderSystem.translated$v1_16_1((double)var1, (double)var2, (double)var3);
      }
   }

   public void CRRCORCHIOCRROCCCHRORCOORCCRCI(float var1, float var2, float var3, float var4) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
         Quaternionf var5 = Axis.XP.rotationDegrees(var2 * var1);
         Quaternionf var6 = Axis.YP.rotationDegrees(var3 * var1);
         Quaternionf var7 = Axis.ZP.rotationDegrees(var4 * var1);
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
            RenderSystem.modelViewStack$v1_20_5.mul(var5.get(new Matrix4f()));
            RenderSystem.modelViewStack$v1_20_5.mul(var6.get(new Matrix4f()));
            RenderSystem.modelViewStack$v1_20_5.mul(var7.get(new Matrix4f()));
         } else {
            RenderSystem.modelViewStack$v1_17_0.mulPose$v1_19_3(var5);
            RenderSystem.modelViewStack$v1_17_0.mulPose$v1_19_3(var6);
            RenderSystem.modelViewStack$v1_17_0.mulPose$v1_19_3(var7);
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 25) {
            RenderSystem.applyModelViewMatrix$v1_17_0();
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         RenderSystem.modelViewStack$v1_17_0.mulPose$v1_16_1(Vector3f.XP.rotationDegrees(var2 * var1));
         RenderSystem.modelViewStack$v1_17_0.mulPose$v1_16_1(Vector3f.YP.rotationDegrees(var3 * var1));
         RenderSystem.modelViewStack$v1_17_0.mulPose$v1_16_1(Vector3f.ZP.rotationDegrees(var4 * var1));
         RenderSystem.applyModelViewMatrix$v1_17_0();
      } else {
         RenderSystem.rotatef$v1_16_1(var1, var2, var3, var4);
      }
   }

   public void OCHHHRRCORHOOIICIROCOCIORICCOH(float var1, float var2, float var3, float var4) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         RRCOIHHRROCCRROIOCICCOOCHCRCIO = new Vector4f(var1, var2, var3, var4);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         RenderSystem.setShaderColor$v1_17_0(var1, var2, var3, var4);
      } else {
         RenderSystem.color4f$v1_16_1(var1, var2, var3, var4);
      }
   }

   public void RCOORCCHCORROOCRICIICHHOIOROOI(float var1, float var2, float var3) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         float var4 = RRCOIHHRROCCRROIOCICCOOCHCRCIO == null ? 1.0F : RRCOIHHRROCCRROIOCICCOOCHCRCIO.w;
         RRCOIHHRROCCRROIOCICCOOCHCRCIO = new Vector4f(var1, var2, var3, var4);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         RenderSystem.setShaderColor$v1_17_0(var1, var2, var3, 1.0F);
      } else {
         RenderSystem.color3f$v1_16_1(var1, var2, var3);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   public Vector4f RCHRCRIICHIIIHHRCCOOOHOIROIRCC() {
      return RRCOIHHRROCCRROIOCICCOOCHCRCIO;
   }

   public void OOIOHIROHHHOCIRHHIIIRROOOCHOCR(int var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 29) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
            RenderSystem.setShaderTexture$v1_17_0(RHCRHHIIIRCCHRRCIHHHHCIRRCHRII, var1);
         } else {
            RenderSystem.bindTexture$v1_16_1(var1);
         }
      }
   }

   public int HCHCIIHHCHORIOHHHHRHHIRHHRCHRH() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 28) {
            return RenderSystem.getShaderTexture$v1_17_0(RHCRHHIIIRCCHRRCIHHHHCIRRCHRII);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 29) {
            return RenderSystem.getShaderTexture$v1_21_5(RHCRHHIIIRCCHRRCIHHHHCIRRCHRII) instanceof GlTexture var4 ? var4.id : 0;
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 34) {
            return RenderSystem.getShaderTexture$v1_21_6(RHCRHHIIIRCCHRRCIHHHHCIRRCHRII) instanceof GlTextureView var2 ? var2.texture().id : 0;
         } else {
            return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 39
               ? GlStateManager.TEXTURES[GlStateManager.activeTexture].binding
               : com.mojang.renderpearl.backend.opengl.GlStateManager.TEXTURES[com.mojang.renderpearl.backend.opengl.GlStateManager.activeTexture].binding;
         }
      } else {
         return this.RCCICRRHIHIIIROICOROHIIIOOOCRR();
      }
   }

   public void bridge$bindTexture(int var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         com.mojang.renderpearl.backend.opengl.GlStateManager._bindTexture(var1);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         GlStateManager._bindTexture(var1);
      } else {
         RenderSystem.bindTexture$v1_16_1(var1);
      }
   }

   public int RCCICRRHIHIIIROICOROHIIIOOOCRR() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         return com.mojang.renderpearl.backend.opengl.GlStateManager.TEXTURES[com.mojang.renderpearl.backend.opengl.GlStateManager.activeTexture].binding;
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29
            ? GlStateManager.TEXTURES[GlStateManager.activeTexture].binding
            : com.mojang.blaze3d.platform.GlStateManager.TEXTURES[com.mojang.blaze3d.platform.GlStateManager.activeTexture].binding;
      }
   }

   public int ROOCHOOIIRCROHIOCCRRRHOHRIIORI() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         return com.mojang.renderpearl.backend.opengl.GlStateManager.activeTexture;
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29 ? GlStateManager.activeTexture : com.mojang.blaze3d.platform.GlStateManager.activeTexture;
      }
   }

   public void RCOORCCHCORROOCRICIICHHOIOROOI(int var1, int var2) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 29) {
         RenderSystem.blendFunc$v1_16_1(var1, var2);
      }
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(int var1, float var2) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 8) {
         RenderSystem.alphaFunc$v1_16_1(var1, var2);
      }
   }

   public int HICIRCOIRIOOHIORHIIOIOOROOOROH() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 8 ? com.mojang.blaze3d.platform.GlStateManager.ALPHA_TEST$v1_16_1.func : 0;
   }

   public void OROIHROHIRIOOOCCICOOOICHRCOCHI(int var1, int var2, int var3, int var4) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 28) {
         RenderSystem.blendFuncSeparate$v1_16_1(var1, var2, var3, var4);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 39) {
         GlStateManager._blendFuncSeparate(var1, var2, var3, var4);
      }
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(boolean var1, boolean var2, boolean var3, boolean var4) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         byte var5 = 0;
         if (var1) {
            var5 |= 1;
         }

         if (var2) {
            var5 |= 2;
         }

         if (var3) {
            var5 |= 4;
         }

         if (var4) {
            var5 |= 8;
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
            com.mojang.renderpearl.backend.opengl.GlStateManager._colorMask(var5);
         } else {
            GlStateManager._colorMask$v26_1(var5);
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         GlStateManager._colorMask$v1_21_5(var1, var2, var3, var4);
      } else {
         RenderSystem.colorMask$v1_16_1(var1, var2, var3, var4);
      }
   }

   public void OCHHHRRCORHOOIICIROCOCIORICCOH(boolean var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         com.mojang.renderpearl.backend.opengl.GlStateManager._depthMask(var1);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         GlStateManager._depthMask(var1);
      } else {
         RenderSystem.depthMask$v1_16_1(var1);
      }
   }

   public boolean ROIHORIIIOHHCHHCHRCRIIHCRIRCHI() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         return com.mojang.renderpearl.backend.opengl.GlStateManager.DEPTH.mask;
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29 ? GlStateManager.DEPTH.mask : com.mojang.blaze3d.platform.GlStateManager.DEPTH.mask;
      }
   }

   public void CIORRIHHOHCOOOHRIIRORCORIIOIRH(int var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         com.mojang.renderpearl.backend.opengl.GlStateManager._depthFunc(var1);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         GlStateManager._depthFunc(var1);
      } else {
         RenderSystem.depthFunc$v1_16_1(var1);
      }
   }

   public void CIHCCCICCIHOORHHIIORCHICRIROCI(int var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 8) {
         RenderSystem.matrixMode$v1_16_1(var1);
      }
   }

   public int HIHCCCOCIOCCORHCOIIRIHIHIIRHRC() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 8) {
         GL11.glGetInteger(2976);
      }

      return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.GL_MODELVIEW
         .getId();
   }

   public void OHOICORIHCIHIRCCHHCIRHIIICOOIH(int var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 8) {
         RenderSystem.shadeModel$v1_16_1(var1);
      }
   }

   public int ROIORRCOCIIIIHOHOIICIIICIRHROC() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 8
         ? com.mojang.blaze3d.platform.GlStateManager.shadeModel$v1_16_1
         : CIHOHRHCCIIHROIICOIICCHCHRHHOH.GL_SMOOTH.getId();
   }

   public void HIOCICHICORICRCIICOHCCIHOORHOR() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 8) {
         RenderSystem.enableLighting$v1_16_1();
      }
   }

   public void ROHOICCHCOIORICCIRCOOROHHROOOI() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 8) {
         RenderSystem.disableLighting$v1_16_1();
      }
   }

   public boolean CRHCIORICROORCRIOOORCIORIOORCI() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 8 ? com.mojang.blaze3d.platform.GlStateManager.LIGHTING$v1_16_1.enabled : true;
   }

   public void OIORRICOCCCHHICOIRHHHIIRCIRIRH() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 16) {
         RenderSystem.enableTexture$v1_16_1();
      }
   }

   public void OOORCRHCRIHHROHIIOIIOOOCIOHOII() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 16) {
         RenderSystem.disableTexture$v1_16_1();
      }

      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 29 && OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         RenderSystem.setShaderTexture$v1_17_0(RHCRHHIIIRCCHRRCIHHHHCIRRCHRII, 0);
      }
   }

   public boolean IOCOCOCOHCOHCIOHRCCHRICHHOCHOR() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 16) {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8
            ? com.mojang.blaze3d.platform.GlStateManager.TEXTURES[com.mojang.blaze3d.platform.GlStateManager.activeTexture].enable$v1_17_0
            : com.mojang.blaze3d.platform.GlStateManager.TEXTURES[com.mojang.blaze3d.platform.GlStateManager.activeTexture].enable$v1_16_1.enabled;
      } else {
         return true;
      }
   }

   public void OCOHRICHIOHHCRCHOOOCCHOCRRRHHO() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 28) {
         RenderSystem.enableBlend$v1_16_1();
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 39) {
         GlStateManager._enableBlend$v1_21_5();
      }
   }

   public void CHCIOOCOHRIHCHCIOIOROHHOCROIRR() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 28) {
         RenderSystem.disableBlend$v1_16_1();
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 39) {
         GlStateManager._disableBlend$v1_21_5();
      }
   }

   public boolean CHOCRHRHRIHCCHRHROIIHCHICHCCHI() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         return com.mojang.renderpearl.backend.opengl.GlStateManager.BLEND_ENABLE[0];
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
         return GlStateManager.BLEND$v26_2[0].mode.enabled;
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29
            ? GlStateManager.BLEND$v1_21_5.mode.enabled
            : com.mojang.blaze3d.platform.GlStateManager.BLEND.mode.enabled;
      }
   }

   public void CIRROCCORCCHRHRORCHRRCOOIOOHCO() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 8) {
         RenderSystem.enableAlphaTest$v1_16_1();
      }
   }

   public void OHRRCCHHRHRRORRCHRCOCRHOIIHIOH() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 8) {
         RenderSystem.disableAlphaTest$v1_16_1();
      }
   }

   public boolean IHHORRCRRCOICCOHOIHCIRIRICIHOR() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 7 ? com.mojang.blaze3d.platform.GlStateManager.ALPHA_TEST$v1_16_1.mode.enabled : true;
   }

   public void RRCIOROCOCRHRICOIHHIIOIHCIIOHH() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 28) {
         RenderSystem.enableDepthTest$v1_16_1();
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 39) {
         GlStateManager._enableDepthTest();
      }
   }

   public void OIIICRHCOCIOCRHHRICCIOHCHHOIHH() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 28) {
         RenderSystem.disableDepthTest$v1_16_1();
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 39) {
         GlStateManager._disableDepthTest();
      }
   }

   public boolean RRHOOIORIOHHHICRHICICHRHOOHORC() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         return com.mojang.renderpearl.backend.opengl.GlStateManager.DEPTH.mode.enabled;
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29
            ? GlStateManager.DEPTH.mode.enabled
            : com.mojang.blaze3d.platform.GlStateManager.DEPTH.mode.enabled;
      }
   }

   public void CCIHOHRHHCOCCHIHCRHORHHOHHIIRI() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 28) {
         RenderSystem.enableCull$v1_16_1();
      }
   }

   public void CCOCCHRCRIOOROROHIHHICHHCIHCII() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 28) {
         RenderSystem.disableCull$v1_16_1();
      }
   }

   public boolean RIRRRHCRIRHOORIOOIRIRHCHIHICIR() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         return com.mojang.renderpearl.backend.opengl.GlStateManager.CULL.enable.enabled;
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29
            ? GlStateManager.CULL.enable.enabled
            : com.mojang.blaze3d.platform.GlStateManager.CULL.enable.enabled;
      }
   }

   public void CRCRIIOIRHIRHRIIIHOHHIRIICOIHC() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 8) {
         RenderSystem.enableRescaleNormal$v1_16_1();
      }
   }

   public void RCHRICHRCRRCICIIRRCICICHOHOROR() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 8) {
         RenderSystem.disableRescaleNormal$v1_16_1();
      }
   }

   public boolean OCCOIHIHHRRCOOIIRCRRCRHHHRCROO() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 8 ? com.mojang.blaze3d.platform.GlStateManager.RESCALE_NORMAL$v1_16_1.enabled : false;
   }

   public void OOHCCIHCOHROHIOICICHCICRIOHRIO() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 28) {
         RenderSystem.enablePolygonOffset$v1_16_1();
      }
   }

   public void HRCHCICRCROOIORCOCHIRCOOCOHCOR() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 28) {
         RenderSystem.disablePolygonOffset$v1_16_1();
      }
   }

   public boolean OHRHRCORHICHIOIRHHCHCHRHHCHRHI() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         return com.mojang.renderpearl.backend.opengl.GlStateManager.POLY_OFFSET.fill.enabled;
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29
            ? GlStateManager.POLY_OFFSET.fill.enabled
            : com.mojang.blaze3d.platform.GlStateManager.POLY_OFFSET.fill.enabled;
      }
   }

   public void OROIHROHIRIOOOCCICOOOICHRCOCHI(float var1, float var2) {
      GL11.glPolygonOffset(var1, var2);
   }

   public void ORHIICHHOORORCHROCCICIIICCRHHI(int var1, int var2, int var3, int var4) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 28) {
         RenderSystem.viewport$v1_16_1(var1, var2, var3, var4);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 39) {
         GlStateManager._viewport(0, 0, var3, var4);
      } else {
         com.mojang.renderpearl.backend.opengl.GlStateManager._viewport(0, 0, var3, var4);
      }
   }

   public void bridge$loadIdentity() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
            RenderSystem.modelViewStack$v1_20_5.identity();
         } else {
            RenderSystem.modelViewStack$v1_17_0.setIdentity$v1_17_0();
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 25) {
            RenderSystem.applyModelViewMatrix$v1_17_0();
         }
      } else {
         RenderSystem.loadIdentity$v1_16_1();
      }
   }

   public void OROHCOIHOCICHCRROIIIOHOHCOIHCC() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 8) {
         RenderSystem.enableColorMaterial$v1_16_1();
      }
   }

   public void RRCCOOCOOIIOHCIIOROOICICRRRCHH() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 8) {
         RenderSystem.disableColorMaterial$v1_16_1();
      }
   }

   public boolean CIIHHIICIOIROIIIORHICHHCOHIRRH() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 8 ? com.mojang.blaze3d.platform.GlStateManager.COLOR_MATERIAL$v1_16_1.enable.enabled : false;
   }

   public void HHCOIIRRIHCRORHHOIOOCHHHCHCCRH(int var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 28) {
         RenderSystem.activeTexture$v1_16_1(var1);
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
            RHCRHHIIIRCCHRRCIHHHHCIRRCHRII = var1;
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 39) {
         GlStateManager._activeTexture(var1);
      } else {
         com.mojang.renderpearl.backend.opengl.GlStateManager._activeTexture(var1);
      }
   }

   public void CCCRIROROCORHRRIIOCIOHRCROIOHH(double var1, double var3, double var5, double var7, double var9, double var11) {
      Matrix4f var13 = new Matrix4f();
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
         boolean var14 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40
            ? RenderSystem.getDevice$v26_3().getDeviceInfo().isZZeroToOne()
            : RenderSystem.getDevice$v26_1().getDeviceInfo$v26_2().isZZeroToOne();
         var13.setOrtho((float)var1, (float)var3, (float)var5, (float)var7, (float)var9, (float)var11, var14);
      } else {
         var13.setOrtho((float)var1, (float)var3, (float)var5, (float)var7, (float)var9, (float)var11);
      }

      CIHROOHRCHRHHHHROHIIOIRHCRROCR.CCIHICICOHIRORCCIOCHOOCIIOCIOO.set(var13);
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
            GameRenderer var15 = Minecraft.getInstance().gameRenderer;
            RenderSystem.setProjectionMatrix$v26_3(var15.levelProjectionMatrixBuffer$v26_1.getBuffer$v26_3(var13), ProjectionType.ORTHOGRAPHIC);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
            GameRenderer var16 = Minecraft.getInstance().gameRenderer;
            RenderSystem.setProjectionMatrix$v1_21_6(var16.levelProjectionMatrixBuffer$v26_1.getBuffer$v26_1(var13), ProjectionType.ORTHOGRAPHIC);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
            GameRenderer var17 = Minecraft.getInstance().gameRenderer;
            RenderSystem.setProjectionMatrix$v1_21_6(var17.levelProjectionMatrixBuffer$v1_21_6.getBuffer(var13), ProjectionType.ORTHOGRAPHIC);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
            RenderSystem.setProjectionMatrix$v1_21_2(var13, ProjectionType.ORTHOGRAPHIC);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 17) {
            RenderSystem.setProjectionMatrix$v1_20_0(var13, VertexSorting.ORTHOGRAPHIC_Z);
         } else {
            RenderSystem.setProjectionMatrix$v1_19_3(var13);
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         com.mojang.math.Matrix4f var18 = com.mojang.math.Matrix4f.orthographic$v1_17_0(
            (float)var1, (float)var3, (float)var7, (float)var5, (float)var9, (float)var11
         );
         RenderSystem.setProjectionMatrix$v1_17_0(var18);
      } else {
         RenderSystem.ortho$v1_16_1(var1, var3, var5, var7, var9, var11);
      }
   }

   public void CCOOIOIOOIOOOIIOOHIHHIRHHHIIOC() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 8) {
         RenderSystem.enableFog$v1_16_1();
      }
   }

   public void RORRIOCHRCCIIRHOHHCIOOHCORRIRR() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 8) {
         RenderSystem.disableFog$v1_16_1();
      }
   }

   public void CIHOHRHCCIIHROIICOIICCHCHRHHOH(float var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 8) {
         RenderSystem.fogDensity$v1_16_1(var1);
      }
   }

   public float ROHIORHHOICIOCCRIIHICRIHOROCOH() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         return RHCIRCIHHHIORORHORCHCOIHCRHRHR.CHCHHCHROHRCRICRRRHCCHHROROHII.renderDistanceStart;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
         return RenderSystem.getShaderFog$v1_21_2().start;
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8
            ? RenderSystem.getShaderFogStart$v1_17_0()
            : com.mojang.blaze3d.platform.GlStateManager.FOG$v1_16_1.start;
      }
   }

   public float RRCOCCHIIOCCOCOIICHHRICHIROCRO() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         float var1 = RHCIRCIHHHIORORHORCHCOIHCRHRHR.CHCHHCHROHRCRICRRRHCCHHROROHII.environmentalEnd;
         return var1 > 0.0F ? var1 : Float.MAX_VALUE;
      } else {
         return Float.MAX_VALUE;
      }
   }

   public float CCROHIIIOCOIHRCCOOCCIRRHICIHHC() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         return RHCIRCIHHHIORORHORCHCOIHCRHRHR.CHCHHCHROHRCRICRRRHCCHHROROHII.renderDistanceEnd;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
         return RenderSystem.getShaderFog$v1_21_2().end;
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8
            ? RenderSystem.getShaderFogEnd$v1_17_0()
            : com.mojang.blaze3d.platform.GlStateManager.FOG$v1_16_1.end;
      }
   }

   public void CCCRIROROCORHRRIIOCIOHRCROIOHH(float var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 30) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
            ((CRROROCORRCIRRHIIORHICIRIHICIH)RenderSystem.getShaderFog$v1_21_2()).bridge$setStart(var1);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
            RenderSystem.setShaderFogStart$v1_17_0(var1);
         } else {
            RenderSystem.fogStart$v1_16_1(var1);
         }
      }
   }

   public float[] CCHCHROIIHCHRRHOCCROCCRROIRORR() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         Vector4f var2 = RHCIRCIHHHIORORHORCHCOIHCRHRHR.HHRCOCOHCCIOCRIIIHCRICCCROCHOR;
         return new float[]{var2.x, var2.y, var2.z, var2.w};
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
         FogParameters var1 = RenderSystem.getShaderFog$v1_21_2();
         return new float[]{var1.red, var1.green, var1.blue, var1.alpha};
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         return RenderSystem.getShaderFogColor$v1_17_0();
      } else {
         throw new UnsupportedOperationException();
      }
   }

   public void RCOORCCHCORROOCRICIICHHOIOROOI(float var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 30) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
            ((CRROROCORRCIRRHIIORHICIRIHICIH)RenderSystem.getShaderFog$v1_21_2()).bridge$setEnd(var1);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
            RenderSystem.setShaderFogEnd$v1_17_0(var1);
         } else {
            RenderSystem.fogEnd$v1_16_1(var1);
         }
      }
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(FloatBuffer var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
            RenderSystem.getModelViewStack$v1_20_5().mul(new Matrix4f(var1));
         } else {
            RenderSystem.getModelViewStack$v1_17_0().mulPoseMatrix$v1_19_3(new Matrix4f(var1));
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 25) {
            RenderSystem.applyModelViewMatrix$v1_17_0();
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         com.mojang.math.Matrix4f var2 = new com.mojang.math.Matrix4f();
         var2.load$v1_17_0(var1);
         RenderSystem.getModelViewStack$v1_17_0().mulPoseMatrix$v1_17_0(var2);
         RenderSystem.applyModelViewMatrix$v1_17_0();
      } else {
         GL11.glMultMatrixf(var1);
      }
   }

   public void RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(float var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         throw new UnsupportedOperationException("Cannot call glLineWidth on the core profile!");
      } else {
         GL11.glLineWidth(var1);
      }
   }

   public void CRROROCORRCIRRHIIORHICIRIHICIH(boolean var1) {
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(int var1, int var2, FloatBuffer var3) {
      switch (var2) {
         case 2:
            GL20.glUniformMatrix2fv(var1, false, var3);
            break;
         case 3:
            GL20.glUniformMatrix3fv(var1, false, var3);
            break;
         case 4:
            GL20.glUniformMatrix4fv(var1, false, var3);
      }
   }

   public void CRROROCORRCIRRHIIORHICIRIHICIH(float var1, float var2, float var3, float var4) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
         Matrix4f var5 = new Matrix4f().perspective((float)Math.toRadians((double)var1), var2, var3, var4);
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
            GameRenderer var6 = Minecraft.getInstance().gameRenderer;
            RenderSystem.setProjectionMatrix$v26_3(var6.levelProjectionMatrixBuffer$v26_1.getBuffer$v26_3(var5), ProjectionType.ORTHOGRAPHIC);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
            GameRenderer var7 = Minecraft.getInstance().gameRenderer;
            RenderSystem.setProjectionMatrix$v1_21_6(var7.levelProjectionMatrixBuffer$v26_1.getBuffer$v26_1(var5), ProjectionType.ORTHOGRAPHIC);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
            GameRenderer var8 = Minecraft.getInstance().gameRenderer;
            RenderSystem.setProjectionMatrix$v1_21_6(var8.levelProjectionMatrixBuffer$v1_21_6.getBuffer(var5), ProjectionType.PERSPECTIVE);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
            RenderSystem.setProjectionMatrix$v1_21_2(var5, RenderSystem.getProjectionType$v1_21_2());
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 17) {
            RenderSystem.setProjectionMatrix$v1_20_0(var5, RenderSystem.getVertexSorting$v1_20_0());
         } else {
            RenderSystem.setProjectionMatrix$v1_19_3(var5);
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         RenderSystem.setProjectionMatrix$v1_17_0(com.mojang.math.Matrix4f.perspective((double)var1, var2, var3, var4));
      } else {
         RenderSystem.multMatrix$v1_16_1(com.mojang.math.Matrix4f.perspective((double)var1, var2, var3, var4));
      }
   }

   public void RORCHCRHRCIRHCHROIRCOCCICRHOIR(float var1, float var2, float var3, float var4) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
         Matrix4f var5 = new Matrix4f().perspective((float)Math.toRadians((double)var1), var2, var3, var4);
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
            RenderSystem.modelViewStack$v1_20_5.mul(var5);
         } else {
            RenderSystem.modelViewStack$v1_17_0.mulPoseMatrix$v1_19_3(var5);
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 25) {
            RenderSystem.applyModelViewMatrix$v1_17_0();
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         RenderSystem.modelViewStack$v1_17_0.mulPoseMatrix$v1_17_0(com.mojang.math.Matrix4f.perspective((double)var1, var2, var3, var4));
         RenderSystem.applyModelViewMatrix$v1_17_0();
      } else {
         RenderSystem.multMatrix$v1_16_1(com.mojang.math.Matrix4f.perspective((double)var1, var2, var3, var4));
      }
   }

   public void OROIHROHIRIOOOCCICOOOICHRCOCHI(float var1, float var2, float var3, FloatBuffer var4, FloatBuffer var5, IntBuffer var6, FloatBuffer var7) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI(
         var1, var2, var3, var4, var5, var6, var7
      );
   }

   public CCCRIROROCORHRRIIOCIOHRCROIOHH HOOCCCCCHCRIIRRIROORHRIRCCIHRI() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         return (CCCRIROROCORHRRIIOCIOHRCROIOHH)RenderSystem.modelViewStack$v1_20_5;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         return (CCCRIROROCORHRRIIOCIOHRCROIOHH)RenderSystem.modelViewStack$v1_17_0;
      } else {
         throw new UnsupportedOperationException();
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI HCOOIHRCCIHORICICOHOHCHRRICRII() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)RenderSystem.modelViewStack$v1_20_5;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)RenderSystem.getModelViewMatrix$v1_19_3();
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)RenderSystem.modelViewMatrix$v1_17_0;
      } else {
         throw new UnsupportedOperationException();
      }
   }

   public void IHRCCHCOHHOIIIIHRICHOHHHCRIHRI() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8 && OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 25) {
         RenderSystem.applyModelViewMatrix$v1_17_0();
      }
   }

   public void OIROIHHCRHHOIOCOHHCCIIHHRRHRHO() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         RenderSystem.backupProjectionMatrix$v1_17_0();
      }
   }

   public void IOICRRHIHRRIRICCOROCRRRHIICIIO() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         RenderSystem.restoreProjectionMatrix$v1_17_0();
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI CIICOCRCHIHICCCCOOIOOCRIRHCOIO() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 14) {
            return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)RenderSystem.getProjectionMatrix$v1_17_0();
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 29) {
            return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)RenderSystem.getProjectionMatrix$v1_19_3();
         }
      }

      throw new UnsupportedOperationException();
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var1,
      @Nullable com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH var2
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
         Matrix4f var3 = (Matrix4f)var1;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 17) {
            if (var2 == null) {
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
                  if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 29) {
                     RenderSystem.setProjectionMatrix$v1_21_2(var3, RenderSystem.getProjectionType$v1_21_2());
                  }
               } else {
                  RenderSystem.setProjectionMatrix$v1_20_0(var3, RenderSystem.getVertexSorting$v1_20_0());
               }
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 29) {
                  RenderSystem.setProjectionMatrix$v1_21_2(var3, this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2));
               }
            } else {
               RenderSystem.setProjectionMatrix$v1_20_0(var3, RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI(var2));
            }
         } else {
            RenderSystem.setProjectionMatrix$v1_19_3(var3);
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         RenderSystem.setProjectionMatrix$v1_17_0((com.mojang.math.Matrix4f)var1);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26
   )
   private ProjectionType RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH var1
   ) {
      return switch (var1) {
         case DISTANCE_TO_ORIGIN -> ProjectionType.PERSPECTIVE;
         case ORTHOGRAPHIC_Z -> ProjectionType.ORTHOGRAPHIC;
         default -> throw new IncompatibleClassChangeError();
      };
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 25
   )
   public void RORCHCRHRCIRHCHROIRCOCCICRHOIR(boolean var1) {
      IOOHRIHCHRIRCHCROCICIROICHCOHI = var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 25
   )
   public boolean IROCIOHCICHOOIROOHHOHHRHHORHIC() {
      return IOOHRIHCHRIRCHCROCICIROICHCOHI;
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var1
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 8) {
         RenderSystem.multMatrix$v1_16_1((com.mojang.math.Matrix4f)var1);
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1, float var2, boolean var3
   ) {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI)(OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION
            >= 7
         ? new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var1.OCIIRCIIRRIOCCHRHIICIIOROHCOCO(),
            var3
               ? RCOORCCHCORROOCRICIICHHOIOROOI.IOIRRRRHHROCRCCROIIRCCCOROOCIO.get(var2)
               : RCOORCCHCORROOCRICIICHHOIOROOI.HHOOCICCRHORHCCHHRHOCIOIHCOOHC.get(var2),
            var2
         )
         : new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CCCRIROROCORHRRIIOCIOHRCROIOHH(
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.HOHCICRCRCCOIHRHIRCRROIORCCHII()
               .ROIOIHCIRICCCROIORHRCHCROHCIHR(),
            var2
         ));
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI IHCOHCICCORIIRCIRIORIICICHOIRC(
      float var1, float var2, float var3, float var4
   ) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15
         ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)new Matrix4f()
            .perspective((float)Math.toRadians((double)var1), var2, var3, var4)
         : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)com.mojang.math.Matrix4f.perspective(
            (double)var1, var2, var3, var4
         );
   }

   public void RCIRIOHCCOHCHIHOHIORCIIRCCIIOH(int var1) {
      GL11.glCallList(var1);
   }

   public void RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(int var1, int var2) {
      GL11.glDeleteLists(var1, var2);
   }

   public boolean CHRICCIOIHHIIHIRCOOOCCCIROCCHR() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 39) {
         return false;
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40
            ? ((FrontendGpuDevice)RenderSystem.getDevice$v26_3()).backend instanceof VulkanDevice
            : RenderSystem.getDevice$v26_1().backend instanceof com.mojang.blaze3d.vulkan.VulkanDevice;
      }
   }

   @Nullable
   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      @NotNull HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var1,
      Consumer<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI> var2,
      boolean var3
   ) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.ORHIICHHOORORCHROCCICIIICCRHHI var5 = var1.bridge$getVertexFormat();
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI var6 = var1.bridge$getVertexFormatMode();
      BufferBuilder var4;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         var4 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HRRCIIICROHOCCIROHORHCIOCRIRHC()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI(var6), (VertexFormat)var5);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 39) {
         var4 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HRRCIIICROHOCCIROHORHCIOCRIRHC()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI(var6), (com.mojang.blaze3d.vertex.VertexFormat)var5);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24) {
         var4 = Tesselator.getInstance()
            .begin$v1_21_0(RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var6), (com.mojang.blaze3d.vertex.VertexFormat)var5);
      } else {
         var4 = Tesselator.getInstance().getBuilder$v1_16_1();
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
            var4.begin$v1_17_0(RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var6), (com.mojang.blaze3d.vertex.VertexFormat)var5);
         } else {
            var4.begin$v1_16_1(var6.getGLMode(false), (com.mojang.blaze3d.vertex.VertexFormat)var5);
         }
      }

      var2.accept(
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI)var4
      );
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var20 = null;
         int var8 = 0;
         Object var9 = null;
         Object var10 = null;

         try {
            MeshData var11 = var4.buildOrThrow$v1_21_0();

            try {
               var11.sortQuads(var4.buffer$v1_21_0, VertexSorting.DISTANCE_TO_ORIGIN);
               DrawState var12 = var11.drawState();
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
                  var20 = RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var12.indexType$v26_3());
               } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 39) {
                  var20 = RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var12.indexType$v26_2());
               } else {
                  var20 = RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var12.indexType$v1_21_0());
               }

               int var13 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.USAGE_VERTEX;
               if (var3 && this.OCOOORRIHIOIOCHHIRHORHCCHCIHHO().map(var0 -> var0 instanceof RROHRHCCHOHRRRCIOHHIICIRHRICCC).orElse(false)) {
                  var13 |= com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.STORAGE_BUFFER
                     .mask;
               }

               var8 = var12.indexCount();
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
                  GpuDevice var14 = RenderSystem.getDevice$v26_3();
                  if (var11.indexBuffer() != null) {
                     var9 = var14.createBuffer(
                        () -> "Recorded IBO",
                        com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.USAGE_INDEX
                           | com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.USAGE_COPY_DST,
                        var11.indexBuffer()
                     );
                  }

                  var10 = var14.createBuffer(() -> "Recorded VBO", var13, var11.vertexBuffer());
               } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
                  GpuDevice_v26_1 var21 = RenderSystem.getDevice$v26_1();
                  if (var11.indexBuffer() != null) {
                     var9 = var21.createBuffer(
                        () -> "Recorded IBO",
                        com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.USAGE_INDEX
                           | com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.USAGE_COPY_DST,
                        var11.indexBuffer()
                     );
                  }

                  var10 = var21.createBuffer(() -> "Recorded VBO", var13, var11.vertexBuffer());
               } else {
                  GpuDevice_v1_21_5 var22 = RenderSystem.getDevice$v1_21_5();
                  if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
                     if (var11.indexBuffer() != null) {
                        var9 = var22.createBuffer$v1_21_6(
                           () -> "Recorded IBO",
                           com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.USAGE_INDEX
                              | com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.USAGE_COPY_DST,
                           var11.indexBuffer()
                        );
                     }

                     var10 = var22.createBuffer$v1_21_6(
                        () -> "Recorded VBO",
                        com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.USAGE_VERTEX,
                        var11.vertexBuffer()
                     );
                  } else {
                     if (var11.indexBuffer() != null) {
                        var9 = var22.createBuffer$v1_21_5(() -> "Recorded IBO", BufferType.INDICES, BufferUsage.DYNAMIC_WRITE, var11.indexBuffer());
                     }

                     var10 = var22.createBuffer$v1_21_5(() -> "Recorded VBO", BufferType.VERTICES, BufferUsage.DYNAMIC_WRITE, var11.vertexBuffer());
                  }
               }
            } catch (Throwable var18) {
               if (var11 != null) {
                  try {
                     var11.close();
                  } catch (Throwable var17) {
                     var18.addSuppressed(var17);
                  }
               }

               throw var18;
            }

            if (var11 != null) {
               var11.close();
            }
         } catch (Exception var19) {
            if (var9 != null) {
               try {
                  var9.close();
               } catch (Exception var16) {
               }
            }

            if (var10 != null) {
               try {
                  var10.close();
               } catch (Exception var15) {
               }
            }
         }

         return new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI(
            (AutoCloseable)var10, (AutoCloseable)var9, var1, var20, var8
         );
      } else {
         VertexBuffer var7;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
            var7 = new VertexBuffer(BufferUsage.STATIC_WRITE);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 17) {
            var7 = new VertexBuffer(Usage.STATIC);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
            var7 = new VertexBuffer();
         } else {
            var7 = new VertexBuffer((com.mojang.blaze3d.vertex.VertexFormat)var5);
         }

         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8
            ? this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI)var7,
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var4,
               true,
               var1,
               false
            )
            : this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI)var7,
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var4,
               false,
               var1
            );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 23
   )
   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1,
      @Nullable com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH var2,
      @Nullable org.joml.Vector3f var3
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 17) {
         if (var3 != null) {
            ((BufferBuilder)var1).setQuadSorting$v1_20_0(VertexSorting.byDistance(var3.x, var3.y, var3.z));
         } else {
            VertexSorting var4;
            if (var2 == null) {
               var4 = RenderSystem.getVertexSorting$v1_20_0();
            } else {
               var4 = this.OROIHROHIRIOOOCCICOOOICHRCOCHI(var2);
            }

            ((BufferBuilder)var1).setQuadSorting$v1_20_0(var4);
         }
      } else {
         if (var3 == null) {
            var3 = new org.joml.Vector3f(0.0F, 0.0F, 0.0F);
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
            ((BufferBuilder)var1).setQuadSortOrigin$v1_17_0(var3.x, var3.y, var3.z);
         } else {
            ((BufferBuilder)var1).sortQuads$v1_16_1(var3.x, var3.y, var3.z);
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17
   )
   @Unique
   private VertexSorting OROIHROHIRIOOOCCICOOOICHRCOCHI(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH var1
   ) {
      return switch (var1) {
         case DISTANCE_TO_ORIGIN -> VertexSorting.DISTANCE_TO_ORIGIN;
         case ORTHOGRAPHIC_Z -> VertexSorting.ORTHOGRAPHIC_Z;
         default -> throw new IncompatibleClassChangeError();
      };
   }

   @Nullable
   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2,
      boolean var3,
      HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var4
   ) {
      return this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var2, var3, var4, true);
   }

   @Unique
   @Nullable
   private com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2,
      boolean var3,
      HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var4,
      boolean var5
   ) {
      BufferBuilder var6 = (BufferBuilder)var2;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8 && var3) {
         int var15 = var6.vertices;
         ByteBuffer var16;
         ByteBuffer var17;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24) {
            MeshData var10 = ((BufferBuilder)var2).build$v1_21_0();
            if (var10 == null) {
               var1.bridge$close();
               return null;
            }

            var1.bridge$bind();
            var10.sortQuads(var6.buffer$v1_21_0, VertexSorting.DISTANCE_TO_ORIGIN);
            var16 = var10.vertexBuffer();
            var17 = var10.indexBuffer();
            var1.bridge$uploadWithBuffers(var10, var16, var17, var4);
            var1.bridge$unbind();
         } else {
            this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, null, null);
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12) {
               var1.bridge$bind();
               RenderedBuffer var18 = ((BufferBuilder)var2).end$v1_19_pre();
               var16 = var18.vertexBuffer();
               var17 = var18.indexBuffer();
               var1.bridge$uploadWithBuffers(var18, var16, var17, var4);
               var1.bridge$unbind();
            } else {
               var6.end$v1_16_1();
               Pair var19 = var6.popNextBuffer$v1_16_1();
               com.mojang.blaze3d.vertex.BufferBuilder.DrawState var11 = (com.mojang.blaze3d.vertex.BufferBuilder.DrawState)var19.getFirst();
               ByteBuffer var12 = (ByteBuffer)var19.getSecond();
               var16 = var12.slice(0, var11.vertexBufferSize$v1_17_0()).order(ByteOrder.nativeOrder());
               int var13 = var11.bufferSize$v1_17_0() - var11.vertexBufferSize$v1_17_0();
               var17 = var12.slice(var11.vertexBufferSize$v1_17_0(), var13).order(ByteOrder.nativeOrder());
               var1.bridge$uploadWithBuffers(var19.getFirst(), (ByteBuffer)var19.getSecond(), null, var4);
            }
         }

         if (var5 && var16 != null && var17 != null) {
            ByteBuffer var20 = MemoryUtil.memAlloc(var17.remaining());
            MemoryUtil.memCopy(var17, var20);
            var1 = new com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI)var1,
               var16,
               var20,
               var15
            );
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         MeshData var7 = ((BufferBuilder)var2).build$v1_21_0();
         if (var7 == null) {
            var1.bridge$close();
            return null;
         }

         ByteBuffer var8 = var7.vertexBuffer();
         ByteBuffer var9 = var7.indexBuffer();
         var1.bridge$uploadWithBuffers(var7, var8, var9, var4);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24) {
         MeshData var14 = ((BufferBuilder)var2).build$v1_21_0();
         if (var14 == null) {
            var1.bridge$close();
            return null;
         }

         var1.bridge$bind();
         ((VertexBuffer)var1).upload$v1_21_0(var14);
         var1.bridge$unbind();
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12) {
         var1.bridge$bind();
         ((VertexBuffer)var1).upload$v1_19_pre(((BufferBuilder)var2).end$v1_19_pre());
         var1.bridge$unbind();
      } else {
         var6.end$v1_16_1();
         ((VertexBuffer)var1).upload$v1_16_1(var6);
      }

      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI)var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var1,
      List<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR> var2
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29
         && com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.TURBO_MULTIDRAW_BAKED
            .isEnabled()) {
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
            var1, var2
         );
      } else {
         super.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var2);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 29
   )
   public org.joml.Vector3f[] RHCICHCRRHCCCRHCHOHIROICRIIHOR() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
         return RenderSystem.shaderLightDirections$v1_19_3;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         Vector3f[] var1 = RenderSystem.shaderLightDirections$v1_17_0;
         Vector3f var2 = var1[0];
         Vector3f var3 = var1[1];
         return new org.joml.Vector3f[]{new org.joml.Vector3f(var2.x, var2.y, var2.z), new org.joml.Vector3f(var3.x, var3.y, var3.z)};
      } else {
         return new org.joml.Vector3f[0];
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 29
   )
   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(org.joml.Vector3f var1, org.joml.Vector3f var2) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
         RenderSystem.setShaderLights$v1_19_3(new org.joml.Vector3f(var1.x, var1.y, var1.z), new org.joml.Vector3f(var2.x, var2.y, var2.z));
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         RenderSystem.setShaderLights$v1_17_0(new Vector3f(var1.x, var1.y, var1.z), new Vector3f(var2.x, var2.y, var2.z));
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI RCOORCHCROCIROHRRRORHHCHOCRROI() {
      if (RIIORRRCOHOIIHIOIRCIOICHRCCORR != null) {
         return RIIORRRCOHOIIHIOIRCIOICHRCCORR;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         GpuDevice var11 = RenderSystem.getDevice$v26_3();
         DeviceInfo var15 = var11.getDeviceInfo();
         String var19 = var15.vendorName();
         String var23 = var15.backendName();
         String var27 = var15.driverInfo();
         String var30 = var15.name();
         int var31 = var15.limits().maxTextureSize();
         return RIIORRRCOHOIIHIOIRCIOICHRCCORR = new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI(
            var19, var23, var27, var30, var31
         );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 39) {
         GpuDevice_v26_1 var10 = RenderSystem.getDevice$v26_1();
         com.mojang.blaze3d.systems.DeviceInfo var14 = var10.getDeviceInfo$v26_2();
         String var18 = var14.vendorName();
         String var22 = var14.backendName();
         String var26 = var14.driverInfo();
         String var29 = var14.name();
         int var7 = var14.limits().maxTextureSize();
         return RIIORRRCOHOIIHIOIRCIOICHRCCORR = new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI(
            var18, var22, var26, var29, var7
         );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         GpuDevice_v26_1 var9 = RenderSystem.getDevice$v26_1();
         String var13 = var9.getVendor$v26_1();
         String var17 = var9.getBackendName$v26_1();
         String var21 = var9.getVersion$v26_1();
         String var25 = var9.getRenderer$v26_1();
         int var28 = var9.getMaxTextureSize$v26_1();
         return RIIORRRCOHOIIHIOIRCIOICHRCCORR = new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI(
            var13, var17, var21, var25, var28
         );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         GpuDevice_v1_21_5 var8 = RenderSystem.getDevice$v1_21_5();
         String var12 = var8.getVendor();
         String var16 = var8.getBackendName();
         String var20 = var8.getVersion();
         String var24 = var8.getRenderer();
         int var6 = var8.getMaxTextureSize();
         return RIIORRRCOHOIIHIOIRCIOICHRCCORR = new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI(
            var12, var16, var20, var24, var6
         );
      } else {
         String var1 = com.mojang.blaze3d.platform.GlStateManager._getString(7936);
         String var2 = "OpenGL";
         String var3 = com.mojang.blaze3d.platform.GlStateManager._getString(7938);
         String var4 = com.mojang.blaze3d.platform.GlStateManager._getString(7937);
         int var5 = GL11.glGetInteger(3379);
         return RIIORRRCOHOIIHIOIRCIOICHRCCORR = new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI(
            var1, var2, var3, var4, var5
         );
      }
   }

   public int CICIROOICOOIORHHICOROOCOHOHHHH() {
      return 0;
   }

   public void HRHRHOIHHCROROIOIRHOCRRIROCIRH(int var1) {
   }

   public void IIRRCOIICHHCIOHHOOIOHIHIHHCHCR(int var1) {
   }

   public void CRRCORCHIOCRROCCCHRORCOORCCRCI(int var1, int var2) {
      GL15.glBindBuffer(var1, var2);
   }

   public void CCCRIROROCORHRRIIOCIOHRCROIOHH(int var1, int var2, int var3) {
      GL15.glBufferData(var1, (long)var2, var3);
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(int var1, ByteBuffer var2, int var3) {
      GL15.glBufferData(var1, var2, var3);
   }

   public int RRCORCHCOCRHRRRIORIHHHCIRRIHRC() {
      return GL15.glGenBuffers();
   }

   public void RCCCHRHIHROOHROIIOOHRCCOHHHOHC() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8 && OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 28) {
         BufferUploader.reset$v1_17_0();
      }
   }

   public void IHCOHCICCORIIRCIRIORIICICHOIRC(boolean var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         RenderSystem.scissorStateForRenderTypeDraws$v1_21_6.enabled = var1;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         RenderSystem.SCISSOR_STATE$v1_21_5.enabled = var1;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 7) {
         if (var1) {
            com.mojang.blaze3d.platform.GlStateManager._enableScissorTest$v1_16_5();
         } else {
            com.mojang.blaze3d.platform.GlStateManager._disableScissorTest$v1_16_5();
         }
      } else if (var1) {
         GL11.glEnable(3089);
      } else {
         GL11.glDisable(3089);
      }
   }

   public void CIHOHRHCCIIHROIICOIICCHCHRHHOH(int var1, int var2, int var3, int var4) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         boolean var5 = RenderSystem.scissorStateForRenderTypeDraws$v1_21_6.enabled;
         RenderSystem.scissorStateForRenderTypeDraws$v1_21_6.enable(var1, var2, var3, var4);
         RenderSystem.scissorStateForRenderTypeDraws$v1_21_6.enabled = var5;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         boolean var6 = RenderSystem.SCISSOR_STATE$v1_21_5.enabled;
         RenderSystem.SCISSOR_STATE$v1_21_5.enable(var1, var2, var3, var4);
         RenderSystem.SCISSOR_STATE$v1_21_5.enabled = var6;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 7) {
         com.mojang.blaze3d.platform.GlStateManager._scissorBox$v1_16_5(var1, var2, var3, var4);
      } else {
         GL11.glScissor(var1, var2, var3, var4);
      }
   }

   public Optional<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI> OCOOORRIHIOIOCHHIRHORHCCHCIHHO() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         GpuDeviceBackend var1 = ((FrontendGpuDevice)RenderSystem.getDevice$v26_3()).backend;
         if (var1 instanceof VulkanDevice) {
            if (RROHRHCCHOHRRRCIOHHIICIRHRICCC.ORICOIIIICHHOOHHOIHICIHOOIORCI == null) {
               RROHRHCCHOHRRRCIOHHIICIRHRICCC.ORICOIIIICHHOOHHOIHICIHOOIORCI = new RROHRHCCHOHRRRCIOHHIICIRHRICCC();
            }

            return Optional.of(RROHRHCCHOHRRRCIOHHIICIRHRICCC.ORICOIIIICHHOOHHOIHICIHOOIORCI);
         }

         if (var1 instanceof GlDevice) {
            return this.HHCIHIRHICRIRCRROCOHIICIRCOOIO();
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 39 && RenderSystem.getDevice$v26_1().backend instanceof com.mojang.blaze3d.vulkan.VulkanDevice) {
            if (RROHRHCCHOHRRRCIOHHIICIRHRICCC.ORICOIIIICHHOOHHOIHICIHOOIORCI == null) {
               RROHRHCCHOHRRRCIOHHIICIRHRICCC.ORICOIIIICHHOOHHOIHICIHOOIORCI = new RROHRHCCHOHRRRCIOHHIICIRHRICCC();
            }

            return Optional.of(RROHRHCCHOHRRRCIOHHIICIRHRICCC.ORICOIIIICHHOOHHOIHICIHOOIORCI);
         }

         if (RenderSystem.getDevice$v26_1().backend instanceof com.mojang.blaze3d.opengl.GlDevice) {
            return this.HHCIHIRHICRIRCRROCOHIICIRCOOIO();
         }
      } else {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 29) {
            return this.HHCIHIRHICRIRCRROCOHIICIRCOOIO();
         }

         if (RenderSystem.getDevice$v1_21_5() instanceof com.mojang.blaze3d.opengl.GlDevice) {
            return this.HHCIHIRHICRIRCRROCOHIICIRCOOIO();
         }
      }

      return Optional.empty();
   }

   private Optional<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI> HHCIHIRHICRIRCRROCOHIICIRCOOIO() {
      if (CIHCCCICCIHOORHHIIORCHICRIROCI.IOIIIOROIOOORCIIRCICCIOROIHIHC != null) {
         return Optional.of(CIHCCCICCIHOORHHIIORCHICRIROCI.IOIIIOROIOOORCIIRCICCIOROIHIHC);
      } else if (CIHCCCICCIHOORHHIIORCHICRIROCI.IRHHHCCCHHCRRCHCRCOIICICOHCRCC()) {
         CIHCCCICCIHOORHHIIORCHICRIROCI.IOIIIOROIOOORCIIRCICCIOROIHIHC = new CIHCCCICCIHOORHHIIORCHICRIROCI();
         return Optional.of(CIHCCCICCIHOORHHIIORCHICRIROCI.IOIIIOROIOOORCIIRCICCIOROIHIHC);
      } else {
         return Optional.empty();
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      String var1,
      long var2,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR... var4
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         int var12 = 0;

         for (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var21 : var4) {
            var12 |= switch (var21) {
               case INDEX -> 64;
               case VERTEX -> 32;
               case UNIFORM -> 128;
               case STORAGE_BUFFER -> com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.STORAGE_BUFFER
               .mask;
               case COPY_SRC -> 16;
               case COPY_DST -> 8;
               case INDIRECT -> 512;
               default -> throw new IncompatibleClassChangeError();
            };
         }

         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)RenderSystem.getDevice$v26_3()
            .createBuffer(() -> var1, var12, var2);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         int var11 = 0;

         for (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var20 : var4) {
            var11 |= switch (var20) {
               case INDEX -> 64;
               case VERTEX -> 32;
               case UNIFORM -> 128;
               case STORAGE_BUFFER -> com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.STORAGE_BUFFER
               .mask;
               case COPY_SRC -> 16;
               case COPY_DST -> 8;
               case INDIRECT -> OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 39 ? 512 : 0;
               default -> throw new IncompatibleClassChangeError();
            };
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
            return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)RenderSystem.getDevice$v26_1()
               .createBuffer(() -> var1, var11, var2);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 35) {
            return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)RenderSystem.getDevice$v1_21_5()
               .createBuffer$v1_21_11(() -> var1, var11, var2);
         } else {
            int var14 = Math.toIntExact(var2);
            return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)RenderSystem.getDevice$v1_21_5()
               .createBuffer$v1_21_6(() -> var1, var11, var14);
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 29) {
         BufferType var10 = null;
         int var7 = var4.length;
         byte var8 = 0;
         if (var8 < var7) {
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var9 = var4[var8];

            var10 = switch (var9) {
               case INDEX -> BufferType.INDICES;
               case VERTEX -> BufferType.VERTICES;
               case UNIFORM, STORAGE_BUFFER -> BufferType.UNIFORM;
               case COPY_SRC -> BufferType.COPY_READ;
               case COPY_DST, INDIRECT -> BufferType.COPY_WRITE;
               default -> throw new IncompatibleClassChangeError();
            };
         }

         if (var10 == null) {
            throw new RuntimeException("Buffer usage not provided");
         } else {
            int var6 = Math.toIntExact(var2);
            return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)RenderSystem.getDevice$v1_21_5()
               .createBuffer$v1_21_5(() -> var1, var10, BufferUsage.DYNAMIC_WRITE, var6);
         }
      } else {
         int var5 = GL15.glGenBuffers();
         GL15.glBindBuffer(34962, var5);
         GL15.glBufferData(34962, var2, 35048);
         GL15.glBindBuffer(34962, 0);
         return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.create(
            var5
         );
      }
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1,
      long var2,
      ByteBuffer var4
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         GpuBuffer var8 = (GpuBuffer)var1;
         GpuBufferSlice var9 = var8.slice(var2, (long)var4.remaining());
         RenderSystem.getDevice$v26_3().createCommandEncoder().writeToBuffer(var9, var4);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         com.mojang.blaze3d.buffers.GpuBuffer var7 = (com.mojang.blaze3d.buffers.GpuBuffer)var1;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
            com.mojang.blaze3d.buffers.GpuBufferSlice var6;
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
               var6 = var7.slice$v1_21_11(var2, (long)var4.remaining());
            } else {
               var6 = var7.slice$v1_21_6(Math.toIntExact(var2), var4.remaining());
            }

            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
               RenderSystem.getDevice$v26_1().createCommandEncoder().writeToBuffer(var6, var4);
            } else {
               RenderSystem.getDevice$v1_21_5().createCommandEncoder().writeToBuffer$v1_21_6(var6, var4);
            }
         } else {
            RenderSystem.getDevice$v1_21_5().createCommandEncoder().writeToBuffer$v1_21_5(var7, var4, Math.toIntExact(var2));
         }
      } else {
         int var5 = ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var1)
            .lunar$getHandle();
         if (RRRHHCCROOOIHORCCHCRCRRIIOCOCO()) {
            GL45C.glNamedBufferSubData(var5, var2, var4);
         } else {
            GL15.glBindBuffer(34962, var5);
            GL15.glBufferSubData(34962, var2, var4);
            GL15.glBindBuffer(34962, 0);
         }
      }
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2,
      long var3
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         GpuBuffer var9 = (GpuBuffer)var1;
         GpuBuffer var11 = (GpuBuffer)var2;
         RenderSystem.getDevice$v26_3().createCommandEncoder().copyToBuffer(var9.slice(0L, var3), var11.slice(0L, var3));
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 31) {
         com.mojang.blaze3d.buffers.GpuBufferSlice var8;
         com.mojang.blaze3d.buffers.GpuBufferSlice var10;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
            var8 = ((com.mojang.blaze3d.buffers.GpuBuffer)var1).slice$v1_21_11(0L, var3);
            var10 = ((com.mojang.blaze3d.buffers.GpuBuffer)var2).slice$v1_21_11(0L, var3);
         } else {
            int var7 = Math.toIntExact(var3);
            var8 = ((com.mojang.blaze3d.buffers.GpuBuffer)var1).slice$v1_21_6(0, var7);
            var10 = ((com.mojang.blaze3d.buffers.GpuBuffer)var2).slice$v1_21_6(0, var7);
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
            RenderSystem.getDevice$v26_1().createCommandEncoder().copyToBuffer(var8, var10);
         } else {
            RenderSystem.getDevice$v1_21_5().createCommandEncoder().copyToBuffer$v1_21_7(var8, var10);
         }
      } else {
         int var5 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29
            ? ((GlBuffer)var1).handle
            : ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var1)
               .lunar$getHandle();
         int var6 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29
            ? ((GlBuffer)var2).handle
            : ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var2)
               .lunar$getHandle();
         if (RRRHHCCROOOIHORCCHCRCRRIIOCOCO()) {
            GL45C.glCopyNamedBufferSubData(var5, var6, 0L, 0L, var3);
         } else {
            GL15.glBindBuffer(36662, var5);
            GL15.glBindBuffer(36663, var6);
            GL31.glCopyBufferSubData(36662, 36663, 0L, 0L, var3);
            GL15.glBindBuffer(36662, 0);
            GL15.glBindBuffer(36663, 0);
         }
      }
   }

   private static boolean RRRHHCCROOOIHORCCHCRCRRIIOCOCO() {
      GLCapabilities var0 = GL.getCapabilities();
      return var0.OpenGL45 || var0.GL_ARB_direct_state_access;
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         ((GpuBuffer)var1).close();
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         ((com.mojang.blaze3d.buffers.GpuBuffer)var1).close();
      } else {
         GL15.glDeleteBuffers(
            ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var1)
               .lunar$getHandle()
         );
      }
   }

   public void IROOHRICRICIIIIIRHOHCRRRICHORO(String var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         if (RenderSystem.getDevice$v26_3() instanceof FrontendGpuDevice var2) {
            GpuDeviceBackend var9 = var2.backend;
            if (var9 instanceof GlDevice var4) {
               var4.debugLabels.pushDebugGroup(() -> var1);
            } else if (var9 instanceof VulkanDevice var5) {
               VkCommandBuffer var6 = ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI)var5.createCommandEncoder())
                  .bridge$commandBuffer();
               var5.instance().debug().beginDebugGroup(var6, () -> var1);
            }
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         com.mojang.blaze3d.systems.GpuDeviceBackend var7 = RenderSystem.getDevice$v26_1().backend;
         if (var7 instanceof com.mojang.blaze3d.opengl.GlDevice var10) {
            var10.debugLabels.pushDebugGroup$v1_21_6(() -> var1);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 39 && var7 instanceof com.mojang.blaze3d.vulkan.VulkanDevice var12) {
            VkCommandBuffer var13 = ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var12.createCommandEncoder())
               .bridge$commandBuffer();
            var12.instance().debug().beginDebugGroup(var13, () -> var1);
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         if (RenderSystem.getDevice$v1_21_5() instanceof com.mojang.blaze3d.opengl.GlDevice var11) {
            var11.debugLabels().pushDebugGroup$v1_21_6(() -> var1);
         }
      } else if (GL.getCapabilities().GL_KHR_debug) {
         KHRDebug.glPushDebugGroup(33354, 0, var1);
      }
   }

   public void HHOHIHRIOCCICHICHRCCOCOHOCRIIC() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         if (RenderSystem.getDevice$v26_3() instanceof FrontendGpuDevice var1) {
            GpuDeviceBackend var8 = var1.backend;
            if (var8 instanceof GlDevice var3) {
               var3.debugLabels.popDebugGroup();
            } else if (var8 instanceof VulkanDevice var4) {
               VkCommandBuffer var5 = ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI)var4.createCommandEncoder())
                  .bridge$commandBuffer();
               var4.instance().debug().endDebugGroup(var5);
            }
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         com.mojang.blaze3d.systems.GpuDeviceBackend var6 = RenderSystem.getDevice$v26_1().backend;
         if (var6 instanceof com.mojang.blaze3d.opengl.GlDevice var9) {
            var9.debugLabels.popDebugGroup$v1_21_6();
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 39 && var6 instanceof com.mojang.blaze3d.vulkan.VulkanDevice var11) {
            VkCommandBuffer var12 = ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var11.createCommandEncoder())
               .bridge$commandBuffer();
            var11.instance().debug().endDebugGroup(var12);
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         if (RenderSystem.getDevice$v1_21_5() instanceof com.mojang.blaze3d.opengl.GlDevice var10) {
            var10.debugLabels().popDebugGroup$v1_21_6();
         }
      } else if (GL.getCapabilities().GL_KHR_debug) {
         KHRDebug.glPopDebugGroup();
      }
   }
}
