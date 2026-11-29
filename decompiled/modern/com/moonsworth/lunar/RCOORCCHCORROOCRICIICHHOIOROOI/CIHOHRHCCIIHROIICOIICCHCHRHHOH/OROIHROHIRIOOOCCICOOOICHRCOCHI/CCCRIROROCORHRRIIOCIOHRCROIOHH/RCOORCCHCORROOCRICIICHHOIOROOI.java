package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.platform.Window;
import com.moonsworth.lunar.client.util.CRORHCOICCROICICCIOHROHOCIROOR;
import com.moonsworth.lunar.client.util.ICIOORHRIRIRORIRCCHCRRRRHCRRRI;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import org.jspecify.annotations.Nullable;
import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWNativeCocoa;
import org.lwjgl.glfw.GLFWNativeWayland;
import org.lwjgl.glfw.GLFWNativeWin32;
import org.lwjgl.glfw.GLFWNativeX11;
import org.lwjgl.glfw.GLFWVidMode;
import org.lwjgl.sdl.SDLProperties;
import org.lwjgl.sdl.SDLVideo;
import org.lwjgl.sdl.SDL_DisplayMode;
import org.lwjgl.system.Platform;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(
   value = {Window.class},
   priority = 1001
)
public abstract class RCOORCCHCORROOCRICIICHHOIOROOI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH {
   @Shadow
   public int width;
   @Shadow
   public int height;
   @Shadow
   public int y;
   @Shadow
   public int x;
   @Shadow
   public int windowedX;
   @Shadow
   public int windowedY;
   @Shadow
   public int windowedWidth;
   @Shadow
   public int windowedHeight;
   @Shadow
   public boolean fullscreen;
   @Shadow
   public int framebufferHeight;
   @Final
   @Shadow
   public long handle$v1_21_9;
   @Shadow
   @Final
   public long window$v1_16_1;
   @Unique
   private boolean lunar$currentlyBorderless = false;
   @Unique
   private boolean lunar$borderlessOversized;
   @Unique
   private int lunar$savedWindowedX;
   @Unique
   private int lunar$savedWindowedY;
   @Unique
   private int lunar$savedWindowedWidth;
   @Unique
   private int lunar$savedWindowedHeight;
   @Unique
   private int lunar$borderlessTargetX;
   @Unique
   private int lunar$borderlessTargetY;
   @Unique
   private int lunar$borderlessTargetWidth;
   @Unique
   private int lunar$borderlessTargetHeight;
   @Unique
   private int lunar$borderlessReasserts;
   @Unique
   private boolean lunar$restoreMaximized;
   @Unique
   @Nullable
   private com.moonsworth.lunar.client.util.ICIOORHRIRIRORIRCCHCRRRRHCRRRI.OROIHROHIRIOOOCCICOOOICHRCOCHI lunar$restoreRect;

   @Shadow
   public abstract boolean applyBorderlessFullscreen$v26_3();

   @Shadow
   public abstract boolean isFullscreen$v1_16_1();

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 35
   )
   @ModifyArg(
      method = {"<init>"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/lwjgl/glfw/GLFW;glfwCreateWindow(IILjava/lang/CharSequence;JJ)J"
      )},
      index = 3
   )
   private long lunar$createBorderlessWindowedGlfw$v1_16_5(long var1) {
      return this.lunar$creationMonitor(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 39
   )
   @ModifyArg(
      method = {"<init>"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/platform/Window;createWindow$v26_1(Lcom/mojang/blaze3d/systems/GpuBackend;IILjava/lang/String;J)J"
      )},
      index = 4
   )
   private long lunar$createBorderlessWindowedBackend$v26_1(long var1) {
      return this.lunar$creationMonitor(var1);
   }

   @Unique
   private long lunar$creationMonitor(long var1) {
      return var1 != 0L && lunar$borderlessFullscreenEnabled() ? 0L : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 39
   )
   @WrapOperation(
      method = {"setMode"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/lwjgl/glfw/GLFW;glfwSetWindowMonitor(JJIIIII)V",
         ordinal = 0
      )}
   )
   private void lunar$setModeFullscreen(long var1, long var3, int var5, int var6, int var7, int var8, int var9, Operation<Void> var10) {
      if (!lunar$borderlessFullscreenEnabled()) {
         if (this.lunar$currentlyBorderless) {
            this.windowedX = this.lunar$savedWindowedX;
            this.windowedY = this.lunar$savedWindowedY;
            this.windowedWidth = this.lunar$savedWindowedWidth;
            this.windowedHeight = this.lunar$savedWindowedHeight;
            this.lunar$borderlessOversized = false;
            GLFW.glfwSetWindowAttrib(var1, 131077, 1);
            GLFW.glfwSetWindowAttrib(var1, 131078, 1);
            this.lunar$currentlyBorderless = false;
         }

         var10.call(new Object[]{var1, var3, var5, var6, var7, var8, var9});
      } else {
         boolean var11 = false;
         if (!this.lunar$currentlyBorderless) {
            this.lunar$savedWindowedX = this.windowedX;
            this.lunar$savedWindowedY = this.windowedY;
            this.lunar$savedWindowedWidth = this.windowedWidth;
            this.lunar$savedWindowedHeight = this.windowedHeight;
            this.lunar$restoreMaximized = Platform.get() == Platform.WINDOWS && GLFW.glfwGetWindowAttrib(var1, 131080) != 0;
            if (this.lunar$restoreMaximized) {
               this.lunar$restoreRect = ICIOORHRIRIRORIRCCHCRRRRHCRRRI.IOOHCHICHCOIIOOIIHIOHIIIHCCCII(this.bridge$getWindowHandle());
               ICIOORHRIRIRORIRCCHCRRRRHCRRRI.OROIHROHIRIOOOCCICOOOICHRCOCHI(this.bridge$getWindowHandle(), false);
               GLFW.glfwRestoreWindow(var1);
               var11 = true;
            }
         }

         this.lunar$currentlyBorderless = false;
         int[] var12 = new int[1];
         int[] var13 = new int[1];
         GLFW.glfwGetMonitorPos(var3, var12, var13);
         GLFWVidMode var14 = GLFW.glfwGetVideoMode(var3);
         this.lunar$borderlessOversized = Platform.get() == Platform.WINDOWS;
         boolean var15 = this.lunar$borderlessOversized && OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 39;
         this.lunar$borderlessTargetX = var12[0];
         this.lunar$borderlessTargetY = var13[0] - (var15 ? 1 : 0);
         this.lunar$borderlessTargetWidth = var14 != null ? var14.width() : this.width;
         this.lunar$borderlessTargetHeight = (var14 != null ? var14.height() : this.height) + (this.lunar$borderlessOversized ? 1 : 0);
         this.lunar$borderlessReasserts = 0;
         GLFW.glfwSetWindowAttrib(var1, 131077, 0);
         GLFW.glfwSetWindowAttrib(var1, 131078, 0);
         GLFW.glfwSetWindowMonitor(
            var1, 0L, this.lunar$borderlessTargetX, this.lunar$borderlessTargetY, this.lunar$borderlessTargetWidth, this.lunar$borderlessTargetHeight, -1
         );
         if (var11) {
            ICIOORHRIRIRORIRCCHCRRRRHCRRRI.OROIHROHIRIOOOCCICOOOICHRCOCHI(this.bridge$getWindowHandle(), true);
         }

         this.windowedX = this.lunar$savedWindowedX;
         this.windowedY = this.lunar$savedWindowedY;
         this.windowedWidth = this.lunar$savedWindowedWidth;
         this.windowedHeight = this.lunar$savedWindowedHeight;
         this.x = this.lunar$borderlessTargetX;
         this.y = this.lunar$borderlessTargetY;
         this.width = this.lunar$borderlessTargetWidth;
         this.height = this.lunar$borderlessTargetHeight;
         this.lunar$currentlyBorderless = true;
         com.moonsworth.lunar.client.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
            "Set fullscreen mode to borderless fullscreen (undecorated) at "
               + this.x
               + ","
               + this.y
               + " "
               + this.width
               + "x"
               + this.height
               + ", windowed "
               + this.windowedX
               + ","
               + this.windowedY
               + " "
               + this.windowedWidth
               + "x"
               + this.windowedHeight
               + (this.lunar$restoreMaximized ? " (was maximized)" : "")
               + (this.lunar$borderlessOversized ? ", one row past the monitor " + (var15 ? "top" : "bottom") : "")
               + ".",
            new Object[0]
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @WrapOperation(
      method = {"applyExclusiveFullscreen$v26_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/lwjgl/sdl/SDLVideo;SDL_SetWindowFullscreenMode(JLorg/lwjgl/sdl/SDL_DisplayMode;)Z"
      )},
      allow = 1
   )
   private boolean lunar$onSetModeFullscreen$v26_3(long var1, SDL_DisplayMode var3, Operation<Boolean> var4) {
      if (lunar$borderlessFullscreenEnabled()) {
         this.lunar$currentlyBorderless = true;
         com.moonsworth.lunar.client.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
            "Set fullscreen mode to borderless fullscreen (undecorated).", new Object[0]
         );
         return this.applyBorderlessFullscreen$v26_3();
      } else {
         return (Boolean)var4.call(new Object[]{var1, var3});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Inject(
      method = {"useBorderlessFullscreenWindow$v26_3"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$useBorderlessFullscreenWindow$v26_3(CallbackInfoReturnable<Boolean> var1) {
      if (Platform.get() == Platform.WINDOWS && lunar$borderlessFullscreenEnabled()) {
         var1.setReturnValue(true);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 39
   )
   @Inject(
      method = {"onMove$v1_16_1", "onResize$v1_16_1"},
      at = {@At("TAIL")}
   )
   private void lunar$onWindowGeometryChanged(long var1, int var3, int var4, CallbackInfo var5) {
      this.lunar$enforceBorderlessBounds();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 39
   )
   @Inject(
      method = {"refreshFramebufferSize"},
      at = {@At("HEAD")}
   )
   private void lunar$onRefreshFramebufferSize(CallbackInfo var1) {
      this.lunar$enforceBorderlessBounds();
   }

   @Unique
   private void lunar$enforceBorderlessBounds() {
      if (this.lunar$currentlyBorderless && this.fullscreen && this.lunar$borderlessReasserts < 3) {
         long var1 = this.lunar$handle();
         int[] var3 = new int[1];
         int[] var4 = new int[1];
         int[] var5 = new int[1];
         int[] var6 = new int[1];
         GLFW.glfwGetWindowPos(var1, var3, var4);
         GLFW.glfwGetWindowSize(var1, var5, var6);
         if (var3[0] != this.lunar$borderlessTargetX
            || var4[0] != this.lunar$borderlessTargetY
            || var5[0] != this.lunar$borderlessTargetWidth
            || var6[0] != this.lunar$borderlessTargetHeight) {
            this.lunar$borderlessReasserts++;
            com.moonsworth.lunar.client.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
               "Borderless window drifted to "
                  + var3[0]
                  + ","
                  + var4[0]
                  + " "
                  + var5[0]
                  + "x"
                  + var6[0]
                  + ", re-asserting "
                  + this.lunar$borderlessTargetX
                  + ","
                  + this.lunar$borderlessTargetY
                  + " "
                  + this.lunar$borderlessTargetWidth
                  + "x"
                  + this.lunar$borderlessTargetHeight
                  + " (attempt "
                  + this.lunar$borderlessReasserts
                  + ").",
               new Object[0]
            );
            GLFW.glfwSetWindowPos(var1, this.lunar$borderlessTargetX, this.lunar$borderlessTargetY);
            GLFW.glfwSetWindowSize(var1, this.lunar$borderlessTargetWidth, this.lunar$borderlessTargetHeight);
         }
      }
   }

   @Unique
   private static boolean lunar$borderlessFullscreenEnabled() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH() != null
            && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().ROCCICOIOROCHIRHCCHOIRIIHOHOOI() != null
         ? OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
            .CRHIIORHHIIHICHOCCHRRIRCCCCRRO()
            .ICORHRICOORROCCHOOROCIHIHIROOO()
         : CRORHCOICCROICICCIOHROHOCIROOR.HOROHRRORCHOHRCROICIHHORHRRCIO();
   }

   @Unique
   private long lunar$handle() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33 ? this.handle$v1_21_9 : this.window$v1_16_1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 39
   )
   @WrapOperation(
      method = {"setMode"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/lwjgl/glfw/GLFW;glfwSetWindowMonitor(JJIIIII)V",
         ordinal = 1
      )}
   )
   private void lunar$setModeWindowed(long var1, long var3, int var5, int var6, int var7, int var8, int var9, Operation<Void> var10) {
      if (!this.lunar$currentlyBorderless) {
         var10.call(new Object[]{var1, var3, var5, var6, var7, var8, var9});
      } else {
         boolean var11 = this.lunar$restoreMaximized;
         this.lunar$restoreMaximized = false;
         if (var11) {
            ICIOORHRIRIRORIRCCHCRRRRHCRRRI.OROIHROHIRIOOOCCICOOOICHRCOCHI(this.bridge$getWindowHandle(), false);
         }

         this.lunar$borderlessOversized = false;
         GLFW.glfwSetWindowAttrib(var1, 131077, 1);
         GLFW.glfwSetWindowAttrib(var1, 131078, 1);
         this.lunar$currentlyBorderless = false;
         com.moonsworth.lunar.client.util.ICIOORHRIRIRORIRCCHCRRRRHCRRRI.OROIHROHIRIOOOCCICOOOICHRCOCHI var12 = null;
         if (var11) {
            GLFW.glfwMaximizeWindow(var1);
            if (GLFW.glfwGetWindowAttrib(var1, 131080) != 0
               && this.lunar$restoreRect != null
               && ICIOORHRIRIRORIRCCHCRRRRHCRRRI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.bridge$getWindowHandle(), this.lunar$restoreRect)) {
               var12 = this.lunar$restoreRect;
            }

            ICIOORHRIRIRORIRCCHCRRRRHCRRRI.OROIHROHIRIOOOCCICOOOICHRCOCHI(this.bridge$getWindowHandle(), true);
         } else {
            var10.call(new Object[]{var1, var3, var5, var6, var7, var8, var9});
         }

         com.moonsworth.lunar.client.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
            "Unset borderless fullscreen (decorated) at "
               + this.x
               + ","
               + this.y
               + " "
               + this.width
               + "x"
               + this.height
               + (var12 != null ? ", restores to " + var12.width() + "x" + var12.height() : "")
               + ".",
            new Object[0]
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @WrapOperation(
      method = {"applyWindowed$v26_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/lwjgl/sdl/SDLVideo;SDL_SetWindowFullscreen(JZ)Z"
      )},
      allow = 1
   )
   private boolean lunar$onSetModeWindowed$v26_3(long var1, boolean var3, Operation<Boolean> var4) {
      boolean var5 = (Boolean)var4.call(new Object[]{var1, var3});
      if (var5 && this.lunar$currentlyBorderless) {
         this.lunar$currentlyBorderless = false;
         com.moonsworth.lunar.client.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
            "Unset borderless fullscreen (decorated).", new Object[0]
         );
      }

      return var5;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39,
      max = 39
   )
   @Inject(
      method = {"isSoftScreen$v26_2"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$noVanillaSoftScreenWhileBorderless$v26_2(CallbackInfoReturnable<Boolean> var1) {
      if (lunar$borderlessFullscreenEnabled()) {
         var1.setReturnValue(false);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 39
   )
   @Inject(
      method = {"refreshFramebufferSize"},
      at = {@At("TAIL")}
   )
   private void lunar$trimOversizedFramebuffer(CallbackInfo var1) {
      if (this.lunar$borderlessOversized && this.framebufferHeight > 1) {
         this.framebufferHeight--;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 39
   )
   @ModifyVariable(
      method = {"onFramebufferResize$v1_16_1"},
      at = {@At("HEAD")},
      argsOnly = true,
      ordinal = 1
   )
   private int lunar$trimOversizedFramebufferHeight(int var1) {
      return this.lunar$borderlessOversized && var1 > 1 ? var1 - 1 : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 39
   )
   @Inject(
      method = {"onFramebufferResize$v1_16_1"},
      at = {@At("RETURN")}
   )
   private void lunar$onFramebufferResize(long var1, int var3, int var4, CallbackInfo var5) {
      long var6 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33 ? this.handle$v1_21_9 : this.window$v1_16_1;
      if (var6 == var1
         && var3 > 0
         && var4 > 0
         && com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.OOHRIHOROCCRIHCIRHCIHCRHIICHHR()
            != null) {
         com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.OOHRIHOROCCRIHCIRHCIHCRHIICHHR()
            .CRCIIOHOIROCOOHIRIOHCCIOIIRRIC(var3, var4);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Inject(
      method = {"onFramebufferResize$v26_3"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/platform/WindowEventHandler;framebufferSizeChanged$v26_2()V"
      )}
   )
   private void lunar$onFramebufferResize$v26_3(int var1, int var2, CallbackInfo var3) {
      if (com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.OOHRIHOROCCRIHCIRHCIHCRHIICHHR()
         != null) {
         com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.OOHRIHOROCCRIHCIRHCIHCRHIICHHR()
            .CRCIIOHOIROCOOHIRIOHCCIOIIRRIC(var1, var2);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 39
   )
   @Inject(
      method = {"onFocus$v1_16_1"},
      at = {@At("TAIL")}
   )
   private void lunar$onFocus(long var1, boolean var3, CallbackInfo var4) {
      long var5 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33 ? this.handle$v1_21_9 : this.window$v1_16_1;
      if (var5 == var1
         && com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.OOHRIHOROCCRIHCIRHCIHCRHIICHHR()
            != null) {
         com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.OOHRIHOROCCRIHCIRHCIHCRHIICHHR()
            .CIRICHOIRHOIHICCHOHCRIOHORROOH(var3);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Inject(
      method = {"onFocus$v26_3"},
      at = {@At("TAIL")}
   )
   private void lunar$onFocus(boolean var1, CallbackInfo var2) {
      if (com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.OOHRIHOROCCRIHCIRHCIHCRHIICHHR()
         != null) {
         com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.OOHRIHOROCCRIHCIRHCIHCRHIICHHR()
            .CIRICHOIRHOIHICCHOHCRIOHORROOH(var1);
      }
   }

   public long bridge$getWindowHandle() {
      long var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33 ? this.handle$v1_21_9 : this.window$v1_16_1;
      if (Platform.get() == Platform.WINDOWS) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
            int var10 = SDLVideo.SDL_GetWindowProperties(var1);
            return SDLProperties.SDL_GetPointerProperty(var10, "SDL.window.win32.hwnd", var1);
         } else {
            return GLFWNativeWin32.glfwGetWin32Window(var1);
         }
      } else if (Platform.get() == Platform.MACOSX) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
            int var9 = SDLVideo.SDL_GetWindowProperties(var1);
            return SDLProperties.SDL_GetPointerProperty(var9, "SDL.window.cocoa.window", var1);
         } else {
            return GLFWNativeCocoa.glfwGetCocoaWindow(var1);
         }
      } else {
         if (Platform.get() == Platform.LINUX) {
            try {
               boolean var3 = this.lunar$isWayland();
               long var4;
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
                  int var6 = SDLVideo.SDL_GetWindowProperties(var1);
                  if (var3) {
                     String var7 = "SDL.window.wayland.surface";
                     var4 = SDLProperties.SDL_GetPointerProperty(var6, var7, 0L);
                  } else {
                     String var11 = "SDL.window.x11.window";
                     var4 = SDLProperties.SDL_GetNumberProperty(var6, var11, 0L);
                  }
               } else if (var3) {
                  var4 = GLFWNativeWayland.glfwGetWaylandWindow(var1);
               } else {
                  var4 = GLFWNativeX11.glfwGetX11Window(var1);
               }

               if (var4 != 0L) {
                  return var4;
               }
            } catch (Exception var8) {
            }
         }

         throw new UnsupportedOperationException("Unsupported platform");
      }
   }

   public long bridge$getDisplayHandle() {
      if (Platform.get() == Platform.WINDOWS) {
         return 0L;
      } else {
         long var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33 ? this.handle$v1_21_9 : this.window$v1_16_1;
         if (Platform.get() == Platform.MACOSX) {
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
               return 0L;
            } else {
               long var8 = GLFW.glfwGetWindowMonitor(var1);
               return var8 != 0L ? (long)GLFWNativeCocoa.glfwGetCocoaMonitor(var8) : 0L;
            }
         } else {
            if (Platform.get() == Platform.LINUX) {
               try {
                  boolean var3 = this.lunar$isWayland();
                  long var4;
                  if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
                     int var6 = SDLVideo.SDL_GetWindowProperties(var1);
                     var4 = SDLProperties.SDL_GetPointerProperty(var6, var3 ? "SDL.window.wayland.display" : "SDL.window.x11.display", 0L);
                  } else {
                     var4 = var3 ? GLFWNativeWayland.glfwGetWaylandDisplay() : GLFWNativeX11.glfwGetX11Display();
                  }

                  if (var4 != 0L) {
                     return var4;
                  }
               } catch (Exception var7) {
               }
            }

            throw new UnsupportedOperationException("Unsupported platform");
         }
      }
   }

   public boolean lunar$isWayland() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         return "wayland".equals(SDLVideo.SDL_GetCurrentVideoDriver());
      } else {
         try {
            return GLFW.glfwGetPlatform() == 393219;
         } catch (LinkageError var2) {
            return false;
         }
      }
   }
}
