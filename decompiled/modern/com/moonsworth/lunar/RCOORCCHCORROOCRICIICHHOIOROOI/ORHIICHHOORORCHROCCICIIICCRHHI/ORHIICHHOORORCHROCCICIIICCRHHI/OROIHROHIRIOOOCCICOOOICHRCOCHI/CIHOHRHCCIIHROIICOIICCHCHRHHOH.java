package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.TracyFrameCapture;
import com.mojang.blaze3d.opengl.GlStateManager;
import com.mojang.blaze3d.platform.SDLEventHandler;
import com.mojang.blaze3d.platform.Window;
import com.mojang.blaze3d.systems.GpuDevice_v26_1;
import com.mojang.blaze3d.systems.RenderSystem;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.util.Util;
import org.spongepowered.asm.mixin.Dynamic;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({RenderSystem.class})
public class CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 10
   )
   @Inject(
      method = {"assertOnRenderThread$v1_18_1"},
      at = {@At("HEAD")}
   )
   private static void lunar$betterDebug(CallbackInfo var0) {
      if (RenderSystem.renderThread == null) {
         throw new IllegalStateException("RenderSystem.renderThread is null. Expecting '" + Thread.currentThread() + "'");
      } else if (!RenderSystem.isOnRenderThread()) {
         throw new IllegalStateException("Not on render thread '" + RenderSystem.renderThread + "' but on '" + Thread.currentThread() + "'");
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24,
      max = 28
   )
   @WrapWithCondition(
      method = {"getCapsString$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/systems/RenderSystem;assertOnRenderThread$v1_18_1()V"
      )}
   )
   private static boolean lunar$dontCheckRenderThread() {
      return false;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 25
   )
   @WrapWithCondition(
      method = {"flipFrame$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/lwjgl/glfw/GLFW;glfwSwapBuffers(J)V"
      )}
   )
   @Dynamic
   private static boolean lunar$rewindLimitDisplayUpdateWhenRendering$updateDisplay$v1_16_1(long var0) {
      return lunar$rewindCanUpdateDisplay();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 35
   )
   @WrapWithCondition(
      method = {"flipFrame$v1_21_2", "flipFrame$v1_21_9"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/lwjgl/glfw/GLFW;glfwSwapBuffers(J)V"
      )}
   )
   private static boolean lunar$rewindLimitDisplayUpdateWhenRendering$updateDisplay$v1_21_2(long var0) {
      return lunar$rewindCanUpdateDisplay();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @WrapWithCondition(
      method = {"flipFrame$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/systems/GpuDevice_v26_1;presentFrame()V"
      )}
   )
   private static boolean lunar$rewindLimitDisplayUpdateWhenRendering$updateDisplay$v26_1(GpuDevice_v26_1 var0) {
      return lunar$rewindCanUpdateDisplay();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 25
   )
   @WrapWithCondition(
      method = {"flipFrame$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/lwjgl/glfw/GLFW;glfwSwapBuffers(J)V"
      )}
   )
   @Dynamic
   private static boolean lunar$skipSwapWhileMinimized$v1_16_1(long var0) {
      return !com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HIHCCOCHOIOOHRIORIHHHCIIHRHIRH(
         var0
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 35
   )
   @WrapWithCondition(
      method = {"flipFrame$v1_21_2", "flipFrame$v1_21_9"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/lwjgl/glfw/GLFW;glfwSwapBuffers(J)V"
      )}
   )
   private static boolean lunar$skipSwapWhileMinimized$v1_21_2(long var0) {
      return !com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HIHCCOCHOIOOHRIORIHHHCIIHRHIRH(
         var0
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29,
      max = 32
   )
   @Inject(
      method = {"flipFrame$v1_21_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/lwjgl/glfw/GLFW;glfwSwapBuffers(J)V"
      )}
   )
   private static void lunar$bindFrameBufferZeroBeforeSwapBuffer$1_21_2(long var0, TracyFrameCapture var2, CallbackInfo var3) {
      if (com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.SKIP_UNBIND_FRAME_BUFFER
         .isEnabled()) {
         GlStateManager._glBindFramebuffer(36160, 0);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33,
      max = 35
   )
   @Inject(
      method = {"flipFrame$v1_21_9"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/lwjgl/glfw/GLFW;glfwSwapBuffers(J)V"
      )}
   )
   private static void lunar$bindFrameBufferZeroBeforeSwapBuffer$1_21_9(Window var0, TracyFrameCapture var1, CallbackInfo var2) {
      if (com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.SKIP_UNBIND_FRAME_BUFFER
         .isEnabled()) {
         GlStateManager._glBindFramebuffer(36160, 0);
      }
   }

   @Unique
   private static boolean lunar$rewindCanUpdateDisplay() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH() == null
         || OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO() == null
         || !OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .OCCIROIIRHHCICOOOIIHROHIHRCICI()
            .CRROROCORRCIRRHIIORHICIRIHICIH(
               var0 -> var0.RIHOOHHHHCHHOIIRHRCRIIICICHOCH().HRRORCHROCOHOCCRCRRROROCHHCIOO()
                     && !var0.RIHOOHHHHCHHOIIRHRCRIIICICHOCH().HORHHHCRHCHORCICHHOORHORRCHICH()
            );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 16,
      max = 39
   )
   @WrapMethod(
      method = {"pollEvents$v1_19_4"}
   )
   private static void lunar$trackPollEventsTime(Operation<Void> var0) {
      long var1 = Util.getMillis();
      var0.call(new Object[0]);
      long var3 = Util.getMillis();
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.POLL_EVENTS,
         var3 - var1,
         null
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @WrapMethod(
      method = {"pollEvents$v26_3"}
   )
   private static void lunar$trackPollEventsTime(SDLEventHandler var0, Operation<Void> var1) {
      long var2 = Util.getMillis();
      var1.call(new Object[]{var0});
      long var4 = Util.getMillis();
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.POLL_EVENTS,
         var4 - var2,
         null
      );
   }
}
