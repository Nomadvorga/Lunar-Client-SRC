package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.platform.Window;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH;
import com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI;
import com.moonsworth.lunar.client.util.CORIOICICHCORORHHHORRIROHHHIOI;
import com.moonsworth.lunar.client.util.CRORHCOICCROICICCIOHROHOCIROOR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.client.gui.screens.Screen;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({Window.class})
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Shadow
   public int guiScaledWidth;
   @Shadow
   public int guiScaledHeight;

   @Shadow
   public abstract int getHeight();

   @Shadow
   public abstract int getScreenHeight();

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 35
   )
   @WrapOperation(
      method = {"<init>(Lcom/mojang/blaze3d/platform/WindowEventHandler;Lcom/mojang/blaze3d/platform/ScreenManager;Lcom/mojang/blaze3d/platform/DisplayData;Ljava/lang/String;Ljava/lang/String;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/lwjgl/glfw/GLFW;glfwDefaultWindowHints()V"
      )}
   )
   private void lunar$addContextHints(Operation<Void> var1) {
      if (System.getProperty("lunar.opengl.debug", "false").equalsIgnoreCase("true")) {
         var1.call(new Object[0]);
         System.out.println("Enabling OpenGL Debug Context");
         GLFW.glfwWindowHint(139271, 1);
      } else {
         if (CRORHCOICCROICICCIOHROHOCIROOR.CHHRCOIICRCOHROIRICOHCCCOIHIRI()) {
            com.moonsworth.lunar.client.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
               "Enabling OpenGL No Error Context", new Object[0]
            );
            GLFW.glfwWindowHint(139274, 1);
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 39
   )
   @Inject(
      method = {"onResize$v1_16_1", "onFramebufferResize$v1_16_1"},
      at = {@At("RETURN")}
   )
   private void lunar$onResize(long var1, int var3, int var4, CallbackInfo var5) {
      if (var3 > 0 && var4 > 0) {
         this.lunar$refreshGuiScale();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Inject(
      method = {"onResize$v26_3", "onFramebufferResize$v26_3"},
      at = {@At("RETURN")}
   )
   private void lunar$onResize(int var1, int var2, CallbackInfo var3) {
      if (var1 > 0 && var2 > 0) {
         this.lunar$refreshGuiScale();
      }
   }

   @Inject(
      method = {"toggleFullScreen$v1_16_1", "setFullscreen$v26_3"},
      at = {@At("RETURN")}
   )
   private void lunar$onToggleFullScreen(CallbackInfo var1) {
      this.lunar$refreshGuiScale();
   }

   @Unique
   private void lunar$refreshGuiScale() {
      ((CCCRIROROCORHRRIIOCIOHRCROIOHH)Minecraft.getInstance()).bridge$resizeDisplay();
      RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI(new CORIOICICHCORORHHHORRIROHHHIOI((CCCRIROROCORHRRIIOCIOHRCROIOHH)Minecraft.getInstance()));
      Screen var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39 ? Minecraft.getInstance().gui.screen$v26_2 : Minecraft.getInstance().screen$v1_16_1;
      if (var1 != null && !(var1 instanceof ChatScreen)) {
         if (this.lunar$shouldReopenScreen(var1)) {
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
               Minecraft.getInstance().gui.setScreen$v26_2(var1);
            } else {
               Minecraft.getInstance().setScreen$v1_16_1(var1);
            }

            return;
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
            var1.init$v1_21_11(this.guiScaledWidth, this.guiScaledHeight);
         } else {
            var1.init$v1_16_1(Minecraft.getInstance(), this.guiScaledWidth, this.guiScaledHeight);
         }
      }
   }

   private boolean lunar$shouldReopenScreen(Screen var1) {
      return com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR() != null
         && com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ICRHICHHOHHOHHRHRCCRCIIIICHCHR().OIORRHORRCHIRHOIHCIIOHOORIIHIO()
         && var1 instanceof RCIRIOHCCOHCHIHOHIORCIIRCCIIOH;
   }

   @WrapOperation(
      method = {"calculateScale"},
      at = {@At(
         value = "FIELD",
         target = "Lcom/mojang/blaze3d/platform/Window;framebufferWidth:I"
      ), @At(
         value = "FIELD",
         target = "Lcom/mojang/blaze3d/platform/Window;framebufferHeight:I"
      )}
   )
   private int lunar$highDPICalculateScale(Window var1, Operation<Integer> var2) {
      return (int)((double)((Integer)var2.call(new Object[]{var1})).intValue() / RCOORCCHCORROOCRICIICHHOIOROOI.IRIHCIRRIRIHIOICRHCCOICOCOCOHH());
   }
}
