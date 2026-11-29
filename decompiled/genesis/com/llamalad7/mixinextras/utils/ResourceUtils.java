package com.llamalad7.mixinextras.utils;

import java.io.InputStream;
import org.spongepowered.asm.service.MixinService;

class ResourceUtils {
   public static InputStream getResourceAsStream(String var0) {
      InputStream var1 = MixinService.getService().getResourceAsStream(var0);
      if (var1 != null) {
         return var1;
      } else {
         ClassLoader var2 = Thread.currentThread().getContextClassLoader();
         Thread.currentThread().setContextClassLoader(ResourceUtils.class.getClassLoader());

         InputStream var3;
         try {
            var3 = MixinService.getService().getResourceAsStream(var0);
         } finally {
            Thread.currentThread().setContextClassLoader(var2);
         }

         return var3;
      }
   }
}
