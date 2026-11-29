package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR;

import com.mojang.blaze3d.ProjectionType;
import com.mojang.blaze3d.platform.Window;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import com.moonsworth.lunar.client.util.CORIOICICHCORORHHHORRIROHHHIOI;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.renderer.Projection;
import org.joml.Matrix4fStack;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 30
)
public class CRROROCORRCIRRHIIORHICIRIHICIH {
   private static boolean IRHCRHOOHCCORIHCCIIRICHCHRCCCR;

   public static boolean COICOIRRRHOHCRCRRCORCCRIIICCRO() {
      Minecraft var0 = Minecraft.getInstance();
      if (var0.level == null) {
         return false;
      } else {
         Screen var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39 ? var0.gui.screen$v26_2 : var0.screen$v1_16_1;
         return var1 instanceof JoinMultiplayerScreen;
      }
   }

   public static void IIORCRCOIOOCCOHHOOIHOOOROOCHRH(Runnable var0) {
      RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, false);
   }

   public static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(Runnable var0, boolean var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         GpuBufferSlice var2 = CCCHIHICOORROHOHORHHCOCOHOIRRO(var1);
         GpuBufferSlice var3 = RenderSystem.projectionMatrixBuffer$v26_3;
         ProjectionType var4 = RenderSystem.projectionType$v1_21_2;
         boolean var5 = IRHCRHOOHCCORIHCCIIRICHCHRCCCR;
         Matrix4fStack var6 = RenderSystem.modelViewStack$v1_20_5;
         var6.pushMatrix();

         try {
            RenderSystem.setProjectionMatrix$v26_3(var2, ProjectionType.ORTHOGRAPHIC);
            var6.identity();
            var6.setTranslation(0.0F, 0.0F, -11000.0F);
            IRHCRHOOHCCORIHCCIIRICHCHRCCCR = true;
            var0.run();
         } finally {
            var6.popMatrix();
            RenderSystem.projectionMatrixBuffer$v26_3 = var3;
            RenderSystem.projectionType$v1_21_2 = var4;
            IRHCRHOOHCCORIHCCIIRICHCHRCCCR = var5;
         }
      } else {
         com.mojang.blaze3d.buffers.GpuBufferSlice var15 = HIIIRCIOCRIRCROHRRHOCRIIICOOHH(var1);
         com.mojang.blaze3d.buffers.GpuBufferSlice var16 = RenderSystem.projectionMatrixBuffer$v1_21_6;
         ProjectionType var17 = RenderSystem.projectionType$v1_21_2;
         boolean var18 = IRHCRHOOHCCORIHCCIIRICHCHRCCCR;
         Matrix4fStack var19 = RenderSystem.modelViewStack$v1_20_5;
         var19.pushMatrix();

         try {
            RenderSystem.setProjectionMatrix$v1_21_6(var15, ProjectionType.ORTHOGRAPHIC);
            var19.identity();
            var19.setTranslation(0.0F, 0.0F, -11000.0F);
            IRHCRHOOHCCORIHCCIIRICHCHRCCCR = true;
            var0.run();
         } finally {
            var19.popMatrix();
            RenderSystem.projectionMatrixBuffer$v1_21_6 = var16;
            RenderSystem.projectionType$v1_21_2 = var17;
            IRHCRHOOHCCORIHCCIIRICHCHRCCCR = var18;
         }
      }
   }

   public static void ROHCICOOOIRIROCCCORIROIOOORRCH(Runnable var0) {
      if (!IRHCRHOOHCCORIHCCIIRICHCHRCCCR) {
         var0.run();
      } else {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCRRCCIOIOHIIICHIHRCOOHRORHIOI()
            .bridge$getRenderBuffers()
            .bridge$bufferSource()
            .bridge$endBatch();
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
            GpuBufferSlice var1 = RenderSystem.projectionMatrixBuffer$v26_3;
            ProjectionType var2 = RenderSystem.projectionType$v1_21_2;
            Matrix4fStack var3 = RenderSystem.modelViewStack$v1_20_5;
            var3.pushMatrix();

            try {
               var3.identity();
               IRHCRHOOHCCORIHCCIIRICHCHRCCCR = false;
               var0.run();
            } finally {
               var3.popMatrix();
               RenderSystem.projectionMatrixBuffer$v26_3 = var1;
               RenderSystem.projectionType$v1_21_2 = var2;
               IRHCRHOOHCCORIHCCIIRICHCHRCCCR = true;
            }
         } else {
            com.mojang.blaze3d.buffers.GpuBufferSlice var12 = RenderSystem.projectionMatrixBuffer$v1_21_6;
            ProjectionType var13 = RenderSystem.projectionType$v1_21_2;
            Matrix4fStack var14 = RenderSystem.modelViewStack$v1_20_5;
            var14.pushMatrix();

            try {
               var14.identity();
               IRHCRHOOHCCORIHCCIIRICHCHRCCCR = false;
               var0.run();
            } finally {
               var14.popMatrix();
               RenderSystem.projectionMatrixBuffer$v1_21_6 = var12;
               RenderSystem.projectionType$v1_21_2 = var13;
               IRHCRHOOHCCORIHCCIIRICHCHRCCCR = true;
            }
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 39
   )
   private static com.mojang.blaze3d.buffers.GpuBufferSlice HIIIRCIOCRIRCROHRRHOCRIIICOOHH(boolean var0) {
      Minecraft var1 = Minecraft.getInstance();
      GuiRenderer var2 = var1.gameRenderer.guiRenderer$v1_21_6;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 35) {
         Window var6 = var1.window;
         float var7 = (float)var6.getWidth() / (float)var6.getGuiScale$v1_21_6();
         float var5 = (float)var6.getHeight() / (float)var6.getGuiScale$v1_21_6();
         return var2.guiProjectionMatrixBuffer$v1_21_6.getBuffer(var7, var5);
      } else {
         Projection var3 = var2.guiProjection$v26_1;
         if (var0) {
            CORIOICICHCORORHHHORRIROHHHIOI var4 = new CORIOICICHCORORHHHORRIROHHHIOI(OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO());
            var3.setupOrtho(1000.0F, 11000.0F, (float)var4.IRIOOCIIOOCHCORCROCHHHRRHCIOCO(), (float)var4.OIIRRHCIOIOOIICHRRRRHIRRCHRRCC(), true);
         }

         return var2.guiProjectionMatrixBuffer$v26_1.getBuffer$v26_1(var3);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   private static GpuBufferSlice CCCHIHICOORROHOHORHHCOCOHOIRRO(boolean var0) {
      Minecraft var1 = Minecraft.getInstance();
      GuiRenderer var2 = var1.gameRenderer.guiRenderer$v1_21_6;
      Projection var3 = var2.guiProjection$v26_1;
      if (var0) {
         CORIOICICHCORORHHHORRIROHHHIOI var4 = new CORIOICICHCORORHHHORRIROHHHIOI(OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO());
         var3.setupOrtho(1000.0F, 11000.0F, (float)var4.IRIOOCIIOOCHCORCROCHHHRRHCIOCO(), (float)var4.OIIRRHCIOIOOIICHRRRRHIRRCHRRCC(), true);
      }

      return var2.guiProjectionMatrixBuffer$v26_1.getBuffer$v26_3(var3);
   }
}
