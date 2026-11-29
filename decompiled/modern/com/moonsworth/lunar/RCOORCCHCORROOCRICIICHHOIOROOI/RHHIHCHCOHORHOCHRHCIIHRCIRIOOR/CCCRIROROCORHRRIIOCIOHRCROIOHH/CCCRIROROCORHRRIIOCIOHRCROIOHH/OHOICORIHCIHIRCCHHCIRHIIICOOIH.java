package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.mojang.blaze3d.platform.GLX;
import com.mojang.blaze3d.platform.GlStateManager;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.nio.ByteBuffer;
import java.nio.DoubleBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.debug.DebugEntrySystemSpecs;
import org.lwjgl.PointerBuffer;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.GL33C;
import org.lwjgl.opengl.GLCapabilities;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;

public class OHOICORIHCIHIRCCHHCIRHIIICOOIH
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRRCORCHIOCRROCCCHRORCOORCCRCI {
   public boolean RCORRCHOIOHIHOIHRICHHRCOIHIRRC() {
      return true;
   }

   public boolean CIRICIOHHOOHHOIIIIRCCROIICOCRH() {
      return true;
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(int var1, float var2, float var3) {
   }

   public int IICROOOIIRICCCCRCIHORRCHOHOIRR() {
      return 2;
   }

   public int HICHCRRCHCIHCIROIHRRHHHOOOHICH() {
      return 0;
   }

   public float OICRHIHICIOORIRRROHCRIOHOHIRCH() {
      return 0.0F;
   }

   public float ORRRIROIOOOHHHCHIOCHOIOCOICRRR() {
      return 0.0F;
   }

   public String IIRHCHOOHORHCHHRHRIRHOHRHICRCC() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40 ? DebugEntrySystemSpecs.getCpuInfo$v26_3() : GLX._getCpuInfo();
   }

   public void HOIRRORRRROHHCORORCRROIOIOCHCR() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 34) {
         Minecraft.getInstance().gameRenderer.lightTexture$v1_16_1().turnOnLightLayer$v1_16_1();
      }
   }

   public void HOHIRIHRHCOCHOICHCRCOCHCROHCII() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 34) {
         Minecraft.getInstance().gameRenderer.lightTexture$v1_16_1().turnOffLightLayer$v1_16_1();
      }
   }

   public void HRHCHORCOHRIHORCOOHIRCOCCOOOCH() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 34) {
         Minecraft.getInstance().gameRenderer.overlayTexture().teardownOverlayColor$v1_16_1();
      }
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(int var1, ByteBuffer var2) {
      GL11.glGetBooleanv(var1, var2);
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(int var1, IntBuffer var2) {
      GL11.glGetIntegerv(var1, var2);
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(int var1, FloatBuffer var2) {
      GL11.glGetFloatv(var1, var2);
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(int var1, DoubleBuffer var2) {
      GL11.glGetDoublev(var1, var2);
   }

   public boolean HORICHCIIOROCHORIROHRHOCOIIRCR() {
      return GL.getCapabilities().OpenGL30;
   }

   public boolean ICICCHIHHORIHIRHCROICHIRIIIOOI() {
      return GL.getCapabilities().OpenGL33;
   }

   public boolean HCRRHIIIIOHCRCIOCOHIROOIHRCCIH() {
      return GL.getCapabilities().OpenGL44;
   }

   public boolean COHCHIIOORIOIHOORRHORCCICIHCHO() {
      return GL.getCapabilities().GL_ARB_buffer_storage;
   }

   public boolean COIRIHOIHCIRIIRCOCRHCCRRCCCRIH() {
      return GL.getCapabilities().GL_ARB_multi_draw_indirect;
   }

   public boolean OCHCIHOHOCCOORRICCIIICIIIHCCCI() {
      return GL.getCapabilities().GL_ARB_framebuffer_object;
   }

   public boolean OOOICROORRRIICCRROORCOORHICIOH() {
      return GL.getCapabilities().GL_ARB_map_buffer_range;
   }

   public boolean IHIIOORICRHCHCCRHIHICOHROHHCOI() {
      return GL.getCapabilities().GL_ARB_vertex_array_object;
   }

   public boolean OIOOCCROIRROROHHOCOCHCRCCCROCI() {
      return GL.getCapabilities().GL_EXT_framebuffer_object;
   }

   public boolean RIRHCHOHIRIHOORIORHIHORORORCCC() {
      return GL.getCapabilities().OpenGL43;
   }

   public List<String> IOHCHOCIRCHCHCOCCRCRCIROCOICII() {
      if (!OHOIRHHIIHOICOHCOCICHIOHICCCOH.IOCHCIRHCRICHCOHIIRHRRRRRHHCIO()) {
         return Collections.emptyList();
      } else {
         ArrayList var1 = new ArrayList();

         try {
            GLCapabilities var2 = GL.getCapabilities();
            if (var2.OpenGL30) {
               int var3 = GL11.glGetInteger(33309);

               for (int var4 = 0; var4 < var3; var4++) {
                  var1.add(GL30.glGetStringi(7939, var4));
               }
            } else {
               String var6 = GL11.glGetString(7939);
               if (var6 != null) {
                  var1.addAll(List.of(var6.split(" ")));
               }
            }
         } catch (Exception var5) {
            var5.printStackTrace();
         }

         return var1;
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR OOHRRIRIOIIHORRCIOHRHCIOCIICCC() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 7) {
         return switch (GlStateManager.fboMode$v1_16_1) {
            case BASE -> com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.BASE;
            case ARB -> com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ARB;
            case EXT -> com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.EXT;
            default -> throw new IncompatibleClassChangeError();
         };
      } else {
         return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.BASE;
      }
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(int var1, String var2) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         com.mojang.renderpearl.backend.opengl.GlStateManager.glShaderSource(var1, var2);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         com.mojang.blaze3d.opengl.GlStateManager.glShaderSource(var1, var2);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
         GlStateManager.glShaderSource$v1_21_2(var1, var2);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         GlStateManager.glShaderSource$v1_17_0(var1, List.of(var2));
      } else {
         byte[] var3 = var2.getBytes(StandardCharsets.UTF_8);
         ByteBuffer var4 = MemoryUtil.memAlloc(var3.length + 1);
         var4.put(var3);
         var4.put((byte)0);
         var4.flip();

         try {
            MemoryStack var5 = MemoryStack.stackPush();

            try {
               PointerBuffer var6 = var5.mallocPointer(1);
               var6.put(var4);
               GL33C.nglShaderSource(var1, 1, var6.address0(), 0L);
            } catch (Throwable var13) {
               if (var5 != null) {
                  try {
                     var5.close();
                  } catch (Throwable var12) {
                     var13.addSuppressed(var12);
                  }
               }

               throw var13;
            }

            if (var5 != null) {
               var5.close();
            }
         } finally {
            MemoryUtil.memFree(var4);
         }
      }
   }
}
