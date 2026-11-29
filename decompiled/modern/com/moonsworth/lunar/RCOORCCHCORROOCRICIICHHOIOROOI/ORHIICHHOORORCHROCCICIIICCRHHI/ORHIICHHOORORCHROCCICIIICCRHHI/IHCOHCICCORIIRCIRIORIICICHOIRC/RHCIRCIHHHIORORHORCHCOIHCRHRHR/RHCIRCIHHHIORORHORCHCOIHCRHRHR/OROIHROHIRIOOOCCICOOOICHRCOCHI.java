package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.IHCOHCICCORIIRCIRIORIICICHOIRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.moonsworth.lunar.client.util.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OOIOHIROHHHOCIRHHIIIRROOOCHOCR;
import org.lwjgl.opengl.GL11;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({GL11.class})
public class OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @WrapMethod(
      method = {"glGenTextures()I"}
   )
   private static int lunar$createTexture(Operation<Integer> var0) {
      int var1 = (Integer)var0.call(new Object[0]);
      OOIOHIROHHHOCIRHHIIIRROOOCHOCR.HHOOICCORRCCOORRHIRIOOCIHIIHCR().HCCOHCCCOROHHRCCOOIIOORHCCOOOH(var1);
      return var1;
   }

   @WrapMethod(
      method = {"glDeleteTextures(I)V"}
   )
   private static void lunar$deleteTexture(int var0, Operation<Void> var1) {
      var1.call(new Object[]{var0});
      OOIOHIROHHHOCIRHHIIIRROOOCHOCR.HHOOICCORRCCOORRHIRIOOCIHIIHCR().HHOHHCRCIOOIHIHHIOORHOIOHRHCHO(var0);
   }
}
