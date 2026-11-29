package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI;

import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWNativeWin32;
import org.lwjgl.opengl.GL11;
import org.lwjgl.sdl.SDLProperties;
import org.lwjgl.sdl.SDLVideo;
import org.lwjgl.system.Platform;
import org.lwjgl.system.windows.User32;

public final class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   private static final boolean CRRCRCROOIICCOHOICHORCIIIIICII = Platform.get() == Platform.WINDOWS;
   private static long HIOHICHHHRCHIIRHCHIICCOORHHOHO;
   private static long OROIIIOIHRRICHROROIORORHIRHIOO;

   private RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
   }

   public static boolean CORIHOICIHRRCRRHHRROHCICCHRRCC(long var0) {
      return CRRCRCROOIICCOHOICHORCIIIIICII && CCHRIRHIHICCROIHCIROCHHHIIOOOO(GLFWNativeWin32.glfwGetWin32Window(var0));
   }

   public static boolean HIHCCOCHOIOOHRIORIHHHCIIHRHIRH(long var0) {
      return RHICIHCCIOHCHHIIOOHHRRIROICCCI(CORIHOICIHRRCRRHHRROHCICCHRRCC(var0) && GLFW.glfwGetCurrentContext() != 0L);
   }

   public static boolean RIORCICRCICRRIORHICHHHROHOCOCO(long var0) {
      if (!CRRCRCROOIICCOHOICHORCIIIIICII) {
         return false;
      } else {
         if (var0 != HIOHICHHHRCHIIRHCHIICCOORHHOHO) {
            OROIIIOIHRRICHROROIORORHIRHIOO = SDLProperties.SDL_GetPointerProperty(SDLVideo.SDL_GetWindowProperties(var0), "SDL.window.win32.hwnd", 0L);
            HIOHICHHHRCHIIRHCHIICCOORHHOHO = var0;
         }

         return RHICIHCCIOHCHHIIOOHHRRIROICCCI(CCHRIRHIHICCROIHCIROCHHHIIOOOO(OROIIIOIHRRICHROROIORORHIRHIOO));
      }
   }

   private static boolean RHICIHCCIOHCHHIIOOHHRRIROICCCI(boolean var0) {
      if (var0) {
         GL11.glFlush();
      }

      return var0;
   }

   private static boolean CCHRIRHIHICCROIHCIROCHHHIIOOOO(long var0) {
      return var0 != 0L && User32.IsIconic(var0);
   }
}
