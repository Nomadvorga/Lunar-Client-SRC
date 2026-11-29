package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.mojang.blaze3d.platform.TextureUtil;
import com.mojang.blaze3d.systems.RenderSystem;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.awt.image.BufferedImage;
import java.nio.IntBuffer;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public class CRHHIICHIHHRROHRRHCORCOHRCHCIO
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.ORIRROORIIOOHHOHRIHCCRRHIORIOI {
   public int IIRCOCHICCIRCCOROCCRORCOIIORCR() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29 ? 0 : TextureUtil.generateTextureId$v1_16_1();
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(int var1, BufferedImage var2) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         if (!RenderSystem.isOnRenderThread()) {
            throw new IllegalStateException("RenderSystem called from wrong thread");
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 10) {
         RenderSystem.assertOnRenderThreadOrInit$v1_18_1();
      } else {
         RenderSystem.assertThread$v1_16_1(RenderSystem::isOnRenderThreadOrInit$v1_16_1);
      }

      IntBuffer var3 = BufferUtils.createIntBuffer(var2.getWidth() * var2.getHeight());
      int[] var4 = new int[var2.getWidth() * var2.getHeight()];
      var2.getRGB(0, 0, var2.getWidth(), var2.getHeight(), var4, 0, var2.getWidth());
      var3.put(var4);
      var3.flip();
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 29) {
         TextureUtil.prepareImage$v1_16_1(var1, var2.getWidth(), var2.getHeight());
      }

      RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3, var2.getWidth(), var2.getHeight());
   }

   private static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(IntBuffer var0, int var1, int var2) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 10) {
         RenderSystem.assertOnRenderThread$v1_18_1();
      } else {
         RenderSystem.assertThread$v1_16_1(RenderSystem::isOnRenderThread);
      }

      GL11.glPixelStorei(3312, 0);
      GL11.glPixelStorei(3313, 0);
      GL11.glPixelStorei(3314, 0);
      GL11.glPixelStorei(3315, 0);
      GL11.glPixelStorei(3316, 0);
      GL11.glPixelStorei(3317, 4);
      GL11.glTexImage2D(3553, 0, 6408, var1, var2, 0, 32993, 33639, var0);
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 7) {
         GL11.glTexParameteri(3553, 10242, 10497);
         GL11.glTexParameteri(3553, 10243, 10497);
      }

      GL11.glTexParameteri(3553, 10240, 9728);
      GL11.glTexParameteri(3553, 10241, 9729);
   }

   public void CRORHCOICCROICICCIOHROHOCIROOR(int var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 29) {
         TextureUtil.releaseTextureId$v1_16_1(var1);
      }
   }
}
